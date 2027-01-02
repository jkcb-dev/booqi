package corp.khin.solutions.booqi.core.database

import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals

class OpenBookingHistoryDatabaseTest {

    private val factory = InMemoryDriverFactory()

    @AfterTest
    fun closeDrivers() {
        factory.closeAll()
    }

    @Test
    fun `opening without a name passes the generated schema and the default name to the factory`() {
        factory.openBookingHistoryDatabase()

        assertEquals(listOf(BookingHistoryDatabase.Schema to BOOKING_HISTORY_DATABASE_NAME), factory.requests)
    }

    @Test
    fun `opening with a name passes that name to the factory`() {
        factory.openBookingHistoryDatabase("another.db")

        assertEquals(listOf(BookingHistoryDatabase.Schema to "another.db"), factory.requests)
    }
}
