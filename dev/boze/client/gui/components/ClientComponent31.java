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
import dev.boze.client.gui.GuiHelper3;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.SettingElement8;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState10;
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
public class ClientComponent31
extends GuiHelper3
implements MinecraftAccessor {
    public final ValueSetting7 m;
    private static final Map p = new HashMap(13);

    public ClientComponent31(ValueSetting7 valueSetting7, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(valueSetting7, guiHelper4, d, d2, d3, d4);
        this.m = valueSetting7;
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
        block43: {
            block42: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (GuiGraphicsExtractor)var1_1[1];
                var6_4 = (Integer)var1_1[2];
                var7_5 = (Integer)var1_1[3];
                var5_6 = ((Float)var1_1[4]).floatValue();
                v0 = var2_2;
                var8_7 = v0 ^ 132655825148184L;
                var10_8 = v0 ^ 24371835938082L;
                var12_9 = v0 ^ 118682146462757L;
                var14_10 = v0 ^ 8426778396674L;
                var16_11 = v0 ^ 111686389454335L;
                var18_12 = v0 ^ 62828401087593L;
                var20_13 = v0 ^ 44896458790559L;
                var22_14 = v0 ^ 114192525337358L;
                var24_15 = v0 ^ 120682612934236L;
                var26_16 = v0 ^ 17241045138896L;
                var28_17 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)var2_2);
                
                v1 = this;
            
                {
                    v7 = new Object[1];
                    v7[0] = var18_12;
                    if (!v1.m.d(v7)) ** GOTO lbl219
                    v8 = new Object[1];
                    v8[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var2_2);
                    this.g = ClientComponent31.a(v8);
                    v9 = new Object[7];
                    v9[6] = this.g;
                    v9[5] = this.f;
                    v9[4] = var12_9;
                    v9[3] = this.e;
                    v9[2] = this.d;
                    v9[1] = (double)var7_5;
                    v9[0] = (double)var6_4;
                    if (ClientComponent31.f(v9)) break block42;
                }
                this.k.a(new Object[0]);
                break block43;
            }
            
            
            if (ZkmStringPool.a("r", (Object)new Object[0], (long)1588376646226380554L, (long)var2_2) == false) ** GOTO lbl-1000
        
        
            {
                v13 = this;
            }
            v14 = new Object[2];
            v14[1] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1588376646226380554L, (long)var2_2) * 1000.0;
            v14[0] = var24_15;
            
            if (!v13.k.a(v14)) break block43;
        
lbl-1000:
            // 2 sources

            {
                v18 = ClickGuiScreen.j;
                v19 = ((SettingElement8)this.c).w == this.m ? "Go back to all settings" : this.i.b;
            }
            
            v20 = this.d;
            v21 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)var2_2) * ClientComponent31.a;
        
            {
                v24 = v20 - v21;
                v25 = this.i.g == null ? ClientComponent31.a * 3.0 : ClientComponent31.a * 3.0 * 2.0;
            }
            v26 = new Object[3];
            v26[2] = this.d + this.f + (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)var2_2) * ClientComponent31.a;
            v26[1] = v24 - v25;
            v26[0] = v19;
            v18.g(v26);
            this.i.c = true;
        }
        
        this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var2_2);
        v27 = new Object[6];
        v27[5] = this.j;
        v27[4] = this.g;
        v27[3] = this.f;
        v27[2] = this.e;
        v27[1] = var14_10;
        v27[0] = this.d;
        FloatState5.g(v27);
        v28 = this.c;
    
        
        if (((SettingElement8)v28).w == this.m) {
            v30 = new Object[1];
            v30[0] = var20_13;
            v31 = new Object[1];
            v31[0] = var20_13;
            v32 = new Object[1];
            v32[0] = var8_7;
            v33 = new Object[5];
            v33[4] = var22_14;
            v33[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
            v33[2] = this.e + this.g / 2.0 - ClientAccessor23.a(v31).h(v32) / 2.0;
            v33[1] = this.d + 6.0 * ClientComponent31.a;
            v33[0] = "Back";
            ClientAccessor23.a(v30).j(v33);
            v34 = new Object[1];
            v34[0] = var26_16;
            v35 = new Object[1];
            v35[0] = var10_8;
            v36 = new Object[4];
            v36[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
            v36[2] = var16_11;
            v36[1] = this.e + this.g * 0.5 - LongState10.a(v35) * 0.5;
            v36[0] = this.d + this.f - ClientComponent31.a * 6.0 - GuiIcon.EXPAND_LESS.a(v34);
            GuiIcon.EXPAND_LESS.a(v36);
            return;
        }
    
        v39 = new Object[1];
        v39[0] = var20_13;
        v40 = new Object[1];
        v40[0] = var20_13;
        v41 = new Object[1];
        v41[0] = var8_7;
        v42 = new Object[5];
        v42[4] = var22_14;
        v42[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
        v42[2] = this.e + this.g / 2.0 - ClientAccessor23.a(v40).h(v41) / 2.0;
        v42[1] = this.d + 6.0 * ClientComponent31.a;
        v42[0] = this.b;
        ClientAccessor23.a(v39).j(v42);
        v43 = new Object[1];
        v43[0] = var26_16;
        v44 = new Object[1];
        v44[0] = var10_8;
        v45 = new Object[4];
        v45[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
        v45[2] = var16_11;
        v45[1] = this.e + this.g * 0.5 - LongState10.a(v44) * 0.5;
        v45[0] = this.d + this.f - ClientComponent31.a * 6.0 - GuiIcon.VIEW_LIST.a(v43);
        GuiIcon.VIEW_LIST.a(v45);
        
        return;
lbl219:
        // 1 sources

        v46 = this;
    
        v46.g = 0.0;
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
        block37: {
            boolean bl;
            boolean bl2;
            d2 = (Double)objectArray[0];
            d = (Double)objectArray[1];
            long l2 = (Long)objectArray[2];
            n = (Integer)objectArray[3];
            long l3 = l2;
            long l4 = l3 ^ 0x7AF7606A4840L;
            long l5 = l3 ^ 0x309880A020C9L;
            long l6 = l3 ^ 0x2823D7C3400CL;
            l = l3 ^ 0L;
            CallSite callSite = ZkmStringPool.a("r", (long)194776995417134371L, (long)l2);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l6;
            bl2 = this.m.d(objectArray2);
        
            {
                if (!bl2) break block37;
                Object[] objectArray3 = new Object[7];
                objectArray3[6] = this.g;
                objectArray3[5] = this.f;
                objectArray3[4] = l4;
                objectArray3[3] = this.e;
                objectArray3[2] = this.d;
                objectArray3[1] = d;
                objectArray3[0] = d2;
                bl = ClientComponent31.f(objectArray3);
            }
            if (!bl) break block37;
            if (n == 0) {
                ClientComponent31.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                if (((SettingElement8)this.c).w == this.m) {
                    ((SettingElement8)this.c).w.c(new Object[]{false});
                    ((SettingElement8)this.c).w = null;
                    return true;
                }
                ((SettingElement8)this.c).w = this.m;
                ((SettingElement8)this.c).w.c(new Object[]{true});
                return true;
            }
            
            
            if (n != 1) break block37;
        
        
            {
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l5;
                if (!this.m.b(objectArray4)) break block37;
                return true;
            }
        }
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = n;
        objectArray5[2] = l;
        objectArray5[1] = d;
        objectArray5[0] = d2;
        return super.a(objectArray5);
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

