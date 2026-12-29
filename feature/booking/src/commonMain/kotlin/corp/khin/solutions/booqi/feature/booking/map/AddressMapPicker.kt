package corp.khin.solutions.booqi.feature.booking.map

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import corp.khin.solutions.booqi.core.designsystem.component.MapPinPicker
import corp.khin.solutions.booqi.core.designsystem.component.MapPinPickerParams
import corp.khin.solutions.booqi.core.designsystem.component.MapPinPosition
import corp.khin.solutions.booqi.domain.model.Address
import kotlinx.coroutines.launch

/**
 * C6 address map (docs/design/SCREENS.md AddressPicker). Uses the shared [MapPinPicker] and
 * reverse-geocodes the confirmed pin to an [Address] here — platform SDKs never leak into
 * domain / data / ViewModels.
 *
 * [cameraAddress] is the pin the map should center on (selected search result, else saved
 * address, else the Buenos Aires default). Confirming the pin calls [onAddressPicked] with a
 * full [Address] ready for [corp.khin.solutions.booqi.feature.booking.AddressAction.ResultSelected].
 */
@Composable
fun AddressMapPicker(
    cameraAddress: Address?,
    enabled: Boolean,
    onAddressPicked: (Address) -> Unit,
    modifier: Modifier = Modifier,
) {
    val resolveAddress = rememberMapPinAddressResolver()
    val scope = rememberCoroutineScope()
    var isResolving by remember { mutableStateOf(false) }
    var resolveError by remember { mutableStateOf<String?>(null) }

    MapPinPicker(
        params = MapPinPickerParams(
            camera = cameraAddress?.let { MapPinPosition(it.latitude, it.longitude) },
            enabled = enabled,
            isBusy = isResolving,
            statusError = resolveError,
        ),
        onPinConfirmed = { latitude, longitude ->
            if (!enabled || isResolving) return@MapPinPicker
            isResolving = true
            resolveError = null
            scope.launch {
                val address = resolveAddress(latitude, longitude)
                isResolving = false
                if (address == null) resolveError = MapPinFallback.GEOCODE_FAILED
                else onAddressPicked(address)
            }
        },
        modifier = modifier,
    )
}

@Composable
internal expect fun rememberMapPinAddressResolver(): suspend (latitude: Double, longitude: Double) -> Address?
