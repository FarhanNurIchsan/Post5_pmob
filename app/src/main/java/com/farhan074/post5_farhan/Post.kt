package com.farhan074.post5_farhan

import android.net.Uri
import java.util.UUID

data class Post(
    val id: String = UUID.randomUUID().toString(),
    val username: String,
    val avatarUrl: String? = null,
    val imageUri: Uri? = null,
    val caption: String
)