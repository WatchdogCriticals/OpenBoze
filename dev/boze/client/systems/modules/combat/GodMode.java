/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.phys.Vec3;

public class GodMode
extends Module {
    public static final GodMode x;
    private Vec3 y;
    private ServerboundAcceptTeleportationPacket z;
    private static final long A;
    private static final Map D;

    private GodMode() {
        long l = A ^ 0xAB6984A4763L;
        long l2 = l ^ 0x615CC9C8DAA1L;
        super("GodMode", "2b2t GodMode\nActivate then /kill to use\n", HudGraphMode.Combat, l2);
        this.y = null;
        this.z = null;
    }

    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        long l = A ^ 0x1A217FE64870L;
        
        if (this.y != null) {
            GodMode.l.player.setPos(this.y);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    @EventHandler
    public void l() {
        block12: {
            block13: {
                var1_1 = GodMode.A ^ 115088586005902L;
                var3_2 = var1_1 ^ 44857275895192L;
                this.y = null;
                var5_3 = ZkmStringPool.a("r", (long)354928783256465084L, (long)var1_1);
                
                if (var5_3 != null) break block12;
            
                {
                    v4 = new Object[1];
                    v4[0] = var3_2;
                    if (!ClientComponent80.a(v4)) break block13;
                    ** if (this.z == null) goto lbl26
                }
lbl-1000:
                // 1 sources

                {
                    GodMode.l.player.connection.send((Packet)this.z);
                }
            }
            this.z = null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 moduleState11) {
        block6: {
            Packet packet;
            block5: {
                long l = A ^ 0x6C424D78B85BL;
                Packet packet2 = moduleState11.c;
                CallSite callSite = ZkmStringPool.a("r", (long)-2217476121272661143L, (long)l);
                
                packet = packet2;
                if (callSite != null) break block5;
            
                {
                    if (!(packet instanceof ServerboundAcceptTeleportationPacket)) break block6;
                }
                packet = packet2;
            }
            ServerboundAcceptTeleportationPacket serverboundAcceptTeleportationPacket = (ServerboundAcceptTeleportationPacket)packet;
            moduleState11.a(new Object[0]);
            this.z = serverboundAcceptTeleportationPacket;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        Packet packet;
        long l;
        block10: {
            l = A ^ 0x7AE80698D1CFL;
            Packet packet2 = moduleState10.c;
            CallSite callSite = ZkmStringPool.a("r", (long)-8597961451308473603L, (long)l);
            
            packet = packet2;
            if (callSite != null) break block10;
        
            {
                if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
            }
            packet = packet2;
        }
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
        
        if (this.y != null) return;
    
        {
            if (!ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-8525954694903495630L, (long)l).contains(Relative.X)) return;
        }
        this.y = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-8396116959160957226L, (long)l).position();
    }

    static {
        A = 30979653196814L;
        D = new HashMap(13);
        x = new GodMode();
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

