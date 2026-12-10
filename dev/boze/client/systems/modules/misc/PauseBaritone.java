/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.state.KeyRepeatState;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;

public class PauseBaritone
extends Module {
    public static final PauseBaritone x;
    private final KeybindSetting y;
    private boolean z;
    private static final long A;
    private static final Map D;
    private static final long E;

    public PauseBaritone() {
        long l = A ^ 0x5AC43B86A758L;
        long l2 = l ^ 0x1373D505E8B1L;
        super("PauseBaritone", "Pause baritone when holding a key", HudGraphMode.Misc, l2);
        this.y = new KeybindSetting("Bind", ClientComponent113.b(new Object[]{(int)E}), "Bind to pause baritone");
        this.z = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        int n;
        long l;
        long l2;
        block26: {
            CallSite callSite;
            block25: {
                long l3;
                block24: {
                    block23: {
                        l2 = (Long)objectArray[0];
                        long l4 = l2;
                        long l5 = l4 ^ 0x6DC56EF633CEL;
                        l3 = l4 ^ 0x66DCED5FC4E6L;
                        l = l4 ^ 0x3FD72F74FF50L;
                        callSite = ZkmStringPool.a("r", (long)-511214563244721464L, (long)l2);
                        
                        n = BaritoneBlockHelper.a();
                        if (callSite == null) break block23;
                        if (n == 0) {
                            return;
                        }
                    
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l5;
                        n = ClientComponent80.a(objectArray2) ? 1 : 0;
                    }
                    
                    if (callSite == null) break block24;
                
                    {
                        if (n == 0) return;
                    }
                    n = this.y.a(new Object[0]).a(new Object[0]);
                }
                
                if (callSite == null) break block25;
            
                {
                    if (n != -1) return;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l3;
                n = BaritoneBlockHelper.b(objectArray3) ? 1 : 0;
            }
            
            if (callSite == null) break block26;
        
            {
                if (n == 0) return;
                n = this.z ? 1 : 0;
            }
        }
        
        if (n != 0) return;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = "pause";
        BaritoneBlockHelper.a(objectArray4);
        PauseBaritone pauseBaritone = this;
    
        pauseBaritone.z = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        boolean bl;
        long l;
        long l2;
        block14: {
            CallSite callSite;
            block13: {
                long l3 = l2 = A ^ 0x4AF199488FA5L;
                long l4 = l3 ^ 0x28CC25FECD98L;
                l = l3 ^ 0x7ADE647C0106L;
                callSite = ZkmStringPool.a("r", (long)482316278120465566L, (long)l2);
                
                bl = BaritoneBlockHelper.a();
                if (callSite == null) break block13;
                if (!bl) {
                    return;
                }
            
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                bl = ClientComponent80.a(objectArray);
            }
            
            if (callSite == null) break block14;
        
            {
                if (!bl) return;
                bl = this.z;
            }
        }
        
        if (!bl) return;
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = "resume";
        BaritoneBlockHelper.a(objectArray);
        PauseBaritone pauseBaritone = this;
    
        pauseBaritone.z = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(KeyRepeatState var1_1) {
        v0 = var2_2 = PauseBaritone.A ^ 132478293802890L;
        var4_3 = v0 ^ 215540140019L;
        var6_4 = v0 ^ 19075002256031L;
        var8_5 = v0 ^ 79521261875497L;
        var10_6 = ZkmStringPool.a("r", (long)-675897741151390543L, (long)var2_2);
        
        if (!BaritoneBlockHelper.a()) {
            return;
        }
    
        
        
        if (this.y.a(new Object[0]).a(new Object[0]) == -1) {
            return;
        }
    
    
        v4 = new Object[3];
        v4[2] = var1_1.d;
        v4[1] = true;
        v4[0] = var4_3;
        
        if (this.y.a(new Object[0]).b(v4) == false) return;
    
        {
            if (var1_1.g != PressRepeatMode.Press) ** GOTO lbl69
        }
        v11 = new Object[1];
        v11[0] = var6_4;
        v12 = BaritoneBlockHelper.b(v11);
        if (!v12) ** GOTO lbl69
        
        if (!this.z) {
            v13 = new Object[2];
            v13[1] = var8_5;
            v13[0] = "pause";
            BaritoneBlockHelper.a(v13);
            v14 = this;
        }
        ** GOTO lbl69
    
        
        v14.z = true;
        return;
lbl69:
        // 3 sources

        v16 = var1_1.g;
        v17 = PressRepeatMode.Release;
    
        
        if (v16 != v17) return;
    
        {
            if (this.z == false) return;
        }
        v22 = new Object[2];
        v22[1] = var8_5;
        v22[0] = "resume";
        BaritoneBlockHelper.a(v22);
        this.z = false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        A = 68653915082277L;
        D = new HashMap(13);
        long l = A ^ 0xC0AF1ABBA77L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 5709921411620245811L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                E = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new PauseBaritone();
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

