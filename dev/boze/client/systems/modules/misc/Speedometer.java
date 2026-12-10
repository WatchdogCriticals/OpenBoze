/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.PlayerHelper2;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.phys.Vec3;

public class Speedometer
extends Scale {
    private final ToggleOption K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ClientColorBindingImpl N;
    private final ClientColorBindingImpl O;
    private final ClientColorBindingImpl P;
    private final ToggleOption Q;
    private final ToggleOption R;
    public static final Speedometer S;
    private double T;
    private double[] U;
    private int V;
    private Vec3 W;
    private static final long X;
    private static final Map ab;

    public Speedometer() {
        long l;
        long l2 = l = X ^ 0x7541C37F0B3AL;
        long l3 = l2 ^ 0x70E77A448BADL;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x4867D4DE1CEFL;
        long l5 = l2 ^ 0x8AD64F39FCCL;
        super((short)n, n2, n3, "Speedometer", "Shows your current speed", 40.0, 40.0);
        this.K = new ToggleOption("ShowPrefix", false, "Show prefix (Speed)");
        this.L = new ToggleOption("BPS", false, "Show speed in bp/s");
        this.M = new ToggleOption("Custom", false, "Use custom theme settings");
        this.N = new ClientColorBindingImpl(l4, "Prefix", ISO88591CryptoHelper3.O, "Prefix color", (OptionBase)this.M);
        this.O = new ClientColorBindingImpl(l4, "Number", ISO88591CryptoHelper3.a, "Number color", (OptionBase)this.M);
        this.P = new ClientColorBindingImpl(l4, "Suffix", ISO88591CryptoHelper3.j, "Suffix color", (OptionBase)this.M);
        this.Q = new ToggleOption("Shadow", false, l5, "Text shadow", (OptionBase)this.M);
        this.R = new ToggleOption("FlipOrder", false, l5, "Flip prefix and suffix order", (OptionBase)this.M);
        this.T = 0.0;
        this.U = new double[30];
        this.V = 0;
        this.W = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper2 playerHelper2) {
        block13: {
            Speedometer speedometer;
            long l;
            block12: {
                Vec3 vec3;
                l = X ^ 0x3B87518CEC30L;
                CallSite callSite = ZkmStringPool.a("r", (long)7466462391789813147L, (long)l);
                
                vec3 = this.W;
            
                {
                    if (vec3 != null) break block12;
                }
                this.W = new Vec3(Speedometer.l.player.getX(), 0.0, Speedometer.l.player.getZ());
                return;
            }
            Vec3 vec3 = new Vec3(Speedometer.l.player.getX(), 0.0, Speedometer.l.player.getZ());
            
            this.T = vec3.distanceTo(this.W);
            this.W = vec3;
            speedometer = this;
        
            {
                if (speedometer.V <= 29) break block13;
            }
            this.V = 0;
        }
        this.U[this.V] = this.T;
        ++this.V;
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
        block103: {
            block102: {
                block100: {
                    block101: {
                        var3_2 = (Long)var1_1[0];
                        var2_3 = (GuiGraphicsExtractor)var1_1[1];
                        v0 = var3_2;
                        var5_4 = v0 ^ 116194821987560L;
                        var7_5 = v0 ^ 138303242456193L;
                        var9_6 = v0 ^ 58322229587257L;
                        var14_7 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var3_2);
                        
                        v1 = this.M;
                    
                        {
                            var15_8 = v1.a() != false ? this.R.a() : HUD.x.N.a();
                        }
                        
                        v4 = this.L.a().booleanValue();
                        if (var3_2 <= 0L) break block100;
                        if (v4 == 0) break block101;
                        v5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>";
                        break block102;
                    
                    }
                    v4 = 1166;
                }
                v5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>";
            }
            var16_9 = v5;
            
            v7 = this.K.a();
            if (var3_2 <= 0L) break block103;
        
            {
                if (!v7) ** GOTO lbl158
                if (var3_2 < 0L || !var15_8) ** GOTO lbl-1000
            }
            v13 = new Object[1];
            v14 = new Object[1];
            v14[0] = var7_5;
            v13[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-9203067063492801168L, (long)var3_2);
            
            v15 = this;
        
            {
                v18 = v15.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
            }
            
            v19 = this;
        
            {
                v22 = v19.M.a() != false ? this.N.a(new Object[0]) : HUD.x.L.a(new Object[0]);
            }
            
            v23 = this.M;
        
            {
                v26 = v23.a() != false ? this.Q.a() : HUD.x.M.a();
            }
            
            v27 = new Object[8];
            v27[7] = var9_6;
            v27[6] = (boolean)v26;
            v27[5] = v22;
            v27[4] = v18;
            v27[3] = this.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
            v27[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>";
            v27[1] = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>", v13);
            v27[0] = var16_9;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v27, (long)-9137325369785706727L, (long)var3_2);
            if (var3_2 > 0L) {
                return;
            }
        
lbl-1000:
            // 2 sources

            {
                v31 = this;
                v32 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>";
                v33 = new Object[1];
                v34 = new Object[1];
                v34[0] = var7_5;
                v33[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v34, (long)-9203067063492801168L, (long)var3_2);
                v35 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>", v33);
                v36 = var16_9;
                v37 = this.M.a() != false ? this.N.a(new Object[0]) : HUD.x.L.a(new Object[0]);
            }
            
            v38 = this;
        
            {
                v41 = v38.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
            }
            
            v42 = this;
        
            {
                v45 = v42.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
            }
            
            v46 = this.M;
        
            {
                v49 = v46.a() != false ? this.Q.a() : HUD.x.M.a();
            }
            
            v50 = new Object[8];
            v50[7] = var9_6;
            v50[6] = (boolean)v49;
            v50[5] = v45;
            v50[4] = v41;
            v50[3] = v37;
            v50[2] = v36;
            v50[1] = v35;
            v50[0] = v32;
            ZkmStringPool.a("\u00fd", (Object)v31, (Object)v50, (long)-9137325369785706727L, (long)var3_2);
            return;
lbl158:
            // 1 sources

            v7 = var15_8;
        
        }
        
        if (v7) {
        }
        ** GOTO lbl-1000
    
        {
            v55 = this;
            v56 = var16_9;
            v57 = new Object[1];
            v58 = new Object[1];
            v58[0] = var7_5;
            v57[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v58, (long)-9203067063492801168L, (long)var3_2);
            v59 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>", v57);
            v60 = this.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
        }
        
        v61 = this;
    
        {
            v64 = v61.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
        }
        
        v65 = this.M;
    
        {
            var11_10 = v65.a() != false ? this.Q.a() : HUD.x.M.a();
        }
        var12_11 = v64;
        var13_12 = v60;
        
        v68 = new Object[6];
        v68[5] = var11_10;
        v68[4] = var12_11;
        v68[3] = var13_12;
        v68[2] = var5_4;
        v68[1] = v59;
        v68[0] = v56;
        ZkmStringPool.a("\u00fd", (Object)v55, (Object)v68, (long)-9025084835472661686L, (long)var3_2);
        if (var3_2 >= 0L) {
            return;
        }
    
lbl-1000:
        // 2 sources

        {
            v72 = this;
            v73 = new Object[1];
            v74 = new Object[1];
            v74[0] = var7_5;
            v73[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v74, (long)-9203067063492801168L, (long)var3_2);
            v75 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kV.b>", v73);
            v76 = var16_9;
            v77 = this.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
        }
        
        v78 = this;
    
        {
            v81 = v78.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
        }
        
        v82 = this.M;
    
        {
            var11_10 = v82.a() != false ? this.Q.a() : HUD.x.M.a();
        }
        var12_11 = v81;
        var13_12 = v77;
        v85 = new Object[6];
        v85[5] = var11_10;
        v85[4] = var12_11;
        v85[3] = var13_12;
        v85[2] = var5_4;
        v85[1] = v76;
        v85[0] = v75;
        ZkmStringPool.a("\u00fd", (Object)v72, (Object)v85, (long)-9025084835472661686L, (long)var3_2);
    }

    private double p(Object[] objectArray) {
        double d;
        long l;
        long l2;
        block5: {
            l2 = (Long)objectArray[0];
            l = (l2 = X ^ l2) ^ 0x32A36B71E93AL;
            double d2 = 0.0;
            CallSite callSite = ZkmStringPool.a("r", (long)4704101550800100173L, (long)l2);
            for (int i = 0; i < 30; ++i) {
                d = d2 + this.U[i];
                if (callSite != null) {
                    d2 = d;
                    continue;
                }
                break block5;
            }
            d = d2 / 30.0;
        }
        double d3 = d;
        
        if (this.L.a().booleanValue()) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            return d3 * 20.0 * ModuleHelper5.a(objectArray2);
        }
    
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        return d3 * 20.0 * 3.6 * ModuleHelper5.a(objectArray3);
    }

    static {
        X = 79640891002410L;
        ab = new HashMap(13);
        S = new Speedometer();
    }

    private static String c(byte[] byArray) {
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

