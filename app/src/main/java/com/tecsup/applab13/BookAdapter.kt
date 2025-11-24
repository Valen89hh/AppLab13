package com.tecsup.applab13

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.tecsup.applab13.model.Book

class BookAdapter(private val list: List<Book>) :
    RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    inner class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val img = itemView.findViewById<ImageView>(R.id.imgBook)
        val title = itemView.findViewById<TextView>(R.id.txtTitle)
        val description = itemView.findViewById<TextView>(R.id.txtDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return BookViewHolder(v)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val item = list[position]

        holder.title.text = item.title
        holder.description.text = item.description

        Glide.with(holder.itemView.context)
            .load(item.imageUrl)
            .into(holder.img)
    }
}
