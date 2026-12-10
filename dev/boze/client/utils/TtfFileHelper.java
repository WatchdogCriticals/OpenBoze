/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.TtfSetting;
import dev.boze.client.utils.FileHelper3;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.TrueTypeGuiHelper;
import java.io.File;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TtfFileHelper
extends TtfSetting {
    private String q;
    private final String r;
    private static final long t = 61963870218191L;
    private static final Map D = new HashMap(13);

    public TtfFileHelper(String string, String string2, String string3) {
        super(string, string2, string3);
        this.q = string2;
        this.r = string2;
    }

    @Override
    public String b(Object[] objectArray) {
        return this.q;
    }

    @Override
    public String c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x5CFAEAB96D38L;
        this.q = this.r;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = this.q;
        TrueTypeGuiHelper.a(objectArray2);
        return this.q;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String a(String string) {
        block16: {
            long l;
            block17: {
                CallSite callSite;
                long l2;
                long l3;
                block15: {
                    block14: {
                        long l4 = l3 = t ^ 0x1D8B61F50D0L;
                        l = l4 ^ 0x245C1DAF89DL;
                        l2 = l4 ^ 0x743EF30F7772L;
                        callSite = ZkmStringPool.a("r", (long)8214202849088877603L, (long)l3);
                        
                        if (callSite != false) break block14;
                    
                        {
                            if (!"vanilla".equals(string)) break block15;
                        }
                        this.q = string;
                    }
                    if (callSite == false) break block17;
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = l2;
                objectArray[2] = ".ttf";
                objectArray[1] = string;
                objectArray[0] = GETFileHelper.a;
                File file = FileHelper3.a(objectArray);
                
                if (callSite != false) break block16;
            
                {
                    if (file == null || !file.exists()) break block17;
                }
                this.q = string;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = this.q;
            TrueTypeGuiHelper.a(objectArray);
        }
        return this.q;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putString("Value", this.q);
        return compoundTag;
    }

    @Override
    public String d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.getString("Value").ifPresent(this::a);
        return this.q;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x24C0F735E9E5L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag;
        return this.d(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x382409F1E311L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.c(objectArray2);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.b(new Object[0]);
    }

    private static String c(byte[] byArray) {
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

