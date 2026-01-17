package com.murattarslan.core.common

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn


abstract class BaseViewModel<T> : ViewModel() {
    protected abstract val _uiState: MutableStateFlow<T>
    abstract val uiState: StateFlow<T>
}