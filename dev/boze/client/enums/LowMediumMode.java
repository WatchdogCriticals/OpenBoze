/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.Shader;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class LowMediumMode
extends Enum {
    public static final LowMediumMode Low;
    public static final LowMediumMode Medium;
    public static final LowMediumMode High;
    public static final LowMediumMode Ultra;
    private final int a;
    public final int minRadius;
    private static final LowMediumMode[] b;
    private static final long c;

    public static LowMediumMode[] values() {
        return (LowMediumMode[])b.clone();
    }

    public static LowMediumMode valueOf(String string) {
        return Enum.valueOf(LowMediumMode.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private LowMediumMode() {
        void var4_1;
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.a = var3_2;
        this.minRadius = var4_1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int a(Object[] objectArray) {
        block5: {
            int n;
            long l = (Long)objectArray[0];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-984166371388051957L, (long)l);
            
            n = Shader.x.A.a(new Object[0]);
            if (callSite != false) return n;
        
            {
                if (n > 0) break block5;
            }
            n = this.a;
            return n;
        }
        double d = 10.0 / (double)this.a;
        double d2 = (double)Shader.x.A.a(new Object[0]).intValue() / d;
        return (int)d2;
    }

    private static LowMediumMode[] a(Object[] objectArray) {
        return new LowMediumMode[]{Low, Medium, High, Ultra};
    }

    static {
        c = 131568148000990L;
        long l = c ^ 0x1CD58361FA3EL;
        Low = new LowMediumMode("Low", 0, 1, 3);
        Medium = new LowMediumMode("Medium", 1, 2, 4);
        High = new LowMediumMode("High", 2, 3, 6);
        Ultra = new LowMediumMode("Ultra", 3, 0, 0);
        b = ZkmStringPool.a("r", (Object)new Object[0], (long)5686602675330637290L, (long)l);
    }

    private static String a(byte[] byArray) {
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

