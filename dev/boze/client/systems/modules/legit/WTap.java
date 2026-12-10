/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.WSMode;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.ModuleState6;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class WTap
extends Module {
    public static final WTap x;
    private final ModeOption y;
    private final SliderOption z;
    private final Value0Setting A;
    private final ValueSetting2 B;
    private int C;
    private int D;
    private double E;
    private static final long F;
    private static final Map I;

    private WTap() {
        long l = F ^ 0x6FC5762EAC83L;
        long l2 = l ^ 0x601E66C6EF54L;
        super("WTap", "Automatically W/S-taps", HudGraphMode.Legit, l2);
        this.y = new ModeOption("Mode", WSMode.W, "Button to tap");
        this.z = new SliderOption("Chance", 1.0, 0.01, 1.0, 0.01, "Chance to tap");
        this.A = new Value0Setting("Delay", new int[]{0, 2}, 0, 20, 1, "Tick delay before tapping");
        this.B = new ValueSetting2("Duration", 1, 1, 10, 1, "Duration of the tap");
        this.C = 0;
        this.D = 0;
        this.E = Math.random();
    }

    public void a(Object[] objectArray) {
        this.C = 0;
        this.D = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState6 var1_1) {
        block28: {
            block26: {
                block27: {
                    block25: {
                        var2_2 = WTap.F ^ 7457828076022L;
                        var6_3 = var1_1.c;
                        var4_4 = ZkmStringPool.a("r", (long)-162118675059571606L, (long)var2_2);
                        
                        v0 = var6_3;
                    
                        {
                            if (v0 instanceof LivingEntity == false) return;
                        }
                        var5_5 = (LivingEntity)var6_3;
                        
                    
                        var6_3 = WTap.l.player.position();
                        var7_6 = new Vec3(WTap.l.player.xo, WTap.l.player.yo, WTap.l.player.zo);
                        var8_7 = var5_5.position();
                        var9_8 = new Vec3(var5_5.xo, var5_5.yo, var5_5.zo);
                        
                        if (!(var8_7.subtract(var7_6).length() > var8_7.subtract((Vec3)var6_3).length())) break block25;
                    
                        v5 = true;
                        break block27;
                    }
                    v5 = false;
                }
                var10_9 = v5;
                
                if (!(var6_3.subtract(var9_8).length() > var6_3.subtract(var8_7).length())) break block26;
            
                v7 = true;
                break block28;
            }
            v7 = false;
        }
        var11_10 = v7;
        
        if (var10_9) {
        }
        ** GOTO lbl73
    
        
        
        if (!var11_10) ** GOTO lbl73
    
    
        {
            cfr_temp_0 = this.E - this.z.a(new Object[0]);
            v12 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
        }
        
        if (v12 > 0) return;
        this.C = this.B.a(new Object[0]);
        v13 = this;
    
        
        v13.D = this.A.g(new Object[0]);
        return;
lbl73:
        // 2 sources

        this.E = Math.random();
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=3500)
    public void a(BooleanState booleanState) {
        block13: {
            long l;
            block12: {
                int n;
                long l2;
                block11: {
                    int n2;
                    l2 = F ^ 0x195F7E09240L;
                    l = l2 ^ 0x56826A5D6AA0L;
                    CallSite callSite = ZkmStringPool.a("r", (long)1618497269849386972L, (long)l2);
                    
                    n2 = this.D--;
                
                    {
                        if (n2 <= 0) break block11;
                        return;
                    }
                }
                
                n = this.C;
            
                if (n <= 0) return;
                
                if (this.y.a() != WSMode.W) break block12;
                booleanState.a(new Object[0]);
                break block13;
            
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            booleanState.b(objectArray);
        }
        --this.C;
    }

    static {
        F = 132062767186459L;
        I = new HashMap(13);
        x = new WTap();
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

