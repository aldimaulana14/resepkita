package com.pab.resepkita

import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.pab.resepkita.adapter.MakananAdapter
import com.pab.resepkita.model.Makanan

class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var adapter: MakananAdapter
    private val allRecipes = ArrayList<Makanan>()
    private val homeDisplayList = ArrayList<Makanan>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Inisialisasi View
        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val searchView = view.findViewById<EditText>(R.id.searchView)
        val btnNotification = view.findViewById<ImageButton>(R.id.btnNotification)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_view)

        // 2. Ambil Data Username dari Arguments
        val username = arguments?.getString("USERNAME") ?: "User"
        setupHeader(tvTitle, username)

        // 3. Load Data
        loadAllData()

        // Ambil 5 saja untuk Home
        homeDisplayList.clear()
        for (i in 0 until minOf(5, allRecipes.size)) {
            homeDisplayList.add(allRecipes[i])
        }

        // 4. Setup RecyclerView (Home tampil 1 atau 2 kolom sesuai selera)
        recyclerView.layoutManager = GridLayoutManager(requireContext(), 1)
        setupAdapter(homeDisplayList)

        // 5. PERBAIKAN: Klik kolom search langsung pindah ke SearchFragment
        // Sesuai permintaan Anda agar tampilan berubah jadi ada tombol back di atas
        searchView.setFocusable(false) // Mencegah keyboard muncul di Home
        searchView.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.frame_layout, SearchFragment()) // Pindah ke fragment dengan header baru
                .addToBackStack(null)
                .commit()
        }

        // 6. Navigasi ke Notifikasi
        btnNotification.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.frame_layout, NotificationFragment()) // Ganti ke AktivitasFragment
                .addToBackStack(null)
                .commit()
        }
    }

    private fun setupHeader(textView: TextView, username: String) {
        val text = "Halo, $username"
        val spannable = SpannableString(text)
        val start = text.indexOf(username)
        if (start != -1) {
            spannable.setSpan(
                ForegroundColorSpan(Color.parseColor("#FF9800")),
                start,
                start + username.length,
                0
            )
        }
        textView.text = spannable
    }

    private fun loadAllData() {
        val names = resources.getStringArray(R.array.data_nama)
        val photos = resources.obtainTypedArray(R.array.data_photo)

        allRecipes.clear()
        for (i in names.indices) {
            allRecipes.add(Makanan(names[i], photos.getResourceId(i, 0)))
        }
        photos.recycle()
    }

    private fun setupAdapter(list: List<Makanan>) {
        adapter = MakananAdapter(list)
        val recyclerView = view?.findViewById<RecyclerView>(R.id.recycler_view)
        recyclerView?.adapter = adapter

        adapter.onItemClick = { makanan ->
            val names = resources.getStringArray(R.array.data_nama)
            val originalIndex = names.indexOf(makanan.name)

            val bundle = Bundle().apply { putInt("INDEX", originalIndex) }
            parentFragmentManager.beginTransaction()
                .replace(R.id.frame_layout, DetailFragment::class.java, bundle)
                .addToBackStack(null)
                .commit()
        }
    }
}