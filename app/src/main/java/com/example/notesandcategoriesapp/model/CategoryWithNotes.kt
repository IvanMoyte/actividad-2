package com.example.notesandcategoriesapp.model

import androidx.room.Embedded
import androidx.room.Relation

data class CategoryWithNotes(
    @Embedded val category: Category,
    @Relation(
        parentColumn = "category_id",   // ESTA ES LA CLAVE PRIMARIA DE CATEGORIES
        entityColumn = "category_id"    // ESTA ES LA FOREIGN KEY EN NOTES
    )
    val notes: List<Note>
)
