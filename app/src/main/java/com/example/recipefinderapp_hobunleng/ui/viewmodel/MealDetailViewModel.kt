package com.example.recipefinderapp_hobunleng.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipefinderapp_hobunleng.data.model.Meal
import com.example.recipefinderapp_hobunleng.data.repository.MealRepository
import com.example.recipefinderapp_hobunleng.data.repository.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MealDetailUiState(
    val meal: Meal? = null,
    val isFavorite: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class MealDetailViewModel @Inject constructor(
    private val repository: MealRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    
    private val mealId: String = checkNotNull(savedStateHandle["mealId"])
    
    private val _uiState = MutableStateFlow(MealDetailUiState())
    val uiState: StateFlow<MealDetailUiState> = _uiState.asStateFlow()
    
    init {
        loadMealDetails()
        observeFavoriteStatus()
    }
    
    private fun loadMealDetails() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            when (val result = repository.getMealById(mealId)) {
                is Resource.Success -> {
                    _uiState.value = _uiState.value.copy(
                        meal = result.data,
                        isLoading = false
                    )
                }
                is Resource.Error -> {
                    _uiState.value = _uiState.value.copy(
                        error = result.message,
                        isLoading = false
                    )
                }
                is Resource.Loading -> {}
            }
        }
    }
    
    private fun observeFavoriteStatus() {
        viewModelScope.launch {
            repository.isFavorite(mealId).collect { isFavorite ->
                _uiState.value = _uiState.value.copy(isFavorite = isFavorite)
            }
        }
    }
    
    fun toggleFavorite() {
        viewModelScope.launch {
            val meal = _uiState.value.meal ?: return@launch
            val isFavorite = _uiState.value.isFavorite
            repository.toggleFavorite(meal, isFavorite)
        }
    }
}
