/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Rot
 *  net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerInputPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.vehicle.boat.AbstractBoat
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent65;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.systems.modules.movement.BoatFly;
import dev.boze.client.utils.PacketHelper6;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState21;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PacketHelper4
extends ClientComponent65 {
    private int b;
    private int c;
    private boolean d;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private static final long f = 83675654527742L;
    private static final Map i = new HashMap(13);

    public PacketHelper4(BoatFly boatFly) {
        super(boatFly);
    }

    @Override
    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.b = 0;
    }

    @Override
    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void e(Object[] var1_1) {
        block19: {
            block18: {
                block17: {
                    var4_2 = (ModuleState21)var1_1[0];
                    var2_3 = (Long)var1_1[1];
                    v0 = var2_3;
                    var5_4 = v0 ^ 4166295687516L;
                    var7_5 = v0 ^ 82746369467385L;
                    var9_6 = ZkmStringPool.a("r", (long)7802810319495582751L, (long)var2_3);
                    
                    v1 = new Object[1];
                    v1[0] = var7_5;
                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)7835556868834637321L, (long)var2_3);
                    if (var9_6 != false) break block17;
                    if (v2 /* !! */  == false) {
                        return;
                    }
                
                    v2 /* !! */  = (CallSite)(PacketHelper4.l.player.getVehicle() instanceof AbstractBoat);
                }
                
                if (var2_3 <= 0L || var9_6 != false) break block18;
                if (v2 /* !! */  == false) {
                    return;
                }
            
                
                v2 /* !! */  = (CallSite)(PacketHelper4.l.player.tickCount % 0);
            
            }
            
            if (v2 /* !! */  == false) {
                this.c = 0;
            }
        
            var10_7 = (AbstractBoat)PacketHelper4.l.player.getVehicle();
            
            v7 = new Object[2];
            v7[1] = var5_4;
            v7[0] = var10_7;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)7973681253459736660L, (long)var2_3);
            v8 /* !! */  = var9_6;
            if (var2_3 >= 0L) {
                if (v8 /* !! */  != false) return;
            }
            ** GOTO lbl59
        
            {
                v8 /* !! */  = (CallSite)this.a.F.a();
lbl59:
                // 2 sources

                if (v8 /* !! */  != false) break block19;
            }
            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7978920404785943545L, (long)var2_3);
        }
        var4_2.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        long l;
        long l2;
        block8: {
            l2 = (Long)objectArray[0];
            l = (l2 = f ^ l2) ^ 0x5FC32C3B8FB4L;
            CallSite callSite = ZkmStringPool.a("r", (long)1535201903642029336L, (long)l2);
            
            if (callSite != false) return false;
        
            {
                if (PacketHelper4.l.player == null) break block8;
                if (PacketHelper4.l.level != null) return true;
            }
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)objectArray2, (long)1681276565914237980L, (long)l2);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h(Object[] var1_1) {
        block33: {
            block32: {
                block30: {
                    block31: {
                        block29: {
                            var2_2 = (AbstractBoat)var1_1[0];
                            var3_3 = (Long)var1_1[1];
                            var5_4 = (var3_3 = PacketHelper4.f ^ var3_3) ^ 39324721447831L;
                            v0 = ZkmStringPool.a("r", (long)7488194755397967805L, (long)var3_3);
                            var2_2.setNoGravity(true);
                            var7_5 = v0;
                            var2_2.setYRot(PacketHelper4.l.player.getYRot());
                            v1 = new Object[1];
                            v1[0] = var5_4;
                            var8_6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)7443691761686976039L, (long)var3_3);
                            
                            v2 = this.a.F.a().booleanValue();
                            if (var7_5 != false) break block29;
                        
                            {
                                if (v2 != 0) return;
                            }
                            v2 = this.a.H.a().booleanValue();
                        }
                        
                        if (var7_5 != false) break block30;
                    
                        {
                            if (v2 != 0) break block31;
                            v2 = PacketHelper4.l.player.tickCount % 2;
                            v9 = var7_5;
                            if (var3_3 < 0L) ** GOTO lbl52
                            if (v9 != false) break block30;
                        }
                        if (v2 == 0) return;
                    }
                    v2 = this.e.get();
                }
                
                if (var3_3 <= 0L) break block32;
                v9 = var7_5;
lbl52:
                // 2 sources

                if (v9 != false) break block32;
            
                {
                    if (v2 == 0) ** GOTO lbl80
                    v13 = this;
                    if (var3_3 < 0L || var7_5 != false) break block33;
                }
                v2 = (int)v13.a.I.a().booleanValue();
            }
            
            if (v2 != 0) {
                var2_2.setDeltaMovement(0.0, 0.0, 0.0);
                v13 = this;
            }
            ** GOTO lbl80
        
        }
        
        v13.e.set(false);
        if (var3_3 <= 0L) return;
        if (var7_5 == false) return;
