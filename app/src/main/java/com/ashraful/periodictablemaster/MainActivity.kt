package com.ashraful.periodictablemaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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

private val categoryColors = mapOf(
    "Alkali metal" to Color(0xFFFFB4A2),
    "Alkaline earth metal" to Color(0xFFFFD6A5),
    "Transition metal" to Color(0xFFFFE69A),
    "Post-transition metal" to Color(0xFFBDE0FE),
    "Metalloid" to Color(0xFFA8DADC),
    "Nonmetal" to Color(0xFFB7E4C7),
    "Halogen" to Color(0xFFCDB4DB),
    "Noble gas" to Color(0xFFFFC8DD),
    "Lanthanide" to Color(0xFFD8C7FF),
    "Actinide" to Color(0xFFB8C0FF),
    "Unknown properties" to Color(0xFFD9D9D9)
)

@Composable
fun PeriodicTableHome() {
    var search by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<Element?>(null) }
    val matches = remember(search) {
        allElements.filter {
            it.name.contains(search, ignoreCase = true) ||
                it.bengaliName.contains(search) ||
                it.symbol.contains(search, ignoreCase = true) ||
                it.number.toString() == search.trim()
        }.map { it.number }.toSet()
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(top = 14.dp, bottom = 8.dp)
        ) {
            Text(
                "PERIODIC TABLE MASTER",
                modifier = Modifier.padding(horizontal = 16.dp),
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                "Explore all 118 elements",
                modifier = Modifier.padding(horizontal = 16.dp),
                style = MaterialTheme.typography.bodyMedium
            )
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                label = { Text("Search name, symbol, বাংলা or atomic number") },
                singleLine = true
            )
            Text(
                if (search.isBlank()) "Tap any element to see its details"
                else "${matches.size} matching element(s) — highlighted in the table",
                modifier = Modifier.padding(horizontal = 16.dp),
                style = MaterialTheme.typography.labelMedium
            )
            Spacer(Modifier.height(8.dp))

            Column(
                modifier = Modifier.weight(1f).horizontalScroll(rememberScrollState())
                    .padding(horizontal = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                for (period in 1..7) {
                    val rowElements = allElements.filter {
                        it.period == period &&
                            (it.category != "Lanthanide" && it.category != "Actinide" ||
                                it.number == 57 || it.number == 89)
                    }.associateBy { it.group }
                    PeriodicRow(
                        periodLabel = period.toString(),
                        elementsByGroup = rowElements,
                        matchingNumbers = matches,
                        searchActive = search.isNotBlank(),
                        onElementClick = { selected = it }
                    )
                }
                Spacer(Modifier.height(8.dp))
                Text("LANTHANIDES", modifier = Modifier.padding(start = 4.dp),
                    fontSize = 10.sp, fontWeight = FontWeight.Bold)
                val lanthanides = allElements.filter { it.number in 58..71 }
                    .associateBy { it.number - 54 }
                PeriodicRow("Ln", lanthanides, matches, search.isNotBlank()) { selected = it }
                Text("ACTINIDES", modifier = Modifier.padding(start = 4.dp),
                    fontSize = 10.sp, fontWeight = FontWeight.Bold)
                val actinides = allElements.filter { it.number in 90..103 }
                    .associateBy { it.number - 86 }
                PeriodicRow("An", actinides, matches, search.isNotBlank()) { selected = it }
            }

            Text(
                "Element families",
                modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 4.dp),
                fontWeight = FontWeight.Bold
            )
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
                    .padding(horizontal = 12.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                categoryColors.forEach { (category, color) ->
                    Row(verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                        Card(modifier = Modifier.size(10.dp),
                            colors = CardDefaults.cardColors(containerColor = color)) {}
                        Text(category, fontSize = 10.sp)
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
private fun PeriodicRow(
    periodLabel: String,
    elementsByGroup: Map<Int, Element>,
    matchingNumbers: Set<Int>,
    searchActive: Boolean,
    onElementClick: (Element) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        Text(periodLabel, modifier = Modifier.width(20.dp), fontSize = 10.sp)
        for (group in 1..18) {
            val element = elementsByGroup[group]
            if (element == null) {
                Spacer(Modifier.width(43.dp).height(56.dp))
            } else {
                val faded = searchActive && element.number !in matchingNumbers
                Card(
                    modifier = Modifier.width(43.dp).height(56.dp)
                        .clickable { onElementClick(element) },
                    shape = RoundedCornerShape(6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = (categoryColors[element.category]
                            ?: MaterialTheme.colorScheme.surfaceVariant).copy(
                            alpha = if (faded) 0.22f else 1f
                        )
                    )
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(3.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(element.number.toString(), fontSize = 7.sp, lineHeight = 8.sp)
                        Text(element.symbol, fontSize = 14.sp, lineHeight = 16.sp,
                            fontWeight = FontWeight.ExtraBold)
                        Text(element.name, fontSize = 6.sp, lineHeight = 7.sp, maxLines = 1)
                    }
                }
            }
        }
    }
}
