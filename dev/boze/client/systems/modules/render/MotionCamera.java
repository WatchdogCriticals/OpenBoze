/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.CameraType
 *  net.minecraft.client.Options
 *  net.minecraft.client.gui.screens.LevelLoadingScreen
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ClientboundRespawnPacket
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Relative
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.CameraType;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Relative;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class MotionCamera
extends Module {
    public static final MotionCamera x;
    private final ToggleOption y;
    private final ToggleOption z;
    private final SliderOption A;
    private final SliderOption B;
    private final SliderOption C;
    private final ToggleOption D;
    private final ToggleOption E;
    private final SliderOption F;
    private final SliderOption G;
    private final SliderOption H;
    private final ToggleOption I;
    private double J;
    private double K;
    private double L;
    private double M;
    private double N;
    private double O;
    private double P;
    private double Q;
    private double R;
    private boolean S;
    private boolean T;
    private CameraType U;
    private static final long V;
    private static final Map Y;
    private static final long Z;

    public MotionCamera() {
        long l;
        long l2 = l = V ^ 0x32B8243FB4A7L;
        long l3 = l2 ^ 0x409CA4E65306L;
        long l4 = l2 ^ 0x7461CB32905CL;
        long l5 = l2 ^ 0x253D23F7CA9L;
        super("MotionCamera", "Smoothly animates camera position to follow player movement", HudGraphMode.Render, l5);
        this.y = new ToggleOption("OnlyTP", false, "Only animate after a teleport, stop when camera catches up");
        this.z = new ToggleOption("ThirdPerson", true, "Apply motion effect in third person");
        this.A = new SliderOption("Speed", 0.3, 0.01, 1.0, 0.01, "Horizontal animation speed", l3, this.z);
        this.B = new SliderOption("VSpeed", 0.3, 0.01, 1.0, 0.01, "Vertical animation speed", l3, this.z);
        this.C = new SliderOption("Inertia", 0.0, 0.0, 0.99, 0.01, "Camera momentum, higher = more overshoot", l3, this.z);
        this.D = new ToggleOption("AutoF5", true, "Switch to third person on enable, revert on disable", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = V ^ 0x2AB8137F3860L;
                    CallSite callSite = ZkmStringPool.a("r", (long)3871938291657894375L, (long)l);
                    
                    bl = this.y.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.z);
        this.E = new ToggleOption("FirstPerson", false, "Apply motion effect in first person");
        this.F = new SliderOption("Speed", 0.6, 0.01, 1.0, 0.01, "Horizontal animation speed", l3, this.E);
        this.G = new SliderOption("VSpeed", 0.6, 0.01, 1.0, 0.01, "Vertical animation speed", l3, this.E);
        this.H = new SliderOption("Inertia", 0.0, 0.0, 0.99, 0.01, "Camera momentum, higher = more overshoot", l3, this.E);
        this.I = new ToggleOption("OnVehicles", false, "Apply motion camera when riding a vehicle");
        this.S = false;
        this.T = false;
        this.U = null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block64: {
            block65: {
                block62: {
                    block63: {
                        block61: {
                            block60: {
                                block59: {
                                    block58: {
                                        block57: {
                                            block56: {
                                                var2_2 = (Long)var1_1[0];
                                                var2_2 = MotionCamera.V ^ var2_2;
                                                var4_3 = ZkmStringPool.a("r", (long)-54486501898324827L, (long)var2_2);
                                                
                                                v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-63677571526830464L, (long)var2_2);
                                                if (var4_3 == false) return (boolean)v0 /* !! */ ;
                                                if (v0 /* !! */  == false) break block56;
                                                ** GOTO lbl13
                                            
                                            }
                                            v0 /* !! */  = (CallSite)false;
                                            return (boolean)v0 /* !! */ ;
                                        }
                                        
                                        v5 = MotionCamera.l.player;
                                        if (var2_2 <= 0L) break block58;
                                        if (v5 == null) {
                                            return false;
                                        }
                                    
                                        v5 = MotionCamera.l.player;
                                    }
                                    
                                    v8 = v5.portalProcess;
                                    if (var2_2 <= 0L) break block59;
                                    if (v8 == null) break block60;
                                    ** GOTO lbl48
                                
                                }
                                
                                v11 = v8.isInsidePortalThisTick();
                                v12 = var4_3;
                                if (var2_2 >= 0L) {
                                    if (v12 == false) break block61;
                                    if (v11) {
                                        return false;
                                    }
                                }
                                ** GOTO lbl72
                            
                            }
                            v11 = this.I.a();
                        }
                        
                        v12 = var4_3;
lbl72:
                        // 2 sources

                        if (v12 == false) break block62;
                        if (v11) break block63;
                        ** GOTO lbl78
                    
                    }
                    v11 = this.y.a();
                }
                
                v16 = var4_3;
lbl101:
                // 2 sources

                if (v16 == false) break block64;
                if (!v11) break block65;
                ** GOTO lbl107
            
            }
            v11 = MotionCamera.l.options.getCameraType().isFirstPerson();
        }
        
        v21 = var4_3;
lbl130:
        // 2 sources

        if (v21 == false) return v11;
        if (v11) {
            return this.E.a();
        }
    
        v11 = this.z.a();
        return v11;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            MotionCamera motionCamera;
            long l;
            long l2;
            block5: {
                l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0x7C9F08BB37L;
                l = l3 ^ 0x3C3D8A14F4D2L;
                this.T = false;
                this.U = null;
                this.S = false;
                this.P = 0.0;
                this.Q = 0.0;
                CallSite callSite = ZkmStringPool.a("r", (long)-301812366344149101L, (long)l2);
                
                this.R = 0.0;
                motionCamera = this;
                if (callSite != false) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    if (ZkmStringPool.a("\u00fd", (Object)motionCamera, (Object)objectArray2, (long)-465323542040748448L, (long)l2) == false) break block6;
                }
                motionCamera = this;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            ZkmStringPool.a("\u00fd", (Object)motionCamera, (Object)objectArray3, (long)-290841317516657899L, (long)l2);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean b(Object[] var1_1) {
        block22: {
            block23: {
                block20: {
                    block21: {
                        var2_2 = (Long)var1_1[0];
                        var4_3 = (var2_2 = MotionCamera.V ^ var2_2) ^ 46820869112123L;
                        var6_4 = ZkmStringPool.a("r", (long)5449138651694317572L, (long)var2_2);
                        
                        v0 = new Object[1];
                        v0[0] = var4_3;
                        v1 = ClientComponent80.a(v0);
                        if (var6_4 == false) break block20;
                    
                        if (v1) break block21;
                        return false;
                    }
                    
                    v1 = MotionCamera.l.gui.screen() instanceof LevelLoadingScreen;
                
                }
                
                if (var2_2 < 0L) return v1;
                if (v1) {
                    return false;
                }
            
                var7_5 = MotionCamera.l.player.chunkPosition();
                
                v6 = MotionCamera.l.level.getChunkSource().hasChunk(var7_5.x, var7_5.z);
                v7 = var6_4;
                if (var2_2 <= 0L) ** GOTO lbl53
                if (v7 == false) break block22;
            
                if (v6 != 0) break block23;
                return false;
            }
            v6 = MotionCamera.l.player.tickCount;
        }
        
        v7 = var6_4;
lbl53:
        // 2 sources

        if (var2_2 < 0L) ** GOTO lbl62
        if (v7 == false) return (boolean)v6;
    
        v7 = (int)MotionCamera.Z;
lbl62:
        // 2 sources

        if (v6 >= v7) return (boolean)1;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        Object object;
        block21: {
            block19: {
                MotionCamera motionCamera;
                block20: {
                    long l = (Long)objectArray[0];
                    l = V ^ l;
                    this.J = MotionCamera.l.player.getX();
                    CallSite callSite = ZkmStringPool.a("r", (long)322577997192957921L, (long)l);
                    
                    this.K = MotionCamera.l.player.getY() + (double)MotionCamera.l.player.getEyeHeight(MotionCamera.l.player.getPose());
                    this.L = MotionCamera.l.player.getZ();
                    this.M = this.J;
                    this.N = this.K;
                    this.O = this.L;
                    motionCamera = this;
                    if (callSite == false) break block19;
                
                    {
                        if (motionCamera.y.a().booleanValue()) break block20;
                        motionCamera = this;
                        object = callSite;
                        if (l <= 0L) break block21;
                        if (!object) break block19;
                    }
                    if (motionCamera.D.a().booleanValue()) {
                        Options options = MotionCamera.l.options;
                        if (options.getCameraType().isFirstPerson()) {
                            this.U = MotionCamera.l.options.getCameraType();
                            MotionCamera.l.options.setCameraType(CameraType.THIRD_PERSON_BACK);
                        }
                    }
                }
                motionCamera = this;
            }
            object = true;
        }
        motionCamera.T = object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        long l = V ^ 0x33AD81CB0842L;
        long l2 = l ^ 0x28CC25FECD98L;
        
        if (this.U == null) return;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (!ClientComponent80.a(objectArray)) return;
        }
        MotionCamera.l.options.setCameraType(this.U);
        this.U = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState10 var1_1) {
        block35: {
            block34: {
                block33: {
                    block32: {
                        var2_2 = MotionCamera.V ^ 115516291583188L;
                        var4_3 = var2_2 ^ 125817303812366L;
                        var6_4 = ZkmStringPool.a("r", (long)-8959240477775656911L, (long)var2_2);
                        
                        v0 = var1_1.c;
                    
                        {
                            if (!(v0 instanceof ClientboundRespawnPacket)) break block32;
                        }
                        this.T = false;
                        return;
                    }
                    var8_5 = var1_1.c;
                    
                    v3 = var8_5;
                
                    {
                        if (!(v3 instanceof ClientboundPlayerPositionPacket)) ** GOTO lbl30
                    }
                    var7_6 = (ClientboundPlayerPositionPacket)var8_5;
                    
                    break block33;
lbl30:
                    // 1 sources

                    return;
                
                }
                
                v7 = new Object[1];
                v7[0] = var4_3;
                v8 = ClientComponent80.a(v7);
            
                {
                    if (v8) break block34;
                }
                this.T = false;
                return;
            }
            if (!this.T) {
                return;
            }
            var8_5 = ZkmStringPool.a("\u00fd", (Object)var7_6, (long)-8958705319395455487L, (long)var2_2).position();
            var9_7 = ZkmStringPool.a("\u00fd", (Object)var7_6, (long)-9116708935587853083L, (long)var2_2);
            var10_8 = MotionCamera.l.player.getX();
            var12_9 = MotionCamera.l.player.getY();
            var14_10 = MotionCamera.l.player.getZ();
            
            v11 = var9_7.contains(Relative.X) != false ? var10_8 + var8_5.x : var8_5.x;
        
            var16_11 = v11;
            
            v13 = var9_7.contains(Relative.Y) != false ? var12_9 + var8_5.y : var8_5.y;
        
            var18_12 = v13;
            
            v15 = var9_7.contains(Relative.Z) != false ? var14_10 + var8_5.z : var8_5.z;
        
            var20_13 = v15;
            var22_14 = var18_12 + (double)MotionCamera.l.player.getEyeHeight(MotionCamera.l.player.getPose());
            var24_15 = var16_11 - this.J;
            var26_16 = var22_14 - this.K;
            var28_17 = var20_13 - this.L;
            var30_18 = var24_15 * var24_15 + var26_16 * var26_16 + var28_17 * var28_17;
            
            cfr_temp_0 = var30_18 - 25600.0;
            v17 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
        
            {
                if (v17 <= 0) break block35;
            }
            this.T = false;
            this.S = false;
            return;
        }
        
        v20 = this.y.a();
    
        if (v20) {
            this.S = true;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PlayerHelper2 var1_1) {
        block68: {
            block64: {
                block63: {
                    block67: {
                        block62: {
                            block66: {
                                block61: {
                                    block65: {
                                        block60: {
                                            block59: {
                                                v0 = var2_2 = MotionCamera.V ^ 32148208213683L;
                                                var4_3 = v0 ^ 118632420774800L;
                                                var6_4 = v0 ^ 96363334392949L;
                                                var8_5 = v0 ^ 80735372879187L;
                                                var10_6 = ZkmStringPool.a("r", (long)-3213084302846161100L, (long)var2_2);
                                                
                                                v1 = this.T;
                                            
                                                {
                                                    if (v1) break block59;
                                                    v5 = this;
                                                }
                                                v6 = new Object[1];
                                                v6[0] = var4_3;
                                                if (ZkmStringPool.a("\u00fd", (Object)v5, (Object)v6, (long)-3373832540844656953L, (long)var2_2) == false) return;
                                                v7 = new Object[1];
                                                v7[0] = var6_4;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-3219560514855267406L, (long)var2_2);
                                                return;
                                            }
                                            var11_7 = MotionCamera.l.player.getX();
                                            var13_8 = MotionCamera.l.player.getY() + (double)MotionCamera.l.player.getEyeHeight(MotionCamera.l.player.getPose());
                                            var15_9 = MotionCamera.l.player.getZ();
                                            
                                            v8 = MotionCamera.l.player.portalProcess;
                                        
                                            {
                                                if (v8 == null) break block60;
                                            }
                                            
                                            if (!MotionCamera.l.player.portalProcess.isInsidePortalThisTick()) break block60;
                                        
                                            v12 = true;
                                            break block65;
                                        }
                                        v12 = false;
                                    }
                                    var17_10 = v12;
                                    
                                    v13 = this.I.a();
                                
                                    {
                                        if (v13) break block61;
                                    }
                                    
                                    if (!MotionCamera.l.player.isPassenger()) break block61;
                                
                                    v17 = true;
                                    break block66;
                                }
                                v17 = false;
                            }
                            var18_11 = v17;
                            var19_12 = var11_7 - this.J;
                            var21_13 = var13_8 - this.K;
                            var23_14 = var15_9 - this.L;
                            
                            if (!(var19_12 * var19_12 + var21_13 * var21_13 + var23_14 * var23_14 > 25600.0)) break block62;
                        
                            v19 = true;
                            break block67;
                        }
                        v19 = false;
                    }
                    var25_15 = v19;
                    
                    
                    if (var17_10) ** GOTO lbl105
                
                
                    {
                        if (var18_11) ** GOTO lbl105
                    }
                    
                    
                    if (!var25_15) break block63;
                
lbl105:
                    // 3 sources

                    this.J = var11_7;
                    this.K = var13_8;
                    this.L = var15_9;
                    this.M = this.J;
                    this.N = this.K;
                    this.O = this.L;
                    this.P = 0.0;
                    this.Q = 0.0;
                    this.R = 0.0;
                    return;
                
                }
                this.M = this.J;
                this.N = this.K;
                this.O = this.L;
                var26_16 = MotionCamera.l.options.getCameraType().isFirstPerson();
                
                v25 = var26_16 != false ? this.F.a(new Object[0]) : this.A.a(new Object[0]);
            
                var27_17 = v25;
                
                v27 = var26_16 != false ? this.G.a(new Object[0]) : this.B.a(new Object[0]);
            
                var29_18 = v27;
                
                v29 = var26_16 != false ? this.H.a(new Object[0]) : this.C.a(new Object[0]);
            
                var31_19 = v29;
                
                v31 = var31_19;
                v32 = 0.001;
            
                {
                    if (!(v31 <= v32)) break block64;
                }
                v36 = new Object[4];
                v36[3] = var27_17;
                v36[2] = var11_7;
                v36[1] = var8_5;
                v36[0] = this.J;
                this.J = (double)ZkmStringPool.a("r", (Object)v36, (long)-3186050961557414857L, (long)var2_2);
                v37 = new Object[4];
                v37[3] = var29_18;
                v37[2] = var13_8;
                v37[1] = var8_5;
                v37[0] = this.K;
                this.K = (double)ZkmStringPool.a("r", (Object)v37, (long)-3186050961557414857L, (long)var2_2);
                v38 = new Object[4];
                v38[3] = var27_17;
                v38[2] = var15_9;
                v38[1] = var8_5;
                v38[0] = this.L;
                this.L = (double)ZkmStringPool.a("r", (Object)v38, (long)-3186050961557414857L, (long)var2_2);
                this.P = 0.0;
                this.Q = 0.0;
                this.R = 0.0;
                break block68;
            }
            var33_20 = 1.0 - var31_19;
            this.P = this.P * var31_19 + (var11_7 - this.J) * var27_17 * var33_20;
            this.Q = this.Q * var31_19 + (var13_8 - this.K) * var29_18 * var33_20;
            this.R = this.R * var31_19 + (var15_9 - this.L) * var27_17 * var33_20;
            this.J += this.P;
            this.K += this.Q;
            this.L += this.R;
        }
        
        v39 = this.y.a();
    
        {
            if (v39 == false) return;
        }
        
        if (this.S == false) return;
    
        var19_12 = this.J - var11_7;
        var21_13 = this.K - var13_8;
        var23_14 = this.L - var15_9;
        
        cfr_temp_0 = var19_12 * var19_12 + var21_13 * var21_13 + var23_14 * var23_14 - 0.01;
        v43 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
    
        
        if (v43 >= 0) return;
        this.S = false;
        this.J = var11_7;
        this.K = var13_8;
    
        this.L = var15_9;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static double a(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        block18: {
            double d4;
            double d5;
            double d6;
            block19: {
                double d7;
                CallSite callSite;
                double d8;
                long l;
                block17: {
                    double d9;
                    block15: {
                        block16: {
                            d6 = (Double)objectArray[0];
                            l = (Long)objectArray[1];
                            d8 = (Double)objectArray[2];
                            d5 = (Double)objectArray[3];
                            l = V ^ l;
                            callSite = ZkmStringPool.a("r", (long)9033121561168803527L, (long)l);
                            
                            double d10 = d5 - 1.0;
                            d9 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                            if (callSite == false) break block15;
                        
                            if (d9 < 0) break block16;
                            return d8;
                        }
                        
                        d7 = d5;
                        if (l <= 0L) break block17;
                        double d11 = d7 - 0.0;
                        d9 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                    
                    }
                    
                    if (d9 <= 0) {
                        return d6;
                    }
                
                    d7 = d8 - d6;
                }
                d4 = d7;
                
                d3 = Math.abs(d4);
                if (l < 0L) return d3;
                d2 = 0.001;
                if (callSite == false) break block18;
            
                if (!(d3 <= d2)) break block19;
                return d8;
            }
            d = d6;
            d2 = d4 * d5;
        }
        d3 = d + d2;
        return d3;
    }

    public double b(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        return Mth.lerp((double)f, (double)this.M, (double)this.J);
    }

    public double c(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        return Mth.lerp((double)f, (double)this.N, (double)this.K);
    }

    public double d(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        return Mth.lerp((double)f, (double)this.O, (double)this.L);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        V = 78257067854274L;
        Y = new HashMap(13);
        long l = V ^ 0x570C5749B80DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 4831283324872418311L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                Z = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new MotionCamera();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String b(byte[] byArray) {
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

