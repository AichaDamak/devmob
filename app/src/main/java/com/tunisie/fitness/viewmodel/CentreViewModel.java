package com.tunisie.fitness.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.tunisie.fitness.model.Centre;
import com.tunisie.fitness.repository.CentreRepository;
import java.util.List;

public class CentreViewModel extends AndroidViewModel {

    private CentreRepository repository;
    private LiveData<List<Centre>> allCentres;

    public CentreViewModel(Application app) {
        super(app);
        repository = new CentreRepository(app);
        allCentres = repository.getAllCentres();
    }

    public void insert(Centre c)  { repository.insert(c); }
    public void update(Centre c)  { repository.update(c); }
    public void delete(Centre c)  { repository.delete(c); }

    public LiveData<List<Centre>> getAllCentres() {
        return allCentres;
    }

    public LiveData<List<Centre>> getByRegion(String region) {
        return repository.getByRegion(region);
    }

    public LiveData<List<Centre>> searchByNom(String keyword) {
        return repository.searchByNom(keyword);
    }

    public LiveData<Centre> getCentreById(int id) {
        return repository.getCentreById(id);
    }
}