/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent12;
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
public abstract class GuiElement36
extends ClientComponent12 {
    private static final long m;

    public GuiElement36(String string, double d, double d2, double d3, double d4) {
        super(string, d, d2, d3, d4);
    }

    @Override
    public void a(Object[] objectArray) {
        double d;
        int n;
        double d2;
        double d3;
        double d4;
        double d5;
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
        
        d5 = this.c;
        d4 = this.d;
        d3 = this.e;
        d2 = this.f;
        n = (int)m;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)-4215122845185202313L, (long)l) != false ? a * 6.0 : 0.0;
    
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4060903305017677489L, (long)l);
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
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = this.b;
        objectArray5[0] = l5;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l6;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l3;
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = l7;
        objectArray8[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray8[2] = this.d + this.f * 0.5 - ClientAccessor23.a(objectArray6).h(objectArray7) * 0.5;
        objectArray8[1] = this.c + this.e * 0.5 - ClientAccessor23.a(objectArray4).f(objectArray5) * 0.5;
        objectArray8[0] = this.b;
        ClientAccessor23.a(objectArray3).j(objectArray8);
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
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        int n = (Integer)objectArray[3];
        long l2 = l;
        long l3 = l2 ^ 0x2FC5E9506FB5L;
        long l4 = l2 ^ 0x20052BB84800L;
        CallSite callSite = ZkmStringPool.a("r", (long)1640167262176425722L, (long)l);
        
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = this.f;
        objectArray2[5] = this.e;
        objectArray2[4] = l3;
        objectArray2[3] = this.d;
        objectArray2[2] = this.c;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        bl = GuiElement36.d(objectArray2);
        if (callSite == null) return bl;
    
        {
            if (!bl) return false;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = n;
        this.b(objectArray3);
        return true;
    }

    public abstract void b(Object[] var1);

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = 0x311EF8E59CB6L ^ 0x3035D41E96C6L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -7289425227810269436L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                m = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

