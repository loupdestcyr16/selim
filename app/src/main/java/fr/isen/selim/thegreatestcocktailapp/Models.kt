package fr.isen.selim.thegreatestcocktailapp

import com.google.gson.annotations.SerializedName

// Objet pour les listes de cocktails (Random, Category list, etc.)
data class DrinkResponse(
    @SerializedName("drinks") val drinks: List<Drink>?
)

// Détails d'un cocktail
data class Drink(
    @SerializedName("idDrink") val id: String,
    @SerializedName("strDrink") val name: String,
    @SerializedName("strCategory") val category: String?,
    @SerializedName("strInstructions") val instructions: String?,
    @SerializedName("strDrinkThumb") val imageUrl: String?,
    @SerializedName("strGlass") val glass: String?,
    @SerializedName("strIngredient1") val ingredient1: String?,
    @SerializedName("strMeasure1") val measure1: String?,
    @SerializedName("strIngredient2") val ingredient2: String?,
    @SerializedName("strMeasure2") val measure2: String?
)

// L'OBJET MANQUANT : Réponse pour la liste des catégories [cite: 39, 42]
data class CategoryResponse(
    @SerializedName("drinks") val categories: List<Category>?
)

// Une seule catégorie [cite: 39]
data class Category(
    @SerializedName("strCategory") val strCategory: String
)