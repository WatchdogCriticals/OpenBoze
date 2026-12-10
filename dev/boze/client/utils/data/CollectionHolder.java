/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.loader.impl.util.log.Log
 *  net.fabricmc.loader.impl.util.log.LogCategory
 */
package dev.boze.client.utils.data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.loader.impl.util.log.Log;
import net.fabricmc.loader.impl.util.log.LogCategory;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class CollectionHolder {
    private static List a;
    private static final Map e;

    public static void a(Object[] objectArray) {
        Exception exception = (Exception)objectArray[0];
        ((Long)objectArray[1]).longValue();
        Log.error((LogCategory)LogCategory.LOG, (String)"Non-Fatal Error in mod Boze: ", (Throwable)exception);
        a.add(exception);
    }

    public static String a(Object[] objectArray) {
        String string = (String)objectArray[0];
        ((Long)objectArray[1]).longValue();
        Exception exception = (Exception)objectArray[2];
        return "Fatal Error in mod Boze: " + string + "\nPlease open a ticket and report this to the developers.\n";
    }

    static {
        e = new HashMap(13);
        a = new ArrayList();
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

