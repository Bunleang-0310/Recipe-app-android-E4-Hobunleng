package com.example.recipefinderapp_hobunleng.data.remote

import com.example.recipefinderapp_hobunleng.data.model.CategoriesResponse
import com.example.recipefinderapp_hobunleng.data.model.MealsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {

    companion object {
        const val BASE_URL = "https://www.themealdb.com/api/json/v1/1/"
    }

    @GET("search.php")
    suspend fun searchMealsByName(
        @Query("s") name: String
    ): MealsResponse
    
    @GET("lookup.php")
    suspend fun getMealById(
        @Query("i") id: String
    ): MealsResponse
    
    @GET("random.php")
    suspend fun getRandomMeal(): MealsResponse
    
    @GET("filter.php")
    suspend fun getMealsByCategory(
        @Query("c") category: String
    ): MealsResponse
    
    @GET("filter.php")
    suspend fun getMealsByArea(
        @Query("a") area: String
    ): MealsResponse
    
    @GET("categories.php")
    suspend fun getAllCategories(): CategoriesResponse
    
    @GET("list.php?a=list")
    suspend fun getAllAreas(): MealsResponse
}
