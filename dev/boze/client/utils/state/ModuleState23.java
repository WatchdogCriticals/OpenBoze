/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.ModuleHelper;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;

public class ModuleState23
extends ModuleHelper {
    private static final ModuleState23 c = new ModuleState23();
    public BlockEntityRenderState d;

    public static ModuleState23 a(Object[] objectArray) {
        BlockEntityRenderState blockEntityRenderState = (BlockEntityRenderState)objectArray[0];
        ModuleState23.c.d = blockEntityRenderState;
        c.b(new Object[]{false});
        return c;
    }
}

