package com.example.gymtrainertinderstyle

data class Trainer(
    val id: Int,
    val name: String,
    val age: Int,
    val experience: String,
    val price: String,
    val distance: String,
    val rating: Double,
    val tags: List<String>,
    val imageRes: Int // Resource ID for trainer_sample
)