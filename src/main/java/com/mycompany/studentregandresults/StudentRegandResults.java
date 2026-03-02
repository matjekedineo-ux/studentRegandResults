/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentregandresults;

/**
 *
 * @author lab_services_student
 */
import javax.swing.*;
public class StudentRegandResults {

    public static void main(String[] args) {
       String input= JOptionPane.showInputDialog("Enter your Name");
      JOptionPane.showMessageDialog(null,input);
       String Markinput =JOptionPane.showInputDialog("Enter your mark");
       JOptionPane.showMessageDialog(null,Markinput);
       int mark= Integer.parseInt(Markinput);
       if(mark <50){
           JOptionPane.showMessageDialog(null, "you failed");
       }
       else if(mark >= 50){
           JOptionPane.showMessageDialog(null, "you passed");
       }
       else if(mark > 100 || mark < 0){
           JOptionPane.showMessageDialog(null, "Invaild");
       }
       
         
       }
       
       
}

