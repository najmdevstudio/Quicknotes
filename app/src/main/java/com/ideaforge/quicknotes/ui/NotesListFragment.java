package com.ideaforge.quicknotes.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textfield.TextInputEditText;
import com.ideaforge.quicknotes.R;
import com.ideaforge.quicknotes.database.AppDb;

public class NotesListFragment extends Fragment {
    private AppDb db;
    private NotesAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inf, ViewGroup parent, Bundle b) {
        View v = inf.inflate(R.layout.fragment_notes_list, parent, false);
        RecyclerView rv = v.findViewById(R.id.recycler);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new NotesAdapter();
        rv.setAdapter(adapter);

        v.findViewById(R.id.fab).setOnClickListener(x ->
                NavHostFragment.findNavController(this).navigate(R.id.action_to_editor));

        TextInputEditText search = v.findViewById(R.id.search);
        search.addTextChangedListener(new SimpleTextWatcher(text -> adapter.filter(text)));

        db = AppDb.get(requireContext());
        db.noteDao().getAll().observe(getViewLifecycleOwner(), notes -> adapter.submitList(notes));
        return v;
    }
}
