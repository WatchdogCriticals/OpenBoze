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
public abstract class GuiElement2
extends ClientComponent12 {
    private static final Map k = new HashMap(13);

    public GuiElement2(String string, double d, double d2, double d3, double d4) {
        super(string, d, d2, d3, d4);
    }

    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        ((Integer)objectArray[3]).intValue();
        float f = ((Float)objectArray[4]).floatValue();
        long l2 = l;
        long l3 = l2 ^ 0x49959C6B0B8AL;
        long l4 = l2 ^ 0x5604F98B5F4AL;
        long l5 = l2 ^ 0x1F3645FFA5B2L;
        long l6 = l2 ^ 0x5F03573E3D24L;
        long l7 = l2 ^ 0x19E68E44840DL;
        long l8 = l2 ^ 0x56E84FD6719CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l7;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l7;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = l8;
        objectArray5[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray5[2] = this.d + this.f * 0.33 - ClientAccessor23.a(objectArray3).h(objectArray4) / 2.0;
        objectArray5[1] = this.c + 6.0 * a;
        objectArray5[0] = this.b;
        ClientAccessor23.a(objectArray2).j(objectArray5);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l7;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l7;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = String.valueOf(this.a(new Object[0]));
        objectArray8[0] = l5;
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l7;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l3;
        Object[] objectArray11 = new Object[5];
        objectArray11[4] = l8;
        objectArray11[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray11[2] = this.d + this.f * 0.25 - ClientAccessor23.a(objectArray9).h(objectArray10) / 2.0;
        objectArray11[1] = this.c + this.e - 6.0 * a - ClientAccessor23.a(objectArray7).f(objectArray8);
        objectArray11[0] = String.valueOf(this.a(new Object[0]));
        ClientAccessor23.a(objectArray6).j(objectArray11);
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l7;
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l7;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l3;
        Object[] objectArray15 = new Object[5];
        objectArray15[4] = l8;
        objectArray15[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray15[2] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray13).h(objectArray14) / 2.0;
        objectArray15[1] = this.c + 6.0 * a;
        objectArray15[0] = "-";
        ClientAccessor23.a(objectArray12).j(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l7;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l7;
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = "+";
        objectArray18[0] = l5;
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l7;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l3;
        Object[] objectArray21 = new Object[5];
        objectArray21[4] = l8;
        objectArray21[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray21[2] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray19).h(objectArray20) / 2.0;
        objectArray21[1] = this.c + this.e - 6.0 * a - ClientAccessor23.a(objectArray17).f(objectArray18);
        objectArray21[0] = "+";
        ClientAccessor23.a(objectArray16).j(objectArray21);
        Object[] objectArray22 = new Object[8];
        objectArray22[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4128159747773466618L, (long)l);
        objectArray22[6] = l4;
        objectArray22[5] = a;
        objectArray22[4] = 15;
        objectArray22[3] = a * 2.0;
        objectArray22[2] = this.e - 24.0 * a;
        objectArray22[1] = this.d + this.f * 0.75 - a;
        objectArray22[0] = this.c + 12.0 * a;
        FloatState5.n(objectArray22);
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l6;
        Object[] objectArray24 = new Object[8];
        objectArray24[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4514700818758332461L, (long)l);
        objectArray24[6] = l4;
        objectArray24[5] = a;
        objectArray24[4] = 15;
        objectArray24[3] = a * 2.0;
        objectArray24[2] = (this.e - 24.0 * a) * Mth.clamp((double)((double)(this.a(new Object[0]) - this.b(new Object[0])) / (double)(this.c(objectArray23) - this.b(new Object[0]))), (double)0.0, (double)1.0);
        objectArray24[1] = this.d + this.f * 0.75 - a;
        objectArray24[0] = this.c + 12.0 * a;
        FloatState5.n(objectArray24);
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
                    int n2;
                    long l5;
                    long l6;
                    long l7;
                    long l8;
                    long l9;
                    block42: {
                        int n3;
                        l4 = (Long)objectArray[0];
                        d2 = (Double)objectArray[1];
                        d = (Double)objectArray[2];
                        n = (Integer)objectArray[3];
                        long l10 = l4;
                        l9 = l10 ^ 0x5A23E13CD900L;
                        l8 = l10 ^ 0x5FB965FBF6D8L;
                        l3 = l10 ^ 0x2FC5E9506FB5L;
                        l7 = l10 ^ 0xC8038A87738L;
                        l6 = l10 ^ 0x4CB52A69EFAEL;
                        l2 = l10 ^ 0x1EC0B68CA449L;
                        l = l10 ^ 0L;
                        l5 = l10 ^ 0xA50F3135687L;
                        CallSite callSite = ZkmStringPool.a("r", (long)1640167262176425722L, (long)l4);
                        
                        Object[] objectArray2 = new Object[7];
                        objectArray2[6] = this.f;
                        objectArray2[5] = this.e;
                        objectArray2[4] = l3;
                        objectArray2[3] = this.d;
                        objectArray2[2] = this.c;
                        objectArray2[1] = d;
                        objectArray2[0] = d2;
                        bl = GuiElement2.d(objectArray2);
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
                        if (GuiElement2.d(objectArray3)) {
                            double d3 = d2 - (this.c + 12.0 * a);
                            double d4 = d3 / (this.e - 24.0 * a);
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l6;
                            d4 *= (double)(this.c(objectArray4) - this.b(new Object[0]));
                            this.b(new Object[]{(int)(d4 += (double)this.b(new Object[0]))});
                            return true;
                        }
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l5;
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l9;
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l5;
                        Object[] objectArray8 = new Object[2];
                        objectArray8[1] = "-";
                        objectArray8[0] = l7;
                        Object[] objectArray9 = new Object[1];
                        objectArray9[0] = l5;
                        Object[] objectArray10 = new Object[1];
                        objectArray10[0] = l9;
                        Object[] objectArray11 = new Object[7];
                        objectArray11[6] = ClientAccessor23.a(objectArray9).h(objectArray10) + 2.0 * a;
                        objectArray11[5] = ClientAccessor23.a(objectArray7).f(objectArray8) + 2.0 * a;
                        objectArray11[4] = l3;
                        objectArray11[3] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray5).h(objectArray6) / 2.0 - a;
                        objectArray11[2] = this.c + 5.0 * a;
                        objectArray11[1] = d;
                        objectArray11[0] = d2;
                        
                        
                        if (!GuiElement2.d(objectArray11)) break block42;
                    
                    
                        {
                            Object[] objectArray12 = new Object[2];
                            objectArray12[1] = l8;
                            objectArray12[0] = 340;
                            n3 = ClientComponent112.a(objectArray12) ? 10 : 1;
                        }
                        Object[] objectArray13 = new Object[1];
                        objectArray13[0] = l6;
                        this.b(new Object[]{Mth.clamp((int)(this.a(new Object[0]) - n3), (int)this.b(new Object[0]), (int)this.c(objectArray13))});
                        GuiElement2.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                        return true;
                    }
                    Object[] objectArray14 = new Object[1];
                    objectArray14[0] = l5;
                    Object[] objectArray15 = new Object[2];
                    objectArray15[1] = "+";
                    objectArray15[0] = l7;
                    Object[] objectArray16 = new Object[1];
                    objectArray16[0] = l5;
                    Object[] objectArray17 = new Object[1];
                    objectArray17[0] = l9;
                    Object[] objectArray18 = new Object[1];
                    objectArray18[0] = l5;
                    Object[] objectArray19 = new Object[2];
                    objectArray19[1] = "+";
                    objectArray19[0] = l7;
                    Object[] objectArray20 = new Object[1];
                    objectArray20[0] = l5;
                    Object[] objectArray21 = new Object[1];
                    objectArray21[0] = l9;
                    Object[] objectArray22 = new Object[7];
                    objectArray22[6] = ClientAccessor23.a(objectArray20).h(objectArray21) + 2.0 * a;
                    objectArray22[5] = ClientAccessor23.a(objectArray18).f(objectArray19) + 2.0 * a;
                    objectArray22[4] = l3;
                    objectArray22[3] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray16).h(objectArray17) / 2.0 - a;
                    objectArray22[2] = this.c + this.e - 7.0 * a - ClientAccessor23.a(objectArray14).f(objectArray15);
                    objectArray22[1] = d;
                    objectArray22[0] = d2;
                    
                    
                    if (!GuiElement2.d(objectArray22)) break block40;
                
                
                    {
                        Object[] objectArray23 = new Object[2];
                        objectArray23[1] = l8;
                        objectArray23[0] = 340;
                        n2 = ClientComponent112.a(objectArray23) ? 10 : 1;
                    }
                    Object[] objectArray24 = new Object[1];
                    objectArray24[0] = l6;
                    this.b(new Object[]{Mth.clamp((int)(this.a(new Object[0]) + n2), (int)this.b(new Object[0]), (int)this.c(objectArray24))});
                    GuiElement2.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    return true;
                }
                
                
                if (n != 1) break block40;
            
            
                {
                    Object[] objectArray25 = new Object[7];
                    objectArray25[6] = a * 8.0;
                    objectArray25[5] = this.e - 24.0 * a;
                    objectArray25[4] = l3;
                    objectArray25[3] = this.d + this.f * 0.75 - a * 4.0;
                    objectArray25[2] = this.c + 12.0 * a;
                    objectArray25[1] = d;
                    objectArray25[0] = d2;
                    if (!GuiElement2.d(objectArray25)) break block40;
                }
                Object[] objectArray26 = new Object[1];
                objectArray26[0] = l2;
                this.c(objectArray26);
                return true;
            }
            Object[] objectArray27 = new Object[4];
            objectArray27[3] = n;
            objectArray27[2] = d;
            objectArray27[1] = d2;
            objectArray27[0] = l;
            bl = super.a(objectArray27);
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
        block8: {
            long l;
            double d;
            double d2;
            int n2;
            double d3;
            double d4;
            block9: {
                long l2 = (Long)objectArray[0];
                d4 = (Double)objectArray[1];
                d3 = (Double)objectArray[2];
                n2 = (Integer)objectArray[3];
                d2 = (Double)objectArray[4];
                d = (Double)objectArray[5];
                long l3 = l2;
                long l4 = l3 ^ 0x3717C9C1DF2EL;
                l = l3 ^ 0L;
                long l5 = l3 ^ 0x54670AF85F35L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6460391960932678047L, (long)l2);
                
                n = n2;
                if (callSite == null) break block8;
            
                {
                    if (n != 0) break block9;
                    Object[] objectArray2 = new Object[7];
                    objectArray2[6] = a * 8.0;
                    objectArray2[5] = this.e - 24.0 * a;
                    objectArray2[4] = l4;
                    objectArray2[3] = this.d + this.f * 0.75 - a * 4.0;
                    objectArray2[2] = this.c + 12.0 * a;
                    objectArray2[1] = d3;
                    objectArray2[0] = d4;
                    if (!GuiElement2.d(objectArray2)) break block9;
                }
                double d5 = d4 - (this.c + 12.0 * a);
                double d6 = d5 / (this.e - 24.0 * a);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l5;
                d6 *= (double)(this.c(objectArray3) - this.b(new Object[0]));
                this.b(new Object[]{(int)(d6 += (double)this.b(new Object[0]))});
                return true;
            }
            Object[] objectArray4 = new Object[6];
            objectArray4[5] = d;
            objectArray4[4] = d2;
            objectArray4[3] = n2;
            objectArray4[2] = d3;
            objectArray4[1] = d4;
            objectArray4[0] = l;
            n = super.b(objectArray4) ? 1 : 0;
        }
        return n != 0;
    }

    public abstract void b(Object[] var1);

    public abstract int a(Object[] var1);

    public abstract int b(Object[] var1);

    public abstract int c(Object[] var1);

    public abstract void c(Object[] var1);
}

