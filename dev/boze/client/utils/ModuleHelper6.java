/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.systems.modules.client.Notifications;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;

public class ModuleHelper6 {
    private static final long a = 130925601742659L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block7: {
            FloatState5 floatState5;
            long l;
            long l2;
            double d;
            double d2;
            double d3;
            double d4;
            block8: {
                d4 = (Double)objectArray[0];
                d3 = (Double)objectArray[1];
                d2 = (Double)objectArray[2];
                long l3 = (Long)objectArray[3];
                d = (Double)objectArray[4];
                long l4 = l3 = a ^ l3;
                long l5 = l4 ^ 0xE07400C5A5L;
                l2 = l4 ^ 0x4B80FFE061B5L;
                l = l4 ^ 0x5C1CAE97E445L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2656115929179507501L, (long)l3);
                Object[] objectArray2 = new Object[6];
                objectArray2[5] = Notifications.x.B.a(new Object[0]);
                objectArray2[4] = d;
                objectArray2[3] = d2;
                objectArray2[2] = d3;
                objectArray2[1] = l5;
                objectArray2[0] = d4;
                FloatState5.g(objectArray2);
                CallSite callSite2 = callSite;
                
                if (!Notifications.x.V.a().booleanValue()) break block7;
            
                {
                    floatState5 = ClientComponent145.d;
                    if (callSite2 != null) break block8;
                }
                if (floatState5 == null) break block7;
                floatState5 = ClientComponent145.d;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l2;
            Object[] objectArray4 = new Object[7];
            objectArray4[6] = l;
            objectArray4[5] = Float.valueOf(1.0f);
            objectArray4[4] = ISO88591CryptoHelper3.a.b.a(objectArray3);
            objectArray4[3] = d;
            objectArray4[2] = d2;
            objectArray4[1] = d3;
            objectArray4[0] = d4;
            floatState5.r(objectArray4);
        }
    }
}

