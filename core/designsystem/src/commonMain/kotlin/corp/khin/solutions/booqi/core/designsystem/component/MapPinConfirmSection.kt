package corp.khin.solutions.booqi.core.designsystem.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** Shared confirm control under the platform map (keeps each `actual` under detekt LongMethod). */
@Composable
internal fun MapPinConfirmSection(
    enabled: Boolean,
    isBusy: Boolean,
    statusError: String?,
    onConfirm: () -> Unit,
) {
    statusError?.let {
        Text(
            text = it,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.error,
        )
    }
    OutlinedButton(
        onClick = onConfirm,
        enabled = enabled && !isBusy,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(if (isBusy) MapPinPickerCopy.BUSY_LABEL else MapPinPickerCopy.CONFIRM_LABEL)
    }
}

/** Existing C6 map + confirm strings, reused by every [MapPinPicker] caller. */
internal object MapPinPickerCopy {
    const val BUSY_LABEL = "Resolviendo dirección..."
    const val CONFIRM_LABEL = "Usar este punto del mapa"
}
