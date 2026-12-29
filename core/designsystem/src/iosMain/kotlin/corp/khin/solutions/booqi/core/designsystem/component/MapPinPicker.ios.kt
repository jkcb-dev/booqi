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
import platform.Foundation.NSProcessInfo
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
    // UIKitView reads internal LocalInteropContainer, which the real Compose window provides
    // and runComposeUiTest does not. Kotlin/Native iOS tests run as test.kexe, so keep the
    // center pin + confirm chrome and report the camera (or the Buenos Aires default).
    val nativeMap = remember { !isKotlinNativeTestBinary() }
    val mapView = remember {
        if (!nativeMap) {
            null
        } else {
            MKMapView().apply {
                zoomEnabled = true
                scrollEnabled = true
                pitchEnabled = false
                rotateEnabled = false
            }
        }
    }

    if (mapView != null) {
        LaunchedEffect(camera?.latitude, camera?.longitude) {
            mapView.setRegion(cameraRegion(camera), animated = true)
        }
    }

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.fillMaxWidth().height(BooqiSizing.mapPickerHeight)) {
            if (mapView != null) {
                UIKitView(
                    factory = { mapView },
                    modifier = Modifier.fillMaxSize(),
                    update = { /* camera via LaunchedEffect */ },
                )
            }
            MapCenterPin(modifier = Modifier.align(Alignment.Center))
        }
        MapPinConfirmSection(
            enabled = enabled,
            isBusy = confirm.isBusy,
            statusError = confirm.statusError,
            onConfirm = {
                if (!enabled || confirm.isBusy) return@MapPinConfirmSection
                val pin = confirmedPin(mapView, camera)
                onPinConfirmed(pin.latitude, pin.longitude)
            },
        )
    }
}

@OptIn(ExperimentalForeignApi::class)
private fun cameraRegion(camera: MapPinPosition?) = MKCoordinateRegionMakeWithDistance(
    CLLocationCoordinate2DMake(
        camera?.latitude ?: DefaultMapLocation.LATITUDE,
        camera?.longitude ?: DefaultMapLocation.LONGITUDE,
    ),
    REGION_METERS,
    REGION_METERS,
)

@OptIn(ExperimentalForeignApi::class)
private fun confirmedPin(mapView: MKMapView?, camera: MapPinPosition?): MapPinPosition {
    if (mapView != null) {
        val center = mapView.centerCoordinate.useContents { latitude to longitude }
        return MapPinPosition(center.first, center.second)
    }
    return camera ?: MapPinPosition(DefaultMapLocation.LATITUDE, DefaultMapLocation.LONGITUDE)
}

/**
 * True inside the Kotlin/Native iOS test executable (`…/debugTest/test.kexe`). That process
 * hosts [androidx.compose.ui.test.v2.runComposeUiTest] without a UIKit interop container.
 */
private fun isKotlinNativeTestBinary(): Boolean {
    val executable = NSProcessInfo.processInfo.arguments.firstOrNull() as? String ?: return false
    return executable.contains("debugTest") ||
        executable.contains("releaseTest") ||
        executable.endsWith("test.kexe")
}

private const val REGION_METERS = 1_200.0
