/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.offline;

import java.io.InputStream;

public final class FontFallback {
    public static final byte[] TTF = FontFallback.load();

    private FontFallback() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static byte[] load() {
        try {
            byte[] byArray;
            try (InputStream inputStream = FontFallback.class.getResourceAsStream("/assets/boze/fonts/icons.ttf");){
                if (inputStream == null) return new byte[0];
                byArray = inputStream.readAllBytes();
            }
            return byArray;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return new byte[0];
    }
}

