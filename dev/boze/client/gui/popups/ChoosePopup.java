/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui.popups;

import dev.boze.api.option.ColorOption;
import dev.boze.api.option.ColorOption$Value;
import dev.boze.api.render.ClientColor;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AddCloseMode;
import dev.boze.client.gui.GuiHelper14;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper8;
import dev.boze.client.gui.GuiHelper9;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.gui.components.GuiElement26;
import dev.boze.client.gui.components.GuiElement27;
import dev.boze.client.gui.components.GuiElement28;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.popups.AddPopup3;
import dev.boze.client.gui.popups.HSBPopup;
import dev.boze.client.gui.popups.HSBPopup2;
import dev.boze.client.gui.popups.HuePopup;
import dev.boze.client.gui.popups.StaticPopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ChoosePopup
extends AddPopup3 {
    private final ColorOption r;
    private final GuiElement26 s;
    private final GuiElement26 t;
    private static final long u = 10471762838282L;
    private static final Map x = new HashMap(13);

    /*
     * Unable to fully structure code
     */
    public ChoosePopup(long var1_1, ColorOption var3_2) {
        block6: {
            block7: {
                v0 = (var1_1 = ChoosePopup.u ^ var1_1) ^ 26909450310293L;
                var4_3 = (int)(v0 >>> 48);
                var5_4 = v0 << 16 >>> 16;
                var14_5 = ZkmStringPool.a("r", (long)2002838006774003979L, (long)var1_1);
                var7_6 = var3_2.isSingleOpacity() != false ? 1 : 2;
                var8_7 = 0.4;
                var10_8 = 0.125;
                var12_9 = AddCloseMode.TextAddClose;
                var13_10 = "Choose " + var3_2.name;
                super((char)var4_3, var13_10, var12_9, var10_8, var8_7, var7_6, var5_4);
                this.r = var3_2;
                this.s = new GuiElement27(this, var3_2.isSingleOpacity() != false ? "Opacity" : "Fill Opacity", 0.0, 0.0, 0.0, 0.0, var3_2);
                if (var14_5 == false) break block7;
                
                if (!var3_2.isSingleOpacity()) {
                    this.t = new GuiElement28(this, "Outline Opacity", 0.0, 0.0, 0.0, 0.0, var3_2);
                }
                ** GOTO lbl26
            
            }
            
            if (var14_5 != false) break block6;
lbl26:
            // 2 sources

            this.t = null;
        
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private List a(Object[] objectArray) {
        HashMap hashMap = Colors.x.y;
        synchronized (hashMap) {
            ArrayList arrayList = new ArrayList(Colors.x.y.keySet());
            Collections.sort(arrayList, String::compareToIgnoreCase);
            return arrayList;
        }
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return 1 + this.a(new Object[0]).size();
    }

    private String a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        long l2 = (l << 8 | (long)n << 56 >>> 56) ^ u;
        
        if (n2 == 0) {
            return "Default";
        }
    
        return (String)this.a(new Object[0]).get(n2 - 1);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private ClientComponent79 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (l = u ^ l) ^ 0x2C1B18FFE9D2L;
        
        if (n == 0) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = this.r.getDefaultValue().color;
            objectArray2[0] = l2;
            return this.b(objectArray2);
        }
    
        String string = (String)this.a(new Object[0]).get(n - 1);
        HashMap hashMap = Colors.x.y;
        synchronized (hashMap) {
            return (ClientComponent79)Colors.x.y.get(string);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void p(Object[] objectArray) {
        boolean bl;
        long l;
        double d;
        double d2;
        double d3;
        double d4;
        block23: {
            String string;
            long l2;
            block24: {
                boolean bl2;
                ClientComponent79 clientComponent79;
                CallSite callSite;
                long l3;
                long l4;
                long l5;
                block22: {
                    boolean bl3;
                    String string2;
                    block20: {
                        block21: {
                            String string3;
                            boolean bl4;
                            block25: {
                                ColorOption$Value colorOption$Value;
                                block18: {
                                    block19: {
                                        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                                        bl4 = ((Integer)objectArray[1]).intValue();
                                        d4 = (Double)objectArray[2];
                                        d3 = (Double)objectArray[3];
                                        l5 = (Long)objectArray[4];
                                        d2 = (Double)objectArray[5];
                                        d = (Double)objectArray[6];
                                        long l6 = l5;
                                        long l7 = l6 ^ 0x6A01120872D0L;
                                        long l8 = l7 >>> 8;
                                        int n = (int)(l7 << 56 >>> 56);
                                        long l9 = l6 ^ 0x44F4C6532DC8L;
                                        l2 = l6 ^ 0x13A882999587L;
                                        l = l6 ^ 0x1E43821EE14L;
                                        l4 = l6 ^ 0x3E6046D45C80L;
                                        l3 = l6 ^ 0x5A5F8A4B74C2L;
                                        Object[] objectArray2 = new Object[3];
                                        objectArray2[2] = bl4 ? 1 : 0;
                                        objectArray2[1] = (int)((byte)n);
                                        objectArray2[0] = l8;
                                        string = this.a(objectArray2);
                                        callSite = ZkmStringPool.a("r", (long)5726351978575994639L, (long)l5);
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = bl4 ? 1 : 0;
                                        objectArray3[0] = l9;
                                        clientComponent79 = this.a(objectArray3);
                                        
                                        colorOption$Value = this.r.getValue();
                                        if (callSite != false) break block18;
                                    
                                        {
                                            if (colorOption$Value.name != null) break block19;
                                        }
                                        string3 = "_default";
                                        break block25;
                                    }
                                    colorOption$Value = this.r.getValue();
                                }
                                string3 = colorOption$Value.name;
                            }
                            string2 = string3;
                            
                            bl3 = bl4;
                            if (callSite != false) break block20;
                            if (bl3) break block21;
                        
                            bl3 = true;
                            break block20;
                        }
                        bl3 = false;
                    }
                    bl = bl3;
                    
                    bl2 = bl;
                    if (callSite != false) break block22;
                
                    {
                        bl2 = bl2 ? (boolean)string2.startsWith("_default") : (boolean)string.equals(string2);
                    }
                }
                boolean bl5 = bl2;
                
                Object[] objectArray4 = new Object[6];
                objectArray4[5] = bl5;
                objectArray4[4] = d;
                objectArray4[3] = l3;
                objectArray4[2] = d2;
                objectArray4[1] = d3;
                objectArray4[0] = d4;
                GuiHelper14.c(objectArray4);
                if (callSite != false) break block23;
            
                {
                    if (clientComponent79 == null) break block24;
                }
                Object[] objectArray5 = new Object[5];
                objectArray5[4] = l4;
                objectArray5[3] = clientComponent79;
                objectArray5[2] = d;
                objectArray5[1] = d3;
                objectArray5[0] = d4;
                GuiHelper14.a(objectArray5);
            }
            Object[] objectArray6 = new Object[5];
            objectArray6[4] = l2;
            objectArray6[3] = d;
            objectArray6[2] = d3;
            objectArray6[1] = d4;
            objectArray6[0] = string;
            GuiHelper14.b(objectArray6);
        }
        if (!bl) {
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = d;
            objectArray7[0] = d3;
            double d5 = GuiHelper9.d(objectArray7);
            GuiIcon[] guiIconArray = new GuiIcon[]{GuiIcon.DELETE, GuiIcon.DUPLICATE, GuiIcon.EDIT};
            Object[] objectArray8 = new Object[5];
            objectArray8[4] = l;
            objectArray8[3] = guiIconArray;
            objectArray8[2] = d5;
            objectArray8[1] = d2;
            objectArray8[0] = d4;
            GuiHelper8.b(objectArray8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] var1_1) {
        block87: {
            block94: {
                block96: {
                    block95: {
                        block91: {
                            block93: {
                                block92: {
                                    block90: {
                                        block89: {
                                            block78: {
                                                block86: {
                                                    block81: {
                                                        block83: {
                                                            block84: {
                                                                block82: {
                                                                    block80: {
                                                                        block97: {
                                                                            block77: {
                                                                                block76: {
                                                                                    block75: {
                                                                                        var17_2 = (Integer)var1_1[0];
                                                                                        var14_3 = (Long)var1_1[1];
                                                                                        ((Integer)var1_1[2]).intValue();
                                                                                        var2_4 = (Double)var1_1[3];
                                                                                        var4_5 = (Double)var1_1[4];
                                                                                        var6_6 = (Double)var1_1[5];
                                                                                        var8_7 = (Double)var1_1[6];
                                                                                        var10_8 = (Double)var1_1[7];
                                                                                        var12_9 = (Double)var1_1[8];
                                                                                        v0 = var14_3;
                                                                                        var18_10 = v0 ^ 129302207347527L;
                                                                                        var20_11 = v0 ^ 33682372999109L;
                                                                                        var22_12 = v0 ^ 87981220729247L;
                                                                                        var24_13 = v0 ^ 99571396280275L;
                                                                                        var26_14 = v0 ^ 102441355780213L;
                                                                                        var28_15 = v0 ^ 100409495921298L;
                                                                                        var30_16 = v0 ^ 128714381748221L;
                                                                                        var32_17 = v0 ^ 85063293228991L;
                                                                                        v1 = v0 ^ 84005204735655L;
                                                                                        var34_18 = (int)(v1 >>> 48);
                                                                                        var35_19 = (int)(v1 << 16 >>> 32);
                                                                                        var36_20 = (int)(v1 << 48 >>> 48);
                                                                                        v2 = v0 ^ 139575384329863L;
                                                                                        var37_21 = v2 >>> 8;
                                                                                        var39_22 = (int)(v2 << 56 >>> 56);
                                                                                        var40_23 = v0 ^ 53014173053649L;
                                                                                        var42_24 = v0 ^ 29827515856354L;
                                                                                        var44_25 = v0 ^ 54204338710079L;
                                                                                        var46_26 = ZkmStringPool.a("r", (long)-923516956716620968L, (long)var14_3);
                                                                                        
                                                                                        if (var17_2 != 0) break block75;
                                                                                        v3 = "_default";
                                                                                        break block76;
                                                                                    
                                                                                    }
                                                                                    v5 = new Object[3];
                                                                                    v5[2] = var17_2;
                                                                                    v5[1] = (int)((byte)var39_22);
                                                                                    v5[0] = var37_21;
                                                                                    v3 = this.a(v5);
                                                                                }
                                                                                var47_27 = v3;
                                                                                v6 = new Object[2];
                                                                                v6[1] = var17_2;
                                                                                v6[0] = var22_12;
                                                                                var48_28 = this.a(v6);
                                                                                
                                                                                if (var17_2 != 0) break block77;
                                                                            
                                                                                v8 = true;
                                                                                break block97;
                                                                            }
                                                                            v8 = false;
                                                                        }
                                                                        var49_29 = v8;
                                                                        v9 = new Object[2];
                                                                        v9[1] = var8_7;
                                                                        v9[0] = var4_5;
                                                                        var50_30 = GuiHelper9.d(v9);
                                                                        v10 = var49_29;
                                                                        {
                                                                            catch (MatchException v11) {
                                                                                throw ZkmStringPool.a("r", (Object)v11, (long)-922415216187552842L, (long)var14_3);
                                                                            }
                                                                        }
                                                                        if (v10) break block78;
                                                                        v12 = new Object[4];
                                                                        v12[3] = 0;
                                                                        v12[2] = var6_6;
                                                                        v12[1] = var2_4;
                                                                        v12[0] = var40_23;
                                                                        v13 = new Object[5];
                                                                        v13[4] = var50_30;
                                                                        v13[3] = GuiHelper9.c(v12);
                                                                        v13[2] = var12_9;
                                                                        v13[1] = var32_17;
                                                                        v13[0] = var10_8;
                                                                        v14 = GuiHelper9.b(v13);
                                                                        break block80;
                                                                        catch (MatchException v15) {
                                                                            throw ZkmStringPool.a("r", (Object)v15, (long)-922415216187552842L, (long)var14_3);
                                                                        }
                                                                    }
                                                                    if (!v14) break block81;
                                                                    break block82;
                                                                    catch (MatchException v16) {
                                                                        throw ZkmStringPool.a("r", (Object)v16, (long)-922415216187552842L, (long)var14_3);
                                                                    }
                                                                }
                                                                
                                                                if (var48_28 == null) break block83;
                                                                break block84;
                                                                catch (MatchException v17) {
                                                                    throw ZkmStringPool.a("r", (Object)v17, (long)-922415216187552842L, (long)var14_3);
                                                                }
                                                            
                                                            }
                                                            v19 = new Object[1];
                                                            v19[0] = var24_13;
                                                            var48_28.c(v19);
                                                        }
                                                        var52_31 = Colors.x.y;
                                                        synchronized (var52_31) {
                                                            Colors.x.y.remove(var47_27);
                                                        }
                                                        v20 = var47_27.equals(this.r.getValue().name);
                                                        {
                                                            catch (MatchException v21) {
                                                                throw ZkmStringPool.a("r", (Object)v21, (long)-922415216187552842L, (long)var14_3);
                                                            }
                                                        }
                                                        
                                                        if (v20) {
                                                            this.r.reset();
                                                        }
                                                    
                                                        GuiHelper9.a(new Object[0]);
                                                        return true;
                                                    }
                                                    v23 = new Object[4];
                                                    v23[3] = 1;
                                                    v23[2] = var6_6;
                                                    v23[1] = var2_4;
                                                    v23[0] = var40_23;
                                                    v24 = new Object[5];
                                                    v24[4] = var50_30;
                                                    v24[3] = GuiHelper9.c(v23);
                                                    v24[2] = var12_9;
                                                    v24[1] = var32_17;
                                                    v24[0] = var10_8;
                                                    
                                                    if (!GuiHelper9.b(v24)) break block86;
                                                
                                                    var52_32 = this.p;
                                                    v26 = this.p;
                                                    {
                                                        catch (MatchException v27) {
                                                            throw ZkmStringPool.a("r", (Object)v27, (long)-922415216187552842L, (long)var14_3);
                                                        }
                                                    }
                                                    
                                                    if (!v26.isEmpty()) break block87;
                                                    v28 = "Copy_Of_" + var47_27;
                                                
                                                    var52_32 = v28;
                                                    var53_35 = Colors.x.y;
                                                    synchronized (var53_35) {
                                                        ** break block98
                                                    }
                                                }
                                                v30 = new Object[4];
                                                v30[3] = 2;
                                                v30[2] = var6_6;
                                                v30[1] = var2_4;
                                                v30[0] = var40_23;
                                                v31 = new Object[5];
                                                v31[4] = var50_30;
                                                v31[3] = GuiHelper9.c(v30);
                                                v31[2] = var12_9;
                                                v31[1] = var32_17;
                                                v31[0] = var10_8;
                                                
                                                
                                                if (!GuiHelper9.b(v31)) break block78;
                                            
                                                v33 = var48_28 instanceof IntState5;
                                                ** GOTO lbl214
                                            
                                                var52_33 = (IntState5)var48_28;
                                                
                                                v36 = new Object[3];
                                                v36[2] = new HuePopup((char)var34_18, var47_27, var35_19, (short)var36_20, var52_33, this);
                                                v36[1] = this;
                                                v36[0] = var42_24;
                                                ClickGuiScreen.j.b(v36);
                                                return true;
lbl228:
                                                // 1 sources

                                                v37 = var48_28 instanceof ISO88591CryptoHelper2;
                                            
                                                
                                                if (v37) {
                                                }
                                                ** GOTO lbl247
                                            
                                                var53_36 = (ISO88591CryptoHelper2)var48_28;
                                                
                                                v40 = new Object[3];
                                                v40[2] = new HSBPopup(var44_25, var47_27, var53_36, this);
                                                v40[1] = this;
                                                v40[0] = var42_24;
                                                ClickGuiScreen.j.b(v40);
                                                return true;
lbl247:
                                                // 1 sources

                                                v41 = var48_28 instanceof LYr4ZbCryptoHelper;
                                            
                                                
                                                if (v41 == false) return true;
                                            
                                                var54_39 = (LYr4ZbCryptoHelper)var48_28;
                                                v44 = new Object[3];
                                                v44[2] = new HSBPopup2(var47_27, var54_39, var20_11, this);
                                                v44[1] = this;
                                                v44[0] = var42_24;
                                                ClickGuiScreen.j.b(v44);
                                                return true;
                                            }
                                            v45 = new Object[7];
                                            v45[6] = var8_7;
                                            v45[5] = var30_16;
                                            v45[4] = var6_6;
                                            v45[3] = var4_5;
                                            v45[2] = var2_4;
                                            v45[1] = var12_9;
                                            v45[0] = var10_8;
                                            
                                            if (GuiHelper9.a(v45) == false) return false;
                                        
                                            var52_34 = this.r.getValue().fillOpacity;
                                            
                                            if (!this.r.isSingleOpacity()) break block89;
                                            ** GOTO lbl292
                                        
                                        }
                                        v48 = var53_37 = this.r.getValue().outlineOpacity;
                                    }
                                    if (!var49_29) ** GOTO lbl326
                                    v50 = new Object[2];
                                    v50[1] = this.r.getDefaultValue().color;
                                    v50[0] = var18_10;
                                    var54_40 = this.b(v50);
                                    
                                    if (var54_40 == null) break block91;
                                    if (!this.r.isSingleOpacity()) break block92;
                                    ** GOTO lbl313
                                
                                }
                                v52 = new ColorOption$Value("_default", new StringState("_default", var54_40, var26_14), var52_34, var53_37);
                            }
                            var55_42 = v52;
                            this.r.setValue(var55_42);
                        }
                        
                        break block94;
lbl326:
                        // 1 sources

                        if (var48_28 == null) break block94;
                        ** GOTO lbl331
                    
                    }
                    v56 = new ColorOption$Value(var47_27, new StringState(var47_27, var48_28, var26_14), var52_34, var53_37);
                }
                var54_41 = v56;
                this.r.setValue(var54_41);
            }
            GuiHelper9.a(new Object[0]);
            return true;
lbl-1000:
            // 1 sources

            {
                while (Colors.x.y.containsKey(var52_32)) {
                    var52_32 = (String)var52_32 + "_";
                    
                
                }
            }
        }
        var53_35 = Colors.x.y;
        synchronized (var53_35) {
            if (!Colors.x.y.containsKey(var52_32)) {
                v59 = new Object[3];
                v59[2] = var52_32;
                v59[1] = var48_28;
                v59[0] = var28_15;
                var54_38 = this.c(v59);
                
                if (var54_38 != null) {
                    Colors.x.y.put(var52_32, var54_38);
                    GuiHelper9.a(new Object[0]);
                }
            
            }
        }
        this.p = "";
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void s(Object[] objectArray) {
        block6: {
            GuiElement26 guiElement26;
            long l;
            GuiGraphicsExtractor guiGraphicsExtractor;
            block5: {
                guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                double d = (Double)objectArray[1];
                double d2 = (Double)objectArray[2];
                long l2 = (Long)objectArray[3];
                l = l2 ^ 0x204376C3A1A2L;
                this.s.c = this.b + GuiHelper4.a * 12.0;
                CallSite callSite = ZkmStringPool.a("r", (long)7362603921936594522L, (long)l2);
                
                this.s.d = d;
                this.s.e = this.d - GuiHelper4.a * 24.0;
                this.s.f = d2;
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = Float.valueOf(0.0f);
                objectArray2[3] = 0;
                objectArray2[2] = 0;
                objectArray2[1] = guiGraphicsExtractor;
                objectArray2[0] = l;
                this.s.a(objectArray2);
                guiElement26 = this.t;
                if (callSite != false) break block5;
            
                {
                    if (guiElement26 == null) break block6;
                }
                this.t.c = this.b + GuiHelper4.a * 12.0;
                this.t.d = d + d2 + GuiHelper4.a * 2.0;
                this.t.e = this.d - GuiHelper4.a * 24.0;
                this.t.f = d2;
                guiElement26 = this.t;
            }
            Object[] objectArray3 = new Object[5];
            objectArray3[4] = Float.valueOf(0.0f);
            objectArray3[3] = 0;
            objectArray3[2] = 0;
            objectArray3[1] = guiGraphicsExtractor;
            objectArray3[0] = l;
            guiElement26.a(objectArray3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        long l;
        int n;
        double d;
        double d2;
        block17: {
            GuiElement26 guiElement26;
            CallSite callSite;
            long l2;
            long l3;
            block15: {
                block16: {
                    d2 = (Double)objectArray[0];
                    l3 = (Long)objectArray[1];
                    d = (Double)objectArray[2];
                    n = (Integer)objectArray[3];
                    long l4 = l3;
                    l = l4 ^ 0L;
                    l2 = l4 ^ 0x689166E0E5CBL;
                    callSite = ZkmStringPool.a("r", (long)-1094829742150311751L, (long)l3);
                    
                    guiElement26 = this.s;
                    if (callSite != false) break block15;
                
                    {
                        Object[] objectArray2 = new Object[4];
                        objectArray2[3] = n;
                        objectArray2[2] = d;
                        objectArray2[1] = d2;
                        objectArray2[0] = l2;
                        if (!guiElement26.a(objectArray2)) break block16;
                        return true;
                    }
                }
                
                guiElement26 = this.t;
            
            }
            
            if (guiElement26 == null) break block17;
        
            {
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n;
                objectArray3[2] = d;
                objectArray3[1] = d2;
                objectArray3[0] = l2;
                bl = this.t.a(objectArray3);
                if (callSite != false) return bl;
                if (!bl) break block17;
                return true;
            }
        }
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = n;
        objectArray4[2] = d;
        objectArray4[1] = l;
        objectArray4[0] = d2;
        bl = super.a(objectArray4);
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        boolean bl;
        long l;
        double d;
        double d2;
        int n;
        double d3;
        double d4;
        block17: {
            GuiElement26 guiElement26;
            CallSite callSite;
            long l2;
            long l3;
            block15: {
                block16: {
                    d4 = (Double)objectArray[0];
                    d3 = (Double)objectArray[1];
                    n = (Integer)objectArray[2];
                    d2 = (Double)objectArray[3];
                    l3 = (Long)objectArray[4];
                    d = (Double)objectArray[5];
                    long l4 = l3;
                    l2 = l4 ^ 0x3739B19293C8L;
                    l = l4 ^ 0L;
                    callSite = ZkmStringPool.a("r", (long)3932382478825575506L, (long)l3);
                    
                    guiElement26 = this.s;
                    if (callSite == false) break block15;
                
                    {
                        Object[] objectArray2 = new Object[6];
                        objectArray2[5] = d;
                        objectArray2[4] = d2;
                        objectArray2[3] = n;
                        objectArray2[2] = d3;
                        objectArray2[1] = d4;
                        objectArray2[0] = l2;
                        if (!guiElement26.b(objectArray2)) break block16;
                        return true;
                    }
                }
                
                guiElement26 = this.t;
            
            }
            
            if (guiElement26 == null) break block17;
        
            {
                Object[] objectArray3 = new Object[6];
                objectArray3[5] = d;
                objectArray3[4] = d2;
                objectArray3[3] = n;
                objectArray3[2] = d3;
                objectArray3[1] = d4;
                objectArray3[0] = l2;
                bl = this.t.b(objectArray3);
                if (callSite == false) return bl;
                if (!bl) break block17;
                return true;
            }
        }
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = d;
        objectArray4[4] = l;
        objectArray4[3] = d2;
        objectArray4[2] = n;
        objectArray4[1] = d3;
        objectArray4[0] = d4;
        bl = super.b(objectArray4);
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x7D7B490779B0L;
        long l4 = l2 ^ 0xE1440488D7DL;
        HashMap hashMap2 = Colors.x.y;
        synchronized (hashMap2) {
            block11: {
                block12: {
                    HashMap hashMap2;
                    block14: {
                        CallSite callSite = ZkmStringPool.a("r", (long)4591947826816376185L, (long)l);
                        if (callSite == false) break block11;
                        {
                            catch (MatchException matchException) {
                                throw ZkmStringPool.a("r", (Object)matchException, (long)4566802188361402340L, (long)l);
                            }
                        }
                        if (this.p.isEmpty()) break block12;
                        hashMap2 = Colors.x.y;
                        break block14;
                        catch (MatchException matchException) {
                            throw ZkmStringPool.a("r", (Object)matchException, (long)4566802188361402340L, (long)l);
                        }
                    }
                    
                    block15: {
                        if (hashMap2.containsKey(this.p)) break block12;
                        break block15;
                        catch (MatchException matchException) {
                            throw ZkmStringPool.a("r", (Object)matchException, (long)4566802188361402340L, (long)l);
                        }
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = new StaticPopup(l4, this, this.p);
                    objectArray2[1] = this;
                    objectArray2[0] = l3;
                    ClickGuiScreen.j.b(objectArray2);
                    this.p = "";
                
                }
            }
            return;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private ClientComponent79 b(Object[] objectArray) {
        String string;
        ClientColor clientColor;
        block12: {
            ClientColor clientColor2;
            block13: {
                CallSite callSite;
                long l;
                block10: {
                    block11: {
                        l = (Long)objectArray[0];
                        clientColor2 = (ClientColor)objectArray[1];
                        l = u ^ l;
                        callSite = ZkmStringPool.a("r", (long)-8383738245578954394L, (long)l);
                        
                        clientColor = clientColor2;
                        if (callSite == false) break block10;
                        if (!(clientColor instanceof StringState)) break block11;
                    
                        StringState stringState = (StringState)clientColor2;
                        return stringState.a(new Object[0]);
                    }
                    clientColor = clientColor2;
                }
                if (callSite == false) break block12;
                {
                    catch (MatchException matchException) {
                        throw ZkmStringPool.a("r", (Object)matchException, (long)-8394832709554359301L, (long)l);
                    }
                }
                
                if (clientColor != null) break block13;
                return null;
            
            }
            clientColor = clientColor2;
        }
        if ((string = clientColor.getIdentifier()) != null) {
            HashMap hashMap = Colors.x.y;
            synchronized (hashMap) {
                return (ClientComponent79)Colors.x.y.get(string);
            }
        }
        return new IntState5(255, 255, 255);
    }

    private ClientComponent79 c(Object[] objectArray) {
        boolean bl;
        long l;
        String string;
        ClientComponent79 clientComponent79;
        block9: {
            long l2;
            block10: {
                CallSite callSite;
                long l3;
                block7: {
                    block8: {
                        l2 = (Long)objectArray[0];
                        clientComponent79 = (ClientComponent79)objectArray[1];
                        string = (String)objectArray[2];
                        long l4 = l2 = u ^ l2;
                        l3 = l4 ^ 0x4F046071659L;
                        l = l4 ^ 0x621B106570E4L;
                        callSite = ZkmStringPool.a("r", (long)-7893731835612630861L, (long)l2);
                        
                        bl = clientComponent79 instanceof IntState5;
                        if (callSite == false) break block7;
                        if (!bl) break block8;
                    
                        IntState5 intState5 = (IntState5)clientComponent79;
                        return intState5.c(new Object[0]);
                    }
                    bl = clientComponent79 instanceof ISO88591CryptoHelper2;
                }
                
                if (callSite == false) break block9;
                if (!bl) break block10;
            
                ISO88591CryptoHelper2 iSO88591CryptoHelper2 = (ISO88591CryptoHelper2)clientComponent79;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l3;
                return iSO88591CryptoHelper2.b(objectArray2);
            }
            
            bl = clientComponent79 instanceof LYr4ZbCryptoHelper;
        
        }
        if (bl) {
            LYr4ZbCryptoHelper lYr4ZbCryptoHelper = (LYr4ZbCryptoHelper)clientComponent79;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = string;
            objectArray3[0] = l;
            return lYr4ZbCryptoHelper.b(objectArray3);
        }
        return null;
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

