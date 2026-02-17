package com.tugasakhir.explorekuningan

import android.content.Context
import android.content.SharedPreferences

class FavoriteManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("fav_prefs", Context.MODE_PRIVATE)

    fun setFavorite(name: String, isFavorite: Boolean) {
        prefs.edit().putBoolean(name, isFavorite).apply()
    }

    fun isFavorite(name: String): Boolean {
        return prefs.getBoolean(name, false)
    }

    fun getAllFavorites(): List<String> {
        return prefs.all.filter { it.value == true }.keys.toList()
    }
}