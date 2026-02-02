/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package banking_client;

import javax.ejb.EJB;
import solution.CalculatorBeanRemote;

/**
 *
 * @author solution
 */
public class Main {

    @EJB
    private static CalculatorBeanRemote calculatorBean;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("sum 3,5: "+ calculatorBean.sum(3, 5));
        
        
    }
    
}
