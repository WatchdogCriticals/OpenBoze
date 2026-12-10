/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.MaceItem
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.ClientData2;
import dev.boze.client.utils.state.LongState16;
import net.minecraft.world.item.MaceItem;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent7
extends ClientData2
implements MinecraftAccessor {
    private final LongState16 a = new LongState16();
    private final ValueSetting9 c;

    public ClientComponent7(ValueSetting9 valueSetting9) {
        this.c = valueSetting9;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public int a(Object[] var1_1) {
        block43: {
            block41: {
                block42: {
                    block39: {
                        block40: {
                            block37: {
                                block38: {
                                    block35: {
                                        block36: {
                                            var2_2 = (Double)var1_1[0];
                                            var4_3 = (Long)var1_1[1];
                                            var6_4 = var4_3 ^ 75579034921769L;
                                            var8_5 = ZkmStringPool.a("r", (long)4146794320339428223L, (long)var4_3);
                                            
                                            cfr_temp_0 = ClientComponent7.l.player.getAttackStrengthScale(-this.c.a(new Object[0]).floatValue() * ClientComponent7.l.player.getCurrentItemAttackStrengthDelay() * 0.5f) - 1.0f;
                                            v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                            if (var8_5 != null) break block35;
                                            if (v0 < 0) break block36;
                                        
                                            v0 = (float)true;
                                            break block35;
                                        }
                                        v0 = (float)false;
                                    }
                                    var9_6 = v0;
                                    
                                    v2 = var9_6;
                                    if (var8_5 != null) break block37;
                                
                                    {
                                        if (v2 != false) break block38;
                                        v8 = ClientComponent7.l.player.getMainHandItem().getItem() instanceof MaceItem;
                                    }
                                    if (!v8) break block38;
                                    cfr_temp_1 = ClientComponent7.l.player.fallDistance - 0.0;
                                    v2 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                    v9 = var8_5;
                                    if (var4_3 < 0L) ** GOTO lbl54
                                    if (v9 != null) break block37;
                                    if (v2 > 0) {
                                        var9_6 = (float)true;
                                    }
                                }
                                v2 = var9_6;
                            }
                            
                            v9 = var8_5;
lbl54:
                            // 2 sources

                            if (var4_3 >= 0L) {
                                if (v9 != null) break block39;
                            }
                            ** GOTO lbl76
                        
                            {
                                if (v2 != false) break block40;
                            }
                            this.a.a(new Object[0]);
                            return 0;
                        }
                        v12 = new Object[2];
                        v12[1] = 1000.0 / var2_2;
                        v12[0] = var6_4;
                        v2 = (float)this.a.a(v12);
                    }
                    
                    v9 = var8_5;
lbl76:
                    // 2 sources

                    if (v9 != null) break block41;
                    if (v2 == false) break block42;
                
                    v2 = (float)true;
                    break block41;
                }
                v2 = (float)false;
            }
            
            if (var8_5 == null) break block43;
        
            {
                ZkmStringPool.a("r", (boolean)(ZkmStringPool.a("r", (long)4066945710932282052L, (long)var4_3) == false), (long)4148004229655640849L, (long)var4_3);
            }
        }
        return (int)v2;
    }

    @Override
    public void a(Object[] objectArray) {
        double d = (Double)objectArray[0];
    }
}

