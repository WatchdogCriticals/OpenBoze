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
import dev.boze.client.enums.AddCloseMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent103;
import dev.boze.client.gui.components.MacroComponent1;
import dev.boze.client.gui.popups.AddPopup3;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.ValueSetting3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

public class ClosePopup2
extends AddPopup3 {
    private final ValueSetting3 r;
    private final CopyOnWriteArrayList s;
    private static final long t = 134435318119237L;
    private static final Map w = new HashMap(13);

    public ClosePopup2(ValueSetting3 valueSetting3, long l) {
        long l2 = (l = t ^ l) ^ 0x15AD0DC3081FL;
        super(l2, valueSetting3.a, AddCloseMode.AddClose, 0.1, 0.4);
        this.s = new CopyOnWriteArrayList();
        this.r = valueSetting3;
        Iterator iterator = ((MacroComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)8909278313260911468L, (long)l))).a.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)8871980227338508767L, (long)l);
        while (iterator.hasNext()) {
            ClientComponent103 clientComponent103 = (ClientComponent103)iterator.next();
            this.s.add(clientComponent103.a);
            if (callSite != false) continue;
        }
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.size();
    }

    @Override
    public void p(Object[] objectArray) {
        CallSite callSite;
        double d;
        int n;
        double d2;
        double d3;
        double d4;
        double d5;
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n2 = (Integer)objectArray[1];
        double d6 = (Double)objectArray[2];
        double d7 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d8 = (Double)objectArray[5];
        double d9 = (Double)objectArray[6];
        long l2 = l;
        long l3 = l2 ^ 0x465C03A5837DL;
        long l4 = l2 ^ 0x4363D637B83EL;
        long l5 = l2 ^ 0x59CD6645D7BDL;
        long l6 = l2 ^ 0x162F118A0CFAL;
        long l7 = l2 ^ 0x5921D018F96BL;
        String string = (String)this.s.get(n2);
        
        d5 = d6;
        d4 = d7;
        d3 = d8;
        d2 = d9;
        n = 15;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? GuiHelper4.a * 2.0 : 0.0;
    
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        callSite = string.equals(this.r.b(objectArray2)) ? ZkmStringPool.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l) : ZkmStringPool.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
    
        Object[] objectArray3 = new Object[8];
        objectArray3[7] = callSite;
        objectArray3[6] = l5;
        objectArray3[5] = d;
        objectArray3[4] = n;
        objectArray3[3] = d2;
        objectArray3[2] = d3;
        objectArray3[1] = d4;
        objectArray3[0] = d5;
        FloatState5.n(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l6;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l3;
        Object[] objectArray7 = new Object[5];
        objectArray7[4] = l7;
        objectArray7[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray7[2] = d7 + d9 * 0.5 - ClientAccessor23.a(objectArray5).h(objectArray6) * 0.5;
        objectArray7[1] = d6 + GuiHelper4.a * 6.0;
        objectArray7[0] = string;
        ClientAccessor23.a(objectArray4).j(objectArray7);
    }

    @Override
    public boolean g(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        double d = (Double)objectArray[3];
        double d2 = (Double)objectArray[4];
        double d3 = (Double)objectArray[5];
        double d4 = (Double)objectArray[6];
        double d5 = (Double)objectArray[7];
        double d6 = (Double)objectArray[8];
        long l2 = l ^ 0x6F2F6012C680L;
        long l3 = l2 >>> 16;
        int n2 = (int)(l2 << 48 >>> 48);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (String)this.s.get(n);
        objectArray2[1] = (int)((short)n2);
        objectArray2[0] = l3;
        this.r.d(objectArray2);
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    @Override
    public void j(Object[] objectArray) {
        block9: {
            double d;
            int n;
            double d2;
            double d3;
            double d4;
            double d5;
            double d6;
            int n2;
            double d7;
            double d8;
            double d9;
            double d10;
            double d11;
            double d12;
            double d13;
            double d14;
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            long l6;
            block8: {
                double d15;
                int n3;
                double d16;
                double d17;
                double d18;
                double d19;
                l6 = (Long)objectArray[0];
                long l7 = l6;
                l5 = l7 ^ 0x1C6224A18E3CL;
                long l8 = l7 ^ 0x195DF133B57FL;
                l4 = l7 ^ 0x3F34141DAFCL;
                l3 = l7 ^ 0x4AC1FD352004L;
                l2 = l7 ^ 0x4C11368E01BBL;
                l = l7 ^ 0x31FF71CF42AL;
                CallSite callSite = ZkmStringPool.a("r", (long)4827235025122500669L, (long)l6);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l8;
                if (!this.r.b(objectArray2).isEmpty()) break block8;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l2;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = "Close";
                objectArray4[0] = l3;
                d14 = ClientAccessor23.a(objectArray3).f(objectArray4) + GuiHelper4.a * 6.0;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l2;
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l5;
                d13 = ClientAccessor23.a(objectArray5).h(objectArray6) + GuiHelper4.a * 6.0;
                d12 = this.c + this.e - d13 - GuiHelper4.a * 6.0;
                d11 = this.b + this.d * 0.5 - d14 * 0.5;
                
                d19 = d11;
                d18 = d12;
                d17 = d14;
                d16 = d13;
                n3 = 15;
                d15 = ZkmStringPool.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l6) != false ? GuiHelper4.a * 6.0 : 0.0;
            
                Object[] objectArray7 = new Object[8];
                objectArray7[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l6);
                objectArray7[6] = l4;
                objectArray7[5] = d15;
                objectArray7[4] = n3;
                objectArray7[3] = d16;
                objectArray7[2] = d17;
                objectArray7[1] = d18;
                objectArray7[0] = d19;
                FloatState5.n(objectArray7);
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l2;
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l2;
                Object[] objectArray10 = new Object[2];
                objectArray10[1] = "Close";
                objectArray10[0] = l3;
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l2;
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l5;
                Object[] objectArray13 = new Object[5];
                objectArray13[4] = l;
                objectArray13[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l6);
                objectArray13[2] = d12 + d13 * 0.5 - ClientAccessor23.a(objectArray11).h(objectArray12) * 0.5;
                objectArray13[1] = d11 + d14 * 0.5 - ClientAccessor23.a(objectArray9).f(objectArray10) * 0.5;
                objectArray13[0] = "Close";
                ClientAccessor23.a(objectArray8).j(objectArray13);
                if (callSite != false) break block9;
            }
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l2;
            Object[] objectArray15 = new Object[2];
            objectArray15[1] = "Unselect";
            objectArray15[0] = l3;
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l2;
            Object[] objectArray17 = new Object[2];
            objectArray17[1] = "Close";
            objectArray17[0] = l3;
            d14 = Math.max(ClientAccessor23.a(objectArray14).f(objectArray15), ClientAccessor23.a(objectArray16).f(objectArray17)) + GuiHelper4.a * 6.0;
            Object[] objectArray18 = new Object[1];
            objectArray18[0] = l2;
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l5;
            d13 = ClientAccessor23.a(objectArray18).h(objectArray19) + GuiHelper4.a * 6.0;
            d12 = this.c + this.e - d13 - GuiHelper4.a * 6.0;
            d11 = this.b + this.d * 0.25 - d14 * 0.5;
            
            d10 = d11;
            d9 = d12;
            d8 = d14;
            d7 = d13;
            n2 = 15;
            d6 = ZkmStringPool.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l6) != false ? GuiHelper4.a * 6.0 : 0.0;
        
            Object[] objectArray20 = new Object[8];
            objectArray20[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l6);
            objectArray20[6] = l4;
            objectArray20[5] = d6;
            objectArray20[4] = n2;
            objectArray20[3] = d7;
            objectArray20[2] = d8;
            objectArray20[1] = d9;
            objectArray20[0] = d10;
            FloatState5.n(objectArray20);
            Object[] objectArray21 = new Object[1];
            objectArray21[0] = l2;
            Object[] objectArray22 = new Object[1];
            objectArray22[0] = l2;
            Object[] objectArray23 = new Object[2];
            objectArray23[1] = "Unselect";
            objectArray23[0] = l3;
            Object[] objectArray24 = new Object[1];
            objectArray24[0] = l2;
            Object[] objectArray25 = new Object[1];
            objectArray25[0] = l5;
            Object[] objectArray26 = new Object[5];
            objectArray26[4] = l;
            objectArray26[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l6);
            objectArray26[2] = d12 + d13 * 0.5 - ClientAccessor23.a(objectArray24).h(objectArray25) * 0.5;
            objectArray26[1] = d11 + d14 * 0.5 - ClientAccessor23.a(objectArray22).f(objectArray23) * 0.5;
            objectArray26[0] = "Unselect";
            ClientAccessor23.a(objectArray21).j(objectArray26);
            double d20 = this.b + this.d * 0.75 - d14 * 0.5;
            
            d5 = d20;
            d4 = d12;
            d3 = d14;
            d2 = d13;
            n = 15;
            d = ZkmStringPool.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l6) != false ? GuiHelper4.a * 6.0 : 0.0;
        
            Object[] objectArray27 = new Object[8];
            objectArray27[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l6);
            objectArray27[6] = l4;
            objectArray27[5] = d;
            objectArray27[4] = n;
            objectArray27[3] = d2;
            objectArray27[2] = d3;
            objectArray27[1] = d4;
            objectArray27[0] = d5;
            FloatState5.n(objectArray27);
            Object[] objectArray28 = new Object[1];
            objectArray28[0] = l2;
            Object[] objectArray29 = new Object[1];
            objectArray29[0] = l2;
            Object[] objectArray30 = new Object[2];
            objectArray30[1] = "Close";
            objectArray30[0] = l3;
            Object[] objectArray31 = new Object[1];
            objectArray31[0] = l2;
            Object[] objectArray32 = new Object[1];
            objectArray32[0] = l5;
            Object[] objectArray33 = new Object[5];
            objectArray33[4] = l;
            objectArray33[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l6);
            objectArray33[2] = d12 + d13 * 0.5 - ClientAccessor23.a(objectArray31).h(objectArray32) * 0.5;
            objectArray33[1] = d20 + d14 * 0.5 - ClientAccessor23.a(objectArray29).f(objectArray30) * 0.5;
            objectArray33[0] = "Close";
            ClientAccessor23.a(objectArray28).j(objectArray33);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] var1_1) {
        block21: {
            block22: {
                var2_2 = (Double)var1_1[0];
                var4_3 = (Double)var1_1[1];
                var6_4 = (Long)var1_1[2];
                v0 = var6_4;
                var8_5 = v0 ^ 85651832633560L;
                var10_6 = v0 ^ 1207383161965L;
                var12_7 = v0 ^ 80099170632603L;
                var14_8 = v0 ^ 29985424955104L;
                var16_9 = v0 ^ 32527081371487L;
                v1 = v0 ^ 123580226601330L;
                var18_10 = v1 >>> 16;
                var20_11 = (int)(v1 << 48 >>> 48);
                var21_12 = v0 ^ 58968998338799L;
                v2 = new Object[1];
                v2[0] = var16_9;
                v3 = new Object[2];
                v3[1] = "Unselect";
                v3[0] = var14_8;
                v4 = new Object[1];
                v4[0] = var16_9;
                v5 = new Object[2];
                v5[1] = "Close";
                v5[0] = var14_8;
                var24_13 = Math.max(ClientAccessor23.a(v2).f(v3), ClientAccessor23.a(v4).f(v5)) + GuiHelper4.a * 6.0;
                v6 = new Object[1];
                v6[0] = var16_9;
                v7 = new Object[1];
                v7[0] = var8_5;
                var26_14 = ClientAccessor23.a(v6).h(v7) + GuiHelper4.a * 6.0;
                var28_15 = this.c + this.e - var26_14 - GuiHelper4.a * 6.0;
                var23_16 = ZkmStringPool.a("r", (long)3809233238129108138L, (long)var6_4);
                var30_17 = this.b + this.d * 0.25 - var24_13 * 0.5;
                
                v8 = new Object[7];
                v8[6] = var26_14;
                v8[5] = var24_13;
                v8[4] = var10_6;
                v8[3] = var28_15;
                v8[2] = var30_17;
                v8[1] = var4_3;
                v8[0] = var2_2;
                v9 = ClosePopup2.e(v8);
                if (var23_16 != false) break block21;
            
                {
                    if (!v9) break block22;
                    v14 = new Object[1];
                    v14[0] = var12_7;
                    ** if (this.r.b((Object[])v14).isEmpty()) goto lbl87
                }
lbl-1000:
                // 1 sources

                {
                    ClosePopup2.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    v15 = new Object[3];
                    v15[2] = "";
                    v15[1] = (int)((short)var20_11);
                    v15[0] = var18_10;
                    this.r.d(v15);
                    return;
                }
            }
            
            v16 = new Object[1];
            v16[0] = var12_7;
            v9 = this.r.b(v16).isEmpty();
        
        }
        
        v18 = v9 != false ? this.b + this.d * 0.5 - var24_13 * 0.5 : this.b + this.d * 0.75 - var24_13 * 0.5;
    
        var32_18 = v18;
        
        if (var23_16 != false) return;
    
        {
            v22 = new Object[7];
            v22[6] = var26_14;
            v22[5] = var24_13;
            v22[4] = var10_6;
            v22[3] = var28_15;
            v22[2] = var32_18;
            v22[1] = var4_3;
            v22[0] = var2_2;
            if (ClosePopup2.e(v22) == false) return;
        }
        ClosePopup2.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
        v23 = new Object[2];
        v23[1] = var21_12;
        v23[0] = null;
        ClickGuiScreen.j.a(v23);
    }

    private static String b(byte[] byArray) {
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

