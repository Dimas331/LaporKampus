package com.dimas.laporkampus.data

import app.cash.sqldelight.db.SqlDriver

// Janji di commonMain: tiap platform menyediakan cara membuka database.
// Constructor boleh berbeda, yang penting kelas dan fungsinya ada.
expect class DriverFactory {
    fun createDriver(): SqlDriver
}
