/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.util.Mth
 *  net.minecraft.world.effect.MobEffectUtil
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.Enchantments
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.state.BlockState
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.ItemHelper7;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent105
implements MinecraftAccessor {
    private static final long a = 116242930477241L;
    private static final Map d = new HashMap(13);

    public static float a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        ItemStack itemStack = (ItemStack)objectArray[2];
        long l2 = (l = a ^ l) ^ 0x4DC85336AFECL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = itemStack;
        objectArray2[1] = l2;
        objectArray2[0] = blockPos;
        return ClientComponent105.b(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static float b(Object[] objectArray) {
        float f;
        float f2;
        BlockState blockState;
        long l;
        boolean bl;
        ItemStack itemStack;
        block9: {
            block10: {
                CallSite callSite;
                long l2;
                block7: {
                    int n;
                    int n2;
                    int n3;
                    block8: {
                        BlockPos blockPos = (BlockPos)objectArray[0];
                        l2 = (Long)objectArray[1];
                        itemStack = (ItemStack)objectArray[2];
                        bl = (Boolean)objectArray[3];
                        long l3 = l2 = a ^ l2;
                        l = l3 ^ 0x4CA65F6E7C47L;
                        long l4 = l3 ^ 0x1E3895104449L;
                        n3 = (int)(l4 >>> 32);
                        n2 = (int)(l4 << 32 >>> 56);
                        n = (int)(l4 << 40 >>> 40);
                        blockState = ClientComponent105.l.level.getBlockState(blockPos);
                        callSite = ZkmStringPool.a("r", (long)224695485846181900L, (long)l2);
                        f2 = blockState.getDestroySpeed((BlockGetter)ClientComponent105.l.level, blockPos);
                        
                        float f3 = f2 - -1.0f;
                        f = f3 == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1);
                        if (callSite == null) break block7;
                    
                        if (f != false) break block8;
                        return 0.0f;
                    }
                    Object[] objectArray2 = new Object[5];
                    objectArray2[4] = n;
                    objectArray2[3] = itemStack;
                    objectArray2[2] = (int)((byte)n2);
                    objectArray2[1] = n3;
                    objectArray2[0] = blockState;
                    f = (float)ClientComponent105.a(objectArray2);
                }
                
                if (callSite == null) break block9;
                if (f == false) break block10;
            
                f = 30;
                break block9;
            }
            f = 100;
        }
        float f4 = f;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = bl;
        objectArray3[2] = itemStack;
        objectArray3[1] = l;
        objectArray3[0] = blockState;
        return ClientComponent105.c(objectArray3) / f2 / (float)f4;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        BlockState blockState = (BlockState)objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        ItemStack itemStack = (ItemStack)objectArray[3];
        int n3 = (Integer)objectArray[4];
        long l = ((long)n << 32 | (long)n2 << 56 >>> 32 | (long)n3 << 40 >>> 40) ^ a;
        CallSite callSite = ZkmStringPool.a("r", (long)8065437699420108028L, (long)l);
        
        bl = blockState.requiresCorrectToolForDrops();
        if (callSite == null) return bl;
    
        {
            if (!bl) return true;
            if (!itemStack.isCorrectToolForDrops(blockState)) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static float c(Object[] objectArray) {
        float f;
        block30: {
            float f2;
            block29: {
                CallSite callSite;
                boolean bl;
                long l;
                block27: {
                    block28: {
                        block25: {
                            block26: {
                                block23: {
                                    block24: {
                                        block21: {
                                            block22: {
                                                BlockState blockState = (BlockState)objectArray[0];
                                                l = (Long)objectArray[1];
                                                ItemStack itemStack = (ItemStack)objectArray[2];
                                                bl = (Boolean)objectArray[3];
                                                long l2 = (l = a ^ l) ^ 0x4E100FC5509EL;
                                                f = itemStack.getDestroySpeed(blockState);
                                                callSite = ZkmStringPool.a("r", (long)6332169121043877106L, (long)l);
                                                
                                                float f3 = f - 1.0f;
                                                f2 = f3 == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1);
                                                if (callSite == null) break block21;
                                                if (f2 <= 0) break block22;
                                            
                                                Object[] objectArray2 = new Object[3];
                                                objectArray2[2] = l2;
                                                objectArray2[1] = Enchantments.EFFICIENCY;
                                                objectArray2[0] = itemStack;
                                                float f4 = (float)Mth.square((int)ItemHelper7.a(objectArray2)) + 1.0f;
                                                f += f4;
                                            }
                                            f2 = (float)MobEffectUtil.hasDigSpeed((LivingEntity)ClientComponent105.l.player);
                                        }
                                        
                                        if (callSite == null) break block23;
                                        if (f2 == false) break block24;
                                    
                                        f *= 1.0f + (float)(MobEffectUtil.getDigSpeedAmplification((LivingEntity)ClientComponent105.l.player) + 1) * 0.2f;
                                    }
                                    f2 = (float)ClientComponent105.l.player.hasEffect(MobEffects.MINING_FATIGUE);
                                }
                                
                                if (callSite == null) break block25;
                            
                                {
                                    if (f2 == false) break block26;
                                }
                                f = f * (switch (ClientComponent105.l.player.getEffect(MobEffects.MINING_FATIGUE).getAmplifier()) {
                                    case 0 -> 0.3f;
                                    case 1 -> 0.09f;
                                    case 2 -> 0.0027f;
                                    default -> 8.1E-4f;
                                });
                            }
                            f2 = (float)ClientComponent105.l.player.isEyeInFluid(FluidTags.WATER);
                        }
                        
                        if (callSite == null) break block27;
                        if (f2 == false) break block28;
                    
                        f *= (float)ClientComponent105.l.player.getAttribute(Attributes.SUBMERGED_MINING_SPEED).getValue();
                    }
                    f2 = (float)ClientComponent105.l.player.onGround();
                }
                
                if (callSite == null) break block29;
                if (f2 != false) break block30;
            
                f2 = (float)bl;
            }
            if (f2 == false) {
                f /= 5.0f;
            }
        }
        return f;
    }
}

