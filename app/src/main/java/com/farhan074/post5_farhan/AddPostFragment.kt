package com.farhan074.post5_farhan

import android.app.Dialog
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.DialogFragment
import com.farhan074.post5_farhan.databinding.FragmentAddPostBinding

class AddPostFragment : DialogFragment() {

    private var _binding: FragmentAddPostBinding? = null
    private val binding get() = _binding!!

    private var selectedImageUri: Uri? = null

    // Callback agar MainActivity tahu ada data baru
    var onPostCreated: ((Post) -> Unit)? = null

    // Launcher untuk ambil gambar dari galeri
    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            selectedImageUri = uri
            binding.ivPreview.visibility = View.VISIBLE
            binding.ivPreview.setImageURI(uri)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddPostBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Tombol Pilih Gambar
        binding.btnPickImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        // 2. Tombol Simpan
        binding.btnSavePost.setOnClickListener {
            val username = binding.etUsername.text.toString().trim()
            val caption = binding.etCaption.text.toString().trim()

            if (username.isEmpty() || caption.isEmpty()) {
                Toast.makeText(context, "Isi semua kolom dulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (selectedImageUri == null) {
                Toast.makeText(context, "Pilih gambar dulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Buat objek Post baru
            val newPost = Post(
                username = username,
                caption = caption,
                imageUri = selectedImageUri,
                avatarUrl = null // Bisa diisi default nanti di adapter jika null
            )

            // Kirim data ke MainActivity lewat callback
            onPostCreated?.invoke(newPost)
            dismiss()
        }
    }

    override fun onStart() {
        super.onStart()
        // Agar dialog terlihat lebih lebar (opsional)
        dialog?.window?.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}