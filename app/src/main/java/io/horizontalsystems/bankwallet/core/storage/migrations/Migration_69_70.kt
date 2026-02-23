package io.horizontalsystems.bankwallet.core.storage.migrations

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

object Migration_69_70 : Migration(69, 70) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE IF NOT EXISTS `TokenPriceRecord` (
                `coinUid` TEXT NOT NULL,
                `currencyCode` TEXT NOT NULL,
                `value` TEXT NOT NULL,
                `diff24h` TEXT,
                `timestamp` INTEGER NOT NULL,
                PRIMARY KEY(`coinUid`, `currencyCode`)
            )
        """)
    }
}
