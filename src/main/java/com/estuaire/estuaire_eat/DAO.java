/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estuaire.estuaire_eat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author mangwa-boris
 */
public class DAO {

    public boolean ajouterClient(Client cl) {
        String sql = "INSERT INTO Client(id_client, nom, prenom, telephone) VALUES (?,?,?,?)";

        try {
            Connection conn = DataBaseConnection.getconnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, cl.getId());
            ps.setString(2, cl.getNom());
            ps.setString(3, cl.getPrenom());
            ps.setString(4, cl.getTelephone());

            int lignesAffectees = ps.executeUpdate();
            return lignesAffectees > 0;
            
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
