/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/StatelessEjbClass.java to edit this template
 */
package solution;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.JMSException;
import javax.jms.MessageProducer;
import javax.jms.Queue;
import javax.jms.Session;
import javax.jms.TextMessage;

/**
 *
 * @author phamquan
 */
@Stateless(mappedName = "TransactionSenderJNDI")
public class TransactionSender implements TransactionSenderRemote {

    @Resource(mappedName = "jms/MyConnectionFactory")
    private ConnectionFactory connectionFactory;

    @Resource(mappedName = "jms/BankingTransactionQueue")
    private Queue queue;

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    @Override
    public void sendTransaction(String transactionId) {
        try (Connection connection = connectionFactory.createConnection(); Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE)) {
            MessageProducer producer = session.createProducer(queue);
            TextMessage msg = session.createTextMessage("Transaction ID: " + transactionId);
            producer.send(msg);
            System.out.println("Message sent: " + transactionId);
        } catch (JMSException ex) {
            Logger.getLogger(TransactionSender.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
