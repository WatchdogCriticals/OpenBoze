/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 */
package dev.boze.client.utils.state;

import dev.boze.api.Globals;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.GETFileHelper;
import java.lang.invoke.CallSite;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

public class LongState4 {
    private static final long a = 23501036312337L;
    private static final Map d = new HashMap(13);

    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = a ^ l) ^ 0x247E68E4FFF2L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = GETFileHelper.g;
        objectArray2[1] = l2;
        objectArray2[0] = "addonDir";
        LongState4.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        block6: {
            boolean bl;
            block5: {
                long l = (Long)objectArray[0];
                l = a ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8403353729144904989L, (long)l);
                
                bl = BaritoneBlockHelper.a();
                if (callSite != null) break block5;
            
                {
                    if (!bl) break block6;
                }
                BaritoneBlockHelper.Z(false);
                bl = false;
            }
            BaritoneBlockHelper.aa(bl);
        }
    }

    private static void c(Object[] objectArray) {
        String string = (String)objectArray[0];
        ((Long)objectArray[1]).longValue();
        Object object = objectArray[2];
        try {
            Field field = Globals.class.getDeclaredField(string);
            field.setAccessible(true);
            field.set(null, object);
        }
        catch (IllegalAccessException | NoSuchFieldException reflectiveOperationException) {
            Bootstrap.a.error("Failed to initialize Boze globals, exiting");
            Minecraft.getInstance().exitWorldAndClose();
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

