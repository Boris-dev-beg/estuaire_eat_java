/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estuaire.estuaire_eat;

/**
 *
 * @author mangwa-boris
 */
public class Client {

    private String id_client;
    private String nom;
    private String prenom;
    private String telephone;

    public Client(String id, String nom, String prenom, String telephone) {
        this.id_client = id;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
    }

    public void commander(String id_plat) {
        new Commande("", this.id_client, id_plat);
        System.out.println("Le client commande");
    }

    public void setId(String id) {
        this.id_client = id;
    }

    public String getId() {
        return this.id_client;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return this.nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getTelephone() {
        return this.telephone;
    }
}
