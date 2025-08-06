package com.juar3z.composemviarchitecture.view

sealed interface MainIntent {
    data object FetchAnimals : MainIntent
}