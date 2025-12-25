package com.hareem.nobelprizewinners.data.model

import com.google.gson.annotations.SerializedName

data class LaureatesResponse(
    @SerializedName("laureates")
    val laureates: List<Laureate>,
    
    @SerializedName("meta")
    val meta: Meta?,
    
    @SerializedName("links")
    val links: Links?
)

data class Meta(
    @SerializedName("offset")
    val offset: Int?,
    
    @SerializedName("limit")
    val limit: Int?,
    
    @SerializedName("count")
    val count: Int?
)

data class Links(
    @SerializedName("first")
    val first: String?,
    
    @SerializedName("self")
    val self: String?,
    
    @SerializedName("next")
    val next: String?,
    
    @SerializedName("last")
    val last: String?
)
