/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.item.AxeItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.MaceItem
 *  net.minecraft.world.item.TridentItem
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SlotType;
import dev.boze.client.enums.SwordAxeMode;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.ModuleState7;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.TridentItem;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AttributeSwap
extends Module {
    public static final AttributeSwap x;
    private final ModeOption y;
    private final ValueSetting2 z;
    private final ModeOption A;
    private final ValueSetting2 B;
    private final TargetComponent1 C;
    private int D;
    private int E;
    private static final long F;
    private static final Map I;

    private AttributeSwap() {
        long l = F ^ 0xEDF4A38D986L;
        long l2 = l ^ 0x5E12C3C05D2BL;
        super("AttributeSwap", "Swap on attack to another item, to swap their two attributes", HudGraphMode.Combat, l2);
        this.y = new ModeOption("Mode", SlotType.Slot, "Swap mode: by slot or weapon type");
        this.z = new ValueSetting2("Slot", 0, 0, 8, 1, "The hotbar slot to swap to", () -> {
            boolean bl;
            long l = F ^ 0x6BA0917D94EDL;
            
            bl = this.y.a() == SlotType.Slot;
        
            return bl;
        });
        this.A = new ModeOption("Type", SwordAxeMode.Sword, "Weapon type to swap to", () -> {
            boolean bl;
            long l = F ^ 0x5239F9065F97L;
            
            bl = this.y.a() == SlotType.Type;
        
            return bl;
        });
        this.B = new ValueSetting2("SwapBack", 0, 0, 10, 1, "Swap back after this many ticks\nSet to 0 to disable swap back\n");
        this.C = new TargetComponent1();
        this.D = -1;
        this.E = 0;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.D = -1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(SingletonHolder2 singletonHolder2) {
        Object object;
        long l;
        long l2;
        block10: {
            block11: {
                CallSite callSite;
                block8: {
                    block9: {
                        long l3 = l2 = F ^ 0x59B296D01B27L;
                        long l4 = l3 ^ 0x4A02FD1BAC91L;
                        l = l3 ^ 0x361287EBED99L;
                        callSite = ZkmStringPool.a("r", (long)6569344345729888634L, (long)l2);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6601016426381238271L, (long)l2);
                        if (callSite != null) break block8;
                        if (object != false) break block9;
                        return;
                    
                    }
                    object = this.D;
                }
                
                if (callSite != null) break block10;
            
                if (object == -1) break block11;
                return;
            }
            object = AttributeSwap.l.options.keyAttack.isDown();
        }
        if (object == false) {
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6599325773184770061L, (long)l2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(ModuleState7 moduleState7) {
        Object object;
        long l;
        long l2;
        block12: {
            long l3;
            block13: {
                CallSite callSite;
                block10: {
                    block11: {
                        long l4 = l2 = F ^ 0x7F357B758AA3L;
                        long l5 = l4 ^ 0x6C8510BE3D15L;
                        l = l4 ^ 0x10956A4E7C1DL;
                        l3 = l4 ^ 0x24071DF52578L;
                        callSite = ZkmStringPool.a("r", (long)-3841894393349480194L, (long)l2);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l5;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3882204099372036485L, (long)l2);
                        if (callSite != null) break block10;
                        if (object == false) break block11;
                        return;
                    
                    }
                    object = this.D;
                }
                
                if (callSite != null) break block12;
            
                if (object == -1) break block13;
                return;
            }
            
            Object[] objectArray = new Object[2];
            objectArray[1] = moduleState7.c;
            objectArray[0] = l3;
            object = this.C.b(objectArray);
        
        }
        if (object == false) {
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3886143220590595703L, (long)l2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(Object[] objectArray) {
        CallSite callSite;
        block11: {
            Object object;
            long l;
            block9: {
                block10: {
                    l = (Long)objectArray[0];
                    long l2 = (l = F ^ l) ^ 0x332823729FBDL;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-926373428708567437L, (long)l);
                    CallSite callSite2 = ZkmStringPool.a("r", (long)-877376227477038718L, (long)l);
                    
                    object = callSite;
                    if (callSite2 != null) break block9;
                
                    if (object != -1) break block10;
                    return;
                }
                
                object = this.B.a(new Object[0]);
            
            }
            
            if (object <= 0) break block11;
            this.D = AttributeSwap.l.player.getInventory().getSelectedSlot();
            AttributeSwap attributeSwap = this;
        
            attributeSwap.E = this.B.a(new Object[0]);
        }
        AttributeSwap.l.player.getInventory().setSelectedSlot((int)callSite);
        ((ClientPlayerInteractionManagerAccessor)AttributeSwap.l.gameMode).callEnsureHasSentCarriedItem();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        Enum enum_;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = F ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-5558969263828789110L, (long)l);
            
            enum_ = this.y.a();
            if (callSite != null) break block7;
        
            {
                if (enum_ != SlotType.Type) return false;
            }
            enum_ = this.A.a();
        }
        
        if (enum_ != SwordAxeMode.Spear) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        block13: {
            int n;
            block12: {
                long l = F ^ 0x2D3CB89F6C30L;
                CallSite callSite = ZkmStringPool.a("r", (long)3187857417022735981L, (long)l);
                
                if (clientComponent5.a(new Object[0]) == NCPGrimMode4.NCP) {
                    return;
                }
            
                
                n = this.D;
                if (callSite != null) break block12;
            
                {
                    if (n == -1) break block13;
                    --this.E;
                    n = this.E;
                }
            }
            if (n > 0) {
                return;
            }
            AttributeSwap.l.player.getInventory().setSelectedSlot(this.D);
            ((ClientPlayerInteractionManagerAccessor)AttributeSwap.l.gameMode).callEnsureHasSentCarriedItem();
            this.D = -1;
        }
    }

    /*
     * Exception decompiling
     */
    private int a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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

    private static /* synthetic */ boolean lambda$getSlot$4(ItemStack itemStack) {
        return itemStack.getItem() instanceof TridentItem;
    }

    private static /* synthetic */ boolean lambda$getSlot$3(ItemStack itemStack) {
        return itemStack.is(ItemTags.SPEARS);
    }

    private static /* synthetic */ boolean lambda$getSlot$2(ItemStack itemStack) {
        return itemStack.getItem() instanceof MaceItem;
    }

    private static /* synthetic */ boolean lambda$getSlot$1(ItemStack itemStack) {
        return itemStack.getItem() instanceof AxeItem;
    }

    private static /* synthetic */ boolean lambda$getSlot$0(ItemStack itemStack) {
        return itemStack.is(ItemTags.SWORDS);
    }

    static {
        F = 42927581775201L;
        I = new HashMap(13);
        x = new AttributeSwap();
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

