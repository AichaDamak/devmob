package com.tunisie.fitness;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.tunisie.fitness.adapter.CentreAdapter;
import com.tunisie.fitness.viewmodel.CentreViewModel;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private CentreViewModel viewModel;
    private CentreAdapter adapter;
    private ChipGroup chipGroupRegion;
    private UserManager userManager;

    // Garde en mémoire la région sélectionnée
    private String regionSelectionnee = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        userManager = new UserManager(this);

        // RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new CentreAdapter(new ArrayList<>(), centre -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("CENTRE_ID", centre.id);
            startActivity(intent);
        });

        recyclerView.setAdapter(adapter);

        // ViewModel
        viewModel = new ViewModelProvider(this).get(CentreViewModel.class);

        // Chargement initial
        viewModel.getAllCentres().observe(this, centres -> adapter.setCentres(centres));

        // FAB Ajouter
        findViewById(R.id.fab).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddEditActivity.class))
        );

        // ── SearchView ────────────────────────────────────────────────────────
        SearchView searchView = findViewById(R.id.searchView);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (newText == null || newText.trim().isEmpty()) {
                    // Pas de recherche → afficher selon la région sélectionnée
                    appliquerFiltreRegion(regionSelectionnee);
                } else {
                    // Recherche par nom (ignore le filtre région)
                    viewModel.searchByNom(newText.trim())
                            .observe(MainActivity.this, centres -> adapter.setCentres(centres));
                }
                return true;
            }
        });

        // ── ChipGroup Région ──────────────────────────────────────────────────
        chipGroupRegion = findViewById(R.id.chipGroupRegion);
        chipGroupRegion.setOnCheckedChangeListener((group, checkedId) -> {
            // Réinitialise la recherche si on change de région
            searchView.setQuery("", false);
            searchView.clearFocus();

            if (checkedId == R.id.chipToutes) {
                regionSelectionnee = null;
            } else if (checkedId == R.id.chipTunis) {
                regionSelectionnee = "Tunis";
            } else if (checkedId == R.id.chipSahel) {
                regionSelectionnee = "Sahel";
            } else if (checkedId == R.id.chipCapBon) {
                regionSelectionnee = "Cap Bon";
            } else if (checkedId == R.id.chipDjerba) {
                regionSelectionnee = "Djerba";
            } else if (checkedId == R.id.chipSfax) {
                regionSelectionnee = "Sfax";
            } else if (checkedId == R.id.chipBizerte) {
                regionSelectionnee = "Bizerte";
            }

            appliquerFiltreRegion(regionSelectionnee);
        });
    }

    // Méthode centralisée pour appliquer le filtre région
    private void appliquerFiltreRegion(String region) {
        if (region == null) {
            viewModel.getAllCentres().observe(this, centres -> adapter.setCentres(centres));
        } else {
            viewModel.getByRegion(region).observe(this, centres -> adapter.setCentres(centres));
        }
    }

    // ── Menu déconnexion ──────────────────────────────────────────────────────

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {
            new AlertDialog.Builder(this)
                    .setTitle("Déconnexion")
                    .setMessage("Veux-tu vraiment te déconnecter ?")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        userManager.logout(this);
                        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    })
                    .setNegativeButton("Annuler", null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}