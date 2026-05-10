package com.example.phonedictionary.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.phonedictionary.data.AppDatabase
import com.example.phonedictionary.data.LanguageEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LanguageViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val dao = db.languageDao()

    val languages = dao.getAllLanguages()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun addLanguage(name: String) {
        viewModelScope.launch {
            dao.insertLanguage(LanguageEntity(name = name))
        }
    }

    fun deleteLanguage(id: Long) {
        viewModelScope.launch {
            dao.deleteLanguage(id)
        }
    }
}