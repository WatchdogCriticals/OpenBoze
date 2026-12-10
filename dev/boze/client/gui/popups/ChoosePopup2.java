/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ALLSimpleMode;
import dev.boze.client.enums.AddCloseMode;
import dev.boze.client.gui.GuiHelper14;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper8;
import dev.boze.client.gui.GuiHelper9;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.gui.components.GuiElement26;
import dev.boze.client.gui.components.GuiElement30;
import dev.boze.client.gui.components.GuiElement31;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.popups.AddPopup3;
import dev.boze.client.gui.popups.HSBPopup;
import dev.boze.client.gui.popups.HSBPopup2;
import dev.boze.client.gui.popups.HuePopup;
import dev.boze.client.gui.popups.StaticPopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ChoosePopup2
extends AddPopup3 {
    private final ClientColorBindingImpl r;
    private final GuiElement26 s;
    private final GuiElement26 t;
    private static final long u = 108112311354622L;
    private static final Map x = new HashMap(13);

    /*
     * Unable to fully structure code
     */
    public ChoosePopup2(ClientColorBindingImpl var1_1, long var2_2) {
        block6: {
            block7: {
                v0 = (var2_2 = ChoosePopup2.u ^ var2_2) ^ 72972201524087L;
                var4_3 = (int)(v0 >>> 48);
                var5_4 = v0 << 16 >>> 16;
                var14_5 = ZkmStringPool.a("r", (long)8281377484647342746L, (long)var2_2);
                var7_6 = var1_1.o != false ? 1 : 2;
                var8_7 = 0.4;
                var10_8 = 0.125;
                var12_9 = AddCloseMode.TextAddClose;
                var13_10 = "Choose " + var1_1.a;
                super((char)var4_3, var13_10, var12_9, var10_8, var8_7, var7_6, var5_4);
                this.r = var1_1;
                this.s = new GuiElement30(this, var1_1.o != false ? "Opacity" : "Fill Opacity", 0.0, 0.0, 0.0, 0.0, var1_1);
                if (var14_5 != false) break block7;
                
                if (!var1_1.o) {
                    this.t = new GuiElement31(this, "Outline Opacity", 0.0, 0.0, 0.0, 0.0, var1_1);
                }
                ** GOTO lbl26
            
            }
            
            if (var14_5 == false) break block6;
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
            return Colors.x.y.entrySet().stream().filter(entry -> {
                long l = u ^ 0x27B878A27ECFL;
                long l2 = l ^ 0x1FA1F0786C15L;
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = (ClientComponent79)entry.getValue();
                return this.r.h(objectArray);
            }).map(Map.Entry::getKey).sorted().collect(Collectors.toList());
        }
    }

    @Override
    public int a(Object[] objectArray) {
        int n;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                long l2 = l ^ 0x129FA37BCE17L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2515521021801263776L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = this.r.q;
                n = this.r.h(objectArray2);
                if (callSite != false) break block2;
                if (n == 0) break block3;
            
                n = 1;
                break block2;
            }
            n = 0;
        }
        int n2 = n;
        return n2 += this.a(new Object[0]).size();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String a(Object[] objectArray) {
        int n;
        int n2;
        long l;
        block8: {
            block9: {
                l = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                long l2 = (l = u ^ l) ^ 0x6E3386C691F9L;
                CallSite callSite = ZkmStringPool.a("r", (long)-9009048248979074418L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = this.r.q;
                n = this.r.h(objectArray2);
                if (callSite != false) break block8;
            
                if (n != 0) break block9;
                return (String)this.a(new Object[0]).get(n2);
            }
            n = n2;
        }
        
        if (n == 0) {
            return "Default";
        }
    
        String string = (String)this.a(new Object[0]).get(n2 - 1);
        return string;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private ClientComponent79 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (l = u ^ l) ^ 0x7199F1DA83A8L;
        HashMap hashMap = Colors.x.y;
        synchronized (hashMap) {
            ClientComponent79 clientComponent79;
            int n2;
            block7: {
                block8: {
                    CallSite callSite = ZkmStringPool.a("r", (long)-8039781132171480404L, (long)l);
                    
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l2;
                    objectArray2[0] = this.r.q;
                    n2 = this.r.h(objectArray2);
                    if (callSite == false) break block7;
                    if (n2 != 0) break block8;
                
                    return (ClientComponent79)Colors.x.y.get(this.a(new Object[0]).get(n));
                }
                n2 = n;
            }
            
            clientComponent79 = n2 == 0 ? this.r.q : (ClientComponent79)Colors.x.y.get(this.a(new Object[0]).get(n - 1));
        
            return clientComponent79;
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
        block39: {
            ArrayList<GuiIcon> arrayList;
            double d;
            long l;
            double d2;
            double d3;
            block40: {
                boolean bl;
                block41: {
                    double d4;
                    double d5;
                    CallSite callSite;
                    ClientComponent79 clientComponent79;
                    long l2;
                    block37: {
                        double d6;
                        double d7;
                        block38: {
                            boolean bl2;
                            String string;
                            long l3;
                            long l4;
                            long l5;
                            long l6;
                            int n;
                            block36: {
                                block35: {
                                    int n2;
                                    block34: {
                                        ClientColorBindingImpl clientColorBindingImpl;
                                        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                                        n = (Integer)objectArray[1];
                                        d3 = (Double)objectArray[2];
                                        d7 = (Double)objectArray[3];
                                        l2 = (Long)objectArray[4];
                                        d2 = (Double)objectArray[5];
                                        d6 = (Double)objectArray[6];
                                        long l7 = l2;
                                        l6 = l7 ^ 0x13A882999587L;
                                        l = l7 ^ 0x1E43821EE14L;
                                        long l8 = l7 ^ 0x1AC25535C97FL;
                                        long l9 = l7 ^ 0x5682229DB2EL;
                                        l5 = l7 ^ 0x3E6046D45C80L;
                                        l4 = l7 ^ 0x16A208195C78L;
                                        l3 = l7 ^ 0x5A5F8A4B74C2L;
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = n;
                                        objectArray2[0] = l8;
                                        string = this.a(objectArray2);
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = n;
                                        objectArray3[0] = l9;
                                        clientComponent79 = this.a(objectArray3);
                                        callSite = ZkmStringPool.a("r", (long)5726351978575994639L, (long)l2);
                                        
                                        n2 = n;
                                        if (callSite != false) break block34;
                                    
                                        {
                                            if (n2 != 0) break block35;
                                            clientColorBindingImpl = this.r;
                                        }
                                        Object[] objectArray4 = new Object[2];
                                        objectArray4[1] = l4;
                                        objectArray4[0] = this.r.q;
                                        n2 = clientColorBindingImpl.h(objectArray4) ? 1 : 0;
                                    }
                                    
                                    if (n2 == 0) break block35;
                                    bl2 = this.r.a((Object[])new Object[0]).a.startsWith("_default");
                                    break block36;
                                
                                }
                                bl2 = this.r.a((Object[])new Object[0]).a.equals(string);
                            }
                            boolean bl3 = bl2;
                            
                            Object[] objectArray5 = new Object[6];
                            objectArray5[5] = bl3;
                            objectArray5[4] = d6;
                            objectArray5[3] = l3;
                            objectArray5[2] = d2;
                            objectArray5[1] = d7;
                            objectArray5[0] = d3;
                            GuiHelper14.c(objectArray5);
                            d5 = d3;
                            d4 = d7;
                            if (callSite != false) break block37;
                        
                            {
                                Object[] objectArray6 = new Object[5];
                                objectArray6[4] = l5;
                                objectArray6[3] = clientComponent79;
                                objectArray6[2] = d6;
                                objectArray6[1] = d4;
                                objectArray6[0] = d5;
                                GuiHelper14.a(objectArray6);
                                Object[] objectArray7 = new Object[5];
                                objectArray7[4] = l6;
                                objectArray7[3] = d6;
                                objectArray7[2] = d7;
                                objectArray7[1] = d3;
                                objectArray7[0] = string;
                                GuiHelper14.b(objectArray7);
                                if (n != 0) break block38;
                                Object[] objectArray8 = new Object[2];
                                objectArray8[1] = l4;
                                objectArray8[0] = this.r.q;
                                if (this.r.h(objectArray8)) break block39;
                            }
                        }
                        d5 = d7;
                        d4 = d6;
                    }
                    Object[] objectArray9 = new Object[2];
                    objectArray9[1] = d4;
                    objectArray9[0] = d5;
                    d = GuiHelper9.d(objectArray9);
                    arrayList = new ArrayList<GuiIcon>();
                    
                    arrayList.add(GuiIcon.DELETE);
                    bl = arrayList.add(GuiIcon.DUPLICATE);
                    if (callSite != false) break block40;
                
                    {
                        if (this.r.a(new Object[0]) == ALLSimpleMode.ALL) break block41;
                        if (this.r.a(new Object[0]) != ALLSimpleMode.SIMPLE) break block40;
                    }
                    if (clientComponent79 instanceof LYr4ZbCryptoHelper) break block40;
                }
                bl = arrayList.add(GuiIcon.EDIT);
            }
            Object[] objectArray10 = new Object[5];
            objectArray10[4] = l;
            objectArray10[3] = arrayList.toArray(new GuiIcon[0]);
            objectArray10[2] = d;
            objectArray10[1] = d2;
            objectArray10[0] = d3;
            GuiHelper8.b(objectArray10);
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
        block98: {
            block95: {
                block92: {
                    block94: {
                        block97: {
                            block93: {
                                block91: {
                                    block90: {
                                        block89: {
                                            block86: {
                                                block88: {
                                                    var4_2 = (Integer)var1_1[0];
                                                    var2_3 = (Long)var1_1[1];
                                                    ((Integer)var1_1[2]).intValue();
                                                    var5_4 = (Double)var1_1[3];
                                                    var7_5 = (Double)var1_1[4];
                                                    var9_6 = (Double)var1_1[5];
                                                    var11_7 = (Double)var1_1[6];
                                                    var13_8 = (Double)var1_1[7];
                                                    var15_9 = (Double)var1_1[8];
                                                    v0 = var2_3;
                                                    var18_10 = v0 ^ 22626564391195L;
                                                    var20_11 = v0 ^ 33682372999109L;
                                                    var22_12 = v0 ^ 99571396280275L;
                                                    var24_13 = v0 ^ 129169775468937L;
                                                    var26_14 = v0 ^ 53667185496444L;
                                                    var28_15 = v0 ^ 19346094188409L;
                                                    var30_16 = v0 ^ 128714381748221L;
                                                    var32_17 = v0 ^ 2553209348143L;
                                                    var34_18 = v0 ^ 85063293228991L;
                                                    var36_19 = v0 ^ 94712818399169L;
                                                    v1 = v0 ^ 84005204735655L;
                                                    var38_20 = (int)(v1 >>> 48);
                                                    var39_21 = (int)(v1 << 16 >>> 32);
                                                    var40_22 = (int)(v1 << 48 >>> 48);
                                                    var41_23 = v0 ^ 53014173053649L;
                                                    var43_24 = v0 ^ 29827515856354L;
                                                    var45_25 = v0 ^ 54204338710079L;
                                                    var47_26 = v0 ^ 15608616744232L;
                                                    var49_27 = ZkmStringPool.a("r", (long)-923516956716620968L, (long)var2_3);
                                                    v2 = var4_2;
                                                    {
                                                        catch (MatchException v3) {
                                                            throw ZkmStringPool.a("r", (Object)v3, (long)-1041345262232354467L, (long)var2_3);
                                                        }
                                                    }
                                                    if (v2 != 0) break block86;
                                                    
                                                    v4 = new Object[2];
                                                    v4[1] = var32_17;
                                                    v4[0] = this.r.q;
                                                    v5 = this.r.h(v4);
                                                    break block88;
                                                    catch (MatchException v6) {
                                                        throw ZkmStringPool.a("r", (Object)v6, (long)-1041345262232354467L, (long)var2_3);
                                                    }
                                                
                                                }
                                                
                                                if (!v5) break block86;
                                                v8 = "_default";
                                                break block89;
                                            
                                            }
                                            v10 = new Object[2];
                                            v10[1] = var4_2;
                                            v10[0] = var47_26;
                                            v8 = this.a(v10);
                                        }
                                        var50_28 = v8;
                                        v11 = new Object[2];
                                        v11[1] = var4_2;
                                        v11[0] = var28_15;
                                        var51_29 = this.a(v11);
                                        v12 = new Object[2];
                                        v12[1] = var11_7;
                                        v12[0] = var7_5;
                                        var52_30 = GuiHelper9.d(v12);
                                        v13 = var4_2;
                                        {
                                            catch (MatchException v14) {
                                                throw ZkmStringPool.a("r", (Object)v14, (long)-1041345262232354467L, (long)var2_3);
                                            }
                                        }
                                        if (v13 == 0) {
                                            break block90;
                                        }
                                        ** GOTO lbl104
                                    }
                                    v15 = new Object[2];
                                    v15[1] = var32_17;
                                    v15[0] = this.r.q;
                                    v16 = this.r.h(v15);
                                    break block91;
                                    catch (MatchException v17) {
                                        throw ZkmStringPool.a("r", (Object)v17, (long)-1041345262232354467L, (long)var2_3);
                                    }
                                }
                                
                                block101: {
                                    if (v16) break block92;
                                    break block101;
                                    catch (MatchException v18) {
                                        throw ZkmStringPool.a("r", (Object)v18, (long)-1041345262232354467L, (long)var2_3);
                                    }
                                }
                                v19 = new Object[4];
                                v19[3] = 0;
                                v19[2] = var9_6;
                                v19[1] = var5_4;
                                v19[0] = var41_23;
                                v20 = new Object[5];
                                v20[4] = var52_30;
                                v20[3] = GuiHelper9.c(v19);
                                v20[2] = var15_9;
                                v20[1] = var34_18;
                                v20[0] = var13_8;
                                v21 = GuiHelper9.b(v20);
                            
                                
                                if (!v21) break block93;
                            
                                var54_31 = Colors.x.y;
                                synchronized (var54_31) {
                                    v24 = new Object[1];
                                    v24[0] = var22_12;
                                    var51_29.c(v24);
                                    Colors.x.y.remove(var50_28);
                                }
                                v25 = this.r.a((Object[])new Object[0]).a.equals(var50_28);
                                {
                                    catch (MatchException v26) {
                                        throw ZkmStringPool.a("r", (Object)v26, (long)-1041345262232354467L, (long)var2_3);
                                    }
                                }
                                
                                if (v25 == false) return true;
                                v27 = new Object[1];
                                v27[0] = var24_13;
                                this.r.b(v27);
                                return true;
                            
                            }
                            v29 = new Object[4];
                            v29[3] = 1;
                            v29[2] = var9_6;
                            v29[1] = var5_4;
                            v29[0] = var41_23;
                            v30 = new Object[5];
                            v30[4] = var52_30;
                            v30[3] = GuiHelper9.c(v29);
                            v30[2] = var15_9;
                            v30[1] = var34_18;
                            v30[0] = var13_8;
                            
                            if (!GuiHelper9.b(v30)) break block94;
                        
                            var54_32 = this.p;
                            v32 = this.p.isEmpty();
                            {
                                catch (MatchException v33) {
                                    throw ZkmStringPool.a("r", (Object)v33, (long)-1041345262232354467L, (long)var2_3);
                                }
                            }
                            if (!v32) break block95;
                            
                            v34 = var50_28.equals("_default");
                            break block97;
                            catch (MatchException v35) {
                                throw ZkmStringPool.a("r", (Object)v35, (long)-1041345262232354467L, (long)var2_3);
                            }
                        
                        }
                        
                        v37 = v34 != false ? this.r.a : var50_28;
                    
                        var54_32 = "Copy_Of_" + v37;
                        var55_33 = Colors.x.y;
                        synchronized (var55_33) {
                            ** break block102
                        }
                    }
                    v39 = new Object[4];
                    v39[3] = 2;
                    v39[2] = var9_6;
                    v39[1] = var5_4;
                    v39[0] = var41_23;
                    v40 = new Object[5];
                    v40[4] = var52_30;
                    v40[3] = GuiHelper9.c(v39);
                    v40[2] = var15_9;
                    v40[1] = var34_18;
                    v40[0] = var13_8;
                    
                    
                    if (!GuiHelper9.b(v40)) break block92;
                
                    v42 = var51_29 instanceof IntState5;
                    ** GOTO lbl236
                
                    
                    
                    if (v47) {
                    }
                    ** GOTO lbl273
                
                    v50 = new Object[3];
                    v50[2] = new HSBPopup(var45_25, var50_28, (ISO88591CryptoHelper2)var51_29, this);
                    v50[1] = this;
                    v50[0] = var43_24;
                    ClickGuiScreen.j.b(v50);
                    return true;
                
                    
                    
                    if (v52 == false) return true;
                
                    v55 = new Object[3];
                    v55[2] = new HSBPopup2(var50_28, (LYr4ZbCryptoHelper)var51_29, var20_11, this);
                    v55[1] = this;
                    v55[0] = var43_24;
                    ClickGuiScreen.j.b(v55);
                    return true;
                
                }
                v57 = new Object[7];
                v57[6] = var11_7;
                v57[5] = var30_16;
                v57[4] = var9_6;
                v57[3] = var7_5;
                v57[2] = var5_4;
                v57[1] = var15_9;
                v57[0] = var13_8;
                
                
                if (GuiHelper9.a(v57) == false) return false;
            
                v59 = new Object[2];
                v59[1] = new StringState9(var50_28, var51_29, this.r.a((Object[])new Object[0]).c, this.r.a((Object[])new Object[0]).d);
                v59[0] = var18_10;
                this.r.c(v59);
                GuiHelper9.a(new Object[0]);
                return true;
            
lbl-1000:
                // 1 sources

                {
                    while (Colors.x.y.containsKey(var54_32)) {
                        var54_32 = (String)var54_32 + "_";
                        
                    
                    }
                }
            }
            var55_33 = Colors.x.y;
            synchronized (var55_33) {
                block100: {
                    block99: {
                        if (Colors.x.y.containsKey(var54_32)) break block98;
                        {
                            catch (MatchException v62) {
                                throw ZkmStringPool.a("r", (Object)v62, (long)-1041345262232354467L, (long)var2_3);
                            }
                        }
                        
                        if (var51_29 instanceof IntState5) {
                            break block99;
                        }
                        ** GOTO lbl348
                    
                    }
                    var56_34 /* !! */  = ((IntState5)var51_29).c(new Object[0]);
                    
                    break block100;
lbl348:
                    // 1 sources

                    v64 = var51_29 instanceof ISO88591CryptoHelper2;
                
                    
                    if (v64) {
                    }
                    ** GOTO lbl364
                
                    v67 = new Object[1];
                    v67[0] = var36_19;
                    var56_34 /* !! */  = ((ISO88591CryptoHelper2)var51_29).b(v67);
                    
                    break block100;
lbl364:
                    // 1 sources

                    v68 = var51_29 instanceof LYr4ZbCryptoHelper;
                
                    
                    if (v68) {
                    }
                    ** GOTO lbl381
                
                    v71 = new Object[2];
                    v71[1] = var54_32;
                    v71[0] = var26_14;
                    var56_34 /* !! */  = ((LYr4ZbCryptoHelper)var51_29).b(v71);
                    
                    break block100;
lbl381:
                    // 1 sources

                    this.p = "";
                    return true;
                
                }
                Colors.x.y.put(var54_32, var56_34 /* !! */ );
                GuiHelper9.a(new Object[0]);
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
            ChoosePopup2 choosePopup2;
            long l;
            GuiGraphicsExtractor guiGraphicsExtractor;
            block5: {
                guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                double d = (Double)objectArray[1];
                double d2 = (Double)objectArray[2];
                long l2 = (Long)objectArray[3];
                l = l2 ^ 0x204376C3A1A2L;
                this.s.c = this.b + GuiHelper4.a * 12.0;
                this.s.d = d;
                CallSite callSite = ZkmStringPool.a("r", (long)7415666177483539497L, (long)l2);
                
                this.s.e = this.d - GuiHelper4.a * 24.0;
                this.s.f = d2;
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = Float.valueOf(0.0f);
                objectArray2[3] = 0;
                objectArray2[2] = 0;
                objectArray2[1] = guiGraphicsExtractor;
                objectArray2[0] = l;
                this.s.a(objectArray2);
                choosePopup2 = this;
                if (callSite == false) break block5;
            
                {
                    if (choosePopup2.r.o) break block6;
                }
                this.t.c = this.b + GuiHelper4.a * 12.0;
                this.t.d = d + d2 + GuiHelper4.a * 2.0;
                this.t.e = this.d - GuiHelper4.a * 24.0;
                this.t.f = d2;
                choosePopup2 = this;
            }
            Object[] objectArray3 = new Object[5];
            objectArray3[4] = Float.valueOf(0.0f);
            objectArray3[3] = 0;
            objectArray3[2] = 0;
            objectArray3[1] = guiGraphicsExtractor;
            objectArray3[0] = l;
            choosePopup2.t.a(objectArray3);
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
        block19: {
            boolean bl2;
            CallSite callSite;
            long l2;
            long l3;
            block17: {
                block18: {
                    d2 = (Double)objectArray[0];
                    l3 = (Long)objectArray[1];
                    d = (Double)objectArray[2];
                    n = (Integer)objectArray[3];
                    long l4 = l3;
                    l = l4 ^ 0L;
                    l2 = l4 ^ 0x689166E0E5CBL;
                    callSite = ZkmStringPool.a("r", (long)-1149853328872729910L, (long)l3);
                    
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = n;
                    objectArray2[2] = d;
                    objectArray2[1] = d2;
                    objectArray2[0] = l2;
                    bl = this.s.a(objectArray2);
                    if (callSite == false) break block17;
                
                    {
                        if (!bl) break block18;
                        return true;
                    }
                }
                bl = this.r.o;
            }
            
            if (callSite == false) return bl;
        
            {
                if (bl) break block19;
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n;
                objectArray3[2] = d;
                objectArray3[1] = d2;
                objectArray3[0] = l2;
                bl2 = this.t.a(objectArray3);
            }
            if (bl2) {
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
        block19: {
            boolean bl2;
            CallSite callSite;
            long l2;
            long l3;
            block17: {
                block18: {
                    d4 = (Double)objectArray[0];
                    d3 = (Double)objectArray[1];
                    n = (Integer)objectArray[2];
                    d2 = (Double)objectArray[3];
                    l3 = (Long)objectArray[4];
                    d = (Double)objectArray[5];
                    long l4 = l3;
                    l2 = l4 ^ 0x3739B19293C8L;
                    l = l4 ^ 0L;
                    callSite = ZkmStringPool.a("r", (long)3915358005368645153L, (long)l3);
                    
                    Object[] objectArray2 = new Object[6];
                    objectArray2[5] = d;
                    objectArray2[4] = d2;
                    objectArray2[3] = n;
                    objectArray2[2] = d3;
                    objectArray2[1] = d4;
                    objectArray2[0] = l2;
                    bl = this.s.b(objectArray2);
                    if (callSite != false) break block17;
                
                    {
                        if (!bl) break block18;
                        return true;
                    }
                }
                bl = this.r.o;
            }
            
            if (callSite != false) return bl;
        
            {
                if (bl) break block19;
                Object[] objectArray3 = new Object[6];
                objectArray3[5] = d;
                objectArray3[4] = d2;
                objectArray3[3] = n;
                objectArray3[2] = d3;
                objectArray3[1] = d4;
                objectArray3[0] = l2;
                bl2 = this.t.b(objectArray3);
            }
            if (bl2) {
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
     * Unable to fully structure code
     */
    @Override
    public void r(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        v0 = var2_2;
        v1 = v0 ^ 46443479497461L;
        var4_3 = (int)(v1 >>> 48);
        var5_4 = (int)(v1 << 16 >>> 32);
        var6_5 = (int)(v1 << 48 >>> 48);
        var7_6 = v0 ^ 137968459676080L;
        var9_7 = v0 ^ 15480140631421L;
        var12_8 = Colors.x.y;
        synchronized (var12_8) {
            block14: {
                block16: {
                    var11_9 = ZkmStringPool.a("r", (long)4591947826816376185L, (long)var2_2);
                    if (this.p.isEmpty()) break block14;
                    {
                        catch (MatchException v2) {
                            throw ZkmStringPool.a("r", (Object)v2, (long)4458001075733073167L, (long)var2_2);
                        }
                    }
                    v3 = Colors.x.y;
                    if (v3.containsKey(this.p)) break block14;
                    break block16;
                    catch (MatchException v4) {
                        throw ZkmStringPool.a("r", (Object)v4, (long)4458001075733073167L, (long)var2_2);
                    }
                }
                
                block17: {
                    break block17;
                    catch (MatchException v5) {
                        throw ZkmStringPool.a("r", (Object)v5, (long)4458001075733073167L, (long)var2_2);
                    }
                }
                if (this.r.a(new Object[0]) == ALLSimpleMode.STATIC) {
                }
                ** GOTO lbl50
            
                var13_10 = new IntState5(148, 123, 211);
                
                v7 = new Object[3];
                v7[2] = new HuePopup((char)var4_3, this.p, var5_4, (short)var6_5, var13_10, this);
                v7[1] = this;
                v7[0] = var7_6;
                ClickGuiScreen.j.b(v7);
                this.p = "";
                break block14;
lbl50:
                // 1 sources

                v8 = new Object[3];
                v8[2] = new StaticPopup(var9_7, this, this.p);
                v8[1] = this;
                v8[0] = var7_6;
                ClickGuiScreen.j.b(v8);
                v9 = this;
            
                v9.p = "";
            }
        }
    }

    public ClientColorBindingImpl a(Object[] objectArray) {
        return this.r;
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

