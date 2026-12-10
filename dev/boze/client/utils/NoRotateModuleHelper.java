/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class NoRotateModuleHelper {
    public static boolean a;
    public static final Set b;
    private static final long d;
    private static final Map g;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(Object[] objectArray) {
        Module module = (Module)objectArray[0];
        long l = (Long)objectArray[1];
        l = d ^ l;
        try {
            if (module == null) return false;
        }
        catch (RuntimeException runtimeException) {
            try {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7554731909508456139L, (long)l);
            }
            catch (RuntimeException runtimeException2) {
                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-7554731909508456139L, (long)l);
            }
        }
        if (!b.contains(module.c)) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(Object[] objectArray) {
        String string;
        boolean bl;
        boolean bl2;
        Module module;
        block5: {
            module = (Module)objectArray[0];
            bl2 = (Boolean)objectArray[1];
            bl = (Boolean)objectArray[2];
            long l = (Long)objectArray[3];
            string = (String)objectArray[4];
            long l2 = (l = d ^ l) ^ 0x33363353ACC4L;
            try {
                if (!a) return;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)6743338593394322312L, (long)l);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)6743338593394322312L, (long)l);
                }
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = module;
            if (NoRotateModuleHelper.a(objectArray2)) break block5;
            return;
        }
        boolean bl3 = bl;
        boolean bl4 = bl2;
        String string2 = module.c;
        String string3 = string;
        System.out.println("[Weirdbug] " + string3 + " on " + string2 + ": " + bl4 + " -> " + bl3);
        new RuntimeException("[Weirdbug] " + string + " stack for " + module.c).printStackTrace(System.out);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        block7: {
            boolean bl;
            boolean bl2;
            long l;
            Object object;
            Module module;
            block6: {
                module = (Module)objectArray[0];
                object = objectArray[1];
                l = (Long)objectArray[2];
                bl2 = (Boolean)objectArray[3];
                long l2 = (l = d ^ l) ^ 0x7B1C143CEE78L;
                CallSite callSite = ZkmStringPool.a("r", (long)2106431462604358100L, (long)l);
                try {
                    bl = a;
                    if (callSite == null) break block6;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)2245447467734411572L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)2245447467734411572L, (long)l);
                    }
                }
                {
                    if (!bl) break block7;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = module;
                bl = NoRotateModuleHelper.a(objectArray2);
            }
            if (bl) {
                boolean bl3 = bl2;
                String string = String.valueOf((Object)module.r);
                CallSite callSite = ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[0], (long)2096318553253033098L, (long)l);
                String string2 = module.c;
                String string3 = String.valueOf(object);
                System.out.println("[Weirdbug] Mode switch -> " + string3 + " | " + string2 + " BEFORE: state=" + (boolean)callSite + ", prevState=" + string + ", allowed=" + bl3);
                return;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] objectArray) {
        block7: {
            boolean bl;
            long l;
            Object object;
            Module module;
            block6: {
                module = (Module)objectArray[0];
                object = objectArray[1];
                l = (Long)objectArray[2];
                long l2 = (l = d ^ l) ^ 0x720A39026B82L;
                CallSite callSite = ZkmStringPool.a("r", (long)-7439518498901736402L, (long)l);
                try {
                    bl = a;
                    if (callSite == null) break block6;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7290369550432686898L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-7290369550432686898L, (long)l);
                    }
                }
                {
                    if (!bl) break block7;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = module;
                bl = NoRotateModuleHelper.a(objectArray2);
            }
            if (bl) {
                String string = String.valueOf((Object)module.r);
                CallSite callSite = ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[0], (long)-7427113599496375952L, (long)l);
                String string2 = module.c;
                String string3 = String.valueOf(object);
                System.out.println("[Weirdbug] Mode switch -> " + string3 + " | " + string2 + " AFTER : state=" + (boolean)callSite + ", prevState=" + string);
                return;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        long l;
        block14: {
            long l2;
            block13: {
                String string;
                boolean bl;
                CallSite callSite;
                block11: {
                    block12: {
                        l = (Long)objectArray[0];
                        l2 = (l = d ^ l) ^ 0x65B7D07C477DL;
                        callSite = ZkmStringPool.a("r", (long)-6657849240239931531L, (long)l);
                        try {
                            bl = a;
                            if (callSite == null) break block11;
                            if (bl) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6807063609113995371L, (long)l);
                        }
                        bl = true;
                        break block11;
                    }
                    bl = false;
                }
                try {
                    a = bl;
                    string = a ? "enabled" : "disabled";
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6807063609113995371L, (long)l);
                }
                try {
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l2;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "Weirdbug debug " + string;
                    ChatImpl.c(objectArray2);
                    if (callSite == null) break block13;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6807063609113995371L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-6807063609113995371L, (long)l);
                    }
                }
                {
                    if (!a) break block14;
                }
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l2;
                objectArray3[1] = new Object[0];
                objectArray3[0] = "Tracking setState on: " + String.join((CharSequence)", ", b);
                ChatImpl.c(objectArray3);
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l2;
            objectArray4[1] = new Object[0];
            objectArray4[0] = "See latest.log for stack traces";
            ChatImpl.c(objectArray4);
        }
        try {
            if (ZkmStringPool.a("r", (long)-6833601569423852894L, (long)l) == false) return;
            ZkmStringPool.a("r", (Object)new Module[4], (long)-6669540125789985146L, (long)l);
            return;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6807063609113995371L, (long)l);
        }
    }

    static {
        d = 42699496384121L;
        long l = d ^ 0x788854C38BFBL;
        g = new HashMap(13);
        ZkmStringPool.a("r", (Object)new Module[3], (long)-1451794791531434451L, (long)l);
        a = false;
        b = Set.of("NoRotate", "FastFall", "AutoArmor");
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

