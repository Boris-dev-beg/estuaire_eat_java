/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estuaire.estuaire_eat;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author mangwa-boris
 */
public class DataBaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/estuaire_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static Connection connection = null;

    public static Connection getconnection() {
        if (connection == null) {
            try {
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                } catch (ClassNotFoundException ex) {
                    System.getLogger(DataBaseConnection.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("connection reussie");
            }catch(SQLException e){
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        }
        return connection;
    }
    
    public static void closeConnection (){
        if(connection != null){
            try{
                connection.close();
                connection = null;
            }catch(SQLException e){
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        }
    }

}
