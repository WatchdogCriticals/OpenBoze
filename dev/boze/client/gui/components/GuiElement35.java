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
import dev.boze.client.gui.components.ClientComponent12;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.LongState15;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class GuiElement35
extends ClientComponent12 {
    private final StringState9 g;
    private final StringState9 h;
    private static final long k = 96560366935460L;
    private static final Map p = new HashMap(13);

    public GuiElement35(long l, String string, double d, double d2, double d3, double d4) {
        long l2 = l = k ^ l;
        long l3 = l2 ^ 0x37F728283719L;
        long l4 = l2 ^ 0x48875F3A305DL;
        super(string, d, d2, d3, d4);
        this.g = new StringState9(new IntState5(0, 255, 255), 1.0f, l4, 1.0f);
        (new Object[1])[0] = l3;
        this.g.b.a((Object[])new Object[1]).g = true;
        this.h = new StringState9(new IntState5(255, 255, 255), 1.0f, l4, 1.0f);
        (new Object[1])[0] = l3;
        this.h.b.a((Object[])new Object[1]).g = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
            ((Integer)objectArray[2]).intValue();
            ((Integer)objectArray[3]).intValue();
            float f = ((Float)objectArray[4]).floatValue();
            long l2 = l;
            long l3 = l2 ^ 0x49959C6B0B8AL;
            long l4 = l2 ^ 0x1F3645FFA5B2L;
            long l5 = l2 ^ 0x7DF943FC7E80L;
            long l6 = l2 ^ 0x19E68E44840DL;
            long l7 = l2 ^ 0x56E84FD6719CL;
            long l8 = l2 ^ 0x79F615599283L;
            long l9 = l2 ^ 0x7C324A965E9FL;
            long l10 = l2 ^ 0x28934EE79C4L;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l6;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l6;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l3;
            Object[] objectArray5 = new Object[5];
            objectArray5[4] = l7;
            objectArray5[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
            objectArray5[2] = this.d + this.f * 0.33 - ClientAccessor23.a(objectArray3).h(objectArray4) / 2.0;
            objectArray5[1] = this.c + 6.0 * a;
            objectArray5[0] = this.b;
            ClientAccessor23.a(objectArray2).j(objectArray5);
            String string = Integer.toString((int)(this.a(new Object[0]) * 360.0));
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l6;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l6;
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = string;
            objectArray8[0] = l4;
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l6;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l3;
            Object[] objectArray11 = new Object[5];
            objectArray11[4] = l7;
            objectArray11[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
            objectArray11[2] = this.d + this.f * 0.25 - ClientAccessor23.a(objectArray9).h(objectArray10) / 2.0;
            objectArray11[1] = this.c + this.e - 6.0 * a - ClientAccessor23.a(objectArray7).f(objectArray8);
            objectArray11[0] = string;
            ClientAccessor23.a(objectArray6).j(objectArray11);
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l6;
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l6;
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l3;
            Object[] objectArray15 = new Object[5];
            objectArray15[4] = l7;
            objectArray15[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
            objectArray15[2] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray13).h(objectArray14) / 2.0;
            objectArray15[1] = this.c + 6.0 * a;
            objectArray15[0] = "-";
            ClientAccessor23.a(objectArray12).j(objectArray15);
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l6;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l6;
            Object[] objectArray18 = new Object[2];
            objectArray18[1] = "+";
            objectArray18[0] = l4;
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l6;
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l3;
            Object[] objectArray21 = new Object[5];
            objectArray21[4] = l7;
            objectArray21[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
            objectArray21[2] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray19).h(objectArray20) / 2.0;
            objectArray21[1] = this.c + this.e - 6.0 * a - ClientAccessor23.a(objectArray17).f(objectArray18);
            objectArray21[0] = "+";
            ClientAccessor23.a(objectArray16).j(objectArray21);
            Object[] objectArray22 = new Object[9];
            objectArray22[8] = this.g;
            objectArray22[7] = this.h;
            objectArray22[6] = this.h;
            objectArray22[5] = this.g;
            objectArray22[4] = a * 2.0;
            objectArray22[3] = this.e - 26.0 * a;
            objectArray22[2] = l8;
            objectArray22[1] = this.d + this.f * 0.75 - a;
            objectArray22[0] = this.c + 13.0 * a;
            FloatState5.h(objectArray22);
            Object[] objectArray23 = new Object[5];
            objectArray23[4] = this.g;
            objectArray23[3] = a * 2.0;
            objectArray23[2] = this.d + this.f * 0.75 - a;
            objectArray23[1] = this.c + 12.0 * a;
            objectArray23[0] = l9;
            FloatState5.p(objectArray23);
            CallSite callSite = ZkmStringPool.a("r", (long)-4302880648032951184L, (long)l);
            Object[] objectArray24 = new Object[5];
            objectArray24[4] = this.h;
            objectArray24[3] = a * 2.0;
            objectArray24[2] = this.d + this.f * 0.75 - a;
            objectArray24[1] = this.c + 12.0 * a + (this.e - 26.0 * a);
            objectArray24[0] = l9;
            FloatState5.p(objectArray24);
            StringState9 stringState9 = new StringState9(new IntState5((int)(255.0 * this.a(new Object[0])), 255, 255), 1.0f, l10, 1.0f);
            CallSite callSite2 = callSite;
            
            (new Object[1])[0] = l5;
            stringState9.b.a((Object[])new Object[1]).g = true;
            Object[] objectArray25 = new Object[5];
            objectArray25[4] = stringState9;
            objectArray25[3] = a * 4.0;
            objectArray25[2] = this.d + this.f * 0.75 - a * 2.0;
            objectArray25[1] = this.c + 10.0 * a + (this.e - 26.0 * a) * this.a(new Object[0]);
            objectArray25[0] = l9;
            FloatState5.p(objectArray25);
            if (callSite2 != null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-4064593359709850333L, (long)l) == false ? 1 : 0) != 0, (long)-4145647488540424970L, (long)l);
            }
        }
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
        block33: {
            long l;
            int n;
            double d;
            double d2;
            block34: {
                long l2;
                long l3;
                long l4;
                block35: {
                    long l5;
                    long l6;
                    long l7;
                    long l8;
                    block36: {
                        l4 = (Long)objectArray[0];
                        d2 = (Double)objectArray[1];
                        d = (Double)objectArray[2];
                        n = (Integer)objectArray[3];
                        long l9 = l4;
                        l8 = l9 ^ 0x5A23E13CD900L;
                        l3 = l9 ^ 0x2FC5E9506FB5L;
                        l7 = l9 ^ 0x1674425925E5L;
                        l6 = l9 ^ 0xC8038A87738L;
                        long l10 = l9 ^ 0x447C1AC3C02EL;
                        l = l9 ^ 0L;
                        l5 = l9 ^ 0xA50F3135687L;
                        l2 = l9 ^ 0x7C63FC34CE57L;
                        CallSite callSite = ZkmStringPool.a("r", (long)1640167262176425722L, (long)l4);
                        
                        Object[] objectArray2 = new Object[7];
                        objectArray2[6] = this.f;
                        objectArray2[5] = this.e;
                        objectArray2[4] = l3;
                        objectArray2[3] = this.d;
                        objectArray2[2] = this.c;
                        objectArray2[1] = d;
                        objectArray2[0] = d2;
                        bl = GuiElement35.d(objectArray2);
                        if (callSite == null) break block33;
                    
                        {
                            if (!bl) break block34;
                            if (n != 0) break block35;
                        }
                        Object[] objectArray3 = new Object[7];
                        objectArray3[6] = a * 8.0;
                        objectArray3[5] = this.e - 24.0 * a;
                        objectArray3[4] = l3;
                        objectArray3[3] = this.d + this.f * 0.75 - a * 4.0;
                        objectArray3[2] = this.c + 12.0 * a;
                        objectArray3[1] = d;
                        objectArray3[0] = d2;
                        boolean bl2 = GuiElement35.d(objectArray3);
                        if (bl2) {
                            double d3 = d2 - (this.c + 12.0 * a);
                            double d4 = d3 / (this.e - 24.0 * a);
                            Object[] objectArray4 = new Object[3];
                            objectArray4[2] = this.b(new Object[0]);
                            objectArray4[1] = d4;
                            objectArray4[0] = l10;
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = Mth.clamp((double)LongState15.a(objectArray4), (double)0.0, (double)1.0);
                            objectArray5[0] = l7;
                            this.b(objectArray5);
                            return true;
                        }
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l5;
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l8;
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = l5;
                        Object[] objectArray9 = new Object[2];
                        objectArray9[1] = "-";
                        objectArray9[0] = l6;
                        Object[] objectArray10 = new Object[1];
                        objectArray10[0] = l5;
                        Object[] objectArray11 = new Object[1];
                        objectArray11[0] = l8;
                        Object[] objectArray12 = new Object[7];
                        objectArray12[6] = ClientAccessor23.a(objectArray10).h(objectArray11) + 2.0 * a;
                        objectArray12[5] = ClientAccessor23.a(objectArray8).f(objectArray9) + 2.0 * a;
                        objectArray12[4] = l3;
                        objectArray12[3] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray6).h(objectArray7) / 2.0 - a;
                        objectArray12[2] = this.c + 5.0 * a;
                        objectArray12[1] = d;
                        objectArray12[0] = d2;
                        
                        
                        if (!GuiElement35.d(objectArray12)) break block36;
                    
                        Object[] objectArray13 = new Object[2];
                        objectArray13[1] = Mth.clamp((double)(this.a(new Object[0]) - this.b(new Object[0])), (double)0.0, (double)1.0);
                        objectArray13[0] = l7;
                        this.b(objectArray13);
                        GuiElement35.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                        return true;
                    
                    }
                    Object[] objectArray14 = new Object[1];
                    objectArray14[0] = l5;
                    Object[] objectArray15 = new Object[2];
                    objectArray15[1] = "+";
                    objectArray15[0] = l6;
                    Object[] objectArray16 = new Object[1];
                    objectArray16[0] = l5;
                    Object[] objectArray17 = new Object[1];
                    objectArray17[0] = l8;
                    Object[] objectArray18 = new Object[1];
                    objectArray18[0] = l5;
                    Object[] objectArray19 = new Object[2];
                    objectArray19[1] = "+";
                    objectArray19[0] = l6;
                    Object[] objectArray20 = new Object[1];
                    objectArray20[0] = l5;
                    Object[] objectArray21 = new Object[1];
                    objectArray21[0] = l8;
                    Object[] objectArray22 = new Object[7];
                    objectArray22[6] = ClientAccessor23.a(objectArray20).h(objectArray21) + 2.0 * a;
                    objectArray22[5] = ClientAccessor23.a(objectArray18).f(objectArray19) + 2.0 * a;
                    objectArray22[4] = l3;
                    objectArray22[3] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray16).h(objectArray17) / 2.0 - a;
                    objectArray22[2] = this.c + this.e - 7.0 * a - ClientAccessor23.a(objectArray14).f(objectArray15);
                    objectArray22[1] = d;
                    objectArray22[0] = d2;
                    
                    
                    if (!GuiElement35.d(objectArray22)) break block34;
                
                    Object[] objectArray23 = new Object[2];
                    objectArray23[1] = Mth.clamp((double)(this.a(new Object[0]) + this.b(new Object[0])), (double)0.0, (double)1.0);
                    objectArray23[0] = l7;
                    this.b(objectArray23);
                    GuiElement35.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    return true;
                
                }
                
                
                if (n != 1) break block34;
            
            
                {
                    Object[] objectArray24 = new Object[7];
                    objectArray24[6] = a * 8.0;
                    objectArray24[5] = this.e - 24.0 * a;
                    objectArray24[4] = l3;
                    objectArray24[3] = this.d + this.f * 0.75 - a * 4.0;
                    objectArray24[2] = this.c + 12.0 * a;
                    objectArray24[1] = d;
                    objectArray24[0] = d2;
                    boolean bl3 = GuiElement35.d(objectArray24);
                    if (!bl3) break block34;
                }
                Object[] objectArray25 = new Object[1];
                objectArray25[0] = l2;
                this.c(objectArray25);
                return true;
            }
            Object[] objectArray26 = new Object[4];
            objectArray26[3] = n;
            objectArray26[2] = d;
            objectArray26[1] = d2;
            objectArray26[0] = l;
            bl = super.a(objectArray26);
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
                long l5 = l3 ^ 0xEA662C8957EL;
                long l6 = l3 ^ 0x5CAE3A5270B5L;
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
                    bl = GuiElement35.d(objectArray2);
                }
                if (bl) {
                    double d5 = d4 - (this.c + 12.0 * a);
                    double d6 = d5 / (this.e - 24.0 * a);
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = this.b(new Object[0]);
                    objectArray3[1] = d6;
                    objectArray3[0] = l6;
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = Mth.clamp((double)LongState15.a(objectArray3), (double)0.0, (double)1.0);
                    objectArray4[0] = l5;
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

    public abstract double a(Object[] var1);

    public abstract double b(Object[] var1);

    public abstract void c(Object[] var1);
}

