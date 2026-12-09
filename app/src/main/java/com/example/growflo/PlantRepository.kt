
package com.example.growflo

class PlantRepository {

    private val cachedPlants = mutableListOf<GardenPlant>()

    fun getCachedPlants(): List<GardenPlant> {
        return cachedPlants.toList()
    }

    fun searchCachedPlants(query: String): List<GardenPlant> {
        return cachedPlants.filter { plant ->
            plant.name.contains(
                query,
                ignoreCase = true
            )
        }
    }

    fun cachePlant(plant: GardenPlant) {
        if (cachedPlants.none { it.id == plant.id }) {
            cachedPlants.add(plant)
        }
    }
}
