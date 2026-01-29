package com.example.escapecall.domain.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

/**
 * Entity representing a caller in the database.
 *
 * @property id The ID of the caller, auto-generated.
 * @property callerName The name of the caller.
 * @property callerPhone The phone number of the caller.
 * @property callerRingtone The ringtone of the caller.
 * @property callerDefault Indicates if the caller is the default.
 */
@Entity(tableName = "callers_table")
data class CallersEntity(
        @PrimaryKey(autoGenerate = true)
        val id: Int = 0,
        @ColumnInfo(name = "caller_name")
        val callerName: String,
        @ColumnInfo(name = "caller_phone")
        val callerPhone: String,
        @ColumnInfo(name = "caller_ringtone")
        val callerRingtone: String,
        @ColumnInfo(name = "caller_default")
        val callerDefault: Boolean
) : Serializable