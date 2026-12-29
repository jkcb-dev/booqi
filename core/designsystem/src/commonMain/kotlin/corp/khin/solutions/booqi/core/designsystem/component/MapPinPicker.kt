package corp.khin.solutions.booqi.core.designsystem.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Camera, enabled flag and C6 confirm-state for [MapPinPicker]. Grouped so the composable stays
 * within detekt LongParameterList; `core:*` still never depends on domain types.
 *
 * [camera] is the pin the map should center on; `null` uses the Buenos Aires default.
 * [isBusy] / [statusError] let a caller keep the C6 confirm control in its resolving / error state.
 */
data class MapPinPickerParams(
    val camera: MapPinPosition? = null,
    val enabled: Boolean = true,
    val isBusy: Boolean = false,
    val statusError: String? = null,
)

/**
 * Native map pin picker (docs/design/DESIGN_SYSTEM.md `AddressPicker` map + confirm). Google Maps
 * on Android, MapKit on iOS: a fixed center pin, the user pans, then confirms the point under the
 * pin. Reports latitude/longitude only — callers map that to their own types. Reverse geocoding
 * stays in `feature:booking`.
 */
@Composable
fun MapPinPicker(
    params: MapPinPickerParams,
    onPinConfirmed: (latitude: Double, longitude: Double) -> Unit,
    modifier: Modifier = Modifier,
) {
    PlatformMapPinPicker(
        camera = params.camera,
        enabled = params.enabled,
        confirm = MapPinConfirmUi(isBusy = params.isBusy, statusError = params.statusError),
        onPinConfirmed = onPinConfirmed,
        modifier = modifier,
    )
}

internal data class MapPinConfirmUi(
    val isBusy: Boolean,
    val statusError: String?,
)

@Composable
internal expect fun PlatformMapPinPicker(
    camera: MapPinPosition?,
    enabled: Boolean,
    confirm: MapPinConfirmUi,
    onPinConfirmed: (latitude: Double, longitude: Double) -> Unit,
    modifier: Modifier,
)
