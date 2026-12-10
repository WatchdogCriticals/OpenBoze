/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import java.util.UUID;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class UuidHelper2 {
    private static final UuidHelper2 a = new UuidHelper2();
    private String b;
    private UUID c;

    public static UuidHelper2 a(Object[] objectArray) {
        String string = (String)objectArray[0];
        UUID uUID = (UUID)objectArray[1];
        UuidHelper2.a.b = string;
        UuidHelper2.a.c = uUID;
        return a;
    }

    public String a(Object[] objectArray) {
        return this.b;
    }

    public UUID a(Object[] objectArray) {
        return this.c;
    }
}

