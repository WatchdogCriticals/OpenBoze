/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.gui.popups;

import dev.boze.api.option.SliderOption;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IBeamMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.data.ClientData15;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SetPopup
extends ClientComponent33 {
    private static final String[] g;
    private final SliderOption h;
    private String i;
    private static final long j;
    private static final Map n;

    public SetPopup(long l, SliderOption sliderOption) {
        long l2 = (l = j ^ l) ^ 0x7F33EFE9F33AL;
        super(l2, sliderOption.name, 0.16, 0.1);
        this.h = sliderOption;
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)sliderOption.getValue();
        this.i = ClientData15.a(objectArray);
    }

    private double a(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        long l2 = l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ j;
        long l3 = l2 ^ 0x500481D0C5A5L;
        long l4 = l2 ^ 0x7793FF4A22L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        return ClientAccessor23.a(objectArray2).h(objectArray3) + GuiHelper4.a * 6.0;
    }

    private double b(Object[] objectArray) {
        double d;
        block2: {
            long l = (Long)objectArray[0];
            long l2 = l = j ^ l;
            long l3 = l2 ^ 0x49F996458B1L;
            long l4 = l2 ^ 0x24F52DF790EL;
            double d2 = 0.0;
            String[] stringArray = g;
            CallSite callSite = ZkmStringPool.a("r", (long)4218749874582448891L, (long)l);
            for (String string : stringArray) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = string;
                objectArray3[0] = l3;
                d = d2 + (ClientAccessor23.a(objectArray2).f(objectArray3) + GuiHelper4.a * 6.0);
                if (callSite == false) {
                    d2 = d;
                    continue;
                }
                break block2;
            }
            d = d2 + GuiHelper4.a * 4.0 * (double)(g.length - 1);
        }
        return d;
    }

    private double c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = j ^ l) ^ 0x48B87E2D46E4L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.b + this.d * 0.5 - this.b(objectArray2) * 0.5;
    }

    private double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x505560843075L;
        long l4 = l2 ^ 0x2672ABBFF2L;
        long l5 = l2 ^ 0x423105EC2DEL;
        int n = (int)(l5 >>> 32);
        int n2 = (int)(l5 << 32 >>> 48);
        int n3 = (int)(l5 << 48 >>> 48);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        double d = ClientAccessor23.a(objectArray2).h(objectArray3);
        double d2 = d + GuiHelper4.a * 6.0;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = (int)((short)n3);
        objectArray4[1] = (int)((short)n2);
        objectArray4[0] = n;
        return d + GuiHelper4.a * 5.0 + d2 + GuiHelper4.a * 5.0 + this.a(objectArray4);
    }

    private double e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = j ^ l) ^ 0x28C3F14F1795L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.c + (this.e - this.d(objectArray2)) * 0.5;
    }

    private double f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x2E29DB77FD5FL;
        long l4 = l2 ^ 0x56BF4ABCDABFL;
        long l5 = l2 ^ 0x7E5AC95872D8L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        double d = ClientAccessor23.a(objectArray2).h(objectArray3);
        double d2 = d + GuiHelper4.a * 6.0;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        return this.e(objectArray4) + d + GuiHelper4.a * 5.0 + d2 + GuiHelper4.a * 5.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block17: {
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            block18: {
                String string;
                String string2;
                double d;
                int n;
                double d2;
                double d3;
                double d4;
                double d5;
                CallSite callSite;
                String string3;
                long l6;
                long l7;
                long l8;
                long l9;
                long l10;
                long l11;
                long l12;
                long l13;
                int n2;
                int n3;
                block16: {
                    double d6;
                    int n4;
                    double d7;
                    double d8;
                    double d9;
                    double d10;
                    FloatState5 floatState5;
                    double d11;
                    int n5;
                    double d12;
                    double d13;
                    double d14;
                    double d15;
                    GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                    n3 = (Integer)objectArray[1];
                    n2 = (Integer)objectArray[2];
                    l5 = (Long)objectArray[3];
                    float f = ((Float)objectArray[4]).floatValue();
                    long l14 = l5;
                    l13 = l14 ^ 0x4F326EE050EAL;
                    long l15 = l14 ^ 0x1B15FF6E5791L;
                    l4 = l14 ^ 0x2E8ACB8F492EL;
                    long l16 = l14 ^ 0x2681D3380906L;
                    l12 = l14 ^ 0x55B6503DE087L;
                    long l17 = l14 ^ 0x3EC8A7D10952L;
                    l3 = l14 ^ 0x27F571F958EFL;
                    l2 = l14 ^ 0x574CC2314908L;
                    l11 = l14 ^ 0x3CD2C4A545FL;
                    l10 = l14 ^ 0x50A30B00042AL;
                    l9 = l14 ^ 0x1991B774FED2L;
                    long l18 = l14 ^ 0x7B5EB17725E0L;
                    l8 = l14 ^ 0x37A4FF2B770AL;
                    l = l14 ^ 0x1F417CCFDF6DL;
                    l7 = l14 ^ 0x504FBD5D2AFCL;
                    l6 = l14 ^ 0x197CDF1A916DL;
                    FloatState5.c(new Object[0]);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l16;
                    objectArray3[0] = GuiHelper4.a * 0.5;
                    ClientAccessor23.a(objectArray2).k(objectArray3);
                    string3 = "Set value for " + this.a;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l;
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = string3;
                    objectArray5[0] = l9;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l6;
                    this.d = Math.max(ClientAccessor23.a(objectArray4).f(objectArray5), this.b(objectArray6)) + GuiHelper4.a * 16.0;
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l15;
                    this.e = this.d(objectArray7) + GuiHelper4.a * 12.0;
                    this.b = (double)SetPopup.l.getWindow().getGuiScaledWidth() * 0.5 - this.d * 0.5;
                    callSite = ZkmStringPool.a("r", (long)-7193484465685790997L, (long)l5);
                    
                    this.c = (double)SetPopup.l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
                    d15 = this.b;
                    d14 = this.c;
                    d13 = this.d;
                    d12 = this.e;
                    n5 = 15;
                    d11 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l5) != false ? GuiHelper4.a * 6.0 : 0.0;
                
                    
                    Object[] objectArray8 = new Object[8];
                    objectArray8[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)l5);
                    objectArray8[6] = l10;
                    objectArray8[5] = d11;
                    objectArray8[4] = n5;
                    objectArray8[3] = d12;
                    objectArray8[2] = d13;
                    objectArray8[1] = d14;
                    objectArray8[0] = d15;
                    FloatState5.n(objectArray8);
                    if (ZkmStringPool.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l5) == false) break block16;
                
                    {
                        floatState5 = ClickGuiScreen.j.b;
                        d10 = this.b;
                        d9 = this.c;
                        d8 = this.d;
                        d7 = this.e;
                        n4 = 15;
                        d6 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l5) != false ? GuiHelper4.a * 6.0 : 0.0;
                    }
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l18;
                    float f2 = 1.0f;
                    IntState5 intState5 = ISO88591CryptoHelper3.a.b.a(objectArray9);
                    double d16 = d6;
                    int n6 = n4;
                    double d17 = d7;
                    double d18 = d8;
                    Object[] objectArray10 = new Object[9];
                    objectArray10[8] = Float.valueOf(f2);
                    objectArray10[7] = intState5;
                    objectArray10[6] = d16;
                    objectArray10[5] = n6;
                    objectArray10[4] = d17;
                    objectArray10[3] = d18;
                    objectArray10[2] = l17;
                    objectArray10[1] = d9;
                    objectArray10[0] = d10;
                    floatState5.o(objectArray10);
                }
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l;
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l13;
                double d19 = ClientAccessor23.a(objectArray11).h(objectArray12);
                Object[] objectArray13 = new Object[1];
                objectArray13[0] = l8;
                double d20 = this.e(objectArray13);
                Object[] objectArray14 = new Object[1];
                objectArray14[0] = l;
                Object[] objectArray15 = new Object[1];
                objectArray15[0] = l;
                Object[] objectArray16 = new Object[2];
                objectArray16[1] = string3;
                objectArray16[0] = l9;
                Object[] objectArray17 = new Object[5];
                objectArray17[4] = l7;
                objectArray17[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l5);
                objectArray17[2] = d20;
                objectArray17[1] = this.b + this.d * 0.5 - ClientAccessor23.a(objectArray15).f(objectArray16) * 0.5;
                objectArray17[0] = string3;
                ClientAccessor23.a(objectArray14).j(objectArray17);
                double d21 = d19 + GuiHelper4.a * 6.0;
                Object[] objectArray18 = new Object[1];
                objectArray18[0] = l12;
                double d22 = this.c(objectArray18);
                Object[] objectArray19 = new Object[1];
                objectArray19[0] = l6;
                double d23 = this.b(objectArray19);
                double d24 = d20 + d19 + GuiHelper4.a * 5.0;
                
                d5 = d22;
                d4 = d24;
                d3 = d23;
                d2 = d21;
                n = 15;
                d = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l5) != false ? GuiHelper4.a * 6.0 : 0.0;
            
                
                Object[] objectArray20 = new Object[8];
                objectArray20[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-6934048175616649124L, (long)l5);
                objectArray20[6] = l10;
                objectArray20[5] = d;
                objectArray20[4] = n;
                objectArray20[3] = d2;
                objectArray20[2] = d3;
                objectArray20[1] = d4;
                objectArray20[0] = d5;
                FloatState5.n(objectArray20);
                string2 = this.i;
                string = System.currentTimeMillis() % 1500L < 750L ? "|" : "";
            
                String string4 = string2 + string;
                
                Object[] objectArray21 = new Object[1];
                objectArray21[0] = l;
                Object[] objectArray22 = new Object[5];
                objectArray22[4] = l7;
                objectArray22[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l5);
                objectArray22[2] = d24 + d21 * 0.5 - d19 * 0.5;
                objectArray22[1] = d22 + GuiHelper4.a * 3.0;
                objectArray22[0] = string4;
                ClientAccessor23.a(objectArray21).j(objectArray22);
                if (callSite == false) break block17;
            
                {
                    Object[] objectArray23 = new Object[7];
                    objectArray23[6] = d21;
                    objectArray23[5] = d23;
                    objectArray23[4] = l11;
                    objectArray23[3] = d24;
                    objectArray23[2] = d22;
                    objectArray23[1] = (double)n2;
                    objectArray23[0] = (double)n3;
                    if (!SetPopup.e(objectArray23)) break block18;
                }
                ClickGuiScreen.j.o = IBeamMode.IBeam;
            }
            Object[] objectArray24 = new Object[2];
            objectArray24[1] = new StringState9[]{ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l5), ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l5), ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l5)};
            objectArray24[0] = l3;
            this.f(objectArray24);
            Object[] objectArray25 = new Object[1];
            objectArray25[0] = l2;
            FloatState5.d(objectArray25);
            Object[] objectArray26 = new Object[1];
            objectArray26[0] = l;
            Object[] objectArray27 = new Object[1];
            objectArray27[0] = l4;
            ClientAccessor23.a(objectArray26).n(objectArray27);
        }
    }

    private void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9[] stringState9Array = (StringState9[])objectArray[1];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x6CB5EE133F0BL;
        long l4 = l2 ^ 0x73248BF36BCBL;
        long l5 = l2 ^ 0x3A1637879133L;
        long l6 = l2 ^ 0x3CC6FC3CB08CL;
        long l7 = l2 ^ 0x73C83DAE451DL;
        long l8 = l2 ^ 0x7631D0CE8F66L;
        long l9 = l2 ^ 0x46EEC46EF55AL;
        long l10 = l2 ^ 0x38C39EC9CDA0L;
        int n = (int)(l10 >>> 32);
        int n2 = (int)(l10 << 32 >>> 48);
        int n3 = (int)(l10 << 48 >>> 48);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l8;
        double d = this.c(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l9;
        double d2 = this.f(objectArray3);
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = (int)((short)n3);
        objectArray4[1] = (int)((short)n2);
        objectArray4[0] = n;
        double d3 = this.a(objectArray4);
        CallSite callSite = ZkmStringPool.a("r", (long)-879687942041071350L, (long)l);
        for (int i = 0; i < g.length; ++i) {
            double d4;
            int n4;
            double d5;
            double d6;
            double d7;
            double d8;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l6;
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = g[i];
            objectArray6[0] = l5;
            double d9 = ClientAccessor23.a(objectArray5).f(objectArray6) + GuiHelper4.a * 6.0;
            
            d8 = d;
            d7 = d2;
            d6 = d9;
            d5 = d3;
            n4 = 15;
            d4 = ZkmStringPool.a("r", (Object)new Object[0], (long)-1080365580237532170L, (long)l) != false ? GuiHelper4.a * 6.0 : 0.0;
        
            Object[] objectArray7 = new Object[8];
            objectArray7[7] = stringState9Array[i];
            objectArray7[6] = l4;
            objectArray7[5] = d4;
            objectArray7[4] = n4;
            objectArray7[3] = d5;
            objectArray7[2] = d6;
            objectArray7[1] = d7;
            objectArray7[0] = d8;
            FloatState5.n(objectArray7);
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l6;
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l6;
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = g[i];
            objectArray10[0] = l5;
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l6;
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l3;
            Object[] objectArray13 = new Object[5];
            objectArray13[4] = l7;
            objectArray13[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-951752596546157053L, (long)l);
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
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x2BB07EDE2913L;
        long l4 = l2 ^ 0x31ECE5E0839EL;
        long l5 = l2 ^ 0x373C2E5BA221L;
        long l6 = l2 ^ 0x7DCB02A99DCBL;
        long l7 = l2 ^ 0x4D141609E7F7L;
        long l8 = l2 ^ 0x33394CAEDF0DL;
        int n = (int)(l8 >>> 32);
        int n2 = (int)(l8 << 32 >>> 48);
        int n3 = (int)(l8 << 48 >>> 48);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l6;
        double d3 = this.c(objectArray2);
        CallSite callSite = ZkmStringPool.a("r", (long)-2204596126226218073L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l7;
        double d4 = this.f(objectArray3);
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = (int)((short)n3);
        objectArray4[1] = (int)((short)n2);
        objectArray4[0] = n;
        double d5 = this.a(objectArray4);
        int i = 0;
        while (i < g.length) {
            double d6;
            block9: {
                double d7;
                double d8;
                double d9;
                double d10;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l5;
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = g[i];
                objectArray6[0] = l4;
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
                    boolean bl = SetPopup.e(objectArray7);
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
        block22: {
            block24: {
                block23: {
                    var2_2 = (Double)var1_1[0];
                    var4_3 = (Long)var1_1[1];
                    var6_4 = (Double)var1_1[2];
                    var8_5 = (Integer)var1_1[3];
                    v0 = var4_3;
                    var9_6 = v0 ^ 54860343824184L;
                    var11_7 = v0 ^ 89675874313827L;
                    var13_8 = v0 ^ 138872490440830L;
                    var15_9 = v0 ^ 0L;
                    var17_10 = v0 ^ 91302996944143L;
                    var19_11 = v0 ^ 108583583986508L;
                    var21_12 = v0 ^ 81358916354404L;
                    var23_13 = v0 ^ 82416444122364L;
                    var25_14 = ZkmStringPool.a("r", (long)-1149853328872729910L, (long)var4_3);
                    
                    v1 = new Object[7];
                    v1[6] = this.e;
                    v1[5] = this.d;
                    v1[4] = var13_8;
                    v1[3] = this.c;
                    v1[2] = this.b;
                    v1[1] = var6_4;
                    v1[0] = var2_2;
                    if (!SetPopup.e(v1)) break block22;
                
                    v3 = new Object[1];
                    v3[0] = var19_11;
                    v4 = new Object[3];
                    v4[2] = var21_12;
                    v4[1] = true;
                    v4[0] = GuiHelper4.a * 0.5;
                    ClientAccessor23.a(v3).j(v4);
                    v5 = new Object[3];
                    v5[2] = var11_7;
                    v5[1] = var6_4;
                    v5[0] = var2_2;
                    var26_15 = this.a(v5);
                    
                    v6 = var26_15;
                
                    {
                        if (v6 != 0) break block23;
                    }
                    SetPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    v10 = new Object[2];
                    v10[1] = var23_13;
                    v10[0] = null;
                    ClickGuiScreen.j.a(v10);
                    break block24;
                }
                
                v11 = 1;
            
                {
                    if (var26_15 != v11) ** GOTO lbl-1000
                }
                this.h.reset();
                SetPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                v16 = new Object[2];
                v16[1] = var23_13;
                v16[0] = null;
                ClickGuiScreen.j.a(v16);
                break block24;
lbl-1000:
                // 1 sources

                {
                    v17 = var26_15;
                }
                
                if (v17 == 2) {
                    v18 = new Object[1];
                    v18[0] = var9_6;
                    this.g(v18);
                }
            
            }
            v20 = new Object[1];
            v20[0] = var19_11;
            v21 = new Object[1];
            v21[0] = var17_10;
            ClientAccessor23.a(v20).n(v21);
            return true;
        }
        v22 = new Object[4];
        v22[3] = var8_5;
        v22[2] = var6_4;
        v22[1] = var15_9;
        v22[0] = var2_2;
        return super.a(v22);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void g(Object[] objectArray) {
        SetPopup setPopup;
        long l;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                l = (l2 = j ^ l2) ^ 0x64457B4BFFE8L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8577009069722871665L, (long)l2);
                
                setPopup = this;
                if (callSite != false) break block5;
            
                if (!setPopup.i.isEmpty()) break block6;
                return;
            }
            setPopup = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        setPopup.h(objectArray2);
    }

    private void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x18E4314252FDL;
        long l4 = l2 ^ 0x1F5542E5942CL;
        try {
            this.h.setValue(Double.parseDouble(this.i));
            SetPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
        }
        catch (Exception exception) {
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = new Object[0];
            objectArray2[1] = l3;
            objectArray2[0] = "Error setting value";
            ChatImpl.h(objectArray2);
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = null;
        ClickGuiScreen.j.a(objectArray3);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] var1_1) {
        block25: {
            block23: {
                var5_2 = (Long)var1_1[0];
                var4_3 = (Integer)var1_1[1];
                var3_4 = (Integer)var1_1[2];
                var2_5 = (Integer)var1_1[3];
                v0 = var5_2;
                var7_6 = v0 ^ 103140485781379L;
                var9_7 = v0 ^ 100070260280232L;
                var11_8 = v0 ^ 0L;
                var13_9 = ZkmStringPool.a("r", (long)-5449908877430201303L, (long)var5_2);
                v1 = var4_3;
                v2 = 259;
                {
                    catch (Exception v3) {
                        throw ZkmStringPool.a("r", (Object)v3, (long)-5334770864124183111L, (long)var5_2);
                    }
                }
                if (v1 == v2) {
                    break block23;
                }
                ** GOTO lbl28
            }
            this.i = this.i.substring(0, this.i.length() - 1);
            catch (Exception v4) {
                try {
                    throw ZkmStringPool.a("r", (Object)v4, (long)-5334770864124183111L, (long)var5_2);
lbl28:
                    // 1 sources

                    v5 = var4_3;
                    v6 = 257;
                    ** GOTO lbl35
                }
                catch (Exception v7) {
                    block24: {
                        throw ZkmStringPool.a("r", (Object)v7, (long)-5334770864124183111L, (long)var5_2);
lbl35:
                        // 2 sources

                        if (v5 != v6) break block24;
                        {
                            catch (Exception v8) {
                                throw ZkmStringPool.a("r", (Object)v8, (long)-5334770864124183111L, (long)var5_2);
                            }
                        }
                        v9 = new Object[1];
                        v9[0] = var9_7;
                        this.g(v9);
                        break block25;
                    }
                    try {
                        block26: {
                            try {
                                v10 = var4_3;
                                v11 = 86;
                                break block26;
                                catch (Exception v12) {
                                    throw ZkmStringPool.a("r", (Object)v12, (long)-5334770864124183111L, (long)var5_2);
                                }
                            }
                            catch (Exception v13) {
                                throw ZkmStringPool.a("r", (Object)v13, (long)-5334770864124183111L, (long)var5_2);
                            }
                        }
                        try {
                            if (v10 != v11) break block25;
                            v14 = new Object[2];
                            v14[1] = var7_6;
                            v14[0] = 341;
                            v15 = ClientComponent112.a(v14);
                        }
                        catch (Exception v16) {
                            throw ZkmStringPool.a("r", (Object)v16, (long)-5334770864124183111L, (long)var5_2);
                        }
                        if (!v15) break block25;
                        var14_10 = GLFW.glfwGetClipboardString((long)SetPopup.l.getWindow().handle());
                        try {
                            if (var14_10 == null) break block25;
                        }
                        catch (Exception v17) {
                            throw ZkmStringPool.a("r", (Object)v17, (long)-5334770864124183111L, (long)var5_2);
                        }
                        try {
                            if (var14_10.isEmpty()) break block25;
                            v18 = var14_10;
                        }
                        catch (Exception v19) {
                            throw ZkmStringPool.a("r", (Object)v19, (long)-5334770864124183111L, (long)var5_2);
                        }
                        v18.chars().forEach((IntConsumer)LambdaMetafactory.metafactory(null, null, null, (I)V, lambda$keyPressed$0(int ), (I)V)((SetPopup)this));
                    }
                    catch (Exception var14_11) {
                        // empty catch block
                    }
                }
            }
        }
        v20 = new Object[4];
        v20[3] = var2_5;
        v20[2] = var3_4;
        v20[1] = var4_3;
        v20[0] = var11_8;
        return super.d(v20);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] var1_1) {
        block17: {
            block19: {
                var2_2 = (Long)var1_1[0];
                var4_3 = ((Integer)var1_1[1]).intValue();
                var5_4 = ZkmStringPool.a("r", (long)-567171620992505770L, (long)var2_2);
                v0 = var4_3;
                v1 = '0';
                if (var5_4 != false) ** GOTO lbl38
                {
                    catch (Exception v2) {
                        throw ZkmStringPool.a("r", (Object)v2, (long)-466089010502078010L, (long)var2_2);
                    }
                }
                if (v0 < v1) break block17;
                v3 = var4_3;
                v4 = '9';
                break block19;
                catch (Exception v5) {
                    throw ZkmStringPool.a("r", (Object)v5, (long)-466089010502078010L, (long)var2_2);
                }
            }
            if (v3 > v4) {
                break block17;
            }
            ** GOTO lbl52
            catch (Exception v6) {
                throw ZkmStringPool.a("r", (Object)v6, (long)-466089010502078010L, (long)var2_2);
            }
        }
        try {
            block21: {
                block20: {
                    try {
                        v0 = var4_3;
                        v1 = '.';
                        break block20;
                        catch (Exception v7) {
                            throw ZkmStringPool.a("r", (Object)v7, (long)-466089010502078010L, (long)var2_2);
                        }
                    }
                    catch (Exception v8) {
                        throw ZkmStringPool.a("r", (Object)v8, (long)-466089010502078010L, (long)var2_2);
                    }
                }
                if (v0 != v1) return;
                {
                    catch (Exception v9) {
                        throw ZkmStringPool.a("r", (Object)v9, (long)-466089010502078010L, (long)var2_2);
                    }
                }
                try {
                    v10 = this;
                    if (var5_4 != false) break block21;
                    v11 = v10.i.contains(".");
                }
                catch (Exception v12) {
                    throw ZkmStringPool.a("r", (Object)v12, (long)-466089010502078010L, (long)var2_2);
                }
                if (v11 != false) return;
lbl52:
                // 2 sources

                v10 = this;
            }
            v10.i = v10.i + var4_3;
            return;
        }
        catch (Exception var6_5) {
            // empty catch block
        }
    }

    private /* synthetic */ void lambda$keyPressed$0(int n) {
        long l = j ^ 0x27C89BF73621L;
        long l2 = l ^ 0x79F0A83BFC2AL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (int)((char)n);
        objectArray[0] = l2;
        this.d(objectArray);
    }

    static {
        j = 4891716761358L;
        n = new HashMap(13);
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

