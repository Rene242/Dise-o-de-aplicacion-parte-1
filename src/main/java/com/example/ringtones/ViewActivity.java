package com.example.ringtones;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class ViewActivity extends AppCompatActivity {

    Button play1, play2, play3, play4, play5, play6, play7, play8, play9, play10,
            blue1, blue2, blue3, blue4, blue5, blue6, blue7, blue8, blue9, blue10,
            share1, share2, share3, share4, share5, share6, share7, share8, share9, share10;

    MediaPlayer mp1, mp2, mp3, mp4, mp5, mp6, mp7, mp8, mp9, mp10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view);

        play1 = (Button)findViewById(R.id.play1);
        play2 = (Button)findViewById(R.id.play2);
        play3 = (Button)findViewById(R.id.play3);
        play4 = (Button)findViewById(R.id.play4);
        play5 = (Button)findViewById(R.id.play5);
        play6 = (Button)findViewById(R.id.play6);
        play7 = (Button)findViewById(R.id.play7);
        play8 = (Button)findViewById(R.id.play8);
        play9 = (Button)findViewById(R.id.play9);
        play10 = (Button)findViewById(R.id.play10);

        blue1 = (Button)findViewById(R.id.blue1);
        blue2 = (Button)findViewById(R.id.blue2);
        blue3 = (Button)findViewById(R.id.blue3);
        blue4 = (Button)findViewById(R.id.blue4);
        blue5 = (Button)findViewById(R.id.blue5);
        blue6 = (Button)findViewById(R.id.blue6);
        blue7 = (Button)findViewById(R.id.blue7);
        blue8 = (Button)findViewById(R.id.blue8);
        blue9 = (Button)findViewById(R.id.blue9);
        blue10 = (Button)findViewById(R.id.blue10);

        share1 = (Button)findViewById(R.id.share1);
        share2 = (Button)findViewById(R.id.share2);
        share3 = (Button)findViewById(R.id.share3);
        share4 = (Button)findViewById(R.id.share4);
        share5 = (Button)findViewById(R.id.share5);
        share6 = (Button)findViewById(R.id.share6);
        share7 = (Button)findViewById(R.id.share7);
        share8 = (Button)findViewById(R.id.share8);
        share9 = (Button)findViewById(R.id.share9);
        share10 = (Button)findViewById(R.id.share10);

        mp1 = MediaPlayer.create(this, R.raw.buenos_dias);
        mp2 = MediaPlayer.create(this, R.raw.hola_mundo);
        mp3 = MediaPlayer.create(this, R.raw.te_vas);
        mp4 = MediaPlayer.create(this, R.raw.iphone_ding);
        mp5 = MediaPlayer.create(this, R.raw.notificacion);
        mp6 = MediaPlayer.create(this, R.raw.mario);
        mp7 = MediaPlayer.create(this, R.raw.pacman);
        mp8 = MediaPlayer.create(this, R.raw.pato);
        mp9 = MediaPlayer.create(this, R.raw.coche);
        mp10 = MediaPlayer.create(this, R.raw.whatsapp);

        // MP1
        play1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mp1.isPlaying()){
                    mp1.pause();
                    Toast.makeText(ViewActivity.this, "Cancion en Pausa", Toast.LENGTH_SHORT).show();
                }else{
                    mp1.start();
                    Toast.makeText(ViewActivity.this, "Ejecutando Cancion", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // MP2
        play2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mp2.isPlaying()){
                    mp2.pause();
                    Toast.makeText(ViewActivity.this, "Cancion en Pausa", Toast.LENGTH_SHORT).show();
                }else{
                    mp2.start();
                    Toast.makeText(ViewActivity.this, "Ejecutando Cancion", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // MP3
        play3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mp3.isPlaying()){
                    mp3.pause();
                    Toast.makeText(ViewActivity.this, "Cancion en Pausa", Toast.LENGTH_SHORT).show();
                }else{
                    mp3.start();
                    Toast.makeText(ViewActivity.this, "Ejecutando Cancion", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // MP4
        play4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mp4.isPlaying()){
                    mp4.pause();
                    Toast.makeText(ViewActivity.this, "Cancion en Pausa", Toast.LENGTH_SHORT).show();
                }else{
                    mp4.start();
                    Toast.makeText(ViewActivity.this, "Ejecutando Cancion", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // MP5
        play5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mp5.isPlaying()){
                    mp5.pause();
                    Toast.makeText(ViewActivity.this, "Cancion en Pausa", Toast.LENGTH_SHORT).show();
                }else{
                    mp5.start();
                    Toast.makeText(ViewActivity.this, "Ejecutando Cancion", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // MP6
        play6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mp6.isPlaying()){
                    mp6.pause();
                    Toast.makeText(ViewActivity.this, "Cancion en Pausa", Toast.LENGTH_SHORT).show();
                }else{
                    mp6.start();
                    Toast.makeText(ViewActivity.this, "Ejecutando Cancion", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // MP7
        play7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mp7.isPlaying()){
                    mp7.pause();
                    Toast.makeText(ViewActivity.this, "Cancion en Pausa", Toast.LENGTH_SHORT).show();
                }else{
                    mp7.start();
                    Toast.makeText(ViewActivity.this, "Ejecutando Cancion", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // MP8
        play8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mp8.isPlaying()){
                    mp8.pause();
                    Toast.makeText(ViewActivity.this, "Cancion en Pausa", Toast.LENGTH_SHORT).show();
                }else{
                    mp8.start();
                    Toast.makeText(ViewActivity.this, "Ejecutando Cancion", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // MP9
        play9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mp9.isPlaying()){
                    mp9.pause();
                    Toast.makeText(ViewActivity.this, "Cancion en Pausa", Toast.LENGTH_SHORT).show();
                }else{
                    mp9.start();
                    Toast.makeText(ViewActivity.this, "Ejecutando Cancion", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // MP10
        play10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mp10.isPlaying()){
                    mp10.pause();
                    Toast.makeText(ViewActivity.this, "Cancion en Pausa", Toast.LENGTH_SHORT).show();
                }else{
                    mp10.start();
                    Toast.makeText(ViewActivity.this, "Ejecutando Cancion", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}