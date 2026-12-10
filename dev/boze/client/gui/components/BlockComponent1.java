/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 *  net.minecraft.network.protocol.game.ServerboundSwingPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.DelayPostMode;
import dev.boze.client.enums.DynamicAlwaysMode;
import dev.boze.client.enums.FailInstantMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SilentAltMode2;
import dev.boze.client.enums.StrictStrongMode;
import dev.boze.client.enums.StrongStrictMode;
import dev.boze.client.gui.components.ClientComponent105;
import dev.boze.client.gui.components.ClientComponent123;
import dev.boze.client.gui.components.ClientComponent129;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.utils.BlockHelper5;
import dev.boze.client.utils.ClientHelper19;
import dev.boze.client.utils.PacketHelper10;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BlockComponent1
implements MinecraftAccessor,
ClientAccessor2 {
    public final ModeOption a;
    public final ToggleOption b;
    public final ModeOption c;
    public final ModeOption d;
    public final ToggleOption e;
    public final ToggleOption f;
    public final ToggleOption g;
    public final ToggleOption h;
    public final ToggleOption i;
    public final SliderOption j;
    public final SliderOption k;
    public final ToggleOption m;
    public final SliderOption n;
    public final ToggleOption o;
    public final ToggleOption p;
    private final ModeOption q;
    private final OptionBase[] r;
    private final AutoMine s;
    public final List t;
    private int u;
    private int v;
    private boolean w;
    private int x;
    public final List y;
    private final LongState16 z;
    public int A;
    private boolean B;
    private BlockPos C;
    private Direction D;
    private static final long E = 80215810025962L;
    private static final Map H = new HashMap(13);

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
            l = (l2 = E ^ l2) ^ 0x34B525DADADBL;
            CallSite callSite = ZkmStringPool.a("r", (long)4409766793924044372L, (long)l2);
            
            if (!AutoMine.y) return;
        
            {
                localPlayer = BlockComponent1.l.player;
                if (callSite == null) break block6;
            }
            if (localPlayer == null) {
                return;
            }
            localPlayer = BlockComponent1.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[AutoMine.Miner @" + localPlayer.tickCount + "] " + string;
        ChatImpl.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        BlockComponent1 blockComponent1;
        long l;
        block7: {
            int n = (Integer)objectArray[0];
            long l2 = (Long)objectArray[1];
            l = ((long)n << 48 | l2 << 16 >>> 16) ^ E;
            CallSite callSite = ZkmStringPool.a("r", (long)-618443862019199988L, (long)l);
            
            blockComponent1 = this;
            if (callSite == null) break block7;
        
            {
                if (blockComponent1.p.a() == false) return false;
            }
            blockComponent1 = this;
        }
        
        if (blockComponent1.c.a() == StrongStrictMode.Strict) return false;
        return true;
    
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.r;
    }

    public BlockComponent1(long l, AutoMine autoMine) {
        long l2 = l = E ^ l;
        long l3 = l2 ^ 0x4F1C9D9133AEL;
        long l4 = l2 ^ 0x3FE890987D91L;
        long l5 = l2 ^ 0xC687912B6C2L;
        long l6 = l2 ^ 0xB9FABA64A74L;
        long l7 = l2 ^ 0x3F62C472892EL;
        this.a = new ModeOption("AntiCheat", NCPGrimMode4.Grim, "The anti-cheat mode to use\n - Grim: For 2b2t, grim cc, etc.\n - NCP: For cc, 6b6t, etc.");
        this.b = new ToggleOption("MultiTask", false, l4, "Whether or not to multi-task", (OptionBase)this.a);
        this.c = new ModeOption("Bypass", StrongStrictMode.Off, "Mining bypass mode\n - Off: Simple packet mining (start + stop only)\n - Strong: Packet-based mining with extra bypass packets\n - Strict: Vanilla mining\n", l3, (OptionBase)this.a);
        this.d = new ModeOption("ItemReset", DelayPostMode.Delay, "Reset mining if using an item\n - Off: Don't reset\n - On: Reset\n - Delay: Don't reset, but delay swap until done using item\n - Post: When done eating after a mine completes, send extra packet\n", l3, (OptionBase)this.a);
        this.e = new ToggleOption("SwapReset", false, "Reset mining on item swap", l6, () -> {
            boolean bl;
            long l = E ^ 0x22531F0453D5L;
            
            bl = this.c.a() != StrongStrictMode.Strict;
        
            return bl;
        }, this.a);
        this.f = new ToggleOption("AllowAbort", true, "Allow aborting current mine to mine another block\nThis doesn't work on some servers\n", l6, () -> {
            boolean bl;
            long l = E ^ 0x17FF395F0B7AL;
            
            bl = this.a.a() == NCPGrimMode4.NCP;
        
            return bl;
        }, this.a);
        this.g = new ToggleOption("Rotate", true, "Whether or not to rotate to the block when mining", l6, () -> {
            boolean bl;
            long l = E ^ 0x331B9A334A71L;
            
            bl = this.a.a() == NCPGrimMode4.NCP;
        
            return bl;
        }, this.a);
        this.h = new ToggleOption("StrictDirection", true, l4, "Only mine blocks from sides you could in vanilla", (OptionBase)this.a);
        this.i = new ToggleOption("FarReach", false, "Bypass for Duration 0.7 on Grim\nTry this if normal AutoMine doesn't work\n", l6, () -> {
            boolean bl;
            long l = E ^ 0x41AC46390F41L;
            
            bl = this.a.a() == NCPGrimMode4.Grim;
        
            return bl;
        }, this.a);
        this.j = new SliderOption("Range", 4.5, 0.0, 6.0, 0.1, "The maximum range to mine blocks at", l7, this.a);
        this.k = new SliderOption("WallsRange", 4.5, 0.0, 6.0, 0.1, "Max range to mine blocks through walls", () -> {
            boolean bl;
            long l = E ^ 0x2B8818B5AC32L;
            
            bl = this.a.a() == NCPGrimMode4.NCP;
        
            return bl;
        }, this.a, l5);
        this.m = new ToggleOption("RangeAbort", true, l4, "Abort mining if block goes out of range\nOn some servers, you can keep mining blocks out of range\n", (OptionBase)this.a);
        this.n = new SliderOption("Duration", 1.0, 0.7, 1.0, 0.05, "Mining duration\nLower values are faster but won't work on most servers", () -> {
            boolean bl;
            long l = E ^ 0x26D72238E15L;
            
            bl = this.c.a() != StrongStrictMode.Strict;
        
            return bl;
        }, this.a, l5);
        this.o = new ToggleOption("IgnoreAir", false, l4, "Vanilla mining is slower when you're not standing on ground\nThis setting allows you to mine at full speed even when not standing on ground\nThis won't work on all servers\n", (OptionBase)this.a);
        this.p = new ToggleOption("DoubleMine", false, "Allows you to mine two blocks at once\nOnly intended for Grim and probably won't work on other anticheats\n", l6, () -> {
            boolean bl;
            long l = E ^ 0x7FF5385B8FB4L;
            
            bl = this.c.a() != StrongStrictMode.Strict;
        
            return bl;
        }, this.a);
        this.q = new ModeOption("Await", DynamicAlwaysMode.Off, "Wait for blocks to break before swapping back\n - Off: Don't wait\n - Dynamic: Wait when uncertain\n - Always: Always wait\nTry turning this on, if AutoMine is failing\n", l3, (OptionBase)this.a);
        this.r = new OptionBase[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n, this.o, this.p, this.q};
        this.t = new ArrayList();
        this.u = 0;
        this.v = 0;
        this.x = -1;
        this.y = new ArrayList();
        this.z = new LongState16();
        this.A = -1;
        this.B = false;
        this.C = null;
        this.D = null;
        this.s = autoMine;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        long l;
        BlockHelper5 blockHelper5;
        long l2;
        block18: {
            Object[] objectArray2;
            BlockComponent1 blockComponent1;
            block19: {
                long l3;
                block20: {
                    Object object;
                    block17: {
                        Object[] objectArray3;
                        block15: {
                            long l4;
                            int n;
                            block16: {
                                l2 = (Long)objectArray[0];
                                blockHelper5 = (BlockHelper5)objectArray[1];
                                long l5 = l2 = E ^ l2;
                                long l6 = l5 ^ 0x2AC262E8728FL;
                                long l7 = l5 ^ 0xADB41F79AD8L;
                                long l8 = l5 ^ 0x51DF161CB8D7L;
                                n = (int)(l8 >>> 48);
                                l4 = l8 << 16 >>> 16;
                                l3 = l5 ^ 0x5E1F14E0322AL;
                                l = l5 ^ 0x1070EEE48B21L;
                                Object[] objectArray4 = ZkmStringPool.a("r", (long)-1848796099451339471L, (long)l2);
                                Object[] objectArray5 = new Object[2];
                                objectArray5[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.b>" + blockHelper5.a.toShortString();
                                objectArray5[0] = l6;
                                ZkmStringPool.a("r", (Object)objectArray5, (long)-1977426534989010438L, (long)l2);
                                objectArray3 = objectArray4;
                                
                                Object[] objectArray6 = new Object[2];
                                objectArray6[1] = l7;
                                objectArray6[0] = blockHelper5.a;
                                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)-1907158894426568931L, (long)l2);
                                if (objectArray3 == null) break block15;
                            
                                {
                                    if (object == false) break block16;
                                }
                                Object[] objectArray7 = new Object[2];
                                objectArray7[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.b>";
                                objectArray7[0] = l6;
                                ZkmStringPool.a("r", (Object)objectArray7, (long)-1977426534989010438L, (long)l2);
                                return;
                            }
                            Object[] objectArray8 = new Object[2];
                            objectArray8[1] = l4;
                            objectArray8[0] = (int)((char)n);
                            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)-1784749845989658189L, (long)l2);
                        }
                        
                        if (objectArray3 == null) break block17;
                    
                        {
                            if (object == false) break block18;
                            blockComponent1 = this;
                            objectArray2 = objectArray3;
                            if (l2 < 0L) break block19;
                            if (objectArray2 == null) break block20;
                        }
                        object = blockComponent1.t.isEmpty();
                    }
                    if (object != false) break block18;
                    blockComponent1 = this;
                }
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = l3;
                objectArray2 = objectArray9;
                objectArray9[0] = (ClientHelper19)this.t.get(0);
            }
            ZkmStringPool.a("\u00fd", (Object)blockComponent1, (Object)objectArray2, (long)-1730213085512459491L, (long)l2);
        }
        ClientHelper19 clientHelper19 = new ClientHelper19(this, blockHelper5);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l;
        ZkmStringPool.a("\u00fd", (Object)clientHelper19, (Object)objectArray10, (long)-1935437116931808779L, (long)l2);
        this.t.add(clientHelper19);
    }

    private void c(Object[] objectArray) {
        block9: {
            boolean bl;
            long l;
            long l2;
            long l3;
            ClientHelper19 clientHelper19;
            block7: {
                block8: {
                    clientHelper19 = (ClientHelper19)objectArray[0];
                    l3 = (Long)objectArray[1];
                    long l4 = l3 = E ^ l3;
                    l2 = l4 ^ 0x3C29C4D4E94FL;
                    l = l4 ^ 0x146477506712L;
                    CallSite callSite = ZkmStringPool.a("r", (long)9049938738581317361L, (long)l3);
                    
                    bl = clientHelper19.i;
                    if (callSite == null) break block7;
                    if (!bl) break block8;
                
                    return;
                }
                
                if (l3 <= 0L) break block9;
                bl = clientHelper19.g;
            
            }
            
            if (!bl) {
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l;
                objectArray2[1] = clientHelper19.a.b;
                objectArray2[0] = clientHelper19.a.a;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8982319492567530779L, (long)l3);
                clientHelper19.g = true;
            }
        
            clientHelper19.i = true;
            this.v = 0;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.c>" + clientHelper19.a.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.c>" + this.v + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.c>";
            objectArray3[0] = l2;
            ZkmStringPool.a("r", (Object)objectArray3, (long)9173502453024354874L, (long)l3);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean b(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        block10: {
            ClientHelper19 clientHelper19;
            block11: {
                int n2 = (Integer)objectArray[0];
                int n3 = (Integer)objectArray[1];
                int n4 = (Integer)objectArray[2];
                clientHelper19 = (ClientHelper19)objectArray[3];
                l = ((long)n2 << 48 | (long)n3 << 48 >>> 16 | (long)n4 << 32 >>> 32) ^ E;
                callSite = ZkmStringPool.a("r", (long)4282019188675829770L, (long)l);
                
                n = BlockComponent1.l.level.getBlockState(clientHelper19.a.a).isAir();
                if (callSite == null) break block10;
            
                if (n == 0) break block11;
                return true;
            }
            n = clientHelper19.e;
        }
        
        if (callSite == null) return n != 0;
    
        if (n <= 0) return 0 != 0;
        return 1 != 0;
    }

    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = E ^ l;
        Iterator iterator = this.t.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-3671284278328682902L, (long)l);
        while (iterator.hasNext()) {
            ClientHelper19 clientHelper19 = (ClientHelper19)iterator.next();
            clientHelper19.b = 0.0f;
            clientHelper19.c = -1;
            clientHelper19.e = 0;
            clientHelper19.f = false;
            clientHelper19.g = false;
            clientHelper19.h = false;
            clientHelper19.i = false;
            if (callSite != null) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] var1_1) {
        block211: {
            block209: {
                block210: {
                    block201: {
                        block200: {
                            block196: {
                                block198: {
                                    block212: {
                                        block199: {
                                            block197: {
                                                var2_2 = (Long)var1_1[0];
                                                v0 = var2_2 = BlockComponent1.E ^ var2_2;
                                                var4_3 = v0 ^ 93480394680926L;
                                                var6_4 = v0 ^ 56610374923204L;
                                                var8_5 = v0 ^ 101518868917229L;
                                                var10_6 = v0 ^ 85855113219183L;
                                                var12_7 = v0 ^ 139112828284269L;
                                                var14_8 = v0 ^ 133943531267073L;
                                                var16_9 = v0 ^ 108732432543071L;
                                                var18_10 = v0 ^ 108112385644843L;
                                                var20_11 = v0 ^ 85243478883817L;
                                                var22_12 = v0 ^ 75058433808491L;
                                                var24_13 = v0 ^ 79222390594139L;
                                                var26_14 = v0 ^ 75383986683741L;
                                                var28_15 = v0 ^ 128553822693857L;
                                                v1 = v0 ^ 83380805747544L;
                                                var30_16 = (int)(v1 >>> 48);
                                                var31_17 = (int)(v1 << 16 >>> 48);
                                                var32_18 = (int)(v1 << 32 >>> 32);
                                                var33_19 = v0 ^ 89153253512115L;
                                                var35_20 = v0 ^ 132423465383224L;
                                                var37_21 = v0 ^ 92028002423404L;
                                                var39_22 = v0 ^ 69478004645507L;
                                                var41_23 = v0 ^ 115556358494024L;
                                                var43_24 = v0 ^ 139251280391523L;
                                                var45_25 = v0 ^ 23754392327417L;
                                                var47_26 = v0 ^ 125840882078983L;
                                                var49_27 = v0 ^ 88617456534044L;
                                                var51_28 = v0 ^ 131054473717594L;
                                                var53_29 = v0 ^ 97805372200122L;
                                                var55_30 = v0 ^ 36965491983622L;
                                                var57_31 = v0 ^ 125856083249902L;
                                                var59_32 = ZkmStringPool.a("r", (long)5899375638208285368L, (long)var2_2);
                                                
                                                v2 = this.v--;
                                            
                                                {
                                                    if (v2 > 0) {
                                                        // empty if block
                                                    }
                                                }
                                                
                                                v5 = new Object[1];
                                                v5[0] = var33_19;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)5813368696060598719L, (long)var2_2);
                                                v6 = this.e.a();
                                            
                                                
                                                if (!v6) break block196;
                                            
                                                {
                                                    if (this.t.isEmpty()) break block196;
                                                }
                                                var60_33 = BlockComponent1.l.player.getInventory().getSelectedSlot();
                                                
                                                v10 = this.x;
                                            
                                                {
                                                    if (v10 == -1) break block197;
                                                    ** if (var60_33 == this.x) goto lbl103
                                                }
lbl-1000:
                                                // 1 sources

                                                {
                                                    v17 = new Object[1];
                                                    v17[0] = var18_10;
                                                    if (!PacketComponent2.c(v17)) {
                                                        v18 = new Object[2];
                                                        v18[1] = "SwapReset: slot changed " + this.x + " -> " + var60_33;
                                                        v18[0] = var55_30;
                                                        ZkmStringPool.a("r", (Object)v18, (long)5982977506353929843L, (long)var2_2);
                                                        v19 = new Object[1];
                                                        v19[0] = var35_20;
                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)6009622573201368458L, (long)var2_2);
                                                    }
                                                }
                                            }
                                            v20 = new Object[1];
                                            v20[0] = var18_10;
                                            
                                            if (!PacketComponent2.c(v20)) break block198;
                                        
                                            {
                                                v24 = new Object[1];
                                                v24[0] = var14_8;
                                                if (PacketComponent2.a(v24) == this.s) break block198;
                                            }
                                            v25 = new Object[1];
                                            v25[0] = var14_8;
                                            
                                            
                                            if (PacketComponent2.a(v25) == null) break block199;
                                        
                                            v27 = new Object[1];
                                            v27[0] = var14_8;
                                            v28 = PacketComponent2.a(v27);
                                        
                                            v30 = v28.c;
                                            break block212;
                                        }
                                        v30 = "null";
                                    }
                                    v31 = new Object[2];
                                    v31[1] = "SwapReset: external swap from " + v30;
                                    v31[0] = var55_30;
                                    ZkmStringPool.a("r", (Object)v31, (long)5982977506353929843L, (long)var2_2);
                                    v32 = new Object[1];
                                    v32[0] = var35_20;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)6009622573201368458L, (long)var2_2);
                                }
                                this.x = var60_33;
                            }
                            
                            v33 = this.c.a();
                        
                            {
                                if (v33 != StrongStrictMode.Strict) break block200;
                            }
                            v36 = new Object[1];
                            v36[0] = var28_15;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v36, (long)5838663632775089500L, (long)var2_2);
                            return;
                        }
                        
                        if (this.d.a() != DelayPostMode.On) break block201;
                    
                        {
                            if (!BlockComponent1.l.player.isUsingItem()) break block201;
                        }
                        v39 = new Object[1];
                        v39[0] = var35_20;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v39, (long)6009622573201368458L, (long)var2_2);
                        return;
                    }
                    var60_34 = new ArrayList<Iterator<E>>();
                    for (Iterator<E> var62_37 : this.t) {
                        block208: {
                            block207: {
                                block206: {
                                    block204: {
                                        block205: {
                                            block203: {
                                                block202: {
                                                    
                                                    
                                                    v40 = var62_37.e;
                                                
                                                    if (v40 == 0) {
                                                    }
                                                    ** GOTO lbl280
                                                
                                                    v43 = new Object[1];
                                                    v43[0] = var10_6;
                                                    ZkmStringPool.a("\u00fd", (Object)var62_37, (Object)v43, (long)5877709536738554500L, (long)var2_2);
                                                    v44 = new Object[2];
                                                    v44[1] = var62_37;
                                                    v44[0] = var39_22;
                                                    var63_38 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v44, (long)5945997157872066292L, (long)var2_2);
                                                    
                                                    v45 = var63_38;
                                                    v46 = FailInstantMode.Instant;
                                                
                                                    {
                                                        if (v45 != v46) break block202;
                                                    }
                                                    var62_37.b = 1.0f;
                                                    this.y.add(var62_37);
                                                    v50 = new Object[1];
                                                    v50[0] = var43_24;
                                                    ZkmStringPool.a("\u00fd", (Object)var62_37, (Object)v50, (long)5946732860931741575L, (long)var2_2);
                                                    break block204;
                                                }
                                                
                                                
                                                if (var63_38 != FailInstantMode.Normal) break block203;
                                            
                                                v52 = new Object[2];
                                                v52[1] = var62_37;
                                                v52[0] = var22_12;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v52, (long)5805092180601032295L, (long)var2_2);
                                                break block204;
                                            
                                            }
                                            
                                            
                                            if (var63_38 != FailInstantMode.Fail) break block205;
                                        
                                            var60_34.add(var62_37);
                                            v56 = new Object[1];
                                            v56[0] = var49_27;
                                            ZkmStringPool.a("\u00fd", var62_37, (Object)v56, (long)5942950261706767474L, (long)var2_2);
                                            break block204;
                                        
                                        }
                                        
                                        if (var63_38 == FailInstantMode.Retry) {
                                            v59 = new Object[1];
                                            v59[0] = var12_7;
                                            ZkmStringPool.a("\u00fd", var62_37, (Object)v59, (long)5947856822544107439L, (long)var2_2);
                                        }
                                    
                                    }
                                    
                                    continue;
lbl280:
                                    // 1 sources

                                    cfr_temp_0 = var62_37.b - 1.0f;
                                    v61 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                
                                    
                                    
                                    if (v61 < 0) break block206;
                                
                                
                                    {
                                        v67 = new Object[4];
                                        v67[3] = var62_37;
                                        v67[2] = var32_18;
                                        v67[1] = (int)((char)var31_17);
                                        v67[0] = (int)((char)var30_16);
                                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v67, (long)5945678323767272267L, (long)var2_2) != false) ** GOTO lbl350
                                    }
                                }
                                ++var62_37.e;
                                v68 = new Object[2];
                                v68[1] = var62_37;
                                v68[0] = var4_3;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v68, (long)5890412708433255284L, (long)var2_2);
                                v69 = new Object[2];
                                v69[1] = var62_37;
                                v69[0] = var22_12;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v69, (long)5805092180601032295L, (long)var2_2);
                                
                                
                                if (!this.m.a().booleanValue()) continue;
                            
                                v71 = new Object[2];
                                v71[1] = var24_13;
                                v71[0] = var62_37.a.a;
                                v72 = ZkmStringPool.a("r", (Object)v71, (long)5778099077732911067L, (long)var2_2);
                            
                                
                                
                                if (v72 != false) continue;
                            
                                var60_34.add(var62_37);
                            
                                
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{var62_37}, (long)5818726990799970560L, (long)var2_2);
                                v76 = new Object[1];
                                v76[0] = var57_31;
                                ZkmStringPool.a("\u00fd", var62_37, (Object)v76, (long)5957954034018414621L, (long)var2_2);
                                continue;
