/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.systems.modules.render.WorldESP;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.phys.Vec3;

public class ClientHelper2 {
    private final Vec3 a;
    private final LongState16 b;
    public final WorldESP c;
    private static final long d = 46192343312054L;
    private static final long e;

    public ClientHelper2(WorldESP worldESP, Vec3 vec3) {
        WorldESP worldESP2 = worldESP;
        Objects.requireNonNull(worldESP2);
        this.c = worldESP2;
        this.b = new LongState16();
        this.a = vec3;
        this.b.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        CallSite callSite;
        int n;
        float f;
        float f2;
        CallSite callSite2;
        long l;
        long l2;
        int n2;
        Jo8AebRenderHelper jo8AebRenderHelper;
        RenderHelper renderHelper;
        block15: {
            block16: {
                LongState16 longState16;
                block13: {
                    block14: {
                        int n3 = (Integer)objectArray[0];
                        renderHelper = (RenderHelper)objectArray[1];
                        jo8AebRenderHelper = (Jo8AebRenderHelper)objectArray[2];
                        int n4 = (Integer)objectArray[3];
                        n2 = (Integer)objectArray[4];
                        long l3 = l2 = ((long)n3 << 48 | (long)n4 << 48 >>> 16 | (long)n2 << 32 >>> 32) ^ d;
                        l = l3 ^ 0x56F9F8679FA5L;
                        long l4 = l3 ^ 0x72E4A3CA5D8BL;
                        callSite2 = ZkmStringPool.a("r", (long)959866331476854473L, (long)l2);
                        
                        longState16 = this.b;
                        if (callSite2 == false) break block13;
                    
                        {
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = (double)(this.c.H.a(new Object[0]).floatValue() * 1000.0f);
                            objectArray2[0] = l4;
                            if (!longState16.a(objectArray2)) break block14;
                            return true;
                        }
                    }
                    longState16 = this.b;
                }
                float f3 = (float)longState16.b(new Object[0]) / (this.c.H.a(new Object[0]).floatValue() * 1000.0f);
                f2 = f3 * this.c.L.a(new Object[0]).floatValue();
                f = this.c.G.a((Object[])new Object[0]).c;
                
                n = this.c.J.a().booleanValue();
                if (callSite2 == false) break block15;
                if (n == 0) break block16;
            
                f *= 1.0f - f3;
            }
            n = 0;
        }
        int n5 = n;
        do {
            block17: {
                block18: {
                    if (n5 >= (int)e) return false;
                    double d = this.a.x + Math.sin(Math.toRadians(n5)) * (double)this.c.K.a(new Object[0]).floatValue() * 0.5;
                    double d2 = this.a.z + Math.cos(Math.toRadians(n5)) * (double)this.c.K.a(new Object[0]).floatValue() * 0.5;
                    double d3 = this.a.y + (double)f2;
                    double d4 = this.a.x + Math.sin(Math.toRadians(n5 + 1)) * (double)this.c.K.a(new Object[0]).floatValue() * 0.5;
                    double d5 = this.a.z + Math.cos(Math.toRadians(n5 + 1)) * (double)this.c.K.a(new Object[0]).floatValue() * 0.5;
                    double d6 = this.a.y + (double)f2;
                    
                    Object[] objectArray3 = new Object[10];
                    objectArray3[9] = Float.valueOf(f);
                    objectArray3[8] = Float.valueOf(f);
                    objectArray3[7] = this.c.G.a((Object[])new Object[0]).b;
                    objectArray3[6] = d5;
                    objectArray3[5] = l;
                    objectArray3[4] = d6;
                    objectArray3[3] = d4;
                    objectArray3[2] = d2;
                    objectArray3[1] = d3;
                    objectArray3[0] = d;
                    renderHelper.d.p(objectArray3);
                    callSite = callSite2;
                    if (n2 >= 0) continue;
                    if (callSite == false) break block17;
                
                    {
                        if (jo8AebRenderHelper == null) break block18;
                    }
                    Object[] objectArray4 = new Object[10];
                    objectArray4[9] = Float.valueOf(f);
                    objectArray4[8] = Float.valueOf(f);
                    objectArray4[7] = this.c.G.a((Object[])new Object[0]).b;
                    objectArray4[6] = d5;
                    objectArray4[5] = l;
                    objectArray4[4] = d6;
                    objectArray4[3] = d4;
                    objectArray4[2] = d2;
                    objectArray4[1] = d3;
                    objectArray4[0] = d;
                    jo8AebRenderHelper.p(objectArray4);
                }
                ++n5;
            }
            callSite = callSite2;
        } while (callSite != false);
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = d ^ 0x7B90548B395FL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -6304711247993124668L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

