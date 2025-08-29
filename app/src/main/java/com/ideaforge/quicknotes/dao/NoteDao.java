package com.ideaforge.quicknotes.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.ideaforge.quicknotes.Entities.Note;

import java.util.List;

@Dao
public interface NoteDao {
    @Query("SELECT * FROM Note ORDER BY updatedAt DESC")
    LiveData<List<Note>> getAll();

    @Query("SELECT * FROM Note WHERE favorite = 1 ORDER BY updatedAt DESC")
    LiveData<List<Note>> getFavorites();

    @Insert
    long insert(Note n);
    @Update
    void update(Note n);
    @Delete
    void delete(Note n);
}
