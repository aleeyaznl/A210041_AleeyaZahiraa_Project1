package com.example.a210041_aleeyazahiraazainol_drnazatul_project1

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.a210041_aleeyazahiraazainol_drnazatul_project1.screens.*

@Composable
fun AppNavigation(
    navController: NavHostController,
    viewModel: UserViewModel
) {

    NavHost(
        navController = navController,
        startDestination = "register"
    ) {

        composable("register") {

            RegisterScreen(
                navController,
                viewModel
            )
        }

        composable("home") {

            HomeScreen(
                navController,
                viewModel
            )
        }

        composable("donate") {

            DonateScreen(
                navController
            )
        }

        /* ================= CALCULATION ================= */

        composable(
            "calculation/{campaign}"
        ) {

            val campaign =
                it.arguments?.getString("campaign")
                    ?: ""

            CalculationScreen(
                navController,
                viewModel,
                campaign
            )
        }

        /* ================= SUMMARY ================= */

        composable(
            "summary/{campaign}/{amount}/{payment}"
        ) {

            val campaign =
                it.arguments?.getString("campaign")
                    ?: ""

            val amount =
                it.arguments?.getString("amount")
                    ?: ""

            val payment =
                it.arguments?.getString("payment")
                    ?: ""

            DonationSummaryScreen(
                navController,
                campaign,
                amount,
                payment
            )
        }

        /* ================= PROFILE ================= */

        composable("profile") {

            ProfileScreen(
                navController,
                viewModel
            )
        }
    }
}