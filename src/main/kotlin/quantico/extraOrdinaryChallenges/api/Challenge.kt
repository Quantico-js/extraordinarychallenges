package quantico.extraOrdinaryChallenges.api

interface Challenge {
    val name: String
    var enabled: Boolean   // wirklich aktiv im Spiel
    var selected: Boolean  // für den Start markiert
    fun onStart()
    fun onStop()
}
