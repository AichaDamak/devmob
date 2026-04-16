package com.tunisie.fitness.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.tunisie.fitness.database.AppDatabase;
import com.tunisie.fitness.database.CentreDao;
import com.tunisie.fitness.model.Centre;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CentreRepository {

    private CentreDao centreDao;
    private ExecutorService executor;

    public CentreRepository(Application app) {
        AppDatabase db = AppDatabase.getInstance(app);
        centreDao = db.centreDao();
        executor = Executors.newSingleThreadExecutor();
    }

    public void insert(Centre c) {
        executor.execute(() -> centreDao.insert(c));
    }

    public void update(Centre c) {
        executor.execute(() -> centreDao.update(c));
    }

    public void delete(Centre c) {
        executor.execute(() -> centreDao.delete(c));
    }

    public LiveData<List<Centre>> getAllCentres() {
        return centreDao.getAllCentres();
    }

    public LiveData<List<Centre>> getByRegion(String region) {
        return centreDao.getByRegion(region);
    }

    public LiveData<List<Centre>> searchByNom(String keyword) {
        return centreDao.searchByNom(keyword);
    }

    public LiveData<Centre> getCentreById(int id) {
        return centreDao.getCentreById(id);
    }
}