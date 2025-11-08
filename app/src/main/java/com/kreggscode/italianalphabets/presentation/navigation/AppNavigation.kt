package com.kreggscode.italianalphabets.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kreggscode.italianalphabets.presentation.screens.*
import com.kreggscode.italianalphabets.presentation.viewmodel.MainViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Alphabet : Screen("alphabet")
    object Accents : Screen("accents")
    object Words : Screen("words")
    object Scanner : Screen("scanner")
    object Chat : Screen("chat")
    object Pronunciation : Screen("pronunciation")
    object CGSounds : Screen("cg_sounds")
    object DoubleConsonants : Screen("double_consonants")
    object Phrases : Screen("phrases")
    object Numbers : Screen("numbers")
    object Greetings : Screen("greetings")
    object Quiz : Screen("quiz")
}

@Composable
fun AppNavigation(viewModel: MainViewModel) {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable(Screen.Alphabet.route) {
            AlphabetScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable(Screen.Accents.route) {
            AccentsScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable(Screen.Words.route) {
            WordsScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable(Screen.Chat.route) {
            ChatScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable(Screen.Pronunciation.route) {
            PronunciationScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable(Screen.CGSounds.route) {
            CGSoundsScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable(Screen.DoubleConsonants.route) {
            DoubleConsonantsScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable(Screen.Phrases.route) {
            PhrasesScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
    }
}
