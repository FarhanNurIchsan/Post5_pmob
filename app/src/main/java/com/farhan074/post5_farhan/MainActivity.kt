package com.farhan074.post5_farhan

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.farhan074.post5_farhan.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: PostAdapter
    private lateinit var storyAdapter: StoryAdapter

    // Gunakan MutableList agar mudah ditambah/hapus
    private val postList = mutableListOf<Post>()
    private val storyList = mutableListOf<Story>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupDummyData() // <- Perubahan ada di dalam fungsi ini
        setupRecyclerViews()

        // EVENT KLIK TOMBOL TAMBAH (+)
        binding.fabAddPost.setOnClickListener {
            showAddPostDialog()
        }
    }

    private fun showAddPostDialog() {
        val dialog = AddPostFragment()
        // Tangkap hasil data dari dialog
        dialog.onPostCreated = { newPost ->
            // Tambahkan post baru ke posisi paling atas (indeks 0)
            postList.add(0, newPost)
            // Beritahu adapter ada data baru
            postAdapter.submitList(postList.toList())
            // Scroll ke atas agar terlihat
            binding.rvPosts.smoothScrollToPosition(0)
            Toast.makeText(this, "Postingan berhasil dibuat!", Toast.LENGTH_SHORT).show()
        }
        dialog.show(supportFragmentManager, "AddPostDialog")
    }

    private fun deletePost(post: Post) {
        val position = postList.indexOf(post)
        if (position != -1) {
            postList.removeAt(position)
            // PENTING: submitList harus menerima List BARU agar DiffUtil bekerja
            postAdapter.submitList(postList.toList())

            Snackbar.make(binding.root, "${post.username} dihapus", Snackbar.LENGTH_LONG)
                .setAction("BATAL") {
                    // Fitur Undo (kembalikan data)
                    postList.add(position, post)
                    postAdapter.submitList(postList.toList())
                }.show()
        }
    }

    private fun setupRecyclerViews() {
        // Setup Story (Horizontal)
        storyAdapter = StoryAdapter(storyList)
        binding.rvStories.adapter = storyAdapter

        // Setup Post (Vertical) dengan callback HAPUS
        postAdapter = PostAdapter(
            onDeleteClick = { post ->
                deletePost(post)
            }
        )
        binding.rvPosts.layoutManager = LinearLayoutManager(this)
        binding.rvPosts.adapter = postAdapter
        postAdapter.submitList(postList.toList())
    }

    private fun setupDummyData() {


        // Profil Anda (misal dari profil2.png)
        val myAvatarUriString = "android.resource://$packageName/${R.drawable.profi2}"

        // Profil dummy 1 (misal dari profil3.png)
        val intanDwiAvatarUriString = "android.resource://$packageName/${R.drawable.profil3}"

        // Profil dummy 2 (misal dari profil4.png)
        val minda04AvatarUriString = "android.resource://$packageName/${R.drawable.profi2}"

        // Profil dummy 3 (misal dari profil5.png)
        val rubiCommunityAvatarUriString = "android.resource://$packageName/${R.drawable.profil}"

        // Tambahkan story Anda
        storyList.add(Story("farhan074", myAvatarUriString)) // <-- STORY ANDA

        // Tambahkan story dummy lainnya menggunakan gambar lokal
        storyList.add(Story("intan_dwi", intanDwiAvatarUriString))
        storyList.add(Story("minda_04", minda04AvatarUriString))
        storyList.add(Story("rubi_community", rubiCommunityAvatarUriString))


        // Menggunakan gambar 'makan.png'
        val myFirstPostImageUri = Uri.parse("android.resource://$packageName/${R.drawable.makan}")

        val myFirstPost = Post(
            username = "farhan074",
            caption = "Waktunya makan siang!",
            imageUri = myFirstPostImageUri,
            avatarUrl = myAvatarUriString
        )

        postList.add(0, myFirstPost) // <-- POSTINGAN PERTAMA

        // Menggunakan gambar 'olahraga.png'
        val mySecondPostImageUri = Uri.parse("android.resource://$packageName/${R.drawable.olahraga}")

        val mySecondPost = Post(
            username = "intan_dwi",
            caption = "Sore ini jogging dulu! 🏃‍♂️",
            imageUri = mySecondPostImageUri,
            avatarUrl = intanDwiAvatarUriString
        )

        postList.add(mySecondPost) // <-- POSTINGAN KEDUA

        val myThirdPostImageUri = Uri.parse("android.resource://$packageName/${R.drawable.potong}")

        // Buat objek Post ketiga
        val myThirdPost = Post(
            username = "minda_04", // Username yang sama
            caption = "Habis potong rambut 💇‍♂️", // Caption baru
            imageUri = myThirdPostImageUri, // Uri dari gambar 'potong'
            avatarUrl = myAvatarUriString // Avatar yang sama
        )

        // Tambahkan postingan ketiga (akan muncul di bawah yg kedua)
        postList.add(myThirdPost) // <-- POSTINGAN KETIGA


    }
}