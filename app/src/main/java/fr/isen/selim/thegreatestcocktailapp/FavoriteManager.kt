package fr.isen.selim.thegreatestcocktailapp

import android.content.Context
import android.content.SharedPreferences

object FavoriteManager {
    private const val PREF_NAME = "cocktail_prefs"
    private const val FAVORITES_KEY = "favorites"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    // Sauvegarder ou supprimer un cocktail des favoris [cite: 53]
    fun toggleFavorite(context: Context, drinkId: String) {
        val prefs = getPrefs(context)
        val favorites = getFavorites(context).toMutableSet()

        if (favorites.contains(drinkId)) {
            favorites.remove(drinkId)
        } else {
            favorites.add(drinkId)
        }

        prefs.edit().putStringSet(FAVORITES_KEY, favorites).apply()
    }

    // Récupérer la liste des IDs favoris
    fun getFavorites(context: Context): Set<String> {
        return getPrefs(context).getStringSet(FAVORITES_KEY, emptySet()) ?: emptySet()
    }
}