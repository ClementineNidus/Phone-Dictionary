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

    var originalText by remember { mutableStateOf("") }
    var translation by remember { mutableStateOf("") }
    var shortExample by remember { mutableStateOf("") }
    var fullExample by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var ipaTranscription by remember { mutableStateOf("") }
    var nativeTranscription by remember { mutableStateOf("") }

    var showLearned by remember { mutableStateOf(false) }
    var selectedWord by remember { mutableStateOf<WordEntity?>(null) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Button(onClick = onBackClick) {
            Text("Назад")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = languageName,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = originalText,
            onValueChange = { originalText = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Слово") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = translation,
            onValueChange = { translation = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Перевод") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = shortExample,
            onValueChange = { shortExample = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Короткий пример: 2–4 слова") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = ipaTranscription,
            onValueChange = { ipaTranscription = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("IPA транскрипция") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = nativeTranscription,
            onValueChange = { nativeTranscription = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Транскрипция на родном языке") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = fullExample,
            onValueChange = { fullExample = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Полный пример / предложение") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = description,
            onValueChange = { description = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Описание слова") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            if (originalText.isNotBlank() && translation.isNotBlank()) {
                viewModel.addWord(
                    languageId = languageId,
                    originalText = originalText.trim(),
                    translation = translation.trim(),
                    shortExample = shortExample.trim(),
                    fullExample = fullExample.trim(),
                    description = description.trim(),
                    ipaTranscription = ipaTranscription.trim(),
                    nativeTranscription = nativeTranscription.trim()
                )

                originalText = ""
                translation = ""
                shortExample = ""
                fullExample = ""
                description = ""
                ipaTranscription = ""
                nativeTranscription = ""
            }
        }) {
            Text("Добавить слово")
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

        LazyColumn {
            val words = if (showLearned) learnedWords else activeWords

            items(words) { word ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .clickable {
                            selectedWord = word
                        }
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = word.originalText,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(text = word.translation)

                        if (word.shortExample.isNotBlank()) {
                            Text(text = word.shortExample)
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row {
                            if (showLearned) {
                                Button(onClick = {
                                    viewModel.returnToLearning(word.id)
                                }) {
                                    Text("Вернуть")
                                }
                            } else {
                                Button(onClick = {
                                    viewModel.markAsLearned(word.id)
                                }) {
                                    Text("Выучил")
                                }
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            Button(onClick = {
                                viewModel.deleteWord(word.id)
                            }) {
                                Text("Удалить")
                            }
                        }
                    }
                }
            }
        }
    }

    selectedWord?.let { word ->
        WordDetailsDialog(
            word = word,
            languageName = languageName,
            onClose = { selectedWord = null }
        )
    }
}

