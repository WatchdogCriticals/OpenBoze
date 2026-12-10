/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.common.ClientboundPingPacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket$Action
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CreativeControlMode;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.components.ClientComponent120;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent66;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.EntityAccessor;
import dev.boze.client.systems.modules.combat.AutoMend;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class NoFloorHelper
extends ClientComponent66 {
    private double c;
    private boolean d;
    private boolean e;
    private int f;
    private boolean g;
    private boolean h;
    private final LinkedList i;
    private final LinkedList j;
    private final LongState16 k;
    private long m;
    private boolean n;
    private long o;
    private long p;
    private long q;
    private long r;
    private double s;
    private double t;
    private boolean u;
    private String v;
    private boolean w;
    private boolean x;
    private long y;
    private long z;
    private long A;
    private int B;
    private boolean C;
    private boolean D;
    private boolean E;
    private long F;
    private long G;
    private long H;
    private boolean I;
    private boolean J;
    private Vec3 K;
    private float L;
    private Vec3 M;
    private float N;
    private float O;
    private static final long P = 61838933142636L;
    private static final Map S = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public NoFloorHelper(short s, int n, char c, ElytraFly elytraFly) {
        block5: {
            long l = ((long)s << 48 | (long)n << 32 >>> 16 | (long)c << 48 >>> 48) ^ P;
            super(elytraFly);
            this.c = 0.0;
            this.d = false;
            this.e = false;
            this.f = 0;
            this.g = false;
            this.h = false;
            CallSite callSite = ZkmStringPool.a("r", (long)1174008583862992372L, (long)l);
            
            this.i = new LinkedList();
            this.j = new LinkedList();
            this.k = new LongState16();
            this.m = 0L;
            this.n = false;
            this.o = 0L;
            this.p = 0L;
            this.q = 0L;
            this.r = 0L;
            this.s = 0.0;
            this.t = 0.0;
            this.u = false;
            this.v = "-";
            this.w = false;
            this.x = false;
            this.y = 0L;
            this.z = 0L;
            this.A = 0L;
            this.B = 0;
            this.C = false;
            this.D = false;
            this.E = false;
            this.F = 0L;
            this.G = 0L;
            this.H = 0L;
            this.I = false;
            this.J = false;
            this.K = null;
            this.L = 0.0f;
            this.M = null;
            ElytraFly elytraFly2 = elytraFly;
            NoFloorHelper noFloorHelper = this;
            elytraFly.ao.f(new Object[]{bl -> {
                Object object;
                long l;
                block13: {
                    CallSite callSite;
                    long l2;
                    block12: {
                        l = P ^ 0x4187AD91920L;
                        l2 = l ^ 0x606885F37954L;
                        callSite = ZkmStringPool.a("r", (long)-5638337259539555162L, (long)l);
                        
                        object = bl;
                        if (callSite == false) break block12;
                    
                        {
                            if (object) return;
                        }
                        object = ZkmStringPool.a("\u00fd", (Object)elytraFly2, (Object)new Object[0], (long)-5488804923404346802L, (long)l);
                    }
                    
                    if (callSite == false) break block13;
                
                    {
                        if (!object) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ClientComponent80.a(objectArray);
                }
                
                if (!object) return;
                this.O = this.N = NoFloorHelper.l.player.getYRot();
                return;
            
            }});
            if (callSite == false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)1357859392261769552L, (long)l) == false ? 1 : 0) != 0, (long)1299192102586486918L, (long)l);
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
    private boolean f(Object[] var1_1) {
        block30: {
            block31: {
                block32: {
                    block29: {
                        var2_2 = (Long)var1_1[0];
                        v0 = var2_2 = NoFloorHelper.P ^ var2_2;
                        var4_3 = v0 ^ 71935469539156L;
                        var6_4 = v0 ^ 33404212890539L;
                        var8_5 = v0 ^ 110733167395551L;
                        var10_6 = v0 ^ 70590269745012L;
                        var12_7 = v0 ^ 115767046312164L;
                        var14_8 = ZkmStringPool.a("r", (long)-8989215454744105383L, (long)var2_2);
                        
                        v1 = new Object[1];
                        v1[0] = var4_3;
                        v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-9119140918033173911L, (long)var2_2);
                        if (var14_8 == false) return (boolean)v2 /* !! */ ;
                    
                        {
                            if (v2 /* !! */  == false) break block29;
                            v8 = new Object[1];
                            v8[0] = var6_4;
                            v9 = ClientComponent80.a(v8);
                        }
                        if (!v9) break block29;
                        v10 = new Object[1];
                        v10[0] = var10_6;
                        v11 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-9186153306588349938L, (long)var2_2);
                        v12 = var14_8;
                        if (var2_2 < 0L) ** GOTO lbl54
                        if (v12 == false) break block31;
                        if (v11 /* !! */  != false) break block32;
                    }
                    v2 /* !! */  = (CallSite)false;
                    return (boolean)v2 /* !! */ ;
                }
                v11 /* !! */  = (CallSite)this.e;
            }
            
            v12 = var14_8;
lbl54:
            // 2 sources

            if (v12 == false) return (boolean)v11 /* !! */ ;
        
            {
                if (v11 /* !! */  == false) break block30;
                v17 = new Object[1];
                v17[0] = var12_7;
                ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-9097574200972648475L, (long)var2_2) != false) goto lbl73
            }
