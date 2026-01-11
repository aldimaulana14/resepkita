package com.pab.resepkita

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.pab.resepkita.model.Makanan

class RecipeViewModel : ViewModel() {
    private val _favoriteRecipes = MutableLiveData<MutableList<Makanan>>(mutableListOf())
    val favoriteRecipes: LiveData<MutableList<Makanan>> = _favoriteRecipes

    fun addToFavorite(makanan: Makanan) {
        val currentList = _favoriteRecipes.value ?: mutableListOf()
        if (!currentList.contains(makanan)) {
            currentList.add(makanan)
            _favoriteRecipes.value = currentList
        }
    }
}