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
 *  net.minecraft.world.level.block.entity.BlockEntityType
 */
package dev.boze.client.settings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.ArgumentTypeImpl3;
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
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.block.entity.BlockEntityType;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class OptionBaseSubclass4
extends OptionBase
implements MinecraftAccessor {
    private List n = new ArrayList();
    private List o = new ArrayList();
    public boolean p = true;
    private static final long q = 73677033241728L;
    private static final Map t = new HashMap(13);

    public OptionBaseSubclass4(String string, String string2) {
        super(string, string2);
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
        long l2;
        String string;
        block13: {
            block14: {
                string = (String)objectArray[0];
                l2 = (Long)objectArray[1];
                l = (l2 = q ^ l2) ^ 0x6D381FF2D9A4L;
                callSite = ZkmStringPool.a("r", (long)3978907707196830442L, (long)l2);
                
                bl = this.o.size();
                if (callSite != false) break block13;
            
                {
                    if (bl < 65535 != 0) break block14;
                    return false;
                }
            }
            bl = this.o.contains(string.toUpperCase(Locale.ENGLISH));
        }
        
        if (callSite != false) return bl;
    
        {
            if (bl) return false;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = string;
            if (OptionBaseSubclass4.a(objectArray2) == null) return false;
        }
        this.o.add(string.toUpperCase(Locale.ENGLISH));
        return true;
    }

    public boolean i(Object[] objectArray) {
        String string = (String)objectArray[0];
        return this.o.remove(string.toUpperCase(Locale.ENGLISH));
    }

    public void h(Object[] objectArray) {
        this.n.clear();
        this.o.forEach(string -> {
            long l = q ^ 0x13B2281482BDL;
            long l2 = l ^ 0x5A892792964FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = string;
            BlockEntityType blockEntityType = OptionBaseSubclass4.a(objectArray);
            
            if (blockEntityType != null) {
                this.n.add(blockEntityType);
            }
        
        });
    }

    public static BlockEntityType a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = q ^ l;
        Iterator iterator = BuiltInRegistries.BLOCK_ENTITY_TYPE.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)1159174646652938990L, (long)l);
        while (iterator.hasNext()) {
            BlockEntityType blockEntityType = (BlockEntityType)iterator.next();
            
            if (BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey((Object)blockEntityType).getPath().equalsIgnoreCase(string)) {
                return blockEntityType;
            }
        
            if (callSite != false) continue;
        }
        return null;
    }

    @Override
    public List a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public List b(Object[] objectArray) {
        this.n.clear();
        this.o.clear();
        return this.o;
    }

    @Override
    public List c(Object[] objectArray) {
        return this.o;
    }

    @Override
    public boolean g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ArgumentTypeImpl3.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rp.g>";
        literalArgumentBuilder.then(OptionBaseSubclass4.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp.g>"}).then(OptionBaseSubclass4.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp.g>"}).then(OptionBaseSubclass4.a(objectArray2).executes(var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        }))));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ArgumentTypeImpl3.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rp.g>";
        literalArgumentBuilder.then(OptionBaseSubclass4.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp.g>"}).then(OptionBaseSubclass4.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp.g>"}).then(OptionBaseSubclass4.a(objectArray3).executes(var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        }))));
        literalArgumentBuilder.then(OptionBaseSubclass4.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp.g>"}).then(OptionBaseSubclass4.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp.g>"}).executes(commandContext -> {
            long l = q ^ 0x5166322B7314L;
            long l2 = l ^ 0x114DACB36DC0L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Block Entities: " + this.a(new Object[0]).size();
            ChatImpl.c(objectArray);
            this.a(new Object[0]).forEach(blockEntityType -> {
                long l = q ^ 0x499856E09D91L;
                long l2 = l ^ 0x9B3C8788345L;
                Object[] objectArray = new Object[3];
                objectArray[2] = l2;
                objectArray[1] = new Object[0];
                objectArray[0] = " - (highlight)" + BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(blockEntityType).getPath();
                ChatImpl.c(objectArray);
            });
            return 1;
        })));
        literalArgumentBuilder.then(OptionBaseSubclass4.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp.g>"}).executes(commandContext -> {
            int n;
            long l = q ^ 0x69A08860A433L;
            long l2 = l ^ 0x298B16F8BAE7L;
            CallSite callSite = ZkmStringPool.a("r", (long)6796678239022717839L, (long)l);
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all blocks...";
            ChatImpl.c(objectArray);
            CallSite callSite2 = callSite;
            
            this.b(new Object[0]);
            n = this.p;
            if (callSite2 != false) return n;
        
            {
                if (n == 0) return 1;
            }
            OptionBaseSubclass4.l.levelExtractor.allChanged();
            return 1;
        }));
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
            long l = q ^ 0x71D5B367C56AL;
            CallSite callSite = ZkmStringPool.a("r", (long)4542934295657118422L, (long)l);
            
            bl = listTag2.contains((Object)StringTag.valueOf((String)string));
            if (callSite != false) return;
        
            {
                if (bl) return;
            }
            bl = listTag2.add((Object)StringTag.valueOf((String)string));
        });
        compoundTag.put("Blocks", (Tag)listTag);
        return compoundTag;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List d(Object[] objectArray) {
        block22: {
            String string;
            CompoundTag compoundTag;
            long l = (Long)objectArray[0];
            CompoundTag compoundTag2 = (CompoundTag)objectArray[1];
            l = q ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-2157978045675022091L, (long)l);
            
            compoundTag = compoundTag2;
            string = "Blocks";
        
            {
                if (!compoundTag.contains(string)) break block22;
            }
            ListTag listTag = compoundTag2.getListOrEmpty("Blocks");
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
        long l2 = l ^ 0x3799680AFAA7L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = compoundTag;
        objectArray2[0] = l2;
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

    private static /* synthetic */ void lambda$getBlockEntitiesAsString$0(List list, BlockEntityType blockEntityType) {
        list.add(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey((Object)blockEntityType).getPath());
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

