package com.pab.resepkita

import android.graphics.Color
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.pab.resepkita.model.Makanan

class DetailFragment : Fragment(R.layout.fragment_detail) {

    private val sharedViewModel: RecipeViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Ambil Index dari Fragment sebelumnya
        val index = arguments?.getInt("INDEX") ?: 0

        // 2. Inisialisasi View
        val imgDetail = view.findViewById<ImageView>(R.id.img_detail_photo)
        val tvTitle = view.findViewById<TextView>(R.id.title)
        val tvIngredients = view.findViewById<TextView>(R.id.tv_ingredients)
        val tvDescription = view.findViewById<TextView>(R.id.tv_description)
        val btnFavorite = view.findViewById<TextView>(R.id.btn_favorite)
        val btnYoutube = view.findViewById<TextView>(R.id.btn_youtube)
        val toolbar = view.findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbarDetail)

        // 3. Setup Toolbar Back Button
        toolbar.setNavigationOnClickListener {
            parentFragmentManager.popBackStack()
        }

        // 4. Load dan Format Data agar Turun ke Bawah
        try {
            val names = resources.getStringArray(R.array.data_nama)
            val photos = resources.obtainTypedArray(R.array.data_photo)
            val bahanArray = resources.getStringArray(R.array.data_bahan)
            val caraArray = resources.getStringArray(R.array.data_cara_membuat)

            if (index < names.size) {
                // Set Judul dan Gambar
                tvTitle.text = names[index]
                imgDetail.setImageResource(photos.getResourceId(index, 0))

                // FORMAT BAHAN: Ganti koma menjadi baris baru + simbol poin
                val rawBahan = bahanArray[index]
                val formattedBahan = "• " + rawBahan.replace(", ", "\n• ")
                tvIngredients.text = formattedBahan

                // FORMAT CARA MEMBUAT: Paksa angka 2, 3, dst untuk pindah baris baru
                val rawCara = caraArray[index]
                val formattedCara = rawCara
                    .replace(" 2. ", "\n2. ")
                    .replace(" 3. ", "\n3. ")
                    .replace(" 4. ", "\n4. ")
                    .replace(" 5. ", "\n5. ")
                    .replace(" 6. ", "\n6. ")
                tvDescription.text = formattedCara
            }
            photos.recycle()
        } catch (e: Exception) {
            e.printStackTrace()
        }

        // 5. Logika Button YouTube
        btnYoutube.setOnClickListener {
            try {
                val youtubeLinks = resources.getStringArray(R.array.data_youtube)
                val videoUrl = youtubeLinks[index]
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(videoUrl))
                startActivity(intent)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        // 6. Logika Favorit (ViewModel)
        btnFavorite.setOnClickListener {
            val names = resources.getStringArray(R.array.data_nama)
            val photos = resources.obtainTypedArray(R.array.data_photo)

            val currentRecipe = Makanan(
                name = names[index],
                photo = photos.getResourceId(index, 0)
            )
            sharedViewModel.addToFavorite(currentRecipe)
            photos.recycle()
        }

        // 7. Observer untuk Status Tombol Favorit
        sharedViewModel.favoriteRecipes.observe(viewLifecycleOwner) { list ->
            val names = resources.getStringArray(R.array.data_nama)
            val isFav = list.any { it.name == names[index] }

            if (isFav) {
                btnFavorite.text = "❤️ Tersimpan di Favorit"
                btnFavorite.setTextColor(Color.RED)
                btnFavorite.setBackgroundResource(R.drawable.bg_button_fav) // Opsional jika ada
            } else {
                btnFavorite.text = "🤍 Tambah ke Favorit"
                btnFavorite.setTextColor(Color.DKGRAY)
            }
        }
    }
}