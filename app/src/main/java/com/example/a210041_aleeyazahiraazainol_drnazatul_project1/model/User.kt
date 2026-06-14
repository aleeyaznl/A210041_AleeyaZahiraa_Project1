package com.example.a210041_aleeyazahiraazainol_drnazatul_project1.model

data class Donation(
    val campaign: String,
    val amount: Double,
    val paymentMethod: String
)

data class User(
    val username: String,
    val password: String,
    val phone: String,
    val email: String,
    val donations: MutableList<Donation> = mutableListOf()
)