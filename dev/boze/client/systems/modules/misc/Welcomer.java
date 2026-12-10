/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.PlayerComponent2;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting6;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import java.lang.invoke.CallSite;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.meteordev.starscript.Script;

public class Welcomer
extends Scale {
    public static final Welcomer K;
    private final ToggleOption L;
    public final ValueSetting6 M;
    private String N;
    private Script O;
    private String P;
    private Script Q;
    public final ToggleOption R;
    public final ClientColorBindingImpl S;
    public final ClientColorBindingImpl T;
    public final ToggleOption U;
    private static final long V;
    private static final Map Y;

    public Welcomer() {
        long l;
        long l2 = l = V ^ 0x63968C26FE70L;
        long l3 = l2 ^ 0x6A016BC45434L;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x5281C55EC376L;
        long l5 = l2 ^ 0x124B75734055L;
        super((short)n, n2, n3, "Welcomer", "Greets you", 20.0, 20.0);
        this.L = new ToggleOption("CustomText", false, "Use custom text for greeting\nUse .welcomer text <text> to set custom text\nPut {name} as placeholder for your name\nExample: .welcomer text Hello, {name}!\n");
        this.M = new ValueSetting6("Text", "Hello, {name}", "Custom text for greeting");
        this.R = new ToggleOption("Custom", false, "Use custom theme settings");
        this.S = new ClientColorBindingImpl(l4, "Text", ISO88591CryptoHelper3.j, "Text color", (OptionBase)this.R);
        this.T = new ClientColorBindingImpl(l4, "Name", ISO88591CryptoHelper3.a, "Name color", (OptionBase)this.R);
        this.U = new ToggleOption("Shadow", false, l5, "Text shadow", (OptionBase)this.R);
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
        block40: {
            block39: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (GuiGraphicsExtractor)var1_1[1];
                v0 = var2_2;
                var5_4 = v0 ^ 66468790878123L;
                var7_5 = v0 ^ 126903396433877L;
                var9_6 = v0 ^ 16944721272123L;
                v1 = v0 ^ 4352939699442L;
                var11_7 = (int)(v1 >>> 32);
                var12_8 = (int)(v1 << 32 >>> 48);
                var13_9 = (int)(v1 << 48 >>> 48);
                var14_10 = v0 ^ 75372899935539L;
                var16_11 = v0 ^ 82163778017288L;
                v2 = new Object[1];
                v2[0] = var9_6;
                var26_12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)-8951971031659891546L, (long)var2_2);
                var25_13 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var2_2);
                
                v3 = var26_12;
            
                {
                    if (!v3.contains("<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.b>")) ** GOTO lbl-1000
                }
                var27_14 = var26_12.substring(0, var26_12.indexOf("<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.b>"));
                v6 = new Object[2];
                v6[1] = var16_11;
                v6[0] = ZkmStringPool.a("\u00fd", (Object)Welcomer.l.player.getName(), (long)-9023529591125735438L, (long)var2_2);
                var28_15 = ZkmStringPool.a("r", (Object)v6, (long)-9079805359289060194L, (long)var2_2);
                var29_16 = var26_12.substring(var26_12.indexOf("<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.b>") + 0);
                v7 = new Object[2];
                v7[1] = var5_4;
                v7[0] = var27_14;
                var30_17 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-8950173745981463062L, (long)var2_2);
                v8 = new Object[2];
                v8[1] = var7_5;
                v8[0] = var29_16;
                var31_18 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-9047693782265505082L, (long)var2_2);
                
                v9 = this;
                v10 = var30_17;
                v11 = var28_15;
                v12 = var31_18;
                v13 = this;
            
                {
                    v16 = v13.R.a() != false ? this.S.a(new Object[0]) : HUD.x.J.a(new Object[0]);
                }
                
                v17 = this;
            
                {
                    v20 = v17.R.a() != false ? this.T.a(new Object[0]) : HUD.x.K.a(new Object[0]);
                }
                
                v21 = this;
            
                {
                    v24 = v21.R.a() != false ? this.S.a(new Object[0]) : HUD.x.J.a(new Object[0]);
                }
                
                v25 = this.R;
            
                {
                    var18_19 = v25.a() != false ? this.U.a() : HUD.x.M.a();
                }
                var19_20 = v24;
                var20_21 = v20;
                var21_22 = v16;
                var22_23 = v12;
                var23_24 = v11;
                var24_25 = v10;
                
                v28 = new Object[10];
                v28[9] = var18_19;
                v28[8] = var19_20;
                v28[7] = var20_21;
                v28[6] = (int)((short)var13_9);
                v28[5] = (int)((short)var12_8);
                v28[4] = var21_22;
                v28[3] = var22_23;
                v28[2] = var23_24;
                v28[1] = var24_25;
                v28[0] = var11_7;
                ZkmStringPool.a("\u00fd", (Object)v9, (Object)v28, (long)-9180883616617078948L, (long)var2_2);
                if (var2_2 > 0L) {
                    return;
                }
            
