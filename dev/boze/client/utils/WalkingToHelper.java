/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket$Action
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CreativeControlMode;
import dev.boze.client.enums.StandingFlyingMode;
import dev.boze.client.gui.components.ClientComponent66;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class WalkingToHelper
extends ClientComponent66 {
    private double c = 0.0;
    private boolean d = false;
    private float e = 0.0f;
    private final LongState16 f = new LongState16();
    private boolean g = false;
    private static final long h = 94821836296124L;
    private static final Map k = new HashMap(13);

    public WalkingToHelper(ElytraFly elytraFly) {
        super(elytraFly);
    }

    @Override
    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.c = 0.0;
        this.d = false;
        this.g = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        boolean bl;
        long l;
        long l2;
        block49: {
            boolean bl2;
            CallSite callSite;
            long l3;
            long l4;
            block47: {
                block48: {
                    l2 = (Long)objectArray[0];
                    long l5 = l2 = h ^ l2;
                    l = l5 ^ 0x2213E754EB92L;
                    l4 = l5 ^ 0x6A962766160EL;
                    l3 = l5 ^ 0x623289E26904L;
                    callSite = ZkmStringPool.a("r", (long)4965169392620890497L, (long)l2);
                    
                    bl2 = this.a.D.a();
                    if (callSite == false) break block47;
                
                    {
                        if (bl2) break block48;
                    }
                    this.g = false;
                    return false;
                }
                bl2 = this.d;
            }
            
            if (callSite == false) return bl2;
        
            {
                if (bl2) return false;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = this.a.L.a(new Object[0]) * 1000.0;
                objectArray2[0] = l4;
                if (!this.f.a(objectArray2)) return false;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l3;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)4946727679360955535L, (long)l2) == false) {
                return false;
            }
            
            
            if (!WalkingToHelper.l.player.isFallFlying()) break block49;
        
            WalkingToHelper.l.player.stopFallFlying();
        
        }
        
        
        if (WalkingToHelper.l.player.isInWater()) return false;
    
    
        {
            bl = WalkingToHelper.l.player.onClimbable();
        }
        if (bl) {
            return false;
        }
        this.g = true;
        
        
        if (!WalkingToHelper.l.player.onGround()) {
            return false;
        }
    
    
        
        
        if (!ElytraFly.ax) return true;
    
    
        {
            if (WalkingToHelper.l.player.noJumpDelay != 0) return true;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        ZkmStringPool.a("r", (Object)("Packet takeoff: jump from " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)5010563905029199261L, (long)l2))), (long)4922938627436211247L, (long)l2);
        return true;
    }

    private String a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/px.a>", WalkingToHelper.l.player.getX(), WalkingToHelper.l.player.getY(), WalkingToHelper.l.player.getZ());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        long l2;
        block13: {
            l2 = (Long)objectArray[0];
            l = (l2 = h ^ l2) ^ 0x64377AA5422DL;
            callSite = ZkmStringPool.a("r", (long)7913881395663454317L, (long)l2);
            
            bl = this.a.D.a();
            if (callSite != false) break block13;
        
            {
                if (!bl) return false;
            }
            bl = this.g;
        }
        
        if (callSite != false) return bl;
    
        {
            if (bl) return true;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8038723679223406502L, (long)l2) == false) return false;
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
        boolean bl;
        long l = (Long)objectArray[0];
        l = h ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-6898684252227105284L, (long)l);
        
        bl = WalkingToHelper.l.player.onGround();
        if (callSite != false) return bl;
    
        {
            if (bl) return true;
            if (WalkingToHelper.l.level.noCollision(WalkingToHelper.l.player.getBoundingBox().move(0.0, -0.01, 0.0))) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] var1_1) {
        block136: {
            block139: {
                block135: {
                    block134: {
                        block131: {
                            block133: {
                                block132: {
                                    block130: {
                                        block137: {
                                            block129: {
                                                block127: {
                                                    block126: {
                                                        var2_2 = (ModuleState17)var1_1[0];
                                                        var3_3 = (Long)var1_1[1];
                                                        v0 = var3_3;
                                                        var5_4 = v0 ^ 84178561388742L;
                                                        var7_5 = v0 ^ 121334868816360L;
                                                        var9_6 = v0 ^ 111309032281462L;
                                                        var11_7 = v0 ^ 50276474464490L;
                                                        var13_8 = v0 ^ 46883159137131L;
                                                        var15_9 = v0 ^ 10755387169357L;
                                                        var17_10 = v0 ^ 82567581383610L;
                                                        var19_11 = v0 ^ 51287011336735L;
                                                        var21_12 = v0 ^ 40807723882464L;
                                                        var23_13 = ZkmStringPool.a("r", (long)-567875657798756960L, (long)var3_3);
                                                        
                                                        v1 = this.a.y.a();
                                                    
                                                        {
                                                            if (v1 != CreativeControlMode.Packet) return false;
                                                        }
                                                        
                                                        if (this.a.M.a() != StandingFlyingMode.Standing) break block126;
                                                    
                                                        {
                                                            if (!WalkingToHelper.l.player.isFallFlying()) break block126;
                                                        }
                                                        WalkingToHelper.l.player.stopFallFlying();
                                                    }
                                                    
                                                    
                                                    if (!WalkingToHelper.l.player.horizontalCollision) break block127;
                                                
                                                    this.c = 0.0;
                                                
                                                }
                                                v9 = new Object[2];
                                                v9[1] = this.a.L.a(new Object[0]) * 1000.0;
                                                v9[0] = var11_7;
                                                
                                                
                                                if (!this.f.a(v9)) {
                                                    return true;
                                                }
                                            
                                            
                                                
                                                
                                                if (!this.d) break block129;
                                            
                                            
                                                {
                                                    v16 = new Object[1];
                                                    v16[0] = var13_8;
                                                    if (BaritoneBlockHelper.c(v16) != false) return true;
                                                }
                                                this.d = false;
                                                this.c = 0.0;
                                                v17 = new Object[4];
                                                v17[3] = new Object[0];
                                                v17[2] = "Baritone finished walking";
                                                v17[1] = ZkmStringPool.a("\u00fd", (Object)this.a, (long)-467205137484993564L, (long)var3_3);
                                                v17[0] = var15_9;
                                                ChatImpl.d(v17);
                                                WalkingToHelper.l.player.setYRot(this.e);
                                                return true;
                                            }
                                            
                                            
                                            if (!this.a.N.a().booleanValue()) break block130;
                                        
                                        
                                            {
                                                if (!BaritoneBlockHelper.a()) break block130;
                                            }
                                            if (WalkingToHelper.l.player.horizontalCollision) break block137;
                                            v26 = new Object[4];
                                            v26[3] = var7_5;
                                            v26[2] = 15.0;
                                            v26[1] = Float.valueOf(WalkingToHelper.l.player.getYRot());
                                            v26[0] = WalkingToHelper.l.player.position();
                                            if (ZkmStringPool.a("r", (Object)v26, (long)-376873369208046471L, (long)var3_3) == false) break block130;
                                        }
                                        this.c = 0.0;
                                        v27 = new Object[4];
                                        v27[3] = new Object[0];
                                        v27[2] = "Using baritone to walk around obstructions";
                                        v27[1] = ZkmStringPool.a("\u00fd", (Object)this.a, (long)-467205137484993564L, (long)var3_3);
                                        v27[0] = var15_9;
                                        ChatImpl.d(v27);
                                        this.d = true;
                                        this.e = WalkingToHelper.l.player.getYRot();
                                        WalkingToHelper.l.player.stopFallFlying();
                                        this.g = false;
                                        var24_14 = 5.0;
                                        while (true) {
                                            block138: {
                                                var26_16 = (float)Math.toRadians(Mth.wrapDegrees((float)WalkingToHelper.l.player.getYRot()));
                                                var27_18 = (int)Math.floor(WalkingToHelper.l.player.position().x - (double)Mth.sin((double)var26_16) * var24_14);
                                                var28_19 = (int)Math.floor(WalkingToHelper.l.player.position().z + (double)Mth.cos((double)var26_16) * var24_14);
                                                v28 = new Object[4];
                                                v28[3] = var7_5;
                                                v28[2] = 15.0;
                                                v28[1] = Float.valueOf(WalkingToHelper.l.player.getYRot());
                                                v28[0] = new Vec3((double)var27_18, WalkingToHelper.l.player.position().y, (double)var28_19);
                                                if (ZkmStringPool.a("r", (Object)v28, (long)-376873369208046471L, (long)var3_3) == false) break block138;
                                                
                                                v29 = var24_14;
                                                v30 = 50.0;
                                            
                                                {
                                                    if (!(v29 > v30)) ** GOTO lbl203
                                                }
                                            }
                                            v34 = new Object[1];
                                            v34[0] = var17_10;
                                            
                                            if (BaritoneBlockHelper.j(v34)) {
                                                v35 = new Object[4];
                                                v35[3] = new Object[0];
                                                v35[2] = "Walking to censored which is " + var24_14 + " blocks further";
                                                v35[1] = ZkmStringPool.a("\u00fd", (Object)this.a, (long)-467205137484993564L, (long)var3_3);
                                                v35[0] = var15_9;
                                                ChatImpl.d(v35);
                                                break;
                                            }
                                        
                                            var30_21 = var24_14;
                                            var32_22 = var28_19;
                                            var33_23 = var27_18;
                                            
                                            v37 = new Object[4];
                                            v37[3] = new Object[0];
                                            v37[2] = "Walking to " + var33_23 + ", " + var32_22 + " which is " + var30_21 + " blocks further";
                                            v37[1] = ZkmStringPool.a("\u00fd", (Object)this.a, (long)-467205137484993564L, (long)var3_3);
                                            v37[0] = var15_9;
                                            ChatImpl.d(v37);
                                            break;
lbl203:
                                            // 1 sources

                                            v38 = var24_14;
                                            v39 = 5.0;
                                        
                                            var24_14 = v38 + v39;
                                        }
                                        var26_16 = (float)Math.toRadians(Mth.wrapDegrees((float)WalkingToHelper.l.player.getYRot()));
                                        var27_18 = (int)Math.floor(WalkingToHelper.l.player.position().x - (double)Mth.sin((double)var26_16) * var24_14);
                                        var28_19 = (int)Math.floor(WalkingToHelper.l.player.position().z + (double)Mth.cos((double)var26_16) * var24_14);
                                        v41 = new Object[2];
                                        v41[1] = new BlockPos(var27_18, (int)WalkingToHelper.l.player.position().y, var28_19);
                                        v41[0] = var19_11;
                                        BaritoneBlockHelper.f(v41);
                                        return true;
                                    }
                                    
                                    v42 = this.a.D.a();
                                
                                    
                                    if (!v42) break block131;
                                
                                    {
                                        v51 = new Object[1];
                                        v51[0] = var21_12;
                                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v51, (long)-413757554298566037L, (long)var3_3) == false) break block132;
                                    }
                                    if (ElytraFly.ax == false) return true;
                                    if (WalkingToHelper.l.player.onGround() != false) return true;
                                    v52 = new Object[1];
                                    v52[0] = var9_6;
                                    ZkmStringPool.a("r", (Object)("Packet held by support check, onGround=false at " + (String)ZkmStringPool.a("\u00fd", (Object)this, (Object)v52, (long)-329503307508192391L, (long)var3_3)), (long)-381242778280865077L, (long)var3_3);
                                    return true;
                                }
                                
                                v53 = this.g;
                            
                                
                                if (!v53) break block131;
                            
                                {
                                    if (!(WalkingToHelper.l.player.getDeltaMovement().y > 0.0)) break block133;
                                    return true;
                                }
                            }
                            
                            this.g = false;
                            v58 = ElytraFly.ax;
                        
                            
                            if (v58) {
                                v60 = new Object[1];
                                v60[0] = var9_6;
                                ZkmStringPool.a("r", (Object)("Packet takeoff: peak, resuming at " + (String)ZkmStringPool.a("\u00fd", (Object)this, (Object)v60, (long)-329503307508192391L, (long)var3_3)), (long)-381242778280865077L, (long)var3_3);
                            }
                        
                        }
                        var24_15 = this.a.E.a(new Object[0]);
                        var26_17 = this.a.K.a(new Object[0]) * 0.1;
                        var28_20 = new Vec3(WalkingToHelper.l.player.getDeltaMovement().x, 0.0, WalkingToHelper.l.player.getDeltaMovement().z);
                        
                        if (!(var28_20.length() < 0.25)) break block134;
                    
                        var24_15 = 0.3;
                        
                        v63 = var28_20.length();
                    
                        {
                            var26_17 = v63 < 0.05 ? 0.01 : 0.025;
                        }
                    }
                    this.c = Mth.clamp((double)(this.c + var26_17), (double)0.0, (double)var24_15);
                    
                    if (!this.a.N.a().booleanValue()) break block135;
                
                    
                    if (!BaritoneBlockHelper.a()) break block135;
                
                    v68 = true;
                    break block139;
                }
                v68 = false;
            }
            v69 = new Object[3];
            v69[2] = var5_4;
            v69[1] = v68;
            v69[0] = this.c;
            var29_24 = ClientComponent94.b(v69);
            
            
            if (this.a.M.a() != StandingFlyingMode.Flying) break block136;
        
        
            {
                if (WalkingToHelper.l.player.isFallFlying()) break block136;
            }
            WalkingToHelper.l.player.startFallFlying();
        }
        WalkingToHelper.l.player.setDeltaMovement(new Vec3(var29_24.x, 0.0, var29_24.z));
        var2_2.f = true;
        var2_2.e = WalkingToHelper.l.player.getDeltaMovement();
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] var1_1) {
        block27: {
            block25: {
                block26: {
                    block23: {
                        block24: {
                            block22: {
                                var2_2 = (ModuleState20)var1_1[0];
                                var3_3 = (Long)var1_1[1];
                                v0 = var3_3;
                                var5_4 = v0 ^ 112912781016536L;
                                var7_5 = v0 ^ 101289149878083L;
                                var9_6 = ZkmStringPool.a("r", (long)-5822627213469908393L, (long)var3_3);
                                
                                v1 = this;
                                if (var9_6 == false) break block22;
                            
                                {
                                    if (v1.a.y.a() != CreativeControlMode.Packet) return false;
                                }
                                v1 = this;
                            }
                            
                            v4 /* !! */  = v1.d;
                            v5 = var9_6;
                            if (var3_3 >= 0L) {
                                if (v5 == false) break block23;
                            }
                            ** GOTO lbl45
                        
                            {
                                if (!v4 /* !! */ ) break block24;
                                return true;
                            }
                        }
                        v8 = new Object[2];
                        v8[1] = this.a.L.a(new Object[0]) * 1000.0;
                        v8[0] = var5_4;
                        v4 /* !! */  = this.f.a(v8);
                    }
                    
                    v5 = var9_6;
lbl45:
                    // 2 sources

                    if (var3_3 > 0L) {
                        if (v5 == false) break block25;
                    }
                    ** GOTO lbl64
                
                    {
                        if (v4 /* !! */ ) break block26;
                        return true;
                    }
                }
                v11 = new Object[1];
                v11[0] = var7_5;
                v4 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-5801811869952190646L, (long)var3_3);
            }
            
            v5 = var9_6;
lbl64:
            // 2 sources

            if (v5 == false) return v4 /* !! */ ;
        
            {
                if (!v4 /* !! */ ) break block27;
                return true;
            }
        }
        WalkingToHelper.l.player.connection.send((Packet)new ServerboundPlayerCommandPacket((Entity)WalkingToHelper.l.player, ServerboundPlayerCommandPacket.Action.START_FALL_FLYING));
        return true;
    }

    @Override
    public boolean c(Object[] objectArray) {
        return this.d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void h(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l2 = l ^ 0x7029DFDAB412L;
            CallSite callSite = ZkmStringPool.a("r", (long)1974689329863276033L, (long)l);
            
            if (callSite == false) break block6;
        
            if (ElytraFly.ax && WalkingToHelper.l.player != null) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                Boolean bl = this.a.D.a();
                boolean bl2 = this.g;
                boolean bl3 = WalkingToHelper.l.player.onGround();
                CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)1876113634844117533L, (long)l);
                ZkmStringPool.a("r", (Object)("<UNRESOLVED_ZKM_STRING:dev/boze/client/px.h>" + (String)((Object)callSite2) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/px.h>" + bl3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/px.h>" + bl2 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/px.h>" + bl), (long)2004551136948532143L, (long)l);
            }
            this.c = 0.0;
            this.g = false;
            this.f.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void i(Object[] objectArray) {
        Packet packet;
        long l;
        ModuleState10 moduleState10;
        block10: {
            moduleState10 = (ModuleState10)objectArray[0];
            l = (Long)objectArray[1];
            Packet packet2 = moduleState10.c;
            CallSite callSite = ZkmStringPool.a("r", (long)-74680600505265336L, (long)l);
            
            packet = packet2;
            if (callSite != false) break block10;
        
            {
                if (!(packet instanceof ClientboundSetEntityDataPacket)) return;
            }
            packet = packet2;
        }
        ClientboundSetEntityDataPacket clientboundSetEntityDataPacket = (ClientboundSetEntityDataPacket)packet;
        
        if (WalkingToHelper.l.player == null) return;
    
        {
            if (ZkmStringPool.a("\u00fd", (Object)clientboundSetEntityDataPacket, (long)-55775057159554774L, (long)l) != WalkingToHelper.l.player.getId()) return;
        }
        moduleState10.a(new Object[0]);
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

