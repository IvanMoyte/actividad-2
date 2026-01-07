package com.example.notesandcategoriesapp.view.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.notesandcategoriesapp.R
import com.example.notesandcategoriesapp.model.Note


class NoteAdapter(private var notes: List<Note>) : RecyclerView.Adapter<NoteAdapter.NoteVH>() {

    class NoteVH(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvNoteTitle)
        val tvContent: TextView = view.findViewById(R.id.tvNoteContent)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteVH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_note, parent, false)
        return NoteVH(v)
    }

    override fun onBindViewHolder(holder: NoteVH, position: Int) {
        val note = notes[position]
        holder.tvTitle.text = note.noteTitle
        holder.tvContent.text = note.noteContent
    }

    override fun getItemCount(): Int = notes.size

    fun update(newNotes: List<Note>) {
        notes = newNotes
        notifyDataSetChanged()
    }
}
