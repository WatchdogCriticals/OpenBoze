/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.data.CollectionHolder;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class ClientHelper15 {
    private static final long a = 105993664336179L;
    private static final long b;

    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        InputStream inputStream = (InputStream)objectArray[1];
        File file = (File)objectArray[2];
        long l2 = l = a ^ l;
        long l3 = l2 ^ 0x289EC2D8443AL;
        long l4 = l2 ^ 0x64F94043ABF4L;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = fileOutputStream;
            objectArray2[1] = l3;
            objectArray2[0] = inputStream;
            ClientHelper15.b(objectArray2);
            inputStream.close();
            ((OutputStream)fileOutputStream).close();
        }
        catch (IOException iOException) {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l4;
            objectArray3[0] = iOException;
            CollectionHolder.a(objectArray3);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void b(Object[] objectArray) {
        InputStream inputStream = (InputStream)objectArray[0];
        long l = (Long)objectArray[1];
        OutputStream outputStream = (OutputStream)objectArray[2];
        long l2 = (l = a ^ l) ^ 0x2C01102DFEFDL;
        byte[] byArray = new byte[(int)b];
        CallSite callSite = ZkmStringPool.a("r", (long)-1508495003013789432L, (long)l);
        try {
            int n;
            while ((n = inputStream.read(byArray)) != -1) {
                try {
                    outputStream.write(byArray, 0, n);
                    if (callSite != null) return;
                }
                catch (IOException iOException) {
                    throw ZkmStringPool.a("r", (Object)iOException, (long)-1669461129689990196L, (long)l);
                    return;
                }
            }
        }
        catch (IOException iOException) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = iOException;
            CollectionHolder.a(objectArray2);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x6103AB3F2CE0L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -8459839026516429375L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

