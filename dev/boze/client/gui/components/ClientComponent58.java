/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.item.EndCrystalItem
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SilentAltMode2;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent40;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.gui.components.PlayerComponent1;
import dev.boze.client.gui.components.SlotComponent2;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.systems.modules.combat.PingBypass;
import dev.boze.client.systems.modules.misc.FastUse;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.DataRecord19;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent58
implements MinecraftAccessor,
ClientAccessor2 {
    private final ValueSetting4 a;
    public final ValueSetting9 b;
    public final ValueSetting9 c;
    public final ValueSetting9 d;
    public final ToggleOption e;
    private final OptionBase[] f;
    private final AutoCrystal g;
    private final LongState16 h;
    public boolean i;
    public Pair j;
    private static final long k = 58521051619845L;
    private static final Map o = new HashMap(13);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = k ^ l;
            
            if (!AutoCrystal.z) return;
        
            if (ClientComponent58.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/ov.a>" + ClientComponent58.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/ov.a>" + string);
    }

    public ClientComponent58(long l, AutoCrystal autoCrystal) {
        long l2 = l = k ^ l;
        long l3 = l2 ^ 0x3F5B8F3E187CL;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x1D91A636C437L;
        this.a = new ValueSetting4("Place", "Place settings\n");
        this.b = new ValueSetting9("Range", 4.5f, 1.0f, 6.0f, n, 0.1f, "Range for placing\n4.5 is vanilla\n5-6 may work on some servers\n", (short)n2, this.a, n3);
        this.c = new ValueSetting9("WallsRange", 3.0f, 0.0f, 6.0f, n, 0.1f, "Place range for placing through walls", (short)n2, this.a, n3);
        this.d = new ValueSetting9("Delay", 0.0f, 0.0f, 10.0f, n, 0.05f, "Place delay (in ticks)", (short)n2, this.a, n3);
        this.e = new ToggleOption("Await", true, l4, "Await\nImproves consistency, but reduces speed\n", (OptionBase)this.a);
        this.h = new LongState16();
        this.j = null;
        this.g = autoCrystal;
        AutoCrystal autoCrystal2 = autoCrystal;
        this.c.d(new Object[]{() -> {
            boolean bl;
            long l = k ^ 0x8124850021FL;
            
            bl = ZkmStringPool.a("\u00fd", (Object)autoCrystal.C, (Object)new Object[0], (long)7233660556903103682L, (long)l) == NCPGrimMode4.NCP;
        
            return bl;
        }});
        this.f = new OptionBase[]{this.a, this.b, this.c, this.d, this.e};
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        long l;
        long l2;
        CallSite callSite;
        long l3;
        long l4;
        long l5;
        block90: {
            block91: {
                long l6;
                block88: {
                    PlayerComponent1 playerComponent1;
                    CallSite callSite2;
                    Object object;
                    Object object2;
                    AutoMine autoMine;
                    long l7;
                    block87: {
                        block85: {
                            block86: {
                                boolean bl3;
                                long l8;
                                long l9;
                                block84: {
                                    int n;
                                    Object object3;
                                    long l10;
                                    block83: {
                                        block81: {
                                            long l11;
                                            block82: {
                                                l5 = (Long)objectArray[0];
                                                long l12 = l5 = k ^ l5;
                                                l11 = l12 ^ 0x3E31AFEAF9FFL;
                                                l6 = l12 ^ 0x3ADCF8278A7EL;
                                                l9 = l12 ^ 0xAE3FD60E61DL;
                                                l8 = l12 ^ 0x5DF1FC706D5BL;
                                                l4 = l12 ^ 0x712C71ED3AEAL;
                                                l7 = l12 ^ 0x2227D943011CL;
                                                l3 = l12 ^ 0x4B4703005E40L;
                                                l10 = l12 ^ 0x13D676F8636AL;
                                                CallSite callSite3 = ZkmStringPool.a("r", (long)-2252211643589286168L, (long)l5);
                                                ZkmStringPool.a("\u00fd", (Object)this.g.ah, (Object)new Object[0], (long)-2045774779914727550L, (long)l5);
                                                callSite = callSite3;
                                                
                                                object3 = this.g.O.a();
                                                if (callSite == false) break block81;
                                            
                                                {
                                                    if (!object3) break block82;
                                                    return false;
                                                }
                                            }
                                            Object[] objectArray2 = new Object[1];
                                            objectArray2[0] = l11;
                                            object3 = ZkmStringPool.a("r", (Object)objectArray2, (long)-2253177163110291823L, (long)l5);
                                        }
                                        
                                        if (callSite == false) break block83;
                                    
                                        {
                                            if (object3) break block84;
                                        }
                                        object3 = ClientComponent58.l.player.getInventory().getSelectedItem().getItem() instanceof EndCrystalItem;
                                    }
                                    
                                    if (object3) break block84;
                                
                                    {
                                        if (this.g.C.j.a() == SilentAltMode2.Off) return 0 != 0;
                                        Object[] objectArray3 = new Object[3];
                                        objectArray3[2] = (SilentAltMode2)this.g.C.j.a();
                                        objectArray3[1] = ClientComponent40.a;
                                        objectArray3[0] = l10;
                                        n = ClientComponent118.a(objectArray3);
                                        if (callSite == false) return n != 0;
                                    }
                                    if (n == -1) {
                                        return 0 != 0;
                                    }
                                }
                                autoMine = AutoMine.x;
                                
                                object2 = ZkmStringPool.a("\u00fd", (Object)autoMine, (Object)new Object[0], (long)-2303971942485931621L, (long)l5);
                                if (callSite == false) break block85;
                            
                                {
                                    if (object2 == false) break block86;
                                    bl3 = autoMine.B.b.a();
                                }
                                if (bl3) {
                                    Object[] objectArray4 = new Object[1];
                                    objectArray4[0] = l9;
                                    if (ZkmStringPool.a("\u00fd", (Object)autoMine.C, (Object)objectArray4, (long)-2108767945134009773L, (long)l5) != false) {
                                        Object[] objectArray5 = new Object[1];
                                        objectArray5[0] = l8;
                                        object = ZkmStringPool.a("\u00fd", (Object)autoMine.C, (Object)objectArray5, (long)-2030418164419795775L, (long)l5);
                                        if (object != null) {
                                            CallSite callSite4;
                                            Object[] objectArray6 = new Object[2];
                                            objectArray6[1] = l7;
                                            objectArray6[0] = object;
                                            callSite2 = ZkmStringPool.a("\u00fd", (Object)this.g.ac, (Object)objectArray6, (long)-2112543108456713974L, (long)l5);
                                            
                                            callSite4 = callSite2;
                                        
                                            {
                                                if (callSite4 == null) break block86;
                                            }
                                            
                                            if (callSite2.getFirst() != null) {
                                                this.g.ah.k = (DataRecord19)callSite2.getFirst();
                                                Object[] objectArray7 = new Object[2];
                                                objectArray7[1] = "Algorithm using AutoMine -> CrystalHandler -> PrePlace position";
                                                objectArray7[0] = l4;
                                                ZkmStringPool.a("r", (Object)objectArray7, (long)-2027295269511536990L, (long)l5);
                                                this.j = null;
                                                return true;
                                            }
                                        
                                        }
                                    }
                                }
                            }
                            object2 = ZkmStringPool.a("\u00fd", (Object)autoMine, (Object)new Object[0], (long)-2303971942485931621L, (long)l5);
                        }
                        
                        if (callSite == false) break block87;
                    
                        {
                            if (object2 == false) break block88;
                            object2 = autoMine.B.k.a();
                        }
                    }
                    
                    if (object2 == false) break block88;
                    playerComponent1 = autoMine.B;
                
                    if (playerComponent1.u != null && (object = ClientComponent58.l.level.getBlockState((BlockPos)ZkmStringPool.a("\u00fd", (Object)autoMine.B.u, (long)-2026133876230504537L, (long)l5))).getBlock() == Blocks.OBSIDIAN) {
                        Object object4;
                        block89: {
                            Object[] objectArray8 = new Object[2];
                            objectArray8[1] = l7;
                            objectArray8[0] = ZkmStringPool.a("\u00fd", (Object)autoMine.B.u, (long)-2026133876230504537L, (long)l5);
                            callSite2 = ZkmStringPool.a("\u00fd", (Object)this.g.ac, (Object)objectArray8, (long)-2112543108456713974L, (long)l5);
                            
                            object4 = callSite2;
                            if (callSite == false) break block89;
                        
                            {
                                if (object4 == null) break block88;
                            }
                            object4 = callSite2.getFirst();
                        }
                        
                        if (object4 != null) {
                            this.g.ah.k = (DataRecord19)callSite2.getFirst();
                            this.g.ah.m = true;
                            Object[] objectArray9 = new Object[2];
                            objectArray9[1] = "Algorithm using AutoMine -> CrystalBomber position";
                            objectArray9[0] = l4;
                            ZkmStringPool.a("r", (Object)objectArray9, (long)-2027295269511536990L, (long)l5);
                            this.j = null;
                            return true;
                        }
                    
                    }
                }
                l2 = System.nanoTime();
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = l6;
                this.j = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray10, (long)-2172038639636806348L, (long)l5);
                l = System.nanoTime();
                
                bl2 = AutoCrystal.A;
                if (callSite == false) break block90;
            
                {
                    if (!bl2) break block91;
                }
                System.out.println("[AutoCrystal.Time] (F.3A) " + (float)(l - l2) / 1000000.0f + " ms");
            }
            bl2 = ((HashMap)this.j.getFirst()).isEmpty();
        }
        
        if (callSite == false) return bl2;
        if (bl2) return false;
    
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = ((HashMap)this.j.getFirst()).size() + " place positions candidates found";
        objectArray11[0] = l4;
        ZkmStringPool.a("r", (Object)objectArray11, (long)-2027295269511536990L, (long)l5);
        l2 = System.nanoTime();
        Object[] objectArray12 = new Object[3];
        objectArray12[2] = l3;
        objectArray12[1] = (boolean)((Boolean)this.j.getSecond());
        objectArray12[0] = (HashMap)this.j.getFirst();
        CallSite callSite5 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray12, (long)-2038105459546410399L, (long)l5);
        l = System.nanoTime();
        
        bl = AutoCrystal.A;
    
        {
            if (!bl) return (boolean)callSite5;
        }
        System.out.println("[AutoCrystal.Time] (F.3B) " + (float)(l - l2) / 1000000.0f + " ms");
        return (boolean)callSite5;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public Vec3 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = k ^ l) ^ 0x56A16604E5D8L;
        
        if (this.g.ah.k == null) return null;
    
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)PingBypass.x, (Object)objectArray2, (long)8257791213986071697L, (long)l) == false) return ZkmStringPool.a("\u00fd", (Object)this.g.ah.k, (long)8242687426200345264L, (long)l).getLocation();
        return Vec3.atBottomCenterOf((Vec3i)ZkmStringPool.a("\u00fd", (Object)this.g.ah.k, (long)8242687426200345264L, (long)l).getBlockPos().above());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void b(Object[] objectArray) {
        block5: {
            ClientComponent58 clientComponent58;
            block6: {
                long l = (Long)objectArray[0];
                l = k ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)171306904852120630L, (long)l);
                
                clientComponent58 = this;
                if (callSite == false) break block5;
            
                if (clientComponent58.e.a().booleanValue()) break block6;
                return;
            }
            clientComponent58 = this;
        }
        clientComponent58.i = true;
    }

    public void c(Object[] objectArray) {
        this.i = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] var1_1) {
        block27: {
            block28: {
                block26: {
                    block25: {
                        block23: {
                            block24: {
                                var2_2 = (Long)var1_1[0];
                                v0 = var2_2 = ClientComponent58.k ^ var2_2;
                                var4_3 = v0 ^ 62372546704747L;
                                var6_4 = v0 ^ 111100551122115L;
                                var8_5 = v0 ^ 61444051519393L;
                                var10_6 = ZkmStringPool.a("r", (long)1726278943042075837L, (long)var2_2);
                                
                                v1 /* !! */  = this.i;
                                if (var10_6 != false) break block23;
                            
                                {
                                    if (!v1 /* !! */ ) break block24;
                                }
                                this.i = false;
                                return;
                            }
                            
                            v4 = new Object[1];
                            v4[0] = var4_3;
                            v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.g.C, (Object)v4, (long)1720274923868307958L, (long)var2_2);
                        
                        }
                        if (v1 /* !! */ ) {
                            return;
                        }
                        var11_7 = this.d.a(new Object[0]).floatValue() * 50.0f;
                        
                        v6 = this;
                        v7 = var10_6;
                        if (var2_2 >= 0L) {
                            if (v7 != false) break block25;
                        }
                        ** GOTO lbl52
                    
                        {
                            if (v6.g.ah.k == null) return;
                        }
                        v6 = this;
                    }
                    
                    if (var2_2 < 0L) break block26;
                    v7 = var10_6;
lbl52:
                    // 2 sources

                    if (v7 != false) break block26;
                
                    {
                        v12 = new Object[2];
                        v12[1] = (double)var11_7;
                        v12[0] = var8_5;
                        if (v6.h.a(v12) == false) return;
                    }
                    v6 = this;
                }
                
                v13 = ZkmStringPool.a("\u00fd", (Object)this.g.ah.k, (long)1526055549226745342L, (long)var2_2);
                v14 = this.g.ah.m;
                if (var10_6 != false) break block27;
                if (v14) break block28;
            
                v14 = true;
                break block27;
            }
            v14 = false;
        }
        
        v16 = new Object[3];
        v16[2] = v14;
        v16[1] = var6_4;
        v16[0] = v13;
        if (ZkmStringPool.a("\u00fd", (Object)v6, (Object)v16, (long)1463192844566834718L, (long)var2_2) == false) return;
        this.h.a(new Object[0]);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block125: {
            block124: {
                block123: {
                    block122: {
                        block119: {
                            block121: {
                                block120: {
                                    block118: {
                                        var2_2 = (BlockHitResult)var1_1[0];
                                        var3_3 = (Long)var1_1[1];
                                        var5_4 = (Boolean)var1_1[2];
                                        v0 = var3_3 = ClientComponent58.k ^ var3_3;
                                        var6_5 = v0 ^ 7341004038244L;
                                        var8_6 = v0 ^ 81051773586022L;
                                        var10_7 = v0 ^ 50665074556222L;
                                        var12_8 = v0 ^ 54859868016879L;
                                        var14_9 = v0 ^ 23683010255013L;
                                        var16_10 = v0 ^ 44183732920020L;
                                        var18_11 = v0 ^ 102680656644996L;
                                        var20_12 = v0 ^ 47600801856241L;
                                        var22_13 = v0 ^ 28614781695443L;
                                        var24_14 = v0 ^ 104611054194528L;
                                        var26_15 = v0 ^ 31714919364201L;
                                        var28_16 = v0 ^ 89919426546747L;
                                        var30_17 = v0 ^ 124813755257230L;
                                        var32_18 = v0 ^ 108272696628284L;
                                        var34_19 = v0 ^ 25979401535263L;
                                        var36_20 = ZkmStringPool.a("r", (long)4117893069972864883L, (long)var3_3);
                                        if (var2_2 == null) return false;
                                        var37_21 = false;
                                        
                                        v1 = new Object[1];
                                        v1[0] = var6_5;
                                        v2 = ZkmStringPool.a("r", (Object)v1, (long)4116329445387878154L, (long)var3_3);
                                    
                                        {
                                            if (v2 != false) ** GOTO lbl97
                                            v8 = new Object[1];
                                            v8[0] = var24_14;
                                        }
                                        if (PacketComponent2.a(v8) != this.g || this.g.C.j.a() != SilentAltMode2.Alt) ** GOTO lbl97
                                        v9 = new Object[1];
                                        v9[0] = var22_13;
                                        if (PacketComponent2.c(v9).getItem() != Items.END_CRYSTAL) {
                                            v10 = new Object[2];
                                            v10[1] = var32_18;
                                            v10[0] = this.g;
                                            PacketComponent2.i(v10);
                                            return false;
                                        }
                                        
                                        v11 = PacketComponent2.b;
                                    
                                        {
                                            if (!v11 || ClientComponent58.l.player == null) break block118;
                                        }
                                        v15 = new Object[1];
                                        v15[0] = var28_16;
                                        v16 = new Object[2];
                                        v16[1] = "AC.placeCrystal RE-REQUEST (CONTINUING): slot=" + PacketComponent2.b(v15) + " mainHand=" + (String)ZkmStringPool.a("\u00fd", (Object)ClientComponent58.l.player.getMainHandItem().getHoverName(), (long)4296615982764670615L, (long)var3_3);
                                        v16[0] = var26_15;
                                        PacketComponent2.b(v16);
                                    }
                                    v17 = new Object[1];
                                    v17[0] = var28_16;
                                    v18 = new Object[5];
                                    v18[4] = var14_9;
                                    v18[3] = PacketComponent2.b(v17);
                                    v18[2] = (SilentAltMode2)this.g.C.j.a();
                                    v18[1] = 25;
                                    v18[0] = this.g;
                                    PacketComponent2.e(v18);
                                    
                                    break block119;
lbl97:
                                    // 2 sources

                                    v19 = new Object[1];
                                    v19[0] = var6_5;
                                    v20 = ZkmStringPool.a("r", (Object)v19, (long)4116329445387878154L, (long)var3_3);
                                
                                    
                                    
                                    if (v20 != false) break block119;
                                
                                    v23 = new Object[1];
                                    v23[0] = var22_13;
                                    if (PacketComponent2.c(v23).getItem() == Items.END_CRYSTAL) break block119;
                                
                                    v25 = new Object[3];
                                    v25[2] = (SilentAltMode2)this.g.C.j.a();
                                    v25[1] = ClientComponent40.a;
                                    v25[0] = var20_12;
                                    var38_22 = ClientComponent118.a(v25);
                                    
                                    v26 = PacketComponent2.b;
                                
                                    {
                                        if (!v26 || ClientComponent58.l.player == null) break block120;
                                    }
                                    v30 = new Object[2];
                                    v30[1] = "AC.placeCrystal NEW SWAP: crystalSlot=" + var38_22 + " mainHand=" + (String)ZkmStringPool.a("\u00fd", (Object)ClientComponent58.l.player.getMainHandItem().getHoverName(), (long)4296615982764670615L, (long)var3_3);
                                    v30[0] = var26_15;
                                    PacketComponent2.b(v30);
                                }
                                v31 = new Object[5];
                                v31[4] = var14_9;
                                v31[3] = var38_22;
                                v31[2] = (SilentAltMode2)this.g.C.j.a();
                                v31[1] = 25;
                                v31[0] = this.g;
                                
                                if (PacketComponent2.e(v31) == false) return false;
                            
                                var37_21 = true;
                                
                                v33 = this.g.C;
                            
                                {
                                    if (v33.j.a() != SilentAltMode2.Alt) break block121;
                                }
                                ZkmStringPool.a("\u00fd", (Object)this.g.C, (Object)new Object[0], (long)4270769036265854934L, (long)var3_3);
                            }
                            
                            v36 = this.g.C.n.a();
                        
                            {
                                if (!v36) break block119;
                                if (this.g.C.j.a() != SilentAltMode2.Normal && this.g.C.j.a() != SilentAltMode2.Silent) break block119;
                            }
                            
                            if (ZkmStringPool.a("\u00fd", (Object)this.g.C, (Object)new Object[0], (long)4286119354770580442L, (long)var3_3) == NCPGrimMode4.Grim) {
                                v43 = new Object[2];
                                v43[1] = var10_7;
                                v43[0] = InteractionHand.MAIN_HAND;
                                ClientComponent140.a(v43);
                            }
                        
                        }
                        v46 = new Object[1];
                        v46[0] = var6_5;
                        
                        
                        if (ZkmStringPool.a("r", (Object)v46, (long)4116329445387878154L, (long)var3_3) != false) break block122;
                    
                    
                        {
                            v52 = new Object[1];
                            v52[0] = var22_13;
                            if (PacketComponent2.c(v52).getItem() == Items.END_CRYSTAL) break block122;
                            v53 = SlotComponent2.a;
                        }
                        if (v53) {
                            v54 = new Object[2];
                            v54[1] = "AC GUARD_BAIL";
                            v54[0] = var18_11;
                            SlotComponent2.c(v54);
                        }
                        
                        
                        if (var37_21 == false) return false;
                    
                        v56 = new Object[2];
                        v56[1] = var32_18;
                        v56[0] = this.g;
                        PacketComponent2.i(v56);
                        return false;
                    
                    }
                    
                    
                    if (!SlotComponent2.a) break block123;
                
                
                    {
                        v61 = "AC.placeCrystal";
                        v62 = new Object[1];
                        v62[0] = var6_5;
                        v63 = ZkmStringPool.a("r", (Object)v62, (long)4116329445387878154L, (long)var3_3) != false ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                    }
                    v64 = new Object[5];
                    v64[4] = Items.END_CRYSTAL;
                    v64[3] = var8_6;
                    v64[2] = var2_2.getBlockPos();
                    v64[1] = v63;
                    v64[0] = v61;
                    SlotComponent2.e(v64);
                }
                FastUse.Y = true;
                v65 = new Object[1];
                v65[0] = var6_5;
                
                v66 = ZkmStringPool.a("r", (Object)v65, (long)4116329445387878154L, (long)var3_3) != false ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
            
                
                v68 = new Object[3];
                v68[2] = var2_2;
                v68[1] = v66;
                v68[0] = var16_10;
                ClientComponent140.a(v68);
                v69 = ClientComponent58.l.player.connection;
                v70 = v71;
                v72 = v71;
                v73 = new Object[1];
                v73[0] = var6_5;
                v74 = ZkmStringPool.a("r", (Object)v73, (long)4116329445387878154L, (long)var3_3) != false ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
            
                v70(v74);
                v69.send((Packet)v72);
                
                if (!var37_21) break block124;
            
                {
                    v81 = new Object[1];
                    v81[0] = var34_19;
                    if (ZkmStringPool.a("\u00fd", (Object)this.g.F, (Object)v81, (long)4273511763326483957L, (long)var3_3) != false) break block124;
                }
                v82 = new Object[1];
                v82[0] = var12_8;
                if (ZkmStringPool.a("\u00fd", (Object)this.g.C, (Object)v82, (long)4315917302380332387L, (long)var3_3) == false) {
                    v83 = new Object[2];
                    v83[1] = var32_18;
                    v83[0] = this.g;
                    PacketComponent2.i(v83);
                }
            }
            this.g.ah.x = var2_2.getBlockPos();
            
            
            if (!var5_4) break block125;
        
            v85 = new Object[2];
            v85[1] = var2_2.getBlockPos();
            v85[0] = var30_17;
            ZkmStringPool.a("\u00fd", (Object)this.g.ah, (Object)v85, (long)4250498815908187141L, (long)var3_3);
        
        }
        
        
        if (this.g.B.b.a() == false) return true;
    
        this.g.B.t.a(new Object[0]);
        this.g.B.p = new AABB(var2_2.getBlockPos());
        this.g.B.q = this.g.ah.n;
        return true;
    
    }

    /*
     * Exception decompiling
     */
    private boolean c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [75[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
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
     * Exception decompiling
     */
    private Pair a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

