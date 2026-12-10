/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Shorts
 *  com.google.common.primitives.SignedBytes
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.network.HashedPatchMap$HashGenerator
 *  net.minecraft.network.HashedStack
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundContainerClickPacket
 *  net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.ContainerInput
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.gui.components;

import com.google.common.primitives.Shorts;
import com.google.common.primitives.SignedBytes;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.PushContinuingMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.SilentAltMode2;
import dev.boze.client.gui.components.ClientComponent125;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.gui.components.ClientComponent93;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.DoubleHand;
import dev.boze.client.systems.modules.combat.Offhand;
import dev.boze.client.systems.modules.combat.Surround;
import dev.boze.client.utils.ItemHelper5;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.DataRecord15;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.HashedPatchMap;
import net.minecraft.network.HashedStack;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PacketComponent2
implements MinecraftAccessor {
    public static boolean a;
    public static boolean b;
    public static boolean c;
    private static boolean d;
    private static boolean e;
    private static boolean f;
    private static boolean g;
    private static final ArrayDeque h;
    private static Module i;
    private static int j;
    private static int k;
    public static int m;
    public static int[] n;
    private static final List o;
    private static boolean p;
    private static final long r;
    private static final Map u;
    private static final long y;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        String string;
        block6: {
            long l2 = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = (l2 = r ^ l2) ^ 0x2F6D0A4A61C8L;
            CallSite callSite = ZkmStringPool.a("r", (long)-8732376147166859887L, (long)l2);
            
            if (!a) return;
        
            {
                localPlayer = PacketComponent2.l.player;
                if (callSite == null) break block6;
            }
            if (localPlayer == null) {
                return;
            }
            localPlayer = PacketComponent2.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[Swap @" + localPlayer.tickCount + "] " + string;
        ChatImpl.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] var0) {
        block10: {
            block9: {
                var2_1 = (Long)var0[0];
                var1_2 = (String)var0[1];
                var4_3 = (var2_1 = PacketComponent2.r ^ var2_1) ^ 38774992520164L;
                var6_4 = ZkmStringPool.a("r", (long)2665095239666749373L, (long)var2_1);
                
                v0 = PacketComponent2.b;
                if (var6_4 == null) break block9;
                if (!v0) {
                }
                ** GOTO lbl-1000
            
                v0 = PacketComponent2.c;
            }
            
            if (v0 == false) return;
        
lbl-1000:
            // 2 sources

            {
                v4 = PacketComponent2.l.player;
                if (var6_4 == null) break block10;
            }
            if (v4 == null) {
                return;
            }
            v4 = PacketComponent2.l.player;
        }
        v5 = new Object[3];
        v5[2] = var4_3;
        v5[1] = new Object[0];
        v5[0] = "[Swap.T @" + v4.tickCount + "] " + var1_2;
        ChatImpl.c(v5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void c(Object[] var0) {
        block24: {
            block25: {
                block23: {
                    var1_1 = (Long)var0[0];
                    var3_2 = (var1_1 = PacketComponent2.r ^ var1_1) ^ 116959122206295L;
                    var5_3 = ZkmStringPool.a("r", (long)2481620740068133169L, (long)var1_1);
                    
                    v0 = PacketComponent2.b;
                    if (var5_3 == null) break block23;
                    if (!v0) {
                    }
                    ** GOTO lbl31
                
                    v0 = PacketComponent2.c;
                }
                
                if (var5_3 == null) break block24;
            
                {
                    if (!v0) break block25;
lbl31:
                    // 2 sources

                    if (PacketComponent2.l.player == null) break block25;
                }
                if (!PacketComponent2.h.isEmpty()) ** GOTO lbl-1000
                
                
                if (PacketComponent2.j == -1) break block25;
            
            
lbl-1000:
                // 2 sources

                {
                    v9 = "=== TICK START @%d === altStack=%d, top=%s, silent=%s";
                    v10 = new Object[4];
                    v10[0] = PacketComponent2.l.player.tickCount;
                    v10[1] = PacketComponent2.h.size();
                    v11 = v10;
                    v12 = v10;
                    v13 = 2;
                    v14 = PacketComponent2.h.isEmpty() != false ? "empty" : "%s/s%d".formatted(new Object[]{((ItemHelper5)PacketComponent2.h.peek()).a.c, ((ItemHelper5)PacketComponent2.h.peek()).c});
                }
                
                v11[v13] = v14;
                v15 = v12;
                v16 = v12;
                v17 = 3;
                v18 = PacketComponent2.i != null ? "%s/s%d".formatted(new Object[]{PacketComponent2.i.c, PacketComponent2.k}) : "none";
            
                v15[v17] = v18;
                v20 = new Object[2];
                v20[1] = v9.formatted(v16);
                v20[0] = var3_2;
                PacketComponent2.b(v20);
            }
            PacketComponent2.d = false;
            PacketComponent2.e = false;
            PacketComponent2.f = false;
            v0 = false;
        }
        PacketComponent2.g = v0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void d(Object[] var0) {
        block48: {
            block50: {
                block53: {
                    block49: {
                        block44: {
                            block45: {
                                block52: {
                                    block47: {
                                        block51: {
                                            block46: {
                                                var1_1 = (Long)var0[0];
                                                v0 = var1_1 = PacketComponent2.r ^ var1_1;
                                                var3_2 = v0 ^ 3634029536614L;
                                                var5_3 = v0 ^ 10711932005214L;
                                                var7_4 = v0 ^ 4854040151266L;
                                                var9_5 = v0 ^ 135171708690362L;
                                                var11_6 = v0 ^ 43727523829280L;
                                                var13_7 = ZkmStringPool.a("r", (long)5243618093195371396L, (long)var1_1);
                                                
                                                v1 = PacketComponent2.d;
                                            
                                                {
                                                    if (!v1) ** GOTO lbl-1000
                                                    var14_8 = PacketComponent2.e != false ? PushContinuingMode.PUSH : PushContinuingMode.CONTINUING;
                                                }
                                                
                                                break block44;
                                            
lbl-1000:
                                                // 1 sources

                                                {
                                                    v7 = PacketComponent2.h.isEmpty();
                                                }
                                                
                                                if (v7) break block45;
                                                v8 = PacketComponent2.h.peek();
                                            
                                                var15_9 /* !! */  = (ItemHelper5)v8;
                                                
                                                v10 = "tickEnd alt: no request, stack depth %d, top=%s/s%d";
                                                v11 = new Object[3];
                                                v11[0] = PacketComponent2.h.size();
                                                v12 = v11;
                                                v13 = v11;
                                                v14 = 1;
                                                if (var15_9 /* !! */  == null) break block46;
                                            
                                                v16 = var15_9 /* !! */ .a.c;
                                                break block51;
                                            }
                                            v16 = "?";
                                        }
                                        
                                        v12[v14] = v16;
                                        v17 = v13;
                                        v18 = v13;
                                        v19 = 2;
                                        if (var15_9 /* !! */  == null) break block47;
                                    
                                        v21 = var15_9 /* !! */ .c;
                                        break block52;
                                    }
                                    v21 = -1;
                                }
                                v17[v19] = v21;
                                v22 = new Object[2];
                                v22[1] = v10.formatted(v18);
                                v22[0] = var7_4;
                                PacketComponent2.b(v22);
                                v23 = new Object[1];
                                v23[0] = var9_5;
                                PacketComponent2.l(v23);
                                var14_8 = PushContinuingMode.SWAP_BACK;
                                break block44;
                            }
                            var14_8 = PushContinuingMode.IDLE;
                        }
                        var15_9 /* !! */  = PushContinuingMode.IDLE;
                        
                        v24 = PacketComponent2.j;
                    
                        {
                            if (v24 == -1) break block48;
                            if (PacketComponent2.i == null) break block49;
                        }
                        
                        if (ZkmStringPool.a("\u00fd", (Object)PacketComponent2.i, (Object)new Object[0], (long)5410658886697116299L, (long)var1_1) != false) break block49;
                    
                        v29 = true;
                        break block53;
                    }
                    v29 = false;
                }
                var16_10 = v29;
                
                if (PacketComponent2.f) {
                }
                ** GOTO lbl-1000
            
                if (var16_10) ** GOTO lbl-1000
                var15_9 /* !! */  = PushContinuingMode.CONTINUING;
                
                break block48;
            
lbl-1000:
                // 2 sources

                {
                    v33 = "tickEnd silent: popping %s slot %d (moduleOff=%b)";
                    v34 = new Object[3];
                    v34[0] = PacketComponent2.i != null ? PacketComponent2.i.c : "?";
                    v34[1] = PacketComponent2.k;
                    v34[2] = var16_10;
                }
                v35 = new Object[2];
                v35[1] = v33.formatted(v36);
                v35[0] = var7_4;
                PacketComponent2.b(v35);
                v37 = new Object[1];
                v37[0] = var3_2;
                PacketComponent2.j(v37);
                var17_11 = PacketComponent2.i;
                
                PacketComponent2.i = null;
                PacketComponent2.j = -1;
                PacketComponent2.k = -1;
                if (var17_11 == null) break block50;
            
                
                if (var17_11 != DoubleHand.x) {
                    v39 = new Object[1];
                    v39[0] = var5_3;
                    ZkmStringPool.a("\u00fd", (Object)DoubleHand.x, (Object)v39, (long)5198658350999905623L, (long)var1_1);
                }
            
            }
            var15_9 /* !! */  = PushContinuingMode.SWAP_BACK;
        }
        
        if (PacketComponent2.a == false) return;
        v41 = new Object[3];
        v41[2] = var15_9 /* !! */ ;
        v41[1] = var11_6;
        v41[0] = var14_8;
        PacketComponent2.e(v41);
        return;
    
    }

    /*
     * Exception decompiling
     */
    private static void e(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void f(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        ItemStack itemStack = (ItemStack)objectArray[2];
        ItemStack itemStack2 = (ItemStack)objectArray[3];
        String string = (String)objectArray[4];
        long l = (Long)objectArray[5];
        long l2 = (l = r ^ l) ^ 0x381201665F6CL;
        List list = o;
        synchronized (list) {
            o.add(new DataRecord15(n, itemStack2, System.currentTimeMillis(), string));
            o.add(new DataRecord15(n2, itemStack, System.currentTimeMillis(), string));
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "Expected: slot %d -> %s, slot %d -> %s [%s]".formatted(n, ZkmStringPool.a("\u00fd", (Object)itemStack2.getHoverName(), (long)8109168304993564094L, (long)l), n2, ZkmStringPool.a("\u00fd", (Object)itemStack.getHoverName(), (long)8109168304993564094L, (long)l), string);
        objectArray2[0] = l2;
        PacketComponent2.a(objectArray2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public static boolean a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        ItemStack itemStack = (ItemStack)objectArray[2];
        long l2 = l = r ^ l;
        long l3 = l2 ^ 0x4D93790A0D0DL;
        long l4 = l2 ^ 0x58DEFEBFA91EL;
        List list = o;
        synchronized (list) {
            CallSite callSite = ZkmStringPool.a("r", (long)2523800367134263367L, (long)l);
            Iterator iterator = o.iterator();
            while (iterator.hasNext()) {
                DataRecord15 dataRecord15;
                block16: {
                    boolean bl;
                    int n2;
                    dataRecord15 = (DataRecord15)iterator.next();
                    
                    n2 = dataRecord15.a;
                
                    {
                        catch (MatchException matchException) {
                            throw ZkmStringPool.a("r", (Object)matchException, (long)2482728840959323360L, (long)l);
                        }
                    }
                    
                    if (n2 != n) continue;
                    bl = ItemStack.isSameItemSameComponents((ItemStack)dataRecord15.b, (ItemStack)itemStack);
                
                    
                    if (bl) {
                    }
                    break block16;
                
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = "Expected update matched: slot %d = %s [%s]".formatted(n, ZkmStringPool.a("\u00fd", (Object)itemStack.getHoverName(), (long)2515533184764159967L, (long)l), dataRecord15.d);
                    objectArray2[0] = l3;
                    PacketComponent2.a(objectArray2);
                    iterator.remove();
                    return true;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = "UNEXPECTED content at slot %d: expected %s, got %s [%s]".formatted(n, ZkmStringPool.a("\u00fd", (Object)dataRecord15.b.getHoverName(), (long)2515533184764159967L, (long)l), ZkmStringPool.a("\u00fd", (Object)itemStack.getHoverName(), (long)2515533184764159967L, (long)l), dataRecord15.d);
                objectArray3[0] = l3;
                PacketComponent2.a(objectArray3);
                
                if (a) {
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = new Object[0];
                    objectArray4[1] = l4;
                    objectArray4[0] = "[Swap] Unexpected item at slot %d: expected %s, got %s".formatted(n, ZkmStringPool.a("\u00fd", (Object)dataRecord15.b.getHoverName(), (long)2515533184764159967L, (long)l), ZkmStringPool.a("\u00fd", (Object)itemStack.getHoverName(), (long)2515533184764159967L, (long)l));
                    ChatImpl.f(objectArray4);
                }
            
                iterator.remove();
                return false;
            }
            return false;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public static void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = r ^ l;
        long l3 = l2 ^ 0x480C1DE711DL;
        long l4 = l2 ^ 0x11CD466BD50EL;
        List list = o;
        synchronized (list) {
            CallSite callSite = ZkmStringPool.a("r", (long)6851696990172853335L, (long)l);
            long l5 = System.currentTimeMillis();
            Iterator iterator = o.iterator();
            while (iterator.hasNext()) {
                block14: {
                    String string;
                    boolean bl;
                    DataRecord15 dataRecord15 = (DataRecord15)iterator.next();
                    long l6 = l5 - dataRecord15.c - y;
                    long l7 = l6 == 0L ? (byte)0 : (l6 < 0L ? (byte)-1 : 1);
                    {
                        catch (MatchException matchException) {
                            throw ZkmStringPool.a("r", (Object)matchException, (long)6801602748072268016L, (long)l);
                        }
                    }
                    if (l7 <= 0) continue;
                    
                    block15: {
                        break block15;
                        catch (MatchException matchException) {
                            throw ZkmStringPool.a("r", (Object)matchException, (long)6801602748072268016L, (long)l);
                        }
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = "TIMEOUT: expected slot %d (%s) never arrived [%s]".formatted(dataRecord15.a, ZkmStringPool.a("\u00fd", (Object)dataRecord15.b.getHoverName(), (long)6843414286845828047L, (long)l), dataRecord15.d);
                    objectArray2[0] = l3;
                    PacketComponent2.a(objectArray2);
                    bl = a;
                
                    
                    if (bl) {
                        string = "[Swap] Timeout: slot %d update never arrived [%s]".formatted(dataRecord15.a, dataRecord15.d);
                    }
                    break block14;
                
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = new Object[0];
                    objectArray3[1] = l4;
                    objectArray3[0] = string;
                    ChatImpl.f(objectArray3);
                }
                iterator.remove();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public static boolean b(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        l = r ^ l;
        List list = o;
        synchronized (list) {
            CallSite callSite = ZkmStringPool.a("r", (long)8106324651288206142L, (long)l);
            for (DataRecord15 dataRecord15 : o) {
                boolean bl;
                int n2;
                
                n2 = dataRecord15.a;
            
                {
                    catch (MatchException matchException) {
                        throw ZkmStringPool.a("r", (Object)matchException, (long)8146247461647695769L, (long)l);
                    }
                }
                
                if (n2 != n) continue;
                bl = true;
            
                return bl;
            }
            return false;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized boolean c(Object[] objectArray) {
        byte n;
        long l = (Long)objectArray[0];
        l = r ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)6980309480913013662L, (long)l);
        
        n = j;
        if (callSite == null) return n != 0;
    
        {
            if (n != -1) return 1 != 0;
            if (h.isEmpty()) return 0 != 0;
        }
        return 1 != 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static synchronized int a(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        block10: {
            block11: {
                l = (Long)objectArray[0];
                l = r ^ l;
                callSite = ZkmStringPool.a("r", (long)2837407388469939233L, (long)l);
                
                n = j;
                if (callSite == null) break block10;
            
                if (n == -1) break block11;
                return j;
            }
            n = h.isEmpty() ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n != 0) return -1;
        return ((ItemHelper5)PacketComponent2.h.peek()).b;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static synchronized boolean d(Object[] objectArray) {
        byte n;
        long l = (Long)objectArray[0];
        l = r ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)6705586119877178958L, (long)l);
        
        n = j;
        if (callSite == null) return n != 0;
    
        if (n == -1) return 0 != 0;
        return 1 != 0;
    }

    public static synchronized String a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = r ^ l) ^ 0x7522D0867695L;
        try {
            if (PacketComponent2.l.player == null) {
                return "no player";
            }
        }
        catch (Throwable throwable) {
            throw ZkmStringPool.a("r", (Object)throwable, (long)2814840979831744900L, (long)l);
        }
        try {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            return PacketComponent2.b(objectArray2);
        }
        catch (Throwable throwable) {
            return "diagState failed: " + String.valueOf(throwable);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String b(Object[] objectArray) {
        StringBuilder stringBuilder;
        block32: {
            long l;
            long l2;
            long l3;
            block33: {
                ItemStack itemStack;
                StringBuilder stringBuilder2;
                block31: {
                    block30: {
                        String string;
                        StringBuilder stringBuilder3;
                        block34: {
                            block29: {
                                block28: {
                                    l3 = (Long)objectArray[0];
                                    long l4 = l3 = r ^ l3;
                                    l2 = l4 ^ 0x74515C5A1D2EL;
                                    l = l4 ^ 0x4838F1D321B8L;
                                    stringBuilder = new StringBuilder();
                                    CallSite callSite = ZkmStringPool.a("r", (long)-563978169692974227L, (long)l3);
                                    
                                    stringBuilder.append("silent{");
                                
                                    {
                                        if (j != -1) break block28;
                                    }
                                    stringBuilder.append("none");
                                    break block33;
                                }
                                stringBuilder3 = stringBuilder.append("mod=");
                                
                                if (i == null) break block29;
                            
                                string = PacketComponent2.i.c;
                                break block34;
                            }
                            string = "?";
                        }
                        
                        stringBuilder2 = stringBuilder3.append(string).append(" prio=").append(j).append(" serverSlot=").append(k).append(" item=");
                        if (k < 0) break block30;
                    
                        
                        if (k > 8) break block30;
                        itemStack = PacketComponent2.l.player.getInventory().getItem(k);
                        break block31;
                    
                    }
                    itemStack = ItemStack.EMPTY;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = itemStack;
                stringBuilder2.append(PacketComponent2.c(objectArray2)).append(" clientSlotBefore=").append(m);
            }
            
            stringBuilder.append("}");
            stringBuilder.append(" alt{depth=").append(h.size());
            if (h.isEmpty()) break block32;
        
            int n = 0;
            for (ItemHelper5 itemHelper5 : h) {
                String string;
                Module module;
                StringBuilder stringBuilder4;
                String string2;
                int n2;
                StringBuilder stringBuilder5;
                
                
                stringBuilder5 = stringBuilder.append(" [");
                n2 = n;
            
            
                {
                    string2 = n2 == 0 ? "top" : String.valueOf(n);
                }
                
                stringBuilder4 = stringBuilder5.append(string2).append("]=");
                module = itemHelper5.a;
            
                {
                    string = module != null ? itemHelper5.a.c : "?";
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l;
                objectArray3[0] = itemHelper5.c;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l2;
                objectArray4[0] = PacketComponent2.b(objectArray3);
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l;
                objectArray5[0] = itemHelper5.d;
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = l2;
                objectArray6[0] = PacketComponent2.b(objectArray5);
                stringBuilder4.append(string).append(" src=").append(itemHelper5.c).append(" hotbar=").append(itemHelper5.d).append(" prio=").append(itemHelper5.b).append(" released=").append(itemHelper5.g).append(" srcItemNow=").append(PacketComponent2.c(objectArray4)).append(" hotbarItemNow=").append(PacketComponent2.c(objectArray6));
                ++n;
            }
        }
        stringBuilder.append("}");
        stringBuilder.append(" tickFlags{altReq=").append(d).append(" altPush=").append(e).append(" silentReq=").append(f).append(" silentInFlight=").append(g).append("}");
        return stringBuilder.toString();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized ItemStack a(Object[] objectArray) {
        ItemHelper5 itemHelper5;
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = r ^ l) ^ 0x5F99BB0C43DFL;
        CallSite callSite = ZkmStringPool.a("r", (long)-7328676596284428022L, (long)l);
        
        if (PacketComponent2.l.player == null) return ItemStack.EMPTY;
    
        {
            if (n < 0) return ItemStack.EMPTY;
        }
        
        
        if (n > 8) {
            return ItemStack.EMPTY;
        }
    
    
        if (AntiCheat.x.O.a() == false) return PacketComponent2.l.player.getInventory().getItem(n);
        Iterator iterator = h.iterator();
        while (true) {
            int n2;
            if (!iterator.hasNext()) return PacketComponent2.l.player.getInventory().getItem(n);
            itemHelper5 = (ItemHelper5)iterator.next();
            
            n2 = itemHelper5.d;
            continue;
        
            {
                if (n2 != n) continue;
            }
            break;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = itemHelper5.c;
        return PacketComponent2.b(objectArray2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static ItemStack b(Object[] var0) {
        var1_1 = (Integer)var0[0];
        var2_2 = (Long)var0[1];
        var2_2 = PacketComponent2.r ^ var2_2;
        var4_3 = ZkmStringPool.a("r", (long)8164837398706297358L, (long)var2_2);
        v0 = PacketComponent2.l.player;
        if (var4_3 == null) ** GOTO lbl20
        {
            catch (Throwable v1) {
                throw ZkmStringPool.a("r", (Object)v1, (long)8087743579176320681L, (long)var2_2);
            }
        }
        try {
            if (v0 == null) {
                return ItemStack.EMPTY;
            }
        }
        catch (Throwable v2) {
            throw ZkmStringPool.a("r", (Object)v2, (long)8087743579176320681L, (long)var2_2);
        }
        v0 = PacketComponent2.l.player;
lbl20:
        // 2 sources

        var5_4 = v0.containerMenu;
        {
            catch (Throwable var5_5) {
                return ItemStack.EMPTY;
            }
        }
        v3 = var5_4;
        v4 = var1_1;
        v5 = 8;
        if (var4_3 == null) ** GOTO lbl40
        {
            catch (Throwable v6) {
                throw ZkmStringPool.a("r", (Object)v6, (long)8087743579176320681L, (long)var2_2);
            }
        }
        try {
            if (v4 > v5) {
                v7 = var1_1;
                return v3.getSlot(v7).getItem();
            }
            ** GOTO lbl38
        }
        catch (Throwable v8) {
            throw ZkmStringPool.a("r", (Object)v8, (long)8087743579176320681L, (long)var2_2);
lbl38:
            // 1 sources

            v4 = 36;
            v5 = var1_1;
lbl40:
            // 2 sources

            v7 = v4 + v5;
            return v3.getSlot(v7).getItem();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static String c(Object[] objectArray) {
        ItemStack itemStack;
        long l;
        block8: {
            ItemStack itemStack2;
            block9: {
                CallSite callSite;
                block7: {
                    itemStack2 = (ItemStack)objectArray[0];
                    l = (Long)objectArray[1];
                    l = r ^ l;
                    callSite = ZkmStringPool.a("r", (long)5609629381052835480L, (long)l);
                    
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
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)itemStack.getHoverName(), (long)5492077237004224768L, (long)l);
        return callSite;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static synchronized int b(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        block10: {
            block11: {
                l = (Long)objectArray[0];
                l = r ^ l;
                callSite = ZkmStringPool.a("r", (long)-2400947329997654545L, (long)l);
                
                n = j;
                if (callSite == null) break block10;
            
                if (n == -1) break block11;
                return k;
            }
            n = h.isEmpty() ? 1 : 0;
        }
        
        if (callSite == null) return n;
    
        if (n != 0) return -1;
        return ((ItemHelper5)PacketComponent2.h.peek()).c;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized ItemStack c(Object[] var0) {
        block30: {
            block31: {
                block29: {
                    block27: {
                        block28: {
                            var1_1 = (Long)var0[0];
                            var1_1 = PacketComponent2.r ^ var1_1;
                            var3_2 = ZkmStringPool.a("r", (long)7441728748305419271L, (long)var1_1);
                            
                            v0 = PacketComponent2.j;
                            if (var3_2 == null) break block27;
                        
                            {
                                if (v0 == -1) break block28;
                                ** if (PacketComponent2.k == -1) goto lbl23
                            }
lbl22:
                            // 1 sources

                            return PacketComponent2.l.player.getInventory().getItem(PacketComponent2.k);
                        }
                        v0 = (int)PacketComponent2.h.isEmpty();
                    }
                    
                    if (var3_2 == null) break block29;
                
                    {
                        if (v0 != 0) return PacketComponent2.l.player.getMainHandItem();
                        v0 = (int)AntiCheat.x.O.a().booleanValue();
                    }
                }
                
                if (v0 == 0) return PacketComponent2.l.player.getMainHandItem();
                v8 = PacketComponent2.h.peek();
            
                var4_3 = (ItemHelper5)v8;
                var5_4 = var4_3.c;
                var6_5 = PacketComponent2.l.player.containerMenu;
                
                v10 = var6_5;
                v11 = var5_4;
                v12 = 8;
                if (var3_2 == null) break block30;
            
                {
                    if (v11 <= v12) break block31;
                }
                v15 = var5_4;
                return v10.getSlot(v15).getItem();
            }
            v11 = 36;
            v12 = var5_4;
        }
        v15 = v11 + v12;
        return v10.getSlot(v15).getItem();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized Module a(Object[] objectArray) {
        ArrayDeque arrayDeque;
        long l;
        block7: {
            Module module;
            l = (Long)objectArray[0];
            l = r ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)2158651372853196468L, (long)l);
            
            module = i;
            if (callSite == null) return module;
            if (module == null) break block7;
        
            module = i;
            return module;
        }
        
        arrayDeque = h;
    
        {
            if (arrayDeque.isEmpty()) return null;
        }
        return ((ItemHelper5)PacketComponent2.h.peek()).a;
    }

    public static synchronized int c(Object[] objectArray) {
        return h.size();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void h(Object[] var0) {
        block23: {
            block22: {
                block20: {
                    block21: {
                        var2_1 = (Long)var0[0];
                        var1_2 = (Integer)var0[1];
                        v0 = var2_1 = PacketComponent2.r ^ var2_1;
                        var4_3 = v0 ^ 52529323654398L;
                        var6_4 = v0 ^ 102758480364938L;
                        var8_5 = ZkmStringPool.a("r", (long)1366056726829136308L, (long)var2_1);
                        
                        v1 = PacketComponent2.j;
                        if (var8_5 == null) break block20;
                    
                        {
                            if (v1 == -1) break block21;
                            ** if (var1_2 == PacketComponent2.k) goto lbl30
                        }
lbl-1000:
                        // 1 sources

                        {
                            PacketComponent2.i = null;
                            PacketComponent2.j = -1;
                            PacketComponent2.k = -1;
                            PacketComponent2.m = -1;
                        }
                    }
                    v1 = (int)PacketComponent2.h.isEmpty();
                }
                
                if (var8_5 == null) break block22;
                if (v1 != 0) break block23;
            
                v1 = (int)PacketComponent2.g;
            }
            if (v1 == 0) {
                block24: {
                    var9_6 = (ItemHelper5)PacketComponent2.h.peek();
                    
                    if (var8_5 == null) break block24;
                
                    {
                        if (var1_2 == var9_6.d) break block23;
                    }
                    v9 = new Object[2];
                    v9[1] = "Slot changed to %d, force-popping alt stack (was hotbar %d)".formatted(new Object[]{var1_2, var9_6.d});
                    v9[0] = var4_3;
                    PacketComponent2.a(v9);
                }
                v10 = new Object[1];
                v10[0] = var6_4;
                PacketComponent2.l(v10);
            }
        }
    }

    public static synchronized boolean e(Object[] objectArray) {
        Module module = (Module)objectArray[0];
        int n = (Integer)objectArray[1];
        SilentAltMode2 silentAltMode2 = (SilentAltMode2)((Object)objectArray[2]);
        int n2 = (Integer)objectArray[3];
        long l = (Long)objectArray[4];
        long l2 = (l = r ^ l) ^ 0x3715A817B2ACL;
        
        if (silentAltMode2 == SilentAltMode2.Off) {
            return false;
        }
    
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = n2;
        objectArray2[3] = l2;
        objectArray2[2] = silentAltMode2.swapMode;
        objectArray2[1] = n;
        objectArray2[0] = module;
        return PacketComponent2.f(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized boolean f(Object[] var0) {
        block134: {
            block130: {
                block133: {
                    block131: {
                        block136: {
                            block132: {
                                block135: {
                                    block129: {
                                        block128: {
                                            block125: {
                                                block124: {
                                                    block123: {
                                                        var6_1 = (Module)var0[0];
                                                        var4_2 = (Integer)var0[1];
                                                        var1_3 = (SilentAltMode)var0[2];
                                                        var2_4 = (Long)var0[3];
                                                        var5_5 = (Integer)var0[4];
                                                        v0 = var2_4 = PacketComponent2.r ^ var2_4;
                                                        var7_6 = v0 ^ 55451082522188L;
                                                        var9_7 = v0 ^ 68477851196512L;
                                                        var11_8 = v0 ^ 91381518008808L;
                                                        var13_9 = v0 ^ 24952190892504L;
                                                        var15_10 = v0 ^ 19858551305744L;
                                                        var17_11 = v0 ^ 40903595104066L;
                                                        var19_12 = v0 ^ 49195891022774L;
                                                        var21_13 = v0 ^ 115207659660476L;
                                                        var23_14 = ZkmStringPool.a("r", (long)5784637266765855494L, (long)var2_4);
                                                        
                                                        
                                                        if (var1_3 != SilentAltMode.Alt) break block123;
                                                    
                                                    
                                                        {
                                                            v5 = "swap() called: %s, slot=%d, stackDepth=%d, top=%s";
                                                            v6 = new Object[4];
                                                            v6[0] = var6_1.c;
                                                            v6[1] = var5_5;
                                                            v6[2] = PacketComponent2.h.size();
                                                            v7 = v6;
                                                            v6[3] = PacketComponent2.h.isEmpty() != false ? "empty" : "%s/s%d".formatted(new Object[]{((ItemHelper5)PacketComponent2.h.peek()).a.c, ((ItemHelper5)PacketComponent2.h.peek()).c});
                                                        }
                                                        v8 = new Object[2];
                                                        v8[1] = v5.formatted(v7);
                                                        v8[0] = var9_7;
                                                        PacketComponent2.b(v8);
                                                    }
                                                    v9 = new Object[2];
                                                    v9[1] = "Swap Request: Module %s, Priority %d, Mode %s, Slot %s".formatted(new Object[]{var6_1.c, var4_2, var1_3, var5_5});
                                                    v9[0] = var7_6;
                                                    PacketComponent2.a(v9);
                                                    
                                                    v10 = var5_5;
                                                
                                                    {
                                                        if (v10 != -1) break block124;
                                                        return false;
                                                    }
                                                }
                                                v13 = new Object[1];
                                                v13[0] = var19_12;
                                                
                                                
                                                if (!PacketComponent2.j(v13)) break block125;
                                            
                                            
                                                if (!var6_1.q && var1_3 != SilentAltMode.Silent) {
                                                    block127: {
                                                        
                                                        if (var1_3 != SilentAltMode.Alt) break block127;
                                                    
                                                        {
                                                            if (AntiCheat.x.O.a().booleanValue()) break block125;
                                                        }
                                                    }
                                                    v23 = new Object[2];
                                                    v23[1] = "Swap rejected: player action locked (%s)".formatted(new Object[]{var6_1.c});
                                                    v23[0] = var7_6;
                                                    PacketComponent2.a(v23);
                                                    return false;
                                                }
                                            }
                                            
                                            v24 = ZkmStringPool.a("\u00fd", (Object)Offhand.x, (Object)new Object[0], (long)6022649410386426377L, (long)var2_4);
                                        
                                            if (v24 == false) break block128;
                                            
                                            if (Offhand.x.ai == null) break block128;
                                        
                                            {
                                                if (var5_5 == 45) ** GOTO lbl-1000
                                            }
                                            
                                            if (var5_5 != Offhand.x.aj) break block128;
                                        
lbl-1000:
                                            // 2 sources

                                            {
                                                if (var6_1 != Surround.x) return false;
                                            }
                                            v31 = new Object[2];
                                            v31[1] = "Slot is locked by Offhand, not swapping.";
                                            v31[0] = var11_8;
                                            ZkmStringPool.a("r", (Object)v31, (long)5874284896945457544L, (long)var2_4);
                                            return false;
                                        }
                                        
                                        if (var1_3 != SilentAltMode.Normal) break block129;
                                    
                                        {
                                            if (var5_5 < 0) return false;
                                        }
                                        PacketComponent2.l.player.getInventory().setSelectedSlot(var5_5);
                                        ClientComponent81.a = var5_5;
                                        ((ClientPlayerInteractionManagerAccessor)PacketComponent2.l.gameMode).callEnsureHasSentCarriedItem();
                                        return true;
                                    }
                                    
                                    v35 = var5_5;
                                    v36 = PacketComponent2.l.player.getInventory().getSelectedSlot();
                                
                                    {
                                        if (v35 != v36) break block130;
                                    }
                                    
                                    
                                    if (PacketComponent2.j == -1) break block131;
                                
                                
                                    {
                                        if (PacketComponent2.k == var5_5) break block131;
                                    }
                                    if (var1_3 != SilentAltMode.Silent) break block135;
                                    v46 = new Object[2];
                                    v46[1] = "selected slot %d but server on %d, falling through to doNormalSwap for %s".formatted(new Object[]{var5_5, PacketComponent2.k, var6_1.c});
                                    v46[0] = var9_7;
                                    PacketComponent2.b(v46);
                                    break block131;
                                }
                                
                                v47 = "selected slot %d but server on %d, popping silent (%s) for %s";
                                v48 = new Object[4];
                                v48[0] = var5_5;
                                v48[1] = PacketComponent2.k;
                                v49 = v48;
                                v50 = v48;
                                v51 = 2;
                                if (PacketComponent2.i == null) break block132;
                            
                                v53 = PacketComponent2.i.c;
                                break block136;
                            }
                            v53 = "null";
                        }
                        v49[v51] = v53;
                        v50[3] = var6_1.c;
                        v54 = new Object[2];
                        v54[1] = v47.formatted(v50);
                        v54[0] = var9_7;
                        PacketComponent2.b(v54);
                        v55 = new Object[2];
                        v55[1] = var13_9;
                        v55[0] = true;
                        PacketComponent2.k(v55);
                        PacketComponent2.i = null;
                        PacketComponent2.j = -1;
                        PacketComponent2.k = -1;
                    }
                    
                    
                    if (PacketComponent2.j != -1) {
                    }
                    ** GOTO lbl-1000
                
                    v57 = PacketComponent2.k;
                    v58 = var5_5;
                
                    
                    if (v57 != v58) break block130;
                
lbl-1000:
                    // 2 sources

                    {
                        if (var1_3 != SilentAltMode.Alt) return true;
                        if (PacketComponent2.h.isEmpty() != false) return true;
                    }
                    if (((ItemHelper5)PacketComponent2.h.peek()).a != var6_1) return true;
                    var24_15 = (ItemHelper5)PacketComponent2.h.peek();
                    
                    v66 = var24_15;
                
                    {
                        if (!v66.g) ** GOTO lbl295
                    }
                    
                    var24_15.g = false;
                    v69 = new Object[2];
                    v69[1] = "alt CONTINUING (selected slot, un-release): %s slot %d".formatted(new Object[]{var6_1.c, var5_5});
                    v69[0] = var9_7;
                    PacketComponent2.b(v69);
                    v70 = new Object[1];
                    v70[0] = var17_11;
                    PacketComponent2.q(v70);
                    break block133;
lbl295:
                    // 1 sources

                    v71 = new Object[2];
                    v71[1] = "alt CONTINUING (selected slot): %s slot %d".formatted(new Object[]{var6_1.c, var5_5});
                    v71[0] = var9_7;
                    PacketComponent2.b(v71);
                
                }
                PacketComponent2.d = true;
                return true;
            }
            
            v73 = var1_3;
            v74 = SilentAltMode.Silent;
        
            {
                if (v73 != v74) break block134;
            }
            v77 = new Object[4];
            v77[3] = var5_5;
            v77[2] = var15_10;
            v77[1] = var4_2;
            v77[0] = var6_1;
            return PacketComponent2.g(v77);
        }
        
        if (var1_3 != SilentAltMode.Alt) return false;
        v78 = new Object[4];
        v78[3] = var5_5;
        v78[2] = var21_13;
        v78[1] = var4_2;
        v78[0] = var6_1;
        return PacketComponent2.h(v78);
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void i(Object[] objectArray) {
        boolean bl;
        ItemHelper5 itemHelper5;
        ArrayDeque arrayDeque;
        long l;
        long l2;
        long l3;
        long l4;
        Module module;
        block29: {
            Module module2;
            module = (Module)objectArray[0];
            l4 = (Long)objectArray[1];
            long l5 = l4 = r ^ l4;
            long l6 = l5 ^ 0x3D30A046EB0AL;
            l3 = l5 ^ 0x37C0ADAA2532L;
            l2 = l5 ^ 0x3A14961A0A8EL;
            l = l5 ^ 0x448EA0E2D1D6L;
            CallSite callSite = ZkmStringPool.a("r", (long)-8743408131361182232L, (long)l4);
            
            if (i == null) break block29;
        
            
            
            if (i == module) {
            }
            break block29;
        
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = "swapBack IMMEDIATE: %s slot %d".formatted(module.c, k);
            objectArray2[0] = l2;
            PacketComponent2.b(objectArray2);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l6;
            PacketComponent2.j(objectArray3);
            module2 = i;
        
            Module module3 = module2;
            
            i = null;
            j = -1;
            k = -1;
            if (module3 == DoubleHand.x) return;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l3;
            ZkmStringPool.a("\u00fd", (Object)DoubleHand.x, (Object)objectArray4, (long)-8770366343079040197L, (long)l4);
            return;
        
        }
        
        arrayDeque = h;
    
        {
            if (arrayDeque.isEmpty()) return;
        }
        ItemHelper5 itemHelper52 = (ItemHelper5)h.peek();
        
        itemHelper5 = itemHelper52;
    
        {
            if (itemHelper5.a != module) return;
        }
        
        bl = itemHelper52.g;
    
        {
            if (bl) return;
        }
        
        if (AntiCheat.x.O.a().booleanValue()) {
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = "swapBack ALT IMMEDIATE (altSilent): %s slot %d".formatted(module.c, itemHelper52.c);
            objectArray5[0] = l2;
            PacketComponent2.b(objectArray5);
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l;
            PacketComponent2.l(objectArray6);
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l3;
            ZkmStringPool.a("\u00fd", (Object)DoubleHand.x, (Object)objectArray7, (long)-8770366343079040197L, (long)l4);
            return;
        }
    
        itemHelper52.g = true;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = "swapBack ALT RELEASED: %s slot %d".formatted(module.c, itemHelper52.c);
        objectArray8[0] = l2;
        PacketComponent2.b(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)DoubleHand.x, (Object)objectArray9, (long)-8770366343079040197L, (long)l4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean g(Object[] var0) {
        block44: {
            block42: {
                block43: {
                    block41: {
                        var5_1 = (Module)var0[0];
                        var2_2 = (Integer)var0[1];
                        var3_3 = (Long)var0[2];
                        var1_4 = (Integer)var0[3];
                        v0 = var3_3 = PacketComponent2.r ^ var3_3;
                        var6_5 = v0 ^ 122980873200431L;
                        var8_6 = v0 ^ 110864027066503L;
                        var10_7 = v0 ^ 115438002242219L;
                        var12_8 = ZkmStringPool.a("r", (long)-8175020375396031027L, (long)var3_3);
                        
                        if (var1_4 < 0) {
                            return false;
                        }
                    
                        
                        v2 = PacketComponent2.i;
                    
                        {
                            if (v2 != var5_1) break block41;
                            ** if (PacketComponent2.k != var1_4) goto lbl42
                        }
lbl-1000:
                        // 1 sources

                        {
                            PacketComponent2.f = true;
                            v7 = new Object[2];
                            v7[1] = "silent CONTINUING: %s slot %d".formatted(new Object[]{var5_1.c, var1_4});
                            v7[0] = var10_7;
                            PacketComponent2.b(v7);
                            return true;
                        }
                    }
                    
                    
                    if (PacketComponent2.i == null) break block42;
                
                
                    {
                        if (PacketComponent2.i == var5_1) break block42;
                    }
                    if (PacketComponent2.i != DoubleHand.x) {
                        
                        if (PacketComponent2.j <= var2_2) break block43;
                    
                        {
                            v15 = "Normal swap rejected: %s (pri %d) holds it";
                            v16 = new Object[2];
                            v16[0] = PacketComponent2.i != null ? PacketComponent2.i.c : "null";
                            v16[1] = PacketComponent2.j;
                        }
                        v17 = new Object[2];
                        v17[1] = v15.formatted(v18);
                        v17[0] = var8_6;
                        PacketComponent2.a(v17);
                        return false;
                    }
                }
                v19 = new Object[1];
                v19[0] = var6_5;
                PacketComponent2.j(v19);
            }
            PacketComponent2.m = PacketComponent2.l.player.getInventory().getSelectedSlot();
            
            PacketComponent2.i = var5_1;
            PacketComponent2.j = var2_2;
            PacketComponent2.k = var1_4;
            PacketComponent2.f = true;
            PacketComponent2.g = true;
            PacketComponent2.l.getConnection().send((Packet)new ServerboundSetCarriedItemPacket(var1_4));
            PacketComponent2.g = false;
        
            {
                if (PacketComponent2.h.isEmpty()) ** GOTO lbl111
            }
            v22 = new Object[2];
            v22[1] = "silent PUSH: %s slot %d (alt active: %s/s%d, will pop at tickEnd)".formatted(new Object[]{var5_1.c, var1_4, ((ItemHelper5)PacketComponent2.h.peek()).a.c, ((ItemHelper5)PacketComponent2.h.peek()).c});
            v22[0] = var10_7;
            PacketComponent2.b(v22);
            
            break block44;
lbl111:
            // 1 sources

            v23 = new Object[2];
            v23[1] = "silent PUSH: %s slot %d".formatted(new Object[]{var5_1.c, var1_4});
            v23[0] = var10_7;
            PacketComponent2.b(v23);
        
        }
        v25 = new Object[2];
        v25[1] = "Silent swap sent: UpdateSelectedSlot(%d) for %s".formatted(new Object[]{var1_4, var5_1.c});
        v25[0] = var8_6;
        PacketComponent2.a(v25);
        return true;
    }

    private static void j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = r ^ l) ^ 0x6B67B8DEECE7L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = false;
        PacketComponent2.k(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void k(Object[] objectArray) {
        block19: {
            block22: {
                int n;
                block20: {
                    block21: {
                        boolean bl;
                        CallSite callSite;
                        long l;
                        block18: {
                            boolean bl2 = (Boolean)objectArray[0];
                            l = (Long)objectArray[1];
                            l = r ^ l;
                            callSite = ZkmStringPool.a("r", (long)-9132038947094107643L, (long)l);
                            
                            n = m;
                            if (callSite == null) break block18;
                        
                            {
                                if (n < 0) break block19;
                            }
                            ClientComponent81.a = PacketComponent2.l.player.getInventory().getSelectedSlot();
                            n = bl2 ? 1 : 0;
                        }
                        
                        if (callSite == null) break block20;
                    
                        {
                            if (n != 0) break block21;
                            bl = AntiCheat.x.K.a();
                        }
                        if (!bl) break block22;
                    }
                    g = true;
                    ((ClientPlayerInteractionManagerAccessor)PacketComponent2.l.gameMode).callEnsureHasSentCarriedItem();
                    n = 0;
                }
                g = n;
            }
            m = -1;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean h(Object[] var0) {
        block117: {
            block112: {
                block111: {
                    block110: {
                        block109: {
                            block105: {
                                block108: {
                                    block106: {
                                        block107: {
                                            block113: {
                                                block116: {
                                                    block104: {
                                                        block115: {
                                                            block103: {
                                                                block102: {
                                                                    block100: {
                                                                        block114: {
                                                                            block101: {
                                                                                block99: {
                                                                                    block98: {
                                                                                        var4_1 = (Module)var0[0];
                                                                                        var3_2 = (Integer)var0[1];
                                                                                        var1_3 = (Long)var0[2];
                                                                                        var5_4 = (Integer)var0[3];
                                                                                        v0 = var1_3 = PacketComponent2.r ^ var1_3;
                                                                                        var6_5 = v0 ^ 33109780722219L;
                                                                                        var8_6 = v0 ^ 20022925348871L;
                                                                                        var10_7 = v0 ^ 140111032290703L;
                                                                                        var12_8 = v0 ^ 64613167003071L;
                                                                                        var14_9 = v0 ^ 10178315754277L;
                                                                                        var16_10 = v0 ^ 24468388058264L;
                                                                                        var18_11 = v0 ^ 101258677092238L;
                                                                                        var20_12 = ZkmStringPool.a("r", (long)-2585061236451035295L, (long)var1_3);
                                                                                        
                                                                                        v1 = var5_4;
                                                                                    
                                                                                        {
                                                                                            if (v1 != ZkmStringPool.a("r", (Object)new Object[0], (long)-2559952550830028513L, (long)var1_3).d.a) break block98;
                                                                                            v6 = "requestAlt REJECTED: %s slot %d == lastSlot".formatted(new Object[]{var4_1.c, var5_4});
                                                                                        }
                                                                                        v7 = new Object[2];
                                                                                        v7[1] = v6;
                                                                                        v7[0] = var8_6;
                                                                                        PacketComponent2.b(v7);
                                                                                        if (var4_1 != Surround.x) return false;
                                                                                        v8 = new Object[2];
                                                                                        v8[1] = "Slot is already last selected slot, not swapping";
                                                                                        v8[0] = var10_7;
                                                                                        ZkmStringPool.a("r", (Object)v8, (long)-2458250096563403281L, (long)var1_3);
                                                                                        return false;
                                                                                    }
                                                                                    if (!PacketComponent2.d) break block113;
                                                                                    var21_13 = (ItemHelper5)PacketComponent2.h.peek();
                                                                                    
                                                                                    if (var21_13 == null) break block99;
                                                                                
                                                                                    
                                                                                    v10 = var21_13.c;
                                                                                
                                                                                    {
                                                                                        if (v10 != var5_4) break block99;
                                                                                    }
                                                                                    v13 = new Object[2];
                                                                                    v13[1] = "requestAlt IDEMPOTENT: %s slot %d (already claimed)".formatted(new Object[]{var4_1.c, var5_4});
                                                                                    v13[0] = var8_6;
                                                                                    PacketComponent2.b(v13);
                                                                                    return true;
                                                                                }
                                                                                
                                                                                if (!PacketComponent2.e) break block100;
                                                                            
                                                                                {
                                                                                    v16 = "requestAlt REJECTED: %s slot %d, tick already pushed by %s slot %d";
                                                                                    v17 = new Object[4];
                                                                                    v17[0] = var4_1.c;
                                                                                    v17[1] = var5_4;
                                                                                    v18 = v17;
                                                                                    v19 = v17;
                                                                                    v20 = 2;
                                                                                    v21 = var21_13 != null ? var21_13.a.c : "?";
                                                                                }
                                                                                
                                                                                v18[v20] = v21;
                                                                                v22 = v19;
                                                                                v23 = v19;
                                                                                v24 = 3;
                                                                                if (var21_13 == null) break block101;
                                                                            
                                                                                v26 = var21_13.c;
                                                                                break block114;
                                                                            }
                                                                            v26 = -1;
                                                                        }
                                                                        v22[v24] = v26;
                                                                        v27 = new Object[2];
                                                                        v27[1] = v16.formatted(v23);
                                                                        v27[0] = var8_6;
                                                                        PacketComponent2.b(v27);
                                                                        v28 = new Object[2];
                                                                        v28[1] = "Alt swap rejected: already pushed this tick";
                                                                        v28[0] = var6_5;
                                                                        PacketComponent2.a(v28);
                                                                        return false;
                                                                    }
                                                                    
                                                                    if (var21_13 == null) break block102;
                                                                
                                                                    {
                                                                        if (var3_2 > var21_13.b) break block102;
                                                                    }
                                                                    v32 = new Object[2];
                                                                    v32[1] = "requestAlt REJECTED: %s prio %d <= %s prio %d (continuing owns tick)".formatted(new Object[]{var4_1.c, var3_2, var21_13.a.c, var21_13.b});
                                                                    v32[0] = var8_6;
                                                                    PacketComponent2.b(v32);
                                                                    return false;
                                                                }
                                                                
                                                                v33 = "requestAlt PRIORITY OVERRIDE: %s prio %d > %s prio %d (continuing, no push yet)";
                                                                v34 = new Object[4];
                                                                v34[0] = var4_1.c;
                                                                v34[1] = var3_2;
                                                                v35 = v34;
                                                                v36 = v34;
                                                                v37 = 2;
                                                                if (var21_13 == null) break block103;
                                                            
                                                                v39 = var21_13.a.c;
                                                                break block115;
                                                            }
                                                            v39 = "?";
                                                        }
                                                        
                                                        v35[v37] = v39;
                                                        v40 = v36;
                                                        v41 = v36;
                                                        v42 = 3;
                                                        if (var21_13 == null) break block104;
                                                    
                                                        v44 = var21_13.b;
                                                        break block116;
                                                    }
                                                    v44 = -1;
                                                }
                                                v40[v42] = v44;
                                                v45 = new Object[2];
                                                v45[1] = v33.formatted(v41);
                                                v45[0] = var8_6;
                                                PacketComponent2.b(v45);
                                            }
                                            var21_13 = (ItemHelper5)PacketComponent2.h.peek();
                                            
                                            if (var21_13 == null) break block105;
                                        
                                            
                                            
                                            if (var21_13.c != var5_4) break block105;
                                        
                                            v48 = var21_13;
                                        
                                            
                                            v50 = v48.a;
                                        
                                            {
                                                if (v50 != var4_1) break block106;
                                                v55 = var21_13;
                                            }
                                            if (!v55.g) ** GOTO lbl221
                                            
                                            var21_13.g = false;
                                            v56 = new Object[2];
                                            v56[1] = "requestAlt CONTINUING (un-release): %s slot %d".formatted(new Object[]{var4_1.c, var5_4});
                                            v56[0] = var8_6;
                                            PacketComponent2.b(v56);
                                            v57 = new Object[1];
                                            v57[0] = var14_9;
                                            PacketComponent2.q(v57);
                                            break block107;
lbl221:
                                            // 1 sources

                                            v58 = new Object[2];
                                            v58[1] = "requestAlt CONTINUING: %s slot %d".formatted(new Object[]{var4_1.c, var5_4});
                                            v58[0] = var8_6;
                                            PacketComponent2.b(v58);
                                        
                                        }
                                        PacketComponent2.d = true;
                                        return true;
                                    }
                                    
                                    
                                    if (var21_13.a == null) break block108;
                                
                                    v61 = var21_13.a;
                                
                                    
                                    v63 = ZkmStringPool.a("\u00fd", (Object)v61, (Object)new Object[0], (long)-2309339692574116242L, (long)var1_3);
                                
                                    {
                                        if (v63 != false) break block108;
                                    }
                                    PacketComponent2.h.pop();
                                    PacketComponent2.h.push(new ItemHelper5(var4_1, var3_2, var5_4, var21_13.d, var18_11, var21_13.e, var21_13.f));
                                    419212644405008953L ^ var1_3;
                                    PacketComponent2.d = true;
                                    v66 = new Object[1];
                                    v66[0] = var14_9;
                                    PacketComponent2.q(v66);
                                    v67 = new Object[2];
                                    v67[1] = "requestAlt TAKEOVER (disabled %s): %s slot %d".formatted(new Object[]{var21_13.a.c, var4_1.c, var5_4});
                                    v67[0] = var8_6;
                                    PacketComponent2.b(v67);
                                    return true;
                                }
                                v68 = new Object[2];
                                v68[1] = "requestAlt BLOCKED: %s wants slot %d, owned by active %s".formatted(new Object[]{var4_1.c, var5_4, var21_13.a.c});
                                v68[0] = var8_6;
                                PacketComponent2.b(v68);
                                return false;
                            }
                            
                            v69 = "requestAlt PUSH path: %s wants slot %d, top=%s";
                            v70 = new Object[3];
                            v71 = v70;
                            v72 = v70;
                            v73 = 0;
                            v74 = var4_1.c;
                        
                            {
                                v71[v73] = v74;
                                v72[1] = var5_4;
                                v77 = v72;
                                v78 = v72;
                                v79 = 2;
                                v80 = var21_13 != null ? "%s/s%d".formatted(new Object[]{var21_13.a.c, var21_13.c}) : "empty";
                            }
                            
                            v77[v79] = v80;
                            v81 = new Object[2];
                            v81[1] = v69.formatted(v78);
                            v81[0] = var8_6;
                            PacketComponent2.b(v81);
                            v82 = PacketComponent2.j;
                        
                            {
                                if (v82 == -1) break block109;
                                v86 = "requestAlt: popping silent %s/s%d before alt push";
                                v87 = new Object[2];
                                v87[0] = PacketComponent2.i != null ? PacketComponent2.i.c : "?";
                                v87[1] = PacketComponent2.k;
                            }
                            v88 = new Object[2];
                            v88[1] = v86.formatted(v89);
                            v88[0] = var8_6;
                            PacketComponent2.b(v88);
                            v90 = new Object[2];
                            v90[1] = var12_8;
                            v90[0] = true;
                            PacketComponent2.k(v90);
                            PacketComponent2.i = null;
                            PacketComponent2.j = -1;
                            PacketComponent2.k = -1;
                        }
                        
                        
                        if (!PacketComponent2.e) break block110;
                    
                        v92 = new Object[2];
                        v92[1] = "requestAlt PUSH REJECTED: already pushed this tick";
                        v92[0] = var8_6;
                        PacketComponent2.b(v92);
                        return false;
                    
                    }
                    var22_14 = AntiCheat.x.Q.a(new Object[0]);
                    
                    v94 = PacketComponent2.h.size();
                
                    {
                        if (v94 < var22_14) break block111;
                    }
                    v97 = new Object[2];
                    v97[1] = "requestAlt PUSH REJECTED: stack full %d/%d".formatted(new Object[]{PacketComponent2.h.size(), var22_14});
                    v97[0] = var8_6;
                    PacketComponent2.b(v97);
                    return false;
                }
                
                
                if (!ClientComponent93.a()) break block112;
            
                v99 = AntiCheat.x.P.a();
            
                
                if (!v99) break block112;
            
                v102 = true;
                break block117;
            }
            v102 = false;
        }
        var23_15 = v102;
        
        v103 = new Object[5];
        v103[4] = var23_15;
        v103[3] = var5_4;
        v103[2] = var3_2;
        v103[1] = var16_10;
        v103[0] = var4_1;
        v104 = PacketComponent2.i(v103);
    
        {
            if (v104 == false) return false;
        }
        PacketComponent2.d = true;
        PacketComponent2.e = true;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean i(Object[] var0) {
        block71: {
            block72: {
                block70: {
                    block68: {
                        block74: {
                            block69: {
                                block67: {
                                    block73: {
                                        var1_1 = (Module)var0[0];
                                        var5_2 = (Long)var0[1];
                                        var4_3 = (Integer)var0[2];
                                        var3_4 = (Integer)var0[3];
                                        var2_5 = (Boolean)var0[4];
                                        v0 = var5_2 = PacketComponent2.r ^ var5_2;
                                        var7_6 = v0 ^ 14612194136936L;
                                        var9_7 = v0 ^ 84566096629352L;
                                        var11_8 = v0 ^ 53111637260767L;
                                        var13_9 = v0 ^ 71196058840132L;
                                        var15_10 = v0 ^ 131707212779617L;
                                        var17_11 = v0 ^ 13655391201736L;
                                        var19_12 = v0 ^ 16413014868941L;
                                        var21_13 = ZkmStringPool.a("r", (long)6945490110882614050L, (long)var5_2);
                                        
                                        if (var3_4 < 0) {
                                            return false;
                                        }
                                    
                                        var22_14 = PacketComponent2.l.player.containerMenu;
                                        var23_15 = ((ClientPlayerInteractionManagerAccessor)PacketComponent2.l.gameMode).getCarriedIndex();
                                        
                                        v2 = var22_14;
                                        v3 = var3_4;
                                        v4 = 8;
                                    
                                        {
                                            var24_16 = v2.getSlot(v3 > v4 ? var3_4 : 36 + var23_15).getItem();
                                        }
                                        
                                        v7 = var22_14;
                                        v8 = var3_4;
                                        v9 = 8;
                                    
                                        {
                                            var25_17 = v7.getSlot(v8 > v9 ? 36 + var23_15 : 36 + var3_4).getItem();
                                        }
                                        v12 = new Object[2];
                                        v12[1] = "PUSH %s: slot=%d, hotbar=%d, source=%s, hotbar=%s, mainHand=%s".formatted(new Object[]{var1_1.c, var3_4, var23_15, ZkmStringPool.a("\u00fd", (Object)var24_16.getHoverName(), (long)7029548785847985338L, (long)var5_2), ZkmStringPool.a("\u00fd", (Object)var25_17.getHoverName(), (long)7029548785847985338L, (long)var5_2), ZkmStringPool.a("\u00fd", (Object)PacketComponent2.l.player.getMainHandItem().getHoverName(), (long)7029548785847985338L, (long)var5_2)});
                                        v12[0] = var13_9;
                                        PacketComponent2.b(v12);
                                        var26_18 = new ItemHelper5(var1_1, var4_3, var3_4, var23_15, var19_12, var24_16.copy(), var25_17.copy());
                                        PacketComponent2.h.push(var26_18);
                                        var27_19 = AntiCheat.x.O.a();
                                        
                                        v13 = var3_4;
                                        v14 = 8;
                                    
                                        {
                                            if (v13 <= v14) ** GOTO lbl120
                                            v20 = var27_19;
                                        }
                                        if (!v20) break block73;
                                        v21 = new Object[3];
                                        v21[2] = var23_15;
                                        v21[1] = var7_6;
                                        v21[0] = var3_4;
                                        PacketComponent2.n(v21);
                                        v22 = new Object[2];
                                        v22[1] = "PUSH RAW: clickSlot=%d, button=%d".formatted(new Object[]{var3_4, var23_15});
                                        v22[0] = var13_9;
                                        PacketComponent2.b(v22);
                                        break block67;
                                    }
                                    
                                    if (var2_5) {
                                    }
                                    ** GOTO lbl107
                                
                                    
                                    v24 = new Object[3];
                                    v24[2] = var23_15;
                                    v24[1] = var3_4;
                                    v24[0] = var17_11;
                                    ClientComponent93.d(v24);
                                    break block67;
lbl107:
                                    // 1 sources

                                    PacketComponent2.l.gameMode.handleContainerInput(var22_14.containerId, var3_4, var23_15, ContainerInput.SWAP, (Player)PacketComponent2.l.player);
                                
                                }
                                
                                v26 = new Object[2];
                                v26[1] = "Alt PUSH packet: ClickSlot(slot=%d, button=%d, SWAP) [%s -> hotbar %d] for %s".formatted(new Object[]{var3_4, var23_15, ZkmStringPool.a("\u00fd", (Object)var24_16.getHoverName(), (long)7029548785847985338L, (long)var5_2), var23_15, var1_1.c});
                                v26[0] = var9_7;
                                PacketComponent2.a(v26);
                                break block68;
lbl120:
                                // 1 sources

                                v27 = 36;
                                v28 = var23_15;
                            
                                var28_20 = v27 + v28;
                                
                                v30 = var27_19;
                            
                                {
                                    if (!v30) break block69;
                                }
                                v34 = new Object[3];
                                v34[2] = var3_4;
                                v34[1] = var7_6;
                                v34[0] = var28_20;
                                PacketComponent2.n(v34);
                                v35 = new Object[2];
                                v35[1] = "PUSH RAW: clickSlot=%d, button=%d".formatted(new Object[]{var28_20, var3_4});
                                v35[0] = var13_9;
                                PacketComponent2.b(v35);
                                break block74;
                            }
                            
                            if (var2_5) {
                            }
                            ** GOTO lbl167
                        
                            
                            v37 = new Object[3];
                            v37[2] = var3_4;
                            v37[1] = var28_20;
                            v37[0] = var17_11;
                            ClientComponent93.d(v37);
lbl167:
                            // 1 sources

                            PacketComponent2.l.gameMode.handleContainerInput(var22_14.containerId, var28_20, var3_4, ContainerInput.SWAP, (Player)PacketComponent2.l.player);
                        
                        }
                        v39 = new Object[2];
                        v39[1] = "Alt PUSH packet: ClickSlot(slot=%d, button=%d, SWAP) [hotbar %d <-> hotbar %d] for %s".formatted(new Object[]{var28_20, var3_4, var23_15, var3_4, var1_1.c});
                        v39[0] = var9_7;
                        PacketComponent2.a(v39);
                    }
                    
                    v40 = var27_19;
                
                    {
                        if (!v40) ** GOTO lbl213
                        if (var3_4 <= 8) break block70;
                    }
                    v46 = new Object[3];
                    v46[2] = var15_10;
                    v46[1] = var23_15;
                    v46[0] = var3_4;
                    ClientComponent125.a(v46);
                    break block71;
                }
                
                v47 = new Object[3];
                v47[2] = var15_10;
                v47[1] = var3_4;
                v47[0] = 36 + var23_15;
                ClientComponent125.a(v47);
                break block71;
lbl213:
                // 1 sources

                v48 = var3_4;
            
                
                v50 = 8;
            
                {
                    if (v48 <= v50) break block72;
                }
                v54 = new Object[6];
                v54[5] = var11_8;
                v54[4] = "%s push".formatted(new Object[]{var1_1.c});
                v54[3] = var25_17;
                v54[2] = var24_16;
                v54[1] = 36 + var23_15;
                v54[0] = var3_4;
                PacketComponent2.f(v54);
                break block71;
            }
            v55 = new Object[6];
            v55[5] = var11_8;
            v55[4] = "%s push".formatted(new Object[]{var1_1.c});
            v55[3] = var25_17;
            v55[2] = var24_16;
            v55[1] = 36 + var3_4;
            v55[0] = 36 + var23_15;
            PacketComponent2.f(v55);
        }
        PacketComponent2.n = new int[]{var3_4, var23_15};
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void l(Object[] var0) {
        block60: {
            block58: {
                block57: {
                    block56: {
                        block59: {
                            block55: {
                                var1_1 = (Long)var0[0];
                                v0 = var1_1 = PacketComponent2.r ^ var1_1;
                                var3_2 = v0 ^ 82056364369432L;
                                var5_3 = v0 ^ 63976356279171L;
                                var7_4 = v0 ^ 44567191725118L;
                                var9_5 = v0 ^ 96676279286490L;
                                var12_6 = (ItemHelper5)PacketComponent2.h.pollFirst();
                                var11_7 = ZkmStringPool.a("r", (long)-25846656946465563L, (long)var1_1);
                                
                                if (var12_6 == null) {
                                    return;
                                }
                            
                                var13_8 = new int[]{var12_6.c, var12_6.d};
                                
                                v2 = ClientComponent93.a();
                            
                                {
                                    if (!v2) break block55;
                                }
                                
                                if (!AntiCheat.x.P.a().booleanValue()) break block55;
                            
                                v6 = true;
                                break block59;
                            }
                            v6 = false;
                        }
                        var14_9 = v6;
                        var15_10 = PacketComponent2.l.player.containerMenu;
                        if (var13_8[0] > 8) {
                            var16_11 = var15_10.getSlot(var13_8[0]).getItem();
                            var17_12 = var15_10.getSlot(36 + var13_8[1]).getItem();
                        } else {
                            var16_11 = var15_10.getSlot(36 + var13_8[1]).getItem();
                            var17_12 = var15_10.getSlot(36 + var13_8[0]).getItem();
                        }
                        
                        v7 = "POP %s: swapped=%d, hotbar=%d, mainHand=%s, src=%s, hb=%s";
                        v8 = new Object[6];
                        v9 = v8;
                        v10 = v8;
                        v11 = 0;
                        v12 = var12_6.a;
                    
                        {
                            v15 = v12 != null ? var12_6.a.c : "null";
                        }
                        
                        v9[v11] = v15;
                        v10[1] = var12_6.c;
                        v10[2] = var12_6.d;
                        v10[3] = ZkmStringPool.a("\u00fd", (Object)PacketComponent2.l.player.getMainHandItem().getHoverName(), (long)-123141387992827011L, (long)var1_1);
                        v10[4] = ZkmStringPool.a("\u00fd", (Object)var16_11.getHoverName(), (long)-123141387992827011L, (long)var1_1);
                        v10[5] = ZkmStringPool.a("\u00fd", (Object)var17_12.getHoverName(), (long)-123141387992827011L, (long)var1_1);
                        v16 = new Object[2];
                        v16[1] = v7.formatted(v10);
                        v16[0] = var5_3;
                        PacketComponent2.b(v16);
                        v17 = new Object[3];
                        v17[2] = var14_9;
                        v17[1] = var13_8;
                        v17[0] = var7_4;
                        PacketComponent2.m(v17);
                        v18 = new Object[2];
                        v18[1] = "POP after clickSlot: mainHand=%s".formatted(new Object[]{ZkmStringPool.a("\u00fd", (Object)PacketComponent2.l.player.getMainHandItem().getHoverName(), (long)-123141387992827011L, (long)var1_1)});
                        v18[0] = var5_3;
                        PacketComponent2.b(v18);
                        v19 = AntiCheat.x.O.a();
                    
                        {
                            if (!v19) ** GOTO lbl121
                            if (var13_8[0] <= 8) break block56;
                        }
                        v25 = new Object[3];
                        v25[2] = var13_8[1];
                        v25[1] = var13_8[0];
                        v25[0] = var9_5;
                        ClientComponent125.b(v25);
                        break block57;
                    }
                    
                    v26 = new Object[3];
                    v26[2] = var13_8[0];
                    v26[1] = 36 + var13_8[1];
                    v26[0] = var9_5;
                    ClientComponent125.b(v26);
                    break block57;
lbl121:
                    // 1 sources

                    v27 = var13_8[0];
                
                    
                    v29 = 8;
                
                    {
                        if (v27 <= v29) ** GOTO lbl162
                        v34 = var13_8[0];
                        v35 = 36 + var13_8[1];
                        v36 = var16_11;
                        v37 = var17_12;
                        v38 = "%s pop";
                        v39 = new Object[1];
                        v40 = v39;
                        v41 = v39;
                        v42 = 0;
                        v43 = var12_6.a;
                    }
                    
                    v40[v42] = v43 != null ? var12_6.a.c : "unknown";
                    v44 = new Object[6];
                    v44[5] = var3_2;
                    v44[4] = v38.formatted(v41);
                    v44[3] = v37;
                    v44[2] = v36;
                    v44[1] = v35;
                    v44[0] = v34;
                    PacketComponent2.f(v44);
                    break block57;
lbl162:
                    // 1 sources

                    v45 = 36 + var13_8[1];
                    v46 = 36 + var13_8[0];
                
                    
                    v48 = var16_11;
                    v49 = var17_12;
                    v50 = "%s pop";
                    v51 = new Object[1];
                    v52 = v51;
                    v53 = v51;
                    v54 = 0;
                    v55 = var12_6.a;
                
                    {
                        v52[v54] = v55 != null ? var12_6.a.c : "unknown";
                    }
                    v58 = new Object[6];
                    v58[5] = var3_2;
                    v58[4] = v50.formatted(v53);
                    v58[3] = v49;
                    v58[2] = v48;
                    v58[1] = v46;
                    v58[0] = v45;
                    PacketComponent2.f(v58);
                }
                
                v59 = PacketComponent2.h.isEmpty();
            
                {
                    if (!v59) break block58;
                }
                v62 = null;
                break block60;
            }
            v63 = new int[2];
            v63[0] = ((ItemHelper5)PacketComponent2.h.peek()).c;
            v62 = v63;
            v63[1] = ((ItemHelper5)PacketComponent2.h.peek()).d;
        }
        PacketComponent2.n = v62;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void m(Object[] var0) {
        block42: {
            block40: {
                block39: {
                    block41: {
                        block38: {
                            var3_1 = (Long)var0[0];
                            var1_2 = (int[])var0[1];
                            var2_3 = (Boolean)var0[2];
                            v0 = var3_1 = PacketComponent2.r ^ var3_1;
                            var5_4 = v0 ^ 30340055203914L;
                            var7_5 = v0 ^ 99212246441290L;
                            var9_6 = v0 ^ 94638217723750L;
                            var11_7 = v0 ^ 29383317224170L;
                            var13_8 = ZkmStringPool.a("r", (long)-918381762185848832L, (long)var3_1);
                            
                            v1 = PacketComponent2.l;
                        
                            {
                                if (v1.player == null) return;
                            }
                            
                            if (PacketComponent2.l.gameMode == null) {
                                return;
                            }
                        
                            var14_9 = AntiCheat.x.O.a();
                            
                            v5 = var1_2[0];
                            v6 = 8;
                        
                            {
                                if (v5 <= v6) ** GOTO lbl92
                                v12 = var14_9;
                            }
                            if (v12) {
                                v13 = new Object[3];
                                v13[2] = var1_2[1];
                                v13[1] = var5_4;
                                v13[0] = var1_2[0];
                                PacketComponent2.n(v13);
                                v14 = new Object[2];
                                v14[1] = "POP RAW: clickSlot=%d, button=%d".formatted(new Object[]{var1_2[0], var1_2[1]});
                                v14[0] = var9_6;
                                PacketComponent2.b(v14);
                            } else {
                                
                                
                                if (!var2_3) break block38;
                            
                                v16 = var1_2[0];
                            
                                v18 = new Object[3];
                                v18[2] = var1_2[1];
                                v18[1] = v16;
                                v18[0] = var11_7;
                                ClientComponent93.d(v18);
                            }
                            break block41;
                        }
                        var15_10 = PacketComponent2.l.player.containerMenu;
                        PacketComponent2.l.gameMode.handleContainerInput(var15_10.containerId, var1_2[0], var1_2[1], ContainerInput.SWAP, (Player)PacketComponent2.l.player);
                    }
                    
                    v19 = new Object[2];
                    v19[1] = "Alt POP packet: ClickSlot(slot=%d, button=%d, SWAP)".formatted(new Object[]{var1_2[0], var1_2[1]});
                    v19[0] = var7_5;
                    PacketComponent2.a(v19);
                    return;
lbl92:
                    // 1 sources

                    9142926892553013027L ^ var3_1;
                    v20 = 36;
                    v21 = var1_2[1];
                
                    var15_11 = v20 + v21;
                    
                    v23 = var14_9;
                
                    {
                        if (!v23) break block39;
                    }
                    v27 = new Object[3];
                    v27[2] = var1_2[0];
                    v27[1] = var5_4;
                    v27[0] = var15_11;
                    PacketComponent2.n(v27);
                    v28 = new Object[2];
                    v28[1] = "POP RAW: clickSlot=%d, button=%d".formatted(new Object[]{var15_11, var1_2[0]});
                    v28[0] = var9_6;
                    PacketComponent2.b(v28);
                    break block42;
                }
                
                if (!var2_3) break block40;
            
                v30 = new Object[3];
                v30[2] = var1_2[0];
                v30[1] = var15_11;
                v30[0] = var11_7;
                ClientComponent93.d(v30);
                break block42;
            }
            var16_12 = PacketComponent2.l.player.containerMenu;
            PacketComponent2.l.gameMode.handleContainerInput(var16_12.containerId, var15_11, var1_2[0], ContainerInput.SWAP, (Player)PacketComponent2.l.player);
        }
        v31 = new Object[2];
        v31[1] = "Alt POP packet: ClickSlot(slot=%d, button=%d, SWAP)".formatted(new Object[]{var15_11, var1_2[0]});
        v31[0] = var7_5;
        PacketComponent2.a(v31);
    }

    private static void n(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = (Integer)objectArray[2];
        long l2 = (l = r ^ l) ^ 0x93F246A57F7L;
        AbstractContainerMenu abstractContainerMenu = PacketComponent2.l.player.containerMenu;
        ItemStack itemStack = abstractContainerMenu.getSlot(n).getItem();
        ItemStack itemStack2 = PacketComponent2.l.player.getInventory().getItem(n2);
        HashedPatchMap.HashGenerator hashGenerator = PacketComponent2.l.player.connection.decoratedHashOpsGenenerator();
        Int2ObjectOpenHashMap int2ObjectOpenHashMap = new Int2ObjectOpenHashMap();
        int2ObjectOpenHashMap.put(n, (Object)ZkmStringPool.a("r", (Object)itemStack2, (Object)hashGenerator, (long)-2662076666986049325L, (long)l));
        int2ObjectOpenHashMap.put(36 + n2, (Object)ZkmStringPool.a("r", (Object)itemStack, (Object)hashGenerator, (long)-2662076666986049325L, (long)l));
        CallSite callSite = ZkmStringPool.a("r", (Object)abstractContainerMenu.getCarried(), (Object)hashGenerator, (long)-2662076666986049325L, (long)l);
        int n3 = abstractContainerMenu.incrementStateId();
        PacketComponent2.l.getConnection().send((Packet)new ServerboundContainerClickPacket(abstractContainerMenu.containerId, n3, Shorts.checkedCast((long)n), SignedBytes.checkedCast((long)n2), ContainerInput.SWAP, (Int2ObjectMap)int2ObjectOpenHashMap, (HashedStack)callSite));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "sendRawClickSlotSwap: slot=%d, button=%d, rev=%d, clicked=%s, hotbar=%s".formatted(n, n2, n3, ZkmStringPool.a("\u00fd", (Object)itemStack.getHoverName(), (long)-2720542924245901559L, (long)l), ZkmStringPool.a("\u00fd", (Object)itemStack2.getHoverName(), (long)-2720542924245901559L, (long)l));
        objectArray2[0] = l2;
        PacketComponent2.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean j(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        long l;
        block17: {
            Minecraft minecraft;
            block16: {
                l = (Long)objectArray[0];
                l = r ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2533909182811129963L, (long)l);
                
                boolean bl3 = p;
                if (callSite == null) return bl3;
                if (bl3) break block16;
                return false;
            
            }
            
            minecraft = PacketComponent2.l;
        
            {
                if (minecraft.player != null) break block17;
            }
            p = false;
            return false;
        }
        
        bl2 = PacketComponent2.l.options.keyUse.isDown();
    
        {
            if (bl2) return true;
            bl = PacketComponent2.l.player.isUsingItem();
        }
        if (bl) {
            return true;
        }
        p = false;
        return false;
    }

    public static void o(Object[] objectArray) {
        p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void p(Object[] var0) {
        block54: {
            block56: {
                block53: {
                    block52: {
                        block55: {
                            block51: {
                                var1_1 = (Long)var0[0];
                                v0 = var1_1 = PacketComponent2.r ^ var1_1;
                                var3_2 = v0 ^ 101607703906345L;
                                var5_3 = v0 ^ 89873678149525L;
                                var7_4 = v0 ^ 51846401096909L;
                                var9_5 = ZkmStringPool.a("r", (long)-6074714844374286093L, (long)var1_1);
                                
                                v1 = PacketComponent2.l;
                            
                                {
                                    if (v1.player == null) return;
                                }
                                
                                if (PacketComponent2.l.getConnection() == null) {
                                    return;
                                }
                            
                                
                                v5 = PacketComponent2.j;
                            
                                {
                                    var10_6 = v5 != -1;
                                }
                                
                                if (PacketComponent2.h.isEmpty()) break block51;
                            
                                v9 = true;
                                break block55;
                            }
                            v9 = false;
                        }
                        var11_7 = v9;
                        
                        v10 = var10_6;
                    
                        {
                            if (v10 || var11_7) break block52;
                        }
                        return;
                    }
                    
                    PacketComponent2.p = true;
                    v14 = "playerActionSwapBack: silent=%b (mod=%s, s%d), alt=%b (depth=%d)";
                    v15 = new Object[5];
                    v15[0] = var10_6;
                    v16 = v15;
                    v17 = v15;
                    v18 = 1;
                    if (PacketComponent2.i == null) break block53;
                
                    v20 = PacketComponent2.i.c;
                    break block56;
                }
                v20 = "null";
            }
            
            v16[v18] = v20;
            v17[2] = PacketComponent2.k;
            v17[3] = var11_7;
            v17[4] = PacketComponent2.h.size();
            v21 = new Object[2];
            v21[1] = v14.formatted(v17);
            v21[0] = var5_3;
            PacketComponent2.b(v21);
            v22 = PacketComponent2.j;
        
            {
                if (v22 == -1) break block54;
                ** if (PacketComponent2.m < 0) goto lbl106
            }
lbl-1000:
            // 1 sources

            {
                PacketComponent2.g = true;
                PacketComponent2.l.getConnection().send((Packet)new ServerboundSetCarriedItemPacket(PacketComponent2.l.player.getInventory().getSelectedSlot()));
                PacketComponent2.g = false;
                PacketComponent2.m = -1;
            }
lbl106:
            // 2 sources

            var12_8 = PacketComponent2.i;
            
            PacketComponent2.i = null;
            PacketComponent2.j = -1;
            v27 = -1;
        
            {
                PacketComponent2.k = v27;
                if (var12_8 == null || var12_8 == DoubleHand.x) break block54;
            }
            v31 = new Object[1];
            v31[0] = var3_2;
            ZkmStringPool.a("\u00fd", (Object)DoubleHand.x, (Object)v31, (long)-6101799226930870752L, (long)var1_1);
        }
        while (true) {
            
            if (PacketComponent2.h.isEmpty()) break;
        
            {
                v34 = new Object[1];
                v34[0] = var7_4;
                PacketComponent2.l(v34);
                continue;
            }
            break;
        }
        PacketComponent2.d = false;
        PacketComponent2.e = false;
        PacketComponent2.f = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized boolean k(Object[] objectArray) {
        boolean bl;
        Module module;
        boolean bl2;
        CallSite callSite;
        long l;
        block23: {
            block22: {
                Module module2;
                block21: {
                    l = (Long)objectArray[0];
                    l = r ^ l;
                    callSite = ZkmStringPool.a("r", (long)-705309959952589449L, (long)l);
                    
                    module2 = i;
                    if (callSite == null) break block21;
                    if (module2 == null) break block22;
                
                    module2 = i;
                }
                
                bl2 = module2.q;
                if (callSite == null) break block23;
            
                {
                    if (bl2) break block22;
                    return true;
                }
            }
            bl2 = h.isEmpty();
        }
        
        if (callSite == null) return bl2;
        if (bl2) return false;
    
        ItemHelper5 itemHelper5 = (ItemHelper5)h.peek();
        
        if (itemHelper5 == null) return false;
    
        
        module = itemHelper5.a;
    
        {
            if (module == null) return false;
        }
        
        bl = itemHelper5.a.q;
    
        {
            if (bl) return false;
            return true;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static synchronized boolean l(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            l = r ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-8407881943221968880L, (long)l);
            
            bl = h.isEmpty();
            if (callSite == null) return bl;
        
            if (!bl) break block5;
            return false;
        }
        bl = ((ItemHelper5)PacketComponent2.h.peek()).g;
        return bl;
    }

    private static void q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = r ^ l;
        long l3 = l2 ^ 0x5FC1B0BAE3F9L;
        long l4 = l2 ^ 0x7737AF3D4641L;
        
        if (i == DoubleHand.x) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = "popDoubleHand: popping DH silent swap s%d".formatted(k);
            objectArray2[0] = l3;
            PacketComponent2.b(objectArray2);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l4;
            objectArray3[0] = true;
            PacketComponent2.k(objectArray3);
            i = null;
            j = -1;
            k = -1;
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized boolean m(Object[] objectArray) {
        CallSite callSite;
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        l = r ^ l;
        Iterator iterator = h.iterator();
        CallSite callSite2 = ZkmStringPool.a("r", (long)-9055525646940149483L, (long)l);
        while (iterator.hasNext()) {
            int n2;
            ItemHelper5 itemHelper5 = (ItemHelper5)iterator.next();
            
            n2 = itemHelper5.c;
        
            {
                if (n2 == n) return true;
            }
            if (itemHelper5.d != n) continue;
            return true;
        }
        
        callSite = ZkmStringPool.a("\u00fd", (Object)Offhand.x, (Object)new Object[0], (long)-9113077627145574374L, (long)l);
    
        {
            if (callSite == false) return false;
            if (Offhand.x.ai == null) return false;
        }
        
        if (n == 45) return true;
    
        {
            if (n != Offhand.x.aj) return false;
        }
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        r = 75546612836571L;
        long l = r ^ 0x5DF65AAB0C5DL;
        u = new HashMap(13);
        ZkmStringPool.a("r", (Object)new String[3], (long)-6719820920347377815L, (long)l);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 3544466635486134782L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                y = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = false;
                b = false;
                c = false;
                d = false;
                e = false;
                f = false;
                g = false;
                h = new ArrayDeque();
                i = null;
                j = -1;
                k = -1;
                m = -1;
                PacketComponent2.n = null;
                o = Collections.synchronizedList(new ArrayList());
                p = false;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

