/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.gui.components.ClientComponent11;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BooleanState2 {
    public static final BooleanState2 a = new BooleanState2();
    private ClientComponent11 b;
    private boolean c = false;
    public boolean d = false;

    public static BooleanState2 a(Object[] objectArray) {
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[0];
        BooleanState2.a.b = clientComponent11;
        BooleanState2.a.c = false;
        BooleanState2.a.d = false;
        return a;
    }

    public void a(Object[] objectArray) {
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[0];
        this.b = clientComponent11;
        this.c = true;
    }

    public ClientComponent11 a(Object[] objectArray) {
        return this.b;
    }

    public boolean a(Object[] objectArray) {
        return this.c;
    }
}

