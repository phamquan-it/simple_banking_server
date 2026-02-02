/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/SessionRemote.java to edit this template
 */
package solution;

import entities.Accounts;
import entities.Transactions;
import java.math.BigDecimal;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author phamquan
 */
@Remote
public interface BankingReportServiceRemote {

    public List<Accounts> getAllAccounts();

    public BigDecimal getTotalBankBalance();

    public List<Transactions> getRecentTransactions(int maxResults);
    
}