lbl72:
            // 1 sources

            return true;
        }
        v18 = new Object[1];
        v18[0] = var8_5;
        v11 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)-8976631096226548992L, (long)var2_2);
        return (boolean)v11 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l2 = (l = P ^ l) ^ 0x7616672F6E47L;
        CallSite callSite = ZkmStringPool.a("r", (long)4518196428397974285L, (long)l);
        
        bl = this.I;
        if (callSite != false) return bl;
    
        {
            if (bl) return true;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = 1500.0;
            objectArray2[0] = l2;
            if (this.k.a(objectArray2)) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        ElytraFly elytraFly;
        long l;
        long l2;
        block7: {
            l2 = (Long)objectArray[0];
            l = (l2 = P ^ l2) ^ 0x163DEB0CC916L;
            CallSite callSite = ZkmStringPool.a("r", (long)-2154258779298443356L, (long)l2);
            
            elytraFly = this.a;
            if (callSite != false) break block7;
        
            {
                if (ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)new Object[0], (long)-2155853847780406391L, (long)l2) == false) return false;
            }
            elytraFly = this.a;
        }
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        if (ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray2, (long)-2278273744327887318L, (long)l2) != CreativeControlMode.Recast) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        CallSite callSite;
        block16: {
            block15: {
                boolean bl;
                long l;
                block14: {
                    CallSite callSite2;
                    block12: {
                        block13: {
                            l = (Long)objectArray[0];
                            long l2 = l ^ 0x447897AEA45BL;
                            callSite2 = ZkmStringPool.a("r", (long)7985632306763776876L, (long)l);
                            
                            if (callSite2 != false) break block12;
                        
                            {
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l2;
                                if (ClientComponent80.a(objectArray2)) break block13;
                                return;
                            }
                        }
                        this.c = NoFloorHelper.l.player.getY();
                        this.d = NoFloorHelper.l.player.onGround();
                        this.e = false;
                        this.f = 0;
                        this.g = false;
                        this.h = false;
                        this.i.clear();
                        this.j.clear();
                        this.O = this.N = NoFloorHelper.l.player.getYRot();
                        this.I = false;
                        this.J = false;
                        this.K = NoFloorHelper.l.player.position();
                        this.L = NoFloorHelper.l.player.getYRot();
                    }
                    
                    NoFloorHelper noFloorHelper = this;
                    bl = this.a.au.a();
                    if (l < 0L || callSite2 != false) break block14;
                
                    {
                        if (!bl) break block15;
                    }
                    bl = this.a.at.a();
                }
                
                if (!bl) break block15;
                callSite = ZkmStringPool.a("r", (Object)new Object[]{Float.valueOf(NoFloorHelper.l.player.getYRot())}, (long)8023038985162769239L, (long)l);
                break block16;
            
            }
            callSite = null;
        }
        noFloorHelper.M = callSite;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] var1_1) {
        block29: {
            block27: {
                block28: {
                    block25: {
                        block26: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2;
                            var4_3 = v0 ^ 16221916219083L;
                            var6_4 = v0 ^ 6843883444727L;
                            var8_5 = v0 ^ 54789384687083L;
                            var10_6 = v0 ^ 75125898372527L;
                            var12_7 = v0 ^ 44300609094233L;
                            var14_8 = v0 ^ 46418762095040L;
                            var16_9 = v0 ^ 128999471916055L;
                            var18_10 = ZkmStringPool.a("r", (long)532233901123873500L, (long)var2_2);
                            
                            v1 = new Object[1];
                            v1[0] = var8_5;
                            v2 = ClientComponent80.a(v1);
                            if (var18_10 != false) break block25;
                        
                            {
                                if (!v2) break block26;
                                v7 = new Object[1];
                                v7[0] = var14_8;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)394466137763254935L, (long)var2_2);
                                v8 = new Object[2];
                                v8[1] = false;
                                v8[0] = var12_7;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)467259741399471875L, (long)var2_2);
                                v2 = this.a.ao.a();
                                v9 = var18_10;
                                if (var2_2 < 0L) ** GOTO lbl61
                                if (v9 != false) break block25;
                            }
                            if (!v2) {
                                v10 = new Object[2];
                                v10[1] = Float.valueOf(1.0f);
                                v10[0] = var4_3;
                                NoFloorHelper.l.player.setYRot((float)ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)352711726459198674L, (long)var2_2));
                            }
                        }
                        this.e = false;
                        this.f = 0;
                        this.g = false;
                        this.I = false;
                        this.J = false;
                        v2 = this.a.z.a();
                    }
                    
                    v9 = var18_10;
lbl61:
                    // 2 sources

                    if (var2_2 > 0L) {
                        if (v9 != false) break block27;
                    }
                    ** GOTO lbl83
                
                    {
                        if (!v2) break block28;
                    }
                    v13 = new Object[2];
                    v13[1] = this.a;
                    v13[0] = var6_4;
                    ModuleHelper5.b(v13);
                }
                v2 = BaritoneBlockHelper.a();
            }
            
            if (var2_2 < 0L) break block29;
            v9 = var18_10;
lbl83:
            // 2 sources

            if (v9 != false) break block29;
        
            {
                if (v2 == false) return;
            }
            v16 = new Object[1];
            v16[0] = var16_9;
            v2 = BaritoneBlockHelper.c(v16);
        }
        
        if (v2 == false) return;
        v17 = new Object[1];
        v17[0] = var10_6;
        BaritoneBlockHelper.c(v17);
        return;
    
    }

    private boolean i(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return ((EntityAccessor)NoFloorHelper.l.player).callGetSharedFlag(0);
    }

    private boolean j(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = P ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4443541188478341140L, (long)l);
                
                bl = this.f;
                if (callSite != false) break block2;
                if (bl <= false) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean k(Object[] var1_1) {
        block30: {
            block31: {
                block29: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2 = NoFloorHelper.P ^ var2_2;
                    var4_3 = v0 ^ 30838366721437L;
                    var6_4 = v0 ^ 73672979206498L;
                    var8_5 = v0 ^ 63594622654486L;
                    var10_6 = v0 ^ 32243494747581L;
                    var12_7 = v0 ^ 57358354156077L;
                    var14_8 = ZkmStringPool.a("r", (long)-7211479904223349163L, (long)var2_2);
                    
                    v1 = new Object[1];
                    v1[0] = var4_3;
                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-7225162731675440992L, (long)var2_2);
                    if (var14_8 != false) return (boolean)v2 /* !! */ ;
                
                    {
                        if (v2 /* !! */  == false) break block29;
                        v8 = new Object[1];
                        v8[0] = var6_4;
                        v9 = ClientComponent80.a(v8);
                    }
                    if (!v9) break block29;
                    v10 = new Object[1];
                    v10[0] = var10_6;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-7328087372862955321L, (long)var2_2) != false) break block31;
                }
                v2 /* !! */  = (CallSite)false;
                return (boolean)v2 /* !! */ ;
            }
            v11 = new Object[1];
            v11[0] = var8_5;
            var15_9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-7375272259003356727L, (long)var2_2);
            
            v12 = this.e;
        
            {
                if (!v12) break block30;
                v17 = new Object[1];
                v17[0] = var12_7;
                ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-7244126759824964308L, (long)var2_2) != false) goto lbl70
            }
lbl69:
            // 1 sources

            return true;
        }
        this.e = var15_9;
        return (boolean)var15_9;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean l(Object[] var1_1) {
        block14: {
            block15: {
                block13: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2 = NoFloorHelper.P ^ var2_2;
                    var4_3 = v0 ^ 90963184265659L;
                    var6_4 = v0 ^ 15076583845188L;
                    var8_5 = v0 ^ 130338936934474L;
                    var10_6 = ZkmStringPool.a("r", (long)7479884742981831283L, (long)var2_2);
                    
                    v1 = new Object[1];
                    v1[0] = var4_3;
                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)7466227599756612742L, (long)var2_2);
                    if (var10_6 != false) break block13;
                
                    {
                        if (v2 /* !! */  == false) break block14;
                    }
                    v5 = new Object[1];
                    v5[0] = var6_4;
                    v2 /* !! */  = (CallSite)ClientComponent80.a(v5);
                }
                
                v6 = var10_6;
                if (var2_2 > 0L) {
                    if (v6 != false) break block15;
                }
                ** GOTO lbl46
            
                {
                    if (v2 /* !! */  == false) break block14;
                }
                v9 = new Object[1];
                v9[0] = var8_5;
                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)7459961680424685583L, (long)var2_2);
            }
            
            v6 = var10_6;
