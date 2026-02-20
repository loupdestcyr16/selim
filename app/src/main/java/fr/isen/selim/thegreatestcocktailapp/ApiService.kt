package fr.isen.selim.thegreatestcocktailapp

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    // Phase 4: Random cocktail [cite: 38]
    @GET("random.php")
    suspend fun getRandomDrink(): DrinkResponse

    // Phase 4: List of categories [cite: 39]
    @GET("list.php?c=list")
    suspend fun getCategories(): CategoryResponse

    // Phase 4: List of drinks for a category [cite: 40]
    @GET("filter.php")
    suspend fun getDrinksByCategory(@Query("c") category: String): DrinkResponse

    // Phase 4: Detail of a drink [cite: 41]
    @GET("lookup.php")
    suspend fun getDrinkById(@Query("i") id: String): DrinkResponse
}