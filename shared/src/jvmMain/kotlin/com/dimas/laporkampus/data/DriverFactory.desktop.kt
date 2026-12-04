package com.dimas.laporkampus.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.dimas.laporkampus.db.LaporKampusDb
import java.util.Properties

// Desktop memakai berkas, bukan database di memori, supaya data bertahan
// setelah aplikasi ditutup.
actual class DriverFactory(private val databasePath: String) {
    actual fun createDriver(): SqlDriver =
        JdbcSqliteDriver(
            url = "jdbc:sqlite:$databasePath",
            properties = Properties(),
            schema = LaporKampusDb.Schema,
        )
}
