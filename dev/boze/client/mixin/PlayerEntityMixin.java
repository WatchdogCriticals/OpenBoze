/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  com.llamalad7.mixinextras.injector.v2.WrapWithCondition
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AvgLastMode2;
import dev.boze.client.gui.components.ClientComponent34;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.mixin.LivingEntityMixin;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.KeepSprint;
import dev.boze.client.systems.modules.misc.MiningTweaks;
import dev.boze.client.systems.modules.movement.Flight;
import dev.boze.client.utils.ISO88591PacketHelper;
import dev.boze.client.utils.state.ModuleState14;
import dev.boze.client.utils.state.ModuleState15;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Player.class})
public abstract class PlayerEntityMixin
extends LivingEntityMixin {
    private static final long e = 111364653754424L;

    @Override
    @Shadow
    public abstract void remove(Entity.RemovalReason var1);

    @Shadow
    public abstract Inventory getInventory();

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Player;isSpectator()Z", ordinal=1, shift=At.Shift.BEFORE)})
    private void noClipHook(CallbackInfo callbackInfo) {
        long l = e ^ 0x2C346176CCF2L;
        long l2 = l ^ 0x620473BFBEFL;
        
        if (this.noPhysics) return;
    
        {
            if (ZkmStringPool.a("\u00fd", (Object)Flight.x, (Object)new Object[0], (long)7085759083595844552L, (long)l) == false) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)Flight.x, (Object)objectArray, (long)7132675701181258783L, (long)l) == false) return;
        }
        if (Flight.x.H.a() == false) return;
        this.noPhysics = true;
    }

    @Inject(method={"isStayingOnGroundSurface"}, at={@At(value="HEAD")}, cancellable=true)
    public void clipAtLedge(CallbackInfoReturnable callbackInfoReturnable) {
        if (this != Minecraft.getInstance().player) {
            return;
        }
        ModuleState14 moduleState14 = Bootstrap.d.post(ModuleState14.a(new Object[0]));
        if (moduleState14.a(new Object[0])) {
            callbackInfoReturnable.setReturnValue((Object)true);
        }
    }

    @Inject(method={"travel"}, at={@At(value="HEAD")}, cancellable=true)
    private void onTravelPre(Vec3 vec3, CallbackInfo callbackInfo) {
        long l;
        block11: {
            long l2 = l = e ^ 0x440EE8414AC5L;
            long l3 = l2 ^ 0x7D5D0B4B357L;
            long l4 = l2 ^ 0x16A5B8595B1BL;
            long l5 = l2 ^ 0x46478165206L;
            
            if (Minecraft.getInstance().player == null) {
                return;
            }
        
            
            if (this != Minecraft.getInstance().player) {
                return;
            }
        
            
            if (!ClientComponent34.a.a(new Object[0])) break block11;
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            if (ZkmStringPool.a("\u00fd", (Object)AntiCheat.x, (Object)objectArray, (long)-1731251871005086958L, (long)l) != false) break block11;
        
            ClientComponent81.b = Minecraft.getInstance().player.getYRot();
            ClientComponent81.c = Minecraft.getInstance().player.getXRot();
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            Minecraft.getInstance().player.setYRot(ClientComponent34.a.a(objectArray));
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l5;
            Minecraft.getInstance().player.setXRot(ClientComponent34.a.b(objectArray2));
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = Float.valueOf(Minecraft.getInstance().player.getXRot());
            objectArray4[0] = Float.valueOf(ClientComponent34.a.a(objectArray3));
            ModuleState15 moduleState15 = ModuleState15.a(objectArray4);
            moduleState15.a(new Object[0]);
            Bootstrap.d.post(moduleState15);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = Float.valueOf(Minecraft.getInstance().player.getXRot());
        objectArray[0] = Float.valueOf(Minecraft.getInstance().player.getYRot());
        ModuleState15 moduleState15 = ModuleState15.a(objectArray);
        
        Bootstrap.d.post(moduleState15);
        ClientComponent81.b = Minecraft.getInstance().player.getYRot();
        ClientComponent81.c = Minecraft.getInstance().player.getXRot();
        if (moduleState15.a(new Object[0])) {
            Minecraft.getInstance().player.setYRot(moduleState15.d);
            Minecraft.getInstance().player.setXRot(moduleState15.e);
        }
    
    }

    @Inject(method={"getDestroySpeed"}, at={@At(value="RETURN")}, cancellable=true)
    private void getBlockBreakingSpeed$RETURN(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = e ^ 0x468DE3789869L;
        long l3 = l2 ^ 0x7D7236F70613L;
        long l4 = l2 ^ 0x7C48814C792EL;
        if (ZkmStringPool.a("\u00fd", (Object)MiningTweaks.x, (Object)new Object[0], (long)3949312596002479955L, (long)l) != false) {
            float f = 20.0f;
            if (MiningTweaks.x.B.a() == AvgLastMode2.Avg) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                f = ISO88591PacketHelper.a(objectArray);
            } else if (MiningTweaks.x.B.a() == AvgLastMode2.Min) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                f = ISO88591PacketHelper.b(objectArray);
            } else if (MiningTweaks.x.B.a() == AvgLastMode2.Last) {
                f = ISO88591PacketHelper.d(new Object[0]);
            }
            callbackInfoReturnable.setReturnValue((Object)Float.valueOf(((Float)callbackInfoReturnable.getReturnValue()).floatValue() * MiningTweaks.x.A.a(new Object[0]).floatValue() * (f /= 20.0f)));
        }
    }

    @Inject(method={"travel"}, at={@At(value="RETURN")}, cancellable=true)
    private void onTravelPost(Vec3 vec3, CallbackInfo callbackInfo) {
        if (Minecraft.getInstance().player == null) {
            return;
        }
        if (this != Minecraft.getInstance().player) {
            return;
        }
        Minecraft.getInstance().player.setYRot(ClientComponent81.b);
        Minecraft.getInstance().player.setXRot(ClientComponent81.c);
    }

    @ModifyReturnValue(method={"blockInteractionRange"}, at={@At(value="RETURN")})
    private double modifyReturnBlockInteractionRange(double d) {
        long l = e ^ 0x1D2AB93ED817L;
        long l2 = l ^ 0x1A49CAAE6144L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return (double)ZkmStringPool.a("r", (Object)objectArray, (long)8403644406403368159L, (long)l);
    }

    @ModifyReturnValue(method={"entityInteractionRange"}, at={@At(value="RETURN")})
    private double modifyReturnEntityInteractionRange(double d) {
        long l = e ^ 0x595C48402E7DL;
        long l2 = l ^ 0x71DE06E72C44L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return (double)ZkmStringPool.a("r", (Object)objectArray, (long)-9207733336976976231L, (long)l);
    }

    @WrapWithCondition(method={"causeExtraKnockback"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Player;setDeltaMovement(Lnet/minecraft/world/phys/Vec3;)V")})
    private boolean attack$setVelocity(Player player, Vec3 vec3) {
        boolean bl;
        long l = e ^ 0x2A55AD771C60L;
        
        if (Minecraft.getInstance().player == null) {
            return true;
        }
    
        
        if (this != Minecraft.getInstance().player) {
            return true;
        }
    
        
        bl = ZkmStringPool.a("\u00fd", (Object)KeepSprint.x, (Object)new Object[0], (long)-5564291648613278886L, (long)l) == false;
    
        return bl;
    }

    @WrapWithCondition(method={"causeExtraKnockback"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Player;setSprinting(Z)V")})
    private boolean attack$setSprinting(Player player, boolean bl) {
        boolean bl2;
        long l = e ^ 0x3F078062E417L;
        
        if (Minecraft.getInstance().player == null) {
            return true;
        }
    
        
        if (this != Minecraft.getInstance().player) {
            return true;
        }
    
        
        bl2 = ZkmStringPool.a("\u00fd", (Object)KeepSprint.x, (Object)new Object[0], (long)5382012024558347053L, (long)l) == false;
    
        return bl2;
    }
}

