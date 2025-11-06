package com.example.postest5_kamil249

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import com.example.postest5_kamil249.databinding.DialogAddEditPostBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class AddEditPostDialogFragment : BottomSheetDialogFragment() {

    interface PostListener {
        fun onPostSaved(post: Post)
        fun onPostUpdated(post: Post)
    }

    private var _binding: DialogAddEditPostBinding? = null
    private val binding get() = _binding!!

    private var isEditMode: Boolean = false
    private var postToEdit: Post? = null
    private var selectedImageUri: Uri? = null


    private val imagePickerLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            selectedImageUri = uri
            binding.imgPreview.setImageURI(uri)
        } else {
            Toast.makeText(context, "Tidak ada gambar dipilih", Toast.LENGTH_SHORT).show()
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        postToEdit = arguments?.getParcelable("POST_TO_EDIT")
        isEditMode = postToEdit != null
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = DialogAddEditPostBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (isEditMode) {
            binding.tvTitle.text = "Edit Post"
            binding.btnSimpan.text = "Update"
            postToEdit?.let { post ->
                binding.etUsername.setText(post.username)
                binding.etCaption.setText(post.caption)


                if (post.postImagePath.startsWith("res://")) {
                    val resId = post.postImagePath.substringAfter("res://").toIntOrNull()
                    binding.imgPreview.setImageResource(resId ?: R.drawable.sample_image_default)
                } else {
                    selectedImageUri = Uri.parse(post.postImagePath)
                    binding.imgPreview.setImageURI(selectedImageUri)
                }
            }
        } else {
            binding.tvTitle.text = "Tambah Post Baru"
            binding.btnSimpan.text = "Simpan"
            binding.imgPreview.setImageResource(R.drawable.sample_image_default)
        }

        binding.btnSimpan.setOnClickListener {
            validateAndSavePost()
        }


        binding.layoutAddImage.setOnClickListener {
            imagePickerLauncher.launch("image/*")
        }
    }

    private fun validateAndSavePost() {
        val username = binding.etUsername.text.toString().trim()
        val caption = binding.etCaption.text.toString().trim()

        if (username.isEmpty() || caption.isEmpty()) {
            Toast.makeText(context, "Isi semua kolom dulu", Toast.LENGTH_SHORT).show()
            return
        }


        val imagePath = selectedImageUri?.toString()
            ?: if (isEditMode && postToEdit != null) postToEdit!!.postImagePath
            else "res://${R.drawable.sample_image_default}"

        val listener = activity as? PostListener
        if (isEditMode && postToEdit != null) {
            val updatedPost = postToEdit!!.copy(
                username = username,
                caption = caption,
                postImagePath = imagePath
            )
            listener?.onPostUpdated(updatedPost)
            Toast.makeText(context, "Post diperbarui", Toast.LENGTH_SHORT).show()
        } else {
            val newId = System.currentTimeMillis().toInt()
            val newPost = Post(
                id = newId,
                username = username,
                caption = caption,
                profileImageResId = R.drawable.ic_avatar_placeholder,
                postImagePath = imagePath
            )
            listener?.onPostSaved(newPost)
            Toast.makeText(context, "Post berhasil disimpan!", Toast.LENGTH_SHORT).show()
        }
        dismiss()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance(post: Post? = null): AddEditPostDialogFragment {
            val fragment = AddEditPostDialogFragment()
            post?.let {
                val args = Bundle()
                args.putParcelable("POST_TO_EDIT", it)
                fragment.arguments = args
            }
            return fragment
        }
    }
}