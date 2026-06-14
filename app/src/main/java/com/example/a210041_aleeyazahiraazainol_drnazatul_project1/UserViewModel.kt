package com.example.a210041_aleeyazahiraazainol_drnazatul_project1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.a210041_aleeyazahiraazainol_drnazatul_project1.model.Donation
import com.example.a210041_aleeyazahiraazainol_drnazatul_project1.model.User

class UserViewModel : ViewModel() {

    var user by mutableStateOf<User?>(null)
        private set

    fun updateUser(
        username: String,
        password: String,
        phone: String,
        email: String
    ) {

        user = User(
            username,
            password,
            phone,
            email
        )
    }

    fun addDonation(
        campaign: String,
        amount: Double,
        paymentMethod: String
    ) {

        user?.donations?.add(

            Donation(
                campaign,
                amount,
                paymentMethod
            )
        )

        user = user
    }
}