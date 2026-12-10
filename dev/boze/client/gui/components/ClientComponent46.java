/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.screens.PauseScreen2;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.time.LocalDate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent46
implements MinecraftAccessor {
    public static final ClientComponent46 a;
    private long b = System.currentTimeMillis();
    private Boolean c = null;
    private static final long d;
    private static final long e;
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block18: {
            block19: {
                block21: {
                    block20: {
                        var2_2 = (Long)var1_1[0];
                        var2_2 = ClientComponent46.d ^ var2_2;
                        var4_3 = ZkmStringPool.a("r", (long)-6557644934878275420L, (long)var2_2);
                        
                        v0 = this.c;
                        if (var4_3 == false) break block18;
                        if (v0 != null) break block19;
                    
                        var5_4 = LocalDate.now();
                        
                        v2 = this;
                        v3 = var5_4.getMonthValue();
                        v4 = 4;
                        v5 = var4_3;
                        if (var2_2 >= 0L) {
                            if (v5 == false) break block20;
                        }
                        ** GOTO lbl33
                    
                        {
                            if (v3 != v4) ** GOTO lbl-1000
                        }
                        v3 = var5_4.getDayOfMonth();
                        v4 = 1;
                    }
                    
                    v5 = var4_3;
lbl33:
                    // 2 sources

                    if (v5 == false) break block21;
                
                    {
                        if (v3 != v4) ** GOTO lbl-1000
                        v3 = var5_4.getYear();
                    }
                    v4 = (int)ClientComponent46.e;
                }
                if (v3 == v4) {
                    v11 = true;
                } else lbl-1000:
                // 3 sources

                {
                    v11 = false;
                }
                v2.c = v11;
            }
            v0 = this.c;
        }
        return v0;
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
        block24: {
            Minecraft minecraft;
            CallSite callSite;
            block22: {
                block23: {
                    l2 = d ^ 0x4CDFC0E70F7AL;
                    long l3 = l2 ^ 0x13CDD9C3AF77L;
                    callSite = ZkmStringPool.a("r", (long)6457184274992342470L, (long)l2);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6418147283027617482L, (long)l2) == false) {
                        return;
                    }
                
                    
                    minecraft = ClientComponent46.l;
                    if (callSite == false) break block22;
                
                    {
                        if (minecraft.player != null) break block23;
                        return;
                    }
                }
                minecraft = ClientComponent46.l;
            }
            
            if (minecraft.gui.screen() instanceof PauseScreen2) {
                return;
            }
        
            long l4 = System.currentTimeMillis() - this.b;
            
            long l5 = l4 - f;
            l = l5 == 0L ? (byte)0 : (l5 < 0L ? (byte)-1 : 1);
            if (callSite == false) break block24;
        
            {
                if (l < 0) return;
                l = ClientComponent46.l.gui.screen() instanceof AbstractContainerScreen;
            }
        }
        
        if (l != false) {
            ClientComponent46.l.player.closeContainer();
        }
    
        ClientComponent46.l.gui.setScreen((Screen)new PauseScreen2());
        this.b = System.currentTimeMillis();
    }

    public void a(Object[] objectArray) {
        this.b = System.currentTimeMillis();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = 6063900021269L;
        long l = d ^ 0x3D5367782E4CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l2 = -9012241887771567505L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l3 = -7097814712925088457L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                f = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                a = new ClientComponent46();
                return;
            }
            byArray5 = byArray5;
            byArray5[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

