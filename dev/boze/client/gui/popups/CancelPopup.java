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
import dev.boze.client.gui.components.ClientComponent103;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.popups.ActivePopup;
import dev.boze.client.gui.popups.ClosePopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBaseSubclass;
import dev.boze.client.utils.ISO88591CryptoHelper3;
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
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class CancelPopup
extends ClientComponent33 {
    private final OptionBaseSubclass g;
    private String h;
    private static final long i = 56914192268891L;
    private static final Map m = new HashMap(13);

    public CancelPopup(long l, OptionBaseSubclass optionBaseSubclass) {
        long l2 = (l = i ^ l) ^ 0x5AB039DDF9DAL;
        super(l2, optionBaseSubclass.a, 0.2, 0.2);
        this.g = optionBaseSubclass;
        this.h = "";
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
        block23: {
            block22: {
                double d6;
                int n2;
                double d7;
                double d8;
                int n3;
                double d9;
                double d10;
                double d11;
                double d12;
                String string;
                double d13;
                double d14;
                CallSite callSite;
                long l9;
                int n4;
                int n5;
                block21: {
                    block20: {
                        String string2;
                        String string3;
                        block19: {
                            double d15;
                            int n6;
                            double d16;
                            double d17;
                            double d18;
                            double d19;
                            FloatState5 floatState5;
                            double d20;
                            int n7;
                            double d21;
                            double d22;
                            double d23;
                            double d24;
                            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                            n5 = (Integer)objectArray[1];
                            n4 = (Integer)objectArray[2];
                            l8 = (Long)objectArray[3];
                            float f = ((Float)objectArray[4]).floatValue();
                            long l10 = l8;
                            l7 = l10 ^ 0x4F326EE050EAL;
                            long l11 = l10 ^ 0x3EC8A7D10952L;
                            l6 = l10 ^ 0x574CC2314908L;
                            l9 = l10 ^ 0x3CD2C4A545FL;
                            l5 = l10 ^ 0x50A30B00042AL;
                            long l12 = l10 ^ 0x7B5EB17725E0L;
                            l4 = l10 ^ 0x1991B774FED2L;
                            l3 = l10 ^ 0x2E8ACB8F492EL;
                            l2 = l10 ^ 0x1F417CCFDF6DL;
                            l = l10 ^ 0x504FBD5D2AFCL;
                            long l13 = l10 ^ 0x2681D3380906L;
                            FloatState5.c(new Object[0]);
                            CallSite callSite2 = ZkmStringPool.a("r", (long)-7138452083972944744L, (long)l8);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l2;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l13;
                            objectArray3[0] = GuiHelper4.a * 0.834;
                            ClientAccessor23.a(objectArray2).k(objectArray3);
                            callSite = callSite2;
                            
                            d24 = this.b;
                            d23 = this.c;
                            d22 = this.d;
                            d21 = this.e;
                            n7 = 15;
                            d20 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) != false ? GuiHelper4.a * 6.0 : 0.0;
                        
                            
                            Object[] objectArray4 = new Object[8];
                            objectArray4[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)l8);
                            objectArray4[6] = l5;
                            objectArray4[5] = d20;
                            objectArray4[4] = n7;
                            objectArray4[3] = d21;
                            objectArray4[2] = d22;
                            objectArray4[1] = d23;
                            objectArray4[0] = d24;
                            FloatState5.n(objectArray4);
                            if (ZkmStringPool.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l8) == false) break block19;
                        
                            {
                                floatState5 = ClickGuiScreen.j.b;
                                d19 = this.b;
                                d18 = this.c;
                                d17 = this.d;
                                d16 = this.e;
                                n6 = 15;
                                d15 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) != false ? GuiHelper4.a * 6.0 : 0.0;
                            }
                            Object[] objectArray5 = new Object[1];
                            objectArray5[0] = l12;
                            float f2 = 1.0f;
                            IntState5 intState5 = ISO88591CryptoHelper3.a.b.a(objectArray5);
                            d14 = d15;
                            int n8 = n6;
                            double d25 = d16;
                            double d26 = d17;
                            Object[] objectArray6 = new Object[9];
                            objectArray6[8] = Float.valueOf(f2);
                            objectArray6[7] = intState5;
                            objectArray6[6] = d14;
                            objectArray6[5] = n8;
                            objectArray6[4] = d25;
                            objectArray6[3] = d26;
                            objectArray6[2] = l11;
                            objectArray6[1] = d18;
                            objectArray6[0] = d19;
                            floatState5.o(objectArray6);
                        }
                        String string4 = "Choose Macro Name";
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l2;
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = l2;
                        Object[] objectArray9 = new Object[2];
                        objectArray9[1] = string4;
                        objectArray9[0] = l4;
                        Object[] objectArray10 = new Object[1];
                        objectArray10[0] = l2;
                        Object[] objectArray11 = new Object[1];
                        objectArray11[0] = l7;
                        Object[] objectArray12 = new Object[5];
                        objectArray12[4] = l;
                        objectArray12[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l8);
                        objectArray12[2] = this.c + this.e * 0.15 - ClientAccessor23.a(objectArray10).h(objectArray11) / 2.0;
                        objectArray12[1] = this.b + this.d * 0.5 - ClientAccessor23.a(objectArray8).f(objectArray9) * 0.5;
                        objectArray12[0] = string4;
                        ClientAccessor23.a(objectArray7).j(objectArray12);
                        Object[] objectArray13 = new Object[1];
                        objectArray13[0] = l2;
                        Object[] objectArray14 = new Object[2];
                        objectArray14[1] = "Continue";
                        objectArray14[0] = l4;
                        d13 = this.b + this.d * 0.25 - ClientAccessor23.a(objectArray13).f(objectArray14) * 0.5;
                        
                        string3 = this.h;
                        string2 = System.currentTimeMillis() % 1500L < 750L ? "|" : "";
                    
                        string = string3 + string2;
                        
                        d12 = d13 - GuiHelper4.a * 3.0;
                        Object[] objectArray15 = new Object[1];
                        objectArray15[0] = l2;
                        Object[] objectArray16 = new Object[1];
                        objectArray16[0] = l7;
                        d11 = this.c + this.e * 0.5 - ClientAccessor23.a(objectArray15).h(objectArray16) - GuiHelper4.a * 3.0;
                        Object[] objectArray17 = new Object[1];
                        objectArray17[0] = l2;
                        Object[] objectArray18 = new Object[2];
                        objectArray18[1] = "Cancel";
                        objectArray18[0] = l4;
                        d10 = this.d - (this.d * 0.25 - ClientAccessor23.a(objectArray17).f(objectArray18) * 0.5 - GuiHelper4.a * 3.0) * 2.0;
                        Object[] objectArray19 = new Object[1];
                        objectArray19[0] = l2;
                        Object[] objectArray20 = new Object[1];
                        objectArray20[0] = l7;
                        d9 = ClientAccessor23.a(objectArray19).h(objectArray20) + GuiHelper4.a * 6.0;
                        n3 = 15;
                        if (ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) == false) break block20;
                        d8 = GuiHelper4.a * 6.0;
                        break block21;
                    
                    }
                    d8 = 0.0;
                }
                Object[] objectArray21 = new Object[8];
                objectArray21[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-6934048175616649124L, (long)l8);
                objectArray21[6] = l5;
                objectArray21[5] = d8;
                objectArray21[4] = n3;
                objectArray21[3] = d9;
                objectArray21[2] = d10;
                objectArray21[1] = d11;
                objectArray21[0] = d12;
                FloatState5.n(objectArray21);
                Object[] objectArray22 = new Object[1];
                objectArray22[0] = l2;
                Object[] objectArray23 = new Object[1];
                objectArray23[0] = l2;
                Object[] objectArray24 = new Object[1];
                objectArray24[0] = l7;
                Object[] objectArray25 = new Object[5];
                objectArray25[4] = l;
                objectArray25[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l8);
                objectArray25[2] = this.c + this.e * 0.5 - ClientAccessor23.a(objectArray23).h(objectArray24);
                objectArray25[1] = d13;
                objectArray25[0] = string;
                ClientAccessor23.a(objectArray22).j(objectArray25);
                double d27 = n5;
                double d28 = n4;
                double d29 = d13 - GuiHelper4.a * 3.0;
                Object[] objectArray26 = new Object[1];
                objectArray26[0] = l2;
                Object[] objectArray27 = new Object[1];
                objectArray27[0] = l7;
                double d30 = this.c + this.e * 0.5 - ClientAccessor23.a(objectArray26).h(objectArray27) - GuiHelper4.a * 3.0;
                Object[] objectArray28 = new Object[1];
                objectArray28[0] = l2;
                Object[] objectArray29 = new Object[2];
                objectArray29[1] = "Cancel";
                objectArray29[0] = l4;
                double d31 = this.d - (this.d * 0.25 - ClientAccessor23.a(objectArray28).f(objectArray29) * 0.5 - GuiHelper4.a * 3.0) * 2.0;
                Object[] objectArray30 = new Object[1];
                objectArray30[0] = l2;
                Object[] objectArray31 = new Object[1];
                objectArray31[0] = l7;
                double d32 = ClientAccessor23.a(objectArray30).h(objectArray31) + GuiHelper4.a * 6.0;
                if (callSite == false) {
                    double d33 = d32;
                    d14 = d31;
                    
                    Object[] objectArray32 = new Object[7];
                    objectArray32[6] = d33;
                    objectArray32[5] = d14;
                    objectArray32[4] = l9;
                    objectArray32[3] = d30;
                    objectArray32[2] = d29;
                    objectArray32[1] = d28;
                    objectArray32[0] = d27;
                    if (CancelPopup.e(objectArray32)) {
                        ClickGuiScreen.j.o = IBeamMode.IBeam;
                    }
                
                    d27 = d13 - GuiHelper4.a * 3.0;
                    Object[] objectArray33 = new Object[1];
                    objectArray33[0] = l2;
                    Object[] objectArray34 = new Object[1];
                    objectArray34[0] = l7;
                    d28 = this.c + this.e * 0.75 - ClientAccessor23.a(objectArray33).h(objectArray34) / 2.0 - GuiHelper4.a * 3.0;
                    Object[] objectArray35 = new Object[1];
                    objectArray35[0] = l2;
                    Object[] objectArray36 = new Object[2];
                    objectArray36[1] = "Continue";
                    objectArray36[0] = l4;
                    d29 = ClientAccessor23.a(objectArray35).f(objectArray36) + GuiHelper4.a * 6.0;
                    Object[] objectArray37 = new Object[1];
                    objectArray37[0] = l2;
                    Object[] objectArray38 = new Object[1];
                    objectArray38[0] = l7;
                    d30 = ClientAccessor23.a(objectArray37).h(objectArray38);
                    d31 = GuiHelper4.a;
                    d32 = 6.0;
                }
                
                d7 = d30 + d31 * d32;
                n2 = 15;
                d6 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) != false ? GuiHelper4.a * 6.0 : 0.0;
            
                
                Object[] objectArray39 = new Object[8];
                objectArray39[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l8);
                objectArray39[6] = l5;
                objectArray39[5] = d6;
                objectArray39[4] = n2;
                objectArray39[3] = d7;
                objectArray39[2] = d29;
                objectArray39[1] = d28;
                objectArray39[0] = d27;
                FloatState5.n(objectArray39);
                Object[] objectArray40 = new Object[1];
                objectArray40[0] = l2;
                Object[] objectArray41 = new Object[2];
                objectArray41[1] = "Continue";
                objectArray41[0] = l4;
                d5 = this.b + this.d * 0.75 - ClientAccessor23.a(objectArray40).f(objectArray41) * 0.5 - GuiHelper4.a * 3.0;
                Object[] objectArray42 = new Object[1];
                objectArray42[0] = l2;
                Object[] objectArray43 = new Object[1];
                objectArray43[0] = l7;
                d4 = this.c + this.e * 0.75 - ClientAccessor23.a(objectArray42).h(objectArray43) / 2.0 - GuiHelper4.a * 3.0;
                Object[] objectArray44 = new Object[1];
                objectArray44[0] = l2;
                Object[] objectArray45 = new Object[2];
                objectArray45[1] = "Continue";
                objectArray45[0] = l4;
                d3 = ClientAccessor23.a(objectArray44).f(objectArray45) + GuiHelper4.a * 6.0;
                Object[] objectArray46 = new Object[1];
                objectArray46[0] = l2;
                Object[] objectArray47 = new Object[1];
                objectArray47[0] = l7;
                d2 = ClientAccessor23.a(objectArray46).h(objectArray47) + GuiHelper4.a * 6.0;
                n = 15;
                if (ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) == false) break block22;
                d = GuiHelper4.a * 6.0;
                break block23;
            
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
        Object[] objectArray54 = new Object[5];
        objectArray54[4] = l;
        objectArray54[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l8);
        objectArray54[2] = this.c + this.e * 0.75 - ClientAccessor23.a(objectArray52).h(objectArray53) / 2.0;
        objectArray54[1] = this.b + this.d * 0.25 - ClientAccessor23.a(objectArray50).f(objectArray51) * 0.5;
        objectArray54[0] = "Cancel";
        ClientAccessor23.a(objectArray49).j(objectArray54);
        Object[] objectArray55 = new Object[1];
        objectArray55[0] = l2;
        Object[] objectArray56 = new Object[1];
        objectArray56[0] = l2;
        Object[] objectArray57 = new Object[2];
        objectArray57[1] = "Continue";
        objectArray57[0] = l4;
        Object[] objectArray58 = new Object[1];
        objectArray58[0] = l2;
        Object[] objectArray59 = new Object[1];
        objectArray59[0] = l7;
        Object[] objectArray60 = new Object[5];
        objectArray60[4] = l;
        objectArray60[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l8);
        objectArray60[2] = this.c + this.e * 0.75 - ClientAccessor23.a(objectArray58).h(objectArray59) / 2.0;
        objectArray60[1] = this.b + this.d * 0.75 - ClientAccessor23.a(objectArray56).f(objectArray57) * 0.5;
        objectArray60[0] = "Continue";
        ClientAccessor23.a(objectArray55).j(objectArray60);
        Object[] objectArray61 = new Object[1];
        objectArray61[0] = l6;
        FloatState5.d(objectArray61);
        Object[] objectArray62 = new Object[1];
        objectArray62[0] = l2;
        Object[] objectArray63 = new Object[1];
        objectArray63[0] = l3;
        ClientAccessor23.a(objectArray62).n(objectArray63);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean a(Object[] var1_1) {
        block15: {
            block17: {
                block16: {
                    var2_2 = (Double)var1_1[0];
                    var4_3 = (Long)var1_1[1];
                    var6_4 = (Double)var1_1[2];
                    var8_5 = (Integer)var1_1[3];
                    v0 = var4_3;
                    var9_6 = v0 ^ 55742364925131L;
                    var11_7 = v0 ^ 116356635636708L;
                    var13_8 = v0 ^ 138872490440830L;
                    var15_9 = v0 ^ 110025759036147L;
                    var17_10 = v0 ^ 84956085215789L;
                    var19_11 = v0 ^ 0L;
                    var21_12 = v0 ^ 91302996944143L;
                    var23_13 = v0 ^ 108583583986508L;
                    var25_14 = v0 ^ 81358916354404L;
                    var27_15 = v0 ^ 88139234722650L;
                    var29_16 = v0 ^ 82416444122364L;
                    var31_17 = v0 ^ 121837229590666L;
                    var33_18 = ZkmStringPool.a("r", (long)-1094829742150311751L, (long)var4_3);
                    try {
                        v1 = new Object[7];
                        v1[6] = this.e;
                        v1[5] = this.d;
                        v1[4] = var13_8;
                        v1[3] = this.c;
                        v1[2] = this.b;
                        v1[1] = var6_4;
                        v1[0] = var2_2;
                        if (!CancelPopup.e(v1)) break block15;
                    }
                    catch (Exception v2) {
                        throw ZkmStringPool.a("r", (Object)v2, (long)-1152437177033101221L, (long)var4_3);
                    }
                    v3 = new Object[1];
                    v3[0] = var23_13;
                    v4 = new Object[3];
                    v4[2] = var25_14;
                    v4[1] = true;
                    v4[0] = GuiHelper4.a * 0.834;
                    ClientAccessor23.a(v3).j(v4);
                    v5 = new Object[1];
                    v5[0] = var23_13;
                    v6 = new Object[2];
                    v6[1] = "Continue";
                    v6[0] = var15_9;
                    var34_19 = this.b + this.d * 0.25 - ClientAccessor23.a(v5).f(v6) * 0.5;
                    v7 = new Object[1];
                    v7[0] = var23_13;
                    v8 = new Object[1];
                    v8[0] = var9_6;
                    v9 = new Object[1];
                    v9[0] = var23_13;
                    v10 = new Object[2];
                    v10[1] = "Continue";
                    v10[0] = var15_9;
                    v11 = new Object[1];
                    v11[0] = var23_13;
                    v12 = new Object[1];
                    v12[0] = var9_6;
                    v13 = new Object[7];
                    v13[6] = ClientAccessor23.a(v11).h(v12) + GuiHelper4.a * 6.0;
                    v13[5] = ClientAccessor23.a(v9).f(v10) + GuiHelper4.a * 6.0;
                    v13[4] = var13_8;
                    v13[3] = this.c + this.e * 0.75 - ClientAccessor23.a(v7).h(v8) / 2.0 - GuiHelper4.a * 3.0;
                    v13[2] = var34_19 - GuiHelper4.a * 3.0;
                    v13[1] = var6_4;
                    v13[0] = var2_2;
                    v14 = CancelPopup.e(v13);
                    {
                        catch (Exception v15) {
                            throw ZkmStringPool.a("r", (Object)v15, (long)-1152437177033101221L, (long)var4_3);
                        }
                    }
                    if (v14) {
                        break block16;
                    }
                    ** GOTO lbl116
                }
                try {
                    CancelPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    v16 = new Object[2];
                    v16[1] = var29_16;
                    v16[0] = new ActivePopup(var27_15, this.g);
                    ClickGuiScreen.j.a(v16);
                    break block17;
                    catch (Exception v17) {
                        throw ZkmStringPool.a("r", (Object)v17, (long)-1152437177033101221L, (long)var4_3);
                    }
lbl116:
                    // 1 sources

                    v18 = new Object[1];
                    v18[0] = var23_13;
                    v19 = new Object[2];
                    v19[1] = "Continue";
                    v19[0] = var15_9;
                    v20 = new Object[1];
                    v20[0] = var23_13;
                    v21 = new Object[1];
                    v21[0] = var9_6;
                    v22 = new Object[1];
                    v22[0] = var23_13;
                    v23 = new Object[2];
                    v23[1] = "Continue";
                    v23[0] = var15_9;
                    v24 = new Object[1];
                    v24[0] = var23_13;
                    v25 = new Object[1];
                    v25[0] = var9_6;
                    v26 = new Object[7];
                    v26[6] = ClientAccessor23.a(v24).h(v25) + GuiHelper4.a * 6.0;
                    v26[5] = ClientAccessor23.a(v22).f(v23) + GuiHelper4.a * 6.0;
                    v26[4] = var13_8;
                    v26[3] = this.c + this.e * 0.75 - ClientAccessor23.a(v20).h(v21) / 2.0 - GuiHelper4.a * 3.0;
                    v26[2] = this.b + this.d * 0.75 - ClientAccessor23.a(v18).f(v19) * 0.5 - GuiHelper4.a * 3.0;
                    v26[1] = var6_4;
                    v26[0] = var2_2;
                    v27 = CancelPopup.e(v26);
                }
                catch (Exception v28) {
                    throw ZkmStringPool.a("r", (Object)v28, (long)-1152437177033101221L, (long)var4_3);
                }
                if (!v27) break block17;
                {
                    catch (Exception v29) {
                        throw ZkmStringPool.a("r", (Object)v29, (long)-1152437177033101221L, (long)var4_3);
                    }
                }
                ** try [egrp 5[TRYBLOCK] [13 : 1069->1096)] { 
                {
lbl168:
                    // 1 sources

                    if (this.h.length() <= 0) break block17;
                }
lbl170:
                // 1 sources

                catch (Exception v30) {
                    throw ZkmStringPool.a("r", (Object)v30, (long)-1152437177033101221L, (long)var4_3);
                }
                try {
                    CancelPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    var36_20 = new ClientComponent103();
                    var36_20.a = this.h;
                    v31 = new Object[1];
                    v31[0] = var31_17;
                    this.g.a((Object[])v31).a.add(var36_20);
                    v32 = new Object[2];
                    v32[1] = var29_16;
                    v32[0] = new ClosePopup(var11_7, var36_20, this.g);
                    ClickGuiScreen.j.a(v32);
                }
                catch (Exception var36_21) {
                    v33 = new Object[3];
                    v33[2] = new Object[0];
                    v33[1] = var17_10;
                    v33[0] = "Error creating macro";
                    ChatImpl.h(v33);
                    v34 = new Object[2];
                    v34[1] = var29_16;
                    v34[0] = new ActivePopup(var27_15, this.g);
                    ClickGuiScreen.j.a(v34);
                }
            }
            v35 = new Object[1];
            v35[0] = var23_13;
            v36 = new Object[1];
            v36[0] = var21_12;
            ClientAccessor23.a(v35).n(v36);
            return true;
        }
        v37 = new Object[4];
        v37[3] = var8_5;
        v37[2] = var6_4;
        v37[1] = var19_11;
        v37[0] = var2_2;
        return super.a(v37);
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean d(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Backjump on non jumping statement @NONE, blocks:[16, 25, 15] lbl115 : CommentStatement: empty catch block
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

    @Override
    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        char c = ((Integer)objectArray[1]).intValue();
        
        if (c != ' ') {
            this.h = this.h + c;
        }
    
    }

    private /* synthetic */ void lambda$keyPressed$0(int n) {
        long l = i ^ 0x5A79CFCFC30BL;
        long l2 = l ^ 0x33F0533F4055L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (int)((char)n);
        objectArray[0] = l2;
        this.d(objectArray);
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

