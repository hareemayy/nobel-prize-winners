package com.hareem.nobelprizewinners.data.local

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.hareem.nobelprizewinners.data.model.*

class Converters {
    
    private val gson = Gson()
    
    @TypeConverter
    fun fromKnownName(value: KnownName?): String? {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toKnownName(value: String?): KnownName? {
        return value?.let { gson.fromJson(it, KnownName::class.java) }
    }
    
    @TypeConverter
    fun fromFullName(value: FullName?): String? {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toFullName(value: String?): FullName? {
        return value?.let { gson.fromJson(it, FullName::class.java) }
    }
    
    @TypeConverter
    fun fromBirth(value: Birth?): String? {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toBirth(value: String?): Birth? {
        return value?.let { gson.fromJson(it, Birth::class.java) }
    }
    
    @TypeConverter
    fun fromDeath(value: Death?): String? {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toDeath(value: String?): Death? {
        return value?.let { gson.fromJson(it, Death::class.java) }
    }
    
    @TypeConverter
    fun fromWikipedia(value: Wikipedia?): String? {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toWikipedia(value: String?): Wikipedia? {
        return value?.let { gson.fromJson(it, Wikipedia::class.java) }
    }
    
    @TypeConverter
    fun fromNobelPrizeList(value: List<NobelPrize>?): String? {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toNobelPrizeList(value: String?): List<NobelPrize>? {
        return value?.let {
            val type = object : TypeToken<List<NobelPrize>>() {}.type
            gson.fromJson(it, type)
        }
    }
}