lbl46:
            // 2 sources

            if (v6 != false) return (boolean)v2 /* !! */ ;
            if (v2 /* !! */  == false) break block14;
        
            v2 /* !! */  = (CallSite)true;
            return (boolean)v2 /* !! */ ;
        }
        v2 /* !! */  = (CallSite)false;
        return (boolean)v2 /* !! */ ;
    }

    public boolean m(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = P ^ l) ^ 0x38A707020201L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3750462486352690042L, (long)l);
    }

    public boolean n(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = P ^ l) ^ 0x6489113FCB2CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)206868797862759851L, (long)l);
    }

    private boolean o(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = P ^ l;
        
        bl = NoFloorHelper.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA;
    
        return bl;
    }

    private boolean p(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = P ^ l) ^ 0x3EB0039BF83BL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2662870975872890748L, (long)l);
        return (boolean)callSite;
    }

    private boolean q(Object[] objectArray) {
        String string = (String)objectArray[0];
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean r(Object[] objectArray) {
        Object object;
        block37: {
            CallSite callSite;
            long l;
            block35: {
                block36: {
                    block33: {
                        block34: {
                            block31: {
                                long l2;
                                block32: {
                                    block29: {
                                        long l3;
                                        block30: {
                                            block27: {
                                                block28: {
                                                    l = (Long)objectArray[0];
                                                    long l4 = l = P ^ l;
                                                    long l5 = l4 ^ 0x6E6511AAC312L;
                                                    l3 = l4 ^ 0x31685F8F47EDL;
                                                    l2 = l4 ^ 0x4A54F3EABAE3L;
                                                    callSite = ZkmStringPool.a("r", (long)-8258230259457449766L, (long)l);
                                                    
                                                    Object[] objectArray2 = new Object[1];
                                                    objectArray2[0] = l5;
                                                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8271878109090398673L, (long)l);
                                                    if (callSite != false) break block27;
                                                
                                                    if (object != false) break block28;
                                                    return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{"inactive"}, (long)-8143663217051552765L, (long)l);
                                                }
                                                object = this.a.aq.a();
                                            }
                                            
                                            if (callSite != false) break block29;
                                        
                                            if (object != false) break block30;
                                            return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{"bypassOff"}, (long)-8143663217051552765L, (long)l);
                                        }
                                        Object[] objectArray3 = new Object[1];
                                        objectArray3[0] = l3;
                                        object = ClientComponent80.a(objectArray3);
                                    }
                                    
                                    if (callSite != false) break block31;
                                
                                    if (object != false) break block32;
                                    return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{"nullCheck"}, (long)-8143663217051552765L, (long)l);
                                }
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l2;
                                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-8273632302179894618L, (long)l);
                            }
                            
                            if (callSite != false) break block33;
                        
                            if (object != false) break block34;
                            return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{"notGliding"}, (long)-8143663217051552765L, (long)l);
                        }
                        object = this.d;
                    }
                    
                    if (callSite != false) break block35;
                
                    if (object != false) break block36;
                    return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{"noFloor"}, (long)-8143663217051552765L, (long)l);
                }
                double d = Math.abs(NoFloorHelper.l.player.getY() - this.c) - 0.163;
                object = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
            }
            
            if (callSite != false) return (boolean)object;
            if (object >= 0) break block37;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] var1_1) {
        block69: {
            block67: {
                block68: {
                    block65: {
                        block66: {
                            block63: {
                                block64: {
                                    block62: {
                                        block60: {
                                            block61: {
                                                block58: {
                                                    block59: {
                                                        block56: {
                                                            block57: {
                                                                block55: {
                                                                    var2_2 = (Long)var1_1[0];
                                                                    var4_3 = (SingletonHolder5)var1_1[1];
                                                                    v0 = var2_2;
                                                                    var5_4 = v0 ^ 137796020626042L;
                                                                    var7_5 = v0 ^ 7076205666164L;
                                                                    var9_6 = v0 ^ 110831849319880L;
                                                                    var11_7 = v0 ^ 8266603670286L;
                                                                    var13_8 = v0 ^ 69057467250695L;
                                                                    var15_9 = v0 ^ 38488125853349L;
                                                                    var17_10 = v0 ^ 23995132288544L;
                                                                    var19_11 = ZkmStringPool.a("r", (long)-6272507754217536179L, (long)var2_2);
                                                                    
                                                                    v1 = new Object[1];
                                                                    v1[0] = var5_4;
                                                                    v2 /* !! */  = ClientComponent80.a(v1);
                                                                    if (var19_11 != false) break block55;
                                                                    if (v2 /* !! */  == 0) {
                                                                        return;
                                                                    }
                                                                
                                                                    v4 = new Object[1];
                                                                    v4[0] = var15_9;
                                                                    v2 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-6244987390400179233L, (long)var2_2);
                                                                }
                                                                
                                                                v5 = var19_11;
                                                                if (var2_2 > 0L) {
                                                                    if (v5 != false) break block56;
                                                                }
                                                                ** GOTO lbl52
                                                            
                                                                {
                                                                    if (v2 /* !! */  != 0) break block57;
                                                                }
                                                                v8 = new Object[1];
                                                                v8[0] = var17_10;
                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-6149721739499552275L, (long)var2_2);
                                                                return;
                                                            }
                                                            v2 /* !! */  = this.f;
                                                        }
                                                        
                                                        v5 = var19_11;
lbl52:
                                                        // 2 sources

                                                        if (var2_2 > 0L) {
                                                            if (v5 != false) break block58;
                                                        }
                                                        ** GOTO lbl69
                                                    
                                                        {
                                                            if (v2 /* !! */  <= 0) break block59;
                                                        }
                                                        --this.f;
                                                        return;
                                                    }
                                                    v2 /* !! */  = (int)this.I;
                                                }
                                                
                                                v5 = var19_11;
lbl69:
                                                // 2 sources

                                                if (var2_2 >= 0L) {
                                                    if (v5 != false) break block60;
                                                }
                                                ** GOTO lbl95
                                            
                                                {
                                                    if (v2 /* !! */  == 0) break block61;
                                                }
                                                v13 = new Object[2];
                                                v13[1] = false;
                                                v13[0] = var9_6;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-6202223296391972718L, (long)var2_2);
                                                return;
                                            }
                                            v14 = new Object[2];
                                            v14[1] = 1500.0;
                                            v14[0] = var13_8;
                                            v2 /* !! */  = (int)this.k.a(v14);
                                        }
                                        
                                        v5 = var19_11;
lbl95:
                                        // 2 sources

                                        if (var2_2 > 0L) {
                                            if (v5 != false) break block62;
                                            if (v2 /* !! */  == 0) {
                                                return;
                                            }
                                        }
                                        ** GOTO lbl110
                                    
                                        v16 = new Object[1];
                                        v16[0] = var7_5;
                                        v2 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-6288877229576446159L, (long)var2_2);
                                    }
                                    
                                    v5 = var19_11;
lbl110:
                                    // 2 sources

                                    if (v5 != false) break block63;
                                
                                    {
                                        if (v2 /* !! */  == 0) break block64;
                                        v2 /* !! */  = (int)NoFloorHelper.l.player.onGround();
                                        v21 = var19_11;
                                        if (var2_2 <= 0L) ** GOTO lbl140
                                        if (v21 != false) break block63;
                                    }
                                    if (v2 /* !! */  != 0) {
                                        this.K = NoFloorHelper.l.player.position();
                                        this.L = NoFloorHelper.l.player.getYRot();
                                    }
                                }
                                v22 = new Object[1];
                                v22[0] = var7_5;
                                v2 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v22, (long)-6288877229576446159L, (long)var2_2);
                            }
                            
                            if (var2_2 <= 0L) break block65;
                            v21 = var19_11;
lbl140:
                            // 2 sources

                            if (v21 != false) break block65;
                        
                            {
                                if (v2 /* !! */  != 0) break block66;
                                if (NoFloorHelper.l.player.onGround() == false) return;
                            }
                            this.c = NoFloorHelper.l.player.getY();
                            this.d = true;
                            return;
                        }
                        
                        v26 = new Object[2];
                        v26[1] = true;
                        v26[0] = var9_6;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v26, (long)-6202223296391972718L, (long)var2_2);
                        v27 = this;
                        if (var19_11 != false) break block67;
                        v2 /* !! */  = (int)v27.a.ap.a().booleanValue();
                    
                    }
                    
                    if (v2 /* !! */  != 0) break block68;
                
                    {
                        v27 = this;
                        v32 = var19_11;
                        if (var2_2 <= 0L) break block69;
                        if (v32 != 0) break block67;
                        v33 = new Object[1];
                        v33[0] = var11_7;
                        if (ZkmStringPool.a("\u00fd", (Object)v27, (Object)v33, (long)-6143478723085411631L, (long)var2_2) == false) break block68;
                        return;
                    }
                }
                v27 = this;
            }
            v32 = false;
        }
        ZkmStringPool.a("\u00fd", (Object)v27, (Object)new Object[v32], (long)-6241739404536566890L, (long)var2_2);
    }

    private void q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        long l2 = (l = P ^ l) ^ 0x108F3ABEBB92L;
        this.h = bl;
        NoFloorHelper.l.options.keyJump.setDown(bl);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = bl;
        objectArray2[1] = NoFloorHelper.l.options.keyJump;
        objectArray2[0] = l2;
        ClientComponent112.c(objectArray2);
    }

    private void r(Object[] objectArray) {
        NoFloorHelper.l.player.startFallFlying();
        this.e = true;
        NoFloorHelper.l.player.connection.send((Packet)new ServerboundPlayerCommandPacket((Entity)NoFloorHelper.l.player, ServerboundPlayerCommandPacket.Action.START_FALL_FLYING));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] var1_1) {
        block34: {
            block32: {
                block33: {
                    block35: {
                        block36: {
                            block31: {
                                var2_2 = (Long)var1_1[0];
                                v0 = var2_2;
                                var4_3 = v0 ^ 38057780520521L;
                                var6_4 = v0 ^ 138058676085430L;
                                var8_5 = v0 ^ 100932599825777L;
                                var10_6 = v0 ^ 39317734231657L;
                                var12_7 = v0 ^ 11801794902521L;
                                var14_8 = ZkmStringPool.a("r", (long)7511885075428918657L, (long)var2_2);
                                
                                v1 = new Object[1];
                                v1[0] = var4_3;
                                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)7525284456635161460L, (long)var2_2);
                                if (var14_8 != false) return (boolean)v2 /* !! */ ;
                            
                                {
                                    if (v2 /* !! */  == false) break block31;
                                    v8 = new Object[1];
                                    v8[0] = var6_4;
                                    v9 = ClientComponent80.a(v8);
                                }
                                if (!v9) break block31;
                                v10 = new Object[1];
                                v10[0] = var10_6;
                                v11 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)7609211782974116627L, (long)var2_2);
                                v12 = var14_8;
                                if (var2_2 <= 0L) ** GOTO lbl57
                                if (v12 != false) break block35;
                                if (v11 /* !! */  != false) break block36;
                            }
                            v2 /* !! */  = (CallSite)false;
                            return (boolean)v2 /* !! */ ;
                        }
                        v13 = new Object[1];
                        v13[0] = var8_5;
                        v11 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)7513119505700503375L, (long)var2_2);
                    }
                    
                    v12 = var14_8;
