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

import dev.boze.api.option.ParentOption;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper5;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.ClientAccessor8;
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
public class SettingElement1
extends GuiHelper5
implements MinecraftAccessor {
    public final ParentOption m;
    public boolean n = false;
    private static final long o;

    public SettingElement1(ParentOption parentOption, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(parentOption, guiHelper4, d, d2, d3, d4);
        this.m = parentOption;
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
        block13: {
            block14: {
                SettingElement1 settingElement1;
                CallSite callSite;
                long l3;
                block12: {
                    l2 = (Long)objectArray[0];
                    GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                    int n = (Integer)objectArray[2];
                    int n2 = (Integer)objectArray[3];
                    float f = ((Float)objectArray[4]).floatValue();
                    long l4 = l2;
                    long l5 = l4 ^ 0x78A65755D918L;
                    l3 = l4 ^ 0x673732B58DD8L;
                    long l6 = l4 ^ 0x7AA03220802L;
                    long l7 = l4 ^ 0x357FA65B455L;
                    long l8 = l4 ^ 0x28D5457A569FL;
                    long l9 = l4 ^ 0x67DB84E8A30EL;
                    long l10 = l4 ^ 0L;
                    l = l4 ^ 0x4D0181A88C0DL;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l2);
                    this.g = SettingElement1.a(objectArray2);
                    Object[] objectArray3 = new Object[5];
                    objectArray3[4] = Float.valueOf(f);
                    objectArray3[3] = n2;
                    objectArray3[2] = n;
                    objectArray3[1] = guiGraphicsExtractor;
                    objectArray3[0] = l10;
                    super.a(objectArray3);
                    CallSite callSite2 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)l2);
                    this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l2);
                    Object[] objectArray4 = new Object[6];
                    objectArray4[5] = this.j;
                    objectArray4[4] = this.g;
                    objectArray4[3] = this.f;
                    objectArray4[2] = this.e;
                    objectArray4[1] = l6;
                    objectArray4[0] = this.d;
                    FloatState5.g(objectArray4);
                    callSite = callSite2;
                    
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l8;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l8;
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l5;
                    Object[] objectArray8 = new Object[5];
                    objectArray8[4] = l9;
                    objectArray8[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l2);
                    objectArray8[2] = this.e + this.g / 2.0 - ClientAccessor23.a(objectArray6).h(objectArray7) / 2.0;
                    objectArray8[1] = this.d + a * 3.0;
                    objectArray8[0] = this.i.name;
                    ClientAccessor23.a(objectArray5).j(objectArray8);
                    settingElement1 = this;
                    if (callSite == null) break block12;
                
                    {
                        Object[] objectArray9 = new Object[2];
                        objectArray9[1] = settingElement1.m;
                        objectArray9[0] = l7;
                        if (!ClientAccessor8.a(objectArray9)) return;
                    }
                    settingElement1 = this;
                }
                d2 = settingElement1.g / 9.0;
                d = this.d + this.f - a * 6.0 - d2;
                
                if (callSite == null) break block13;
            
                {
                    if (!this.n) break block14;
                }
                Object[] objectArray10 = new Object[8];
                objectArray10[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l2);
                objectArray10[6] = l3;
                objectArray10[5] = d2 / 2.0;
                objectArray10[4] = (int)o;
                objectArray10[3] = d2 * 5.0;
                objectArray10[2] = d2;
                objectArray10[1] = this.e + d2 * 2.0;
                objectArray10[0] = d;
                FloatState5.n(objectArray10);
                return;
            }
            Object[] objectArray11 = new Object[5];
            objectArray11[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l2);
            objectArray11[3] = d2;
            objectArray11[2] = this.e + d2 * 2.0;
            objectArray11[1] = d;
            objectArray11[0] = l;
            FloatState5.p(objectArray11);
            Object[] objectArray12 = new Object[5];
            objectArray12[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l2);
            objectArray12[3] = d2;
            objectArray12[2] = this.e + d2 * 4.0;
            objectArray12[1] = d;
            objectArray12[0] = l;
            FloatState5.p(objectArray12);
        }
        Object[] objectArray13 = new Object[5];
        objectArray13[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l2);
        objectArray13[3] = d2;
        objectArray13[2] = this.e + d2 * 6.0;
        objectArray13[1] = d;
        objectArray13[0] = l;
        FloatState5.p(objectArray13);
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
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        ((Integer)objectArray[3]).intValue();
        long l2 = l;
        long l3 = l2 ^ 0x7AF7606A4840L;
        long l4 = l2 ^ 0x12504D21A030L;
        CallSite callSite = ZkmStringPool.a("r", (long)194776995417134371L, (long)l);
        
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = this.g;
        objectArray2[5] = this.f;
        objectArray2[4] = l3;
        objectArray2[3] = this.e;
        objectArray2[2] = this.d;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        bl = SettingElement1.f(objectArray2);
        if (callSite == null) return bl;
    
        {
            if (!bl) return false;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = this.m;
            objectArray3[0] = l4;
            if (!ClientAccessor8.a(objectArray3)) return false;
        }
        this.n = !this.n;
        SettingElement1.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = 0x79B9D73D8EACL ^ 0x5AF35B38E981L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 6091129011030816285L;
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

