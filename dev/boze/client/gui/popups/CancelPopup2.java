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
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class CancelPopup2
extends ClientComponent33 {
    private static final String[] g;
    private final String[] h;
    private final Runnable i;
    private static final long j;

    public CancelPopup2(String string, long l, String[] stringArray, Runnable runnable) {
        long l2 = (l = j ^ l) ^ 0x3CE537879FAFL;
        super(l2, string, 0.18, 0.13);
        this.h = stringArray;
        this.i = runnable;
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0xEDC699E7156L;
        long l4 = l2 ^ 0x5EAF7BB1FED1L;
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
            long l3 = l2 ^ 0x5BB68C97A510L;
            long l4 = l2 ^ 0x5D66472C84AFL;
            double d2 = 0.0;
            String[] stringArray = g;
            int n = stringArray.length;
            CallSite callSite = ZkmStringPool.a("r", (long)-4041459658007599831L, (long)l);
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
        long l2 = (l = j ^ l) ^ 0x80CDEA6E662L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.b + this.d * 0.5 - this.b(objectArray2) * 0.5;
    }

    private double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x8AA0EF73B10L;
        long l4 = l2 ^ 0x58D91CD8B497L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        return ClientAccessor23.a(objectArray2).h(objectArray3) + GuiHelper4.a * 2.0;
    }

    private double e(Object[] objectArray) {
        double d;
        block4: {
            long l = (Long)objectArray[0];
            long l2 = l = j ^ l;
            long l3 = l2 ^ 0x3853CB6E48C6L;
            long l4 = l2 ^ 0x5B4DC0937406L;
            long l5 = l2 ^ 0x5D9D0B2855B9L;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            d = this.b(objectArray2);
            String[] stringArray = this.h;
            int n = stringArray.length;
            CallSite callSite = ZkmStringPool.a("r", (long)1657281927048492095L, (long)l);
            for (int i = 0; i < n; ++i) {
                String string = stringArray[i];
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l5;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = string;
                objectArray4[0] = l4;
                d = Math.max(d, ClientAccessor23.a(objectArray3).f(objectArray4));
                
                if (callSite != false) {
                    continue;
                }
                break block4;
            
            }
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l5;
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = this.a;
            objectArray6[0] = l4;
            d = Math.max(d, ClientAccessor23.a(objectArray5).f(objectArray6));
        }
        return d;
    }

    private double f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x108BA49D35BFL;
        long l4 = l2 ^ 0x40F8B6B2BA38L;
        long l5 = l2 ^ 0x26FF4A69DD39L;
        long l6 = l2 ^ 0x20892D00977FL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        double d = ClientAccessor23.a(objectArray2).h(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l5;
        return d + GuiHelper4.a * 5.0 + (double)this.h.length * this.d(objectArray4) + GuiHelper4.a * 5.0 + this.a(objectArray5);
    }

    private double g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = j ^ l) ^ 0x4C1E004C5A4CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.c + (this.e - this.f(objectArray2)) * 0.5;
    }

    private double h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0xCAF3598382EL;
        long l4 = l2 ^ 0x503A914957DDL;
        long l5 = l2 ^ 0x5CDC27B7B7A9L;
        long l6 = l2 ^ 0x3CADBC059AEEL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        double d = ClientAccessor23.a(objectArray2).h(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l6;
        return this.g(objectArray4) + d + GuiHelper4.a * 5.0 + (double)this.h.length * this.d(objectArray5) + GuiHelper4.a * 5.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        long l9;
        long l10;
        block11: {
            double d;
            int n;
            double d2;
            double d3;
            double d4;
            double d5;
            FloatState5 floatState5;
            double d6;
            int n2;
            double d7;
            double d8;
            double d9;
            double d10;
            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
            ((Integer)objectArray[1]).intValue();
            ((Integer)objectArray[2]).intValue();
            l10 = (Long)objectArray[3];
            float f = ((Float)objectArray[4]).floatValue();
            long l11 = l10;
            l9 = l11 ^ 0x4F326EE050EAL;
            long l12 = l11 ^ 0x7A74F08D1304L;
            l8 = l11 ^ 0x13A7CA313F19L;
            l7 = l11 ^ 0x2E8ACB8F492EL;
            long l13 = l11 ^ 0x2681D3380906L;
            l6 = l11 ^ 0x7F30E77DF22AL;
            long l14 = l11 ^ 0x3EC8A7D10952L;
            l5 = l11 ^ 0x75F2519CDC02L;
            l4 = l11 ^ 0x574CC2314908L;
            long l15 = l11 ^ 0x50A30B00042AL;
            long l16 = l11 ^ 0x7B5EB17725E0L;
            l3 = l11 ^ 0x1991B774FED2L;
            l2 = l11 ^ 0x1F417CCFDF6DL;
            l = l11 ^ 0x504FBD5D2AFCL;
            long l17 = l11 ^ 0x67114D17FC85L;
            CallSite callSite2 = ZkmStringPool.a("r", (long)-7193484465685790997L, (long)l10);
            FloatState5.c(new Object[0]);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l13;
            objectArray3[0] = GuiHelper4.a * 0.5;
            ClientAccessor23.a(objectArray2).k(objectArray3);
            callSite = callSite2;
            
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l12;
            this.d = this.e(objectArray4) + GuiHelper4.a * 16.0;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l17;
            this.e = this.f(objectArray5) + GuiHelper4.a * 12.0;
            this.b = (double)CancelPopup2.l.getWindow().getGuiScaledWidth() * 0.5 - this.d * 0.5;
            this.c = (double)CancelPopup2.l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
            d10 = this.b;
            d9 = this.c;
            d8 = this.d;
            d7 = this.e;
            n2 = 15;
            d6 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l10) != false ? GuiHelper4.a * 6.0 : 0.0;
        
            
            Object[] objectArray6 = new Object[8];
            objectArray6[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)l10);
            objectArray6[6] = l15;
            objectArray6[5] = d6;
            objectArray6[4] = n2;
            objectArray6[3] = d7;
            objectArray6[2] = d8;
            objectArray6[1] = d9;
            objectArray6[0] = d10;
            FloatState5.n(objectArray6);
            if (ZkmStringPool.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l10) == false) break block11;
        
            {
                floatState5 = ClickGuiScreen.j.b;
                d5 = this.b;
                d4 = this.c;
                d3 = this.d;
                d2 = this.e;
                n = 15;
                d = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l10) != false ? GuiHelper4.a * 6.0 : 0.0;
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l16;
            float f2 = 1.0f;
            IntState5 intState5 = ISO88591CryptoHelper3.a.b.a(objectArray7);
            double d11 = d;
            int n3 = n;
            double d12 = d2;
            double d13 = d3;
            Object[] objectArray8 = new Object[9];
            objectArray8[8] = Float.valueOf(f2);
            objectArray8[7] = intState5;
            objectArray8[6] = d11;
            objectArray8[5] = n3;
            objectArray8[4] = d12;
            objectArray8[3] = d13;
            objectArray8[2] = l14;
            objectArray8[1] = d4;
            objectArray8[0] = d5;
            floatState5.o(objectArray8);
        }
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l2;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l9;
        double d = ClientAccessor23.a(objectArray9).h(objectArray10);
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l8;
        double d14 = this.g(objectArray11);
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l2;
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l2;
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = this.a;
        objectArray14[0] = l3;
        Object[] objectArray15 = new Object[5];
        objectArray15[4] = l;
        objectArray15[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l10);
        objectArray15[2] = d14;
        objectArray15[1] = this.b + this.d * 0.5 - ClientAccessor23.a(objectArray13).f(objectArray14) * 0.5;
        objectArray15[0] = this.a;
        ClientAccessor23.a(objectArray12).j(objectArray15);
        double d15 = d14 + d + GuiHelper4.a * 5.0;
        for (int i = 0; i < this.h.length; ++i) {
            String string = this.h[i];
            
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l2;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l2;
            Object[] objectArray18 = new Object[2];
            objectArray18[1] = string;
            objectArray18[0] = l3;
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l6;
            Object[] objectArray20 = new Object[5];
            objectArray20[4] = l;
            objectArray20[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l10);
            objectArray20[2] = d15 + (double)i * this.d(objectArray19);
            objectArray20[1] = this.b + this.d * 0.5 - ClientAccessor23.a(objectArray17).f(objectArray18) * 0.5;
            objectArray20[0] = string;
            ClientAccessor23.a(objectArray16).j(objectArray20);
            if (callSite == false) return;
            continue;
        
        }
        Object[] objectArray21 = new Object[2];
        objectArray21[1] = new StringState9[]{ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l10), ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l10)};
        objectArray21[0] = l5;
        this.f(objectArray21);
        Object[] objectArray22 = new Object[1];
        objectArray22[0] = l4;
        FloatState5.d(objectArray22);
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l2;
        Object[] objectArray24 = new Object[1];
        objectArray24[0] = l7;
        ClientAccessor23.a(objectArray23).n(objectArray24);
    }

    private void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9[] stringState9Array = (StringState9[])objectArray[1];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x268B8161538L;
        long l4 = l2 ^ 0x77133B3F872L;
        long l5 = l2 ^ 0x366F0AE4B4C6L;
        long l6 = l2 ^ 0x1DF9DDF641F8L;
        long l7 = l2 ^ 0x54CB6182BB00L;
        long l8 = l2 ^ 0x521BAA399ABFL;
        long l9 = l2 ^ 0x1D156BAB6F2EL;
        long l10 = l2 ^ 0x341C56E2FDBEL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        double d = this.c(objectArray2);
        CallSite callSite = ZkmStringPool.a("r", (long)-2792984950300538550L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l5;
        double d2 = this.h(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        double d3 = this.a(objectArray4);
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
            d4 = ZkmStringPool.a("r", (Object)new Object[0], (long)-2651868218646906427L, (long)l) != false ? GuiHelper4.a * 6.0 : 0.0;
        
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
            objectArray13[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-2811973693271790544L, (long)l);
            objectArray13[2] = d2 + d3 * 0.5 - ClientAccessor23.a(objectArray11).h(objectArray12) * 0.5;
            objectArray13[1] = d + d9 * 0.5 - ClientAccessor23.a(objectArray9).f(objectArray10) * 0.5;
            objectArray13[0] = g[i];
            ClientAccessor23.a(objectArray8).j(objectArray13);
            d += d9 + GuiHelper4.a * 4.0;
            if (callSite == false) continue;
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
        long l3 = l2 ^ 0x4D637325FEFDL;
        long l4 = l2 ^ 0x485BA2A1702L;
        long l5 = l2 ^ 0x7C7D4A72B249L;
        long l6 = l2 ^ 0x1ED92114BD8FL;
        long l7 = l2 ^ 0x1809EAAF9C30L;
        long l8 = l2 ^ 0x7E0E1674FB31L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        double d3 = this.c(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l5;
        double d4 = this.h(objectArray3);
        CallSite callSite = ZkmStringPool.a("r", (long)-2327770646668046395L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l8;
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
                    objectArray7[4] = l4;
                    objectArray7[3] = d7;
                    objectArray7[2] = d8;
                    objectArray7[1] = d9;
                    objectArray7[0] = d10;
                    boolean bl = CancelPopup2.e(objectArray7);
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        long l;
        int n;
        double d;
        double d2;
        block13: {
            long l2;
            long l3;
            block15: {
                int n2;
                long l4;
                block14: {
                    int n3;
                    d2 = (Double)objectArray[0];
                    l4 = (Long)objectArray[1];
                    d = (Double)objectArray[2];
                    n = (Integer)objectArray[3];
                    long l5 = l4;
                    long l6 = l5 ^ 0x4260F836B6ACL;
                    long l7 = l5 ^ 0x7E4DC576387EL;
                    l = l5 ^ 0L;
                    l3 = l5 ^ 0x530A22B3250FL;
                    l2 = l5 ^ 0x62C195F3B34CL;
                    long l8 = l5 ^ 0x49FED94F0164L;
                    long l9 = l5 ^ 0x4AF512E024FCL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1149853328872729910L, (long)l4);
                    
                    Object[] objectArray2 = new Object[7];
                    objectArray2[6] = this.e;
                    objectArray2[5] = this.d;
                    objectArray2[4] = l7;
                    objectArray2[3] = this.c;
                    objectArray2[2] = this.b;
                    objectArray2[1] = d;
                    objectArray2[0] = d2;
                    if (!CancelPopup2.e(objectArray2)) break block13;
                
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l2;
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = l8;
                    objectArray4[1] = true;
                    objectArray4[0] = GuiHelper4.a * 0.5;
                    ClientAccessor23.a(objectArray3).j(objectArray4);
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = l6;
                    objectArray5[1] = d;
                    objectArray5[0] = d2;
                    n2 = this.a(objectArray5);
                    
                    n3 = n2;
                
                    {
                        if (n3 != 0) break block14;
                    }
                    CancelPopup2.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = l9;
                    objectArray6[0] = null;
                    ClickGuiScreen.j.a(objectArray6);
                    break block15;
                }
                
                
                if (n2 != 1) break block15;
            
                CancelPopup2.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                this.i.run();
            
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l2;
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l3;
            ClientAccessor23.a(objectArray7).n(objectArray8);
            return true;
        }
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = n;
        objectArray9[2] = d;
        objectArray9[1] = l;
        objectArray9[0] = d2;
        return super.a(objectArray9);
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
        block13: {
            var2_2 = (Long)var1_1[0];
            var5_3 = (Integer)var1_1[1];
            var4_4 = (Integer)var1_1[2];
            var6_5 = (Integer)var1_1[3];
            v0 = var2_2;
            var7_6 = v0 ^ 0L;
            var9_7 = v0 ^ 35267419267180L;
            var11_8 = ZkmStringPool.a("r", (long)-5432875402791823782L, (long)var2_2);
            
            v1 = var5_3;
            v2 = 257;
        
            {
                if (v1 != v2) ** GOTO lbl-1000
            }
            this.i.run();
            break block13;
lbl-1000:
            // 1 sources

            {
                v7 = var5_3;
            }
            
            if (v7 == 256) {
                v8 = new Object[2];
                v8[1] = var9_7;
                v8[0] = null;
                ClickGuiScreen.j.a(v8);
            }
        
        }
        v10 = new Object[4];
        v10[3] = var6_5;
        v10[2] = var4_4;
        v10[1] = var5_3;
        v10[0] = var7_6;
        return super.d(v10);
    }

    static {
        j = 62296477571536L;
        g = new String[]{"Cancel", "Confirm"};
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