lbl350:
                                // 1 sources

                                v77 = this;
                            
                                
                                v79 = v77.d.a();
                                v80 = DelayPostMode.Delay;
                            
                                {
                                    if (v79 != v80 || !BlockComponent1.l.player.isUsingItem()) break block207;
                                    return;
                                }
                            }
                            
                            v84 = this.d.a();
                            v85 = DelayPostMode.Post;
                        
                            
                            if (v84 != v85) break block208;
                        
                            {
                                if (!BlockComponent1.l.player.isUsingItem()) break block208;
                            }
                            v90 = new Object[3];
                            v90[2] = var20_11;
                            v90[1] = var62_37.a.b;
                            v90[0] = var62_37.a.a;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v90, (long)5993628927183831515L, (long)var2_2);
                        }
                        this.y.add(var62_37);
                        v91 = new Object[1];
                        v91[0] = var41_23;
                        ZkmStringPool.a("\u00fd", var62_37, (Object)v91, (long)5915481946813318120L, (long)var2_2);
                        v92 = new Object[2];
                        v92[1] = var53_29;
                        v92[0] = var62_37;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v92, (long)5906721961914647467L, (long)var2_2);
                    }
                    this.t.removeAll(this.y);
                    this.t.removeAll(var60_34);
                    
                    
                    if (!this.t.isEmpty()) ** GOTO lbl440
                
                
                    {
                        if (!this.y.isEmpty()) ** GOTO lbl440
                    }
                    if (this.w) {
                        v99 = new Object[2];
                        v99[1] = "Dynamic await disabled";
                        v99[0] = var55_30;
                        ZkmStringPool.a("r", (Object)v99, (long)5982977506353929843L, (long)var2_2);
                    }
                    
                    this.w = false;
                    break block209;
