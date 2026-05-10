package com.example.phonedictionary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.phonedictionary.ui.theme.PhoneDictionaryTheme


import com.example.phonedictionary.viewmodel.LanguageViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.phonedictionary.ui.theme.LanguageListScreen
import com.example.phonedictionary.ui.theme.WordListScreen
import com.example.phonedictionary.viewmodel.WordViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PhoneDictionaryTheme {
                val navController = rememberNavController()

                val languageViewModel: LanguageViewModel = viewModel()
                val wordViewModel: WordViewModel = viewModel()

                NavHost(
                    navController = navController,
                    startDestination = "languages"
                ) {
                    composable("languages") {
                        LanguageListScreen(
                            viewModel = languageViewModel,
                            onLanguageClick = { languageId, languageName ->
                                navController.navigate("words/$languageId/$languageName")
                            }
                        )
                    }

                    composable("words/{languageId}/{languageName}") { backStackEntry ->
                        val languageId = backStackEntry.arguments
                            ?.getString("languageId")
                            ?.toLongOrNull()
                            ?: 0L

                        val languageName = backStackEntry.arguments
                            ?.getString("languageName")
                            ?: "Язык"

                        WordListScreen(
                            languageId = languageId,
                            languageName = languageName,
                            viewModel = wordViewModel,
                            onBackClick = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}