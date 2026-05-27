package com.example.appcadastrocontatos.network

import com.example.appcadastrocontatos.model.Contato
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @GET("contatos")
    fun listar(): Call<List<Contato>>

    @POST("contatos")
    fun criar(@Body contato: Contato): Call<Contato>

    @PUT("contatos/{id}")
    fun atualizar(
        @Path("id") id: Long,
        @Body contato: Contato
    ): Call<Contato>

    @DELETE("contatos/{id}")
    fun deletar(@Path("id") id: Long): Call<Map<String, String>>
}