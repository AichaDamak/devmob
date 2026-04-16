package com.tunisie.fitness;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.tunisie.fitness.model.Centre;
import com.tunisie.fitness.viewmodel.CentreViewModel;

public class DetailActivity extends AppCompatActivity {

    private ImageView imgDetail;
    private TextView tvNom, tvType, tvVille, tvAdresse, tvPrix, tvDescription;
    private RatingBar ratingBar;
    private Button btnTelephone, btnFacebook, btnInstagram, btnSiteWeb, btnItineraire;
    private Centre centreActuel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        int centreId = getIntent().getIntExtra("CENTRE_ID", -1);

        if (centreId == -1) {
            Toast.makeText(this, "Erreur : centre introuvable", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        imgDetail     = findViewById(R.id.imgDetail);
        tvNom         = findViewById(R.id.tvNomDetail);
        tvType        = findViewById(R.id.tvTypeDetail);
        tvVille       = findViewById(R.id.tvVilleDetail);
        tvAdresse     = findViewById(R.id.tvAdresseDetail);
        tvPrix        = findViewById(R.id.tvPrixDetail);
        tvDescription = findViewById(R.id.tvDescriptionDetail);
        ratingBar     = findViewById(R.id.ratingBarDetail);
        btnTelephone  = findViewById(R.id.btnTelephone);
        btnFacebook   = findViewById(R.id.btnFacebook);
        btnInstagram  = findViewById(R.id.btnInstagram);
        btnSiteWeb    = findViewById(R.id.btnSiteWeb);
        btnItineraire = findViewById(R.id.btnItineraire);

        CentreViewModel viewModel = new ViewModelProvider(this).get(CentreViewModel.class);

        viewModel.getCentreById(centreId).observe(this, centre -> {
            if (centre == null) {
                Toast.makeText(this, "Centre introuvable", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }

            centreActuel = centre;

            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(centre.nom);
            }

            tvNom.setText(centre.nom);
            tvType.setText(centre.type);
            tvVille.setText(centre.ville + " — " + centre.region);
            tvAdresse.setText(centre.adresse != null ? centre.adresse : "Adresse non renseignée");
            tvPrix.setText(centre.prix > 0 ? centre.prix + " TND / mois" : "Prix non renseigné");
            tvDescription.setText(centre.description != null ? centre.description : "Aucune description disponible.");
            ratingBar.setRating(centre.note);

            Glide.with(this)
                    .load(centre.imageUrl)
                    .placeholder(R.drawable.ic_placeholder)
                    .error(R.drawable.ic_placeholder)
                    .centerCrop()
                    .into(imgDetail);

            configurerBoutons(centre);
        });
    }

    private void configurerBoutons(Centre centre) {

        btnTelephone.setOnClickListener(v -> {
            if (centre.telephone != null && !centre.telephone.isEmpty()) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + centre.telephone));
                startActivity(intent);
            } else {
                Toast.makeText(this, "Numéro non disponible", Toast.LENGTH_SHORT).show();
            }
        });

        btnFacebook.setOnClickListener(v -> ouvrirLien(centre.facebook, "Page Facebook non disponible"));
        btnInstagram.setOnClickListener(v -> ouvrirLien(centre.instagram, "Instagram non disponible"));
        btnSiteWeb.setOnClickListener(v -> ouvrirLien(centre.siteWeb, "Site web non disponible"));

        btnItineraire.setOnClickListener(v -> {
            if (centre.latitude != 0 && centre.longitude != 0) {
                Uri geoUri = Uri.parse(
                        "geo:" + centre.latitude + "," + centre.longitude +
                                "?q=" + centre.latitude + "," + centre.longitude +
                                "(" + Uri.encode(centre.nom) + ")"
                );
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, geoUri);

                if (mapIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(mapIntent);
                } else {
                    Uri webUri = Uri.parse(
                            "https://maps.google.com/maps?q=" +
                                    centre.latitude + "," + centre.longitude
                    );
                    startActivity(new Intent(Intent.ACTION_VIEW, webUri));
                }
            } else {
                Toast.makeText(this, "Localisation non disponible", Toast.LENGTH_SHORT).show();
            }
        });

        btnFacebook.setVisibility(
                (centre.facebook != null && !centre.facebook.isEmpty()) ? View.VISIBLE : View.GONE);
        btnInstagram.setVisibility(
                (centre.instagram != null && !centre.instagram.isEmpty()) ? View.VISIBLE : View.GONE);
        btnSiteWeb.setVisibility(
                (centre.siteWeb != null && !centre.siteWeb.isEmpty()) ? View.VISIBLE : View.GONE);
        btnTelephone.setVisibility(
                (centre.telephone != null && !centre.telephone.isEmpty()) ? View.VISIBLE : View.GONE);
    }

    private void ouvrirLien(String url, String messageErreur) {
        if (url != null && !url.isEmpty()) {
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://" + url;
            }
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_SHORT).show();
        }
    }

    // ✅ Bouton ← en haut à gauche
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // ✅ Bouton retour physique Android (bas de l'écran)
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}