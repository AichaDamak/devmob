package com.tunisie.fitness;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.textfield.TextInputEditText;
import com.tunisie.fitness.model.Centre;
import com.tunisie.fitness.viewmodel.CentreViewModel;

public class AddEditActivity extends AppCompatActivity {

    private TextInputEditText etNom, etVille, etTelephone, etAdresse;
    private TextInputEditText etFacebook, etInstagram, etSiteWeb;
    private TextInputEditText etImageUrl, etLatitude, etLongitude;
    private TextInputEditText etPrix, etDescription;
    private Spinner spinnerRegion, spinnerType;
    private RatingBar ratingBar;
    private Button btnSave;

    private CentreViewModel viewModel;
    private Centre centreExistant = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Lier les champs
        etNom         = findViewById(R.id.etNom);
        etVille       = findViewById(R.id.etVille);
        etTelephone   = findViewById(R.id.etTelephone);
        etAdresse     = findViewById(R.id.etAdresse);
        etFacebook    = findViewById(R.id.etFacebook);
        etInstagram   = findViewById(R.id.etInstagram);
        etSiteWeb     = findViewById(R.id.etSiteWeb);
        etImageUrl    = findViewById(R.id.etImageUrl);
        etLatitude    = findViewById(R.id.etLatitude);
        etLongitude   = findViewById(R.id.etLongitude);
        etImageUrl    = findViewById(R.id.etImageUrl);
        etPrix        = findViewById(R.id.etPrix);
        etDescription = findViewById(R.id.etDescription);

        spinnerRegion = findViewById(R.id.spinnerRegion);
        spinnerType   = findViewById(R.id.spinnerType);
        ratingBar     = findViewById(R.id.ratingBar);
        btnSave       = findViewById(R.id.btnSave);

        // Remplir Spinner Région
        String[] regions = {"Tunis", "Cap Bon", "Nord Est", "Sahel", "Sud Est", "Sud Ouest", "Kerkennah", "Djerba"};
        ArrayAdapter<String> adapterRegion = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, regions);
        spinnerRegion.setAdapter(adapterRegion);

        // Remplir Spinner Type
        String[] types = {"Salle de sport", "Centre de pilates", "Terrain", "Piscine", "Yoga", "CrossFit"};
        ArrayAdapter<String> adapterType = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, types);
        spinnerType.setAdapter(adapterType);

        // ViewModel
        viewModel = new ViewModelProvider(this).get(CentreViewModel.class);

        // Modifier si ID reçu
        int centreId = getIntent().getIntExtra("CENTRE_ID", -1);
        if (centreId != -1) {
            getSupportActionBar().setTitle("Modifier le centre");
            chargerCentre(centreId);
        } else {
            getSupportActionBar().setTitle("Ajouter un centre");
        }

        // ✅ Bouton Enregistrer
        btnSave.setOnClickListener(v -> enregistrer());
    }

    // Charger données si modification
    private void chargerCentre(int id) {
        viewModel.getCentreById(id).observe(this, centre -> {
            if (centre == null) return;
            centreExistant = centre;

            etNom.setText(centre.nom);
            etVille.setText(centre.ville);
            etTelephone.setText(centre.telephone);
            etAdresse.setText(centre.adresse);
            etFacebook.setText(centre.facebook);
            etInstagram.setText(centre.instagram);
            etSiteWeb.setText(centre.siteWeb);
            etImageUrl.setText(centre.imageUrl);
            etDescription.setText(centre.description);
            etPrix.setText(String.valueOf(centre.prix));
            etLatitude.setText(String.valueOf(centre.latitude));
            etLongitude.setText(String.valueOf(centre.longitude));
            etImageUrl.setText(centre.imageUrl);
            ratingBar.setRating(centre.note);
        });
    }

    // ✅ Enregistrer centre
    private void enregistrer() {

        String nom   = etNom.getText().toString().trim();
        String ville = etVille.getText().toString().trim();

        if (nom.isEmpty()) {
            etNom.setError("Le nom est obligatoire");
            return;
        }

        if (ville.isEmpty()) {
            etVille.setError("La ville est obligatoire");
            return;
        }

        Centre centre = (centreExistant != null) ? centreExistant : new Centre();

        centre.nom       = nom;
        centre.ville     = ville;
        centre.region    = spinnerRegion.getSelectedItem().toString();
        centre.type      = spinnerType.getSelectedItem().toString();
        centre.telephone = etTelephone.getText().toString().trim();
        centre.adresse   = etAdresse.getText().toString().trim();
        centre.facebook  = etFacebook.getText().toString().trim();
        centre.instagram = etInstagram.getText().toString().trim();
        centre.siteWeb   = etSiteWeb.getText().toString().trim();
        centre.imageUrl  = etImageUrl.getText().toString().trim();
        centre.description = etDescription.getText().toString().trim();
        centre.note = ratingBar.getRating();

        String prixStr = etPrix.getText().toString().trim();
        centre.prix = prixStr.isEmpty() ? 0 : Double.parseDouble(prixStr);

        String latStr = etLatitude.getText().toString().trim();
        String lngStr = etLongitude.getText().toString().trim();
        centre.latitude  = latStr.isEmpty() ? 0 : Double.parseDouble(latStr);
        centre.longitude = lngStr.isEmpty() ? 0 : Double.parseDouble(lngStr);

        if (centreExistant == null) {
            viewModel.insert(centre);
            Toast.makeText(this, "Centre ajouté !", Toast.LENGTH_SHORT).show();
        } else {
            viewModel.update(centre);
            Toast.makeText(this, "Centre modifié !", Toast.LENGTH_SHORT).show();
        }

        finish(); // Retour à la liste
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}