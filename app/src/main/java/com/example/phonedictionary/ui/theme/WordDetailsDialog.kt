package com.example.phonedictionary.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.phonedictionary.data.WordEntity
import com.example.phonedictionary.translation.TextToSpeechHelper
import java.util.Locale

@Composable
fun WordDetailsDialog(
    word: WordEntity,
    languageName: String,
    onClose: () -> Unit
) {
    val context = LocalContext.current
    val locale = remember(languageName) {
        getLocaleByLanguageName(languageName)
    }

    val ttsHelper = remember(locale) {
        TextToSpeechHelper(context, locale)
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsHelper.shutdown()
        }
    }

    AlertDialog(
        onDismissRequest = onClose,
        confirmButton = {
            Button(onClick = onClose) {
                Text("Закрыть")
            }
        },
        title = {
            Text(word.originalText)
        },
        text = {
            Column {
                Text("Перевод: ${word.translation}")

                if (word.ipaTranscription.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("IPA: ${word.ipaTranscription}")
                }

                if (word.nativeTranscription.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Как читается: ${word.nativeTranscription}")
                }

                if (word.shortExample.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Короткий пример: ${word.shortExample}")
                }

                if (word.fullExample.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Пример: ${word.fullExample}")
                }

                if (word.description.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Описание: ${word.description}")
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(onClick = {
                    val textToSpeak = if (word.fullExample.isNotBlank()) {
                        word.fullExample
                    } else {
                        word.originalText
                    }

                    ttsHelper.speak(textToSpeak)
                }) {
                    Text("▶ Прослушать")
                }
            }
        }
    )
}

private fun getLocaleByLanguageName(languageName: String): Locale {
    val normalized = languageName.trim().lowercase()

    return when {
        normalized.contains("english") ||
                normalized.contains("англий") ||
                normalized.contains("англ") -> Locale.US

        normalized.contains("deutsch") ||
                normalized.contains("german") ||
                normalized.contains("немец") ||
                normalized.contains("німець") -> Locale.GERMANY

        normalized.contains("français") ||
                normalized.contains("francais") ||
                normalized.contains("french") ||
                normalized.contains("франц") -> Locale.FRANCE

        normalized.contains("spanish") ||
                normalized.contains("español") ||
                normalized.contains("espanol") ||
                normalized.contains("испан") -> Locale("es", "ES")

        normalized.contains("ukrainian") ||
                normalized.contains("україн") ||
                normalized.contains("украин") -> Locale("uk", "UA")

        normalized.contains("russian") ||
                normalized.contains("русск") ||
                normalized.contains("росій") -> Locale("ru", "RU")

        normalized.contains("polish") ||
                normalized.contains("polski") ||
                normalized.contains("поль") -> Locale("pl", "PL")

        else -> Locale.US
    }
}