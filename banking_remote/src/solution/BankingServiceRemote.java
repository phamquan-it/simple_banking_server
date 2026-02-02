/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/SessionRemote.java to edit this template
 */
package solution;

import entities.Accounts;
import entities.Transactions;
import entities.Users;
import exceptions.AccountNotFoundException;
import exceptions.InvalidAmountException;
import java.math.BigDecimal;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author phamquan
 */
@Remote
public interface BankingServiceRemote {

    Accounts findAccount(Integer accountId) throws AccountNotFoundException;

    void deposit(Integer accountId, BigDecimal amount) throws AccountNotFoundException;

    void transferMoney(Integer fromAccountId, Integer toAccountId, BigDecimal amount) throws AccountNotFoundException, InvalidAmountException;

    List<Transactions> getTransactionHistory(Integer accountId) throws AccountNotFoundException;

    public BigDecimal getAccountBalance(Integer accountId) throws AccountNotFoundException;

    public String getBankStatus();

    public Accounts createAccount(Users user, String accountHolder, BigDecimal initialDeposit);

    public void withdraw(Integer accountId, BigDecimal amount) throws AccountNotFoundException, InvalidAmountException;
    
}
