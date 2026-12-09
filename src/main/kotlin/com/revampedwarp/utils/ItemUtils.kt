package com.revampedwarp.utils

import net.minecraft.core.component.DataComponents
import net.minecraft.world.item.ItemStack

object ItemUtils {
    /** The item name without color codes. */
    fun ItemStack.getCleanName(): String = hoverName.string

    /** The lore lines (the tooltip below the name) without color codes. */
    fun ItemStack.getCleanLore(): List<String> = get(DataComponents.LORE)?.lines()?.map { it.string }.orEmpty()
}
