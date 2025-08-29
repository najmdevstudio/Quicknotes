package com.ideaforge.quicknotes.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ideaforge.quicknotes.Entities.Note;
import com.ideaforge.quicknotes.R;

import java.util.ArrayList;
import java.util.List;

public class NotesAdapter extends RecyclerView.Adapter<NotesAdapter.NoteViewHolder> {
    /**
     * The complete list of notes.  This is the source of truth for filtering
     * operations and remains unchanged until a new list is submitted.
     */
    private final List<Note> notes = new ArrayList<>();

    /**
     * The currently displayed list of notes after applying any search
     * filters.  This list is backed by {@link #notes} and should not be
     * modified directly outside of {@link #filter(CharSequence)} and
     * {@link #submitList(List)}.
     */
    private final List<Note> filtered = new ArrayList<>();

    /**
     * A callback invoked when the user taps on a note item.  May be null if no
     * click handling is required.
     */
    private final NoteClickListener clickListener;

    /**
     * Interface definition for a callback to be invoked when a note is
     * clicked in the list.
     */
    public interface NoteClickListener {
        void onNoteClicked(@NonNull Note note);
    }

    /**
     * Constructs a new adapter.  A {@link NoteClickListener} can be
     * provided to handle item click events; pass {@code null} if item clicks
     * are not needed.
     *
     * @param listener callback for note selection, or {@code null}
     */
    public NotesAdapter(NoteClickListener listener) {
        this.clickListener = listener;
    }

    /**
     * Replaces the adapter's contents with the provided list of notes.  Any
     * previously stored data and filters are cleared.  This method should be
     * called when your data source (e.g. a LiveData from Room) notifies you
     * of changes.
     *
     * @param newNotes the new list of notes to display, or {@code null} to clear
     */
    public void submitList(List<Note> newNotes) {
        notes.clear();
        filtered.clear();
        if (newNotes != null) {
            notes.addAll(newNotes);
            filtered.addAll(newNotes);
        }
        notifyDataSetChanged();
    }

    /**
     * Filters the adapter's contents based on the given query.  When the
     * query is empty or {@code null}, all notes are displayed.  Filtering
     * searches both the note's title and content fields in a case‑insensitive
     * manner.
     *
     * @param query the search text entered by the user
     */
    public void filter(CharSequence query) {
        String term = (query != null ? query.toString().trim().toLowerCase() : "");
        filtered.clear();
        if (term.isEmpty()) {
            filtered.addAll(notes);
        } else {
            for (Note note : notes) {
                String title = note.title != null ? note.title.toLowerCase() : "";
                String content = note.content != null ? note.content.toLowerCase() : "";
                if (title.contains(term) || content.contains(term)) {
                    filtered.add(note);
                }
            }
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_note, parent, false);
        return new NoteViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        final Note note = filtered.get(position);
        holder.bind(note);
        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onNoteClicked(note);
            }
        });
    }

    @Override
    public int getItemCount() {
        return filtered.size();
    }

    /**
     * View holder that binds note data to the row layout.  The layout must
     * define views with the IDs {@code note_title} and {@code note_content}
     * for this implementation to work.
     */
    static class NoteViewHolder extends RecyclerView.ViewHolder {
        private final TextView titleView;
        private final TextView contentView;

        NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            titleView = itemView.findViewById(R.id.note_title);
            contentView = itemView.findViewById(R.id.note_content);
        }

        void bind(@NonNull Note note) {
            titleView.setText(note.title);
            // Show a preview of the content (first 200 characters) to keep rows
            // concise; adjust or remove substring logic as needed.
            String content = note.content != null ? note.content : "";
            if (content.length() > 200) {
                content = content.substring(0, 200) + "…";
            }
            contentView.setText(content);
        }
    }
}
