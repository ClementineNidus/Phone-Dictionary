package com.example.phonedictionary.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.phonedictionary.data.WordEntity
import com.example.phonedictionary.viewmodel.WordViewModel

import androidx.compose.ui.platform.LocalContext
import com.example.phonedictionary.translation.TextToSpeechHelper

@Composable
fun WordListScreen(

    languageId: Long,
    languageName: String,
    viewModel: WordViewModel,
    onBackClick: () -> Unit
)
{


    val activeWords by viewModel.getActiveWords(languageId).collectAsState()
    val learnedWords by viewModel.getLearnedWords(languageId).collectAsState()



    var showLearned by remember { mutableStateOf(false) }
    var selectedWord by remember { mutableStateOf<WordEntity?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Button(onClick = onBackClick) {
            Text("Назад")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = languageName,
            style = MaterialTheme.typography.headlineMedium
        )

            ///
        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = {
            showAddDialog = true
        }) {
            Text("+ Добавить вручную")
        }

        Spacer(modifier = Modifier.height(16.dp))
        ////


        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Button(onClick = { showLearned = false }) {
                Text("Изучаю")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = { showLearned = true }) {
                Text("Выученные")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            val words = if (showLearned) learnedWords else activeWords

            items(words) { word ->
                WordCard(
                    word = word,
                    isLearnedList = showLearned,
                    onClick = {
                        selectedWord = word
                    },
                    onLearnedClick = {
                        if (showLearned) {
                            viewModel.returnToLearning(word.id)
                        } else {
                            viewModel.markAsLearned(word.id)
                        }
                    },
                    onDeleteClick = {
                        viewModel.deleteWord(word.id)
                    }
                )
            }
        }
    }

    if (showAddDialog) {
        AddWordDialog(

            onDismiss = {
                showAddDialog = false
            },

            onSave = {
                    originalText,
                    translation,
                    shortExample,
                    fullExample,
                    description,
                    ipaTranscription,
                    nativeTranscription ->

                viewModel.addWord(
                    languageId = languageId,
                    originalText = originalText,
                    translation = translation,
                    shortExample = shortExample,
                    fullExample = fullExample,
                    description = description,
                    ipaTranscription = ipaTranscription,
                    nativeTranscription = nativeTranscription
                )

                showAddDialog = false
            }
        )
    }

    selectedWord?.let { word ->
        WordDetailsDialog(
            word = word,
            languageName = languageName,
            onClose = { selectedWord = null }
        )
    }
}

