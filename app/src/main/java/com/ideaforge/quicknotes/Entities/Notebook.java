package com.ideaforge.quicknotes.Entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity
public class Notebook {
    @PrimaryKey(autoGenerate = true) public long id;
    @NonNull
    public String name = "";
}
