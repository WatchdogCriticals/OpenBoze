/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class WinFileHelper {
    private static final long a = 106337979713536L;
    private static final Map d = new HashMap(13);

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] var0) {
        block15: {
            var2_1 = (Long)var0[0];
            var1_2 = (File)var0[1];
            var2_1 = WinFileHelper.a ^ var2_1;
            var4_3 = ZkmStringPool.a("r", (long)-8953870028374669846L, (long)var2_1);
            var5_4 = System.getProperty("os.name").toLowerCase(Locale.ROOT);
            v0 = var5_4.contains("win");
            if (var4_3 != false) ** GOTO lbl31
            {
                catch (Exception v1) {
                    throw ZkmStringPool.a("r", (Object)v1, (long)-9085154038041555145L, (long)var2_1);
                }
            }
            if (v0) {
                break block15;
            }
            ** GOTO lbl25
        }
        Runtime.getRuntime().exec("explorer " + var1_2.getAbsolutePath());
        return;
        catch (Exception v2) {
            try {
                throw ZkmStringPool.a("r", (Object)v2, (long)-9085154038041555145L, (long)var2_1);
lbl25:
                // 1 sources

                v0 = var5_4.contains("mac");
                ** GOTO lbl31
            }
            catch (Exception v3) {
                try {
                    throw ZkmStringPool.a("r", (Object)v3, (long)-9085154038041555145L, (long)var2_1);
lbl31:
                    // 3 sources

                    if (!v0) ** GOTO lbl39
                    {
                        catch (Exception v4) {
                            throw ZkmStringPool.a("r", (Object)v4, (long)-9085154038041555145L, (long)var2_1);
                        }
                    }
                    try {
                        Runtime.getRuntime().exec("open " + var1_2.getAbsolutePath());
                        if (var4_3 == false) return;
lbl39:
                        // 2 sources

                        Runtime.getRuntime().exec("xdg-open " + var1_2.getAbsolutePath());
                        return;
                    }
                    catch (Exception v5) {
                        throw ZkmStringPool.a("r", (Object)v5, (long)-9085154038041555145L, (long)var2_1);
                    }
                }
                catch (Exception var5_5) {
                    // empty catch block
                }
            }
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

