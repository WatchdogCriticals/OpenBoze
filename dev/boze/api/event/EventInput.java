/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.event;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;

public class EventInput {
    private static final EventInput INSTANCE;
    public boolean forward;
    public boolean backward;
    public boolean left;
    public boolean right;
    public boolean jumping;
    public boolean sneaking;
    private static final long a;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static EventInput get(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        EventInput eventInput;
        block5: {
            long l = a ^ 0x1BBF5C2FDC9AL;
            EventInput.INSTANCE.forward = bl;
            EventInput.INSTANCE.backward = bl2;
            EventInput.INSTANCE.left = bl3;
            EventInput.INSTANCE.right = bl4;
            EventInput.INSTANCE.jumping = bl5;
            EventInput.INSTANCE.sneaking = bl6;
            CallSite callSite = ZkmStringPool.a("r", (long)1369389336261892350L, (long)l);
            
            eventInput = INSTANCE;
            if (callSite != null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)1367765261513050483L, (long)l) == false ? 1 : 0) != 0, (long)1307445747914051749L, (long)l);
            }
        }
        return eventInput;
    }

    static {
        a = 19754681485922L;
        INSTANCE = new EventInput();
    }
}

