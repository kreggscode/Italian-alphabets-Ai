package com.kreggscode.italianalphabets.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.kreggscode.italianalphabets.presentation.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CGSoundsScreen(
    viewModel: MainViewModel,
    navController: NavController
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("C and G Pronunciation", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.background,
                            MaterialTheme.colorScheme.surface
                        )
                    )
                ),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                InfoCard(
                    title = "C Pronunciation",
                    content = "• Before E, I: soft [tʃ] like 'ch' in 'chair'\n  Examples: ciao, cena, città\n• Before A, O, U: hard [k]\n  Examples: casa, cosa, cuore\n• CH: always hard [k]\n  Examples: che, chi, perché"
                )
            }
            item {
                InfoCard(
                    title = "G Pronunciation",
                    content = "• Before E, I: soft [dʒ] like 'j' in 'jump'\n  Examples: gelato, giorno\n• Before A, O, U: hard [ɡ]\n  Examples: gatto, gonna, gusto\n• GH: always hard [ɡ]\n  Examples: spaghetti, ghiaccio"
                )
            }
        }
    }
}