lbl57:
                    // 2 sources

                    if (v12 != false) return (boolean)v11 /* !! */ ;
                
                    {
                        if (v11 /* !! */  != false) break block32;
                        v18 = new Object[1];
                        v18[0] = var12_7;
                        v11 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)7540028010412553976L, (long)var2_2);
                        v19 = var14_8;
                        if (var2_2 < 0L) ** GOTO lbl83
                        if (v19 != false) break block33;
                    }
                    if (v11 /* !! */  == false) break block34;
                    v11 /* !! */  = (CallSite)this.g;
                }
                
                v19 = var14_8;
lbl83:
                // 2 sources

                if (v19 != false) return (boolean)v11 /* !! */ ;
                if (v11 /* !! */  == false) break block34;
            
            }
            v11 /* !! */  = (CallSite)true;
            return (boolean)v11 /* !! */ ;
        }
        v11 /* !! */  = (CallSite)false;
        return (boolean)v11 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void j(Object[] var1_1) {
        block43: {
            block39: {
                block42: {
                    block40: {
                        block41: {
                            block38: {
                                block37: {
                                    block36: {
                                        var2_2 = (Long)var1_1[0];
                                        var4_3 = (ClientComponent5)var1_1[1];
                                        v0 = var2_2;
                                        var5_4 = v0 ^ 121295619672769L;
                                        var7_5 = v0 ^ 54271617224254L;
                                        var9_6 = v0 ^ 81779198440240L;
                                        var11_7 = v0 ^ 122106150576865L;
                                        var13_8 = v0 ^ 77479127881073L;
                                        var15_9 = ZkmStringPool.a("r", (long)-8742952430619087924L, (long)var2_2);
                                        
                                        v1 = new Object[1];
                                        v1[0] = var5_4;
                                        v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-8870012519370049540L, (long)var2_2);
                                        if (var15_9 == false) break block36;
                                        if (v2 /* !! */  == false) {
                                            return;
                                        }
                                    
                                        v4 = new Object[1];
                                        v4[0] = var7_5;
                                        v2 /* !! */  = (CallSite)ClientComponent80.a(v4);
                                    }
                                    
                                    v5 = var15_9;
                                    if (var2_2 > 0L) {
                                        if (v5 == false) break block37;
                                    }
                                    ** GOTO lbl47
                                
                                    {
                                        if (v2 /* !! */  == false) return;
                                    }
                                    v8 = new Object[1];
                                    v8[0] = var11_7;
                                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-8858275896095899749L, (long)var2_2);
                                }
                                
                                v5 = var15_9;
lbl47:
                                // 2 sources

                                if (var2_2 > 0L) {
                                    if (v5 == false) break block38;
                                    if (v2 /* !! */  == false) {
                                        return;
                                    }
                                }
                                ** GOTO lbl62
                            
                                v10 = new Object[1];
                                v10[0] = var9_6;
                                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-8863885103875050635L, (long)var2_2);
                            }
                            
                            v5 = var15_9;
lbl62:
                            // 2 sources

                            if (v5 == false) break block39;
                        
                            {
                                if (v2 /* !! */  != false) break block40;
                                v15 = new Object[1];
                                v15[0] = var13_8;
                                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-8922823511843710352L, (long)var2_2);
                                v16 = var15_9;
                                if (var2_2 < 0L) ** GOTO lbl88
                                if (v16 == false) break block41;
                            }
                            if (v2 /* !! */  == false) break block42;
                            v2 /* !! */  = (CallSite)this.g;
                        }
                        
                        v16 = var15_9;
lbl88:
                        // 2 sources

                        if (v16 == false) break block39;
                        if (v2 /* !! */  == false) break block42;
                    
                    }
                    v2 /* !! */  = (CallSite)true;
                    break block39;
                }
                v2 /* !! */  = (CallSite)false;
            }
            var16_10 /* !! */  = v2 /* !! */ ;
            
            v18 /* !! */  = var16_10 /* !! */ ;
            if (var2_2 < 0L || var15_9 == false) break block43;
            if (v18 /* !! */  == false) {
                return;
            }
        
            
            var4_3.b(new Object[]{true});
            if (var2_2 >= 0L) {
                var4_3.f = (float)this.a.an.a(new Object[0]).doubleValue();
            }
            v18 /* !! */  = (CallSite)this.a.ao.a();
        
        }
        
        if (v18 /* !! */  == false) return;
        v21 = var4_3;
        v22 = NoFloorHelper.l.player.getYRot();
    
        v21.e = v22;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void s(Object[] objectArray) {
        NoFloorHelper noFloorHelper;
        double d;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                d = (Double)objectArray[1];
                double d2 = (Double)objectArray[2];
                l = P ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8057414633629794927L, (long)l);
                
                noFloorHelper = this;
                if (callSite != false) break block5;
            
                if (!noFloorHelper.a.ao.a().booleanValue()) break block6;
                return;
            }
            this.N = this.O;
            noFloorHelper = this;
        }
        noFloorHelper.O = (float)((double)noFloorHelper.O + d);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float a(Object[] objectArray) {
        float f;
        boolean bl;
        float f2;
        long l;
        block10: {
            block11: {
                l = (Long)objectArray[0];
                f2 = ((Float)objectArray[1]).floatValue();
                l = P ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7909984596140343419L, (long)l);
                
                bl = this.a.ao.a();
                if (callSite != false) break block10;
            
                if (!bl) break block11;
                return NoFloorHelper.l.player.getYRot();
            }
            
            f = f2;
            if (l < 0L) return f;
            float f3 = f - 1.0f;
            bl = f3 == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1);
        
        }
        
        if (!bl) {
            return this.O;
        }
    
        f = Mth.lerp((float)f2, (float)this.N, (float)this.O);
        return f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean s(Object[] var1_1) {
        block20: {
            block22: {
                block21: {
                    block19: {
                        var2_2 = (Long)var1_1[0];
                        v0 = var2_2 = NoFloorHelper.P ^ var2_2;
                        var4_3 = v0 ^ 23461326392904L;
                        var6_4 = v0 ^ 81758093773495L;
                        var8_5 = v0 ^ 54320167319481L;
                        var10_6 = ZkmStringPool.a("r", (long)-4457525614968311995L, (long)var2_2);
                        
                        v1 = new Object[1];
                        v1[0] = var4_3;
                        v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-4580695612244462731L, (long)var2_2);
                        if (var10_6 == false) break block19;
                    
                        {
                            if (v2 /* !! */  == false) break block20;
                        }
                        v2 /* !! */  = (CallSite)this.a.ao.a();
                    }
                    
                    v5 = var10_6;
                    if (var2_2 >= 0L) {
                        if (v5 == false) break block21;
                    }
                    ** GOTO lbl43
                
                    {
                        if (v2 /* !! */  != false) break block20;
                    }
                    v8 = new Object[1];
                    v8[0] = var6_4;
                    v2 /* !! */  = (CallSite)ClientComponent80.a(v8);
                }
                
                v5 = var10_6;
lbl43:
                // 2 sources

                if (var2_2 >= 0L) {
                    if (v5 == false) break block22;
                }
                ** GOTO lbl60
            
                {
                    if (v2 /* !! */  == false) break block20;
                }
                v11 = new Object[1];
                v11[0] = var8_5;
                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-4578933275628472324L, (long)var2_2);
            }
            
            v5 = var10_6;
