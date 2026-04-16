package com.tunisie.fitness.database;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.tunisie.fitness.model.Centre;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Centre.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase instance;

    private static final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    public abstract CentreDao centreDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "fitness_database"
                    )
                    .fallbackToDestructiveMigration()
                    .addCallback(new RoomDatabase.Callback() {
                        @Override
                        public void onCreate(@NonNull SupportSQLiteDatabase db) {
                            super.onCreate(db);
                            executor.execute(() -> {
                                CentreDao dao = instance.centreDao();

                                Centre c1 = new Centre();
                                c1.nom = "Fit Club Tunis";
                                c1.ville = "Tunis";
                                c1.region = "Tunis";
                                c1.type = "Salle de sport";
                                c1.telephone = "+216 71 000 001";
                                c1.prix = 80;
                                c1.note = 4.5f;
                                c1.latitude = 36.8189;
                                c1.longitude = 10.1658;
                                c1.description = "Salle de sport moderne équipée avec coaching personnalisé.";
                                c1.imageUrl = "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=600";
                                dao.insert(c1);

                                Centre c2 = new Centre();
                                c2.nom = "Centre Pilates La Marsa";
                                c2.ville = "La Marsa";
                                c2.region = "Tunis";
                                c2.type = "Pilates";
                                c2.telephone = "+216 70 000 002";
                                c2.prix = 120;
                                c2.note = 4.8f;
                                c2.latitude = 36.8878;
                                c2.longitude = 10.3247;
                                c2.description = "Studio de pilates avec des instructeurs certifiés.";
                                c2.imageUrl = "https://images.unsplash.com/photo-1518611012118-696072aa579a?w=600";
                                dao.insert(c2);

                                Centre c3 = new Centre();
                                c3.nom = "CrossFit Ariana";
                                c3.ville = "Ariana";
                                c3.region = "Tunis";
                                c3.type = "CrossFit";
                                c3.telephone = "+216 71 000 003";
                                c3.prix = 100;
                                c3.note = 4.6f;
                                c3.latitude = 36.8625;
                                c3.longitude = 10.1956;
                                c3.description = "Box CrossFit avec WODs quotidiens et ambiance motivante.";
                                c3.imageUrl = "https://images.unsplash.com/photo-1517836357463-d25dfeac3438?w=600";
                                dao.insert(c3);

                                Centre c4 = new Centre();
                                c4.nom = "Sport Arena Sfax";
                                c4.ville = "Sfax";
                                c4.region = "Sfax";
                                c4.type = "Salle de sport";
                                c4.telephone = "+216 74 000 004";
                                c4.prix = 60;
                                c4.note = 4.2f;
                                c4.latitude = 34.7406;
                                c4.longitude = 10.7603;
                                c4.description = "Grande salle de sport avec équipements récents et piscine.";
                                c4.imageUrl = "https://images.unsplash.com/photo-1571902943202-507ec2618e8f?w=600";
                                dao.insert(c4);

                                Centre c5 = new Centre();
                                c5.nom = "Yoga Space Hammamet";
                                c5.ville = "Hammamet";
                                c5.region = "Cap Bon";
                                c5.type = "Yoga";
                                c5.telephone = "+216 72 000 005";
                                c5.prix = 90;
                                c5.note = 4.9f;
                                c5.latitude = 36.3997;
                                c5.longitude = 10.6167;
                                c5.description = "Studio de yoga face à la mer, cours pour tous niveaux.";
                                c5.imageUrl = "https://images.unsplash.com/photo-1545205597-3d9d02c29597?w=600";
                                dao.insert(c5);

                                Centre c6 = new Centre();
                                c6.nom = "Tennis Club Monastir";
                                c6.ville = "Monastir";
                                c6.region = "Sahel";
                                c6.type = "Tennis";
                                c6.telephone = "+216 73 000 006";
                                c6.prix = 150;
                                c6.note = 4.4f;
                                c6.latitude = 35.7643;
                                c6.longitude = 10.8113;
                                c6.description = "Club de tennis avec 8 courts et académie pour enfants.";
                                c6.imageUrl = "https://images.unsplash.com/photo-1622279457486-62dcc4a431d6?w=600";
                                dao.insert(c6);

                                Centre c7 = new Centre();
                                c7.nom = "Piscine Olympique Sousse";
                                c7.ville = "Sousse";
                                c7.region = "Sahel";
                                c7.type = "Natation";
                                c7.telephone = "+216 73 000 007";
                                c7.prix = 50;
                                c7.note = 4.3f;
                                c7.latitude = 35.8245;
                                c7.longitude = 10.6346;
                                c7.description = "Piscine olympique ouverte toute l'année avec maître-nageur.";
                                c7.imageUrl = "https://images.unsplash.com/photo-1560089000-7433a4ebbd64?w=600";
                                dao.insert(c7);

                                Centre c8 = new Centre();
                                c8.nom = "Terrain Football Nabeul";
                                c8.ville = "Nabeul";
                                c8.region = "Cap Bon";
                                c8.type = "Football";
                                c8.telephone = "+216 72 000 008";
                                c8.prix = 40;
                                c8.note = 4.0f;
                                c8.latitude = 36.4561;
                                c8.longitude = 10.7376;
                                c8.description = "Terrain synthétique en gazon, location à l'heure disponible.";
                                c8.imageUrl = "https://images.unsplash.com/photo-1529900748604-07564a03e7a6?w=600";
                                dao.insert(c8);

                                Centre c9 = new Centre();
                                c9.nom = "FitZone Bizerte";
                                c9.ville = "Bizerte";
                                c9.region = "Bizerte";
                                c9.type = "Salle de sport";
                                c9.telephone = "+216 72 000 009";
                                c9.prix = 70;
                                c9.note = 4.1f;
                                c9.latitude = 37.2744;
                                c9.longitude = 9.8739;
                                c9.description = "Salle bien équipée avec cours collectifs inclus dans l'abonnement.";
                                c9.imageUrl = "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=600";
                                dao.insert(c9);

                                Centre c10 = new Centre();
                                c10.nom = "Djerba Sport Center";
                                c10.ville = "Djerba";
                                c10.region = "Djerba";
                                c10.type = "Salle de sport";
                                c10.telephone = "+216 75 000 010";
                                c10.prix = 65;
                                c10.note = 4.7f;
                                c10.latitude = 33.8075;
                                c10.longitude = 10.9980;
                                c10.description = "Centre sportif polyvalent avec vue sur la mer.";
                                c10.imageUrl = "https://images.unsplash.com/photo-1571902943202-507ec2618e8f?w=600";
                                dao.insert(c10);
                            });
                        }
                    })
                    .build();
        }
        return instance;
    }
}