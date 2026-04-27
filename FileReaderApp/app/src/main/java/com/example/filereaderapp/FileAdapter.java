package com.example.filereaderapp;

import android.content.Context;
import android.text.format.Formatter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class FileAdapter extends RecyclerView.Adapter<FileAdapter.ViewHolder> {

    private ArrayList<File> list;
    private Context context;

    // Constructor
    public FileAdapter(ArrayList<File> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Yahan item_file.xml ko link kiya gaya hai
        View view = LayoutInflater.from(context).inflate(R.layout.item_file, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        File file = list.get(position);

        // 1. File ka naam dikhana
        holder.tvName.setText(file.getName());

        // 2. File ka size aur date format karke dikhana
        String size = Formatter.formatShortFileSize(context, file.length());
        String date = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date(file.lastModified()));
        holder.tvDetail.setText(date + " • " + size);

        // 3. File extension ke hisaab se ICON set karna
        String name = file.getName().toLowerCase();

        if (name.endsWith(".pdf")) {
            holder.imgIcon.setImageResource(R.drawable.ic_pdf);
        } else if (name.endsWith(".doc") || name.endsWith(".docx")) {
            holder.imgIcon.setImageResource(R.drawable.ic_word);
        } else if (name.endsWith(".xls") || name.endsWith(".xlsx")) {
            holder.imgIcon.setImageResource(R.drawable.ic_excel);
        } else if (name.endsWith(".ppt") || name.endsWith(".pptx")) {
            holder.imgIcon.setImageResource(R.drawable.ic_ppt);
        } else {
            // Default icon agar file type samajh na aaye
            holder.imgIcon.setImageResource(android.R.drawable.ic_menu_save);
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    // ViewHolder class jo UI components ko hold karti hai
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDetail;
        ImageView imgIcon;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvDetail = itemView.findViewById(R.id.tv_detail);
            imgIcon = itemView.findViewById(R.id.img_icon);
        }
    }
}