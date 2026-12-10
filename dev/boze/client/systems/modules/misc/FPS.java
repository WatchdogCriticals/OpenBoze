/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class FPS
extends Scale {
    private final ToggleOption K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ClientColorBindingImpl N;
    private final ClientColorBindingImpl O;
    private final ClientColorBindingImpl P;
    private final ToggleOption Q;
    private final ToggleOption R;
    public static final FPS S;
    private long T;
    private long U;
    private static final long V;
    private static final Map Y;
    private static final long Z;

    public FPS() {
        long l;
        long l2 = l = V ^ 0x42F602D62A7EL;
        long l3 = l2 ^ 0x75F67EF9B2EAL;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x4D76D06325A8L;
        long l5 = l2 ^ 0xDBC604EA68BL;
        super((short)n, n2, n3, "FPS", "Shows your current FrameRate", 40.0, 40.0);
        this.K = new ToggleOption("ShowPrefix", false, "Show prefix (FrameRate)");
        this.L = new ToggleOption("FastUpdate", false, "Fast update");
        this.M = new ToggleOption("Custom", false, "Use custom theme settings");
        this.N = new ClientColorBindingImpl(l4, "Prefix", ISO88591CryptoHelper3.O, "Prefix color", (OptionBase)this.M);
        this.O = new ClientColorBindingImpl(l4, "Number", ISO88591CryptoHelper3.a, "Number color", (OptionBase)this.M);
        this.P = new ClientColorBindingImpl(l4, "Suffix", ISO88591CryptoHelper3.j, "Suffix color", (OptionBase)this.M);
        this.Q = new ToggleOption("Shadow", false, l5, "Text shadow", (OptionBase)this.M);
        this.R = new ToggleOption("FlipOrder", false, l5, "Flip prefix and suffix order", (OptionBase)this.M);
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
            var2_2 = (Long)var1_1[0];
            var4_3 = (GuiGraphicsExtractor)var1_1[1];
            v0 = var2_2;
            var5_4 = v0 ^ 116194821987560L;
            var7_5 = v0 ^ 58322229587257L;
            var12_6 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var2_2);
            
            v1 = this.L.a();
        
            {
                var13_7 = v1 != false ? Long.toString(FPS.Z / this.U) : Integer.toString(((MinecraftClientAccessor)FPS.l).callGetCurrentFps());
            }
            
            v4 = this.M;
        
            {
                var14_8 = v4.a() != false ? this.R.a() : HUD.x.N.a();
            }
            
            v7 = this.K.a();
            if (var2_2 < 0L) break block103;
        
            {
                if (!v7) ** GOTO lbl142
                if (var2_2 <= 0L || !var14_8) ** GOTO lbl-1000
            }
            
            v13 = this;
        
            {
                v16 = v13.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
            }
            
            v17 = this;
        
            {
                v20 = v17.M.a() != false ? this.N.a(new Object[0]) : HUD.x.L.a(new Object[0]);
            }
            
            v21 = this.M;
        
            {
                v24 = v21.a() != false ? this.Q.a() : HUD.x.M.a();
            }
            
            v25 = new Object[8];
            v25[7] = var7_5;
            v25[6] = (boolean)v24;
            v25[5] = v20;
            v25[4] = v16;
            v25[3] = this.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
            v25[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kO.b>";
            v25[1] = var13_7;
            v25[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kO.b>";
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v25, (long)-9137325369785706727L, (long)var2_2);
            if (var2_2 >= 0L) {
                return;
            }
        
lbl-1000:
            // 2 sources

            {
                v29 = this;
                v30 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kO.b>";
                v31 = var13_7;
                v32 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kO.b>";
                v33 = this.M.a() != false ? this.N.a(new Object[0]) : HUD.x.L.a(new Object[0]);
            }
            
            v34 = this;
        
            {
                v37 = v34.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
            }
            
            v38 = this;
        
            {
                v41 = v38.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
            }
            
            v42 = this.M;
        
            {
                v45 = v42.a() != false ? this.Q.a() : HUD.x.M.a();
            }
            
            v46 = new Object[8];
            v46[7] = var7_5;
            v46[6] = (boolean)v45;
            v46[5] = v41;
            v46[4] = v37;
            v46[3] = v33;
            v46[2] = v32;
            v46[1] = v31;
            v46[0] = v30;
            ZkmStringPool.a("\u00fd", (Object)v29, (Object)v46, (long)-9137325369785706727L, (long)var2_2);
            return;
lbl142:
            // 1 sources

            v7 = var14_8;
        
        }
        
        if (v7) {
        }
        ** GOTO lbl-1000
    
        {
            v51 = this;
            v52 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kO.b>";
            v53 = var13_7;
            v54 = this.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
        }
        
        v55 = this;
    
        {
            v58 = v55.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
        }
        
        v59 = this.M;
    
        {
            var9_9 = v59.a() != false ? this.Q.a() : HUD.x.M.a();
        }
        var10_10 = v58;
        var11_11 = v54;
        
        v62 = new Object[6];
        v62[5] = var9_9;
        v62[4] = var10_10;
        v62[3] = var11_11;
        v62[2] = var5_4;
        v62[1] = v53;
        v62[0] = v52;
        ZkmStringPool.a("\u00fd", (Object)v51, (Object)v62, (long)-9025084835472661686L, (long)var2_2);
        if (var2_2 > 0L) {
            return;
        }
    
lbl-1000:
        // 2 sources

        {
            v66 = this;
            v67 = var13_7;
            v68 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kO.b>";
            v69 = this.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
        }
        
        v70 = this;
    
        {
            v73 = v70.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
        }
        
        v74 = this.M;
    
        {
            var9_9 = v74.a() != false ? this.Q.a() : HUD.x.M.a();
        }
        var10_10 = v73;
        var11_11 = v69;
        v77 = new Object[6];
        v77[5] = var9_9;
        v77[4] = var10_10;
        v77[3] = var11_11;
        v77[2] = var5_4;
        v77[1] = v68;
        v77[0] = v67;
        ZkmStringPool.a("\u00fd", (Object)v66, (Object)v77, (long)-9025084835472661686L, (long)var2_2);
    }

    public void a(Object[] objectArray) {
        this.U = System.nanoTime() - this.T;
        this.T = System.nanoTime();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        V = 134999715124777L;
        Y = new HashMap(13);
        long l = V ^ 0x61EDA928D0DBL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -4814961124935161341L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                Z = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                S = new FPS();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

