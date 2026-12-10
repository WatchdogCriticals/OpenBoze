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

public final class TotemGAppleMode
extends Enum {
    public static final TotemGAppleMode None;
    public static final TotemGAppleMode Totem;
    public static final TotemGAppleMode GApple;
    public static final TotemGAppleMode Crystal;
    public static final TotemGAppleMode Integration;
    public static final TotemGAppleMode Binds;
    private static final TotemGAppleMode[] a;
    private static final long b;
    private static final long c;

    public static TotemGAppleMode[] values() {
        return (TotemGAppleMode[])a.clone();
    }

    public static TotemGAppleMode valueOf(String string) {
        return Enum.valueOf(TotemGAppleMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TotemGAppleMode() {
        void var2_-1;
        void var1_-1;
    }

    private static TotemGAppleMode[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        TotemGAppleMode[] totemGAppleModeArray = new TotemGAppleMode[(int)c];
        totemGAppleModeArray[0] = None;
        totemGAppleModeArray[1] = Totem;
        totemGAppleModeArray[2] = GApple;
        totemGAppleModeArray[3] = Crystal;
        totemGAppleModeArray[4] = Integration;
        totemGAppleModeArray[5] = Binds;
        return totemGAppleModeArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 67722022071252L;
        long l = b ^ 0x359A01DF7057L;
        long l2 = l ^ 0x6FA7878ED863L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l3 = -6403131663550261578L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                c = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                None = new TotemGAppleMode("None", 0);
                Totem = new TotemGAppleMode("Totem", 1);
                GApple = new TotemGAppleMode("GApple", 2);
                Crystal = new TotemGAppleMode("Crystal", 3);
                Integration = new TotemGAppleMode("Integration", 4);
                Binds = new TotemGAppleMode("Binds", 5);
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                a = ZkmStringPool.a("r", (Object)objectArray, (long)-2408156871633082881L, (long)l);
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

