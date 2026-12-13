package com.example.productfireapp.data.database_migrations

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION6_7 = object : Migration(startVersion = 6, endVersion = 7) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            "ALTER TABLE `shipping_address` " +
                    "ADD COLUMN `isDefault` INTEGER NOT NULL DEFAULT 0"
        )
    }
}

