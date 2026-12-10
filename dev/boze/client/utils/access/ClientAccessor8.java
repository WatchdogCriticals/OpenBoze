/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.access;

import dev.boze.api.option.Option;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public interface ClientAccessor8 {
    public static final long f = 17065948211388L;

    public OptionBase a(Object[] var1);

    public static boolean a(Object[] objectArray) {
        boolean bl;
        block2: {
            Option option;
            block3: {
                long l = (Long)objectArray[0];
                option = (Option)objectArray[1];
                long l2 = (l = f ^ l) ^ 0x2D4DB4466845L;
                CallSite callSite = ZkmStringPool.a("r", (long)5705404213368994955L, (long)l);
                
                bl = option instanceof ClientAccessor8;
                if (callSite != null) break block2;
                if (!bl) break block3;
            
                ClientAccessor8 clientAccessor8 = (ClientAccessor8)((Object)option);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                return clientAccessor8.a(new Object[0]).b(objectArray2);
            }
            bl = option.isParent();
        }
        return bl;
    }
}

