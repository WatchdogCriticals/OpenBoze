/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundPlayerInputPacket
 *  net.minecraft.world.entity.player.Input
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent114;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.utils.EntityHelper16;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState7;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.world.entity.player.Input;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ClientComponent142
implements MinecraftAccessor {
    private static final EntityHelper16 a;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static EntityHelper16 a(Object[] var0) {
        block21: {
            block22: {
                block20: {
                    block19: {
                        var3_1 = (BlockPos)var0[0];
                        var1_2 = (Long)var0[1];
                        v0 = var1_2 = ClientComponent142.b ^ var1_2;
                        var4_3 = v0 ^ 136452779590324L;
                        var6_4 = v0 ^ 108125040840028L;
                        var8_5 = v0 ^ 121722995293291L;
                        var10_6 = ZkmStringPool.a("r", (long)-1579438779035849862L, (long)var1_2);
                        
                        v1 = new Object[2];
                        v1[1] = var3_1;
                        v1[0] = var8_5;
                        v2 = ClientComponent94.e(v1);
                        if (var10_6 != false) break block19;
                    
                        {
                            if (!v2) ** GOTO lbl31
                            v2 = ClientComponent142.l.player.input.keyPresses.shift();
                        }
                    }
                    
                    if (!v2) break block20;
lbl31:
                    // 2 sources

                    return ClientComponent142.a;
                
                }
                var11_7 = ClientComponent142.l.player.input.keyPresses;
                v7 = new Object[2];
                v7[1] = var4_3;
                v7[0] = ClientComponent142.l.player.getId();
                var12_8 = BooleanState7.a(v7);
                
                if (var10_6 != false) break block21;
            
                {
                    if (var12_8 == null) break block22;
                    v11 = new Object[1];
                    v11[0] = var6_4;
                    if (!var12_8.a(v11)) break block22;
                }
                ClientComponent142.l.player.setShiftKeyDown(true);
                return new EntityHelper16(var11_7, var12_8, true);
            }
            v12 = new Object[2];
            v12[1] = true;
            v12[0] = var11_7;
            ClientComponent142.b(v12);
            ClientComponent142.l.player.setShiftKeyDown(true);
        }
        return new EntityHelper16(var11_7, null, true);
    }

    /*
     * Unable to fully structure code
     */
    public static void a(Object[] var0) {
        block18: {
            block17: {
                var1_1 = (EntityHelper16)var0[0];
                var2_2 = (Long)var0[1];
                var4_3 = (var2_2 = ClientComponent142.b ^ var2_2) ^ 64474632890295L;
                var6_4 = ZkmStringPool.a("r", (long)-2216443304842326759L, (long)var2_2);
                
                v0 = var1_1;
                if (var6_4 == false) break block17;
                if (v0 != null) {
                }
                ** GOTO lbl24
            
                v0 = var1_1;
            }
            if (var6_4 == false) ** GOTO lbl30
            {
                catch (MatchException v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)-2123294715348630204L, (long)var2_2);
                }
            }
            
            if (v0.c) break block18;
lbl24:
            // 2 sources

            return;
        
        }
        try {
            block19: {
                block20: {
                    v0 = var1_1;
lbl30:
                    // 2 sources

                    
                    v4 = v0.b;
                    if (var6_4 == false) break block19;
                    if (v4 != null) break block20;
                
                    v6 = new Object[2];
                    v6[1] = false;
                    v6[0] = var1_1.a;
                    ClientComponent142.b(v6);
                    return;
                }
                
                v4 = var1_1.b;
            
            }
            v8 = new Object[1];
            v8[0] = var4_3;
            if (v4.b(v8)) {
                return;
            }
            v9 = new Object[2];
            v9[1] = true;
            v9[0] = var1_1.a;
            ClientComponent142.b(v9);
            v10 = new Object[2];
            v10[1] = false;
            v10[0] = var1_1.a;
            ClientComponent142.b(v10);
        }
        finally {
            ClientComponent142.l.player.setShiftKeyDown(false);
        }
    }

    private static void b(Object[] objectArray) {
        Input input = (Input)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = bl;
        objectArray2[0] = input;
        ClientComponent142.l.player.connection.send((Packet)new ServerboundPlayerInputPacket(ClientComponent114.b(objectArray2)));
    }

    static {
        b = 78658172553142L;
        a = new EntityHelper16(null, null, false);
    }
}

