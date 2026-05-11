package com.example.phonedictionary.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.phonedictionary.data.AppDatabase
import com.example.phonedictionary.data.WordEntity
import kotlinx.coroutines.launch

class WordViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val dao = db.wordDao()

    fun getActiveWords(languageId: Long) = dao.getActiveWords(languageId)

    fun getLearnedWords(languageId: Long) = dao.getLearnedWords(languageId)

    fun addWord(
        languageId: Long,
        originalText: String,
        translation: String,
        shortExample: String,
        fullExample: String,
        description: String,
        ipaTranscription: String,
        nativeTranscription: String
    ) {
        viewModelScope.launch {
            dao.insertWord(
                WordEntity(
                    languageId = languageId,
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
    }

    fun updateWord(word: WordEntity) {
        viewModelScope.launch {
            dao.updateWord(word)
        }
    }

    fun markAsLearned(wordId: Long) {
        viewModelScope.launch {
            dao.markAsLearned(wordId)
        }
    }

    fun returnToLearning(wordId: Long) {
        viewModelScope.launch {
            dao.returnToLearning(wordId)
        }
    }

    fun deleteWord(wordId: Long) {
        viewModelScope.launch {
            dao.deleteWord(wordId)
        }
    }
}