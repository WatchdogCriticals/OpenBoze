/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent79;
import java.util.HashMap;
import java.util.Map;

public class StringState9 {
    public final String a;
    public final ClientComponent79 b;
    public float c;
    public float d;
    private static final long f = 60776616061801L;
    private static final Map i;

    public StringState9(ClientComponent79 clientComponent79, float f, long l, float f2) {
        this("_default", clientComponent79, f, f2);
    }

    public StringState9(String string, ClientComponent79 clientComponent79, float f, float f2) {
        this.a = string;
        this.b = clientComponent79;
        this.c = f;
        this.d = f2;
    }

    public StringState9 a(Object[] objectArray) {
        return new StringState9(this.a, this.b, this.c, this.d);
    }

    public StringState9 b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = f ^ l) ^ 0x112CDB808A61L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = d;
        objectArray2[0] = l2;
        return new StringState9(this.a + "_brighter_" + d, this.b.a(objectArray2), this.c, this.d);
    }

    public StringState9 c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = f ^ l) ^ 0x2B89251EA005L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = d;
        objectArray2[0] = l2;
        return new StringState9(this.a + "_darker_" + d, this.b.b(objectArray2), this.c, this.d);
    }

    public Object clone() {
        return this.a(new Object[0]);
    }

    static {
        long l = f ^ 0x77309B36F624L;
        i = new HashMap(13);
        ZkmStringPool.a("r", (Object)new String[5], (long)-7430952132380226814L, (long)l);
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

