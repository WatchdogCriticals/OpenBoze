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
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AddCloseMode;
import dev.boze.client.enums.ConfigProfileMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.popups.AddPopup3;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.AllCryptoHelper;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.ModeModuleHelper;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import org.lwjgl.glfw.GLFW;

public class PresetPopup
extends AddPopup3 {
    private final Module r;
    private final ArrayList s;
    private static final long t = 35214086717452L;
    private static final Map w = new HashMap(13);
    private static final long x;

    public PresetPopup(long l, Module module) {
        long l2 = l = t ^ l;
        long l3 = l2 ^ 0x7981FBDEECE7L;
        long l4 = l2 ^ 0x426DCCA422D7L;
        super(l4, module.a(), AddCloseMode.TextAddClose, 0.1, 0.4);
        this.r = module;
        Object[] objectArray = new Object[2];
        objectArray[1] = l3;
        objectArray[0] = ConfigProfileMode.CONFIG;
        Module module2 = module;
        this.s = new ArrayList(Arrays.asList(GETFileHelper.a(objectArray)).stream().filter(string -> string.endsWith(module.c)).collect(Collectors.toList()));
        this.s.sort(String.CASE_INSENSITIVE_ORDER);
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.size();
    }

    @Override
    public void p(Object[] objectArray) {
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
        String string2 = string.substring(0, string.length() - this.r.c.length() - 1);
        
        d5 = d6;
        d4 = d7;
        d3 = d8;
        d2 = d9;
        n = (int)x;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? GuiHelper4.a * 2.0 : 0.0;
    
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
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
        objectArray6[0] = string2;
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
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l9;
        double d11 = d10 - GuiHelper4.a * 6.0 - GuiIcon.SHARE.a(objectArray10);
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l8;
        Object[] objectArray12 = new Object[4];
        objectArray12[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray12[2] = l5;
        objectArray12[1] = d7 + d9 * 0.5 - GuiIcon.SHARE.b(objectArray11) * 0.5;
        objectArray12[0] = d11;
        GuiIcon.SHARE.a(objectArray12);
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
        long l;
        block12: {
            boolean bl;
            CallSite callSite;
            long l2;
            long l3;
            block10: {
                double d;
                long l4;
                long l5;
                long l6;
                double d2;
                double d3;
                double d4;
                double d5;
                block11: {
                    int n = (Integer)objectArray[0];
                    l3 = (Long)objectArray[1];
                    ((Integer)objectArray[2]).intValue();
                    double d6 = (Double)objectArray[3];
                    d5 = (Double)objectArray[4];
                    double d7 = (Double)objectArray[5];
                    d4 = (Double)objectArray[6];
                    d3 = (Double)objectArray[7];
                    d2 = (Double)objectArray[8];
                    long l7 = l3;
                    l = l7 ^ 0x2B187003A202L;
                    l6 = l7 ^ 0x1E533E343B9FL;
                    l5 = l7 ^ 0x3E08CD16DC04L;
                    l4 = l7 ^ 0x25A415951BE2L;
                    long l8 = l7 ^ 0x3BB17898E8DFL;
                    l2 = l7 ^ 0x10D04DCA7B2BL;
                    string = (String)this.s.get(n);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    double d8 = d6 + d7 - GuiHelper4.a * 6.0 - GuiIcon.DELETE.a(objectArray2);
                    callSite = ZkmStringPool.a("r", (long)-870454340253413077L, (long)l3);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l4;
                    d = d8 - GuiHelper4.a * 6.0 - GuiIcon.SHARE.a(objectArray3);
                    
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l5;
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l4;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l5;
                    Object[] objectArray7 = new Object[7];
                    objectArray7[6] = GuiIcon.DELETE.b(objectArray6);
                    objectArray7[5] = GuiIcon.DELETE.a(objectArray5);
                    objectArray7[4] = l6;
                    objectArray7[3] = d5 + d4 * 0.5 - GuiIcon.DELETE.b(objectArray4) * 0.5;
                    objectArray7[2] = d8;
                    objectArray7[1] = d2;
                    objectArray7[0] = d3;
                    bl = PresetPopup.e(objectArray7);
                    if (callSite == false) break block10;
                
                    {
                        if (!bl) break block11;
                    }
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = string;
                    objectArray8[0] = l8;
                    this.t(objectArray8);
                    return true;
                }
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l5;
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = l4;
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l5;
                Object[] objectArray12 = new Object[7];
                objectArray12[6] = GuiIcon.SHARE.b(objectArray11);
                objectArray12[5] = GuiIcon.SHARE.a(objectArray10);
                objectArray12[4] = l6;
                objectArray12[3] = d5 + d4 * 0.5 - GuiIcon.SHARE.b(objectArray9) * 0.5;
                objectArray12[2] = d;
                objectArray12[1] = d2;
                objectArray12[0] = d3;
                bl = PresetPopup.e(objectArray12);
            }
            
            if (callSite == false) return bl;
        
            {
                if (!bl) break block12;
            }
            Object[] objectArray13 = new Object[2];
            objectArray13[1] = string;
            objectArray13[0] = l2;
            this.u(objectArray13);
            return true;
        }
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = l;
        objectArray14[0] = string;
        this.v(objectArray14);
        return true;
    }

    private void t(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = (l = t ^ l) ^ 0x3546F9CBA03BL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = ConfigProfileMode.CONFIG;
        objectArray2[1] = string;
        objectArray2[0] = l2;
        GETFileHelper.g(objectArray2);
        this.s.remove(string);
        PresetPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void u(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = (String)var1_1[1];
        v0 = var2_2 = PresetPopup.t ^ var2_2;
        var5_4 = v0 ^ 56724846150347L;
        var7_5 = v0 ^ 32488154913515L;
        var9_6 = v0 ^ 118641375129464L;
        var11_7 = v0 ^ 108042237274041L;
        v1 = new Object[3];
        v1[2] = ConfigProfileMode.CONFIG;
        v1[1] = var4_3;
        v1[0] = var11_7;
        var14_8 = GETFileHelper.a(v1);
        var14_8.putString("ConfigName", var4_3);
        v2 = new Object[4];
        v2[3] = "PS";
        v2[2] = var14_8;
        v2[1] = var4_3;
        v2[0] = var5_4;
        var15_9 = GETFileHelper.a(v2);
        var13_10 = ZkmStringPool.a("r", (long)-3977603482217305588L, (long)var2_2);
        
        v3 = var15_9;
    
        {
            if (v3 == null) ** GOTO lbl61
            ** if (var15_9.isEmpty()) goto lbl-1000
        }
lbl-1000:
        // 1 sources

        {
            v9 = new Object[3];
            v9[2] = var9_6;
            v9[1] = new Object[0];
            v9[0] = "Preset " + var4_3 + " has been shared with code " + var15_9;
            ChatImpl.c(v9);
            v10 = new Object[3];
            v10[2] = var9_6;
            v10[1] = new Object[0];
            v10[0] = "Load it using the command " + (String)ZkmStringPool.a("r", (Object)new Object[0], (long)-3764017644748568588L, (long)var2_2) + "load " + var15_9;
            ChatImpl.c(v10);
            GLFW.glfwSetClipboardString((long)PresetPopup.l.getWindow().handle(), (CharSequence)var15_9);
            ** GOTO lbl67
        }
lbl-1000:
        // 1 sources

        {
lbl61:
            // 2 sources

            v11 = new Object[3];
            v11[2] = new Object[0];
            v11[1] = var7_5;
            v11[0] = "Error sharing preset: " + var4_3;
            ChatImpl.h(v11);
        }
lbl67:
        // 2 sources

        PresetPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
    }

    /*
     * Unable to fully structure code
     */
    private void v(Object[] var1_1) {
        block10: {
            block9: {
                var2_2 = (String)var1_1[0];
                var3_3 = (Long)var1_1[1];
                v0 = var3_3 = PresetPopup.t ^ var3_3;
                var5_4 = v0 ^ 98456603836048L;
                var7_5 = v0 ^ 8670560047285L;
                var9_6 = v0 ^ 36669645940603L;
                v1 = new Object[3];
                v1[2] = ConfigProfileMode.CONFIG;
                v1[1] = var2_2;
                v1[0] = var5_4;
                var12_7 = GETFileHelper.a(v1);
                var11_8 = ZkmStringPool.a("r", (long)1234277831991214422L, (long)var3_3);
                
                v2 = new Object[4];
                v2[3] = var12_7;
                v2[2] = var2_2;
                v2[1] = var7_5;
                v2[0] = this.r;
                if (ModeModuleHelper.e(v2)) break block9;
            
                return;
            }
            
            v4 = var12_7.getCompound("v2.data").isPresent();
        
            
            if (v4) {
                v6 = var12_7.getCompound("v2.data").get();
            }
            ** GOTO lbl50
        
            var13_9 = (CompoundTag)v6;
            
            v8 = new Object[3];
            v8[2] = var9_6;
            v8[1] = var13_9;
            v8[0] = this.r;
            AllCryptoHelper.a(v8);
            break block10;
lbl50:
            // 1 sources

            ZkmStringPool.a("\u00fd", (Object)this.r, (Object)var12_7, (long)1292666192444172293L, (long)var3_3);
        
        }
        PresetPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x34DDC65A8FE0L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = this.p;
        this.w(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void w(Object[] objectArray) {
        long l;
        String string;
        block15: {
            boolean bl;
            Object object;
            CallSite callSite;
            long l2;
            block13: {
                block14: {
                    block12: {
                        string = (String)objectArray[0];
                        l2 = (Long)objectArray[1];
                        l = (l2 = t ^ l2) ^ 0x4F84B49CFC83L;
                        callSite = ZkmStringPool.a("r", (long)-1128726875623943531L, (long)l2);
                        
                        object = string;
                        if (callSite == false) break block12;
                        if (object == null) return;
                    
                        object = string;
                    }
                    
                    if (callSite == false) break block13;
                
                    {
                        if (!((String)object).isEmpty()) break block14;
                        return;
                    }
                }
                object = string + "." + this.r.c;
            }
            String string2 = object;
            
            bl = this.s.contains(string2);
            if (callSite == false) break block15;
        
            {
                if (bl) return;
            }
            bl = this.s.add(string2);
        }
        this.s.sort(String.CASE_INSENSITIVE_ORDER);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = string;
        objectArray2[1] = l;
        objectArray2[0] = this.r;
        AllCryptoHelper.b(objectArray2);
        this.p = "";
        PresetPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = t ^ 0x1D58D0831B45L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 8165318730085182991L;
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

