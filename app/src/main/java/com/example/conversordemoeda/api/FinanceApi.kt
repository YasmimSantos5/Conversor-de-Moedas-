package com.example.conversordemoeda.api

import com.example.conversordemoeda.model.FinanceResponse
import retrofit2.Call
import retrofit2.http.GET

interface FinanceApi {

    @GET("finance?key=d18b57f7")
    fun getCotacoes() : Call<FinanceResponse>



}