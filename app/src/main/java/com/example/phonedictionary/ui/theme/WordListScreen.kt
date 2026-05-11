package com.example.phonedictionary.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.phonedictionary.data.WordEntity
import com.example.phonedictionary.viewmodel.WordViewModel

@Composable
fun WordListScreen(
    languageId: Long,
    languageName: String,
    viewModel: WordViewModel,
    onBackClick: () -> Unit
) {
    val activeWordsFlow = remember(languageId) {
        viewModel.getActiveWords(languageId)
    }

    val learnedWordsFlow = remember(languageId) {
        viewModel.getLearnedWords(languageId)
    }

    val activeWords by activeWordsFlow.collectAsState(initial = emptyList())
    val learnedWords by learnedWordsFlow.collectAsState(initial = emptyList())

        //???
    Spacer(modifier = Modifier.height(16.dp))
      /////

    var showLearned by remember { mutableStateOf(false) }
    var selectedWord by remember { mutableStateOf<WordEntity?>(null) }
    var editingWord by remember { mutableStateOf<WordEntity?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    val currentWords = if (showLearned) {
        learnedWords
    } else {
        activeWords
    }

    val filteredWords = currentWords.filter { word ->
        val query = searchQuery.trim().lowercase()

        query.isBlank() ||
                word.originalText.lowercase().contains(query) ||
                word.translation.lowercase().contains(query) ||
                word.shortExample.lowercase().contains(query) ||
                word.fullExample.lowercase().contains(query)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Button(onClick = onBackClick) {
            Text("Назад")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = languageName,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        WordSearchBar(
            query = searchQuery,
            onQueryChange = { searchQuery = it }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = {
            showAddDialog = true
        }) {
            Text("+ Добавить вручную")
        }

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

        if (filteredWords.isEmpty()) {
            Text(
                text = if (searchQuery.isBlank()) {
                    if (showLearned) {
                        "Выученных слов пока нет"
                    } else {
                        "Слов пока нет"
                    }
                } else {
                    "По запросу ничего не найдено"
                }
            )
        }

        LazyColumn {
            items(filteredWords) { word ->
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
                    onEditClick = {
                        editingWord = word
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
            onSave = { originalText,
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

    editingWord?.let { word ->
        EditWordDialog(
            word = word,
            onDismiss = {
                editingWord = null
            },
            onSave = { updatedWord ->
                viewModel.updateWord(updatedWord)
                editingWord = null
            }
        )
    }

    selectedWord?.let { word ->
        WordDetailsDialog(
            word = word,
            languageName = languageName,
            onClose = {
                selectedWord = null
            }
        )
    }
}