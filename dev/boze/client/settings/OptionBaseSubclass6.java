/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.Tag
 */
package dev.boze.client.settings;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.ClientData32;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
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
public class OptionBaseSubclass6
extends OptionBase
implements MinecraftAccessor {
    private List n = new ArrayList();
    private static final long o = 95344482474870L;
    private static final Map r = new HashMap(13);
    private static final long s;

    public OptionBaseSubclass6(String string, String string2) {
        super(string, string2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        int n = (Integer)objectArray[2];
        l = o ^ l;
        int n2 = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)1678110006890975892L, (long)l);
        while (true) {
            block9: {
                boolean bl;
                if (n2 >= this.n.size()) {
                    this.n.add(new ClientData32(string, n));
                    return true;
                }
                
                
                bl = ((ClientData32)this.n.get(n2)).bB().equalsIgnoreCase(string);
            
            
                {
                    if (!bl) break block9;
                }
                this.n.set(n2, new ClientData32(((ClientData32)this.n.get(n2)).bB(), n));
                return false;
            }
            ++n2;
        }
    }

    public boolean i(Object[] objectArray) {
        String string = (String)objectArray[0];
        String string2 = string;
        return this.n.removeIf(clientData32 -> clientData32.bB().equalsIgnoreCase(string2));
    }

    @Override
    public List a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public List b(Object[] objectArray) {
        this.n.clear();
        return this.n;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag;
        block4: {
            compoundTag = (CompoundTag)objectArray[0];
            long l = (Long)objectArray[1];
            ListTag listTag = new ListTag();
            Iterator iterator = this.n.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)-5735380349675866694L, (long)l);
            while (iterator.hasNext()) {
                ClientData32 clientData32 = (ClientData32)iterator.next();
                CompoundTag compoundTag2 = new CompoundTag();
                
                compoundTag2.putString("Item", clientData32.bB());
                compoundTag2.putInt("Count", clientData32.bC());
                listTag.add((Object)compoundTag2);
                if (callSite == false) {
                    continue;
                }
                break block4;
            
            }
            compoundTag.put("Entries", (Tag)listTag);
        }
        return compoundTag;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public List c(Object[] objectArray) {
        Optional optional;
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        l = o ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)70122583792171521L, (long)l);
        
        optional = compoundTag.getList("Entries");
    
        {
            if (!optional.isPresent()) return this.n;
        }
        ListTag listTag = (ListTag)compoundTag.getList("Entries").get();
        this.n.clear();
        Iterator iterator = listTag.iterator();
        while (iterator.hasNext()) {
            boolean bl;
            boolean bl2;
            Tag tag;
            block21: {
                List list;
                tag = (Tag)iterator.next();
                
                list = this.n;
            
                {
                    if (list.size() < (int)s) break block21;
                    return this.n;
                }
            }
            
            bl2 = tag instanceof CompoundTag;
        
            if (!bl2) continue;
            CompoundTag compoundTag2 = (CompoundTag)tag;
            String string = compoundTag2.getString("Item").orElse("");
            int n = compoundTag2.getIntOr("Count", 1);
            
            bl = string.isEmpty();
        
            {
                if (bl) continue;
            }
            this.n.add(new ClientData32(string, Math.max(1, n)));
        }
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x5054C0B4BFA5L;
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
        long l = o ^ 0x2F6EF3057D1FL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 8993749807722534406L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                s = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

