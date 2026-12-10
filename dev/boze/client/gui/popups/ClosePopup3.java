/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.sounds.SoundEvents
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AddCloseMode;
import dev.boze.client.enums.ConfigProfileMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.popups.AddPopup3;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.MigratedConfigSetting;
import dev.boze.client.systems.modules.client.Configs;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.MainProfileTaskHelper;
import dev.boze.client.utils.ModeModuleHelper;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;

public class ClosePopup3
extends AddPopup3 {
    private final MigratedConfigSetting r;
    private ArrayList s;
    private static final long t = 131413796721301L;
    private static final Map w = new HashMap(13);

    public ClosePopup3(MigratedConfigSetting migratedConfigSetting, long l) {
        long l2 = (l = t ^ l) ^ 0x6B780E9F21A2L;
        super(l2, migratedConfigSetting.a, AddCloseMode.AddClose, 0.1, 0.4);
        this.r = migratedConfigSetting;
        this.s = new ArrayList(MainProfileTaskHelper.a);
        this.s.remove("MAIN_PROFILE");
        this.s.sort(String.CASE_INSENSITIVE_ORDER);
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
        long l4 = l2 ^ 0x59CD6645D7BDL;
        long l5 = l2 ^ 0x5B6E57618F9AL;
        long l6 = l2 ^ 0x162F118A0CFAL;
        long l7 = l2 ^ 0x5921D018F96BL;
        long l8 = l2 ^ 0x2AF8B22D6053L;
        long l9 = l2 ^ 0x31546AAEA7B5L;
        String string = (String)this.s.get(n2);
        boolean bl = string.equals(this.r.b(new Object[0]));
        
        d5 = d6;
        d4 = d7;
        d3 = d8;
        d2 = d9;
        n = 15;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? GuiHelper4.a * 2.0 : 0.0;
    
        
        callSite = bl ? ZkmStringPool.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l) : ZkmStringPool.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
    
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = callSite;
        objectArray2[6] = l4;
        objectArray2[5] = d;
        objectArray2[4] = n;
        objectArray2[3] = d2;
        objectArray2[2] = d3;
        objectArray2[1] = d4;
        objectArray2[0] = d5;
        FloatState5.n(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l7;
        objectArray6[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray6[2] = d7 + d9 * 0.5 - ClientAccessor23.a(objectArray4).h(objectArray5) * 0.5;
        objectArray6[1] = d6 + GuiHelper4.a * 6.0;
        objectArray6[0] = string;
        ClientAccessor23.a(objectArray3).j(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l9;
        double d10 = d6 + d8 - GuiHelper4.a * 6.0 - GuiIcon.DELETE.a(objectArray7);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l8;
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray9[2] = l5;
        objectArray9[1] = d7 + d9 * 0.5 - GuiIcon.DELETE.b(objectArray8) * 0.5;
        objectArray9[0] = d10;
        GuiIcon.DELETE.a(objectArray9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        CompoundTag compoundTag;
        String string;
        long l;
        long l2;
        long l3;
        block14: {
            String string2;
            boolean bl;
            CallSite callSite;
            long l4;
            long l5;
            block12: {
                block13: {
                    int n = (Integer)objectArray[0];
                    l3 = (Long)objectArray[1];
                    ((Integer)objectArray[2]).intValue();
                    double d = (Double)objectArray[3];
                    double d2 = (Double)objectArray[4];
                    double d3 = (Double)objectArray[5];
                    double d4 = (Double)objectArray[6];
                    double d5 = (Double)objectArray[7];
                    double d6 = (Double)objectArray[8];
                    long l6 = l3;
                    l5 = l6 ^ 0x18E3E34B3D70L;
                    long l7 = l6 ^ 0x1E533E343B9FL;
                    long l8 = l6 ^ 0x157DB41E26B8L;
                    l2 = l6 ^ 0x5452E09357F0L;
                    long l9 = l6 ^ 0x3E08CD16DC04L;
                    l4 = l6 ^ 0x52952DC75C9EL;
                    l = l6 ^ 0x5833337AE9E1L;
                    long l10 = l6 ^ 0x25A415951BE2L;
                    string = (String)this.s.get(n);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    double d7 = d + d3 - GuiHelper4.a * 6.0 - GuiIcon.DELETE.a(objectArray2);
                    callSite = ZkmStringPool.a("r", (long)-870454340253413077L, (long)l3);
                    
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l9;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l10;
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l9;
                    Object[] objectArray6 = new Object[7];
                    objectArray6[6] = GuiIcon.DELETE.b(objectArray5);
                    objectArray6[5] = GuiIcon.DELETE.a(objectArray4);
                    objectArray6[4] = l7;
                    objectArray6[3] = d2 + d4 * 0.5 - GuiIcon.DELETE.b(objectArray3) * 0.5;
                    objectArray6[2] = d7;
                    objectArray6[1] = d6;
                    objectArray6[0] = d5;
                    bl = ClosePopup3.e(objectArray6);
                    if (callSite == false) break block12;
                
                    {
                        if (!bl) break block13;
                    }
                    Object[] objectArray7 = new Object[2];
                    objectArray7[1] = string;
                    objectArray7[0] = l8;
                    return this.h(objectArray7);
                }
                bl = string.equals(this.r.b(new Object[0]));
            }
            
            if (callSite == false) return bl;
            if (bl) return false;
        
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = ConfigProfileMode.PROFILE;
            objectArray8[1] = string;
            objectArray8[0] = l4;
            compoundTag = GETFileHelper.a(objectArray8);
            
            string2 = string;
        
            {
                Object[] objectArray9 = new Object[3];
                objectArray9[2] = compoundTag;
                objectArray9[1] = string2;
                objectArray9[0] = l5;
                if (ModeModuleHelper.d(objectArray9)) break block14;
                return false;
            }
        }
        String string3 = "v2.main." + string;
        String string4 = "v2.visuals." + string;
        String string5 = "v2.binds." + string;
        String string6 = "v2.client." + string;
        Configs.x.y.d(new Object[]{string3});
        Configs.x.z.d(new Object[]{string4});
        Configs.x.A.d(new Object[]{string5});
        Configs.x.B.d(new Object[]{string6});
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = true;
        objectArray10[1] = l;
        objectArray10[0] = compoundTag;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-928279999360932232L, (long)l3), (Object)objectArray10, (long)-868204766957119512L, (long)l3);
        Object[] objectArray11 = new Object[6];
        objectArray11[5] = string6;
        objectArray11[4] = string5;
        objectArray11[3] = l2;
        objectArray11[2] = string4;
        objectArray11[1] = string3;
        objectArray11[0] = true;
        MainProfileTaskHelper.f(objectArray11);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean h(Object[] objectArray) {
        long l;
        String string;
        block5: {
            boolean bl;
            long l2 = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = (l2 = t ^ l2) ^ 0x4C09F6C03CC5L;
            CallSite callSite = ZkmStringPool.a("r", (long)-4106613532082497675L, (long)l2);
            
            bl = string.equals(this.r.b(new Object[0]));
            if (callSite != false) return bl;
        
            if (!bl) break block5;
            return false;
        }
        this.s.remove(string);
        MainProfileTaskHelper.a.remove(string);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = ConfigProfileMode.PROFILE;
        objectArray2[1] = string;
        objectArray2[0] = l;
        GETFileHelper.g(objectArray2);
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    @Override
    public void j(Object[] objectArray) {
        double d;
        int n;
        double d2;
        double d3;
        double d4;
        double d5;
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
        objectArray3[1] = "Close";
        objectArray3[0] = l5;
        double d6 = ClientAccessor23.a(objectArray2).f(objectArray3) + GuiHelper4.a * 6.0;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        double d7 = ClientAccessor23.a(objectArray4).h(objectArray5) + GuiHelper4.a * 6.0;
        double d8 = this.c + this.e - d7 - GuiHelper4.a * 6.0;
        double d9 = this.b + this.d * 0.5 - d6 * 0.5;
        
        d5 = d9;
        d4 = d8;
        d3 = d6;
        d2 = d7;
        n = 15;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l) != false ? GuiHelper4.a * 6.0 : 0.0;
    
        Object[] objectArray6 = new Object[8];
        objectArray6[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l);
        objectArray6[6] = l4;
        objectArray6[5] = d;
        objectArray6[4] = n;
        objectArray6[3] = d2;
        objectArray6[2] = d3;
        objectArray6[1] = d4;
        objectArray6[0] = d5;
        FloatState5.n(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l6;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l6;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = "Close";
        objectArray9[0] = l5;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l6;
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l3;
        Object[] objectArray12 = new Object[5];
        objectArray12[4] = l7;
        objectArray12[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l);
        objectArray12[2] = d8 + d7 * 0.5 - ClientAccessor23.a(objectArray10).h(objectArray11) * 0.5;
        objectArray12[1] = d9 + d6 * 0.5 - ClientAccessor23.a(objectArray8).f(objectArray9) * 0.5;
        objectArray12[0] = "Close";
        ClientAccessor23.a(objectArray7).j(objectArray12);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            long l;
            block5: {
                double d = (Double)objectArray[0];
                double d2 = (Double)objectArray[1];
                long l2 = (Long)objectArray[2];
                long l3 = l2;
                long l4 = l3 ^ 0x4DE65F0EF8D8L;
                long l5 = l3 ^ 0x1191DA4FC6DL;
                long l6 = l3 ^ 0x1B45869A56E0L;
                long l7 = l3 ^ 0x1D954D21775FL;
                l = l3 ^ 0x35A1CA32E0EFL;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l7;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = "Close";
                objectArray3[0] = l6;
                double d3 = ClientAccessor23.a(objectArray2).f(objectArray3) + GuiHelper4.a * 6.0;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l7;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l4;
                double d4 = ClientAccessor23.a(objectArray4).h(objectArray5) + GuiHelper4.a * 6.0;
                double d5 = this.c + this.e - d4 - GuiHelper4.a * 6.0;
                double d6 = this.b + this.d * 0.5 - d3 * 0.5;
                CallSite callSite = ZkmStringPool.a("r", (long)3809233238129108138L, (long)l2);
                
                if (callSite != false) break block5;
            
                {
                    Object[] objectArray6 = new Object[7];
                    objectArray6[6] = d4;
                    objectArray6[5] = d3;
                    objectArray6[4] = l5;
                    objectArray6[3] = d5;
                    objectArray6[2] = d6;
                    objectArray6[1] = d2;
                    objectArray6[0] = d;
                    if (!ClosePopup3.e(objectArray6)) break block6;
                }
                ClosePopup3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l;
            objectArray7[0] = null;
            ClickGuiScreen.j.a(objectArray7);
        }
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

