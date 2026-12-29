package corp.khin.solutions.booqi.feature.provider

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import corp.khin.solutions.booqi.core.designsystem.theme.BooqiTheme
import corp.khin.solutions.booqi.domain.model.ProviderProfile
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

/** P2 completar perfil: visible form, map confirm, field error and save action. */
@OptIn(ExperimentalTestApi::class)
class CompleteProfileContentTest {

    private val incomplete = ProviderProfile(id = "profile-1", userId = "user-1")

    @Test
    fun `p2 form shows ubicacion fields and the map confirm control`() = runComposeUiTest {
        setContent {
            BooqiTheme {
                CompleteProfileContent(
                    state = ProviderProfileUiState(profile = incomplete),
                    onAction = {},
                )
            }
        }

        onNodeWithText("Completá tu perfil").assertIsDisplayed()
        onNodeWithText("Ubicación").assertIsDisplayed()
        onNodeWithText("Usar este punto del mapa").assertIsDisplayed()
        onNodeWithText("Guardar perfil").assertIsDisplayed()
        onNodeWithText("Guardar perfil").assertIsEnabled()
    }

    @Test
    fun `p2 form shows the ubicacion field error`() = runComposeUiTest {
        setContent {
            BooqiTheme {
                CompleteProfileContent(
                    state = ProviderProfileUiState(
                        profile = incomplete,
                        locationError = "La ubicación es obligatoria",
                    ),
                    onAction = {},
                )
            }
        }

        onNodeWithText("La ubicación es obligatoria").assertIsDisplayed()
    }

    @Test
    fun `p2 form shows the missing map pin error`() = runComposeUiTest {
        setContent {
            BooqiTheme {
                CompleteProfileContent(
                    state = ProviderProfileUiState(
                        profile = incomplete,
                        pinError = "El punto del mapa es obligatorio",
                    ),
                    onAction = {},
                )
            }
        }

        onNodeWithText("El punto del mapa es obligatorio").assertIsDisplayed()
    }

    @Test
    fun `p2 save button is disabled while saving`() = runComposeUiTest {
        setContent {
            BooqiTheme {
                CompleteProfileContent(
                    state = ProviderProfileUiState(profile = incomplete, isSaving = true),
                    onAction = {},
                )
            }
        }

        onNodeWithText("Guardando...").assertIsDisplayed()
        onNodeWithText("Guardando...").assertIsNotEnabled()
        onNodeWithText("Usar este punto del mapa").assertIsNotEnabled()
    }

    @Test
    fun `tapping guardar perfil sends SaveProfile`() = runComposeUiTest {
        val actions = mutableListOf<ProviderProfileAction>()
        setContent {
            BooqiTheme {
                CompleteProfileContent(
                    state = ProviderProfileUiState(profile = incomplete),
                    onAction = { actions += it },
                )
            }
        }

        onNodeWithText("Guardar perfil").performClick()

        val expectedSave: List<ProviderProfileAction> = listOf(ProviderProfileAction.SaveProfile)
        assertEquals(expectedSave, actions)
    }

    @Test
    fun `tapping the map confirm sends PinConfirmed`() = runComposeUiTest {
        val actions = mutableListOf<ProviderProfileAction>()
        setContent {
            BooqiTheme {
                CompleteProfileContent(
                    state = ProviderProfileUiState(profile = incomplete),
                    onAction = { actions += it },
                )
            }
        }

        onNodeWithText("Usar este punto del mapa").performClick()

        assertEquals(1, actions.size)
        val pin = assertIs<ProviderProfileAction.PinConfirmed>(actions.single())
        assertEquals(-34.6037, pin.latitude, absoluteTolerance = 0.0001)
        assertEquals(-58.3816, pin.longitude, absoluteTolerance = 0.0001)
    }
}
