/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class StringState12 {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public boolean f;
    private static final long g = 138781308433185L;

    public StringState12() {
    }

    public StringState12(String string, String string2, String string3, String string4) {
        this.a = string;
        this.b = string2;
        this.c = string3;
        this.d = string4;
    }

    public boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = g ^ l;
        
        bl = this.a != null;
    
        return bl;
    }

    public static StringState12 a(Object[] objectArray) {
        String string = (String)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        StringState12 stringState12 = new StringState12();
        stringState12.e = string;
        stringState12.f = bl;
        return stringState12;
    }
}

