package com.example.ringtones;

import android.os.Bundle;
import android.content.Intent;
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
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_main);


        Animation animacion1 = AnimationUtils.loadAnimation(
                this,, R.anim.desplazamiento_arribaabajo);

        Animation animacion2 = AnimationUtils.loadAnimation(
                this,
                R.anim.desplazamiento_abajoarriba);

        ImageView logoimagenview = findViewById(R.id.logoimageview);
        TextView audioTextview = findViewById(R.id.audiotextview);





    }
}
