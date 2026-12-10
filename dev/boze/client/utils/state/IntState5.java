/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent79;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class IntState5
extends ClientComponent79 {
    public static final IntState5 c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    private static final long i;
    private static final Map l;

    public IntState5(int n, int n2, int n3) {
        this.g = false;
        this.d = n;
        this.e = n2;
        this.f = n3;
    }

    public IntState5(long l, int n) {
        long l2 = l = i ^ l;
        long l3 = l2 ^ 0xDC100750E21L;
        long l4 = l2 ^ 0x40B3CE1ABA4EL;
        long l5 = l2 ^ 0x5F0FB25F7593L;
        this.g = false;
        Object[] objectArray = new Object[2];
        objectArray[1] = n;
        objectArray[0] = l4;
        this.d = IntState5.b(objectArray);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l5;
        objectArray2[0] = n;
        this.e = IntState5.c(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = n;
        this.f = IntState5.d(objectArray3);
    }

    public static int b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        int n = (Integer)objectArray[1];
        return n >> 16 & 0xFF;
    }

    public static int c(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return n >> 8 & 0xFF;
    }

    public static int d(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return n & 0xFF;
    }

    public static int e(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        int n4 = (Integer)objectArray[3];
        ((Long)objectArray[4]).longValue();
        return (n << 16) + (n2 << 8) + n3 + (n4 << 24);
    }

    public IntState5(CompoundTag compoundTag, short s, short s2, int n) {
        long l = ((long)s << 48 | (long)s2 << 48 >>> 16 | (long)n << 32 >>> 32) ^ i;
        long l2 = l ^ 0x3441A490269AL;
        this.g = false;
        Object[] objectArray = new Object[2];
        objectArray[1] = compoundTag;
        objectArray[0] = l2;
        this.b(objectArray);
    }

    public float a(Object[] objectArray) {
        return (float)this.d / 255.0f;
    }

    public float b(Object[] objectArray) {
        return (float)this.e / 255.0f;
    }

    public float c(Object[] objectArray) {
        return (float)this.f / 255.0f;
    }

    public int f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        long l2 = (l = i ^ l) ^ 0xCD05B874886L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = (int)(f * 255.0f);
        return this.g(objectArray2);
    }

    public int g(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = i ^ l) ^ 0x1F44713D8C41L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = l2;
        objectArray2[3] = n;
        objectArray2[2] = this.f;
        objectArray2[1] = this.e;
        objectArray2[0] = this.d;
        return IntState5.e(objectArray2);
    }

    @Override
    public IntState5 a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        int n;
        int n2;
        block31: {
            IntState5 intState5;
            CallSite callSite;
            long l;
            block30: {
                Object object2;
                block28: {
                    block29: {
                        Object object3;
                        block26: {
                            block27: {
                                l = i ^ 0x6A9AE237BE7BL;
                                callSite = ZkmStringPool.a("r", (long)8933436062048322775L, (long)l);
                                
                                object3 = this;
                                if (callSite == null) break block26;
                            
                                {
                                    if (object3 != object) break block27;
                                    return true;
                                }
                            }
                            object3 = object;
                        }
                        
                        if (object3 == null) return false;
                    
                        {
                            object2 = this.getClass();
                            if (callSite == null) break block28;
                            if (object2 == object.getClass()) break block29;
                            return false;
                        }
                    }
                    object2 = object;
                }
                intState5 = (IntState5)object2;
                
                n2 = this.d;
                n = intState5.d;
                if (callSite == null) break block30;
            
                {
                    if (n2 != n) return false;
                }
                n2 = this.e;
                n = intState5.e;
            }
            
            if (callSite == null) break block31;
        
            {
                if (n2 != n) return false;
                n2 = this.f;
            }
            n = intState5.f;
        }
        if (n2 != n) return false;
        return true;
    }

    public String toString() {
        int n = this.f;
        int n2 = this.e;
        int n3 = this.d;
        return "StaticColor{red=" + n3 + ", green=" + n2 + ", blue=" + n + "}";
    }

    public int hashCode() {
        return Objects.hash(this.d, this.e, this.f);
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        CompoundTag compoundTag = new CompoundTag();
        compoundTag.putInt("type", 0);
        compoundTag.putInt("red", this.d);
        compoundTag.putInt("green", this.e);
        compoundTag.putInt("blue", this.f);
        return compoundTag;
    }

    @Override
    public IntState5 b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        this.d = compoundTag.getIntOr("red", this.d);
        this.e = compoundTag.getIntOr("green", this.e);
        this.f = compoundTag.getIntOr("blue", this.f);
        return this;
    }

    public IntState5 c(Object[] objectArray) {
        return new IntState5(this.d, this.e, this.f);
    }

    @Override
    public ClientComponent79 a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        double d = (Double)objectArray[1];
        return new IntState5(Math.min((int)((double)this.d / d), 255), Math.min((int)((double)this.e / d), 255), Math.min((int)((double)this.f / d), 255));
    }

    @Override
    public ClientComponent79 b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        double d = (Double)objectArray[1];
        return new IntState5(Math.max((int)((double)this.d * d), 0), Math.max((int)((double)this.e * d), 0), Math.max((int)((double)this.f * d), 0));
    }

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = i ^ 0x58F8B52F04A5L;
        long l2 = l ^ 0x28B3FC584D9DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = compoundTag;
        objectArray[0] = l2;
        return this.b(objectArray);
    }

    static {
        i = 34052355310492L;
        l = new HashMap(13);
        c = new IntState5(0, 0, 0);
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