lbl440:
                    // 2 sources

                    v100 = this.t.size();
                
                    
                    
                    if (v100 <= 1) break block209;
                
                
                    {
                        if (this.w) break block210;
                    }
                    v106 = new Object[2];
                    v106[1] = "Dynamic await enabled";
                    v106[0] = var55_30;
                    ZkmStringPool.a("r", (Object)v106, (long)5982977506353929843L, (long)var2_2);
                }
                this.w = true;
            }
            
            
            if (this.y.isEmpty() != false) return;
        
            v108 = this.t.isEmpty();
        
            
            if (v108 == false) return;
        
            var61_36 = true;
            for (Object var63_38 : this.y) {
                
                
                v111 = new Object[2];
                v111[1] = var63_38;
                v111[0] = var45_25;
                v112 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v111, (long)5869375196246842324L, (long)var2_2);
            
                if (v112 != false) continue;
            
                var61_36 = false;
                
                v115 = new Object[1];
                v115[0] = var14_8;
                if (PacketComponent2.a(v115) != AutoMine.x) {
                    v116 = new Object[1];
                    v116[0] = var37_21;
                    v117 = new Object[3];
                    v117[2] = var47_26;
                    v117[1] = (SilentAltMode2)this.s.L.a();
                    v117[0] = var63_38.a.a;
                    v118 = new Object[5];
                    v118[4] = var6_4;
                    v118[3] = ClientComponent123.a(v117);
                    v118[2] = (SilentAltMode2)this.s.L.a();
                    v118[1] = (int)ZkmStringPool.a("\u00fd", (Object)this.s, (Object)v116, (long)5921035339127563340L, (long)var2_2);
                    v118[0] = this.s;
                    PacketComponent2.e(v118);
                    v119 = new Object[1];
                    v119[0] = var8_5;
                    ZkmStringPool.a("\u00fd", (Object)var63_38, (Object)v119, (long)5825566326813468620L, (long)var2_2);
                    continue;
                }
            
                
                
                if (!((SilentAltMode2)this.s.L.a()).swapBack) continue;
            
                v123 = new Object[1];
                v123[0] = var37_21;
                v124 = new Object[1];
                v124[0] = var51_28;
                v125 = new Object[5];
                v125[4] = var6_4;
                v125[3] = PacketComponent2.b(v124);
                v125[2] = (SilentAltMode2)this.s.L.a();
                v125[1] = (int)ZkmStringPool.a("\u00fd", (Object)this.s, (Object)v123, (long)5921035339127563340L, (long)var2_2);
                v125[0] = this.s;
                PacketComponent2.e(v125);
            
            }
            
            
            if (var61_36 == false) return;
        
        
            {
                v130 = this;
            }
            v131 = new Object[1];
            v131[0] = var16_9;
            
            if (ZkmStringPool.a("\u00fd", (Object)v130, (Object)v131, (long)5834130586792188994L, (long)var2_2) == false) break block211;
        
            {
                if (this.t.isEmpty() == false) return;
            }
        }
        var62_37 = this.y.iterator();
        while (true) {
            if (!var62_37.hasNext()) {
                this.y.clear();
                v135 = new Object[2];
                v135[1] = var26_14;
                v135[0] = this.s;
                PacketComponent2.i(v135);
                v136 = new Object[2];
                v136[1] = "All tasks completed, swapping back";
                v136[0] = var55_30;
                ZkmStringPool.a("r", (Object)v136, (long)5982977506353929843L, (long)var2_2);
                ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)6003693611585299455L, (long)var2_2);
                return;
            }
            var63_38 = (ClientHelper19)var62_37.next();
            
            v137 = this.s;
        
            {
                if (!v137.A.f.a().booleanValue()) continue;
            }
            this.s.A.p.putIfAbsent(var63_38.a.a, System.currentTimeMillis());
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] var1_1) {
        block162: {
            block161: {
                block160: {
                    block158: {
                        block159: {
                            block155: {
                                block157: {
                                    block156: {
                                        block154: {
                                            block151: {
                                                block153: {
                                                    block152: {
                                                        block150: {
                                                            var2_2 = (Long)var1_1[0];
                                                            v0 = var2_2 = BlockComponent1.E ^ var2_2;
                                                            var4_3 = v0 ^ 119891498800056L;
                                                            var6_4 = v0 ^ 75246949250355L;
                                                            var8_5 = v0 ^ 122788926444135L;
                                                            var10_6 = v0 ^ 3502243470984L;
                                                            var12_7 = v0 ^ 93488444086083L;
                                                            var14_8 = v0 ^ 16919343838159L;
                                                            var16_9 = v0 ^ 73366650826088L;
                                                            var18_10 = v0 ^ 86227560699148L;
                                                            var20_11 = v0 ^ 138979497528084L;
                                                            var22_12 = v0 ^ 76750506353674L;
                                                            var24_13 = v0 ^ 124900827479522L;
                                                            var26_14 = v0 ^ 82663245948753L;
                                                            var28_15 = v0 ^ 127623078353488L;
                                                            var30_16 = v0 ^ 32441049269517L;
                                                            var32_17 = v0 ^ 86212091153125L;
                                                            var34_18 = v0 ^ 132561037459286L;
                                                            v1 = ZkmStringPool.a("r", (long)5896890853763091123L, (long)var2_2);
                                                            v2 = new Object[1];
                                                            v2[0] = var4_3;
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)5811332475387009460L, (long)var2_2);
                                                            var36_19 = v1;
                                                            
                                                            v3 = BlockComponent1.l.player.isUsingItem();
                                                        
                                                            {
                                                                if (!v3) break block150;
                                                                ** if (this.d.a() != DelayPostMode.On) goto lbl61
                                                            }
lbl-1000:
                                                            // 1 sources

                                                            {
                                                                if (this.A != -1) {
                                                                    v10 = new Object[2];
                                                                    v10[1] = var34_18;
                                                                    v10[0] = this.s;
                                                                    PacketComponent2.i(v10);
                                                                    this.A = -1;
                                                                }
                                                                v11 = new Object[1];
                                                                v11[0] = var6_4;
                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)6011544623915541889L, (long)var2_2);
                                                                return;
                                                            }
lbl61:
                                                            // 1 sources

                                                            
                                                            v12 = this.d.a();
                                                            v13 = DelayPostMode.Delay;
                                                        
                                                            if (v12 == v13) {
                                                                return;
                                                            }
                                                        }
                                                        
                                                        v15 = this.t.isEmpty();
                                                    
                                                        
                                                        if (!v15) break block151;
                                                    
                                                        {
                                                            if (this.A == -1) break block152;
                                                        }
                                                        v20 = new Object[2];
                                                        v20[1] = var34_18;
                                                        v20[0] = this.s;
                                                        PacketComponent2.i(v20);
                                                        this.A = -1;
                                                        v21 = new Object[2];
                                                        v21[1] = "Strict: swapped back (no tasks)";
                                                        v21[0] = var30_16;
                                                        ZkmStringPool.a("r", (Object)v21, (long)5984424396781248120L, (long)var2_2);
                                                    }
                                                    
                                                    v22 = this.y.isEmpty();
                                                
                                                    
                                                    if (v22) break block153;
                                                    v24 = this.y;
                                                
                                                    for (ClientHelper19 var38_22 : v24) {
                                                        
                                                        v26 = this;
                                                    
                                                        {
                                                            v30 = v26.s.A.f.a();
                                                            if (!v30.booleanValue()) continue;
                                                        }
                                                        this.s.A.p.putIfAbsent(var38_22.a.a, System.currentTimeMillis());
                                                    }
                                                    this.y.clear();
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)6006213761795482612L, (long)var2_2);
                                                }
                                                return;
                                            }
                                            var37_21 = (ClientHelper19)this.t.get(0);
                                            var38_23 = var37_21.a;
                                            var39_24 = var38_23.a;
                                            var40_25 = var38_23.b;
                                            
                                            cfr_temp_0 = var37_21.b - 0.0f;
                                            v31 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                        
                                            {
                                                if (v31 != false) break block154;
                                                v36 = new Object[2];
                                                v36[1] = var39_24;
                                                v36[0] = var20_11;
                                                ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v36, (long)5827481338937986456L, (long)var2_2) == false) goto lbl171
                                            }
lbl-1000:
                                            // 1 sources

                                            {
                                                v37 = new Object[1];
                                                v37[0] = var16_9;
                                                ZkmStringPool.a("\u00fd", (Object)var37_21, (Object)v37, (long)5948188685962418060L, (long)var2_2);
                                                v38 = new Object[2];
                                                v38[1] = var37_21;
                                                v38[0] = var10_6;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)5949062652826312447L, (long)var2_2);
                                                this.y.add(var37_21);
                                                this.t.remove(0);
                                                return;
                                            }
                                        }
                                        
                                        
                                        if (!BlockComponent1.l.level.getBlockState(var39_24).isAir()) break block155;
                                    
                                    
                                        {
                                            if (this.d.a() != DelayPostMode.Post) break block156;
                                        }
                                        v45 = BlockComponent1.l.player.isUsingItem();
                                        if (v45) {
                                            v46 = new Object[3];
                                            v46[2] = var24_13;
                                            v46[1] = var40_25;
                                            v46[0] = var39_24;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v46, (long)5991645537428783568L, (long)var2_2);
                                        }
                                    }
                                    var37_21.b = 1.0f;
                                    v47 = new Object[1];
                                    v47[0] = var12_7;
                                    ZkmStringPool.a("\u00fd", (Object)var37_21, (Object)v47, (long)5914140429115737059L, (long)var2_2);
                                    this.y.add(var37_21);
                                    this.t.remove(0);
                                    
                                    
                                    if (!this.t.isEmpty()) break block157;
                                
                                
                                    {
                                        v51 = this.A;
                                    }
                                    
                                    if (v51 == -1) break block157;
                                    v52 = new Object[2];
                                    v52[1] = var34_18;
                                    v52[0] = this.s;
                                    PacketComponent2.i(v52);
                                    v53 = this;
                                
                                    v53.A = -1;
                                    v55 = new Object[2];
                                    v55[1] = "Strict: swapped back (task complete)";
                                    v55[0] = var30_16;
                                    ZkmStringPool.a("r", (Object)v55, (long)5984424396781248120L, (long)var2_2);
                                }
                                return;
                            }
                            
                            
                            if (!this.m.a().booleanValue()) break block158;
                        
                        
                            {
                                v63 = new Object[2];
                                v63[1] = var28_15;
                                v63[0] = var39_24;
                                if (ZkmStringPool.a("r", (Object)v63, (long)5774971934831495120L, (long)var2_2) != false) break block158;
                            }
                            v64 = new Object[1];
                            v64[0] = var32_17;
                            ZkmStringPool.a("\u00fd", (Object)var37_21, (Object)v64, (long)5955407697531039766L, (long)var2_2);
                            this.t.remove(0);
                            v65 = this.t.isEmpty();
                            if (v65) {
                                
                                if (this.A == -1) break block159;
                                v66 = new Object[2];
                                v66[1] = var34_18;
                                v66[0] = this.s;
                                PacketComponent2.i(v66);
                                v67 = this;
                            
                                v67.A = -1;
                            }
                        }
                        return;
                    }
                    v69 = new Object[3];
                    v69[2] = var18_10;
                    v69[1] = (SilentAltMode2)this.s.L.a();
                    v69[0] = var39_24;
                    var41_26 = ClientComponent123.a(v69);
                    
                    v70 = var41_26;
                    v71 = -1;
                
                    {
                        if (v70 == v71) ** GOTO lbl-1000
                        if (var41_26 == this.A) ** GOTO lbl-1000
                    }
                    if (this.A != -1) {
                        v78 = new Object[2];
                        v78[1] = var34_18;
                        v78[0] = this.s;
                        PacketComponent2.i(v78);
                    }
                    v79 = new Object[1];
                    v79[0] = var8_5;
                    v80 = new Object[5];
                    v80[4] = var14_8;
                    v80[3] = var41_26;
                    v80[2] = (SilentAltMode2)this.s.L.a();
                    v80[1] = (int)ZkmStringPool.a("\u00fd", (Object)this.s, (Object)v79, (long)5917873237400265799L, (long)var2_2);
                    v80[0] = this.s;
                    
                    
                    if (!PacketComponent2.e(v80)) ** GOTO lbl397
                
                    this.A = var41_26;
                    v82 = new Object[2];
                    v82[1] = "Strict: swapped to slot " + var41_26;
                    v82[0] = var30_16;
                    ZkmStringPool.a("r", (Object)v82, (long)5984424396781248120L, (long)var2_2);
                
