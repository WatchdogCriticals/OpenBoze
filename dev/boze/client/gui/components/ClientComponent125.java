/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.ItemHelper4;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.world.item.ItemStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent125
implements MinecraftAccessor {
    private static final List a;
    private static final ReentrantLock b;
    private static final long c;
    private static final Map f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                long l2 = (l = c ^ l) ^ 0x68067FE8B6CFL;
                callSite = ZkmStringPool.a("r", (long)6161558415156297411L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)6262585339785200616L, (long)l);
                if (callSite == null) break block7;
            
                {
                    if (object != false) break block8;
                }
                object = AntiCheat.x.O.a();
            }
            
            if (callSite == null) return (boolean)object;
            if (object == false) break block8;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * Unable to fully structure code
     */
    public static boolean b(Object[] var0) {
        block7: {
            var1_1 = (Long)var0[0];
            var3_2 = (Integer)var0[1];
            var4_3 = (ItemStack)var0[2];
            v0 = var1_1 = ClientComponent125.c ^ var1_1;
            var5_4 = v0 ^ 13460782226778L;
            var7_5 = v0 ^ 94468991279233L;
            var9_6 = v0 ^ 78375144973483L;
            var11_7 = ZkmStringPool.a("r", (long)226691335147415652L, (long)var1_1);
            v1 = new Object[1];
            v1[0] = var5_4;
            v2 = ClientComponent125.a(v1);
            if (var11_7 == null) ** GOTO lbl38
            {
                catch (MatchException v3) {
                    throw ZkmStringPool.a("r", (Object)v3, (long)178165308682574678L, (long)var1_1);
                }
            }
            
            if (v2) break block7;
            return false;
        
        }
        ClientComponent125.b.lock();
        try {
            v5 = new Object[1];
            v5[0] = var9_6;
            ClientComponent125.c(v5);
            v6 = new Object[3];
            v6[2] = var7_5;
            v6[1] = var4_3;
            v6[0] = var3_2;
            v2 = ClientComponent125.c(v6);
lbl38:
            // 2 sources

            var12_8 = v2;
            return var12_8;
        }
        finally {
            ClientComponent125.b.unlock();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    public static void a(Object[] var0) {
        block17: {
            block15: {
                block16: {
                    block13: {
                        block14: {
                            var4_1 = (Integer)var0[0];
                            var3_2 = (Integer)var0[1];
                            var1_3 = (Long)var0[2];
                            v0 = var1_3 = ClientComponent125.c ^ var1_3;
                            var5_4 = v0 ^ 106686143653248L;
                            var7_5 = v0 ^ 73584278478055L;
                            var9_6 = ZkmStringPool.a("r", (long)8934916985084154046L, (long)var1_3);
                            
                            v1 = new Object[1];
                            v1[0] = var5_4;
                            v2 = ClientComponent125.a(v1);
                            if (var9_6 == null) break block13;
                            if (v2 != 0) break block14;
                        
                            return;
                        }
                        v2 = var3_2;
                    }
                    
                    if (v2 < 9) {
                        var3_2 += 36;
                    }
                
                    
                    v5 = ClientComponent125.l.player;
                    if (var9_6 == null) break block15;
                    if (v5 != null) break block16;
                
                    return;
                }
                v5 = ClientComponent125.l.player;
            }
            var10_7 = v5.containerMenu.getSlot(var4_1).getItem();
            var11_8 = ClientComponent125.l.player.containerMenu.getSlot(var3_2).getItem();
            var12_9 = ClientComponent125.l.player.tickCount;
            ClientComponent125.b.lock();
            try {
                block18: {
                    ClientComponent125.a.add(new ItemHelper4(var3_2, var10_7, var12_9, "push", var4_1));
                    ClientComponent125.a.add(new ItemHelper4(var4_1, var11_8, var12_9, "push", var3_2));
                    v7 = PacketComponent2.b;
                    if (var9_6 == null) break block18;
                    if (v7) ** GOTO lbl58
                    v7 = PacketComponent2.c;
                }
                
                if (!v7) break block17;
lbl58:
                // 2 sources

                v8 = new Object[3];
                v8[2] = var7_5;
                v8[1] = new Object[0];
                v8[0] = "[SilentQ @%d] queued PUSH: slot %d -> %s, slot %d -> %s (total=%d)".formatted(new Object[]{var12_9, var3_2, ZkmStringPool.a("\u00fd", (Object)var10_7.getHoverName(), (long)8795983886083522342L, (long)var1_3), var4_1, ZkmStringPool.a("\u00fd", (Object)var11_8.getHoverName(), (long)8795983886083522342L, (long)var1_3), ClientComponent125.a.size()});
                ChatImpl.c(v8);
            
            }
            finally {
                ClientComponent125.b.unlock();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    public static void b(Object[] var0) {
        block17: {
            block15: {
                block16: {
                    block13: {
                        block14: {
                            var1_1 = (Long)var0[0];
                            var4_2 = (Integer)var0[1];
                            var3_3 = (Integer)var0[2];
                            v0 = var1_1 = ClientComponent125.c ^ var1_1;
                            var5_4 = v0 ^ 65750571045116L;
                            var7_5 = v0 ^ 26559508916635L;
                            var9_6 = ZkmStringPool.a("r", (long)-3565890602479114814L, (long)var1_1);
                            
                            v1 = new Object[1];
                            v1[0] = var5_4;
                            v2 = ClientComponent125.a(v1);
                            if (var9_6 == null) break block13;
                            if (v2 != 0) break block14;
                        
                            return;
                        }
                        v2 = var3_3;
                    }
                    
                    if (v2 < 9) {
                        var3_3 += 36;
                    }
                
                    
                    v5 = ClientComponent125.l.player;
                    if (var9_6 == null) break block15;
                    if (v5 != null) break block16;
                
                    return;
                }
                v5 = ClientComponent125.l.player;
            }
            var10_7 = v5.containerMenu.getSlot(var4_2).getItem();
            var11_8 = ClientComponent125.l.player.containerMenu.getSlot(var3_3).getItem();
            var12_9 = ClientComponent125.l.player.tickCount;
            ClientComponent125.b.lock();
            try {
                block18: {
                    ClientComponent125.a.add(new ItemHelper4(var4_2, var10_7, var12_9, "pop", var4_2));
                    ClientComponent125.a.add(new ItemHelper4(var3_3, var11_8, var12_9, "pop", var3_3));
                    v7 = PacketComponent2.b;
                    if (var9_6 == null) break block18;
                    if (v7) ** GOTO lbl58
                    v7 = PacketComponent2.c;
                }
                
                if (!v7) break block17;
lbl58:
                // 2 sources

                v8 = new Object[3];
                v8[2] = var7_5;
                v8[1] = new Object[0];
                v8[0] = "[SilentQ @%d] queued POP: slot %d -> %s, slot %d -> %s (total=%d)".formatted(new Object[]{var12_9, var4_2, ZkmStringPool.a("\u00fd", (Object)var10_7.getHoverName(), (long)-3499923122221561254L, (long)var1_1), var3_3, ZkmStringPool.a("\u00fd", (Object)var11_8.getHoverName(), (long)-3499923122221561254L, (long)var1_1), ClientComponent125.a.size()});
                ChatImpl.c(v8);
            
            }
            finally {
                ClientComponent125.b.unlock();
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean c(Object[] var0) {
        block67: {
            var3_1 = (Integer)var0[0];
            var4_2 = (ItemStack)var0[1];
            var1_3 = (Long)var0[2];
            var5_4 = (var1_3 = ClientComponent125.c ^ var1_3) ^ 114533506469697L;
            var7_5 = ZkmStringPool.a("r", (long)2907382998535750424L, (long)var1_3);
            
            v0 = ClientComponent125.a;
        
            {
                if (!v0.isEmpty()) break block67;
                return false;
            }
        }
        var8_6 = ClientComponent125.a.iterator();
        while (var8_6.hasNext()) {
            block70: {
                block69: {
                    block68: {
                        var9_7 = (ItemHelper4)var8_6.next();
                        
                        v3 = var9_7;
                    
                        {
                            if (v3.a != var3_1) continue;
                        }
                        
                        v7 = var9_7.b;
                    
                        {
                            if (v7.getItem() != var4_2.getItem()) continue;
                        }
                        var10_8 = var4_2.getCount();
                        var11_10 = var9_7.b.getCount();
                        
                        v10 = var10_8;
                    
                        if (v10 == var11_10 || ClientComponent125.l.player == null || (var13_13 = ClientComponent125.l.player.inventoryMenu.getSlot(var12_12 = var9_7.e).getItem()).getItem() != var4_2.getItem()) break block69;
                        var14_14 = var13_13.getCount();
                        var15_15 = var14_14 - (var11_10 - var10_8);
                        
                        
                        if (var15_15 <= 0) {
                        }
                        ** GOTO lbl72
                    
                        ClientComponent125.l.player.inventoryMenu.getSlot(var12_12).setByPlayer(ItemStack.EMPTY);
                    
                        
                        break block68;
lbl72:
                        // 1 sources

                        var13_13.setCount(var15_15);
                    
                    }
                    
                    if (!PacketComponent2.b) {
                    }
                    ** GOTO lbl89
                
                    
                    
                    if (!PacketComponent2.c) break block69;
                
lbl89:
                    // 2 sources

                    v19 = new Object[3];
                    v19[2] = var5_4;
                    v19[1] = new Object[0];
                    v19[0] = "[SilentQ @%d] COUNT FIX clientSlot %d: %d -> %d (server=%d, expected=%d)".formatted(new Object[]{ClientComponent125.l.player.tickCount, var12_12, var14_14, Math.max(0, var15_15), var10_8, var11_10});
                    ChatImpl.c(v19);
                
                }
                
                if (!PacketComponent2.b) {
                }
                ** GOTO lbl-1000
            
                
                
                if (!PacketComponent2.c) break block70;
            
            
lbl-1000:
                // 2 sources

                {
                    if (ClientComponent125.l.player == null) break block70;
                }
                v25 = new Object[3];
                v25[2] = var5_4;
                v25[1] = new Object[0];
                v25[0] = "[SilentQ @%d] CANCEL slot %d = %s (matched %s@%d, remaining=%d)".formatted(new Object[]{ClientComponent125.l.player.tickCount, var3_1, ZkmStringPool.a("\u00fd", (Object)var4_2.getHoverName(), (long)3006071917839985792L, (long)var1_3), var9_7.d, var9_7.c, ClientComponent125.a.size() - 1});
                ChatImpl.c(v25);
            }
            var8_6.remove();
            return true;
        }
        
        if (!PacketComponent2.b) {
        }
        ** GOTO lbl138
    
        
        
        if (PacketComponent2.c == false) return false;
    
lbl138:
        // 2 sources

        if (ClientComponent125.l.player == null) return false;
    
        var9_7 = new StringBuilder();
        var10_9 = 0;
        while (true) {
            block71: {
                if (var10_9 >= ClientComponent125.a.size()) {
                    v29 = new Object[3];
                    v29[2] = var5_4;
                    v29[1] = new Object[0];
                    v29[0] = "[SilentQ @%d] PASS slot %d = %s (no match in %d entries: [%s])".formatted(new Object[]{ClientComponent125.l.player.tickCount, var3_1, ZkmStringPool.a("\u00fd", (Object)var4_2.getHoverName(), (long)3006071917839985792L, (long)var1_3), ClientComponent125.a.size(), var9_7});
                    ChatImpl.c(v29);
                    return false;
                }
                var11_11 = (ItemHelper4)ClientComponent125.a.get(var10_9);
                
                
                v30 = var10_9;
            
            
                {
                    if (v30 <= 0) break block71;
                }
                var9_7.append(", ");
            }
            var9_7.append("s%d=%s(%s)".formatted(new Object[]{var11_11.a, ZkmStringPool.a("\u00fd", (Object)var11_11.b.getHoverName(), (long)3006071917839985792L, (long)var1_3), var11_11.d}));
            ++var10_9;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void c(Object[] var0) {
        block17: {
            var1_1 = (Long)var0[0];
            var3_2 = (var1_1 = ClientComponent125.c ^ var1_1) ^ 134731193764715L;
            var5_3 = ZkmStringPool.a("r", (long)3202916737263454002L, (long)var1_1);
            
            if (ClientComponent125.l.player == null) return;
        
            {
                if (!ClientComponent125.a.isEmpty()) break block17;
            }
            return;
        }
        var6_4 = ClientComponent125.l.player.tickCount;
        var7_5 = ClientComponent125.a.iterator();
        while (var7_5.hasNext() != false) {
            block18: {
                var8_6 = (ItemHelper4)var7_5.next();
                
                v2 = var6_4 - var8_6.c;
            
                {
                    if (v2 <= 40) continue;
                }
                
                if (!PacketComponent2.b) {
                }
                ** GOTO lbl39
            
                
                if (!PacketComponent2.c) break block18;
lbl39:
                // 2 sources

                v6 = new Object[3];
                v6[2] = var3_2;
                v6[1] = new Object[0];
                v6[0] = "[SilentQ @%d] STALE removed: slot %d = %s (%s@%d)".formatted(new Object[]{var6_4, var8_6.a, ZkmStringPool.a("\u00fd", (Object)var8_6.b.getHoverName(), (long)3286964554497992874L, (long)var1_1), var8_6.d, var8_6.c});
                ChatImpl.c(v6);
            
            }
            var7_5.remove();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    public static boolean d(Object[] var0) {
        block24: {
            block23: {
                var3_1 = (Long)var0[0];
                var1_2 = (Integer)var0[1];
                var2_3 = (ItemStack)var0[2];
                v0 = var3_1 = ClientComponent125.c ^ var3_1;
                var5_4 = v0 ^ 112388759836597L;
                var7_5 = v0 ^ 70243646253678L;
                var9_6 = v0 ^ 49760343109188L;
                var11_7 = ZkmStringPool.a("r", (long)-3906251895590542709L, (long)var3_1);
                v1 = new Object[1];
                v1[0] = var5_4;
                v2 = ClientComponent125.a(v1);
                {
                    catch (MatchException v3) {
                        throw ZkmStringPool.a("r", (Object)v3, (long)-3992561539630673479L, (long)var3_1);
                    }
                }
                
                if (v2) break block23;
                return false;
            
            }
            if (var1_2 < 0) ** GOTO lbl39
            {
                catch (MatchException v5) {
                    throw ZkmStringPool.a("r", (Object)v5, (long)-3992561539630673479L, (long)var3_1);
                }
            }
            ** try [egrp 3[TRYBLOCK] [9 : 132->154)] { 
            {
lbl31:
                // 1 sources

                if (var1_2 < 9) {
                }
                ** GOTO lbl39
            }
lbl34:
            // 1 sources

            catch (MatchException v6) {
                throw ZkmStringPool.a("r", (Object)v6, (long)-3992561539630673479L, (long)var3_1);
            }
            var12_8 = 36 + var1_2;
            
            break block24;
lbl39:
            // 2 sources

            v7 = var1_2;
        
            
            v9 = 9;
        
            if (v7 < v9) ** GOTO lbl62
            {
                catch (MatchException v11) {
                    throw ZkmStringPool.a("r", (Object)v11, (long)-3992561539630673479L, (long)var3_1);
                }
            }
            ** try [egrp 7[TRYBLOCK] [15 : 205->227)] { 
            {
lbl54:
                // 1 sources

                if (var1_2 <= 35) {
                }
                ** GOTO lbl62
            }
lbl57:
            // 1 sources

            catch (MatchException v12) {
                throw ZkmStringPool.a("r", (Object)v12, (long)-3992561539630673479L, (long)var3_1);
            }
            var12_8 = var1_2;
            
            break block24;
lbl62:
            // 2 sources

            v13 = var1_2;
        
            var12_8 = v13;
        }
        ClientComponent125.b.lock();
        try {
            v15 = new Object[1];
            v15[0] = var9_6;
            ClientComponent125.c(v15);
            v16 = new Object[3];
            v16[2] = var7_5;
            v16[1] = var2_3;
            v16[0] = var12_8;
            var13_9 = ClientComponent125.c(v16);
            return var13_9;
        }
        finally {
            ClientComponent125.b.unlock();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    public static void d(Object[] var0) {
        var2_1 = (Long)var0[0];
        var1_2 = (List)var0[1];
        v0 = var2_1 = ClientComponent125.c ^ var2_1;
        var4_3 = v0 ^ 114186271521070L;
        var6_4 = v0 ^ 74979145187401L;
        var8_5 = ZkmStringPool.a("r", (long)7444790437729831952L, (long)var2_1);
        
        v1 = new Object[1];
        v1[0] = var4_3;
        if (!ClientComponent125.a(v1)) {
            return;
        }
    
        
        if (ClientComponent125.l.player == null) {
            return;
        }
    
        ClientComponent125.b.lock();
        try {
            if (ClientComponent125.a.isEmpty()) {
                return;
            }
            var9_6 = new HashSet<Integer>();
            for (ItemHelper4 var11_8 : ClientComponent125.a) {
                
                var9_6.add(var11_8.a);
            
            }
            var10_7 = var9_6.iterator();
            while (var10_7.hasNext()) {
                block45: {
                    block41: {
                        block44: {
                            block43: {
                                var11_9 = (Integer)var10_7.next();
                                
                                if (var11_9 < 0) continue;
                            
                                if (var11_9 >= var1_2.size()) continue;
                                var12_10 = (ItemStack)var1_2.get(var11_9);
                                var13_11 = ClientComponent125.l.player.inventoryMenu.getSlot(var11_9).getItem();
                                v6 = var12_10;
                                {
                                    catch (MatchException v7) {
                                        throw ZkmStringPool.a("r", (Object)v7, (long)7353414484491304738L, (long)var2_1);
                                    }
                                }
                                
                                if (v6.getItem() != var13_11.getItem()) break block41;
                                v8 = var12_10;
                            
                                if (v8.getCount() == var13_11.getCount()) ** GOTO lbl97
                                {
                                    catch (MatchException v10) {
                                        throw ZkmStringPool.a("r", (Object)v10, (long)7353414484491304738L, (long)var2_1);
                                    }
                                }
                                v11 = var12_10.isEmpty();
                                
                                block47: {
                                    if (!v11) break block43;
                                    break block47;
                                    catch (MatchException v12) {
                                        throw ZkmStringPool.a("r", (Object)v12, (long)7353414484491304738L, (long)var2_1);
                                    }
                                }
                                var1_2.set(var11_9, ItemStack.EMPTY);
                            
                            }
                            
                            if (PacketComponent2.b) break block44;
                        
                            if (!PacketComponent2.c) continue;
                            {
                                catch (MatchException v15) {
                                    throw ZkmStringPool.a("r", (Object)v15, (long)7353414484491304738L, (long)var2_1);
                                }
                            }
                        }
                        
                        v16 = new Object[3];
                        v16[2] = var6_4;
                        v16[1] = new Object[0];
                        v16[0] = "[SilentQ @%d] filterInventorySync: slot %d KEEP server count %s x%d (client had x%d)".formatted(new Object[]{ClientComponent125.l.player.tickCount, var11_9, ZkmStringPool.a("\u00fd", (Object)var12_10.getHoverName(), (long)7403806049956160392L, (long)var2_1), var12_10.getCount(), var13_11.getCount()});
                        ChatImpl.c(v16);
                        continue;
lbl97:
                        // 1 sources

                        var1_2.set(var11_9, var13_11.copy());
                    
                        continue;
                        {
                            catch (MatchException v18) {
                                throw ZkmStringPool.a("r", (Object)v18, (long)7353414484491304738L, (long)var2_1);
                            }
                        }
                    }
                    ** try [egrp 15[TRYBLOCK] [53 : 606->628)] { 
                    {
lbl109:
                        // 1 sources

                        if (!PacketComponent2.b) {
                        }
                        ** GOTO lbl117
                    }
lbl112:
                    // 1 sources

                    catch (MatchException v19) {
                        throw ZkmStringPool.a("r", (Object)v19, (long)7353414484491304738L, (long)var2_1);
                    }
                    
                    if (!PacketComponent2.c) break block45;
lbl117:
                    // 2 sources

                    v20 = new Object[3];
                    v20[2] = var6_4;
                    v20[1] = new Object[0];
                    v20[0] = "[SilentQ @%d] filterInventorySync: slot %d server=%s -> client=%s (item mismatch, replacing)".formatted(new Object[]{ClientComponent125.l.player.tickCount, var11_9, ZkmStringPool.a("\u00fd", (Object)var12_10.getHoverName(), (long)7403806049956160392L, (long)var2_1), ZkmStringPool.a("\u00fd", (Object)var13_11.getHoverName(), (long)7403806049956160392L, (long)var2_1)});
                    ChatImpl.c(v20);
                
                }
                var1_2.set(var11_9, var13_11.copy());
            }
        }
        finally {
            ClientComponent125.b.unlock();
        }
    }

    static {
        c = 19880767114237L;
        f = new HashMap(13);
        a = new ArrayList();
        b = new ReentrantLock();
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

