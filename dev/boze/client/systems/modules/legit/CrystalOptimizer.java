/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.ModuleState6;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;

public class CrystalOptimizer
extends Module {
    public static final CrystalOptimizer x;
    private static final long y;
    private static final Map B;

    private CrystalOptimizer() {
        long l = y ^ 0x2A8C188A609CL;
        long l2 = l ^ 0x99956AAB93EL;
        super("CrystalOptimizer", "Lets you re-place crystals faster\nAnti-cheats that track ping can detect this, but practically no server checks\n", HudGraphMode.Legit, l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState6 moduleState6) {
        block6: {
            Entity entity;
            block5: {
                long l = y ^ 0x27A13E654F38L;
                CallSite callSite = ZkmStringPool.a("r", (long)5871291261524289745L, (long)l);
                
                entity = moduleState6.c;
                if (callSite != false) break block5;
            
                {
                    if (!(entity instanceof EndCrystal)) break block6;
                }
                entity = moduleState6.c;
            }
            ((IEndCrystalEntity)entity).setLastAttackTime(System.currentTimeMillis());
        }
    }

    static {
        y = 93261399791726L;
        B = new HashMap(13);
        x = new CrystalOptimizer();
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

