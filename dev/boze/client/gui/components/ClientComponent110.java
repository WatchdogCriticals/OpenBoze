/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$StatusOnly
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ClientComponent110
implements MinecraftAccessor {
    private static final long a = 35053687301007L;

    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockHitResult blockHitResult = (BlockHitResult)objectArray[1];
        long l2 = (l = a ^ l) ^ 0x42E39787D00AL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = false;
        objectArray2[1] = l2;
        objectArray2[0] = blockHitResult;
        ClientComponent110.b(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void b(Object[] objectArray) {
        Vec3 vec3;
        double d;
        boolean bl;
        VoxelShape voxelShape;
        Direction direction;
        reference var5_5;
        BlockPos blockPos;
        boolean bl2;
        long l;
        BlockHitResult blockHitResult;
        block19: {
            block18: {
                BlockState blockState;
                blockHitResult = (BlockHitResult)objectArray[0];
                l = (Long)objectArray[1];
                bl2 = (Boolean)objectArray[2];
                l = a ^ l;
                blockPos = blockHitResult.getBlockPos();
                var5_5 = ZkmStringPool.a("r", (long)7415652960527811456L, (long)l);
                direction = blockHitResult.getDirection();
                
                blockState = ClientComponent110.l.level.getBlockState(blockPos);
            
                if (blockState.useWithoutItem((Level)ClientComponent110.l.level, (Player)ClientComponent110.l.player, blockHitResult) == InteractionResult.PASS) break block18;
                return;
            }
            BlockState blockState = ClientComponent110.l.level.getBlockState(blockPos);
            voxelShape = blockState.getCollisionShape((BlockGetter)ClientComponent110.l.level, blockPos);
            
            if (!voxelShape.isEmpty()) break block19;
        
            voxelShape = blockState.getShape((BlockGetter)ClientComponent110.l.level, blockPos);
        }
        
        bl = voxelShape.isEmpty();
    
        
        d = bl ? 1.0 : voxelShape.max(Direction.Axis.Y);
    
        double d2 = d;
        
        vec3 = bl2 ? blockHitResult.getLocation() : new Vec3((double)blockPos.getX() + 0.5 + (double)direction.getStepX(), (double)blockPos.getY() + d2, (double)blockPos.getZ() + 0.5 + (double)direction.getStepZ());
    
        Vec3 vec32 = vec3;
        int n = (int)Math.ceil(ClientComponent110.l.player.position().distanceTo(vec32) / 10.0) - 1;
        for (int i = 0; i < n; ++i) {
            
            ClientComponent110.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.StatusOnly(true, ClientComponent110.l.player.horizontalCollision));
            continue;
        
        }
        ClientComponent110.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(vec32.x, vec32.y, vec32.z, true, ClientComponent110.l.player.horizontalCollision));
        ClientComponent110.l.player.setPos(vec32);
        
        if (ZkmStringPool.a("r", (long)7268419012774303338L, (long)l) != false) return;
        ZkmStringPool.a("r", (int)(++var5_5), (long)7268467418484185318L, (long)l);
        return;
    
    }

    public static void c(Object[] objectArray) {
        block4: {
            Vec3 vec3 = (Vec3)objectArray[0];
            long l = (Long)objectArray[1];
            l = a ^ l;
            int n = (int)Math.ceil(ClientComponent110.l.player.position().distanceTo(vec3) / 10.0) - 1;
            CallSite callSite = ZkmStringPool.a("r", (long)7940887479032050152L, (long)l);
            for (int i = 0; i < n; ++i) {
                
                ClientComponent110.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.StatusOnly(true, ClientComponent110.l.player.horizontalCollision));
                if (callSite != false) {
                    continue;
                }
                break block4;
            
            }
            ClientComponent110.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(vec3.x, vec3.y, vec3.z, true, ClientComponent110.l.player.horizontalCollision));
            ClientComponent110.l.player.setPos(vec3);
        }
    }

    static {
        long l = a ^ 0x58B56A2A53ACL;
        if (ZkmStringPool.a("r", (long)3974567598099714625L, (long)l) != false) {
            ZkmStringPool.a("r", (int)81, (long)3828052693626603815L, (long)l);
        }
    }
}

