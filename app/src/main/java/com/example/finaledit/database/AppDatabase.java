package com.example.finaledit.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.finaledit.model.Note;

@Database(entities = {Note.class},version = 1,exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance=null;

    public abstract NoteDao noteDao();

    public static synchronized AppDatabase getInstance(Context context){

        if (instance==null){

            instance= Room.databaseBuilder(context,AppDatabase.class,"note.db")
                    .allowMainThreadQueries().build();

        }
        return instance;
    }
}
