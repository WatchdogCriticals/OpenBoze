/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;

public class HitBoxClip
extends Module {
    public static final HitBoxClip x;
    private static final long y;
    private static final Map B;

    private HitBoxClip() {
        long l = y ^ 0x633ECBA105C9L;
        long l2 = l ^ 0x5BDBF9C3E3C7L;
        super("HitBoxClip", "Prevents face-placing on 2 blocks if used in hole corner", HudGraphMode.Movement, l2);
    }

    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        double d;
        double d2;
        double d3;
        double d4;
        long l;
        long l2;
        block17: {
            block18: {
                double d5;
                double d6;
                double d7;
                double d8;
                Vec3 vec3;
                CallSite callSite;
                block15: {
                    block16: {
                        double d9;
                        double d10;
                        block13: {
                            block14: {
                                double d11;
                                block11: {
                                    block12: {
                                        l2 = y ^ 0x6060EAFD49E5L;
                                        l = l2 ^ 0x2353912E6C0DL;
                                        callSite = ZkmStringPool.a("r", (long)7514730083944892345L, (long)l2);
                                        
                                        if (clientComponent5.a(new Object[0]) != NCPGrimMode4.NCP) {
                                            return;
                                        }
                                    
                                        vec3 = Vec3.atCenterOf((Vec3i)HitBoxClip.l.player.blockPosition());
                                        
                                        double d12 = vec3.x - HitBoxClip.l.player.getX() - 0.0;
                                        d11 = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
                                        if (callSite == null) break block11;
                                        if (d11 <= 0) break block12;
                                    
                                        d11 = 1.0;
                                        break block11;
                                    }
                                    d11 = 0.0;
                                }
                                d10 = d11;
                                
                                double d13 = vec3.z - HitBoxClip.l.player.getZ() - 0.0;
                                d9 = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                                if (callSite == null) break block13;
                                if (d9 <= 0) break block14;
                            
                                d9 = 1.0;
                                break block13;
                            }
                            d9 = 0.0;
                        }
                        d8 = d9;
                        
                        d7 = vec3.x;
                        d6 = 0.20000000009497754;
                        d5 = d10;
                        if (callSite == null) break block15;
                        if (d5 == false) break block16;
                    
                        d5 = -1;
                        break block15;
                    }
                    d5 = 1.0;
                }
                d4 = d7 + d6 * (double)d5;
                
                d3 = vec3.z;
                d2 = 0.2000000000949811;
                d = d8;
                if (callSite == null) break block17;
                if (d == false) break block18;
            
                d = -1;
                break block17;
            }
            d = 1.0;
        }
        double d14 = d3 + d2 * (double)d;
        HitBoxClip.l.player.setPos(d4, HitBoxClip.l.player.getY(), d14);
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = false;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7757744442186553805L, (long)l2);
    }

    static {
        y = 87009072326594L;
        B = new HashMap(13);
        x = new HitBoxClip();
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

