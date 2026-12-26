package corp.khin.solutions.booqi.domain.usecase

import corp.khin.solutions.booqi.core.common.DomainError
import corp.khin.solutions.booqi.core.common.DomainResult
import corp.khin.solutions.booqi.core.common.asFailure
import corp.khin.solutions.booqi.core.common.asSuccess
import corp.khin.solutions.booqi.core.common.flatMap
import corp.khin.solutions.booqi.domain.model.Booking
import corp.khin.solutions.booqi.domain.repository.BookingRepository

/**
 * Query behind a single Booking's detail (Figma P9 "Detalle solicitud", P10 "Cita confirmada"):
 * the Booking identified by [bookingId] in any status, or `NotFound`. It carries the snapshots
 * (price, duration, delivery address), the Customer's note, the reason (if rejected/cancelled) and
 * the rating — the screen resolves the Service title via [ObtenerServicioUseCase] (the Booking only
 * holds `serviceId`). The Customer's display name needs the Identity context (not built).
 *
 * A Booking carries private data (delivery address, note), so only its two parties can read it: the
 * Customer who requested it (`customerId == user.id`) or the Provider it was requested from
 * (`providerId` is the signed-in user's ProviderProfile id). Anyone else, a visitor or a deleted
 * account gets `Unauthorized`; an unknown id is `NotFound`.
 */
class ObtenerReservaUseCase(
    private val currentUser: ObtenerUsuarioActualUseCase,
    private val myProviderProfile: ObtenerMiPerfilDeProveedorUseCase,
    private val repository: BookingRepository,
) {
    suspend operator fun invoke(bookingId: String): DomainResult<Booking> =
        currentUser().flatMap { user ->
            if (user == null || user.isDeleted) return DomainError.Unauthorized.asFailure()
            repository.getBooking(bookingId).flatMap { booking ->
                if (booking.customerId == user.id) booking.asSuccess() else asItsProvider(booking)
            }
        }

    private suspend fun asItsProvider(booking: Booking): DomainResult<Booking> =
        myProviderProfile().flatMap { profile ->
            if (profile?.id == booking.providerId) booking.asSuccess() else DomainError.Unauthorized.asFailure()
        }
}
