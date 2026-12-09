package com.revampedwarp.warpmenu

import com.google.gson.GsonBuilder
import com.revampedwarp.RevampedWarpMenu
import net.fabricmc.loader.api.FabricLoader
import java.nio.file.Files

/** The options of the map, saved in config/revamped_warp_menu.json. */
object WarpConfig {
    /** Open the map instead of Hypixel's Fast Travel menu. */
    var enabled = true

    /** Hide the warps that are not unlocked instead of showing them gray. */
    var hideLocked = false

    /** Show the warps of every island all the time. */
    var alwaysShowAllWarps = true

    /** A plain dark color behind the islands instead of the nebulas. */
    var solidBackground = false

    /** A thin white outline around the island under the mouse. */
    var hoverOutline = true

    private val gson = GsonBuilder().setPrettyPrinting().create()
    private val file get() = FabricLoader.getInstance().configDir.resolve("revamped_warp_menu.json")

    private class Data(
        var enabled: Boolean = true,
        var hideLocked: Boolean = false,
        var alwaysShowAllWarps: Boolean = true,
        var solidBackground: Boolean = false,
        var hoverOutline: Boolean = true,
    )

    fun load() {
        runCatching {
            if (!Files.exists(file)) return
            val data = gson.fromJson(Files.readString(file), Data::class.java) ?: return
            enabled = data.enabled
            hideLocked = data.hideLocked
            alwaysShowAllWarps = data.alwaysShowAllWarps
            solidBackground = data.solidBackground
            hoverOutline = data.hoverOutline
        }.onFailure { RevampedWarpMenu.logger.warn("Could not read the config", it) }
    }

    fun save() {
        runCatching {
            Files.writeString(file, gson.toJson(Data(enabled, hideLocked, alwaysShowAllWarps, solidBackground, hoverOutline)))
        }.onFailure { RevampedWarpMenu.logger.warn("Could not save the config", it) }
    }
}
