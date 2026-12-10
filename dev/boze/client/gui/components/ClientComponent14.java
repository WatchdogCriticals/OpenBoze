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
import dev.boze.client.gui.popups.ChoosePopup2;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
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
public class ClientComponent14
extends GuiHelper3
implements MinecraftAccessor {
    private final ClientColorBindingImpl m;
    private double n = 0.0;
    private static final long o;

    public ClientComponent14(ClientColorBindingImpl clientColorBindingImpl, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(clientColorBindingImpl, guiHelper4, d, d2, d3, d4);
        this.m = clientColorBindingImpl;
        this.n = d4;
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
            block15: {
                block14: {
                    var6_2 = (Long)var1_1[0];
                    var4_3 = (GuiGraphicsExtractor)var1_1[1];
                    var5_4 = (Integer)var1_1[2];
                    var3_5 = (Integer)var1_1[3];
                    var2_6 = ((Float)var1_1[4]).floatValue();
                    v0 = var6_2;
                    var8_7 = v0 ^ 132655825148184L;
                    var10_8 = v0 ^ 0L;
                    var12_9 = v0 ^ 113486771621336L;
                    var14_10 = v0 ^ 8426778396674L;
                    var16_11 = v0 ^ 36967721219244L;
                    var18_12 = v0 ^ 62828401087593L;
                    var20_13 = v0 ^ 44896458790559L;
                    var22_14 = v0 ^ 114192525337358L;
                    var24_15 = v0 ^ 103088533407197L;
                    var26_16 = v0 ^ 84668865612813L;
                    var28_17 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)var6_2);
                    
                    v1 = new Object[1];
                    v1[0] = var18_12;
                    if (this.m.d(v1)) {
                    }
                    ** GOTO lbl169
                
                    v3 = new Object[1];
                    v3[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var6_2);
                    this.n = this.g = ClientComponent14.a(v3);
                    v4 = new Object[5];
                    v4[4] = Float.valueOf(var2_6);
                    v4[3] = var3_5;
                    v4[2] = var5_4;
                    v4[1] = var4_3;
                    v4[0] = var10_8;
                    super.a(v4);
                    this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var6_2);
                    v5 = new Object[6];
                    v5[5] = this.j;
                    v5[4] = this.g;
                    v5[3] = this.f;
                    v5[2] = this.e;
                    v5[1] = var14_10;
                    v5[0] = this.d;
                    FloatState5.g(v5);
                    v6 = new Object[1];
                    v6[0] = var20_13;
                    v7 = new Object[1];
                    v7[0] = var20_13;
                    v8 = new Object[1];
                    v8[0] = var8_7;
                    v9 = new Object[5];
                    v9[4] = var22_14;
                    v9[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                    v9[2] = this.e + this.n / 2.0 - ClientAccessor23.a(v7).h(v8) / 2.0;
                    v9[1] = this.d + 6.0 * ClientComponent14.a;
                    v9[0] = this.b;
                    ClientAccessor23.a(v6).j(v9);
                    var29_18 = 0.0;
                    
                    v10 = new Object[1];
                    v10[0] = var16_11;
                    if (!this.m.b(v10)) break block13;
                
                    var31_19 = this.n / 9.0;
                    var33_20 = this.d + this.f - ClientComponent14.a * 6.0 - var31_19;
                    
                    
                    if (!this.m.c(new Object[0])) break block14;
                
                    v13 = new Object[8];
                    v13[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                    v13[6] = var12_9;
                    v13[5] = var31_19 / 2.0;
                    v13[4] = (int)ClientComponent14.o;
                    v13[3] = var31_19 * 5.0;
                    v13[2] = var31_19;
                    v13[1] = this.e + var31_19 * 2.0;
                    v13[0] = var33_20;
                    FloatState5.n(v13);
                    break block15;
                
                }
                v16 = new Object[5];
                v16[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                v16[3] = var31_19;
                v16[2] = this.e + var31_19 * 2.0;
                v16[1] = var33_20;
                v16[0] = var26_16;
                FloatState5.p(v16);
                v17 = new Object[5];
                v17[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                v17[3] = var31_19;
                v17[2] = this.e + var31_19 * 4.0;
                v17[1] = var33_20;
                v17[0] = var26_16;
                FloatState5.p(v17);
                v18 = new Object[5];
                v18[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                v18[3] = var31_19;
                v18[2] = this.e + var31_19 * 6.0;
                v18[1] = var33_20;
                v18[0] = var26_16;
                FloatState5.p(v18);
            }
            var29_18 = ClientComponent14.a * 6.0 + var31_19 / 2.0;
        }
        
        v19 = new Object[7];
        v19[6] = Float.valueOf(1.0f);
        v19[5] = this.m.a((Object[])new Object[0]).b;
        v19[4] = ClientComponent14.a * 6.0;
        v19[3] = var24_15;
        v19[2] = ClientComponent14.a * 6.0;
        v19[1] = this.e + this.n * 0.5 - ClientComponent14.a * 3.0;
        v19[0] = this.d + this.f - ClientComponent14.a * 12.0 - var29_18;
        FloatState5.j(v19);
        return;
lbl169:
        // 1 sources

        v20 = this;
    
        v20.g = 0.0;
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
                long l4 = l3 ^ 0x7AF7606A4840L;
                long l5 = l3 ^ 0x794DAEC776BL;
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
                    objectArray3[6] = this.n;
                    objectArray3[5] = this.f;
                    objectArray3[4] = l4;
                    objectArray3[3] = this.e;
                    objectArray3[2] = this.d;
                    objectArray3[1] = d;
                    objectArray3[0] = d2;
                    bl2 = ClientComponent14.f(objectArray3);
                }
                if (!bl2) break block32;
                if (n == 0) {
                    ClientComponent14.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l8;
                    objectArray4[0] = new ChoosePopup2(this.m, l5);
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
        long l = 0x2D9583CB8B14L ^ 0x5E9C18302468L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 6710443237903350723L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                o = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

