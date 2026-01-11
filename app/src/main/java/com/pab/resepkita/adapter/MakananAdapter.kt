package com.pab.resepkita.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.pab.resepkita.R
import com.pab.resepkita.model.Makanan

class MakananAdapter(
    private var listMeal: List<Makanan> // Menggunakan 'var' agar data list bisa diganti saat pencarian
) : RecyclerView.Adapter<MakananAdapter.ViewHolder>() {

    // Listener untuk menangani klik item dari Fragment
    var onItemClick: ((Makanan) -> Unit)? = null

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val thumbnail: ImageView = view.findViewById(R.id.thumbnail)
        val title: TextView = view.findViewById(R.id.title)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Menghubungkan layout row_meal (CardView) ke Adapter
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.row_meal, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val meal = listMeal[position]

        // Memasang data ke View
        holder.title.text = meal.name
        holder.thumbnail.setImageResource(meal.photo)

        // Menangani aksi klik pada satu baris item
        holder.itemView.setOnClickListener {
            onItemClick?.invoke(meal)
        }
    }

    override fun getItemCount(): Int = listMeal.size

    /**
     * Fungsi untuk memperbarui daftar data di dalam adapter.
     * Sangat berguna untuk fitur Search (pencarian) atau Favorite.
     */
    fun updateList(newList: List<Makanan>) {
        this.listMeal = newList
        notifyDataSetChanged() // Memberitahu RecyclerView bahwa ada perubahan data
    }
}