package com.farhan074.post5_farhan

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.PopupMenu
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.farhan074.post5_farhan.R
import com.farhan074.post5_farhan.databinding.ItemPostBinding

class PostAdapter(
    // Lambda function untuk callback saat tombol hapus diklik
    private val onDeleteClick: (Post) -> Unit
) : ListAdapter<Post, PostAdapter.PostViewHolder>(PostDiffCallback()) {

    inner class PostViewHolder(val binding: ItemPostBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(post: Post) {
            binding.tvPostUsername.text = post.username
            binding.tvPostCaption.text = post.caption

            // Load avatar
            Glide.with(itemView.context)
                .load(post.avatarUrl)
                .placeholder(R.mipmap.ic_launcher_round)
                .circleCrop()
                .into(binding.ivPostAvatar)

            // Load gambar post
            Glide.with(itemView.context)
                .load(post.imageUri) // Glide otomatis bisa load dari Uri, URL, atau Resource
                .placeholder(R.drawable.ic_launcher_background)
                .into(binding.ivPostImage) // <-- Pemanggilan Glide SELESAI di sini

            // Setup tombol "more" (tiga titik)
            // Ini adalah perintah TERPISAH
            binding.btnMoreOptions.setOnClickListener {
                val popup = PopupMenu(itemView.context, it)
                popup.menuInflater.inflate(R.menu.post_options_menu, popup.menu)
                popup.setOnMenuItemClickListener { menuItem ->
                    when (menuItem.itemId) {
                        R.id.menu_delete -> {
                            onDeleteClick(post) // Panggil callback hapus
                            true
                        }
                        // Anda bisa tambahkan "Edit" di sini
                        else -> false
                    }
                }
                popup.show()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

// DiffUtil untuk performa RecyclerView yang efisien
class PostDiffCallback : DiffUtil.ItemCallback<Post>() {
    override fun areItemsTheSame(oldItem: Post, newItem: Post): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Post, newItem: Post): Boolean {
        return oldItem == newItem
    }
}