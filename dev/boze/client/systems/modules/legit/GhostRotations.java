/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GhostRotations
extends Module {
    public static final GhostRotations x;
    public final ToggleOption y;
    private final RangeSliderOption z;
    public final SliderOption A;
    public final ValueSetting4 B;
    public final SliderOption C;
    public final SliderOption D;
    public final SliderOption E;
    public final SliderOption F;
    public final ToggleOption G;
    public final SliderOption H;
    public final ValueSetting4 I;
    public final SliderOption J;
    public final SliderOption K;
    public final SliderOption L;
    public final ToggleOption M;
    private final ValueSetting2 N;
    public ClientComponent11 O;
    private final LongState16 P;
    private boolean Q;
    private float R;
    private float S;
    private float T;
    private float U;
    private static final long V;
    private static final Map Y;

    public GhostRotations() {
        long l;
        long l2 = l = V ^ 0x133BB57464DCL;
        long l3 = l2 ^ 0x15DC851B89C7L;
        long l4 = l2 ^ 0x265C6C914294L;
        long l5 = l2 ^ 0x1556D1F17D78L;
        long l6 = l2 ^ 0x5799A72852D7L;
        super("GhostRotations", "Ghost rotations", HudGraphMode.Legit, l6);
        this.y = new ToggleOption("Silent", true, "Silent rotation");
        this.z = new RangeSliderOption("BackAimSpeed", new double[]{2.0, 4.0}, 0.1, 10.0, 0.1, "Aim speed to rotate back (for silent rotations)");
        this.A = new SliderOption("PointScale", 0.1, 0.01, 1.0, 0.01, "Aim point scaling");
        this.B = new ValueSetting4("Tracking", "Tracking options");
        this.C = new SliderOption("TrackStrength", 0.4, 0.0, 1.0, 0.01, "Tracking strength", l5, this.B);
        this.D = new SliderOption("Offset", 0.5, 0.0, 1.0, 0.01, "Tracking offset", l5, this.B);
        this.E = new SliderOption("Deviation", 2.0, 0.0, 2.0, 0.1, "Tracking deviation from straight line", l5, this.B);
        this.F = new SliderOption("Lag", 0.5, 0.0, 1.0, 0.01, "Tracking lag", l5, this.B);
        this.G = new ToggleOption("AccuracyGradient", false, l3, "Tracking accuracy gradient based on distance", (OptionBase)this.B);
        this.H = new SliderOption("VerticalFactor", 0.2, 0.0, 1.0, 0.01, "Vertical distance scale factor for accuracy gradient", this.G::a, this.B, l4);
        this.I = new ValueSetting4("Noise", "Noise options");
        this.J = new SliderOption("Horizontal", 0.5, 0.0, 1.0, 0.01, "Horizontal noise", l5, this.I);
        this.K = new SliderOption("Vertical", 0.5, 0.0, 1.0, 0.01, "Vertical noise", l5, this.I);
        this.L = new SliderOption("VDeviation", 0.2, 0.0, 1.0, 0.01, "Vertical noise caused deviation from eyes", l5, this.I);
        this.M = new ToggleOption("DistanceScale", false, l3, "Scale noise with distance", (OptionBase)this.I);
        this.N = new ValueSetting2("Timeout", 20, 5, 50, 1, "Timeout for rotations  - if ghost rotating fails, set client-side rotation");
        this.O = null;
        this.P = new LongState16();
        Bootstrap.d.subscribe(this);
        this.b = false;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-7554363282070176113L, (long)l);
    }

    @Override
    public boolean m(Object[] objectArray) {
        return false;
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        this.b = false;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        block47: {
            block48: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = GhostRotations.V ^ var2_2;
                var4_3 = v0 ^ 110128282814731L;
                var6_4 = v0 ^ 34198205561981L;
                var8_5 = v0 ^ 14732255240118L;
                var10_6 = ZkmStringPool.a("r", (long)5512268937463238756L, (long)var2_2);
                
                v1 = GhostRotations.l;
            
                {
                    if (v1.player == null) break block47;
                }
                
                
                if (GhostRotations.l.gameMode == null) break block47;
            
                v5 = GhostRotations.l;
            
                if (v5.gui.screen() != null) break block47;
                var11_7 = BooleanState2.a(new Object[]{new ClientComponent11((Entity)GhostRotations.l.player)});
                
                Bootstrap.d.post(var11_7);
                v7 = var11_7.a(new Object[0]);
            
                {
                    if (!v7) ** GOTO lbl-1000
                    this.O = var11_7.a(new Object[0]);
                    this.P.a(new Object[0]);
                    v11 = this.y.a();
                }
                
                if (!v11) ** GOTO lbl104
                v12 = new Object[1];
                v12[0] = var4_3;
                this.c(v12);
            
lbl-1000:
                // 1 sources

                {
                    if (this.O == null) ** GOTO lbl99
                }
                v21 = new Object[2];
                v21[1] = (double)(this.N.a(new Object[0]) * 100);
                v21[0] = var8_5;
                if (this.P.a(v21) || !this.y.a().booleanValue()) {
                    this.O.a(new Object[]{GhostRotations.l.player});
                    GhostRotations.l.player.yBob = this.O.a(new Object[0]);
                    GhostRotations.l.player.yBobO = this.O.a(new Object[0]);
                    GhostRotations.l.player.yRotO = this.O.a(new Object[0]);
                    this.O = null;
                    return;
                }
                
                v22 = new Object[2];
                v22[1] = new ClientComponent11(this.T, this.U);
                v22[0] = var6_4;
                this.b(v22);
                break block48;
lbl99:
                // 1 sources

                v23 = this;
            
                v23.d(new Object[0]);
            }
            
            v25 = this.O;
        
            {
                if (v25 == null) break block47;
            }
            this.O.a(new Object[]{GhostRotations.l.player});
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        block13: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (ClientComponent11)var1_1[1];
            v0 = var2_2 = GhostRotations.V ^ var2_2;
            var5_4 = v0 ^ 87201903534994L;
            var7_5 = v0 ^ 34211887904050L;
            var9_6 = ZkmStringPool.a("r", (long)5171732280035089374L, (long)var2_2);
            
            if (this.O == null) {
                return;
            }
        
            v2 = new Object[3];
            v2[2] = this.z.a();
            v2[1] = var5_4;
            v2[0] = var4_3;
            v3 = new Object[1];
            v3[0] = var7_5;
            var10_7 = this.O.e(v2).b(v3);
            
            if (this.O.equals(var10_7)) {
            }
            ** GOTO lbl52
        
            v5 = new Object[1];
            v5[0] = var7_5;
            var11_8 = var4_3.b(v5);
            
            this.O = null;
            v6 = GhostRotations.l.player;
        
            {
                if (v6 == null) break block13;
            }
            var11_8.a(new Object[]{GhostRotations.l.player});
            GhostRotations.l.player.yBob = var11_8.a(new Object[0]);
            GhostRotations.l.player.yBobO = var11_8.a(new Object[0]);
            GhostRotations.l.player.yRotO = var11_8.a(new Object[0]);
            this.d(new Object[0]);
        }
        
        return;
