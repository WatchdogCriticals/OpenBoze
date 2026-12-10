/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AddCloseMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent103;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.MacroComponent1;
import dev.boze.client.gui.popups.AddPopup3;
import dev.boze.client.gui.popups.CancelPopup;
import dev.boze.client.gui.popups.ClosePopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBaseSubclass;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState10;
import dev.boze.client.utils.state.LongState18;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

public class ActivePopup
extends AddPopup3 {
    private final OptionBaseSubclass r;
    private final MacroComponent1 s;
    private final ArrayList t;
    private static final long u = 59617257297785L;
    private static final Map x = new HashMap(13);
    private static final long y;

    public ActivePopup(long l, OptionBaseSubclass optionBaseSubclass) {
        long l2 = (l = u ^ l) ^ 0xEC3B304D729L;
        super(l2, "Manage Macros", AddCloseMode.AddClose, 0.15, 0.4);
        this.r = optionBaseSubclass;
        this.s = ZkmStringPool.a("r", (Object)new Object[0], (long)-6588196696717142950L, (long)l);
        this.t = new ArrayList(this.s.a);
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.t.size();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void p(Object[] objectArray) {
        double d;
        int n;
        double d2;
        double d3;
        double d4;
        double d5;
        String string;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        double d6;
        double d7;
        long l8;
        double d8;
        double d9;
        block12: {
            block11: {
                String string2;
                String string3;
                String string4;
                int n2;
                block13: {
                    int n3;
                    block9: {
                        block10: {
                            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                            n2 = (Integer)objectArray[1];
                            d9 = (Double)objectArray[2];
                            d8 = (Double)objectArray[3];
                            l8 = (Long)objectArray[4];
                            d7 = (Double)objectArray[5];
                            d6 = (Double)objectArray[6];
                            long l9 = l8;
                            l7 = l9 ^ 0x465C03A5837DL;
                            long l10 = l9 ^ 0x7591F9F01034L;
                            l6 = l9 ^ 0x28D0D66FFF47L;
                            l5 = l9 ^ 0x59CD6645D7BDL;
                            l4 = l9 ^ 0x5B6E57618F9AL;
                            l3 = l9 ^ 0x162F118A0CFAL;
                            l2 = l9 ^ 0x5921D018F96BL;
                            l = l9 ^ 0x31546AAEA7B5L;
                            CallSite callSite = ZkmStringPool.a("r", (long)5726351978575994639L, (long)l8);
                            
                            n3 = ((ClientComponent103)this.t.get((int)n2)).b.c(new Object[0]);
                            if (callSite != false) break block9;
                        
                            {
                                if (n3 == 0) break block10;
                            }
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = ((ClientComponent103)this.t.get((int)n2)).b.a(new Object[0]);
                            objectArray2[0] = l10;
                            string4 = LongState18.a(objectArray2);
                            break block13;
                        }
                        n3 = ((ClientComponent103)this.t.get((int)n2)).b.a(new Object[0]);
                    }
                    string4 = LongState18.b(new Object[]{n3});
                }
                
                string3 = ((ClientComponent103)this.t.get((int)n2)).a;
                string2 = ((ClientComponent103)this.t.get((int)n2)).c ? "Active" : "Inactive";
            
                String string5 = string2;
                String string6 = string3;
                String string7 = string4;
                string = "[" + string7 + "] " + string6 + " - " + string5;
                
                d5 = d9;
                d4 = d8;
                d3 = d7;
                d2 = d6;
                n = (int)y;
                if (ZkmStringPool.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l8) == false) break block11;
                d = GuiHelper4.a * 2.0;
                break block12;
            
            }
            d = 0.0;
        }
        Object[] objectArray3 = new Object[8];
        objectArray3[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l8);
        objectArray3[6] = l5;
        objectArray3[5] = d;
        objectArray3[4] = n;
        objectArray3[3] = d2;
        objectArray3[2] = d3;
        objectArray3[1] = d4;
        objectArray3[0] = d5;
        FloatState5.n(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l7;
        Object[] objectArray7 = new Object[5];
        objectArray7[4] = l2;
        objectArray7[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l8);
        objectArray7[2] = d8 + d6 * 0.5 - ClientAccessor23.a(objectArray5).h(objectArray6) * 0.5;
        objectArray7[1] = d9 + GuiHelper4.a * 6.0;
        objectArray7[0] = string;
        ClientAccessor23.a(objectArray4).j(objectArray7);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l;
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l6;
        Object[] objectArray10 = new Object[4];
        objectArray10[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l8);
        objectArray10[2] = l4;
        objectArray10[1] = d8 + d6 * 0.5 - LongState10.a(objectArray9) * 0.5;
        objectArray10[0] = d9 + d7 - GuiIcon.DELETE.a(objectArray8) - GuiHelper4.a * 6.0;
        GuiIcon.DELETE.a(objectArray10);
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l;
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l;
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l6;
        Object[] objectArray14 = new Object[4];
        objectArray14[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l8);
        objectArray14[2] = l4;
        objectArray14[1] = d8 + d6 * 0.5 - LongState10.a(objectArray13) * 0.5;
        objectArray14[0] = d9 + d7 - GuiIcon.DELETE.a(objectArray11) - GuiIcon.EDIT.a(objectArray12) - GuiHelper4.a * 12.0;
        GuiIcon.EDIT.a(objectArray14);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        long l2;
        int n;
        block19: {
            double d;
            double d2;
            long l3;
            long l4;
            long l5;
            long l6;
            long l7;
            double d3;
            double d4;
            block18: {
                boolean bl;
                n = (Integer)objectArray[0];
                l2 = (Long)objectArray[1];
                ((Integer)objectArray[2]).intValue();
                double d5 = (Double)objectArray[3];
                double d6 = (Double)objectArray[4];
                double d7 = (Double)objectArray[5];
                double d8 = (Double)objectArray[6];
                d4 = (Double)objectArray[7];
                d3 = (Double)objectArray[8];
                long l8 = l2;
                l7 = l8 ^ 0x9CD98AD3005L;
                l = l8 ^ 0x69B1E500BE71L;
                l6 = l8 ^ 0x3C20A9544310L;
                l5 = l8 ^ 0x1E533E343B9FL;
                l4 = l8 ^ 0x25A415951BE2L;
                l3 = l8 ^ 0x2AEBE9A2271DL;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                double d9 = d5 + d7 - GuiIcon.DELETE.a(objectArray2) - GuiHelper4.a * 6.0;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l6;
                d2 = d6 + d8 * 0.5 - LongState10.a(objectArray3) * 0.5;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l4;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l4;
                d = d5 + d7 - GuiIcon.DELETE.a(objectArray4) - GuiIcon.EDIT.a(objectArray5) - GuiHelper4.a * 12.0;
                CallSite callSite = ZkmStringPool.a("r", (long)-870454340253413077L, (long)l2);
                
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l4;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l6;
                Object[] objectArray8 = new Object[7];
                objectArray8[6] = LongState10.a(objectArray7);
                objectArray8[5] = GuiIcon.DELETE.a(objectArray6);
                objectArray8[4] = l5;
                objectArray8[3] = d2;
                objectArray8[2] = d9;
                objectArray8[1] = d3;
                objectArray8[0] = d4;
                bl = ActivePopup.e(objectArray8);
            
                {
                    if (!bl) break block18;
                }
                this.s.a.remove(this.t.get(n));
                this.t.remove(n);
                ActivePopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                return true;
            }
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l4;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l6;
            Object[] objectArray11 = new Object[7];
            objectArray11[6] = LongState10.a(objectArray10);
            objectArray11[5] = GuiIcon.EDIT.a(objectArray9);
            objectArray11[4] = l5;
            objectArray11[3] = d2;
            objectArray11[2] = d;
            objectArray11[1] = d3;
            objectArray11[0] = d4;
            
            
            if (!ActivePopup.e(objectArray11)) break block19;
        
            Object[] objectArray12 = new Object[2];
            objectArray12[1] = l3;
            objectArray12[0] = new ClosePopup(l7, (ClientComponent103)this.t.get(n), this.r);
            ClickGuiScreen.j.a(objectArray12);
            ActivePopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
            return true;
        
        }
        
        localPlayer = ActivePopup.l.player;
    
        {
            if (localPlayer == null) return true;
        }
        Iterator iterator = ((ClientComponent103)this.t.get((int)n)).d.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                ActivePopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                return true;
            }
            String string = (String)iterator.next();
            
            Object[] objectArray13 = new Object[2];
            objectArray13[1] = l;
            objectArray13[0] = string;
            ChatImpl.b(objectArray13);
        
        }
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x6EBD1E873275L;
        long l4 = l2 ^ 0x4CB062D9EB4FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = new CancelPopup(l3, this.r);
        ClickGuiScreen.j.a(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = u ^ 0x1B229FD27307L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -3659623028426163673L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                y = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

