package corp.khin.solutions.booqi.core.database

import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals

/** The cachedBooking queries (#9) against a real SQLite database. */
class BookingHistoryQueriesTest {

    private val factory = InMemoryDriverFactory()
    private val queries = factory.openBookingHistoryDatabase().bookingHistoryQueries

    // Every column has a value, and no two text columns share one, so a swapped column shows up.
    private val filledRow = CachedBooking(
        id = "booking-1",
        providerId = "provider-7",
        serviceId = "service-3",
        customerId = "customer-1",
        scheduledAt = "2027-03-05T16:30",
        durationMinutesSnapshot = 90,
        priceCentsSnapshot = 4550,
        requestedAt = "2027-03-01T08:15:30.123456Z",
        status = "CANCELLED_BY_CUSTOMER",
        deliveryAddressLine = "Calle Mayor 1, 3º B",
        deliveryAddressLat = 40.4167754,
        deliveryAddressLng = -3.7037902,
        customerNote = "El timbre no funciona",
        reasonCode = "reason-code",
        reasonNote = "Me surgió un imprevisto",
        ratingStars = 4,
        ratingComment = "Muy puntual",
        respondedAt = "2027-03-01T09:00:00Z",
        completedAt = "2027-03-05T18:00:00Z",
        customerNameSnapshot = "Camila Torres",
        serviceTitleSnapshot = "Corte y peinado",
        providerNameSnapshot = "Demo Studio",
    )

    @AfterTest
    fun closeDrivers() {
        factory.closeAll()
    }

    @Test
    fun `a row with every column filled reads back unchanged`() {
        queries.save(filledRow)

        assertEquals(listOf(filledRow), history("customer-1"))
    }

    @Test
    fun `a row with every optional column empty reads back with nulls`() {
        val row = requiredColumnsRow("booking-1")

        queries.save(row)

        assertEquals(listOf(row), history("customer-1"))
    }

    @Test
    fun `saving the same id twice replaces the whole row and keeps the others`() {
        val other = requiredColumnsRow("booking-2", scheduledAt = "2027-04-01T10:00")
        val latest = requiredColumnsRow(filledRow.id, status = "COMPLETED")
        queries.save(filledRow)
        queries.save(other)

        queries.save(latest)

        assertEquals(listOf(latest, other), history("customer-1"))
    }

    @Test
    fun `listing returns only that customer ordered by scheduledAt and then id`() {
        queries.save(requiredColumnsRow("booking-b", scheduledAt = "2027-03-01T10:00"))
        queries.save(requiredColumnsRow("booking-a", scheduledAt = "2027-03-01T10:00"))
        queries.save(requiredColumnsRow("booking-d", scheduledAt = "2027-03-01T09:00"))
        queries.save(requiredColumnsRow("booking-0", scheduledAt = "2027-12-01T08:00"))
        queries.save(requiredColumnsRow("booking-c", scheduledAt = "2027-01-15T18:00"))
        queries.save(requiredColumnsRow("booking-x", customerId = "customer-2", scheduledAt = "2027-02-01T10:00"))

        assertEquals(
            listOf("booking-c", "booking-d", "booking-a", "booking-b", "booking-0"),
            history("customer-1").map { it.id },
        )
    }

    @Test
    fun `a customer without bookings gets an empty list`() {
        queries.save(requiredColumnsRow("booking-1"))

        assertEquals(emptyList(), history("customer-2"))
    }

    @Test
    fun `deleting by customer leaves the other customers untouched`() {
        val kept = requiredColumnsRow("booking-3", customerId = "customer-2")
        queries.save(requiredColumnsRow("booking-1"))
        queries.save(requiredColumnsRow("booking-2"))
        queries.save(kept)

        queries.deleteByCustomerId("customer-1")

        assertEquals(emptyList(), history("customer-1"))
        assertEquals(listOf(kept), history("customer-2"))
    }

    private fun history(customerId: String) = queries.selectByCustomerId(customerId).executeAsList()

    private fun requiredColumnsRow(
        id: String,
        customerId: String = "customer-1",
        scheduledAt: String = "2027-03-01T10:00",
        status: String = "REQUESTED",
    ) = CachedBooking(
        id = id,
        providerId = "provider-1",
        serviceId = "service-1",
        customerId = customerId,
        scheduledAt = scheduledAt,
        durationMinutesSnapshot = 60,
        priceCentsSnapshot = 2500,
        requestedAt = "2027-02-01T08:15:30Z",
        status = status,
        deliveryAddressLine = null,
        deliveryAddressLat = null,
        deliveryAddressLng = null,
        customerNote = null,
        reasonCode = null,
        reasonNote = null,
        ratingStars = null,
        ratingComment = null,
        respondedAt = null,
        completedAt = null,
        customerNameSnapshot = null,
        serviceTitleSnapshot = null,
        providerNameSnapshot = null,
    )
}
