/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent11;
import java.lang.invoke.CallSite;
import java.util.Locale;
import net.minecraft.util.Mth;

public record LongState22(double an, double ao) {
    private static final long a = 22102719727841L;

    public LongState22 {
        d = Mth.wrapDegrees((double)d);
        d2 = Mth.clamp((double)d2, (double)-90.0, (double)90.0);
    }

    public ClientComponent11 a() {
        return new ClientComponent11((float)this.an, (float)this.ao);
    }

    public double a(LongState22 longState22) {
        double d = Mth.wrapDegrees((double)(longState22.an - this.an));
        double d2 = longState22.ao - this.ao;
        return Math.sqrt(d * d + d2 * d2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public LongState22 a(LongState22 longState22, double d) {
        LongState22 longState222;
        block8: {
            block9: {
                long l = a ^ 0x4BA26ADF10C7L;
                CallSite callSite = ZkmStringPool.a("r", (long)2217375217006302891L, (long)l);
                
                if (d <= 0.0) return this;
            
                {
                    longState222 = longState22;
                    if (callSite != false) break block8;
                    if (longState222 != null) break block9;
                    return this;
                }
            }
            longState222 = this;
        }
        double d2 = Mth.wrapDegrees((double)(longState222.an - longState22.an));
        double d3 = this.ao - longState22.ao;
        float f = (float)longState22.an + (float)((double)Math.round(d2 / d) * d);
        float f2 = (float)longState22.ao + (float)((double)Math.round(d3 / d) * d);
        return new LongState22(f, f2);
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%.2f/%.2f", this.an, this.ao);
    }

    static {
        long l = a ^ 0x195EE7B7F5D9L;
        if (ZkmStringPool.a("r", (long)-487733402594059761L, (long)l) == false) {
            ZkmStringPool.a("r", (boolean)true, (long)-344459709754886890L, (long)l);
        }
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

