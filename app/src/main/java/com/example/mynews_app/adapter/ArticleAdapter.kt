package com.example.mynews_app

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mynews_app.R
import com.example.mynews_app.databinding.ArticleItemBinding
import com.example.mynews_app.model.Article

class ArticleAdapter(private var list: List<Article>) :
    RecyclerView.Adapter<ArticleAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ArticleItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val binding = ArticleItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val article = list[position]

        holder.binding.articleTitle.text = article.title
        holder.binding.articleDescription.text = article.description
        holder.binding.articleAuthor.text = article.author
        holder.binding.articlecontent.text = article.content

        Glide.with(holder.itemView.context)
            .load(article.urlToImage)
            .placeholder(R.drawable.ic_launcher_foreground)
            .error(R.drawable.ic_launcher_foreground)
            .into(holder.binding.articleImage)
    }

    override fun getItemCount(): Int = list.size

    // 🔥 IMPORTANT FIX
    fun updateData(newList: List<Article>) {
        list = newList
        notifyDataSetChanged()
    }
}