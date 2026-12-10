/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  com.mojang.blaze3d.buffers.Std140SizeCalculator
 *  net.minecraft.client.renderer.DynamicUniformStorage
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 */
package dev.boze.client.renderer;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import dev.boze.client.renderer.DynamicUniformImpl3;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.DynamicUniformStorage;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiUniformHelper {
    private static final int a;
    private static final DynamicUniformStorage b;

    public static void a(Object[] objectArray) {
        b.endFrame();
    }

    public static GpuBufferSlice a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        int n2 = (Integer)objectArray[2];
        float f2 = ((Float)objectArray[3]).floatValue();
        float f3 = ((Float)objectArray[4]).floatValue();
        float f4 = ((Float)objectArray[5]).floatValue();
        float f5 = ((Float)objectArray[6]).floatValue();
        float f6 = ((Float)objectArray[7]).floatValue();
        return b.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl3(n, f, n2, f2, f3, f4, f5, f6));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = 0xC1E88BB958EL ^ 0x270212F2051AL;
        String string = "Boze GUI UBO";
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -3565356820253553928L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new Std140SizeCalculator().putInt().putInt().putInt().putFloat().putVec4().get();
                b = new DynamicUniformStorage(string, a, (int)l3);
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

