/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.Level
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Level.class})
public abstract class WorldMixin {
    @Shadow
    public float rainLevel;
    private static final long b = 136656674274294L;

    @Shadow
    @Nullable
    public abstract Entity getEntity(int var1);

    @Shadow
    public abstract ResourceKey dimension();

    @Shadow
    public abstract boolean canHaveWeather();

    @Inject(method={"getRainLevel"}, at={@At(value="HEAD")}, cancellable=true)
    private void getRainGradient(CallbackInfoReturnable callbackInfoReturnable) {
        long l = b ^ 0x3479E5A86DC0L;
        long l2 = l ^ 0x6964688CFACFL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-3229257728600885802L, (long)l) != false) {
            callbackInfoReturnable.setReturnValue((Object)Float.valueOf(0.0f));
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"isRaining"}, at={@At(value="HEAD")}, cancellable=true)
    private void isRaining(CallbackInfoReturnable callbackInfoReturnable) {
        block8: {
            long l = b ^ 0x4EBA6F10AAB5L;
            long l2 = l ^ 0x13A7E2343DBAL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("r", (Object)objectArray, (long)1466526371654660771L, (long)l) == false) break block8;
        
            {
                callbackInfoReturnable.setReturnValue((Object)(this.canHaveWeather() && this.rainLevel > 0.2f ? (byte)1 : 0));
            }
        }
    }

    @Inject(method={"getThunderLevel"}, at={@At(value="HEAD")}, cancellable=true)
    private void getThunderGradient(CallbackInfoReturnable callbackInfoReturnable) {
        long l = b ^ 0x6383A8A88487L;
        long l2 = l ^ 0x3E9E258C1388L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)4208623536049216657L, (long)l) != false) {
            callbackInfoReturnable.setReturnValue((Object)Float.valueOf(0.0f));
        }
    
    }
}

