package com.pab.resepkita

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvName = view.findViewById<TextView>(R.id.tvProfileName)
        val tvEmail = view.findViewById<TextView>(R.id.tvProfileEmail)

        // Ambil data dari Bundle yang dikirim MainActivity
        val name = arguments?.getString("USER_NAME") ?: "Guest"
        val email = arguments?.getString("USER_EMAIL") ?: "No Email"

        tvName.text = name
        tvEmail.text = email
    }
}