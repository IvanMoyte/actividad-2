package com.example.notesandcategoriesapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.example.notesandcategoriesapp.model.Category
import com.example.notesandcategoriesapp.model.CategoryWithNotes

@Dao
interface CategoryDao {
    @Insert
    suspend fun insertCategory(category: Category): Long

    @Query("SELECT * FROM categories ORDER BY category_name ASC")
    suspend fun getAllCategories(): List<Category>

    @Transaction
    @Query("SELECT * FROM categories ORDER BY category_name ASC")
    suspend fun getCategoriesWithNotes(): List<CategoryWithNotes>
}
