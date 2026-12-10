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
import dev.boze.client.gui.popups.SettingsPopup2;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.FriendsSetting;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent19
extends GuiHelper3
implements MinecraftAccessor {
    private final FriendsSetting m;
    private static final long o;

    public ClientComponent19(FriendsSetting friendsSetting, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(friendsSetting, guiHelper4, d, d2, d3, d4);
        this.m = friendsSetting;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] var1_1) {
        block13: {
            block14: {
                block16: {
                    block15: {
                        var4_2 = (Long)var1_1[0];
                        var7_3 = (GuiGraphicsExtractor)var1_1[1];
                        var2_4 = (Integer)var1_1[2];
                        var3_5 = (Integer)var1_1[3];
                        var6_6 = ((Float)var1_1[4]).floatValue();
                        v0 = var4_2;
                        var8_7 = v0 ^ 132655825148184L;
                        var10_8 = v0 ^ 0L;
                        var12_9 = v0 ^ 113486771621336L;
                        var14_10 = v0 ^ 8426778396674L;
                        var16_11 = v0 ^ 111686389454335L;
                        var18_12 = v0 ^ 36967721219244L;
                        var20_13 = v0 ^ 62828401087593L;
                        var22_14 = v0 ^ 44896458790559L;
                        var24_15 = v0 ^ 114192525337358L;
                        var26_16 = v0 ^ 22002695748150L;
                        var28_17 = v0 ^ 84668865612813L;
                        var30_18 = v0 ^ 17241045138896L;
                        var32_19 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)var4_2);
                        
                        v1 = this;
                        if (var32_19 == null) break block13;
                        v2 = new Object[1];
                        v2[0] = var20_13;
                        if (v1.m.d(v2)) {
                        }
                        ** GOTO lbl174
                    
                        v4 = new Object[1];
                        v4[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var4_2);
                        this.g = ClientComponent19.a(v4);
                        v5 = new Object[5];
                        v5[4] = Float.valueOf(var6_6);
                        v5[3] = var3_5;
                        v5[2] = var2_4;
                        v5[1] = var7_3;
                        v5[0] = var10_8;
                        super.a(v5);
                        this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var4_2);
                        v6 = new Object[6];
                        v6[5] = this.j;
                        v6[4] = this.g;
                        v6[3] = this.f;
                        v6[2] = this.e;
                        v6[1] = var14_10;
                        v6[0] = this.d;
                        FloatState5.g(v6);
                        v7 = new Object[1];
                        v7[0] = var22_14;
                        v8 = new Object[1];
                        v8[0] = var22_14;
                        v9 = new Object[1];
                        v9[0] = var8_7;
                        v10 = new Object[5];
                        v10[4] = var24_15;
                        v10[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                        v10[2] = this.e + this.g / 2.0 - ClientAccessor23.a(v8).h(v9) / 2.0;
                        v10[1] = this.d + 6.0 * ClientComponent19.a;
                        v10[0] = "Manage " + this.b;
                        ClientAccessor23.a(v7).j(v10);
                        var33_20 = 0.0;
                        
                        v11 = new Object[1];
                        v11[0] = var18_12;
                        if (!this.m.b(v11)) break block14;
                    
                        var35_21 = this.g / 9.0;
                        var37_22 = this.d + this.f - ClientComponent19.a * 6.0 - var35_21;
                        
                        
                        if (!this.m.c(new Object[0])) break block15;
                    
                        v14 = new Object[8];
                        v14[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                        v14[6] = var12_9;
                        v14[5] = var35_21 / 2.0;
                        v14[4] = (int)ClientComponent19.o;
                        v14[3] = var35_21 * 5.0;
                        v14[2] = var35_21;
                        v14[1] = this.e + var35_21 * 2.0;
                        v14[0] = var37_22;
                        FloatState5.n(v14);
                        break block16;
                    
                    }
                    v17 = new Object[5];
                    v17[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                    v17[3] = var35_21;
                    v17[2] = this.e + var35_21 * 2.0;
                    v17[1] = var37_22;
                    v17[0] = var28_17;
                    FloatState5.p(v17);
                    v18 = new Object[5];
                    v18[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                    v18[3] = var35_21;
                    v18[2] = this.e + var35_21 * 4.0;
                    v18[1] = var37_22;
                    v18[0] = var28_17;
                    FloatState5.p(v18);
                    v19 = new Object[5];
                    v19[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                    v19[3] = var35_21;
                    v19[2] = this.e + var35_21 * 6.0;
                    v19[1] = var37_22;
                    v19[0] = var28_17;
                    FloatState5.p(v19);
                }
                var33_20 = ClientComponent19.a * 6.0 + var35_21 / 2.0;
            }
            v20 = new Object[1];
            v20[0] = var30_18;
            v21 = new Object[1];
            v21[0] = var26_16;
            v22 = new Object[4];
            v22[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
            v22[2] = var16_11;
            v22[1] = this.e + this.g * 0.5 - GuiIcon.PLAYERS.b(v21) * 0.5;
            v22[0] = this.d + this.f - ClientComponent19.a * 6.0 - var33_20 - GuiIcon.PLAYERS.a(v20);
            GuiIcon.PLAYERS.a(v22);
            
            return;
lbl174:
            // 1 sources

            v1 = this;
        
        }
        v1.g = 0.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        block31: {
            long l;
            int n;
            double d;
            double d2;
            block32: {
                boolean bl2;
                d2 = (Double)objectArray[0];
                d = (Double)objectArray[1];
                long l2 = (Long)objectArray[2];
                n = (Integer)objectArray[3];
                long l3 = l2;
                long l4 = l3 ^ 0xC7E63551D16L;
                long l5 = l3 ^ 0x7AF7606A4840L;
                long l6 = l3 ^ 0x309880A020C9L;
                long l7 = l3 ^ 0x2823D7C3400CL;
                l = l3 ^ 0L;
                long l8 = l3 ^ 0x11E6752DD54AL;
                CallSite callSite = ZkmStringPool.a("r", (long)194776995417134371L, (long)l2);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l7;
                bl = this.m.d(objectArray2);
                if (callSite == null) break block31;
            
                {
                    if (!bl) break block32;
                    Object[] objectArray3 = new Object[7];
                    objectArray3[6] = this.g;
                    objectArray3[5] = this.f;
                    objectArray3[4] = l5;
                    objectArray3[3] = this.e;
                    objectArray3[2] = this.d;
                    objectArray3[1] = d;
                    objectArray3[0] = d2;
                    bl2 = ClientComponent19.f(objectArray3);
                }
                if (!bl2) break block32;
                if (n == 0) {
                    ClientComponent19.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l8;
                    objectArray4[0] = new SettingsPopup2(l4, this.m);
                    ClickGuiScreen.j.a(objectArray4);
                    return true;
                }
                
                
                if (n != 1) break block32;
            
            
                {
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l6;
                    if (!this.m.b(objectArray5)) break block32;
                }
                this.m.c(new Object[]{!this.m.c(new Object[0])});
                return true;
            }
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = n;
            objectArray6[2] = l;
            objectArray6[1] = d;
            objectArray6[0] = d2;
            bl = super.a(objectArray6);
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = 0x66A7678B994FL ^ 0x56B96D7A9352L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2700514617523833786L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                o = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

