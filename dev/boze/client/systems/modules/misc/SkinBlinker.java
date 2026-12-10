/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.PlayerModelPart
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.player.PlayerModelPart;

public class SkinBlinker
extends Module {
    public static final SkinBlinker x;
    private final ValueSetting9 y;
    private final ToggleOption z;
    private LongState16 A;
    private static final long B;
    private static final Map E;

    public SkinBlinker() {
        long l = B ^ 0x2E37FD17EA39L;
        long l2 = l ^ 0x191B41F49027L;
        super("SkinBlinker", "Flashes your skin parts", HudGraphMode.Misc, l2);
        this.y = new ValueSetting9("Delay", 0.0f, 0.0f, 20.0f, 0.1f, "Delay in seconds");
        this.z = new ToggleOption("Random", true, "Randomize skin parts to flash");
        this.A = new LongState16();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RenderHelper renderHelper) {
        block23: {
            long l = B ^ 0x70392C1CD7A1L;
            long l2 = l ^ 0x2F0251DB3A16L;
            CallSite callSite = ZkmStringPool.a("r", (long)7728964531370994029L, (long)l);
            
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)(this.y.a(new Object[0]).floatValue() * 1000.0f);
            objectArray[0] = l2;
            if (!this.A.a(objectArray)) break block23;
        
            boolean bl = false;
            for (PlayerModelPart playerModelPart : PlayerModelPart.values()) {
                boolean bl2;
                boolean bl3;
                block26: {
                    block25: {
                        block24: {
                            boolean bl4;
                            bl3 = SkinBlinker.l.options.isModelPartEnabled(playerModelPart);
                            
                            
                            bl4 = this.z.a();
                        
                        
                            {
                                if (!bl4) break block24;
                                double d = Math.random() - 0.5;
                                bl2 = (d == 0.0 ? 0 : (d < 0.0 ? -1 : 1)) < 0;
                            }
                            break block26;
                        }
                        
                        if (bl3) break block25;
                    
                        bl2 = true;
                        break block26;
                    }
                    bl2 = false;
                }
                boolean bl5 = bl2;
                
                if (bl5 == bl3) continue;
            
                SkinBlinker.l.options.setModelPart(playerModelPart, bl5);
                bl = true;
            }
            
            if (bl) {
                SkinBlinker.l.options.broadcastOptions();
            }
        
            this.A.a(new Object[0]);
        }
    }

    static {
        B = 71382060284882L;
        E = new HashMap(13);
        x = new SkinBlinker();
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

