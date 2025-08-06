package com.juar3z.composemviarchitecture.view

import com.juar3z.composemviarchitecture.model.Animal

sealed interface MainState {

    data object Idle : MainState
    data object Loading : MainState
    data class Animals(val animals: List<Animal>) : MainState
    data class Error(val error: String?) : MainState

}