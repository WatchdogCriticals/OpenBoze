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
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GhostAnarchyMode2;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.FloatState5;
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
public class SettingElement7
extends GuiHelper4
implements MinecraftAccessor {
    private static final GhostAnarchyMode2[] i;
    private static final long j;

    public SettingElement7(double d, double d2, double d3, long l, double d4) {
        super("Mode", null, d, d2, d3, d4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        float f;
        CallSite callSite;
        double d;
        int n;
        double d2;
        double d3;
        CallSite callSite2;
        long l;
        long l2;
        long l3;
        long l4;
        GuiGraphicsExtractor guiGraphicsExtractor;
        long l5;
        block13: {
            block14: {
                CallSite callSite3;
                long l6;
                block11: {
                    double d4;
                    long l7;
                    long l8;
                    block12: {
                        l5 = (Long)objectArray[0];
                        guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                        int n2 = (Integer)objectArray[2];
                        int n3 = (Integer)objectArray[3];
                        float f2 = ((Float)objectArray[4]).floatValue();
                        long l9 = l5;
                        l6 = l9 ^ 0x78A65755D918L;
                        long l10 = l9 ^ 0L;
                        long l11 = l9 ^ 0x191EF23AC0DCL;
                        l8 = l9 ^ 0x1115EA8D80F4L;
                        l7 = l9 ^ 0x60D8FB84C0FAL;
                        long l12 = l9 ^ 0x673732B58DD8L;
                        long l13 = l9 ^ 0x7AA03220802L;
                        long l14 = l9 ^ 0x4CCA88C2AC12L;
                        l4 = l9 ^ 0x2E058EC17720L;
                        l3 = l9 ^ 0x6CDCCBF78B20L;
                        l2 = l9 ^ 0x28D5457A569FL;
                        l = l9 ^ 0x67DB84E8A30EL;
                        long l15 = l9 ^ 0x5B56D9B529E2L;
                        long l16 = l9 ^ 0x3EA09C6E4B7L;
                        Object[] objectArray2 = new Object[5];
                        objectArray2[4] = Float.valueOf(f2);
                        objectArray2[3] = n3;
                        objectArray2[2] = n2;
                        objectArray2[1] = guiGraphicsExtractor;
                        objectArray2[0] = l10;
                        super.a(objectArray2);
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l5);
                        this.g = SettingElement7.a(objectArray3);
                        callSite3 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)l5);
                        callSite2 = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)1613522770167961170L, (long)l5);
                        FloatState5.c(new Object[0]);
                        double d5 = this.d;
                        double d6 = this.e;
                        if (callSite3 != null) {
                            CallSite callSite4 = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l5);
                            double d7 = this.g;
                            double d8 = this.f;
                            double d9 = d6;
                            
                            Object[] objectArray4 = new Object[6];
                            objectArray4[5] = callSite4;
                            objectArray4[4] = d7;
                            objectArray4[3] = d8;
                            objectArray4[2] = d9;
                            objectArray4[1] = l13;
                            objectArray4[0] = d5;
                            FloatState5.g(objectArray4);
                            if (ZkmStringPool.a("r", (Object)new Object[0], (long)1497725738235551792L, (long)l5) != false) {
                                Object[] objectArray5 = new Object[1];
                                objectArray5[0] = l14;
                                Object[] objectArray6 = new Object[7];
                                objectArray6[6] = l15;
                                objectArray6[5] = Float.valueOf(1.0f);
                                objectArray6[4] = ISO88591CryptoHelper3.a.b.a(objectArray5);
                                objectArray6[3] = this.g;
                                objectArray6[2] = this.f;
                                objectArray6[1] = this.e;
                                objectArray6[0] = this.d;
                                ClickGuiScreen.j.b.r(objectArray6);
                            }
                        
                            d5 = a;
                            d6 = 0.5;
                        }
                        d4 = d5 * d6;
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l2;
                        Object[] objectArray8 = new Object[3];
                        objectArray8[2] = l16;
                        objectArray8[1] = true;
                        objectArray8[0] = d4;
                        ClientAccessor23.a(objectArray7).j(objectArray8);
                        long cfr_ignored_0 = 0x6F53F25A6EE725CDL ^ l5;
                        Object[] objectArray9 = new Object[1];
                        objectArray9[0] = l2;
                        Object[] objectArray10 = new Object[2];
                        objectArray10[1] = this.b;
                        objectArray10[0] = l4;
                        double d10 = ClientAccessor23.a(objectArray9).f(objectArray10);
                        Object[] objectArray11 = new Object[1];
                        objectArray11[0] = l2;
                        Object[] objectArray12 = new Object[1];
                        objectArray12[0] = l11;
                        ClientAccessor23.a(objectArray11).n(objectArray12);
                        d3 = this.d + 6.0 * a + d10;
                        d2 = this.f - (6.0 * a + d10);
                        n = 6;
                        
                        if (callSite3 == null) break block11;
                        if (ZkmStringPool.a("r", (Object)new Object[0], (long)1480222299775705355L, (long)l5) == false) break block12;
                    
                        Object[] objectArray13 = new Object[8];
                        objectArray13[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)l5);
                        objectArray13[6] = l12;
                        objectArray13[5] = a * 4.0;
                        objectArray13[4] = 15;
                        objectArray13[3] = this.g - a * 2.0;
                        objectArray13[2] = d2 - 12.0 * a;
                        objectArray13[1] = this.e + a;
                        objectArray13[0] = d3 + 6.0 * a;
                        FloatState5.n(objectArray13);
                        n = 10;
                    }
                    Object[] objectArray14 = new Object[1];
                    objectArray14[0] = l7;
                    FloatState5.d(objectArray14);
                    Object[] objectArray15 = new Object[1];
                    objectArray15[0] = l2;
                    Object[] objectArray16 = new Object[2];
                    objectArray16[1] = l8;
                    objectArray16[0] = d4;
                    ClientAccessor23.a(objectArray15).k(objectArray16);
                }
                Object[] objectArray17 = new Object[1];
                objectArray17[0] = l2;
                Object[] objectArray18 = new Object[1];
                objectArray18[0] = l6;
                double d11 = ClientAccessor23.a(objectArray17).h(objectArray18);
                d = this.e + this.g * 0.5 - d11 / 2.0;
                callSite = ZkmStringPool.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l5);
                f = ((StringState9)((Object)callSite)).c;
                
                if (callSite3 == null) break block13;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)1685258647172424306L, (long)l5) == false) break block14;
                }
                ((StringState9)((Object)callSite)).c *= 0.35f;
            }
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l2;
            Object[] objectArray20 = new Object[5];
            objectArray20[4] = l;
            objectArray20[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l5);
            objectArray20[2] = d;
            objectArray20[1] = this.d + 6.0 * a;
            objectArray20[0] = this.b;
            ClientAccessor23.a(objectArray19).j(objectArray20);
        }
        String string = ((Enum)((Object)callSite2)).name();
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l2;
        Object[] objectArray22 = new Object[5];
        objectArray22[4] = l;
        objectArray22[3] = callSite;
        objectArray22[2] = d;
        objectArray22[1] = d3 + (double)n * a;
        objectArray22[0] = "<";
        ClientAccessor23.a(objectArray21).j(objectArray22);
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l2;
        Object[] objectArray24 = new Object[1];
        objectArray24[0] = l2;
        Object[] objectArray25 = new Object[2];
        objectArray25[1] = string;
        objectArray25[0] = l4;
        Object[] objectArray26 = new Object[5];
        objectArray26[4] = l;
        objectArray26[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l5);
        objectArray26[2] = d;
        objectArray26[1] = d3 + d2 * 0.5 - ClientAccessor23.a(objectArray24).f(objectArray25) * 0.5;
        objectArray26[0] = string;
        ClientAccessor23.a(objectArray23).j(objectArray26);
        Object[] objectArray27 = new Object[1];
        objectArray27[0] = l2;
        Object[] objectArray28 = new Object[1];
        objectArray28[0] = l2;
        Object[] objectArray29 = new Object[2];
        objectArray29[1] = ">";
        objectArray29[0] = l4;
        Object[] objectArray30 = new Object[5];
        objectArray30[4] = l;
        objectArray30[3] = callSite;
        objectArray30[2] = d;
        objectArray30[1] = d3 + d2 - (double)n * a - ClientAccessor23.a(objectArray28).f(objectArray29);
        objectArray30[0] = ">";
        ClientAccessor23.a(objectArray27).j(objectArray30);
        ((StringState9)((Object)callSite)).c = f;
        Object[] objectArray31 = new Object[1];
        objectArray31[0] = l2;
        Object[] objectArray32 = new Object[2];
        objectArray32[1] = l3;
        objectArray32[0] = guiGraphicsExtractor;
        ClientAccessor23.a(objectArray31).o(objectArray32);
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
        block19: {
            var2_2 = (Double)var1_1[0];
            var4_3 = (Double)var1_1[1];
            var6_4 = (Long)var1_1[2];
            var8_5 = (Integer)var1_1[3];
            v0 = var6_4;
            var9_6 = v0 ^ 135202893088832L;
            var11_7 = v0 ^ 14259630061534L;
            var13_8 = v0 ^ 0L;
            var15_9 = ZkmStringPool.a("r", (long)194776995417134371L, (long)var6_4);
            
            v1 = new Object[7];
            v1[6] = this.g;
            v1[5] = this.f;
            v1[4] = var9_6;
            v1[3] = this.e;
            v1[2] = this.d;
            v1[1] = var4_3;
            v1[0] = var2_2;
            v2 = SettingElement7.f(v1);
        
            {
                if (!v2) break block19;
                ** if (var8_5 != 0) goto lbl64
            }
lbl-1000:
            // 1 sources

            {
                if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)217910870487479831L, (long)var6_4) != false) {
                    return true;
                }
                var16_10 = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)144523581879583287L, (long)var6_4);
                var17_11 = var16_10.ordinal();
                var18_12 = var2_2 >= this.d + this.f * 0.5 ? SettingElement7.i[(var17_11 + 1) % SettingElement7.i.length] : SettingElement7.i[(var17_11 - 1 + SettingElement7.i.length) % SettingElement7.i.length];
                v9 = new Object[2];
                v9[1] = var11_7;
                v9[0] = var18_12;
                ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)12496554715174236L, (long)var6_4).a(v9);
                SettingElement7.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                return true;
            }
        }
        v10 = new Object[4];
        v10[3] = var8_5;
        v10[2] = var13_8;
        v10[1] = var4_3;
        v10[0] = var2_2;
        return super.a(v10);
    }

    static {
        j = 88166360037812L;
        long l = j ^ 0x7698D650065EL;
        i = ZkmStringPool.a("r", (long)4308098085015515869L, (long)l);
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

