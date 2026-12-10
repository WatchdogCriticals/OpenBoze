/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.KeepAddMode;
import dev.boze.client.enums.TopLeftTopRightMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Notifications;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.ModuleHelper6;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.ClientAccessor29;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState10;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class ClientComponent144
implements ClientAccessor29 {
    private final String a;
    private final String b;
    private final GuiIcon c;
    private final YellowRedMode d;
    private double e;
    private static final long g;

    public ClientComponent144(String string, String string2, GuiIcon guiIcon, YellowRedMode yellowRedMode) {
        this.a = string;
        this.b = string2;
        this.c = guiIcon;
        this.d = yellowRedMode;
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
        block89: {
            block83: {
                block84: {
                    block79: {
                        block80: {
                            block82: {
                                block88: {
                                    block81: {
                                        block87: {
                                            block78: {
                                                block77: {
                                                    block76: {
                                                        block75: {
                                                            block74: {
                                                                block73: {
                                                                    block86: {
                                                                        block72: {
                                                                            block71: {
                                                                                block85: {
                                                                                    block69: {
                                                                                        block70: {
                                                                                            var7_2 = ((Float)var1_1[0]).floatValue();
                                                                                            var6_3 = ((Float)var1_1[1]).floatValue();
                                                                                            var2_4 = (Long)var1_1[2];
                                                                                            var4_5 = (Double)var1_1[3];
                                                                                            v0 = var2_4;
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
                                                                                            v1 = new Object[1];
                                                                                            v1[0] = var30_17;
                                                                                            v2 = new Object[2];
                                                                                            v2[1] = var12_8;
                                                                                            v2[0] = (double)Notifications.x.H.a(new Object[0]).floatValue();
                                                                                            ClientAccessor23.a(v1).k(v2);
                                                                                            v3 = new Object[2];
                                                                                            v3[1] = var14_9;
                                                                                            v3[0] = (double)Notifications.x.H.a(new Object[0]).floatValue();
                                                                                            LongState10.b(v3);
                                                                                            var45_22 = (float)Notifications.x.E.a(new Object[0]).intValue() * Notifications.x.H.a(new Object[0]).floatValue();
                                                                                            var44_23 = ZkmStringPool.a("r", (long)-3938172275759274328L, (long)var2_4);
                                                                                            
                                                                                            v4 = this;
                                                                                            if (var44_23 != null) break block69;
                                                                                        
                                                                                            {
                                                                                                if (v4.a == null) break block70;
                                                                                                v9 = this.a + (this.b.startsWith(" ") != false ? "" : " - ") + this.b;
                                                                                            }
                                                                                            break block85;
                                                                                        }
                                                                                        v4 = this;
                                                                                    }
                                                                                    v9 = v4.b;
                                                                                }
                                                                                var47_24 = v9;
                                                                                var48_25 = Notifications.x.D.a();
                                                                                var49_26 = Notifications.x.N.a().booleanValue();
                                                                                
                                                                                v10 = var49_26;
                                                                                if (var44_23 != null) break block71;
                                                                            
                                                                                {
                                                                                    if (v10 == 0) break block72;
                                                                                }
                                                                                v10 = Notifications.x.P.a(new Object[0]);
                                                                            }
                                                                            v13 = (float)v10 * Notifications.x.H.a(new Object[0]).floatValue();
                                                                            break block86;
                                                                        }
                                                                        v13 = 0.0;
                                                                    }
                                                                    var50_27 = v13;
                                                                    
                                                                    v14 = var49_26 != 0 ? var45_22 * (double)Notifications.x.Q.a(new Object[0]).floatValue() : 0.0;
                                                                
                                                                    var52_28 = v14;
                                                                    v16 = new Object[1];
                                                                    v16[0] = var30_17;
                                                                    v17 = new Object[3];
                                                                    v17[2] = var48_25;
                                                                    v17[1] = var47_24;
                                                                    v17[0] = var38_21;
                                                                    v18 = new Object[1];
                                                                    v18[0] = var36_20;
                                                                    var54_29 = ClientAccessor23.a(v16).e(v17) + this.c.a(v18) + var45_22 * 3.0;
                                                                    
                                                                    v19 = this;
                                                                    v20 = new Object[1];
                                                                    v20[0] = var30_17;
                                                                    v21 = new Object[2];
                                                                    v21[1] = var18_11;
                                                                    v21[0] = var48_25;
                                                                    v22 = ClientAccessor23.a(v20).g(v21);
                                                                    v23 = var45_22 * 2.0;
                                                                    if (var44_23 != null) break block73;
                                                                
                                                                    {
                                                                        v22 = v22 + v23;
                                                                        v23 = var49_26 != 0 ? var52_28 + var50_27 : 0.0;
                                                                    }
                                                                }
                                                                
                                                                v19.e = v22 + v23;
                                                                v26 = Notifications.x.z.a();
                                                                v27 = TopLeftTopRightMode.TopRight;
                                                                if (var44_23 != null) break block74;
                                                            
                                                                {
                                                                    if (v26 == v27) ** GOTO lbl140
                                                                }
                                                                v26 = Notifications.x.z.a();
                                                                v27 = TopLeftTopRightMode.BottomRight;
                                                            }
                                                            
                                                            if (v26 != v27) break block75;
lbl140:
                                                            // 2 sources

                                                            v30 = 1;
                                                            break block76;
                                                        
                                                        }
                                                        v30 = 0;
                                                    }
                                                    var56_30 = v30;
                                                    
                                                    v32 = var56_30;
                                                    if (var44_23 != null) break block77;
                                                
                                                    {
                                                        if (v32 == 0) break block78;
                                                    }
                                                    v32 = ClientComponent144.l.getWindow().getGuiScaledWidth();
                                                }
                                                v35 = (double)v32 - (var54_29 + 10.0) * (double)var7_2;
                                                break block87;
                                            }
                                            v35 = -var54_29 + (var54_29 + 10.0) * (double)var7_2;
                                        }
                                        var57_31 = v35;
                                        
                                        FloatState5.c(new Object[0]);
                                        v36 = new Object[5];
                                        v36[4] = this.e;
                                        v36[3] = var20_12;
                                        v36[2] = var54_29;
                                        v36[1] = var4_5;
                                        v36[0] = var57_31;
                                        ModuleHelper6.a(v36);
                                        if (var44_23 != null) break block79;
                                        if (var49_26 == 0) break block80;
                                    
                                        var59_32 = var57_31 + var45_22;
                                        var61_33 = var4_5 + this.e - var45_22 - var50_27;
                                        var63_34 = var54_29 - var45_22 * 2.0;
                                        var65_35 = var63_34 * (double)var6_3;
                                        
                                        if (!(var65_35 > 0.0)) break block80;
                                    
                                        var67_36 = Notifications.x.O.a(new Object[0]);
                                        
                                        v39 = new Object[1];
                                        v39[0] = var22_13;
                                        if (!ClientComponent145.a(v39)) break block81;
                                    
                                        {
                                            if (ClientComponent145.e == null) break block81;
                                        }
                                        v42 = true;
                                        break block88;
                                    }
                                    v42 = false;
                                }
                                var68_37 = v42;
                                
                                v43 = var68_37;
                            
                                {
                                    var69_38 = v43 == false || Notifications.x.S.a() != KeepAddMode.Off;
                                }
                                
                                v47 = var69_38;
                            
                                {
                                    if (!v47) break block82;
                                }
                                v50 = new Object[6];
                                v50[5] = var67_36;
                                v50[4] = var50_27;
                                v50[3] = var65_35;
                                v50[2] = var61_33;
                                v50[1] = var26_15;
                                v50[0] = var59_32;
                                FloatState5.g(v50);
                            }
                            
                            if (var68_37) {
                                v51 = new Object[1];
                                v51[0] = var28_16;
                                v52 = new Object[7];
                                v52[6] = var34_19;
                                v52[5] = Float.valueOf(var67_36.c);
                                v52[4] = var67_36.b.a(v51);
                                v52[3] = var50_27;
                                v52[2] = var65_35;
                                v52[1] = var61_33;
                                v52[0] = var59_32;
                                ClientComponent145.e.r(v52);
                            }
                        
                        }
                        v54 = new Object[1];
                        v54[0] = var24_14;
                        FloatState5.d(v54);
                        v55 = new Object[1];
                        v55[0] = var30_17;
                        v56 = new Object[1];
                        v56[0] = var36_20;
                        v57 = new Object[6];
                        v57[5] = var48_25;
                        v57[4] = Notifications.x.C.a(new Object[0]);
                        v57[3] = var4_5 + var45_22;
                        v57[2] = var57_31 + var45_22 + this.c.a(v56) + var45_22;
                        v57[1] = var47_24;
                        v57[0] = var32_18;
                        ClientAccessor23.a(v55).i(v57);
                    }
                    
                    v58 = this.c;
                    v59 = var57_31 + var45_22;
                    v60 = var4_5 + var45_22;
                    v61 = this.d;
                    v62 = YellowRedMode.Normal;
                    if (var44_23 != null) break block83;
                
                    {
                        if (v61 != v62) break block84;
                    }
                    v65 = Notifications.x.C.a(new Object[0]);
                    break block89;
                }
                v61 = this.d;
                v62 = YellowRedMode.Yellow;
            }
            
            v65 = v61 == v62 ? ISO88591CryptoHelper3.e : ISO88591CryptoHelper3.f;
        
        }
        var40_39 = var48_25;
        var41_40 = v65;
        var42_41 = v60;
        
        v67 = new Object[5];
        v67[4] = var40_39;
        v67[3] = var41_40;
        v67[2] = var42_41;
        v67[1] = var8_6;
        v67[0] = v59;
        v58.b(v67);
        v68 = new Object[1];
        v68[0] = var30_17;
        v69 = new Object[1];
        v69[0] = var10_7;
        ClientAccessor23.a(v68).n(v69);
        v70 = new Object[1];
        v70[0] = var16_10;
        LongState10.d(v70);
        if (ZkmStringPool.a("r", (long)-3829812121124390803L, (long)var2_4) != false) return;
        ZkmStringPool.a("r", (Object)new Module[1], (long)-3779911153697703686L, (long)var2_4);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void q(Object[] objectArray) {
        int n;
        long l;
        block7: {
            block8: {
                long l2 = (Long)objectArray[0];
                boolean bl = (Boolean)objectArray[1];
                long l3 = l2;
                l = l3 ^ 0x53A9988D5781L;
                long l4 = l3 ^ 0x3D0B6120D9DBL;
                CallSite callSite = ZkmStringPool.a("r", (long)4297814278772446292L, (long)l2);
                
                n = bl;
                if (callSite != null) break block7;
            
                {
                    if (n == false) break block8;
                }
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = new Object[0];
                objectArray2[2] = this.b;
                objectArray2[1] = this.a;
                objectArray2[0] = l4;
                ChatImpl.d(objectArray2);
                return;
            }
            n = (int)g;
        }
        Object[] objectArray3 = new Object[]{};
        String string = this.b;
        String string2 = this.a;
        int n2 = n;
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = objectArray3;
        objectArray4[3] = string;
        objectArray4[2] = string2;
        objectArray4[1] = n2;
        objectArray4[0] = l;
        ChatImpl.e(objectArray4);
    }

    @Override
    public double k(Object[] objectArray) {
        return this.e;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = 0x6E5DF6016928L ^ 0x6DF9B2AEBE5AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -8384409850213558210L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                g = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

