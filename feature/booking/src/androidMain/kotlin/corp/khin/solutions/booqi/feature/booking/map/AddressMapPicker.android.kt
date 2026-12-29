package corp.khin.solutions.booqi.feature.booking.map

import android.location.Geocoder
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import corp.khin.solutions.booqi.domain.model.Address
import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
internal actual fun rememberMapPinAddressResolver(): suspend (latitude: Double, longitude: Double) -> Address? {
    val context = LocalContext.current
    return remember(context) {
        { latitude, longitude -> reverseGeocode(context, latitude, longitude) }
    }
}

private suspend fun reverseGeocode(
    context: android.content.Context,
    latitude: Double,
    longitude: Double,
): Address? = withContext(Dispatchers.IO) {
    if (!Geocoder.isPresent()) {
        return@withContext MapPinFallback.addressOrFallback(null, latitude, longitude)
    }
    runCatching {
        @Suppress("DEPRECATION")
        val results = Geocoder(context, Locale.getDefault()).getFromLocation(latitude, longitude, 1)
        MapPinFallback.addressOrFallback(results?.firstOrNull()?.getAddressLine(0), latitude, longitude)
    }.getOrElse {
        MapPinFallback.addressOrFallback(null, latitude, longitude)
    }
}
