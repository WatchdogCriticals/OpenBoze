/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.DeathScreen
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent103;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.settings.ValueSetting3;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState12;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;

public class AutoRespawn
extends Module {
    public static final AutoRespawn x;
    private final ValueSetting3 y;
    private final ValueSetting9 z;
    private final LongState16 A;
    private ClientComponent103 B;
    private static final long C;
    private static final Map F;

    public AutoRespawn() {
        long l = C ^ 0x5AAEEE0F4A47L;
        long l2 = l ^ 0x63CDEBA2332CL;
        super("AutoRespawn", "Automatically respawn", HudGraphMode.Misc, l2);
        this.y = new ValueSetting3("Macro", "The macro to run when auto respawning");
        this.z = new ValueSetting9("MacroDelay", 0.0f, 0.0f, 10.0f, 1.0f, "Delay in seconds before running macro", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = C ^ 0x5A2D1672DF0FL;
                    long l2 = l ^ 0x1B02CC7A95CAL;
                    CallSite callSite = ZkmStringPool.a("r", (long)6960849859307250358L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    bl = this.y.b(objectArray).isEmpty();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.A = new LongState16();
        this.B = null;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.B = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        block14: {
            block15: {
                AutoRespawn autoRespawn;
                CallSite callSite;
                long l;
                long l2;
                long l3;
                block13: {
                    long l4 = l3 = C ^ 0x71FCD4FF14CAL;
                    l2 = l4 ^ 0x20881076FA08L;
                    l = l4 ^ 0x1F80833EF58FL;
                    callSite = ZkmStringPool.a("r", (long)-6098784562268345997L, (long)l3);
                    
                    if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                        return;
                    }
                
                    
                    autoRespawn = this;
                    if (callSite == null) break block13;
                
                    {
                        if (autoRespawn.B == null) break block14;
                    }
                    autoRespawn = this;
                }
                
                if (callSite == null) break block15;
            
                {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = (double)(this.z.a(new Object[0]).floatValue() * 1000.0f);
                    objectArray[0] = l2;
                    if (!autoRespawn.A.a(objectArray)) break block14;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                this.B.a(objectArray);
                autoRespawn = this;
            }
            autoRespawn.B = null;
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
    private void a(ModuleState12 var1_1) {
        v0 = var2_2 = AutoRespawn.C ^ 136435538857736L;
        var4_3 = v0 ^ 67317268235725L;
        var6_4 = v0 ^ 74950536966759L;
        var8_5 = v0 ^ 20246611488333L;
        var10_6 = ZkmStringPool.a("r", (long)-5719907795462982991L, (long)var2_2);
        
        if (!(var1_1.d instanceof DeathScreen)) {
            return;
        }
    
        
        AutoRespawn.l.player.respawn();
        var1_1.a(new Object[0]);
        v2 = new Object[1];
        v2[0] = var4_3;
        v3 = this.y.b(v2).isEmpty();
    
        
        if (v3 != false) return;
        v5 = this.y;
    
        v7 = new Object[1];
        v7[0] = var6_4;
        var11_7 = v5.a(v7);
        
        if (var11_7 == null) return;
    
        {
            v11 = this;
            if (!(v11.z.a(new Object[0]).floatValue() > 0.0f)) ** GOTO lbl50
        }
        this.A.a(new Object[0]);
        
        this.B = var11_7;
        return;
lbl50:
        // 1 sources

        v12 = new Object[1];
        v12[0] = var8_5;
        var11_7.a(v12);
        return;
    
    }

    static {
        C = 86467742709927L;
        F = new HashMap(13);
        x = new AutoRespawn();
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

