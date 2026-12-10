/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.api.render.ClientColorBinding;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.ClientAccessor6;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.concurrent.CopyOnWriteArraySet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ClientComponent79
implements ClientAccessor6 {
    private final CopyOnWriteArraySet a = new CopyOnWriteArraySet();
    private static String b;
    private static final long m;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(Object[] objectArray) {
        ClientColorBinding clientColorBinding = (ClientColorBinding)objectArray[0];
        CopyOnWriteArraySet copyOnWriteArraySet = this.a;
        synchronized (copyOnWriteArraySet) {
            this.a.add(clientColorBinding);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        ClientColorBinding clientColorBinding = (ClientColorBinding)objectArray[1];
        CopyOnWriteArraySet copyOnWriteArraySet = this.a;
        synchronized (copyOnWriteArraySet) {
            this.a.remove(clientColorBinding);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = m ^ l;
        CopyOnWriteArraySet copyOnWriteArraySet = this.a;
        synchronized (copyOnWriteArraySet) {
            CallSite callSite = ZkmStringPool.a("r", (long)6127604336610257447L, (long)l);
            for (ClientColorBinding clientColorBinding : this.a) {
                
                clientColorBinding.onClientColorDeleted();
                if (callSite != null) {
                    continue;
                }
                break;
            
            }
            return;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = m ^ l;
        CopyOnWriteArraySet copyOnWriteArraySet = this.a;
        synchronized (copyOnWriteArraySet) {
            boolean bl;
            block5: {
                block6: {
                    CallSite callSite = ZkmStringPool.a("r", (long)4901188839331085098L, (long)l);
                    
                    bl = this.a.isEmpty();
                    if (callSite == null) break block5;
                    if (bl) break block6;
                
                    bl = true;
                    break block5;
                }
                bl = false;
            }
            return bl;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public int a(Object[] objectArray) {
        CopyOnWriteArraySet copyOnWriteArraySet = this.a;
        synchronized (copyOnWriteArraySet) {
            return this.a.size();
        }
    }

    public abstract IntState5 a(Object[] var1);

    public abstract ClientComponent79 a(Object[] var1);

    public abstract ClientComponent79 b(Object[] var1);

    public static void b(String string) {
        b = string;
    }

    public static String b() {
        return b;
    }

    static {
        m = 28158021196495L;
        long l = m ^ 0x49612133F6C8L;
        if (ZkmStringPool.a("r", (long)3033689315601896759L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)"EERuX", (long)2888962989146942113L, (long)l);
        }
    }
}

