package com.example.rooomexample

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room

import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class QuotesDaoTest {

    lateinit var quoteDatabase: QuoteDatabase
    lateinit var quotesDao: QuotesDao


    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @Before
    fun setup(){

        quoteDatabase = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            QuoteDatabase::class.java
        ).allowMainThreadQueries().build()

        quotesDao = quoteDatabase.quotesDao()

    }

    @Test
    fun insertQuote_expectedSingleQuote() = runBlocking{

        val quote = Quote(1, "This is test", "XYZ")
        quotesDao.insertQuote(quote)

        val result = quotesDao.getQuotes().getOrAwaitValue()

        Assert.assertEquals(1, result.size)

        Assert.assertEquals("This is test", result[0].text)
    }

    @Test
    fun deleteQuote_expectedNoResult() = runBlocking {

        val quote = Quote(1, "This is test", "XYZ")
        quotesDao.insertQuote(quote)



        quotesDao.deleteQuote(quote)

        val result = quotesDao.getQuotes().getOrAwaitValue()

        Assert.assertEquals(0, result.size)
    }


    @After
    fun tearDown(){

        quoteDatabase.close()
    }
}