package quantico.extraOrdinaryChallenges

import org.bukkit.Bukkit
import net.md_5.bungee.api.ChatMessageType
import net.md_5.bungee.api.chat.TextComponent

object PauseManager {
    var paused = false
    var running = false // Neu: Challenge läuft überhaupt?
    var timerSeconds = 0
    private var taskId: Int? = null

    fun startTimer() {
        if (running) return
        running = true
        paused = false
        timerSeconds = 0
        taskId = Bukkit.getScheduler().scheduleSyncRepeatingTask(
            Bukkit.getPluginManager().getPlugin("ExtraOrdinaryChallenges")!!,
            { showTimer() }, 0L, 20L
        )
    }

    fun stopTimer() {
        running = false
        paused = false
        if (taskId != null) Bukkit.getScheduler().cancelTask(taskId!!)
        taskId = null
        showTimer() // Damit „Gestoppt“ auch direkt angezeigt wird
    }

    fun pause() {
        if (paused || !running) return
        paused = true
        showTimer()
    }

    fun resume() {
        if (!paused) return
        paused = false
        showTimer()
    }

    private fun showTimer() {
        if (!running) {
            Bukkit.getOnlinePlayers().forEach {
                it.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent("§eTimer: Gestoppt!"))
            }
            return
        }
        if (!paused) timerSeconds++
        val min = timerSeconds / 60
        val sec = timerSeconds % 60
        val label = if (paused) "§eTimer: %02d:%02d §c(Pausiert)".format(min, sec) else "§eTimer: %02d:%02d".format(min, sec)
        Bukkit.getOnlinePlayers().forEach {
            it.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent(label))
        }
    }
}
