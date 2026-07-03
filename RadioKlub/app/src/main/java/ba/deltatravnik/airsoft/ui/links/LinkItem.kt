package ba.deltatravnik.airsoft.ui.links

/**
 * Obični podatkovni model za jedan link - nije spremljen u bazu jer je statička,
 * unaprijed određena lista (ne mijenja je korisnik kroz aplikaciju).
 */
data class LinkItem(
    val title: String,
    val subtitle: String,
    val url: String
)
