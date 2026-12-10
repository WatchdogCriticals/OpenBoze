/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.mixin.PlayerMoveC2SPacketAccessor;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;

public class AntiHunger
extends Module {
    public static final AntiHunger x;
    public final ToggleOption y;
    private final ToggleOption z;
    private static final long A;
    private static final Map D;

    public AntiHunger() {
        long l = A ^ 0x64622A8FBBC3L;
        long l2 = l ^ 0x733C85D1EFDBL;
        super("AntiHunger", "Reduces hunger from actions", HudGraphMode.Misc, l2);
        this.y = new ToggleOption("Sprint", true, "Prevent sprinting server-side");
        this.z = new ToggleOption("Ground", true, "Avoid being on ground server-side");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 moduleState11) {
        block15: {
            Object object;
            ServerboundMovePlayerPacket serverboundMovePlayerPacket;
            block16: {
                Packet packet;
                CallSite callSite;
                long l;
                block14: {
                    l = A ^ 0x194D4F34349AL;
                    Packet packet2 = moduleState11.c;
                    callSite = ZkmStringPool.a("r", (long)-6449289575924505520L, (long)l);
                    
                    packet = packet2;
                    if (callSite == null) break block14;
                
                    {
                        if (!(packet instanceof ServerboundMovePlayerPacket)) break block15;
                    }
                    packet = packet2;
                }
                serverboundMovePlayerPacket = (ServerboundMovePlayerPacket)packet;
                
                object = this.z.a();
                if (callSite == null) break block16;
            
                {
                    if (!object) break block15;
                    object = ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket, (long)-6354836909892261969L, (long)l);
                }
            }
            if (object) {
                ((PlayerMoveC2SPacketAccessor)serverboundMovePlayerPacket).setOnGround(false);
            }
        }
    }

    static {
        A = 106214505944532L;
        D = new HashMap(13);
        x = new AntiHunger();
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

