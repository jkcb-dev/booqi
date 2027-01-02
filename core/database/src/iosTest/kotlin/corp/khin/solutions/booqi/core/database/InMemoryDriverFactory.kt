package corp.khin.solutions.booqi.core.database

import app.cash.sqldelight.db.QueryResult
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.db.SqlSchema
import app.cash.sqldelight.driver.native.inMemoryDriver

/** Records what it was asked to open and answers with a real native SQLite database in memory. */
internal class InMemoryDriverFactory : DatabaseDriverFactory {
    val requests = mutableListOf<Pair<SqlSchema<QueryResult.Value<Unit>>, String>>()
    private val drivers = mutableListOf<SqlDriver>()

    override fun createDriver(schema: SqlSchema<QueryResult.Value<Unit>>, databaseName: String): SqlDriver {
        requests += schema to databaseName
        return inMemoryDriver(schema).also { drivers += it }
    }

    fun closeAll() = drivers.forEach { it.close() }
}
