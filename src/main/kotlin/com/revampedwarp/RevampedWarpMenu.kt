package com.revampedwarp

import com.revampedwarp.warpmenu.WarpConfig
import com.revampedwarp.warpmenu.WarpMenu
import com.revampedwarp.warpmenu.WarpStorage
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents
import org.slf4j.LoggerFactory

/** Revamped Warp Menu: a 3D map of the SkyBlock islands (and the Rift) in place of Hypixel's Fast Travel menu. */
object RevampedWarpMenu : ClientModInitializer {
    const val MOD_ID = "revamped_warp_menu"
    val logger = LoggerFactory.getLogger("Revamped Warp Menu")!!

    override fun onInitializeClient() {
        WarpConfig.load()
        WarpStorage.load()
        WarpMenu.init()
        ClientTickEvents.END_CLIENT_TICK.register { WarpMenu.onTick() }
        ClientReceiveMessageEvents.GAME.register { message, overlay -> if (!overlay) WarpMenu.onChat(message) }
        ClientPlayConnectionEvents.DISCONNECT.register { _, _ ->
            WarpMenu.onDisconnect()
            WarpStorage.save()
        }
        ClientLifecycleEvents.CLIENT_STOPPING.register {
            WarpStorage.save()
            WarpConfig.save()
        }
    }
}
