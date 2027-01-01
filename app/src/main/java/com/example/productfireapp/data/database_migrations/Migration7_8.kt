package com.example.productfireapp.data.database_migrations

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION7_8 = object: Migration(startVersion = 7, endVersion = 8) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE account (
                id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                name TEXT NOT NULL,
                lastName TEXT NOT NULL,
                avatar TEXT,
                description TEXT
            )
            """.trimIndent()
        )
    }
}