lbl-1000:
                    // 2 sources

                    {
                        v86 = this.A;
                    }
                    
                    if (v86 == -1) break block160;
                
                    {
                        v91 = ((SilentAltMode2)this.s.L.a()).swapBack;
                        if (!v91) break block160;
                    }
                    v92 = new Object[1];
                    v92[0] = var22_12;
                    if (PacketComponent2.a(v92) == this.s) {
                        v93 = new Object[1];
                        v93[0] = var8_5;
                        v94 = new Object[1];
                        v94[0] = var26_14;
                        v95 = new Object[5];
                        v95[4] = var14_8;
                        v95[3] = PacketComponent2.b(v94);
                        v95[2] = (SilentAltMode2)this.s.L.a();
                        v95[1] = (int)ZkmStringPool.a("\u00fd", (Object)this.s, (Object)v93, (long)5917873237400265799L, (long)var2_2);
                        v95[0] = this.s;
                        PacketComponent2.e(v95);
                    }
                }
                ClientComponent129.b = true;
                
                
                if (!BlockComponent1.l.gameMode.isDestroying()) break block161;
            
                BlockComponent1.l.gameMode.continueDestroyBlock(var39_24, var40_25);
                break block162;
            
            }
            BlockComponent1.l.gameMode.startDestroyBlock(var39_24, var40_25);
        }
        BlockComponent1.l.getConnection().send((Packet)new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
        ClientComponent129.a = true;
        var42_27 = ((ClientPlayerInteractionManagerAccessor)BlockComponent1.l.gameMode).getDestroyProgress();
        var37_21.b = Math.min(var42_27, 0.99f);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        float f;
        boolean bl;
        int n;
        int n2;
        CallSite callSite;
        long l;
        int n3;
        long l2;
        block42: {
            block43: {
                block40: {
                    block41: {
                        block38: {
                            block39: {
                                l2 = (Long)objectArray[0];
                                long l3 = l2 = E ^ l2;
                                long l4 = l3 ^ 0x516E5F551216L;
                                long l5 = l3 ^ 0x4ACBF4C41F4EL;
                                n3 = (int)(l5 >>> 48);
                                l = l5 << 16 >>> 16;
                                callSite = ZkmStringPool.a("r", (long)4741967884782901928L, (long)l2);
                                
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = (double)(this.s.O.a(new Object[0]) * 50);
                                objectArray2[0] = l4;
                                n2 = this.z.a(objectArray2);
                                if (callSite == null) break block38;
                            
                                {
                                    if (n2 != 0) break block39;
                                    return false;
                                }
                            }
                            n2 = this.y.isEmpty();
                        }
                        
                        if (callSite == null) break block40;
                    
                        {
                            if (n2 != 0) break block41;
                            return false;
                        }
                    }
                    n2 = this.v;
                }
                
                if (callSite == null) break block42;
            
                {
                    if (n2 <= 0) break block43;
                    return false;
                }
            }
            n2 = this.t.isEmpty() ? 1 : 0;
        }
        
        if (callSite == null) return n2 != 0;
    
        {
            if (n2 != 0) return 1 != 0;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = (int)((char)n3);
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)4657373391488210474L, (long)l2) == false) return false;
        }
        ClientHelper19 clientHelper19 = (ClientHelper19)this.t.get(0);
        
        n = this.t.size();
    
        {
            if (n != 1) return false;
        }
        
        
        if (clientHelper19.i) return false;
    
        bl = clientHelper19.f;
    
        
        
        if (!bl) return false;
    
        float f2 = clientHelper19.b - 1.0f;
        f = f2 == 0.0f ? 0 : (f2 < 0.0f ? -1 : 1);
    
        
        if (f >= 0) return false;
        return true;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean d(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block10: {
            block11: {
                l = (Long)objectArray[0];
                l = E ^ l;
                callSite = ZkmStringPool.a("r", (long)4356042855792371477L, (long)l);
                
                bl = this.y.isEmpty();
                if (callSite == null) break block10;
            
                if (bl) break block11;
                return true;
            }
            bl = this.t.isEmpty();
        }
        
        if (callSite == null) return bl;
    
        if (bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] var1_1) {
        var2_2 = (BlockPos)var1_1[0];
        var3_3 = (Long)var1_1[1];
        var5_4 = (var3_3 = BlockComponent1.E ^ var3_3) ^ 115369562030525L;
        var8_5 = this.t.iterator();
        var7_6 = ZkmStringPool.a("r", (long)-3069902908478190077L, (long)var3_3);
        block16: while (var8_5.hasNext()) {
            v0 /* !! */  = var8_5.next();
            do {
                block21: {
                    var9_7 = (ClientHelper19)v0 /* !! */ ;
                    
                    v1 = var9_7.a.a.equals((Object)var2_2);
                    v2 = var7_6;
                    if (var3_3 < 0L) ** GOTO lbl28
                    if (v2 != null) {
                    }
                    ** GOTO lbl43
                
                    {
                        v2 = var7_6;
lbl28:
                        // 2 sources

                        if (v2 == null) return v6;
                        if (!v1) break block21;
                    }
                    v7 = new Object[2];
                    v7[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.e>";
                    v7[0] = var5_4;
                    ZkmStringPool.a("r", (Object)v7, (long)-2901295467358364984L, (long)var3_3);
                    return true;
                }
                if (var7_6 != null) continue block16;
                v0 /* !! */  = this.y.iterator();
            } while (var3_3 < 0L);
        }
        var8_5 = v0 /* !! */ ;
        do {
            v1 = var8_5.hasNext();
lbl43:
            // 2 sources

            if (v1 == false) return false;
            var9_7 = (ClientHelper19)var8_5.next();
            
            v8 = var9_7.a.a.equals((Object)var2_2);
            v9 = var7_6;
            if (var3_3 > 0L) {
                if (v9 == null) return v8;
            }
            ** GOTO lbl61
        
            {
                v9 = var7_6;
lbl61:
                // 2 sources

                if (v9 == null) return v13;
                if (!v8) continue;
            }
            v14 = new Object[2];
            v14[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.e>";
            v14[0] = var5_4;
            ZkmStringPool.a("r", (Object)v14, (long)-2901295467358364984L, (long)var3_3);
            return true;
        } while (var7_6 != null);
        return false;
    }

    private FailInstantMode a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ClientHelper19 clientHelper19 = (ClientHelper19)objectArray[1];
        long l2 = (l = E ^ l) ^ 0x7D69E4450F94L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = false;
        objectArray2[0] = clientHelper19;
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6504400457160794539L, (long)l);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private FailInstantMode b(Object[] var1_1) {
        block114: {
            block115: {
                block112: {
                    block113: {
                        block111: {
                            block110: {
                                block109: {
                                    block107: {
                                        block108: {
                                            block100: {
                                                block101: {
                                                    block105: {
                                                        block106: {
                                                            block103: {
                                                                block104: {
                                                                    block102: {
                                                                        block99: {
                                                                            block97: {
                                                                                block98: {
                                                                                    var5_2 = (ClientHelper19)var1_1[0];
                                                                                    var4_3 = ((Boolean)var1_1[1]).booleanValue();
                                                                                    var2_4 = (Long)var1_1[2];
                                                                                    v0 = var2_4 = BlockComponent1.E ^ var2_4;
                                                                                    var6_5 = v0 ^ 138079345160L;
                                                                                    var8_6 = v0 ^ 19703429366651L;
                                                                                    var10_7 = v0 ^ 69774463767114L;
                                                                                    var12_8 = v0 ^ 124407465239251L;
                                                                                    var14_9 = v0 ^ 114698432023563L;
                                                                                    var16_10 = v0 ^ 123379949985600L;
                                                                                    var18_11 = v0 ^ 7519618674250L;
                                                                                    var20_12 = v0 ^ 83058209069644L;
                                                                                    var22_13 = v0 ^ 52960748848144L;
                                                                                    var25_14 = var5_2.a;
                                                                                    var24_15 = ZkmStringPool.a("r", (long)56726809214180271L, (long)var2_4);
                                                                                    
                                                                                    v1 /* !! */  = this.b.a().booleanValue();
                                                                                    if (var24_15 == null) break block97;
                                                                                    if (v1 /* !! */  != 0) break block98;
                                                                                    ** GOTO lbl26
                                                                                
                                                                                }
                                                                                v7 = new Object[2];
                                                                                v7[1] = var25_14.a;
                                                                                v7[0] = var10_7;
                                                                                v1 /* !! */  = ZkmStringPool.a("r", (Object)v7, (long)22911066022346377L, (long)var2_4);
                                                                            }
                                                                            
                                                                            v3 = var24_15;
lbl53:
                                                                            // 2 sources

                                                                            if (var2_4 >= 0L) {
                                                                                if (v3 == null) break block99;
                                                                                if (v1 /* !! */  == 0) {
                                                                                    return FailInstantMode.Fail;
                                                                                }
                                                                            }
                                                                            ** GOTO lbl73
                                                                        
                                                                            v10 = new Object[2];
                                                                            v10[1] = var25_14.a;
                                                                            v10[0] = var6_5;
                                                                            v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)126981642515553412L, (long)var2_4);
                                                                        }
                                                                        
                                                                        if (var2_4 < 0L) break block100;
                                                                        v3 = var24_15;
lbl73:
                                                                        // 2 sources

                                                                        if (v3 == null) break block100;
                                                                        if (v1 /* !! */  == 0) break block101;
                                                                        ** GOTO lbl79
                                                                    
                                                                        var5_2.b = 1.0f;
                                                                        v12 = this.s.G.a().booleanValue();
                                                                    }
                                                                    
                                                                    v13 = var24_15;
lbl102:
                                                                    // 2 sources

                                                                    if (v13 == null) break block103;
                                                                    if (v12 == 0) break block104;
                                                                
                                                                    v18 = new Object[3];
                                                                    v18[2] = var22_13;
                                                                    v18[1] = (SilentAltMode2)this.s.L.a();
                                                                    v18[0] = var25_14.a;
                                                                    var26_16 = ClientComponent123.a(v18);
                                                                    
                                                                    v12 = var26_16;
                                                                    if (var24_15 == null) break block103;
                                                                    if (v12 == -1) break block104;
                                                                    ** GOTO lbl121
                                                                
                                                                }
                                                                
                                                                v28 = new Object[3];
                                                                v28[2] = var20_12;
                                                                v28[1] = var25_14.b;
                                                                v28[0] = var25_14.a;
                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)142360449085702213L, (long)var2_4);
                                                                this.z.a(new Object[0]);
                                                                v29 = this.s;
                                                                v30 /* !! */  = var24_15;
                                                                if (var2_4 <= 0L) break block105;
                                                                if (v30 /* !! */  == null) break block106;
                                                                v12 = (int)v29.G.a().booleanValue();
                                                            
                                                            }
                                                            
                                                            if (v12 == 0) return FailInstantMode.Instant;
                                                            v29 = this.s;
                                                        
                                                        }
                                                        v33 = new Object[2];
                                                        v30 /* !! */  = v33;
                                                        v33[1] = var18_11;
                                                    }
                                                    v30 /* !! */ [0] = v29;
                                                    PacketComponent2.i(v30 /* !! */ );
                                                    return FailInstantMode.Instant;
                                                }
                                                v1 /* !! */  = var4_3;
                                            }
                                            
                                            if (v1 /* !! */  != 0) {
                                                return FailInstantMode.Normal;
                                            }
                                        
                                            
                                            v35 = this.c.a() == StrongStrictMode.Strong ? 3 : 1;
                                        
                                            var26_17 = v35;
                                            
                                            v37 = this.i.a().booleanValue();
                                            v38 = var24_15;
                                            if (var2_4 < 0L) ** GOTO lbl237
                                            if (v38 == null) break block107;
                                            if (v37 == 0) break block108;
                                            ** GOTO lbl218
                                        
                                        }
                                        v42 = new Object[2];
                                        v42[1] = var26_17;
                                        v42[0] = var16_10;
                                        v37 = (int)PacketHelper10.b(v42);
                                    }
                                    
                                    v38 = var24_15;
lbl237:
                                    // 2 sources

                                    if (v38 == null) break block109;
                                    if (v37 == 0) {
                                        return FailInstantMode.Retry;
                                    }
                                
                                    v45 = new Object[3];
                                    v45[2] = var22_13;
                                    v45[1] = (SilentAltMode2)this.s.L.a();
                                    v45[0] = var25_14.a;
                                    v37 = ClientComponent123.a(v45);
                                }
                                var27_18 = v37;
                                
                                v46 = var27_18;
                                v47 = -1;
                                if (var2_4 <= 0L || var24_15 == null) break block110;
                                if (v46 == v47) break block111;
                                ** GOTO lbl263
                            
                            }
                            
                            if (v46 != v47) ** GOTO lbl288
                            v51 = var27_18;
                            if (var24_15 == null) break block111;
                            ** GOTO lbl282
                        
                        }
                        
                        v57 = this;
                        v58 = var24_15;
                        if (var2_4 <= 0L) break block112;
                        if (v58 == null) break block113;
                        if (v57.c.a() != StrongStrictMode.Strong) ** GOTO lbl341
                        ** GOTO lbl313
                    
                    }
                    v65 = new Object[3];
                    v65[2] = var25_14.b;
                    v65[1] = var14_9;
                    v58 = v65;
                    v65[0] = var25_14.a;
                }
                ZkmStringPool.a("\u00fd", (Object)v57, (Object)v58, (long)49232172346782494L, (long)var2_4);
                BlockComponent1.l.player.connection.send((Packet)new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
            }
            var5_2.e = 1;
            v66 = new Object[2];
            v66[1] = var18_11;
            v62 = v66;
            v66[0] = this.s;
        }
        PacketComponent2.i(v62);
        return FailInstantMode.Normal;
    }

    private void g(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        Direction direction = (Direction)objectArray[2];
        long l2 = l = E ^ l;
        long l3 = l2 ^ 0x1CCAF4387A12L;
        long l4 = l2 ^ 0x3E968F7DF71DL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = direction;
        objectArray2[1] = l3;
        objectArray2[0] = blockPos;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6559808735469582256L, (long)l);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l4;
        objectArray3[1] = direction;
        objectArray3[0] = blockPos;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-6404686028391923080L, (long)l);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void h(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        Direction direction = (Direction)objectArray[2];
        long l2 = (l = E ^ l) ^ 0x38D55DA2CE16L;
        boolean bl = AntiCheat.U;
        AntiCheat.U = true;
        try {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = direction;
            objectArray2[2] = l2;
            objectArray2[1] = blockPos;
            objectArray2[0] = ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK;
            ClientComponent140.a(objectArray2);
        }
        finally {
            AntiCheat.U = bl;
        }
    }

    private void i(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        Direction direction = (Direction)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = E ^ l) ^ 0x4F302B060BA9L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = direction;
        objectArray2[2] = l2;
        objectArray2[1] = blockPos;
        objectArray2[0] = ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK;
        ClientComponent140.a(objectArray2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void j(Object[] objectArray) {
        BlockComponent1 blockComponent1;
        long l;
        long l2;
        Direction direction;
        BlockPos blockPos;
        block10: {
            blockPos = (BlockPos)objectArray[0];
            direction = (Direction)objectArray[1];
            l2 = (Long)objectArray[2];
            l = (l2 = E ^ l2) ^ 0x6AA8C99924E5L;
            CallSite callSite = ZkmStringPool.a("r", (long)-297274425147776839L, (long)l2);
            blockComponent1 = this;
            if (callSite == null) break block10;
            {
                catch (MatchException matchException) {
                    throw ZkmStringPool.a("r", (Object)matchException, (long)-387656284209369949L, (long)l2);
                }
            }
            
            if (!blockComponent1.i.a().booleanValue()) return;
            blockComponent1 = this;
        
        }
        
        if (blockComponent1.a.a() != NCPGrimMode4.Grim) {
            return;
        }
    
        BlockPos blockPos2 = blockPos.above(0);
        this.s.ac = true;
        try {
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = direction;
            objectArray2[1] = l;
            objectArray2[0] = blockPos2;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-431898235289364825L, (long)l2);
            return;
        }
        finally {
            this.s.ac = false;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void k(Object[] var1_1) {
        block29: {
            block27: {
                block28: {
                    block26: {
                        block25: {
                            block24: {
                                var2_2 = (Long)var1_1[0];
                                var4_3 = (ClientHelper19)var1_1[1];
                                v0 = var2_2 = BlockComponent1.E ^ var2_2;
                                var5_4 = v0 ^ 52357646798307L;
                                var7_5 = v0 ^ 72136761426015L;
                                var9_6 = ZkmStringPool.a("r", (long)1327109518237419788L, (long)var2_2);
                                
                                v1 = var4_3.h;
                                if (var9_6 == null) break block24;
                            
                                {
                                    if (v1 != false) return;
                                }
                                v1 = var4_3.i;
                            }
                            
                            if (var9_6 == null) break block25;
                            if (v1) {
                                return;
                            }
                        
                            
                            v5 = this;
                            if (var2_2 <= 0L) break block26;
                            v1 = v5.i.a();
                        
                        }
                        if (v1 == false) return;
                        v5 = this;
                    }
                    
                    if (v5.a.a() != NCPGrimMode4.Grim) {
                        return;
                    }
                
                    
                    v8 = var4_3.e;
                    v9 = var9_6;
                    if (var2_2 > 0L) {
                        if (v9 == null) break block27;
                    }
                    ** GOTO lbl68
                
                    {
                        if (v8 > 0) break block28;
                        return;
                    }
                }
                v12 = new Object[2];
                v12[1] = 0;
                v12[0] = var5_4;
                v8 = (int)PacketHelper10.b(v12);
            }
            
            v9 = var9_6;
lbl68:
            // 2 sources

            if (v9 == null) break block29;
            if (v8 == 0) {
                return;
            }
        
            var4_3.h = true;
            v8 = var10_7 = 0;
        }
        while (var10_7 < 0) {
            v14 = new Object[3];
            v14[2] = var7_5;
            v14[1] = var4_3.a.b;
            v14[0] = var4_3.a.a;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)1179807796720137530L, (long)var2_2);
            ++var10_7;
lbl85:
            // 2 sources

            ** while (var9_6 == null)
lbl86:
            // 1 sources

        }
lbl87:
        // 2 sources

        if (var2_2 <= 0L) ** GOTO lbl85
    }

    public void l(Object[] objectArray) {
        ClientHelper19 clientHelper19 = (ClientHelper19)objectArray[0];
        BlockComponent1.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK, clientHelper19.a.a, clientHelper19.a.b));
    }

    private float a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ClientHelper19 clientHelper19 = (ClientHelper19)objectArray[1];
        long l2 = (l = E ^ l) ^ 0x238B4CCDA1AEL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = false;
        objectArray2[1] = clientHelper19;
        objectArray2[0] = l2;
        return (float)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2364921907128539396L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float b(Object[] var1_1) {
        block37: {
            block38: {
                block35: {
                    block36: {
                        block33: {
                            block34: {
                                block30: {
                                    block31: {
                                        block32: {
                                            var2_2 = (Long)var1_1[0];
                                            var5_3 = (ClientHelper19)var1_1[1];
                                            var4_4 = ((Boolean)var1_1[2]).booleanValue();
                                            v0 = var2_2 = BlockComponent1.E ^ var2_2;
                                            var6_5 = v0 ^ 36007106876415L;
                                            var8_6 = v0 ^ 98940863578404L;
                                            var11_7 = var5_3.a;
                                            var12_8 = BlockComponent1.l.level.getBlockState(var11_7.a);
                                            var10_9 = ZkmStringPool.a("r", (long)2890093983205880701L, (long)var2_2);
                                            
                                            v1 = var12_8.isAir();
                                            if (var10_9 == null) break block30;
                                        
                                            {
                                                if (v1 == 0) break block31;
                                                if (var2_2 < 0L) return var5_3.b;
                                                if (var4_4 == 0) break block32;
                                                return 1.0f;
                                            }
                                        }
                                        var5_3.f = true;
                                        var5_3.b = 1.0f;
                                        return var5_3.b;
                                    }
                                    v1 = var4_4;
                                }
                                
                                if (var10_9 == null) break block33;
                            
                                {
                                    if (v1 != 0) break block34;
                                    ** if (var5_3.e > 1) goto lbl53
                                }
lbl-1000:
                                // 1 sources

                                {
                                    var5_3.f = false;
                                    return var5_3.b;
                                }
                            }
                            v9 = new Object[3];
                            v9[2] = (SilentAltMode2)this.s.L.a();
                            v9[1] = var6_5;
                            v9[0] = var12_8;
                            v1 = ClientComponent123.b(v9);
                        }
                        var13_10 = v1;
                        v10 = new Object[4];
                        v10[3] = (boolean)this.o.a();
                        v10[2] = BlockComponent1.l.player.getInventory().getItem(var13_10);
                        v10[1] = var8_6;
                        v10[0] = var11_7.a;
                        var14_11 = ClientComponent105.b(v10);
                        
                        v11 = this;
                        if (var10_9 == null) break block35;
                    
                        {
                            if (!v11.w) break block36;
                        }
                        v14 = 1.0;
                        break block38;
                    }
                    v11 = this;
                }
                v14 = v11.n.a(new Object[0]);
            }
            var15_12 = v14;
            
            if (var10_9 == null) return var5_3.b += (float)((double)var14_11 * (1.0 / var15_12));
        
            {
                if (var4_4 == 0) break block37;
                return var5_3.b + (float)((double)var14_11 * (1.0 / var15_12));
            }
        }
        var5_3.f = true;
        return var5_3.b += (float)((double)var14_11 * (1.0 / var15_12));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void m(Object[] var1_1) {
        block50: {
            block51: {
                block48: {
                    block49: {
                        block43: {
                            block44: {
                                block46: {
                                    block52: {
                                        block47: {
                                            block45: {
                                                var4_2 = (ClientHelper19)var1_1[0];
                                                var2_3 = (Long)var1_1[1];
                                                v0 = var2_3 = BlockComponent1.E ^ var2_3;
                                                var5_4 = v0 ^ 116353016191313L;
                                                var7_5 = v0 ^ 74433206153020L;
                                                var9_6 = v0 ^ 113463841069578L;
                                                var11_7 = v0 ^ 39015581650580L;
                                                var13_8 = v0 ^ 83923941299901L;
                                                var15_9 = v0 ^ 92973544260109L;
                                                var17_10 = v0 ^ 28396783105547L;
                                                var19_11 = v0 ^ 108247029131351L;
                                                var22_12 = var4_2.a;
                                                var21_13 = ZkmStringPool.a("r", (long)7822430268518873064L, (long)var2_3);
                                                v1 = new Object[3];
                                                v1[2] = var19_11;
                                                v1[1] = (SilentAltMode2)this.s.L.a();
                                                v1[0] = var22_12.a;
                                                var23_14 = ClientComponent123.a(v1);
                                                
                                                v2 = var23_14;
                                                if (var21_13 == null) break block43;
                                            
                                                {
                                                    if (v2 == -1) break block44;
                                                    v8 = var23_14;
                                                    v9 = BlockComponent1.l.player.getInventory().getSelectedSlot();
                                                    if (var2_3 <= 0L) break block45;
                                                }
                                                if (v8 != v9) ** GOTO lbl-1000
                                                v8 = var23_14;
                                                v9 = ((ClientPlayerInteractionManagerAccessor)BlockComponent1.l.gameMode).getCarriedIndex();
                                            }
                                            
                                            if (v8 == v9) break block44;
                                        
lbl-1000:
                                            // 2 sources

                                            {
                                                if (var2_3 < 0L) ** GOTO lbl-1000
                                                v15 = new Object[1];
                                                v15[0] = var5_4;
                                                if (PacketComponent2.a(v15) == AutoMine.x) ** GOTO lbl-1000
                                            }
                                            v16 = this.s;
                                            if (var2_3 <= 0L) break block52;
                                            v17 = new Object[1];
                                            v17[0] = var7_5;
                                            v18 = new Object[5];
                                            v18[4] = var11_7;
                                            v18[3] = var23_14;
                                            v18[2] = (SilentAltMode2)this.s.L.a();
                                            v18[1] = (int)ZkmStringPool.a("\u00fd", (Object)this.s, (Object)v17, (long)8033205974935312668L, (long)var2_3);
                                            v18[0] = v16;
                                            PacketComponent2.e(v18);
                                            v19 = new Object[1];
                                            v19[0] = var13_8;
                                            ZkmStringPool.a("\u00fd", (Object)var4_2, (Object)v19, (long)7892700961919638172L, (long)var2_3);
                                            break block47;
lbl-1000:
                                            // 2 sources

                                            {
                                                v2 = (int)((SilentAltMode2)this.s.L.a()).swapBack;
                                                v20 = var21_13;
                                                if (var2_3 <= 0L) ** GOTO lbl116
                                                if (v20 == null) break block46;
                                                if (v2 == 0) break block47;
                                            }
                                            v21 = new Object[1];
                                            v21[0] = var7_5;
                                            v22 = new Object[1];
                                            v22[0] = var9_6;
                                            v23 = new Object[5];
                                            v23[4] = var11_7;
                                            v23[3] = PacketComponent2.b(v22);
                                            v23[2] = (SilentAltMode2)this.s.L.a();
                                            v23[1] = (int)ZkmStringPool.a("\u00fd", (Object)this.s, (Object)v21, (long)8033205974935312668L, (long)var2_3);
                                            v23[0] = this.s;
                                            PacketComponent2.e(v23);
                                        }
                                        v16 = this.s;
                                    }
                                    v2 = (int)((SilentAltMode2)v16.L.a()).swapBack;
                                }
                                
                                v20 = var21_13;
lbl116:
                                // 2 sources

                                if (var2_3 > 0L) {
                                    if (v20 == null) break block43;
                                }
                                ** GOTO lbl133
                            
                                {
                                    if (v2 == 0) break block44;
                                }
                                var4_2.c = this.s.M.a(new Object[0]);
                            }
                            v2 = (int)var4_2.i;
                        }
                        
                        if (var2_3 < 0L) break block48;
                        v20 = var21_13;
lbl133:
                        // 2 sources

                        if (v20 == null) break block48;
                    
                        {
                            if (v2 != 0) break block49;
                        }
                        v28 = new Object[3];
                        v28[2] = var17_10;
                        v28[1] = var22_12.b;
                        v28[0] = var22_12.a;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)7907923245229599746L, (long)var2_3);
                        var4_2.g = true;
                    }
                    
                    if (var2_3 < 0L) break block50;
                    v29 = var4_2;
                    if (var21_13 == null) break block51;
                    v2 = v29.c;
                
                }
                
                if (v2 == 0) {
                    v31 = new Object[2];
                    v31[1] = var15_9;
                    v31[0] = this.s;
                    PacketComponent2.i(v31);
                }
            
                v29 = var4_2;
            }
            v29.d.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] var1_1) {
        block38: {
            block36: {
                block37: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (ClientHelper19)var1_1[1];
                    v0 = var2_2 = BlockComponent1.E ^ var2_2;
                    var5_4 = v0 ^ 69863226019916L;
                    var7_5 = v0 ^ 23515293181768L;
                    var9_6 = v0 ^ 31096077057813L;
                    var11_7 = ZkmStringPool.a("r", (long)3228403137815443371L, (long)var2_2);
                    
                    v1 = new Object[1];
                    v1[0] = var5_4;
                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)3307229502852833617L, (long)var2_2);
                    if (var11_7 == null) break block36;
                
                    {
                        if (v2 /* !! */  == false) break block37;
                        if (BlockComponent1.l.level.getBlockState(var4_3.a.a).isAir()) break block37;
                    }
                    v11 = new Object[2];
                    v11[1] = 1500.0;
                    v11[0] = var9_6;
                    if (var4_3.d.a(v11)) break block37;
                    v12 = new Object[2];
                    v12[1] = var7_5;
                    v12[0] = var4_3.a.a;
                    v2 /* !! */  = ZkmStringPool.a("r", (Object)v12, (long)3259677116702735048L, (long)var2_2);
                    v13 = var11_7;
                    if (var2_2 < 0L) ** GOTO lbl64
                    if (v13 != null) {
                        if (v2 /* !! */  != false) {
                            return false;
                        } else {
                            ** GOTO lbl59
                        }
                    }
                    break block36;
                }
                v2 /* !! */  = (CallSite)var4_3.c;
            }
            
            v13 = var11_7;