lbl60:
            // 2 sources

            if (v5 == false) return (boolean)v2 /* !! */ ;
            if (v2 /* !! */  == false) break block20;
        
            v2 /* !! */  = (CallSite)true;
            return (boolean)v2 /* !! */ ;
        }
        v2 /* !! */  = (CallSite)false;
        return (boolean)v2 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void g(Object[] objectArray) {
        long l;
        long l2;
        block17: {
            Object object;
            ModuleState11 moduleState11;
            block16: {
                CallSite callSite;
                long l3;
                block15: {
                    l2 = (Long)objectArray[0];
                    moduleState11 = (ModuleState11)objectArray[1];
                    long l4 = l2;
                    long l5 = l4 ^ 0x6DD45635B9ADL;
                    long l6 = l4 ^ 0x32D918103D52L;
                    l3 = l4 ^ 0x3D0144048284L;
                    l = l4 ^ 0x293A080CA979L;
                    callSite = ZkmStringPool.a("r", (long)-736680954727704416L, (long)l2);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-609286539246484336L, (long)l2);
                    if (callSite == false) break block15;
                
                    {
                        if (object == false) return;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l6;
                    object = ClientComponent80.a(objectArray3);
                }
                
                if (l2 < 0L || callSite == false) break block16;
                if (object == false) {
                    return;
                }
            
                
                if (l2 <= 0L) return;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l3;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-585849633987342086L, (long)l2);
            
            }
            
            if (l2 > 0L) {
                if (object == false) break block17;
                object = this.i.add(moduleState11.c);
            }
            moduleState11.a(new Object[0]);
            return;
        
        }
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-738467393359879634L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void i(Object[] var1_1) {
        block23: {
            block21: {
                block22: {
                    block20: {
                        var4_2 = (ModuleState10)var1_1[0];
                        var2_3 = (Long)var1_1[1];
                        v0 = var2_3;
                        var5_4 = v0 ^ 34443914358912L;
                        var7_5 = v0 ^ 70776084640895L;
                        var9_6 = v0 ^ 65294156941681L;
                        var11_7 = v0 ^ 87439284013993L;
                        var13_8 = v0 ^ 100870653911124L;
                        var15_9 = ZkmStringPool.a("r", (long)-221879157605609075L, (long)var2_3);
                        
                        v1 = new Object[1];
                        v1[0] = var5_4;
                        v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-97368793374044739L, (long)var2_3);
                        if (var15_9 == false) break block20;
                        if (v2 /* !! */  == false) {
                            return;
                        }
                    
                        v2 /* !! */  = (CallSite)(var4_2.c instanceof ClientboundPingPacket);
                    }
                    
                    if (var15_9 == false) break block21;
                
                    {
                        if (v2 /* !! */  == false) break block22;
                        v8 = new Object[1];
                        v8[0] = var11_7;
                        ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-75481080574617129L, (long)var2_3) == false) goto lbl48
                    }
lbl-1000:
                    // 1 sources

                    {
                        this.j.add(var4_2.c);
                        var4_2.a(new Object[0]);
                        return;
                    }
                }
                v2 /* !! */  = (CallSite)(var4_2.c instanceof ClientboundPlayerPositionPacket);
            }
            
            if (var15_9 == false) break block23;
        
            {
                if (v2 /* !! */  == false) return;
            }
            v11 = new Object[1];
            v11[0] = var7_5;
            v2 /* !! */  = (CallSite)ClientComponent80.a(v11);
        }
        if (v2 /* !! */  == false) return;
        var16_10 = (ClientboundPlayerPositionPacket)var4_2.c;
        v12 = new Object[1];
        v12[0] = var9_6;
        this.g = ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)-91102822502512332L, (long)var2_3);
        v13 = new Object[1];
        v13[0] = var13_8;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-221488548448998653L, (long)var2_3);
        this.f = 5;
        this.e = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void t(Object[] var1_1) {
        block22: {
            block23: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = NoFloorHelper.P ^ var2_2;
                var4_3 = v0 ^ 80411450449796L;
                var6_4 = v0 ^ 82871397270557L;
                var8_5 = v0 ^ 46641281964354L;
                var10_6 = ZkmStringPool.a("r", (long)1775169177424115140L, (long)var2_2);
                
                v1 = this;
                if (var10_6 == false) break block22;
            
                {
                    if (v1.e) ** GOTO lbl-1000
                    v8 = this;
                }
                v9 = new Object[1];
                v10 = v9;
                v9[0] = var8_5;
                v11 = 1797454437306886301L;
                v12 = var2_2;
                if (var2_2 > 0L) {
                    ** if (ZkmStringPool.a("\u00fd", (Object)v8, (Object)v10, (long)v11, (long)v12) != false) goto lbl-1000
lbl-1000:
                    // 1 sources

                    {
                        if (var2_2 <= 0L) return;
                        v8 = this;
                        if (var2_2 > 0L) {
                            if (!v8.h) {
                                return;
                            } else {
                                ** GOTO lbl-1000
                            }
                        } else {
                            ** GOTO lbl45
                        }
lbl45:
                        // 2 sources

                        ** GOTO lbl50
                    }
                }
                break block23;
lbl-1000:
                // 4 sources

                {
                    NoFloorHelper.l.player.stopFallFlying();
                    this.e = false;
                    v8 = this;
                }
lbl50:
                // 2 sources

                v13 = new Object[2];
                v13[1] = false;
                v10 = v13;
                v13[0] = var4_3;
                v11 = 1990990342200347358L;
                v12 = var2_2;
            }
            ZkmStringPool.a("\u00fd", (Object)v8, (Object)v10, (long)v11, (long)v12);
            v1 = this;
        }
        v14 = new Object[1];
        v14[0] = var6_4;
        ZkmStringPool.a("\u00fd", (Object)v1, (Object)v14, (long)1775559221793623882L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void u(Object[] objectArray) {
        block5: {
            NoFloorHelper noFloorHelper;
            block6: {
                long l = (Long)objectArray[0];
                long l2 = l = P ^ l;
                long l3 = l2 ^ 0x45099B4490F7L;
                long l4 = l2 ^ 0x3879CAA1A9E2L;
                long l5 = l2 ^ 0x10CE3676865CL;
                CallSite callSite = ZkmStringPool.a("r", (long)-766216870347548613L, (long)l);
                NoFloorHelper.l.player.stopFallFlying();
                CallSite callSite2 = callSite;
                
                noFloorHelper = this;
                if (callSite2 == false) break block5;
            
                {
                    if (!noFloorHelper.a.as.a().booleanValue()) break block6;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-766880142814453067L, (long)l);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l3;
                objectArray3[0] = EquipmentSlot.CHEST.getIndex();
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = EquipmentSlot.CHEST.getIndex();
                objectArray4[0] = l5;
                ClientComponent120.a(new Object[0]).d(objectArray3).e(objectArray4);
            }
            noFloorHelper = this;
        }
        noFloorHelper.e = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] objectArray) {
        Object object;
        long l;
        long l2;
        block22: {
            CallSite callSite;
            long l3;
            long l4;
            block21: {
                long l5;
                block20: {
                    long l6;
                    block19: {
                        l2 = (Long)objectArray[0];
                        PlayerHelper3 playerHelper3 = (PlayerHelper3)objectArray[1];
                        long l7 = l2;
                        long l8 = l7 ^ 0xBCC4AE355CCL;
                        l4 = l7 ^ 0x632CD634C52FL;
                        l6 = l7 ^ 0x54C104C6D133L;
                        l3 = l7 ^ 0x2FFDA8A32C3DL;
                        l = l7 ^ 0x171F8B87E941L;
                        l5 = l7 ^ 0xA93110B7DECL;
                        callSite = ZkmStringPool.a("r", (long)1848638085030360257L, (long)l2);
                        
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l8;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2011427910105147633L, (long)l2);
                        if (callSite == false) break block19;
                    
                        {
                            if (object == false) return;
                        }
                        object = this.a.z.a();
                    }
                    
                    if (callSite == false) break block20;
                    if (object == false) {
                        return;
                    }
                
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l6;
                    object = ClientComponent80.a(objectArray3);
                }
                
                if (callSite == false) break block21;
            
                {
                    if (object == false) return;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l5;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)1881502561504977046L, (long)l2);
            }
            
            if (callSite == false) break block22;
            if (object == false) {
                return;
            }
        
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = this.a;
            objectArray5[0] = l4;
            ModuleHelper5.b(objectArray5);
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l3;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)2013182601410849912L, (long)l2);
        }
        if (object == false) {
            return;
        }
        double d = NoFloorHelper.l.player.getDeltaMovement().x() * (double)this.a.A.a(new Object[0]).intValue();
        double d2 = NoFloorHelper.l.player.getDeltaMovement().z() * (double)this.a.A.a(new Object[0]).intValue();
        
        if (NoFloorHelper.l.level.getChunkSource().hasChunk((int)((NoFloorHelper.l.player.getX() + d) / 16.0), (int)((NoFloorHelper.l.player.getZ() + d2) / 16.0))) return;
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = l;
        objectArray7[2] = (double)0.1f;
        objectArray7[1] = 50;
        objectArray7[0] = this.a;
        ModuleHelper5.a(objectArray7);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        int n;
        long l;
        long l2;
        long l3;
        block110: {
            long l4;
            long l5;
            block111: {
                long l6;
                long l7;
                block109: {
                    long l8;
                    block113: {
                        boolean bl;
                        long l9;
                        long l10;
                        block107: {
                            boolean bl2;
                            boolean bl3;
                            long l11;
                            block106: {
                                block112: {
                                    Object object;
                                    block105: {
                                        boolean bl4;
                                        ModuleState20 moduleState20 = (ModuleState20)objectArray[0];
                                        l3 = (Long)objectArray[1];
                                        long l12 = l3;
                                        l10 = l12 ^ 0x5E10B1479AABL;
                                        l5 = l12 ^ 0x3CB232FC2817L;
                                        l9 = l12 ^ 0x2552109464DAL;
                                        l2 = l12 ^ 0x3CE66D1A21ADL;
                                        long l13 = l12 ^ 0x7A215307E35AL;
                                        long l14 = l12 ^ 0x252C1D2267A5L;
                                        l7 = l12 ^ 0x1A5BA24EFB31L;
                                        l4 = l12 ^ 0x3E8B383BF600L;
                                        long l15 = l12 ^ 0x7B7E08EFCB7AL;
                                        l11 = l12 ^ 0x61ABBF5E8E59L;
                                        l6 = l12 ^ 0x42C0465D4F7FL;
                                        l = l12 ^ 0x757006A6A997L;
                                        l8 = l12 ^ 0x41588966DB81L;
                                        CallSite callSite = ZkmStringPool.a("r", (long)-5968172130200387438L, (long)l3);
                                        
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l13;
                                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5945746652571951513L, (long)l3);
                                        if (callSite != false) return (boolean)object;
                                    
                                        {
                                            if (object == false) break block105;
                                            Object[] objectArray3 = new Object[1];
                                            objectArray3[0] = l14;
                                            bl4 = ClientComponent80.a(objectArray3);
                                        }
                                        if (!bl4) break block105;
                                        Object[] objectArray4 = new Object[1];
                                        objectArray4[0] = l15;
                                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-6013992765550406144L, (long)l3) != false) break block112;
                                    }
                                    object = false;
                                    return (boolean)object;
                                }
                                
                                
                                if (!NoFloorHelper.l.player.onGround()) break block106;
                            
                                this.c = NoFloorHelper.l.player.getY();
                                this.d = true;
                            
                            }
                            bl = BaritoneBlockHelper.a();
                            
                            bl3 = this.I;
                        
                            {
                                if (!bl3) break block107;
                                bl2 = bl;
                            }
                            if (bl2) {
                                Object[] objectArray5 = new Object[1];
                                objectArray5[0] = l11;
                                if (BaritoneBlockHelper.c(objectArray5)) return true;
                            }
                            this.I = false;
                            this.k.a(new Object[0]);
                            
                            
                            if (!bl) return true;
                        
                            Object[] objectArray6 = new Object[4];
                            objectArray6[3] = new Object[0];
                            objectArray6[2] = "Baritone finished walking";
                            objectArray6[1] = ZkmStringPool.a("\u00fd", (Object)this.a, (long)-6001490227419578666L, (long)l3);
                            objectArray6[0] = l6;
                            ChatImpl.d(objectArray6);
                            return true;
                        
                        }
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l10;
                        
                        
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)-5952013756778964242L, (long)l3) == false) {
                            return true;
                        }
                    
                    
                        
                        
                        if (!this.a.at.a().booleanValue()) break block109;
                    
                    
                        {
                            boolean bl5 = bl;
                            if (!bl5) break block109;
                        }
                        if (this.K == null) break block109;
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = l7;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)-5943135150886811598L, (long)l3) != false) break block113;
                        Object[] objectArray9 = new Object[4];
                        objectArray9[3] = l9;
                        objectArray9[2] = 10.0;
                        objectArray9[1] = Float.valueOf(this.L);
                        objectArray9[0] = this.K;
                        if (ZkmStringPool.a("r", (Object)objectArray9, (long)-5767043341957338805L, (long)l3) == false) break block109;
                    }
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l8;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray10, (long)-5945426397662566704L, (long)l3);
                    return true;
                }
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l7;
                
                
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)-5943135150886811598L, (long)l3) == false) break block110;
            
            
                {
                    if (this.J) break block111;
                }
                Object[] objectArray12 = new Object[4];
                objectArray12[3] = new Object[0];
                objectArray12[2] = "Stuck, stopping e-fly";
                objectArray12[1] = ZkmStringPool.a("\u00fd", (Object)this.a, (long)-6001490227419578666L, (long)l3);
                objectArray12[0] = l6;
                ChatImpl.d(objectArray12);
                this.J = true;
            }
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray13, (long)-5942432022314329939L, (long)l3);
            this.k.a(new Object[0]);
            Object[] objectArray14 = new Object[2];
            objectArray14[1] = false;
            objectArray14[0] = l5;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)-6038730362126238387L, (long)l3);
            return true;
        }
        this.J = false;
        
        if (this.a.ar.a() == false) return true;
    
        ItemStack itemStack = NoFloorHelper.l.player.getItemBySlot(EquipmentSlot.CHEST);
        
        n = itemStack.getDamageValue();
    
        {
            if (n <= 10) return true;
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)AutoMend.x, (Object)objectArray15, (long)-5879507502835991288L, (long)l3) == -1) return true;
        }
        if (ZkmStringPool.a("\u00fd", (Object)AutoMend.x, (Object)new Object[0], (long)-5971038338663021377L, (long)l3) == false) {
            // empty if block
        }
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = l;
        objectArray16[0] = true;
        ZkmStringPool.a("\u00fd", (Object)AutoMend.x, (Object)objectArray16, (long)-5975108119817678552L, (long)l3);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void v(Object[] var1_1) {
        block22: {
            block21: {
                block19: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2 = NoFloorHelper.P ^ var2_2;
                    var4_3 = v0 ^ 76790865223674L;
                    var6_4 = v0 ^ 79088852763117L;
                    var8_5 = v0 ^ 101393009873719L;
                    var10_6 = v0 ^ 65580671383698L;
                    var12_7 = v0 ^ 133544975047013L;
                    var14_8 = v0 ^ 31646115987648L;
                    v1 = new Object[4];
                    v1[3] = new Object[0];
                    v1[2] = "Using baritone to walk around obstructions";
                    v1[1] = ZkmStringPool.a("\u00fd", (Object)this.a, (long)-2640493623804753605L, (long)var2_2);
                    v1[0] = var10_6;
                    ChatImpl.d(v1);
                    v2 = new Object[1];
                    v2[0] = var6_4;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)-2709683828597838016L, (long)var2_2);
                    v3 = ZkmStringPool.a("r", (long)-2820196733360212550L, (long)var2_2);
                    this.k.a(new Object[0]);
                    var16_9 = v3;
                    v4 = new Object[2];
                    v4[1] = false;
                    v4[0] = var4_3;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-2603247849540220256L, (long)var2_2);
                    this.I = true;
                    var17_10 = 5.0;
                    var19_11 = 0.0;
                    
                    if (this.M != null) {
                    }
                    ** GOTO lbl45
                
                    var23_12 = NoFloorHelper.l.player.position().add(this.M.scale(var17_10));
                    var21_17 = (int)Math.floor(var23_12.x);
                    var22_18 = (int)Math.floor(var23_12.z);
                    
                    break block19;
