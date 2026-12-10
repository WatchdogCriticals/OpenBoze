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

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IBeamMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.popups.CancelPopup2;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.ValueSetting9;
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
public class SetPopup3
extends ClientComponent33 {
    private static final String[] g;
    private final ValueSetting9 h;
    private String i;
    private static final long j;
    private static final Map n;

    public SetPopup3(long l, ValueSetting9 valueSetting9) {
        long l2 = (l = j ^ l) ^ 0x736FC042F624L;
        super(l2, valueSetting9.a, 0.16, 0.1);
        this.h = valueSetting9;
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)valueSetting9.a(new Object[0]).floatValue();
        this.i = ClientData15.a(objectArray);
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x6C4C3094DAF7L;
        long l4 = l2 ^ 0x3C3F22BB5570L;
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
            long l3 = l2 ^ 0x5CAF52FDC9ABL;
            long l4 = l2 ^ 0x5A7F9946E814L;
            double d2 = 0.0;
            String[] stringArray = g;
            int n = stringArray.length;
            CallSite callSite = ZkmStringPool.a("r", (long)-6101569614556640878L, (long)l);
            for (int i = 0; i < n; ++i) {
                String string = stringArray[i];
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

    private double c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = j ^ l) ^ 0xB5EFCC8536L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.b + this.d * 0.5 - this.b(objectArray2) * 0.5;
    }

    private double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x6CF6B75F5A70L;
        long l4 = l2 ^ 0x62AC14E6B405L;
        long l5 = l2 ^ 0x3C85A570D5F7L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        double d = ClientAccessor23.a(objectArray2).h(objectArray3);
        double d2 = d + GuiHelper4.a * 6.0;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        return d + GuiHelper4.a * 5.0 + d2 + GuiHelper4.a * 5.0 + this.a(objectArray4);
    }

    private double e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = j ^ l) ^ 0x6C57E598F5C7L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.c + (this.e - this.d(objectArray2)) * 0.5;
    }

    private double f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x46E5A542401FL;
        long l4 = l2 ^ 0x4644F785EFA8L;
        long l5 = l2 ^ 0x1696B76DCF98L;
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
                String string3;
                CallSite callSite;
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
                    l4 = l14 ^ 0x2E8ACB8F492EL;
                    long l15 = l14 ^ 0x2681D3380906L;
                    long l16 = l14 ^ 0x41D24A923E18L;
                    long l17 = l14 ^ 0x3EC8A7D10952L;
                    l3 = l14 ^ 0x574CC2314908L;
                    l12 = l14 ^ 0x4F933C27FF5DL;
                    l11 = l14 ^ 0x3CD2C4A545FL;
                    l10 = l14 ^ 0x50A30B00042AL;
                    l9 = l14 ^ 0x1991B774FED2L;
                    long l18 = l14 ^ 0x7B5EB17725E0L;
                    l8 = l14 ^ 0x458B0A45B24FL;
                    l2 = l14 ^ 0x1F417CCFDF6DL;
                    l7 = l14 ^ 0x504FBD5D2AFCL;
                    l6 = l14 ^ 0x272876A403FBL;
                    l = l14 ^ 0x11F6E8C614DL;
                    CallSite callSite2 = ZkmStringPool.a("r", (long)-7138452083972944744L, (long)l5);
                    FloatState5.c(new Object[0]);
                    callSite = callSite2;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l15;
                    objectArray3[0] = GuiHelper4.a * 0.5;
                    ClientAccessor23.a(objectArray2).k(objectArray3);
                    string3 = "Set value for " + this.a;
                    
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l2;
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = string3;
                    objectArray5[0] = l9;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l6;
                    this.d = Math.max(ClientAccessor23.a(objectArray4).f(objectArray5), this.b(objectArray6)) + GuiHelper4.a * 16.0;
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l16;
                    this.e = this.d(objectArray7) + GuiHelper4.a * 12.0;
                    this.b = (double)SetPopup3.l.getWindow().getGuiScaledWidth() * 0.5 - this.d * 0.5;
                    this.c = (double)SetPopup3.l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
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
                objectArray11[0] = l2;
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l13;
                double d19 = ClientAccessor23.a(objectArray11).h(objectArray12);
                Object[] objectArray13 = new Object[1];
                objectArray13[0] = l12;
                double d20 = this.e(objectArray13);
                Object[] objectArray14 = new Object[1];
                objectArray14[0] = l2;
                Object[] objectArray15 = new Object[1];
                objectArray15[0] = l2;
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
                objectArray18[0] = l8;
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
                objectArray21[0] = l2;
                Object[] objectArray22 = new Object[5];
                objectArray22[4] = l7;
                objectArray22[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l5);
                objectArray22[2] = d24 + d21 * 0.5 - d19 * 0.5;
                objectArray22[1] = d22 + GuiHelper4.a * 3.0;
                objectArray22[0] = string4;
                ClientAccessor23.a(objectArray21).j(objectArray22);
                if (callSite != false) break block17;
            
                {
                    Object[] objectArray23 = new Object[7];
                    objectArray23[6] = d21;
                    objectArray23[5] = d23;
                    objectArray23[4] = l11;
                    objectArray23[3] = d24;
                    objectArray23[2] = d22;
                    objectArray23[1] = (double)n2;
                    objectArray23[0] = (double)n3;
                    if (!SetPopup3.e(objectArray23)) break block18;
                }
                ClickGuiScreen.j.o = IBeamMode.IBeam;
            }
            Object[] objectArray24 = new Object[2];
            objectArray24[1] = new StringState9[]{ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l5), ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l5), ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l5)};
            objectArray24[0] = l;
            this.f(objectArray24);
            Object[] objectArray25 = new Object[1];
            objectArray25[0] = l3;
            FloatState5.d(objectArray25);
            Object[] objectArray26 = new Object[1];
            objectArray26[0] = l2;
            Object[] objectArray27 = new Object[1];
            objectArray27[0] = l4;
            ClientAccessor23.a(objectArray26).n(objectArray27);
        }
    }

    private void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9[] stringState9Array = (StringState9[])objectArray[1];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x2C3B93410525L;
        long l4 = l2 ^ 0x226130F8EB50L;
        long l5 = l2 ^ 0x8C8A52E71B8L;
        long l6 = l2 ^ 0x33AAF6A151E5L;
        long l7 = l2 ^ 0x7A984AD5AB1DL;
        long l8 = l2 ^ 0x2682F7E4E780L;
        long l9 = l2 ^ 0x7C48816E8AA2L;
        long l10 = l2 ^ 0x334640FC7F33L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l8;
        double d = this.c(objectArray2);
        CallSite callSite = ZkmStringPool.a("r", (long)-3898717649464415452L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l5;
        double d2 = this.f(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        double d3 = this.a(objectArray4);
        for (int i = 0; i < g.length; ++i) {
            double d4;
            int n;
            double d5;
            double d6;
            double d7;
            double d8;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l9;
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = g[i];
            objectArray6[0] = l7;
            double d9 = ClientAccessor23.a(objectArray5).f(objectArray6) + GuiHelper4.a * 6.0;
            
            d8 = d;
            d7 = d2;
            d6 = d9;
            d5 = d3;
            n = 15;
            d4 = ZkmStringPool.a("r", (Object)new Object[0], (long)-3805676147951261224L, (long)l) != false ? GuiHelper4.a * 6.0 : 0.0;
        
            Object[] objectArray7 = new Object[8];
            objectArray7[7] = stringState9Array[i];
            objectArray7[6] = l6;
            objectArray7[5] = d4;
            objectArray7[4] = n;
            objectArray7[3] = d5;
            objectArray7[2] = d6;
            objectArray7[1] = d7;
            objectArray7[0] = d8;
            FloatState5.n(objectArray7);
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l9;
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l9;
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = g[i];
            objectArray10[0] = l7;
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l9;
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l3;
            Object[] objectArray13 = new Object[5];
            objectArray13[4] = l10;
            objectArray13[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-3970782339233104851L, (long)l);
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
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x5C6F21CC417EL;
        long l4 = l2 ^ 0x76C6B41ADB96L;
        long l5 = l2 ^ 0x1ECAC0DFABBEL;
        long l6 = l2 ^ 0x4965BE10133L;
        long l7 = l2 ^ 0x588CE6D04DAEL;
        long l8 = l2 ^ 0x246905A208CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l7;
        double d3 = this.c(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        double d4 = this.f(objectArray3);
        CallSite callSite = ZkmStringPool.a("r", (long)7190708164710629642L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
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
                objectArray5[0] = l8;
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
                    objectArray7[4] = l5;
                    objectArray7[3] = d7;
                    objectArray7[2] = d8;
                    objectArray7[1] = d9;
                    objectArray7[0] = d10;
                    boolean bl = SetPopup3.e(objectArray7);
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
                    var9_6 = v0 ^ 138872490440830L;
                    var11_7 = v0 ^ 0L;
                    var13_8 = v0 ^ 129381754183648L;
                    var15_9 = v0 ^ 91302996944143L;
                    var17_10 = v0 ^ 108583583986508L;
                    var19_11 = v0 ^ 2824318789442L;
                    var21_12 = v0 ^ 81358916354404L;
                    var23_13 = v0 ^ 82416444122364L;
                    var25_14 = ZkmStringPool.a("r", (long)-1094829742150311751L, (long)var4_3);
                    
                    v1 = new Object[7];
                    v1[6] = this.e;
                    v1[5] = this.d;
                    v1[4] = var9_6;
                    v1[3] = this.c;
                    v1[2] = this.b;
                    v1[1] = var6_4;
                    v1[0] = var2_2;
                    if (!SetPopup3.e(v1)) break block22;
                
                    v3 = new Object[1];
                    v3[0] = var17_10;
                    v4 = new Object[3];
                    v4[2] = var21_12;
                    v4[1] = true;
                    v4[0] = GuiHelper4.a * 0.5;
                    ClientAccessor23.a(v3).j(v4);
                    v5 = new Object[3];
                    v5[2] = var6_4;
                    v5[1] = var2_2;
                    v5[0] = var19_11;
                    var26_15 = this.a(v5);
                    
                    v6 = var26_15;
                
                    {
                        if (v6 != 0) break block23;
                    }
                    SetPopup3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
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
                this.h.b(new Object[0]);
                SetPopup3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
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
                    v18[0] = var13_8;
                    this.g(v18);
                }
            
            }
            v20 = new Object[1];
            v20[0] = var17_10;
            v21 = new Object[1];
            v21[0] = var15_9;
            ClientAccessor23.a(v20).n(v21);
            return true;
        }
        v22 = new Object[4];
        v22[3] = var8_5;
        v22[2] = var6_4;
        v22[1] = var11_7;
        v22[0] = var2_2;
        return super.a(v22);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] var1_1) {
        block18: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2 = SetPopup3.j ^ var2_2;
            var4_3 = v0 ^ 20324387837786L;
            var6_4 = v0 ^ 100051180669263L;
            var8_5 = v0 ^ 102596177203102L;
            var10_6 = ZkmStringPool.a("r", (long)6605784070277008347L, (long)var2_2);
            v1 = this.i;
            {
                catch (Exception v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)6561476213916622742L, (long)var2_2);
                }
                ** try [egrp 1[TRYBLOCK] [3 : 56->76)] { 
lbl15:
                // 1 sources

                if (v1.isEmpty()) {
                    return;
                }
            }
