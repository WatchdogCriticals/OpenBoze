/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.resources.Identifier
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.settings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SlotListOption
extends OptionBase
implements MinecraftAccessor {
    private Map n = new LinkedHashMap();
    private final Map o = new HashMap();
    private static final long p = 7081918758338L;
    private static final Map s = new HashMap(13);

    public SlotListOption(String string, String string2) {
        super(string, string2);
    }

    public Item a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        return (Item)this.n.get(n);
    }

    public boolean h(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        return this.n.containsKey(n);
    }

    public void h(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        Item item = (Item)objectArray[1];
        this.n.put(n, item);
    }

    public boolean i(Object[] objectArray) {
        boolean bl;
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        l = p ^ l;
        
        bl = this.n.remove(n) != null;
    
        return bl;
    }

    public ItemStack a(Object[] objectArray) {
        Item item = (Item)objectArray[0];
        return this.o.computeIfAbsent(item, Item::getDefaultInstance);
    }

    @Override
    public Map a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public Map b(Object[] objectArray) {
        this.n.clear();
        return this.n;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l2 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        literalArgumentBuilder.then(SlotListOption.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(SlotListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rT.g>"}).executes(commandContext -> {
            ArrayList arrayList;
            long l;
            long l2 = l = p ^ 0x36BA68458F13L;
            long l3 = l2 ^ 0x33E350F91085L;
            long l4 = l2 ^ 0x2E0A90835E60L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Saved slots: " + this.n.size();
            ChatImpl.c(objectArray);
            ArrayList arrayList2 = arrayList = new ArrayList();
            this.n.forEach((n, item) -> {
                long l = p ^ 0x4202E16A3516L;
                long l2 = l ^ 0xA93A591F3BEL;
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = (int)n;
                arrayList2.add(SlotListOption.b(objectArray) + ": " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)item.getDefaultInstance().getHoverName(), (long)5509759465332689217L, (long)l)));
            });
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = arrayList;
            ChatImpl.l(objectArray2);
            return 1;
        })));
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        literalArgumentBuilder.then(SlotListOption.a(new Object[]{((String)this.a(objectArray3)).toLowerCase(Locale.ROOT)}).then(SlotListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rT.g>"}).executes(commandContext -> {
            long l = p ^ 0x99B0907D924L;
            long l2 = l ^ 0xCC231BB46B2L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all saved slots...";
            ChatImpl.c(objectArray);
            this.b(new Object[0]);
            return 1;
        })));
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String b(Object[] objectArray) {
        String string;
        int n;
        block5: {
            int n2;
            block6: {
                n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = p ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-4590921833403120236L, (long)l);
                
                n = n2;
                if (callSite != false) break block5;
            
                {
                    if (n >= 9) break block6;
                }
                string = "Hotbar " + (n2 + 1);
                return string;
            }
            n = n2;
        }
        string = "Slot " + n;
        return string;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        ListTag listTag;
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        ListTag listTag2 = listTag = new ListTag();
        this.n.forEach((n, item) -> {
            CompoundTag compoundTag = new CompoundTag();
            compoundTag.putInt("Slot", n.intValue());
            compoundTag.putString("Item", BuiltInRegistries.ITEM.getKey(item).toString());
            listTag2.add((Object)compoundTag);
        });
        compoundTag.put("Slots", (Tag)listTag);
        return compoundTag;
    }

    /*
     * Loose catch block
     */
    @Override
    public Map c(Object[] objectArray) {
        long l;
        CompoundTag compoundTag;
        block26: {
            compoundTag = (CompoundTag)objectArray[0];
            l = (Long)objectArray[1];
            l = p ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)62867097692944935L, (long)l);
            CompoundTag compoundTag2 = compoundTag;
            String string = "Slots";
            {
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)12659931359627873L, (long)l);
                }
            }
            try {
                if (!compoundTag2.getList(string).isEmpty()) break block26;
                return this.n;
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)12659931359627873L, (long)l);
            }
        }
        this.n.clear();
        for (Tag tag : compoundTag.getListOrEmpty("Slots")) {
            Item item;
            try {
                if (!(tag instanceof CompoundTag)) continue;
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)12659931359627873L, (long)l);
            }
            CompoundTag compoundTag3 = (CompoundTag)tag;
            int n = compoundTag3.getIntOr("Slot", -1);
            try {
                if (n < 0) continue;
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)12659931359627873L, (long)l);
            }
            try {
                if (n > 35) {
                    continue;
                }
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)12659931359627873L, (long)l);
            }
            String string2 = compoundTag3.getStringOr("Item", "");
            String string2 = string2;
            {
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)12659931359627873L, (long)l);
                }
            }
            try {
                if (string2.isEmpty()) {
                    continue;
                }
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)12659931359627873L, (long)l);
            }
            try {
                item = (Item)BuiltInRegistries.ITEM.getValue(Identifier.parse((String)string2));
            }
            catch (Exception exception) {
                continue;
            }
            try {
                if (item == null) continue;
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)12659931359627873L, (long)l);
            }
            try {
                try {
                    if (item == Items.AIR) {
                        continue;
                    }
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)12659931359627873L, (long)l);
                }
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)12659931359627873L, (long)l);
            }
            this.n.put(n, item);
        }
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x79C7BE509937L;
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

