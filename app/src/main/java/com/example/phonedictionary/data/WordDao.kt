package com.example.phonedictionary.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface WordDao {

    @Query(
        """
        SELECT * FROM words
        WHERE languageId = :languageId AND isLearned = 0
        ORDER BY createdAt DESC
        """
    )
    fun getActiveWords(languageId: Long): Flow<List<WordEntity>>

    @Query(
        """
        SELECT * FROM words
        WHERE languageId = :languageId AND isLearned = 1
        ORDER BY createdAt DESC
        """
    )
    fun getLearnedWords(languageId: Long): Flow<List<WordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWord(word: WordEntity)

    @Update
    suspend fun updateWord(word: WordEntity)

    @Query("UPDATE words SET isLearned = 1 WHERE id = :wordId")
    suspend fun markAsLearned(wordId: Long)

    @Query("UPDATE words SET isLearned = 0 WHERE id = :wordId")
    suspend fun returnToLearning(wordId: Long)

    @Query("DELETE FROM words WHERE id = :wordId")
    suspend fun deleteWord(wordId: Long)


}