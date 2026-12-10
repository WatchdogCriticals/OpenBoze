/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.io.File;

public class FileHelper3 {
    private static final long a = 110856556610933L;

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static File a(Object[] objectArray) {
        long l;
        String string;
        String string2;
        File file;
        block12: {
            file = (File)objectArray[0];
            string2 = (String)objectArray[1];
            string = (String)objectArray[2];
            l = (Long)objectArray[3];
            l = a ^ l;
            if (file == null) return null;
            {
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-9207428368347403020L, (long)l);
                }
            }
            if (string2 == null) return null;
            try {
                if (!string2.isEmpty()) break block12;
                return null;
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-9207428368347403020L, (long)l);
                }
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)-9207428368347403020L, (long)l);
            }
        }
        File file2 = new File(file, string2 + string);
        String string3 = file.getCanonicalPath() + File.separator;
        {
            catch (Exception exception) {
                return null;
            }
        }
        try {
            if (!file2.getCanonicalPath().startsWith(string3)) return null;
            File file3 = file2;
            return file3;
        }
        catch (Exception exception) {
            throw ZkmStringPool.a("r", (Object)exception, (long)-9207428368347403020L, (long)l);
        }
    }
}

