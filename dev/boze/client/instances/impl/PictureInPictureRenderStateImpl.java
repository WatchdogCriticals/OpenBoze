/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.navigation.ScreenRectangle
 *  net.minecraft.client.model.object.banner.BannerFlagModel
 *  net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.level.block.entity.BannerPatternLayers
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.instances.impl;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.model.object.banner.BannerFlagModel;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.jetbrains.annotations.Nullable;

public record PictureInPictureRenderStateImpl(BannerFlagModel bw, DyeColor bx, BannerPatternLayers by, int x0, int y0, int x1, int y1, @Nullable ScreenRectangle scissorArea, @Nullable ScreenRectangle bounds, float scale) implements PictureInPictureRenderState
{
    public PictureInPictureRenderStateImpl(BannerFlagModel bannerFlagModel, DyeColor dyeColor, BannerPatternLayers bannerPatternLayers, int n, int n2, int n3, int n4, @Nullable ScreenRectangle screenRectangle, float f) {
        this(bannerFlagModel, dyeColor, bannerPatternLayers, n, n2, n3, n4, screenRectangle, PictureInPictureRenderState.getBounds((int)n, (int)n2, (int)n3, (int)n4, (ScreenRectangle)screenRectangle), f);
    }
}

