package com.revampedwarp.warpmenu

import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import com.revampedwarp.RevampedWarpMenu
import net.fabricmc.loader.api.FabricLoader
import net.minecraft.client.Minecraft
import java.nio.file.Files

/** Which warps each SkyBlock profile has unlocked, saved in config/revamped_warp_menu_storage.json. */
object WarpStorage {
    private val gson = GsonBuilder().setPrettyPrinting().create()
    private val file get() = FabricLoader.getInstance().configDir.resolve("revamped_warp_menu_storage.json")

    /** Account and profile ("<uuid>:<profile>") to the warps it unlocked. */
    private var profiles: MutableMap<String, MutableMap<String, Boolean>> = mutableMapOf()

    /** The current SkyBlock profile name in lowercase, or null if not known yet. */
    var profileName: String? = null

    /** The unlocked warps of the current profile (a shared one while the profile is not known yet). */
    val fastTravel: MutableMap<String, Boolean>
        get() {
            val uuid = Minecraft.getInstance().user.profileId
            return profiles.getOrPut("$uuid:${profileName ?: "unknown"}") { mutableMapOf() }
        }

    fun load() {
        runCatching {
            if (!Files.exists(file)) return
            val type = object : TypeToken<MutableMap<String, MutableMap<String, Boolean>>>() {}.type
            profiles = gson.fromJson(Files.readString(file), type) ?: return
        }.onFailure { RevampedWarpMenu.logger.warn("Could not read the storage", it) }
    }

    fun save() {
        runCatching { Files.writeString(file, gson.toJson(profiles)) }
            .onFailure { RevampedWarpMenu.logger.warn("Could not save the storage", it) }
    }
}
