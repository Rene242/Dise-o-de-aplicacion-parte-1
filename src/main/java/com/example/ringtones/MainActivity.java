package com.example.ringtones;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN
        );

        setContentView(R.layout.activity_main);

        // Cargar las animaciones
        Animation animacion1 = AnimationUtils.loadAnimation(
                this, R.anim.desplazamiento_arribaabajo);

        Animation animacion2 = AnimationUtils.loadAnimation(
                this, R.anim.desplazamiento_abajoarriba);

        // Obtener los elementos de la pantalla
        ImageView logoimagenview = findViewById(R.id.logoimageview);
        TextView audioTextview = findViewById(R.id.audiotextview);

        // Aplicar las animaciones
        audioTextview.startAnimation(animacion1);
        logoimagenview.startAnimation(animacion2);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(MainActivity.this, ViewActivity.class);
                startActivity(intent);
                finish();

            }
        },6000);
    }
}