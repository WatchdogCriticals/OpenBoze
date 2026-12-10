/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IColors;
import dev.boze.api.render.ClientColor;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ColorsImpl
implements IColors {
    private static final AtomicInteger a;
    private static final long b;
    private static final Map e;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public ClientColor getColor(String string) {
        String string2;
        long l;
        long l2;
        block9: {
            l2 = b ^ 0x55215DEA82AFL;
            l = l2 ^ 0x2C25E01A8B65L;
            CallSite callSite = ZkmStringPool.a("r", (long)6463928566028647458L, (long)l2);
            try {
                string2 = string;
                if (callSite == null) break block9;
                if (string2 == null) return null;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6375373420532715987L, (long)l2);
            }
            string2 = string;
        }
        try {
            if (string2.isEmpty()) {
                return null;
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6375373420532715987L, (long)l2);
        }
        HashMap hashMap = Colors.x.y;
        synchronized (hashMap) {
            ClientComponent79 clientComponent79 = (ClientComponent79)Colors.x.y.get(string);
            if (clientComponent79 == null) {
                return null;
            }
            return new StringState(string, clientComponent79, l);
        }
    }

    @Override
    public ClientColor staticColor(String string, int n, int n2, int n3) {
        long l = b ^ 0x10D9F042ED3EL;
        long l2 = l ^ 0x317619391150L;
        try {
            if (string == null) {
                throw new IllegalArgumentException("Static color name cannot be null");
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)4028651980359056962L, (long)l);
        }
        IntState5 intState5 = new IntState5(n, n2, n3);
        Object[] objectArray = new Object[3];
        objectArray[2] = intState5;
        objectArray[1] = string;
        objectArray[0] = l2;
        return this.a(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public ClientColor changingColor(String string, boolean bl, boolean bl2, float f, int[] nArray) {
        int[] nArray2;
        CallSite callSite;
        long l;
        long l2;
        long l3;
        block9: {
            long l4 = l3 = b ^ 0x17988D9D3030L;
            l2 = l4 ^ 0x363764E6CC5EL;
            l = l4 ^ 0x7E4BD8E202BAL;
            callSite = ZkmStringPool.a("r", (long)-1501037394137936195L, (long)l3);
            try {
                if (string == null) {
                    throw new IllegalArgumentException("Changing color name cannot be null");
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-1520348737591418036L, (long)l3);
            }
            try {
                nArray2 = nArray;
                if (callSite == null) break block9;
                if (nArray2 == null) throw new IllegalArgumentException("Changing colors require at least two entries");
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-1520348737591418036L, (long)l3);
            }
            nArray2 = nArray;
        }
        try {
            if (nArray2.length < 2) {
                throw new IllegalArgumentException("Changing colors require at least two entries");
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-1520348737591418036L, (long)l3);
        }
        ISO88591CryptoHelper2 iSO88591CryptoHelper2 = new ISO88591CryptoHelper2();
        iSO88591CryptoHelper2.e = bl;
        iSO88591CryptoHelper2.f = bl2;
        iSO88591CryptoHelper2.g = f;
        for (int n : nArray) {
            iSO88591CryptoHelper2.d.add(new IntState5(l, n));
            if (callSite != null) continue;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = iSO88591CryptoHelper2;
        objectArray[1] = string;
        objectArray[0] = l2;
        return this.a(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public ClientColor gradientColor(String string, boolean bl, boolean bl2, float f, float f2, float f3, int[] nArray) {
        int[] nArray2;
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        block9: {
            long l6 = l5 = b ^ 0x6817D1B93984L;
            l4 = l6 ^ 0x3CA68E308473L;
            l3 = l6 ^ 0x6E6556A25026L;
            l2 = l6 ^ 0x49B838C2C5EAL;
            l = l6 ^ 0x1C484C60B0EL;
            callSite = ZkmStringPool.a("r", (long)-2116900740597250295L, (long)l5);
            try {
                if (string == null) {
                    throw new IllegalArgumentException("Gradient color name cannot be null");
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-2066345807966999816L, (long)l5);
            }
            try {
                nArray2 = nArray;
                if (callSite == null) break block9;
                if (nArray2 == null) throw new IllegalArgumentException("Gradient colors require at least two entries");
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-2066345807966999816L, (long)l5);
            }
            nArray2 = nArray;
        }
        try {
            if (nArray2.length < 2) {
                throw new IllegalArgumentException("Gradient colors require at least two entries");
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-2066345807966999816L, (long)l5);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = string;
        String string2 = this.a(objectArray);
        LYr4ZbCryptoHelper lYr4ZbCryptoHelper = new LYr4ZbCryptoHelper(string2);
        lYr4ZbCryptoHelper.g = bl;
        lYr4ZbCryptoHelper.h = bl2;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = Float.valueOf(f);
        lYr4ZbCryptoHelper.i = this.a(objectArray2);
        lYr4ZbCryptoHelper.k = f2;
        lYr4ZbCryptoHelper.l = f3;
        for (int n : nArray) {
            lYr4ZbCryptoHelper.e.add(new IntState5(l, n));
            if (callSite != null) continue;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = lYr4ZbCryptoHelper;
        objectArray3[1] = string2;
        objectArray3[0] = l2;
        return this.a(objectArray3);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public ClientColor registerColor(String string, ClientColor clientColor) {
        long l;
        long l2;
        long l3;
        block13: {
            String string2;
            block12: {
                long l4 = l3 = b ^ 0xD25E0DA6260L;
                l2 = l4 ^ 0x4CED3D7EF7DBL;
                l = l4 ^ 0x74215D2A6BAAL;
                CallSite callSite = ZkmStringPool.a("r", (long)-5081427295116993299L, (long)l3);
                try {
                    string2 = string;
                    if (callSite == null) break block12;
                    if (string2 == null) throw new IllegalArgumentException("Color registration requires a name and color");
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-5136715612371734244L, (long)l3);
                }
                string2 = string;
            }
            if (string2.isEmpty()) throw new IllegalArgumentException("Color registration requires a name and color");
            {
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-5136715612371734244L, (long)l3);
                }
            }
            try {
                if (clientColor != null) break block13;
                throw new IllegalArgumentException("Color registration requires a name and color");
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-5136715612371734244L, (long)l3);
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = clientColor;
        ClientComponent79 clientComponent79 = this.a(objectArray);
        try {
            if (clientComponent79 == null) {
                throw new IllegalArgumentException("Supplied color must unwrap to a BaseColor");
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-5136715612371734244L, (long)l3);
        }
        HashMap hashMap = Colors.x.y;
        synchronized (hashMap) {
            Colors.x.y.put(string, clientComponent79);
            return new StringState(string, clientComponent79, l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ClientColor a(Object[] var1_1) {
        block19: {
            var4_2 = (Long)var1_1[0];
            var2_3 = (String)var1_1[1];
            var3_4 = (ClientComponent79)var1_1[2];
            var6_5 = (var4_2 = ColorsImpl.b ^ var4_2) ^ 40255419197968L;
            var8_6 = ZkmStringPool.a("r", (long)-522008049388380841L, (long)var4_2);
            try {
                v0 = var2_3;
                if (var8_6 == null) break block19;
            }
            catch (IllegalArgumentException v1) {
                try {
                    throw ZkmStringPool.a("r", (Object)v1, (long)-500769408285839194L, (long)var4_2);
                }
                catch (IllegalArgumentException v2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v2, (long)-500769408285839194L, (long)var4_2);
                    }
                    catch (IllegalArgumentException v3) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v3, (long)-500769408285839194L, (long)var4_2);
                        }
                        catch (IllegalArgumentException v4) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v4, (long)-500769408285839194L, (long)var4_2);
                            }
                            catch (IllegalArgumentException v5) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v5, (long)-500769408285839194L, (long)var4_2);
                                }
                                catch (IllegalArgumentException v6) {
                                    throw ZkmStringPool.a("r", (Object)v6, (long)-500769408285839194L, (long)var4_2);
                                }
                            }
                        }
                    }
                }
            }
            {
                if (v0 == null) ** GOTO lbl34
                if (var2_3.isEmpty()) ** GOTO lbl34
            }
            v7 = "_default";
            if (v7.equals(var2_3)) {
lbl34:
                // 3 sources

                v0 = "_default";
            } else {
                v0 = var2_3;
            }
        }
        var9_7 = v0;
        return new StringState(var9_7, var3_4, var6_5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ClientComponent79 a(Object[] objectArray) {
        block6: {
            ClientColor clientColor;
            block5: {
                ClientColor clientColor2 = (ClientColor)objectArray[0];
                long l = (Long)objectArray[1];
                l = b ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-7992741350018583422L, (long)l);
                try {
                    clientColor = clientColor2;
                    if (callSite == null) break block5;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-8009220347081385613L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-8009220347081385613L, (long)l);
                    }
                }
                {
                    if (!(clientColor instanceof StringState)) break block6;
                }
                clientColor = clientColor2;
            }
            StringState stringState = (StringState)clientColor;
            return stringState.a(new Object[0]);
        }
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private float a(Object[] objectArray) {
        float f;
        float f2;
        block5: {
            float f3 = ((Float)objectArray[0]).floatValue();
            long l = (Long)objectArray[1];
            l = b ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)7858028925986736283L, (long)l);
            try {
                f2 = f3;
                f = 1.0f;
                if (callSite == null) return f2 / f;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)7836491213445129578L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)7836491213445129578L, (long)l);
                }
            }
            if (!(f2 <= f)) break block5;
            return f3;
        }
        f2 = f3 %= 360.0f;
        f = 360.0f;
        return f2 / f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Object[] var1_1) {
        block12: {
            var4_2 = (String)var1_1[0];
            var2_3 = (Long)var1_1[1];
            var2_3 = ColorsImpl.b ^ var2_3;
            var5_4 = ZkmStringPool.a("r", (long)-5091317800732074802L, (long)var2_3);
            try {
                v0 = var4_2;
                if (var5_4 == null) return v0;
            }
            catch (IllegalArgumentException v1) {
                try {
                    throw ZkmStringPool.a("r", (Object)v1, (long)-5146033280955502273L, (long)var2_3);
                }
                catch (IllegalArgumentException v2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v2, (long)-5146033280955502273L, (long)var2_3);
                    }
                    catch (IllegalArgumentException v3) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v3, (long)-5146033280955502273L, (long)var2_3);
                        }
                        catch (IllegalArgumentException v4) {
                            throw ZkmStringPool.a("r", (Object)v4, (long)-5146033280955502273L, (long)var2_3);
                        }
                    }
                }
            }
            {
                if (v0 == null) break block12;
                ** if (var4_2.isEmpty()) goto lbl24
            }
lbl23:
            // 1 sources

            return var4_2;
        }
        v0 = "api_gradient_" + ColorsImpl.a.incrementAndGet();
        return v0;
    }

    static {
        b = 136579515277236L;
        e = new HashMap(13);
        a = new AtomicInteger();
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

