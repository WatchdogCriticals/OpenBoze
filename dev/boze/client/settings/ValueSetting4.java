/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.AllCryptoHelper;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ValueSetting4
extends OptionBase {
    public boolean n = true;
    private static final long o = 133684799500780L;
    private static final Map r = new HashMap(13);

    public ValueSetting4(String string, String string2) {
        super(string, string2);
    }

    public ValueSetting4(String string, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
    }

    @Override
    public Boolean a(Object[] objectArray) {
        return false;
    }

    @Override
    public Boolean b(Object[] objectArray) {
        return false;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putBoolean("Value", true);
        return compoundTag;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Boolean c(Object[] objectArray) {
        boolean bl2;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                CompoundTag compoundTag = (CompoundTag)objectArray[1];
                l = o ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5676235319882058524L, (long)l);
                
                bl2 = AllCryptoHelper.a;
                if (callSite != false) break block5;
            
                {
                    if (bl2) break block6;
                }
                compoundTag.getBoolean("Value").ifPresent(bl -> {
                    this.n = bl;
                });
            }
            bl2 = false;
        }
        return bl2;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x5B17587526FAL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = compoundTag;
        objectArray2[0] = l2;
        return this.c(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.b(new Object[0]);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.a(new Object[0]);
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

