package com.revampedwarp.utils

import net.minecraft.client.Minecraft
import net.minecraft.network.chat.Component

object ChatUtils {
    /** A message in the player's chat, after the mod's prefix. */
    fun chat(message: String) {
        val minecraft = Minecraft.getInstance()
        minecraft.execute {
            minecraft.player?.sendSystemMessage(Component.literal("§bRevamped Warp Menu §8» §e$message"))
        }
    }

    /** Sends a chat message or command (starting with /) to the server, as if the player typed it. */
    fun sendMessageToServer(message: String) {
        val connection = Minecraft.getInstance().player?.connection ?: return
        if (message.startsWith("/")) connection.sendCommand(message.removePrefix("/")) else connection.sendChat(message)
    }
}
