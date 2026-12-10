/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.util.Mth
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.components.ClientComponent12;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState15;
import java.lang.invoke.CallSite;
import java.text.DecimalFormat;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class GuiElement26
extends ClientComponent12 {
    public GuiElement26(String string, double d, double d2, double d3, double d4) {
        super(string, d, d2, d3, d4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        GuiElement26 guiElement26;
        long l;
        long l2;
        block12: {
            String string;
            long l3;
            long l4;
            long l5;
            long l6;
            block13: {
                String string2;
                l2 = (Long)objectArray[0];
                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                ((Integer)objectArray[2]).intValue();
                ((Integer)objectArray[3]).intValue();
                float f = ((Float)objectArray[4]).floatValue();
                long l7 = l2;
                l6 = l7 ^ 0x49959C6B0B8AL;
                l = l7 ^ 0x5604F98B5F4AL;
                l5 = l7 ^ 0x1F3645FFA5B2L;
                l4 = l7 ^ 0x19E68E44840DL;
                l3 = l7 ^ 0x56E84FD6719CL;
                CallSite callSite = ZkmStringPool.a("r", (long)-4302880648032951184L, (long)l2);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l6;
                Object[] objectArray5 = new Object[5];
                objectArray5[4] = l3;
                objectArray5[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l2);
                objectArray5[2] = this.d + this.f * 0.33 - ClientAccessor23.a(objectArray3).h(objectArray4) / 2.0;
                objectArray5[1] = this.c + 6.0 * a;
                objectArray5[0] = this.b;
                ClientAccessor23.a(objectArray2).j(objectArray5);
                DecimalFormat decimalFormat = new DecimalFormat("#.###");
                string = decimalFormat.format(this.a(new Object[0]));
                CallSite callSite2 = callSite;
                
                guiElement26 = this;
                if (callSite2 == null) break block12;
            
                {
                    if (!(guiElement26.a(new Object[0]) >= 0.0f)) break block13;
                    string2 = string;
                }
                if (string2.startsWith("-")) {
                    string = string.substring(1);
                }
            }
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l4;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l4;
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = string;
            objectArray8[0] = l5;
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l4;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l6;
            Object[] objectArray11 = new Object[5];
            objectArray11[4] = l3;
            objectArray11[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l2);
            objectArray11[2] = this.d + this.f * 0.25 - ClientAccessor23.a(objectArray9).h(objectArray10) / 2.0;
            objectArray11[1] = this.c + this.e - 6.0 * a - ClientAccessor23.a(objectArray7).f(objectArray8);
            objectArray11[0] = string;
            ClientAccessor23.a(objectArray6).j(objectArray11);
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l4;
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l4;
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l6;
            Object[] objectArray15 = new Object[5];
            objectArray15[4] = l3;
            objectArray15[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l2);
            objectArray15[2] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray13).h(objectArray14) / 2.0;
            objectArray15[1] = this.c + 6.0 * a;
            objectArray15[0] = "-";
            ClientAccessor23.a(objectArray12).j(objectArray15);
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l4;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l4;
            Object[] objectArray18 = new Object[2];
            objectArray18[1] = "+";
            objectArray18[0] = l5;
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l4;
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l6;
            Object[] objectArray21 = new Object[5];
            objectArray21[4] = l3;
            objectArray21[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l2);
            objectArray21[2] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray19).h(objectArray20) / 2.0;
            objectArray21[1] = this.c + this.e - 6.0 * a - ClientAccessor23.a(objectArray17).f(objectArray18);
            objectArray21[0] = "+";
            ClientAccessor23.a(objectArray16).j(objectArray21);
            Object[] objectArray22 = new Object[8];
            objectArray22[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4128159747773466618L, (long)l2);
            objectArray22[6] = l;
            objectArray22[5] = a;
            objectArray22[4] = 15;
            objectArray22[3] = a * 2.0;
            objectArray22[2] = this.e - 24.0 * a;
            objectArray22[1] = this.d + this.f * 0.75 - a;
            objectArray22[0] = this.c + 12.0 * a;
            FloatState5.n(objectArray22);
            guiElement26 = this;
        }
        Object[] objectArray23 = new Object[8];
        objectArray23[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4514700818758332461L, (long)l2);
        objectArray23[6] = l;
        objectArray23[5] = a;
        objectArray23[4] = 15;
        objectArray23[3] = a * 2.0;
        objectArray23[2] = (this.e - 24.0 * a) * (double)Mth.clamp((float)((this.a(new Object[0]) - this.b(new Object[0])) / (this.c(new Object[0]) - this.b(new Object[0]))), (float)0.0f, (float)1.0f);
        objectArray23[1] = this.d + this.f * 0.75 - a;
        objectArray23[0] = guiElement26.c + 12.0 * a;
        FloatState5.n(objectArray23);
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
        block39: {
            long l;
            int n;
            double d;
            double d2;
            block40: {
                long l2;
                long l3;
                long l4;
                block41: {
                    float f;
                    long l5;
                    long l6;
                    long l7;
                    long l8;
                    long l9;
                    block42: {
                        float f2;
                        l4 = (Long)objectArray[0];
                        d2 = (Double)objectArray[1];
                        d = (Double)objectArray[2];
                        n = (Integer)objectArray[3];
                        long l10 = l4;
                        l9 = l10 ^ 0x5A23E13CD900L;
                        l8 = l10 ^ 0x5FB965FBF6D8L;
                        l3 = l10 ^ 0x2FC5E9506FB5L;
                        l7 = l10 ^ 0xC8038A87738L;
                        l = l10 ^ 0L;
                        l6 = l10 ^ 0xA50F3135687L;
                        long l11 = l10 ^ 0x476F51782E4DL;
                        l5 = l10 ^ 0x54E9FA0300D1L;
                        l2 = l10 ^ 0x55B79A894D88L;
                        CallSite callSite = ZkmStringPool.a("r", (long)1640167262176425722L, (long)l4);
                        
                        Object[] objectArray2 = new Object[7];
                        objectArray2[6] = this.f;
                        objectArray2[5] = this.e;
                        objectArray2[4] = l3;
                        objectArray2[3] = this.d;
                        objectArray2[2] = this.c;
                        objectArray2[1] = d;
                        objectArray2[0] = d2;
                        bl = GuiElement26.d(objectArray2);
                        if (callSite == null) break block39;
                    
                        {
                            if (!bl) break block40;
                            if (n != 0) break block41;
                        }
                        Object[] objectArray3 = new Object[7];
                        objectArray3[6] = a * 8.0;
                        objectArray3[5] = this.e - 24.0 * a;
                        objectArray3[4] = l3;
                        objectArray3[3] = this.d + this.f * 0.75 - a * 4.0;
                        objectArray3[2] = this.c + 12.0 * a;
                        objectArray3[1] = d;
                        objectArray3[0] = d2;
                        if (GuiElement26.d(objectArray3)) {
                            double d3 = d2 - (this.c + 12.0 * a);
                            float f3 = (float)(d3 / (this.e - 24.0 * a));
                            f3 *= this.c(new Object[0]) - this.b(new Object[0]);
                            Object[] objectArray4 = new Object[3];
                            objectArray4[2] = l11;
                            objectArray4[1] = Float.valueOf(this.d(new Object[0]));
                            objectArray4[0] = Float.valueOf(f3 += this.b(new Object[0]));
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = Float.valueOf(LongState15.b(objectArray4));
                            objectArray5[0] = l5;
                            this.b(objectArray5);
                            return true;
                        }
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l6;
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l9;
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = l6;
                        Object[] objectArray9 = new Object[2];
                        objectArray9[1] = "-";
                        objectArray9[0] = l7;
                        Object[] objectArray10 = new Object[1];
                        objectArray10[0] = l6;
                        Object[] objectArray11 = new Object[1];
                        objectArray11[0] = l9;
                        Object[] objectArray12 = new Object[7];
                        objectArray12[6] = ClientAccessor23.a(objectArray10).h(objectArray11) + 2.0 * a;
                        objectArray12[5] = ClientAccessor23.a(objectArray8).f(objectArray9) + 2.0 * a;
                        objectArray12[4] = l3;
                        objectArray12[3] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray6).h(objectArray7) / 2.0 - a;
                        objectArray12[2] = this.c + 5.0 * a;
                        objectArray12[1] = d;
                        objectArray12[0] = d2;
                        
                        
                        if (!GuiElement26.d(objectArray12)) break block42;
                    
                    
                        {
                            Object[] objectArray13 = new Object[2];
                            objectArray13[1] = l8;
                            objectArray13[0] = 340;
                            f2 = ClientComponent112.a(objectArray13) ? this.d(new Object[0]) * 10.0f : this.d(new Object[0]);
                        }
                        Object[] objectArray14 = new Object[2];
                        objectArray14[1] = Float.valueOf(Mth.clamp((float)(this.a(new Object[0]) - f2), (float)this.b(new Object[0]), (float)this.c(new Object[0])));
                        objectArray14[0] = l5;
                        this.b(objectArray14);
                        GuiElement26.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                        return true;
                    }
                    Object[] objectArray15 = new Object[1];
                    objectArray15[0] = l6;
                    Object[] objectArray16 = new Object[2];
                    objectArray16[1] = "+";
                    objectArray16[0] = l7;
                    Object[] objectArray17 = new Object[1];
                    objectArray17[0] = l6;
                    Object[] objectArray18 = new Object[1];
                    objectArray18[0] = l9;
                    Object[] objectArray19 = new Object[1];
                    objectArray19[0] = l6;
                    Object[] objectArray20 = new Object[2];
                    objectArray20[1] = "+";
                    objectArray20[0] = l7;
                    Object[] objectArray21 = new Object[1];
                    objectArray21[0] = l6;
                    Object[] objectArray22 = new Object[1];
                    objectArray22[0] = l9;
                    Object[] objectArray23 = new Object[7];
                    objectArray23[6] = ClientAccessor23.a(objectArray21).h(objectArray22) + 2.0 * a;
                    objectArray23[5] = ClientAccessor23.a(objectArray19).f(objectArray20) + 2.0 * a;
                    objectArray23[4] = l3;
                    objectArray23[3] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray17).h(objectArray18) / 2.0 - a;
                    objectArray23[2] = this.c + this.e - 7.0 * a - ClientAccessor23.a(objectArray15).f(objectArray16);
                    objectArray23[1] = d;
                    objectArray23[0] = d2;
                    
                    
                    if (!GuiElement26.d(objectArray23)) break block40;
                
                
                    {
                        Object[] objectArray24 = new Object[2];
                        objectArray24[1] = l8;
                        objectArray24[0] = 340;
                        f = ClientComponent112.a(objectArray24) ? this.d(new Object[0]) * 10.0f : this.d(new Object[0]);
                    }
                    Object[] objectArray25 = new Object[2];
                    objectArray25[1] = Float.valueOf(Mth.clamp((float)(this.a(new Object[0]) + f), (float)this.b(new Object[0]), (float)this.c(new Object[0])));
                    objectArray25[0] = l5;
                    this.b(objectArray25);
                    GuiElement26.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    return true;
                }
                
                
                if (n != 1) break block40;
            
            
                {
                    Object[] objectArray26 = new Object[7];
                    objectArray26[6] = a * 8.0;
                    objectArray26[5] = this.e - 24.0 * a;
                    objectArray26[4] = l3;
                    objectArray26[3] = this.d + this.f * 0.75 - a * 4.0;
                    objectArray26[2] = this.c + 12.0 * a;
                    objectArray26[1] = d;
                    objectArray26[0] = d2;
                    if (!GuiElement26.d(objectArray26)) break block40;
                }
                Object[] objectArray27 = new Object[1];
                objectArray27[0] = l2;
                this.c(objectArray27);
                return true;
            }
            Object[] objectArray28 = new Object[4];
            objectArray28[3] = n;
            objectArray28[2] = d;
            objectArray28[1] = d2;
            objectArray28[0] = l;
            bl = super.a(objectArray28);
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        int n;
        block9: {
            long l;
            double d;
            double d2;
            int n2;
            double d3;
            double d4;
            block10: {
                boolean bl;
                long l2 = (Long)objectArray[0];
                d4 = (Double)objectArray[1];
                d3 = (Double)objectArray[2];
                n2 = (Integer)objectArray[3];
                d2 = (Double)objectArray[4];
                d = (Double)objectArray[5];
                long l3 = l2;
                long l4 = l3 ^ 0x3717C9C1DF2EL;
                l = l3 ^ 0L;
                long l5 = l3 ^ 0x5FBD71E99ED6L;
                long l6 = l3 ^ 0x4C3BDA92B04AL;
                CallSite callSite = ZkmStringPool.a("r", (long)-6460391960932678047L, (long)l2);
                
                n = n2;
                if (callSite == null) break block9;
            
                {
                    if (n != 0) break block10;
                    Object[] objectArray2 = new Object[7];
                    objectArray2[6] = a * 8.0;
                    objectArray2[5] = this.e - 24.0 * a;
                    objectArray2[4] = l4;
                    objectArray2[3] = this.d + this.f * 0.75 - a * 4.0;
                    objectArray2[2] = this.c + 12.0 * a;
                    objectArray2[1] = d3;
                    objectArray2[0] = d4;
                    bl = GuiElement26.d(objectArray2);
                }
                if (bl) {
                    double d5 = d4 - (this.c + 12.0 * a);
                    float f = (float)(d5 / (this.e - 24.0 * a));
                    f *= this.c(new Object[0]) - this.b(new Object[0]);
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l5;
                    objectArray3[1] = Float.valueOf(this.d(new Object[0]));
                    objectArray3[0] = Float.valueOf(f += this.b(new Object[0]));
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = Float.valueOf(LongState15.b(objectArray3));
                    objectArray4[0] = l6;
                    this.b(objectArray4);
                    return true;
                }
            }
            Object[] objectArray5 = new Object[6];
            objectArray5[5] = d;
            objectArray5[4] = d2;
            objectArray5[3] = n2;
            objectArray5[2] = d3;
            objectArray5[1] = d4;
            objectArray5[0] = l;
            n = super.b(objectArray5) ? 1 : 0;
        }
        return n != 0;
    }

    public abstract void b(Object[] var1);

    public abstract float a(Object[] var1);

    public abstract float b(Object[] var1);

    public abstract float c(Object[] var1);

    public abstract float d(Object[] var1);

    public abstract void c(Object[] var1);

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

