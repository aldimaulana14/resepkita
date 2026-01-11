package com.pab.resepkita

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.pab.resepkita.adapter.MakananAdapter
import com.pab.resepkita.model.Makanan

class SearchFragment : Fragment(R.layout.fragment_search) {

    private lateinit var adapter: MakananAdapter
    private val allRecipes = ArrayList<Makanan>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<ImageButton>(R.id.btnBackSearch)
        val searchViewFull = view.findViewById<EditText>(R.id.searchView)
        val recyclerView = view.findViewById<RecyclerView>(R.id.rv_search_result)

        // 1. Load SEMUA data dari strings.xml
        loadAllData()

        // 2. Setup RecyclerView (Awalnya kosong atau tampilkan semua)
        recyclerView.layoutManager = GridLayoutManager(requireContext(), 1)
        setupAdapter(allRecipes) // Menampilkan semua data saat pertama masuk

        // 3. Tombol Back untuk kembali ke Home
        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        // 4. Logika Pencarian Real-time
        searchViewFull.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterData(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Otomatis fokus ke kolom search saat halaman terbuka
        searchViewFull.requestFocus()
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

    private fun filterData(query: String) {
        val filteredList = ArrayList<Makanan>()
        for (item in allRecipes) {
            if (item.name.lowercase().contains(query.lowercase())) {
                filteredList.add(item)
            }
        }
        setupAdapter(filteredList)
    }

    private fun setupAdapter(list: List<Makanan>) {
        val recyclerView = view?.findViewById<RecyclerView>(R.id.rv_search_result)
        adapter = MakananAdapter(list)
        recyclerView?.adapter = adapter

        // Klik hasil pencarian masuk ke Detail
        adapter.onItemClick = { makanan ->
            val names = resources.getStringArray(R.array.data_nama)
            val bundle = Bundle().apply {
                putInt("INDEX", names.indexOf(makanan.name))
            }
            parentFragmentManager.beginTransaction()
                .replace(R.id.frame_layout, DetailFragment::class.java, bundle)
                .addToBackStack(null)
                .commit()
        }
    }
}