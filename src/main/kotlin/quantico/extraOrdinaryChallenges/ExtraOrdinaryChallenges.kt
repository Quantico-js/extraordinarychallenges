package quantico.extraOrdinaryChallenges

import org.bukkit.plugin.java.JavaPlugin
import quantico.extraOrdinaryChallenges.challenges.NoJumpChallenge

class ExtraOrdinaryChallenges : JavaPlugin() {

    override fun onEnable() {
        PauseManager.stopTimer()
        val noJump = NoJumpChallenge()
        ChallengeRegistry.register(noJump)
        server.pluginManager.registerEvents(noJump, this)
        server.pluginManager.registerEvents(ChallengeSelectionGUI, this)

        getCommand("cstart")?.setExecutor { sender, _, _, _ ->
            ChallengeRegistry.startSelected()
            sender.sendMessage("Alle markierten Challenges sind jetzt aktiv!")
            PauseManager.startTimer()
            true
        }
        getCommand("cstop")?.setExecutor { sender, _, _, _ ->
            ChallengeRegistry.resetAll()
            sender.sendMessage("Alle Challenges gestoppt und Markierungen entfernt!")
            PauseManager.stopTimer()
            true
        }
        getCommand("cpause")?.setExecutor { sender, _, _, _ ->
            if (!PauseManager.running) {
                sender.sendMessage("§cKann nicht pausieren – keine Challenge gestartet!")
                return@setExecutor true
            }
            if (!PauseManager.paused) {
                PauseManager.pause()
                sender.sendMessage("§ePause aktiviert!")
            } else {
                PauseManager.resume()
                sender.sendMessage("§aPause beendet!")
            }
            true
        }
        getCommand("cchallenges")?.setExecutor { sender, _, _, _ ->
            val player = sender as? org.bukkit.entity.Player
            if (player == null) {
                sender.sendMessage("Nur Spieler können das GUI öffnen!")
                return@setExecutor true
            }
            ChallengeSelectionGUI.open(player)
            true
        }
    }

    override fun onDisable() {
        PauseManager.stopTimer()
        ChallengeRegistry.resetAll()
        PauseManager.resume()
    }
}
