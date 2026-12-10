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

import dev.boze.api.option.PageOption;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper5;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.SettingElement10;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState10;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SettingElement15
extends GuiHelper5
implements MinecraftAccessor {
    public final PageOption m;

    public SettingElement15(PageOption pageOption, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(pageOption, guiHelper4, d, d2, d3, d4);
        this.m = pageOption;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        long l4;
        block8: {
            long l5;
            long l6;
            long l7;
            block9: {
                l4 = (Long)objectArray[0];
                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                int n = (Integer)objectArray[2];
                int n2 = (Integer)objectArray[3];
                float f = ((Float)objectArray[4]).floatValue();
                long l8 = l4;
                l7 = l8 ^ 0x78A65755D918L;
                l3 = l8 ^ 0x162A829FA522L;
                long l9 = l8 ^ 0x7AA03220802L;
                l2 = l8 ^ 0x65940391D5FFL;
                l6 = l8 ^ 0x28D5457A569FL;
                l5 = l8 ^ 0x67DB84E8A30EL;
                long l10 = l8 ^ 0L;
                l = l8 ^ 0xFAE3E5EFDD0L;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l4);
                this.g = SettingElement15.a(objectArray2);
                CallSite callSite = ZkmStringPool.a("r", (long)1645763996055601478L, (long)l4);
                Object[] objectArray3 = new Object[5];
                objectArray3[4] = Float.valueOf(f);
                objectArray3[3] = n2;
                objectArray3[2] = n;
                objectArray3[1] = guiGraphicsExtractor;
                objectArray3[0] = l10;
                super.a(objectArray3);
                this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l4);
                Object[] objectArray4 = new Object[6];
                objectArray4[5] = this.j;
                objectArray4[4] = this.g;
                objectArray4[3] = this.f;
                objectArray4[2] = this.e;
                objectArray4[1] = l9;
                objectArray4[0] = this.d;
                FloatState5.g(objectArray4);
                GuiHelper4 guiHelper4 = this.c;
                
                if (callSite == null) break block8;
                if (!(guiHelper4 instanceof SettingElement10)) break block9;
            
                SettingElement10 settingElement10 = (SettingElement10)guiHelper4;
                
                
                if (settingElement10.p != this.m) break block9;
            
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l6;
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l6;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l7;
                Object[] objectArray8 = new Object[5];
                objectArray8[4] = l5;
                objectArray8[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l4);
                objectArray8[2] = this.e + this.g / 2.0 - ClientAccessor23.a(objectArray6).h(objectArray7) / 2.0;
                objectArray8[1] = this.d + 6.0 * a;
                objectArray8[0] = "Back";
                ClientAccessor23.a(objectArray5).j(objectArray8);
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l;
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = l3;
                Object[] objectArray11 = new Object[4];
                objectArray11[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l4);
                objectArray11[2] = l2;
                objectArray11[1] = this.e + this.g * 0.5 - LongState10.a(objectArray10) * 0.5;
                objectArray11[0] = this.d + this.f - a * 6.0 - GuiIcon.EXPAND_LESS.a(objectArray9);
                GuiIcon.EXPAND_LESS.a(objectArray11);
                return;
            
            }
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l6;
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l6;
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l7;
            Object[] objectArray15 = new Object[5];
            objectArray15[4] = l5;
            objectArray15[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l4);
            objectArray15[2] = this.e + this.g / 2.0 - ClientAccessor23.a(objectArray13).h(objectArray14) / 2.0;
            objectArray15[1] = this.d + 6.0 * a;
            objectArray15[0] = this.b;
            ClientAccessor23.a(objectArray12).j(objectArray15);
        }
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l3;
        Object[] objectArray18 = new Object[4];
        objectArray18[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l4);
        objectArray18[2] = l2;
        objectArray18[1] = this.e + this.g * 0.5 - LongState10.a(objectArray17) * 0.5;
        objectArray18[0] = this.d + this.f - a * 6.0 - GuiIcon.VIEW_LIST.a(objectArray16);
        GuiIcon.VIEW_LIST.a(objectArray18);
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
        block17: {
            block18: {
                SettingElement10 settingElement10;
                boolean bl;
                d2 = (Double)objectArray[0];
                d = (Double)objectArray[1];
                long l2 = (Long)objectArray[2];
                n = (Integer)objectArray[3];
                long l3 = l2;
                long l4 = l3 ^ 0x7AF7606A4840L;
                l = l3 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)194776995417134371L, (long)l2);
                
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = this.g;
                objectArray2[5] = this.f;
                objectArray2[4] = l4;
                objectArray2[3] = this.e;
                objectArray2[2] = this.d;
                objectArray2[1] = d;
                objectArray2[0] = d2;
                bl = SettingElement15.f(objectArray2);
            
                {
                    if (!bl) break block17;
                    if (n != 0) break block17;
                }
                SettingElement15.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                GuiHelper4 guiHelper4 = this.c;
                
                if (!(guiHelper4 instanceof SettingElement10)) return true;
            
                SettingElement10 settingElement102 = (SettingElement10)guiHelper4;
                
                settingElement10 = settingElement102;
            
                {
                    if (settingElement10.p != this.m) break block18;
                }
                settingElement102.p = null;
                return true;
            }
            settingElement102.p = this.m;
            return true;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = n;
        objectArray3[2] = l;
        objectArray3[1] = d;
        objectArray3[0] = d2;
        return super.a(objectArray3);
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

