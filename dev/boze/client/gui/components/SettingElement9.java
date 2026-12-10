/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.DoubleState4;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState10;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SettingElement9
extends GuiHelper4
implements MinecraftAccessor {
    public String i = "";
    private boolean j = false;
    public boolean k = true;
    private double m;
    private double n;
    private double o;
    private double p;
    private static final Map s = new HashMap(13);

    public SettingElement9(String string, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(string, guiHelper4, d, d2, d3, d4);
    }

    public boolean g(Object[] objectArray) {
        return this.j;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        String string;
        String string2;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        int n;
        int n2;
        GuiGraphicsExtractor guiGraphicsExtractor;
        long l9;
        block21: {
            long l10;
            block20: {
                long l11;
                block18: {
                    CallSite callSite;
                    double d;
                    double d2;
                    GuiIcon guiIcon;
                    long l12;
                    long l13;
                    long l14;
                    block22: {
                        block19: {
                            l9 = (Long)objectArray[0];
                            guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                            n2 = (Integer)objectArray[2];
                            n = (Integer)objectArray[3];
                            float f = ((Float)objectArray[4]).floatValue();
                            long l15 = l9;
                            l8 = l15 ^ 0x78A65755D918L;
                            l14 = l15 ^ 0x162A829FA522L;
                            long l16 = l15 ^ 0x1115EA8D80F4L;
                            long l17 = l15 ^ 0x628A06C3C0B3L;
                            l7 = l15 ^ 0x369141A5F9E5L;
                            l6 = l15 ^ 0x60D8FB84C0FAL;
                            l11 = l15 ^ 0x673732B58DD8L;
                            l5 = l15 ^ 0x6BF0D72E5C25L;
                            l13 = l15 ^ 0x65940391D5FFL;
                            l10 = l15 ^ 0x7AA03220802L;
                            l4 = l15 ^ 0x2E058EC17720L;
                            l3 = l15 ^ 0x6CDCCBF78B20L;
                            l2 = l15 ^ 0x28D5457A569FL;
                            l = l15 ^ 0x67DB84E8A30EL;
                            l12 = l15 ^ 0xFAE3E5EFDD0L;
                            CallSite callSite2 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)l9);
                            
                            if (!this.j) {
                                return;
                            }
                        
                            FloatState5.c(new Object[0]);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l2;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l16;
                            objectArray3[0] = a * 0.5;
                            ClientAccessor23.a(objectArray2).k(objectArray3);
                            Object[] objectArray4 = new Object[7];
                            objectArray4[6] = this.g;
                            objectArray4[5] = this.f;
                            objectArray4[4] = l5;
                            objectArray4[3] = this.e;
                            objectArray4[2] = this.d;
                            objectArray4[1] = (double)n;
                            objectArray4[0] = (double)n2;
                            
                            
                            if (!SettingElement9.f(objectArray4)) break block18;
                        
                        
                            {
                                Object[] objectArray5 = new Object[2];
                                objectArray5[1] = l17;
                                objectArray5[0] = a * 0.5;
                                LongState10.b(objectArray5);
                                guiIcon = GuiIcon.LOCK;
                                Object[] objectArray6 = new Object[1];
                                objectArray6[0] = l12;
                                d2 = this.m = this.d + this.f - GuiIcon.LOCK.a(objectArray6) - a * 6.0;
                                Object[] objectArray7 = new Object[1];
                                objectArray7[0] = l14;
                                d = this.n = this.e + this.g * 0.5 - LongState10.a(objectArray7) * 0.5;
                                if (!DoubleState4.d) break block19;
                            }
                            callSite = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l9);
                            break block22;
                        }
                        callSite = ZkmStringPool.a("r", (Object)new Object[0], (long)1453055346187997700L, (long)l9);
                    }
                    Object[] objectArray8 = new Object[4];
                    objectArray8[3] = callSite;
                    objectArray8[2] = l13;
                    objectArray8[1] = d;
                    objectArray8[0] = d2;
                    guiIcon.a(objectArray8);
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l12;
                    this.o = GuiIcon.LOCK.a(objectArray9);
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l14;
                    this.p = LongState10.a(objectArray10);
                }
                
                if (ZkmStringPool.a("r", (Object)new Object[0], (long)1662621187200841189L, (long)l9) == false) break block20;
                Object[] objectArray11 = new Object[8];
                objectArray11[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1528678256491428829L, (long)l9);
                objectArray11[6] = l11;
                objectArray11[5] = this.g * 0.5;
                objectArray11[4] = 15;
                objectArray11[3] = this.g;
                objectArray11[2] = this.f;
                objectArray11[1] = this.e;
                objectArray11[0] = this.d;
                FloatState5.n(objectArray11);
                break block21;
            
            }
            Object[] objectArray12 = new Object[6];
            objectArray12[5] = ZkmStringPool.a("r", (Object)new Object[0], (long)1528678256491428829L, (long)l9);
            objectArray12[4] = this.g;
            objectArray12[3] = this.f;
            objectArray12[2] = this.e;
            objectArray12[1] = l10;
            objectArray12[0] = this.d;
            FloatState5.g(objectArray12);
        }
        
        string2 = this.i;
        string = System.currentTimeMillis() % 1000L > 500L ? "_" : "";
    
        String string3 = string2 + string;
        
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l2;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l2;
        Object[] objectArray15 = new Object[2];
        objectArray15[1] = this.i;
        objectArray15[0] = l4;
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l2;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l8;
        Object[] objectArray18 = new Object[5];
        objectArray18[4] = l;
        objectArray18[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l9);
        objectArray18[2] = this.e + this.g * 0.5 - ClientAccessor23.a(objectArray16).h(objectArray17) * 0.5;
        objectArray18[1] = this.d + this.f * 0.5 - ClientAccessor23.a(objectArray14).f(objectArray15) * 0.5;
        objectArray18[0] = string3;
        ClientAccessor23.a(objectArray13).j(objectArray18);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l6;
        FloatState5.d(objectArray19);
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l2;
        Object[] objectArray21 = new Object[2];
        objectArray21[1] = l3;
        objectArray21[0] = guiGraphicsExtractor;
        ClientAccessor23.a(objectArray20).o(objectArray21);
        Object[] objectArray22 = new Object[7];
        objectArray22[6] = this.g;
        objectArray22[5] = this.f;
        objectArray22[4] = l5;
        objectArray22[3] = this.e;
        objectArray22[2] = this.d;
        objectArray22[1] = (double)n;
        objectArray22[0] = (double)n2;
        if (!SettingElement9.f(objectArray22)) return;
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l7;
        LongState10.d(objectArray23);
        return;
    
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
            d2 = (Double)objectArray[0];
            d = (Double)objectArray[1];
            long l2 = (Long)objectArray[2];
            n = (Integer)objectArray[3];
            long l3 = l2;
            long l4 = l3 ^ 0x7AF7606A4840L;
            l = l3 ^ 0L;
            CallSite callSite = ZkmStringPool.a("r", (long)194776995417134371L, (long)l2);
            
            Object[] objectArray2 = new Object[7];
            objectArray2[6] = this.p;
            objectArray2[5] = this.o;
            objectArray2[4] = l4;
            objectArray2[3] = this.n;
            objectArray2[2] = this.m;
            objectArray2[1] = d;
            objectArray2[0] = d2;
            bl = SettingElement9.f(objectArray2);
            if (callSite == null) return bl;
        
            {
                if (!bl) break block19;
                if (n != 0) break block19;
            }
            
            bl2 = DoubleState4.d = !DoubleState4.d;
        
            {
                if (!bl2) return true;
            }
            this.d = (double)SettingElement9.l.getWindow().getGuiScaledWidth() * 0.5 - this.f * 0.5;
            this.e = (double)SettingElement9.l.getWindow().getGuiScaledHeight() - this.g * 0.5 - GuiHelper4.a * 24.0;
            DoubleState4.e = -1.0;
            DoubleState4.f = -1.0;
            return true;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = n;
        objectArray3[2] = l;
        objectArray3[1] = d;
        objectArray3[0] = d2;
        bl = super.a(objectArray3);
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] var1_1) {
        block19: {
            block20: {
                var9_2 = (Double)var1_1[0];
                var11_3 = (Double)var1_1[1];
                var8_4 = (Integer)var1_1[2];
                var2_5 = (Double)var1_1[3];
                var4_6 = (Double)var1_1[4];
                var6_7 = (Long)var1_1[5];
                v0 = var6_7;
                var13_8 = v0 ^ 38626544189501L;
                var15_9 = v0 ^ 0L;
                var17_10 = ZkmStringPool.a("r", (long)5390427718009085278L, (long)var6_7);
                
                v1 = new Object[7];
                v1[6] = this.g;
                v1[5] = this.f;
                v1[4] = var13_8;
                v1[3] = this.e;
                v1[2] = this.d;
                v1[1] = var11_3;
                v1[0] = var9_2;
                v2 = SettingElement9.f(v1);
                if (var17_10 == null) break block19;
            
                {
                    if (!v2) break block20;
                    ** if (DoubleState4.d) goto lbl58
                }
lbl-1000:
                // 1 sources

                {
                    if (var8_4 == 0) {
                        this.d += var2_5;
                        this.e += var4_6;
                        DoubleState4.e = this.d;
                        DoubleState4.f = this.e;
                        return true;
                    }
                }
            }
            v9 = new Object[6];
            v9[5] = var15_9;
            v9[4] = var4_6;
            v9[3] = var2_5;
            v9[2] = var8_4;
            v9[1] = var11_3;
            v9[0] = var9_2;
            v2 = super.b(v9);
        }
        return v2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] var1_1) {
        block121: {
            block126: {
                block125: {
                    block123: {
                        block122: {
                            block119: {
                                block118: {
                                    block124: {
                                        block117: {
                                            var5_2 = (Long)var1_1[0];
                                            var3_3 = (Integer)var1_1[1];
                                            var2_4 = (Integer)var1_1[2];
                                            var4_5 = (Integer)var1_1[3];
                                            v0 = var5_2;
                                            var7_6 = v0 ^ 118303559203952L;
                                            var9_7 = v0 ^ 88135219653350L;
                                            var11_8 = v0 ^ 0L;
                                            var13_9 = v0 ^ 37976092028117L;
                                            var15_10 = ZkmStringPool.a("r", (long)-2565086930743571466L, (long)var5_2);
                                            
                                            v1 = new Object[1];
                                            v1[0] = var9_7;
                                            if (ClickGuiScreen.j.a(v1) != null) {
                                                v2 = new Object[4];
                                                v2[3] = var4_5;
                                                v2[2] = var2_4;
                                                v2[1] = var3_3;
                                                v2[0] = var11_8;
                                                return super.d(v2);
                                            }
                                        
                                            
                                            v4 = var3_3;
                                            v5 = 70;
                                        
                                            {
                                                if (v4 != v5) break block117;
                                            }
                                            
                                            if ((var4_5 & 10) == 0) break block117;
                                        
                                            v9 = true;
                                            break block124;
                                        }
                                        v9 = false;
                                    }
                                    var16_11 = v9;
                                    
                                    v10 = var3_3;
                                
                                    {
                                        if (v10 == 257) ** GOTO lbl-1000
                                    }
                                    
                                    
                                    if (!var16_11) break block118;
                                
                                
lbl-1000:
                                    // 2 sources

                                    {
                                        this.j = this.j == false;
                                    }
                                    this.i = "";
                                    return true;
                                }
                                
                                
                                if (this.j) break block119;
                            
                            
                                if (ZkmStringPool.a("r", (Object)new Object[0], (long)-2335647977166259286L, (long)var5_2) != false && var3_3 != 256 && var3_3 != 261) {
                                    if (this.k) {
                                        this.k = false;
                                        v28 = new Object[3];
                                        v28[2] = var3_3;
                                        v28[1] = true;
                                        v28[0] = var13_9;
                                        if (ZkmStringPool.a("r", (Object)new Object[0], (long)-2468213498768721078L, (long)var5_2).b(v28)) {
                                            return true;
                                        }
                                    }
                                    this.j = true;
                                    this.i = "";
                                }
                            }
                            
                            
                            if (!this.j) break block121;
                        
                        
                            {
                                if (var3_3 != 259) break block122;
                            }
                            if (this.i.isEmpty() != false) return true;
                            this.i = this.i.substring(0, this.i.length() - 1);
                            return true;
                        }
                        
                        
                        if (var3_3 != 256) break block123;
                    
                    
                        {
                            this.j = false;
                            if (ZkmStringPool.a("r", (Object)new Object[0], (long)-2539825379900750861L, (long)var5_2) != false) return true;
                            return false;
                        }
                    }
                    
                    
                    if (var3_3 == 261) {
                    }
                    ** GOTO lbl-1000
                
                    this.i = "";
                    return true;
                
lbl-1000:
                    // 1 sources

                    {
                        var17_12 = GLFW.glfwGetKeyName((int)var3_3, (int)var2_4);
                    }
                    
                    if (var17_12 == null) return true;
                
                    {
                        if (var17_12.length() != 1) return true;
                    }
                    v49 = new Object[2];
                    v49[1] = var7_6;
                    v49[0] = 340;
                    if (ClientComponent112.a(v49)) break block125;
                    v50 = new Object[2];
                    v50[1] = var7_6;
                    v50[0] = 344;
                    if (!ClientComponent112.a(v50)) break block126;
                }
                var17_12 = var17_12.toUpperCase();
            }
            this.i = this.i + var17_12;
            return true;
        }
        v51 = new Object[4];
        v51[3] = var4_5;
        v51[2] = var2_4;
        v51[1] = var3_3;
        v51[0] = var11_8;
        return super.d(v51);
    }
}

