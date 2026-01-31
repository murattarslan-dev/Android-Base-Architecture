package com.murattarslan.core.common.base

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


abstract class BaseViewModel<T> : ViewModel() {
    protected abstract val _uiState: MutableStateFlow<T>
    abstract val uiState: StateFlow<T>
}