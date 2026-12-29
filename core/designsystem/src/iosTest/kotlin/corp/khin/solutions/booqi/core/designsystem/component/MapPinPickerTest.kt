package corp.khin.solutions.booqi.core.designsystem.component

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import corp.khin.solutions.booqi.core.designsystem.theme.BooqiTheme
import kotlin.test.Test
import kotlin.test.assertEquals

/** Shared map pin + confirm used by C6 and P2. */
@OptIn(ExperimentalTestApi::class)
class MapPinPickerTest {

    @Test
    fun `map pin picker shows the confirm control`() = runComposeUiTest {
        setContent {
            BooqiTheme {
                MapPinPicker(
                    params = MapPinPickerParams(camera = null, enabled = true),
                    onPinConfirmed = { _, _ -> },
                )
            }
        }

        onNodeWithText("Usar este punto del mapa").assertIsDisplayed()
        onNodeWithText("Usar este punto del mapa").assertIsEnabled()
    }

    @Test
    fun `tapping confirm reports a latitude and longitude`() = runComposeUiTest {
        var confirmed: Pair<Double, Double>? = null
        setContent {
            BooqiTheme {
                MapPinPicker(
                    params = MapPinPickerParams(
                        camera = MapPinPosition(-34.6037, -58.3816),
                        enabled = true,
                    ),
                    onPinConfirmed = { latitude, longitude -> confirmed = latitude to longitude },
                )
            }
        }

        onNodeWithText("Usar este punto del mapa").performClick()

        val pin = checkNotNull(confirmed)
        assertEquals(-34.6037, pin.first, absoluteTolerance = PIN_DELTA)
        assertEquals(-58.3816, pin.second, absoluteTolerance = PIN_DELTA)
    }

    @Test
    fun `confirm is disabled when the picker is not enabled`() = runComposeUiTest {
        setContent {
            BooqiTheme {
                MapPinPicker(
                    params = MapPinPickerParams(camera = null, enabled = false),
                    onPinConfirmed = { _, _ -> },
                )
            }
        }

        onNodeWithText("Usar este punto del mapa").assertIsNotEnabled()
    }

    @Test
    fun `busy picker shows the resolving label and disables confirm`() = runComposeUiTest {
        setContent {
            BooqiTheme {
                MapPinPicker(
                    params = MapPinPickerParams(camera = null, enabled = true, isBusy = true),
                    onPinConfirmed = { _, _ -> },
                )
            }
        }

        onNodeWithText("Resolviendo dirección...").assertIsDisplayed()
        onNodeWithText("Resolviendo dirección...").assertIsNotEnabled()
    }

    @Test
    fun `status error is shown above the confirm control`() = runComposeUiTest {
        setContent {
            BooqiTheme {
                MapPinPicker(
                    params = MapPinPickerParams(
                        camera = null,
                        enabled = true,
                        statusError = "No pudimos leer la dirección de este punto. Probá de nuevo o buscá por texto.",
                    ),
                    onPinConfirmed = { _, _ -> },
                )
            }
        }

        onNodeWithText("No pudimos leer la dirección de este punto. Probá de nuevo o buscá por texto.")
            .assertIsDisplayed()
        onNodeWithText("Usar este punto del mapa").assertIsDisplayed()
    }

    @Test
    fun `disabled picker does not report a pin on confirm tap`() = runComposeUiTest {
        var taps = 0
        setContent {
            BooqiTheme {
                MapPinPicker(
                    params = MapPinPickerParams(camera = null, enabled = false),
                    onPinConfirmed = { _, _ -> taps += 1 },
                )
            }
        }

        onNodeWithText("Usar este punto del mapa").performClick()

        assertEquals(0, taps)
    }

    private companion object {
        const val PIN_DELTA = 0.0001
    }
}
