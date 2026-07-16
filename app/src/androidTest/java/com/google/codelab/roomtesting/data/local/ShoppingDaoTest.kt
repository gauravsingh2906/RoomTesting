package com.google.codelab.roomtesting.data.local

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.SmallTest
import com.google.codelab.roomtesting.getOrAwaitValue
import com.google.common.truth.Truth.assertThat
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import org.junit.Rule
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
@SmallTest
class ShoppingDaoTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var database: ShoppingItemDatabase
    private lateinit var dao: ShoppingDao

    @Before
    fun setup() {

        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            ShoppingItemDatabase::class.java,
        ).allowMainThreadQueries().build()

        dao = database.shoppingDao()

    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun insertShoppingItem() = runBlocking {
        val shoppingItem = ShoppingItem(
            name = "toy",
            amount = 900,
            price = 1f,
            imageUrl = "url",
            id = 1
        )

        dao.insertShoppingItem(shoppingItem)

        val allShoppingItems = dao.observeAllShoppingItems().getOrAwaitValue()

        assertThat(allShoppingItems).contains(shoppingItem)
    }

    @Test
    fun deleteShoppingItem() = runBlocking {
        val shoppingItem = ShoppingItem(
            name = "toy",
            amount = 900,
            price = 1f,
            imageUrl = "url",
            id = 1
        )

        dao.insertShoppingItem(shoppingItem)

        dao.deleteShoppingItem(shoppingItem)

        val allShoppingItems = dao.observeAllShoppingItems().getOrAwaitValue()

        assertThat(allShoppingItems).doesNotContain(shoppingItem)

    }


    @Test
    fun observeTotalPriceSum() = runBlocking {

        val shoppingItem1 = ShoppingItem(
            name = "toy",
            amount = 900,
            price = 1f,
            imageUrl = "url",
            id = 1
        )

        val shoppingItem2 = ShoppingItem(
            name = "car",
            amount = 1000,
            price = 2f,
            imageUrl = "url0",
            id = 2
        )

        dao.insertShoppingItem(shoppingItem1)
        dao.insertShoppingItem(shoppingItem2)

        val totalAmount = dao.observeTotalPrice().getOrAwaitValue()

        assertThat(totalAmount).isEqualTo(900*1f + 1000*2f)


    }



//    @Test
//    fun insertShoppingItem() {
//        val shoppingItem = ShoppingItem(
//            name = "toy",
//            amount = 900,
//            price = 1f,
//            imageUrl = "url",
//            id = 1
//        )
//
//        runBlocking {
//            dao.insertShoppingItem(shoppingItem)
//        }
//
//        val allShoppingItems = dao.observeAllShoppingItems().getOrAwaitValue()
//
//        assertThat(allShoppingItems).contains(shoppingItem)
//    }

//    @Test
//    fun insertShoppingItem() = runTest {
//        val shoppingItem = ShoppingItem(
//            name = "toy",
//            amount = 900,
//            price = 1f,
//            imageUrl = "url",
//            id = 1
//        )
//        dao.insertShoppingItem(shoppingItem)
//
//        val allShoppingItems = dao.observeAllShoppingItems().getOrAwaitValue()
//
//        assertThat(allShoppingItems).contains(shoppingItem)
//    }





}