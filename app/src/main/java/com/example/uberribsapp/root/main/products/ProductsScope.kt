package com.example.uberribsapp.root.main.products

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.room.Room
import com.example.uberribsapp.data.dao.ProductDao
import com.example.uberribsapp.data.entity.ProductEntity
import com.example.uberribsapp.data.local.UberRibsDatabase
import com.example.uberribsapp.data.repository.ProductRepository
import com.example.uberribsapp.util.ComposePresenter

// Instantiates RIB classes
// Provides the dependencies for database operations.
@motif.Scope
interface ProductsScope {

    fun presenter(): ComposePresenter
    fun productDao(): ProductDao
    fun productRepository(): ProductRepository
    fun uberRibsDatabase(): UberRibsDatabase

    fun router(): ProductsRouter
    fun interactor(): ProductsInteractor

    @motif.Objects
    abstract class Object {
        abstract fun router(): ProductsRouter

        abstract fun interactor(): ProductsInteractor

        // Creates database object
        fun provideUberRibsDatabase(context: Context): UberRibsDatabase {
            return Room.databaseBuilder(
                context,
                UberRibsDatabase::class.java,
                "uber_ribs_database"
            ).build()
        }

        fun provideProductDao(database: UberRibsDatabase): ProductDao {
            return database.productDao()
        }

        fun provideProductRepository(productDao: ProductDao): ProductRepository {
            return ProductRepository(productDao)
        }

        // Shows product list
        fun presenter(
            products : List<ProductEntity>
        ): ComposePresenter{
            return object: ComposePresenter() {
                override val composable: @Composable () -> Unit = {
                    ProductsView(products)
                }

            }
        }
    }
}

// Manages providing dependencies.
class ProductsScopeImpl(private val context: Context) : ProductsScope.Object(), ProductsScope {
    override fun presenter(): ComposePresenter {
        return object : ComposePresenter() {
            override val composable: @Composable () -> Unit = {
                ProductsView(products = emptyList())
            }
        }
    }

    // Provides screen content changes and adding content.
    private fun provideSlot(): MutableState<(@Composable () -> Unit)> {
        return mutableStateOf({})
    }

    override fun router(): ProductsRouter {
        val interactor = interactor()
        val presenter = presenter()
        val slot = provideSlot()
        return ProductsRouter(presenter, interactor, slot)
    }

    override fun interactor(): ProductsInteractor {
        val repo = productRepository()
        val presenter = presenter()
        return ProductsInteractor(presenter, repo)
    }

    override fun productDao(): ProductDao {
        val database = uberRibsDatabase()
        return database.productDao()
    }

    override fun productRepository(): ProductRepository {
        val dao = productDao()
        return ProductRepository(dao)
    }

    override fun uberRibsDatabase(): UberRibsDatabase {
        val database = Room.databaseBuilder(
            context.applicationContext,
            UberRibsDatabase::class.java,
            "uber_ribs_database"
        ).build()
        return database
    }
}