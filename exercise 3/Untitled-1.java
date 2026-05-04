activity_main.xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#121212"
    android:padding="20dp">

    <ImageView
        android:id="@+id/albumImage"
        android:layout_width="250dp"
        android:layout_height="250dp"
        android:layout_centerHorizontal="true"
        android:src="@drawable/album"
        android:layout_marginTop="40dp"/>

    <TextView
        android:id="@+id/songTitle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Song Title"
        android:textColor="#FFFFFF"
        android:textSize="22sp"
        android:textStyle="bold"
        android:layout_below="@id/albumImage"
        android:layout_centerHorizontal="true"
        android:layout_marginTop="30dp"/>

    <LinearLayout
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_below="@id/songTitle"
        android:layout_centerHorizontal="true"
        android:layout_marginTop="40dp"
        android:orientation="horizontal">

        <Button
            android:id="@+id/btnPrev"
            android:layout_width="70dp"
            android:layout_height="60dp"
            android:text="⏮"
            />

        <Button
            android:id="@+id/btnPlay"
            android:layout_width="80dp"
            android:layout_height="80dp"
            android:text="▶"
            android:textSize="26sp"
            android:layout_marginLeft="20dp"
            android:layout_marginRight="20dp"/>

        <Button
            android:id="@+id/btnNext"
            android:layout_width="60dp"
            android:layout_height="60dp"
            android:text="⏭"
            android:textSize="22sp"/>
    </LinearLayout>

</RelativeLayout>
MainActivity.java
package com.example.music;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    Button btnPlay, btnNext, btnPrev;
    TextView songTitle;
    MediaPlayer mediaPlayer;
    int currentSong = 0;
    int[] songs = {R.raw.song1, R.raw.song2};
    String[] songNames = {"Song 1", "Song 2"};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnPlay = findViewById(R.id.btnPlay);
        btnNext = findViewById(R.id.btnNext);
        btnPrev = findViewById(R.id.btnPrev);
        songTitle = findViewById(R.id.songTitle);
        mediaPlayer = MediaPlayer.create(this, songs[currentSong]);
        songTitle.setText(songNames[currentSong]);
        btnPlay.setOnClickListener(v -> {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
                btnPlay.setText("▶");
            } else {
                mediaPlayer.start();
                btnPlay.setText("⏸");
            }
        });
        btnNext.setOnClickListener(v -> {
            mediaPlayer.stop();
            mediaPlayer.release();
            currentSong = (currentSong + 1) % songs.length;
            mediaPlayer = MediaPlayer.create(this, songs[currentSong]);
            songTitle.setText(songNames[currentSong]);
            mediaPlayer.start();
            btnPlay.setText("⏸");
        });
        btnPrev.setOnClickListener(v -> {
            mediaPlayer.stop();
            mediaPlayer.release();
            currentSong = (currentSong - 1 + songs.length) % songs.length;
            mediaPlayer = MediaPlayer.create(this, songs[currentSong]);
            songTitle.setText(songNames[currentSong]);
            mediaPlayer.start();
            btnPlay.setText("⏸");
        });
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
    }
}
