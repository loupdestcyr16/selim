package fr.isen.selim.thegreatestcocktailapp

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailCocktailScreen(modifier: Modifier = Modifier, drinkId: String? = null) {
    val context = LocalContext.current
    var drink by remember { mutableStateOf<Drink?>(null) }
    var isFavorite by remember { mutableStateOf(false) }

    // Chargement des données (Spécifique si on a un ID, Aléatoire sinon)
    LaunchedEffect(drinkId) {
        try {
            val response = if (drinkId != null) {
                RetrofitClient.service.getDrinkById(drinkId)
            } else {
                RetrofitClient.service.getRandomDrink()
            }

            drink = response.drinks?.firstOrNull()
            drink?.let {
                isFavorite = FavoriteManager.getFavorites(context).contains(it.id)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    if (drink == null) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = Color.Black)
        }
    } else {
        val currentDrink = drink!!

        Scaffold(
            modifier = modifier,
            topBar = {
                TopAppBar(
                    title = { Text("Détail", color = Color.Black) },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
                    actions = {
                        IconButton(onClick = {
                            FavoriteManager.toggleFavorite(context, currentDrink.id)
                            isFavorite = !isFavorite
                            Toast.makeText(context, "Favoris mis à jour", Toast.LENGTH_SHORT).show()
                        }) {
                            Icon(
                                imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Favoris",
                                tint = if (isFavorite) Color.Red else Color.Black
                            )
                        }
                    }
                )
            },
            containerColor = Color.Transparent
        ) { padding ->
            Column(
                Modifier
                    .fillMaxSize()
                    .background(Color(0xFFFFD1DC))
                    .padding(padding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                AsyncImage(
                    model = currentDrink.imageUrl,
                    contentDescription = "Photo",
                    modifier = Modifier.size(200.dp).clip(CircleShape),
                    contentScale = ContentScale.Crop
                )

                Text(currentDrink.name, color = Color.Black, fontSize = 30.sp)

                Box(Modifier.background(Color.White.copy(0.7f), RoundedCornerShape(20.dp))) {
                    Text(currentDrink.category ?: "Cocktail", Modifier.padding(horizontal = 12.dp, vertical = 4.dp), color = Color.Black)
                }

                Text(currentDrink.glass ?: "", color = Color.Black, fontSize = 18.sp)

                Card(
                    Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(25.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(0.6f))
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Ingrédients", color = Color.Black, fontSize = 22.sp)
                        Spacer(Modifier.height(8.dp))

                        currentDrink.ingredient1?.let { ing ->
                            Row(Modifier.fillMaxWidth()) {
                                Text(ing, color = Color.Black)
                                Spacer(Modifier.weight(1f))
                                Text(currentDrink.measure1 ?: "", color = Color.Black)
                            }
                        }

                        currentDrink.ingredient2?.let { ing ->
                            Row(Modifier.fillMaxWidth()) {
                                Text(ing, color = Color.Black)
                                Spacer(Modifier.weight(1f))
                                Text(currentDrink.measure2 ?: "", color = Color.Black)
                            }
                        }
                    }
                }
            }
        }
    }
}