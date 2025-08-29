package com.ideaforge.quicknotes.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.textfield.TextInputEditText;
import com.ideaforge.quicknotes.Entities.Note;
import com.ideaforge.quicknotes.R;
import com.ideaforge.quicknotes.database.AppDb;

import java.util.concurrent.Executors;

public class NoteEditorFragment extends Fragment {
    private AppDb db;
    private TextInputEditText title, content;

    @Override
    public View onCreateView(LayoutInflater inf, ViewGroup parent, Bundle b) {
        View v = inf.inflate(R.layout.fragment_note_editor, parent, false);
        title = v.findViewById(R.id.title);
        content = v.findViewById(R.id.content);
        db = AppDb.get(requireContext());

        v.findViewById(R.id.save).setOnClickListener(btn -> Executors.newSingleThreadExecutor().execute(() -> {
            Note n = new Note();
            n.title = String.valueOf(title.getText());
            n.content = String.valueOf(content.getText());
            n.updatedAt = System.currentTimeMillis();
            db.noteDao().insert(n);
            requireActivity().runOnUiThread(() -> NavHostFragment.findNavController(this).navigateUp());
        }));
        return v;
    }
}
