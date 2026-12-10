/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AverageLatestMode;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.data.SingletonHolder5;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class CPS
extends Scale {
    private final ModeOption K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ClientColorBindingImpl N;
    private final ClientColorBindingImpl O;
    private final ClientColorBindingImpl P;
    private final ToggleOption Q;
    private final ToggleOption R;
    public static final CPS S;
    private final int[] T;
    private int U;
    private long V;
    private double W;
    private static final long X;
    private static final Map ab;
    private static final long cb;

    public CPS() {
        long l;
        long l2 = l = X ^ 0x3B80C9BC6BC7L;
        long l3 = l2 ^ 0x6CE192A197F7L;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x54613C3B00B5L;
        long l5 = l2 ^ 0x14AB8C168396L;
        super((short)n, n2, n3, "CPS", "Shows your attack clicks per second", 40.0, 40.0);
        this.K = new ModeOption("Mode", AverageLatestMode.Average, "How CPS is measured\n - Average: clicks over the last second\n - Latest: based on the time since the last click\n");
        this.L = new ToggleOption("ShowPrefix", false, "Show prefix");
        this.M = new ToggleOption("Custom", false, "Use custom theme settings");
        this.N = new ClientColorBindingImpl(l4, "Prefix", ISO88591CryptoHelper3.O, "Prefix color", (OptionBase)this.M);
        this.O = new ClientColorBindingImpl(l4, "Number", ISO88591CryptoHelper3.a, "Number color", (OptionBase)this.M);
        this.P = new ClientColorBindingImpl(l4, "Suffix", ISO88591CryptoHelper3.j, "Suffix color", (OptionBase)this.M);
        this.Q = new ToggleOption("Shadow", false, l5, "Text shadow", (OptionBase)this.M);
        this.R = new ToggleOption("FlipOrder", false, l5, "Flip prefix and suffix order", (OptionBase)this.M);
        this.T = new int[(int)cb];
        this.U = 0;
        this.V = 0L;
        this.W = 0.0;
    }

    @Override
    public void k(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            int n = 0;
            CallSite callSite = ZkmStringPool.a("r", (long)-409139694471651241L, (long)l);
            block2: while (n < this.T.length) {
                
                this.T[n] = 0;
                ++n;
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 == null) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block2;
                } while (l <= 0L);
                break;
            
            }
            this.U = 0;
            this.V = 0L;
            this.W = 0.0;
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
    private void a(SingletonHolder5 var1_1) {
        block18: {
            block19: {
                var2_2 = CPS.X ^ 27705878500803L;
                var5_3 = 0;
                var4_4 = ZkmStringPool.a("r", (long)2506890419947747535L, (long)var2_2);
                
                if (var4_4 == null) break block18;
            
                {
                    if (CPS.l.options == null) break block19;
                    ** if (CPS.l.gui.screen() != null) goto lbl21
                }
lbl-1000:
                // 1 sources

                {
                    var5_3 = ((KeyBindingAccessor)CPS.l.options.keyAttack).getClickCount();
                }
            }
            this.T[this.U % this.T.length] = var5_3;
            ++this.U;
        }
        if (var5_3 > 0) {
            block20: {
                block21: {
                    var6_5 = System.currentTimeMillis();
                    
                    v4 = this;
                    if (var4_4 == null) break block20;
                
                    {
                        if (v4.V == 0L) break block21;
                    }
                    this.W = Math.max(1.0, (double)(var6_5 - this.V) / (double)var5_3);
                }
                v4 = this;
            }
            v4.V = var6_5;
        }
    }

    private int b(Object[] objectArray) {
        int n;
        block3: {
            long l = (Long)objectArray[0];
            l = X ^ l;
            int n2 = 0;
            CallSite callSite = ZkmStringPool.a("r", (long)-3404954282158044486L, (long)l);
            int[] nArray = this.T;
            int n3 = nArray.length;
            int n4 = 0;
            while (n4 < n3) {
                int n5 = nArray[n4];
                if (l > 0L) {
                    n = n2 + n5;
                    if (callSite == null) break block3;
                    n2 = n;
                    ++n4;
                }
                if (callSite != null) continue;
            }
            n = n2;
        }
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int c(Object[] objectArray) {
        double d;
        long l;
        block19: {
            long l2;
            block18: {
                double d2;
                l = (Long)objectArray[0];
                l = X ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2484964067394107513L, (long)l);
                
                long l3 = this.V - 0L;
                l2 = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                if (callSite == null) return (int)l2;
            
                {
                    if (l2 == false) break block18;
                    d2 = this.W;
                }
                if (!(d2 <= 0.0)) break block19;
            }
            l2 = 0;
            return (int)l2;
        }
        double d3 = System.currentTimeMillis() - this.V;
        
        double d4 = d3 - this.W * 2.0;
        d = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
    
        {
            if (d <= 0) return (int)Math.round(1000.0 / Math.max(this.W, d3));
            return 0;
        }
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
        block104: {
            block105: {
                block103: {
                    var3_2 = (Long)var1_1[0];
                    var2_3 = (GuiGraphicsExtractor)var1_1[1];
                    v0 = var3_2;
                    var5_4 = v0 ^ 88510229815761L;
                    var7_5 = v0 ^ 116194821987560L;
                    var9_6 = v0 ^ 37136433304338L;
                    var11_7 = v0 ^ 58322229587257L;
                    var16_8 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var3_2);
                    
                    v1 = this;
                
                    {
                        if (v1.K.a() != AverageLatestMode.Latest) break block103;
                    }
                    v4 = new Object[1];
                    v4[0] = var9_6;
                    v5 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-9130068350564164044L, (long)var3_2);
                    break block105;
                }
                v6 = new Object[1];
                v6[0] = var5_4;
                v5 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-9117635099507747359L, (long)var3_2);
            }
            var17_9 = Integer.toString((int)v5);
            
            v7 = this.M;
        
            {
                var18_10 = v7.a() != false ? this.R.a() : HUD.x.N.a();
            }
            
            v10 = this.L.a();
            if (var3_2 <= 0L) break block104;
        
            {
                if (!v10) ** GOTO lbl156
                if (var3_2 <= 0L || !var18_10) ** GOTO lbl-1000
            }
            
            v16 = this;
        
            {
                v19 = v16.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
            }
            
            v20 = this;
        
            {
                v23 = v20.M.a() != false ? this.N.a(new Object[0]) : HUD.x.L.a(new Object[0]);
            }
            
            v24 = this.M;
        
            {
                v27 = v24.a() != false ? this.Q.a() : HUD.x.M.a();
            }
            
            v28 = new Object[8];
            v28[7] = var11_7;
            v28[6] = (boolean)v27;
            v28[5] = v23;
            v28[4] = v19;
            v28[3] = this.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
            v28[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kL.b>";
            v28[1] = var17_9;
            v28[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kL.b>";
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)-9137325369785706727L, (long)var3_2);
            if (var3_2 > 0L) {
                return;
            }
        
