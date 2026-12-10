/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SpeedControlMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.mixininterfaces.IVec3d;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.EntityHelper4;
import dev.boze.client.utils.EntityHelper8;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class RidingTweaks
extends Module {
    public static final RidingTweaks x;
    private final ModeOption y;
    private final ToggleOption z;
    private final SliderOption A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ToggleOption D;
    private static final long E;
    private static final Map H;

    public RidingTweaks() {
        long l = E ^ 0x76A6ED116BF1L;
        long l2 = l ^ 0x76B6AEC7D408L;
        super("RidingTweaks", "Tweaks for riding entities", HudGraphMode.Movement, l2);
        this.y = new ModeOption("Mode", SpeedControlMode.Both, "Mode for RidingTweaks\n - Speed: Entity speed modifications\n - Control: Control unsaddled entities\n - Both: Both speed and control\n");
        this.z = new ToggleOption("Boats", false, "Apply Speed to Boats", () -> {
            SpeedControlMode speedControlMode;
            Enum enum_;
            long l;
            block7: {
                l = E ^ 0x2A70B2BEEE92L;
                CallSite callSite = ZkmStringPool.a("r", (long)-7581284580107355847L, (long)l);
                
                enum_ = this.y.a();
                speedControlMode = SpeedControlMode.Speed;
                if (callSite == null) break block7;
            
                {
                    if (enum_ == speedControlMode) return true;
                }
                enum_ = this.y.a();
                speedControlMode = SpeedControlMode.Both;
            }
            
            if (enum_ != speedControlMode) return false;
            return true;
        
        });
        this.A = new SliderOption("Speed", 1.0, 0.1, 10.0, 0.1, "Speed", () -> {
            SpeedControlMode speedControlMode;
            Enum enum_;
            long l;
            block7: {
                l = E ^ 0x5BFCCD5DDC35L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6598146897168381026L, (long)l);
                
                enum_ = this.y.a();
                speedControlMode = SpeedControlMode.Speed;
                if (callSite == null) break block7;
            
                {
                    if (enum_ == speedControlMode) return true;
                }
                enum_ = this.y.a();
                speedControlMode = SpeedControlMode.Both;
            }
            
            if (enum_ != speedControlMode) return false;
            return true;
        
        });
        this.B = new ToggleOption("FastFall", false, "Go down faster", () -> {
            SpeedControlMode speedControlMode;
            Enum enum_;
            long l;
            block7: {
                l = E ^ 0x381EB7DA7642L;
                CallSite callSite = ZkmStringPool.a("r", (long)1016071586453217769L, (long)l);
                
                enum_ = this.y.a();
                speedControlMode = SpeedControlMode.Speed;
                if (callSite == null) break block7;
            
                {
                    if (enum_ == speedControlMode) return true;
                }
                enum_ = this.y.a();
                speedControlMode = SpeedControlMode.Both;
            }
            
            if (enum_ != speedControlMode) return false;
            return true;
        
        });
        this.C = new ToggleOption("NCPStrict", true, "NCPStrict", () -> {
            SpeedControlMode speedControlMode;
            Enum enum_;
            long l;
            block7: {
                l = E ^ 0x3E0EAFF570E2L;
                CallSite callSite = ZkmStringPool.a("r", (long)628755352305166153L, (long)l);
                
                enum_ = this.y.a();
                speedControlMode = SpeedControlMode.Speed;
                if (callSite == null) break block7;
            
                {
                    if (enum_ == speedControlMode) return true;
                }
                enum_ = this.y.a();
                speedControlMode = SpeedControlMode.Both;
            }
            
            if (enum_ != speedControlMode) return false;
            return true;
        
        });
        this.D = new ToggleOption("InWater", false, "Speed in water", () -> {
            SpeedControlMode speedControlMode;
            Enum enum_;
            long l;
            block7: {
                l = E ^ 0x401B9E4D855FL;
                CallSite callSite = ZkmStringPool.a("r", (long)-214844862757956876L, (long)l);
                
                enum_ = this.y.a();
                speedControlMode = SpeedControlMode.Speed;
                if (callSite == null) break block7;
            
                {
                    if (enum_ == speedControlMode) return true;
                }
                enum_ = this.y.a();
                speedControlMode = SpeedControlMode.Both;
            }
            
            if (enum_ != speedControlMode) return false;
            return true;
        
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        SpeedControlMode speedControlMode;
        Enum enum_;
        long l;
        block13: {
            RidingTweaks ridingTweaks;
            CallSite callSite;
            block12: {
                l = (Long)objectArray[0];
                l = E ^ l;
                callSite = ZkmStringPool.a("r", (long)123994086013300296L, (long)l);
                
                ridingTweaks = this;
                if (callSite == null) break block12;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)ridingTweaks, (Object)new Object[0], (long)92858856352262356L, (long)l) == false) return false;
                }
                ridingTweaks = this;
            }
            
            enum_ = ridingTweaks.y.a();
            speedControlMode = SpeedControlMode.Control;
            if (l < 0L || callSite == null) break block13;
        
            {
                if (enum_ == speedControlMode) return true;
            }
            enum_ = this.y.a();
            speedControlMode = SpeedControlMode.Both;
        }
        
        if (enum_ != speedControlMode) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(EntityHelper8 var1_1) {
        block45: {
            block44: {
                block43: {
                    block42: {
                        block40: {
                            block41: {
                                block39: {
                                    block38: {
                                        block37: {
                                            v0 = var2_2 = RidingTweaks.E ^ 36295937831976L;
                                            var4_3 = v0 ^ 11651702621701L;
                                            var6_4 = v0 ^ 122992933480240L;
                                            var8_5 = ZkmStringPool.a("r", (long)5508982773383701379L, (long)var2_2);
                                            
                                            v1 = new Object[1];
                                            v1[0] = var4_3;
                                            if (ClientComponent80.a(v1) == false) return;
                                        
                                            {
                                                if (var1_1.b.getControllingPassenger() == RidingTweaks.l.player) break block37;
                                                return;
                                            }
                                        }
                                        
                                        v4 = this.y.a();
                                        v5 = SpeedControlMode.Speed;
                                        if (var8_5 == null) break block38;
                                    
                                        {
                                            if (v4 == v5) break block39;
                                        }
                                        v4 = this.y.a();
                                        v5 = SpeedControlMode.Both;
                                    }
                                    if (v4 != v5) {
                                        return;
                                    }
                                }
                                var9_6 = var1_1.b;
                                
                                v8 = this.C.a();
                                if (var8_5 == null) break block40;
                            
                                {
                                    if (!v8) break block41;
                                    ** if (var9_6.onGround()) goto lbl53
                                }
lbl52:
                                // 1 sources

                                return;
                            }
                            
                            v8 = this.D.a();
                        
                        }
                        
                        if (v8) break block42;
                    
                        {
                            if (!var9_6.isInWater()) break block42;
                            return;
                        }
                    }
                    v15 = new Object[2];
                    v15[1] = this.A.a(new Object[0]) * 10.0;
                    v15[0] = var6_4;
                    var10_7 = ClientComponent94.c(v15);
                    
                    v16 = (IVec3d)var1_1.c;
                    v17 = var10_7.x;
                    v18 = this.B.a().booleanValue();
                    if (var8_5 == null) break block43;
                
                    {
                        if (v18 == 0) break block44;
                        cfr_temp_0 = var1_1.c.y - 0.0;
                        v18 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    }
                }
                
                if (v18 >= 0) break block44;
                v22 = -3.0;
                break block45;
            
            }
            v22 = var1_1.c.y;
        }
        v16.set(v17, v22, var10_7.z);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(EntityHelper4 var1_1) {
        block51: {
            block50: {
                block49: {
                    block48: {
                        block46: {
                            block47: {
                                block45: {
                                    block44: {
                                        block43: {
                                            block42: {
                                                v0 = var2_2 = RidingTweaks.E ^ 55242973842148L;
                                                var4_3 = v0 ^ 28193511094473L;
                                                var6_4 = v0 ^ 137301677185532L;
                                                var8_5 = ZkmStringPool.a("r", (long)8268544704193633615L, (long)var2_2);
                                                
                                                v1 = new Object[1];
                                                v1[0] = var4_3;
                                                v2 = ClientComponent80.a(v1);
                                                if (var8_5 == null) break block42;
                                            
                                                {
                                                    if (v2 == false) return;
                                                }
                                                v2 = this.z.a();
                                            }
                                            
                                            if (v2 == false) return;
                                        
                                            {
                                                if (var1_1.b.getControllingPassenger() == RidingTweaks.l.player) break block43;
                                                return;
                                            }
                                        }
                                        
                                        v7 = this.y.a();
                                        v8 = SpeedControlMode.Speed;
                                        if (var8_5 == null) break block44;
                                    
                                        {
                                            if (v7 == v8) break block45;
                                        }
                                        v7 = this.y.a();
                                        v8 = SpeedControlMode.Both;
                                    }
                                    if (v7 != v8) {
                                        return;
                                    }
                                }
                                var9_6 = var1_1.b;
                                
                                v11 = this.C.a();
                                if (var8_5 == null) break block46;
                            
                                {
                                    if (!v11) break block47;
                                    ** if (var9_6.onGround()) goto lbl65
                                }
lbl64:
                                // 1 sources

                                return;
                            }
                            
                            v11 = this.D.a();
                        
                        }
                        
                        if (v11) break block48;
                    
                        {
                            if (!var9_6.isInWater()) break block48;
                            return;
                        }
                    }
                    v18 = new Object[2];
                    v18[1] = this.A.a(new Object[0]) * 10.0;
                    v18[0] = var6_4;
                    var10_7 = ClientComponent94.c(v18);
                    
                    v19 = (IVec3d)var1_1.c;
                    v20 = var10_7.x;
                    v21 = this.B.a().booleanValue();
                    if (var8_5 == null) break block49;
                
                    {
                        if (v21 == 0) break block50;
                        cfr_temp_0 = var1_1.c.y - 0.0;
                        v21 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    }
                }
                
                if (v21 >= 0) break block50;
                v25 = -3.0;
                break block51;
            
            }
            v25 = var1_1.c.y;
        }
        v19.set(v20, v25, var10_7.z);
    }

    static {
        E = 131765594062389L;
        H = new HashMap(13);
        x = new RidingTweaks();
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

