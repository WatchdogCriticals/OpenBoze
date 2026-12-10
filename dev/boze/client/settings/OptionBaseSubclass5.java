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
 *  net.minecraft.world.level.block.Block
 */
package dev.boze.client.settings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.ArgumentTypeImpl4;
import dev.boze.client.command.arguments.ArgumentTypeImpl5;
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
import java.util.function.BooleanSupplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.block.Block;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class OptionBaseSubclass5
extends OptionBase
implements MinecraftAccessor {
    private static final List n;
    private List o;
    private List p;
    public boolean q;
    private static final long r;
    private static final Map u;

    public OptionBaseSubclass5(String string, String string2) {
        super(string, string2);
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = true;
        n.add(this);
    }

    public OptionBaseSubclass5(String string, String string2, BooleanSupplier booleanSupplier, long l, OptionBase optionBase) {
        long l2 = (l = r ^ l) ^ 0x6193ED85C0D9L;
        super(string, string2, l2, booleanSupplier, optionBase);
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = true;
        n.add(this);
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
                l = (l2 = r ^ l2) ^ 0x7C79C2468DB4L;
                callSite = ZkmStringPool.a("r", (long)4058430195051332266L, (long)l2);
                
                bl = this.p.size();
                if (callSite == false) break block13;
            
                {
                    if (bl < 65535 != 0) break block14;
                    return false;
                }
            }
            bl = this.p.contains(string.toUpperCase(Locale.ENGLISH));
        }
        
        if (callSite == false) return bl;
    
        {
            if (bl) return false;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = string;
            objectArray2[0] = l;
            if (OptionBaseSubclass5.a(objectArray2) == null) return false;
        }
        this.p.add(string.toUpperCase(Locale.ENGLISH));
        return true;
    }

    public boolean i(Object[] objectArray) {
        String string = (String)objectArray[0];
        return this.p.remove(string.toUpperCase(Locale.ENGLISH));
    }

    public void a() {
        this.o.clear();
        this.p.forEach(string -> {
            long l = r ^ 0x12DD32E66C97L;
            Iterator iterator = BuiltInRegistries.BLOCK.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)1180880320040413851L, (long)l);
            while (iterator.hasNext()) {
                block6: {
                    boolean bl;
                    Block block = (Block)iterator.next();
                    
                    bl = ((String)((Object)ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)1687845900527934687L, (long)l))).equalsIgnoreCase((String)string);
                    if (callSite == false) break block6;
                
                    {
                        if (!bl) break block6;
                    }
                    bl = this.o.add(block);
                }
                if (callSite != false) continue;
            }
        });
    }

    public static void h(Object[] objectArray) {
        n.forEach(OptionBaseSubclass5::a);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Block a(Object[] objectArray) {
        Block block;
        Block block2;
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = r ^ l;
        Iterator iterator = BuiltInRegistries.BLOCK.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-3605637231445346546L, (long)l);
        while (true) {
            if (!iterator.hasNext()) return null;
            block2 = (Block)iterator.next();
            
            block = block2;
            if (callSite == false) return block;
            continue;
        
            {
                if (!((String)((Object)ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)-3821006827138203318L, (long)l))).equalsIgnoreCase(string)) continue;
            }
            break;
        }
        block = block2;
        return block;
    }

    @Override
    public List a(Object[] objectArray) {
        return this.o;
    }

    @Override
    public List b(Object[] objectArray) {
        this.o.clear();
        this.p.clear();
        return this.p;
    }

    @Override
    public List c(Object[] objectArray) {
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
        objectArray3[1] = ArgumentTypeImpl4.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rq.g>";
        literalArgumentBuilder.then(OptionBaseSubclass5.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(OptionBaseSubclass5.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rq.g>"}).then(OptionBaseSubclass5.a(objectArray3).executes(var1_1 -> {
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
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = ArgumentTypeImpl5.a(new Object[]{this});
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rq.g>";
        literalArgumentBuilder.then(OptionBaseSubclass5.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)}).then(OptionBaseSubclass5.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rq.g>"}).then(OptionBaseSubclass5.a(objectArray5).executes(var1_1 -> {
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
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l2;
        literalArgumentBuilder.then(OptionBaseSubclass5.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)}).then(OptionBaseSubclass5.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rq.g>"}).executes(commandContext -> {
            long l;
            long l2 = l = r ^ 0x47D299B66EA5L;
            long l3 = l2 ^ 0x7C4A970BF4E1L;
            long l4 = l2 ^ 0x61A35771BA04L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Blocks: " + this.a(new Object[0]).size();
            ChatImpl.c(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = this.a(new Object[0]).stream().map(block -> {
                long l = r ^ 0x2487FE80D668L;
                return ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)-5939305912031795680L, (long)l);
            }).toList();
            ChatImpl.l(objectArray2);
            return 1;
        })));
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l2;
        literalArgumentBuilder.then(OptionBaseSubclass5.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)}).then(OptionBaseSubclass5.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rq.g>"}).executes(commandContext -> {
            int n;
            long l = r ^ 0x34D1DC102CD5L;
            long l2 = l ^ 0xF49D2ADB691L;
            CallSite callSite = ZkmStringPool.a("r", (long)5774021988548111065L, (long)l);
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all blocks...";
            ChatImpl.c(objectArray);
            CallSite callSite2 = callSite;
            
            this.b(new Object[0]);
            n = this.q;
            if (callSite2 == false) return n;
        
            {
                if (n == 0) return 1;
            }
            OptionBaseSubclass5.l.levelExtractor.allChanged();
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
            long l = r ^ 0x15B4BD327E05L;
            CallSite callSite = ZkmStringPool.a("r", (long)212041974668474377L, (long)l);
            
            bl = listTag2.contains((Object)StringTag.valueOf((String)string));
            if (callSite == false) return;
        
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
            CompoundTag compoundTag2 = (CompoundTag)objectArray[0];
            long l = (Long)objectArray[1];
            l = r ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-9168551886044707553L, (long)l);
            
            compoundTag = compoundTag2;
            string = "Blocks";
        
            {
                if (!compoundTag.contains(string)) break block22;
            }
            ListTag listTag = compoundTag2.getListOrEmpty("Blocks");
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
        long l2 = l ^ 0x2E9D68BE1EFDL;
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

    private static /* synthetic */ void lambda$getBlocksAsString$0(List list, Block block) {
        long l = r ^ 0x434C4E65C861L;
        list.add(ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)-5505017818131548119L, (long)l));
    }

    static {
        r = 62336438204432L;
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

