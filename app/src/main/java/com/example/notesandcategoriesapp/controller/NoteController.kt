package com.example.notesandcategoriesapp.controller

import android.content.Context
import com.example.notesandcategoriesapp.data.AppDatabase
import com.example.notesandcategoriesapp.model.Note
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class NoteController(private val context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val dao = db.noteDao()

    fun insertNote(noteTitle: String, noteContent: String, categoryId: Long, callback: (Long) -> Unit) {
        CoroutineScope(Dispatchers.IO).launch {
            val note = Note(noteTitle = noteTitle, noteContent = noteContent, categoryId = categoryId)
            val id = dao.insertNote(note)
            withContext(Dispatchers.Main) {
                callback(id)
            }
        }
    }

    fun getNotesByCategory(categoryId: Long, callback: (List<Note>) -> Unit) {
        CoroutineScope(Dispatchers.IO).launch {
            val list = dao.getNotesByCategory(categoryId)
            withContext(Dispatchers.Main) {
                callback(list)
            }
        }
    }

    fun searchNotes(query: String, callback: (List<Note>) -> Unit) {
        val like = "%${query}%"
        CoroutineScope(Dispatchers.IO).launch {
            val list = dao.searchNotes(like)
            withContext(Dispatchers.Main) {
                callback(list)
            }
        }
    }

    fun getAllNotes(callback: (List<Note>) -> Unit) {
        CoroutineScope(Dispatchers.IO).launch {
            val list = dao.getAllNotes()
            withContext(Dispatchers.Main) {
                callback(list)
            }
        }
    }
}
