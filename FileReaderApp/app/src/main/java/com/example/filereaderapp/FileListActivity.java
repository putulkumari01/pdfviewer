package com.example.filereaderapp;

import android.os.Bundle;
import android.os.Environment;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;

public class FileListActivity extends AppCompatActivity {

    RecyclerView rvFiles;
    TextView tvTitle;
    String fileType;
    ArrayList<File> list = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_file_list);

        rvFiles = findViewById(R.id.rv_files);
        tvTitle = findViewById(R.id.tv_title);

        // 1. Pata karo ki user ne kis par click kiya hai (PDF, Word etc)
        fileType = getIntent().getStringExtra("FILE_TYPE");

        // 2. Title set karo
        if (fileType.equals("pdf")) tvTitle.setText("PDF Files");
        else if (fileType.equals("word")) tvTitle.setText("Word Files");
        else if (fileType.equals("ppt")) tvTitle.setText("PPT Files");
        else if (fileType.equals("xls")) tvTitle.setText("Excel Files");

        // 3. Files dhoondhna shuru karo
        getFiles(Environment.getExternalStorageDirectory());

        // 4. List ko screen par dikhao
        rvFiles.setLayoutManager(new LinearLayoutManager(this));
        rvFiles.setAdapter(new FileAdapter(list, this));
    }

    // Storage scan karne ka function
    public void getFiles(File dir) {
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    getFiles(file); // Folder ke andar jao
                } else {
                    // Check karo ki wahi file hai jo user ne mangi hai
                    if (fileType.equals("pdf") && file.getName().endsWith(".pdf")) {
                        list.add(file);
                    } else if (fileType.equals("word") && (file.getName().endsWith(".doc") || file.getName().endsWith(".docx"))) {
                        list.add(file);
                    } else if (fileType.equals("ppt") && (file.getName().endsWith(".ppt") || file.getName().endsWith(".pptx"))) {
                        list.add(file);
                    } else if (fileType.equals("xls") && (file.getName().endsWith(".xls") || file.getName().endsWith(".xlsx"))) {
                        list.add(file);
                    }
                }
            }
        }
    }
}