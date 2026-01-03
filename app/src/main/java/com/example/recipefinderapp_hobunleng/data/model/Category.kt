package com.example.recipefinderapp_hobunleng.data.model

import com.google.gson.annotations.SerializedName

data class Category(
    @SerializedName("idCategory")
    val idCategory: String = "",
    
    @SerializedName("strCategory")
    val strCategory: String = "",
    
    @SerializedName("strCategoryThumb")
    val strCategoryThumb: String? = null,
    
    @SerializedName("strCategoryDescription")
    val strCategoryDescription: String? = null
)

// API Response wrappers for TheMealDB
data class MealsResponse(
    @SerializedName("meals")
    val meals: List<Meal>?
)

data class CategoriesResponse(
    @SerializedName("categories")
    val categories: List<Category>?
)
