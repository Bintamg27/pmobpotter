package com.example.potter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.potter.databinding.ItemBookBinding

class BookAdapter(
    private var list: List<Book>
) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemBookBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {
            binding.txtTitle.text = book.title ?: "Unknown Title"
            binding.txtRelease.text = book.releaseDate ?: ""

            val coverUrl = book.cover
            Glide.with(binding.imgCover.context)
                .load(coverUrl)
                .centerCrop()
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_foreground)
                .into(binding.imgCover)

            binding.root.setOnClickListener {
                val context = binding.root.context
                val intent = Intent(context, DetailActivity::class.java).apply {
                    putExtra(DetailActivity.EXTRA_TITLE, book.title)
                    putExtra(DetailActivity.EXTRA_RELEASE_DATE, book.releaseDate)
                    putExtra(DetailActivity.EXTRA_DESCRIPTION, book.description)
                    putExtra(DetailActivity.EXTRA_COVER_URL, book.cover)
                    putExtra(DetailActivity.EXTRA_PAGES, book.pages ?: 0)
                }
                context.startActivity(intent)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size

    fun updateData(newList: List<Book>) {
        this.list = newList
        notifyDataSetChanged()
    }
}
