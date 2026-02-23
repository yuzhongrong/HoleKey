package io.horizontalsystems.bankwallet.core.storage

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import io.horizontalsystems.bankwallet.entities.TokenPriceRecord

@Dao
interface TokenPriceDao {

    @Query("SELECT * FROM TokenPriceRecord WHERE coinUid IN (:coinUids) AND currencyCode = :currencyCode")
    fun getPrices(coinUids: List<String>, currencyCode: String): List<TokenPriceRecord>

    @Query("SELECT * FROM TokenPriceRecord WHERE coinUid = :coinUid AND currencyCode = :currencyCode")
    fun getPrice(coinUid: String, currencyCode: String): TokenPriceRecord?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(prices: List<TokenPriceRecord>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(price: TokenPriceRecord)
}
