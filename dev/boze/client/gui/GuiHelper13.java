/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper3;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiHelper13
extends GuiHelper3 {
    private final ValueSetting4 m;
    private static final long n;

    public GuiHelper13(ValueSetting4 valueSetting4, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(valueSetting4, guiHelper4, d, d2, d3, d4);
        this.m = valueSetting4;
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
        block20: {
            block19: {
                var4_2 = (Long)var1_1[0];
                var3_3 = (GuiGraphicsExtractor)var1_1[1];
                var6_4 = (Integer)var1_1[2];
                var7_5 = (Integer)var1_1[3];
                var2_6 = ((Float)var1_1[4]).floatValue();
                v0 = var4_2;
                var8_7 = v0 ^ 132655825148184L;
                var10_8 = v0 ^ 0L;
                var12_9 = v0 ^ 113486771621336L;
                var14_10 = v0 ^ 8426778396674L;
                var16_11 = v0 ^ 36967721219244L;
                var18_12 = v0 ^ 62828401087593L;
                var20_13 = v0 ^ 44896458790559L;
                var22_14 = v0 ^ 114192525337358L;
                var24_15 = v0 ^ 84668865612813L;
                var26_16 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)var4_2);
                
                v1 = this;
            
                {
                    v6 = new Object[1];
                    v6[0] = var18_12;
                    if (!v1.m.d(v6)) ** GOTO lbl156
                    v7 = new Object[1];
                    v7[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var4_2);
                    this.g = GuiHelper13.a(v7);
                    v8 = new Object[5];
                    v8[4] = Float.valueOf(var2_6);
                    v8[3] = var7_5;
                    v8[2] = var6_4;
                    v8[1] = var3_3;
                    v8[0] = var10_8;
                    super.a(v8);
                    this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var4_2);
                    v9 = new Object[6];
                    v9[5] = this.j;
                    v9[4] = this.g;
                    v9[3] = this.f;
                    v9[2] = this.e;
                    v9[1] = var14_10;
                    v9[0] = this.d;
                    FloatState5.g(v9);
                    v10 = new Object[1];
                    v10[0] = var20_13;
                    v11 = new Object[1];
                    v11[0] = var20_13;
                    v12 = new Object[1];
                    v12[0] = var8_7;
                    v13 = new Object[5];
                    v13[4] = var22_14;
                    v13[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                    v13[2] = this.e + this.g / 2.0 - ClientAccessor23.a(v11).h(v12) / 2.0;
                    v13[1] = this.d + 6.0 * GuiHelper13.a;
                    v13[0] = this.b;
                    ClientAccessor23.a(v10).j(v13);
                    v14 = this;
                }
                v15 = new Object[1];
                v15[0] = var16_11;
                if (v14.m.b(v15) == false) return;
                var27_17 = this.g / 9.0;
                var29_18 = this.d + this.f - GuiHelper13.a * 6.0 - var27_17;
                
                
                if (!this.m.c(new Object[0])) break block19;
            
                v17 = new Object[8];
                v17[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                v17[6] = var12_9;
                v17[5] = var27_17 / 2.0;
                v17[4] = (int)GuiHelper13.n;
                v17[3] = var27_17 * 5.0;
                v17[2] = var27_17;
                v17[1] = this.e + var27_17 * 2.0;
                v17[0] = var29_18;
                FloatState5.n(v17);
                break block20;
            
            }
            v20 = new Object[5];
            v20[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
            v20[3] = var27_17;
            v20[2] = this.e + var27_17 * 2.0;
            v20[1] = var29_18;
            v20[0] = var24_15;
            FloatState5.p(v20);
            v21 = new Object[5];
            v21[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
            v21[3] = var27_17;
            v21[2] = this.e + var27_17 * 4.0;
            v21[1] = var29_18;
            v21[0] = var24_15;
            FloatState5.p(v21);
            v22 = new Object[5];
            v22[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
            v22[3] = var27_17;
            v22[2] = this.e + var27_17 * 6.0;
            v22[1] = var29_18;
            v22[0] = var24_15;
            FloatState5.p(v22);
        }
        
        return;
lbl156:
        // 1 sources

        v23 = this;
    
        v23.g = 0.0;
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
        block22: {
            long l;
            int n;
            double d;
            double d2;
            block23: {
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
                bl = this.m.d(objectArray2);
                if (callSite == null) break block22;
            
                {
                    if (!bl) break block23;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l5;
                    bl2 = this.m.b(objectArray3);
                }
                if (bl2) {
                    Object[] objectArray4 = new Object[7];
                    objectArray4[6] = this.g;
                    objectArray4[5] = this.f;
                    objectArray4[4] = l4;
                    objectArray4[3] = this.e;
                    objectArray4[2] = this.d;
                    objectArray4[1] = d;
                    objectArray4[0] = d2;
                    if (GuiHelper13.f(objectArray4)) {
                        this.m.c(new Object[]{!this.m.c(new Object[0])});
                        return true;
                    }
                }
            }
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = n;
            objectArray5[2] = l;
            objectArray5[1] = d;
            objectArray5[0] = d2;
            bl = super.a(objectArray5);
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = 0x1368FE48DA72L ^ 0x6D7E698D5A9AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 6616303868567167781L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                GuiHelper13.n = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