lbl-1000:
                // 2 sources

                {
                    v32 = this;
                    v33 = new Object[2];
                    v33[1] = var5_4;
                    v33[0] = var26_12;
                    v34 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)-8950173745981463062L, (long)var2_2);
                    v35 = this.R.a() != false ? this.S.a(new Object[0]) : HUD.x.J.a(new Object[0]);
                }
                
                v36 = this.R;
            
                {
                    if (!v36.a().booleanValue()) break block39;
                }
                v39 = this.U.a();
                break block40;
            }
            v39 = HUD.x.M.a();
        }
        v40 = new Object[4];
        v40[3] = (boolean)v39;
        v40[2] = v35;
        v40[1] = var14_10;
        v40[0] = v34;
        ZkmStringPool.a("\u00fd", (Object)v32, (Object)v40, (long)-8981879986437162900L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Object[] objectArray) {
        String string;
        String string2;
        block24: {
            long l;
            long l2;
            String string3;
            block23: {
                Script script;
                long l3;
                block22: {
                    String string4;
                    block21: {
                        string3 = (String)objectArray[0];
                        l2 = (Long)objectArray[1];
                        long l4 = l2 = V ^ l2;
                        l3 = l4 ^ 0x5240BC9C8B41L;
                        l = l4 ^ 0x5DEBE28EB195L;
                        CallSite callSite = ZkmStringPool.a("r", (long)1779237294522008244L, (long)l2);
                        
                        string4 = string3;
                        if (callSite == null) return string4;
                    
                        {
                            if (string4.isEmpty()) break block21;
                            if (string3.indexOf(123) >= 0) break block22;
                        }
                    }
                    string4 = string3;
                    return string4;
                }
                
                if (!string3.equals(this.N)) {
                    this.N = string3;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = string3;
                    objectArray2[0] = l3;
                    this.O = PlayerComponent2.a(objectArray2);
                }
            
                
                script = this.O;
            
                {
                    if (script != null) break block23;
                    return string3;
                }
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = this.O;
            string2 = PlayerComponent2.i(objectArray3);
            
            if (string2 != null) break block24;
        
            string = string3;
            return string;
        }
        string = string2;
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String c(Object[] objectArray) {
        String string;
        String string2;
        block24: {
            long l;
            long l2;
            String string3;
            block23: {
                Script script;
                long l3;
                block22: {
                    String string4;
                    block21: {
                        string3 = (String)objectArray[0];
                        l2 = (Long)objectArray[1];
                        long l4 = l2 = V ^ l2;
                        l3 = l4 ^ 0x1D59BBEACB3FL;
                        l = l4 ^ 0x12F2E5F8F1EBL;
                        CallSite callSite = ZkmStringPool.a("r", (long)6399423744605602506L, (long)l2);
                        
                        string4 = string3;
                        if (callSite == null) return string4;
                    
                        {
                            if (string4.isEmpty()) break block21;
                            if (string3.indexOf(123) >= 0) break block22;
                        }
                    }
                    string4 = string3;
                    return string4;
                }
                
                if (!string3.equals(this.P)) {
                    this.P = string3;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = string3;
                    objectArray2[0] = l3;
                    this.Q = PlayerComponent2.a(objectArray2);
                }
            
                
                script = this.Q;
            
                {
                    if (script != null) break block23;
                    return string3;
                }
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = this.Q;
            string2 = PlayerComponent2.i(objectArray3);
            
            if (string2 != null) break block24;
        
            string = string3;
            return string;
        }
        string = string2;
        return string;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String d(Object[] objectArray) {
        Welcomer welcomer;
        long l;
        long l2;
        block5: {
            block6: {
                l2 = (Long)objectArray[0];
                l = (l2 = V ^ l2) ^ 0x1F80E4C6D783L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5034692336129400796L, (long)l2);
                
                welcomer = this;
                if (callSite == null) break block5;
            
                if (!welcomer.L.a().booleanValue()) break block6;
                return this.M.b(new Object[0]);
            }
            welcomer = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return (String)((Object)ZkmStringPool.a("\u00fd", (Object)welcomer, (Object)objectArray2, (long)-4905145938269927190L, (long)l2)) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.d>";
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String e(Object[] var1_1) {
        block28: {
            block29: {
                block26: {
                    block27: {
                        block24: {
                            block25: {
                                block22: {
                                    block23: {
                                        var2_2 = (Long)var1_1[0];
                                        var2_2 = Welcomer.V ^ var2_2;
                                        var5_3 = Calendar.getInstance().get(0);
                                        var4_4 = ZkmStringPool.a("r", (long)-3937423562234965154L, (long)var2_2);
                                        
                                        v0 = var5_3;
                                        v1 = 3;
                                        if (var4_4 == null) break block22;
                                    
                                        if (v0 >= v1) break block23;
                                        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.e>";
                                    }
                                    v0 = var5_3;
                                    v1 = 0;
                                }
                                
                                v4 = var4_4;
                                if (var2_2 <= 0L) ** GOTO lbl40
                                if (v4 == null) break block24;
                            
                                if (v0 >= v1) break block25;
                                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.e>";
                            }
                            v0 = var5_3;
                            v1 = 0;
                        }
                        
                        v4 = var4_4;
lbl40:
                        // 2 sources

                        if (var2_2 <= 0L) ** GOTO lbl57
                        if (v4 == null) break block26;
                    
                        if (v0 >= v1) break block27;
                        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.e>";
                    }
                    v0 = var5_3;
                    v1 = 0;
                }
                
                if (var2_2 < 0L) break block28;
                v4 = var4_4;
lbl57:
                // 2 sources

                if (v4 == null) break block28;
            
                if (v0 >= v1) break block29;
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.e>";
            }
            v0 = var5_3;
            v1 = 0;
        }
        
        if (v0 >= v1) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.e>";
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.e>";
    
    }

    static {
        V = 75177125586169L;
        Y = new HashMap(13);
        K = new Welcomer();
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

