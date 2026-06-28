package com.example.finaledit;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.example.finaledit.adapter.ShowNoteAdapter;
import com.example.finaledit.database.AppDatabase;
import com.example.finaledit.databinding.ActivityMainBinding;
import com.example.finaledit.ui.activity.AddNoteActivity;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    AppDatabase appDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        appDatabase = AppDatabase.getInstance(getApplicationContext());

        binding.floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(MainActivity.this, AddNoteActivity.class);
                startActivity(intent);
            }
        });

        binding.recyclerView.setAdapter(new ShowNoteAdapter(appDatabase.noteDao().getAllNote(),MainActivity.this));
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), RecyclerView.VERTICAL,false));



    }

    @Override
    protected void onResume() {
        super.onResume();
        binding.recyclerView.setAdapter(new ShowNoteAdapter(appDatabase.noteDao().getAllNote(),MainActivity.this));
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), RecyclerView.VERTICAL,false));
    }
}