/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estuaire.DAO;

import com.estuaire.estuaire_eat.Client;
import com.estuaire.estuaire_eat.DataBaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

/**
 *
 * @author mangwa-boris
 */
// Classe Data Access Object
public class ClientDAO {

    public boolean ajouterClient(Client cl) {
        // Requete SQL
        String sql = "INSERT INTO Client(id_client, nom, prenom, telephone) VALUES (?,?,?,?)";

        try {
            // Preparation de la requete
            Connection conn = DataBaseConnection.getconnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            // Preparation des champs
            ps.setString(1, cl.getId());
            ps.setString(2, cl.getNom());
            ps.setString(3, cl.getPrenom());
            ps.setString(4, cl.getTelephone());

            // Execution de la requete
            int lignesAffectees = ps.executeUpdate();
            ps.close();
            return lignesAffectees > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public Optional<Client> getClient(String tel_client) {
        final String SQL = "SELECT * FROM Client WHERE telephone=?";

        try {
            Connection conn = DataBaseConnection.getconnection();
            PreparedStatement ps = conn.prepareStatement(SQL);

            ps.setString(1, tel_client);

            try (ResultSet result_client = ps.executeQuery()) {
                if (!result_client.next()) {
                    return Optional.empty();
                }

                String id = result_client.getString("id_client");
                String nom = result_client.getString("nom");
                String prenom = result_client.getString("prenom");
                String tel = result_client.getString("telephone");

                Client cl = new Client(id, nom, prenom, tel);

                System.out.println("Client recuperer: " + cl.getNom());
                return Optional.of(cl);
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la recuperation du client: " + e.getMessage());
            e.printStackTrace();
            
            return Optional.empty();
        }
    }
}
