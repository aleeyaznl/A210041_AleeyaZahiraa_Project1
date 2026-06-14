package com.example.a210041_aleeyazahiraazainol_drnazatul_project1.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DonateScreen(
    navController: NavController
) {

    val campaigns = listOf(
        Pair("Sudan Aid", "Help families in crisis"),
        Pair("Palestinian Aid", "Emergency food support"),
        Pair("Malaysia Relief", "Local community aid")
    )

    Scaffold(

        bottomBar = {

            NavigationBar {

                NavigationBarItem(
                    selected = false,
                    onClick = {
                        navController.navigate("home")
                    },
                    icon = {
                        Icon(Icons.Filled.Home, null)
                    },
                    label = {
                        Text("Home")
                    }
                )

                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {
                        Icon(Icons.Filled.Favorite, null)
                    },
                    label = {
                        Text("Donate")
                    }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {
                        navController.navigate("profile")
                    },
                    icon = {
                        Icon(Icons.Filled.Person, null)
                    },
                    label = {
                        Text("You")
                    }
                )
            }
        }

    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp),

            verticalArrangement =
                Arrangement.spacedBy(20.dp)
        ) {

            /* ================= TITLE ================= */

            item {

                Text(
                    "Linkees Donate ♡",
                    style = MaterialTheme.typography.headlineMedium
                )
            }

            /* ================= CAMPAIGN ================= */

            item {

                LazyRow(
                    horizontalArrangement =
                        Arrangement.spacedBy(16.dp)
                ) {

                    items(campaigns) {

                        DonationCard(
                            navController,
                            it.first,
                            it.second
                        )
                    }
                }
            }

            /* ================= PROGRESS ================= */

            item {

                Card(
                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(28.dp),

                    elevation =
                        CardDefaults.cardElevation(8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(22.dp)
                    ) {

                        Text(
                            "Donation Progress",
                            style =
                                MaterialTheme.typography.titleLarge
                        )

                        Spacer(
                            modifier = Modifier.height(14.dp)
                        )

                        LinearProgressIndicator(
                            progress = { 0.67f },

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                        )

                        Spacer(
                            modifier = Modifier.height(10.dp)
                        )

                        Text(
                            "67% funded"
                        )
                    }
                }
            }

            /* ================= STREAK ================= */

            item {

                Card(
                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(28.dp),

                    elevation =
                        CardDefaults.cardElevation(8.dp)
                ) {

                    Box(
                        modifier = Modifier
                            .background(
                                Brush.horizontalGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.primaryContainer,
                                        MaterialTheme.colorScheme.secondaryContainer
                                    )
                                )
                            )
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),

                            verticalAlignment =
                                Alignment.CenterVertically
                        ) {

                            Icon(
                                Icons.Filled.LocalFireDepartment,
                                contentDescription = null,

                                modifier = Modifier.size(50.dp)
                            )

                            Spacer(
                                modifier = Modifier.width(18.dp)
                            )

                            Column {

                                Text(
                                    "Donation Streak 🔥",
                                    style =
                                        MaterialTheme.typography.titleLarge
                                )

                                Spacer(
                                    modifier = Modifier.height(6.dp)
                                )

                                Text(
                                    "5 days in a row!"
                                )

                                Text(
                                    "Keep spreading kindness 💖"
                                )
                            }
                        }
                    }
                }
            }

            /* ================= CHART ================= */

            item {

                Card(
                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(28.dp),

                    elevation =
                        CardDefaults.cardElevation(8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(24.dp)
                    ) {

                        Text(
                            "Global Donations 🌍",
                            style =
                                MaterialTheme.typography.titleLarge
                        )

                        Spacer(
                            modifier = Modifier.height(20.dp)
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp),

                            horizontalArrangement =
                                Arrangement.SpaceEvenly,

                            verticalAlignment =
                                Alignment.Bottom
                        ) {

                            ChartBar(0.8f, "Asia")

                            ChartBar(0.6f, "Europe")

                            ChartBar(0.9f, "Africa")

                            ChartBar(0.5f, "US")
                        }
                    }
                }
            }

            /* ================= BUTTON ================= */

            item {

                Button(
                    onClick = {

                        navController.navigate(
                            "calculation/Quick Donation"
                        )
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),

                    shape = RoundedCornerShape(20.dp)
                ) {

                    Text(
                        "Donate with →",
                        style =
                            MaterialTheme.typography.titleMedium
                    )
                }
            }

            item {

                Spacer(
                    modifier = Modifier.height(80.dp)
                )
            }
        }
    }
}

/* ================= DONATION CARD ================= */

@Composable
fun DonationCard(
    navController: NavController,
    title: String,
    desc: String
) {

    Card(
        modifier = Modifier
            .width(220.dp)
            .height(220.dp),

        shape = RoundedCornerShape(28.dp),

        elevation =
            CardDefaults.cardElevation(8.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),

            verticalArrangement =
                Arrangement.SpaceBetween
        ) {

            Column {

                Text(
                    title,
                    style =
                        MaterialTheme.typography.titleLarge
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Text(
                    desc,
                    style =
                        MaterialTheme.typography.bodyLarge
                )
            }

            Button(
                onClick = {

                    navController.navigate(
                        "calculation/$title"
                    )
                },

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(16.dp)
            ) {

                Text("Donate")
            }
        }
    }
}

/* ================= CHART BAR ================= */

@Composable
fun ChartBar(
    value: Float,
    label: String
) {

    Column(
        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .width(35.dp)
                .height((value * 140).dp)
                .background(
                    MaterialTheme.colorScheme.primary,
                    RoundedCornerShape(12.dp)
                )
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        Text(
            label,
            style =
                MaterialTheme.typography.bodyLarge
        )
    }
}