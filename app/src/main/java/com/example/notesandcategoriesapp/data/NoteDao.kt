package com.example.notesandcategoriesapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.notesandcategoriesapp.model.Note

@Dao
interface NoteDao {
    @Insert
    suspend fun insertNote(note: Note): Long

    @Query("SELECT * FROM notes WHERE category_id = :categoryId ORDER BY created_at DESC")
    suspend fun getNotesByCategory(categoryId: Long): List<Note>

    @Query("SELECT * FROM notes WHERE note_title LIKE :search OR note_content LIKE :search ORDER BY created_at DESC")
    suspend fun searchNotes(search: String): List<Note>

    @Query("SELECT * FROM notes ORDER BY created_at DESC")
    suspend fun getAllNotes(): List<Note>
}
