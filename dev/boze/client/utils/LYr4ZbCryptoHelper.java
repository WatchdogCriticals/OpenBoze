/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.Tag
 */
package dev.boze.client.utils;

import dev.boze.api.render.ClientColorBinding;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.utils.data.ClientData25;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class LYr4ZbCryptoHelper
extends ClientComponent79 {
    public static final HashMap c;
    private final ClientData25 d;
    public final ArrayList e;
    public final String f;
    public boolean g;
    public boolean h;
    public float i;
    public float j;
    public float k;
    public float l;
    private static final long n;
    private static final Map q;
    private static final long r;

    public LYr4ZbCryptoHelper(String string) {
        this.e = new ArrayList();
        this.k = 1.0f;
        this.d = new ClientData25(this);
        this.f = string;
    }

    public LYr4ZbCryptoHelper(long l, String string, CompoundTag compoundTag) {
        long l2 = (l = n ^ l) ^ 0x44DE77E82D58L;
        this.e = new ArrayList();
        this.k = 1.0f;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = compoundTag;
        this.a(objectArray);
        this.d = new ClientData25(this);
        this.f = string;
    }

    @Override
    public void a(Object[] objectArray) {
        ClientColorBinding clientColorBinding = (ClientColorBinding)objectArray[0];
        c.put(this.f, this);
        super.a(new Object[]{clientColorBinding});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        LYr4ZbCryptoHelper lYr4ZbCryptoHelper;
        long l = (Long)objectArray[0];
        ClientColorBinding clientColorBinding = (ClientColorBinding)objectArray[1];
        long l2 = l;
        long l3 = l2 ^ 0L;
        long l4 = l2 ^ 0x62A19EDAA0E5L;
        CallSite callSite = ZkmStringPool.a("r", (long)4480798460755525888L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = clientColorBinding;
        objectArray2[0] = l3;
        super.b(objectArray2);
        CallSite callSite2 = callSite;
        
        lYr4ZbCryptoHelper = this;
        if (callSite2 == null) return;
    
        {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            if (super.a(objectArray3)) return;
        }
        lYr4ZbCryptoHelper = c.remove(this.f);
    }

    @Override
    public IntState5 a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.d;
    }

    public String toString() {
        long l = n ^ 0x428260BE71F5L;
        long l2 = l ^ 0x46E89A9CDAD9L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        float f = this.l;
        float f2 = this.k;
        float f3 = this.j;
        float f4 = this.i;
        boolean bl = this.h;
        boolean bl2 = this.g;
        String string = this.a(objectArray);
        return "GradientColor{colors=Colors{" + string + ", hsb=" + bl2 + ", mirror=" + bl + ", angle=" + f4 + ", spin=" + f3 + ", scale=" + f2 + ", motion=" + f + "}";
    }

    private String a(Object[] objectArray) {
        StringBuilder stringBuilder;
        StringBuilder stringBuilder2;
        block4: {
            long l = (Long)objectArray[0];
            l = n ^ l;
            stringBuilder2 = new StringBuilder();
            CallSite callSite = ZkmStringPool.a("r", (long)-5966564941970157028L, (long)l);
            for (IntState5 intState5 : this.e) {
                
                stringBuilder = stringBuilder2.append(intState5.toString()).append(", ");
                if (callSite != null) {
                    continue;
                }
                break block4;
            
            }
            stringBuilder = stringBuilder2;
        }
        return stringBuilder.substring(0, stringBuilder2.length() - 2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        int n;
        CallSite callSite;
        long l;
        block62: {
            LYr4ZbCryptoHelper lYr4ZbCryptoHelper;
            block61: {
                block60: {
                    block58: {
                        block59: {
                            block57: {
                                LYr4ZbCryptoHelper lYr4ZbCryptoHelper2;
                                block55: {
                                    block56: {
                                        Object object2;
                                        block53: {
                                            block54: {
                                                Object object3;
                                                block51: {
                                                    block52: {
                                                        l = LYr4ZbCryptoHelper.n ^ 0x2ADC98998D91L;
                                                        callSite = ZkmStringPool.a("r", (long)-7576213339205867019L, (long)l);
                                                        
                                                        object3 = this;
                                                        if (callSite == null) break block51;
                                                    
                                                        {
                                                            if (object3 != object) break block52;
                                                            return true;
                                                        }
                                                    }
                                                    object3 = object;
                                                }
                                                
                                                if (object3 == null) return false;
                                            
                                                {
                                                    object2 = this.getClass();
                                                    if (callSite == null) break block53;
                                                    if (object2 == object.getClass()) break block54;
                                                    return false;
                                                }
                                            }
                                            object2 = object;
                                        }
                                        lYr4ZbCryptoHelper = (LYr4ZbCryptoHelper)object2;
                                        
                                        lYr4ZbCryptoHelper2 = this;
                                        if (callSite == null) break block55;
                                    
                                        {
                                            if (lYr4ZbCryptoHelper2 != lYr4ZbCryptoHelper) break block56;
                                            return true;
                                        }
                                    }
                                    lYr4ZbCryptoHelper2 = this;
                                }
                                
                                n = lYr4ZbCryptoHelper2.g;
                                if (callSite == null) break block57;
                            
                                {
                                    if (n != lYr4ZbCryptoHelper.g) return 0 != 0;
                                }
                                float f = this.i - lYr4ZbCryptoHelper.i;
                                n = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                            }
                            
                            if (callSite == null) break block58;
                        
                            {
                                if (n == 0) break block59;
                                float f = this.j - lYr4ZbCryptoHelper.j;
                                if ((f == 0.0f ? 0 : (f > 0.0f ? 1 : -1)) != false) return 0 != 0;
                            }
                        }
                        n = this.h;
                    }
                    
                    if (callSite == null) break block60;
                
                    {
                        if (n != lYr4ZbCryptoHelper.h) return 0 != 0;
                    }
                    n = Float.compare(this.k, lYr4ZbCryptoHelper.k);
                }
                
                if (callSite == null) break block61;
            
                {
                    if (n != 0) return 0 != 0;
                }
                n = Float.compare(this.l, lYr4ZbCryptoHelper.l);
            }
            
            if (callSite == null) break block62;
        
            {
                if (n != 0) return 0 != 0;
            }
            n = Objects.equals(this.e, lYr4ZbCryptoHelper.e) ? 1 : 0;
        }
        
        if (callSite == null) return n != 0;
        if (n == 0) return 0 != 0;
        return 1 != 0;
    
    }

    public int hashCode() {
        Object[] objectArray = new Object[(int)r];
        objectArray[0] = this.e;
        objectArray[1] = this.g;
        objectArray[2] = Float.valueOf(this.i);
        objectArray[3] = this.h;
        objectArray[4] = Float.valueOf(this.k);
        objectArray[5] = Float.valueOf(this.l);
        return Objects.hash(objectArray);
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        CompoundTag compoundTag;
        CompoundTag compoundTag2;
        long l;
        block7: {
            l = (Long)objectArray[0];
            long l2 = l ^ 0L;
            compoundTag2 = new CompoundTag();
            CallSite callSite = ZkmStringPool.a("r", (long)4447204535731110553L, (long)l);
            compoundTag2.putInt("type", 2);
            CallSite callSite2 = callSite;
            ListTag listTag = new ListTag();
            for (IntState5 intState5 : this.e) {
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                listTag.add((Object)intState5.e(objectArray2));
                if (callSite2 != null) {
                    continue;
                }
                break block7;
            
            }
            compoundTag2.put("colors", (Tag)listTag);
            compoundTag2.putBoolean("hsb", this.g);
            compoundTag2.putBoolean("mirror", this.h);
            compoundTag2.putFloat("angle", this.i);
            compoundTag2.putFloat("spin", this.j);
            compoundTag2.putFloat("scale", this.k);
            compoundTag2.putFloat("motion", this.l);
        }
        
        compoundTag = compoundTag2;
        if (ZkmStringPool.a("r", (long)4587599404936061986L, (long)l) != false) {
            ZkmStringPool.a("r", (Object)"lYr4Zb", (long)4591938949542427919L, (long)l);
        }
    
        return compoundTag;
    }

    @Override
    public LYr4ZbCryptoHelper a(Object[] objectArray) {
        block5: {
            CompoundTag compoundTag2;
            block6: {
                compoundTag2 = (CompoundTag)objectArray[0];
                long l = (Long)objectArray[1];
                l = n ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5540660757098148811L, (long)l);
                
                if (callSite == null) break block5;
                if (!compoundTag2.getList("colors").isPresent()) break block6;
            
                ListTag listTag = (ListTag)compoundTag2.getList("colors").get();
                for (int i = 0; i < listTag.size(); ++i) {
                    
                    listTag.getCompound(i).ifPresent(compoundTag -> {
                        long l = n ^ 0x786088358967L;
                        long l2 = l ^ 0x700BE9F6FB91L;
                        int n = (int)(l2 >>> 48);
                        int n2 = (int)(l2 << 16 >>> 48);
                        int n3 = (int)(l2 << 32 >>> 32);
                        this.e.add(new IntState5((CompoundTag)compoundTag, (short)n, (short)n2, n3));
                    });
                    continue;
                
                }
            }
            this.g = compoundTag2.getBooleanOr("hsb", this.g);
            this.h = compoundTag2.getBooleanOr("mirror", this.g);
            this.i = compoundTag2.getFloatOr("angle", this.i);
            this.j = compoundTag2.getFloatOr("spin", this.j);
            this.k = compoundTag2.getFloatOr("scale", this.k);
            this.l = compoundTag2.getFloatOr("motion", this.l);
        }
        return this;
    }

    @Override
    public LYr4ZbCryptoHelper b(Object[] objectArray) {
        LYr4ZbCryptoHelper lYr4ZbCryptoHelper;
        block4: {
            long l = (Long)objectArray[0];
            String string = (String)objectArray[1];
            l = n ^ l;
            lYr4ZbCryptoHelper = new LYr4ZbCryptoHelper(string);
            CallSite callSite = ZkmStringPool.a("r", (long)-270884411337964781L, (long)l);
            for (IntState5 intState5 : this.e) {
                
                lYr4ZbCryptoHelper.e.add(intState5.c(new Object[0]));
                if (callSite != null) {
                    continue;
                }
                break block4;
            
            }
            lYr4ZbCryptoHelper.g = this.g;
            lYr4ZbCryptoHelper.h = this.h;
            lYr4ZbCryptoHelper.i = this.i;
            lYr4ZbCryptoHelper.j = this.j;
            lYr4ZbCryptoHelper.k = this.k;
            lYr4ZbCryptoHelper.l = this.l;
        }
        return lYr4ZbCryptoHelper;
    }

    @Override
    public ClientComponent79 a(Object[] objectArray) {
        LYr4ZbCryptoHelper lYr4ZbCryptoHelper;
        block4: {
            long l = (Long)objectArray[0];
            double d = (Double)objectArray[1];
            long l2 = l ^ 0L;
            lYr4ZbCryptoHelper = new LYr4ZbCryptoHelper(this.f + "_brightened");
            Iterator iterator = this.e.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)483452621319731611L, (long)l);
            while (iterator.hasNext()) {
                IntState5 intState5 = (IntState5)iterator.next();
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = d;
                objectArray2[0] = l2;
                lYr4ZbCryptoHelper.e.add((IntState5)intState5.a(objectArray2));
                if (callSite != null) {
                    continue;
                }
                break block4;
            
            }
            lYr4ZbCryptoHelper.g = this.g;
            lYr4ZbCryptoHelper.h = this.h;
            lYr4ZbCryptoHelper.i = this.i;
            lYr4ZbCryptoHelper.j = this.j;
            lYr4ZbCryptoHelper.k = this.k;
            lYr4ZbCryptoHelper.l = this.l;
        }
        return lYr4ZbCryptoHelper;
    }

    @Override
    public ClientComponent79 b(Object[] objectArray) {
        LYr4ZbCryptoHelper lYr4ZbCryptoHelper;
        block4: {
            long l = (Long)objectArray[0];
            double d = (Double)objectArray[1];
            long l2 = l ^ 0L;
            lYr4ZbCryptoHelper = new LYr4ZbCryptoHelper(this.f + "_darkened");
            CallSite callSite = ZkmStringPool.a("r", (long)-4081754244146677644L, (long)l);
            for (IntState5 intState5 : this.e) {
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = d;
                objectArray2[0] = l2;
                lYr4ZbCryptoHelper.e.add((IntState5)intState5.b(objectArray2));
                if (callSite != null) {
                    continue;
                }
                break block4;
            
            }
            lYr4ZbCryptoHelper.g = this.g;
            lYr4ZbCryptoHelper.h = this.h;
            lYr4ZbCryptoHelper.i = this.i;
            lYr4ZbCryptoHelper.j = this.j;
            lYr4ZbCryptoHelper.k = this.k;
            lYr4ZbCryptoHelper.l = this.l;
        }
        return lYr4ZbCryptoHelper;
    }

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = n ^ 0xA615781DA6DL;
        long l2 = l ^ 0x10A22D056F68L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = compoundTag;
        return this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        n = 83981846715732L;
        q = new HashMap(13);
        long l = n ^ 0x10933BE2F65CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -4567843658844895724L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                r = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                c = new HashMap();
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

