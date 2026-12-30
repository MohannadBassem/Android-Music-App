package com.example.musicalstructureappprototype2;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    public static final int Code_Request = 1;
    static ArrayList<Files> files = new ArrayList<>();
    static boolean shuffleBoolean = false;
    static boolean repeatBoolean = false;
    static ArrayList<Files> MusicDuplicateFilter = new ArrayList<>();

    private String getRequiredAudioPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return Manifest.permission.READ_MEDIA_AUDIO;
        }
        return Manifest.permission.READ_EXTERNAL_STORAGE;
    }

    public static ArrayList<Files> FetchTheSongs(Context context) {
        ArrayList<String> duplicateDetector = new ArrayList<>();
        ArrayList<Files> mediaList = new ArrayList<>();
        MusicDuplicateFilter.clear();

        Uri uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        String[] projection = {
                MediaStore.Audio.Media.DURATION,
                MediaStore.Audio.Media.ALBUM,
                MediaStore.Audio.Media.TITLE,
                MediaStore.Audio.Media.ARTIST,
                MediaStore.Audio.Media.DATA
        };

        try (Cursor cursor = context.getContentResolver().query(uri, projection, null, null, null)) {
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    String duration = cursor.getString(0);
                    String album = cursor.getString(1);
                    String title = cursor.getString(2);
                    String artist = cursor.getString(3);
                    String path = cursor.getString(4);
                    if (path == null) {
                        continue;
                    }
                    Files track = new Files(
                            artist != null ? artist : "Unknown Artist",
                            album != null ? album : "Unknown Album",
                            duration != null ? duration : "0",
                            path,
                            title != null ? title : "Unknown Title"
                    );
                    mediaList.add(track);
                    if (!duplicateDetector.contains(track.getAlbum())) {
                        MusicDuplicateFilter.add(track);
                        duplicateDetector.add(track.getAlbum());
                    }
                }
            }
        }
        return mediaList;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        requestAudioPermission();
    }

    private void requestAudioPermission() {
        String permission = getRequiredAudioPermission();
        if (ContextCompat.checkSelfPermission(getApplicationContext(), permission)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{permission}, Code_Request);
        } else {
            files = FetchTheSongs(this);
            ViewPager_Initial();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == Code_Request) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                files = FetchTheSongs(this);
                ViewPager_Initial();
            } else {
                Toast.makeText(
                        this,
                        "Audio permission is required to display your music library.",
                        Toast.LENGTH_LONG
                ).show();
            }
        }
    }

    private void ViewPager_Initial() {
        ViewPager viewPager = findViewById(R.id.ThePageViewer);
        TabLayout tabLayout = findViewById(R.id.Upper_Layout_Tab);
        ViewPagerAdapter viewPagerAdapter = new ViewPagerAdapter(getSupportFragmentManager());
        viewPagerAdapter.addFragments(new FragmentSong(), "Songs");
        viewPagerAdapter.addFragments(new FragmentAlbum(), "Albums");
        viewPager.setAdapter(viewPagerAdapter);
        tabLayout.setupWithViewPager(viewPager);
    }

    public static class ViewPagerAdapter extends FragmentPagerAdapter {
        private final ArrayList<Fragment> fragments = new ArrayList<>();
        private final ArrayList<String> titles = new ArrayList<>();

        public ViewPagerAdapter(@NonNull FragmentManager fm) {
            super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
        }

        void addFragments(Fragment fragment, String title) {
            fragments.add(fragment);
            titles.add(title);
        }

        @NonNull
        @Override
        public Fragment getItem(int position) {
            return fragments.get(position);
        }

        @Override
        public int getCount() {
            return fragments.size();
        }

        @Nullable
        @Override
        public CharSequence getPageTitle(int position) {
            return titles.get(position);
        }
    }
}
