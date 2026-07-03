package ba.deltatravnik.airsoft.ui.events

/**
 * Statičan podatak o jednom događaju/sastanku - ne dolazi iz baze.
 */
data class EventItem(
    val title: String,
    val location: String,
    val date: String // format dd.mm.yyyy.
)
