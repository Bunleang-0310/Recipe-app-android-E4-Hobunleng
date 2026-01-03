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

data class MealListUiState(
    val meals: List<Meal> = emptyList(),
    val title: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class MealListViewModel @Inject constructor(
    private val repository: MealRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    
    private val filterType: String = savedStateHandle["filterType"] ?: ""
    private val filterValue: String = savedStateHandle["filterValue"] ?: ""
    
    private val _uiState = MutableStateFlow(MealListUiState())
    val uiState: StateFlow<MealListUiState> = _uiState.asStateFlow()
    
    init {
        loadMeals()
    }
    
    private fun loadMeals() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                title = filterValue
            )
            
            val result = when (filterType) {
                "category" -> repository.getMealsByCategory(filterValue)
                "area" -> repository.getMealsByArea(filterValue)
                else -> repository.getPopularMeals()
            }
            
            when (result) {
                is Resource.Success -> {
                    _uiState.value = _uiState.value.copy(
                        meals = result.data,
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
}
