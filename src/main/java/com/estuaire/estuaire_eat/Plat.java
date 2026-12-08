/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estuaire.estuaire_eat;

/**
 *
 * @author mangwa-boris
 */
public class Plat {
    private String id_plat;
    private String nom;
    private int quantite;
    private double prix;
    
    public Plat(String id, String nom, int Qte, double prix){
        this.id_plat = id;
        this.nom = nom;
        this.quantite = Qte;
        this.prix = prix;
    }
    
    public void setId(String id){
        this.id_plat = id;
    }
    
    public String getId(){
        return this.id_plat;
    }
    public void setNom(String nom){
        this.nom = nom;
    }
    public String getNom(){
        return this.nom;
    }
    public void setQuantite(int Qte){
        this.quantite = Qte;
    }
    public int getQuantite(){
        return this.quantite;
    }
    public void setPrix(double prix){
        this.prix = prix;
    }
    public double getPrix(){
        return this.prix;
    }
}
