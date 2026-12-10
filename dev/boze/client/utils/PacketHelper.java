/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket$Action
 *  net.minecraft.network.protocol.game.ServerboundSwingPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.ContainerInput
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3fc
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3fc;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PacketHelper {
    private static final Minecraft a;
    private BlockPos b;
    private Direction c;
    private float d;
    private final float e;
    private InteractionHand f;
    private final boolean g;
    private final boolean h;
    private int i;
    private boolean j;
    private static final long k;
    private static final Map n;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public PacketHelper(BlockPos blockPos, Direction direction, float f, float f2, InteractionHand interactionHand, byte by, boolean bl, long l, boolean bl2, int n) {
        block5: {
            long l2 = ((long)by << 56 | l << 8 >>> 8) ^ k;
            this.b = blockPos;
            CallSite callSite = ZkmStringPool.a("r", (long)2345811210065885259L, (long)l2);
            
            this.c = direction;
            this.d = f;
            this.e = f2;
            this.f = interactionHand;
            this.g = bl;
            this.h = bl2;
            this.i = n;
            if (callSite == false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)2334177658559451856L, (long)l2) == false ? 1 : 0) != 0, (long)2415249345097835269L, (long)l2);
            }
        }
    }

    public BlockPos a(Object[] objectArray) {
        return this.b;
    }

    public Direction a(Object[] objectArray) {
        return this.c;
    }

    public float a(Object[] objectArray) {
        return this.d;
    }

    public float b(Object[] objectArray) {
        return this.e;
    }

    public Runnable a(Object[] objectArray) {
        return this::lambda$getAction$0;
    }

    public boolean a(Object[] objectArray) {
        return this.h;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$getAction$0() {
        block37: {
            block36: {
                block35: {
                    var1_1 = PacketHelper.k ^ 136677289579531L;
                    var3_2 = var1_1 ^ 127759098057625L;
                    var6_3 = -1;
                    var5_4 = ZkmStringPool.a("r", (long)-5431726067197029096L, (long)var1_1);
                    
                    v0 = this;
                
                    {
                        if (v0.f != InteractionHand.MAIN_HAND) break block35;
                    }
                    
                    v3 = this.i;
                
                    {
                        if (v3 == -1) break block35;
                        if (PacketHelper.a.player.getInventory().getSelectedSlot() == this.i) break block35;
                    }
                    v10 = this.j;
                    if (!v10) ** GOTO lbl43
                    PacketHelper.a.gameMode.handleContainerInput(0, 36 + this.i, PacketHelper.a.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, (Player)PacketHelper.a.player);
                    var6_3 = this.i;
                    
                    break block35;
lbl43:
                    // 1 sources

                    PacketHelper.a.player.getInventory().setSelectedSlot(this.i);
                    ((ClientPlayerInteractionManagerAccessor)PacketHelper.a.gameMode).callEnsureHasSentCarriedItem();
                
                }
                
                v12 = ((ClientPlayerEntityAccessor)PacketHelper.a.player).getLastSprinting();
            
                
                if (!v12) break block36;
                PacketHelper.a.getConnection().send((Packet)new ServerboundPlayerCommandPacket((Entity)PacketHelper.a.player, ServerboundPlayerCommandPacket.Action.STOP_SPRINTING));
                v14 = (ClientPlayerEntityAccessor)PacketHelper.a.player;
            
                v14.setLastSprinting(false);
            }
            var7_5 = new Vec3((double)this.a(new Object[0]).getX() + 0.5, (double)this.a(new Object[0]).getY() + 0.5, (double)this.a(new Object[0]).getZ() + 0.5).add(new Vec3((Vector3fc)this.a(new Object[0]).step()).scale(0.5));
            
            v16 = new Object[3];
            v16[2] = new BlockHitResult(var7_5, this.a(new Object[0]), this.a(new Object[0]), false);
            v16[1] = this.f;
            v16[0] = var3_2;
            ClientComponent140.a(v16);
            v17 = this.g;
        
            {
                if (!v17) break block37;
            }
            PacketHelper.a.getConnection().send((Packet)new ServerboundSwingPacket(this.f));
        }
        
        if (var6_3 == -1) return;
        PacketHelper.a.gameMode.handleContainerInput(0, 36 + this.i, PacketHelper.a.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, (Player)PacketHelper.a.player);
        return;
    
    }

    static {
        k = 97116702238276L;
        n = new HashMap(13);
        a = Minecraft.getInstance();
    }
}

