/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.misc.TextRadar;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ModuleHelper2 {
    private final String a;
    private final StringState9 b;

    public ModuleHelper2(String string, StringState9 stringState9) {
        this.a = string;
        this.b = stringState9;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        Boolean bl;
        StringState9 stringState9;
        double d;
        double d2;
        String string;
        ClientAccessor23 clientAccessor23;
        long l;
        block7: {
            ToggleOption toggleOption;
            block5: {
                block6: {
                    double d3 = (Double)objectArray[0];
                    double d4 = (Double)objectArray[1];
                    long l2 = (Long)objectArray[2];
                    long l3 = l2;
                    long l4 = l3 ^ 0x759A236E5C75L;
                    l = l3 ^ 0x3024AB0896F6L;
                    CallSite callSite = ZkmStringPool.a("r", (long)2258396095597282642L, (long)l2);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    clientAccessor23 = ClientAccessor23.a(objectArray2);
                    string = this.a;
                    d2 = d3;
                    d = d4;
                    stringState9 = this.b;
                    toggleOption = TextRadar.aa.S;
                    if (callSite == null) break block5;
                
                    {
                        if (!toggleOption.a().booleanValue()) break block6;
                    }
                    bl = TextRadar.aa.Y.a();
                    break block7;
                }
                toggleOption = HUD.x.M;
            }
            bl = toggleOption.a();
        }
        boolean bl2 = bl;
        StringState9 stringState92 = stringState9;
        double d5 = d;
        double d6 = d2;
        String string2 = string;
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = bl2;
        objectArray3[4] = stringState92;
        objectArray3[3] = d5;
        objectArray3[2] = d6;
        objectArray3[1] = string2;
        objectArray3[0] = l;
        clientAccessor23.i(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double a(Object[] objectArray) {
        Boolean bl;
        String string;
        ClientAccessor23 clientAccessor23;
        double d;
        long l;
        block15: {
            ToggleOption toggleOption;
            block12: {
                block13: {
                    Boolean bl2;
                    String string2;
                    ClientAccessor23 clientAccessor232;
                    CallSite callSite;
                    long l2;
                    long l3;
                    block14: {
                        ToggleOption toggleOption2;
                        block10: {
                            block11: {
                                l3 = (Long)objectArray[0];
                                long l4 = l3;
                                l2 = l4 ^ 0x330FBC90146L;
                                l = l4 ^ 0x419F8547BA03L;
                                callSite = ZkmStringPool.a("r", (long)4783977163845261409L, (long)l3);
                                
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l2;
                                clientAccessor232 = ClientAccessor23.a(objectArray2);
                                string2 = this.a;
                                toggleOption2 = TextRadar.aa.S;
                                if (callSite == null) break block10;
                            
                                {
                                    if (!toggleOption2.a().booleanValue()) break block11;
                                }
                                bl2 = TextRadar.aa.Y.a();
                                break block14;
                            }
                            toggleOption2 = HUD.x.M;
                        }
                        bl2 = toggleOption2.a();
                    }
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = (boolean)bl2;
                    objectArray3[1] = string2;
                    objectArray3[0] = l;
                    double d2 = clientAccessor232.e(objectArray3);
                    
                    d = d2;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l2;
                    clientAccessor23 = ClientAccessor23.a(objectArray4);
                    string = " ";
                    toggleOption = TextRadar.aa.S;
                    if (callSite == null) break block12;
                
                    {
                        if (!toggleOption.a().booleanValue()) break block13;
                    }
                    bl = TextRadar.aa.Y.a();
                    break block15;
                }
                toggleOption = HUD.x.M;
            }
            bl = toggleOption.a();
        }
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = (boolean)bl;
        objectArray5[1] = string;
        objectArray5[0] = l;
        return d + clientAccessor23.e(objectArray5);
    }
}

