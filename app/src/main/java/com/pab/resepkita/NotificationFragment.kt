package com.pab.resepkita

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.pab.resepkita.adapter.NotificationAdapter
import com.pab.resepkita.model.Notification

class NotificationFragment : Fragment(R.layout.fragment_notification) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvNotification = view.findViewById<RecyclerView>(R.id.rvNotification)
        val btnBack = view.findViewById<ImageButton>(R.id.btnBack)
        val tvEmpty = view.findViewById<TextView>(R.id.tvEmptyNotif)

        // 1. Tombol Back
        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        // 2. Data dummy
        val listNotif = arrayListOf(
            Notification("Resep Baru!", "Resep Rendang Daging baru saja ditambahkan. Segera cek bahan-bahannya dan mulai memasak hari ini!", "2 jam yang lalu"),
            Notification("Favorit", "Seseorang menyukai resep Sate Ayam milikmu. Resepmu kini telah disimpan oleh lebih dari 100 orang.", "5 jam yang lalu"),
            Notification("Tips Memasak", "Gunakan api kecil agar daging lebih empuk dan bumbu meresap sempurna hingga ke dalam.", "Kemarin")
        )

        // 3. Setup RecyclerView
        if (listNotif.isEmpty()) {
            rvNotification.visibility = View.GONE
            tvEmpty.visibility = View.VISIBLE
        } else {
            rvNotification.visibility = View.VISIBLE
            tvEmpty.visibility = View.GONE

            rvNotification.layoutManager = LinearLayoutManager(requireContext())

            val adapter = NotificationAdapter(listNotif)
            rvNotification.adapter = adapter

            // --- PERBAIKAN: Ganti onItem menjadi onItemClick ---
            adapter.onItemClick = { notif ->
                val detailFragment = NotificationDetailFragment()

                val bundle = Bundle().apply {
                    putString("TITLE", notif.title)
                    putString("TIME", notif.time)
                    putString("CONTENT", notif.message)
                }
                detailFragment.arguments = bundle

                parentFragmentManager.beginTransaction()
                    .replace(R.id.frame_layout, detailFragment)
                    .addToBackStack(null)
                    .commit()
            }
        }
    }
}