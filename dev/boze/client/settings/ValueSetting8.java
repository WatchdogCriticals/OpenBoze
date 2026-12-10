/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.settings;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GhostAnarchyMode2;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.Options;
import java.lang.invoke.CallSite;
import java.util.Objects;

public class ValueSetting8
extends ToggleOption {
    public final Options q;

    public ValueSetting8(Options options, String string, boolean bl, String string2) {
        Options options2 = options;
        Objects.requireNonNull(options2);
        this.q = options2;
        super(string, bl, string2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Boolean a(Object[] objectArray) {
        Boolean bl;
        block5: {
            long l;
            block6: {
                long l2 = (Long)objectArray[0];
                Boolean bl2 = (Boolean)objectArray[1];
                long l3 = l2;
                l = l3 ^ 0L;
                long l4 = l3 ^ 0x6B8B151D83C5L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5242058451895017500L, (long)l2);
                
                bl = bl2;
                if (callSite != false) break block5;
            
                {
                    if (!bl.booleanValue()) break block6;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = GhostAnarchyMode2.Ghost;
                this.q.z.a(objectArray2);
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = false;
            objectArray3[0] = l;
            bl = super.a(objectArray3);
        }
        return bl;
    }
}

