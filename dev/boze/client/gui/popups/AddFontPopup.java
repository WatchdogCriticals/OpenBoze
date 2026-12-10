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
import dev.boze.client.settings.TtfSetting;
import dev.boze.client.utils.FileHelper;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.WinFileHelper;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState10;
import java.io.File;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

public class AddFontPopup
extends AddPopup3 {
    private final TtfSetting r;
    private final ArrayList s;
    private static final String[] t;
    private static final long u;
    private static final long y;

    public AddFontPopup(TtfSetting ttfSetting, int n, char c, char c2) {
        long l = ((long)n << 32 | (long)c << 48 >>> 32 | (long)c2 << 48 >>> 48) ^ u;
        long l2 = l ^ 0x1AAEC7B8F371L;
        super(l2, ttfSetting.a, AddCloseMode.AddClose, 0.1, 0.4);
        this.s = new ArrayList();
        this.r = ttfSetting;
        this.s.add(new FileHelper("vanilla", null));
        File[] fileArray = GETFileHelper.a.listFiles();
        CallSite callSite = ZkmStringPool.a("r", (long)-9191402632022400335L, (long)l);
        int n2 = fileArray.length;
        int n3 = 0;
        while (n3 < n2) {
            block3: {
                block4: {
                    File file = fileArray[n3];
                    
                    if (callSite == false) break block3;
                    if (!Files.getFileExtension((String)file.getName()).equalsIgnoreCase("ttf")) break block4;
                
                    String string = Files.getNameWithoutExtension((String)file.getName());
                    this.s.add(new FileHelper(string, file));
                }
                ++n3;
            }
            if (callSite != false) continue;
        }
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.size();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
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
        long l6 = l2 ^ 0x298022183F22L;
        long l7 = l2 ^ 0x5B6E57618F9AL;
        long l8 = l2 ^ 0x162F118A0CFAL;
        long l9 = l2 ^ 0x5921D018F96BL;
        long l10 = l2 ^ 0x31546AAEA7B5L;
        FileHelper fileHelper = (FileHelper)this.s.get(n2);
        
        d5 = d6;
        d4 = d7;
        d3 = d8;
        d2 = d9;
        n = (int)y;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? GuiHelper4.a * 2.0 : 0.0;
    
        
        callSite = fileHelper.a.equals(this.r.b(new Object[0])) ? ZkmStringPool.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l) : ZkmStringPool.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
    
        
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
        objectArray3[0] = l8;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l8;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l9;
        objectArray6[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray6[2] = d7 + d9 * 0.5 - ClientAccessor23.a(objectArray4).h(objectArray5) * 0.5;
        objectArray6[1] = d6 + GuiHelper4.a * 6.0;
        objectArray6[0] = fileHelper.a;
        ClientAccessor23.a(objectArray3).j(objectArray6);
        if (fileHelper.b == null) return;
    
        {
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l6;
            objectArray7[0] = fileHelper.a;
            if (this.h(objectArray7)) return;
        }
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l10;
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l4;
        Object[] objectArray10 = new Object[4];
        objectArray10[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray10[2] = l7;
        objectArray10[1] = d7 + d9 * 0.5 - LongState10.a(objectArray9) * 0.5;
        objectArray10[0] = d6 + d8 - GuiIcon.DELETE.a(objectArray8) - GuiHelper4.a * 6.0;
        GuiIcon.DELETE.a(objectArray10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] var1_1) {
        block26: {
            block27: {
                var5_2 = (Integer)var1_1[0];
                var2_3 = (Long)var1_1[1];
                ((Integer)var1_1[2]).intValue();
                var6_4 = (Double)var1_1[3];
                var8_5 = (Double)var1_1[4];
                var10_6 = (Double)var1_1[5];
                var12_7 = (Double)var1_1[6];
                var14_8 = (Double)var1_1[7];
                var16_9 = (Double)var1_1[8];
                v0 = var2_3;
                var18_10 = v0 ^ 66110977491728L;
                var20_11 = v0 ^ 33342874729375L;
                var22_12 = v0 ^ 67552808239989L;
                var24_13 = v0 ^ 41386666957794L;
                var27_14 = (FileHelper)this.s.get(var5_2);
                var26_15 = ZkmStringPool.a("r", (long)-923516956716620968L, (long)var2_3);
                v1 = new Object[1];
                v1[0] = var24_13;
                var28_16 = var6_4 + var10_6 - GuiIcon.DELETE.a(v1) - GuiHelper4.a * 6.0;
                v2 = new Object[1];
                v2[0] = var18_10;
                var30_17 = var8_5 + var12_7 * 0.5 - LongState10.a(v2) * 0.5;
                
                if (var26_15 != false) break block26;
            
                {
                    if (var27_14.b == null) break block27;
                    v11 = new Object[2];
                    v11[1] = var22_12;
                    v11[0] = var27_14.a;
                    ** if (this.h((Object[])v11)) goto lbl95
                }
lbl-1000:
                // 1 sources

                {
                    v12 = new Object[1];
                    v12[0] = var24_13;
                    v13 = new Object[1];
                    v13[0] = var18_10;
                    v14 = new Object[7];
                    v14[6] = LongState10.a(v13);
                    v14[5] = GuiIcon.DELETE.a(v12);
                    v14[4] = var20_11;
                    v14[3] = var30_17;
                    v14[2] = var28_16;
                    v14[1] = var16_9;
                    v14[0] = var14_8;
                    v15 = AddFontPopup.e(v14);
                    if (v15) {
                        v16 = var27_14.a.equals(this.r.b(new Object[0]));
                        if (v16) {
                            this.r.a("vanilla");
                        }
                        var27_14.b.delete();
                        this.s.remove(var5_2);
                        AddFontPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                        return true;
                    }
                }
            }
            this.r.a(var27_14.a);
            AddFontPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
        }
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x4743406F7770L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = GETFileHelper.a;
        objectArray2[0] = l2;
        WinFileHelper.a(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = u ^ l;
        String[] stringArray = t;
        CallSite callSite = ZkmStringPool.a("r", (long)-2022798183644102355L, (long)l);
        int n = stringArray.length;
        int n2 = 0;
        do {
            block9: {
                if (n2 >= n) return false;
                String string2 = stringArray[n2];
                
                if (callSite == false) continue;
            
                {
                    boolean bl = string.equalsIgnoreCase(string2);
                    if (!bl) break block9;
                    return true;
                }
            }
            ++n2;
        } while (callSite != false);
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        u = 44904307397491L;
        long l = u ^ 0x58865FE7B995L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 1658927529913825830L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                y = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                t = new String[]{"lexend", "vanilla"};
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

