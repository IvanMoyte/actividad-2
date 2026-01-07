package com.example.notesandcategoriesapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notesandcategoriesapp.controller.CategoryController
import com.example.notesandcategoriesapp.controller.NoteController
import com.example.notesandcategoriesapp.view.adapters.CategoryAdapter
import com.example.notesandcategoriesapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var categoryController: CategoryController
    private lateinit var noteController: NoteController
    private lateinit var categoryAdapter: CategoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        categoryController = CategoryController(this)
        noteController = NoteController(this)

        categoryAdapter = CategoryAdapter(emptyList())
        binding.rvCategories.layoutManager = LinearLayoutManager(this)
        binding.rvCategories.adapter = categoryAdapter

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, AddEditActivity::class.java))
        }

        binding.swipeRefresh.setOnRefreshListener {
            loadCategories()
        }

        loadCategories()
    }

    override fun onResume() {
        super.onResume()
        loadCategories()
    }

    private fun loadCategories() {
        binding.swipeRefresh.isRefreshing = true
        categoryController.getCategoriesWithNotes { list ->
            categoryAdapter.update(list)
            binding.swipeRefresh.isRefreshing = false
            if (list.isEmpty()) {
                Toast.makeText(this, "No categories yet. Add one!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