lbl64:
            // 2 sources

            if (v13 == null) return (boolean)v2 /* !! */ ;
        
            {
                if (v2 /* !! */  == -1) break block38;
                v18 = var4_3.c--;
                if (var11_7 == null) return (boolean)v18;
            }
            if (v18 <= 0) return (boolean)1;
            return false;
        }
        v2 /* !! */  = (CallSite)true;
        return (boolean)v2 /* !! */ ;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean g(Object[] objectArray) {
        DynamicAlwaysMode dynamicAlwaysMode;
        Enum enum_;
        block7: {
            long l;
            block8: {
                l = (Long)objectArray[0];
                l = E ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-7679797407631585779L, (long)l);
                
                enum_ = this.q.a();
                dynamicAlwaysMode = DynamicAlwaysMode.Always;
                if (callSite == null) break block7;
            
                if (enum_ != dynamicAlwaysMode) break block8;
                return true;
            }
            
            enum_ = this.q.a();
            dynamicAlwaysMode = DynamicAlwaysMode.Dynamic;
        
        }
        if (enum_ != dynamicAlwaysMode) return false;
        return this.w;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        Object object;
        block12: {
            int n;
            long l = (Long)objectArray[0];
            BlockPos blockPos = (BlockPos)objectArray[1];
            long l2 = (l = E ^ l) ^ 0x5350EF6D87DEL;
            CallSite callSite = ZkmStringPool.a("r", (long)3687252303251040333L, (long)l);
            
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = blockPos;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)3524796904111624116L, (long)l);
            if (callSite == null) return (boolean)object;
        
            {
                if (object == false) break block12;
                n = this.u++;
            }
            if (n < 2) {
                return true;
            }
            this.u = 0;
            this.s.U = null;
            this.s.V = false;
            return false;
        }
        object = false;
        return (boolean)object;
    }

    public void n(Object[] objectArray) {
        this.u = 0;
    }

    public void o(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        Direction direction = (Direction)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = E ^ l) ^ 0x24ED4A9F5105L;
        this.B = true;
        this.C = blockPos;
        this.D = direction;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.o>" + blockPos.toShortString();
        objectArray2[0] = l2;
        ZkmStringPool.a("r", (Object)objectArray2, (long)-4105933603752686992L, (long)l);
    }

    public void p(Object[] objectArray) {
        this.B = false;
        this.C = null;
        this.D = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void q(Object[] objectArray) {
        block39: {
            boolean bl;
            long l;
            long l2;
            block41: {
                long l3;
                block42: {
                    int n;
                    long l4;
                    long l5;
                    block43: {
                        int n2;
                        CallSite callSite;
                        long l6;
                        block40: {
                            long l7;
                            block38: {
                                l2 = (Long)objectArray[0];
                                long l8 = l2 = E ^ l2;
                                l5 = l8 ^ 0x4A53DEB9E835L;
                                l4 = l8 ^ 0x2A9D8F94899DL;
                                l7 = l8 ^ 0x387F9DD9FF5FL;
                                l = l8 ^ 0x5D6E9D624504L;
                                l3 = l8 ^ 0x10322E5D7102L;
                                l6 = l8 ^ 0x6B92B3CE2F5EL;
                                callSite = ZkmStringPool.a("r", (long)7748393697261301985L, (long)l2);
                                
                                bl = this.B;
                                if (callSite == null) break block38;
                            
                                {
                                    if (!bl) break block39;
                                }
                                bl = BlockComponent1.l.player.isUsingItem();
                            }
                            
                            if (callSite == null) break block40;
                        
                            {
                                if (bl) break block39;
                            }
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = "Post-eat remine firing at " + this.C.toShortString();
                            objectArray2[0] = l7;
                            ZkmStringPool.a("r", (Object)objectArray2, (long)7592743202432345130L, (long)l2);
                            bl = this.s.G.a();
                        }
                        
                        if (callSite == null) break block41;
                        if (!bl) break block42;
                    
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = l6;
                        objectArray3[1] = (SilentAltMode2)this.s.L.a();
                        objectArray3[0] = this.C;
                        n = ClientComponent123.a(objectArray3);
                        
                        n2 = n;
                    
                        {
                            if (n2 == -1) break block42;
                            if (n != BlockComponent1.l.player.getInventory().getSelectedSlot()) break block43;
                        }
                        if (n == ((ClientPlayerInteractionManagerAccessor)BlockComponent1.l.gameMode).getCarriedIndex()) break block42;
                    }
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l5;
                    Object[] objectArray5 = new Object[5];
                    objectArray5[4] = l4;
                    objectArray5[3] = n;
                    objectArray5[2] = (SilentAltMode2)this.s.L.a();
                    objectArray5[1] = (int)ZkmStringPool.a("\u00fd", (Object)this.s, (Object)objectArray4, (long)7526262251010301461L, (long)l2);
                    objectArray5[0] = this.s;
                    PacketComponent2.e(objectArray5);
                }
                
                Object[] objectArray6 = new Object[3];
                objectArray6[2] = l3;
                objectArray6[1] = this.D;
                objectArray6[0] = this.C;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)7689790444145797899L, (long)l2);
                bl = this.s.G.a();
            
            }
            
            if (bl) {
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = l;
                objectArray7[0] = this.s;
                PacketComponent2.i(objectArray7);
            }
        
            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7736890078564616155L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] var1_1) {
        block32: {
            block31: {
                block30: {
                    block29: {
                        block28: {
                            block27: {
                                var4_2 = (BlockPos)var1_1[0];
                                var2_3 = (Long)var1_1[1];
                                var2_3 = BlockComponent1.E ^ var2_3;
                                var6_4 = (StrictStrongMode)this.s.F.a();
                                var5_5 = ZkmStringPool.a("r", (long)2098637617531045497L, (long)var2_3);
                                
                                v0 = var6_4;
                                v1 = StrictStrongMode.Strict;
                                if (var5_5 == null) break block27;
                            
                                {
                                    if (v0 == v1) break block28;
                                }
                                v0 = var6_4;
                                v1 = StrictStrongMode.Bypass;
                            }
                            
                            if (v0 != v1) break block29;
                        
                            {
                                v7 = this.s.W;
                                if (var5_5 == null) break block30;
                                if (v7 >= 2) break block29;
                            }
                        }
                        v7 = true;
                        break block30;
                    }
                    v7 = false;
                }
                var7_6 = v7;
                
                v8 = var7_6;
                v9 = var5_5;
                if (var2_3 > 0L) {
                    if (v9 == null) break block31;
                }
                ** GOTO lbl59
            
                {
                    if (v8 == false) return false;
                }
                v8 = var4_2.equals((Object)this.s.U);
            }
            
            v9 = var5_5;
lbl59:
            // 2 sources

            if (var2_3 >= 0L) {
                if (v9 == null) break block32;
            }
            ** GOTO lbl73
        
            {
                if (v8 == false) return false;
            }
            v8 = this.s.V;
        }
        
        v9 = var5_5;
lbl73:
        // 2 sources

        if (v9 == null) return v8;
        if (v8 == false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Vec3 a(Object[] var1_1) {
        block34: {
            block33: {
                block32: {
                    block30: {
                        block31: {
                            var2_2 = (Long)var1_1[0];
                            var2_2 = BlockComponent1.E ^ var2_2;
                            var4_3 = ZkmStringPool.a("r", (long)5902458444069767823L, (long)var2_2);
                            
                            v0 = this;
                            if (var4_3 == null) break block30;
                        
                            {
                                if (v0.d.a() != DelayPostMode.Delay) break block31;
                                v5 = BlockComponent1.l.player.isUsingItem();
                                ** if (var2_2 <= 0L) goto lbl-1000
                            }
lbl-1000:
                            // 1 sources

                            {
                                if (v5) {
                                    return null;
                                } else {
                                    ** GOTO lbl26
                                }
                            }
lbl-1000:
                            // 1 sources

                            {
                                break block32;
                            }
                        }
                        v0 = this;
                    }
                    
                    v6 /* !! */  = v0.t;
                    if (var4_3 == null) break block33;
                    v5 = v6 /* !! */ .isEmpty();
                
                }
                
                if (v5 != false) return null;
                v6 /* !! */  = this.t.get(0);
            
            }
            var5_4 = (ClientHelper19)v6 /* !! */ ;
            
            v9 = this;
            if (var2_2 < 0L || var4_3 == null) break block34;
        
            {
                if (v9.g.a() == false) return null;
            }
            v9 = this;
        }
        
        if (v9.a.a() != NCPGrimMode4.NCP) return null;
    
        {
            v15 = var5_4;
            if (var4_3 == null) return v15.a.c;
            if (!(v15.b > 0.9f)) return null;
        }
        v15 = var5_4;
        return v15.a.c;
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

