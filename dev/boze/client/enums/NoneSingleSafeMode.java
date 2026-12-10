/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class NoneSingleSafeMode
extends Enum {
    public static final NoneSingleSafeMode NONE;
    public static final NoneSingleSafeMode SINGLE_SAFE;
    public static final NoneSingleSafeMode SINGLE_UNSAFE;
    public static final NoneSingleSafeMode DOUBLE_SAFE;
    public static final NoneSingleSafeMode DOUBLE_UNSAFE;
    private static final NoneSingleSafeMode[] a;
    private static final long b;

    public static NoneSingleSafeMode[] values() {
        return (NoneSingleSafeMode[])a.clone();
    }

    public static NoneSingleSafeMode valueOf(String string) {
        return Enum.valueOf(NoneSingleSafeMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private NoneSingleSafeMode() {
        void var2_-1;
        void var1_-1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        NoneSingleSafeMode noneSingleSafeMode;
        NoneSingleSafeMode noneSingleSafeMode2;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = b ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-4740275184086819935L, (long)l);
            
            noneSingleSafeMode2 = this;
            noneSingleSafeMode = SINGLE_SAFE;
            if (callSite == null) break block7;
        
            {
                if (noneSingleSafeMode2 == noneSingleSafeMode) return true;
            }
            noneSingleSafeMode2 = this;
            noneSingleSafeMode = DOUBLE_SAFE;
        }
        
        if (noneSingleSafeMode2 != noneSingleSafeMode) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        NoneSingleSafeMode noneSingleSafeMode;
        NoneSingleSafeMode noneSingleSafeMode2;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = b ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)5862328796886545613L, (long)l);
            
            noneSingleSafeMode2 = this;
            noneSingleSafeMode = DOUBLE_SAFE;
            if (callSite == null) break block7;
        
            {
                if (noneSingleSafeMode2 == noneSingleSafeMode) return true;
            }
            noneSingleSafeMode2 = this;
            noneSingleSafeMode = DOUBLE_UNSAFE;
        }
        
        if (noneSingleSafeMode2 != noneSingleSafeMode) return false;
        return true;
    
    }

    private static NoneSingleSafeMode[] a(Object[] objectArray) {
        return new NoneSingleSafeMode[]{NONE, SINGLE_SAFE, SINGLE_UNSAFE, DOUBLE_SAFE, DOUBLE_UNSAFE};
    }

    static {
        b = 46280233455561L;
        NONE = new NoneSingleSafeMode("NONE", 0);
        SINGLE_SAFE = new NoneSingleSafeMode("SINGLE_SAFE", 1);
        SINGLE_UNSAFE = new NoneSingleSafeMode("SINGLE_UNSAFE", 2);
        DOUBLE_SAFE = new NoneSingleSafeMode("DOUBLE_SAFE", 3);
        DOUBLE_UNSAFE = new NoneSingleSafeMode("DOUBLE_UNSAFE", 4);
        a = NoneSingleSafeMode.a(new Object[0]);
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

