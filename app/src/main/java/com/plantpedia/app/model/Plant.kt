package com.plantpedia.app.model

data class Plant(
    val id: String,
    val name: String,
    val category: String,
    val summary: String,
    val description: String,
    val characteristics: String,
    val benefits: String,
    val habitat: String,
    val care: String,
    val imageRes: Int
)
