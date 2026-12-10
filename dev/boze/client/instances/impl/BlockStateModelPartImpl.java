/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.block.dispatch.BlockStateModelPart
 *  net.minecraft.client.resources.model.sprite.Material$Baked
 *  net.minecraft.core.Direction
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.instances.impl;

import dev.boze.client.gui.GuiHelper12;
import dev.boze.client.instances.impl.RandomAccessImpl;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.Nullable;

public class BlockStateModelPartImpl
implements BlockStateModelPart {
    public final BlockStateModelPart a;
    public final GuiHelper12 b;

    public BlockStateModelPartImpl(GuiHelper12 guiHelper12, BlockStateModelPart blockStateModelPart) {
        this.a = blockStateModelPart;
        GuiHelper12 guiHelper122 = guiHelper12;
        Objects.requireNonNull(guiHelper122);
        this.b = guiHelper122;
    }

    public List getQuads(@Nullable Direction direction) {
        return new RandomAccessImpl(this.b, this.a.getQuads(direction));
    }

    public boolean useAmbientOcclusion() {
        return this.a.useAmbientOcclusion();
    }

    public Material.Baked particleMaterial() {
        return this.a.particleMaterial();
    }

    public int materialFlags() {
        return this.a.materialFlags();
    }
}

