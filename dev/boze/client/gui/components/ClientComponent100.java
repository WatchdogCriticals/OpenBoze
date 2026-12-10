/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.SharedConstants
 *  net.minecraft.client.ClientRecipeBook
 *  net.minecraft.client.multiplayer.chat.ChatAbilities
 *  net.minecraft.client.player.ClientInput
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.stats.StatsCounter
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Input
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.Vec2
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent88;
import dev.boze.client.mixin.InputAccessor;
import dev.boze.client.mixininterfaces.IClientPlayerEntity;
import dev.boze.client.mixininterfaces.IParticleManager;
import dev.boze.client.mixininterfaces.ISoundSystem;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.ClientPacketListenerSubclass;
import dev.boze.client.utils.EntityHelper17;
import dev.boze.client.utils.InputHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.multiplayer.chat.ChatAbilities;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.stats.StatsCounter;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent100
implements MinecraftAccessor {
    private static final List a;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Pair a(Object[] objectArray) {
        ArrayList<Vec3> arrayList;
        EntityHelper17 entityHelper17;
        boolean bl;
        ISoundSystem iSoundSystem;
        block29: {
            LocalPlayer localPlayer;
            Player player;
            Vec3 vec3;
            Vec3 vec32;
            long l;
            Player player2;
            int n;
            block28: {
                LocalPlayer localPlayer2;
                EntityHelper17 entityHelper172;
                Vec3 vec33;
                n = (Integer)objectArray[0];
                player2 = (Player)objectArray[1];
                l = (Long)objectArray[2];
                long l2 = l = b ^ l;
                long l3 = l2 ^ 0x3B0F4D64EDE0L;
                long l4 = l2 ^ 0x741DDE5E7F3EL;
                long l5 = l2 ^ 0x68C03F016F12L;
                vec32 = new Vec3(player2.getDeltaMovement().x, player2.getDeltaMovement().y, player2.getDeltaMovement().z);
                CallSite callSite = ZkmStringPool.a("r", (long)-7013122381112326722L, (long)l);
                
                vec33 = ClientComponent100.l.player != null ? new Vec3(ClientComponent100.l.player.getDeltaMovement().x, ClientComponent100.l.player.getDeltaMovement().y, ClientComponent100.l.player.getDeltaMovement().z) : Vec3.ZERO;
            
                vec3 = vec33;
                boolean bl2 = SharedConstants.IS_RUNNING_IN_IDE;
                SharedConstants.IS_RUNNING_IN_IDE = true;
                iSoundSystem = (ISoundSystem)ClientComponent100.l.getSoundManager().soundEngine;
                bl = iSoundSystem.isPaused();
                iSoundSystem.setPaused(true);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l3;
                entityHelper17 = new EntityHelper17(ClientComponent100.l, ClientComponent100.l.level, ClientPacketListenerSubclass.a(objectArray2), new StatsCounter(), new ClientRecipeBook(), new Input(false, false, false, false, false, false, false), false, ChatAbilities.NO_RESTRICTIONS);
                SharedConstants.IS_RUNNING_IN_IDE = bl2;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l5;
                entityHelper17.setId(ClientComponent88.a(objectArray3));
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = player2;
                objectArray4[0] = l4;
                ClientInput clientInput = ClientComponent100.a(objectArray4);
                
                entityHelper17.input = new InputHelper();
                ((InputAccessor)entityHelper17.input).setMoveVector(clientInput.getMoveVector());
                entityHelper17.input.keyPresses = new Input(clientInput.keyPresses.forward(), clientInput.keyPresses.backward(), clientInput.keyPresses.left(), clientInput.keyPresses.right(), clientInput.keyPresses.jump(), clientInput.keyPresses.shift(), clientInput.keyPresses.sprint());
                entityHelper17.resetPos();
                entityHelper17.copyPosition((Entity)player2);
                entityHelper17.restoreFrom((Entity)player2);
                entityHelper172 = entityHelper17;
                localPlayer2 = ClientComponent100.l.player;
            
                {
                    if (entityHelper172 != localPlayer2 || GhostRotations.x.O == null) break block28;
                }
                entityHelper17.setYRot(GhostRotations.x.O.a(new Object[0]));
                entityHelper17.setXRot(GhostRotations.x.O.b(new Object[0]));
            }
            
            entityHelper17.setOnGround(player2.onGround());
            entityHelper17.setDeltaMovement(player2.getDeltaMovement());
            entityHelper17.setPose(player2.getPose());
            entityHelper17.noJumpDelay = player2.noJumpDelay;
            entityHelper17.wasEyeInWater = player2.wasEyeInWater;
            entityHelper17.wasTouchingWater = player2.wasTouchingWater;
            entityHelper17.setSwimming(player2.isSwimming());
            player = player2;
            localPlayer = ClientComponent100.l.player;
        
            
            entityHelper17.autoJumpEnabled = player == localPlayer ? ClientComponent100.l.player.autoJumpEnabled : false;
        
            arrayList = new ArrayList<Vec3>();
            boolean bl3 = ((IParticleManager)ClientComponent100.l.particleEngine).isPaused();
            ((IParticleManager)ClientComponent100.l.particleEngine).setPaused(true);
            for (int i = 0; i < n; ++entityHelper17.tickCount, ++i) {
                
                entityHelper17.setOldPosAndRot();
                ((IClientPlayerEntity)((Object)entityHelper17)).boze_tick();
                arrayList.add(entityHelper17.position());
                continue;
            
            }
            ((IParticleManager)ClientComponent100.l.particleEngine).setPaused(bl3);
            player2.setDeltaMovement(vec32);
            
            
            if (ClientComponent100.l.player == null) break block29;
        
        
            {
                if (player2 != ClientComponent100.l.player) break block29;
            }
            ClientComponent100.l.player.setDeltaMovement(vec3);
        }
        iSoundSystem.setPaused(bl);
        return Pair.of((Object)((Object)entityHelper17), arrayList);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static ClientInput a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Player player = (Player)objectArray[1];
        long l2 = (l = b ^ l) ^ 0x17C8BE35C66AL;
        CallSite callSite = ZkmStringPool.a("r", (long)2708125110062939783L, (long)l);
        
        if (player == ClientComponent100.l.player) {
            return ClientComponent100.l.player.input;
        }
    
        Vec3 vec3 = new Vec3(player.xo, player.yo, player.zo);
        Vec3 vec32 = player.position().subtract(vec3);
        Pair pair = null;
        Iterator iterator = a.iterator();
        while (true) {
            double d;
            ClientInput clientInput;
            block38: {
                Pair pair2;
                Pair pair3;
                Vec3 vec33;
                boolean bl;
                block37: {
                    double d2;
                    boolean bl2;
                    block39: {
                        block36: {
                            boolean bl3;
                            ClientInput clientInput2;
                            if (!iterator.hasNext()) {
                                return (ClientInput)pair.getFirst();
                            }
                            ClientInput clientInput3 = (ClientInput)iterator.next();
                            
                            clientInput2 = clientInput3;
                        
                            {
                                bl3 = !player.onGround();
                            }
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = player.isShiftKeyDown();
                            objectArray2[1] = bl3;
                            objectArray2[0] = clientInput2;
                            clientInput = ClientComponent100.c(objectArray2);
                            
                            if (clientInput.getMoveVector().length() != 0.0f) break block36;
                        
                            bl2 = true;
                            break block39;
                        }
                        bl2 = false;
                    }
                    bl = bl2;
                    
                    double d3 = vec32.horizontalDistanceSqr() - 0.0;
                    d2 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                
                    {
                        if (d2 <= 0) break block37;
                        if (bl) continue;
                    }
                }
                if (bl) {
                    vec33 = new Vec3(0.0, 0.0, 0.0);
                } else {
                    Vec2 vec2 = clientInput.getMoveVector();
                    Object[] objectArray3 = new Object[4];
                    objectArray3[3] = l2;
                    objectArray3[2] = Float.valueOf(player.getYRot());
                    objectArray3[1] = Float.valueOf(1.0f);
                    objectArray3[0] = new Vec3((double)vec2.x, 0.0, (double)vec2.y);
                    Vec3 vec34 = ClientComponent100.a(objectArray3);
                    vec33 = new Vec3(vec34.x(), 0.0, vec34.z());
                }
                d = vec32.distanceTo(vec33);
                
                pair3 = pair;
            
                {
                    if (pair3 == null) break block38;
                    pair2 = pair;
                }
                if (!((Double)pair2.getSecond() > d)) continue;
            }
            pair = Pair.of((Object)clientInput, (Object)d);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Vec3 a(Object[] objectArray) {
        Vec3 vec3;
        double d;
        long l;
        float f;
        float f2;
        Vec3 vec32;
        block7: {
            double d2;
            block8: {
                vec32 = (Vec3)objectArray[0];
                f2 = ((Float)objectArray[1]).floatValue();
                f = ((Float)objectArray[2]).floatValue();
                l = (Long)objectArray[3];
                l = b ^ l;
                d2 = vec32.lengthSqr();
                CallSite callSite = ZkmStringPool.a("r", (long)2880053665112980714L, (long)l);
                
                double d3 = d2 - 1.0E-7;
                d = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                if (callSite == null) break block7;
            
                if (d >= 0) break block8;
                return Vec3.ZERO;
            }
            double d4 = d2 - 1.0;
            d = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
        }
        
        vec3 = d > 0 ? vec32.normalize() : vec32;
    
        Vec3 vec33 = vec3.scale((double)f2);
        float f3 = Mth.sin((double)(f * ((float)Math.PI / 180)));
        float f4 = Mth.cos((double)(f * ((float)Math.PI / 180)));
        return new Vec3(vec33.x * (double)f4 - vec33.z * (double)f3, vec33.y, vec33.z * (double)f4 + vec33.x * (double)f3);
    }

    private static ClientInput b(Object[] objectArray) {
        boolean bl;
        Input input;
        Input input2;
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        float f2 = ((Float)objectArray[2]).floatValue();
        l = b ^ l;
        ClientInput clientInput = new ClientInput();
        
        Input input3;
        ClientInput clientInput2 = clientInput;
        input2 = input3;
        input = input3;
        bl = f > 0.0f;
    
        input2(bl, f < 0.0f, f2 > 0.0f, f2 < 0.0f, false, false, false);
        clientInput2.keyPresses = input;
        ((InputAccessor)clientInput).setMoveVector(new Vec2(f2, f));
        return clientInput;
    }

    private static ClientInput c(Object[] objectArray) {
        ClientInput clientInput = (ClientInput)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        boolean bl2 = (Boolean)objectArray[2];
        ClientInput clientInput2 = new ClientInput();
        clientInput2.keyPresses = new Input(clientInput.keyPresses.forward(), clientInput.keyPresses.backward(), clientInput.keyPresses.left(), clientInput.keyPresses.right(), bl, bl2, false);
        ((InputAccessor)clientInput2).setMoveVector(clientInput.getMoveVector());
        return clientInput2;
    }

    static {
        b = 43105864041479L;
        long l = b ^ 0x7903745E7E5DL;
        long l2 = l ^ 0x4DC78EF7A1FFL;
        a = new ArrayList();
        for (int i = -1; i <= 1; ++i) {
            
            for (int j = -1; j <= 1; ++j) {
                Object[] objectArray = new Object[3];
                objectArray[2] = Float.valueOf(j);
                objectArray[1] = Float.valueOf(i);
                objectArray[0] = l2;
                a.add(ClientComponent100.b(objectArray));
            }
            continue;
        
        }
    }
}

