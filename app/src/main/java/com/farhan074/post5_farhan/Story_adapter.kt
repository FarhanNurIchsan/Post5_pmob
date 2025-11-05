package com.farhan074.post5_farhan

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.farhan074.post5_farhan.databinding.ItemStoryBinding

class StoryAdapter(private val stories: List<Story>) :
    RecyclerView.Adapter<StoryAdapter.StoryViewHolder>() {

    inner class StoryViewHolder(val binding: ItemStoryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        val binding = ItemStoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        val story = stories[position]
        holder.binding.tvUsername.text = story.username

        // Gunakan Glide untuk memuat gambar (ganti dengan placeholder jika perlu)
        Glide.with(holder.itemView.context)
            .load(story.avatarUrl)
            .placeholder(R.mipmap.ic_launcher_round)
            .circleCrop()
            .into(holder.binding.ivAvatar)
    }

    override fun getItemCount() = stories.size
}