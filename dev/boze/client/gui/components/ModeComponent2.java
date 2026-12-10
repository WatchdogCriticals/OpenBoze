/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.DistConstMode;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.utils.access.ClientAccessor2;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ModeComponent2
implements ClientAccessor2 {
    public final ModeOption a;
    public final SliderOption b;
    public final SliderOption c;
    public final SliderOption d;
    public final SliderOption e;
    private final OptionBase[] f;
    private static final long g = 3097973805186L;
    private static final Map j = new HashMap(13);

    public ModeComponent2() {
        long l = g ^ 0x60280B73D868L;
        long l2 = l ^ 0x64FBDFD1D965L;
        this.a = new ModeOption("Scaling", DistConstMode.Const, "Scaling Mode\n - Dist: Scale based on distance\n - Const: Constant scale\n");
        this.b = new SliderOption("Factor", 1.0, 0.1, 2.0, 0.05, "Scale factor", () -> {
            boolean bl;
            long l = g ^ 0x770F024DE539L;
            
            bl = this.a.a() == DistConstMode.Dist;
        
            return bl;
        }, this.a, l2);
        this.c = new SliderOption("Min", 0.03, 0.01, 0.1, 0.01, "Min scale", () -> {
            boolean bl;
            long l = g ^ 0xE4EA11F05E1L;
            
            bl = this.a.a() == DistConstMode.Dist;
        
            return bl;
        }, this.a, l2);
        this.d = new SliderOption("Max", 0.25, 0.1, 1.0, 0.01, "Max scale", () -> {
            boolean bl;
            long l = g ^ 0x134DC4BF7D34L;
            
            bl = this.a.a() == DistConstMode.Dist;
        
            return bl;
        }, this.a, l2);
        this.e = new SliderOption("Scale", 1.0, 0.1, 2.0, 0.05, "Scale factor", () -> {
            boolean bl;
            long l = g ^ 0x4ADB8C74BC59L;
            
            bl = this.a.a() == DistConstMode.Const;
        
            return bl;
        }, this.a, l2);
        this.f = new OptionBase[]{this.a, this.b, this.c, this.d, this.e};
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.f;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public double a(Object[] objectArray) {
        ModeComponent2 modeComponent2;
        block5: {
            long l = (Long)objectArray[0];
            l = g ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)126506643504561904L, (long)l);
            
            modeComponent2 = this;
            if (callSite != null) return modeComponent2.b.a(new Object[0]);
        
            if (modeComponent2.a.a() != DistConstMode.Const) break block5;
            return this.e.a(new Object[0]) * 0.5;
        }
        modeComponent2 = this;
        return modeComponent2.b.a(new Object[0]);
    }

    public double b(Object[] objectArray) {
        return this.c.a(new Object[0]);
    }

    public double c(Object[] objectArray) {
        return this.d.a(new Object[0]);
    }

    public DistConstMode a(Object[] objectArray) {
        return (DistConstMode)this.a.a();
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

