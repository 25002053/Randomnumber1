/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.randomnumber1;

/**
 *
 * @author 25002053
 */
import javax.swing.JOptionPane;
public class Randomnumber1 {
 
    public static void main(String[] args) {
        
        
        JOptionPane.showInputDialog( null,"Think of a number between 1 to 10");
        
        int Randomnumber1= 1+(int)(Math.random()*10);
        JOptionPane.showInputDialog( null, "The number is"+Randomnumber1);
        
        
    }
}
