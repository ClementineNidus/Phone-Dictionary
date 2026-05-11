package com.example.phonedictionary.ui.theme

import androidx.compose.runtime.Composable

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
    WordFormDialog(
        title = "Добавление слова",
        confirmButtonText = "Сохранить",
        onDismiss = onDismiss,
        onSave = onSave
    )
}