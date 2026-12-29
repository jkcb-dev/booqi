package corp.khin.solutions.booqi.feature.booking

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import corp.khin.solutions.booqi.core.common.DomainError
import corp.khin.solutions.booqi.core.designsystem.theme.BooqiTheme
import corp.khin.solutions.booqi.domain.model.Address
import kotlin.test.Test
import kotlin.test.assertEquals

/** C6 address picker: loading, errors, empty form, saved address, map confirm, save. */
@OptIn(ExperimentalTestApi::class)
class AddressContentTest {

    private val casa = Address("Av. Corrientes 1234, CABA", -34.6037, -58.3816)

    @Test
    fun `loading shows a spinner and hides the form`() = runComposeUiTest {
        setContent {
            BooqiTheme {
                AddressContent(state = AddressUiState(isLoading = true), onAction = {})
            }
        }

        onNodeWithText("Mi dirección").assertIsDisplayed()
        onNodeWithText("Guardar dirección").assertDoesNotExist()
    }

    @Test
    fun `unauthorized load asks the visitor to sign in`() = runComposeUiTest {
        setContent {
            BooqiTheme {
                AddressContent(
                    state = AddressUiState(isLoading = false, loadError = DomainError.Unauthorized),
                    onAction = {},
                )
            }
        }

        onNodeWithText("Inicia sesión").assertIsDisplayed()
        val volver = onAllNodesWithText("Volver")
        volver.assertCountEquals(2)
        volver[0].assertIsDisplayed()
        volver[1].assertIsDisplayed()
    }

    @Test
    fun `a load failure offers retry`() = runComposeUiTest {
        val actions = mutableListOf<AddressAction>()
        setContent {
            BooqiTheme {
                AddressContent(
                    state = AddressUiState(isLoading = false, loadError = DomainError.NoConnection),
                    onAction = { actions += it },
                )
            }
        }

        onNodeWithText("No pudimos cargar tu dirección").assertIsDisplayed()
        onNodeWithText("Reintentar").performClick()
        val expectedRetry: List<AddressAction> = listOf(AddressAction.Retry)
        assertEquals(expectedRetry, actions)
    }

    @Test
    fun `empty picker shows search the map confirm and a disabled save`() = runComposeUiTest {
        setContent {
            BooqiTheme {
                AddressContent(state = AddressUiState(isLoading = false), onAction = {})
            }
        }

        onNodeWithText("Busca tu dirección").assertIsDisplayed()
        onNodeWithText("Usar este punto del mapa").assertIsDisplayed()
        onNodeWithText("Guardar dirección").assertIsNotEnabled()
    }

    @Test
    fun `saved address is shown and save stays disabled until a candidate is chosen`() = runComposeUiTest {
        setContent {
            BooqiTheme {
                AddressContent(
                    state = AddressUiState(isLoading = false, savedAddress = casa),
                    onAction = {},
                )
            }
        }

        onNodeWithText("Dirección guardada").assertIsDisplayed()
        onNodeWithText("Av. Corrientes 1234, CABA").assertIsDisplayed()
        onNodeWithText("Busca tu nueva dirección").assertIsDisplayed()
        onNodeWithText("Usar este punto del mapa").assertIsDisplayed()
        onNodeWithText("Guardar dirección").assertIsNotEnabled()
    }

    @Test
    fun `choosing a candidate enables save and tapping it sends SaveClicked`() = runComposeUiTest {
        val actions = mutableListOf<AddressAction>()
        setContent {
            BooqiTheme {
                AddressContent(
                    state = AddressUiState(isLoading = false, selected = casa),
                    onAction = { actions += it },
                )
            }
        }

        onNodeWithText("Guardar dirección").assertIsEnabled()
        onNodeWithText("Guardar dirección").performClick()
        val expectedSave: List<AddressAction> = listOf(AddressAction.SaveClicked)
        assertEquals(expectedSave, actions)
    }

    @Test
    fun `save error is shown on the form`() = runComposeUiTest {
        setContent {
            BooqiTheme {
                AddressContent(
                    state = AddressUiState(
                        isLoading = false,
                        selected = casa,
                        saveError = "La ubicación de la dirección no es válida",
                    ),
                    onAction = {},
                )
            }
        }

        onNodeWithText("La ubicación de la dirección no es válida").assertIsDisplayed()
    }
}
