package com.example.audioplayer;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {


    ImageView imgPlay;
    MediaPlayer mediaPlayer;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        imgPlay = findViewById(R.id.imgPlay);


        imgPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (imgPlay.getTag()!=null && imgPlay.getTag().toString().contains("NOT_PLAYING")){
                    if (mediaPlayer!=null) mediaPlayer.release();
                    mediaPlayer = MediaPlayer.create(MainActivity.this, R.raw.song_1);
                    mediaPlayer.start();
                    imgPlay.setImageResource(R.drawable.stop);
                    imgPlay.setTag("Playing");


                    mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                        @Override
                        public void onCompletion(MediaPlayer mediaPlayer) {

                            imgPlay.setImageResource(R.drawable.play);
                            imgPlay.setTag("NOT_PLAYING");

                        }
                    });


                }else {


                    if (mediaPlayer!=null)mediaPlayer.release();
                    imgPlay.setImageResource(R.drawable.play);
                    imgPlay.setTag("NOT_PLAYING");


                }








            }
        });











    }
}