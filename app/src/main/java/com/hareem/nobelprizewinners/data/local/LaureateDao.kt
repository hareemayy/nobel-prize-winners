package com.hareem.nobelprizewinners.data.local

import androidx.room.*
import com.hareem.nobelprizewinners.data.model.Laureate
import kotlinx.coroutines.flow.Flow

@Dao
interface LaureateDao {
    
    @Query("SELECT * FROM laureates ORDER BY id ASC")
    fun getAllLaureates(): Flow<List<Laureate>>
    
    @Query("SELECT * FROM laureates WHERE id = :laureateId")
    suspend fun getLaureateById(laureateId: String): Laureate?
    
    @Query("SELECT * FROM laureates WHERE " +
            "LOWER(knownName) LIKE '%' || LOWER(:query) || '%' OR " +
            "LOWER(fullName) LIKE '%' || LOWER(:query) || '%'")
    fun searchLaureates(query: String): Flow<List<Laureate>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLaureate(laureate: Laureate)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLaureates(laureates: List<Laureate>)
    
    @Update
    suspend fun updateLaureate(laureate: Laureate)
    
    @Delete
    suspend fun deleteLaureate(laureate: Laureate)
    
    @Query("DELETE FROM laureates")
    suspend fun deleteAllLaureates()
    
    @Query("SELECT COUNT(*) FROM laureates")
    suspend fun getCount(): Int
}
