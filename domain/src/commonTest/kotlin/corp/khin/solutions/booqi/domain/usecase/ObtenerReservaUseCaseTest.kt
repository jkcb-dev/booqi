package corp.khin.solutions.booqi.domain.usecase

import corp.khin.solutions.booqi.core.common.DomainError
import corp.khin.solutions.booqi.core.common.DomainResult
import corp.khin.solutions.booqi.domain.model.BookingStatus
import corp.khin.solutions.booqi.domain.model.ProviderReasonCode
import corp.khin.solutions.booqi.domain.model.Reason
import corp.khin.solutions.booqi.domain.model.User
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

/** Query behind a Booking's detail (Figma P9/P10): only its Customer or its Provider may read it. */
class ObtenerReservaUseCaseTest {

    private val users = FakeUserAccounts()
    private val profiles = FakeProviderProfileRepository()
    private val repository = FakeBookingRepository()
    private val obtener = ObtenerReservaUseCase(
        ObtenerUsuarioActualUseCase(users),
        ObtenerMiPerfilDeProveedorUseCase(users, profiles),
        repository,
    )

    private val customer = User("customer-1", "Ana", "ana@example.com", isEmailVerified = true)
    private val stranger = User("someone-else", "Eva", "eva@example.com", isEmailVerified = true)

    private fun signedInAsCustomer() = users.seedSignedIn(customer)

    private suspend fun signedInAsProvider(userId: String = "provider-user"): String {
        users.seedSignedIn(User(userId, "Sol", "$userId@example.com", isEmailVerified = true))
        return profiles.activateProviderMode(userId).value().id
    }

    private suspend fun assertUnauthorized(id: String = "booking-1") =
        assertEquals(DomainResult.Failure(DomainError.Unauthorized), obtener(id))

    @Test
    fun `the Customer reads their own booking whatever its status`() = runTest {
        signedInAsCustomer()
        for (status in BookingStatus.entries) {
            val seeded = repository.seed(booking(id = "b-$status", status = status))

            assertEquals(seeded, obtener("b-$status").value())
        }
    }

    @Test
    fun `the Provider reads a booking requested from their profile`() = runTest {
        val profileId = signedInAsProvider()
        val seeded = repository.seed(booking(providerId = profileId))

        assertEquals(seeded, obtener("booking-1").value())
    }

    @Test
    fun `it carries the rejection reason`() = runTest {
        signedInAsCustomer()
        val reason = Reason(ProviderReasonCode.OTHER, "Imprevisto")
        repository.seed(booking(status = BookingStatus.REJECTED, reason = reason))

        assertEquals(reason, obtener("booking-1").value().reason)
    }

    @Test
    fun `another user cannot read it`() = runTest {
        repository.seed(booking())
        users.seedSignedIn(stranger)

        assertUnauthorized()
    }

    @Test
    fun `another Provider cannot read it`() = runTest {
        repository.seed(booking(providerId = "the-booked-profile"))
        signedInAsProvider("other-provider-user")

        assertUnauthorized()
    }

    @Test
    fun `a visitor cannot read it`() = runTest {
        repository.seed(booking())

        assertUnauthorized()
    }

    @Test
    fun `a deleted account cannot read it`() = runTest {
        repository.seed(booking())
        users.seedSignedIn(customer.copy(isDeleted = true))

        assertUnauthorized()
    }

    @Test
    fun `an unknown booking is NotFound`() = runTest {
        signedInAsCustomer()

        obtener("missing").assertNotFound()
    }
}
