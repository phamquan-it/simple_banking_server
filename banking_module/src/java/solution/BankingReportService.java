/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/StatelessEjbClass.java to edit this template
 */
package solution;
import java.util.logging.Logger;
import entities.Accounts;
import entities.Transactions;
import java.math.BigDecimal;
import java.util.List;
import java.util.logging.Level;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author solution
 */
@Stateless(mappedName = "BankingReportServiceJNDI")
public class BankingReportService implements BankingReportServiceRemote {
     private static final Logger logger = Logger.getLogger(BankingReportService.class.getName());
    @PersistenceContext(unitName = "banking_modulePU")
    private EntityManager em;

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    @SuppressWarnings("unchecked")
    @Override
    public List<Accounts> getAllAccounts() {
        // 🧾 Query all accounts ordered by creation time
        List<Accounts> accounts = em.createQuery(
                "SELECT a FROM Accounts a ORDER BY a.createdAt DESC"
        ).getResultList();

        return accounts;
    }

    /**
     *
     * @return total bank balance
     */
    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    @Override
    public BigDecimal getTotalBankBalance() {
        // 1️⃣ Run an aggregate query to sum all account balances
        BigDecimal totalBalance = (BigDecimal) em.createQuery(
                "SELECT COALESCE(SUM(a.balance), 0) FROM Accounts a"
        ).getSingleResult();

        // 2️⃣ Return the total (0 if no accounts exist)
        logger.log(Level.INFO, "Total bank banlance:{0}", totalBalance);
        return totalBalance;
    }

    /**
     *
     * @param maxResults
     * @return
     */
    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    @SuppressWarnings("unchecked")
    @Override
    public List<Transactions> getRecentTransactions(int maxResults) {
        // 1️⃣ Retrieve the most recent transactions across all accounts

        List<Transactions> transactions = em.createQuery(
                "SELECT t FROM Transactions t ORDER BY t.transactionDate DESC"
        )
                .setMaxResults(maxResults) // 2️⃣ Limit number of results
                .getResultList();

        // 3️⃣ Return the list (empty if no transactions)
        return transactions;
    }

}