lbl45:
                    // 1 sources

                    v6 = this;
                
                    var23_13 = (float)Math.toRadians(Mth.wrapDegrees((float)v6.L));
                    var21_17 = (int)Math.floor(this.K.x - (double)Mth.sin((double)var23_13) * var17_10);
                    var22_18 = (int)Math.floor(this.K.z + (double)Mth.cos((double)var23_13) * var17_10);
                    var19_11 = Math.sqrt(Math.pow(NoFloorHelper.l.player.getX() - this.K.x, 2.0) + Math.pow(NoFloorHelper.l.player.getZ() - this.K.z, 2.0));
                    var17_10 += var19_11;
                }
                while (true) {
                    block20: {
                        v8 = new Object[4];
                        v8[3] = var8_5;
                        v8[2] = 10.0;
                        v8[1] = Float.valueOf(this.L);
                        v8[0] = new Vec3((double)var21_17, this.K.y, (double)var22_18);
                        if (ZkmStringPool.a("r", (Object)v8, (long)-2874948270309007706L, (long)var2_2) == false) break;
                        
                        
                        cfr_temp_0 = var17_10 - (50.0 + var19_11);
                        v9 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    
                        if (v9 >= 0) break;
                    
                        var17_10 += 5.0;
                        
                        if (this.M == null) break block20;
                    
                        var23_14 = NoFloorHelper.l.player.position().add(this.M.scale(var17_10));
                        var21_17 = (int)Math.floor(var23_14.x);
                        var22_18 = (int)Math.floor(var23_14.z);
                        continue;
                    }
                    var23_15 = (float)Math.toRadians(Mth.wrapDegrees((float)this.L));
                    var21_17 = (int)Math.floor(this.K.x - (double)Mth.sin((double)var23_15) * var17_10);
                    var22_18 = (int)Math.floor(this.K.z + (double)Mth.cos((double)var23_15) * var17_10);
                }
                v13 = new Object[1];
                v13[0] = var12_7;
                
                if (!BaritoneBlockHelper.j(v13)) break block21;
                v14 = new Object[4];
                v14[3] = new Object[0];
                v14[2] = "Walking to censored which is " + (int)var17_10 + " blocks further";
                v14[1] = ZkmStringPool.a("\u00fd", (Object)this.a, (long)-2640493623804753605L, (long)var2_2);
                v14[0] = var10_6;
                ChatImpl.d(v14);
                break block22;
            
            }
            var24_19 = (int)var17_10;
            var25_20 = var22_18;
            var26_21 = var21_17;
            v16 = new Object[4];
            v16[3] = new Object[0];
            v16[2] = "Walking to " + var26_21 + ", " + var25_20 + " which is " + var24_19 + " blocks further";
            v16[1] = ZkmStringPool.a("\u00fd", (Object)this.a, (long)-2640493623804753605L, (long)var2_2);
            v16[0] = var10_6;
            ChatImpl.d(v16);
        }
        
        v17 = this;
    
        {
            var23_16 = v17.a.av.a() != false ? this.a.aw.a(new Object[0]) : (int)this.K.y;
        }
        this.K = new Vec3((double)var21_17, this.K.y, (double)var22_18);
        v20 = new Object[2];
        v20[1] = new BlockPos(var21_17, var23_16, var22_18);
        v20[0] = var14_8;
        BaritoneBlockHelper.f(v20);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean t(Object[] objectArray) {
        boolean bl;
        LocalPlayer localPlayer;
        CallSite callSite;
        long l;
        block13: {
            block14: {
                l = (Long)objectArray[0];
                l = P ^ l;
                callSite = ZkmStringPool.a("r", (long)-545783276289075958L, (long)l);
                
                localPlayer = NoFloorHelper.l.player;
                if (callSite == false) break block13;
            
                {
                    if (localPlayer.horizontalCollision) break block14;
                    return false;
                }
            }
            localPlayer = NoFloorHelper.l.player;
        }
        BlockPos blockPos = BlockPos.containing((Position)localPlayer.position());
        Direction direction = Direction.fromYRot((double)(Math.round(NoFloorHelper.l.player.getYRot() / 90.0f) * 0));
        BlockPos blockPos2 = blockPos.relative(direction);
        
        bl = NoFloorHelper.l.level.getBlockState(blockPos2).isAir();
        if (callSite == false) return bl;
    
        {
            if (!bl) return true;
            if (NoFloorHelper.l.level.getBlockState(blockPos2.above()).isAir()) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean u(Object[] objectArray) {
        Object object;
        block42: {
            block41: {
                Vec3 vec3;
                CallSite callSite;
                long l;
                long l2;
                float f;
                Vec3 vec32;
                block39: {
                    double d;
                    block40: {
                        vec32 = (Vec3)objectArray[0];
                        f = ((Float)objectArray[1]).floatValue();
                        d = (Double)objectArray[2];
                        l2 = (Long)objectArray[3];
                        l = (l2 = P ^ l2) ^ 0x4C717623C8C8L;
                        callSite = ZkmStringPool.a("r", (long)7460144655140276961L, (long)l2);
                        
                        vec3 = vec32;
                        if (callSite == false) break block39;
                    
                        {
                            if (vec3 != null) break block40;
                            return false;
                        }
                    }
                    vec3 = ZkmStringPool.a("r", (Object)new Object[]{Float.valueOf(f)}, (long)7214752625546283039L, (long)l2).scale(d);
                }
                Vec3 vec33 = vec3;
                Vec3 vec34 = ZkmStringPool.a("r", (Object)new Object[]{Float.valueOf(f + 90.0f)}, (long)7214752625546283039L, (long)l2).scale((double)NoFloorHelper.l.player.getBbWidth() * 0.499);
                Vec3 vec35 = ZkmStringPool.a("r", (Object)new Object[]{Float.valueOf(f - 90.0f)}, (long)7214752625546283039L, (long)l2).scale((double)NoFloorHelper.l.player.getBbWidth() * 0.499);
                Vec3 vec36 = vec32.add(0.0, 2.0, 0.0);
                Vec3 vec37 = vec32.add(vec34);
                Vec3 vec38 = vec36.add(vec34);
                Vec3 vec39 = vec32.add(vec35);
                Vec3 vec310 = vec36.add(vec35);
                
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = vec32.add(vec33);
                objectArray2[1] = l;
                objectArray2[0] = vec32;
                object = ZkmStringPool.a("r", (Object)objectArray2, (long)7448323174766049057L, (long)l2);
                if (callSite == false) return (boolean)object;
            
                {
                    if (object != false) break block41;
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = vec36.add(vec33);
                    objectArray3[1] = l;
                    objectArray3[0] = vec36;
                    if (ZkmStringPool.a("r", (Object)objectArray3, (long)7448323174766049057L, (long)l2) != false) break block41;
                }
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = vec37.add(vec33);
                objectArray4[1] = l;
                objectArray4[0] = vec37;
                if (ZkmStringPool.a("r", (Object)objectArray4, (long)7448323174766049057L, (long)l2) != false) break block41;
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = vec38.add(vec33);
                objectArray5[1] = l;
                objectArray5[0] = vec38;
                if (ZkmStringPool.a("r", (Object)objectArray5, (long)7448323174766049057L, (long)l2) != false) break block41;
                Object[] objectArray6 = new Object[3];
                objectArray6[2] = vec39.add(vec33);
                objectArray6[1] = l;
                objectArray6[0] = vec39;
                if (ZkmStringPool.a("r", (Object)objectArray6, (long)7448323174766049057L, (long)l2) != false) break block41;
                Object[] objectArray7 = new Object[3];
                objectArray7[2] = vec310.add(vec33);
                objectArray7[1] = l;
                objectArray7[0] = vec310;
                if (ZkmStringPool.a("r", (Object)objectArray7, (long)7448323174766049057L, (long)l2) == false) break block42;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    private static boolean v(Object[] objectArray) {
        boolean bl;
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec32 = (Vec3)objectArray[2];
        l = P ^ l;
        
        bl = NoFloorHelper.l.level.clip(new ClipContext(vec3, vec32, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)NoFloorHelper.l.player)).getType() != HitResult.Type.MISS;
    
        return bl;
    }

    private static Vec3 a(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        float f2 = -f * ((float)Math.PI / 180);
        return new Vec3((double)Mth.sin((double)f2), 0.0, (double)Mth.cos((double)f2));
    }

    private void w(Object[] objectArray) {
        block7: {
            long l = (Long)objectArray[0];
            l = P ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-1093291051302462027L, (long)l);
            block2: while (!this.i.isEmpty()) {
                
                ZkmStringPool.a("\u00fd", (Object)NoFloorHelper.l.player.connection.getConnection(), (Object)((Packet)this.i.poll()), null, (long)-1100358721909090164L, (long)l);
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 == false) break block7;
                        callSite2 = callSite;
                    }
                    if (callSite2 != false) continue block2;
                } while (l < 0L);
                break;
            
            }
            while (!this.j.isEmpty()) {
                ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{(Packet)this.j.poll()}, (long)-880632830853378766L, (long)l);
                if (callSite != false) continue;
            }
        }
    }

    private void x(Object[] objectArray) {
        Packet packet = (Packet)objectArray[0];
        Packet packet2 = packet;
        l.execute(() -> {
            long l;
            block5: {
                l = P ^ 0x52ABD942C19BL;
                long l2 = l ^ 0x36DB2668A1EFL;
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (!ClientComponent80.a(objectArray)) return;
            
                if (NoFloorHelper.l.player.connection != null) break block5;
                return;
            }
            ZkmStringPool.a("\u00fd", (Object)packet2, (Object)NoFloorHelper.l.player.connection, (long)7740863464038281935L, (long)l);
        });
    }

    private static /* synthetic */ String lambda$dbgCaller$0(Stream stream) {
        return stream.skip(2L).limit(4L).map(stackFrame -> {
            String string = stackFrame.getClassName();
            return string.substring(string.lastIndexOf(46) + 1) + "." + stackFrame.getMethodName();
        }).collect(Collectors.joining("<-"));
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

