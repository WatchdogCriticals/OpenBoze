/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.item.enchantment.Enchantments
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantments;

public final class ProtBlastMode
extends Enum {
    public static final ProtBlastMode Prot;
    public static final ProtBlastMode Blast;
    public static final ProtBlastMode Fire;
    public static final ProtBlastMode Proj;
    public final ResourceKey a;
    private static final ProtBlastMode[] b;

    public static ProtBlastMode[] values() {
        return (ProtBlastMode[])b.clone();
    }

    public static ProtBlastMode valueOf(String string) {
        return Enum.valueOf(ProtBlastMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ProtBlastMode() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.a = var3_2;
    }

    private static ProtBlastMode[] a(Object[] objectArray) {
        return new ProtBlastMode[]{Prot, Blast, Fire, Proj};
    }

    static {
        long l = 0x7C6822D80D7EL ^ 0x2932997D1414L;
        Prot = new ProtBlastMode("Prot", 0, Enchantments.PROTECTION);
        Blast = new ProtBlastMode("Blast", 1, Enchantments.BLAST_PROTECTION);
        Fire = new ProtBlastMode("Fire", 2, Enchantments.FIRE_PROTECTION);
        Proj = new ProtBlastMode("Proj", 3, Enchantments.PROJECTILE_PROTECTION);
        b = ZkmStringPool.a("r", (Object)new Object[0], (long)2138673961627063503L, (long)l);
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

