/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FiredSkippedMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.gui.components.ClientComponent107;
import dev.boze.client.gui.components.ClientComponent114;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ClientComponent108
implements MinecraftAccessor {
    private final LongState16 a = new LongState16();
    private int b = -1000;
    private int c = 0;
    private static final long d = 128250003208395L;
    private static final Map g = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block8: {
            block9: {
                ClientComponent108 clientComponent108;
                long l = (Long)objectArray[0];
                l = d ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)3585527109065593957L, (long)l);
                
                if (ClientComponent108.l.player == null) break block8;
            
                {
                    clientComponent108 = this;
                    if (callSite == null) break block9;
                    if (clientComponent108.b <= ClientComponent108.l.player.tickCount) break block8;
                }
                clientComponent108 = this;
            }
            clientComponent108.b = -1000;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block34: {
            block35: {
                block32: {
                    block33: {
                        block30: {
                            block31: {
                                var4_2 = (Long)var1_1[0];
                                var2_3 = (Integer)var1_1[1];
                                var6_4 = (Integer)var1_1[2];
                                var3_5 = (Boolean)var1_1[3];
                                v0 = var4_2 = ClientComponent108.d ^ var4_2;
                                var7_6 = v0 ^ 80716325860047L;
                                var9_7 = v0 ^ 12831946523767L;
                                var11_8 = v0 ^ 41499627255616L;
                                var13_9 = v0 ^ 59284819126305L;
                                v1 = v0 ^ 99945550263991L;
                                var15_10 = (int)(v1 >>> 32);
                                var16_11 = (int)(v1 << 32 >>> 48);
                                var17_12 = (int)(v1 << 48 >>> 48);
                                var18_13 = ZkmStringPool.a("r", (long)-370079879504027782L, (long)var4_2);
                                
                                v2 = new Object[1];
                                v2[0] = var7_6;
                                v3 = ClientComponent114.b(v2);
                                if (var18_13 == null) break block30;
                            
                                {
                                    if (!v3) break block31;
                                    return false;
                                }
                            }
                            v6 = new Object[1];
                            v6[0] = var11_8;
                            v3 = ClientComponent107.b(v6);
                        }
                        
                        if (var18_13 == null) break block32;
                    
                        {
                            if (!v3) break block33;
                            v11 = new Object[2];
                            v11[1] = var9_7;
                            v11[0] = var2_3;
                            ** if (this.c((Object[])v11)) goto lbl60
                        }
lbl-1000:
                        // 1 sources

                        {
                            this.a.a(new Object[0]);
                            return false;
                        }
                    }
                    v3 = var3_5;
                }
                
                if (var18_13 == null) break block34;
            
                {
                    if (v3) break block35;
                    v16 = new Object[4];
                    v16[3] = var2_3;
                    v16[2] = (int)((char)var17_12);
                    v16[1] = var16_11;
                    v16[0] = var15_10;
                    if (this.b(v16) == false) return false;
                }
            }
            v17 = new Object[2];
            v17[1] = (double)(var6_4 * 50);
            v17[0] = var13_9;
            v3 = this.a.a(v17);
        }
        
        if (var18_13 == null) return v3;
        if (v3 == false) return false;
        return true;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean b(Object[] objectArray) {
        int n;
        int n2 = (Integer)objectArray[0];
        int n3 = (Integer)objectArray[1];
        int n4 = (Integer)objectArray[2];
        int n5 = (Integer)objectArray[3];
        long l = ((long)n2 << 32 | (long)n3 << 48 >>> 32 | (long)n4 << 48 >>> 48) ^ d;
        CallSite callSite = ZkmStringPool.a("r", (long)-819347210553290490L, (long)l);
        
        n = ClientComponent108.l.player.tickCount - this.b;
        if (callSite == null) return n != 0;
    
        if (n < this.c - n5) return 0 != 0;
        return 1 != 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        block7: {
            int n2 = (Integer)objectArray[0];
            l = (Long)objectArray[1];
            long l2 = (l = d ^ l) ^ 0x25E94F7A4A0BL;
            int n3 = (int)(l2 >>> 32);
            int n4 = (int)(l2 << 32 >>> 48);
            int n5 = (int)(l2 << 48 >>> 48);
            callSite = ZkmStringPool.a("r", (long)-8763642859051293754L, (long)l);
            
            n = n2;
            if (callSite == null) break block7;
        
            {
                if (n <= 0) return 0 != 0;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n2;
            objectArray2[2] = (int)((char)n5);
            objectArray2[1] = n4;
            objectArray2[0] = n3;
            n = this.b(objectArray2) ? 1 : 0;
        }
        
        if (callSite == null) return n != 0;
        if (n == 0) return 0 != 0;
        return 1 != 0;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public FiredSkippedMode a(Object[] objectArray) {
        int n;
        long l;
        long l2;
        SilentAltMode silentAltMode;
        Module module;
        long l3;
        block40: {
            long l4;
            block39: {
                long l5;
                int n2;
                block38: {
                    int n3;
                    long l6;
                    block37: {
                        boolean bl;
                        boolean bl2;
                        long l7;
                        boolean bl3;
                        block36: {
                            LocalPlayer localPlayer;
                            Item item;
                            Item item2;
                            block35: {
                                Item item3;
                                Item item4;
                                l3 = (Long)objectArray[0];
                                module = (Module)objectArray[1];
                                n2 = (Integer)objectArray[2];
                                silentAltMode = (SilentAltMode)((Object)objectArray[3]);
                                bl3 = (Boolean)objectArray[4];
                                long l8 = l3 = d ^ l3;
                                l7 = l8 ^ 0x41BE19E11B96L;
                                l4 = l8 ^ 0x6E35990AD688L;
                                l6 = l8 ^ 0x6011A38BB978L;
                                l5 = l8 ^ 0x260BE0B46964L;
                                l2 = l8 ^ 0x2258CB50BF8AL;
                                l = l8 ^ 0x532F02E035E8L;
                                CallSite callSite = ZkmStringPool.a("r", (long)-8057744209903356534L, (long)l3);
                                
                                item4 = ClientComponent108.l.player.getMainHandItem().getItem();
                                item3 = Items.FIREWORK_ROCKET;
                            
                                {
                                    if (item4 != item3) break block35;
                                }
                                ClientComponent108.l.gameMode.useItem((Player)ClientComponent108.l.player, InteractionHand.MAIN_HAND);
                                ClientComponent108.l.player.swing(InteractionHand.MAIN_HAND);
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = ClientComponent108.l.player.getMainHandItem();
                                objectArray2[0] = l;
                                this.b(objectArray2);
                                return FiredSkippedMode.Fired;
                            }
                            
                            item2 = ClientComponent108.l.player.getOffhandItem().getItem();
                            item = Items.FIREWORK_ROCKET;
                        
                            
                            if (item2 != item) break block36;
                            ClientComponent108.l.gameMode.useItem((Player)ClientComponent108.l.player, InteractionHand.OFF_HAND);
                            localPlayer = ClientComponent108.l.player;
                        
                            localPlayer.swing(InteractionHand.OFF_HAND);
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = ClientComponent108.l.player.getOffhandItem();
                            objectArray3[0] = l;
                            this.b(objectArray3);
                            return FiredSkippedMode.Fired;
                        }
                        
                        bl2 = bl3;
                    
                        {
                            if (bl2) break block37;
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l7;
                            bl = ClientComponent107.a(objectArray4);
                        }
                        if (bl) {
                            return FiredSkippedMode.Skipped;
                        }
                    }
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = l6;
                    objectArray5[1] = silentAltMode;
                    objectArray5[0] = itemStack -> {
                        boolean bl;
                        long l = d ^ 0x59EBEAA0B7E2L;
                        
                        bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
                    
                        return bl;
                    };
                    n = ClientComponent118.b(objectArray5);
                    
                    n3 = n;
                
                    {
                        if (n3 != -1) break block38;
                        return FiredSkippedMode.NoFireworks;
                    }
                }
                Object[] objectArray6 = new Object[5];
                objectArray6[4] = n;
                objectArray6[3] = l5;
                objectArray6[2] = silentAltMode;
                objectArray6[1] = n2;
                objectArray6[0] = module;
                
                if (!PacketComponent2.f(objectArray6)) {
                    return FiredSkippedMode.SwapFailed;
                }
            
                
                if (silentAltMode != SilentAltMode.Normal) break block39;
                ClientComponent108.l.gameMode.useItem((Player)ClientComponent108.l.player, InteractionHand.MAIN_HAND);
                break block40;
            
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l4;
            objectArray7[0] = InteractionHand.MAIN_HAND;
            ClientComponent140.a(objectArray7);
        }
        
        ClientComponent108.l.player.swing(InteractionHand.MAIN_HAND);
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = ClientComponent108.l.player.getInventory().getItem(n);
        objectArray8[0] = l;
        this.b(objectArray8);
        if (silentAltMode == SilentAltMode.Normal) return FiredSkippedMode.Fired;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l2;
        objectArray9[0] = module;
        PacketComponent2.i(objectArray9);
        return FiredSkippedMode.Fired;
    
    }

    private void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ItemStack itemStack = (ItemStack)objectArray[1];
        long l2 = (l = d ^ l) ^ 0x4D3D4218C51CL;
        this.b = ClientComponent108.l.player.tickCount;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = itemStack;
        this.c = ClientComponent107.a(objectArray2) - 3;
    }
}

