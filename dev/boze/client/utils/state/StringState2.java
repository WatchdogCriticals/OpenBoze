/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class StringState2 {
    private static final StringState2 a = new StringState2();
    private String b;

    public static StringState2 a(Object[] objectArray) {
        String string = (String)objectArray[0];
        StringState2.a.b = string;
        return a;
    }

    public String a(Object[] objectArray) {
        return this.b;
    }
}

