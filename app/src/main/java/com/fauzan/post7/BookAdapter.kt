package com.fauzan.post7

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.fauzan.post7.databinding.ItemBookBinding

class BookAdapter(
    private val listBook: List<Book>,
    private val onClick: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    inner class BookViewHolder(val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = listBook[position]
        with(holder.binding) {
            txtTitle.text = book.title
            txtRelease.text = book.releaseDate

            Glide.with(imgBook.context)
                .load(book.cover)
                .into(imgBook)

            root.setOnClickListener { onClick(book) }
        }
    }

    override fun getItemCount(): Int = listBook.size
}