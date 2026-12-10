/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  com.llamalad7.mixinextras.injector.v2.WrapWithCondition
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.caffeinemc.mods.sodium.client.model.color.ColorProvider
 *  net.caffeinemc.mods.sodium.client.model.quad.ModelQuadView
 *  net.caffeinemc.mods.sodium.client.model.quad.properties.ModelQuadFacing
 *  net.caffeinemc.mods.sodium.client.render.chunk.compile.buffers.ChunkModelBuilder
 *  net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer
 *  net.caffeinemc.mods.sodium.client.render.chunk.terrain.material.Material
 *  net.caffeinemc.mods.sodium.client.render.chunk.translucent_sorting.TranslucentGeometryCollector
 *  net.caffeinemc.mods.sodium.client.world.LevelSlice
 *  net.minecraft.client.renderer.block.FluidModel
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.material.FluidState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin.sodium;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.XRay;
import net.caffeinemc.mods.sodium.client.model.color.ColorProvider;
import net.caffeinemc.mods.sodium.client.model.quad.ModelQuadView;
import net.caffeinemc.mods.sodium.client.model.quad.properties.ModelQuadFacing;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.buffers.ChunkModelBuilder;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer;
import net.caffeinemc.mods.sodium.client.render.chunk.terrain.material.Material;
import net.caffeinemc.mods.sodium.client.render.chunk.translucent_sorting.TranslucentGeometryCollector;
import net.caffeinemc.mods.sodium.client.world.LevelSlice;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={DefaultFluidRenderer.class}, remap=false)
public class DefaultFluidRendererMixin {
    @Unique
    private boolean boze$xrayKeep;
    private static final long a = 24605521420882L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"render"}, at={@At(value="HEAD")})
    private void render$xrayKeep(LevelSlice levelSlice, BlockState blockState, FluidState fluidState, BlockPos blockPos, BlockPos blockPos2, TranslucentGeometryCollector translucentGeometryCollector, ChunkModelBuilder chunkModelBuilder, Material material, ColorProvider colorProvider, FluidModel fluidModel, CallbackInfo callbackInfo) {
        boolean bl;
        block6: {
            block5: {
                long l = a ^ 0x4C31DBAB996BL;
                long l2 = l ^ 0x244FB3DA6A11L;
                
                DefaultFluidRendererMixin defaultFluidRendererMixin = this;
                if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)new Object[0], (long)-4780923447346031557L, (long)l) == false) break block5;
            
                {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = fluidState.createLegacyBlock().getBlock();
                    objectArray[0] = l2;
                    if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)objectArray, (long)-4679898943052606651L, (long)l) == false) break block5;
                }
                bl = true;
                break block6;
            }
            bl = false;
        }
        defaultFluidRendererMixin.boze$xrayKeep = bl;
    }

    @ModifyReturnValue(method={"isFullBlockFluidSideVisible"}, at={@At(value="RETURN")})
    private boolean isFullBlockFluidSideVisible$xray(boolean bl, BlockGetter blockGetter, BlockPos blockPos, Direction direction, FluidState fluidState) {
        if (bl || !this.boze$xrayKeep) {
            return bl;
        }
        BlockState blockState = blockGetter.getBlockState(blockPos.relative(direction));
        return !blockState.getFluidState().getType().isSame(fluidState.getType());
    }

    @ModifyReturnValue(method={"isFluidSideExposed(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/Direction;F)Z"}, at={@At(value="RETURN")})
    private boolean isFluidSideExposed$xray(boolean bl) {
        return this.boze$xrayKeep || bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WrapWithCondition(method={"render"}, at={@At(value="INVOKE", target="Lnet/caffeinemc/mods/sodium/client/render/chunk/compile/pipeline/DefaultFluidRenderer;writeQuad(Lnet/caffeinemc/mods/sodium/client/render/chunk/compile/buffers/ChunkModelBuilder;Lnet/caffeinemc/mods/sodium/client/render/chunk/translucent_sorting/TranslucentGeometryCollector;Lnet/caffeinemc/mods/sodium/client/render/chunk/terrain/material/Material;Lnet/minecraft/core/BlockPos;Lnet/caffeinemc/mods/sodium/client/model/quad/ModelQuadView;Lnet/caffeinemc/mods/sodium/client/model/quad/properties/ModelQuadFacing;Z)V")})
    private boolean render$underwaterBackFace(DefaultFluidRenderer defaultFluidRenderer, ChunkModelBuilder chunkModelBuilder, TranslucentGeometryCollector translucentGeometryCollector, Material material, BlockPos blockPos, ModelQuadView modelQuadView, ModelQuadFacing modelQuadFacing, boolean bl, @Local(argsOnly=true) FluidState fluidState) {
        long l = a ^ 0x61E61B57D4ECL;
        long l2 = l ^ 0x1EE0129BFCEBL;
        
        if (!bl) return true;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("r", (Object)objectArray, (long)-877058031973294474L, (long)l) == false) return true;
            if (fluidState.is(FluidTags.WATER)) return false;
        }
        return true;
    }

    @ModifyReturnValue(method={"getUpFaceExposureByNeighbors"}, at={@At(value="RETURN")})
    private int getUpFaceExposureByNeighbors$xray(int n) {
        return this.boze$xrayKeep ? 3 : n;
    }
}

