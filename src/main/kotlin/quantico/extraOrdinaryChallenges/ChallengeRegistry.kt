package quantico.extraOrdinaryChallenges

import java.util.concurrent.CopyOnWriteArrayList
import quantico.extraOrdinaryChallenges.api.Challenge

object ChallengeRegistry {
    val challenges = CopyOnWriteArrayList<Challenge>()

    fun register(challenge: Challenge) {
        challenges.add(challenge)
    }

    fun startSelected() {
        challenges.filter { it.selected }.forEach { it.onStart() }
    }

    fun resetAll() {
        challenges.forEach { it.onStop(); it.selected = false }
    }
}
