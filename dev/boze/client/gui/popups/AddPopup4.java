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
import dev.boze.client.gui.components.AccountComponent1;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.popups.AddAccountPopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.OptionBaseSubclass3;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.TheAlteningHelper;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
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
public class AddPopup4
extends ClientComponent33 {
    private final OptionBaseSubclass3 g;
    private String h;
    private static final long i = 137318888344336L;
    private static final Map m = new HashMap(13);

    public AddPopup4(int n, OptionBaseSubclass3 optionBaseSubclass3, int n2, byte by) {
        long l = ((long)n << 32 | (long)n2 << 40 >>> 32 | (long)by << 56 >>> 56) ^ i;
        long l2 = l ^ 0x1DF1D1108B24L;
        super(l2, optionBaseSubclass3.a, 0.2, 0.2);
        this.g = optionBaseSubclass3;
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
        block27: {
            block26: {
                double d6;
                int n2;
                double d7;
                boolean bl;
                double d8;
                block24: {
                    double d9;
                    long l9;
                    int n3;
                    int n4;
                    block25: {
                        double d10;
                        int n5;
                        double d11;
                        double d12;
                        double d13;
                        double d14;
                        String string;
                        String string2;
                        CallSite callSite;
                        block23: {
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
                            n4 = (Integer)objectArray[1];
                            n3 = (Integer)objectArray[2];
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
                            CallSite callSite2 = ZkmStringPool.a("r", (long)-7193484465685790997L, (long)l8);
                            FloatState5.c(new Object[0]);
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
                            if (ZkmStringPool.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l8) == false) break block23;
                        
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
                            d9 = d15;
                            int n8 = n6;
                            double d25 = d16;
                            double d26 = d17;
                            Object[] objectArray6 = new Object[9];
                            objectArray6[8] = Float.valueOf(f2);
                            objectArray6[7] = intState5;
                            objectArray6[6] = d9;
                            objectArray6[5] = n8;
                            objectArray6[4] = d25;
                            objectArray6[3] = d26;
                            objectArray6[2] = l11;
                            objectArray6[1] = d18;
                            objectArray6[0] = d19;
                            floatState5.o(objectArray6);
                        }
                        String string3 = "Add altening account";
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l2;
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = l2;
                        Object[] objectArray9 = new Object[2];
                        objectArray9[1] = string3;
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
                        objectArray12[0] = string3;
                        ClientAccessor23.a(objectArray7).j(objectArray12);
                        Object[] objectArray13 = new Object[1];
                        objectArray13[0] = l2;
                        Object[] objectArray14 = new Object[2];
                        objectArray14[1] = "Cancel";
                        objectArray14[0] = l4;
                        d8 = this.b + this.d * 0.25 - ClientAccessor23.a(objectArray13).f(objectArray14) * 0.5;
                        
                        string2 = this.h;
                        string = System.currentTimeMillis() % 1500L < 750L ? "|" : "";
                    
                        String string4 = string2 + string;
                        
                        d14 = d8 - GuiHelper4.a * 3.0;
                        Object[] objectArray15 = new Object[1];
                        objectArray15[0] = l2;
                        Object[] objectArray16 = new Object[1];
                        objectArray16[0] = l7;
                        d13 = this.c + this.e * 0.5 - ClientAccessor23.a(objectArray15).h(objectArray16) - GuiHelper4.a * 3.0;
                        Object[] objectArray17 = new Object[1];
                        objectArray17[0] = l2;
                        Object[] objectArray18 = new Object[2];
                        objectArray18[1] = "Cancel";
                        objectArray18[0] = l4;
                        d12 = this.d - (this.d * 0.25 - ClientAccessor23.a(objectArray17).f(objectArray18) * 0.5 - GuiHelper4.a * 3.0) * 2.0;
                        Object[] objectArray19 = new Object[1];
                        objectArray19[0] = l2;
                        Object[] objectArray20 = new Object[1];
                        objectArray20[0] = l7;
                        d11 = ClientAccessor23.a(objectArray19).h(objectArray20) + GuiHelper4.a * 6.0;
                        n5 = 15;
                        d10 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) != false ? GuiHelper4.a * 6.0 : 0.0;
                    
                        
                        Object[] objectArray21 = new Object[8];
                        objectArray21[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-6934048175616649124L, (long)l8);
                        objectArray21[6] = l5;
                        objectArray21[5] = d10;
                        objectArray21[4] = n5;
                        objectArray21[3] = d11;
                        objectArray21[2] = d12;
                        objectArray21[1] = d13;
                        objectArray21[0] = d14;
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
                        objectArray25[1] = d8;
                        objectArray25[0] = string4;
                        ClientAccessor23.a(objectArray22).j(objectArray25);
                        bl = this.h.isEmpty();
                        if (callSite == false) break block24;
                    
                        {
                            if (!bl) break block25;
                        }
                        Object[] objectArray26 = new Object[1];
                        objectArray26[0] = l2;
                        Object[] objectArray27 = new Object[1];
                        objectArray27[0] = l2;
                        Object[] objectArray28 = new Object[1];
                        objectArray28[0] = l7;
                        Object[] objectArray29 = new Object[5];
                        objectArray29[4] = l;
                        objectArray29[3] = ISO88591CryptoHelper3.L;
                        objectArray29[2] = this.c + this.e * 0.5 - ClientAccessor23.a(objectArray27).h(objectArray28);
                        objectArray29[1] = d8;
                        objectArray29[0] = "Token";
                        ClientAccessor23.a(objectArray26).j(objectArray29);
                    }
                    Object[] objectArray30 = new Object[1];
                    objectArray30[0] = l2;
                    Object[] objectArray31 = new Object[1];
                    objectArray31[0] = l7;
                    Object[] objectArray32 = new Object[1];
                    objectArray32[0] = l2;
                    Object[] objectArray33 = new Object[2];
                    objectArray33[1] = "Cancel";
                    objectArray33[0] = l4;
                    Object[] objectArray34 = new Object[1];
                    objectArray34[0] = l2;
                    Object[] objectArray35 = new Object[1];
                    objectArray35[0] = l7;
                    double d27 = ClientAccessor23.a(objectArray34).h(objectArray35) + GuiHelper4.a * 6.0;
                    d9 = this.d - (this.d * 0.25 - ClientAccessor23.a(objectArray32).f(objectArray33) * 0.5 - GuiHelper4.a * 3.0) * 2.0;
                    Object[] objectArray36 = new Object[7];
                    objectArray36[6] = d27;
                    objectArray36[5] = d9;
                    objectArray36[4] = l9;
                    objectArray36[3] = this.c + this.e * 0.5 - ClientAccessor23.a(objectArray30).h(objectArray31) - GuiHelper4.a * 3.0;
                    objectArray36[2] = d8 - GuiHelper4.a * 3.0;
                    objectArray36[1] = (double)n3;
                    objectArray36[0] = (double)n4;
                    bl = AddPopup4.e(objectArray36);
                }
                
                if (bl) {
                    ClickGuiScreen.j.o = IBeamMode.IBeam;
                }
            
                Object[] objectArray37 = new Object[1];
                objectArray37[0] = l2;
                Object[] objectArray38 = new Object[1];
                objectArray38[0] = l7;
                Object[] objectArray39 = new Object[1];
                objectArray39[0] = l2;
                Object[] objectArray40 = new Object[2];
                objectArray40[1] = "Cancel";
                objectArray40[0] = l4;
                Object[] objectArray41 = new Object[1];
                objectArray41[0] = l2;
                Object[] objectArray42 = new Object[1];
                objectArray42[0] = l7;
                
                d7 = ClientAccessor23.a(objectArray41).h(objectArray42) + GuiHelper4.a * 6.0;
                n2 = 15;
                d6 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) != false ? GuiHelper4.a * 6.0 : 0.0;
            
                
                Object[] objectArray43 = new Object[8];
                objectArray43[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l8);
                objectArray43[6] = l5;
                objectArray43[5] = d6;
                objectArray43[4] = n2;
                objectArray43[3] = d7;
                objectArray43[2] = ClientAccessor23.a(objectArray39).f(objectArray40) + GuiHelper4.a * 6.0;
                objectArray43[1] = this.c + this.e * 0.75 - ClientAccessor23.a(objectArray37).h(objectArray38) / 2.0 - GuiHelper4.a * 3.0;
                objectArray43[0] = d8 - GuiHelper4.a * 3.0;
                FloatState5.n(objectArray43);
                Object[] objectArray44 = new Object[1];
                objectArray44[0] = l2;
                Object[] objectArray45 = new Object[2];
                objectArray45[1] = "Cancel";
                objectArray45[0] = l4;
                d5 = this.b + this.d * 0.75 - ClientAccessor23.a(objectArray44).f(objectArray45) * 0.5 - GuiHelper4.a * 3.0;
                Object[] objectArray46 = new Object[1];
                objectArray46[0] = l2;
                Object[] objectArray47 = new Object[1];
                objectArray47[0] = l7;
                d4 = this.c + this.e * 0.75 - ClientAccessor23.a(objectArray46).h(objectArray47) / 2.0 - GuiHelper4.a * 3.0;
                Object[] objectArray48 = new Object[1];
                objectArray48[0] = l2;
                Object[] objectArray49 = new Object[2];
                objectArray49[1] = "Cancel";
                objectArray49[0] = l4;
                d3 = ClientAccessor23.a(objectArray48).f(objectArray49) + GuiHelper4.a * 6.0;
                Object[] objectArray50 = new Object[1];
                objectArray50[0] = l2;
                Object[] objectArray51 = new Object[1];
                objectArray51[0] = l7;
                d2 = ClientAccessor23.a(objectArray50).h(objectArray51) + GuiHelper4.a * 6.0;
                n = 15;
                if (ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) == false) break block26;
                d = GuiHelper4.a * 6.0;
                break block27;
            
            }
            d = 0.0;
        }
        Object[] objectArray52 = new Object[8];
        objectArray52[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l8);
        objectArray52[6] = l5;
        objectArray52[5] = d;
        objectArray52[4] = n;
        objectArray52[3] = d2;
        objectArray52[2] = d3;
        objectArray52[1] = d4;
        objectArray52[0] = d5;
        FloatState5.n(objectArray52);
        Object[] objectArray53 = new Object[1];
        objectArray53[0] = l2;
        Object[] objectArray54 = new Object[1];
        objectArray54[0] = l2;
        Object[] objectArray55 = new Object[2];
        objectArray55[1] = "Cancel";
        objectArray55[0] = l4;
        Object[] objectArray56 = new Object[1];
        objectArray56[0] = l2;
        Object[] objectArray57 = new Object[1];
        objectArray57[0] = l7;
        Object[] objectArray58 = new Object[5];
        objectArray58[4] = l;
        objectArray58[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l8);
        objectArray58[2] = this.c + this.e * 0.75 - ClientAccessor23.a(objectArray56).h(objectArray57) / 2.0;
        objectArray58[1] = this.b + this.d * 0.25 - ClientAccessor23.a(objectArray54).f(objectArray55) * 0.5;
        objectArray58[0] = "Cancel";
        ClientAccessor23.a(objectArray53).j(objectArray58);
        Object[] objectArray59 = new Object[1];
        objectArray59[0] = l2;
        Object[] objectArray60 = new Object[1];
        objectArray60[0] = l2;
        Object[] objectArray61 = new Object[2];
        objectArray61[1] = "Add";
        objectArray61[0] = l4;
        Object[] objectArray62 = new Object[1];
        objectArray62[0] = l2;
        Object[] objectArray63 = new Object[1];
        objectArray63[0] = l7;
        Object[] objectArray64 = new Object[5];
        objectArray64[4] = l;
        objectArray64[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l8);
        objectArray64[2] = this.c + this.e * 0.75 - ClientAccessor23.a(objectArray62).h(objectArray63) / 2.0;
        objectArray64[1] = this.b + this.d * 0.75 - ClientAccessor23.a(objectArray60).f(objectArray61) * 0.5;
        objectArray64[0] = "Add";
        ClientAccessor23.a(objectArray59).j(objectArray64);
        Object[] objectArray65 = new Object[1];
        objectArray65[0] = l6;
        FloatState5.d(objectArray65);
        Object[] objectArray66 = new Object[1];
        objectArray66[0] = l2;
        Object[] objectArray67 = new Object[1];
        objectArray67[0] = l3;
        ClientAccessor23.a(objectArray66).n(objectArray67);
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
        block21: {
            long l2;
            long l3;
            block23: {
                boolean bl;
                long l4;
                long l5;
                long l6;
                long l7;
                long l8;
                long l9;
                block22: {
                    boolean bl2;
                    d2 = (Double)objectArray[0];
                    l9 = (Long)objectArray[1];
                    d = (Double)objectArray[2];
                    n = (Integer)objectArray[3];
                    long l10 = l9;
                    l8 = l10 ^ 0x32B287DC3CCBL;
                    l7 = l10 ^ 0x7BF7731407C9L;
                    l6 = l10 ^ 0x7E4DC576387EL;
                    l5 = l10 ^ 0x64115E4892F3L;
                    l = l10 ^ 0L;
                    l3 = l10 ^ 0x530A22B3250FL;
                    l2 = l10 ^ 0x62C195F3B34CL;
                    long l11 = l10 ^ 0x49FED94F0164L;
                    l4 = l10 ^ 0x4AF512E024FCL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1094829742150311751L, (long)l9);
                    
                    Object[] objectArray2 = new Object[7];
                    objectArray2[6] = this.e;
                    objectArray2[5] = this.d;
                    objectArray2[4] = l6;
                    objectArray2[3] = this.c;
                    objectArray2[2] = this.b;
                    objectArray2[1] = d;
                    objectArray2[0] = d2;
                    if (!AddPopup4.e(objectArray2)) break block21;
                
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l2;
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = l11;
                    objectArray4[1] = true;
                    objectArray4[0] = GuiHelper4.a * 0.834;
                    ClientAccessor23.a(objectArray3).j(objectArray4);
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l2;
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = "Cancel";
                    objectArray6[0] = l5;
                    double d3 = this.b + this.d * 0.25 - ClientAccessor23.a(objectArray5).f(objectArray6) * 0.5;
                    
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l2;
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l8;
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l2;
                    Object[] objectArray10 = new Object[2];
                    objectArray10[1] = "Cancel";
                    objectArray10[0] = l5;
                    Object[] objectArray11 = new Object[1];
                    objectArray11[0] = l2;
                    Object[] objectArray12 = new Object[1];
                    objectArray12[0] = l8;
                    Object[] objectArray13 = new Object[7];
                    objectArray13[6] = ClientAccessor23.a(objectArray11).h(objectArray12) + GuiHelper4.a * 6.0;
                    objectArray13[5] = ClientAccessor23.a(objectArray9).f(objectArray10) + GuiHelper4.a * 6.0;
                    objectArray13[4] = l6;
                    objectArray13[3] = this.c + this.e * 0.75 - ClientAccessor23.a(objectArray7).h(objectArray8) / 2.0 - GuiHelper4.a * 3.0;
                    objectArray13[2] = d3 - GuiHelper4.a * 3.0;
                    objectArray13[1] = d;
                    objectArray13[0] = d2;
                    bl2 = AddPopup4.e(objectArray13);
                
                    {
                        if (!bl2) break block22;
                    }
                    AddPopup4.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    Object[] objectArray14 = new Object[2];
                    objectArray14[1] = l4;
                    objectArray14[0] = new AddAccountPopup(l7, this.g);
                    ClickGuiScreen.j.a(objectArray14);
                    break block23;
                }
                Object[] objectArray15 = new Object[1];
                objectArray15[0] = l2;
                Object[] objectArray16 = new Object[2];
                objectArray16[1] = "Cancel";
                objectArray16[0] = l5;
                Object[] objectArray17 = new Object[1];
                objectArray17[0] = l2;
                Object[] objectArray18 = new Object[1];
                objectArray18[0] = l8;
                Object[] objectArray19 = new Object[1];
                objectArray19[0] = l2;
                Object[] objectArray20 = new Object[2];
                objectArray20[1] = "Cancel";
                objectArray20[0] = l5;
                Object[] objectArray21 = new Object[1];
                objectArray21[0] = l2;
                Object[] objectArray22 = new Object[1];
                objectArray22[0] = l8;
                Object[] objectArray23 = new Object[7];
                objectArray23[6] = ClientAccessor23.a(objectArray21).h(objectArray22) + GuiHelper4.a * 6.0;
                objectArray23[5] = ClientAccessor23.a(objectArray19).f(objectArray20) + GuiHelper4.a * 6.0;
                objectArray23[4] = l6;
                objectArray23[3] = this.c + this.e * 0.75 - ClientAccessor23.a(objectArray17).h(objectArray18) / 2.0 - GuiHelper4.a * 3.0;
                objectArray23[2] = this.b + this.d * 0.75 - ClientAccessor23.a(objectArray15).f(objectArray16) * 0.5 - GuiHelper4.a * 3.0;
                objectArray23[1] = d;
                objectArray23[0] = d2;
                
                
                if (!AddPopup4.e(objectArray23)) break block23;
            
            
                {
                    if (this.h.isEmpty()) break block23;
                }
                TheAlteningHelper theAlteningHelper = new TheAlteningHelper(this.h);
                
                bl = ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-1139808857472553687L, (long)l9))).a(new Object[]{theAlteningHelper});
            
                {
                    if (bl) break block23;
                }
                Object[] objectArray24 = new Object[2];
                objectArray24[1] = this.g;
                objectArray24[0] = theAlteningHelper;
                AddAccountPopup.t(objectArray24);
                AddPopup4.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                Object[] objectArray25 = new Object[2];
                objectArray25[1] = l4;
                objectArray25[0] = new AddAccountPopup(l7, this.g);
                ClickGuiScreen.j.a(objectArray25);
            }
            Object[] objectArray26 = new Object[1];
            objectArray26[0] = l2;
            Object[] objectArray27 = new Object[1];
            objectArray27[0] = l3;
            ClientAccessor23.a(objectArray26).n(objectArray27);
            return true;
        }
        Object[] objectArray28 = new Object[4];
        objectArray28[3] = n;
        objectArray28[2] = d;
        objectArray28[1] = l;
        objectArray28[0] = d2;
        return super.a(objectArray28);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] var1_1) {
        block24: {
            block22: {
                var5_2 = (Long)var1_1[0];
                var2_3 = (Integer)var1_1[1];
                var3_4 = (Integer)var1_1[2];
                var4_5 = (Integer)var1_1[3];
                v0 = var5_2;
                var7_6 = v0 ^ 103140485781379L;
                var9_7 = v0 ^ 0L;
                var11_8 = v0 ^ 18765585269593L;
                var13_9 = v0 ^ 35267419267180L;
                var15_10 = ZkmStringPool.a("r", (long)-5449908877430201303L, (long)var5_2);
                v1 = var2_3;
                v2 = 259;
                {
                    catch (Exception v3) {
                        throw ZkmStringPool.a("r", (Object)v3, (long)-5247615285113528223L, (long)var5_2);
                    }
                }
                if (v1 == v2) {
                    break block22;
                }
                ** GOTO lbl29
            }
            this.h = this.h.substring(0, this.h.length() - 1);
            catch (Exception v4) {
                try {
                    throw ZkmStringPool.a("r", (Object)v4, (long)-5247615285113528223L, (long)var5_2);
lbl29:
                    // 1 sources

                    v5 = var2_3;
                    v6 = 257;
                    ** GOTO lbl35
                }
                catch (Exception v7) {
                    try {
                        block23: {
                            throw ZkmStringPool.a("r", (Object)v7, (long)-5247615285113528223L, (long)var5_2);
lbl35:
                            // 1 sources

                            try {
                                if (v5 != v6) break block23;
                                if (this.h.isEmpty()) break block24;
                            }
                            catch (Exception v8) {
                                throw ZkmStringPool.a("r", (Object)v8, (long)-5247615285113528223L, (long)var5_2);
                            }
                            var16_11 = new TheAlteningHelper(this.h);
                            try {
                                if (ZkmStringPool.a("r", (Object)new Object[0], (long)-5422616507226101319L, (long)var5_2).a(new Object[]{var16_11})) break block24;
                                v9 = new Object[2];
                                v9[1] = this.g;
                                v9[0] = var16_11;
                                AddAccountPopup.t(v9);
                                AddPopup4.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                            }
                            catch (Exception v10) {
                                throw ZkmStringPool.a("r", (Object)v10, (long)-5247615285113528223L, (long)var5_2);
                            }
                            v11 = new Object[2];
                            v11[1] = var13_9;
                            v11[0] = new AddAccountPopup(var11_8, this.g);
                            ClickGuiScreen.j.a(v11);
                            break block24;
                        }
                        try {
                            v12 = var2_3;
                            v13 = 86;
                        }
                        catch (Exception v14) {
                            throw ZkmStringPool.a("r", (Object)v14, (long)-5247615285113528223L, (long)var5_2);
                        }
                        try {
                            if (v12 != v13) break block24;
                            v15 = new Object[2];
                            v15[1] = var7_6;
                            v15[0] = 341;
                            v16 = ClientComponent112.a(v15);
                        }
                        catch (Exception v17) {
                            throw ZkmStringPool.a("r", (Object)v17, (long)-5247615285113528223L, (long)var5_2);
                        }
                        if (!v16) break block24;
                        var16_12 = GLFW.glfwGetClipboardString((long)AddPopup4.l.getWindow().handle());
                        try {
                            if (var16_12 == null) break block24;
                        }
                        catch (Exception v18) {
                            throw ZkmStringPool.a("r", (Object)v18, (long)-5247615285113528223L, (long)var5_2);
                        }
                        try {
                            if (var16_12.isEmpty()) break block24;
                            v19 = var16_12;
                        }
                        catch (Exception v20) {
                            throw ZkmStringPool.a("r", (Object)v20, (long)-5247615285113528223L, (long)var5_2);
                        }
                        v19.chars().forEach((IntConsumer)LambdaMetafactory.metafactory(null, null, null, (I)V, lambda$keyPressed$0(int ), (I)V)((AddPopup4)this));
                    }
                    catch (Exception var16_13) {
                        // empty catch block
                    }
                }
            }
        }
        v21 = new Object[4];
        v21[3] = var4_5;
        v21[2] = var3_4;
        v21[1] = var2_3;
        v21[0] = var9_7;
        return super.d(v21);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] var1_1) {
        block64: {
            block63: {
                block62: {
                    block60: {
                        block61: {
                            block58: {
                                block59: {
                                    block56: {
                                        block57: {
                                            var2_2 = (Long)var1_1[0];
                                            var4_3 = (Integer)var1_1[1];
                                            var5_4 = ZkmStringPool.a("r", (long)-567171620992505770L, (long)var2_2);
                                            
                                            v0 = this.h.length();
                                            v1 = 26;
                                            if (var5_4 != false) break block56;
                                        
                                            {
                                                if (v0 >= v1) break block57;
                                                if (var4_3 < 97) break block57;
                                            }
                                            if (var4_3 <= 122) ** GOTO lbl112
                                        }
                                        v0 = var4_3;
                                        v1 = 65;
                                    }
                                    
                                    if (var5_4 != false) break block58;
                                
                                    {
                                        if (v0 < v1) break block59;
                                        if (var4_3 <= 90) ** GOTO lbl112
                                    }
                                }
                                v0 = var4_3;
                                v1 = 48;
                            }
                            
                            if (var5_4 != false) break block60;
                        
                            {
                                if (v0 < v1) break block61;
                                if (var4_3 <= 57) ** GOTO lbl112
                            }
                        }
                        v0 = var4_3;
                        v1 = 95;
                    }
                    
                    if (var5_4 != false) break block62;
                
                    {
                        if (v0 == v1) ** GOTO lbl112
                    }
                    v0 = var4_3;
                    v1 = 45;
                }
                
                if (var5_4 != false) break block63;
            
                {
                    if (v0 == v1) ** GOTO lbl112
                }
                v0 = var4_3;
                v1 = 46;
            }
            
            if (var5_4 != false) break block64;
        
            {
                if (v0 == v1) ** GOTO lbl112
            }
            v0 = var4_3;
            v1 = 64;
        }
        
        if (v0 != v1) return;
lbl112:
        // 7 sources

        this.h = this.h + (char)var4_3;
        return;
    
    }

    private /* synthetic */ void lambda$keyPressed$0(int n) {
        long l = i ^ 0x25A6CBA11FCDL;
        long l2 = l ^ 0x30802E869D8L;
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

