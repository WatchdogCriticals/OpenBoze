/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package dev.boze.client.utils.state;

import com.google.gson.annotations.SerializedName;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.state.StringState18;
import java.lang.invoke.CallSite;

public class LongState14 {
    @SerializedName(value="properties")
    public StringState18[] a;
    private static final long b = 130014631044916L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public String a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = b ^ l;
        StringState18[] stringState18Array = this.a;
        CallSite callSite = ZkmStringPool.a("r", (long)5550330503923772882L, (long)l);
        int n = stringState18Array.length;
        int n2 = 0;
        while (n2 < n) {
            block6: {
                block7: {
                    StringState18 stringState18 = stringState18Array[n2];
                    
                    if (callSite != false) break block6;
                
                    if (!stringState18.a.equals(string)) break block7;
                    return stringState18.b;
                }
                ++n2;
            }
            if (callSite == false) continue;
        }
        return null;
    }
}

