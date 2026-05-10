package com.example.phonedictionary.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddWordDialog(
    onDismiss: () -> Unit,
    onSave: (
        originalText: String,
        translation: String,
        shortExample: String,
        fullExample: String,
        description: String,
        ipaTranscription: String,
        nativeTranscription: String
    ) -> Unit
) {

    var originalText by remember { mutableStateOf("") }
    var translation by remember { mutableStateOf("") }
    var shortExample by remember { mutableStateOf("") }
    var fullExample by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var ipaTranscription by remember { mutableStateOf("") }
    var nativeTranscription by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,

        confirmButton = {
            Button(
                onClick = {
                    if (
                        originalText.isNotBlank() &&
                        translation.isNotBlank()
                    ) {
                        onSave(
                            originalText.trim(),
                            translation.trim(),
                            shortExample.trim(),
                            fullExample.trim(),
                            description.trim(),
                            ipaTranscription.trim(),
                            nativeTranscription.trim()
                        )
                    }
                }
            ) {
                Text("Сохранить")
            }
        },

        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена")
            }
        },

        title = {
            Text("Добавление слова")
        },

        text = {
            Column {

                OutlinedTextField(
                    value = originalText,
                    onValueChange = { originalText = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Слово") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = translation,
                    onValueChange = { translation = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Перевод") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = shortExample,
                    onValueChange = { shortExample = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Короткий пример") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = ipaTranscription,
                    onValueChange = { ipaTranscription = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("IPA транскрипция") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = nativeTranscription,
                    onValueChange = { nativeTranscription = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Транскрипция на родном языке") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = fullExample,
                    onValueChange = { fullExample = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Полный пример") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Описание слова") }
                )
            }
        }
    )
}