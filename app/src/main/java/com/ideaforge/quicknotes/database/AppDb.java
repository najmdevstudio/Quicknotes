package com.ideaforge.quicknotes.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.ideaforge.quicknotes.Entities.Note;
import com.ideaforge.quicknotes.Entities.Notebook;
import com.ideaforge.quicknotes.dao.NoteDao;

@Database(entities = {Note.class, Notebook.class}, version = 1)
public abstract class AppDb extends RoomDatabase {
    private static volatile AppDb INSTANCE;
    public abstract NoteDao noteDao();
    public static AppDb get(Context ctx){
        if (INSTANCE == null){
            synchronized (AppDb.class){
                if (INSTANCE == null){
                    INSTANCE = Room.databaseBuilder(ctx.getApplicationContext(),
                            AppDb.class, "quicknotes.db").fallbackToDestructiveMigration().build();
                }
            }
        }
        return INSTANCE;
    }
}
