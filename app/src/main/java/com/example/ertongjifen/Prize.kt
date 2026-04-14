package com.example.ertongjifen

data class Prize(
    val id: String,
    val name: String,
    val points: Int,
    val redeemed: Boolean = false
)
