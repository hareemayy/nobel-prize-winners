package com.hareem.nobelprizewinners.data.repository

import android.util.Log
import com.hareem.nobelprizewinners.data.local.LaureateDao
import com.hareem.nobelprizewinners.data.model.Laureate
import com.hareem.nobelprizewinners.data.network.NobelApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class NobelRepository(
    private val apiService: NobelApiService,
    private val laureateDao: LaureateDao
) {
    
    fun getAllLaureates(): Flow<List<Laureate>> = laureateDao.getAllLaureates()
    
    fun searchLaureates(query: String): Flow<List<Laureate>> = 
        laureateDao.searchLaureates(query)
    
    suspend fun getLaureateById(id: String): Laureate? = 
        laureateDao.getLaureateById(id)
    
    // Fetch laureates from API and store in database
    suspend fun fetchAndStoreLaureates(): Result<List<Laureate>> {
        return try {
            val allLaureates = mutableListOf<Laureate>()
            var offset = 0
            val limit = 50
            var hasMore = true
            
            // Fetch all pages
            while (hasMore) {
                val response = apiService.getLaureates(offset, limit)
                
                if (response.isSuccessful) {
                    val laureatesResponse = response.body()
                    val laureates = laureatesResponse?.laureates ?: emptyList()
                    
                    if (laureates.isNotEmpty()) {
                        allLaureates.addAll(laureates)
                        offset += limit
                        
                        // Check if there are more laureates
                        val totalCount = laureatesResponse?.meta?.count ?: 0
                        hasMore = offset < totalCount
                    } else {
                        hasMore = false
                    }
                } else {
                    Log.e("NobelRepository", "API Error: ${response.code()}")
                    hasMore = false
                }
            }
            
            // Store in database
            if (allLaureates.isNotEmpty()) {
                laureateDao.insertLaureates(allLaureates)
                Result.success(allLaureates)
            } else {
                Result.failure(Exception("No laureates fetched"))
            }
            
        } catch (e: Exception) {
            Log.e("NobelRepository", "Error fetching laureates", e)
            Result.failure(e)
        }
    }
    
    suspend fun insertLaureate(laureate: Laureate) {
        laureateDao.insertLaureate(laureate)
    }
    
    suspend fun updateLaureate(laureate: Laureate) {
        laureateDao.updateLaureate(laureate)
    }
    
    suspend fun deleteLaureate(laureate: Laureate) {
        laureateDao.deleteLaureate(laureate)
    }
    
    suspend fun deleteAllLaureates() {
        laureateDao.deleteAllLaureates()
    }
    
    suspend fun getLocalLaureatesCount(): Int = 
        laureateDao.getCount()
}
