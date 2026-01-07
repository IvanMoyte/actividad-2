package com.example.notesandcategoriesapp.controller

import android.content.Context
import com.example.notesandcategoriesapp.data.AppDatabase
import com.example.notesandcategoriesapp.model.Category
import com.example.notesandcategoriesapp.model.CategoryWithNotes
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CategoryController(private val context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val dao = db.categoryDao()

    fun insertCategory(categoryName: String, callback: (Long) -> Unit) {
        CoroutineScope(Dispatchers.IO).launch {
            val id = dao.insertCategory(Category(categoryName = categoryName))
            withContext(Dispatchers.Main) {
                callback(id)
            }
        }
    }

    fun getCategoriesWithNotes(callback: (List<CategoryWithNotes>) -> Unit) {
        CoroutineScope(Dispatchers.IO).launch {
            val list = dao.getCategoriesWithNotes()
            withContext(Dispatchers.Main) {
                callback(list)
            }
        }
    }

    fun getAllCategories(callback: (List<Category>) -> Unit) {
        CoroutineScope(Dispatchers.IO).launch {
            val list = dao.getAllCategories()
            withContext(Dispatchers.Main) {
                callback(list)
            }
        }
    }
}
