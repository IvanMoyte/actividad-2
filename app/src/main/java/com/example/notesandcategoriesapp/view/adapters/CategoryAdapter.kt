package com.example.notesandcategoriesapp.view.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.notesandcategoriesapp.R
import com.example.notesandcategoriesapp.model.CategoryWithNotes

class CategoryAdapter(private var categoriesWithNotes: List<CategoryWithNotes>) :
    RecyclerView.Adapter<CategoryAdapter.CategoryVH>() {

    class CategoryVH(view: View) : RecyclerView.ViewHolder(view) {
        val tvCategoryName: TextView = view.findViewById(R.id.tvCategoryName)
        val rvNotes: RecyclerView = view.findViewById(R.id.rvNotes)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryVH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_category, parent, false)
        return CategoryVH(v)
    }

    override fun onBindViewHolder(holder: CategoryVH, position: Int) {
        val catWithNotes = categoriesWithNotes[position]
        holder.tvCategoryName.text = catWithNotes.category.categoryName

        val noteAdapter = NoteAdapter(catWithNotes.notes)
        holder.rvNotes.layoutManager = LinearLayoutManager(holder.itemView.context)
        holder.rvNotes.adapter = noteAdapter
    }

    override fun getItemCount(): Int = categoriesWithNotes.size

    fun update(newList: List<CategoryWithNotes>) {
        categoriesWithNotes = newList
        notifyDataSetChanged()
    }
}
