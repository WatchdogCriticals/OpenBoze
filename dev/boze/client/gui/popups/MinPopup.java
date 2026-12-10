/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IBeamMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.data.ClientData15;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class MinPopup
extends ClientComponent33 {
    private static final String[] g;
    private final RangeSliderOption h;
    private String i;
    private String j;
    private int k;
    private static final long m;
    private static final Map p;

    public MinPopup(long l, RangeSliderOption rangeSliderOption) {
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x43967ED2121L;
        long l4 = l2 ^ 0x35CC98016580L;
        long l5 = l2 ^ 0xB28590DD4D0L;
        super(l5, rangeSliderOption.a, 0.18, 0.14);
        this.k = 0;
        this.h = rangeSliderOption;
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = rangeSliderOption.a()[rangeSliderOption.a(objectArray)];
        this.i = ClientData15.a(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = rangeSliderOption.a()[rangeSliderOption.b(objectArray3)];
        this.j = ClientData15.a(objectArray4);
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x418575167FEEL;
        long l4 = l2 ^ 0x11F66739F069L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        return ClientAccessor23.a(objectArray2).h(objectArray3) + GuiHelper4.a * 6.0;
    }

    private double b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x41729B68B34BL;
        long l4 = l2 ^ 0x110189473CCCL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        return ClientAccessor23.a(objectArray2).h(objectArray3) + GuiHelper4.a * 6.0;
    }

    private double c(Object[] objectArray) {
        double d;
        block2: {
            long l = (Long)objectArray[0];
            long l2 = l = m ^ l;
            long l3 = l2 ^ 0x1249E24E5DD0L;
            long l4 = l2 ^ 0x149929F57C6FL;
            double d2 = 0.0;
            CallSite callSite = ZkmStringPool.a("r", (long)4551327390927379945L, (long)l);
            for (String string : g) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = string;
                objectArray3[0] = l3;
                d = d2 + (ClientAccessor23.a(objectArray2).f(objectArray3) + GuiHelper4.a * 6.0);
                if (callSite != false) {
                    d2 = d;
                    continue;
                }
                break block2;
            }
            d = d2 + GuiHelper4.a * 4.0 * (double)(g.length - 1);
        }
        return d;
    }

    private double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = m ^ l) ^ 0x529EE28335D7L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.b + this.d * 0.5 - this.c(objectArray2) * 0.5;
    }

    private double e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x2571973CF0BL;
        long l4 = l2 ^ 0x487D2C8EEB4L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "Min";
        objectArray3[0] = l3;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "Max";
        objectArray5[0] = l3;
        return Math.max(ClientAccessor23.a(objectArray2).f(objectArray3), ClientAccessor23.a(objectArray4).f(objectArray5));
    }

    private double f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x3D396AF792CAL;
        long l4 = l2 ^ 0x5548599970D5L;
        long l5 = l2 ^ 0x4556A2A4E20EL;
        long l6 = l2 ^ 0x3BE9A14CB375L;
        String string = "Set range for " + this.a;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l5;
        double d = this.c(objectArray2) + 2.0 * (this.e(objectArray3) + GuiHelper4.a * 4.0);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = string;
        objectArray5[0] = l3;
        return Math.max(ClientAccessor23.a(objectArray4).f(objectArray5), d);
    }

    private double g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x5C5EE5935033L;
        long l4 = l2 ^ 0x6714AFDB5CB7L;
        long l5 = l2 ^ 0xC2DF7BCDFB4L;
        long l6 = l2 ^ 0x67E341A59012L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        double d = ClientAccessor23.a(objectArray2).h(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        double d2 = this.a(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l4;
        return d + GuiHelper4.a * 5.0 + (2.0 * d2 + GuiHelper4.a * 4.0) + GuiHelper4.a * 5.0 + this.b(objectArray5);
    }

    private double h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = m ^ l) ^ 0x4C55C6B4F337L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.c + (this.e - this.g(objectArray2)) * 0.5;
    }

    private double i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x31334F6C3020L;
        long l4 = l2 ^ 0x61405D43BFA7L;
        long l5 = l2 ^ 0x21386C4B9324L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        return this.h(objectArray2) + ClientAccessor23.a(objectArray3).h(objectArray4) + GuiHelper4.a * 5.0;
    }

    private double j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x5C37FF7A1D11L;
        long l4 = l2 ^ 0x2C81C50052DFL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        return this.i(objectArray2) + this.a(objectArray3) + GuiHelper4.a * 4.0;
    }

    private double k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x73F2D5DDA620L;
        long l4 = l2 ^ 0x344EFA7E9EEL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        return this.i(objectArray2) + 2.0 * this.a(objectArray3) + GuiHelper4.a * 4.0 + GuiHelper4.a * 5.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        boolean bl;
        double d;
        String string;
        String string2;
        MinPopup minPopup;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        int n;
        int n2;
        block21: {
            boolean bl2;
            double d2;
            String string3;
            String string4;
            MinPopup minPopup2;
            CallSite callSite;
            long l7;
            block19: {
                block20: {
                    long l8;
                    block17: {
                        String string5;
                        long l9;
                        long l10;
                        long l11;
                        block18: {
                            double d3;
                            int n3;
                            double d4;
                            double d5;
                            double d6;
                            double d7;
                            FloatState5 floatState5;
                            double d8;
                            int n4;
                            double d9;
                            double d10;
                            double d11;
                            double d12;
                            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                            n2 = (Integer)objectArray[1];
                            n = (Integer)objectArray[2];
                            l6 = (Long)objectArray[3];
                            float f = ((Float)objectArray[4]).floatValue();
                            long l12 = l6;
                            l7 = l12 ^ 0x5280E48C3215L;
                            l5 = l12 ^ 0x216D2AAF2C73L;
                            l4 = l12 ^ 0x2E8ACB8F492EL;
                            long l13 = l12 ^ 0x2681D3380906L;
                            l3 = l12 ^ 0x6EC055AF4938L;
                            long l14 = l12 ^ 0x3EC8A7D10952L;
                            l2 = l12 ^ 0x574CC2314908L;
                            long l15 = l12 ^ 0x69545A53BF16L;
                            long l16 = l12 ^ 0x50A30B00042AL;
                            long l17 = l12 ^ 0x7B5EB17725E0L;
                            l11 = l12 ^ 0x1991B774FED2L;
                            long l18 = l12 ^ 0x5E900CA3D3D7L;
                            l = l12 ^ 0x1F417CCFDF6DL;
                            l10 = l12 ^ 0x504FBD5D2AFCL;
                            l9 = l12 ^ 0x5F394DC7F3EEL;
                            l8 = l12 ^ 0x439F0ACDF05L;
                            FloatState5.c(new Object[0]);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l13;
                            objectArray3[0] = GuiHelper4.a * 0.5;
                            ClientAccessor23.a(objectArray2).k(objectArray3);
                            string5 = "Set range for " + this.a;
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l18;
                            this.d = this.f(objectArray4) + GuiHelper4.a * 16.0;
                            Object[] objectArray5 = new Object[1];
                            objectArray5[0] = l15;
                            this.e = this.g(objectArray5) + GuiHelper4.a * 12.0;
                            this.b = (double)MinPopup.l.getWindow().getGuiScaledWidth() * 0.5 - this.d * 0.5;
                            this.c = (double)MinPopup.l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
                            callSite = ZkmStringPool.a("r", (long)-7138452083972944744L, (long)l6);
                            
                            d12 = this.b;
                            d11 = this.c;
                            d10 = this.d;
                            d9 = this.e;
                            n4 = 15;
                            d8 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l6) != false ? GuiHelper4.a * 6.0 : 0.0;
                        
                            
                            Object[] objectArray6 = new Object[8];
                            objectArray6[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)l6);
                            objectArray6[6] = l16;
                            objectArray6[5] = d8;
                            objectArray6[4] = n4;
                            objectArray6[3] = d9;
                            objectArray6[2] = d10;
                            objectArray6[1] = d11;
                            objectArray6[0] = d12;
                            FloatState5.n(objectArray6);
                            if (callSite != false) break block17;
                        
                            {
                                if (ZkmStringPool.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l6) == false) break block18;
                                floatState5 = ClickGuiScreen.j.b;
                                d7 = this.b;
                                d6 = this.c;
                                d5 = this.d;
                                d4 = this.e;
                                n3 = 15;
                                d3 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l6) != false ? GuiHelper4.a * 6.0 : 0.0;
                            }
                            Object[] objectArray7 = new Object[1];
                            objectArray7[0] = l17;
                            float f2 = 1.0f;
                            IntState5 intState5 = ISO88591CryptoHelper3.a.b.a(objectArray7);
                            double d13 = d3;
                            int n5 = n3;
                            double d14 = d4;
                            double d15 = d5;
                            Object[] objectArray8 = new Object[9];
                            objectArray8[8] = Float.valueOf(f2);
                            objectArray8[7] = intState5;
                            objectArray8[6] = d13;
                            objectArray8[5] = n5;
                            objectArray8[4] = d14;
                            objectArray8[3] = d15;
                            objectArray8[2] = l14;
                            objectArray8[1] = d6;
                            objectArray8[0] = d7;
                            floatState5.o(objectArray8);
                        }
                        Object[] objectArray9 = new Object[1];
                        objectArray9[0] = l;
                        Object[] objectArray10 = new Object[1];
                        objectArray10[0] = l;
                        Object[] objectArray11 = new Object[2];
                        objectArray11[1] = string5;
                        objectArray11[0] = l11;
                        Object[] objectArray12 = new Object[1];
                        objectArray12[0] = l9;
                        Object[] objectArray13 = new Object[5];
                        objectArray13[4] = l10;
                        objectArray13[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l6);
                        objectArray13[2] = this.h(objectArray12);
                        objectArray13[1] = this.b + this.d * 0.5 - ClientAccessor23.a(objectArray10).f(objectArray11) * 0.5;
                        objectArray13[0] = string5;
                        ClientAccessor23.a(objectArray9).j(objectArray13);
                    }
                    
                    minPopup2 = this;
                    string4 = "Min";
                    string3 = this.i;
                    Object[] objectArray14 = new Object[1];
                    objectArray14[0] = l8;
                    d2 = this.i(objectArray14);
                    bl2 = this.k;
                    if (callSite != false) break block19;
                    if (bl2) break block20;
                
                    bl2 = true;
                    break block19;
                }
                bl2 = false;
            }
            
            Object[] objectArray15 = new Object[7];
            objectArray15[6] = l3;
            objectArray15[5] = n;
            objectArray15[4] = n2;
            objectArray15[3] = bl2;
            objectArray15[2] = d2;
            objectArray15[1] = string3;
            objectArray15[0] = string4;
            minPopup2.f(objectArray15);
            minPopup = this;
            string2 = "Max";
            string = this.j;
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l7;
            d = this.j(objectArray16);
            bl = this.k;
            if (callSite != false) break block21;
        
            {
                bl = bl;
            }
        }
        Object[] objectArray17 = new Object[7];
        objectArray17[6] = l3;
        objectArray17[5] = n;
        objectArray17[4] = n2;
        objectArray17[3] = bl;
        objectArray17[2] = d;
        objectArray17[1] = string;
        objectArray17[0] = string2;
        minPopup.f(objectArray17);
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = new StringState9[]{ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l6), ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l6), ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l6)};
        objectArray18[0] = l5;
        this.g(objectArray18);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l2;
        FloatState5.d(objectArray19);
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l;
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l4;
        ClientAccessor23.a(objectArray20).n(objectArray21);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] objectArray) {
        String string;
        String string2;
        double d;
        double d2;
        double d3;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        int n;
        int n2;
        double d4;
        block13: {
            block12: {
                int n3;
                block11: {
                    double d5;
                    int n4;
                    double d6;
                    double d7;
                    double d8;
                    double d9;
                    String string3 = (String)objectArray[0];
                    String string4 = (String)objectArray[1];
                    d4 = (Double)objectArray[2];
                    int n5 = ((Boolean)objectArray[3]).booleanValue();
                    n2 = (Integer)objectArray[4];
                    n = (Integer)objectArray[5];
                    l5 = (Long)objectArray[6];
                    long l6 = l5 = m ^ l5;
                    l4 = l6 ^ 0x5BCAEA6FA61DL;
                    l3 = l6 ^ 0x1735A8C5A2A8L;
                    long l7 = l6 ^ 0x445B8F8FF2DDL;
                    long l8 = l6 ^ 0x4DBE33366022L;
                    long l9 = l6 ^ 0xD6933FB0825L;
                    long l10 = l6 ^ 0x65180095EA3AL;
                    l2 = l6 ^ 0xBB9F840299AL;
                    l = l6 ^ 0x44B739D2DC0BL;
                    long l11 = l6 ^ 0x60774E59663CL;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    d3 = this.a(objectArray2);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l8;
                    d2 = this.d(objectArray3);
                    CallSite callSite = ZkmStringPool.a("r", (long)7644872866288810607L, (long)l5);
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l10;
                    d = this.c(objectArray4);
                    
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l2;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l2;
                    Object[] objectArray7 = new Object[2];
                    objectArray7[1] = string3;
                    objectArray7[0] = l9;
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l2;
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l4;
                    Object[] objectArray10 = new Object[5];
                    objectArray10[4] = l;
                    objectArray10[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)7772233778867674901L, (long)l5);
                    objectArray10[2] = d4 + d3 * 0.5 - ClientAccessor23.a(objectArray8).h(objectArray9) * 0.5;
                    objectArray10[1] = d2 - GuiHelper4.a * 4.0 - ClientAccessor23.a(objectArray6).f(objectArray7);
                    objectArray10[0] = string3;
                    ClientAccessor23.a(objectArray5).j(objectArray10);
                    d9 = d2;
                    d8 = d4;
                    d7 = d;
                    d6 = d3;
                    n4 = 15;
                    d5 = ZkmStringPool.a("r", (Object)new Object[0], (long)7500730085094099680L, (long)l5) != false ? GuiHelper4.a * 6.0 : 0.0;
                
                    
                    Object[] objectArray11 = new Object[8];
                    objectArray11[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)7580221266966310571L, (long)l5);
                    objectArray11[6] = l7;
                    objectArray11[5] = d5;
                    objectArray11[4] = n4;
                    objectArray11[3] = d6;
                    objectArray11[2] = d7;
                    objectArray11[1] = d8;
                    objectArray11[0] = d9;
                    FloatState5.n(objectArray11);
                    string2 = string4;
                    n3 = n5;
                    if (callSite != false) break block11;
                
                    {
                        if (n3 == 0) break block12;
                    }
                    long l12 = System.currentTimeMillis() % 1500L - 750L;
                    n3 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                }
                
                if (n3 >= 0) break block12;
                string = "|";
                break block13;
            
            }
            string = "";
        }
        String string5 = string2 + string;
        
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l2;
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l2;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l4;
        Object[] objectArray15 = new Object[5];
        objectArray15[4] = l;
        objectArray15[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)7772233778867674901L, (long)l5);
        objectArray15[2] = d4 + d3 * 0.5 - ClientAccessor23.a(objectArray13).h(objectArray14) * 0.5;
        objectArray15[1] = d2 + GuiHelper4.a * 3.0;
        objectArray15[0] = string5;
        ClientAccessor23.a(objectArray12).j(objectArray15);
        Object[] objectArray16 = new Object[7];
        objectArray16[6] = d3;
        objectArray16[5] = d;
        objectArray16[4] = l3;
        objectArray16[3] = d4;
        objectArray16[2] = d2;
        objectArray16[1] = (double)n;
        objectArray16[0] = (double)n2;
        if (!MinPopup.e(objectArray16)) return;
        ClickGuiScreen.j.o = IBeamMode.IBeam;
        return;
    
    }

    private void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9[] stringState9Array = (StringState9[])objectArray[1];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x1467956FC356L;
        long l4 = l2 ^ 0x2F2DDF27CFD2L;
        long l5 = l2 ^ 0xBF6F08F9796L;
        long l6 = l2 ^ 0x2134C360569L;
        long l7 = l2 ^ 0x42C44CFB6D6EL;
        long l8 = l2 ^ 0x441487404CD1L;
        long l9 = l2 ^ 0xB1A46D2B940L;
        long l10 = l2 ^ 0x261035A41A98L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l6;
        double d = this.d(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l10;
        double d2 = this.k(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        double d3 = this.b(objectArray4);
        CallSite callSite = ZkmStringPool.a("r", (long)1123578461014617431L, (long)l);
        for (int i = 0; i < g.length; ++i) {
            double d4;
            int n;
            double d5;
            double d6;
            double d7;
            double d8;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l8;
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = g[i];
            objectArray6[0] = l7;
            double d9 = ClientAccessor23.a(objectArray5).f(objectArray6) + GuiHelper4.a * 6.0;
            
            d8 = d;
            d7 = d2;
            d6 = d9;
            d5 = d3;
            n = 15;
            d4 = ZkmStringPool.a("r", (Object)new Object[0], (long)962853228391624619L, (long)l) != false ? GuiHelper4.a * 6.0 : 0.0;
        
            Object[] objectArray7 = new Object[8];
            objectArray7[7] = stringState9Array[i];
            objectArray7[6] = l5;
            objectArray7[5] = d4;
            objectArray7[4] = n;
            objectArray7[3] = d5;
            objectArray7[2] = d6;
            objectArray7[1] = d7;
            objectArray7[0] = d8;
            FloatState5.n(objectArray7);
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l8;
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l8;
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = g[i];
            objectArray10[0] = l7;
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l8;
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l3;
            Object[] objectArray13 = new Object[5];
            objectArray13[4] = l9;
            objectArray13[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1051532084854880862L, (long)l);
            objectArray13[2] = d2 + d3 * 0.5 - ClientAccessor23.a(objectArray11).h(objectArray12) * 0.5;
            objectArray13[1] = d + d9 * 0.5 - ClientAccessor23.a(objectArray9).f(objectArray10) * 0.5;
            objectArray13[0] = g[i];
            ClientAccessor23.a(objectArray8).j(objectArray13);
            d += d9 + GuiHelper4.a * 4.0;
            if (callSite != false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x1A2EAB65990CL;
        long l4 = l2 ^ 0x6D9BA387913DL;
        long l5 = l2 ^ 0x40A530965B86L;
        long l6 = l2 ^ 0x72305B3381L;
        long l7 = l2 ^ 0x6A2FBE0123EL;
        long l8 = l2 ^ 0x64A649044477L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        double d3 = this.d(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l8;
        double d4 = this.k(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        double d5 = this.b(objectArray4);
        CallSite callSite = ZkmStringPool.a("r", (long)5889589306645447115L, (long)l);
        int i = 0;
        while (i < g.length) {
            double d6;
            block9: {
                double d7;
                double d8;
                double d9;
                double d10;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l7;
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = g[i];
                objectArray6[0] = l6;
                d6 = ClientAccessor23.a(objectArray5).f(objectArray6) + GuiHelper4.a * 6.0;
                
                d10 = d;
                d9 = d2;
                d8 = d3;
                d7 = d4;
            
                {
                    Object[] objectArray7 = new Object[7];
                    objectArray7[6] = d5;
                    objectArray7[5] = d6;
                    objectArray7[4] = l3;
                    objectArray7[3] = d7;
                    objectArray7[2] = d8;
                    objectArray7[1] = d9;
                    objectArray7[0] = d10;
                    boolean bl = MinPopup.e(objectArray7);
                    if (!bl) break block9;
                    return i;
                }
            }
            d3 += d6 + GuiHelper4.a * 4.0;
            ++i;
        }
        return -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] var1_1) {
        block35: {
            block38: {
                block39: {
                    block37: {
                        block36: {
                            var3_2 = (Double)var1_1[0];
                            var5_3 = (Long)var1_1[1];
                            var7_4 = (Double)var1_1[2];
                            var2_5 = (Integer)var1_1[3];
                            v0 = var5_3;
                            var9_6 = v0 ^ 51677276167732L;
                            var11_7 = v0 ^ 40434407963380L;
                            var13_8 = v0 ^ 13608287629548L;
                            var15_9 = v0 ^ 0L;
                            var17_10 = v0 ^ 71124786253447L;
                            var19_11 = v0 ^ 91302996944143L;
                            var21_12 = v0 ^ 33379398655677L;
                            var23_13 = v0 ^ 138872490440830L;
                            var25_14 = v0 ^ 108583583986508L;
                            var27_15 = v0 ^ 9960631762154L;
                            var29_16 = v0 ^ 81358916354404L;
                            var31_17 = v0 ^ 133835904824100L;
                            var33_18 = v0 ^ 82416444122364L;
                            var35_19 = ZkmStringPool.a("r", (long)-1149853328872729910L, (long)var5_3);
                            
                            v1 = new Object[7];
                            v1[6] = this.e;
                            v1[5] = this.d;
                            v1[4] = var23_13;
                            v1[3] = this.c;
                            v1[2] = this.b;
                            v1[1] = var7_4;
                            v1[0] = var3_2;
                            if (!MinPopup.e(v1)) break block35;
                        
                            v3 = new Object[1];
                            v3[0] = var25_14;
                            v4 = new Object[3];
                            v4[2] = var29_16;
                            v4[1] = true;
                            v4[0] = GuiHelper4.a * 0.5;
                            ClientAccessor23.a(v3).j(v4);
                            v5 = new Object[1];
                            v5[0] = var27_15;
                            var36_20 = this.a(v5);
                            v6 = new Object[1];
                            v6[0] = var11_7;
                            var38_21 = this.d(v6);
                            v7 = new Object[1];
                            v7[0] = var13_8;
                            var40_22 = this.c(v7);
                            
                            v8 = new Object[1];
                            v8[0] = var31_17;
                            v9 = new Object[7];
                            v9[6] = var36_20;
                            v9[5] = var40_22;
                            v9[4] = var23_13;
                            v9[3] = this.i(v8);
                            v9[2] = var38_21;
                            v9[1] = var7_4;
                            v9[0] = var3_2;
                            v10 = MinPopup.e(v9);
                        
                            {
                                if (!v10) break block36;
                            }
                            this.k = 0;
                            break block38;
                        }
                        v14 = new Object[1];
                        v14[0] = var9_6;
                        v15 = new Object[7];
                        v15[6] = var36_20;
                        v15[5] = var40_22;
                        v15[4] = var23_13;
                        v15[3] = this.j(v14);
                        v15[2] = var38_21;
                        v15[1] = var7_4;
                        v15[0] = var3_2;
                        v16 = MinPopup.e(v15);
                        
                        
                        if (!v16) break block37;
                    
                        this.k = 1;
                        break block38;
                    
                    }
                    v20 = new Object[3];
                    v20[2] = var7_4;
                    v20[1] = var3_2;
                    v20[0] = var21_12;
                    var42_23 = this.a(v20);
                    
                    v21 = var42_23;
                
                    {
                        if (v21 != 0) break block39;
                    }
                    MinPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    v25 = new Object[2];
                    v25[1] = var33_18;
                    v25[0] = null;
                    ClickGuiScreen.j.a(v25);
                    break block38;
                }
                
                v26 = 1;
            
                {
                    if (var42_23 != v26) ** GOTO lbl-1000
                }
                this.h.b(new Object[0]);
                MinPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                v31 = new Object[2];
                v31[1] = var33_18;
                v31[0] = null;
                ClickGuiScreen.j.a(v31);
                break block38;
lbl-1000:
                // 1 sources

                {
                    v32 = var42_23;
                }
                
                if (v32 == 2) {
                    v33 = new Object[1];
                    v33[0] = var17_10;
                    this.h(v33);
                }
            
            }
            v35 = new Object[1];
            v35[0] = var25_14;
            v36 = new Object[1];
            v36[0] = var19_11;
            ClientAccessor23.a(v35).n(v36);
            return true;
        }
        v37 = new Object[4];
        v37[3] = var2_5;
        v37[2] = var7_4;
        v37[1] = var15_9;
        v37[0] = var3_2;
        return super.a(v37);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h(Object[] objectArray) {
        block10: {
            boolean bl;
            long l;
            block9: {
                long l2 = (Long)objectArray[0];
                l = (l2 = m ^ l2) ^ 0x753940D874CDL;
                CallSite callSite = ZkmStringPool.a("r", (long)-4520808128920181886L, (long)l2);
                
                bl = this.i.isEmpty();
                if (callSite == false) break block9;
            
                {
                    if (bl) break block10;
                    bl = this.j.isEmpty();
                }
            }
            if (!bl) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l;
                this.i(objectArray2);
                return;
            }
        }
    }

    private void i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x78CD26011867L;
        long l4 = l2 ^ 0x7F7C55A6DEB6L;
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = Double.parseDouble(this.i);
            objectArray2[0] = 0;
            this.h.a(objectArray2);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = Double.parseDouble(this.j);
            objectArray3[0] = 1;
            this.h.a(objectArray3);
            MinPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
        }
        catch (Exception exception) {
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = new Object[0];
            objectArray4[1] = l3;
            objectArray4[0] = "Error setting value";
            ChatImpl.h(objectArray4);
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l4;
        objectArray5[0] = null;
        ClickGuiScreen.j.a(objectArray5);
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean d(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Backjump on non jumping statement @NONE, blocks:[43, 29, 30] lbl143 : CommentStatement: empty catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner$1.call(Cleaner.java:44)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner$1.call(Cleaner.java:22)
         *     at org.benf.cfr.reader.util.graph.GraphVisitorDFS.process(GraphVisitorDFS.java:68)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner.removeUnreachableCode(Cleaner.java:54)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:718)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] var1_1) {
        block47: {
            block49: {
                block45: {
                    block42: {
                        block44: {
                            block43: {
                                block41: {
                                    block40: {
                                        var2_2 = (Long)var1_1[0];
                                        var4_3 = ((Integer)var1_1[1]).intValue();
                                        var5_4 = ZkmStringPool.a("r", (long)-511857635420825051L, (long)var2_2);
                                        v0 = this.k;
                                        {
                                            catch (Exception v1) {
                                                throw ZkmStringPool.a("r", (Object)v1, (long)-411798322987080763L, (long)var2_2);
                                            }
                                        }
                                        if (v0 == 0) {
                                            break block40;
                                        }
                                        ** GOTO lbl65
                                    }
                                    v2 = var4_3;
                                    v3 = '0';
                                    break block41;
                                    catch (Exception v4) {
                                        throw ZkmStringPool.a("r", (Object)v4, (long)-411798322987080763L, (long)var2_2);
                                    }
                                }
                                if (v2 < v3) break block42;
                                break block43;
                                catch (Exception v5) {
                                    throw ZkmStringPool.a("r", (Object)v5, (long)-411798322987080763L, (long)var2_2);
                                }
                            }
                            v6 = var4_3;
                            v7 = '9';
                            break block44;
                            catch (Exception v8) {
                                throw ZkmStringPool.a("r", (Object)v8, (long)-411798322987080763L, (long)var2_2);
                            }
                        }
                        if (v6 > v7) {
                            break block42;
                        }
                        ** GOTO lbl62
                        catch (Exception v9) {
                            throw ZkmStringPool.a("r", (Object)v9, (long)-411798322987080763L, (long)var2_2);
                        }
                    }
                    try {
                        v10 = var4_3;
                        v11 = '.';
                        break block45;
                        catch (Exception v12) {
                            throw ZkmStringPool.a("r", (Object)v12, (long)-411798322987080763L, (long)var2_2);
                        }
                    }
                    catch (Exception v13) {
                        throw ZkmStringPool.a("r", (Object)v13, (long)-411798322987080763L, (long)var2_2);
                    }
                }
                if (v10 != v11) return;
                {
                    catch (Exception v14) {
                        throw ZkmStringPool.a("r", (Object)v14, (long)-411798322987080763L, (long)var2_2);
                    }
                }
                try {
                    v15 = this.i.contains(".");
                }
                catch (Exception v16) {
                    throw ZkmStringPool.a("r", (Object)v16, (long)-411798322987080763L, (long)var2_2);
                }
                if (v15 != false) return;
lbl62:
                // 2 sources

                try {
                    this.i = this.i + var4_3;
                    return;
lbl65:
                    // 1 sources

                    v17 = var4_3;
                }
                catch (Exception v18) {
                    throw ZkmStringPool.a("r", (Object)v18, (long)-411798322987080763L, (long)var2_2);
                }
                v19 = '0';
                {
                    catch (Exception v20) {
                        throw ZkmStringPool.a("r", (Object)v20, (long)-411798322987080763L, (long)var2_2);
                    }
                }
                if (v17 < v19) break block47;
                v21 = var4_3;
                v22 = '9';
                break block49;
                catch (Exception v23) {
                    throw ZkmStringPool.a("r", (Object)v23, (long)-411798322987080763L, (long)var2_2);
                }
            }
            if (v21 > v22) {
                break block47;
            }
            ** GOTO lbl112
            catch (Exception v24) {
                throw ZkmStringPool.a("r", (Object)v24, (long)-411798322987080763L, (long)var2_2);
            }
        }
        try {
            block50: {
                try {
                    v25 = var4_3;
                    v26 = '.';
                    break block50;
                    catch (Exception v27) {
                        throw ZkmStringPool.a("r", (Object)v27, (long)-411798322987080763L, (long)var2_2);
                    }
                }
                catch (Exception v28) {
                    throw ZkmStringPool.a("r", (Object)v28, (long)-411798322987080763L, (long)var2_2);
                }
            }
            if (v25 != v26) return;
            {
                catch (Exception v29) {
                    throw ZkmStringPool.a("r", (Object)v29, (long)-411798322987080763L, (long)var2_2);
                }
            }
            try {
                v30 = this.j.contains(".");
            }
            catch (Exception v31) {
                throw ZkmStringPool.a("r", (Object)v31, (long)-411798322987080763L, (long)var2_2);
            }
            if (v30 != false) return;
lbl112:
            // 2 sources

            this.j = this.j + var4_3;
            return;
        }
        catch (Exception var6_5) {
            // empty catch block
        }
    }

    private /* synthetic */ void lambda$keyPressed$0(int n) {
        long l = m ^ 0x1337223FCB36L;
        long l2 = l ^ 0x334531D989FCL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (int)((char)n);
        objectArray[0] = l2;
        this.d(objectArray);
    }

    static {
        m = 134384445341647L;
        p = new HashMap(13);
        g = new String[]{"Cancel", "Reset", "Set"};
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

