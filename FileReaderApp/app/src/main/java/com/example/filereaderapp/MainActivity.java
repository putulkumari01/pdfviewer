package com.example.filereaderapp;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Permission mangna (Android 11 aur upar ke liye)
        checkStoragePermissions();

        // 2. Click Listeners set karna (IDs wahi hain jo activity_main.xml mein di thi)

        // PDF Icon Click
        findViewById(R.id.click_pdf).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openFileListActivity("pdf");
            }
        });

        // Word Icon Click
        findViewById(R.id.click_word).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openFileListActivity("word");
            }
        });

        // PPT Icon Click
        findViewById(R.id.click_ppt).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openFileListActivity("ppt");
            }
        });

        // XLS (Excel) Icon Click
        findViewById(R.id.click_xls).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openFileListActivity("xls");
            }
        });
    }

    // Agli screen kholne ka function aur batana ki kya filter karna hai
    private void openFileListActivity(String type) {
        Intent intent = new Intent(MainActivity.this, FileListActivity.class);
        intent.putExtra("FILE_TYPE", type);
        startActivity(intent);
    }

    // Permission check karne ka function
    private void checkStoragePermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            // Android 11+ ke liye 'All Files Access' permission
            if (!Environment.isExternalStorageManager()) {
                try {
                    Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
                    Uri uri = Uri.fromParts("package", getPackageName(), null);
                    intent.setData(uri);
                    startActivity(intent);
                } catch (Exception e) {
                    Intent intent = new Intent();
                    intent.setAction(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                    startActivity(intent);
                }
            }
        } else {
            // Purane Android (10 aur niche) ke liye normal permission
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 100);
            }
        }
    }

    // Permission popup ka result handle karna
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 100) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Permission Granted!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Permission Denied! Files won't show.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}