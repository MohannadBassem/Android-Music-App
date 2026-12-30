package com.example.musicalstructureappprototype2;

import android.content.Context;
import android.content.Intent;
import android.media.MediaMetadataRetriever;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class TheAdapterOfMusic extends RecyclerView.Adapter<TheAdapterOfMusic.TheHolder> {
    private final Context bContext;
    private final ArrayList<Files> bFiles;

    TheAdapterOfMusic(Context bContext, ArrayList<Files> bFiles) {
        this.bFiles = bFiles;
        this.bContext = bContext;
    }

    @NonNull
    @Override
    public TheHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(bContext).inflate(R.layout.items, parent, false);
        return new TheHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TheHolder holder, int position) {
        Files song = bFiles.get(position);
        holder.TheName_OfAlbum.setText(song.getTitle());
        byte[] image = fetchAlbumArt(song.getPath());
        if (image != null) {
            Glide.with(bContext).asBitmap().load(image).into(holder.TheImg_OfAlbum);
        } else {
            Glide.with(bContext).load(R.drawable.music).into(holder.TheImg_OfAlbum);
        }
        holder.itemView.setOnClickListener(v -> {
            int adapterPos = holder.getAdapterPosition();
            if (adapterPos == RecyclerView.NO_POSITION) {
                return;
            }
            Intent intent = new Intent(bContext, NowPlayingActivity.class);
            intent.putExtra("position", adapterPos);
            bContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return bFiles == null ? 0 : bFiles.size();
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

    public static class TheHolder extends RecyclerView.ViewHolder {
        final TextView TheName_OfAlbum;
        final ImageView TheImg_OfAlbum;

        public TheHolder(@NonNull View itemView) {
            super(itemView);
            TheName_OfAlbum = itemView.findViewById(R.id.SongBar_MusicName);
            TheImg_OfAlbum = itemView.findViewById(R.id.SongBar_MusicImg);
        }
    }
}
