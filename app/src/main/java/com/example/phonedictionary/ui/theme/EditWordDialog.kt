package com.example.phonedictionary.ui.theme

import androidx.compose.runtime.Composable
import com.example.phonedictionary.data.WordEntity

@Composable
fun EditWordDialog(
    word: WordEntity,
    onDismiss: () -> Unit,
    onSave: (WordEntity) -> Unit
) {
    WordFormDialog(
        title = "Редактирование слова",
        confirmButtonText = "Сохранить",
        initialOriginalText = word.originalText,
        initialTranslation = word.translation,
        initialShortExample = word.shortExample,
        initialFullExample = word.fullExample,
        initialDescription = word.description,
        initialIpaTranscription = word.ipaTranscription,
        initialNativeTranscription = word.nativeTranscription,
        onDismiss = onDismiss,
        onSave = { originalText,
                   translation,
                   shortExample,
                   fullExample,
                   description,
                   ipaTranscription,
                   nativeTranscription ->

            onSave(
                word.copy(
                    originalText = originalText,
                    translation = translation,
                    shortExample = shortExample,
                    fullExample = fullExample,
                    description = description,
                    ipaTranscription = ipaTranscription,
                    nativeTranscription = nativeTranscription
                )
            )
        }
    )
}