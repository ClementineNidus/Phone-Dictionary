package com.example.phonedictionary.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.phonedictionary.data.WordEntity

@Composable
fun WordCard(
    word: WordEntity,
    isLearnedList: Boolean,
    onClick: () -> Unit,
    onLearnedClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .clickable {
                onClick()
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
                Button(onClick = onLearnedClick) {
                    Text(
                        text = if (isLearnedList) {
                            "Вернуть"
                        } else {
                            "Выучил"
                        }
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(onClick = onEditClick) {
                    Text("Изменить")
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(onClick = onDeleteClick) {
                    Text("Удалить")
                }
            }
        }
    }
}