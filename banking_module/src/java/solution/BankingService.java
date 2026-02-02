/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/StatelessEjbClass.java to edit this template
 */
package solution;

import entities.Accounts;
import entities.Transactions;
import entities.Users;
import enums.TransactionType;
import exceptions.AccountNotFoundException;
import exceptions.InvalidAmountException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Resource;
import javax.ejb.SessionContext;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.EntityManager;
import javax.persistence.LockModeType;
import javax.persistence.LockTimeoutException;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.PessimisticLockException;

/**
 *
 * @author solution
 */
@Stateless(mappedName = "BankingServiceJNDI")
public class BankingService implements BankingServiceRemote {

    private static final Logger logger = Logger.getLogger(BankingService.class.getName());
    @PersistenceContext(unitName = "banking_modulePU")
    private EntityManager em;

    @Resource
    private SessionContext sessionContext;

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    private String generateAccountNumber() {
        String prefix = "ACC";
        String datePart = new java.text.SimpleDateFormat("yyyyMMdd").format(new Date());
        long count = ((Number) em.createQuery("SELECT COUNT(a) FROM Accounts a").getSingleResult()).longValue() + 1;
        return prefix + datePart + String.format("%04d", count);
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    @Override
    public Accounts createAccount(Users user, String accountHolder, BigDecimal initialDeposit) {
        if (initialDeposit.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidAmountException("Initial deposit cannot be negative");
        }
        String accountNumber = generateAccountNumber();
        Accounts account = new Accounts(
                accountNumber,
                "SAVINGS",
                initialDeposit,
                "VND",
                user);

        em.persist(account);
        if (initialDeposit.compareTo(BigDecimal.ZERO) > 0) {
            Transactions transaction = new Transactions(
                    TransactionType.DEPOSIT.getValue(), // transactionType
                    initialDeposit,
                    account // accountId
            );
            transaction.setDescription("Initial deposit for account " + accountNumber);
            em.persist(transaction);
        }
        return account;
    }

    @Override
    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    public Accounts findAccount(Integer accountId) throws AccountNotFoundException {
        Accounts account = em.find(Accounts.class, accountId);
        if (account == null) {
            throw new AccountNotFoundException("Account with ID " + accountId + " not found");
        }
        return account;
    }

    /**
     *
     * @param accountId
     * @param amount
     * @throws AccountNotFoundException
     */
    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void deposit(Integer accountId, BigDecimal amount) throws AccountNotFoundException {
        // 1️⃣ Validate deposit amount
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero");
        }

        // 2️⃣ Find the account
        Accounts account = em.find(Accounts.class, accountId);
        if (account == null) {
            throw new AccountNotFoundException("Account with ID " + accountId + " not found");
        }

        // 3️⃣ Update balance
        account.setBalance(account.getBalance().add(amount));

        // 4️⃣ Persist transaction
        Transactions transaction = new Transactions("DEPOSIT", amount, account);
        transaction.setDescription("Deposit to account " + account.getAccountNumber());
        em.persist(transaction);
    }

    // Main transfer method with comprehensive transaction handling
    /**
     *
     * @param fromAccountId
     * @param toAccountId
     * @param amount
     * @throws AccountNotFoundException
     * @throws InvalidAmountException
     */
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    @Override
    public void transferMoney(Integer fromAccountId, Integer toAccountId, BigDecimal amount)
            throws AccountNotFoundException, InvalidAmountException {

        // 1️⃣ Validate transfer amount
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Transfer amount must be greater than zero");
        }

