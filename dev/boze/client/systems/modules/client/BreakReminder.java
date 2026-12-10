/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.screens.PauseScreen2;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

public class BreakReminder
extends Module {
    public static final BreakReminder x;
    public final ValueSetting2 y;
    private long z;
    private static final long A;
    private static final Map D;

    private BreakReminder() {
        long l = A ^ 0x2DFAA88D426FL;
        long l2 = l ^ 0x501B5AC806C8L;
        super("BreakReminder", "Reminds you to take a break at set intervals", HudGraphMode.Client, l2);
        this.y = new ValueSetting2("Interval", 120, 1, 1000, 1, "Reminder interval in minutes");
        this.z = 0L;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.z = System.currentTimeMillis();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(GuiHelper guiHelper) {
        long l;
        long l2;
        block21: {
            Minecraft minecraft;
            CallSite callSite;
            block19: {
                block20: {
                    l2 = A ^ 0x19095541E87EL;
                    callSite = ZkmStringPool.a("r", (long)7631029134389089724L, (long)l2);
                    
                    minecraft = BreakReminder.l;
                    if (callSite == false) break block19;
                
                    {
                        if (minecraft.player != null) break block20;
                        return;
                    }
                }
                minecraft = BreakReminder.l;
            }
            
            if (minecraft.gui.screen() instanceof PauseScreen2) {
                return;
            }
        
            long l3 = System.currentTimeMillis() - this.z;
            long l4 = (long)this.y.a(new Object[0]).intValue() * 60L * 1000L;
            
            l = l3 == l4 ? 0 : (l3 < l4 ? -1 : 1);
            if (callSite == false) break block21;
        
            {
                if (l < 0) return;
                l = BreakReminder.l.gui.screen() instanceof AbstractContainerScreen;
            }
        }
        
        if (l != false) {
            BreakReminder.l.player.closeContainer();
        }
    
        BreakReminder.l.gui.setScreen((Screen)new PauseScreen2());
        this.z = System.currentTimeMillis();
    }

    public void a(Object[] objectArray) {
        this.z = System.currentTimeMillis();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] var1_1) {
        block6: {
            var2_2 = (Long)var1_1[0];
            var5_3 = System.currentTimeMillis() - this.z;
            var7_4 = (long)this.y.a(new Object[0]).intValue() * 0L * 0L;
            var4_5 = ZkmStringPool.a("r", (long)-4913962461262277782L, (long)var2_2);
            var9_6 = Math.max(0L, var7_4 - var5_3);
            var11_7 = var9_6 / 0L;
            var13_8 = var9_6 % 0L / 0L;
            
            v0 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/k3.b>", new Object[]{var11_7, var13_8});
            v1 = ZkmStringPool.a("r", (long)-5131244993180966078L, (long)var2_2);
            if (var2_2 > 0L) {
                if (v1 == false) break block6;
            }
            ** GOTO lbl22
        
            {
                v1 = var4_5;
lbl22:
                // 2 sources

                ZkmStringPool.a("r", (boolean)(v1 == false), (long)-5010160016896596749L, (long)var2_2);
            }
        }
        return v0;
    }

    static {
        A = 11161026069867L;
        D = new HashMap(13);
        x = new BreakReminder();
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

