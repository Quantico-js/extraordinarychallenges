package quantico.extraOrdinaryChallenges.challenges

import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerMoveEvent
import quantico.extraOrdinaryChallenges.api.Challenge
import quantico.extraOrdinaryChallenges.PauseManager

class NoJumpChallenge : Listener, Challenge {
    override val name = "NoJump"
    override var enabled = false
    override var selected = false

    override fun onStart() { enabled = true }
    override fun onStop() { enabled = false }

    @EventHandler
    fun onPlayerMove(event: PlayerMoveEvent) {
        if (!enabled || PauseManager.paused) return
        val player: Player = event.player
        val fromY = event.from.y
        val to = event.to ?: return
        val toY = to.y
        if (toY > fromY && (toY - fromY) > 0.419) {
            player.teleport(event.from)
            player.sendMessage("§cSpringen ist in dieser Challenge verboten!")
        }
    }
}
