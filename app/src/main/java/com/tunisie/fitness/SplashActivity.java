package com.tunisie.fitness;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Animation du logo et titre
        TextView tvTitle    = findViewById(R.id.splashTitle);
        TextView tvSubtitle = findViewById(R.id.splashSubtitle);

        Animation scaleUp = AnimationUtils.loadAnimation(this, R.anim.scale_up);
        Animation fadeIn  = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        fadeIn.setStartOffset(300);

        tvTitle.startAnimation(scaleUp);
        tvSubtitle.startAnimation(fadeIn);

        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            overridePendingTransition(R.anim.fade_in, R.anim.slide_out_left);
            finish();
        }, 2500);
    }
}