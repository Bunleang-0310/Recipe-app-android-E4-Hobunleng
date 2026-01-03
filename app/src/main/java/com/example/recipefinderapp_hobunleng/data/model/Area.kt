package com.example.recipefinderapp_hobunleng.data.model

data class Area(
    val strArea: String
) {
    companion object {
        val defaultAreas = listOf(
            Area("American"),
            Area("British"),
            Area("Canadian"),
            Area("Chinese"),
            Area("Croatian"),
            Area("Dutch"),
            Area("Egyptian"),
            Area("Filipino"),
            Area("French"),
            Area("Greek"),
            Area("Indian"),
            Area("Irish"),
            Area("Italian"),
            Area("Jamaican"),
            Area("Japanese"),
            Area("Kenyan"),
            Area("Malaysian"),
            Area("Mexican"),
            Area("Moroccan"),
            Area("Polish"),
            Area("Portuguese"),
            Area("Russian"),
            Area("Spanish"),
            Area("Thai"),
            Area("Tunisian"),
            Area("Turkish"),
            Area("Ukrainian"),
            Area("Vietnamese")
        )
    }
}
