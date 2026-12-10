/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntArrayMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMap$Entry
 *  it.unimi.dsi.fastutil.objects.Object2IntMaps
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  it.unimi.dsi.fastutil.objects.ObjectIterator
 *  net.minecraft.core.Holder
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.util.StringUtil
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.enchantment.Enchantment
 *  net.minecraft.world.item.enchantment.ItemEnchantments
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.Module;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.invoke.CallSite;
import java.util.Set;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.StringUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ItemHelper7 {
    private static final long a = 29314101533812L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        Item item = (Item)objectArray[1];
        l = a ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)4623939874682940008L, (long)l);
        
        bl = item.components().has(DataComponents.FOOD);
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            if (item == Items.BOW) return true;
        }
        if (item == Items.POTION) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(Object[] objectArray) {
        String string;
        int n;
        CallSite callSite;
        String string2;
        long l;
        block18: {
            block19: {
                String string3;
                String string4;
                block20: {
                    String string5;
                    Holder holder = (Holder)objectArray[0];
                    l = (Long)objectArray[1];
                    l = a ^ l;
                    string2 = StringUtil.stripColor((String)((Object)ZkmStringPool.a("\u00fd", (Object)((Enchantment)holder.value()).description(), (long)3617168051269285637L, (long)l)));
                    callSite = ZkmStringPool.a("r", (long)3489686032740571694L, (long)l);
                    
                    n = string2.contains(" ");
                    if (callSite == null) break block18;
                    if (n == 0) break block19;
                
                    String[] stringArray = string2.split("\\s+");
                    
                    if (stringArray.length < 2) break block19;
                
                    String string6 = stringArray[0].substring(0, 1);
                    String string7 = stringArray[stringArray.length - 1].substring(0, 1);
                    string4 = (string6 + string7).toUpperCase();
                    
                    string5 = string4;
                
                    {
                        if (string5.length() <= 2) break block20;
                    }
                    string3 = string4.substring(0, 2);
                    return string3;
                }
                string3 = string4;
                return string3;
            }
            
            n = string2.length();
        
        }
        
        string = n > 2 ? string2.substring(0, 2) : string2;
    
        
        if (callSite != null) return string;
    
        {
            ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)3723620008229912856L, (long)l) == false ? 1 : 0) != 0, (long)3624534471779233997L, (long)l);
        }
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block10: {
            Set set;
            Object2IntMap object2IntMap;
            block12: {
                ItemStack itemStack;
                block11: {
                    ItemStack itemStack2;
                    itemStack = (ItemStack)objectArray[0];
                    long l = (Long)objectArray[1];
                    object2IntMap = (Object2IntMap)objectArray[2];
                    l = a ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)-159605812058843253L, (long)l);
                    object2IntMap.clear();
                    CallSite callSite2 = callSite;
                    
                    itemStack2 = itemStack;
                
                    {
                        if (itemStack2.isEmpty()) break block10;
                    }
                    
                    
                    if (itemStack.getItem() != Items.ENCHANTED_BOOK) break block11;
                
                    set = ((ItemEnchantments)itemStack.get(DataComponents.STORED_ENCHANTMENTS)).entrySet();
                    break block12;
                
                }
                set = itemStack.getEnchantments().entrySet();
            }
            Set set2 = set;
            for (Object2IntMap.Entry entry : set2) {
                object2IntMap.put((Object)((Holder)entry.getKey()), entry.getIntValue());
            }
        }
    }

    public static Object2IntMap a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ItemStack itemStack = (ItemStack)objectArray[1];
        long l2 = (l = a ^ l) ^ 0x3BA95AC30590L;
        Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = object2IntOpenHashMap;
        objectArray2[1] = l2;
        objectArray2[0] = itemStack;
        ItemHelper7.a(objectArray2);
        return object2IntOpenHashMap;
    }

    public static int a(Object[] objectArray) {
        long l;
        long l2;
        ResourceKey resourceKey;
        ItemStack itemStack;
        block3: {
            int n;
            block2: {
                itemStack = (ItemStack)objectArray[0];
                resourceKey = (ResourceKey)objectArray[1];
                long l3 = (Long)objectArray[2];
                long l4 = l3 = a ^ l3;
                l2 = l4 ^ 0x51887F30FB6EL;
                l = l4 ^ 0x3569CDA9B0ACL;
                CallSite callSite = ZkmStringPool.a("r", (long)-2678871582007480175L, (long)l3);
                
                n = itemStack.isEmpty();
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = 0;
            }
            return n;
        }
        Object2IntArrayMap object2IntArrayMap = new Object2IntArrayMap();
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = object2IntArrayMap;
        objectArray2[1] = l2;
        objectArray2[0] = itemStack;
        ItemHelper7.a(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = resourceKey;
        objectArray3[1] = object2IntArrayMap;
        objectArray3[0] = l;
        return ItemHelper7.b(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int b(Object[] objectArray) {
        Object2IntMap.Entry entry;
        long l = (Long)objectArray[0];
        Object2IntMap object2IntMap = (Object2IntMap)objectArray[1];
        ResourceKey resourceKey = (ResourceKey)objectArray[2];
        l = a ^ l;
        ObjectIterator objectIterator = Object2IntMaps.fastIterable((Object2IntMap)object2IntMap).iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-5329284765881443255L, (long)l);
        while (true) {
            boolean bl;
            if (!objectIterator.hasNext()) return 0;
            entry = (Object2IntMap.Entry)objectIterator.next();
            
            
            bl = ((Holder)entry.getKey()).is(resourceKey);
            continue;
        
        
            {
                if (!bl) continue;
            }
            break;
        }
        return entry.getIntValue();
    }

    public static boolean b(Object[] objectArray) {
        long l;
        long l2;
        ResourceKey resourceKey;
        ItemStack itemStack;
        block3: {
            boolean bl;
            block2: {
                long l3 = (Long)objectArray[0];
                itemStack = (ItemStack)objectArray[1];
                resourceKey = (ResourceKey)objectArray[2];
                long l4 = l3 = a ^ l3;
                l2 = l4 ^ 0x319B8CFE6850L;
                l = l4 ^ 0x6FEA81D1D17DL;
                CallSite callSite = ZkmStringPool.a("r", (long)5326874827368211375L, (long)l3);
                
                bl = itemStack.isEmpty();
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = false;
            }
            return bl;
        }
        Object2IntArrayMap object2IntArrayMap = new Object2IntArrayMap();
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = object2IntArrayMap;
        objectArray2[1] = l2;
        objectArray2[0] = itemStack;
        ItemHelper7.a(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l;
        objectArray3[1] = resourceKey;
        objectArray3[0] = object2IntArrayMap;
        return ItemHelper7.c(objectArray3);
    }

    private static boolean c(Object[] objectArray) {
        Object2IntMap object2IntMap = (Object2IntMap)objectArray[0];
        ResourceKey resourceKey = (ResourceKey)objectArray[1];
        long l = (Long)objectArray[2];
        l = a ^ l;
        ObjectIterator objectIterator = object2IntMap.keySet().iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)4964560175001939622L, (long)l);
        while (objectIterator.hasNext()) {
            Holder holder = (Holder)objectIterator.next();
            
            boolean bl;
            
            bl = holder.is(resourceKey);
        
            if (!bl) continue;
        
            return true;
        }
        return false;
    }

    static {
        long l = a ^ 0x39EE472246BEL;
        if (ZkmStringPool.a("r", (long)-7190023298611448204L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)new Module[4], (long)-6993245791293052010L, (long)l);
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

