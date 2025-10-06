/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.mavenproject1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class database {
    public static Connection conn(){
        try{
            String url = "jdbc:ucanaccess://C://Users//CL3-PC18//Documents//Database2.accdb";
            Connection conn = DriverManager.getConnection(url);
            return conn;
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, e);
        }
        return null;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application logic here
    }
}
