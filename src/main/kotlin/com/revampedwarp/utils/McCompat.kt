package com.revampedwarp.utils

import net.minecraft.client.Minecraft
import net.minecraft.client.gui.screens.Screen

/** Screen access (Minecraft 26.3 keeps the open screen in its Gui). */
object McCompat {
    private val minecraft get() = Minecraft.getInstance()

    /** The screen open right now, or null in game. */
    fun currentScreen(): Screen? = minecraft.gui.screen()

    /** Opens [screen], or closes the open one with null. */
    fun setScreen(screen: Screen?) = minecraft.gui.setScreen(screen)
}
