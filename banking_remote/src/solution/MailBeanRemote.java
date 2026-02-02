/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/SessionRemote.java to edit this template
 */
package solution;

import javax.ejb.Remote;
import javax.mail.MessagingException;

/**
 *
 * @author phamquan
 */
@Remote
public interface MailBeanRemote {

    void sendMail(String to, String subject, String body) throws MessagingException;
    
}
