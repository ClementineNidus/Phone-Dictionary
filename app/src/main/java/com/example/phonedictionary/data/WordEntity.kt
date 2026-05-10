package com.example.phonedictionary.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "words",
    foreignKeys = [
        ForeignKey(
            entity = LanguageEntity::class,
            parentColumns = ["id"],
            childColumns = ["languageId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["languageId"])
    ]
)
data class WordEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val languageId: Long,
    val originalText: String,
    val translation: String,
    val shortExample: String = "",
    val fullExample: String = "",
    val description: String = "",
    val ipaTranscription: String = "",
    val nativeTranscription: String = "",
    val audioUrl: String = "",
    val isLearned: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)