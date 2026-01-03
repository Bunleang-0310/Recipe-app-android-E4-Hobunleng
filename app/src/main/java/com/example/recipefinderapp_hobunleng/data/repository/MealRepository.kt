package com.example.recipefinderapp_hobunleng.data.repository

import com.example.recipefinderapp_hobunleng.data.local.MealDao
import com.example.recipefinderapp_hobunleng.data.model.Area
import com.example.recipefinderapp_hobunleng.data.model.Category
import com.example.recipefinderapp_hobunleng.data.model.Meal
import com.example.recipefinderapp_hobunleng.data.remote.MealApiService
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

sealed class Resource<T> {
    class Loading<T> : Resource<T>()
    data class Success<T>(val data: T) : Resource<T>()
    data class Error<T>(val message: String) : Resource<T>()
}

@Singleton
class MealRepository @Inject constructor(
    private val apiService: MealApiService,
    private val mealDao: MealDao
) {
    // Remote API calls using TheMealDB
    suspend fun searchMeals(query: String): Resource<List<Meal>> {
        return try {
            val response = apiService.searchMealsByName(query)
            Resource.Success(response.meals ?: emptyList())
        } catch (e: Exception) {
            Resource.Error(e.message ?: "An error occurred")
        }
    }
    
    suspend fun getMealById(id: String): Resource<Meal> {
        return try {
            val response = apiService.getMealById(id)
            val meal = response.meals?.firstOrNull()
            if (meal != null) {
                Resource.Success(meal)
            } else {
                Resource.Error("Meal not found")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "An error occurred")
        }
    }
    
    suspend fun getRandomMeal(): Resource<Meal> {
        return try {
            val response = apiService.getRandomMeal()
            val meal = response.meals?.firstOrNull()
            if (meal != null) {
                Resource.Success(meal)
            } else {
                Resource.Error("No meal found")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "An error occurred")
        }
    }
    
    suspend fun getMealsByCategory(category: String): Resource<List<Meal>> {
        return try {
            val response = apiService.getMealsByCategory(category)
            Resource.Success(response.meals ?: emptyList())
        } catch (e: Exception) {
            Resource.Error(e.message ?: "An error occurred")
        }
    }
    
    suspend fun getMealsByArea(area: String): Resource<List<Meal>> {
        return try {
            val response = apiService.getMealsByArea(area)
            Resource.Success(response.meals ?: emptyList())
        } catch (e: Exception) {
            Resource.Error(e.message ?: "An error occurred")
        }
    }
    
    suspend fun getAllCategories(): Resource<List<Category>> {
        return try {
            val response = apiService.getAllCategories()
            Resource.Success(response.categories ?: emptyList())
        } catch (e: Exception) {
            Resource.Error(e.message ?: "An error occurred")
        }
    }
    
    fun getAreas(): List<Area> {
        return Area.defaultAreas
    }
    
    suspend fun getPopularMeals(): Resource<List<Meal>> {
        return try {
            // Search for popular meals - use common search terms
            val response = apiService.searchMealsByName("chicken")
            Resource.Success(response.meals?.take(10) ?: emptyList())
        } catch (e: Exception) {
            Resource.Error(e.message ?: "An error occurred")
        }
    }
    
    // Local database operations
    fun getAllFavorites(): Flow<List<Meal>> {
        return mealDao.getAllFavorites()
    }
    
    fun isFavorite(id: String): Flow<Boolean> {
        return mealDao.isFavorite(id)
    }
    
    suspend fun addToFavorites(meal: Meal) {
        mealDao.insertFavorite(meal)
    }
    
    suspend fun removeFromFavorites(meal: Meal) {
        mealDao.deleteFavorite(meal)
    }
    
    suspend fun toggleFavorite(meal: Meal, isFavorite: Boolean) {
        if (isFavorite) {
            mealDao.deleteFavorite(meal)
        } else {
            mealDao.insertFavorite(meal)
        }
    }
}
