/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.EquipmentSlot$Type
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.GameType
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IEntities;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent138;
import dev.boze.client.gui.components.ClientComponent88;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.utils.EntityHelper15;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;

public class EntitiesImpl
implements IEntities,
MinecraftAccessor {
    private static final long a = 137206284751937L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean isWithinRange(Entity entity, double d) {
        double d2;
        block12: {
            LocalPlayer localPlayer;
            CallSite callSite;
            long l;
            block10: {
                block11: {
                    l = a ^ 0x68C5B6E90415L;
                    callSite = ZkmStringPool.a("r", (long)1511874471487631725L, (long)l);
                    
                    if (entity == null) return false;
                
                    {
                        localPlayer = EntitiesImpl.l.player;
                        if (callSite == null) break block10;
                        if (localPlayer != null) break block11;
                        return false;
                    }
                }
                localPlayer = entity;
            }
            
            double d3 = localPlayer.position().distanceTo(EntitiesImpl.l.player.position()) - d;
            d2 = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
            if (callSite == null) return (boolean)d2;
            if (d2 > 0) break block12;
        
            d2 = 1.0;
            return (boolean)d2;
        }
        d2 = 0.0;
        return (boolean)d2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getDistance(Entity entity, Entity entity2) {
        Entity entity3;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = a ^ 0x31E9B4F2B549L;
                callSite = ZkmStringPool.a("r", (long)-6510207255796006863L, (long)l);
                
                entity3 = entity;
                if (callSite == null) break block7;
                if (entity3 == null) return Double.MAX_VALUE;
            
                entity3 = entity2;
            }
            
            if (callSite == null) return entity3.position().distanceTo(entity2.position());
        
            if (entity3 != null) break block8;
            return Double.MAX_VALUE;
        }
        entity3 = entity;
        return entity3.position().distanceTo(entity2.position());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public Vec3 getEyePos(Entity entity) {
        Entity entity2;
        block5: {
            long l = a ^ 0x44A7D1DE6802L;
            CallSite callSite = ZkmStringPool.a("r", (long)8713459982629543290L, (long)l);
            
            entity2 = entity;
            if (callSite == null) return entity2.getEyePosition();
        
            if (entity2 != null) break block5;
            return Vec3.ZERO;
        }
        entity2 = entity;
        return entity2.getEyePosition();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean canSee(Entity entity, Entity entity2) {
        Entity entity3;
        long l;
        block8: {
            block9: {
                CallSite callSite;
                long l2;
                block7: {
                    l2 = a ^ 0x30F9395FA92EL;
                    l = l2 ^ 0x7F325A840BA2L;
                    callSite = ZkmStringPool.a("r", (long)-5062017467451777962L, (long)l2);
                    
                    entity3 = entity;
                    if (callSite == null) break block7;
                    if (entity3 == null) return false;
                
                    entity3 = entity2;
                }
                
                if (callSite == null) break block8;
            
                if (entity3 != null) break block9;
                return false;
            }
            entity3 = entity;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = entity2.getEyePosition();
        objectArray[1] = l;
        objectArray[0] = entity3.getEyePosition();
        return ClientComponent94.n(objectArray);
    }

    @Override
    public Vec3 getInterpolatedPos(Entity entity, float f) {
        long l = a ^ 0x6D147626C755L;
        
        if (entity == null) {
            return Vec3.ZERO;
        }
    
        double d = Mth.lerp((double)f, (double)entity.xOld, (double)entity.getX());
        double d2 = Mth.lerp((double)f, (double)entity.yOld, (double)entity.getY());
        double d3 = Mth.lerp((double)f, (double)entity.zOld, (double)entity.getZ());
        return new Vec3(d, d2, d3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public float getHealth(Entity entity) {
        block6: {
            Entity entity2;
            long l;
            block5: {
                long l2 = a ^ 0x10080BDD37B0L;
                l = l2 ^ 0x97CC44FF888L;
                CallSite callSite = ZkmStringPool.a("r", (long)2836767624609940168L, (long)l2);
                
                entity2 = entity;
                if (callSite == null) break block5;
            
                {
                    if (!(entity2 instanceof LivingEntity)) break block6;
                }
                entity2 = entity;
            }
            LivingEntity livingEntity = (LivingEntity)entity2;
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = livingEntity;
            return ClientComponent88.a(objectArray);
        }
        return 0.0f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public float getMaxHealth(Entity entity) {
        block6: {
            Entity entity2;
            block5: {
                long l = a ^ 0x3B82067DC897L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2848224854374302225L, (long)l);
                
                entity2 = entity;
                if (callSite == null) break block5;
            
                {
                    if (!(entity2 instanceof LivingEntity)) break block6;
                }
                entity2 = entity;
            }
            LivingEntity livingEntity = (LivingEntity)entity2;
            return livingEntity.getMaxHealth();
        }
        return 0.0f;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public int getArmorDurability(Entity entity) {
        long l = a ^ 0x7099CAEB6737L;
        CallSite callSite = ZkmStringPool.a("r", (long)8636032227651752527L, (long)l);
        
        int n = entity instanceof LivingEntity;
        if (callSite == null) return n;
        if (n == 0) return 0;
    
        LivingEntity livingEntity = (LivingEntity)entity;
        
    
        int n = 0;
        EquipmentSlot[] equipmentSlotArray = EquipmentSlot.values();
        int n2 = equipmentSlotArray.length;
        int n3 = 0;
        while (n3 < n2) {
            block9: {
                EquipmentSlot equipmentSlot = equipmentSlotArray[n3];
                
                if (equipmentSlot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR) break block9;
            
                ItemStack itemStack = livingEntity.getItemBySlot(equipmentSlot);
                
                if (itemStack.isEmpty()) break block9;
            
                n += itemStack.getMaxDamage() - itemStack.getDamageValue();
            }
            ++n3;
        }
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean hasTotem(Entity entity) {
        ItemStack itemStack;
        long l = a ^ 0x755A8BDC083CL;
        CallSite callSite = ZkmStringPool.a("r", (long)1788593489667521860L, (long)l);
        
        if (!(entity instanceof LivingEntity)) return false;
    
        LivingEntity livingEntity = (LivingEntity)entity;
        
    
        ItemStack itemStack2 = livingEntity.getOffhandItem();
        
        itemStack = itemStack2;
    
        {
            if (itemStack.isEmpty()) return false;
        }
        
        if (itemStack2.getItem() != Items.TOTEM_OF_UNDYING) return false;
        return true;
    
    }

    @Override
    public int getPing(Player player) {
        long l = a ^ 0x6E10A4CD4CF3L;
        long l2 = l ^ 0x70D52FB56D35L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = player;
        return ClientComponent88.b(objectArray);
    }

    @Override
    public boolean isHostile(Entity entity) {
        long l = a ^ 0x559CC57D9E7EL;
        long l2 = l ^ 0x3B7CAC295E08L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = entity;
        return EntityHelper15.b(objectArray);
    }

    @Override
    public boolean isPassive(Entity entity) {
        long l = a ^ 0x66348631192AL;
        long l2 = l ^ 0x61E8B5991D57L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = entity;
        return EntityHelper15.a(objectArray);
    }

    @Override
    public boolean isFriend(Entity entity) {
        long l = a ^ 0x4B980143A3E1L;
        long l2 = l ^ 0x2CB6D9989F43L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = entity;
        return (boolean)ZkmStringPool.a("r", (Object)objectArray, (long)-5546828728775456864L, (long)l);
    }

    @Override
    public boolean isTarget(Entity entity) {
        return ClientComponent138.a(new Object[]{entity});
    }

    @Override
    public boolean isInHole(Entity entity, boolean bl) {
        long l = a ^ 0x2E4EA3158E36L;
        long l2 = l ^ 0x6611F46830EFL;
        Object[] objectArray = new Object[3];
        objectArray[2] = entity;
        objectArray[1] = bl;
        objectArray[0] = l2;
        return ClientComponent94.b(objectArray);
    }

    @Override
    public boolean isBurrowed(Entity entity) {
        long l = a ^ 0x6F800D4094FDL;
        long l2 = l ^ 0x178D8A74A703L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = entity;
        return ClientComponent94.d(objectArray);
    }

    @Override
    public boolean isAlive(Entity entity) {
        boolean bl;
        block6: {
            block5: {
                Entity entity2;
                CallSite callSite;
                long l;
                block4: {
                    l = a ^ 0x52D7605D2F1BL;
                    callSite = ZkmStringPool.a("r", (long)4608725860473920099L, (long)l);
                    
                    entity2 = entity;
                    if (callSite == null) break block4;
                    if (entity2 == null) break block5;
                
                    entity2 = entity;
                }
                
                bl = entity2.isAlive();
                if (callSite == null) break block6;
                if (!bl) break block5;
            
                bl = true;
                break block6;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isInvisible(Entity entity) {
        boolean bl;
        block6: {
            block5: {
                Entity entity2;
                CallSite callSite;
                long l;
                block4: {
                    l = a ^ 0x6D5F04C0C08FL;
                    callSite = ZkmStringPool.a("r", (long)-3431386361290443273L, (long)l);
                    
                    entity2 = entity;
                    if (callSite == null) break block4;
                    if (entity2 == null) break block5;
                
                    entity2 = entity;
                }
                
                bl = entity2.isInvisible();
                if (callSite == null) break block6;
                if (!bl) break block5;
            
                bl = true;
                break block6;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isMoving(Entity entity) {
        double d;
        block9: {
            Entity entity2;
            CallSite callSite;
            long l;
            block7: {
                block8: {
                    l = a ^ 0x73B4CF8789FL;
                    callSite = ZkmStringPool.a("r", (long)7525847221645938151L, (long)l);
                    
                    entity2 = entity;
                    if (callSite == null) break block7;
                
                    if (entity2 != null) break block8;
                    return false;
                }
                entity2 = entity;
            }
            
            double d2 = entity2.position().distanceTo(new Vec3(entity.xo, entity.yo, entity.zo)) - 0.001;
            d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
            if (callSite == null) return (boolean)d;
            if (d <= 0) break block9;
        
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }

    @Override
    public GameType getGameMode(Player player) {
        long l = a ^ 0x273DB913165CL;
        long l2 = l ^ 0x500B8D691BFCL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = player;
        return ClientComponent88.a(objectArray);
    }
}

