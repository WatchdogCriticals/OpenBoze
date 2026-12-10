/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent12;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class GuiElement6
extends ClientComponent12 {
    private static final Map k = new HashMap(13);

    public GuiElement6(String string, double d, double d2, double d3, double d4) {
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
        long l3 = l2 ^ 0x7DF943FC7E80L;
        long l4 = l2 ^ 0x79F615599283L;
        long l5 = l2 ^ 0x28934EE79C4L;
        long l6 = l2 ^ 0x7C324A965E9FL;
        float[] fArray = this.a(new Object[0]);
        StringState9 stringState9 = new StringState9(new IntState5((int)(255.0f * fArray[0]), 0, 255), 1.0f, l5, 1.0f);
        (new Object[1])[0] = l3;
        stringState9.b.a((Object[])new Object[1]).g = true;
        StringState9 stringState92 = new StringState9(new IntState5((int)(255.0f * fArray[0]), 255, 255), 1.0f, l5, 1.0f);
        (new Object[1])[0] = l3;
        stringState92.b.a((Object[])new Object[1]).g = true;
        StringState9 stringState93 = new StringState9(new IntState5((int)(255.0f * fArray[0]), 255, 0), 1.0f, l5, 1.0f);
        (new Object[1])[0] = l3;
        stringState93.b.a((Object[])new Object[1]).g = true;
        StringState9 stringState94 = new StringState9(new IntState5((int)(255.0f * fArray[0]), 0, 0), 1.0f, l5, 1.0f);
        (new Object[1])[0] = l3;
        stringState94.b.a((Object[])new Object[1]).g = true;
        Object[] objectArray2 = new Object[9];
        objectArray2[8] = stringState94;
        objectArray2[7] = stringState93;
        objectArray2[6] = stringState92;
        objectArray2[5] = stringState9;
        objectArray2[4] = this.f - a * 2.0;
        objectArray2[3] = this.e - a * 2.0;
        objectArray2[2] = l4;
        objectArray2[1] = this.d + a;
        objectArray2[0] = this.c + a;
        FloatState5.h(objectArray2);
        StringState9 stringState95 = new StringState9(new IntState5(255 - (int)(255.0f * fArray[0]), 255 - (int)(255.0f * fArray[1]), 255 - (int)(255.0f * fArray[2])), 1.0f, l5, 1.0f);
        (new Object[1])[0] = l3;
        stringState95.b.a((Object[])new Object[1]).g = true;
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = stringState95;
        objectArray3[3] = a * 2.0;
        objectArray3[2] = this.d + (double)(1.0f - fArray[2]) * (this.f - a * 2.0);
        objectArray3[1] = this.c + (double)fArray[1] * (this.e - a * 2.0);
        objectArray3[0] = l6;
        FloatState5.p(objectArray3);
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
        var2_2 = (Long)var1_1[0];
        var4_3 = (Double)var1_1[1];
        var6_4 = (Double)var1_1[2];
        var8_5 = (Integer)var1_1[3];
        v0 = var2_2;
        var9_6 = v0 ^ 52527069425589L;
        var11_7 = v0 ^ 41199037248464L;
        var13_8 = ZkmStringPool.a("r", (long)1640167262176425722L, (long)var2_2);
        
        v1 = new Object[7];
        v1[6] = this.f - GuiElement6.a * 2.0;
        v1[5] = this.e - GuiElement6.a * 2.0;
        v1[4] = var9_6;
        v1[3] = this.d + GuiElement6.a;
        v1[2] = this.c + GuiElement6.a;
        v1[1] = var6_4;
        v1[0] = var4_3;
        v2 = GuiElement6.d(v1);
    
        {
            if (v2 == false) return false;
            if (var8_5 != 0) ** GOTO lbl54
        }
        var14_9 = var4_3 - (this.c + GuiElement6.a);
        var16_10 = var6_4 - (this.d + GuiElement6.a);
        var18_11 = var14_9 / (this.e - GuiElement6.a * 2.0);
        var20_12 = var16_10 / (this.f - GuiElement6.a * 2.0);
        
        v6 = new Object[4];
        v6[3] = Float.valueOf(1.0f - (float)var20_12);
        v6[2] = Float.valueOf((float)var18_11);
        v6[1] = var11_7;
        v6[0] = Float.valueOf(this.a(new Object[0])[0]);
        this.b(v6);
        return true;
lbl54:
        // 1 sources

        v7 = var8_5;
    
        
        
        if (v7 != 1) return true;
    
        v10 = new Object[4];
        v10[3] = Float.valueOf(1.0f);
        v10[2] = Float.valueOf(1.0f);
        v10[1] = var11_7;
        v10[0] = Float.valueOf(this.a(new Object[0])[0]);
        this.b(v10);
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] var1_1) {
        var7_2 = (Long)var1_1[0];
        var9_3 = (Double)var1_1[1];
        var11_4 = (Double)var1_1[2];
        var6_5 = (Integer)var1_1[3];
        var2_6 = (Double)var1_1[4];
        var4_7 = (Double)var1_1[5];
        v0 = var7_2;
        var13_8 = v0 ^ 60575308701486L;
        var15_9 = v0 ^ 67801518392139L;
        var17_10 = ZkmStringPool.a("r", (long)-6460391960932678047L, (long)var7_2);
        
        v1 = new Object[7];
        v1[6] = this.f - GuiElement6.a * 2.0;
        v1[5] = this.e - GuiElement6.a * 2.0;
        v1[4] = var13_8;
        v1[3] = this.d + GuiElement6.a;
        v1[2] = this.c + GuiElement6.a;
        v1[1] = var11_4;
        v1[0] = var9_3;
        v2 = GuiElement6.d(v1);
    
        {
            if (v2 == false) return false;
            if (var6_5 != 0) ** GOTO lbl56
        }
        var18_11 = var9_3 - (this.c + GuiElement6.a);
        var20_12 = var11_4 - (this.d + GuiElement6.a);
        var22_13 = var18_11 / (this.e - GuiElement6.a * 2.0);
        var24_14 = var20_12 / (this.f - GuiElement6.a * 2.0);
        
        v6 = new Object[4];
        v6[3] = Float.valueOf(1.0f - (float)var24_14);
        v6[2] = Float.valueOf((float)var22_13);
        v6[1] = var15_9;
        v6[0] = Float.valueOf(this.a(new Object[0])[0]);
        this.b(v6);
        return true;
lbl56:
        // 1 sources

        v7 = var6_5;
    
        
        
        if (v7 != 1) return true;
    
        v10 = new Object[4];
        v10[3] = Float.valueOf(1.0f);
        v10[2] = Float.valueOf(1.0f);
        v10[1] = var15_9;
        v10[0] = Float.valueOf(this.a(new Object[0])[0]);
        this.b(v10);
        return true;
    
    }

    public abstract float[] a(Object[] var1);

    public abstract void b(Object[] var1);
}

