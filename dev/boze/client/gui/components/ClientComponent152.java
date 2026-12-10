/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.gui.components;

import com.google.gson.JsonObject;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.ClientAccessor14;
import dev.boze.client.utils.access.ClientAccessor6;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent152
implements ClientAccessor6,
ClientAccessor14 {
    public String a;
    public int b;
    public int c;
    public int d;
    public String e;
    public String f;
    private static final long g = 18790847915026L;
    private static final Map j = new HashMap(13);
    private static final long k;

    public ClientComponent152() {
    }

    public ClientComponent152(String string, int n, int n2, int n3, String string2, String string3) {
        this.a = string;
        this.b = n;
        this.c = n2;
        this.d = n3;
        this.e = string2;
        this.f = string3;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        boolean bl;
        CallSite callSite;
        long l;
        block47: {
            ClientComponent152 clientComponent152;
            block46: {
                int n;
                int n2;
                block45: {
                    block44: {
                        Object object2;
                        block42: {
                            block43: {
                                Object object3;
                                block40: {
                                    block41: {
                                        l = g ^ 0x29DA91B9FD67L;
                                        callSite = ZkmStringPool.a("r", (long)6904837000961616447L, (long)l);
                                        
                                        object3 = this;
                                        if (callSite == null) break block40;
                                    
                                        {
                                            if (object3 != object) break block41;
                                            return true;
                                        }
                                    }
                                    object3 = object;
                                }
                                
                                if (object3 == null) return false;
                            
                                {
                                    object2 = this.getClass();
                                    if (callSite == null) break block42;
                                    if (object2 == object.getClass()) break block43;
                                    return false;
                                }
                            }
                            object2 = object;
                        }
                        clientComponent152 = (ClientComponent152)object2;
                        
                        n2 = this.b;
                        n = clientComponent152.b;
                        if (callSite == null) break block44;
                    
                        {
                            if (n2 != n) return false;
                        }
                        n2 = this.c;
                        n = clientComponent152.c;
                    }
                    
                    if (callSite == null) break block45;
                
                    {
                        if (n2 != n) return false;
                        n2 = this.d;
                    }
                    n = clientComponent152.d;
                }
                
                if (n2 != n) return false;
                bl = Objects.equals(this.a, clientComponent152.a);
            
                
                if (callSite == null) break block46;
            
                {
                    if (!bl) return false;
                }
                bl = Objects.equals(this.e, clientComponent152.e);
            }
            
            if (callSite == null) break block47;
        
            {
                if (!bl) return false;
            }
            bl = Objects.equals(this.f, clientComponent152.f);
        }
        
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    public int hashCode() {
        Object[] objectArray = new Object[(int)k];
        objectArray[0] = this.a;
        objectArray[1] = this.b;
        objectArray[2] = this.c;
        objectArray[3] = this.d;
        objectArray[4] = this.e;
        objectArray[5] = this.f;
        return Objects.hash(objectArray);
    }

    @Override
    public JsonObject b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", this.a);
        jsonObject.addProperty("x", (Number)this.b);
        jsonObject.addProperty("y", (Number)this.c);
        jsonObject.addProperty("z", (Number)this.d);
        jsonObject.addProperty("dimension", this.e);
        jsonObject.addProperty("ip", this.f);
        return jsonObject;
    }

    public ClientComponent152 a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        JsonObject jsonObject = (JsonObject)objectArray[1];
        this.a = jsonObject.get("name").getAsString();
        this.b = jsonObject.get("x").getAsInt();
        this.c = jsonObject.get("y").getAsInt();
        this.d = jsonObject.get("z").getAsInt();
        this.e = jsonObject.get("dimension").getAsString();
        this.f = jsonObject.get("ip").getAsString();
        return this;
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent152 b(Object[] objectArray) {
        boolean bl;
        long l;
        block16: {
            CallSite callSite;
            block15: {
                l = (Long)objectArray[0];
                CompoundTag compoundTag = (CompoundTag)objectArray[1];
                l = g ^ l;
                this.a = compoundTag.getStringOr("name", "error");
                this.b = compoundTag.getIntOr("x", 0);
                this.c = compoundTag.getIntOr("y", 0);
                this.d = compoundTag.getIntOr("z", 0);
                callSite = ZkmStringPool.a("r", (long)-7657865266258796460L, (long)l);
                
                this.e = compoundTag.getStringOr("dimension", "error");
                this.f = compoundTag.getStringOr("ip", "error");
                bl = this.a.equals("error");
                if (callSite == null) break block15;
            
                {
                    if (bl) return null;
                }
                bl = this.e.equals("error");
            }
            
            if (callSite == null) break block16;
        
            {
                if (bl) return null;
                bl = this.f.equals("error");
            }
        }
        
        if (!bl) return this;
        return null;
    
    }

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = g ^ 0x5717CE75632BL;
        long l2 = l ^ 0x4B6C0281F035L;
        Object[] objectArray = new Object[2];
        objectArray[1] = compoundTag;
        objectArray[0] = l2;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = g ^ 0xC3BA446A77EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -1921106294809294598L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                k = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

