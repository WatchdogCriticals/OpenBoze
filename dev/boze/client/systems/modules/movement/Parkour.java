/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.AABB
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.BooleanState;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;

public class Parkour
extends Module {
    public static final Parkour x;
    private final RangeSliderOption y;
    private final ToggleOption z;
    private static final long A;
    private static final Map D;

    public Parkour() {
        long l = A ^ 0x257FB7A9B1C4L;
        long l2 = l ^ 0x3CC72DF6EFCEL;
        super("Parkour", "Automatically jumps for you on edges", HudGraphMode.Movement, l2);
        this.y = new RangeSliderOption("TicksAhead", new double[]{1.0, 3.0}, 0.0, 5.0, 0.1, "Ticks ahead before edge to jump");
        this.z = new ToggleOption("Slabs", true, "Parkour on slabs");
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(BooleanState booleanState) {
        double d;
        double d2;
        AABB aABB;
        LocalPlayer localPlayer;
        ClientLevel clientLevel;
        long l;
        block17: {
            boolean bl;
            CallSite callSite;
            block16: {
                l = A ^ 0x612949D37E29L;
                callSite = ZkmStringPool.a("r", (long)-1764972183980242831L, (long)l);
                
                bl = Parkour.l.player.isShiftKeyDown();
                if (callSite == null) break block16;
            
                {
                    if (bl) return;
                    bl = Parkour.l.player.onGround();
                }
            }
            if (!bl) {
                return;
            }
            
            clientLevel = Parkour.l.level;
            localPlayer = Parkour.l.player;
            aABB = Parkour.l.player.getBoundingBox();
            d2 = Parkour.l.player.getDeltaMovement().x;
            d = this.y.d(new Object[0]);
            if (callSite == null) break block17;
        
            {
                d2 = d2 * d;
                d = this.z.a() != false ? -0.45 : -0.6;
            }
        }
        
        if (!clientLevel.noCollision((Entity)localPlayer, aABB.move(d2, d, Parkour.l.player.getDeltaMovement().z * this.y.d(new Object[0])))) return;
        booleanState.f = true;
        this.y.e(new Object[0]);
        return;
    
    }

    static {
        A = 121495110328262L;
        D = new HashMap(13);
        x = new Parkour();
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

