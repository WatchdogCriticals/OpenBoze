/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.StringTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.world.entity.EntityType
 */
package dev.boze.client.settings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.ArgumentTypeImpl6;
import dev.boze.client.command.arguments.ArgumentTypeImpl7;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.EntityType;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class OptionBaseSubclass7
extends OptionBase
implements MinecraftAccessor {
    private List n = new ArrayList();
    private List o = new ArrayList();
    private Predicate p = null;
    private static final long q = 98964555636596L;
    private static final Map t = new HashMap(13);

    public OptionBaseSubclass7(String string, String string2) {
        super(string, string2);
    }

    @Override
    public OptionBaseSubclass7 a(Object[] objectArray) {
        Predicate predicate = (Predicate)objectArray[0];
        this.p = predicate;
        return this;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(EntityType entityType) {
        Predicate predicate;
        CallSite callSite;
        long l;
        block10: {
            l = q ^ 0x1C1E412260BCL;
            callSite = ZkmStringPool.a("r", (long)8875530639825715668L, (long)l);
            
            if (entityType == null) return false;
        
            {
                predicate = this.p;
                if (callSite == false) break block10;
                if (predicate == null) return true;
            }
            predicate = this.p;
        }
        
        boolean bl = predicate.test(entityType);
        if (callSite == false) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean h(Object[] objectArray) {
        String string;
        block14: {
            boolean bl;
            EntityType entityType;
            long l;
            block13: {
                long l2;
                String string2;
                block12: {
                    int n;
                    l = (Long)objectArray[0];
                    string2 = (String)objectArray[1];
                    l2 = (l = q ^ l) ^ 0x441D60E02300L;
                    CallSite callSite = ZkmStringPool.a("r", (long)7425116643853688307L, (long)l);
                    
                    n = this.o.size();
                    if (callSite == false) return n != 0;
                
                    if (n < 65535) break block12;
                    return 0 != 0;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = string2;
                objectArray2[0] = l2;
                entityType = OptionBaseSubclass7.a(objectArray2);
                
                if (this.a(entityType)) break block13;
                return false;
            
            }
            string = BuiltInRegistries.ENTITY_TYPE.getKey((Object)entityType).getPath().toUpperCase(Locale.ENGLISH);
            
            bl = this.o.contains(string);
        
            if (!bl) break block14;
            return false;
        }
        this.o.add(string);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean i(Object[] objectArray) {
        boolean bl;
        EntityType entityType = (EntityType)objectArray[0];
        long l = (Long)objectArray[1];
        l = q ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)7426012337208450550L, (long)l);
        
        if (entityType == null) return false;
    
        {
            bl = this.n.contains(entityType);
            if (callSite == false) return bl;
        }
        if (!bl) return false;
        return true;
    }

    public boolean j(Object[] objectArray) {
        String string;
        long l = (Long)objectArray[0];
        String string2 = (String)objectArray[1];
        long l2 = (l = q ^ l) ^ 0x41E8545EE149L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string2;
        objectArray2[0] = l2;
        EntityType entityType = OptionBaseSubclass7.a(objectArray2);
        
        string = entityType != null ? BuiltInRegistries.ENTITY_TYPE.getKey((Object)entityType).getPath().toUpperCase(Locale.ENGLISH) : string2.toUpperCase(Locale.ENGLISH);
    
        String string3 = string;
        return this.o.remove(string3);
    }

    public void h(Object[] objectArray) {
        this.n.clear();
        this.o.forEach(string -> {
            long l = q ^ 0x53B7124EB49AL;
            long l2 = l ^ 0x639CF4D9EB01L;
            Object[] objectArray = new Object[2];
            objectArray[1] = string;
            objectArray[0] = l2;
            EntityType entityType = OptionBaseSubclass7.a(objectArray);
            
            if (entityType != null) {
                this.n.add(entityType);
            }
        
        });
    }

    @Override
    public List a(Object[] objectArray) {
        ArrayList arrayList;
        ArrayList arrayList2 = arrayList = new ArrayList();
        this.n.forEach(entityType -> arrayList2.add(BuiltInRegistries.ENTITY_TYPE.getKey(entityType).getPath()));
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static EntityType a(Object[] objectArray) {
        EntityType entityType;
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = q ^ l;
        Iterator iterator = BuiltInRegistries.ENTITY_TYPE.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)6593074296010203527L, (long)l);
        while (iterator.hasNext()) {
            boolean bl;
            entityType = (EntityType)iterator.next();
            
            bl = BuiltInRegistries.ENTITY_TYPE.getKey((Object)entityType).getPath().equalsIgnoreCase(string);
        
            {
                if (!bl) continue;
                return entityType;
            }
        }
        iterator = BuiltInRegistries.ENTITY_TYPE.iterator();
        while (true) {
            EntityType entityType2;
            if (!iterator.hasNext()) return null;
            entityType = (EntityType)iterator.next();
            
            entityType2 = entityType;
            continue;
        
            {
                if (!((String)((Object)ZkmStringPool.a("\u00fd", (Object)entityType2.getDescription(), (long)6573546073300491790L, (long)l))).equalsIgnoreCase(string)) continue;
            }
            break;
        }
        return entityType;
    }

    @Override
    public List b(Object[] objectArray) {
        return this.n;
    }

    @Override
    public List c(Object[] objectArray) {
        this.n.clear();
        this.o.clear();
        return this.o;
    }

    public List d(Object[] objectArray) {
        return this.o;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l2 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ArgumentTypeImpl6.a(new Object[]{this});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rx.g>";
        literalArgumentBuilder.then(OptionBaseSubclass7.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(OptionBaseSubclass7.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rx.g>"}).then(OptionBaseSubclass7.a(objectArray3).executes(commandContext -> {
            String string;
            long l;
            block17: {
                boolean bl;
                EntityType entityType;
                long l2;
                long l3;
                long l4;
                block16: {
                    boolean bl2;
                    block15: {
                        long l5 = l4 = q ^ 0x753AF5CD7699L;
                        l3 = l5 ^ 0x5B0D88951576L;
                        l2 = l5 ^ 0x5A79B0F57E2AL;
                        l = l5 ^ 0x2C12D51E8BB9L;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = "entity";
                        objectArray[0] = commandContext;
                        entityType = ArgumentTypeImpl6.b(objectArray);
                        CallSite callSite = ZkmStringPool.a("r", (long)7856900304796080113L, (long)l4);
                        
                        if (callSite == false) return 0;
                    
                        {
                            if (entityType != null) break block15;
                        }
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = new Object[0];
                        objectArray2[1] = l2;
                        objectArray2[0] = "Entity not found!";
                        ChatImpl.h(objectArray2);
                        return 0;
                    }
                    
                    bl2 = this.a(entityType);
                
                    {
                        if (bl2) break block16;
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = new Object[0];
                    objectArray[1] = l2;
                    objectArray[0] = "Entity not supported here!";
                    ChatImpl.h(objectArray);
                    return 0;
                }
                string = BuiltInRegistries.ENTITY_TYPE.getKey((Object)entityType).getPath();
                
                Object[] objectArray = new Object[2];
                objectArray[1] = string;
                objectArray[0] = l3;
                bl = this.h(objectArray);
            
                {
                    if (bl) break block17;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l2;
                objectArray[0] = "Already added!";
                ChatImpl.h(objectArray);
                return 0;
            }
            this.h(new Object[0]);
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Added " + string;
            ChatImpl.c(objectArray);
            return 1;
        }))));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = ArgumentTypeImpl7.a(new Object[]{this});
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rx.g>";
        literalArgumentBuilder.then(OptionBaseSubclass7.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)}).then(OptionBaseSubclass7.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rx.g>"}).then(OptionBaseSubclass7.a(objectArray5).executes(commandContext -> {
            block5: {
                EntityType entityType;
                long l;
                long l2;
                block6: {
                    long l3;
                    long l4 = l3 = q ^ 0x739F0354C42EL;
                    long l5 = l4 ^ 0x5CDC466CCC9DL;
                    l2 = l4 ^ 0x2AB72387390EL;
                    l = l4 ^ 0x585D4AB26588L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "entity";
                    objectArray[0] = commandContext;
                    entityType = ArgumentTypeImpl7.b(objectArray);
                    CallSite callSite = ZkmStringPool.a("r", (long)-2324324052134599354L, (long)l3);
                    
                    if (callSite == false) break block5;
                
                    {
                        if (entityType != null) break block6;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = new Object[0];
                    objectArray2[1] = l5;
                    objectArray2[0] = "Entity not found!";
                    ChatImpl.h(objectArray2);
                    return 0;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l2;
                objectArray[1] = new Object[0];
                objectArray[0] = "Removed " + BuiltInRegistries.ENTITY_TYPE.getKey((Object)entityType).getPath();
                ChatImpl.c(objectArray);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = BuiltInRegistries.ENTITY_TYPE.getKey((Object)entityType).getPath();
                objectArray3[0] = l;
                this.j(objectArray3);
                this.h(new Object[0]);
            }
            return 1;
        }))));
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l2;
        literalArgumentBuilder.then(OptionBaseSubclass7.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)}).then(OptionBaseSubclass7.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rx.g>"}).executes(commandContext -> {
            long l;
            long l2 = l = q ^ 0x51FC5CAA2121L;
            long l3 = l2 ^ 0x8D47C79DC01L;
            long l4 = l2 ^ 0x153DBC0392E4L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Entities: " + this.b(new Object[0]).size();
            ChatImpl.c(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = this.a(new Object[0]);
            ChatImpl.l(objectArray2);
            return 1;
        })));
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l2;
        literalArgumentBuilder.then(OptionBaseSubclass7.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)}).then(OptionBaseSubclass7.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rx.g>"}).executes(commandContext -> {
            long l = q ^ 0x3441C7731BADL;
            long l2 = l ^ 0x6D69E7A0E68DL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all entities...";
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
        this.o.forEach(string -> {
            boolean bl;
            long l = q ^ 0x3BBC2ECB62C4L;
            CallSite callSite = ZkmStringPool.a("r", (long)8742647642305151916L, (long)l);
            
            bl = listTag2.contains((Object)StringTag.valueOf((String)string));
            if (callSite == false) return;
        
            {
                if (bl) return;
            }
            bl = listTag2.add((Object)StringTag.valueOf((String)string));
        });
        compoundTag.put("Entities", (Tag)listTag);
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
            l = q ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)3558927453086414014L, (long)l);
            
            compoundTag = compoundTag2;
            string = "Entities";
        
            {
                if (!compoundTag.contains(string)) break block22;
            }
            ListTag listTag = compoundTag2.getListOrEmpty("Entities");
            this.o.clear();
            for (Tag tag : listTag) {
                boolean bl;
                List list;
                
                list = this.o;
            
                {
                    if (list.size() >= 65535) break;
                }
                
                
                if (!(tag instanceof StringTag)) continue;
            
                bl = tag.asString().isPresent();
            
                
                
                if (!bl) continue;
            
                this.o.add((String)tag.asString().get());
            
            }
            this.h(new Object[0]);
        }
        return this.o;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x572627D8C838L;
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

