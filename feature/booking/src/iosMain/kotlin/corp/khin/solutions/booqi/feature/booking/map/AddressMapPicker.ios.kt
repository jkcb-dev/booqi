package corp.khin.solutions.booqi.feature.booking.map

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import corp.khin.solutions.booqi.domain.model.Address
import kotlinx.cinterop.ExperimentalForeignApi
import platform.CoreLocation.CLGeocoder
import platform.CoreLocation.CLLocation
import platform.CoreLocation.CLPlacemark
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

@Composable
internal actual fun rememberMapPinAddressResolver(): suspend (latitude: Double, longitude: Double) -> Address? =
    remember {
        { latitude, longitude -> reverseGeocode(latitude, longitude) }
    }

@OptIn(ExperimentalForeignApi::class)
private suspend fun reverseGeocode(latitude: Double, longitude: Double): Address? =
    suspendCoroutine { continuation ->
        val location = CLLocation(latitude = latitude, longitude = longitude)
        CLGeocoder().reverseGeocodeLocation(location) { placemarks, error ->
            dispatch_async(dispatch_get_main_queue()) {
                val placemark = placemarks?.firstOrNull() as? CLPlacemark
                if (error != null || placemark == null) {
                    continuation.resume(
                        MapPinFallback.addressOrFallback(null, latitude, longitude),
                    )
                    return@dispatch_async
                }
                val line = listOfNotNull(
                    placemark.name,
                    placemark.locality,
                    placemark.administrativeArea,
                    placemark.country,
                ).distinct().joinToString(", ").ifEmpty { null }
                continuation.resume(
                    MapPinFallback.addressOrFallback(line, latitude, longitude),
                )
            }
        }
    }
