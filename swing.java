package com.mycompany.swing;
import javax.swing.JOptionPane;

public class Swing {

    public static void main(String[] args) {
       String lname= JOptionPane.showInputDialog("Enter your1st name:",JOptionPane.ERROR_MESSAGE);
        String mname=JOptionPane.showInputDialog("Enter your 2nd name:");
                String name= lname+" "+mname;
                JOptionPane.showMessageDialog(null,"your full name:"+name);
        
    }
}
