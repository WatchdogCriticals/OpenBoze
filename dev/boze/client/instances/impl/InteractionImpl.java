/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3fc
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IInteraction;
import dev.boze.api.utility.interaction.InteractionMode;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NotCrystalsAllMode;
import dev.boze.client.gui.components.ClientComponent129;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent142;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3fc;

public class InteractionImpl
implements IInteraction,
MinecraftAccessor {
    private static final long a = 71943775792567L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean place(InteractionMode var1_1, BlockHitResult var2_2, InteractionHand var3_3) {
        block12: {
            block11: {
                v0 = var4_4 = InteractionImpl.a ^ 92410412593946L;
                var6_5 = v0 ^ 35034002138878L;
                var8_6 = v0 ^ 76185783074683L;
                var10_7 = v0 ^ 23190852810142L;
                var12_8 = v0 ^ 43743675563017L;
                var15_9 = var2_2.getBlockPos();
                var14_10 = ZkmStringPool.a("r", (long)-2737554449540595820L, (long)var4_4);
                var16_11 = InteractionImpl.l.level.getBlockState(var15_9).isAir();
                if (!var16_11) {
                    var15_9 = var15_9.relative(var2_2.getDirection());
                }
                v1 = new Object[2];
                v1[1] = var10_7;
                v1[0] = var2_2.getBlockPos();
                var17_12 = ClientComponent142.a(v1);
                
                if (var14_10 == null) break block11;
            
                {
                    if (!var16_11) ** GOTO lbl39
                    v5 = var2_2;
                    v6 = var3_3 == InteractionHand.OFF_HAND;
                }
                
                v7 = new Object[3];
                v7[2] = var6_5;
                v7[1] = v6;
                v7[0] = v5;
                ZkmStringPool.a("r", (Object)v7, (long)-2658921528252575328L, (long)var4_4);
                break block12;
lbl39:
                // 1 sources

                v8 = new Object[3];
                v8[2] = var2_2;
                v8[1] = var3_3;
                v8[0] = var8_6;
                ClientComponent140.a(v8);
            
            }
            InteractionImpl.l.player.swing(var3_3);
        }
        ClientComponent131.a.put(var15_9, System.currentTimeMillis());
        v10 = new Object[2];
        v10[1] = var12_8;
        v10[0] = var17_12;
        ClientComponent142.a(v10);
        return true;
    }

    @Override
    public boolean isEmpty(BlockPos blockPos) {
        long l = a ^ 0x5138A02FFFC9L;
        long l2 = l ^ 0x4A4E1650CE04L;
        Object[] objectArray = new Object[4];
        objectArray[3] = NotCrystalsAllMode.All;
        objectArray[2] = blockPos;
        objectArray[1] = null;
        objectArray[0] = l2;
        return ClientComponent131.a(objectArray);
    }

    @Override
    public boolean canBreak(BlockPos blockPos) {
        long l = a ^ 0x21B7A8B0C97AL;
        long l2 = l ^ 0x1F7EF811118FL;
        Object[] objectArray = new Object[2];
        objectArray[1] = blockPos;
        objectArray[0] = l2;
        return ClientComponent129.b(objectArray);
    }

    @Override
    public BlockHitResult breakCast(BlockPos blockPos, double d, boolean bl) {
        long l = a ^ 0xE8F88396225L;
        long l2 = l ^ 0xF6E62064060L;
        Object[] objectArray = new Object[5];
        objectArray[4] = ClipContext.Block.OUTLINE;
        objectArray[3] = d;
        objectArray[2] = bl;
        objectArray[1] = blockPos;
        objectArray[0] = l2;
        Direction direction = ClientComponent129.b(objectArray);
        
        if (direction == null) {
            return null;
        }
    
        Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5).add(new Vec3((Vector3fc)direction.step()).scale(0.5));
        return new BlockHitResult(vec3, direction, blockPos, false);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean breakBlock(BlockPos blockPos, double d, boolean bl) {
        BlockPos blockPos2;
        long l;
        long l2;
        long l3;
        block10: {
            block11: {
                long l4 = l3 = a ^ 0x75BE082B46A1L;
                l2 = l4 ^ 0xF7BC3C6A97EL;
                long l5 = l4 ^ 0x4B77588A9E54L;
                l = l4 ^ 0x745FE21464E4L;
                CallSite callSite = ZkmStringPool.a("r", (long)8050572523943496239L, (long)l3);
                
                blockPos2 = blockPos;
                if (callSite == null) break block10;
            
                Object[] objectArray = new Object[2];
                objectArray[1] = blockPos2;
                objectArray[0] = l5;
                if (ClientComponent129.b(objectArray)) break block11;
                return false;
            }
            blockPos2 = blockPos;
        }
        ClipContext.Block block = ClipContext.Block.OUTLINE;
        double d2 = d;
        boolean bl2 = bl;
        BlockPos blockPos3 = blockPos2;
        Object[] objectArray = new Object[5];
        objectArray[4] = block;
        objectArray[3] = d2;
        objectArray[2] = bl2;
        objectArray[1] = blockPos3;
        objectArray[0] = l;
        Direction direction = ClientComponent129.b(objectArray);
        
        if (direction == null) {
            return false;
        }
    
        
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l2;
        objectArray2[2] = false;
        objectArray2[1] = direction;
        objectArray2[0] = blockPos;
        if (ClientComponent129.c(objectArray2) == null) return false;
        return true;
    
    }
}

