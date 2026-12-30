package com.example.musicalstructureappprototype2;

import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

import static com.example.musicalstructureappprototype2.MainActivity.files;

public class albummusiclist extends AppCompatActivity {
    RecyclerView recyclerView;
    ImageView TheAlbumPhoto;
    String Album_Name_Getit;
    ArrayList<Files> TheAlbumSongsFiles = new ArrayList<>();
    TheAdapterOfAlbumTab theAdapterOfAlbumTab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_albummusiclist);
        recyclerView = findViewById(R.id.recyclerView);
        TheAlbumPhoto = findViewById(R.id.TheAlbumPhoto);
        Album_Name_Getit = getIntent().getStringExtra("albumName");

        if (Album_Name_Getit != null && files != null) {
            for (Files file : files) {
                if (Album_Name_Getit.equals(file.getAlbum())) {
                    TheAlbumSongsFiles.add(file);
                }
            }
        }

        byte[] image = TheAlbumSongsFiles.isEmpty()
                ? null
                : fetchAlbumArt(TheAlbumSongsFiles.get(0).getPath());

        if (image != null) {
            Glide.with(this).load(image).into(TheAlbumPhoto);
        } else {
            Glide.with(this).load(R.drawable.music).into(TheAlbumPhoto);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!TheAlbumSongsFiles.isEmpty()) {
            theAdapterOfAlbumTab = new TheAdapterOfAlbumTab(this, TheAlbumSongsFiles);
            recyclerView.setAdapter(theAdapterOfAlbumTab);
            recyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.VERTICAL, false));
        }
    }

    private byte[] fetchAlbumArt(String path) {
        if (path == null) {
            return null;
        }
        MediaMetadataRetriever retriever = new MediaMetadataRetriever();
        try {
            retriever.setDataSource(path);
            return retriever.getEmbeddedPicture();
        } catch (RuntimeException e) {
            return null;
        } finally {
            try {
                retriever.release();
            } catch (Exception ignored) {
            }
        }
    }
}