        try {
            // 2️⃣ Lock source account with timeout (e.g., 5 seconds)
            Map<String, Object> lockProps = new HashMap<>();
            lockProps.put("javax.persistence.lock.timeout", 15000); // 5000ms = 5s

            Accounts fromAccount = em.find(Accounts.class, fromAccountId, LockModeType.PESSIMISTIC_WRITE, lockProps);
            if (fromAccount == null) {
                throw new AccountNotFoundException("Source account not found");
            }

            // 3️⃣ Lock target account with same timeout
            Accounts toAccount = em.find(Accounts.class, toAccountId, LockModeType.PESSIMISTIC_WRITE, lockProps);
            if (toAccount == null) {
                throw new AccountNotFoundException("Target account not found");
            }

            // 4️⃣ Check if source account has enough balance
            if (fromAccount.getBalance().compareTo(amount) < 0) {
                throw new InvalidAmountException("Insufficient balance in source account");
            }

            // 5️⃣ Update balances
            fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
            toAccount.setBalance(toAccount.getBalance().add(amount));
            em.merge(fromAccount);
            em.merge(toAccount);

            // 6️⃣ Create transactions
            Transactions debit = new Transactions();
            debit.setAccountId(fromAccount);
            debit.setTargetAccountId(toAccount);
            debit.setTransactionType("TRANSFER_OUT");
            debit.setAmount(amount);
            debit.setTransactionDate(new Date());
            debit.setDescription("Transfer to account " + toAccount.getAccountNumber());
            em.persist(debit);

            Transactions credit = new Transactions();
            credit.setAccountId(toAccount);
            credit.setTargetAccountId(fromAccount);
            credit.setTransactionType("TRANSFER_IN");
            credit.setAmount(amount);
            credit.setTransactionDate(new Date());
            credit.setDescription("Received from account " + fromAccount.getAccountNumber());
            em.persist(credit);

        } catch (PessimisticLockException | LockTimeoutException e) {
            // Rollback transaction if lock cannot be obtained in time
            sessionContext.setRollbackOnly();
            throw new InvalidAmountException("Transfer failed due to lock timeout. Please try again.");
        } catch (PersistenceException e) {
            // General DB exception
            sessionContext.setRollbackOnly();
            throw e;
        }
    }

    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    @Override
    public BigDecimal getAccountBalance(Integer accountId) throws AccountNotFoundException {
        // 1️⃣ Retrieve the account by its ID
        Accounts account = em.find(Accounts.class, accountId);
        // 2️⃣ Check if the account exists
        if (account == null) {
            throw new AccountNotFoundException("Account with ID " + accountId + " not found");
        }
        // 3️⃣ Return the current balance
        logger.log(Level.INFO, "Current balance:  {0}", account.getBalance());
        return account.getBalance();
    }

    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    @SuppressWarnings("unchecked")
    @Override
    public List<Transactions> getTransactionHistory(Integer accountId) throws AccountNotFoundException {
        // 1️⃣ Check if the account exists
        Accounts account = em.find(Accounts.class, accountId);
        if (account == null) {
            throw new AccountNotFoundException("Account with ID " + accountId + " not found");
        }

        // 2️⃣ Retrieve all transactions where the account is either the source or the target
        List<Transactions> transactions = em.createQuery(
                "SELECT t FROM Transactions t "
                + "WHERE t.accountId = :account OR t.targetAccountId = :account "
                + "ORDER BY t.transactionDate DESC"
        )
                .setParameter("account", account)
                .getResultList();

        // 3️⃣ Return the list of transactions
        return transactions;
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    @Override
    public String getBankStatus() {
        // This method doesn't need a transaction
        logger.info("Banking system is operational");
        return "Banking system is operational";
    }

    /**
     *
     * @param accountId
     * @param amount
     * @throws AccountNotFoundException
     * @throws InvalidAmountException
     */
    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void withdraw(Integer accountId, BigDecimal amount) throws AccountNotFoundException, InvalidAmountException {
        // 1️⃣ Validate withdrawal amount
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than zero");
        }

        // 2️⃣ Find the account by ID
        Accounts account = em.find(Accounts.class, accountId);
        if (account == null) {
            throw new AccountNotFoundException("Account with ID " + accountId + " not found");
        }

        // 3️⃣ Check if the account has enough balance
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InvalidAmountException("Insufficient balance in account");
        }

        // 4️⃣ Update account balance
        BigDecimal newBalance = account.getBalance().subtract(amount);
        account.setBalance(newBalance);
        em.merge(account);

        // 5️⃣ Create a new WITHDRAW transaction record
        Transactions transaction = new Transactions();
        transaction.setAccountId(account);
        transaction.setTransactionType(TransactionType.WITHDRAW.getValue());
        transaction.setAmount(amount);
        transaction.setTransactionDate(new Date());
        transaction.setDescription("Withdraw from account " + account.getAccountNumber());
        em.persist(transaction);

        // 6️⃣ Transaction will be automatically committed because of @TransactionAttribute(REQUIRED)
    }

}
