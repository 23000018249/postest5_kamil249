package com.example.postest5_kamil249

import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment

class DeleteConfirmationDialogFragment : DialogFragment() {

    interface DeleteListener {
        fun onPostDeleted(post: Post)
    }

    private var postToDelete: Post? = null

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        postToDelete = arguments?.getParcelable("POST_TO_DELETE")

        val username = postToDelete?.username ?: "Post Ini"

        return AlertDialog.Builder(requireContext())
            .setTitle("Hapus Post")
            .setMessage("Apakah Anda yakin ingin menghapus post dari $username?")
            .setPositiveButton("Hapus $username") { _, _ ->
                postToDelete?.let { post ->
                    (activity as? DeleteListener)?.onPostDeleted(post)
                }
            }
            .setNegativeButton("Batal") { dialog, _ ->
                dialog.dismiss()
            }
            .create()
    }

    companion object {
        fun newInstance(post: Post): DeleteConfirmationDialogFragment {
            val fragment = DeleteConfirmationDialogFragment()
            val args = Bundle()
            args.putParcelable("POST_TO_DELETE", post)
            fragment.arguments = args
            return fragment
        }
    }
}