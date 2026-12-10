/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class LongState5 {
    private static final ThreadLocal a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public final Set i = new HashSet();
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public long y;
    public long z;
    public long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;
    public long J;
    public long K;
    public long L;
    public int M;
    public long N;
    public int O;
    public long P;
    private static final long Q;

    public static LongState5 a(Object[] objectArray) {
        return (LongState5)a.get();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] var0) {
        block7: {
            var1_1 = (Long)var0[0];
            var3_2 = (LongState5)var0[1];
            var1_1 = LongState5.Q ^ var1_1;
            var4_3 = ZkmStringPool.a("r", (long)-4000111004775710702L, (long)var1_1);
            
            if (var4_3 != false) break block7;
        
            {
                if (var3_2 != null) ** GOTO lbl20
            }
            LongState5.a.remove();
        }
        
        if (var1_1 < 0L) return;
        if (var4_3 == false) return;
lbl20:
        // 2 sources

        LongState5.a.set(var3_2);
        return;
    
    }

    public static double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return (double)l / 1000000.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            l = Q ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-3298283905262685938L, (long)l);
            
            Object[] objectArray2 = new Object[]{};
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = this.b;
            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray3, (long)-3264447278034080415L, (long)l);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = this.c;
            objectArray2[1] = (double)ZkmStringPool.a("r", (Object)objectArray4, (long)-3264447278034080415L, (long)l);
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = this.d;
            objectArray2[2] = (double)ZkmStringPool.a("r", (Object)objectArray5, (long)-3264447278034080415L, (long)l);
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = this.e;
            objectArray2[3] = (double)ZkmStringPool.a("r", (Object)objectArray6, (long)-3264447278034080415L, (long)l);
            objectArray2[4] = this.f;
            objectArray2[5] = this.g;
            objectArray2[0] = this.h;
            objectArray2[0] = this.m;
            objectArray2[0] = this.j;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = this.k;
            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray7, (long)-3264447278034080415L, (long)l);
            objectArray2[0] = this.i.size();
            objectArray2[0] = this.l;
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = this.n;
            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray8, (long)-3264447278034080415L, (long)l);
            objectArray2[0] = this.o;
            objectArray2[0] = this.p;
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = this.q;
            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray9, (long)-3264447278034080415L, (long)l);
            objectArray2[0] = this.r;
            objectArray2[0] = this.s;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = this.t;
            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray10, (long)-3264447278034080415L, (long)l);
            objectArray2[0] = this.u;
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = this.v;
            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray11, (long)-3264447278034080415L, (long)l);
            objectArray2[0] = this.w;
            objectArray2[0] = this.x;
            objectArray2[0] = this.y;
            objectArray2[0] = this.z;
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = this.A;
            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray12, (long)-3264447278034080415L, (long)l);
            objectArray2[0] = this.B;
            objectArray2[0] = this.C;
            objectArray2[0] = this.D;
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = this.E;
            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray13, (long)-3264447278034080415L, (long)l);
            objectArray2[0] = this.F;
            objectArray2[0] = this.G;
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = this.H;
            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray14, (long)-3264447278034080415L, (long)l);
            objectArray2[0] = this.I;
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = this.J;
            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray15, (long)-3264447278034080415L, (long)l);
            objectArray2[0] = this.K;
            objectArray2[0] = this.L;
            objectArray2[0] = this.M;
            objectArray2[0] = this.N;
            objectArray2[0] = this.O;
            objectArray2[0] = this.P;
            string = String.format(Locale.ROOT, "total %.1f ms = generate %.1f + coarse spread %.1f + full spread %.1f | pearls: %d inversions, %d range roots, %d in window, %d repeats of an evaluated rotation skipped, %d path sims (%.1f ms), %d distinct snapped, %d catch ticks skipped | wind: evaluation %.1f ms, %d delays, %d derive calls (%.1f ms) giving %d solutions, %d timing checks (%.1f ms, %d rejected), precheck %.1f ms (%d rejected), %d clip rejects, %d window rejects, %d pool adds (%.1f ms), %d pooled | timing internals: %d turn sims (%d cache hits, %.1f ms, %d turn rejects), %d pearl terrain walks (%.1f ms), %d charge terrain walks (%.1f ms), %d terrain rejects | spread: coarse %d x %d, full %d x %d, %d samples total", objectArray2);
            if (callSite != false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-3240908429356490319L, (long)l) == false ? 1 : 0) != 0, (long)-3249944469273259932L, (long)l);
            }
        }
        return string;
    }

    static {
        Q = 48878467524490L;
        a = new ThreadLocal();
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

