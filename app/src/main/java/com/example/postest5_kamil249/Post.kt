package com.example.postest5_kamil249

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Post(
    val id: Int,
    val username: String,
    val profileImageResId: Int,

    val postImagePath: String,
    val caption: String
) : Parcelable