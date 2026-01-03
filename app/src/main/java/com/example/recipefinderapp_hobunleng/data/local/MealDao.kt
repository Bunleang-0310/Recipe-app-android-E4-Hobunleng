package com.example.recipefinderapp_hobunleng.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.recipefinderapp_hobunleng.data.model.Meal
import kotlinx.coroutines.flow.Flow

@Dao
interface MealDao {
    
    @Query("SELECT * FROM favorite_meals")
    fun getAllFavorites(): Flow<List<Meal>>
    
    @Query("SELECT * FROM favorite_meals WHERE idMeal = :id")
    suspend fun getFavoriteById(id: String): Meal?
    
    @Query("SELECT EXISTS(SELECT 1 FROM favorite_meals WHERE idMeal = :id)")
    fun isFavorite(id: String): Flow<Boolean>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(meal: Meal)
    
    @Delete
    suspend fun deleteFavorite(meal: Meal)
    
    @Query("DELETE FROM favorite_meals WHERE idMeal = :id")
    suspend fun deleteFavoriteById(id: String)
}
