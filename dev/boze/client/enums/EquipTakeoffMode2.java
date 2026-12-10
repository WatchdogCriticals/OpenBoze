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

public final class EquipTakeoffMode2
extends Enum {
    public static final EquipTakeoffMode2 None;
    public static final EquipTakeoffMode2 Equip;
    public static final EquipTakeoffMode2 Takeoff;
    public static final EquipTakeoffMode2 Glide;
    public static final EquipTakeoffMode2 Chest;
    public static final EquipTakeoffMode2 Done;
    private static final EquipTakeoffMode2[] a;
    private static final long b;
    private static final long c;

    public static EquipTakeoffMode2[] values() {
        return (EquipTakeoffMode2[])a.clone();
    }

    public static EquipTakeoffMode2 valueOf(String string) {
        return Enum.valueOf(EquipTakeoffMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EquipTakeoffMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static EquipTakeoffMode2[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        EquipTakeoffMode2[] equipTakeoffMode2Array = new EquipTakeoffMode2[(int)c];
        equipTakeoffMode2Array[0] = None;
        equipTakeoffMode2Array[1] = Equip;
        equipTakeoffMode2Array[2] = Takeoff;
        equipTakeoffMode2Array[3] = Glide;
        equipTakeoffMode2Array[4] = Chest;
        equipTakeoffMode2Array[5] = Done;
        return equipTakeoffMode2Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 89095214875260L;
        long l = b ^ 0x8AFD0D3802AL;
        long l2 = l ^ 0x52EAB780C90CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l3 = -4179988935575570609L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                c = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                None = new EquipTakeoffMode2("None", 0);
                Equip = new EquipTakeoffMode2("Equip", 1);
                Takeoff = new EquipTakeoffMode2("Takeoff", 2);
                Glide = new EquipTakeoffMode2("Glide", 3);
                Chest = new EquipTakeoffMode2("Chest", 4);
                Done = new EquipTakeoffMode2("Done", 5);
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                a = ZkmStringPool.a("r", (Object)objectArray, (long)-4152937060049933236L, (long)l);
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

