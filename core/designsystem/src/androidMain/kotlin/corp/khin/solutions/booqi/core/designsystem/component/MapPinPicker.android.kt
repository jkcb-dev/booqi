package corp.khin.solutions.booqi.core.designsystem.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.rememberCameraPositionState
import corp.khin.solutions.booqi.core.designsystem.theme.BooqiSizing

@Composable
internal actual fun PlatformMapPinPicker(
    camera: MapPinPosition?,
    enabled: Boolean,
    confirm: MapPinConfirmUi,
    onPinConfirmed: (latitude: Double, longitude: Double) -> Unit,
    modifier: Modifier,
) {
    val start = camera?.let { LatLng(it.latitude, it.longitude) }
        ?: LatLng(DefaultMapLocation.LATITUDE, DefaultMapLocation.LONGITUDE)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(start, DefaultMapLocation.ZOOM)
    }

    LaunchedEffect(camera?.latitude, camera?.longitude) {
        val target = camera ?: return@LaunchedEffect
        cameraPositionState.animate(
            CameraUpdateFactory.newLatLngZoom(
                LatLng(target.latitude, target.longitude),
                DefaultMapLocation.ZOOM,
            ),
        )
    }

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.fillMaxWidth().height(BooqiSizing.mapPickerHeight)) {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                uiSettings = MapUiSettings(
                    zoomControlsEnabled = false,
                    myLocationButtonEnabled = false,
                    mapToolbarEnabled = false,
                ),
            )
            MapCenterPin(modifier = Modifier.align(Alignment.Center))
        }
        MapPinConfirmSection(
            enabled = enabled,
            isBusy = confirm.isBusy,
            statusError = confirm.statusError,
            onConfirm = {
                if (!enabled || confirm.isBusy) return@MapPinConfirmSection
                val target = cameraPositionState.position.target
                onPinConfirmed(target.latitude, target.longitude)
            },
        )
    }
}
