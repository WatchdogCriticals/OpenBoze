/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.item.Item
 */
package dev.boze.client.settings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.ArgumentTypeImpl12;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ItemListOption2
extends OptionBase
implements MinecraftAccessor {
    private String n = "";
    private static final long o = 58365306094080L;
    private static final Map r = new HashMap(13);

    public ItemListOption2(String string, String string2) {
        super(string, string2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Item a(Object[] objectArray) {
        Item item;
        Item item2;
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = o ^ l;
        Iterator iterator = BuiltInRegistries.ITEM.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-6663560334489839234L, (long)l);
        while (true) {
            if (!iterator.hasNext()) return null;
            item2 = (Item)iterator.next();
            
            item = item2;
            if (callSite == false) return item;
            continue;
        
            {
                if (!ItemListOption2.a(item).equalsIgnoreCase(string)) continue;
            }
            break;
        }
        item = item2;
        return item;
    }

    public static String a(Item item) {
        long l = o ^ 0xD54C0094B4EL;
        return ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)item.getDescriptionId(), (long)974069141856468864L, (long)l), (long)767156520514814230L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Item b(Object[] objectArray) {
        String string;
        long l;
        block11: {
            block12: {
                CallSite callSite;
                long l2;
                block10: {
                    l2 = (Long)objectArray[0];
                    l = (l2 = o ^ l2) ^ 0x69BB168117L;
                    callSite = ZkmStringPool.a("r", (long)6958468599184448105L, (long)l2);
                    
                    string = this.n;
                    if (callSite == false) break block10;
                
                    {
                        if (string == null) return null;
                    }
                    string = this.n;
                }
                
                if (callSite == false) break block11;
            
                {
                    if (!string.isEmpty()) break block12;
                    return null;
                }
            }
            string = this.n;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = string;
        return ItemListOption2.a(objectArray2);
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l2 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ArgumentTypeImpl12.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rH.g>";
        literalArgumentBuilder.then(ItemListOption2.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(ItemListOption2.a(objectArray3).executes(commandContext -> {
            long l;
            long l2 = l = o ^ 0x531F41A9AB69L;
            long l3 = l2 ^ 0x1348C4E8FEAEL;
            long l4 = l2 ^ 0x6523A1030B3DL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "item";
                objectArray[0] = commandContext;
                Item item = ArgumentTypeImpl12.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Set item to " + ItemListOption2.a(item);
                ChatImpl.c(objectArray2);
                this.n = ItemListOption2.a(item);
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l3;
                objectArray[0] = "Item not found!";
                ChatImpl.h(objectArray);
                return 0;
            }
        })));
        return true;
    }

    @Override
    public String b(Object[] objectArray) {
        return this.n;
    }

    @Override
    public String c(Object[] objectArray) {
        this.n = null;
        return null;
    }

    public String d(Object[] objectArray) {
        String string = (String)objectArray[0];
        this.n = string;
        return string;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        
        if (this.n != null) {
            compoundTag.putString(this.a, this.n);
        }
    
        return compoundTag;
    }

    public String e(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        compoundTag.getString(this.a).ifPresent(string -> {
            this.n = string;
        });
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return this.e(new Object[]{compoundTag});
    }

    @Override
    public Object b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.c(new Object[0]);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.b(new Object[0]);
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

