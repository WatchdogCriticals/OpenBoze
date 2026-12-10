/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.client.Gui;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.StringState9;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class GuiHelper3
extends GuiHelper4 {
    public final OptionBase i;
    public StringState9 j = null;
    public LongState16 k = new LongState16();
    private static int[] l;

    public GuiHelper3(OptionBase optionBase, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(optionBase.a, guiHelper4, d, d2, d3, d4);
        this.i = optionBase;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] var1_1) {
        block20: {
            var4_2 = (Long)var1_1[0];
            var2_3 = (GuiGraphicsExtractor)var1_1[1];
            var7_4 = (Integer)var1_1[2];
            var3_5 = (Integer)var1_1[3];
            var6_6 = ((Float)var1_1[4]).floatValue();
            v0 = var4_2;
            var8_7 = v0 ^ 118682146462757L;
            var10_8 = v0 ^ 120682612934236L;
            var12_9 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)var4_2);
            
            v1 = new Object[7];
            v1[6] = this.g;
            v1[5] = this.f;
            v1[4] = var8_7;
            v1[3] = this.e;
            v1[2] = this.d;
            v1[1] = (double)var3_5;
            v1[0] = (double)var7_4;
            v2 = GuiHelper3.f(v1);
        
            {
                if (v2) break block20;
            }
            this.k.a(new Object[0]);
            return;
        }
        
        
        if (Gui.x.aF.a(new Object[0]) != 0) {
        }
        ** GOTO lbl-1000
    
        v7 = new Object[2];
        v7[1] = (double)Gui.x.aF.a(new Object[0]).intValue() * 1000.0;
        v7[0] = var10_8;
        v8 = this.k.a(v7);
    
        
        if (v8 == false) return;
    
lbl-1000:
        // 2 sources

        {
            v13 = ClickGuiScreen.j;
            v14 = this.i.b;
            v15 = this.d - (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)var4_2) * GuiHelper3.a;
            v16 = this.i.g == null ? GuiHelper3.a * 3.0 : GuiHelper3.a * 3.0 * 2.0;
        }
        v17 = new Object[3];
        v17[2] = this.d + this.f + (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)var4_2) * GuiHelper3.a;
        v17[1] = v15 - v16;
        v17[0] = v14;
        v13.g(v17);
        this.i.c = true;
    }

    public static void a(int[] nArray) {
        l = nArray;
    }

    public static int[] a() {
        return l;
    }

    static {
        long l = 0x5ACC765DFA3BL ^ 0x3E6CF5CBCED5L;
        if (ZkmStringPool.a("r", (long)3603437223234151825L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)new int[2], (long)3671895151876791891L, (long)l);
        }
    }
}

