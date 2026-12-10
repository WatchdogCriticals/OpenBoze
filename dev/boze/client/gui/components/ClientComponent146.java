/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Style
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.KeepAddMode;
import dev.boze.client.enums.TopLeftTopRightMode;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.client.Notifications;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.ModuleHelper6;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.ClientAccessor29;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState10;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.network.chat.Style;

public class ClientComponent146
implements ClientAccessor29 {
    private final String a;
    private final boolean b;
    private double c;
    private static final Map f = new HashMap(13);

    public ClientComponent146(String string, boolean bl) {
        this.a = string;
        this.b = bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void p(Object[] var1_1) {
        block71: {
            block70: {
                block67: {
                    block69: {
                        block72: {
                            block68: {
                                block66: {
                                    block65: {
                                        var7_2 = ((Float)var1_1[0]).floatValue();
                                        var2_3 = ((Float)var1_1[1]).floatValue();
                                        var3_4 = (Long)var1_1[2];
                                        var5_5 = (Double)var1_1[3];
                                        v0 = var3_4;
                                        var8_6 = v0 ^ 942234769739L;
                                        var10_7 = v0 ^ 78993658486528L;
                                        var12_8 = v0 ^ 87768667741992L;
                                        var14_9 = v0 ^ 66300605701999L;
                                        var16_10 = v0 ^ 114725411825209L;
                                        var18_11 = v0 ^ 87120147121463L;
                                        var20_12 = v0 ^ 51264127225144L;
                                        var22_13 = v0 ^ 62239591837477L;
                                        var24_14 = v0 ^ 68299329773350L;
                                        var26_15 = v0 ^ 98323980408798L;
                                        var28_16 = v0 ^ 19844326781902L;
                                        var30_17 = v0 ^ 129826454538563L;
                                        var32_18 = v0 ^ 56818589123520L;
                                        var34_19 = v0 ^ 6116293211710L;
                                        var36_20 = v0 ^ 89511020208652L;
                                        var38_21 = v0 ^ 57986038510086L;
                                        v1 = ZkmStringPool.a("r", (long)-3938172275759274328L, (long)var3_4);
                                        v2 = new Object[1];
                                        v2[0] = var30_17;
                                        v3 = new Object[2];
                                        v3[1] = var12_8;
                                        v3[0] = (double)Notifications.x.H.a(new Object[0]).floatValue();
                                        ClientAccessor23.a(v2).k(v3);
                                        var40_22 = v1;
                                        v4 = new Object[2];
                                        v4[1] = var14_9;
                                        v4[0] = (double)Notifications.x.H.a(new Object[0]).floatValue();
                                        LongState10.b(v4);
                                        var41_23 = (float)Notifications.x.E.a(new Object[0]).intValue() * Notifications.x.H.a(new Object[0]).floatValue();
                                        var43_24 = this.a;
                                        
                                        v5 = this.b != false ? GuiIcon.TOGGLE_ON : GuiIcon.TOGGLE_OFF;
                                    
                                        var44_25 = v5;
                                        var45_26 = Notifications.x.D.a();
                                        var46_27 = Notifications.x.N.a();
                                        
                                        v7 = var46_27;
                                    
                                        {
                                            var47_28 = v7 != false ? (double)((float)Notifications.x.P.a(new Object[0]).intValue() * Notifications.x.H.a(new Object[0]).floatValue()) : 0.0;
                                        }
                                        
                                        v10 = var46_27 != false ? var41_23 * (double)Notifications.x.Q.a(new Object[0]).floatValue() : 0.0;
                                    
                                        var49_29 = v10;
                                        v12 = new Object[1];
                                        v12[0] = var30_17;
                                        v13 = new Object[3];
                                        v13[2] = var45_26;
                                        v13[1] = var43_24;
                                        v13[0] = var38_21;
                                        v14 = new Object[1];
                                        v14[0] = var36_20;
                                        var51_30 = ClientAccessor23.a(v12).e(v13) + var44_25.a(v14) + var41_23 * 3.0;
                                        
                                        v15 = this;
                                        v16 = new Object[1];
                                        v16[0] = var30_17;
                                        v17 = new Object[2];
                                        v17[1] = var18_11;
                                        v17[0] = var45_26;
                                        v18 = ClientAccessor23.a(v16).g(v17);
                                        v19 = var41_23 * 2.0;
                                    
                                        {
                                            v22 = v18 + v19;
                                            v23 = var46_27 != false ? var49_29 + var47_28 : 0.0;
                                        }
                                        
                                        v15.c = v22 + v23;
                                        v24 = Notifications.x.z.a();
                                        v25 = TopLeftTopRightMode.TopRight;
                                    
                                        {
                                            if (v24 == v25) ** GOTO lbl108
                                        }
                                        
                                        if (Notifications.x.z.a() != TopLeftTopRightMode.BottomRight) break block65;
lbl108:
                                        // 2 sources

                                        v28 = true;
                                        break block66;
                                    
                                    }
                                    v28 = false;
                                }
                                var53_31 = v28;
                                
                                v30 = var53_31;
                            
                                {
                                    var54_32 = v30 != false ? (double)ClientComponent146.l.getWindow().getGuiScaledWidth() - (var51_30 + 10.0) * (double)var7_2 : -var51_30 + (var51_30 + 10.0) * (double)var7_2;
                                }
                                
                                FloatState5.c(new Object[0]);
                                v33 = new Object[5];
                                v33[4] = this.c;
                                v33[3] = var20_12;
                                v33[2] = var51_30;
                                v33[1] = var5_5;
                                v33[0] = var54_32;
                                ModuleHelper6.a(v33);
                                if (!var46_27) break block67;
                            
                                var56_33 = var54_32 + var41_23;
                                var58_35 = var5_5 + this.c - var41_23 - var47_28;
                                var60_36 = var51_30 - var41_23 * 2.0;
                                var62_37 = var60_36 * (double)var2_3;
                                
                                if (!(var62_37 > 0.0)) break block67;
                            
                                var64_38 = Notifications.x.O.a(new Object[0]);
                                
                                v36 = new Object[1];
                                v36[0] = var22_13;
                                if (!ClientComponent145.a(v36)) break block68;
                            
                                {
                                    if (ClientComponent145.e == null) break block68;
                                }
                                v39 = true;
                                break block72;
                            }
                            v39 = false;
                        }
                        var65_39 = v39;
                        
                        v40 = var65_39;
                    
                        {
                            var66_40 = v40 == false || Notifications.x.S.a() != KeepAddMode.Off;
                        }
                        
                        v44 = var66_40;
                    
                        {
                            if (!v44) break block69;
                        }
                        v47 = new Object[6];
                        v47[5] = var64_38;
                        v47[4] = var47_28;
                        v47[3] = var62_37;
                        v47[2] = var58_35;
                        v47[1] = var26_15;
                        v47[0] = var56_33;
                        FloatState5.g(v47);
                    }
                    
                    
                    if (!var65_39) break block67;
                
                    v49 = new Object[1];
                    v49[0] = var28_16;
                    v50 = new Object[7];
                    v50[6] = var34_19;
                    v50[5] = Float.valueOf(var64_38.c);
                    v50[4] = var64_38.b.a(v49);
                    v50[3] = var47_28;
                    v50[2] = var62_37;
                    v50[1] = var58_35;
                    v50[0] = var56_33;
                    ClientComponent145.e.r(v50);
                
                }
                v52 = new Object[1];
                v52[0] = var24_14;
                FloatState5.d(v52);
                v53 = new Object[1];
                v53[0] = var30_17;
                v54 = new Object[6];
                v54[5] = var45_26;
                v54[4] = Notifications.x.C.a(new Object[0]);
                v54[3] = var5_5 + var41_23;
                v54[2] = var54_32 + var41_23;
                v54[1] = var43_24;
                v54[0] = var32_18;
                ClientAccessor23.a(v53).i(v54);
                
                
                if (this.b) break block70;
            
            
                {
                    v58 = Notifications.x.L.a();
                }
                
                if (!v58) break block70;
                v59 = Notifications.x.M.a(new Object[0]);
                break block71;
            
            }
            v59 = Notifications.x.C.a(new Object[0]);
        }
        var56_34 = v59;
        
        v61 = new Object[1];
        v61[0] = var30_17;
        v62 = new Object[3];
        v62[2] = var45_26;
        v62[1] = var43_24;
        v62[0] = var38_21;
        v63 = new Object[5];
        v63[4] = var45_26;
        v63[3] = var56_34;
        v63[2] = var5_5 + var41_23;
        v63[1] = var8_6;
        v63[0] = var54_32 + var41_23 + ClientAccessor23.a(v61).e(v62) + var41_23;
        var44_25.b(v63);
        v64 = new Object[1];
        v64[0] = var30_17;
        v65 = new Object[1];
        v65[0] = var10_7;
        ClientAccessor23.a(v64).n(v65);
        v66 = new Object[1];
        v66[0] = var16_10;
        LongState10.d(v66);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void q(Object[] var1_1) {
        block12: {
            var3_2 = (Long)var1_1[0];
            var2_3 = ((Boolean)var1_1[1]).booleanValue();
            v0 = var3_2;
            var5_4 = v0 ^ 62065461592370L;
            var7_5 = v0 ^ 78037592720870L;
            var9_6 = v0 ^ 107682445182675L;
            var15_7 = ZkmStringPool.a("r", (long)4297814278772446292L, (long)var3_2);
            
            v1 = var2_3;
            if (var15_7 != null) break block12;
        
            {
                if (v1 == 0) ** GOTO lbl37
                v5 = new Object[1];
                v5[0] = var5_4;
                v6 = new Object[2];
                v6[1] = var9_6;
                v6[0] = 255;
                var11_8 = " has been " + (this.b != false ? "(green)enabled" : "(red)disabled");
                var12_10 = ZkmStringPool.a("\u00fd", (Object)Style.EMPTY, (int)ISO88591CryptoHelper3.j.b.a(v5).g(v6), (long)4135007431541241944L, (long)var3_2);
                var13_12 = this.a;
                var14_14 = 0;
            }
            
            ChatImpl.a(var7_5, var14_14, var13_12, (Style)var12_10, var11_8);
            return;
lbl37:
            // 1 sources

            v1 = 7773;
        
        }
        
        v8 = this.a;
        v9 = new Object[1];
        v9[0] = var5_4;
        v10 = new Object[2];
        v10[1] = var9_6;
        v10[0] = 255;
        v11 = ZkmStringPool.a("\u00fd", (Object)Style.EMPTY, (int)ISO88591CryptoHelper3.j.b.a(v9).g(v10), (long)4135007431541241944L, (long)var3_2);
        v12 = this.b != false ? "(green)enabled" : "(red)disabled";
    
        var11_9 = " has been " + v12;
        var12_11 = v11;
        var13_13 = v8;
        var14_15 = v1;
        ChatImpl.a(var7_5, var14_15, var13_13, (Style)var12_11, var11_9);
    }

    @Override
    public double k(Object[] objectArray) {
        return this.c;
    }

    private static String a(byte[] byArray) {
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

