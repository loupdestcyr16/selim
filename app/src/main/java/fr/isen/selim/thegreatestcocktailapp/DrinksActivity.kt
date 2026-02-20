package fr.isen.selim.thegreatestcocktailapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import fr.isen.selim.thegreatestcocktailapp.ui.theme.TheGreatestCocktailAppTheme

class DrinksActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // On récupère la catégorie passée par l'écran précédent
        val category = intent.getStringExtra("category") ?: "Unknown"

        setContent {
            TheGreatestCocktailAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DrinksScreen(Modifier.padding(innerPadding), category = category)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrinksScreen(modifier: Modifier = Modifier, category: String) {
    var drinks by remember { mutableStateOf<List<Drink>>(emptyList()) }
    val context = LocalContext.current

    LaunchedEffect(category) {
        try {
            val response = RetrofitClient.service.getDrinksByCategory(category)
            drinks = response.drinks ?: emptyList()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        TopAppBar(title = { Text(category) })

        if (drinks.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(8.dp)
            ) {
                items(drinks) { drink ->
                    Card(
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable {
                                // Lancement de DetailCocktailActivity (qu'on va créer après)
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