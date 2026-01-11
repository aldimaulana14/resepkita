package com.pab.resepkita

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.Fragment

class NotificationDetailFragment : Fragment(R.layout.fragment_notification_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Ambil data dari bundle
        val title = arguments?.getString("TITLE")
        val time = arguments?.getString("TIME")
        val content = arguments?.getString("CONTENT")

        // 2. Set ke View
        view.findViewById<TextView>(R.id.tvDetailTitle).text = title
        view.findViewById<TextView>(R.id.tvDetailTime).text = time
        view.findViewById<TextView>(R.id.tvDetailContent).text = content

        // 3. Tombol Back
        view.findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }
}