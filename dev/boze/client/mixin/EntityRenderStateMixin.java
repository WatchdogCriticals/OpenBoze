/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.state.EntityRenderState
 *  net.minecraft.world.entity.Entity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 */
package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.IEntityRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value={EntityRenderState.class})
public abstract class EntityRenderStateMixin
implements IEntityRenderState {
    @Unique
    private Entity boze$entity;

    @Override
    public Entity boze$getEntity() {
        return this.boze$entity;
    }

    @Override
    public void boze$setEntity(Entity entity) {
        this.boze$entity = entity;
    }
}

