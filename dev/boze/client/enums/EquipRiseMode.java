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

public final class EquipRiseMode
extends Enum {
    public static final EquipRiseMode Equip;
    public static final EquipRiseMode Rise;
    public static final EquipRiseMode Acquire;
    public static final EquipRiseMode Dive;
    public static final EquipRiseMode Attack;
    public static final EquipRiseMode SwapOn;
    private static final EquipRiseMode[] a;
    private static final long c;
    private static final long d;

    public static EquipRiseMode[] values() {
        return (EquipRiseMode[])a.clone();
    }

    public static EquipRiseMode valueOf(String string) {
        return Enum.valueOf(EquipRiseMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EquipRiseMode() {
        void var2_-1;
        void var1_-1;
    }

    private static EquipRiseMode[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        EquipRiseMode[] equipRiseModeArray = new EquipRiseMode[(int)d];
        equipRiseModeArray[0] = Equip;
        equipRiseModeArray[1] = Rise;
        equipRiseModeArray[2] = Acquire;
        equipRiseModeArray[3] = Dive;
        equipRiseModeArray[4] = Attack;
        equipRiseModeArray[5] = SwapOn;
        return equipRiseModeArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 93165875089506L;
        long l = c ^ 0x19A1DA656EEDL;
        long l2 = l ^ 0x7175E8155389L;
        if (ZkmStringPool.a("r", (long)-4979382712708581599L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)new String[1], (long)-4970485116695984512L, (long)l);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l3 = 5191061544426421366L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                Equip = new EquipRiseMode("Equip", 0);
                Rise = new EquipRiseMode("Rise", 1);
                Acquire = new EquipRiseMode("Acquire", 2);
                Dive = new EquipRiseMode("Dive", 3);
                Attack = new EquipRiseMode("Attack", 4);
                SwapOn = new EquipRiseMode("SwapOn", 5);
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                a = ZkmStringPool.a("r", (Object)objectArray, (long)-4935610509825490245L, (long)l);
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

