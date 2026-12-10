/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public final class SwordAxeMode5
extends Enum {
    public static final SwordAxeMode5 Off;
    public static final SwordAxeMode5 Sword;
    public static final SwordAxeMode5 Axe;
    public static final SwordAxeMode5 Mace;
    public static final SwordAxeMode5 Trident;
    public static final SwordAxeMode5 Any;
    private static final SwordAxeMode5[] a;
    private static final long b;
    private static final long c;

    public static SwordAxeMode5[] values() {
        return (SwordAxeMode5[])a.clone();
    }

    public static SwordAxeMode5 valueOf(String string) {
        return Enum.valueOf(SwordAxeMode5.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SwordAxeMode5() {
        void var2_-1;
        void var1_-1;
    }

    private static SwordAxeMode5[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        SwordAxeMode5[] swordAxeMode5Array = new SwordAxeMode5[(int)c];
        swordAxeMode5Array[0] = Off;
        swordAxeMode5Array[1] = Sword;
        swordAxeMode5Array[2] = Axe;
        swordAxeMode5Array[3] = Mace;
        swordAxeMode5Array[4] = Trident;
        swordAxeMode5Array[5] = Any;
        return swordAxeMode5Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 68365568295553L;
        long l = b ^ 0x3860D87CC97FL;
        long l2 = l ^ 0x2D4CA894EFF8L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l3 = -5666309296714645054L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                c = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                Off = new SwordAxeMode5("Off", 0);
                Sword = new SwordAxeMode5("Sword", 1);
                Axe = new SwordAxeMode5("Axe", 2);
                Mace = new SwordAxeMode5("Mace", 3);
                Trident = new SwordAxeMode5("Trident", 4);
                Any = new SwordAxeMode5("Any", 5);
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                a = ZkmStringPool.a("r", (Object)objectArray, (long)938655591523541502L, (long)l);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

