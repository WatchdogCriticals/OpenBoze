/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Inventory
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.state.BooleanState4;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Inventory.class})
public class PlayerInventoryMixin {
    private static final long a = 32228249857716L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getSelectedItem"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetSelectedStack(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = a ^ 0x3F36F7C631A3L;
        long l3 = l2 ^ 0x407F549F95C6L;
        long l4 = l2 ^ 0x1EDC510D925FL;
        long l5 = l2 ^ 0xBBECE002C2EL;
        
        if (!BooleanState4.m) {
            return;
        }
    
        
        if (PacketComponent2.m != -1) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l5;
            callbackInfoReturnable.setReturnValue((Object)((Inventory)this).getItem(PacketComponent2.b(objectArray)));
            return;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        if (!PacketComponent2.c(objectArray)) return;
    
        {
            if (AntiCheat.x.O.a() == false) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        callbackInfoReturnable.setReturnValue((Object)PacketComponent2.c(objectArray));
    }
}