lbl80:
        // 3 sources

        var2_2.setDeltaMovement((Vec3)var8_6);
        return;
    
    }

    private Vec3 a(Object[] objectArray) {
        double d;
        Object object;
        double d2;
        block2: {
            long l;
            long l2;
            block3: {
                l2 = (Long)objectArray[0];
                long l3 = l2 = f ^ l2;
                l = l3 ^ 0x108F023643CL;
                long l4 = l3 ^ 0x42734AD38E0AL;
                long l5 = l3 ^ 0x58383FA1348CL;
                d2 = 0.0;
                object = 0.0;
                d = 0.0;
                CallSite callSite = ZkmStringPool.a("r", (long)-69623303941781060L, (long)l2);
                
                if (callSite == false) break block2;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                if (!ClientComponent94.m(objectArray2)) break block3;
            
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l4;
                objectArray3[0] = (double)this.a.z.a(new Object[0]).floatValue();
                Vec3 vec3 = ClientComponent94.a(objectArray3);
                d2 = vec3.x;
                d = vec3.z;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-118685243312861354L, (long)l2);
        }
        return new Vec3(d2, object, d);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double a(Object[] objectArray) {
        int n;
        AbstractBoat abstractBoat;
        long l;
        long l2;
        block22: {
            boolean bl;
            l2 = (Long)objectArray[0];
            l = (l2 = f ^ l2) ^ 0x4333E5C4F563L;
            abstractBoat = (AbstractBoat)PacketHelper4.l.player.getVehicle();
            CallSite callSite = ZkmStringPool.a("r", (long)-9094200397647612034L, (long)l2);
            
            bl = PacketHelper4.l.options.keyJump.isDown();
        
            {
                if (!bl) break block22;
                if (PacketHelper4.l.player.tickCount % 8 >= 2) return this.a.A.a(new Object[0]).floatValue();
            }
            abstractBoat.setDeltaMovement(abstractBoat.getDeltaMovement().x, -0.04, abstractBoat.getDeltaMovement().z);
            return this.a.A.a(new Object[0]).floatValue();
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        
        
        if (this.a.C.a(new Object[0]).d(objectArray2)) {
            return -this.a.B.a(new Object[0]).floatValue();
        }
    
    
        
        
        if (this.a.E.a() == false) return -0.04f;
    
        n = PacketHelper4.l.player.tickCount % 4;
    
        
        if (n == 0) {
            abstractBoat.setDeltaMovement(abstractBoat.getDeltaMovement().x, 0.099, abstractBoat.getDeltaMovement().z);
            return 0.0;
        }
    
        abstractBoat.setDeltaMovement(abstractBoat.getDeltaMovement().x, -0.033, abstractBoat.getDeltaMovement().z);
        return 0.0;
    }

    private void i(Object[] objectArray) {
        ++this.b;
        PacketHelper4.l.player.connection.send((Packet)new ServerboundAcceptTeleportationPacket(this.b));
    }

    @Override
    public void c(Object[] objectArray) {
        block9: {
            Object object;
            long l;
            long l2;
            ModuleState10 moduleState10;
            long l3;
            block7: {
                block8: {
                    l3 = (Long)objectArray[0];
                    moduleState10 = (ModuleState10)objectArray[1];
                    long l4 = l3;
                    l2 = l4 ^ 0x2ADD00E1B33AL;
                    long l5 = l4 ^ 0x122811AC8320L;
                    l = l4 ^ 0xC277EB62FBAL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8279062390906979410L, (long)l3);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8330493704391665968L, (long)l3);
                    if (callSite == false) break block7;
                    if (object != false) break block8;
                
                    return;
                }
                
                if (l3 < 0L) break block9;
                object = this.a.F.a();
            
            }
            
            if (object == false) {
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l;
                objectArray3[0] = moduleState10;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8174306442148909664L, (long)l3);
            }
        
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = moduleState10;
            objectArray4[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-8071389761761995522L, (long)l3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void j(Object[] objectArray) {
        int n;
        long l;
        ModuleState10 moduleState10;
        block14: {
            boolean bl;
            CallSite callSite;
            long l2;
            block13: {
                moduleState10 = (ModuleState10)objectArray[0];
                l = (Long)objectArray[1];
                l2 = (l = f ^ l) ^ 0x1FB2EDFCDE3L;
                callSite = ZkmStringPool.a("r", (long)-5056346180765843070L, (long)l);
                
                bl = moduleState10.c instanceof ClientboundPlayerPositionPacket;
                if (callSite != false) break block13;
            
                {
                    if (!bl) return;
                }
                bl = PacketHelper4.l.player.isHandsBusy();
            }
            if (!bl) {
                return;
            }
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)moduleState10.c;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = clientboundPlayerPositionPacket;
            PacketHelper6.a(objectArray2);
            this.b = (int)ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-5080343186170435150L, (long)l);
            if (this.a.D.a() != false) return;
            Vec3 vec3 = new Vec3(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-4975214902231550119L, (long)l).position().x, ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-4975214902231550119L, (long)l).position().y, ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-4975214902231550119L, (long)l).position().z);
            
            n = this.c;
            if (l <= 0L || callSite != false) break block14;
        
            {
                if (n >= this.a.J.a(new Object[0])) return;
            }
            double d = vec3.distanceTo(PacketHelper4.l.player.position()) - 32.0;
            n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
        }
        
        if (n >= 0) return;
        moduleState10.a(new Object[0]);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void k(Object[] var1_1) {
        block35: {
            block33: {
                block34: {
                    block31: {
                        block32: {
                            block30: {
                                block29: {
                                    var2_2 = (Long)var1_1[0];
                                    var4_3 = (ModuleState10)var1_1[1];
                                    var2_2 = PacketHelper4.f ^ var2_2;
                                    var5_4 = ZkmStringPool.a("r", (long)2656765725602665066L, (long)var2_2);
                                    
                                    v0 = var4_3.c instanceof ClientboundMoveVehiclePacket;
                                    if (var5_4 == false) break block29;
                                
                                    {
                                        if (v0 == false) return;
                                    }
                                    v0 = PacketHelper4.l.player.isHandsBusy();
                                }
                                
                                v3 = var5_4;
                                if (var2_2 > 0L) {
                                    if (v3 == false) break block30;
                                    if (!v0) {
                                        return;
                                    }
                                }
                                ** GOTO lbl33
                            
                                v0 = this.a.F.a();
                            }
                            
                            if (var2_2 < 0L) break block31;
                            v3 = var5_4;
lbl33:
                            // 2 sources

                            if (v3 == false) break block31;
                        
                            {
                                if (!v0) break block32;
                                if (this.a.D.a() != false) return;
                            }
                            var4_3.a(new Object[0]);
                            return;
                        }
                        
                        v8 = this;
                        v9 /* !! */  = var5_4;
                        if (var2_2 < 0L) break block33;
                        if (v9 /* !! */  == false) break block34;
                        v0 = v8.a.I.a();
                    
                    }
                    
                    if (v0) {
                        this.e.set(true);
                        return;
                    }
                
                    v12 = this;
                }
                v8 = v12;
                v9 /* !! */  = (CallSite)(v12.c + 1);
            }
            v8.c = (int)v9 /* !! */ ;
            var6_5 = (ClientboundMoveVehiclePacket)var4_3.c;
            var7_6 = ZkmStringPool.a("\u00fd", (Object)var6_5, (long)2645399988686737855L, (long)var2_2);
            
            v13 = this.c;
            if (var2_2 < 0L || var5_4 == false) break block35;
        
            {
                if (v13 >= this.a.J.a(new Object[0])) return;
            }
            cfr_temp_0 = var7_6.distanceTo(PacketHelper4.l.player.getVehicle().position()) - 32.0;
            v13 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
        }
        
        if (v13 >= 0) return;
        var4_3.a(new Object[0]);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] var1_1) {
        block85: {
            block84: {
                block82: {
                    block83: {
                        block80: {
                            block81: {
                                block79: {
                                    block78: {
                                        block77: {
                                            block76: {
                                                var3_2 = (Long)var1_1[0];
                                                var2_3 = (ModuleState11)var1_1[1];
                                                v0 = var3_2;
                                                var5_4 = v0 ^ 86598093004394L;
                                                var7_5 = v0 ^ 105666285220326L;
                                                var9_6 = ZkmStringPool.a("r", (long)5898065315294505356L, (long)var3_2);
                                                
                                                v1 = new Object[1];
                                                v1[0] = var5_4;
                                                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)5849745966024199066L, (long)var3_2);
                                                if (var9_6 != false) break block76;
                                            
                                                {
                                                    if (v2 /* !! */  == false) return;
                                                }
                                                v2 /* !! */  = (CallSite)PacketHelper4.l.player.isHandsBusy();
                                            }
                                            
                                            v5 = var9_6;
                                            if (var3_2 >= 0L) {
                                                if (v5 != false) break block77;
                                            }
                                            ** GOTO lbl40
                                        
                                            {
                                                if (v2 /* !! */  == false) return;
                                            }
                                            v2 /* !! */  = (CallSite)this.d;
                                        }
                                        
                                        v5 = var9_6;
lbl40:
                                        // 2 sources

                                        if (var3_2 >= 0L) {
                                            if (v5 != false) break block78;
                                        }
                                        ** GOTO lbl54
                                    
                                        {
                                            if (v2 /* !! */  != false) return;
                                        }
                                        v2 /* !! */  = (CallSite)this.a.G.a();
                                    }
                                    
                                    v5 = var9_6;
lbl54:
                                    // 2 sources

                                    if (var3_2 >= 0L) {
                                        if (v5 != false) break block79;
                                        if (v2 /* !! */  == false) {
                                            return;
                                        }
                                    }
                                    ** GOTO lbl66
                                
                                    v2 /* !! */  = (CallSite)(var2_3.c instanceof ServerboundMoveVehiclePacket);
                                }
                                
                                v5 = var9_6;
lbl66:
                                // 2 sources

                                if (v5 != false) break block80;
                            
                                {
                                    if (v2 /* !! */  == false) break block81;
                                    v2 /* !! */  = (CallSite)this.e.get();
                                    v16 = var9_6;
                                    if (var3_2 <= 0L) ** GOTO lbl98
                                }
                                if (v16 != false || var3_2 <= 0L) break block80;
                                if (v2 /* !! */  == false) {
                                    v17 = new Object[1];
                                    v17[0] = var7_5;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)6015648076179431488L, (long)var3_2);
                                    if (var9_6 == false) return;
                                }
                            }
                            v2 /* !! */  = (CallSite)(var2_3.c instanceof ServerboundMovePlayerPacket.Rot);
                        }
                        
                        v16 = var9_6;
lbl98:
                        // 2 sources

                        if (v16 != false) break block82;
                    
                        {
                            if (v2 /* !! */  == false) break block83;
                            v2 /* !! */  = (CallSite)PacketHelper4.l.player.isHandsBusy();
                            v23 = var9_6;
                            if (var3_2 <= 0L) ** GOTO lbl127
                        }
                        if (v23 != false || var3_2 <= 0L) break block82;
                        if (v2 /* !! */  != false) {
                            var2_3.a(new Object[0]);
                            if (var9_6 == false) return;
                        }
                    }
                    v2 /* !! */  = (CallSite)(var2_3.c instanceof ServerboundPlayerInputPacket);
                }
                
                v23 = var9_6;
