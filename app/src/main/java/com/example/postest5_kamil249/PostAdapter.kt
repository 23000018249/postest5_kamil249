package com.example.postest5_kamil249

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.postest5_kamil249.databinding.ItemPostBinding
import android.net.Uri // WAJIB: Tambahkan import ini

class PostAdapter(
    private val posts: MutableList<Post>,
    private val onMenuClick: (Post) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    class PostViewHolder(val binding: ItemPostBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.binding.apply {
            tvUsername.text = post.username
            tvCaption.text = post.caption
            imgProfile.setImageResource(post.profileImageResId)


            val imagePath = post.postImagePath
            if (imagePath.startsWith("res://")) {
                // Muat dari Resource ID (untuk dummy data)
                val resId = imagePath.substringAfter("res://").toIntOrNull()
                imgPost.setImageResource(resId ?: R.drawable.sample_image_default)
            } else {

                val uri = Uri.parse(imagePath)
                imgPost.setImageURI(uri)
            }

            imgMenu.setOnClickListener {
                onMenuClick(post)
            }
        }
    }

    override fun getItemCount() = posts.size

    fun updatePost(updatedPost: Post) {
        val index = posts.indexOfFirst { it.id == updatedPost.id }
        if (index != -1) {
            posts[index] = updatedPost
            notifyItemChanged(index)
        }
    }

    fun deletePost(deletedPost: Post) {
        val index = posts.indexOfFirst { it.id == deletedPost.id }
        if (index != -1) {
            posts.removeAt(index)
            notifyItemRemoved(index)
        }
    }

    fun addPost(newPost: Post) {
        posts.add(0, newPost)
        notifyItemInserted(0)
    }
}