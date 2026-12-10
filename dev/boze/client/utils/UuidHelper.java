/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import java.util.UUID;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class UuidHelper {
    private static final UuidHelper a = new UuidHelper();
    private String b;
    private UUID c;

    public static UuidHelper a(Object[] objectArray) {
        String string = (String)objectArray[0];
        UUID uUID = (UUID)objectArray[1];
        UuidHelper.a.b = string;
        UuidHelper.a.c = uUID;
        return a;
    }

    public String a(Object[] objectArray) {
        return this.b;
    }

    public UUID a(Object[] objectArray) {
        return this.c;
    }
}

