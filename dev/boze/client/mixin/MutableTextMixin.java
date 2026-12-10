/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.MutableComponent
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 */
package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.IMutableText;
import net.minecraft.network.chat.MutableComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value={MutableComponent.class})
public class MutableTextMixin
implements IMutableText {
    @Unique
    private int id;

    @Override
    public void boze$setId(int n) {
        this.id = n;
    }

    @Override
    public int boze$getId() {
        return this.id;
    }
}

