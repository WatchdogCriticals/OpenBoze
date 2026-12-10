/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.utils.ClientHelper5;
import dev.boze.client.utils.ModuleHelper4;
import java.util.HashMap;
import java.util.Map;

public class LongState7 {
    private static final long a = 79244566764551L;
    private static final Map d = new HashMap(13);

    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = l2 ^ 0x535CF7C7E112L;
        long l4 = l2 ^ 0x1CFAE756557AL;
        long l5 = l2 ^ 0x159595655DACL;
        Bootstrap.a.info("Initializing Boze renders");
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        EspPipelineHelper.b(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        ClientHelper5.a(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        ModuleHelper4.a(objectArray4);
        Bootstrap.a.info("Initialized Boze renders");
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

