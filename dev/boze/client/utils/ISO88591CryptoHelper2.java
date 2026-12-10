/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.Tag
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.utils.EntityHelper11;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Iterator;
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
public class ISO88591CryptoHelper2
extends ClientComponent79 {
    private static final IntState5 c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public float g;
    private static final long h;

    public ISO88591CryptoHelper2() {
        this.d = new ArrayList();
        this.e = false;
        this.f = false;
        this.g = 0.2f;
    }

    public ISO88591CryptoHelper2(CompoundTag compoundTag, long l, int n) {
        long l2 = (l << 32 | (long)n << 32 >>> 32) ^ h;
        long l3 = l2 ^ 0x32CF8ACA543AL;
        this.d = new ArrayList();
        this.e = false;
        this.f = false;
        this.g = 0.2f;
        Object[] objectArray = new Object[2];
        objectArray[1] = compoundTag;
        objectArray[0] = l3;
        this.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public IntState5 b(Object[] objectArray) {
        IntState5[] intState5Array;
        long l;
        long l2;
        float f;
        block23: {
            int n;
            boolean bl;
            int n2;
            boolean bl2;
            int n3;
            block22: {
                int n4;
                f = ((Float)objectArray[0]).floatValue();
                l2 = (Long)objectArray[1];
                l = (l2 = h ^ l2) ^ 0x7005C7968DCEL;
                n3 = this.d.size();
                CallSite callSite = ZkmStringPool.a("r", (long)3275984842995028568L, (long)l2);
                
                n4 = n3;
            
                {
                    if (n4 != 0) break block22;
                    return c;
                }
            }
            
            bl2 = this.f;
        
            {
                intState5Array = new IntState5[n3 + (bl2 ? n3 - 1 : 0)];
            }
            for (n2 = 0; n2 < n3; ++n2) {
                
                intState5Array[n2] = (IntState5)this.d.get(n2);
                continue;
            
            }
            
            bl = this.f;
        
            {
                if (!bl) break block23;
            }
            int n5 = n = n3 - 2;
            while (n2 < intState5Array.length) {
                intState5Array[n2] = (IntState5)this.d.get(n--);
                ++n2;
            }
        }
        float f2 = f * (float)(intState5Array.length - 1);
        int n = (int)Math.floor(f2);
        int n6 = (int)Math.ceil(f2);
        n = Math.min(n, intState5Array.length - 1);
        n6 = Math.min(n6, intState5Array.length - 1);
        float f3 = f2 - (float)n;
        
        if (this.e) {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = (double)f3;
            objectArray2[2] = intState5Array[n6];
            objectArray2[1] = intState5Array[n];
            objectArray2[0] = l;
            return EntityHelper11.b(objectArray2);
        }
    
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = (double)f3;
        objectArray3[1] = intState5Array[n6];
        objectArray3[0] = intState5Array[n];
        return EntityHelper11.a(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public IntState5 a(Object[] objectArray) {
        IntState5[] intState5Array;
        float f;
        long l;
        long l2;
        block29: {
            block28: {
                int n;
                boolean bl;
                int n2;
                boolean bl2;
                int n3;
                block27: {
                    int n4;
                    block26: {
                        l2 = (Long)objectArray[0];
                        l = l2 ^ 0x68A00A761A8DL;
                        long l3 = System.currentTimeMillis();
                        float f2 = (float)(l3 - Jo8AebRenderHelper.e) / 1000.0f;
                        CallSite callSite = ZkmStringPool.a("r", (long)-5028908357123521253L, (long)l2);
                        f = f2 * this.g % 1.0f;
                        
                        if (!(f < 0.0f)) break block26;
                    
                        f += 1.0f;
                    }
                    n3 = this.d.size();
                    
                    n4 = n3;
                
                    {
                        if (n4 != 0) break block27;
                        return c;
                    }
                }
                
                bl2 = this.f;
            
                {
                    intState5Array = new IntState5[n3 + (bl2 ? n3 - 1 : 1)];
                }
                for (n2 = 0; n2 < n3; ++n2) {
                    
                    intState5Array[n2] = (IntState5)this.d.get(n2);
                    continue;
                
                }
                
                bl = this.f;
            
                {
                    if (!bl) break block28;
                }
                int n5 = n = n3 - 2;
                while (n2 < intState5Array.length) {
                    
                    intState5Array[n2] = (IntState5)this.d.get(n--);
                    ++n2;
                
                }
                break block29;
            }
            intState5Array[n3] = (IntState5)this.d.get(0);
        }
        float f3 = f * (float)(intState5Array.length - 1);
        int n = (int)Math.floor(f3);
        int n6 = (int)Math.ceil(f3);
        n = Math.min(n, intState5Array.length - 1);
        n6 = Math.min(n6, intState5Array.length - 1);
        float f4 = f3 - (float)n;
        
        if (this.e) {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = (double)f4;
            objectArray2[2] = intState5Array[n6];
            objectArray2[1] = intState5Array[n];
            objectArray2[0] = l;
            return EntityHelper11.b(objectArray2);
        }
    
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = (double)f4;
        objectArray3[1] = intState5Array[n6];
        objectArray3[0] = intState5Array[n];
        return EntityHelper11.a(objectArray3);
    }

    public String toString() {
        long l = h ^ 0x47245F371F46L;
        long l2 = l ^ 0x33F23515D64CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        float f = this.g;
        boolean bl = this.f;
        boolean bl2 = this.e;
        String string = this.a(objectArray);
        return "ChangingColor{colors=Colors{" + string + ", hsb=" + bl2 + "}, mirror=" + bl + ", speed=" + f + "}";
    }

    private String a(Object[] objectArray) {
        StringBuilder stringBuilder;
        StringBuilder stringBuilder2;
        block4: {
            long l = (Long)objectArray[0];
            l = h ^ l;
            stringBuilder2 = new StringBuilder();
            Iterator iterator = this.d.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)-3524928241400696774L, (long)l);
            while (iterator.hasNext()) {
                IntState5 intState5 = (IntState5)iterator.next();
                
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
        block35: {
            boolean bl;
            boolean bl2;
            ISO88591CryptoHelper2 iSO88591CryptoHelper2;
            block34: {
                Object object2;
                block32: {
                    block33: {
                        Object object3;
                        block30: {
                            block31: {
                                l = h ^ 0x3F7E0D10D142L;
                                callSite = ZkmStringPool.a("r", (long)2393322794799947288L, (long)l);
                                
                                object3 = this;
                                if (callSite == null) break block30;
                            
                                {
                                    if (object3 != object) break block31;
                                    return true;
                                }
                            }
                            object3 = object;
                        }
                        
                        if (object3 == null) return false;
                    
                        {
                            object2 = this.getClass();
                            if (callSite == null) break block32;
                            if (object2 == object.getClass()) break block33;
                            return false;
                        }
                    }
                    object2 = object;
                }
                iSO88591CryptoHelper2 = (ISO88591CryptoHelper2)object2;
                
                bl2 = this.e;
                bl = iSO88591CryptoHelper2.e;
                if (callSite == null) break block34;
            
                {
                    if (bl2 != bl) return 0 != 0;
                    bl2 = this.f;
                }
                bl = iSO88591CryptoHelper2.f;
            }
            
            if (bl2 != bl) return 0 != 0;
            n = Float.compare(this.g, iSO88591CryptoHelper2.g);
        
            
            if (callSite == null) break block35;
        
            {
                if (n != 0) return 0 != 0;
            }
            n = Objects.equals(this.d, iSO88591CryptoHelper2.d) ? 1 : 0;
        }
        
        if (callSite == null) return n != 0;
        if (n == 0) return 0 != 0;
        return 1 != 0;
    
    }

    public int hashCode() {
        return Objects.hash(this.d, this.e, this.f, Float.valueOf(this.g));
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        CompoundTag compoundTag;
        block4: {
            long l = (Long)objectArray[0];
            long l2 = l ^ 0L;
            compoundTag = new CompoundTag();
            CallSite callSite = ZkmStringPool.a("r", (long)4447204535731110553L, (long)l);
            compoundTag.putInt("type", 1);
            ListTag listTag = new ListTag();
            for (IntState5 intState5 : this.d) {
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                listTag.add((Object)intState5.e(objectArray2));
                if (callSite != null) {
                    continue;
                }
                break block4;
            
            }
            compoundTag.put("colors", (Tag)listTag);
            compoundTag.putBoolean("hsb", this.e);
            compoundTag.putBoolean("mirror", this.f);
            compoundTag.putFloat("speed", this.g);
        }
        return compoundTag;
    }

    @Override
    public ISO88591CryptoHelper2 a(Object[] objectArray) {
        block5: {
            CompoundTag compoundTag2;
            block6: {
                long l = (Long)objectArray[0];
                compoundTag2 = (CompoundTag)objectArray[1];
                l = h ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4885486174385945826L, (long)l);
                
                if (callSite == null) break block5;
                if (!compoundTag2.getList("colors").isPresent()) break block6;
            
                ListTag listTag = (ListTag)compoundTag2.getList("colors").get();
                for (int i = 0; i < listTag.size(); ++i) {
                    
                    listTag.getCompound(i).ifPresent(compoundTag -> {
                        long l = h ^ 0x6E5423BB2472L;
                        long l2 = l ^ 0x5BE0D91ABDBAL;
                        int n = (int)(l2 >>> 48);
                        int n2 = (int)(l2 << 16 >>> 48);
                        int n3 = (int)(l2 << 32 >>> 32);
                        this.d.add(new IntState5((CompoundTag)compoundTag, (short)n, (short)n2, n3));
                    });
                    continue;
                
                }
            }
            this.e = compoundTag2.getBooleanOr("hsb", this.e);
            this.f = compoundTag2.getBooleanOr("mirror", this.f);
            this.g = compoundTag2.getFloatOr("speed", this.g);
        }
        return this;
    }

    @Override
    public ISO88591CryptoHelper2 b(Object[] objectArray) {
        ISO88591CryptoHelper2 iSO88591CryptoHelper2;
        block4: {
            long l = (Long)objectArray[0];
            l = h ^ l;
            iSO88591CryptoHelper2 = new ISO88591CryptoHelper2();
            CallSite callSite = ZkmStringPool.a("r", (long)8196264507824279184L, (long)l);
            for (IntState5 intState5 : this.d) {
                
                iSO88591CryptoHelper2.d.add(intState5.c(new Object[0]));
                if (callSite != null) {
                    continue;
                }
                break block4;
            
            }
            iSO88591CryptoHelper2.e = this.e;
            iSO88591CryptoHelper2.f = this.f;
            iSO88591CryptoHelper2.g = this.g;
        }
        return iSO88591CryptoHelper2;
    }

    @Override
    public ClientComponent79 a(Object[] objectArray) {
        ISO88591CryptoHelper2 iSO88591CryptoHelper2;
        block4: {
            long l = (Long)objectArray[0];
            double d = (Double)objectArray[1];
            long l2 = l ^ 0L;
            iSO88591CryptoHelper2 = new ISO88591CryptoHelper2();
            CallSite callSite = ZkmStringPool.a("r", (long)483452621319731611L, (long)l);
            for (IntState5 intState5 : this.d) {
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = d;
                objectArray2[0] = l2;
                iSO88591CryptoHelper2.d.add((IntState5)intState5.a(objectArray2));
                if (callSite != null) {
                    continue;
                }
                break block4;
            
            }
            iSO88591CryptoHelper2.e = this.e;
            iSO88591CryptoHelper2.f = this.f;
            iSO88591CryptoHelper2.g = this.g;
        }
        return iSO88591CryptoHelper2;
    }

    @Override
    public ClientComponent79 b(Object[] objectArray) {
        ISO88591CryptoHelper2 iSO88591CryptoHelper2;
        block4: {
            long l = (Long)objectArray[0];
            double d = (Double)objectArray[1];
            long l2 = l ^ 0L;
            iSO88591CryptoHelper2 = new ISO88591CryptoHelper2();
            Iterator iterator = this.d.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)-4081754244146677644L, (long)l);
            while (iterator.hasNext()) {
                IntState5 intState5 = (IntState5)iterator.next();
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = d;
                objectArray2[0] = l2;
                iSO88591CryptoHelper2.d.add((IntState5)intState5.b(objectArray2));
                if (callSite != null) {
                    continue;
                }
                break block4;
            
            }
            iSO88591CryptoHelper2.e = this.e;
            iSO88591CryptoHelper2.f = this.f;
            iSO88591CryptoHelper2.g = this.g;
        }
        return iSO88591CryptoHelper2;
    }

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = h ^ 0x37BECCE33153L;
        long l2 = l ^ 0x8D2950B7481L;
        Object[] objectArray = new Object[2];
        objectArray[1] = compoundTag;
        objectArray[0] = l2;
        return this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = 125061248251498L;
        long l = h ^ 0x1D4F70C9EF17L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "f\u00a6\u0094\u00c5\u001d\u00e2\u00e82\u00cb |\u0096\u00b3C\u00c41";
        int n2 = "f\u00a6\u0094\u00c5\u001d\u00e2\u00e82\u00cb |\u0096\u00b3C\u00c41".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        c = new IntState5((int)lArray[1], (int)lArray[0], (int)lArray[0]);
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

