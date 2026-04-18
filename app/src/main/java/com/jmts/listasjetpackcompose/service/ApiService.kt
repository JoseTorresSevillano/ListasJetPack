package com.jmts.listasjetpackcompose.service

import com.jmts.listasjetpackcompose.modelo.Usuario
import retrofit2.http.GET

interface ApiService {
    @GET("Usuario")
    suspend fun getUsers(): List<Usuario>
}