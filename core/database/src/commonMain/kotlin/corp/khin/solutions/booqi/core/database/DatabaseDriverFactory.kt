package corp.khin.solutions.booqi.core.database

import app.cash.sqldelight.db.QueryResult
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.db.SqlSchema

/**
 * Platform-agnostic capability to open a [SqlDriver] for a SQLDelight schema.
 *
 * The first schema is [BookingHistoryDatabase], generated from `BookingHistory.sq` in this
 * module. [openBookingHistoryDatabase] hands that schema to the platform driver.
 *
 * Bound to its platform implementation via Koin (`androidModule` provides the `Context`-backed
 * impl, `iosModule` provides the plain one) rather than expect/actual, since the Android driver
 * needs a `Context` and the iOS one doesn't — DI already solves that asymmetry without forcing a
 * shared constructor shape.
 */
interface DatabaseDriverFactory {
    fun createDriver(schema: SqlSchema<QueryResult.Value<Unit>>, databaseName: String): SqlDriver
}

/** On-device file that holds the bookingHistory table. */
const val BOOKING_HISTORY_DATABASE_NAME: String = "booking_history.db"

/**
 * Opens the local booking-history database. Android and iOS factories already build the
 * [SqlDriver]; this is the schema they were waiting for.
 */
fun DatabaseDriverFactory.openBookingHistoryDatabase(
    databaseName: String = BOOKING_HISTORY_DATABASE_NAME,
): BookingHistoryDatabase = BookingHistoryDatabase(
    createDriver(BookingHistoryDatabase.Schema, databaseName),
)
