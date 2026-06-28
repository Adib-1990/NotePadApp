package com.example.finaledit.ui.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import android.widget.TimePicker;
import android.widget.Toast;

import com.example.finaledit.R;
import com.example.finaledit.database.AppDatabase;
import com.example.finaledit.databinding.ActivityAddNoteBinding;
import com.example.finaledit.model.Note;

import java.util.Calendar;

public class AddNoteActivity extends AppCompatActivity {

    ActivityAddNoteBinding binding;
    AppDatabase appDatabase;
    final Calendar calendar=Calendar.getInstance();
    String date = "";
    String time = "";



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityAddNoteBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        appDatabase=AppDatabase.getInstance(getApplicationContext());

        binding.floatingActionAddNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Note note = new Note();
                String title = binding.editTextTitle.getText().toString();
                note.setTitle(title);
                String description = binding.editTextDescription.getText().toString();
                note.setDescription(description);
                note.setTime(time);
                note.setDate(date);

                if (!title.equals("")){

                    long result = appDatabase.noteDao().insertAddNote(note);

                    if (result>0){
                        Toast.makeText(AddNoteActivity.this, R.string.add, Toast.LENGTH_SHORT).show();
                    }

                }else {

                    Toast.makeText(AddNoteActivity.this,R.string.Add_your_title, Toast.LENGTH_SHORT).show();

                }

            }
        });

        binding.textDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int year=calendar.get(Calendar.YEAR);
                int month=calendar.get(Calendar.MONTH);
                int day=calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePickerDialog = new DatePickerDialog(AddNoteActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker datePicker, int i, int i1, int i2) {

                        String dateSelected = i + "/" + i1 + "/" + i2;
                        binding.textDate.setText(dateSelected);
                        date = dateSelected;

                    }
                },year,month,day);

                datePickerDialog.show();
            }
        });

        binding.textTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int hour=calendar.get(Calendar.HOUR_OF_DAY);
                int minute=calendar.get(Calendar.MINUTE);


                TimePickerDialog timePickerDialog = new TimePickerDialog(AddNoteActivity.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker timePicker, int i, int i1) {

                        String timeSelected = i + ":" + i1;
                        binding.textTime.setText(timeSelected);
                        time = timeSelected;


                    }
                },hour,minute,true);

                timePickerDialog.show();

            }
        });


    }
}