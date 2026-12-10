/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.StringTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.world.item.Item
 */
package dev.boze.client.settings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.ArgumentTypeImpl10;
import dev.boze.client.command.arguments.ArgumentTypeImpl11;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.ItemListOption2;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.Item;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ItemListOption
extends OptionBase
implements MinecraftAccessor {
    private static final List n;
    private final List o = new ArrayList();
    private List p = new ArrayList();
    private Predicate q = null;
    private static final long r;
    private static final Map u;

    public ItemListOption(String string, String string2) {
        super(string, string2);
        n.add(this);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Item item) {
        Predicate predicate;
        CallSite callSite;
        long l;
        block10: {
            l = r ^ 0x1392CA375D8AL;
            callSite = ZkmStringPool.a("r", (long)9033749541287184294L, (long)l);
            
            if (item == null) return false;
        
            {
                predicate = this.q;
                if (callSite == false) break block10;
                if (predicate == null) return true;
            }
            predicate = this.q;
        }
        
        boolean bl = predicate.test(item);
        if (callSite == false) return bl;
        if (!bl) return false;
        return true;
    
    }

    public boolean h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Item item = (Item)objectArray[1];
        long l2 = (l = r ^ l) ^ 0xDFC3604D1B3L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = ItemListOption2.a(item);
        return this.i(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean i(Object[] objectArray) {
        String string;
        block14: {
            boolean bl;
            Item item;
            long l;
            block13: {
                long l2;
                String string3;
                block12: {
                    int n;
                    string3 = (String)objectArray[0];
                    l = (Long)objectArray[1];
                    l2 = (l = r ^ l) ^ 0x548A3A3288F6L;
                    CallSite callSite = ZkmStringPool.a("r", (long)7597615114270626696L, (long)l);
                    
                    n = this.p.size();
                    if (callSite == false) return n != 0;
                
                    if (n < 65535) break block12;
                    return 0 != 0;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = string3;
                item = ItemListOption2.a(objectArray2);
                
                if (this.a(item)) break block13;
                return false;
            
            }
            string = ItemListOption2.a(item);
            
            String string4 = string;
            bl = this.p.stream().anyMatch(string2 -> string2.equalsIgnoreCase(string4));
        
            if (!bl) break block14;
            return false;
        }
        this.p.add(string);
        this.a();
        return true;
    }

    public boolean j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Item item = (Item)objectArray[1];
        long l2 = (l = r ^ l) ^ 0x106CD1B0C0C9L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = ItemListOption2.a(item);
        return this.k(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean k(Object[] objectArray) {
        boolean bl;
        block5: {
            boolean bl2;
            block6: {
                String string = (String)objectArray[0];
                long l = (Long)objectArray[1];
                l = r ^ l;
                String string3 = string;
                bl2 = this.p.removeIf(string2 -> string2.equalsIgnoreCase(string3));
                CallSite callSite = ZkmStringPool.a("r", (long)3111586943419608819L, (long)l);
                
                bl = bl2;
                if (callSite != false) break block5;
            
                {
                    if (!bl) break block6;
                }
                this.a();
            }
            bl = bl2;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        long l = r ^ 0x555DE3C7054AL;
        long l2 = l ^ 0x67AC17BAC418L;
        CallSite callSite = ZkmStringPool.a("r", (long)2854129758173127238L, (long)l);
        this.o.clear();
        CallSite callSite2 = callSite;
        for (String string : this.p) {
            block9: {
                boolean bl;
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = string;
                Item item = ItemListOption2.a(objectArray);
                
                if (item == null) break block9;
            
                {
                    bl = this.o.contains(item);
                    if (callSite2 != false || bl) break block9;
                }
                bl = this.o.add(item);
            }
            if (callSite2 == false) continue;
        }
    }

    public static void h(Object[] objectArray) {
        n.forEach(ItemListOption::a);
    }

    @Override
    public List a(Object[] objectArray) {
        return this.o;
    }

    @Override
    public List b(Object[] objectArray) {
        return this.o.stream().map(ItemListOption2::a).collect(Collectors.toList());
    }

    @Override
    public List c(Object[] objectArray) {
        this.o.clear();
        this.p.clear();
        return this.p;
    }

    public List d(Object[] objectArray) {
        return this.p;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l2 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ArgumentTypeImpl10.a(new Object[]{this});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rG.g>";
        literalArgumentBuilder.then(ItemListOption.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(ItemListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rG.g>"}).then(ItemListOption.a(objectArray3).executes(commandContext -> {
            Item item;
            long l;
            long l2;
            long l3;
            long l4;
            block16: {
                boolean bl;
                block15: {
                    long l5 = l4 = r ^ 0x6BC843866361L;
                    l3 = l5 ^ 0x204860065096L;
                    l2 = l5 ^ 0x562305EDA505L;
                    l = l5 ^ 0x4FBBCDFB76L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "item";
                    objectArray[0] = commandContext;
                    item = ArgumentTypeImpl10.b(objectArray);
                    CallSite callSite = ZkmStringPool.a("r", (long)4733522287897511021L, (long)l4);
                    
                    if (callSite != false) return 0;
                
                    {
                        if (item != null) break block15;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = new Object[0];
                    objectArray2[1] = l3;
                    objectArray2[0] = "Item not found!";
                    ChatImpl.h(objectArray2);
                    return 0;
                }
                
                bl = this.a(item);
            
                {
                    if (bl) break block16;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l3;
                objectArray[0] = ItemListOption2.a(item) + " is not supported by this setting!";
                ChatImpl.h(objectArray);
                return 0;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = item;
            objectArray[0] = l;
            
            if (this.h(objectArray)) {
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l2;
                objectArray3[1] = new Object[0];
                objectArray3[0] = "Added " + ItemListOption2.a(item);
                ChatImpl.c(objectArray3);
                return 1;
            }
        
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = new Object[0];
            objectArray4[1] = l3;
            objectArray4[0] = "Item already exists!";
            ChatImpl.h(objectArray4);
            return 1;
        }))));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = ArgumentTypeImpl11.a(new Object[]{this});
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rG.g>";
        literalArgumentBuilder.then(ItemListOption.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)}).then(ItemListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rG.g>"}).then(ItemListOption.a(objectArray5).executes(commandContext -> {
            Item item;
            long l;
            long l2;
            long l3;
            long l4;
            block10: {
                long l5 = l4 = r ^ 0x17D146C53CDFL;
                l3 = l5 ^ 0x5C5165450F28L;
                l2 = l5 ^ 0x26D20C31F5E9L;
                l = l5 ^ 0x2A3A00AEFABBL;
                Object[] objectArray = new Object[2];
                objectArray[1] = "item";
                objectArray[0] = commandContext;
                item = ArgumentTypeImpl11.b(objectArray);
                CallSite callSite = ZkmStringPool.a("r", (long)2165850337171594195L, (long)l4);
                
                if (callSite != false) return 0;
            
                {
                    if (item != null) break block10;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = new Object[0];
                objectArray2[1] = l3;
                objectArray2[0] = "Item not found!";
                ChatImpl.h(objectArray2);
                return 0;
            }
            
            Object[] objectArray = new Object[2];
            objectArray[1] = item;
            objectArray[0] = l2;
            if (this.j(objectArray)) {
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l;
                objectArray3[1] = new Object[0];
                objectArray3[0] = "Removed " + ItemListOption2.a(item);
                ChatImpl.c(objectArray3);
                return 1;
            }
        
            Object[] objectArray = new Object[3];
            objectArray[2] = new Object[0];
            objectArray[1] = l3;
            objectArray[0] = "Item not found!";
            ChatImpl.h(objectArray);
            return 1;
        }))));
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l2;
        literalArgumentBuilder.then(ItemListOption.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)}).then(ItemListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rG.g>"}).executes(commandContext -> {
            long l;
            long l2 = l = r ^ 0x1E932B6DB41AL;
            long l3 = l2 ^ 0x23786D06727EL;
            long l4 = l2 ^ 0x3E91AD7C3C9BL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Items: " + this.a(new Object[0]).size();
            ChatImpl.c(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = this.b(new Object[0]);
            ChatImpl.l(objectArray2);
            return 1;
        })));
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l2;
        literalArgumentBuilder.then(ItemListOption.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)}).then(ItemListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rG.g>"}).executes(commandContext -> {
            long l = r ^ 0x74788F2CAFEAL;
            long l2 = l ^ 0x4993C947698EL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all items...";
            ChatImpl.c(objectArray);
            this.c(new Object[0]);
            return 1;
        })));
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        ListTag listTag;
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        ListTag listTag2 = listTag = new ListTag();
        this.p.forEach(string -> {
            boolean bl;
            long l = r ^ 0x66DA28503A88L;
            CallSite callSite = ZkmStringPool.a("r", (long)1754667053137059204L, (long)l);
            
            bl = listTag2.contains((Object)StringTag.valueOf((String)string));
            if (callSite != false) return;
        
            {
                if (bl) return;
            }
            bl = listTag2.add((Object)StringTag.valueOf((String)string));
        });
        compoundTag.put("Items", (Tag)listTag);
        return compoundTag;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List e(Object[] objectArray) {
        block22: {
            String string;
            CompoundTag compoundTag;
            long l = (Long)objectArray[0];
            CompoundTag compoundTag2 = (CompoundTag)objectArray[1];
            l = r ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-1094473898527345390L, (long)l);
            
            compoundTag = compoundTag2;
            string = "Items";
        
            {
                if (!compoundTag.contains(string)) break block22;
            }
            ListTag listTag = compoundTag2.getListOrEmpty("Items");
            this.p.clear();
            for (Tag tag : listTag) {
                boolean bl;
                List list;
                
                list = this.p;
            
                {
                    if (list.size() >= 65535) break;
                }
                
                
                if (!(tag instanceof StringTag)) continue;
            
                bl = tag.asString().isPresent();
            
                
                
                if (!bl) continue;
            
                this.p.add((String)tag.asString().get());
            
            }
            this.a();
        }
        return this.p;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x4F8561AE32D0L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = compoundTag;
        objectArray2[0] = l2;
        return this.e(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.c(new Object[0]);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.d(new Object[0]);
    }

    static {
        r = 69005588505648L;
        u = new HashMap(13);
        n = new ArrayList();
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

