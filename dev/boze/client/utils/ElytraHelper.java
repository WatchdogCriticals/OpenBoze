/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.joml.Vector3d
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CreativeControlMode;
import dev.boze.client.gui.components.ClientComponent66;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.state.ModuleState17;
import java.lang.invoke.CallSite;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3d;

public class ElytraHelper
extends ClientComponent66 {
    public ElytraHelper(ElytraFly elytraFly) {
        super(elytraFly);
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
        block86: {
            block87: {
                block82: {
                    block83: {
                        block84: {
                            block79: {
                                block81: {
                                    block80: {
                                        block89: {
                                            block88: {
                                                block78: {
                                                    block76: {
                                                        block77: {
                                                            var2_2 = (ModuleState17)var1_1[0];
                                                            var3_3 = (Long)var1_1[1];
                                                            v0 = var3_3;
                                                            var5_4 = v0 ^ 122227776016224L;
                                                            var7_5 = v0 ^ 92351318363037L;
                                                            var9_6 = ZkmStringPool.a("r", (long)-567875657798756960L, (long)var3_3);
                                                            
                                                            v1 = this.a;
                                                            if (var9_6 != false) break block76;
                                                        
                                                            {
                                                                if (v1.y.a() != CreativeControlMode.Packet) break block77;
                                                                return false;
                                                            }
                                                        }
                                                        v1 = this.a;
                                                    }
                                                    
                                                    v4 = ElytraFly.l.player.isFallFlying();
                                                    if (var9_6 != false) return v4;
                                                
                                                    {
                                                        if (v4 == false) return false;
                                                        if (this.a.y.a() == CreativeControlMode.ControlStrict) return false;
                                                    }
                                                    if (this.a.y.a() == CreativeControlMode.ControlRocket) return false;
                                                    var10_7 = new Vector3d(ElytraHelper.l.player.getDeltaMovement().x, ElytraHelper.l.player.getDeltaMovement().y, ElytraHelper.l.player.getDeltaMovement().z);
                                                    var11_8 = ElytraHelper.l.player.getLookAngle();
                                                    var12_9 = Math.sqrt(var11_8.x * var11_8.x + var11_8.z * var11_8.z);
                                                    var14_10 = ElytraHelper.l.player.getDeltaMovement().horizontalDistance();
                                                    v9 = new Object[2];
                                                    v9[1] = var7_5;
                                                    v9[0] = (double)this.a.E.a(new Object[0]);
                                                    var16_11 = ClientComponent94.a(v9);
                                                    
                                                    v10 = var9_6;
                                                    if (var3_3 >= 0L) {
                                                        if (v10 != false) break block78;
                                                    }
                                                    ** GOTO lbl69
                                                
                                                    {
                                                        if (!ElytraHelper.l.options.keyShift.isDown()) ** GOTO lbl-1000
                                                    }
                                                    var10_7.set(var16_11.x, -this.a.G.a(new Object[0]).doubleValue(), var16_11.z);
                                                }
                                                
                                                if (var3_3 < 0L) break block79;
                                                v10 = var9_6;
lbl69:
                                                // 2 sources

                                                if (v10 == false) break block79;
                                            
lbl-1000:
                                                // 2 sources

                                                {
                                                    v19 = this.a.y.a();
                                                    v20 = CreativeControlMode.Control;
                                                    if (var3_3 <= 0L || var3_3 <= 0L) break block80;
                                                    if (v19 != v20) ** GOTO lbl118
                                                }
                                                v21 = ElytraHelper.l.options.keyJump.isDown();
                                                if (var3_3 <= 0L) break block88;
                                                if (v21 == 0) ** GOTO lbl118
                                                v22 = var14_10;
                                                if (var3_3 <= 0L) break block89;
                                                cfr_temp_0 = v22 - 1.0;
                                                v21 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                            }
                                            
                                            if (v21 > 0) {
                                                v23 = var14_10 * 0.01325;
                                                v24 = this.a.F.a(new Object[0]);
                                            }
                                            ** GOTO lbl118
                                        
                                            v22 = v23 * v24;
                                        }
                                        var17_12 = v22;
                                        
                                        var10_7.y += var17_12 * 3.2;
                                        var10_7.x -= var11_8.x * var17_12 / var12_9;
                                        var10_7.z -= var11_8.z * var17_12 / var12_9;
                                        if (var3_3 > 0L) {
                                            // empty if block
                                        }
                                        break block79;
lbl118:
                                        // 3 sources

                                        v19 = this.a.y.a();
                                        v20 = CreativeControlMode.Creative;
                                    
                                    }
                                    
                                    if (v19 != v20) break block81;
                                
                                    {
                                        if (!ElytraHelper.l.options.keyJump.isDown()) break block81;
                                    }
                                    var10_7.set(var16_11.x, this.a.F.a(new Object[0]).doubleValue(), var16_11.z);
                                    if (var3_3 > 0L) {
                                        // empty if block
                                    }
                                    break block79;
                                }
                                var10_7.set(var16_11.x, -3.0E-14, var16_11.z);
                            }
                            
                            if (!this.a.B.a().booleanValue()) break block82;
                        
                            var17_13 = ElytraHelper.l.player.getBoundingBox().move(var10_7.x * this.a.C.a(new Object[0]), var10_7.y * this.a.C.a(new Object[0]), var10_7.z * this.a.C.a(new Object[0]));
                            v31 = new Object[2];
                            v31[1] = var17_13;
                            v31[0] = var5_4;
                            var18_15 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v31, (long)-353332222296531390L, (long)var3_3);
                            
                            v32 /* !! */  = var18_15;
                            v33 = var9_6;
                            if (var3_3 > 0L) {
                                if (v33 != false) break block83;
                                if (v32 /* !! */  != false) break block84;
                            }
                            ** GOTO lbl192
                        
                            for (VoxelShape var20_17 : ElytraHelper.l.level.getBlockCollisions((Entity)ElytraHelper.l.player, var17_13)) {
                                block85: {
                                    
                                    v32 /* !! */  = (CallSite)var20_17.isEmpty();
                                    v33 = var9_6;
                                    if (var3_3 <= 0L) ** GOTO lbl192
                                    if (var3_3 >= 0L) {
                                        if (v33 != false) break block83;
                                    }
                                    ** GOTO lbl181
                                
                                    {
                                        v37 = var9_6;
lbl181:
                                        // 2 sources

                                        if (v37 != false) break block85;
                                    }
                                    if (v32 /* !! */  != false && var3_3 >= 0L) continue;
                                    v38 = true;
                                }
                                var18_15 = v38;
                                break;
                            }
                        }
                        v32 /* !! */  = var18_15;
                    }
                    
                    v33 = var9_6;
lbl192:
                    // 3 sources

                    if (v33 != false) return (boolean)v32 /* !! */ ;
                
                    {
                        if (v32 /* !! */  == false) break block82;
                    }
                    var2_2.f = true;
                    var2_2.e = Vec3.ZERO;
                    v32 /* !! */  = (CallSite)true;
                    return (boolean)v32 /* !! */ ;
                }
                if (this.a.y.a() != CreativeControlMode.Control) break block87;
                var17_14 = ElytraHelper.l.player.getDeltaMovement();
                
                v41 /* !! */  = var9_6;
                if (var3_3 >= 0L) {
                    if (v41 /* !! */  != false) break block86;
                }
                ** GOTO lbl220
            
                {
                    cfr_temp_1 = var17_14.subtract(var10_7.x, var10_7.y, var10_7.z).length() - 0.5;
                    v41 /* !! */  = (CallSite)(cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1));
lbl220:
                    // 2 sources

                    if (v41 /* !! */  <= 0) break block87;
                }
                var10_7.set(var17_14.x + (var10_7.x - var17_14.x) * this.a.K.a(new Object[0]), var17_14.y + (var10_7.y - var17_14.y) * this.a.K.a(new Object[0]), var17_14.z + (var10_7.z - var17_14.z) * this.a.K.a(new Object[0]));
            }
            ElytraHelper.l.player.setDeltaMovement(new Vec3(var10_7.x, var10_7.y, var10_7.z));
            var2_2.f = true;
        }
        var2_2.e = ElytraHelper.l.player.getDeltaMovement();
        return false;
    }
}

