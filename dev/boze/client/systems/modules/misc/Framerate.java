/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.systems.modules.graph.FromZero;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;

public class Framerate
extends FromZero {
    public static final Framerate U;
    private double V;
    private int W;
    private long X;
    private long Y;
    private static final long ab;
    private static final Map ob;
    private static final long tb;

    public Framerate() {
        long l = ab ^ 0x39E31F84A33DL;
        long l2 = l ^ 0x2E6197F73D8CL;
        super("Framerate", l2, "Graphs your framerate");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void K(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            l = ab ^ l;
            this.Y = System.nanoTime() - this.X;
            CallSite callSite = ZkmStringPool.a("r", (long)5829453786871299538L, (long)l);
            
            this.X = System.nanoTime();
            this.V += (double)(tb / this.Y);
            ++this.W;
            if (callSite == null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)5847463812501310126L, (long)l) == false ? 1 : 0) != 0, (long)5906999647641949048L, (long)l);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        long l;
        long l2;
        block5: {
            l2 = ab ^ 0x6C3AFD76DCDBL;
            l = l2 ^ 0xB47853C4317L;
            CallSite callSite = ZkmStringPool.a("r", (long)5025262040844658825L, (long)l2);
            
            if (callSite != null) return;
        
            if (clientComponent5.a(new Object[0]) != NCPGrimMode4.Grim) break block5;
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = this.V / (double)this.W;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4966672963706949672L, (long)l2);
        this.V = 0.0;
        this.W = 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        ab = 83622893296805L;
        ob = new HashMap(13);
        long l = ab ^ 0x396632FDFB40L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 7484764643640326949L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                tb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                U = new Framerate();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String d(byte[] byArray) {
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

