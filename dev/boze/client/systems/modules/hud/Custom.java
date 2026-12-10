/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.systems.modules.hud;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public abstract class Custom
extends Scale {
    public final ToggleOption K;
    public final ClientColorBindingImpl L;
    public final ClientColorBindingImpl M;
    public final ToggleOption N;
    public final ToggleOption O;
    private static final long V = 78524883195710L;
    private static final Map Z;

    public Custom(long l, String string, String string2, char c) {
        long l2;
        long l3 = l2 = (l << 16 | (long)c << 48 >>> 48) ^ V;
        long l4 = l3 ^ 0xBF46E8CF14AL;
        int n = (int)(l4 >>> 48);
        int n2 = (int)(l4 << 16 >>> 32);
        int n3 = (int)(l4 << 48 >>> 48);
        long l5 = l3 ^ 0x3374C0166608L;
        long l6 = l3 ^ 0x73BE703BE52BL;
        super((short)n, n2, n3, string, string2, 20.0, 20.0);
        this.K = new ToggleOption("Custom", false, "Use custom theme settings");
        this.L = new ClientColorBindingImpl(l5, "Accent", ISO88591CryptoHelper3.j, "Accent text color", (OptionBase)this.K);
        this.M = new ClientColorBindingImpl(l5, "Primary", ISO88591CryptoHelper3.a, "Primary text color", (OptionBase)this.K);
        this.N = new ToggleOption("Shadow", false, l6, "Text shadow", (OptionBase)this.K);
        this.O = new ToggleOption("FlipOrder", false, l6, "Flip prefix and suffix order", (OptionBase)this.K);
    }

    public Custom(String string, long l, String string2, double d, double d2, int n) {
        long l2 = l = V ^ l;
        long l3 = l2 ^ 0x6490544931C3L;
        long l4 = l2 ^ 0x245AE464B2E0L;
        long l5 = l2 ^ 0x256054A3C00L;
        int n2 = (int)(l5 >>> 48);
        int n3 = (int)(l5 << 16 >>> 32);
        int n4 = (int)(l5 << 48 >>> 48);
        super(string, string2, HudGraphMode.Hud, d, d2, (short)n2, n, n3, 20.0, (short)n4, 20.0);
        this.K = new ToggleOption("Custom", false, "Use custom theme settings");
        this.L = new ClientColorBindingImpl(l3, "Accent", ISO88591CryptoHelper3.j, "Accent text color", (OptionBase)this.K);
        this.M = new ClientColorBindingImpl(l3, "Primary", ISO88591CryptoHelper3.a, "Primary text color", (OptionBase)this.K);
        this.N = new ToggleOption("Shadow", false, l4, "Text shadow", (OptionBase)this.K);
        this.O = new ToggleOption("FlipOrder", false, l4, "Flip prefix and suffix order", (OptionBase)this.K);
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
        block54: {
            block67: {
                block59: {
                    block60: {
                        block66: {
                            block58: {
                                block57: {
                                    block65: {
                                        block56: {
                                            block55: {
                                                block64: {
                                                    block52: {
                                                        block53: {
                                                            block63: {
                                                                block51: {
                                                                    block50: {
                                                                        block62: {
                                                                            block49: {
                                                                                block48: {
                                                                                    block61: {
                                                                                        block46: {
                                                                                            block47: {
                                                                                                var3_2 = (Long)var1_1[0];
                                                                                                var2_3 = (GuiGraphicsExtractor)var1_1[1];
                                                                                                v0 = var3_2;
                                                                                                var5_4 = v0 ^ 77153461939867L;
                                                                                                var7_5 = v0 ^ 116194821987560L;
                                                                                                var9_6 = v0 ^ 123092901097248L;
                                                                                                var14_7 = ZkmStringPool.a("r", (long)-8977030351085358495L, (long)var3_2);
                                                                                                
                                                                                                v1 = this.K;
                                                                                                if (var14_7 != false) break block46;
                                                                                            
                                                                                                {
                                                                                                    if (!v1.a().booleanValue()) break block47;
                                                                                                }
                                                                                                v4 = this.O.a();
                                                                                                break block61;
                                                                                            }
                                                                                            v1 = HUD.x.N;
                                                                                        }
                                                                                        v4 = v1.a();
                                                                                    }
                                                                                    var15_8 = v4;
                                                                                    
                                                                                    if (var3_2 >= 0L && var15_8) {
                                                                                    }
                                                                                    ** GOTO lbl-1000
                                                                                
                                                                                    {
                                                                                        v8 = this;
                                                                                        v9 = new Object[1];
                                                                                        v9[0] = var9_6;
                                                                                        v10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)-9218514008814039466L, (long)var3_2);
                                                                                        v11 = new Object[1];
                                                                                        v11[0] = var5_4;
                                                                                        v12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-9009695286843757183L, (long)var3_2);
                                                                                        v13 = this;
                                                                                        if (var14_7 != false) break block48;
                                                                                        if (!v13.K.a().booleanValue()) break block49;
                                                                                    }
                                                                                    v13 = this;
                                                                                }
                                                                                v14 = v13.M.a(new Object[0]);
                                                                                break block62;
                                                                            }
                                                                            v14 = HUD.x.K.a(new Object[0]);
                                                                        }
                                                                        
                                                                        v15 = this;
                                                                        if (var14_7 != false) break block50;
                                                                    
                                                                        {
                                                                            if (!v15.K.a().booleanValue()) break block51;
                                                                        }
                                                                        v15 = this;
                                                                    }
                                                                    v18 = v15.L.a(new Object[0]);
                                                                    break block63;
                                                                }
                                                                v18 = HUD.x.J.a(new Object[0]);
                                                            }
                                                            
                                                            v19 = this.K;
                                                            if (var14_7 != false) break block52;
                                                        
                                                            {
                                                                if (!v19.a().booleanValue()) break block53;
                                                            }
                                                            v22 = this.N.a();
                                                            break block64;
                                                        }
                                                        v19 = HUD.x.M;
                                                    }
                                                    v22 = v19.a();
                                                }
                                                var11_9 = v22;
                                                var12_10 = v18;
                                                var13_11 = v14;
                                                
                                                v23 = new Object[6];
                                                v23[5] = var11_9;
                                                v23[4] = var12_10;
                                                v23[3] = var13_11;
                                                v23[2] = var7_5;
                                                v23[1] = v12;
                                                v23[0] = v10;
                                                ZkmStringPool.a("\u00fd", (Object)v8, (Object)v23, (long)-9025084835472661686L, (long)var3_2);
                                                v24 = var14_7;
                                                if (var3_2 >= 0L) {
                                                    if (v24 == false) break block54;
                                                }
                                                ** GOTO lbl187
                                            
lbl-1000:
                                                // 2 sources

                                                {
                                                    v28 = this;
                                                    v29 = new Object[1];
                                                    v29[0] = var5_4;
                                                    v30 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-9009695286843757183L, (long)var3_2);
                                                    v31 = new Object[1];
                                                    v31[0] = var9_6;
                                                    v32 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v31, (long)-9218514008814039466L, (long)var3_2);
                                                    v33 = this;
                                                    if (var14_7 != false) break block55;
                                                    if (!v33.K.a().booleanValue()) break block56;
                                                }
                                                v33 = this;
                                            }
                                            v34 = v33.L.a(new Object[0]);
                                            break block65;
                                        }
                                        v34 = HUD.x.J.a(new Object[0]);
                                    }
                                    
                                    v35 = this;
                                    if (var14_7 != false) break block57;
                                
                                    {
                                        if (!v35.K.a().booleanValue()) break block58;
                                    }
                                    v35 = this;
                                }
                                v38 = v35.M.a(new Object[0]);
                                break block66;
                            }
                            v38 = HUD.x.K.a(new Object[0]);
                        }
                        
                        v39 = this.K;
                        if (var14_7 != false) break block59;
                    
                        {
                            if (!v39.a().booleanValue()) break block60;
                        }
                        v42 = this.N.a();
                        break block67;
                    }
                    v39 = HUD.x.M;
                }
                v42 = v39.a();
            }
            var11_9 = v42;
            var12_10 = v38;
            var13_11 = v34;
            v43 = new Object[6];
            v43[5] = var11_9;
            v43[4] = var12_10;
            v43[3] = var13_11;
            v43[2] = var7_5;
            v43[1] = v32;
            v43[0] = v30;
            ZkmStringPool.a("\u00fd", (Object)v28, (Object)v43, (long)-9025084835472661686L, (long)var3_2);
        }
        
        v24 = ZkmStringPool.a("r", (long)-9050990776155940372L, (long)var3_2);
lbl187:
        // 2 sources

        if (var3_2 >= 0L) {
            if (v24 == false) return;
            v24 = ++var14_7;
        }
        ZkmStringPool.a("r", (int)v24, (long)-8986932820449840537L, (long)var3_2);
        return;
    
    }

    public abstract String d(Object[] var1);

    public abstract String e(Object[] var1);

    static {
        long l = V ^ 0xE82C24EDE8AL;
        Z = new HashMap(13);
        ZkmStringPool.a("r", (int)117, (long)908441809507597748L, (long)l);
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

