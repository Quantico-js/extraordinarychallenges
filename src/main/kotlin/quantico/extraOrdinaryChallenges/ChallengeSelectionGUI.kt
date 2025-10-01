package quantico.extraOrdinaryChallenges

import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.inventory.InventoryClickEvent
import org.bukkit.inventory.Inventory
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.ItemMeta

object ChallengeSelectionGUI : Listener {
    private const val INVENTORY_TITLE = "Challenge Auswahl"
    private const val INVENTORY_SIZE = 9

    fun open(player: Player) {
        val inventory = Bukkit.createInventory(null, INVENTORY_SIZE, INVENTORY_TITLE)
        val challenges = ChallengeRegistry.challenges
        for ((index, challenge) in challenges.withIndex()) {
            val item = ItemStack(if (challenge.selected) Material.LIME_WOOL else Material.RED_WOOL)
            val meta = item.itemMeta
            meta?.setDisplayName(challenge.name)
            meta?.lore = listOf(if (challenge.selected) "§aMarkiert" else "§cOff")
            item.itemMeta = meta
            inventory.setItem(index, item)
        }
        player.openInventory(inventory)
    }

    @EventHandler
    fun onInventoryClick(event: InventoryClickEvent) {
        if (event.view.title != INVENTORY_TITLE) return
        val player = event.whoClicked as? Player ?: return
        event.isCancelled = true
        val slot = event.rawSlot
        val challenges = ChallengeRegistry.challenges
        if (slot in 0 until challenges.size) {
            val challenge = challenges[slot]
            challenge.selected = !challenge.selected
            player.sendMessage("Challenge ${challenge.name} ist jetzt ${if (challenge.selected) "markiert" else "off"}!")
            open(player)
        }
    }
}

