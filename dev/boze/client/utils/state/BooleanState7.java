/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.loader.api.FabricLoader
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.state.LongState20;
import java.lang.invoke.CallSite;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.loader.api.FabricLoader;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class BooleanState7 {
    private static volatile boolean a;
    private static volatile boolean b;
    private static boolean c;
    private static Method d;
    private static Method e;
    private static Method f;
    private static Method g;
    private static Method h;
    private static Method i;
    private static Method j;
    private static Object k;
    private static Object l;
    private static Object m;
    private static Class n;
    private static final long o;
    private static final Map r;

    /*
     * Unable to fully structure code
     */
    public static LongState20 a(Object[] var0) {
        block11: {
            var1_1 = (Integer)var0[0];
            var2_2 = (Long)var0[1];
            v0 = var2_2 = BooleanState7.o ^ var2_2;
            var4_3 = v0 ^ 15268232786491L;
            var6_4 = v0 ^ 46340167843467L;
            var8_5 = ZkmStringPool.a("r", (long)5454894134744917911L, (long)var2_2);
            v1 = FabricLoader.getInstance().isModLoaded("viafabricplus");
            if (var8_5 == false) ** GOTO lbl27
            {
                catch (ReflectiveOperationException v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)5421004785625590807L, (long)var2_2);
                }
            }
            try {
                if (v1) break block11;
                return null;
            }
            catch (ReflectiveOperationException v3) {
                throw ZkmStringPool.a("r", (Object)v3, (long)5421004785625590807L, (long)var2_2);
            }
        }
        try {
            block14: {
                block15: {
                    block12: {
                        block13: {
                            v4 = new Object[1];
                            v4[0] = var4_3;
                            BooleanState7.a(v4);
                            v1 = BooleanState7.b;
lbl27:
                            // 2 sources

                            if (v1) {
                                return null;
                            }
                            var9_6 = BooleanState7.d.invoke(null, new Object[0]);
                            var10_8 = BooleanState7.e.invoke(var9_6, new Object[0]);
                            try {
                                v5 = (Boolean)BooleanState7.g.invoke(var10_8, new Object[]{BooleanState7.k});
                                if (var8_5 == false) break block12;
                                if (v5.booleanValue()) break block13;
                            }
                            catch (ReflectiveOperationException v6) {
                                throw ZkmStringPool.a("r", (Object)v6, (long)5421004785625590807L, (long)var2_2);
                            }
                            return null;
                        }
                        v5 = BooleanState7.f.invoke(var9_6, new Object[0]);
                    }
                    var11_9 = v5;
                    try {
                        v7 = var11_9;
                        if (var8_5 == false) break block14;
                        if (v7 != null) break block15;
                    }
                    catch (ReflectiveOperationException v8) {
                        throw ZkmStringPool.a("r", (Object)v8, (long)5421004785625590807L, (long)var2_2);
                    }
                    return null;
                }
                v9 = new Object[3];
                v9[2] = 0;
                v9[1] = var1_1;
                v9[0] = var11_9;
                v7 = BooleanState7.a(v9);
            }
            var12_10 = v7;
            v10 = new Object[3];
            v10[2] = 1;
            v10[1] = var1_1;
            v10[0] = var11_9;
            var13_11 = BooleanState7.a(v10);
            return new LongState20(var12_10, var13_11);
        }
        catch (LinkageError | ReflectiveOperationException | RuntimeException var9_7) {
            v11 = new Object[2];
            v11[1] = var9_7;
            v11[0] = var6_4;
            BooleanState7.b(v11);
            return null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static synchronized void a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        long l2;
        block10: {
            l2 = (Long)objectArray[0];
            l = (l2 = o ^ l2) ^ 0x58DC75A92D1DL;
            callSite = ZkmStringPool.a("r", (long)6351728768167588865L, (long)l2);
            try {
                bl = a;
                if (callSite == false) break block10;
                if (bl) return;
            }
            catch (ReflectiveOperationException reflectiveOperationException) {
                throw ZkmStringPool.a("r", (Object)reflectiveOperationException, (long)6389822649755828097L, (long)l2);
            }
            bl = b;
        }
        if (bl) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("com.viaversion.viafabricplus.ViaFabricPlus");
            Class<?> clazz2 = Class.forName("com.viaversion.viafabricplus.api.ViaFabricPlusBase");
            Class<?> clazz3 = Class.forName("com.viaversion.viaversion.api.protocol.version.ProtocolVersion");
            Class<?> clazz4 = Class.forName("com.viaversion.viaversion.api.protocol.packet.PacketWrapper");
            Class<?> clazz5 = Class.forName("com.viaversion.viaversion.api.protocol.packet.PacketType");
            Class<?> clazz6 = Class.forName("com.viaversion.viaversion.api.connection.UserConnection");
            Class<?> clazz7 = Class.forName("com.viaversion.viaversion.api.type.Type");
            Class<?> clazz8 = Class.forName("com.viaversion.viaversion.api.type.Types");
            Class<?> clazz9 = Class.forName("com.viaversion.viaversion.protocols.v1_21_4to1_21_5.packet.ServerboundPackets1_21_5");
            n = Class.forName("com.viaversion.viaversion.protocols.v1_21_5to1_21_6.Protocol1_21_5To1_21_6");
            d = clazz.getMethod("getImpl", new Class[0]);
            e = clazz2.getMethod("getTargetVersion", new Class[0]);
            f = clazz2.getMethod("getPlayNetworkUserConnection", new Class[0]);
            g = clazz3.getMethod("olderThanOrEqualTo", clazz3);
            h = clazz4.getMethod("create", clazz5, clazz6);
            i = clazz4.getMethod("write", clazz7, Object.class);
            j = clazz4.getMethod("scheduleSendToServer", Class.class);
            k = clazz3.getField("v1_21_5").get(null);
            m = clazz8.getField("VAR_INT").get(null);
            Field field = clazz9.getField("PLAYER_COMMAND");
            BooleanState7.l = field.get(null);
            a = true;
            return;
        }
        catch (LinkageError | ReflectiveOperationException | RuntimeException throwable) {
            Throwable throwable2;
            block11: {
                try {
                    b = true;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = throwable;
                    objectArray2[0] = l;
                    BooleanState7.b(objectArray2);
                    throwable2 = throwable;
                    if (callSite == false) break block11;
                }
                catch (ReflectiveOperationException reflectiveOperationException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)reflectiveOperationException, (long)6389822649755828097L, (long)l2);
                    }
                    catch (ReflectiveOperationException reflectiveOperationException2) {
                        throw ZkmStringPool.a("r", (Object)reflectiveOperationException2, (long)6389822649755828097L, (long)l2);
                    }
                }
                {
                    if (!(throwable2 instanceof ReflectiveOperationException)) return;
                }
                throwable2 = throwable;
            }
            ReflectiveOperationException reflectiveOperationException = (ReflectiveOperationException)throwable2;
            throw reflectiveOperationException;
        }
    }

    private static Object a(Object[] objectArray) {
        Object object = objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        Object object2 = h.invoke(null, l, object);
        i.invoke(object2, m, n);
        i.invoke(object2, m, n2);
        i.invoke(object2, m, 0);
        return object2;
    }

    public static boolean a(Object[] objectArray) {
        Object object = objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = o ^ l) ^ 0x7472B34D6A0L;
        try {
            j.invoke(object, n);
            return true;
        }
        catch (LinkageError | ReflectiveOperationException | RuntimeException throwable) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = throwable;
            objectArray2[0] = l2;
            BooleanState7.b(objectArray2);
            return false;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static synchronized void b(Object[] var0) {
        block13: {
            block12: {
                var2_1 = (Long)var0[0];
                var1_2 = (Throwable)var0[1];
                var2_1 = BooleanState7.o ^ var2_1;
                var4_3 = ZkmStringPool.a("r", (long)1483364807526283441L, (long)var2_1);
                try {
                    v0 = BooleanState7.c;
                    if (var4_3 == false) break block12;
                    if (v0) {
                        return;
                    }
                }
                catch (RuntimeException v1) {
                    throw ZkmStringPool.a("r", (Object)v1, (long)1449334583208817457L, (long)var2_1);
                }
                try {
                    BooleanState7.c = true;
                    v0 = var1_2 instanceof InvocationTargetException;
                }
                catch (RuntimeException v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)1449334583208817457L, (long)var2_1);
                }
            }
            if (v0) {
                var6_4 = (InvocationTargetException)var1_2;
                try {
                    v3 = var6_4.getCause();
                    if (var4_3 == false) break block13;
                }
                catch (RuntimeException v4) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v4, (long)1449334583208817457L, (long)var2_1);
                    }
                    catch (RuntimeException v5) {
                        throw ZkmStringPool.a("r", (Object)v5, (long)1449334583208817457L, (long)var2_1);
                    }
                }
                {
                    if (v3 == null) ** break block14
                }
                v3 = var6_4.getCause();
            } else {
                v3 = var1_2;
            }
        }
        var5_5 = v3;
        Bootstrap.a.warn("ViaFabricPlus sneak compatibility failed; using native 26.1.2 input packets", var5_5);
    }

    static {
        o = 139758051287469L;
        r = new HashMap(13);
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

