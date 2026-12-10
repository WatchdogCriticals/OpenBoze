/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.StringTag
 *  net.minecraft.nbt.Tag
 */
package dev.boze.client.settings;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class FilesSetting
extends OptionBase {
    private ArrayList n;
    private boolean o = true;
    private static final long p = 99700924667681L;
    private static final Map s = new HashMap(13);
    private static final long t;

    public FilesSetting(String string, ArrayList arrayList, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = arrayList;
    }

    @Override
    public ArrayList a(Object[] objectArray) {
        return this.n;
    }

    public boolean i(Object[] objectArray) {
        return this.o;
    }

    public void h(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.o = bl;
    }

    @Override
    public ArrayList b(Object[] objectArray) {
        this.n.clear();
        this.o = true;
        return this.n;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        ListTag listTag;
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        ListTag listTag2 = listTag = new ListTag();
        this.n.forEach(string -> {
            boolean bl;
            long l = p ^ 0x596354144D66L;
            CallSite callSite = ZkmStringPool.a("r", (long)-7015625504556080037L, (long)l);
            
            bl = listTag2.contains((Object)StringTag.valueOf((String)string));
            if (callSite == false) return;
        
            {
                if (bl) return;
            }
            bl = listTag2.add((Object)StringTag.valueOf((String)string));
        });
        compoundTag.put("Files", (Tag)listTag);
        return compoundTag;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public ArrayList c(Object[] objectArray) {
        Optional optional;
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        l = p ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-6242258680986168409L, (long)l);
        
        optional = compoundTag.getList("Files");
    
        {
            if (!optional.isPresent()) return this.n;
        }
        ListTag listTag = (ListTag)compoundTag.getList("Files").get();
        this.n.clear();
        Iterator iterator = listTag.iterator();
        while (iterator.hasNext()) {
            boolean bl;
            Tag tag;
            block16: {
                ArrayList arrayList;
                tag = (Tag)iterator.next();
                
                arrayList = this.n;
            
                {
                    if (arrayList.size() < (int)t) break block16;
                    return this.n;
                }
            }
            
            bl = tag instanceof StringTag;
        
            if (!bl) continue;
            tag.asString().ifPresent(string -> {
                this.o = true;
                this.n.add(string);
            });
        }
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x769D92969A54L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag;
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

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = p ^ 0x43B797357F29L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -141321841973614760L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                t = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

