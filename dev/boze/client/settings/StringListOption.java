/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.StringTag
 *  net.minecraft.nbt.Tag
 */
package dev.boze.client.settings;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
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
import java.util.Optional;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class StringListOption
extends OptionBase
implements MinecraftAccessor {
    private List n;
    private static final long o = 31971398062958L;
    private static final Map r = new HashMap(13);

    public StringListOption(String string, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = new ArrayList();
    }

    public StringListOption(String string, long l, String string2, OptionBase optionBase) {
        long l2 = (l = o ^ l) ^ 0x67D9179F68B9L;
        super(string, string2, optionBase, l2);
        this.n = new ArrayList();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        String string;
        block10: {
            block11: {
                string = (String)objectArray[0];
                l = (Long)objectArray[1];
                l = o ^ l;
                callSite = ZkmStringPool.a("r", (long)-7723237760308653812L, (long)l);
                
                bl = this.n.size();
                if (callSite != false) break block10;
            
                {
                    if (bl < 65535 != 0) break block11;
                    return false;
                }
            }
            bl = this.n.contains(string);
        }
        
        if (callSite != false) return bl;
    
        {
            if (bl) return false;
        }
        this.n.add(string);
        return true;
    }

    public boolean i(Object[] objectArray) {
        String string = (String)objectArray[0];
        return this.n.remove(string);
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
    public List c(Object[] objectArray) {
        return this.n;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l2 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.greedyString();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rW.g>";
        literalArgumentBuilder.then(StringListOption.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(StringListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rW.g>"}).then(StringListOption.a(objectArray3).executes(this::lambda$build$0))));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = StringArgumentType.greedyString();
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rW.g>";
        literalArgumentBuilder.then(StringListOption.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)}).then(StringListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rW.g>"}).then(StringListOption.a(objectArray5).executes(this::lambda$build$1))));
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l2;
        literalArgumentBuilder.then(StringListOption.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)}).then(StringListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rW.g>"}).executes(commandContext -> {
            long l;
            long l2 = l = o ^ 0xC8B985EE613L;
            long l3 = l2 ^ 0x12B1A8711729L;
            long l4 = l2 ^ 0xF58680B59CCL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Strings: " + this.a(new Object[0]).size();
            ChatImpl.c(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = this.a(new Object[0]).stream().map(string -> "\"" + string + "\"").toList();
            ChatImpl.l(objectArray2);
            return 1;
        })));
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l2;
        literalArgumentBuilder.then(StringListOption.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)}).then(StringListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rW.g>"}).executes(commandContext -> {
            long l = o ^ 0xBA62C5C121AL;
            long l2 = l ^ 0x159C1C73E320L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all strings...";
            ChatImpl.c(objectArray);
            this.b(new Object[0]);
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
        this.n.forEach(string -> {
            boolean bl;
            long l = o ^ 0x17CE01515158L;
            CallSite callSite = ZkmStringPool.a("r", (long)5103269790024694826L, (long)l);
            
            bl = listTag2.contains((Object)StringTag.valueOf((String)string));
            if (callSite == false) return;
        
            {
                if (bl) return;
            }
            bl = listTag2.add((Object)StringTag.valueOf((String)string));
        });
        compoundTag.put("Strings", (Tag)listTag);
        return compoundTag;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List d(Object[] objectArray) {
        Optional optional;
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        l = o ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)72298418635195613L, (long)l);
        
        optional = compoundTag.getList("Strings");
    
        {
            if (!optional.isPresent()) return this.n;
        }
        ListTag listTag = (ListTag)compoundTag.getList("Strings").get();
        this.n.clear();
        Iterator iterator = listTag.iterator();
        while (iterator.hasNext()) {
            boolean bl;
            Tag tag;
            block16: {
                List list;
                tag = (Tag)iterator.next();
                
                list = this.n;
            
                {
                    if (list.size() < 65535) break block16;
                    return this.n;
                }
            }
            
            bl = tag instanceof StringTag;
        
            if (!bl) continue;
            tag.asString().ifPresent(this.n::add);
        }
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x129AF12FF441L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag;
        return this.d(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.b(new Object[0]);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.c(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$1(CommandContext var1_1) {
        block7: {
            v0 = var2_2 = StringListOption.o ^ 72649208052221L;
            var4_3 = v0 ^ 46470002195796L;
            var6_4 = v0 ^ 101330191567047L;
            var9_5 = StringArgumentType.getString((CommandContext)var1_1, (String)"string");
            var8_6 = ZkmStringPool.a("r", (long)3202854809333524911L, (long)var2_2);
            
            if (var8_6 != false) break block7;
        
            {
                if (!this.i(new Object[]{var9_5})) ** GOTO lbl26
            }
            v3 = new Object[3];
            v3[2] = var6_4;
            v3[1] = new Object[0];
            v3[0] = "Removed \"" + var9_5 + "\"";
            ChatImpl.c(v3);
        }
        
        if (var8_6 == false) return 1;
lbl26:
        // 2 sources

        v4 = new Object[3];
        v4[2] = new Object[0];
        v4[1] = var4_3;
        v4[0] = "String not found!";
        ChatImpl.h(v4);
        return 1;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block7: {
            v0 = var2_2 = StringListOption.o ^ 38372738865237L;
            var4_3 = v0 ^ 82150053125372L;
            var6_4 = v0 ^ 66917357840751L;
            var8_5 = v0 ^ 38142011017829L;
            var11_6 = StringArgumentType.getString((CommandContext)var1_1, (String)"string");
            var10_7 = ZkmStringPool.a("r", (long)998307691597973511L, (long)var2_2);
            
            if (var10_7 != false) break block7;
        
            {
                v3 = new Object[2];
                v3[1] = var8_5;
                v3[0] = var11_6;
                if (!this.h(v3)) ** GOTO lbl31
            }
            v4 = new Object[3];
            v4[2] = var6_4;
            v4[1] = new Object[0];
            v4[0] = "Added \"" + var11_6 + "\"";
            ChatImpl.c(v4);
        }
        
        if (var10_7 == false) return 1;
lbl31:
        // 2 sources

        v5 = new Object[3];
        v5[2] = new Object[0];
        v5[1] = var4_3;
        v5[0] = "String already exists!";
        ChatImpl.h(v5);
        return 1;
    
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

