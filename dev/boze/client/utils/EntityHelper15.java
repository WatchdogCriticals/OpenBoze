/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.tags.EntityTypeTags
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.MobCategory
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.util.Set;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.MobCategory;

public class EntityHelper15 {
    private static final Set a;
    private static final long b;

    public static boolean a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = b ^ l) ^ 0x3BDE42A57216L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = entity.getType();
        return EntityHelper15.c(objectArray2);
    }

    public static boolean b(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = b ^ l) ^ 0x24FB754A792AL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = entity.getType();
        return EntityHelper15.d(objectArray2);
    }

    /*
     * Exception decompiling
     */
    public static boolean c(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [14[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static boolean d(Object[] objectArray) {
        boolean bl;
        EntityType entityType = (EntityType)objectArray[0];
        long l = (Long)objectArray[1];
        l = b ^ l;
        
        bl = entityType.getCategory() == MobCategory.MONSTER;
    
        return bl;
    }

    public static boolean e(Object[] objectArray) {
        EntityType entityType = (EntityType)objectArray[0];
        return entityType.builtInRegistryHolder().is(EntityTypeTags.BOAT);
    }

    public static boolean f(Object[] objectArray) {
        EntityType entityType = (EntityType)objectArray[0];
        return a.contains(entityType);
    }

    static {
        b = 33816711163700L;
        a = Set.of(EntityTypes.MINECART, EntityTypes.CHEST_MINECART, EntityTypes.FURNACE_MINECART, EntityTypes.TNT_MINECART, EntityTypes.HOPPER_MINECART, EntityTypes.SPAWNER_MINECART, EntityTypes.COMMAND_BLOCK_MINECART);
    }
}

