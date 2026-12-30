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

public class TheAdapterOfAlbum extends RecyclerView.Adapter<TheAdapterOfAlbum.TheHolder2> {
    private final Context bContext;
    private final ArrayList<Files> The_Files_Of_Album;

    public TheAdapterOfAlbum(Context bContext, ArrayList<Files> The_Files_Of_Album) {
        this.bContext = bContext;
        this.The_Files_Of_Album = The_Files_Of_Album;
    }

    @NonNull
    @Override
    public TheHolder2 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(bContext).inflate(R.layout.itemsofalbum, parent, false);
        return new TheHolder2(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TheHolder2 holder, int position) {
        Files albumItem = The_Files_Of_Album.get(position);
        holder.TheName_OfAlbum.setText(albumItem.getAlbum());
        byte[] image = fetchAlbumArt(albumItem.getPath());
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
            Intent intent = new Intent(bContext, albummusiclist.class);
            intent.putExtra("albumName", The_Files_Of_Album.get(adapterPos).getAlbum());
            bContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return The_Files_Of_Album == null ? 0 : The_Files_Of_Album.size();
    }

    public static class TheHolder2 extends RecyclerView.ViewHolder {
        final ImageView TheImg_OfAlbum;
        final TextView TheName_OfAlbum;

        public TheHolder2(@NonNull View itemView) {
            super(itemView);
            TheImg_OfAlbum = itemView.findViewById(R.id.TheImg_OfAlbum);
            TheName_OfAlbum = itemView.findViewById(R.id.TheName_OfAlbum);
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
