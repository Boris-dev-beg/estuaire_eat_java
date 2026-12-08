/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estuaire.estuaire_eat;

import java.time.LocalDateTime;
import java.util.Date;

/**
 *
 * @author mangwa-boris
 */
public class Livreur {

    private String id_livreur;
    private String nom;
    private String profession;
    private int age;

    public Livreur(String id, String nom, String profession, int age) {
        this.id_livreur = id;
        this.nom = nom;
        this.profession = profession;
        this.age = age;
    }
    
    public void effectuerLivraison(String id_plat){
        final LocalDateTime now = LocalDateTime.now();
        new Livraison("", this.id_livreur, now, id_plat );
    }

    public void setId(String id) {
        this.id_livreur = id;
    }

    public String getId() {
        return this.id_livreur;
    }
    
    public void setNom(String nom){
        this.nom = nom;
    }
    public String getNom(){
        return this.nom;
    }
    
    public void setProfession(String profession){
        this.profession = profession;
    }
    public String getProfession(){
        return this.profession;
    }
    
    public void setAge(int age){
        this.age = age;
    }
    public int getAge(){
        return this.age;
    }
}
