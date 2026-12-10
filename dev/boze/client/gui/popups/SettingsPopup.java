/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AddCloseMode;
import dev.boze.client.gui.GuiHelper14;
import dev.boze.client.gui.GuiHelper8;
import dev.boze.client.gui.GuiHelper9;
import dev.boze.client.gui.components.ClientComponent79;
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
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SettingsPopup
extends AddPopup3 {
    private final HashMap r;
    private static final long s = 113041025357135L;

    public SettingsPopup(String string, HashMap hashMap, long l) {
        long l2 = (l = s ^ l) ^ 0x6D20D6D7C370L;
        super(l2, string, AddCloseMode.TextAddClose, 0.125, 0.4);
        this.r = hashMap;
    }

    private List a(Object[] objectArray) {
        return this.r.keySet().stream().sorted().collect(Collectors.toList());
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.r.size();
    }

    @Override
    public void p(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n = (Integer)objectArray[1];
        double d = (Double)objectArray[2];
        double d2 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d3 = (Double)objectArray[5];
        double d4 = (Double)objectArray[6];
        long l2 = l;
        long l3 = l2 ^ 0x13A882999587L;
        long l4 = l2 ^ 0x1E43821EE14L;
        long l5 = l2 ^ 0x3E6046D45C80L;
        long l6 = l2 ^ 0x5A5F8A4B74C2L;
        String string = (String)this.a(new Object[0]).get(n);
        ClientComponent79 clientComponent79 = (ClientComponent79)this.r.get(string);
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = false;
        objectArray2[4] = d4;
        objectArray2[3] = l6;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        GuiHelper14.c(objectArray2);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = l5;
        objectArray3[3] = clientComponent79;
        objectArray3[2] = d4;
        objectArray3[1] = d2;
        objectArray3[0] = d;
        GuiHelper14.a(objectArray3);
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = l3;
        objectArray4[3] = d4;
        objectArray4[2] = d2;
        objectArray4[1] = d;
        objectArray4[0] = string + " [" + clientComponent79.a(new Object[0]) + "]";
        GuiHelper14.b(objectArray4);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = d4;
        objectArray5[0] = d2;
        double d5 = GuiHelper9.d(objectArray5);
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l4;
        objectArray6[3] = new GuiIcon[]{GuiIcon.DELETE, GuiIcon.DUPLICATE, GuiIcon.EDIT};
        objectArray6[2] = d5;
        objectArray6[1] = d3;
        objectArray6[0] = d;
        GuiHelper8.b(objectArray6);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] var1_1) {
        block56: {
            block55: {
                block52: {
                    block57: {
                        block53: {
                            block51: {
                                var16_2 = (Integer)var1_1[0];
                                var14_3 = (Long)var1_1[1];
                                ((Integer)var1_1[2]).intValue();
                                var2_4 = (Double)var1_1[3];
                                var4_5 = (Double)var1_1[4];
                                var6_6 = (Double)var1_1[5];
                                var8_7 = (Double)var1_1[6];
                                var10_8 = (Double)var1_1[7];
                                var12_9 = (Double)var1_1[8];
                                v0 = var14_3;
                                var18_10 = v0 ^ 94712818399169L;
                                v1 = v0 ^ 84005204735655L;
                                var20_11 = (int)(v1 >>> 48);
                                var21_12 = (int)(v1 << 16 >>> 32);
                                var22_13 = (int)(v1 << 48 >>> 48);
                                var23_14 = v0 ^ 53014173053649L;
                                var25_15 = v0 ^ 33682372999109L;
                                var27_16 = v0 ^ 99571396280275L;
                                var29_17 = v0 ^ 29827515856354L;
                                var31_18 = v0 ^ 54204338710079L;
                                var33_19 = v0 ^ 53667185496444L;
                                var35_20 = v0 ^ 85063293228991L;
                                var38_21 = (String)this.a(new Object[0]).get(var16_2);
                                var37_22 = ZkmStringPool.a("r", (long)-923516956716620968L, (long)var14_3);
                                v2 = new Object[2];
                                v2[1] = var8_7;
                                v2[0] = var4_5;
                                var39_23 = GuiHelper9.d(v2);
                                
                                v3 = new Object[4];
                                v3[3] = 0;
                                v3[2] = var6_6;
                                v3[1] = var2_4;
                                v3[0] = var23_14;
                                v4 = new Object[5];
                                v4[4] = var39_23;
                                v4[3] = GuiHelper9.c(v3);
                                v4[2] = var12_9;
                                v4[1] = var35_20;
                                v4[0] = var10_8;
                                if (!GuiHelper9.b(v4)) break block51;
                            
                                var41_24 = (ClientComponent79)this.r.get(var38_21);
                                v6 = new Object[1];
                                v6[0] = var27_16;
                                var41_24.c(v6);
                                var42_27 = Colors.x.y;
                                synchronized (var42_27) {
                                    Colors.x.y.remove(var38_21);
                                    return true;
                                }
                            }
                            v7 = new Object[4];
                            v7[3] = 1;
                            v7[2] = var6_6;
                            v7[1] = var2_4;
                            v7[0] = var23_14;
                            v8 = new Object[5];
                            v8[4] = var39_23;
                            v8[3] = GuiHelper9.c(v7);
                            v8[2] = var12_9;
                            v8[1] = var35_20;
                            v8[0] = var10_8;
                            
                            if (!GuiHelper9.b(v8)) break block52;
                        
                            var41_25 = this.p;
                            v10 = this.p;
                            {
                                catch (MatchException v11) {
                                    throw ZkmStringPool.a("r", (Object)v11, (long)-989237492094137348L, (long)var14_3);
                                }
                                ** try [egrp 4[TRYBLOCK] [7 : 589->619)] { 
lbl101:
                                // 1 sources

                                if (!v10.isEmpty()) break block53;
                                v12 = var38_21 + "_";
                            }
lbl104:
                            // 1 sources

                            catch (MatchException v13) {
                                throw ZkmStringPool.a("r", (Object)v13, (long)-989237492094137348L, (long)var14_3);
                            }
                            var41_25 = v12;
                            var42_28 = Colors.x.y;
                            synchronized (var42_28) {
                                while (Colors.x.y.containsKey(var41_25)) {
                                    var41_25 = (String)var41_25 + "_";
                                    
                                
                                }
                            }
                        }
                        var42_28 = Colors.x.y;
                        synchronized (var42_28) {
                            block54: {
                                if (Colors.x.y.containsKey(var41_25)) break block57;
                                var43_29 = (ClientComponent79)this.r.get(var38_21);
                                
                                if (var43_29 instanceof IntState5) {
                                }
                                ** GOTO lbl129
                            
                                var44_30 /* !! */  = ((IntState5)var43_29).c(new Object[0]);
                                
                                break block54;
lbl129:
                                // 1 sources

                                v16 = var43_29 instanceof ISO88591CryptoHelper2;
                            
                                
                                if (v16) {
                                }
                                ** GOTO lbl145
                            
                                v19 = new Object[1];
                                v19[0] = var18_10;
                                var44_30 /* !! */  = ((ISO88591CryptoHelper2)var43_29).b(v19);
                                
                                break block54;
lbl145:
                                // 1 sources

                                v20 = var43_29 instanceof LYr4ZbCryptoHelper;
                            
                                
                                if (v20) {
                                }
                                ** GOTO lbl162
                            
                                v23 = new Object[2];
                                v23[1] = var41_25;
                                v23[0] = var33_19;
                                var44_30 /* !! */  = ((LYr4ZbCryptoHelper)var43_29).b(v23);
                                
                                break block54;
lbl162:
                                // 1 sources

                                this.p = "";
                                return true;
                            
                            }
                            Colors.x.y.put(var41_25, var44_30 /* !! */ );
                            GuiHelper9.a(new Object[0]);
                        }
                    }
                    this.p = "";
                    return true;
                }
                v25 = new Object[4];
                v25[3] = 2;
                v25[2] = var6_6;
                v25[1] = var2_4;
                v25[0] = var23_14;
                v26 = new Object[5];
                v26[4] = var39_23;
                v26[3] = GuiHelper9.c(v25);
                v26[2] = var12_9;
                v26[1] = var35_20;
                v26[0] = var10_8;
                
                if (GuiHelper9.b(v26) == false) return false;
            
                var41_26 = (ClientComponent79)this.r.get(var38_21);
                
                v28 = var41_26 instanceof IntState5;
            
                {
                    if (!v28) break block55;
                }
                v32 = new Object[3];
                v32[2] = new HuePopup((char)var20_11, var38_21, var21_12, (short)var22_13, (IntState5)var41_26, this);
                v32[1] = this;
                v32[0] = var29_17;
                ClickGuiScreen.j.b(v32);
                return true;
            }
            v33 = var41_26 instanceof ISO88591CryptoHelper2;
            
            
            if (!v33) break block56;
        
            v35 = new Object[3];
            v35[2] = new HSBPopup(var31_18, var38_21, (ISO88591CryptoHelper2)var41_26, this);
            v35[1] = this;
            v35[0] = var29_17;
            ClickGuiScreen.j.b(v35);
            return true;
        
        }
        
        
        if (var41_26 instanceof LYr4ZbCryptoHelper == false) return true;
    
        v39 = new Object[3];
        v39[2] = new HSBPopup2(var38_21, (LYr4ZbCryptoHelper)var41_26, var25_15, this);
        v39[1] = this;
        v39[0] = var29_17;
        ClickGuiScreen.j.b(v39);
        return true;
    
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
                        CallSite callSite = ZkmStringPool.a("r", (long)4574923172870156042L, (long)l);
                        if (callSite != false) break block11;
                        {
                            catch (MatchException matchException) {
                                throw ZkmStringPool.a("r", (Object)matchException, (long)4474295333781817262L, (long)l);
                            }
                        }
                        if (this.p.isEmpty()) break block12;
                        hashMap2 = Colors.x.y;
                        break block14;
                        catch (MatchException matchException) {
                            throw ZkmStringPool.a("r", (Object)matchException, (long)4474295333781817262L, (long)l);
                        }
                    }
                    
                    block15: {
                        if (hashMap2.containsKey(this.p)) break block12;
                        break block15;
                        catch (MatchException matchException) {
                            throw ZkmStringPool.a("r", (Object)matchException, (long)4474295333781817262L, (long)l);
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