lbl127:
                // 2 sources

                if (var3_2 > 0L) {
                    if (v23 != false) break block84;
                }
                ** GOTO lbl142
            
                {
                    if (v2 /* !! */  == false) return;
                }
                v2 /* !! */  = (CallSite)this.a.H.a();
            }
            
            if (var3_2 < 0L) break block85;
            v23 = var9_6;
lbl142:
            // 2 sources

            if (v23 != false) break block85;
        
            {
                if (v2 /* !! */  != false) return;
            }
            v2 /* !! */  = (CallSite)(PacketHelper4.l.player.tickCount % 2);
        }
        
        if (v2 /* !! */  != false) return;
        var2_3.a(new Object[0]);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void l(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var2_2 = PacketHelper4.f ^ var2_2;
        var4_3 = ZkmStringPool.a("r", (long)8883539879561039356L, (long)var2_2);
        
        v0 = this.a.H.a();
    
        {
            if (!v0) ** GOTO lbl-1000
        }
        this.d = true;
        PacketHelper4.l.player.connection.send((Packet)ZkmStringPool.a("r", (Object)PacketHelper4.l.player.getVehicle(), (long)8806513230935983384L, (long)var2_2));
        this.d = false;
        PacketHelper4.l.gameMode.interact((Player)PacketHelper4.l.player, PacketHelper4.l.player.getVehicle(), new EntityHitResult(PacketHelper4.l.player.getVehicle()), InteractionHand.OFF_HAND);
        return;
lbl-1000:
        // 1 sources

        {
            if (PacketHelper4.l.player.tickCount % 2 != 0) return;
        }
        PacketHelper4.l.gameMode.interact((Player)PacketHelper4.l.player, PacketHelper4.l.player.getVehicle(), new EntityHitResult(PacketHelper4.l.player.getVehicle()), InteractionHand.OFF_HAND);
    }
}

