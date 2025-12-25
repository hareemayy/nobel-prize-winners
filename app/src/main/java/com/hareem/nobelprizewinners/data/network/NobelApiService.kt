package com.hareem.nobelprizewinners.data.network

import com.hareem.nobelprizewinners.data.model.LaureatesResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface NobelApiService {
    
    @GET("laureates")
    suspend fun getLaureates(
        @Query("offset") offset: Int = 0,
        @Query("limit") limit: Int = 50
    ): Response<LaureatesResponse>
    
    companion object {
        const val BASE_URL = "https://api.nobelprize.org/2.1/"
    }
}
