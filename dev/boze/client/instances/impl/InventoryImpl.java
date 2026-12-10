/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IInventory;
import dev.boze.api.utility.interaction.SwapType;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.misc.AddonSwap;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;

public class InventoryImpl
implements IInventory,
MinecraftAccessor {
    private static final Module a;
    private static final long b;
    private static final Map e;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public int find(Predicate predicate) {
        LocalPlayer localPlayer;
        long l = b ^ 0x22B983987E0AL;
        CallSite callSite = ZkmStringPool.a("r", (long)3803113540462203217L, (long)l);
        
        localPlayer = InventoryImpl.l.player;
    
        {
            if (localPlayer == null) return -1;
        }
        
        if (InventoryImpl.l.player.getInventory() == null) {
            return -1;
        }
    
        int n = 0;
        while (n < InventoryImpl.l.player.getInventory().getContainerSize()) {
            block16: {
                boolean bl;
                ItemStack itemStack = InventoryImpl.l.player.getInventory().getItem(n);
                
                
                bl = predicate.test(itemStack);
            
            
                {
                    if (!bl) break block16;
                    return n;
                }
            }
            ++n;
        }
        return -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public int findInHotbar(Predicate predicate) {
        long l;
        block21: {
            boolean bl;
            LocalPlayer localPlayer;
            l = b ^ 0x1483D84E2375L;
            CallSite callSite = ZkmStringPool.a("r", (long)7617954939308608558L, (long)l);
            
            localPlayer = InventoryImpl.l.player;
        
            {
                if (localPlayer == null) return -1;
            }
            
            if (InventoryImpl.l.player.getInventory() == null) {
                return -1;
            }
        
            
            bl = predicate.test(InventoryImpl.l.player.getMainHandItem());
        
            {
                if (!bl) break block21;
                return InventoryImpl.l.player.getInventory().getSelectedSlot();
            }
        }
        int n = 0;
        while (n <= 8) {
            block22: {
                boolean bl;
                ItemStack itemStack = InventoryImpl.l.player.getInventory().getItem(n);
                
                
                bl = predicate.test(itemStack);
            
            
                {
                    if (!bl) break block22;
                    return n;
                }
            }
            ++n;
        }
        return -1;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean swapToSlot(int var1_1, SwapType var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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

    @Override
    public void swapBack() {
        long l = b ^ 0x1609C13F470BL;
        long l2 = l ^ 0x248ABA682257L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = a;
        PacketComponent2.i(objectArray);
    }

    static {
        b = 45055131143778L;
        e = new HashMap(13);
        a = new AddonSwap();
    }
}

