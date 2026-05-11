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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WordFormDialog(
    title: String,
    confirmButtonText: String,
    initialOriginalText: String = "",
    initialTranslation: String = "",
    initialShortExample: String = "",
    initialFullExample: String = "",
    initialDescription: String = "",
    initialIpaTranscription: String = "",
    initialNativeTranscription: String = "",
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
    var originalText by remember { mutableStateOf(initialOriginalText) }
    var translation by remember { mutableStateOf(initialTranslation) }
    var shortExample by remember { mutableStateOf(initialShortExample) }
    var fullExample by remember { mutableStateOf(initialFullExample) }
    var description by remember { mutableStateOf(initialDescription) }
    var ipaTranscription by remember { mutableStateOf(initialIpaTranscription) }
    var nativeTranscription by remember { mutableStateOf(initialNativeTranscription) }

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
                Text(confirmButtonText)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена")
            }
        },
        title = {
            Text(title)
        },
        text = {
            Column {
                OutlinedTextField(
                    value = originalText,
                    onValueChange = { originalText = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Слово") },
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = translation,
                    onValueChange = { translation = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Перевод") },
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = shortExample,
                    onValueChange = { shortExample = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Короткий пример") },
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = ipaTranscription,
                    onValueChange = { ipaTranscription = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("IPA транскрипция") },
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = nativeTranscription,
                    onValueChange = { nativeTranscription = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Транскрипция на родном языке") },
                    singleLine = true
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