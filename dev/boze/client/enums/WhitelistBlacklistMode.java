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

public final class WhitelistBlacklistMode
extends Enum {
    public static final WhitelistBlacklistMode Off;
    public static final WhitelistBlacklistMode Whitelist;
    public static final WhitelistBlacklistMode Blacklist;
    public static final WhitelistBlacklistMode CropFarmer;
    public static final WhitelistBlacklistMode Bed;
    public static final WhitelistBlacklistMode Vein;
    private static final WhitelistBlacklistMode[] a;
    private static final long b;
    private static final long c;

    public static WhitelistBlacklistMode[] values() {
        return (WhitelistBlacklistMode[])a.clone();
    }

    public static WhitelistBlacklistMode valueOf(String string) {
        return Enum.valueOf(WhitelistBlacklistMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private WhitelistBlacklistMode() {
        void var2_-1;
        void var1_-1;
    }

    private static WhitelistBlacklistMode[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        WhitelistBlacklistMode[] whitelistBlacklistModeArray = new WhitelistBlacklistMode[(int)c];
        whitelistBlacklistModeArray[0] = Off;
        whitelistBlacklistModeArray[1] = Whitelist;
        whitelistBlacklistModeArray[2] = Blacklist;
        whitelistBlacklistModeArray[3] = CropFarmer;
        whitelistBlacklistModeArray[4] = Bed;
        whitelistBlacklistModeArray[5] = Vein;
        return whitelistBlacklistModeArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 89379388967141L;
        long l = b ^ 0x694027E8DAFAL;
        long l2 = l ^ 0x643BC4320E5DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l3 = 3451310297487310384L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                c = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                Off = new WhitelistBlacklistMode("Off", 0);
                Whitelist = new WhitelistBlacklistMode("Whitelist", 1);
                Blacklist = new WhitelistBlacklistMode("Blacklist", 2);
                CropFarmer = new WhitelistBlacklistMode("CropFarmer", 3);
                Bed = new WhitelistBlacklistMode("Bed", 4);
                Vein = new WhitelistBlacklistMode("Vein", 5);
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                a = ZkmStringPool.a("r", (Object)objectArray, (long)1546817891764680522L, (long)l);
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

