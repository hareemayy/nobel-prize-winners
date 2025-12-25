package com.hareem.nobelprizewinners.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "laureates")
data class Laureate(
    @PrimaryKey
    @SerializedName("id")
    val id: String,
    
    @SerializedName("knownName")
    val knownName: KnownName?,
    
    @SerializedName("fullName")
    val fullName: FullName?,
    
    @SerializedName("gender")
    val gender: String?,
    
    @SerializedName("birth")
    val birth: Birth?,
    
    @SerializedName("death")
    val death: Death?,
    
    @SerializedName("wikipedia")
    val wikipedia: Wikipedia?,
    
    @SerializedName("nobelPrizes")
    val nobelPrizes: List<NobelPrize>?
)

data class KnownName(
    @SerializedName("en")
    val en: String?
)

data class FullName(
    @SerializedName("en")
    val en: String?
)

data class Birth(
    @SerializedName("date")
    val date: String?,
    
    @SerializedName("place")
    val place: Place?
)

data class Death(
    @SerializedName("date")
    val date: String?,
    
    @SerializedName("place")
    val place: Place?
)

data class Place(
    @SerializedName("city")
    val city: City?,
    
    @SerializedName("country")
    val country: Country?,
    
    @SerializedName("continent")
    val continent: Continent?
)

data class City(
    @SerializedName("en")
    val en: String?
)

data class Country(
    @SerializedName("en")
    val en: String?
)

data class Continent(
    @SerializedName("en")
    val en: String?
)

data class Wikipedia(
    @SerializedName("english")
    val english: String?
)

data class NobelPrize(
    @SerializedName("awardYear")
    val awardYear: String?,
    
    @SerializedName("category")
    val category: Category?,
    
    @SerializedName("categoryFullName")
    val categoryFullName: CategoryFullName?,
    
    @SerializedName("motivation")
    val motivation: Motivation?,
    
    @SerializedName("prizeAmount")
    val prizeAmount: Long?
)

data class Category(
    @SerializedName("en")
    val en: String?
)

data class CategoryFullName(
    @SerializedName("en")
    val en: String?
)

data class Motivation(
    @SerializedName("en")
    val en: String?
)
