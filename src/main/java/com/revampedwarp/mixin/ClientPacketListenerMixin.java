package com.revampedwarp.mixin;

import com.revampedwarp.warpmenu.WarpMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin {
    /** Hypixel opens a menu: the Fast Travel menu is replaced by the warp map before it is ever shown. */
    @Inject(method = "handleOpenScreen", at = @At("HEAD"), cancellable = true)
    private void rwm$onOpenScreen(ClientboundOpenScreenPacket packet, CallbackInfo ci) {
        // The packet comes first on the network thread, then again on the game thread
        if (!Minecraft.getInstance().isSameThread()) return;
        if (WarpMenu.replaceMenu(packet.getTitle().getString(), packet.getContainerId())) ci.cancel();
    }

    /** A menu was just opened, before its first frame: Porhtal's menu is covered by the Rift's map right away. */
    @Inject(method = "handleOpenScreen", at = @At("TAIL"))
    private void rwm$afterOpenScreen(ClientboundOpenScreenPacket packet, CallbackInfo ci) {
        if (!Minecraft.getInstance().isSameThread()) return;
        WarpMenu.menuOpened(packet.getTitle().getString());
    }

    /** The items of the replaced Fast Travel menu arrive: the warps it says are unlocked are learned. */
    @Inject(method = "handleContainerContent", at = @At("TAIL"))
    private void rwm$onContent(ClientboundContainerSetContentPacket packet, CallbackInfo ci) {
        if (Minecraft.getInstance().isSameThread()) WarpMenu.menuItems(packet.containerId(), packet.items());
    }
}
