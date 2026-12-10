/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.MultiPlayerGameMode
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.gui.components.ClientComponent93;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.systems.modules.combat.DoubleHand;
import dev.boze.client.systems.modules.combat.Offhand;
import dev.boze.client.systems.modules.combat.Surround;
import dev.boze.client.systems.modules.misc.Replenish;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SlotComponent2
implements MinecraftAccessor {
    public static boolean a;
    private static final ThreadLocal b;
    private static String c;
    private static final long d;
    private static final Map g;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] var0) {
        block7: {
            var2_1 = (Long)var0[0];
            var1_2 = (Boolean)var0[1];
            v0 = var2_1 = SlotComponent2.d ^ var2_1;
            var4_3 = v0 ^ 99878517558223L;
            var6_4 = v0 ^ 35749328826924L;
            SlotComponent2.a = var1_2;
            var8_5 = ZkmStringPool.a("r", (long)7996992243064407482L, (long)var2_1);
            
            if (var8_5 == null) break block7;
        
            {
                if (!var1_2) ** GOTO lbl33
            }
            SlotComponent2.c = null;
            v3 = new Object[2];
            v3[1] = var6_4;
            v3[0] = "ENABLED, dumping settings";
            SlotComponent2.h(v3);
            v4 = new Object[1];
            v4[0] = var4_3;
            SlotComponent2.g(v4);
        }
        
        if (var8_5 != null) return;
lbl33:
        // 2 sources

        v5 = new Object[2];
        v5[1] = var6_4;
        v5[0] = "DISABLED";
        SlotComponent2.h(v5);
        return;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void b(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = d ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)9119592706873202126L, (long)l);
            
            if (callSite == null) return;
        
            if (a) break block5;
            return;
        }
        b.set(string);
    }

    public static String a(Object[] objectArray) {
        return (String)b.get();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int a(Object[] objectArray) {
        MultiPlayerGameMode multiPlayerGameMode;
        block5: {
            long l = (Long)objectArray[0];
            l = d ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-7736576595633340445L, (long)l);
            
            multiPlayerGameMode = SlotComponent2.l.gameMode;
            if (callSite == null) return ((ClientPlayerInteractionManagerAccessor)multiPlayerGameMode).getCarriedIndex();
        
            if (multiPlayerGameMode != null) break block5;
            return -1;
        }
        multiPlayerGameMode = SlotComponent2.l.gameMode;
        return ((ClientPlayerInteractionManagerAccessor)multiPlayerGameMode).getCarriedIndex();
    }

    public static ItemStack a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        InteractionHand interactionHand = (InteractionHand)objectArray[1];
        long l2 = l = d ^ l;
        long l3 = l2 ^ 0x449FD4065ACDL;
        long l4 = l2 ^ 0xFB293B96B23L;
        
        if (SlotComponent2.l.player == null) {
            return ItemStack.EMPTY;
        }
    
        
        if (interactionHand == InteractionHand.OFF_HAND) {
            return SlotComponent2.l.player.getOffhandItem();
        }
    
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = SlotComponent2.a(objectArray2);
        return PacketComponent2.a(objectArray3);
    }

    /*
     * Loose catch block
     */
    public static void c(Object[] objectArray) {
        block6: {
            long l4;
            long l2;
            String string;
            block7: {
                long l3 = (Long)objectArray[0];
                string = (String)objectArray[1];
                long l4 = l3 = d ^ l3;
                l2 = l4 ^ 0x16236DB79EC1L;
                l4 = l4 ^ 0x19E385B4FAC1L;
                CallSite callSite = ZkmStringPool.a("r", (long)2744450786902134103L, (long)l3);
                if (callSite == null) break block6;
                {
                    catch (Throwable throwable) {
                        throw ZkmStringPool.a("r", (Object)throwable, (long)2782644727290733157L, (long)l3);
                    }
                }
                try {
                    if (a) break block7;
                    return;
                }
                catch (Throwable throwable) {
                    throw ZkmStringPool.a("r", (Object)throwable, (long)2782644727290733157L, (long)l3);
                }
            }
            try {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l4;
                objectArray3[0] = string + " " + SlotComponent2.b(objectArray2);
                SlotComponent2.h(objectArray3);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    /*
     * Loose catch block
     */
    public static void d(Object[] objectArray) {
        block6: {
            long l4;
            long l2;
            String string;
            String string2;
            block7: {
                string2 = (String)objectArray[0];
                string = (String)objectArray[1];
                long l3 = (Long)objectArray[2];
                long l4 = l3 = d ^ l3;
                l2 = l4 ^ 0x1BD8B8C3601DL;
                l4 = l4 ^ 0x141850C0041DL;
                CallSite callSite = ZkmStringPool.a("r", (long)-2825390252671945845L, (long)l3);
                if (callSite == null) break block6;
                {
                    catch (Throwable throwable) {
                        throw ZkmStringPool.a("r", (Object)throwable, (long)-2863729328276644679L, (long)l3);
                    }
                }
                try {
                    if (a) break block7;
                    return;
                }
                catch (Throwable throwable) {
                    throw ZkmStringPool.a("r", (Object)throwable, (long)-2863729328276644679L, (long)l3);
                }
            }
            try {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l4;
                objectArray3[0] = string2 + " " + string + " " + SlotComponent2.b(objectArray2);
                SlotComponent2.h(objectArray3);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void e(Object[] var0) {
        var6_1 = (String)var0[0];
        var2_2 = (InteractionHand)var0[1];
        var1_3 = (BlockPos)var0[2];
        var4_4 = (Long)var0[3];
        var3_5 = (Item)var0[4];
        v0 = var4_4 = SlotComponent2.d ^ var4_4;
        var7_6 = v0 ^ 3260140969763L;
        var9_7 = v0 ^ 78799920245147L;
        var11_8 = v0 ^ 14533758827299L;
        var13_9 = v0 ^ 3580560362406L;
        var15_10 = ZkmStringPool.a("r", (long)-1732711958980129611L, (long)var4_4);
        try {
            if (!SlotComponent2.a) {
                return;
            }
        }
        catch (Throwable v1) {
            throw ZkmStringPool.a("r", (Object)v1, (long)-1765441331158850681L, (long)var4_4);
        }
        v2 = new Object[2];
        v2[1] = var2_2;
        v2[0] = var9_7;
        var16_11 = SlotComponent2.a(v2);
        v3 = var3_5;
        if (var15_10 == null) ** GOTO lbl40
        {
            catch (Throwable v4) {
                throw ZkmStringPool.a("r", (Object)v4, (long)-1765441331158850681L, (long)var4_4);
            }
        }
        try {
            if (v3 != null) ** GOTO lbl38
            v5 = "";
            ** GOTO lbl57
        }
        catch (Throwable v6) {
            throw ZkmStringPool.a("r", (Object)v6, (long)-1765441331158850681L, (long)var4_4);
lbl38:
            // 1 sources

            v3 = var16_11.getItem();
lbl40:
            // 3 sources

            if (var15_10 == null) ** GOTO lbl52
            {
                catch (Throwable v7) {
                    throw ZkmStringPool.a("r", (Object)v7, (long)-1765441331158850681L, (long)var4_4);
                }
            }
            try {
                if (v3 != var3_5) ** GOTO lbl50
                v5 = " OK";
                ** GOTO lbl57
            }
            catch (Throwable v8) {
                throw ZkmStringPool.a("r", (Object)v8, (long)-1765441331158850681L, (long)var4_4);
lbl50:
                // 1 sources

                v3 = var3_5;
lbl52:
                // 2 sources

                v9 = new Object[2];
                v9[1] = v3.getDefaultInstance();
                v9[0] = var13_9;
                v5 = " WRONG_ITEM(expected=" + SlotComponent2.d(v9) + ")";
lbl57:
                // 3 sources

                var17_13 = v5;
                v10 = var6_1;
                v11 = var1_3;
                if (var15_10 == null) ** GOTO lbl72
                {
                    catch (Throwable v12) {
                        throw ZkmStringPool.a("r", (Object)v12, (long)-1765441331158850681L, (long)var4_4);
                    }
                }
                try {
                    if (v11 != null) ** GOTO lbl71
                    v13 = "null";
                    ** GOTO lbl73
                }
                catch (Throwable v14) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v14, (long)-1765441331158850681L, (long)var4_4);
lbl71:
                        // 1 sources

                        v11 = var1_3;
lbl72:
                        // 2 sources

                        v13 = v11.toShortString();
lbl73:
                        // 2 sources

                        v15 = new Object[2];
                        v15[1] = var16_11;
                        v15[0] = var13_9;
                        v16 = new Object[1];
                        v16[0] = var7_6;
                        var18_14 = SlotComponent2.b(v16);
                        var19_15 = var17_13;
                        var20_16 = SlotComponent2.d(v15);
                        var21_17 = String.valueOf(var2_2);
                        var22_18 = v13;
                        v17 = new Object[2];
                        v17[1] = var11_8;
                        v17[0] = v10 + " PLACE pos=" + var22_18 + " hand=" + var21_17 + " serverWillUse=" + var20_16 + var19_15 + " " + var18_14;
                        SlotComponent2.h(v17);
                        return;
                    }
                    catch (Throwable var16_12) {
                        // empty catch block
                    }
                }
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String b(Object[] objectArray) {
        String string;
        Object[] objectArray2;
        String string2;
        long l;
        block19: {
            int n;
            Object[] objectArray3;
            String string3;
            Object[] objectArray4;
            int n2;
            int n3;
            CallSite callSite;
            long l2;
            long l3;
            long l4;
            block18: {
                block17: {
                    int n4;
                    block16: {
                        LocalPlayer localPlayer;
                        long l5;
                        block14: {
                            block15: {
                                l4 = (Long)objectArray[0];
                                long l6 = l4 = d ^ l4;
                                l3 = l6 ^ 0x51463C42E096L;
                                l = l6 ^ 0x6CD89E2FA1B2L;
                                l5 = l6 ^ 0x1C3D2CC2C75L;
                                l2 = l6 ^ 0x69CB08258359L;
                                callSite = ZkmStringPool.a("r", (long)3389874810095518794L, (long)l4);
                                
                                localPlayer = SlotComponent2.l.player;
                                if (callSite == null) break block14;
                            
                                {
                                    if (localPlayer != null) break block15;
                                    return "no player";
                                }
                            }
                            localPlayer = SlotComponent2.l.player;
                        }
                        n3 = localPlayer.getInventory().getSelectedSlot();
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l5;
                        n2 = SlotComponent2.a(objectArray5);
                        
                        string2 = "origin=%s thread=%s tick=%d sel=%d(%s) srv=%d(%s) guardSees=%s lastSlotPkt=%d%s | %s";
                        Object[] objectArray6 = new Object[11];
                        objectArray6[0] = SlotComponent2.a(new Object[0]);
                        objectArray6[1] = Thread.currentThread().getName();
                        objectArray6[2] = SlotComponent2.l.player.tickCount;
                        objectArray6[3] = n3;
                        Object[] objectArray7 = new Object[2];
                        objectArray7[1] = SlotComponent2.l.player.getInventory().getItem(n3);
                        objectArray7[0] = l2;
                        objectArray6[4] = SlotComponent2.d(objectArray7);
                        objectArray6[5] = n2;
                        Object[] objectArray8 = objectArray6;
                        objectArray4 = objectArray6;
                        int n5 = 6;
                        n4 = n2;
                        if (callSite == null) break block16;
                        if (n4 < 0) break block17;
                    
                        n4 = n2;
                    }
                    
                    if (n4 > 8) break block17;
                    Object[] objectArray9 = new Object[2];
                    objectArray9[1] = SlotComponent2.l.player.getInventory().getItem(n2);
                    objectArray9[0] = l2;
                    string3 = SlotComponent2.d(objectArray9);
                    break block18;
                
                }
                string3 = "?";
            }
            
            objectArray8[n5] = string3;
            objectArray3 = objectArray4;
            objectArray2 = objectArray4;
            n = 7;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l3;
            Object[] objectArray11 = new Object[2];
            objectArray11[1] = PacketComponent2.c(objectArray10);
            objectArray11[0] = l2;
            string = SlotComponent2.d(objectArray11);
            if (callSite == null) break block19;
        
            {
                objectArray3[n] = string;
                objectArray2[8] = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)3409925419629427252L, (long)l4))).d.a;
                objectArray3 = objectArray2;
                objectArray2 = objectArray2;
                n = 9;
                string = n3 != n2 ? " SLOT_DESYNC" : "";
            }
        }
        objectArray3[n] = string;
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l;
        objectArray2[10] = PacketComponent2.a(objectArray12);
        return string2.formatted(objectArray2);
    }

    /*
     * Unable to fully structure code
     */
    public static void f(Object[] var0) {
        block23: {
            block24: {
                block22: {
                    block20: {
                        var1_1 = (Long)var0[0];
                        v0 = var1_1 = SlotComponent2.d ^ var1_1;
                        var3_2 = v0 ^ 22419690636667L;
                        var5_3 = v0 ^ 107710669772952L;
                        var7_4 = v0 ^ 9105990247217L;
                        var9_5 = v0 ^ 12231165187483L;
                        var11_6 = v0 ^ 121181163666584L;
                        var13_7 = ZkmStringPool.a("r", (long)6939845428692486926L, (long)var1_1);
                        if (!SlotComponent2.a) ** GOTO lbl38
                        {
                            catch (Throwable v1) {
                                throw ZkmStringPool.a("r", (Object)v1, (long)6972847072001483836L, (long)var1_1);
                            }
                        }
                        v2 = SlotComponent2.l;
                        if (var13_7 == null) break block20;
                        try {
                            block26: {
                                if (v2.player == null) ** GOTO lbl38
                                break block26;
                                catch (Throwable v3) {
                                    throw ZkmStringPool.a("r", (Object)v3, (long)6972847072001483836L, (long)var1_1);
                                }
                            }
                            v2 = SlotComponent2.l;
                        }
                        catch (Throwable v4) {
                            throw ZkmStringPool.a("r", (Object)v4, (long)6972847072001483836L, (long)var1_1);
                        }
                    }
                    if (var13_7 == null) ** GOTO lbl48
                    {
                        catch (Throwable v5) {
                            throw ZkmStringPool.a("r", (Object)v5, (long)6972847072001483836L, (long)var1_1);
                        }
                    }
                    try {
                        if (v2.gameMode != null) break block22;
lbl38:
                        // 3 sources

                        return;
                    }
                    catch (Throwable v6) {
                        throw ZkmStringPool.a("r", (Object)v6, (long)6972847072001483836L, (long)var1_1);
                    }
                }
                v7 = new Object[1];
                v7[0] = var3_2;
                SlotComponent2.g(v7);
                v2 = SlotComponent2.l;
lbl48:
                // 2 sources

                var14_8 = v2.player.getInventory().getSelectedSlot();
                v8 = new Object[1];
                v8[0] = var7_4;
                var15_10 = SlotComponent2.a(v8);
                if (var13_7 == null) break block23;
                {
                    catch (Throwable v9) {
                        throw ZkmStringPool.a("r", (Object)v9, (long)6972847072001483836L, (long)var1_1);
                    }
                }
                if (var14_8 != var15_10) {
                    break block24;
                }
                ** GOTO lbl83
            }
            try {
                block25: {
                    try {
                        block27: {
                            v10 = new Object[1];
                            v10[0] = var9_5;
                            if (PacketComponent2.d(v10)) break block25;
                            break block27;
                            catch (Throwable v11) {
                                throw ZkmStringPool.a("r", (Object)v11, (long)6972847072001483836L, (long)var1_1);
                            }
                        }
                        v12 = new Object[1];
                        v12[0] = var5_3;
                        v13 = new Object[2];
                        v13[1] = var11_6;
                        v13[0] = "LEAKED SLOT (no silent swap owns it) " + SlotComponent2.b(v12);
                        SlotComponent2.h(v13);
                    }
                    catch (Throwable v14) {
                        throw ZkmStringPool.a("r", (Object)v14, (long)6972847072001483836L, (long)var1_1);
                    }
                }
                SlotComponent2.b.set("idle");
            }
            catch (Throwable var14_9) {
                // empty catch block
            }
        }
    }

    public static void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = d ^ l;
        long l3 = l2 ^ 0x1A6B39BD0D50L;
        long l4 = l2 ^ 0x1228E02D6E3FL;
        CallSite callSite = ZkmStringPool.a("r", (long)-5555132174051681879L, (long)l);
        try {
            if (!a) {
                return;
            }
        }
        catch (Throwable throwable) {
            throw ZkmStringPool.a("r", (Object)throwable, (long)-5592349881460148581L, (long)l);
        }
        try {
            Object object;
            block7: {
                String string;
                block8: {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l3;
                    string = SlotComponent2.c(objectArray2);
                    try {
                        object = string;
                        if (callSite == null) break block7;
                        if (!((String)object).equals(c)) break block8;
                    }
                    catch (Throwable throwable) {
                        throw ZkmStringPool.a("r", (Object)throwable, (long)-5592349881460148581L, (long)l);
                    }
                    return;
                }
                c = string;
                object = "SETTINGS " + string;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l4;
            objectArray3[0] = object;
            SlotComponent2.h(objectArray3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static String c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = d ^ l;
        long l3 = l2 ^ 0x129D47C67477L;
        long l4 = l2 ^ 0x1C0AB451F2FEL;
        AntiCheat antiCheat = AntiCheat.x;
        String string = "global[module=%b silentSync=%s altSilent=%s altSwapCompat=%s altSwapStack=%d fastClick=%s strictInventory=%s strictMultiTask=%s spigotLimit=%s via=%b]".formatted((boolean)ZkmStringPool.a("\u00fd", (Object)antiCheat, (Object)new Object[0], (long)3150217251643589162L, (long)l), antiCheat.K.a(), antiCheat.O.a(), antiCheat.P.a(), antiCheat.Q.a(new Object[0]), antiCheat.N.a(), antiCheat.M.a(), antiCheat.J.a(), antiCheat.y.a(), ClientComponent93.a());
        String string2 = "others[autoMine=%b doubleHand=%b offhand=%b replenish=%b]".formatted((boolean)ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)3150217251643589162L, (long)l), (boolean)ZkmStringPool.a("\u00fd", (Object)DoubleHand.x, (Object)new Object[0], (long)3150217251643589162L, (long)l), (boolean)ZkmStringPool.a("\u00fd", (Object)Offhand.x, (Object)new Object[0], (long)3150217251643589162L, (long)l), (boolean)ZkmStringPool.a("\u00fd", (Object)Replenish.x, (Object)new Object[0], (long)3150217251643589162L, (long)l));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        return string + " " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)objectArray2, (long)2911595031679606906L, (long)l)) + " " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)Surround.x, (Object)objectArray3, (long)3132037476618510876L, (long)l)) + " " + string2;
    }

    private static void h(Object[] objectArray) {
        String string = (String)objectArray[0];
        ((Long)objectArray[1]).longValue();
        System.out.println("[SwapDiag] " + string);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String d(Object[] objectArray) {
        ItemStack itemStack;
        long l;
        block8: {
            ItemStack itemStack2;
            block9: {
                CallSite callSite;
                block7: {
                    l = (Long)objectArray[0];
                    itemStack2 = (ItemStack)objectArray[1];
                    l = d ^ l;
                    callSite = ZkmStringPool.a("r", (long)4291438530825408719L, (long)l);
                    
                    itemStack = itemStack2;
                    if (callSite == null) break block7;
                    if (itemStack == null) return "empty";
                
                    itemStack = itemStack2;
                }
                
                if (callSite == null) break block8;
            
                if (!itemStack.isEmpty()) break block9;
                return "empty";
            }
            itemStack = itemStack2;
        }
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)itemStack.getHoverName(), (long)4206625445948374871L, (long)l);
        return callSite;
    }

    static {
        d = 114888993773532L;
        g = new HashMap(13);
        a = false;
        b = ThreadLocal.withInitial(() -> "?");
        c = null;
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

