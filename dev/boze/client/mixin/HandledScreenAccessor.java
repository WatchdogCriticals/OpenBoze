/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 *  net.minecraft.world.inventory.Slot
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package dev.boze.client.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={AbstractContainerScreen.class})
public interface HandledScreenAccessor {
    @Accessor
    public int getImageWidth();

    @Accessor
    public int getImageHeight();

    @Accessor(value="leftPos")
    public int getX();

    @Accessor(value="topPos")
    public int getY();

    @Accessor(value="hoveredSlot")
    public Slot getHovered();
}

