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
import com.example.finaledit.databinding.ActivityUpdateNoteBinding;

import java.util.Calendar;

public class UpdateNoteActivity extends AppCompatActivity {

    ActivityUpdateNoteBinding binding;
    AppDatabase appDatabase;
    String title="";
    String description="";
    String time="";
    String date="";
    int id;
    final Calendar calendar = Calendar.getInstance();
    Bundle bundle;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityUpdateNoteBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        appDatabase = AppDatabase.getInstance(getApplicationContext());

        bundle=getIntent().getExtras();
        getData();

        binding.floatingActionUpdateNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                title = binding.editTextTitle.getText().toString();
                description = binding.editTextDescription.getText().toString();

                if (!title.equals("")){
                    appDatabase.noteDao().updateNote(title,description,time,date,id);
                    Toast.makeText(UpdateNoteActivity.this, R.string.Updated,Toast.LENGTH_SHORT).show();

                }else {
                    Toast.makeText(UpdateNoteActivity.this, R.string.Add_your_title,Toast.LENGTH_SHORT).show();
                }
            }
        });

        binding.textDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int year=calendar.get(Calendar.YEAR);
                int month=calendar.get(Calendar.MONTH);
                int day=calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePickerDialog = new DatePickerDialog(UpdateNoteActivity.this, new DatePickerDialog.OnDateSetListener() {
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


                TimePickerDialog timePickerDialog = new TimePickerDialog(UpdateNoteActivity.this, new TimePickerDialog.OnTimeSetListener() {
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

    public void getData(){

        id = bundle.getInt("id");
        title = bundle.getString("title");
        description = bundle.getString("description");
        time = bundle.getString("time");
        date = bundle.getString("date");

        if (!time.equals("")){
            binding.textTime.setText(time);
        }else {
            binding.textTime.setText(R.string.add_time);
        }


        if (!date.equals("")){
            binding.textDate.setText(date);
        }else {
            binding.textDate.setText(R.string.add_date);
        }

        binding.editTextDescription.setText(description);
        binding.editTextTitle.setText(title);
    }
}