/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estuaire.estuaire_eat;

/**
 *
 * @author mangwa-boris
 */
public class Commande {
    private String id_commande;
    private String id_client;
    private String id_plat;
    
    public Commande(String id, String id_client, String id_plat){
        this.id_commande = id;
        this.id_plat = id_plat;
        this.id_client = id_client;
    }
}
