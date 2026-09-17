/*Contributor
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lu1act1321;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Lu1act1321 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
    /*    String stg = JOptionPane.showInputDialog("Enter a sentence");
        int count = 0;
        boolean found = false;
        int i = 0;
        while ( i < stg.length() && found == false) 
        {
        if (stg.charAt(i) == 'p')
        found = true;
        i++;
        }
        System.out.println("The letter P appers in the sentence at:" + found);
        
        
        
        Method 1
        */
        
        
        String stg = JOptionPane.showInputDialog("Enter a sentence");
        boolean found = stg.indexOf('p') >= 0;
        System.out.println("The letter p appers in the sentence :" + found);
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
