/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.api.internal.interfaces;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.phys.Vec3;

public interface IBillboard {
    public boolean start(Vec3 var1, GuiGraphicsExtractor var2, double var3, double var5, double var7);

    public boolean start(Vec3 var1, GuiGraphicsExtractor var2, double var3);

    public void stop(GuiGraphicsExtractor var1);
}

