package com.example.finaledit.database;


import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.finaledit.model.Note;

import java.util.List;

@Dao
public interface NoteDao {

    @Insert
    Long insertAddNote(Note note);

    @Query("select * from tbl_note")
    List<Note> getAllNote();

    @Delete
    void delete(Note note);

    @Query("update tbl_note set title=:title,description=:description,time=:time,date=:date where id=:id")
    void updateNote(String title, String description, String time, String date, int id);

}
