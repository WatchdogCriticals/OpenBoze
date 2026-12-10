/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LinesTrianglesMode;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class LinesTrianglesMode2
extends Enum {
    public static final LinesTrianglesMode2 Lines;
    public static final LinesTrianglesMode2 Triangles;
    public static final LinesTrianglesMode2 Full;
    public final LinesTrianglesMode[] drawModes;
    private static final /* synthetic */ LinesTrianglesMode2[] a;
    private static final long b;

    public static LinesTrianglesMode2[] values() {
        return (LinesTrianglesMode2[])a.clone();
    }

    public static LinesTrianglesMode2 valueOf(String string) {
        return Enum.valueOf(LinesTrianglesMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LinesTrianglesMode2() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.drawModes = var3_2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        LinesTrianglesMode2 linesTrianglesMode2;
        LinesTrianglesMode2 linesTrianglesMode22;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = b ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)5548548763887120945L, (long)l);
            
            linesTrianglesMode22 = this;
            linesTrianglesMode2 = Lines;
            if (callSite != null) break block7;
        
            {
                if (linesTrianglesMode22 == linesTrianglesMode2) return true;
            }
            linesTrianglesMode22 = this;
            linesTrianglesMode2 = Full;
        }
        
        if (linesTrianglesMode22 != linesTrianglesMode2) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        LinesTrianglesMode2 linesTrianglesMode2;
        LinesTrianglesMode2 linesTrianglesMode22;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = b ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-5496250580865954680L, (long)l);
            
            linesTrianglesMode22 = this;
            linesTrianglesMode2 = Triangles;
            if (callSite != null) break block7;
        
            {
                if (linesTrianglesMode22 == linesTrianglesMode2) return true;
            }
            linesTrianglesMode22 = this;
            linesTrianglesMode2 = Full;
        }
        
        if (linesTrianglesMode22 != linesTrianglesMode2) return false;
        return true;
    
    }

    private static LinesTrianglesMode2[] a(Object[] objectArray) {
        return new LinesTrianglesMode2[]{Lines, Triangles, Full};
    }

    static {
        b = 120396756930921L;
        Lines = new LinesTrianglesMode2("Lines", 0, new LinesTrianglesMode[]{LinesTrianglesMode.Lines});
        Triangles = new LinesTrianglesMode2("Triangles", 1, new LinesTrianglesMode[]{LinesTrianglesMode.Triangles});
        Full = new LinesTrianglesMode2("Full", 2, new LinesTrianglesMode[]{LinesTrianglesMode.Triangles, LinesTrianglesMode.Lines});
        a = LinesTrianglesMode2.a(new Object[0]);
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

