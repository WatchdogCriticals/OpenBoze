/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.SectionPos
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.level.block.WebBlock
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement.speed;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent64;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.systems.modules.movement.Speed;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.SectionPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.phys.Vec3;

public class SpeedHelper4
extends ClientComponent64 {
    private static final long b;

    public SpeedHelper4(Speed speed) {
        super(speed);
    }

    @Override
    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x3EF1CED5EA3BL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.a;
        objectArray2[0] = l2;
        ModuleHelper5.b(objectArray2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] var1_1) {
        block82: {
            block83: {
                block84: {
                    block85: {
                        block81: {
                            block86: {
                                block80: {
                                    block78: {
                                        block79: {
                                            block77: {
                                                block75: {
                                                    block76: {
                                                        block71: {
                                                            block72: {
                                                                block74: {
                                                                    block73: {
                                                                        block69: {
                                                                            block70: {
                                                                                block68: {
                                                                                    var4_2 = (ModuleState17)var1_1[0];
                                                                                    var2_3 = (Long)var1_1[1];
                                                                                    v0 = var2_3;
                                                                                    var5_4 = v0 ^ 91784324726851L;
                                                                                    var7_5 = v0 ^ 115606407472233L;
                                                                                    var9_6 = v0 ^ 4161622590878L;
                                                                                    var11_7 = ZkmStringPool.a("r", (long)3374861486858153167L, (long)var2_3);
                                                                                    
                                                                                    v1 /* !! */  = var4_2.f;
                                                                                    if (var11_7 != null) break block68;
                                                                                    if (v1 /* !! */ ) {
                                                                                        return;
                                                                                    }
                                                                                
                                                                                    v1 /* !! */  = this.a.D.a();
                                                                                }
                                                                                
                                                                                if (var11_7 != null) break block69;
                                                                                if (v1 /* !! */ ) break block70;
                                                                                ** GOTO lbl27
                                                                            
                                                                            }
                                                                            v1 /* !! */  = this.a.E.a();
                                                                        }
                                                                        
                                                                        v4 = var11_7;
lbl46:
                                                                        // 2 sources

                                                                        if (v4 != null) break block71;
                                                                        if (v1 /* !! */ ) break block72;
                                                                        ** GOTO lbl52
                                                                    
                                                                    }
                                                                    
                                                                    v8 = var11_7;
lbl74:
                                                                    // 2 sources

                                                                    if (var2_3 <= 0L) ** GOTO lbl88
                                                                    if (v8 != null) break block74;
                                                                    if (v1 /* !! */  != false) return;
                                                                    ** GOTO lbl81
                                                                
                                                                }
                                                                
                                                                v8 = var11_7;
lbl88:
                                                                // 2 sources

                                                                if (var2_3 >= 0L) {
                                                                    if (v8 != null) break block71;
                                                                    if (v1 /* !! */ ) {
                                                                        return;
                                                                    }
                                                                }
                                                                ** GOTO lbl101
                                                            
                                                            }
                                                            v1 /* !! */  = this.a.F.a();
                                                        }
                                                        
                                                        v8 = var11_7;
lbl101:
                                                        // 2 sources

                                                        if (v8 != null) break block75;
                                                        if (v1 /* !! */ ) break block76;
                                                        ** GOTO lbl107
                                                    
                                                    }
                                                    
                                                    v19 = this;
                                                    if (var11_7 != null) break block77;
                                                    v20 = new Object[1];
                                                    v20[0] = var5_4;
                                                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v19, (Object)v20, (long)3321371412876038092L, (long)var2_3);
                                                
                                                }
                                                if (v1 /* !! */ ) {
                                                    return;
                                                }
                                                v19 = this;
                                            }
                                            v22 = new Object[2];
                                            v22[1] = (double)(v19.a.A.a(new Object[0]).floatValue() * 10.0f);
                                            v22[0] = var9_6;
                                            var12_8 = ClientComponent94.c(v22);
                                            var13_9 = var12_8.x();
                                            var15_10 = var4_2.e.y;
                                            var17_11 = var12_8.z();
                                            
                                            v23 = SpeedHelper4.l.player.hasEffect(MobEffects.SPEED);
                                            v24 = var11_7;
                                            if (var2_3 >= 0L) {
                                                if (v24 != null) break block78;
                                                if (v23 == 0) break block79;
                                            }
                                            ** GOTO lbl167
                                        
                                            var19_12 = (double)(SpeedHelper4.l.player.getEffect(MobEffects.SPEED).getAmplifier() + 1) * 0.205;
                                            var13_9 += var13_9 * var19_12;
                                            var17_11 += var17_11 * var19_12;
                                        }
                                        v23 = this.a.J.a().booleanValue();
                                    }
                                    
                                    v24 = var11_7;
lbl167:
                                    // 2 sources

                                    if (v24 != null) break block80;
                                    if (v23 == 0) break block81;
                                    ** GOTO lbl173
                                
                                }
                                var19_13 = v23;
                                v28 = SpeedHelper4.l.player;
                                if (var2_3 <= 0L) break block84;
                                var20_15 = SectionPos.posToSectionCoord((double)(v28.getZ() + var17_11 * (double)this.a.K.a(new Object[0]).intValue()));
                                v29 = SpeedHelper4.l;
                                if (var11_7 != null) break block85;
                                var21_16 = v29.level.getChunkSource().hasChunk(var19_13, var20_15);
                                if (var2_3 <= 0L) break block86;
                                if (var21_16) break block81;
                                var13_9 = 0.0;
                            }
                            var17_11 = 0.0;
                        }
                        v29 = SpeedHelper4.l;
                    }
                    v28 = v29.player;
                }
                var19_14 = v28.getDeltaMovement();
                
                cfr_temp_0 = this.a.I.a(new Object[0]) - 1.0;
                v30 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                if (var11_7 != null) break block82;
                if (v30 >= 0) break block83;
                ** GOTO lbl205
            
                var13_9 = var19_14.x + (var13_9 - var19_14.x) * this.a.I.a(new Object[0]);
                var17_11 = var19_14.z + (var17_11 - var19_14.z) * this.a.I.a(new Object[0]);
            }
            var4_2.e = new Vec3(var13_9, var15_10, var17_11);
            var4_2.f = true;
            cfr_temp_2 = this.a.I.a(new Object[0]) - 1.0;
            v30 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
        }
        
        if (v30 >= 0) return;
        SpeedHelper4.l.player.setDeltaMovement(var4_2.e);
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
        var3_2 = (Long)var1_1[0];
        var2_3 = (ModuleState20)var1_1[1];
        v0 = var3_2;
        var5_4 = v0 ^ 43252727918048L;
        var7_5 = v0 ^ 60655324019312L;
        var9_6 = v0 ^ 91696793158030L;
        var11_7 = ZkmStringPool.a("r", (long)8323387219902984600L, (long)var3_2);
        
        v1 = new Object[1];
        v1[0] = var7_5;
        v2 = ClientComponent94.m(v1);
    
        {
            if (v2) ** GOTO lbl-1000
        }
        SpeedHelper4.l.player.setDeltaMovement(0.0, SpeedHelper4.l.player.getDeltaMovement().y, 0.0);
        v7 = new Object[2];
        v7[1] = this.a;
        v7[0] = var5_4;
        ModuleHelper5.b(v7);
        return;
lbl-1000:
        // 1 sources

        {
            v8 = this.a.B.a();
        }
        
        if (v8) {
            v9 = new Object[4];
            v9[3] = var9_6;
            v9[2] = this.a.C.a(new Object[0]) + 5.0E-4;
            v9[1] = (int)SpeedHelper4.b;
            v9[0] = this.a;
            ModuleHelper5.a(v9);
            return;
        }
    
        v12 = new Object[2];
        v12[1] = this.a;
        v12[0] = var5_4;
        ModuleHelper5.b(v12);
    }

    @Override
    public void e(Object[] objectArray) {
        ModuleState10 moduleState10 = (ModuleState10)objectArray[0];
    }

    @Override
    public void g(Object[] objectArray) {
        BooleanState2 booleanState2 = (BooleanState2)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    @Override
    public void f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        ModuleState15 moduleState15 = (ModuleState15)objectArray[1];
    }

    @Override
    public void h(Object[] objectArray) {
        BooleanState booleanState = (BooleanState)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = 0x384A14A46136L ^ 0x5655DEF63DABL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 1442178088032491116L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

