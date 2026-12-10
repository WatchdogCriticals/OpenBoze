/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui;

import dev.boze.api.option.Option;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.systems.modules.client.Gui;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.StringState9;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class GuiHelper5
extends GuiHelper4 {
    public final Option i;
    public StringState9 j = null;
    public LongState16 k = new LongState16();

    public GuiHelper5(Option option, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(option.name, guiHelper4, d, d2, d3, d4);
        this.i = option;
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
        block14: {
            var2_2 = (Long)var1_1[0];
            var5_3 = (GuiGraphicsExtractor)var1_1[1];
            var6_4 = (Integer)var1_1[2];
            var4_5 = (Integer)var1_1[3];
            var7_6 = ((Float)var1_1[4]).floatValue();
            v0 = var2_2;
            var8_7 = v0 ^ 118682146462757L;
            var10_8 = v0 ^ 120682612934236L;
            var12_9 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)var2_2);
            
            v1 = new Object[7];
            v1[6] = this.g;
            v1[5] = this.f;
            v1[4] = var8_7;
            v1[3] = this.e;
            v1[2] = this.d;
            v1[1] = (double)var4_5;
            v1[0] = (double)var6_4;
            v2 = GuiHelper5.f(v1);
        
            {
                if (v2) break block14;
            }
            this.k.a(new Object[0]);
            return;
        }
        
        
        if (Gui.x.aF.a(new Object[0]) != 0) {
        }
        ** GOTO lbl61
    
        v7 = new Object[2];
        v7[1] = (double)Gui.x.aF.a(new Object[0]).intValue() * 1000.0;
        v7[0] = var10_8;
        v8 = this.k.a(v7);
    
        
        if (v8 == false) return;
lbl61:
        // 2 sources

        v10 = new Object[3];
        v10[2] = this.d + this.f;
        v10[1] = this.d;
        v10[0] = this.i.description;
        ClickGuiScreen.j.g(v10);
        return;
    
    }
}

