package io.horizontalsystems.bankwallet.entities

import androidx.room.Entity

@Entity(tableName = "TokenPriceRecord", primaryKeys = ["coinUid", "currencyCode"])
data class TokenPriceRecord(
    val coinUid: String,
    val currencyCode: String,
    val value: String,
    val diff24h: String?,
    val timestamp: Long
)
