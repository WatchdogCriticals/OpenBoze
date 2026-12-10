/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.utils.BlockHelper10;
import dev.boze.client.utils.state.FloatState7;
import java.util.Comparator;
import java.util.PriorityQueue;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientData30 {
    private final PriorityQueue a = new PriorityQueue<FloatState7>(Comparator.comparing(floatState7 -> Float.valueOf(floatState7.b)));

    public boolean a(Object[] objectArray) {
        return this.a.isEmpty();
    }

    public boolean b(Object[] objectArray) {
        BlockHelper10 blockHelper10 = (BlockHelper10)((Object)objectArray[0]);
        float f = ((Float)objectArray[1]).floatValue();
        return this.a.add(new FloatState7(blockHelper10, f));
    }

    public BlockHelper10 a(Object[] objectArray) {
        return ((FloatState7)this.a.poll()).a;
    }
}

