/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.InteractionHand
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.gui.components.SlotComponent2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.InteractionHand;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SlotComponent3
implements MinecraftAccessor {
    private final Module a;
    private final int b;
    private int c = -1;
    private int d = -1;
    private static final long e = 74509224090542L;
    private static final Map h = new HashMap(13);

    public SlotComponent3(Module module, int n) {
        this.a = module;
        this.b = n;
    }

    public boolean a(Object[] objectArray) {
        SilentAltMode silentAltMode = (SilentAltMode)((Object)objectArray[0]);
        long l = (Long)objectArray[1];
        int n = (Integer)objectArray[2];
        long l2 = (l = e ^ l) ^ 0x51208A9AE6BEL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = n;
        objectArray2[1] = l2;
        objectArray2[0] = silentAltMode;
        return this.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block47: {
            block48: {
                block44: {
                    block46: {
                        block45: {
                            block42: {
                                block43: {
                                    var2_2 = (SilentAltMode)var1_1[0];
                                    var3_3 = (Long)var1_1[1];
                                    var5_4 = (Integer)var1_1[2];
                                    var6_5 = (Boolean)var1_1[3];
                                    v0 = var3_3 = SlotComponent3.e ^ var3_3;
                                    var7_6 = v0 ^ 110505264831475L;
                                    var9_7 = v0 ^ 94890160263332L;
                                    var11_8 = v0 ^ 49200908788767L;
                                    var13_9 = v0 ^ 44995441865457L;
                                    var15_10 = v0 ^ 28645346202517L;
                                    var17_11 = ZkmStringPool.a("r", (long)2054557292323796930L, (long)var3_3);
                                    
                                    v1 = var5_4;
                                    v2 = this.c;
                                    if (var17_11 == null) break block42;
                                
                                    {
                                        if (v1 != v2) break block43;
                                        v7 = new Object[2];
                                        v7[1] = "SwapHelper.begin SKIP (same slot): %s mode=%s slot=%d".formatted(new Object[]{this.a.c, var2_2, var5_4});
                                        v7[0] = var9_7;
                                        PacketComponent2.b(v7);
                                        if (SlotComponent2.a == false) return true;
                                    }
                                    v8 = new Object[3];
                                    v8[2] = var15_10;
                                    v8[1] = "slot=" + var5_4 + " mode=" + String.valueOf((Object)var2_2);
                                    v8[0] = this.a.c + " SwapHelper.begin SKIP";
                                    SlotComponent2.d(v8);
                                    return true;
                                }
                                
                                v1 = this.c;
                                v2 = -1;
                            
                            }
                            
                            if (v1 == v2) break block44;
                        
                            {
                                v13 = "SwapHelper.begin SWAPBACK (slot change): %s old=%d new=%d".formatted(new Object[]{this.a.c, this.c, var5_4});
                                if (var17_11 == null) break block45;
                                v14 = new Object[2];
                                v14[1] = v13;
                                v14[0] = var9_7;
                                PacketComponent2.b(v14);
                                if (!SlotComponent2.a) break block46;
                            }
                            v13 = this.a.c + " SwapHelper.begin SWAPBACK";
                        }
                        v15 = new Object[3];
                        v15[2] = var15_10;
                        v15[1] = "old=" + this.c + " new=" + var5_4;
                        v15[0] = v13;
                        SlotComponent2.d(v15);
                    }
                    v16 = new Object[2];
                    v16[1] = var13_9;
                    v16[0] = this.a;
                    PacketComponent2.i(v16);
                }
                v17 = new Object[2];
                v17[1] = "SwapHelper.begin SWAP: %s mode=%s slot=%d prio=%d".formatted(new Object[]{this.a.c, var2_2, var5_4, this.b});
                v17[0] = var9_7;
                PacketComponent2.b(v17);
                v18 = new Object[5];
                v18[4] = var5_4;
                v18[3] = var11_8;
                v18[2] = var2_2;
                v18[1] = this.b;
                v18[0] = this.a;
                v19 = PacketComponent2.f(v18);
                
                if (var17_11 == null) break block47;
            
                {
                    if (!v19) break block48;
                    v24 = SlotComponent2.a;
                }
                if (v24) {
                    v25 = new Object[3];
                    v25[2] = var15_10;
                    v25[1] = "slot=" + var5_4 + " mode=" + String.valueOf((Object)var2_2);
                    v25[0] = this.a.c + " SwapHelper.begin SWAP OK";
                    SlotComponent2.d(v25);
                }
                this.c = var5_4;
                
                
                if (!var6_5) ** GOTO lbl144
            
                v27 = new Object[2];
                v27[1] = var7_6;
                v27[0] = InteractionHand.MAIN_HAND;
                ClientComponent140.a(v27);
            
lbl144:
                // 2 sources

                v29 = new Object[2];
                v29[1] = "SwapHelper.begin OK: %s slot=%d".formatted(new Object[]{this.a.c, var5_4});
                v29[0] = var9_7;
                PacketComponent2.b(v29);
                return true;
            }
            this.c = -1;
            v30 = new Object[2];
            v30[1] = "SwapHelper.begin FAILED: %s slot=%d".formatted(new Object[]{this.a.c, var5_4});
            v30[0] = var9_7;
            PacketComponent2.b(v30);
            v19 = SlotComponent2.a;
        }
        
        if (var17_11 == null) return v19;
    
        {
            if (v19 == false) return false;
        }
        v33 = new Object[3];
        v33[2] = var15_10;
        v33[1] = "slot=" + var5_4 + " mode=" + String.valueOf((Object)var2_2);
        v33[0] = this.a.c + " SwapHelper.begin FAILED";
        SlotComponent2.d(v33);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        block24: {
            block23: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = SlotComponent3.e ^ var2_2;
                var4_3 = v0 ^ 100955376121637L;
                var6_4 = v0 ^ 41165219648880L;
                var8_5 = v0 ^ 25912958530580L;
                var10_6 = ZkmStringPool.a("r", (long)8863732108992614467L, (long)var2_2);
                
                v1 = this.d;
                v2 = -1;
            
                {
                    if (v1 == v2) break block23;
                }
                v5 = new Object[2];
                v5[1] = "SwapHelper.end VANILLA RESTORE: %s slot=%d".formatted(new Object[]{this.a.c, this.d});
                v5[0] = var4_3;
                PacketComponent2.b(v5);
                SlotComponent3.l.player.getInventory().setSelectedSlot(this.d);
                this.d = -1;
            }
            
            v6 = this.c;
            v7 = -1;
        
            
            if (v6 != v7) {
            }
            ** GOTO lbl-1000
        
            {
                v12 = new Object[2];
                v12[1] = "SwapHelper.end SWAPBACK: %s lastSlot=%d".formatted(new Object[]{this.a.c, this.c});
                v12[0] = var4_3;
                PacketComponent2.b(v12);
                if (!SlotComponent2.a) break block24;
            }
            v13 = new Object[3];
            v13[2] = var8_5;
            v13[1] = "lastSlot=" + this.c;
            v13[0] = this.a.c + " SwapHelper.end SWAPBACK";
            SlotComponent2.d(v13);
        }
        v14 = new Object[2];
        v14[1] = var6_4;
        v14[0] = this.a;
        PacketComponent2.i(v14);
        this.c = -1;
        
        return;
    
lbl-1000:
        // 1 sources

        {
            v17 = "SwapHelper.end NOOP: %s lastSlot=-1".formatted(new Object[]{this.a.c});
        }
        v18 = new Object[2];
        v18[1] = v17;
        v18[0] = var4_3;
        PacketComponent2.b(v18);
        
        if (SlotComponent2.a == false) return;
        v19 = this.a.c + " SwapHelper.end NOOP";
    
        v21 = new Object[3];
        v21[2] = var8_5;
        v21[1] = "lastSlot=-1";
        v21[0] = v19;
        SlotComponent2.d(v21);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

