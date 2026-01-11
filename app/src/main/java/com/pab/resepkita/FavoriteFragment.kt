package com.pab.resepkita

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.pab.resepkita.adapter.MakananAdapter

class FavoriteFragment : Fragment(R.layout.fragment_favorite) {

    private val sharedViewModel: RecipeViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.rv_favorite)
        val tvEmpty = view.findViewById<TextView>(R.id.tv_empty)
        val btnNotification = view.findViewById<ImageButton>(R.id.btnNotification)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // 1. Memantau perubahan pada daftar favorit
        sharedViewModel.favoriteRecipes.observe(viewLifecycleOwner) { favorites ->
            if (favorites.isNullOrEmpty()) {
                tvEmpty.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
            } else {
                tvEmpty.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE

                // Gunakan daftar favorit terbaru untuk adapter
                val adapter = MakananAdapter(favorites)
                recyclerView.adapter = adapter

                // 2. LOGIKA KLIK: Pindah ke DetailFragment
                adapter.onItemClick = { makanan ->
                    val allNames = resources.getStringArray(R.array.data_nama)
                    val originalIndex = allNames.indexOf(makanan.name)

                    if (originalIndex != -1) {
                        val bundle = Bundle().apply {
                            putInt("INDEX", originalIndex)
                        }

                        parentFragmentManager.beginTransaction()
                            .replace(R.id.frame_layout, DetailFragment::class.java, bundle)
                            .addToBackStack(null)
                            .commit()
                    }
                }
            }
        }

        // 3. Logika tombol notifikasi (sesuai ID di XML Favorite Anda)
        btnNotification?.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.frame_layout, NotificationFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}