lbl52:
        // 1 sources

        v9 = this;
    
        v9.O = var10_7;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void c(Object[] objectArray) {
        block5: {
            GhostRotations ghostRotations;
            block6: {
                long l = (Long)objectArray[0];
                l = V ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-958189023977787736L, (long)l);
                
                ghostRotations = this;
                if (callSite != null) break block5;
            
                if (!ghostRotations.Q) break block6;
                return;
            }
            this.T = this.R = GhostRotations.l.player.getYRot();
            this.U = this.S = GhostRotations.l.player.getXRot();
            ghostRotations = this;
        }
        ghostRotations.Q = true;
    }

    public void d(Object[] objectArray) {
        this.Q = false;
    }

    public void e(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        this.R = this.T;
        this.S = this.U;
        this.T += (float)d;
        this.U += (float)d2;
        this.U = Mth.clamp((float)this.U, (float)-90.0f, (float)90.0f);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public float a(Object[] objectArray) {
        float f;
        block8: {
            float f2 = ((Float)objectArray[0]).floatValue();
            long l = (Long)objectArray[1];
            l = V ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-8663014612723016739L, (long)l);
            
            f = f2;
            if (callSite != null) return f;
        
            {
                if (f == 1.0f) break block8;
                if (GhostRotations.l.gui.screen() == null) return Mth.lerp((float)f2, (float)this.S, (float)this.U);
            }
        }
        f = this.U;
        return f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public float b(Object[] objectArray) {
        float f;
        block8: {
            float f2 = ((Float)objectArray[0]).floatValue();
            long l = (Long)objectArray[1];
            l = V ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)4867206274244845456L, (long)l);
            
            f = f2;
            if (callSite != null) return f;
        
            {
                if (f == 1.0f) break block8;
                if (GhostRotations.l.gui.screen() == null) return Mth.lerp((float)f2, (float)this.R, (float)this.T);
            }
        }
        f = this.T;
        return f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public float c(Object[] objectArray) {
        float f;
        block6: {
            GhostRotations ghostRotations;
            block5: {
                long l = (Long)objectArray[0];
                long l2 = (l = V ^ l) ^ 0x769A1E6A347L;
                CallSite callSite = ZkmStringPool.a("r", (long)3642428586148294295L, (long)l);
                
                ghostRotations = this;
                if (callSite != null) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    if (!ghostRotations.a(objectArray2)) break block6;
                }
                ghostRotations = this;
            }
            f = ghostRotations.U;
            return f;
        }
        f = GhostRotations.l.player.getXRot();
        return f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public float d(Object[] objectArray) {
        float f;
        block6: {
            GhostRotations ghostRotations;
            block5: {
                long l = (Long)objectArray[0];
                long l2 = (l = V ^ l) ^ 0x1E8715D1FEC9L;
                CallSite callSite = ZkmStringPool.a("r", (long)7999123488947286809L, (long)l);
                
                ghostRotations = this;
                if (callSite != null) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    if (!ghostRotations.a(objectArray2)) break block6;
                }
                ghostRotations = this;
            }
            f = ghostRotations.T;
            return f;
        }
        f = GhostRotations.l.player.getYRot();
        return f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        GhostRotations ghostRotations;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = V ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)7353451907913464343L, (long)l);
            
            ghostRotations = this;
            if (callSite != null) break block7;
        
            {
                if (ghostRotations.y.a() == false) return false;
            }
            ghostRotations = this;
        }
        
        if (ghostRotations.O == null) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            long l2 = (l = V ^ l) ^ 0x1767175BC14DL;
            callSite = ZkmStringPool.a("r", (long)5802485211596164253L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            bl = this.a(objectArray2);
            if (callSite != null) break block7;
        
            {
                if (!bl) return false;
            }
            bl = this.O.a(new Object[0]);
        }
        
        if (callSite != null) return bl;
        if (!bl) return false;
        return true;
    
    }

    static {
        V = 56509973657543L;
        Y = new HashMap(13);
        x = new GhostRotations();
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

