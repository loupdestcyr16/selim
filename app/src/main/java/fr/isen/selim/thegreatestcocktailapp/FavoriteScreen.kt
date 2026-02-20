package fr.isen.selim.thegreatestcocktailapp

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    // On récupère la liste des IDs (ex: ["11007", "12003"])
    val favoriteIds = remember { FavoriteManager.getFavorites(context) }

    // On va stocker les vrais cocktails ici une fois téléchargés
    var favoriteDrinks by remember { mutableStateOf<List<Drink>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    // Téléchargement des vrais cocktails à partir de leurs IDs
    LaunchedEffect(favoriteIds) {
        if (favoriteIds.isEmpty()) {
            isLoading = false
            return@LaunchedEffect
        }

        val loadedDrinks = mutableListOf<Drink>()
        // Pour chaque ID, on demande les infos à l'API
        for (id in favoriteIds) {
            try {
                val response = RetrofitClient.service.getDrinkById(id)
                response.drinks?.firstOrNull()?.let { loadedDrinks.add(it) }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        favoriteDrinks = loadedDrinks
        isLoading = false
    }

    Scaffold(
        modifier = modifier, // Le modifier envoyé par MainActivity est appliqué ici
        topBar = { TopAppBar(title = { Text("Mes Favoris") }) }
    ) { padding ->
        if (isLoading) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color.Black)
            }
        } else if (favoriteDrinks.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("Vous n'avez pas encore de favoris.")
            }
        } else {
            // Affichage en grille avec image et nom
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(8.dp),
                modifier = Modifier.padding(padding)
            ) {
                items(favoriteDrinks) { drink ->
                    Card(
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable {
                                // Si on clique, on ouvre les détails via l'Activity !
                                val intent = Intent(context, DetailCocktailActivity::class.java)
                                intent.putExtra("drink_id", drink.id)
                                context.startActivity(intent)
                            }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            AsyncImage(
                                model = drink.imageUrl,
                                contentDescription = null,
                                modifier = Modifier.height(120.dp).fillMaxWidth(),
                                contentScale = ContentScale.Crop
                            )
                            Text(text = drink.name, modifier = Modifier.padding(8.dp))
                        }
                    }
                }
            }
        }
    }
}