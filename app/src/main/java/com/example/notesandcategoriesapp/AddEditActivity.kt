package com.example.notesandcategoriesapp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.notesandcategoriesapp.controller.CategoryController
import com.example.notesandcategoriesapp.controller.NoteController
import com.example.notesandcategoriesapp.databinding.ActivityAddEditBinding
import com.example.notesandcategoriesapp.model.Category

class AddEditActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditBinding
    private lateinit var categoryController: CategoryController
    private lateinit var noteController: NoteController
    private var categories: List<Category> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditBinding.inflate(layoutInflater)
        setContentView(binding.root)

        categoryController = CategoryController(this)
        noteController = NoteController(this)

        // BOTÓN REGRESAR
        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnAddCategory.setOnClickListener {
            val name = binding.etCategoryName.text.toString().trim()
            if (name.isNotEmpty()) {
                categoryController.insertCategory(name) { id ->
                    Toast.makeText(this, "Category added", Toast.LENGTH_SHORT).show()
                    loadCategoriesIntoSpinner()
                }
            }
        }

    binding.btnAddNote.setOnClickListener {
            val title = binding.etNoteTitle.text.toString().trim()
            val content = binding.etNoteContent.text.toString().trim()
            val pos = binding.spinnerCategories.selectedItemPosition
            if (pos >= 0 && pos < categories.size) {
                val catId = categories[pos].categoryId
                if (title.isNotEmpty() && content.isNotEmpty()) {
                    noteController.insertNote(title, content, catId) { id ->
                        Toast.makeText(this, "Note added", Toast.LENGTH_SHORT).show()

                        binding.etNoteTitle.text?.clear()
                        binding.etNoteContent.text?.clear()
                    }
                } else {
                    Toast.makeText(this, "Fill title and content", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please create/select a category first", Toast.LENGTH_SHORT).show()
            }
        }

        loadCategoriesIntoSpinner()
    }

    private fun loadCategoriesIntoSpinner() {
        categoryController.getAllCategories { list ->
            categories = list
            val names = categories.map { it.categoryName }
            val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, names)
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spinnerCategories.adapter = adapter
            binding.spinnerCategories.prompt = "Select Category"

            val hasCategories = names.isNotEmpty()
            binding.etNoteTitle.isEnabled = hasCategories
            binding.etNoteContent.isEnabled = hasCategories
            binding.btnAddNote.isEnabled = hasCategories
            binding.spinnerCategories.isEnabled = hasCategories
        }
    }
}
