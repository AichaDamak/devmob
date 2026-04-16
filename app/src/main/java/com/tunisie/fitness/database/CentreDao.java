package com.tunisie.fitness.database;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.tunisie.fitness.model.Centre;
import java.util.List;

@Dao
public interface CentreDao {

    // Ajouter un centre
    @Insert
    void insert(Centre centre);

    // Modifier un centre
    @Update
    void update(Centre centre);

    // Supprimer un centre
    @Delete
    void delete(Centre centre);

    // Récupérer tous les centres
    @Query("SELECT * FROM centres ORDER BY nom ASC")
    LiveData<List<Centre>> getAllCentres();
    // Recherche par nom
    @Query("SELECT * FROM centres WHERE nom LIKE '%' || :search || '%'")
    LiveData<List<Centre>> searchByNom(String search);

    // Filtrer par région
    @Query("SELECT * FROM centres WHERE region = :region")
    LiveData<List<Centre>> getByRegion(String region);

    // Filtrer par type
    @Query("SELECT * FROM centres WHERE type = :type")
    LiveData<List<Centre>> getByType(String type);

    @Query("SELECT * FROM centres WHERE id = :centreId")
    LiveData<Centre> getCentreById(int centreId);
}