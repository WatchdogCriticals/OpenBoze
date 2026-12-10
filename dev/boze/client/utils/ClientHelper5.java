/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.PrimitiveTopology
 */
package dev.boze.client.utils;

import com.mojang.blaze3d.PrimitiveTopology;
import dev.boze.client.gui.components.ClientComponent63;
import dev.boze.client.utils.ColorHelper;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class ClientHelper5 {
    public static ClientComponent63 a;
    private static final long b;
    private static final long c;

    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = b ^ l;
        long l3 = l2 ^ 0x1D1A49499E0AL;
        long l4 = l2 ^ 0xBBD0E36C108L;
        long l5 = l2 ^ 0x11CFB594ADEAL;
        long l6 = l2 ^ 0x15D5EE62BB05L;
        long l7 = l2 ^ 0x21C441797C54L;
        a = new ClientComponent63(ColorHelper.f, PrimitiveTopology.TRIANGLES, 4, (int)c);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        a.d(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        a.g(objectArray3);
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = -1.0;
        objectArray4[1] = l7;
        objectArray4[0] = -1.0;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = 1.0;
        objectArray5[1] = l7;
        objectArray5[0] = -1.0;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = 1.0;
        objectArray6[1] = l7;
        objectArray6[0] = 1.0;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = -1.0;
        objectArray7[1] = l7;
        objectArray7[0] = 1.0;
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = a.b(objectArray7).a(new Object[0]);
        objectArray8[3] = a.b(objectArray6).a(new Object[0]);
        objectArray8[2] = a.b(objectArray5).a(new Object[0]);
        objectArray8[1] = l4;
        objectArray8[0] = a.b(objectArray4).a(new Object[0]);
        a.b(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l6;
        a.e(objectArray9);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 49102185654994L;
        long l = b ^ 0xD6CF6A745FFL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 4805285230633107567L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                c = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

