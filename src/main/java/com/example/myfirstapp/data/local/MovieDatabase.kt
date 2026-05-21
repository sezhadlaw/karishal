package com.example.myfirstapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.myfirstapp.data.local.dao.MovieDao
import com.example.myfirstapp.data.local.entity.MovieEntity

@Database(
    entities = [MovieEntity::class],
    version = 2
)
abstract class MovieDatabase : RoomDatabase() {

    abstract fun movieDao(): MovieDao

    companion object {

        val MIGRATION_1_2 = object : Migration(1, 2) {

            override fun migrate(database: SupportSQLiteDatabase) {

                database.execSQL(
                    "ALTER TABLE movies ADD COLUMN description TEXT NOT NULL DEFAULT ''"
                )
            }
        }
    }
}