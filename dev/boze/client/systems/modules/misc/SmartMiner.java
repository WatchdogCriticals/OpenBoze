/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.Enchantments
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LogoutStayMode;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.OptionBaseSubclass5;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.ItemHelper7;
import dev.boze.client.utils.data.SingletonHolder7;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SmartMiner
extends Module {
    public static final SmartMiner x;
    private final OptionBaseSubclass5 y;
    private final ModeOption z;
    private final ToggleOption A;
    private final ValueSetting2 B;
    private final ToggleOption C;
    private final ToggleOption D;
    private final ToggleOption E;
    private BlockPos F;
    private boolean G;
    private boolean H;
    private final HashMap I;
    private static final long J;
    private static final Map M;

    public SmartMiner() {
        long l;
        long l2 = l = J ^ 0x58788CE5182BL;
        long l3 = l2 ^ 0x493D928F160DL;
        long l4 = l2 ^ 0xB78B0BCCD1DL;
        long l5 = l2 ^ 0x204A6842CC10L;
        int n = (int)(l5 >>> 32);
        int n2 = (int)(l5 << 32 >>> 48);
        int n3 = (int)(l5 << 48 >>> 48);
        super("SmartMiner", "Automatically mines and mends tools", HudGraphMode.Misc, l4);
        this.y = new OptionBaseSubclass5("Blocks", "Blocks to mine");
        this.z = new ModeOption("WhenDone", LogoutStayMode.Logout, "What to do when inventory is full");
        this.A = new ToggleOption("Repair", true, "Automatically mend tools");
        this.B = new ValueSetting2(n, (short)n2, "Durability", 30, (char)n3, 1, 90, 1, "Durability at which to start repairing tools", this.A);
        this.C = new ToggleOption("Coal", true, l3, "Mine coal ore to mend tools", (OptionBase)this.A);
        this.D = new ToggleOption("Redstone", true, l3, "Mine redstone ore to mend tools", (OptionBase)this.A);
        this.E = new ToggleOption("NetherQuartz", true, l3, "Mine quartz ore to mend tools", (OptionBase)this.A);
        this.F = null;
        this.I = new HashMap();
        this.y.q = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        long l4;
        block8: {
            Object object;
            l4 = (Long)objectArray[0];
            long l5 = l4;
            l3 = l5 ^ 0x3D997572FDFCL;
            l2 = l5 ^ 0x1218FEAFB13FL;
            long l6 = l5 ^ 0x372C5198B56EL;
            l = l5 ^ 0x35B0A8D23130L;
            CallSite callSite = ZkmStringPool.a("r", (long)-511214563244721464L, (long)l4);
            
            object = BaritoneBlockHelper.a();
            if (callSite == null) return;
        
            {
                if (object) break block8;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = new Object[0];
            objectArray2[2] = "Baritone is required for SmartMiner.";
            objectArray2[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)-514214624431101251L, (long)l4);
            objectArray2[0] = l6;
            ChatImpl.g(objectArray2);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l3;
            objectArray3[0] = false;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l4);
            return;
        }
        
        if (SmartMiner.l.player == null) {
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l3;
            objectArray4[0] = false;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-407551864203720644L, (long)l4);
            return;
        }
    
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l;
        this.G = BaritoneBlockHelper.g(objectArray5);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l2;
        objectArray6[0] = true;
        BaritoneBlockHelper.h(objectArray6);
        this.F = SmartMiner.l.player.blockPosition();
        this.H = false;
    }

    @Override
    public void l() {
        boolean bl;
        long l;
        block2: {
            long l2;
            block3: {
                long l3;
                long l4 = l3 = J ^ 0x50464B92157AL;
                l2 = l4 ^ 0x5D4B1C4D65DCL;
                l = l4 ^ 0x5711B5A74F69L;
                CallSite callSite = ZkmStringPool.a("r", (long)482316278120465566L, (long)l3);
                
                bl = BaritoneBlockHelper.a();
                if (callSite == null) break block2;
                if (bl) break block3;
            
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            BaritoneBlockHelper.c(objectArray);
            bl = this.G;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = bl;
        BaritoneBlockHelper.h(objectArray);
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    private void a(SingletonHolder7 var1_1) {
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
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        long l2 = (l = J ^ l) ^ 0x15B978FEFCBCL;
        int n2 = (int)(l2 >>> 32);
        int n3 = (int)(l2 << 32 >>> 48);
        int n4 = (int)(l2 << 48 >>> 48);
        Predicate<ItemStack> predicate = itemStack -> {
            boolean bl;
            CallSite callSite;
            long l;
            long l2;
            block18: {
                l2 = J ^ 0xE727E1FEA0FL;
                l = l2 ^ 0x28D290E46D90L;
                callSite = ZkmStringPool.a("r", (long)-448998572737709077L, (long)l2);
                
                bl = itemStack.is(ItemTags.PICKAXES);
                if (callSite == null) break block18;
            
                {
                    if (!bl) return false;
                }
                bl = this.A.a();
            }
            
            if (callSite == null) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[3];
                objectArray[2] = Enchantments.MENDING;
                objectArray[1] = itemStack;
                objectArray[0] = l;
                if (!ItemHelper7.b(objectArray)) return false;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = Enchantments.SILK_TOUCH;
            objectArray[1] = itemStack;
            objectArray[0] = l;
            
            if (ItemHelper7.b(objectArray)) return false;
            return true;
        
        };
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (int)((char)n4);
        objectArray2[2] = n3;
        objectArray2[1] = n2;
        objectArray2[0] = predicate;
        int n5 = ClientComponent118.c(objectArray2);
        CallSite callSite = ZkmStringPool.a("r", (long)2251473603356286225L, (long)l);
        
        n = n5;
        if (callSite == null) return n != 0;
    
        {
            if (n == -1) return 0 != 0;
            if (n5 == SmartMiner.l.player.getInventory().getSelectedSlot()) return true;
        }
        ClientComponent81.a = n5;
        SmartMiner.l.player.getInventory().setSelectedSlot(n5);
        ((ClientPlayerInteractionManagerAccessor)SmartMiner.l.gameMode).callEnsureHasSentCarriedItem();
        return true;
    }

    private void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = J ^ l;
        long l3 = l2 ^ 0x1F87D3676BB8L;
        long l4 = l2 ^ 0x4F7B775DC459L;
        Block[] blockArray = new Block[this.y.a(new Object[0]).size()];
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        BaritoneBlockHelper.c(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = this.y.a(new Object[0]).toArray(blockArray);
        objectArray3[0] = l3;
        BaritoneBlockHelper.g(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        block20: {
            block21: {
                block18: {
                    block19: {
                        block16: {
                            block17: {
                                var2_2 = (Long)var1_1[0];
                                v0 = var2_2 = SmartMiner.J ^ var2_2;
                                var4_3 = v0 ^ 13837837726975L;
                                var6_4 = v0 ^ 101608110971678L;
                                var9_5 = new ArrayList<Block>();
                                var8_6 = ZkmStringPool.a("r", (long)4067745775442164316L, (long)var2_2);
                                
                                v1 = this.C.a().booleanValue();
                                if (var8_6 == null) break block16;
                            
                                {
                                    if (v1 == 0) break block17;
                                }
                                var9_5.add(Blocks.COAL_ORE);
                            }
                            v1 = this.D.a().booleanValue();
                        }
                        
                        v4 = var8_6;
                        if (var2_2 >= 0L) {
                            if (v4 == null) break block18;
                        }
                        ** GOTO lbl43
                    
                        {
                            if (v1 == 0) break block19;
                        }
                        var9_5.add(Blocks.REDSTONE_ORE);
                    }
                    v1 = (int)this.E.a().booleanValue();
                }
                
                v4 = var8_6;
lbl43:
                // 2 sources

                if (v4 == null) break block20;
            
                {
                    if (v1 == 0) break block21;
                }
                var9_5.add(Blocks.NETHER_QUARTZ_ORE);
            }
            v1 = var9_5.size();
        }
        var10_7 = new Block[v1];
        v9 = new Object[1];
        v9[0] = var6_4;
        BaritoneBlockHelper.c(v9);
        v10 = new Object[2];
        v10[1] = var9_5.toArray(var10_7);
        v10[0] = var4_3;
        BaritoneBlockHelper.g(v10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        double d;
        block16: {
            block17: {
                boolean bl;
                CallSite callSite;
                long l;
                block15: {
                    l = (Long)objectArray[0];
                    l = J ^ l;
                    ItemStack itemStack = SmartMiner.l.player.getMainHandItem();
                    callSite = ZkmStringPool.a("r", (long)-19487973120950891L, (long)l);
                    double d2 = (float)(itemStack.getMaxDamage() - itemStack.getDamageValue()) * 100.0f / (float)itemStack.getMaxDamage();
                    
                    double d3 = d2 - 95.0;
                    d = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                    if (callSite == null) break block15;
                
                    {
                        if (d > 0) break block16;
                    }
                    double d4 = d2 - (double)this.B.a(new Object[0]).intValue();
                    d = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                }
                
                if (callSite == null) return (boolean)d;
            
                {
                    if (d <= 0) break block17;
                    bl = this.H;
                }
                if (!bl) break block16;
            }
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }

    private boolean c(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                long l2 = (l = J ^ l) ^ 0x1043F16276BBL;
                CallSite callSite = ZkmStringPool.a("r", (long)-161094439903707156L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                bl = BaritoneBlockHelper.d(objectArray2);
                if (callSite == null) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    private boolean d(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                long l2 = (l = J ^ l) ^ 0x624F1D414D91L;
                int n = (int)(l2 >>> 48);
                int n2 = (int)(l2 << 16 >>> 48);
                int n3 = (int)(l2 << 32 >>> 32);
                CallSite callSite = ZkmStringPool.a("r", (long)4975781834389587746L, (long)l);
                
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = n3;
                objectArray2[1] = (int)((short)n2);
                objectArray2[0] = (int)((char)n);
                bl = BaritoneBlockHelper.e(objectArray2);
                if (callSite == null) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] var1_1) {
        block24: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (var2_2 = SmartMiner.J ^ var2_2) ^ 108901290836200L;
            var7_4 = new StringBuilder();
            var6_5 = ZkmStringPool.a("r", (long)-5116451898112083247L, (long)var2_2);
            block17: for (Block var9_7 : this.y.a(new Object[0])) {
                
                do {
                    if (var2_2 >= 0L) {
                        v0 = new Object[2];
                        v0[1] = var9_7;
                        v0[0] = var4_3;
                        v1 = var7_4.append((String)ZkmStringPool.a("\u00fd", (Object)this, (Object)v0, (long)-5132432343435294481L, (long)var2_2));
                        if (var6_5 == null) break block24;
                    }
                    if (var6_5 != null) continue block17;
                } while (var2_2 <= 0L);
                break;
            
            }
            v1 = var7_4;
        }
        var8_6 = v1.toString();
        var9_8 = 0;
        do {
            block28: {
                block27: {
                    block25: {
                        block26: {
                            if (var9_8 > false) return true;
                            var10_9 = SmartMiner.l.player.getInventory().getItem(var9_8);
                            
                            v3 = var10_9.isEmpty();
                            v4 = var6_5;
                            if (var2_2 >= 0L) {
                                if (v4 == null) return v3;
                            }
                            ** GOTO lbl45
                        
                            {
                                v4 = var6_5;
lbl45:
                                // 2 sources

                                if (var2_2 < 0L) ** GOTO lbl54
                                if (v4 == null) break block25;
                                if (!v3) break block26;
                                return false;
                            }
                        }
                        v8 = var10_9.getCount();
                    }
                    
                    v4 = var6_5;
lbl54:
                    // 2 sources

                    if (var2_2 > 0L) {
                        if (v4 == null) break block27;
                    }
                    ** GOTO lbl68
                
                    {
                        if (v8 >= var10_9.getMaxStackSize()) break block28;
                    }
                    v8 = (int)var8_6.contains(((ResourceKey)var10_9.getItem().builtInRegistryHolder().unwrapKey().get()).identifier().getPath());
                }
                
                v4 = var6_5;
lbl68:
                // 2 sources

                if (v4 == null) return (boolean)v8;
                if (v8 == 0) break block28;
                return (boolean)0;
            
            }
            ++var9_8;
        } while (var6_5 != null);
        return true;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = (Block)var1_1[1];
        var2_2 = SmartMiner.J ^ var2_2;
        var5_4 = ZkmStringPool.a("r", (long)3237228140954939075L, (long)var2_2);
        v0 = this.I;
        v1 = var4_3;
        if (var5_4 == null) return (String)v0.get(v1);
        {
            catch (Exception v2) {
                throw ZkmStringPool.a("r", (Object)v2, (long)3312147753377447873L, (long)var2_2);
            }
            ** try [egrp 1[TRYBLOCK] [3 : 48->76)] { 
lbl14:
            // 1 sources

            if (v0.containsKey(v1)) {
                v0 = this.I;
                v1 = var4_3;
                return (String)v0.get(v1);
            }
        }
lbl19:
        // 1 sources

        catch (Exception v3) {
            throw ZkmStringPool.a("r", (Object)v3, (long)3312147753377447873L, (long)var2_2);
        }
        try {
            var6_5 = BuiltInRegistries.BLOCK.getKey((Object)var4_3);
            var7_7 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mV.a>" + var6_5.getPath() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mV.a>";
            var8_8 = Minecraft.class.getClassLoader().getResourceAsStream(var7_7);
            var9_9 = new BufferedReader(new InputStreamReader(var8_8));
            var10_10 = new StringBuilder();
            block10: while (var9_9.ready()) {
                var11_11 = var9_9.readLine();
                v4 = var11_11;
                while (true) {
                    v5 = var5_4;
                    if (var2_2 <= 0L) ** GOTO lbl39
                    if (v5 == null) return v4;
                    break;
                }
                {
                    catch (Exception v6) {
                        throw ZkmStringPool.a("r", (Object)v6, (long)3312147753377447873L, (long)var2_2);
                    }
                }
                {
                    v5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mV.a>";
lbl39:
                    // 2 sources

                    if (!v4.contains((CharSequence)v5)) continue block10;
                    var10_10.append(var11_11, var11_11.lastIndexOf(":") + 1, var11_11.lastIndexOf("\"")).append(":");
                    continue block10;
                }
                catch (Exception v7) {
                    throw ZkmStringPool.a("r", (Object)v7, (long)3312147753377447873L, (long)var2_2);
                }
            }
            var11_11 = var10_10.toString();
            this.I.put(var4_3, var11_11);
            v4 = var11_11;
            if (var2_2 < 0L) ** continue;
            return v4;
        }
        catch (Exception var6_6) {
            return "";
        }
    }

    static {
        J = 40438977402106L;
        M = new HashMap(13);
        x = new SmartMiner();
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

