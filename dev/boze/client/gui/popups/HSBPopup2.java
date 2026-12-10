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
import dev.boze.client.gui.GuiHelper14;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper8;
import dev.boze.client.gui.GuiHelper9;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.components.GuiElement13;
import dev.boze.client.gui.components.GuiElement14;
import dev.boze.client.gui.components.GuiElement26;
import dev.boze.client.gui.components.GuiElement32;
import dev.boze.client.gui.components.GuiElement33;
import dev.boze.client.gui.components.GuiElement34;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.TextDisplayElement;
import dev.boze.client.gui.popups.AddPopup3;
import dev.boze.client.gui.popups.HuePopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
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
public class HSBPopup2
extends AddPopup3 {
    public final LYr4ZbCryptoHelper r;
    private final GuiElement26 s;
    private final GuiElement26 t;
    private final GuiElement26 u;
    private final TextDisplayElement v;
    private final TextDisplayElement w;
    private final String x;
    private final ClientComponent33 y;
    private static final long A = 32117724019408L;
    private static final Map H = new HashMap(13);

    public HSBPopup2(String string, LYr4ZbCryptoHelper lYr4ZbCryptoHelper, long l, ClientComponent33 clientComponent33) {
        long l2 = (l = A ^ l) ^ 0x1F0303C8B7A0L;
        int n = (int)(l2 >>> 48);
        long l3 = l2 << 16 >>> 16;
        super((char)n, "Edit " + string, AddCloseMode.AddClose, 0.125, 0.4, 4, l3);
        this.r = lYr4ZbCryptoHelper;
        this.x = string;
        this.y = clientComponent33;
        this.s = new GuiElement32(this, "Angle", 0.0, 0.0, 0.0, 0.0, lYr4ZbCryptoHelper);
        this.t = new GuiElement33(this, "Scale", 0.0, 0.0, 0.0, 0.0, lYr4ZbCryptoHelper);
        this.u = new GuiElement34(this, "Motion", 0.0, 0.0, 0.0, 0.0, lYr4ZbCryptoHelper);
        this.v = new GuiElement13(this, "HSB", 0.0, 0.0, 0.0, 0.0, lYr4ZbCryptoHelper);
        this.w = new GuiElement14(this, "Mirror", 0.0, 0.0, 0.0, 0.0, lYr4ZbCryptoHelper);
    }

    @Override
    public void a(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        long l2 = l ^ 0L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = Float.valueOf(f);
        objectArray2[3] = l2;
        objectArray2[2] = n2;
        objectArray2[1] = n;
        objectArray2[0] = guiGraphicsExtractor;
        super.a(objectArray2);
    }

    @Override
    public void j(Object[] objectArray) {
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
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x1C6224A18E3CL;
        long l4 = l2 ^ 0x3F34141DAFCL;
        long l5 = l2 ^ 0x4AC1FD352004L;
        long l6 = l2 ^ 0x4C11368E01BBL;
        long l7 = l2 ^ 0x31FF71CF42AL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l6;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "Add Color";
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "Save";
        objectArray5[0] = l5;
        double d11 = Math.max(ClientAccessor23.a(objectArray2).f(objectArray3), ClientAccessor23.a(objectArray4).f(objectArray5)) + GuiHelper4.a * 6.0;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l6;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l3;
        double d12 = ClientAccessor23.a(objectArray6).h(objectArray7) + GuiHelper4.a * 6.0;
        double d13 = this.c + this.e - d12 - GuiHelper4.a * 6.0;
        double d14 = GuiHelper4.a * 6.0;
        double d15 = d11 * 2.0 + d14;
        double d16 = this.b + (this.d - d15) / 2.0;
        
        d10 = d16;
        d9 = d13;
        d8 = d11;
        d7 = d12;
        n2 = 15;
        d6 = ZkmStringPool.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l) != false ? GuiHelper4.a * 6.0 : 0.0;
    
        Object[] objectArray8 = new Object[8];
        objectArray8[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l);
        objectArray8[6] = l4;
        objectArray8[5] = d6;
        objectArray8[4] = n2;
        objectArray8[3] = d7;
        objectArray8[2] = d8;
        objectArray8[1] = d9;
        objectArray8[0] = d10;
        FloatState5.n(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l6;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l6;
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = "Add Color";
        objectArray11[0] = l5;
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l6;
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l3;
        Object[] objectArray14 = new Object[5];
        objectArray14[4] = l7;
        objectArray14[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l);
        objectArray14[2] = d13 + d12 * 0.5 - ClientAccessor23.a(objectArray12).h(objectArray13) * 0.5;
        objectArray14[1] = d16 + d11 * 0.5 - ClientAccessor23.a(objectArray10).f(objectArray11) * 0.5;
        objectArray14[0] = "Add Color";
        ClientAccessor23.a(objectArray9).j(objectArray14);
        double d17 = d16 + d11 + d14;
        
        d5 = d17;
        d4 = d13;
        d3 = d11;
        d2 = d12;
        n = 15;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l) != false ? GuiHelper4.a * 6.0 : 0.0;
    
        Object[] objectArray15 = new Object[8];
        objectArray15[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l);
        objectArray15[6] = l4;
        objectArray15[5] = d;
        objectArray15[4] = n;
        objectArray15[3] = d2;
        objectArray15[2] = d3;
        objectArray15[1] = d4;
        objectArray15[0] = d5;
        FloatState5.n(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l6;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l6;
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = "Save";
        objectArray18[0] = l5;
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l6;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l3;
        Object[] objectArray21 = new Object[5];
        objectArray21[4] = l7;
        objectArray21[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l);
        objectArray21[2] = d13 + d12 * 0.5 - ClientAccessor23.a(objectArray19).h(objectArray20) * 0.5;
        objectArray21[1] = d17 + d11 * 0.5 - ClientAccessor23.a(objectArray17).f(objectArray18) * 0.5;
        objectArray21[0] = "Save";
        ClientAccessor23.a(objectArray16).j(objectArray21);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        double d;
        double d2;
        block24: {
            double d3;
            double d4;
            double d5;
            double d6;
            double d7;
            long l4;
            long l5;
            block23: {
                d2 = (Double)objectArray[0];
                d = (Double)objectArray[1];
                l3 = (Long)objectArray[2];
                long l6 = l3;
                long l7 = l6 ^ 0x4DE65F0EF8D8L;
                l2 = l6 ^ 0x2F7D71633523L;
                l5 = l6 ^ 0x1191DA4FC6DL;
                long l8 = l6 ^ 0x46AE1EC7210L;
                long l9 = l6 ^ 0x1B45869A56E0L;
                l4 = l6 ^ 0x7512120445DEL;
                long l10 = l6 ^ 0x3501877DB85CL;
                long l11 = l6 ^ 0x1D954D21775FL;
                l = l6 ^ 0x521774F0904DL;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = "Add Color";
                objectArray3[0] = l9;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l11;
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "Save";
                objectArray5[0] = l9;
                d7 = Math.max(ClientAccessor23.a(objectArray2).f(objectArray3), ClientAccessor23.a(objectArray4).f(objectArray5)) + GuiHelper4.a * 6.0;
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l11;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l7;
                d6 = ClientAccessor23.a(objectArray6).h(objectArray7) + GuiHelper4.a * 6.0;
                d5 = this.c + this.e - d6 - GuiHelper4.a * 6.0;
                d4 = GuiHelper4.a * 6.0;
                double d8 = d7 * 2.0 + d4;
                d3 = this.b + (this.d - d8) / 2.0;
                CallSite callSite = ZkmStringPool.a("r", (long)3809233238129108138L, (long)l3);
                
                Object[] objectArray8 = new Object[7];
                objectArray8[6] = d6;
                objectArray8[5] = d7;
                objectArray8[4] = l5;
                objectArray8[3] = d5;
                objectArray8[2] = d3;
                objectArray8[1] = d;
                objectArray8[0] = d2;
                if (!HSBPopup2.e(objectArray8)) break block23;
            
                HSBPopup2.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                IntState5 intState52 = new IntState5(148, 123, 211);
                Object[] objectArray9 = new Object[3];
                objectArray9[2] = new HuePopup("New Color", intState52, this, intState5 -> this.r.e.add(intState5), l10);
                objectArray9[1] = this;
                objectArray9[0] = l8;
                ClickGuiScreen.j.b(objectArray9);
                return;
            }
            double d9 = d3 + d7 + d4;
            
            Object[] objectArray10 = new Object[7];
            objectArray10[6] = d6;
            objectArray10[5] = d7;
            objectArray10[4] = l5;
            objectArray10[3] = d5;
            objectArray10[2] = d9;
            objectArray10[1] = d;
            objectArray10[0] = d2;
            if (!HSBPopup2.e(objectArray10)) break block24;
        
            HSBPopup2.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
            HashMap hashMap = Colors.x.y;
            synchronized (hashMap) {
                Colors.x.y.put(this.x, this.r);
            }
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l4;
            ClickGuiScreen.j.c(objectArray11);
            return;
        }
        double d10 = GuiHelper4.a * 24.0;
        double d11 = this.c + GuiHelper4.a * 36.0;
        double d12 = this.d - GuiHelper4.a * 24.0;
        double d13 = this.b + GuiHelper4.a * 12.0;
        int n = 0;
        while (true) {
            block27: {
                double d14;
                double d15;
                double d16;
                double d17;
                int n2;
                double d18;
                block26: {
                    boolean bl;
                    int n3;
                    int n4;
                    block25: {
                        if (n >= this.r.e.size()) {
                            return;
                        }
                        Object[] objectArray12 = new Object[2];
                        objectArray12[1] = d10;
                        objectArray12[0] = d11;
                        d18 = GuiHelper9.d(objectArray12);
                        n2 = 0;
                        
                        if (this.r.e.size() <= 2) break block25;
                    
                        ++n2;
                    }
                    
                    ++n2;
                    ++n2;
                    n4 = n;
                    n3 = this.r.e.size() - 1;
                
                    
                    if (n4 >= n3) break block26;
                
                    {
                        int n5 = n2++;
                        Object[] objectArray13 = new Object[4];
                        objectArray13[3] = n5;
                        objectArray13[2] = d12;
                        objectArray13[1] = d13;
                        objectArray13[0] = l2;
                        Object[] objectArray14 = new Object[5];
                        objectArray14[4] = d18;
                        objectArray14[3] = GuiHelper9.c(objectArray13);
                        objectArray14[2] = d;
                        objectArray14[1] = l;
                        objectArray14[0] = d2;
                        bl = GuiHelper9.b(objectArray14);
                    }
                    if (bl) {
                        GuiHelper9.a(new Object[0]);
                        IntState5 intState53 = (IntState5)this.r.e.get(n);
                        this.r.e.set(n, (IntState5)this.r.e.get(n + 1));
                        this.r.e.set(n + 1, intState53);
                        return;
                    }
                }
                
                
                if (n <= 0) break block27;
            
                d17 = d2;
                d16 = d;
                Object[] objectArray15 = new Object[4];
                objectArray15[3] = n2;
                objectArray15[2] = d12;
                objectArray15[1] = d13;
                objectArray15[0] = l2;
                d15 = GuiHelper9.c(objectArray15);
                d14 = d18;
            
                double d19 = d14;
                double d20 = d15;
                double d21 = d16;
                Object[] objectArray16 = new Object[5];
                objectArray16[4] = d19;
                objectArray16[3] = d20;
                objectArray16[2] = d21;
                objectArray16[1] = l;
                objectArray16[0] = d17;
                if (GuiHelper9.b(objectArray16)) {
                    GuiHelper9.a(new Object[0]);
                    IntState5 intState54 = (IntState5)this.r.e.get(n);
                    this.r.e.set(n, (IntState5)this.r.e.get(n - 1));
                    this.r.e.set(n - 1, intState54);
                    return;
                }
            }
            d11 += d10 + GuiHelper4.a * 6.0;
            ++n;
        }
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.r.e.size();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void p(Object[] objectArray) {
        int n;
        int n2;
        int n3;
        double d;
        long l;
        long l2;
        double d2;
        long l3;
        double d3;
        int n4;
        block12: {
            block13: {
                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                n4 = (Integer)objectArray[1];
                d3 = (Double)objectArray[2];
                double d4 = (Double)objectArray[3];
                l3 = (Long)objectArray[4];
                d2 = (Double)objectArray[5];
                double d5 = (Double)objectArray[6];
                long l4 = l3;
                l2 = l4 ^ 0x24C72DC84E86L;
                long l5 = l4 ^ 0x13A882999587L;
                l = l4 ^ 0x39969019D25AL;
                long l6 = l4 ^ 0x3E6046D45C80L;
                long l7 = l4 ^ 0x5A5F8A4B74C2L;
                CallSite callSite = ZkmStringPool.a("r", (long)5745628388178275708L, (long)l3);
                IntState5 intState5 = (IntState5)this.r.e.get(n4);
                Object[] objectArray2 = new Object[6];
                objectArray2[5] = false;
                objectArray2[4] = d5;
                objectArray2[3] = l7;
                objectArray2[2] = d2;
                objectArray2[1] = d4;
                objectArray2[0] = d3;
                GuiHelper14.c(objectArray2);
                CallSite callSite2 = callSite;
                Object[] objectArray3 = new Object[5];
                objectArray3[4] = l6;
                objectArray3[3] = intState5;
                objectArray3[2] = d5;
                objectArray3[1] = d4;
                objectArray3[0] = d3;
                GuiHelper14.a(objectArray3);
                Object[] objectArray4 = new Object[5];
                objectArray4[4] = l5;
                objectArray4[3] = d5;
                objectArray4[2] = d4;
                objectArray4[1] = d3;
                objectArray4[0] = String.format("#%02X%02X%02X", intState5.d, intState5.e, intState5.f);
                GuiHelper14.b(objectArray4);
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = d5;
                objectArray5[0] = d4;
                d = GuiHelper9.d(objectArray5);
                n3 = 0;
                
                n2 = this.r.e.size();
                n = 2;
                if (callSite2 == false) break block12;
            
                {
                    if (n2 <= n) break block13;
                }
                int n5 = n3++;
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = n5;
                objectArray6[2] = d2;
                objectArray6[1] = d3;
                objectArray6[0] = l2;
                Object[] objectArray7 = new Object[4];
                objectArray7[3] = l;
                objectArray7[2] = d;
                objectArray7[1] = GuiHelper9.c(objectArray6);
                objectArray7[0] = GuiIcon.DELETE;
                GuiHelper8.a(objectArray7);
            }
            
            int n6 = n3++;
            Object[] objectArray8 = new Object[4];
            objectArray8[3] = n6;
            objectArray8[2] = d2;
            objectArray8[1] = d3;
            objectArray8[0] = l2;
            Object[] objectArray9 = new Object[4];
            objectArray9[3] = l;
            objectArray9[2] = d;
            objectArray9[1] = GuiHelper9.c(objectArray8);
            objectArray9[0] = GuiIcon.DUPLICATE;
            GuiHelper8.a(objectArray9);
            int n7 = n3++;
            Object[] objectArray10 = new Object[4];
            objectArray10[3] = n7;
            objectArray10[2] = d2;
            objectArray10[1] = d3;
            objectArray10[0] = l2;
            Object[] objectArray11 = new Object[4];
            objectArray11[3] = l;
            objectArray11[2] = d;
            objectArray11[1] = GuiHelper9.c(objectArray10);
            objectArray11[0] = GuiIcon.EDIT;
            GuiHelper8.a(objectArray11);
            n2 = n4;
            n = this.r.e.size() - 1;
        
        }
        
        if (n2 < n) {
            int n8 = n3++;
            Object[] objectArray12 = new Object[4];
            objectArray12[3] = n8;
            objectArray12[2] = d2;
            objectArray12[1] = d3;
            objectArray12[0] = l2;
            Object[] objectArray13 = new Object[4];
            objectArray13[3] = l;
            objectArray13[2] = d;
            objectArray13[1] = GuiHelper9.c(objectArray12);
            objectArray13[0] = GuiIcon.EXPAND_MORE;
            GuiHelper8.a(objectArray13);
        }
    
        
        if (n4 <= 0) return;
        Object[] objectArray14 = new Object[4];
        objectArray14[3] = n3;
        objectArray14[2] = d2;
        objectArray14[1] = d3;
        objectArray14[0] = l2;
        Object[] objectArray15 = new Object[4];
        objectArray15[3] = l;
        objectArray15[2] = d;
        objectArray15[1] = GuiHelper9.c(objectArray14);
        objectArray15[0] = GuiIcon.EXPAND_LESS;
        GuiHelper8.a(objectArray15);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        int n;
        int n2;
        CallSite callSite;
        double d;
        long l;
        long l2;
        double d2;
        double d3;
        double d4;
        double d5;
        long l3;
        int n3;
        block45: {
            block46: {
                boolean bl;
                block43: {
                    block44: {
                        long l4;
                        long l5;
                        block41: {
                            block42: {
                                block39: {
                                    block40: {
                                        boolean bl2;
                                        n3 = (Integer)objectArray[0];
                                        l3 = (Long)objectArray[1];
                                        ((Integer)objectArray[2]).intValue();
                                        d5 = (Double)objectArray[3];
                                        double d6 = (Double)objectArray[4];
                                        d4 = (Double)objectArray[5];
                                        double d7 = (Double)objectArray[6];
                                        d3 = (Double)objectArray[7];
                                        d2 = (Double)objectArray[8];
                                        long l6 = l3;
                                        l2 = l6 ^ 0x303752F3F2D1L;
                                        l5 = l6 ^ 0x1B20C27CB5E2L;
                                        l4 = l6 ^ 0x2A4BA4ED7FAEL;
                                        l = l6 ^ 0x4D5D576057BFL;
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = d7;
                                        objectArray2[0] = d6;
                                        d = GuiHelper9.d(objectArray2);
                                        callSite = ZkmStringPool.a("r", (long)-923516956716620968L, (long)l3);
                                        n2 = 0;
                                        
                                        n = this.r.e.size();
                                        if (callSite != false) break block39;
                                    
                                        {
                                            if (n <= 2) break block40;
                                            int n4 = n2++;
                                            Object[] objectArray3 = new Object[4];
                                            objectArray3[3] = n4;
                                            objectArray3[2] = d4;
                                            objectArray3[1] = d5;
                                            objectArray3[0] = l2;
                                            Object[] objectArray4 = new Object[5];
                                            objectArray4[4] = d;
                                            objectArray4[3] = GuiHelper9.c(objectArray3);
                                            objectArray4[2] = d2;
                                            objectArray4[1] = l;
                                            objectArray4[0] = d3;
                                            bl2 = GuiHelper9.b(objectArray4);
                                        }
                                        if (bl2) {
                                            GuiHelper9.a(new Object[0]);
                                            this.r.e.remove(n3);
                                            return true;
                                        }
                                    }
                                    int n5 = n2++;
                                    Object[] objectArray5 = new Object[4];
                                    objectArray5[3] = n5;
                                    objectArray5[2] = d4;
                                    objectArray5[1] = d5;
                                    objectArray5[0] = l2;
                                    Object[] objectArray6 = new Object[5];
                                    objectArray6[4] = d;
                                    objectArray6[3] = GuiHelper9.c(objectArray5);
                                    objectArray6[2] = d2;
                                    objectArray6[1] = l;
                                    objectArray6[0] = d3;
                                    n = GuiHelper9.b(objectArray6) ? 1 : 0;
                                }
                                
                                if (callSite != false) break block41;
                            
                                {
                                    if (n == 0) break block42;
                                }
                                GuiHelper9.a(new Object[0]);
                                this.r.e.add(n3 + 1, ((IntState5)this.r.e.get(n3)).c(new Object[0]));
                                return true;
                            }
                            int n6 = n2++;
                            Object[] objectArray7 = new Object[4];
                            objectArray7[3] = n6;
                            objectArray7[2] = d4;
                            objectArray7[1] = d5;
                            objectArray7[0] = l2;
                            Object[] objectArray8 = new Object[5];
                            objectArray8[4] = d;
                            objectArray8[3] = GuiHelper9.c(objectArray7);
                            objectArray8[2] = d2;
                            objectArray8[1] = l;
                            objectArray8[0] = d3;
                            n = GuiHelper9.b(objectArray8) ? 1 : 0;
                        }
                        
                        if (callSite != false) break block43;
                    
                        {
                            if (n == 0) break block44;
                        }
                        GuiHelper9.a(new Object[0]);
                        int n7 = n3;
                        HSBPopup2 hSBPopup2 = this;
                        Object[] objectArray9 = new Object[3];
                        objectArray9[2] = new HuePopup("Color " + (n3 + 1), (IntState5)this.r.e.get(n3), this, intState5 -> this.r.e.set(n7, intState5), l4);
                        objectArray9[1] = this;
                        objectArray9[0] = l5;
                        ClickGuiScreen.j.b(objectArray9);
                        return true;
                    }
                    n = n3;
                }
                
                if (callSite != false) break block45;
            
                {
                    if (n >= this.r.e.size() - 1) break block46;
                    int n8 = n2++;
                    Object[] objectArray10 = new Object[4];
                    objectArray10[3] = n8;
                    objectArray10[2] = d4;
                    objectArray10[1] = d5;
                    objectArray10[0] = l2;
                    Object[] objectArray11 = new Object[5];
                    objectArray11[4] = d;
                    objectArray11[3] = GuiHelper9.c(objectArray10);
                    objectArray11[2] = d2;
                    objectArray11[1] = l;
                    objectArray11[0] = d3;
                    bl = GuiHelper9.b(objectArray11);
                }
                if (bl) {
                    GuiHelper9.a(new Object[0]);
                    IntState5 intState52 = (IntState5)this.r.e.get(n3);
                    this.r.e.set(n3, (IntState5)this.r.e.get(n3 + 1));
                    this.r.e.set(n3 + 1, intState52);
                    return true;
                }
            }
            n = n3;
        }
        
        if (callSite != false) return n != 0;
    
        {
            if (n <= 0) return 0 != 0;
            Object[] objectArray12 = new Object[4];
            objectArray12[3] = n2;
            objectArray12[2] = d4;
            objectArray12[1] = d5;
            objectArray12[0] = l2;
            Object[] objectArray13 = new Object[5];
            objectArray13[4] = d;
            objectArray13[3] = GuiHelper9.c(objectArray12);
            objectArray13[2] = d2;
            objectArray13[1] = l;
            objectArray13[0] = d3;
            if (!GuiHelper9.b(objectArray13)) return 0 != 0;
        }
        GuiHelper9.a(new Object[0]);
        IntState5 intState53 = (IntState5)this.r.e.get(n3);
        this.r.e.set(n3, (IntState5)this.r.e.get(n3 - 1));
        this.r.e.set(n3 - 1, intState53);
        return true;
    }

    @Override
    public void s(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        long l2 = l;
        long l3 = l2 ^ 0x204376C3A1A2L;
        long l4 = l2 ^ 0x204376C3A1A2L;
        this.s.c = this.b + GuiHelper4.a * 12.0;
        this.s.d = d;
        this.s.e = this.d - GuiHelper4.a * 24.0;
        this.s.f = d2;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = Float.valueOf(0.0f);
        objectArray2[3] = 0;
        objectArray2[2] = 0;
        objectArray2[1] = guiGraphicsExtractor;
        objectArray2[0] = l4;
        this.s.a(objectArray2);
        this.t.c = this.b + GuiHelper4.a * 12.0;
        this.t.d = d + (d2 + GuiHelper4.a * 6.0);
        this.t.e = this.d - GuiHelper4.a * 24.0;
        this.t.f = d2;
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = Float.valueOf(0.0f);
        objectArray3[3] = 0;
        objectArray3[2] = 0;
        objectArray3[1] = guiGraphicsExtractor;
        objectArray3[0] = l4;
        this.t.a(objectArray3);
        this.u.c = this.b + GuiHelper4.a * 12.0;
        this.u.d = d + (d2 + GuiHelper4.a * 6.0) * 2.0;
        this.u.e = this.d - GuiHelper4.a * 24.0;
        this.u.f = d2;
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = Float.valueOf(0.0f);
        objectArray4[3] = 0;
        objectArray4[2] = 0;
        objectArray4[1] = guiGraphicsExtractor;
        objectArray4[0] = l4;
        this.u.a(objectArray4);
        double d3 = d + (d2 + GuiHelper4.a * 6.0) * 3.0;
        this.v.c = this.b + GuiHelper4.a * 12.0;
        this.v.d = d3;
        this.v.e = (this.d - GuiHelper4.a * 24.0) / 2.0;
        this.v.f = d2;
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = Float.valueOf(0.0f);
        objectArray5[3] = 0;
        objectArray5[2] = 0;
        objectArray5[1] = guiGraphicsExtractor;
        objectArray5[0] = l3;
        this.v.a(objectArray5);
        this.w.c = this.b + GuiHelper4.a * 12.0 + (this.d - GuiHelper4.a * 24.0) / 2.0;
        this.w.d = d3;
        this.w.e = (this.d - GuiHelper4.a * 24.0) / 2.0;
        this.w.f = d2;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = Float.valueOf(0.0f);
        objectArray6[3] = 0;
        objectArray6[2] = 0;
        objectArray6[1] = guiGraphicsExtractor;
        objectArray6[0] = l3;
        this.w.a(objectArray6);
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x7D7B490779B0L;
        long l4 = l2 ^ 0x4C102F96B3FCL;
        GuiHelper9.a(new Object[0]);
        IntState5 intState5 = new IntState5(148, 123, 211);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = new HuePopup("New Color", intState5, this, this.r.e::add, l4);
        objectArray2[1] = this;
        objectArray2[0] = l3;
        ClickGuiScreen.j.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d2 = (Double)objectArray[2];
        int n = (Integer)objectArray[3];
        long l2 = l;
        long l3 = l2 ^ 0L;
        long l4 = l2 ^ 0x689166E0E5CBL;
        long l5 = l2 ^ 0x689166E0E5CBL;
        CallSite callSite = ZkmStringPool.a("r", (long)-1094829742150311751L, (long)l);
        
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = n;
        objectArray2[2] = d2;
        objectArray2[1] = d;
        objectArray2[0] = l5;
        bl = this.s.a(objectArray2);
        if (callSite != false) return bl;
    
        {
            if (bl) return true;
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = n;
            objectArray3[2] = d2;
            objectArray3[1] = d;
            objectArray3[0] = l5;
            if (this.t.a(objectArray3)) return true;
        }
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = n;
        objectArray4[2] = d2;
        objectArray4[1] = d;
        objectArray4[0] = l5;
        if (this.u.a(objectArray4)) return true;
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = n;
        objectArray5[2] = d2;
        objectArray5[1] = d;
        objectArray5[0] = l4;
        if (this.v.a(objectArray5)) return true;
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = n;
        objectArray6[2] = d2;
        objectArray6[1] = d;
        objectArray6[0] = l4;
        boolean bl2 = this.w.a(objectArray6);
        if (bl2) {
            return true;
        }
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = n;
        objectArray7[2] = d2;
        objectArray7[1] = l3;
        objectArray7[0] = d;
        return super.a(objectArray7);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        boolean bl;
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        int n = (Integer)objectArray[2];
        double d3 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d4 = (Double)objectArray[5];
        long l2 = l;
        long l3 = l2 ^ 0x3739B19293C8L;
        long l4 = l2 ^ 0L;
        CallSite callSite = ZkmStringPool.a("r", (long)3915358005368645153L, (long)l);
        
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = d4;
        objectArray2[4] = d3;
        objectArray2[3] = n;
        objectArray2[2] = d2;
        objectArray2[1] = d;
        objectArray2[0] = l3;
        bl = this.s.b(objectArray2);
        if (callSite != false) return bl;
    
        {
            if (bl) return true;
            Object[] objectArray3 = new Object[6];
            objectArray3[5] = d4;
            objectArray3[4] = d3;
            objectArray3[3] = n;
            objectArray3[2] = d2;
            objectArray3[1] = d;
            objectArray3[0] = l3;
            if (this.t.b(objectArray3)) return true;
        }
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = d4;
        objectArray4[4] = d3;
        objectArray4[3] = n;
        objectArray4[2] = d2;
        objectArray4[1] = d;
        objectArray4[0] = l3;
        boolean bl2 = this.u.b(objectArray4);
        if (bl2) {
            return true;
        }
        Object[] objectArray5 = new Object[6];
        objectArray5[5] = d4;
        objectArray5[4] = l4;
        objectArray5[3] = d3;
        objectArray5[2] = n;
        objectArray5[1] = d2;
        objectArray5[0] = d;
        return super.b(objectArray5);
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

