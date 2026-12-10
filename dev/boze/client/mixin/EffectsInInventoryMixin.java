/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 *  net.minecraft.client.gui.screens.inventory.EffectsInInventory
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.Constant
 *  org.spongepowered.asm.mixin.injection.ModifyConstant
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.misc.InventoryTweaks;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.EffectsInInventory;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value={EffectsInInventory.class})
public abstract class EffectsInInventoryMixin {
    @Shadow
    @Final
    private AbstractContainerScreen screen;
    private static final long a = 131183522269490L;

    @ModifyConstant(method={"canSeeEffects", "extractRenderState"}, constant={@Constant(intValue=2)})
    private int offsetEffectsPastShulkerSidebar(int n) {
        long l = a ^ 0x251837373708L;
        long l2 = l ^ 0x2A7F7828E598L;
        Object[] objectArray = new Object[3];
        objectArray[2] = l2;
        objectArray[1] = n;
        objectArray[0] = this.screen;
        return (int)ZkmStringPool.a("\u00fd", (Object)InventoryTweaks.x, (Object)objectArray, (long)-535721088883248127L, (long)l);
    }
}

