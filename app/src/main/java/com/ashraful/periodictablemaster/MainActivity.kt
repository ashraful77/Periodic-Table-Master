package com.ashraful.periodictablemaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ashraful.periodictablemaster.ui.theme.PeriodicTableMasterTheme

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
    val filtered = remember(search) {
        allElements.filter {
            it.name.contains(search, ignoreCase = true) ||
                it.bengaliName.contains(search) ||
                it.symbol.contains(search, ignoreCase = true) ||
                it.number.toString() == search.trim()
        }
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)
        ) {
            Text(
                "PERIODIC TABLE MASTER",
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                "Learn chemistry. Play. Master every element.",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "118 elements • English + বাংলা",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FeatureCard("📚 Learn", "Element facts", Modifier.weight(1f))
                FeatureCard("🎯 Quiz", "Coming soon", Modifier.weight(1f))
                FeatureCard("🎮 Games", "Coming soon", Modifier.weight(1f))
            }
            Spacer(Modifier.height(18.dp))
            Text(
                "Explore all elements",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 10.dp),
                label = { Text("Search name, symbol, Bengali or atomic number") },
                singleLine = true
            )
            Text(
                "Showing ${filtered.size} of 118 elements",
                style = MaterialTheme.typography.labelMedium
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.weight(1f).padding(top = 8.dp),
                contentPadding = PaddingValues(bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filtered, key = { it.number }) { element ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { selected = element },
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(
                                element.number.toString(),
                                style = MaterialTheme.typography.labelSmall
                            )
                            Text(
                                element.symbol,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(element.name, fontWeight = FontWeight.Bold)
                            Text(
                                element.bengaliName,
                                style = MaterialTheme.typography.bodySmall
                            )
                            Text(
                                element.category,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }
        }
    }

    selected?.let { element ->
        AlertDialog(
            onDismissRequest = { selected = null },
            title = { Text("${element.name} (${element.symbol})") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("বাংলা নাম: ${element.bengaliName}")
                    Text("Atomic number: ${element.number}")
                    Text("Atomic mass: ${element.atomicMass}")
                    Text("Group: ${element.group}")
                    Text("Period: ${element.period}")
                    Text("Category: ${element.category}")
                }
            },
            confirmButton = {
                TextButton(onClick = { selected = null }) { Text("Close") }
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
