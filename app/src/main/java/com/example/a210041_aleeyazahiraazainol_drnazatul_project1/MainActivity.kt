package com.example.a210041_aleeyazahiraazainol_drnazatul_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.a210041_aleeyazahiraazainol_drnazatul_project1.ui.theme.A210041_aleeyazahiraazainol_drnazatul_project1Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            A210041_aleeyazahiraazainol_drnazatul_project1Theme {

                val navController =
                    rememberNavController()

                val viewModel: UserViewModel =
                    viewModel()

                AppNavigation(
                    navController,
                    viewModel
                )
            }
        }
    }
}