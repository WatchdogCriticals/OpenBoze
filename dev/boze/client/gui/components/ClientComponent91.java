/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.tags.DamageTypeTags
 *  net.minecraft.tags.EntityTypeTags
 *  net.minecraft.world.damagesource.CombatRules
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.attributes.AttributeInstance
 *  net.minecraft.world.entity.ai.attributes.AttributeModifier
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.MaceItem
 *  net.minecraft.world.item.component.ItemAttributeModifiers
 *  net.minecraft.world.item.enchantment.Enchantments
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.GameType
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent88;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.utils.ClientHelper10;
import dev.boze.client.utils.ItemHelper7;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.access.ClientAccessor27;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.DataRecord;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.lang.invoke.CallSite;
import java.util.function.BiFunction;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent91
implements MinecraftAccessor {
    public static final ClientAccessor27 a;
    public static final ClientAccessor27 b;
    private static final long d;

    public static float a(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        Vec3 vec32 = (Vec3)objectArray[2];
        long l = (Long)objectArray[3];
        ClientAccessor27 clientAccessor27 = (ClientAccessor27)objectArray[4];
        long l2 = (l = d ^ l) ^ 0x3CB014FD8704L;
        AABB aABB = livingEntity.getBoundingBox().move(vec3.subtract(livingEntity.position()));
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = clientAccessor27;
        objectArray2[5] = Float.valueOf(12.0f);
        objectArray2[4] = l2;
        objectArray2[3] = vec32;
        objectArray2[2] = aABB;
        objectArray2[1] = vec3;
        objectArray2[0] = livingEntity;
        return ClientComponent91.b(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static float b(Object[] objectArray) {
        double d;
        double d2;
        long l;
        float f;
        LivingEntity livingEntity;
        block5: {
            long l2;
            ClientAccessor27 clientAccessor27;
            Vec3 vec3;
            AABB aABB;
            block6: {
                livingEntity = (LivingEntity)objectArray[0];
                Vec3 vec32 = (Vec3)objectArray[1];
                aABB = (AABB)objectArray[2];
                vec3 = (Vec3)objectArray[3];
                long l3 = (Long)objectArray[4];
                f = ((Float)objectArray[5]).floatValue();
                clientAccessor27 = (ClientAccessor27)objectArray[6];
                long l4 = l3 = ClientComponent91.d ^ l3;
                l2 = l4 ^ 0x15DFF7DF8D61L;
                l = l4 ^ 0x2F298B9F98D1L;
                d2 = vec32.distanceTo(vec3);
                CallSite callSite = ZkmStringPool.a("r", (long)4703914896015784368L, (long)l3);
                
                d = d2;
                if (callSite == null) break block5;
            
                if (!(d > (double)f)) break block6;
                return 0.0f;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = clientAccessor27;
            objectArray2[2] = aABB;
            objectArray2[1] = l2;
            objectArray2[0] = vec3;
            d = ClientComponent91.p(objectArray2);
        }
        double d3 = d;
        double d4 = (1.0 - d2 / (double)f) * d3;
        float f2 = (int)((d4 * d4 + d4) / 2.0 * 7.0 * 12.0 + 1.0);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = ClientComponent91.l.level.damageSources().explosion(null);
        objectArray3[2] = livingEntity;
        objectArray3[1] = l;
        objectArray3[0] = Float.valueOf(f2);
        return ClientComponent91.l(objectArray3);
    }

    public static float c(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec3 = (Vec3)objectArray[2];
        long l2 = (l = d ^ l) ^ 0xD9C9356F012L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = l2;
        objectArray2[3] = false;
        objectArray2[2] = Float.valueOf(12.0f);
        objectArray2[1] = vec3;
        objectArray2[0] = livingEntity;
        return ClientComponent91.g(objectArray2);
    }

    public static float d(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = d ^ l) ^ 0x2D576D8827F1L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = l2;
        objectArray2[3] = false;
        objectArray2[2] = Float.valueOf(10.0f);
        objectArray2[1] = vec3;
        objectArray2[0] = livingEntity;
        return ClientComponent91.g(objectArray2);
    }

    public static float e(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec3 = (Vec3)objectArray[2];
        long l2 = (l = d ^ l) ^ 0x779D971931F9L;
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = Blocks.AIR.defaultBlockState();
        objectArray2[5] = BlockPos.containing((Position)vec3);
        objectArray2[4] = l2;
        objectArray2[3] = false;
        objectArray2[2] = Float.valueOf(10.0f);
        objectArray2[1] = vec3;
        objectArray2[0] = livingEntity;
        return ClientComponent91.f(objectArray2);
    }

    private static float f(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        float f = ((Float)objectArray[2]).floatValue();
        boolean bl = (Boolean)objectArray[3];
        long l = (Long)objectArray[4];
        BlockPos blockPos = (BlockPos)objectArray[5];
        BlockState blockState = (BlockState)objectArray[6];
        long l2 = (l = d ^ l) ^ 0x7B0DFEC9440BL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = blockState;
        objectArray2[0] = blockPos;
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = l2;
        objectArray3[4] = ClientComponent91.a(objectArray2);
        objectArray3[3] = bl;
        objectArray3[2] = Float.valueOf(f);
        objectArray3[1] = vec3;
        objectArray3[0] = livingEntity;
        return ClientComponent91.h(objectArray3);
    }

    private static float g(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        float f = ((Float)objectArray[2]).floatValue();
        boolean bl = (Boolean)objectArray[3];
        long l = (Long)objectArray[4];
        long l2 = (l = d ^ l) ^ 0x3CFA49540EA2L;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = l2;
        objectArray2[4] = a;
        objectArray2[3] = bl;
        objectArray2[2] = Float.valueOf(f);
        objectArray2[1] = vec3;
        objectArray2[0] = livingEntity;
        return ClientComponent91.h(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static float h(Object[] objectArray) {
        Vec3 vec3;
        Player player;
        boolean bl;
        long l;
        long l2;
        ClientAccessor27 clientAccessor27;
        boolean bl2;
        float f;
        Vec3 vec32;
        LivingEntity livingEntity;
        block22: {
            block23: {
                boolean bl3;
                Player player2;
                LivingEntity livingEntity2;
                CallSite callSite;
                long l3;
                block20: {
                    block21: {
                        livingEntity = (LivingEntity)objectArray[0];
                        vec32 = (Vec3)objectArray[1];
                        f = ((Float)objectArray[2]).floatValue();
                        bl2 = (Boolean)objectArray[3];
                        clientAccessor27 = (ClientAccessor27)objectArray[4];
                        l2 = (Long)objectArray[5];
                        long l4 = l2 = d ^ l2;
                        l3 = l4 ^ 0x291BAA878FFFL;
                        l = l4 ^ 0x8BB2BE18B03L;
                        callSite = ZkmStringPool.a("r", (long)-8044887268242708307L, (long)l2);
                        
                        livingEntity2 = livingEntity;
                        if (callSite == null) break block20;
                    
                        {
                            if (livingEntity2 != null) break block21;
                            return 0.0f;
                        }
                    }
                    livingEntity2 = livingEntity;
                }
                
                bl = livingEntity2 instanceof Player;
                if (callSite == null) break block22;
                if (!bl) break block23;
            
                player = (Player)livingEntity;
                
                player2 = player;
            
                {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l3;
                    objectArray2[0] = player2;
                    if (ClientComponent88.a(objectArray2) != GameType.CREATIVE) break block23;
                }
                
                bl3 = player instanceof RemotePlayerSubclass;
            
                {
                    if (bl3) break block23;
                    return 0.0f;
                }
            }
            bl = bl2;
        }
        
        vec3 = bl ? livingEntity.position().add(livingEntity.getDeltaMovement()) : livingEntity.position();
    
        player = vec3;
        AABB aABB = livingEntity.getBoundingBox();
        if (bl2) {
            aABB = aABB.move(livingEntity.getDeltaMovement());
        }
        Object[] objectArray3 = new Object[7];
        objectArray3[6] = clientAccessor27;
        objectArray3[5] = Float.valueOf(f);
        objectArray3[4] = l;
        objectArray3[3] = vec32;
        objectArray3[2] = aABB;
        objectArray3[1] = player;
        objectArray3[0] = livingEntity;
        return ClientComponent91.b(objectArray3);
    }

    public static ClientAccessor27 a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        BlockState blockState = (BlockState)objectArray[1];
        BlockState blockState2 = blockState;
        BlockPos blockPos3 = blockPos;
        return (dataRecord, blockPos2) -> {
            BlockState blockState2;
            BlockState blockState3;
            block6: {
                CallSite callSite;
                long l;
                block7: {
                    l = d ^ 0x7CA15334F93L;
                    callSite = ZkmStringPool.a("r", (long)1425816140025834302L, (long)l);
                    if (!blockPos2.equals((Object)blockPos3)) break block7;
                    blockState3 = blockState2;
                    if (callSite != null) break block6;
                }
                blockState3 = ClientComponent91.l.level.getBlockState(blockPos2);
                
                blockState2 = blockState3;
                if (callSite == null) return blockState2.getCollisionShape((BlockGetter)ClientComponent91.l.level, blockPos2).clip(dataRecord.bD(), dataRecord.bE(), blockPos2);
            
                if (!(blockState2.getBlock().getExplosionResistance() < 600.0f)) break block6;
                return null;
            }
            blockState2 = blockState3;
            return blockState2.getCollisionShape((BlockGetter)ClientComponent91.l.level, blockPos2).clip(dataRecord.bD(), dataRecord.bE(), blockPos2);
        };
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float i(Object[] objectArray) {
        DamageSource damageSource;
        float f;
        long l;
        long l2;
        ItemStack itemStack;
        LivingEntity livingEntity;
        LivingEntity livingEntity2;
        block20: {
            block19: {
                LivingEntity livingEntity3;
                block18: {
                    CallSite callSite;
                    AttributeInstance attributeInstance2;
                    long l3;
                    block17: {
                        ItemAttributeModifiers itemAttributeModifiers;
                        block16: {
                            Object object;
                            block14: {
                                block15: {
                                    livingEntity2 = (LivingEntity)objectArray[0];
                                    livingEntity = (LivingEntity)objectArray[1];
                                    itemStack = (ItemStack)objectArray[2];
                                    l3 = (Long)objectArray[3];
                                    long l4 = l3 = d ^ l3;
                                    l2 = l4 ^ 0x66703C116C79L;
                                    l = l4 ^ 0x4C7447A77D94L;
                                    AttributeInstance attributeInstance3 = livingEntity2.getAttribute(Attributes.ATTACK_DAMAGE);
                                    attributeInstance2 = new AttributeInstance(Attributes.ATTACK_DAMAGE, attributeInstance -> {});
                                    callSite = ZkmStringPool.a("r", (long)-6628512564520641291L, (long)l3);
                                    attributeInstance2.setBaseValue(attributeInstance3.getBaseValue());
                                    block11: for (AttributeModifier attributeModifier2 : attributeInstance3.getModifiers()) {
                                        Object object2;
                                        
                                        attributeInstance2.addTransientModifier(attributeModifier2);
                                        do {
                                            object = callSite;
                                            if (l3 <= 0L) break block14;
                                            if (object == null) break block15;
                                            if (callSite != null) continue block11;
                                        } while (l3 <= 0L);
                                    
                                        
                                        object2 = ZkmStringPool.a("r", (long)-6465633355063067187L, (long)l3);
                                        if (l3 > 0L) {
                                            object2 = object2 != false ? (Object)false : (Object)true;
                                        }
                                    
                                        ZkmStringPool.a("r", (boolean)object2, (long)-6441615308777741285L, (long)l3);
                                        break;
                                    }
                                    attributeInstance2.removeModifier(Item.BASE_ATTACK_DAMAGE_ID);
                                }
                                object = itemStack.get(DataComponents.ATTRIBUTE_MODIFIERS);
                            }
                            ItemAttributeModifiers itemAttributeModifiers2 = (ItemAttributeModifiers)object;
                            
                            itemAttributeModifiers = itemAttributeModifiers2;
                            if (callSite == null) break block16;
                            if (itemAttributeModifiers == null) break block17;
                        
                            itemAttributeModifiers = itemAttributeModifiers2;
                        }
                        AttributeInstance attributeInstance4 = attributeInstance2;
                        itemAttributeModifiers.forEach(EquipmentSlot.MAINHAND, (holder, attributeModifier) -> {
                            long l = d ^ 0x142F822B3E99L;
                            
                            if (holder == Attributes.ATTACK_DAMAGE) {
                                attributeInstance4.addOrUpdateTransientModifier(attributeModifier);
                            }
                        
                        });
                    }
                    f = (float)attributeInstance2.getValue();
                    
                    livingEntity3 = livingEntity2;
                    if (callSite == null) break block18;
                
                    {
                        if (!(livingEntity3 instanceof Player)) break block19;
                    }
                    livingEntity3 = livingEntity2;
                }
                Player player = (Player)livingEntity3;
                damageSource = ClientComponent91.l.level.damageSources().playerAttack(player);
                break block20;
            }
            damageSource = ClientComponent91.l.level.damageSources().mobAttack(livingEntity2);
        }
        DamageSource damageSource2 = damageSource;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = l2;
        objectArray2[4] = Float.valueOf(f);
        objectArray2[3] = damageSource2;
        objectArray2[2] = itemStack;
        objectArray2[1] = livingEntity;
        objectArray2[0] = livingEntity2;
        float f2 = ClientComponent91.k(objectArray2);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = damageSource2;
        objectArray3[2] = livingEntity;
        objectArray3[1] = l;
        objectArray3[0] = Float.valueOf(f2);
        return ClientComponent91.l(objectArray3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static float j(Object[] objectArray) {
        AttributeInstance attributeInstance2;
        ItemStack itemStack;
        long l;
        block16: {
            AttributeInstance attributeInstance3;
            block15: {
                LocalPlayer localPlayer;
                l = (Long)objectArray[0];
                itemStack = (ItemStack)objectArray[1];
                l = d ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2577265589478366004L, (long)l);
                
                localPlayer = ClientComponent91.l.player;
            
                if (localPlayer != null) break block15;
                return 0.0f;
            }
            attributeInstance2 = ClientComponent91.l.player.getAttribute(Attributes.ATTACK_DAMAGE);
            
            attributeInstance3 = attributeInstance2;
        
            if (attributeInstance3 != null) break block16;
            return 0.0f;
        }
        AttributeInstance attributeInstance4 = new AttributeInstance(Attributes.ATTACK_DAMAGE, attributeInstance -> {});
        attributeInstance4.setBaseValue(attributeInstance2.getBaseValue());
        for (AttributeModifier attributeModifier2 : attributeInstance2.getModifiers()) {
            
            attributeInstance4.addTransientModifier(attributeModifier2);
        
        }
        attributeInstance4.removeModifier(Item.BASE_ATTACK_DAMAGE_ID);
        ItemAttributeModifiers itemAttributeModifiers = (ItemAttributeModifiers)itemStack.get(DataComponents.ATTRIBUTE_MODIFIERS);
        
        if (itemAttributeModifiers == null) return (float)attributeInstance4.getValue();
    
        AttributeInstance attributeInstance5 = attributeInstance4;
        itemAttributeModifiers.forEach(EquipmentSlot.MAINHAND, (holder, attributeModifier) -> {
            long l = d ^ 0xA3725CA4E4L;
            
            if (holder == Attributes.ATTACK_DAMAGE) {
                attributeInstance5.addOrUpdateTransientModifier(attributeModifier);
            }
        
        });
        return (float)attributeInstance4.getValue();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static float k(Object[] var0) {
        block81: {
            block82: {
                block87: {
                    block86: {
                        block85: {
                            block84: {
                                block83: {
                                    block79: {
                                        block80: {
                                            block77: {
                                                block78: {
                                                    block75: {
                                                        block76: {
                                                            block73: {
                                                                block74: {
                                                                    block71: {
                                                                        block72: {
                                                                            var5_1 = (LivingEntity)var0[0];
                                                                            var7_2 = (LivingEntity)var0[1];
                                                                            var1_3 = (ItemStack)var0[2];
                                                                            var2_4 = (DamageSource)var0[3];
                                                                            var6_5 = ((Float)var0[4]).floatValue();
                                                                            var3_6 = (Long)var0[5];
                                                                            v0 = var3_6 = ClientComponent91.d ^ var3_6;
                                                                            var8_7 = v0 ^ 84692011291770L;
                                                                            var10_8 = v0 ^ 6767301145440L;
                                                                            var12_9 = v0 ^ 108602812397730L;
                                                                            var15_10 = new Object2IntOpenHashMap();
                                                                            v1 = new Object[3];
                                                                            v1[2] = var15_10;
                                                                            v1[1] = var10_8;
                                                                            v1[0] = var1_3;
                                                                            ItemHelper7.a(v1);
                                                                            var16_11 = 0.0f;
                                                                            var14_12 = ZkmStringPool.a("r", (long)-7897664264526321006L, (long)var3_6);
                                                                            v2 = new Object[3];
                                                                            v2[2] = Enchantments.SHARPNESS;
                                                                            v2[1] = var15_10;
                                                                            v2[0] = var12_9;
                                                                            var17_13 = ItemHelper7.b(v2);
                                                                            
                                                                            v3 = var17_13;
                                                                            if (var14_12 == null) break block71;
                                                                            if (v3 <= 0) break block72;
                                                                        
                                                                            var16_11 += 1.0f + 0.5f * (float)(var17_13 - 1);
                                                                        }
                                                                        v5 = new Object[3];
                                                                        v5[2] = Enchantments.BANE_OF_ARTHROPODS;
                                                                        v5[1] = var15_10;
                                                                        v5[0] = var12_9;
                                                                        v3 = ItemHelper7.b(v5);
                                                                    }
                                                                    var18_14 = v3;
                                                                    
                                                                    v6 = var18_14;
                                                                    if (var14_12 == null) break block73;
                                                                
                                                                    {
                                                                        if (v6 <= 0) break block74;
                                                                        v10 = var7_2.getType().builtInRegistryHolder().is(EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS);
                                                                    }
                                                                    if (v10) {
                                                                        var16_11 += 2.5f * (float)var18_14;
                                                                    }
                                                                }
                                                                v11 = new Object[3];
                                                                v11[2] = Enchantments.IMPALING;
                                                                v11[1] = var15_10;
                                                                v11[0] = var12_9;
                                                                v6 = ItemHelper7.b(v11);
                                                            }
                                                            var19_15 = v6;
                                                            
                                                            v12 = var19_15;
                                                            if (var14_12 == null) break block75;
                                                        
                                                            {
                                                                if (v12 <= 0) break block76;
                                                                v16 = var7_2.getType().builtInRegistryHolder().is(EntityTypeTags.SENSITIVE_TO_IMPALING);
                                                            }
                                                            if (v16) {
                                                                var16_11 += 2.5f * (float)var19_15;
                                                            }
                                                        }
                                                        v17 = new Object[3];
                                                        v17[2] = Enchantments.SMITE;
                                                        v17[1] = var15_10;
                                                        v17[0] = var12_9;
                                                        v12 = ItemHelper7.b(v17);
                                                    }
                                                    var20_16 = v12;
                                                    
                                                    v18 = var20_16;
                                                    if (var14_12 == null) break block77;
                                                
                                                    {
                                                        if (v18 <= 0) break block78;
                                                        v22 = var7_2.getType().builtInRegistryHolder().is(EntityTypeTags.SENSITIVE_TO_SMITE);
                                                    }
                                                    if (v22) {
                                                        var16_11 += 2.5f * (float)var20_16;
                                                    }
                                                }
                                                
                                                v18 = var5_1 instanceof Player;
                                            
                                            }
                                            if (v18 == 0) break block82;
                                            var21_17 = (Player)var5_1;
                                            var22_18 = var21_17.getAttackStrengthScale(0.5f);
                                            var6_5 *= 0.2f + var22_18 * var22_18 * 0.8f;
                                            var16_11 *= var22_18;
                                            var24_19 = var1_3.getItem();
                                            
                                            v24 = var24_19 instanceof MaceItem;
                                            if (var14_12 == null) break block79;
                                            if (v24 == 0) break block80;
                                        
                                            var23_21 = (MaceItem)var24_19;
                                            var24_20 = var23_21.getAttackDamageBonus((Entity)var7_2, var6_5, var2_4);
                                            
                                            cfr_temp_0 = var24_20 - 0.0f;
                                            v24 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                            if (var3_6 < 0L) break block79;
                                            if (v24 <= 0) break block80;
                                        
                                            v27 = new Object[3];
                                            v27[2] = var8_7;
                                            v27[1] = Enchantments.DENSITY;
                                            v27[0] = var1_3;
                                            var25_22 = ItemHelper7.a(v27);
                                            if (var25_22 > 0) {
                                                var24_20 = (float)((double)var24_20 + 0.5 * var5_1.fallDistance);
                                            }
                                            var6_5 += var24_20;
                                        }
                                        
                                        v28 = var22_18;
                                        if (var3_6 < 0L) break block81;
                                        cfr_temp_1 = v28 - 0.9f;
                                        v24 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                                    
                                    }
                                    
                                    if (var3_6 > 0L) {
                                        if (v24 <= 0) break block82;
                                    }
                                    ** GOTO lbl175
                                
                                    {
                                        cfr_temp_2 = var5_1.fallDistance - 0.0;
                                        v24 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
lbl175:
                                        // 2 sources

                                        v33 = var14_12;
                                        if (var3_6 < 0L) ** GOTO lbl183
                                        if (v33 == null) break block83;
                                        if (v24 <= 0) break block82;
                                    }
                                    v24 = (int)var5_1.onGround();
                                }
                                
                                v33 = var14_12;
lbl183:
                                // 2 sources

                                if (var3_6 >= 0L) {
                                    if (v33 == null) break block84;
                                }
                                ** GOTO lbl197
                            
                                {
                                    if (v24 != 0) break block82;
                                }
                                v24 = (int)var5_1.onClimbable();
                            }
                            
                            v33 = var14_12;
lbl197:
                            // 2 sources

                            if (var3_6 >= 0L) {
                                if (v33 == null) break block85;
                            }
                            ** GOTO lbl211
                        
                            {
                                if (v24 != 0) break block82;
                            }
                            v24 = (int)var5_1.isInWater();
                        }
                        
                        v33 = var14_12;
lbl211:
                        // 2 sources

                        if (var3_6 > 0L) {
                            if (v33 == null) break block86;
                        }
                        ** GOTO lbl225
                    
                        {
                            if (v24 != 0) break block82;
                        }
                        v24 = (int)var5_1.hasEffect(MobEffects.BLINDNESS);
                    }
                    
                    v33 = var14_12;
lbl225:
                    // 2 sources

                    if (v33 == null) break block87;
                
                    {
                        if (v24 != 0) break block82;
                    }
                    v24 = (int)var5_1.isPassenger();
                }
                if (v24 == 0) {
                    var6_5 *= 1.5f;
                }
            }
            v28 = var6_5 + var16_11;
        }
        return v28;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float l(Object[] objectArray) {
        long l;
        float f;
        block11: {
            long l2;
            long l3;
            DamageSource damageSource;
            LivingEntity livingEntity;
            block12: {
                f = ((Float)objectArray[0]).floatValue();
                l = (Long)objectArray[1];
                livingEntity = (LivingEntity)objectArray[2];
                damageSource = (DamageSource)objectArray[3];
                long l4 = l = d ^ l;
                l3 = l4 ^ 0x2E9E0331200FL;
                l2 = l4 ^ 0x78C99F3E8FA2L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8968647947895260289L, (long)l);
                
                if (callSite == null) break block11;
            
                {
                    if (!damageSource.scalesWithDifficulty()) break block12;
                }
                switch (ClientComponent91.l.level.getDifficulty()) {
                    case EASY: {
                        f = Math.min(f / 2.0f + 1.0f, f);
                        break;
                    }
                    case HARD: {
                        f *= 1.5f;
                        break;
                    }
                }
            }
            f = CombatRules.getDamageAfterAbsorb((LivingEntity)livingEntity, (float)f, (DamageSource)damageSource, (float)ClientComponent91.m(new Object[]{livingEntity}), (float)((float)livingEntity.getAttributeValue(Attributes.ARMOR_TOUGHNESS)));
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = Float.valueOf(f);
            objectArray2[1] = l3;
            objectArray2[0] = livingEntity;
            f = ClientComponent91.o(objectArray2);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = damageSource;
            objectArray3[2] = l2;
            objectArray3[1] = Float.valueOf(f);
            objectArray3[0] = livingEntity;
            f = ClientComponent91.n(objectArray3);
        }
        
        float f2 = Math.max(f, 0.0f);
        if (ZkmStringPool.a("r", (long)-9092969421010478521L, (long)l) == false) return f2;
        ZkmStringPool.a("r", (Object)new Module[2], (long)-9054755775350186468L, (long)l);
        return f2;
    
    }

    private static float m(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        return (float)Math.floor(livingEntity.getAttributeValue(Attributes.ARMOR));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static float n(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        DamageSource damageSource;
        long l4;
        float f;
        LivingEntity livingEntity;
        block45: {
            boolean bl;
            livingEntity = (LivingEntity)objectArray[0];
            f = ((Float)objectArray[1]).floatValue();
            l4 = (Long)objectArray[2];
            damageSource = (DamageSource)objectArray[3];
            long l5 = l4 = d ^ l4;
            l3 = l5 ^ 0x4472206A880EL;
            l2 = l5 ^ 0x245AB5197731L;
            l = l5 ^ 0x40BB07803CF3L;
            CallSite callSite = ZkmStringPool.a("r", (long)6211869392617172675L, (long)l4);
            
            bl = damageSource.is(DamageTypeTags.BYPASSES_INVULNERABILITY);
        
            {
                if (!bl) break block45;
                return f;
            }
        }
        int n = 0;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = livingEntity;
        ItemStack[] itemStackArray = ClientHelper10.a(objectArray2);
        int n2 = itemStackArray.length;
        int n3 = 0;
        while (n3 < n2) {
            block50: {
                Object2IntOpenHashMap object2IntOpenHashMap;
                block49: {
                    boolean bl;
                    int n4;
                    block48: {
                        boolean bl2;
                        int n5;
                        block47: {
                            boolean bl3;
                            int n6;
                            block46: {
                                ItemStack itemStack = itemStackArray[n3];
                                object2IntOpenHashMap = new Object2IntOpenHashMap();
                                Object[] objectArray3 = new Object[3];
                                objectArray3[2] = object2IntOpenHashMap;
                                objectArray3[1] = l2;
                                objectArray3[0] = itemStack;
                                ItemHelper7.a(objectArray3);
                                Object[] objectArray4 = new Object[3];
                                objectArray4[2] = Enchantments.PROTECTION;
                                objectArray4[1] = object2IntOpenHashMap;
                                objectArray4[0] = l;
                                int n7 = ItemHelper7.b(objectArray4);
                                
                                if (n7 <= 0) break block46;
                            
                                n += n7;
                            }
                            Object[] objectArray5 = new Object[3];
                            objectArray5[2] = Enchantments.FIRE_PROTECTION;
                            objectArray5[1] = object2IntOpenHashMap;
                            objectArray5[0] = l;
                            int n8 = ItemHelper7.b(objectArray5);
                            
                            n6 = n8;
                        
                            {
                                if (n6 <= 0) break block47;
                                bl3 = damageSource.is(DamageTypeTags.IS_FIRE);
                            }
                            if (bl3) {
                                n += 2 * n8;
                            }
                        }
                        Object[] objectArray6 = new Object[3];
                        objectArray6[2] = Enchantments.BLAST_PROTECTION;
                        objectArray6[1] = object2IntOpenHashMap;
                        objectArray6[0] = l;
                        int n9 = ItemHelper7.b(objectArray6);
                        
                        n5 = n9;
                    
                        {
                            if (n5 <= 0) break block48;
                            bl2 = damageSource.is(DamageTypeTags.IS_EXPLOSION);
                        }
                        if (bl2) {
                            n += 2 * n9;
                        }
                    }
                    Object[] objectArray7 = new Object[3];
                    objectArray7[2] = Enchantments.PROJECTILE_PROTECTION;
                    objectArray7[1] = object2IntOpenHashMap;
                    objectArray7[0] = l;
                    int n10 = ItemHelper7.b(objectArray7);
                    
                    n4 = n10;
                
                    {
                        if (n4 <= 0) break block49;
                        bl = damageSource.is(DamageTypeTags.IS_PROJECTILE);
                    }
                    if (bl) {
                        n += 2 * n10;
                    }
                }
                Object[] objectArray8 = new Object[3];
                objectArray8[2] = Enchantments.FEATHER_FALLING;
                objectArray8[1] = object2IntOpenHashMap;
                objectArray8[0] = l;
                int n11 = ItemHelper7.b(objectArray8);
                
                
                if (n11 <= 0) break block50;
            
            
                {
                    boolean bl = damageSource.is(DamageTypeTags.IS_FALL);
                    if (!bl) break block50;
                }
                n = n + 3 * n11;
            }
            ++n3;
        }
        return CombatRules.getDamageAfterMagicAbsorb((float)f, (float)n);
    }

    private static float o(Object[] objectArray) {
        float f;
        block3: {
            MobEffectInstance mobEffectInstance;
            block2: {
                LivingEntity livingEntity = (LivingEntity)objectArray[0];
                long l = (Long)objectArray[1];
                f = ((Float)objectArray[2]).floatValue();
                l = d ^ l;
                MobEffectInstance mobEffectInstance2 = livingEntity.getEffect(MobEffects.RESISTANCE);
                CallSite callSite = ZkmStringPool.a("r", (long)-461152651197890194L, (long)l);
                
                mobEffectInstance = mobEffectInstance2;
                if (callSite == null) break block2;
                if (mobEffectInstance == null) break block3;
            
                mobEffectInstance = mobEffectInstance2;
            }
            int n = mobEffectInstance.getAmplifier() + 1;
            f *= 1.0f - (float)n * 0.2f;
        }
        return Math.max(f, 0.0f);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static float p(Object[] objectArray) {
        block17: {
            double d;
            double d2;
            Vec3 vec3 = (Vec3)objectArray[0];
            long l = (Long)objectArray[1];
            AABB aABB = (AABB)objectArray[2];
            ClientAccessor27 clientAccessor27 = (ClientAccessor27)objectArray[3];
            l = ClientComponent91.d ^ l;
            double d3 = aABB.maxX - aABB.minX;
            double d4 = aABB.maxY - aABB.minY;
            double d5 = aABB.maxZ - aABB.minZ;
            double d6 = 1.0 / (d3 * 2.0 + 1.0);
            double d7 = 1.0 / (d4 * 2.0 + 1.0);
            double d8 = 1.0 / (d5 * 2.0 + 1.0);
            CallSite callSite = ZkmStringPool.a("r", (long)-7622117227501015345L, (long)l);
            
            double d9 = d6 - 0.0;
            d2 = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
        
            {
                if (d2 <= 0) break block17;
            }
            
            
            double d10 = d7 - 0.0;
            if ((d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1)) <= 0) break block17;
        
            double d11 = d8 - 0.0;
            d = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
        
            
            if (d <= 0) break block17;
        
            int n = 0;
            int n2 = 0;
            double d12 = (1.0 - Math.floor(1.0 / d6) * d6) * 0.5;
            double d13 = (1.0 - Math.floor(1.0 / d8) * d8) * 0.5;
            d6 *= d3;
            d7 *= d4;
            d8 *= d5;
            double d14 = aABB.minX + d12;
            double d15 = aABB.minY;
            double d16 = aABB.minZ + d13;
            double d17 = aABB.maxX + d12;
            double d18 = aABB.maxY;
            double d19 = aABB.maxZ + d13;
            double d20 = d14;
            while (true) {
                if (!(d20 <= d17)) {
                    return (float)n / (float)n2;
                }
                for (double d21 = d15; d21 <= d18; d21 += d7) {
                    for (double d22 = d16; d22 <= d19; ++n2, d22 += d8) {
                        Vec3 vec32 = new Vec3(d20, d21, d22);
                        
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = clientAccessor27;
                        objectArray2[0] = new DataRecord(vec32, vec3);
                        if (ClientComponent91.a(objectArray2) != null) continue;
                    
                        ++n;
                    }
                }
                d20 += d6;
            }
        }
        return 0.0f;
    }

    private static BlockHitResult a(Object[] objectArray) {
        DataRecord dataRecord2 = (DataRecord)objectArray[0];
        ClientAccessor27 clientAccessor27 = (ClientAccessor27)objectArray[1];
        return (BlockHitResult)BlockGetter.traverseBlocks((Vec3)dataRecord2.bD, (Vec3)dataRecord2.bE, (Object)dataRecord2, (BiFunction)clientAccessor27, dataRecord -> null);
    }

    static {
        d = 123905293769246L;
        long l = d ^ 0x2B92C140F0E6L;
        a = (dataRecord, blockPos) -> {
            Object object;
            BlockState blockState;
            long l;
            block14: {
                CallSite callSite;
                long l2;
                block12: {
                    block13: {
                        l = d ^ 0x114B395B3F13L;
                        l2 = l ^ 0x5B9257885F91L;
                        blockState = ClientComponent91.l.level.getBlockState(blockPos);
                        callSite = ZkmStringPool.a("r", (long)7154410804998724542L, (long)l);
                        
                        float f = blockState.getBlock().getExplosionResistance() - 600.0f;
                        object = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                        if (callSite == null) break block12;
                    
                        {
                            if (object >= 0) break block13;
                            return null;
                        }
                    }
                    object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)7174943247590115855L, (long)l);
                }
                
                if (callSite == null) break block14;
            
                {
                    if (object == false) return blockState.getCollisionShape((BlockGetter)ClientComponent91.l.level, blockPos).clip(dataRecord.bD(), dataRecord.bE(), blockPos);
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = blockPos;
                objectArray[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x.C, (Object)objectArray, (long)7003206653044237774L, (long)l);
            }
            
            if (object == false) return blockState.getCollisionShape((BlockGetter)ClientComponent91.l.level, blockPos).clip(dataRecord.bD(), dataRecord.bE(), blockPos);
            return null;
        
        };
        b = (dataRecord, blockPos) -> {
            Object object;
            BlockState blockState;
            long l;
            block14: {
                CallSite callSite;
                long l2;
                block12: {
                    block13: {
                        l = d ^ 0x3CABBFB6246BL;
                        l2 = l ^ 0x7672D16544E9L;
                        blockState = ClientComponent91.l.level.getBlockState(blockPos);
                        callSite = ZkmStringPool.a("r", (long)8660913944024006854L, (long)l);
                        
                        float f = blockState.getBlock().getExplosionResistance() - 600.0f;
                        object = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                        if (callSite == null) break block12;
                    
                        {
                            if (object >= 0) break block13;
                            return null;
                        }
                    }
                    object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)8712962512902902135L, (long)l);
                }
                
                if (callSite == null) break block14;
            
                {
                    if (object == false) return blockState.getCollisionShape((BlockGetter)ClientComponent91.l.level, blockPos).clip(dataRecord.bD(), dataRecord.bE(), blockPos);
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = blockPos;
                objectArray[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x.C, (Object)objectArray, (long)8811379223898341046L, (long)l);
            }
            
            if (object == false) return blockState.getCollisionShape((BlockGetter)ClientComponent91.l.level, blockPos).clip(dataRecord.bD(), dataRecord.bE(), blockPos);
            return null;
        
        };
        ZkmStringPool.a("r", (Object)new Module[5], (long)-5952819945958084312L, (long)l);
    }
}

