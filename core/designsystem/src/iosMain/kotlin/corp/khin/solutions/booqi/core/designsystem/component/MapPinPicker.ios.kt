package corp.khin.solutions.booqi.core.designsystem.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitView
import corp.khin.solutions.booqi.core.designsystem.theme.BooqiSizing
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.useContents
import platform.CoreLocation.CLLocationCoordinate2DMake
import platform.MapKit.MKCoordinateRegionMakeWithDistance
import platform.MapKit.MKMapView

@OptIn(ExperimentalForeignApi::class)
@Composable
internal actual fun PlatformMapPinPicker(
    camera: MapPinPosition?,
    enabled: Boolean,
    confirm: MapPinConfirmUi,
    onPinConfirmed: (latitude: Double, longitude: Double) -> Unit,
    modifier: Modifier,
) {
    val mapView = remember {
        MKMapView().apply {
            zoomEnabled = true
            scrollEnabled = true
            pitchEnabled = false
            rotateEnabled = false
        }
    }

    LaunchedEffect(camera?.latitude, camera?.longitude) {
        val lat = camera?.latitude ?: DefaultMapLocation.LATITUDE
        val lng = camera?.longitude ?: DefaultMapLocation.LONGITUDE
        val region = MKCoordinateRegionMakeWithDistance(
            CLLocationCoordinate2DMake(lat, lng),
            REGION_METERS,
            REGION_METERS,
        )
        mapView.setRegion(region, animated = true)
    }

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.fillMaxWidth().height(BooqiSizing.mapPickerHeight)) {
            UIKitView(
                factory = { mapView },
                modifier = Modifier.fillMaxSize(),
                update = { /* camera via LaunchedEffect */ },
            )
            MapCenterPin(modifier = Modifier.align(Alignment.Center))
        }
        MapPinConfirmSection(
            enabled = enabled,
            isBusy = confirm.isBusy,
            statusError = confirm.statusError,
            onConfirm = {
                if (!enabled || confirm.isBusy) return@MapPinConfirmSection
                val center = mapView.centerCoordinate.useContents { latitude to longitude }
                onPinConfirmed(center.first, center.second)
            },
        )
    }
}

private const val REGION_METERS = 1_200.0
