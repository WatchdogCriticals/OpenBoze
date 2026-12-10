/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.vehicle.boat.AbstractBoat
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.movement.AutoWalk;
import dev.boze.client.systems.modules.movement.BoatFly;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={AbstractBoat.class})
public abstract class AbstractBoatEntityMixin {
    @Unique
    private boolean ignore = false;
    private static final long a = 116366374606935L;

    @Shadow
    public abstract void setInput(boolean var1, boolean var2, boolean var3, boolean var4);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"setInput"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSetInput(boolean bl, boolean bl2, boolean bl3, boolean bl4, CallbackInfo callbackInfo) {
        block16: {
            boolean bl5;
            boolean bl6;
            boolean bl7;
            boolean bl8;
            AbstractBoatEntityMixin abstractBoatEntityMixin;
            block19: {
                block18: {
                    block17: {
                        long l = a ^ 0xA87E8C05359L;
                        
                        if (this.ignore) {
                            return;
                        }
                    
                        
                        if (ZkmStringPool.a("\u00fd", (Object)AutoWalk.x, (Object)new Object[0], (long)5589396458450215948L, (long)l) == false) break block16;
                    
                        {
                            this.ignore = true;
                            abstractBoatEntityMixin = this;
                            bl8 = bl;
                            bl7 = bl2;
                            bl6 = bl3 || AutoWalk.x.y.a() == false;
                        }
                        
                        if (bl4) break block17;
                    
                        {
                            if (!AutoWalk.x.y.a().booleanValue()) break block18;
                        }
                    }
                    bl5 = true;
                    break block19;
                }
                bl5 = false;
            }
            abstractBoatEntityMixin.setInput(bl8, bl7, bl6, bl5);
            callbackInfo.cancel();
            this.ignore = false;
        }
    }

    @Inject(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/vehicle/boat/AbstractBoat;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V")}, cancellable=true)
    private void onTickInvokeMove(CallbackInfo callbackInfo) {
        long l = a ^ 0x66378CDEC99BL;
        long l2 = l ^ 0x43D57332E1EBL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)BoatFly.x, (Object)objectArray, (long)-3071000568300534121L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }

    @Inject(method={"controlBoat"}, at={@At(value="HEAD")}, cancellable=true)
    private void onUpdatePaddles(CallbackInfo callbackInfo) {
        long l = a ^ 0x76F963797A5CL;
        long l2 = l ^ 0x4FF2F30D6C71L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)BoatFly.x, (Object)objectArray, (long)7485484854216818085L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }
}

