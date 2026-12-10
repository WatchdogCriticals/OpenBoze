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
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class TextDisplayElement
extends ClientComponent12 {
    private static String g;
    private static final long i;

    public TextDisplayElement(String string, double d, double d2, double d3, double d4) {
        super(string, d, d2, d3, d4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        double d;
        double d2;
        long l;
        long l2;
        block7: {
            TextDisplayElement textDisplayElement;
            block5: {
                block6: {
                    l2 = (Long)objectArray[0];
                    GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                    ((Integer)objectArray[2]).intValue();
                    ((Integer)objectArray[3]).intValue();
                    float f = ((Float)objectArray[4]).floatValue();
                    long l3 = l2;
                    long l4 = l3 ^ 0x49959C6B0B8AL;
                    long l5 = l3 ^ 0x24A4D9B4FF87L;
                    long l6 = l3 ^ 0x5604F98B5F4AL;
                    long l7 = l3 ^ 0x19E68E44840DL;
                    long l8 = l3 ^ 0x56E84FD6719CL;
                    l = l3 ^ 0x7C324A965E9FL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4302880648032951184L, (long)l2);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l7;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l7;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l4;
                    Object[] objectArray5 = new Object[5];
                    objectArray5[4] = l8;
                    objectArray5[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l2);
                    objectArray5[2] = this.d + this.f / 2.0 - ClientAccessor23.a(objectArray3).h(objectArray4) / 2.0;
                    objectArray5[1] = this.c + 6.0 * a;
                    objectArray5[0] = this.b;
                    ClientAccessor23.a(objectArray2).j(objectArray5);
                    CallSite callSite2 = callSite;
                    
                    Object[] objectArray6 = new Object[8];
                    objectArray6[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4515589264424305922L, (long)l2);
                    objectArray6[6] = l6;
                    objectArray6[5] = this.f * 0.8;
                    objectArray6[4] = (int)i;
                    objectArray6[3] = this.f * 0.6;
                    objectArray6[2] = this.f * 1.2;
                    objectArray6[1] = this.d + this.f * 0.2;
                    objectArray6[0] = this.c + this.e - 6.0 * a - this.f * 1.2;
                    FloatState5.n(objectArray6);
                    d2 = this.c + this.e - 6.0 * a;
                    textDisplayElement = this;
                    if (callSite2 == null) break block5;
                
                    {
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l5;
                        if (!textDisplayElement.e(objectArray7)) break block6;
                    }
                    d = this.f * 0.5;
                    break block7;
                }
                textDisplayElement = this;
            }
            d = textDisplayElement.f * 1.1;
        }
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l2);
        objectArray8[3] = this.f * 0.4;
        objectArray8[2] = this.d + this.f * 0.3;
        objectArray8[1] = d2 - d;
        objectArray8[0] = l;
        FloatState5.p(objectArray8);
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
        block14: {
            long l;
            int n;
            double d;
            double d2;
            block15: {
                long l2 = (Long)objectArray[0];
                d2 = (Double)objectArray[1];
                d = (Double)objectArray[2];
                n = (Integer)objectArray[3];
                long l3 = l2;
                long l4 = l3 ^ 0x2FC5E9506FB5L;
                long l5 = l3 ^ 0x3712A4E32D0DL;
                long l6 = l3 ^ 0xBF4200EC29AL;
                l = l3 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)1640167262176425722L, (long)l2);
                
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = this.f;
                objectArray2[5] = this.e;
                objectArray2[4] = l4;
                objectArray2[3] = this.d;
                objectArray2[2] = this.c;
                objectArray2[1] = d;
                objectArray2[0] = d2;
                bl = TextDisplayElement.d(objectArray2);
                if (callSite == null) break block14;
            
                {
                    if (!bl) break block15;
                    if (n != 0) break block15;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l5;
                boolean bl2 = this.e(objectArray3);
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = !bl2;
                objectArray4[0] = l6;
                this.b(objectArray4);
                TextDisplayElement.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                return true;
            }
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = n;
            objectArray5[2] = d;
            objectArray5[1] = d2;
            objectArray5[0] = l;
            bl = super.a(objectArray5);
        }
        return bl;
    }

    public abstract void b(Object[] var1);

    public abstract boolean e(Object[] var1);

    public static void b(String string) {
        g = string;
    }

    public static String b() {
        return g;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = 0x2D34E6196C3BL ^ 0x283ED5C54C8AL;
        if (ZkmStringPool.a("r", (long)2761655393475888746L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)"MlSo2b", (long)2614369105426365795L, (long)l);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -2311882080706686701L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                i = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

