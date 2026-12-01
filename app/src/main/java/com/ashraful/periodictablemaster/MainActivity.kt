package com.ashraful.periodictablemaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ashraful.periodictablemaster.ui.theme.PeriodicTableMasterTheme

data class Element(
    val number: Int,
    val symbol: String,
    val name: String,
    val bengaliName: String,
    val category: String
)

private val starterElements = listOf(
    Element(1, "H", "Hydrogen", "হাইড্রোজেন", "Nonmetal"),
    Element(2, "He", "Helium", "হিলিয়াম", "Noble gas"),
    Element(3, "Li", "Lithium", "লিথিয়াম", "Alkali metal"),
    Element(4, "Be", "Beryllium", "বেরিলিয়াম", "Alkaline earth metal"),
    Element(5, "B", "Boron", "বোরন", "Metalloid"),
    Element(6, "C", "Carbon", "কার্বন", "Nonmetal"),
    Element(7, "N", "Nitrogen", "নাইট্রোজেন", "Nonmetal"),
    Element(8, "O", "Oxygen", "অক্সিজেন", "Nonmetal"),
    Element(9, "F", "Fluorine", "ফ্লোরিন", "Halogen"),
    Element(10, "Ne", "Neon", "নিয়ন", "Noble gas"),
    Element(11, "Na", "Sodium", "সোডিয়াম", "Alkali metal"),
    Element(12, "Mg", "Magnesium", "ম্যাগনেসিয়াম", "Alkaline earth metal"),
    Element(13, "Al", "Aluminium", "অ্যালুমিনিয়াম", "Post-transition metal"),
    Element(14, "Si", "Silicon", "সিলিকন", "Metalloid"),
    Element(15, "P", "Phosphorus", "ফসফরাস", "Nonmetal"),
    Element(16, "S", "Sulfur", "সালফার", "Nonmetal"),
    Element(17, "Cl", "Chlorine", "ক্লোরিন", "Halogen"),
    Element(18, "Ar", "Argon", "আর্গন", "Noble gas"),
    Element(19, "K", "Potassium", "পটাশিয়াম", "Alkali metal"),
    Element(20, "Ca", "Calcium", "ক্যালসিয়াম", "Alkaline earth metal")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PeriodicTableMasterTheme { PeriodicTableHome() } }
    }
}

@Composable
fun PeriodicTableHome() {
    var search by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<Element?>(null) }
    val filtered = starterElements.filter {
        it.name.contains(search, true) ||
            it.symbol.contains(search, true) ||
            it.number.toString() == search
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)
        ) {
            Text("PERIODIC TABLE MASTER", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary)
            Text("Learn chemistry. Play. Master every element.",
                style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FeatureCard("📚 Learn", "Element facts", Modifier.weight(1f))
                FeatureCard("🎯 Quiz", "Test yourself", Modifier.weight(1f))
                FeatureCard("🎮 Games", "Coming soon", Modifier.weight(1f))
            }
            Spacer(Modifier.height(18.dp))
            Text("Explore elements", style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold)
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 10.dp),
                label = { Text("Search name, symbol or atomic number") },
                singleLine = true
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filtered) { element ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { selected = element },
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Text(element.number.toString(), style = MaterialTheme.typography.labelSmall)
                            Text(element.symbol, fontSize = 32.sp, fontWeight = FontWeight.ExtraBold)
                            Text(element.name, fontWeight = FontWeight.Bold)
                            Text(element.bengaliName, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }

    selected?.let { element ->
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { selected = null },
            title = { Text("${element.name} (${element.symbol})") },
            text = {
                Text("Atomic number: ${element.number}\nBengali: ${element.bengaliName}\nCategory: ${element.category}")
            },
            confirmButton = {
                androidx.compose.material3.TextButton(onClick = { selected = null }) {
                    Text("Close")
                }
            }
        )
    }
}

@Composable
private fun FeatureCard(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(14.dp)) {
        Column(Modifier.padding(10.dp)) {
            Text(title, fontWeight = FontWeight.Bold)
            Text(subtitle, style = MaterialTheme.typography.labelSmall)
        }
    }
}
