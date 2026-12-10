/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.network.protocol.game.ClientboundEntityEventPacket
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.utils;

import com.mojang.authlib.GameProfile;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.OtherClientPlayerEntityImpl;
import dev.boze.client.systems.modules.render.PopChams;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public class PacketHelper8
extends OtherClientPlayerEntityImpl {
    private static final long d = 115956254786290L;
    private static final Map g = new HashMap(13);

    public PacketHelper8(ClientLevel clientLevel, GameProfile gameProfile) {
        long l = d ^ 0x743E0EC22FDAL;
        long l2 = l ^ 0x618949CB68B2L;
        super(l2, clientLevel, gameProfile);
    }

    public ItemStack getItemBySlot(EquipmentSlot equipmentSlot) {
        return super.getItemBySlot(equipmentSlot);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void setHealth(float f) {
        block5: {
            block6: {
                long l = d ^ 0x307F8ED36A93L;
                long l2 = l ^ 0x188D419C1C4L;
                CallSite callSite = ZkmStringPool.a("r", (long)3180202957694514649L, (long)l);
                
                if (callSite == false) break block5;
            
                {
                    if (!(f <= 0.0f)) break block6;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                this.a(objectArray);
                return;
            }
            super.setHealth(f);
        }
    }

    public void remove(Entity.RemovalReason removalReason) {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block12: {
            CallSite callSite;
            long l;
            block10: {
                Object object;
                block11: {
                    l = (Long)objectArray[0];
                    long l2 = (l = d ^ l) ^ 0x568377BF8B68L;
                    ClientboundEntityEventPacket clientboundEntityEventPacket = new ClientboundEntityEventPacket((Entity)this, 35);
                    callSite = ZkmStringPool.a("r", (long)-5850305126252201923L, (long)l);
                    
                    ZkmStringPool.a("\u00fd", (Object)clientboundEntityEventPacket, (Object)PacketHelper8.l.player.connection, (long)-5822219940104891221L, (long)l);
                    object = ZkmStringPool.a("\u00fd", (Object)PopChams.x, (Object)new Object[0], (long)-5924251311051209643L, (long)l);
                    if (callSite != false) break block10;
                
                    {
                        if (object == false) break block11;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l2;
                    objectArray2[0] = this;
                    ZkmStringPool.a("\u00fd", (Object)PopChams.x, (Object)objectArray2, (long)-5926204009520092002L, (long)l);
                }
                super.setHealth(1.0f);
                this.setAbsorptionAmount(8.0f);
                this.removeAllEffects();
                this.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 900, 1));
                object = this.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, 1));
            }
            
            if (ZkmStringPool.a("r", (long)-5812883791672609572L, (long)l) == false) break block12;
        
            {
                ZkmStringPool.a("r", (callSite == false ? 1 : 0) != 0, (long)-5926260377450426366L, (long)l);
            }
        }
    }
}

