/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.BlockComponent1;
import dev.boze.client.utils.BlockHelper5;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientHelper19 {
    public BlockHelper5 a;
    public float b;
    public int c;
    public final LongState16 d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final BlockComponent1 j;
    private static final long k = 69054937975813L;
    private static final Map n = new HashMap(13);
    private static final long o;

    public ClientHelper19(BlockComponent1 blockComponent1, BlockHelper5 blockHelper5) {
        BlockComponent1 blockComponent12 = blockComponent1;
        Objects.requireNonNull(blockComponent12);
        this.j = blockComponent12;
        this.b = 0.0f;
        this.c = -1;
        this.d = new LongState16();
        this.e = 0;
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = false;
        this.a = blockHelper5;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public int a(Object[] objectArray) {
        int n;
        float f;
        block12: {
            float f2;
            Object object;
            CallSite callSite;
            long l;
            block10: {
                long l2;
                block11: {
                    l = (Long)objectArray[0];
                    l2 = (l = k ^ l) ^ 0x4E4DE59F29DEL;
                    callSite = ZkmStringPool.a("r", (long)-6327650303529618615L, (long)l);
                    
                    object = this.b;
                    f2 = 1.0f;
                    if (callSite == null) break block10;
                
                    if (!(object >= f2)) break block11;
                    return 0;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = true;
                objectArray2[1] = this;
                objectArray2[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this.j, (Object)objectArray2, (long)-6295594435153686156L, (long)l);
                f2 = this.b;
            }
            f = object - f2;
            
            float f3 = f - 0.0f;
            n = f3 == 0.0f ? 0 : (f3 < 0.0f ? -1 : 1);
            if (callSite == null) return n;
        
            if (n > 0) break block12;
            return (int)o;
        }
        n = (int)Math.ceil((1.0f - this.b) / f);
        return n;
    }

    private void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = k ^ l) ^ 0x51451B8E056CL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.a>" + this.a.a.toShortString();
        objectArray2[0] = l2;
        ZkmStringPool.a("r", (Object)objectArray2, (long)-7823387467323924967L, (long)l);
    }

    private void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = k ^ l) ^ 0x61F55F12A460L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.b>" + this.a.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.b>";
        objectArray2[0] = l2;
        ZkmStringPool.a("r", (Object)objectArray2, (long)3630339163682160405L, (long)l);
    }

    private void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = k ^ l) ^ 0x4FC8740C0B1FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.c>" + this.a.a.toShortString();
        objectArray2[0] = l2;
        ZkmStringPool.a("r", (Object)objectArray2, (long)-7125081634257760150L, (long)l);
    }

    private void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = k ^ l) ^ 0x6D278F2A03EDL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.d>" + this.a.a.toShortString();
        objectArray2[0] = l2;
        ZkmStringPool.a("r", (Object)objectArray2, (long)-7643590504658102120L, (long)l);
    }

    private void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = k ^ l) ^ 0x7649A7BB9E4BL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.e>" + this.a.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.e>";
        objectArray2[0] = l2;
        ZkmStringPool.a("r", (Object)objectArray2, (long)597458679135962430L, (long)l);
    }

    private void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = k ^ l) ^ 0x43041C1622EEL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.f>" + this.a.a.toShortString();
        objectArray2[0] = l2;
        ZkmStringPool.a("r", (Object)objectArray2, (long)-5408914629194532453L, (long)l);
    }

    private void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = k ^ l) ^ 0x47C9700B5ABL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.g>" + this.a.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.g>";
        objectArray2[0] = l2;
        ZkmStringPool.a("r", (Object)objectArray2, (long)2570125703771369182L, (long)l);
    }

    private void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = k ^ l) ^ 0x61D512BE246EL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.h>" + this.a.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oI.h>";
        objectArray2[0] = l2;
        ZkmStringPool.a("r", (Object)objectArray2, (long)-5589092359941243109L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = k ^ 0x5BF3AD3C73DDL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 5240488607783796665L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                o = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

