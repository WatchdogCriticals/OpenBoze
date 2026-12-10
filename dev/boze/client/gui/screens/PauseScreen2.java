/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.screens.PauseScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.input.KeyEvent
 *  net.minecraft.client.input.MouseButtonEvent
 *  net.minecraft.network.chat.Component
 */
package dev.boze.client.gui.screens;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GuihudMode;
import dev.boze.client.gui.components.ClientComponent46;
import dev.boze.client.systems.modules.client.BreakReminder;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.TtfGuiHelper;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class PauseScreen2
extends Screen
implements MinecraftAccessor {
    private static final StringState9 a;
    private StringState9 b = null;
    private double c;
    private double d;
    private double e;
    private double f;
    public double g;
    public double h;
    private static final long i;
    private static final Map m;

    public PauseScreen2() {
        super((Component)Component.literal((String)"Break Reminder"));
    }

    public void extractBackground(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, float f) {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void extractRenderState(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, float f) {
        block12: {
            CallSite callSite;
            long l;
            block10: {
                long l2;
                block11: {
                    l = i ^ 0x87ADD0DF64EL;
                    l2 = l ^ 0x3794AB8C442AL;
                    this.g = n;
                    callSite = ZkmStringPool.a("r", (long)7431082586064941933L, (long)l);
                    
                    this.h = n2;
                    TtfGuiHelper.a(new Object[]{GuihudMode.GUI});
                    if (callSite == null) break block10;
                
                    {
                        if (TtfGuiHelper.a(new Object[0])) break block11;
                    }
                    TtfGuiHelper.a(new Object[]{GuihudMode.WORLD});
                    return;
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = n2;
                objectArray[2] = l2;
                objectArray[1] = n;
                objectArray[0] = guiGraphicsExtractor;
                this.b(objectArray);
            }
            
            if (callSite != null) break block12;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)7261755070363178610L, (long)l) == false ? 1 : 0) != 0, (long)7288783037875644327L, (long)l);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block5: {
            long l;
            block6: {
                float f = ((Float)objectArray[0]).floatValue();
                long l2 = (Long)objectArray[1];
                l = (l2 = i ^ l2) ^ 0x7629A1B30324L;
                CallSite callSite = ZkmStringPool.a("r", (long)2319005814892967011L, (long)l2);
                TtfGuiHelper.a(new Object[]{GuihudMode.GUI});
                CallSite callSite2 = callSite;
                
                if (callSite2 == null) break block5;
            
                {
                    if (!TtfGuiHelper.a(new Object[0])) break block6;
                }
                TtfGuiHelper.a(new Object[]{GuihudMode.WORLD});
                return;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = (int)this.h;
            objectArray2[2] = l;
            objectArray2[1] = (int)this.g;
            objectArray2[0] = null;
            this.b(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        block43: {
            block44: {
                block42: {
                    block39: {
                        block41: {
                            block40: {
                                block38: {
                                    block36: {
                                        block37: {
                                            var5_2 = (GuiGraphicsExtractor)var1_1[0];
                                            var6_3 = (Integer)var1_1[1];
                                            var2_4 = (Long)var1_1[2];
                                            var4_5 = (Integer)var1_1[3];
                                            v0 = var2_4 = PauseScreen2.i ^ var2_4;
                                            var7_6 = v0 ^ 58661435964229L;
                                            var9_7 = v0 ^ 23790637660236L;
                                            var11_8 = v0 ^ 49634837553831L;
                                            var13_9 = v0 ^ 47052640563077L;
                                            var15_10 = v0 ^ 109925252060541L;
                                            var17_11 = v0 ^ 81735282502239L;
                                            var19_12 = v0 ^ 36424320493949L;
                                            var21_13 = v0 ^ 31923543946423L;
                                            var23_14 = v0 ^ 111227776988354L;
                                            var25_15 = v0 ^ 102158277354153L;
                                            var27_16 = v0 ^ 35835936521793L;
                                            var29_17 = ZkmStringPool.a("r", (long)-5422693564864978701L, (long)var2_4);
                                            
                                            v1 = FloatState5.k;
                                            if (var29_17 == null) break block36;
                                        
                                            {
                                                if (v1 != 0) break block37;
                                            }
                                            FloatState5.a(new Object[0]);
                                        }
                                        v1 = PauseScreen2.l.getWindow().getGuiScaledWidth();
                                    }
                                    var30_18 = v1;
                                    var32_19 = PauseScreen2.l.getWindow().getGuiScaledHeight();
                                    v4 = new Object[1];
                                    v4[0] = var21_13;
                                    var34_20 = ZkmStringPool.a("r", (Object)v4, (long)-5464856608769350754L, (long)var2_4);
                                    var36_21 = ZkmStringPool.a("r", (Object)new Object[0], (long)-5649779709352280292L, (long)var2_4);
                                    var37_22 = ZkmStringPool.a("r", (Object)new Object[0], (long)-5301312362967382057L, (long)var2_4);
                                    var38_23 = ZkmStringPool.a("r", (Object)new Object[0], (long)-5294847907716808115L, (long)var2_4);
                                    var39_24 = ZkmStringPool.a("r", (Object)new Object[0], (long)-5298757777959931815L, (long)var2_4);
                                    var40_25 = ZkmStringPool.a("r", (Object)new Object[0], (long)-5290038115240919251L, (long)var2_4);
                                    FloatState5.c(new Object[0]);
                                    v5 = new Object[1];
                                    v5[0] = var23_14;
                                    var41_26 = ClientAccessor23.a(v5);
                                    v6 = new Object[2];
                                    v6[1] = var25_15;
                                    v6[0] = (double)var34_20;
                                    var41_26.k(v6);
                                    v7 = new Object[2];
                                    v7[1] = "Break Reminder";
                                    v7[0] = var15_10;
                                    var42_27 = var41_26.f(v7);
                                    v8 = new Object[2];
                                    v8[1] = "Why not take a break?";
                                    v8[0] = var15_10;
                                    var44_28 = var41_26.f(v8);
                                    v9 = new Object[2];
                                    v9[1] = "You can pause the game by pressing ESC.";
                                    v9[0] = var15_10;
                                    var46_29 = var41_26.f(v9);
                                    v10 = new Object[1];
                                    v10[0] = var7_6;
                                    var48_30 = var41_26.h(v10);
                                    var50_31 = Math.max(var42_27, Math.max(var44_28, var46_29));
                                    var52_32 = 24.0 * var34_20;
                                    var54_33 = 20.0 * var34_20;
                                    var56_34 = var50_31 + var52_32 * 2.0 + var54_33;
                                    var58_35 = var48_30 + 12.0 * var34_20;
                                    var60_36 = var48_30 * 4.0 + 16.0 * var34_20;
                                    var62_37 = var58_35 + var60_36;
                                    var64_38 = 5.0 * var34_20;
                                    var66_39 = (var30_18 - var56_34) / 2.0;
                                    var68_40 = (var32_19 - var62_37) / 2.0;
                                    v11 = new Object[6];
                                    v11[5] = PauseScreen2.a;
                                    v11[4] = var32_19;
                                    v11[3] = var30_18;
                                    v11[2] = 0.0;
                                    v11[1] = var17_11;
                                    v11[0] = 0.0;
                                    FloatState5.g(v11);
                                    v12 = new Object[8];
                                    v12[7] = var37_22;
                                    v12[6] = var13_9;
                                    v12[5] = var64_38;
                                    v12[4] = 15;
                                    v12[3] = var62_37;
                                    v12[2] = var56_34;
                                    v12[1] = var68_40;
                                    v12[0] = var66_39;
                                    FloatState5.n(v12);
                                    v13 = new Object[8];
                                    v13[7] = var36_21;
                                    v13[6] = var13_9;
                                    v13[5] = var64_38;
                                    v13[4] = 3;
                                    v13[3] = var58_35;
                                    v13[2] = var56_34;
                                    v13[1] = var68_40;
                                    v13[0] = var66_39;
                                    FloatState5.n(v13);
                                    var70_41 = var66_39 + (var56_34 - var42_27) / 2.0;
                                    var72_42 = var68_40 + (var58_35 - var48_30) / 2.0;
                                    v14 = new Object[6];
                                    v14[5] = (boolean)ZkmStringPool.a("r", (Object)new Object[0], (long)-5253965136612898043L, (long)var2_4);
                                    v14[4] = var40_25;
                                    v14[3] = var72_42;
                                    v14[2] = var70_41;
                                    v14[1] = "Break Reminder";
                                    v14[0] = var27_16;
                                    var41_26.i(v14);
                                    this.f = this.e = var48_30 + 2.0 * var34_20;
                                    var74_43 = (var58_35 - this.f) / 2.0;
                                    
                                    this.c = var66_39 + var56_34 - this.e - var74_43;
                                    this.d = var68_40 + var74_43;
                                    cfr_temp_0 = (double)var6_3 - this.c;
                                    v15 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                    if (var29_17 == null) break block38;
                                
                                    {
                                        if (v15 < 0) break block39;
                                    }
                                    cfr_temp_1 = (double)var6_3 - (this.c + this.e);
                                    v15 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                }
                                
                                if (var29_17 == null) break block40;
                            
                                {
                                    if (v15 > 0) break block39;
                                }
                                cfr_temp_2 = (double)var4_5 - this.d;
                                v15 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                            }
                            
                            if (var29_17 == null) break block41;
                        
                            {
                                if (v15 < 0) break block39;
                            }
                            cfr_temp_3 = (double)var4_5 - (this.d + this.f);
                            v15 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                        }
                        
                        if (var29_17 == null) break block42;
                        if (v15 > 0) break block39;
                    
                        v15 = (double)true;
                        break block42;
                    }
                    v15 = (double)false;
                }
                var76_44 = v15;
                
                v23 = var76_44;
                if (var29_17 == null) break block43;
            
                {
                    if (v23 == false) break block44;
                    ** if (this.b != null) goto lbl222
                }
lbl-1000:
                // 1 sources

                {
                    v28 = new Object[2];
                    v28[1] = var9_7;
                    v28[0] = 0.3;
                    this.b = var36_21.c(v28);
                }
lbl222:
                // 2 sources

                v29 = new Object[8];
                v29[7] = this.b;
                v29[6] = var13_9;
                v29[5] = this.e / 2.0;
                v29[4] = 15;
                v29[3] = this.f;
                v29[2] = this.e;
                v29[1] = this.d;
                v29[0] = this.c;
                FloatState5.n(v29);
            }
            v23 = var76_44;
        }
        
        v30 = v23 != false ? ISO88591CryptoHelper3.a : var40_25;
    
        var77_45 = v30;
        v32 = new Object[2];
        v32[1] = "x";
        v32[0] = var15_10;
        var78_46 = var41_26.f(v32);
        var80_47 = this.c + (this.e - var78_46) / 2.0;
        var82_48 = this.d + (this.f - var48_30) / 2.0;
        v33 = new Object[6];
        v33[5] = false;
        v33[4] = var77_45;
        v33[3] = var82_48;
        v33[2] = var80_47;
        v33[1] = "x";
        v33[0] = var27_16;
        var41_26.i(v33);
        var84_49 = var68_40 + var58_35;
        var86_50 = var66_39 + (var56_34 - var44_28) / 2.0;
        var88_51 = var84_49 + var60_36 * 0.32 - var48_30 / 2.0;
        v34 = new Object[6];
        v34[5] = (boolean)ZkmStringPool.a("r", (Object)new Object[0], (long)-5253965136612898043L, (long)var2_4);
        v34[4] = var38_23;
        v34[3] = var88_51;
        v34[2] = var86_50;
        v34[1] = "Why not take a break?";
        v34[0] = var27_16;
        var41_26.i(v34);
        var90_52 = var66_39 + (var56_34 - var46_29) / 2.0;
        var92_53 = var84_49 + var60_36 * 0.62 - var48_30 / 2.0;
        v35 = new Object[6];
        v35[5] = (boolean)ZkmStringPool.a("r", (Object)new Object[0], (long)-5253965136612898043L, (long)var2_4);
        v35[4] = var39_24;
        v35[3] = var92_53;
        v35[2] = var90_52;
        v35[1] = "You can pause the game by pressing ESC.";
        v35[0] = var27_16;
        var41_26.i(v35);
        v36 = new Object[1];
        v36[0] = var11_8;
        FloatState5.d(v36);
        v37 = new Object[2];
        v37[1] = var19_12;
        v37[0] = var5_2;
        var41_26.o(v37);
        TtfGuiHelper.a(new Object[]{GuihudMode.WORLD});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean mouseClicked(MouseButtonEvent var1_1, boolean var2_2) {
        block28: {
            block29: {
                var3_3 = PauseScreen2.i ^ 140139001103046L;
                var5_4 = var3_3 ^ 113248422062135L;
                var8_5 = var1_1.x();
                var7_6 = ZkmStringPool.a("r", (long)-3195034332124067867L, (long)var3_3);
                var10_7 = var1_1.y();
                
                cfr_temp_0 = var8_5 - this.c;
                v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                if (var7_6 == null) break block28;
            
                {
                    if (v0 < 0) break block29;
                    cfr_temp_1 = var8_5 - (this.c + this.e);
                    ** if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1)) > 0) goto lbl47
                }
lbl-1000:
                // 1 sources

                {
                    cfr_temp_2 = var10_7 - this.d;
                    if ((cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1)) >= 0) {
                        cfr_temp_3 = var10_7 - (this.d + this.f);
                        if ((cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1)) <= 0) {
                            v9 = new Object[1];
                            v9[0] = var5_4;
                            this.c(v9);
                            return true;
                        }
                    }
                }
            }
            v0 = (double)super.mouseClicked(var1_1, var2_2);
        }
        
        if (ZkmStringPool.a("r", (long)-3436641457580072198L, (long)var3_3) != false) return (boolean)v0;
        ZkmStringPool.a("r", (Object)new String[5], (long)-3368258357691203389L, (long)var3_3);
        return (boolean)v0;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean keyPressed(KeyEvent keyEvent) {
        boolean bl;
        block5: {
            block6: {
                long l = i ^ 0x1A2F4B3CE012L;
                CallSite callSite = ZkmStringPool.a("r", (long)8177569800165057841L, (long)l);
                
                bl = keyEvent.isEscape();
                if (callSite == null) break block5;
            
                {
                    if (!bl) break block6;
                }
                ZkmStringPool.a("\u00fd", (Object)BreakReminder.x, (Object)new Object[0], (long)8118766762910801496L, (long)l);
                ZkmStringPool.a("\u00fd", (Object)ClientComponent46.a, (Object)new Object[0], (long)8224071716702425631L, (long)l);
                PauseScreen2.l.gui.setScreen((Screen)new PauseScreen(true));
                return true;
            }
            bl = super.keyPressed(keyEvent);
        }
        return bl;
    }

    public boolean isPauseScreen() {
        return false;
    }

    public boolean shouldCloseOnEsc() {
        return false;
    }

    private void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = i ^ l;
        ZkmStringPool.a("\u00fd", (Object)BreakReminder.x, (Object)new Object[0], (long)-5909662000673389809L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)ClientComponent46.a, (Object)new Object[0], (long)-5803227573415293112L, (long)l);
        PauseScreen2.l.gui.setScreen(null);
    }

    static {
        i = 14602102151092L;
        long l = i ^ 0x1943AEA25E79L;
        long l2 = l ^ 0x55AC8FB772A2L;
        m = new HashMap(13);
        a = new StringState9(new IntState5(0, 0, 0), 0.5f, l2, 0.0f);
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

