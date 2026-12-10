/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.prediction.PredictiveAction
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 *  net.minecraft.network.protocol.game.ServerboundUseItemOnPacket
 *  net.minecraft.network.protocol.game.ServerboundUseItemPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.phys.BlockHitResult
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ClientWorldAccessor;
import dev.boze.client.utils.access.MinecraftAccessor;
import net.minecraft.client.multiplayer.prediction.PredictiveAction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent140
implements MinecraftAccessor {
    private static final long a = 138582648927126L;

    public static ServerboundUseItemPacket a(Object[] objectArray) {
        InteractionHand interactionHand = (InteractionHand)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l = a ^ l;
        long l3 = l2 ^ 0x4B4C3647192FL;
        long l4 = l2 ^ 0x7A20AD1F82FFL;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        if (ZkmStringPool.a("r", (Object)objectArray2, (long)-802087295121490992L, (long)l) == false) {
            return null;
        }
    
        InteractionHand interactionHand2 = interactionHand;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = n -> new ServerboundUseItemPacket(interactionHand2, n, ((ClientPlayerEntityAccessor)ClientComponent140.l.player).getLastYawClient(), ((ClientPlayerEntityAccessor)ClientComponent140.l.player).getLastPitchClient());
        return (ServerboundUseItemPacket)ClientComponent140.a(objectArray3);
    }

    public static ServerboundUseItemOnPacket a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        InteractionHand interactionHand = (InteractionHand)objectArray[1];
        BlockHitResult blockHitResult = (BlockHitResult)objectArray[2];
        long l2 = l = a ^ l;
        long l3 = l2 ^ 0x4D770436FAC5L;
        long l4 = l2 ^ 0x7C1B9F6E6115L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        if (ZkmStringPool.a("r", (Object)objectArray2, (long)1672084378066098234L, (long)l) == false) {
            return null;
        }
    
        BlockHitResult blockHitResult2 = blockHitResult;
        InteractionHand interactionHand2 = interactionHand;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = n -> new ServerboundUseItemOnPacket(interactionHand2, blockHitResult2, n);
        return (ServerboundUseItemOnPacket)ClientComponent140.a(objectArray3);
    }

    public static ServerboundPlayerActionPacket a(Object[] objectArray) {
        ServerboundPlayerActionPacket.Action action = (ServerboundPlayerActionPacket.Action)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l = (Long)objectArray[2];
        Direction direction = (Direction)objectArray[3];
        long l2 = (l = a ^ l) ^ 0x7CD5D5A07DB8L;
        Direction direction2 = direction;
        BlockPos blockPos2 = blockPos;
        ServerboundPlayerActionPacket.Action action2 = action;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = n -> new ServerboundPlayerActionPacket(action2, blockPos2, direction2, n);
        return (ServerboundPlayerActionPacket)ClientComponent140.a(objectArray2);
    }

    /*
     * Unable to fully structure code
     */
    public static Packet a(Object[] var0) {
        var3_1 = (PredictiveAction)var0[0];
        var1_2 = (Long)var0[1];
        var1_2 = ClientComponent140.a ^ var1_2;
        var5_3 = ((ClientWorldAccessor)ClientComponent140.l.level).callGetPendingUpdateManager().startPredicting();
        var4_4 = ZkmStringPool.a("r", (long)-4156014314881005764L, (long)var1_2);
        try {
            var6_5 = var5_3.currentSequence();
            var7_7 = var3_1.predict(var6_5);
            ClientComponent140.l.player.connection.send(var7_7);
            var5_3.close();
            return var7_7;
        }
        catch (Throwable var6_6) {
            block7: {
                try {
                    v0 = var5_3;
                    if (var4_4 == false) {
                        if (v0 == null) break block7;
                    }
                    ** GOTO lbl24
                }
                catch (Throwable v1) {
                    throw ZkmStringPool.a("r", (Object)v1, (long)-4070805506965123714L, (long)var1_2);
                }
                try {
                    v0 = var5_3;
lbl24:
                    // 2 sources

                    v0.close();
                }
                catch (Throwable var7_8) {
                    var6_6.addSuppressed(var7_8);
                }
            }
            var7_9 = var3_1.predict(0);
            ClientComponent140.l.player.connection.send(var7_9);
            return var7_9;
        }
    }

    static {
        long l = a ^ 0x30FAC86152B9L;
        if (ZkmStringPool.a("r", (long)-1945371035389359836L, (long)l) == false) {
            ZkmStringPool.a("r", (int)39, (long)-1976906255206283940L, (long)l);
        }
    }
}

