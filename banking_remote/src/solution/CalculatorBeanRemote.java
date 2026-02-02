/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/SessionRemote.java to edit this template
 */
package solution;

import javax.ejb.Remote;

/**
 *
 * @author phamquan
 */
@Remote
public interface CalculatorBeanRemote {

    int sum(int a, int b);
    
}
