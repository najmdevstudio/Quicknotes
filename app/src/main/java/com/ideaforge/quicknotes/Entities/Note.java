package com.ideaforge.quicknotes.Entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(indices = {@Index("notebookId")})
public class Note {
    @PrimaryKey(autoGenerate = true) public long id;
    public long notebookId;
    @NonNull
    public String title = "";
    @NonNull public String content = "";
    public long createdAt = System.currentTimeMillis();
    public long updatedAt = System.currentTimeMillis();
    public boolean favorite = false;
}
