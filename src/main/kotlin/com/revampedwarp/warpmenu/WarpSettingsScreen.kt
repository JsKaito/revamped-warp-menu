package com.revampedwarp.warpmenu

import com.revampedwarp.utils.McCompat
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component

/** The options of the map: one button per option. */
class WarpSettingsScreen(private val parent: Screen?) : Screen(Component.literal("Revamped Warp Menu")) {
    private class Option(val name: String, val get: () -> Boolean, val set: (Boolean) -> Unit)

    private val options = listOf(
        Option("Enabled", { WarpConfig.enabled }, { WarpConfig.enabled = it }),
        Option("Hide Locked Warps", { WarpConfig.hideLocked }, { WarpConfig.hideLocked = it }),
        Option("Always Show Warps", { WarpConfig.alwaysShowAllWarps }, { WarpConfig.alwaysShowAllWarps = it }),
        Option("Solid Color Background", { WarpConfig.solidBackground }, { WarpConfig.solidBackground = it }),
        Option("Hover Outline", { WarpConfig.hoverOutline }, { WarpConfig.hoverOutline = it }),
    )

    override fun init() {
        val w = 220
        val x = width / 2 - w / 2
        var y = height / 2 - options.size * 12 - 10
        for (option in options) {
            addRenderableWidget(
                Button.builder(label(option)) { button ->
                    option.set(!option.get())
                    button.message = label(option)
                }.bounds(x, y, w, 20).build(),
            )
            y += 24
        }
        addRenderableWidget(Button.builder(Component.literal("Done")) { onClose() }.bounds(x, y + 8, w, 20).build())
    }

    private fun label(option: Option): Component =
        Component.literal("${option.name}: ${if (option.get()) "§aON" else "§cOFF"}")

    override fun onClose() {
        WarpConfig.save()
        McCompat.setScreen(parent)
    }

    companion object {
        /** Opens the options over the screen that is open now. */
        fun open() = McCompat.setScreen(WarpSettingsScreen(McCompat.currentScreen()))
    }
}
