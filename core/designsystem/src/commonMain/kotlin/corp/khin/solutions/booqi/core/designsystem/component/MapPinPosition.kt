package corp.khin.solutions.booqi.core.designsystem.component

/**
 * A latitude/longitude pair for [MapPinPicker]. Lives in the design system so `core:*` never
 * depends on domain types such as `Address` or `GeoPoint`.
 */
data class MapPinPosition(
    val latitude: Double,
    val longitude: Double,
)
