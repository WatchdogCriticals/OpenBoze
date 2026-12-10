/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundDamageEventPacket
 *  net.minecraft.world.damagesource.DamageTypes
 *  net.minecraft.world.entity.Entity
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;

public class ReachDetector
extends Module {
    public static final ReachDetector x;
    private final SliderOption y;
    private static final long z;
    private static final Map C;

    private ReachDetector() {
        long l = z ^ 0x6B0281284202L;
        long l2 = l ^ 0x406D5B08FA8DL;
        super("ReachDetector", "Detects if enemies are using reach hacks", HudGraphMode.Legit, l2);
        this.y = new SliderOption("Threshold", 3.0, 3.0, 4.0, 0.01, "The distance threshold to consider reach hacks");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        block25: {
            Packet packet;
            CallSite callSite;
            long l;
            long l2;
            block24: {
                l2 = z ^ 0x66B3979BF42DL;
                l = l2 ^ 0x1BA44F169ACL;
                Packet packet2 = moduleState10.c;
                callSite = ZkmStringPool.a("r", (long)-8636709901357974988L, (long)l2);
                
                packet = packet2;
                if (callSite == false) break block24;
            
                {
                    if (!(packet instanceof ClientboundDamageEventPacket)) break block25;
                }
                packet = packet2;
            }
            ClientboundDamageEventPacket clientboundDamageEventPacket = (ClientboundDamageEventPacket)packet;
            if (ReachDetector.l.level != null) {
                double d;
                LocalPlayer localPlayer;
                Entity entity;
                Entity entity2;
                Entity entity3;
                block31: {
                    block30: {
                        block29: {
                            CallSite callSite2;
                            CallSite callSite3;
                            block28: {
                                block27: {
                                    Optional optional;
                                    block26: {
                                        callSite3 = ZkmStringPool.a("\u00fd", (Object)clientboundDamageEventPacket, (long)-8384641892972846743L, (long)l2);
                                        callSite2 = ZkmStringPool.a("\u00fd", (Object)clientboundDamageEventPacket, (long)-8506434097756900002L, (long)l2);
                                        Optional optional2 = ZkmStringPool.a("\u00fd", (Object)clientboundDamageEventPacket, (long)-8387611235213394839L, (long)l2).unwrapKey();
                                        
                                        optional = optional2;
                                        if (callSite == false) break block26;
                                    
                                        {
                                            if (!optional.isPresent()) break block27;
                                        }
                                        optional = optional2.get();
                                    }
                                    
                                    if (optional != DamageTypes.PLAYER_ATTACK) {
                                        return;
                                    }
                                    break block28;
                                
                                }
                                return;
                            }
                            entity3 = ReachDetector.l.level.getEntity((int)callSite3);
                            entity2 = ReachDetector.l.level.getEntity((int)callSite2);
                            
                            entity = entity3;
                            if (callSite == false) break block29;
                            if (entity == null) break block25;
                        
                            entity = entity2;
                        }
                        
                        if (callSite == false) break block30;
                        if (entity == null) break block25;
                    
                        entity = entity3;
                    }
                    
                    localPlayer = ReachDetector.l.player;
                    if (callSite == false) break block31;
                
                    {
                        if (entity == localPlayer) break block25;
                    }
                    entity = entity3;
                    localPlayer = entity2;
                }
                if ((d = Math.sqrt(entity.distanceToSqr((Entity)localPlayer))) > this.y.a(new Object[0])) {
                    String string = String.format("%.2f", d);
                    Object[] objectArray = new Object[4];
                    objectArray[3] = new Object[0];
                    objectArray[2] = string + " - " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)entity3.getName(), (long)-8517178379988202245L, (long)l2)) + " -> " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)entity2.getName(), (long)-8517178379988202245L, (long)l2));
                    objectArray[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)-8474315354623879163L, (long)l2);
                    objectArray[0] = l;
                    ChatImpl.d(objectArray);
                }
            }
        }
    }

    static {
        z = 101878916151619L;
        C = new HashMap(13);
        x = new ReachDetector();
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