lbl-1000:
            // 2 sources

            {
                v32 = this;
                v33 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kL.b>";
                v34 = var17_9;
                v35 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kL.b>";
                v36 = this.M.a() != false ? this.N.a(new Object[0]) : HUD.x.L.a(new Object[0]);
            }
            
            v37 = this;
        
            {
                v40 = v37.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
            }
            
            v41 = this;
        
            {
                v44 = v41.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
            }
            
            v45 = this.M;
        
            {
                v48 = v45.a() != false ? this.Q.a() : HUD.x.M.a();
            }
            
            v49 = new Object[8];
            v49[7] = var11_7;
            v49[6] = (boolean)v48;
            v49[5] = v44;
            v49[4] = v40;
            v49[3] = v36;
            v49[2] = v35;
            v49[1] = v34;
            v49[0] = v33;
            ZkmStringPool.a("\u00fd", (Object)v32, (Object)v49, (long)-9137325369785706727L, (long)var3_2);
            return;
lbl156:
            // 1 sources

            v10 = var18_10;
        
        }
        
        if (v10) {
        }
        ** GOTO lbl-1000
    
        {
            v54 = this;
            v55 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kL.b>";
            v56 = var17_9;
            v57 = this.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
        }
        
        v58 = this;
    
        {
            v61 = v58.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
        }
        
        v62 = this.M;
    
        {
            var13_11 = v62.a() != false ? this.Q.a() : HUD.x.M.a();
        }
        var14_12 = v61;
        var15_13 = v57;
        
        v65 = new Object[6];
        v65[5] = var13_11;
        v65[4] = var14_12;
        v65[3] = var15_13;
        v65[2] = var7_5;
        v65[1] = v56;
        v65[0] = v55;
        ZkmStringPool.a("\u00fd", (Object)v54, (Object)v65, (long)-9025084835472661686L, (long)var3_2);
        if (var3_2 > 0L) {
            return;
        }
    
lbl-1000:
        // 2 sources

        {
            v69 = this;
            v70 = var17_9;
            v71 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kL.b>";
            v72 = this.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
        }
        
        v73 = this;
    
        {
            v76 = v73.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
        }
        
        v77 = this.M;
    
        {
            var13_11 = v77.a() != false ? this.Q.a() : HUD.x.M.a();
        }
        var14_12 = v76;
        var15_13 = v72;
        v80 = new Object[6];
        v80[5] = var13_11;
        v80[4] = var14_12;
        v80[3] = var15_13;
        v80[2] = var7_5;
        v80[1] = v71;
        v80[0] = v70;
        ZkmStringPool.a("\u00fd", (Object)v69, (Object)v80, (long)-9025084835472661686L, (long)var3_2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        X = 29314043277965L;
        ab = new HashMap(13);
        long l = X ^ 0x5B00C5628874L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -863901394658555700L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                cb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                S = new CPS();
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

