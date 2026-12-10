/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.util.Mth
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.GuiElement26;
import dev.boze.client.gui.popups.HSBPopup2;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import java.util.Objects;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiElement32
extends GuiElement26 {
    public final LYr4ZbCryptoHelper g;

    public GuiElement32(HSBPopup2 hSBPopup2, String string, double d, double d2, double d3, double d4, LYr4ZbCryptoHelper lYr4ZbCryptoHelper) {
        this.g = lYr4ZbCryptoHelper;
        Objects.requireNonNull(hSBPopup2);
        super(string, d, d2, d3, d4);
    }

    @Override
    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        float f = ((Float)objectArray[1]).floatValue();
        this.g.i = f;
    }

    @Override
    public float a(Object[] objectArray) {
        return this.g.i;
    }

    @Override
    public float b(Object[] objectArray) {
        return 0.0f;
    }

    @Override
    public float c(Object[] objectArray) {
        return 1.0f;
    }

    @Override
    public float d(Object[] objectArray) {
        return 0.01f;
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.g.i = 0.0f;
    }

    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        ((Integer)objectArray[3]).intValue();
        float f = ((Float)objectArray[4]).floatValue();
        long l2 = l;
        long l3 = l2 ^ 0x49959C6B0B8AL;
        long l4 = l2 ^ 0x5604F98B5F4AL;
        long l5 = l2 ^ 0x1F3645FFA5B2L;
        long l6 = l2 ^ 0x19E68E44840DL;
        long l7 = l2 ^ 0x56E84FD6719CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l6;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = l7;
        objectArray5[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray5[2] = this.d + this.f * 0.33 - ClientAccessor23.a(objectArray3).h(objectArray4) / 2.0;
        objectArray5[1] = this.c + 6.0 * a;
        objectArray5[0] = this.b;
        ClientAccessor23.a(objectArray2).j(objectArray5);
        String string = String.format("%.0f", Float.valueOf(this.a(new Object[0]) * 360.0f));
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l6;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l6;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = string;
        objectArray8[0] = l5;
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l6;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l3;
        Object[] objectArray11 = new Object[5];
        objectArray11[4] = l7;
        objectArray11[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray11[2] = this.d + this.f * 0.25 - ClientAccessor23.a(objectArray9).h(objectArray10) / 2.0;
        objectArray11[1] = this.c + this.e - 6.0 * a - ClientAccessor23.a(objectArray7).f(objectArray8);
        objectArray11[0] = string;
        ClientAccessor23.a(objectArray6).j(objectArray11);
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l6;
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l6;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l3;
        Object[] objectArray15 = new Object[5];
        objectArray15[4] = l7;
        objectArray15[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray15[2] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray13).h(objectArray14) / 2.0;
        objectArray15[1] = this.c + 6.0 * a;
        objectArray15[0] = "-";
        ClientAccessor23.a(objectArray12).j(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l6;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l6;
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = "+";
        objectArray18[0] = l5;
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l6;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l3;
        Object[] objectArray21 = new Object[5];
        objectArray21[4] = l7;
        objectArray21[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray21[2] = this.d + this.f * 0.7 - ClientAccessor23.a(objectArray19).h(objectArray20) / 2.0;
        objectArray21[1] = this.c + this.e - 6.0 * a - ClientAccessor23.a(objectArray17).f(objectArray18);
        objectArray21[0] = "+";
        ClientAccessor23.a(objectArray16).j(objectArray21);
        Object[] objectArray22 = new Object[8];
        objectArray22[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4128159747773466618L, (long)l);
        objectArray22[6] = l4;
        objectArray22[5] = a;
        objectArray22[4] = 15;
        objectArray22[3] = a * 2.0;
        objectArray22[2] = this.e - 24.0 * a;
        objectArray22[1] = this.d + this.f * 0.75 - a;
        objectArray22[0] = this.c + 12.0 * a;
        FloatState5.n(objectArray22);
        Object[] objectArray23 = new Object[8];
        objectArray23[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4514700818758332461L, (long)l);
        objectArray23[6] = l4;
        objectArray23[5] = a;
        objectArray23[4] = 15;
        objectArray23[3] = a * 2.0;
        objectArray23[2] = (this.e - 26.0 * a) * (double)Mth.clamp((float)((this.a(new Object[0]) - this.b(new Object[0])) / (this.c(new Object[0]) - this.b(new Object[0]))), (float)0.0f, (float)1.0f) + a * 2.0;
        objectArray23[1] = this.d + this.f * 0.75 - a;
        objectArray23[0] = this.c + 12.0 * a;
        FloatState5.n(objectArray23);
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

