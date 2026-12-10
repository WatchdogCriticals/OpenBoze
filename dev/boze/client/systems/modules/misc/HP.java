/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class HP
extends Scale {
    public static final HP K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ClientColorBindingImpl N;
    private final ClientColorBindingImpl O;
    private final ClientColorBindingImpl P;
    private final ToggleOption Q;
    private final ToggleOption R;
    private static final long S;
    private static final Map V;

    public HP() {
        long l;
        long l2 = l = S ^ 0x2DA26A30D2A8L;
        long l3 = l2 ^ 0x19230755A4C2L;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x21A3A9CF3380L;
        long l5 = l2 ^ 0x616919E2B0A3L;
        super((short)n, n2, n3, "HP", "Shows your current health\nHint: .set hp background false\nOverrides global HUD background\nIf you want to have this by cross-hair\n", 40.0, 40.0);
        this.L = new ToggleOption("ShowPrefix", false, "Show prefix (Health)");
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
        block98: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (GuiGraphicsExtractor)var1_1[1];
            v0 = var2_2;
            var5_4 = v0 ^ 116194821987560L;
            var7_5 = v0 ^ 58322229587257L;
            var13_6 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>", new Object[]{Float.valueOf(HP.l.player.getHealth() + HP.l.player.getAbsorptionAmount())});
            var12_7 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var2_2);
            
            v1 = this.M;
        
            {
                var14_8 = v1.a() != false ? this.R.a() : HUD.x.N.a();
            }
            
            v4 = this.L.a();
            if (var2_2 < 0L) break block98;
        
            {
                if (!v4) ** GOTO lbl134
                if (var2_2 <= 0L || !var14_8) ** GOTO lbl-1000
            }
            
            v10 = this;
        
            {
                v13 = v10.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
            }
            
            v14 = this;
        
            {
                v17 = v14.M.a() != false ? this.N.a(new Object[0]) : HUD.x.L.a(new Object[0]);
            }
            
            v18 = this.M;
        
            {
                v21 = v18.a() != false ? this.Q.a() : HUD.x.M.a();
            }
            
            v22 = new Object[8];
            v22[7] = var7_5;
            v22[6] = (boolean)v21;
            v22[5] = v17;
            v22[4] = v13;
            v22[3] = this.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
            v22[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>";
            v22[1] = var13_6;
            v22[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>";
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v22, (long)-9137325369785706727L, (long)var2_2);
            if (var2_2 > 0L) {
                return;
            }
        
lbl-1000:
            // 2 sources

            {
                v26 = this;
                v27 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>";
                v28 = var13_6;
                v29 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>";
                v30 = this.M.a() != false ? this.N.a(new Object[0]) : HUD.x.L.a(new Object[0]);
            }
            
            v31 = this;
        
            {
                v34 = v31.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
            }
            
            v35 = this;
        
            {
                v38 = v35.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
            }
            
            v39 = this.M;
        
            {
                v42 = v39.a() != false ? this.Q.a() : HUD.x.M.a();
            }
            
            v43 = new Object[8];
            v43[7] = var7_5;
            v43[6] = (boolean)v42;
            v43[5] = v38;
            v43[4] = v34;
            v43[3] = v30;
            v43[2] = v29;
            v43[1] = v28;
            v43[0] = v27;
            ZkmStringPool.a("\u00fd", (Object)v26, (Object)v43, (long)-9137325369785706727L, (long)var2_2);
            return;
lbl134:
            // 1 sources

            v4 = var14_8;
        
        }
        
        if (v4) {
        }
        ** GOTO lbl-1000
    
        {
            v48 = this;
            v49 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>";
            v50 = var13_6;
            v51 = this.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
        }
        
        v52 = this;
    
        {
            v55 = v52.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
        }
        
        v56 = this.M;
    
        {
            var9_9 = v56.a() != false ? this.Q.a() : HUD.x.M.a();
        }
        var10_10 = v55;
        var11_11 = v51;
        
        v59 = new Object[6];
        v59[5] = var9_9;
        v59[4] = var10_10;
        v59[3] = var11_11;
        v59[2] = var5_4;
        v59[1] = v50;
        v59[0] = v49;
        ZkmStringPool.a("\u00fd", (Object)v48, (Object)v59, (long)-9025084835472661686L, (long)var2_2);
        if (var2_2 > 0L) {
            return;
        }
    
lbl-1000:
        // 2 sources

        {
            v63 = this;
            v64 = var13_6;
            v65 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kP.b>";
            v66 = this.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
        }
        
        v67 = this;
    
        {
            v70 = v67.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
        }
        
        v71 = this.M;
    
        {
            var9_9 = v71.a() != false ? this.Q.a() : HUD.x.M.a();
        }
        var10_10 = v70;
        var11_11 = v66;
        v74 = new Object[6];
        v74[5] = var9_9;
        v74[4] = var10_10;
        v74[3] = var11_11;
        v74[2] = var5_4;
        v74[1] = v65;
        v74[0] = v64;
        ZkmStringPool.a("\u00fd", (Object)v63, (Object)v74, (long)-9025084835472661686L, (long)var2_2);
    }

    static {
        S = 133354495834327L;
        V = new HashMap(13);
        K = new HP();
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

