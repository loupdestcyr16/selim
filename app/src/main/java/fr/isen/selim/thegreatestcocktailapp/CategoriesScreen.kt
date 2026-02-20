package fr.isen.selim.thegreatestcocktailapp

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    // La liste des catégories demandée par le sujet
    val categories = listOf("Beer", "Cocktail", "Cocoa", "Coffee", "Shot", "Soft Drink", "Other / Unknown")

    Scaffold(
        modifier = modifier, // On applique le modifier venant de la MainActivity
        topBar = {
            TopAppBar(title = { Text("Catégories") })
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(categories) { category ->
                ListItem(
                    headlineContent = { Text(category) },
                    modifier = Modifier
                        .clickable {
                            // Lancement de l'activité DrinksActivity avec la catégorie sélectionnée
                            val intent = Intent(context, DrinksActivity::class.java)
                            intent.putExtra("category", category)
                            context.startActivity(intent)
                        }
                        .padding(8.dp)
                )
                HorizontalDivider()
            }
        }
    }
}