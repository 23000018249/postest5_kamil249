package com.example.postest5_kamil249

import android.os.Bundle
import android.view.View
import android.widget.PopupMenu
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.postest5_kamil249.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(),
    AddEditPostDialogFragment.PostListener,
    DeleteConfirmationDialogFragment.DeleteListener {

    private lateinit var binding: ActivityMainBinding

    private lateinit var storyAdapter: StoryAdapter
    private var storyList: MutableList<Story> = mutableListOf()

    private lateinit var postAdapter: PostAdapter
    private var postList: MutableList<Post> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupStoryData()
        setupStoryRecyclerView()
        setupDummyData()
        setupPostRecyclerView()

        binding.fabAddPost.setOnClickListener {
            showAddEditPostDialog(null)
        }
    }

    private fun setupStoryData() {

        storyList.add(Story(1, "asep123", R.drawable.avatar1))
        storyList.add(Story(2, "ujang321", R.drawable.avatar2))
        storyList.add(Story(3, "budi789", R.drawable.avatar4))
        storyList.add(Story(4, "kumar567", R.drawable.avatar3)) // Menggunakan avatar3

    }

    private fun setupStoryRecyclerView() {
        storyAdapter = StoryAdapter(storyList)
        binding.rvStories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvStories.adapter = storyAdapter
    }


    private fun setupDummyData() {

        postList.add(Post(
            1,
            "asep123",
            R.drawable.avatar1,
            "res://${R.drawable.sample_image_1}",
            "air terjunnn yang cakeppppp"
        ))
        postList.add(Post(
            2,
            "ujang321",
            R.drawable.avatar2,
            "res://${R.drawable.sample_image_2}",
            "mario hidung merah"
        ))
        postList.add(Post(
            3,
            "budi789",
            R.drawable.avatar4,
            "res://${R.drawable.sample_image_3}",
            "bunga merah yang indah"
        ))
        postList.add(Post(
            4,
            "kumar567",
            R.drawable.avatar3, // Menggunakan avatar3
            "res://${R.drawable.sample_image_4}",
            "burung yg cakep"
        ))
    }

    private fun setupPostRecyclerView() {
        postAdapter = PostAdapter(postList) { post ->
            val viewHolder = binding.rvPosts.findViewHolderForAdapterPosition(postList.indexOf(post))
            val anchorView = viewHolder?.itemView?.findViewById<View>(R.id.imgMenu) ?: binding.rvPosts
            showPostMenu(post, anchorView)
        }
        binding.rvPosts.adapter = postAdapter
    }

    private fun showAddEditPostDialog(post: Post?) {
        val dialog = AddEditPostDialogFragment.newInstance(post)
        dialog.show(supportFragmentManager, "AddEditPostDialog")
    }

    private fun showPostMenu(post: Post, anchorView: View) {
        val popup = PopupMenu(this, anchorView)
        popup.menu.add("Edit")
        popup.menu.add("Hapus")
        popup.setOnMenuItemClickListener { menuItem ->
            when (menuItem.title) {
                "Edit" -> {
                    showAddEditPostDialog(post)
                    true
                }
                "Hapus" -> {
                    val dialog = DeleteConfirmationDialogFragment.newInstance(post)
                    dialog.show(supportFragmentManager, "DeleteDialog")
                    true
                }
                else -> false
            }
        }
        popup.show()
    }

    override fun onPostSaved(post: Post) {
        postAdapter.addPost(post)
    }

    override fun onPostUpdated(post: Post) {
        postAdapter.updatePost(post)
    }

    override fun onPostDeleted(post: Post) {
        postAdapter.deletePost(post)
    }
}