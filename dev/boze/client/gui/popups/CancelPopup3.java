/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.popups.AddAccountPopup;
import dev.boze.client.gui.popups.AddPopup2;
import dev.boze.client.gui.popups.AddPopup4;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.OptionBaseSubclass3;
import dev.boze.client.utils.AccountsUuidHelper;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.XstsTokenNetworkHelper;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class CancelPopup3
extends ClientComponent33 {
    private final OptionBaseSubclass3 g;
    private double h;
    private static final long i = 129216099928335L;
    private static final Map m = new HashMap(13);

    public CancelPopup3(long l, OptionBaseSubclass3 optionBaseSubclass3) {
        long l2 = (l = i ^ l) ^ 0x8115A5FEB05L;
        super(l2, "Add Account", 0.1, 0.2);
        this.g = optionBaseSubclass3;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        double d;
        int n;
        double d2;
        double d3;
        double d4;
        double d5;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        block21: {
            block20: {
                double d6;
                int n2;
                double d7;
                double d8;
                double d9;
                double d10;
                double d11;
                int n3;
                double d12;
                double d13;
                double d14;
                double d15;
                double d16;
                int n4;
                double d17;
                double d18;
                double d19;
                double d20;
                block18: {
                    block19: {
                        double d21;
                        int n5;
                        double d22;
                        double d23;
                        double d24;
                        double d25;
                        FloatState5 floatState5;
                        double d26;
                        int n6;
                        double d27;
                        double d28;
                        double d29;
                        double d30;
                        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                        ((Integer)objectArray[1]).intValue();
                        ((Integer)objectArray[2]).intValue();
                        l8 = (Long)objectArray[3];
                        float f = ((Float)objectArray[4]).floatValue();
                        long l9 = l8;
                        l7 = l9 ^ 0x4F326EE050EAL;
                        long l10 = l9 ^ 0x3EC8A7D10952L;
                        l6 = l9 ^ 0x574CC2314908L;
                        l5 = l9 ^ 0x50A30B00042AL;
                        long l11 = l9 ^ 0x7B5EB17725E0L;
                        l4 = l9 ^ 0x1991B774FED2L;
                        l3 = l9 ^ 0x2E8ACB8F492EL;
                        l2 = l9 ^ 0x1F417CCFDF6DL;
                        l = l9 ^ 0x504FBD5D2AFCL;
                        long l12 = l9 ^ 0x2681D3380906L;
                        FloatState5.c(new Object[0]);
                        CallSite callSite = ZkmStringPool.a("r", (long)-7193484465685790997L, (long)l8);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l12;
                        objectArray3[0] = GuiHelper4.a * 0.5;
                        ClientAccessor23.a(objectArray2).k(objectArray3);
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = l2;
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l7;
                        this.h = (this.e - GuiHelper4.a * 36.0 - ClientAccessor23.a(objectArray4).h(objectArray5)) / 4.0;
                        CallSite callSite2 = callSite;
                        
                        d30 = this.b;
                        d29 = this.c;
                        d28 = this.d;
                        d27 = this.e;
                        n6 = 15;
                        d26 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) != false ? GuiHelper4.a * 6.0 : 0.0;
                    
                        
                        Object[] objectArray6 = new Object[8];
                        objectArray6[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)l8);
                        objectArray6[6] = l5;
                        objectArray6[5] = d26;
                        objectArray6[4] = n6;
                        objectArray6[3] = d27;
                        objectArray6[2] = d28;
                        objectArray6[1] = d29;
                        objectArray6[0] = d30;
                        FloatState5.n(objectArray6);
                        if (callSite2 == false) break block18;
                    
                        {
                            if (ZkmStringPool.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l8) == false) break block19;
                            floatState5 = ClickGuiScreen.j.b;
                            d25 = this.b;
                            d24 = this.c;
                            d23 = this.d;
                            d22 = this.e;
                            n5 = 15;
                            d21 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) != false ? GuiHelper4.a * 6.0 : 0.0;
                        }
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l11;
                        float f2 = 1.0f;
                        IntState5 intState5 = ISO88591CryptoHelper3.a.b.a(objectArray7);
                        double d31 = d21;
                        int n7 = n5;
                        double d32 = d22;
                        double d33 = d23;
                        Object[] objectArray8 = new Object[9];
                        objectArray8[8] = Float.valueOf(f2);
                        objectArray8[7] = intState5;
                        objectArray8[6] = d31;
                        objectArray8[5] = n7;
                        objectArray8[4] = d32;
                        objectArray8[3] = d33;
                        objectArray8[2] = l10;
                        objectArray8[1] = d24;
                        objectArray8[0] = d25;
                        floatState5.o(objectArray8);
                    }
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l2;
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l2;
                    Object[] objectArray11 = new Object[2];
                    objectArray11[1] = this.a;
                    objectArray11[0] = l4;
                    Object[] objectArray12 = new Object[5];
                    objectArray12[4] = l;
                    objectArray12[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l8);
                    objectArray12[2] = this.c + GuiHelper4.a * 6.0;
                    objectArray12[1] = this.b + this.d * 0.5 - ClientAccessor23.a(objectArray10).f(objectArray11) * 0.5;
                    objectArray12[0] = this.a;
                    ClientAccessor23.a(objectArray9).j(objectArray12);
                }
                
                d20 = this.b + GuiHelper4.a * 6.0;
                Object[] objectArray13 = new Object[1];
                objectArray13[0] = l2;
                Object[] objectArray14 = new Object[1];
                objectArray14[0] = l7;
                d19 = this.c + GuiHelper4.a * 12.0 + ClientAccessor23.a(objectArray13).h(objectArray14);
                d18 = this.d - GuiHelper4.a * 12.0;
                d17 = this.h;
                n4 = 15;
                d16 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) != false ? GuiHelper4.a * 6.0 : 0.0;
            
                
                Object[] objectArray15 = new Object[8];
                objectArray15[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l8);
                objectArray15[6] = l5;
                objectArray15[5] = d16;
                objectArray15[4] = n4;
                objectArray15[3] = d17;
                objectArray15[2] = d18;
                objectArray15[1] = d19;
                objectArray15[0] = d20;
                FloatState5.n(objectArray15);
                Object[] objectArray16 = new Object[1];
                objectArray16[0] = l2;
                Object[] objectArray17 = new Object[1];
                objectArray17[0] = l2;
                Object[] objectArray18 = new Object[2];
                objectArray18[1] = "Microsoft";
                objectArray18[0] = l4;
                Object[] objectArray19 = new Object[1];
                objectArray19[0] = l2;
                Object[] objectArray20 = new Object[1];
                objectArray20[0] = l7;
                Object[] objectArray21 = new Object[1];
                objectArray21[0] = l2;
                Object[] objectArray22 = new Object[1];
                objectArray22[0] = l7;
                Object[] objectArray23 = new Object[5];
                objectArray23[4] = l;
                objectArray23[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l8);
                objectArray23[2] = this.c + GuiHelper4.a * 12.0 + ClientAccessor23.a(objectArray19).h(objectArray20) + this.h * 0.5 - ClientAccessor23.a(objectArray21).h(objectArray22) * 0.5;
                objectArray23[1] = this.b + this.d * 0.5 - ClientAccessor23.a(objectArray17).f(objectArray18) * 0.5;
                objectArray23[0] = "Microsoft";
                ClientAccessor23.a(objectArray16).j(objectArray23);
                d15 = this.b + GuiHelper4.a * 6.0;
                Object[] objectArray24 = new Object[1];
                objectArray24[0] = l2;
                Object[] objectArray25 = new Object[1];
                objectArray25[0] = l7;
                d14 = this.c + this.h + GuiHelper4.a * 18.0 + ClientAccessor23.a(objectArray24).h(objectArray25);
                d13 = this.d - GuiHelper4.a * 12.0;
                d12 = this.h;
                n3 = 15;
                d11 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) != false ? GuiHelper4.a * 6.0 : 0.0;
            
                
                Object[] objectArray26 = new Object[8];
                objectArray26[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l8);
                objectArray26[6] = l5;
                objectArray26[5] = d11;
                objectArray26[4] = n3;
                objectArray26[3] = d12;
                objectArray26[2] = d13;
                objectArray26[1] = d14;
                objectArray26[0] = d15;
                FloatState5.n(objectArray26);
                Object[] objectArray27 = new Object[1];
                objectArray27[0] = l2;
                Object[] objectArray28 = new Object[1];
                objectArray28[0] = l2;
                Object[] objectArray29 = new Object[2];
                objectArray29[1] = "Altening";
                objectArray29[0] = l4;
                Object[] objectArray30 = new Object[1];
                objectArray30[0] = l2;
                Object[] objectArray31 = new Object[1];
                objectArray31[0] = l7;
                Object[] objectArray32 = new Object[1];
                objectArray32[0] = l2;
                Object[] objectArray33 = new Object[1];
                objectArray33[0] = l7;
                Object[] objectArray34 = new Object[5];
                objectArray34[4] = l;
                objectArray34[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l8);
                objectArray34[2] = this.c + this.h + GuiHelper4.a * 18.0 + ClientAccessor23.a(objectArray30).h(objectArray31) + this.h * 0.5 - ClientAccessor23.a(objectArray32).h(objectArray33) * 0.5;
                objectArray34[1] = this.b + this.d * 0.5 - ClientAccessor23.a(objectArray28).f(objectArray29) * 0.5;
                objectArray34[0] = "Altening";
                ClientAccessor23.a(objectArray27).j(objectArray34);
                d10 = this.b + GuiHelper4.a * 6.0;
                Object[] objectArray35 = new Object[1];
                objectArray35[0] = l2;
                Object[] objectArray36 = new Object[1];
                objectArray36[0] = l7;
                d9 = this.c + this.h * 2.0 + GuiHelper4.a * 24.0 + ClientAccessor23.a(objectArray35).h(objectArray36);
                d8 = this.d - GuiHelper4.a * 12.0;
                d7 = this.h;
                n2 = 15;
                d6 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) != false ? GuiHelper4.a * 6.0 : 0.0;
            
                
                Object[] objectArray37 = new Object[8];
                objectArray37[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l8);
                objectArray37[6] = l5;
                objectArray37[5] = d6;
                objectArray37[4] = n2;
                objectArray37[3] = d7;
                objectArray37[2] = d8;
                objectArray37[1] = d9;
                objectArray37[0] = d10;
                FloatState5.n(objectArray37);
                Object[] objectArray38 = new Object[1];
                objectArray38[0] = l2;
                Object[] objectArray39 = new Object[1];
                objectArray39[0] = l2;
                Object[] objectArray40 = new Object[2];
                objectArray40[1] = "Cracked";
                objectArray40[0] = l4;
                Object[] objectArray41 = new Object[1];
                objectArray41[0] = l2;
                Object[] objectArray42 = new Object[1];
                objectArray42[0] = l7;
                Object[] objectArray43 = new Object[1];
                objectArray43[0] = l2;
                Object[] objectArray44 = new Object[1];
                objectArray44[0] = l7;
                Object[] objectArray45 = new Object[5];
                objectArray45[4] = l;
                objectArray45[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l8);
                objectArray45[2] = this.c + this.h * 2.0 + GuiHelper4.a * 24.0 + ClientAccessor23.a(objectArray41).h(objectArray42) + this.h * 0.5 - ClientAccessor23.a(objectArray43).h(objectArray44) * 0.5;
                objectArray45[1] = this.b + this.d * 0.5 - ClientAccessor23.a(objectArray39).f(objectArray40) * 0.5;
                objectArray45[0] = "Cracked";
                ClientAccessor23.a(objectArray38).j(objectArray45);
                d5 = this.b + GuiHelper4.a * 6.0;
                Object[] objectArray46 = new Object[1];
                objectArray46[0] = l2;
                Object[] objectArray47 = new Object[1];
                objectArray47[0] = l7;
                d4 = this.c + this.h * 3.0 + GuiHelper4.a * 30.0 + ClientAccessor23.a(objectArray46).h(objectArray47);
                d3 = this.d - GuiHelper4.a * 12.0;
                d2 = this.h;
                n = 15;
                if (ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) == false) break block20;
                d = GuiHelper4.a * 6.0;
                break block21;
            
            }
            d = 0.0;
        }
        Object[] objectArray48 = new Object[8];
        objectArray48[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l8);
        objectArray48[6] = l5;
        objectArray48[5] = d;
        objectArray48[4] = n;
        objectArray48[3] = d2;
        objectArray48[2] = d3;
        objectArray48[1] = d4;
        objectArray48[0] = d5;
        FloatState5.n(objectArray48);
        Object[] objectArray49 = new Object[1];
        objectArray49[0] = l2;
        Object[] objectArray50 = new Object[1];
        objectArray50[0] = l2;
        Object[] objectArray51 = new Object[2];
        objectArray51[1] = "Cancel";
        objectArray51[0] = l4;
        Object[] objectArray52 = new Object[1];
        objectArray52[0] = l2;
        Object[] objectArray53 = new Object[1];
        objectArray53[0] = l7;
        Object[] objectArray54 = new Object[1];
        objectArray54[0] = l2;
        Object[] objectArray55 = new Object[1];
        objectArray55[0] = l7;
        Object[] objectArray56 = new Object[5];
        objectArray56[4] = l;
        objectArray56[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l8);
        objectArray56[2] = this.c + this.h * 3.0 + GuiHelper4.a * 30.0 + ClientAccessor23.a(objectArray52).h(objectArray53) + this.h * 0.5 - ClientAccessor23.a(objectArray54).h(objectArray55) * 0.5;
        objectArray56[1] = this.b + this.d * 0.5 - ClientAccessor23.a(objectArray50).f(objectArray51) * 0.5;
        objectArray56[0] = "Cancel";
        ClientAccessor23.a(objectArray49).j(objectArray56);
        Object[] objectArray57 = new Object[1];
        objectArray57[0] = l6;
        FloatState5.d(objectArray57);
        Object[] objectArray58 = new Object[1];
        objectArray58[0] = l2;
        Object[] objectArray59 = new Object[1];
        objectArray59[0] = l3;
        ClientAccessor23.a(objectArray58).n(objectArray59);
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
        block31: {
            long l2;
            long l3;
            block33: {
                boolean bl;
                boolean bl2;
                d2 = (Double)objectArray[0];
                long l4 = (Long)objectArray[1];
                d = (Double)objectArray[2];
                n = (Integer)objectArray[3];
                long l5 = l4;
                long l6 = l5 ^ 0x32B287DC3CCBL;
                long l7 = l5 ^ 0x7BF7731407C9L;
                long l8 = l5 ^ 0x7E4DC576387EL;
                long l9 = l5 ^ 0x609ED3CA7A73L;
                int n2 = (int)(l9 >>> 32);
                int n3 = (int)(l9 << 32 >>> 40);
                int n4 = (int)(l9 << 56 >>> 56);
                l = l5 ^ 0L;
                l3 = l5 ^ 0x530A22B3250FL;
                l2 = l5 ^ 0x62C195F3B34CL;
                long l10 = l5 ^ 0x52A4D2D79F1L;
                long l11 = l5 ^ 0x49FED94F0164L;
                long l12 = l5 ^ 0x4AF512E024FCL;
                long l13 = l5 ^ 0x78070CB41030L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1094829742150311751L, (long)l4);
                
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = this.e;
                objectArray2[5] = this.d;
                objectArray2[4] = l8;
                objectArray2[3] = this.c;
                objectArray2[2] = this.b;
                objectArray2[1] = d;
                objectArray2[0] = d2;
                bl2 = CancelPopup3.e(objectArray2);
            
                {
                    if (!bl2) break block31;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l2;
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = l11;
                    objectArray4[1] = true;
                    objectArray4[0] = GuiHelper4.a * 0.5;
                    ClientAccessor23.a(objectArray3).j(objectArray4);
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l2;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l6;
                    Object[] objectArray7 = new Object[7];
                    objectArray7[6] = this.h;
                    objectArray7[5] = this.d - GuiHelper4.a * 12.0;
                    objectArray7[4] = l8;
                    objectArray7[3] = this.c + this.h * 3.0 + GuiHelper4.a * 30.0 + ClientAccessor23.a(objectArray5).h(objectArray6);
                    objectArray7[2] = this.b + GuiHelper4.a * 6.0;
                    objectArray7[1] = d;
                    objectArray7[0] = d2;
                    bl = CancelPopup3.e(objectArray7);
                }
                if (bl) {
                    CancelPopup3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = l12;
                    objectArray8[0] = new AddAccountPopup(l7, this.g);
                    ClickGuiScreen.j.a(objectArray8);
                } else {
                    block34: {
                        block32: {
                            Object[] objectArray9 = new Object[1];
                            objectArray9[0] = l2;
                            Object[] objectArray10 = new Object[1];
                            objectArray10[0] = l6;
                            Object[] objectArray11 = new Object[7];
                            objectArray11[6] = this.h;
                            objectArray11[5] = this.d - GuiHelper4.a * 12.0;
                            objectArray11[4] = l8;
                            objectArray11[3] = this.c + this.h * 2.0 + GuiHelper4.a * 24.0 + ClientAccessor23.a(objectArray9).h(objectArray10);
                            objectArray11[2] = this.b + GuiHelper4.a * 6.0;
                            objectArray11[1] = d;
                            objectArray11[0] = d2;
                            boolean bl3 = CancelPopup3.e(objectArray11);
                            
                            
                            if (!bl3) break block32;
                        
                            CancelPopup3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                            Object[] objectArray12 = new Object[2];
                            objectArray12[1] = l12;
                            objectArray12[0] = new AddPopup2(this.g, l13);
                            ClickGuiScreen.j.a(objectArray12);
                            break block33;
                        
                        }
                        Object[] objectArray13 = new Object[1];
                        objectArray13[0] = l2;
                        Object[] objectArray14 = new Object[1];
                        objectArray14[0] = l6;
                        Object[] objectArray15 = new Object[7];
                        objectArray15[6] = this.h;
                        objectArray15[5] = this.d - GuiHelper4.a * 12.0;
                        objectArray15[4] = l8;
                        objectArray15[3] = this.c + this.h + GuiHelper4.a * 18.0 + ClientAccessor23.a(objectArray13).h(objectArray14);
                        objectArray15[2] = this.b + GuiHelper4.a * 6.0;
                        objectArray15[1] = d;
                        objectArray15[0] = d2;
                        boolean bl4 = CancelPopup3.e(objectArray15);
                        
                        
                        if (!bl4) break block34;
                    
                        CancelPopup3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                        Object[] objectArray16 = new Object[2];
                        objectArray16[1] = l12;
                        objectArray16[0] = new AddPopup4(n2, this.g, n3, (byte)n4);
                        ClickGuiScreen.j.a(objectArray16);
                        break block33;
                    
                    }
                    Object[] objectArray17 = new Object[1];
                    objectArray17[0] = l2;
                    Object[] objectArray18 = new Object[1];
                    objectArray18[0] = l6;
                    Object[] objectArray19 = new Object[7];
                    objectArray19[6] = this.h;
                    objectArray19[5] = this.d - GuiHelper4.a * 12.0;
                    objectArray19[4] = l8;
                    objectArray19[3] = this.c + GuiHelper4.a * 12.0 + ClientAccessor23.a(objectArray17).h(objectArray18);
                    objectArray19[2] = this.b + GuiHelper4.a * 6.0;
                    objectArray19[1] = d;
                    objectArray19[0] = d2;
                    boolean bl5 = CancelPopup3.e(objectArray19);
                    
                    
                    if (!bl5) break block33;
                
                    CancelPopup3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)SoundEvents.UI_STONECUTTER_SELECT_RECIPE, (float)1.0f));
                    Object[] objectArray20 = new Object[2];
                    objectArray20[1] = string -> {
                        long l;
                        long l2 = l = i ^ 0x70E7FAA474ABL;
                        long l3 = l2 ^ 0x4693215CCF87L;
                        long l4 = l2 ^ 0x779140A8ECB2L;
                        if (string != null) {
                            AccountsUuidHelper accountsUuidHelper = new AccountsUuidHelper((String)string);
                            Object[] objectArray = new Object[2];
                            objectArray[1] = this.g;
                            objectArray[0] = accountsUuidHelper;
                            AddAccountPopup.t(objectArray);
                            CancelPopup3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l4;
                            objectArray2[0] = new AddAccountPopup(l3, this.g);
                            ClickGuiScreen.j.a(objectArray2);
                        }
                    };
                    objectArray20[0] = l10;
                    XstsTokenNetworkHelper.a(objectArray20);
                
                }
            }
            Object[] objectArray21 = new Object[1];
            objectArray21[0] = l2;
            Object[] objectArray22 = new Object[1];
            objectArray22[0] = l3;
            ClientAccessor23.a(objectArray21).n(objectArray22);
            return true;
        }
        Object[] objectArray23 = new Object[4];
        objectArray23[3] = n;
        objectArray23[2] = d;
        objectArray23[1] = l;
        objectArray23[0] = d2;
        return super.a(objectArray23);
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

