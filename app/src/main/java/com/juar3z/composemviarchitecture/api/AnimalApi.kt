package com.juar3z.composemviarchitecture.api

import com.juar3z.composemviarchitecture.model.Animal
import retrofit2.http.GET

interface AnimalApi {

    @GET("animals.json")
    suspend fun getAnimals(): List<Animal>

}