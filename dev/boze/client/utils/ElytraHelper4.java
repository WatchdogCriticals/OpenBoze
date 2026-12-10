/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CreativeControlMode;
import dev.boze.client.gui.components.ClientComponent66;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.state.BooleanState3;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ElytraHelper4
extends ClientComponent66 {
    private double c = 4.01389;

    public ElytraHelper4(ElytraFly elytraFly) {
        super(elytraFly);
    }

    @Override
    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.c = 4.01389;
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
        block34: {
            block35: {
                block36: {
                    block37: {
                        block32: {
                            block33: {
                                var2_2 = (ModuleState17)var1_1[0];
                                var3_3 = (Long)var1_1[1];
                                var5_4 = var3_3 ^ 122227776016224L;
                                var7_5 = ZkmStringPool.a("r", (long)-431337937908541595L, (long)var3_3);
                                
                                if (this.a.y.a() == CreativeControlMode.Packet) {
                                    return false;
                                }
                            
                                
                                if (var3_3 < 0L) return false;
                                if (ElytraHelper4.l.player.isFallFlying()) {
                                }
                                ** GOTO lbl105
                            
                                {
                                    if (var3_3 <= 0L) break block32;
                                    v4 = this;
                                    if (var7_5 == false) break block33;
                                    if (v4.a.y.a() != CreativeControlMode.ControlStrict) return false;
                                }
                                v4 = this;
                            }
                            v4.c += this.a.O.a(new Object[0]).doubleValue();
                        }
                        var8_6 = Math.sin(-Math.toRadians(ElytraHelper4.l.player.getYRot())) * this.c;
                        var10_7 = Math.cos(Math.toRadians(ElytraHelper4.l.player.getYRot())) * this.c;
                        
                        v5 /* !! */  = var7_5;
                        if (var3_3 > 0L) {
                            if (!v5 /* !! */ ) break block34;
                            if (!this.a.B.a().booleanValue()) break block35;
                        }
                        ** GOTO lbl103
                    
                        var12_8 = ElytraHelper4.l.player.getBoundingBox().move(var8_6 * this.a.C.a(new Object[0]), 0.0, var10_7 * this.a.C.a(new Object[0]));
                        v7 = new Object[2];
                        v7[1] = var12_8;
                        v7[0] = var5_4;
                        var13_9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-353332222296531390L, (long)var3_3);
                        
                        v8 /* !! */  = var13_9;
                        v9 = var7_5;
                        if (var3_3 > 0L) {
                            if (v9 == false) break block36;
                            if (v8 /* !! */  != false) break block37;
                        }
                        ** GOTO lbl87
                    
                        for (VoxelShape var15_11 : ElytraHelper4.l.level.getBlockCollisions((Entity)ElytraHelper4.l.player, var12_8)) {
                            block38: {
                                
                                v8 /* !! */  = (CallSite)var15_11.isEmpty();
                                v9 = var7_5;
                                if (var3_3 < 0L) ** GOTO lbl87
                                if (var3_3 > 0L) {
                                    if (v9 == false) break block36;
                                }
                                ** GOTO lbl76
                            
                                {
                                    v13 = var7_5;
lbl76:
                                    // 2 sources

                                    if (v13 == false) break block38;
                                }
                                if (v8 /* !! */  != false && var3_3 > 0L) continue;
                                v14 = true;
                            }
                            var13_9 = v14;
                            break;
                        }
                    }
                    v8 /* !! */  = var13_9;
                }
                
                v9 = var7_5;
lbl87:
                // 3 sources

                if (v9 == false) return (boolean)v8 /* !! */ ;
            
                {
                    if (v8 /* !! */  == false) break block35;
                }
                var2_2.e = Vec3.ZERO;
                v8 /* !! */  = (CallSite)true;
                return (boolean)v8 /* !! */ ;
            }
            var2_2.e = new Vec3(var8_6, 0.0, var10_7);
        }
        
        v5 /* !! */  = var7_5;
lbl103:
        // 2 sources

        if (var3_3 <= 0L) return v5 /* !! */ ;
        if (v5 /* !! */  != false) return false;
lbl105:
        // 2 sources

        this.c = 4.01389;
        return false;
    
    }

    @Override
    public boolean b(Object[] objectArray) {
        ModuleState20 moduleState20 = (ModuleState20)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x7C793D41AD5L;
        
        if (this.a.y.a() == CreativeControlMode.ControlStrict) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = new BooleanState3(moduleState20.g, -2.0f, true);
            moduleState20.c(objectArray2);
        }
    
        return false;
    }

    @Override
    public void h(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.c = 4.01389;
    }
}

