package com.example.rooomexample

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface QuotesDao {

    @Insert
    suspend fun insertQuote(quote: Quote)

    @Delete
    suspend fun deleteQuote(quote: Quote)

    /*@Update
    suspend fun updateQuote(quote: Quote)*/

    @Query("SELECT * FROM quotes")
     fun getQuotes() : LiveData<List<Quote>>

    @Query("SELECT * FROM quotes where id = :quoteId")
     fun getQuoteById(quoteId: Int) : Quote


}