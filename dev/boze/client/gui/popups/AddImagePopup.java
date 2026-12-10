/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.Files
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 */
package dev.boze.client.gui.popups;

import com.google.common.io.Files;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AddCloseMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.popups.AddPopup3;
import dev.boze.client.settings.ValueSetting;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.WinFileHelper;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState10;
import java.io.File;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

public class AddImagePopup
extends AddPopup3 {
    private final ValueSetting r;
    private final ArrayList s;
    private static final long t = 46626645202810L;
    private static final Map w = new HashMap(13);
    private static final long x;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AddImagePopup(int n, int n2, ValueSetting valueSetting, byte by) {
        long l = ((long)n << 32 | (long)n2 << 40 >>> 32 | (long)by << 56 >>> 56) ^ t;
        long l2 = l ^ 0x5B90B15F108BL;
        CallSite callSite = ZkmStringPool.a("r", (long)7156027824086037304L, (long)l);
        super(l2, valueSetting.a, AddCloseMode.AddClose, 0.1, 0.4);
        this.s = new ArrayList();
        this.r = valueSetting;
        File[] fileArray = GETFileHelper.b.listFiles();
        int n3 = fileArray.length;
        CallSite callSite2 = callSite;
        int n4 = 0;
        while (true) {
            block23: {
                File file;
                block22: {
                    boolean bl;
                    if (n4 >= n3) {
                        return;
                    }
                    file = fileArray[n4];
                    
                    bl = Files.getFileExtension((String)file.getName()).equalsIgnoreCase("png");
                
                    {
                        if (bl) break block22;
                        if (Files.getFileExtension((String)file.getName()).equalsIgnoreCase("jpg")) break block22;
                    }
                    boolean bl2 = Files.getFileExtension((String)file.getName()).equalsIgnoreCase("jpeg");
                    if (!bl2) break block23;
                }
                this.s.add(file);
            }
            ++n4;
        }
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
        long l4 = l2 ^ 0x28D0D66FFF47L;
        long l5 = l2 ^ 0x59CD6645D7BDL;
        long l6 = l2 ^ 0x5B6E57618F9AL;
        long l7 = l2 ^ 0x162F118A0CFAL;
        long l8 = l2 ^ 0x5921D018F96BL;
        long l9 = l2 ^ 0x31546AAEA7B5L;
        String string = Files.getNameWithoutExtension((String)((File)this.s.get(n2)).getName());
        
        d5 = d6;
        d4 = d7;
        d3 = d8;
        d2 = d9;
        n = (int)x;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? GuiHelper4.a * 2.0 : 0.0;
    
        
        callSite = string.equals(this.r.b(new Object[0])) ? ZkmStringPool.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l) : ZkmStringPool.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
    
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = callSite;
        objectArray2[6] = l5;
        objectArray2[5] = d;
        objectArray2[4] = n;
        objectArray2[3] = d2;
        objectArray2[2] = d3;
        objectArray2[1] = d4;
        objectArray2[0] = d5;
        FloatState5.n(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l7;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l7;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l8;
        objectArray6[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray6[2] = d7 + d9 * 0.5 - ClientAccessor23.a(objectArray4).h(objectArray5) * 0.5;
        objectArray6[1] = d6 + GuiHelper4.a * 6.0;
        objectArray6[0] = string;
        ClientAccessor23.a(objectArray3).j(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l9;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l4;
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray9[2] = l6;
        objectArray9[1] = d7 + d9 * 0.5 - LongState10.a(objectArray8) * 0.5;
        objectArray9[0] = d6 + d8 - GuiIcon.DELETE.a(objectArray7) - GuiHelper4.a * 6.0;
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
        String string;
        block12: {
            boolean bl;
            boolean bl2;
            int n = (Integer)objectArray[0];
            long l = (Long)objectArray[1];
            ((Integer)objectArray[2]).intValue();
            double d = (Double)objectArray[3];
            double d2 = (Double)objectArray[4];
            double d3 = (Double)objectArray[5];
            double d4 = (Double)objectArray[6];
            double d5 = (Double)objectArray[7];
            double d6 = (Double)objectArray[8];
            long l2 = l;
            long l3 = l2 ^ 0x3C20A9544310L;
            long l4 = l2 ^ 0x1E533E343B9FL;
            long l5 = l2 ^ 0x25A415951BE2L;
            string = Files.getNameWithoutExtension((String)((File)this.s.get(n)).getName());
            CallSite callSite = ZkmStringPool.a("r", (long)-923516956716620968L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l5;
            double d7 = d + d3 - GuiIcon.DELETE.a(objectArray2) - GuiHelper4.a * 6.0;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l3;
            double d8 = d2 + d4 * 0.5 - LongState10.a(objectArray3) * 0.5;
            
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l5;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l3;
            Object[] objectArray6 = new Object[7];
            objectArray6[6] = LongState10.a(objectArray5);
            objectArray6[5] = GuiIcon.DELETE.a(objectArray4);
            objectArray6[4] = l4;
            objectArray6[3] = d8;
            objectArray6[2] = d7;
            objectArray6[1] = d6;
            objectArray6[0] = d5;
            bl2 = AddImagePopup.e(objectArray6);
            if (callSite != false) return bl2;
        
            {
                if (!bl2) break block12;
                bl = string.equals(this.r.b(new Object[0]));
            }
            if (bl) {
                this.r.d(new Object[]{""});
            }
            ((File)this.s.get(n)).delete();
            this.s.remove(n);
            AddImagePopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
            return true;
        }
        this.r.d(new Object[]{string});
        l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x4743406F7770L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = GETFileHelper.b;
        objectArray2[0] = l2;
        WinFileHelper.a(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = t ^ 0x7D7C9643FDC1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -3925011271227692017L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                x = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

