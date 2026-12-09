
package com.example.growflo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.growflo.ui.theme.GrowFloTheme

data class GardenPlant(
    val id: Int,
    val name: String,
    val zone: String,
    val sunlight: String,
    val watering: String,
    val soil: String,
    val spacing: String
)

private val samplePlants = listOf(
    GardenPlant(
        id = 1,
        name = "Strawberry",
        zone = "4-9",
        sunlight = "Full Sun",
        watering = "About 1 inch per week",
        soil = "Well-drained soil",
        spacing = "12-18 inches"
    ),
    GardenPlant(
        id = 2,
        name = "Blueberry",
        zone = "4-9",
        sunlight = "Full Sun",
        watering = "Keep soil consistently moist",
        soil = "Acidic soil",
        spacing = "3-5 feet"
    ),
    GardenPlant(
        id = 3,
        name = "Lavender",
        zone = "5-9",
        sunlight = "Full Sun",
        watering = "Water when soil is dry",
        soil = "Well-drained soil",
        spacing = "12-24 inches"
    )
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GrowFloTheme {
                GrowFloApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GrowFloApp() {

    val context = LocalContext.current

    val repository = remember {
        PlantRepository().apply {
            samplePlants.forEach { plant ->
                cachePlant(plant)
            }
        }
    }

    var selectedTab by rememberSaveable {
        mutableStateOf("Home")
    }

    var selectedZone by rememberSaveable {
        mutableStateOf("")
    }

    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    var selectedPlant by remember {
        mutableStateOf<GardenPlant?>(null)
    }

    var expanded by remember {
        mutableStateOf(false)
    }

    var savedIds by rememberSaveable {
        mutableStateOf(listOf<Int>())
    }

    val zones = remember {
        (1..13).flatMap { zone ->
            listOf("${zone}A", "${zone}B")
        }
    }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                listOf(
                    "Home",
                    "Browse",
                    "My Garden"
                ).forEach { tab ->

                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = {
                            selectedTab = tab
                            selectedPlant = null
                        },
                        icon = {
                            Text(
                                when (tab) {
                                    "Home" -> "⌂"
                                    "Browse" -> "⌕"
                                    else -> "✿"
                                }
                            )
                        },
                        label = {
                            Text(tab)
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor =
                                MaterialTheme.colorScheme.onPrimary,
                            selectedTextColor =
                                MaterialTheme.colorScheme.onPrimary,
                            unselectedIconColor =
                                MaterialTheme.colorScheme.onPrimary,
                            unselectedTextColor =
                                MaterialTheme.colorScheme.onPrimary,
                            indicatorColor =
                                MaterialTheme.colorScheme.primary
                        )
                    )
                }
            }
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.TopCenter
        ) {

            Column(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Text(
                    text = "GrowFlo",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )

                if (selectedPlant != null) {

                    val plant = selectedPlant!!

                    Box(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        IconButton(
                            onClick = {
                                selectedPlant = null
                            },
                            modifier = Modifier.align(Alignment.TopStart)
                        ) {
                            Icon(
                                imageVector =
                                    Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription =
                                    "Return to previous screen",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    Text(
                        text = "Planting Details",
                        style = MaterialTheme.typography.headlineMedium,
                        textAlign = TextAlign.Center
                    )

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 3.dp
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment =
                                Alignment.CenterHorizontally,
                            verticalArrangement =
                                Arrangement.spacedBy(12.dp)
                        ) {

                            Text(
                                text = plant.name,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center
                            )

                            HorizontalDivider()

                            Text(
                                text = "Hardiness Zone: ${plant.zone}",
                                textAlign = TextAlign.Center
                            )

                            Text(
                                text = "Sunlight: ${plant.sunlight}",
                                textAlign = TextAlign.Center
                            )

                            Text(
                                text = "Watering: ${plant.watering}",
                                textAlign = TextAlign.Center
                            )

                            Text(
                                text = "Soil: ${plant.soil}",
                                textAlign = TextAlign.Center
                            )

                            Text(
                                text = "Spacing: ${plant.spacing}",
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                } else {

                    when (selectedTab) {

                        "Home" -> {

                            Text(
                                text = "Select a zone to get started:",
                                textAlign = TextAlign.Center
                            )

                            ExposedDropdownMenuBox(
                                expanded = expanded,
                                onExpandedChange = {
                                    expanded = it
                                }
                            ) {

                                OutlinedTextField(
                                    value = selectedZone,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = {
                                        Text("USDA Hardiness Zone")
                                    },
                                    trailingIcon = {
                                        ExposedDropdownMenuDefaults
                                            .TrailingIcon(expanded)
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .menuAnchor(
                                            ExposedDropdownMenuAnchorType
                                                .PrimaryNotEditable
                                        )
                                )

                                ExposedDropdownMenu(
                                    expanded = expanded,
                                    onDismissRequest = {
                                        expanded = false
                                    }
                                ) {

                                    zones.forEach { zone ->

                                        DropdownMenuItem(
                                            text = {
                                                Text("Zone $zone")
                                            },
                                            onClick = {
                                                selectedZone = zone
                                                expanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        "Browse" -> {

                            Text(
                                text = "Browse",
                                style =
                                    MaterialTheme.typography.headlineMedium,
                                textAlign = TextAlign.Center
                            )

                            Text(
                                text = if (selectedZone.isBlank()) {
                                    "Select a USDA zone on Home."
                                } else {
                                    "Selected Zone: $selectedZone"
                                },
                                textAlign = TextAlign.Center
                            )

                            OutlinedTextField(
                                value = searchQuery,
                                onValueChange = {
                                    searchQuery = it
                                },
                                label = {
                                    Text("Search Plants")
                                },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )

                            val filteredPlants =
                                repository.searchCachedPlants(searchQuery)

                            if (
                                searchQuery.isNotBlank() &&
                                filteredPlants.isEmpty()
                            ) {

                                val isOnline =
                                    NetworkUtils.isInternetAvailable(context)

                                Text(
                                    text = if (isOnline) {
                                        "This plant is not in your local cache. " +
                                                "Online plant search is not available yet."
                                    } else {
                                        "Plant information unavailable offline. " +
                                                "This plant hasn't been downloaded yet. " +
                                                "Connect to the internet to search for new plants."
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .semantics {
                                            liveRegion = LiveRegionMode.Polite
                                        },
                                    textAlign = TextAlign.Center,
                                    color =
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            LazyColumn(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment =
                                    Alignment.CenterHorizontally,
                                verticalArrangement =
                                    Arrangement.spacedBy(10.dp)
                            ) {

                                items(filteredPlants) { plant ->

                                    PlantCard(
                                        plant = plant,
                                        saved = plant.id in savedIds,
                                        onDetails = {
                                            selectedPlant = plant
                                        },
                                        onSave = {
                                            savedIds =
                                                if (plant.id in savedIds) {
                                                    savedIds - plant.id
                                                } else {
                                                    savedIds + plant.id
                                                }
                                        }
                                    )
                                }
                            }
                        }

                        "My Garden" -> {

                            Text(
                                text = "My Garden",
                                style =
                                    MaterialTheme.typography.headlineMedium,
                                textAlign = TextAlign.Center
                            )

                            val gardenPlants =
                                samplePlants.filter { plant ->
                                    plant.id in savedIds
                                }

                            if (gardenPlants.isEmpty()) {
                                Text(
                                    text = "No plants saved yet.",
                                    textAlign = TextAlign.Center
                                )
                            }

                            LazyColumn(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment =
                                    Alignment.CenterHorizontally,
                                verticalArrangement =
                                    Arrangement.spacedBy(10.dp)
                            ) {

                                items(gardenPlants) { plant ->

                                    PlantCard(
                                        plant = plant,
                                        saved = true,
                                        onDetails = {
                                            selectedPlant = plant
                                        },
                                        onSave = {
                                            savedIds = savedIds - plant.id
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PlantCard(
    plant: GardenPlant,
    saved: Boolean,
    onDetails: () -> Unit,
    onSave: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Box(
            modifier = Modifier.fillMaxWidth()
        ) {

            IconButton(
                onClick = onSave,
                modifier = Modifier.align(Alignment.TopEnd)
            ) {

                Icon(
                    imageVector = if (saved) {
                        Icons.Default.Remove
                    } else {
                        Icons.Default.Add
                    },
                    contentDescription = if (saved) {
                        "Remove ${plant.name} from My Garden"
                    } else {
                        "Add ${plant.name} to My Garden"
                    },
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = 16.dp,
                        end = 16.dp,
                        top = 48.dp,
                        bottom = 16.dp
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement =
                    Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = plant.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Hardiness Zone: ${plant.zone}",
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Sunlight: ${plant.sunlight}",
                    textAlign = TextAlign.Center
                )

                TextButton(
                    onClick = onDetails
                ) {
                    Text("Planting Details")
                }
            }
        }
    }
}
