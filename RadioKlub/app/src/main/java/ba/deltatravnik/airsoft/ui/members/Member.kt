package ba.deltatravnik.airsoft.ui.members

/**
 * Statičan podatak o jednom članu - ne dolazi iz baze, samo se uređuje ovdje u kodu.
 */
data class Member(
    val name: String,
    val role: String,
    val rank: String
)
