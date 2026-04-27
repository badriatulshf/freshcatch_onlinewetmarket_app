package com.example.freshcatch_ikanduit.screens.category

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.freshcatch_ikanduit.data.CategoryRepository
import kotlinx.coroutines.launch

class SelectCategoryViewModel(private val repository: CategoryRepository) : ViewModel() {

    private val _categories = MutableLiveData<List<String>>()
    val categories: LiveData<List<String>> get() = _categories

    init {
        fetchCategories()
    }

    private fun fetchCategories() {
        viewModelScope.launch {
            val categories = repository.getCategories() // Fetch from repository
            _categories.postValue(categories)
        }
    }
}



