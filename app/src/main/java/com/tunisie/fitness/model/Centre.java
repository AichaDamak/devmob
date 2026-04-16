package com.tunisie.fitness.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "centres")
public class Centre {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String nom;
    public String ville;
    public String region;
    public String type;       // "Salle de sport", "Pilates", "Terrain"
    public String telephone;
    public String adresse;
    public String facebook;
    public String instagram;
    public String siteWeb;
    public String description;
    public String imageUrl;
    public double latitude;
    public double longitude;
    public double prix;
    public float note;        // note sur 5

    // Constructeur vide (obligatoire pour Room)
    public Centre() {}
}