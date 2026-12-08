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
public class Livraison {

    private String id_livraison;
    private String id_livreur;
    private LocalDateTime date_livraison;
    private String id_plat;

    public Livraison(String id, String id_livreur, LocalDateTime date_livraison, String id_plat) {
        this.id_livraison = id;
        this.id_livreur = id_livreur;
        this.id_plat = id_plat;
        this.date_livraison = date_livraison;
    }
}
