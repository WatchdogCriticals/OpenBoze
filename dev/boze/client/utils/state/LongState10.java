/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.resources.Identifier
 *  net.minecraft.server.packs.resources.Resource
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.TextComponent2;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class LongState10 {
    public static TextComponent2 a;
    private static final long b;
    private static final Map e;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void a(Object[] var0) {
        block9: {
            var1_1 = (Long)var0[0];
            var3_2 = (var1_1 = LongState10.b ^ var1_1) ^ 6153494450893L;
            var5_3 = ZkmStringPool.a("r", (long)-5772977853641043757L, (long)var1_1);
            try {
                if (LongState10.a != null) {
                    return;
                }
            }
            catch (IOException v0) {
                throw ZkmStringPool.a("r", (Object)v0, (long)-5796415540482560723L, (long)var1_1);
            }
            var6_4 = Minecraft.getInstance().getResourceManager().getResource(Identifier.fromNamespaceAndPath((String)"boze", (String)"fonts/icons.ttf"));
            v1 /* !! */  = var6_4;
            if (var5_3 != null) ** GOTO lbl28
            {
                catch (IOException v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)-5796415540482560723L, (long)var1_1);
                }
            }
            try {
                if (!v1 /* !! */ .isEmpty()) break block9;
                Bootstrap.a.error("Fonts file missing");
                return;
            }
            catch (IOException v3) {
                throw ZkmStringPool.a("r", (Object)v3, (long)-5796415540482560723L, (long)var1_1);
            }
        }
        try {
            v1 /* !! */  = var6_4.get();
lbl28:
            // 2 sources

            var7_5 = ((Resource)v1 /* !! */ ).open();
            LongState10.a = new TextComponent2(var3_2, var7_5);
        }
        catch (IOException var7_6) {
            Bootstrap.a.error("Failed to load icons font");
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        TextComponent2 textComponent2;
        long l;
        double d;
        block5: {
            block6: {
                d = (Double)objectArray[0];
                long l2 = (Long)objectArray[1];
                long l3 = l2 = b ^ l2;
                long l4 = l3 ^ 0x179011D27AB4L;
                l = l3 ^ 0x3B2BD8846F13L;
                CallSite callSite = ZkmStringPool.a("r", (long)-431751696203446989L, (long)l2);
                
                textComponent2 = a;
                if (callSite != null) break block5;
            
                {
                    if (textComponent2 != null) break block6;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                LongState10.a(objectArray2);
            }
            textComponent2 = a;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = d;
        textComponent2.k(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] objectArray) {
        TextComponent2 textComponent2;
        long l;
        double d;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                d = (Double)objectArray[1];
                long l3 = l2 = b ^ l2;
                long l4 = l3 ^ 0xCDFE08F9757L;
                l = l3 ^ 0x329BCA92E6B3L;
                CallSite callSite = ZkmStringPool.a("r", (long)1720664578679040208L, (long)l2);
                
                textComponent2 = a;
                if (callSite != null) break block5;
            
                {
                    if (textComponent2 != null) break block6;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                LongState10.a(objectArray2);
            }
            textComponent2 = a;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l;
        objectArray3[1] = true;
        objectArray3[0] = d;
        textComponent2.j(objectArray3);
    }

    public static void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = b ^ l) ^ 0x673B8755166DL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        a.n(objectArray2);
    }

    public static double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = b ^ l) ^ 0x2638E100536EL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return a.h(objectArray2);
    }

    static {
        b = 79938816978772L;
        e = new HashMap(13);
        a = null;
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