lbl18:
            // 1 sources

            catch (Exception v3) {
                throw ZkmStringPool.a("r", (Object)v3, (long)6561476213916622742L, (long)var2_2);
            }
            try {
                var11_7 = Float.parseFloat(this.i);
            }
            catch (Exception var12_8) {
                v4 = new Object[3];
                v4[2] = new Object[0];
                v4[1] = var6_4;
                v4[0] = "Error setting value";
                ChatImpl.h(v4);
                return;
            }
            try {
                cfr_temp_0 = var11_7 - this.h.p;
                v5 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
            }
            catch (Exception v6) {
                try {
                    throw ZkmStringPool.a("r", (Object)v6, (long)6561476213916622742L, (long)var2_2);
                }
                catch (Exception v7) {
                    throw ZkmStringPool.a("r", (Object)v7, (long)6561476213916622742L, (long)var2_2);
                }
            }
            {
                if (v5 < 0) ** GOTO lbl45
            }
            try {
                cfr_temp_1 = var11_7 - this.h.q;
                if ((cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1)) <= 0) break block18;
lbl45:
                // 2 sources

                v8 = new String[3];
                v8[0] = "Value is outside the safe range.";
                v8[1] = "This may cause instability or crashes.";
                v8[2] = "Allowed: " + this.h.p + " - " + this.h.q;
                v9 = new Object[2];
                v9[1] = var8_5;
                v9[0] = new CancelPopup2("Warning", var4_3, v8, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, h(), ()V)((SetPopup3)this));
                ClickGuiScreen.j.a(v9);
                return;
            }
            catch (Exception v10) {
                try {
                    throw ZkmStringPool.a("r", (Object)v10, (long)6561476213916622742L, (long)var2_2);
                }
                catch (Exception v11) {
                    throw ZkmStringPool.a("r", (Object)v11, (long)6561476213916622742L, (long)var2_2);
                }
            }
        }
        this.h();
    }

    private void h() {
        long l;
        long l2 = l = j ^ 0x3E975C2B9523L;
        long l3 = l2 ^ 0x29C37111B666L;
        long l4 = l2 ^ 0x2E7202B670B7L;
        try {
            this.h.c(new Object[]{Float.valueOf(Float.parseFloat(this.i))});
            SetPopup3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
        }
        catch (Exception exception) {
            Object[] objectArray = new Object[3];
            objectArray[2] = new Object[0];
            objectArray[1] = l3;
            objectArray[0] = "Error setting value";
            ChatImpl.h(objectArray);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = null;
        ClickGuiScreen.j.a(objectArray);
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
                var9_7 = v0 ^ 0L;
                var11_8 = v0 ^ 34404003011440L;
                var13_9 = ZkmStringPool.a("r", (long)-5432875402791823782L, (long)var5_2);
                v1 = var4_3;
                v2 = 259;
                {
                    catch (Exception v3) {
                        throw ZkmStringPool.a("r", (Object)v3, (long)-5405033655953182620L, (long)var5_2);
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
                    throw ZkmStringPool.a("r", (Object)v4, (long)-5405033655953182620L, (long)var5_2);
lbl28:
                    // 1 sources

                    v5 = var4_3;
                    v6 = 257;
                    ** GOTO lbl35
                }
                catch (Exception v7) {
                    block24: {
                        throw ZkmStringPool.a("r", (Object)v7, (long)-5405033655953182620L, (long)var5_2);
lbl35:
                        // 2 sources

                        if (v5 != v6) break block24;
                        {
                            catch (Exception v8) {
                                throw ZkmStringPool.a("r", (Object)v8, (long)-5405033655953182620L, (long)var5_2);
                            }
                        }
                        v9 = new Object[1];
                        v9[0] = var11_8;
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
                                    throw ZkmStringPool.a("r", (Object)v12, (long)-5405033655953182620L, (long)var5_2);
                                }
                            }
                            catch (Exception v13) {
                                throw ZkmStringPool.a("r", (Object)v13, (long)-5405033655953182620L, (long)var5_2);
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
                            throw ZkmStringPool.a("r", (Object)v16, (long)-5405033655953182620L, (long)var5_2);
                        }
                        if (!v15) break block25;
                        var14_10 = GLFW.glfwGetClipboardString((long)SetPopup3.l.getWindow().handle());
                        try {
                            if (var14_10 == null) break block25;
                        }
                        catch (Exception v17) {
                            throw ZkmStringPool.a("r", (Object)v17, (long)-5405033655953182620L, (long)var5_2);
                        }
                        try {
                            if (var14_10.isEmpty()) break block25;
                            v18 = var14_10;
                        }
                        catch (Exception v19) {
                            throw ZkmStringPool.a("r", (Object)v19, (long)-5405033655953182620L, (long)var5_2);
                        }
                        v18.chars().forEach((IntConsumer)LambdaMetafactory.metafactory(null, null, null, (I)V, lambda$keyPressed$0(int ), (I)V)((SetPopup3)this));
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
        v20[0] = var9_7;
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
                var3_2 = (Long)var1_1[0];
                var2_3 = ((Integer)var1_1[1]).intValue();
                var5_4 = ZkmStringPool.a("r", (long)-511857635420825051L, (long)var3_2);
                v0 = var2_3;
                v1 = '0';
                if (var5_4 == false) ** GOTO lbl38
                {
                    catch (Exception v2) {
                        throw ZkmStringPool.a("r", (Object)v2, (long)-539730274877408229L, (long)var3_2);
                    }
                }
                if (v0 < v1) break block17;
                v3 = var2_3;
                v4 = '9';
                break block19;
                catch (Exception v5) {
                    throw ZkmStringPool.a("r", (Object)v5, (long)-539730274877408229L, (long)var3_2);
                }
            }
            if (v3 > v4) {
                break block17;
            }
            ** GOTO lbl52
            catch (Exception v6) {
                throw ZkmStringPool.a("r", (Object)v6, (long)-539730274877408229L, (long)var3_2);
            }
        }
        try {
            block21: {
                block20: {
                    try {
                        v0 = var2_3;
                        v1 = '.';
                        break block20;
                        catch (Exception v7) {
                            throw ZkmStringPool.a("r", (Object)v7, (long)-539730274877408229L, (long)var3_2);
                        }
                    }
                    catch (Exception v8) {
                        throw ZkmStringPool.a("r", (Object)v8, (long)-539730274877408229L, (long)var3_2);
                    }
                }
                if (v0 != v1) return;
                {
                    catch (Exception v9) {
                        throw ZkmStringPool.a("r", (Object)v9, (long)-539730274877408229L, (long)var3_2);
                    }
                }
                try {
                    v10 = this;
                    if (var5_4 == false) break block21;
                    v11 = v10.i.contains(".");
                }
                catch (Exception v12) {
                    throw ZkmStringPool.a("r", (Object)v12, (long)-539730274877408229L, (long)var3_2);
                }
                if (v11 != false) return;
lbl52:
                // 2 sources

                v10 = this;
            }
            v10.i = v10.i + var2_3;
            return;
        }
        catch (Exception var6_5) {
            // empty catch block
        }
    }

    private /* synthetic */ void lambda$keyPressed$0(int n) {
        long l = j ^ 0x5E2950845355L;
        long l2 = l ^ 0x6675016F9AD2L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (int)((char)n);
        objectArray[0] = l2;
        this.d(objectArray);
    }

    static {
        j = 107849098015874L;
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

