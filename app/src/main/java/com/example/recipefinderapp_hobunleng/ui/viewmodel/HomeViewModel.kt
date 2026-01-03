package com.example.recipefinderapp_hobunleng.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipefinderapp_hobunleng.data.model.Area
import com.example.recipefinderapp_hobunleng.data.model.Category
import com.example.recipefinderapp_hobunleng.data.model.Meal
import com.example.recipefinderapp_hobunleng.data.repository.MealRepository
import com.example.recipefinderapp_hobunleng.data.repository.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val popularMeals: List<Meal> = emptyList(),
    val randomMeal: Meal? = null,
    val categories: List<Category> = emptyList(),
    val areas: List<Area> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: MealRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    init {
        loadHomeData()
    }
    
    fun loadHomeData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            // Load popular meals
            when (val result = repository.getPopularMeals()) {
                is Resource.Success -> {
                    _uiState.value = _uiState.value.copy(popularMeals = result.data)
                }
                is Resource.Error -> {
                    _uiState.value = _uiState.value.copy(error = result.message)
                }
                is Resource.Loading -> {}
            }
            
            // Load random meal
            when (val result = repository.getRandomMeal()) {
                is Resource.Success -> {
                    _uiState.value = _uiState.value.copy(randomMeal = result.data)
                }
                is Resource.Error -> {
                    // Already handled above
                }
                is Resource.Loading -> {}
            }
            
            // Load categories
            when (val result = repository.getAllCategories()) {
                is Resource.Success -> {
                    _uiState.value = _uiState.value.copy(categories = result.data)
                }
                is Resource.Error -> {
                    // Already handled above
                }
                is Resource.Loading -> {}
            }
            
            // Load areas
            _uiState.value = _uiState.value.copy(
                areas = repository.getAreas(),
                isLoading = false
            )
        }
    }
    
    fun refreshRandomMeal() {
        viewModelScope.launch {
            when (val result = repository.getRandomMeal()) {
                is Resource.Success -> {
                    _uiState.value = _uiState.value.copy(randomMeal = result.data)
                }
                is Resource.Error -> {
                    _uiState.value = _uiState.value.copy(error = result.message)
                }
                is Resource.Loading -> {}
            }
        }
    }
}
