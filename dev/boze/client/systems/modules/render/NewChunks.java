/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.chunk.Palette
 *  net.minecraft.world.level.chunk.PalettedContainer
 *  net.minecraft.world.level.chunk.PalettedContainer$Data
 *  net.minecraft.world.level.levelgen.Heightmap$Types
 *  net.minecraft.world.phys.AABB
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.mixin.PalettedContainerAccessor;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.data.ClientData37;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.Palette;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class NewChunks
extends Module {
    public static final NewChunks x;
    private final ToggleOption y;
    private final ValueSetting4 z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ValueSetting2 D;
    private final ValueSetting2 E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ClientColorBindingImpl J;
    private final ClientColorBindingImpl K;
    private final ClientColorBindingImpl L;
    private final ClientColorBindingImpl M;
    private final Set N;
    private final Set O;
    private final Set P;
    private final Set Q;
    private ResourceKey R;
    private static final Set S;
    private static final Set T;
    private static final Set U;
    private static final Set V;
    private static final long W;
    private static final Map Z;

    private NewChunks() {
        long l;
        long l2 = l = W ^ 0x130DA5BDF667L;
        long l3 = l2 ^ 0xF2CDBB0CBDFL;
        long l4 = l2 ^ 0x4D69F98310CFL;
        super("NewChunks", "Detects new, legacy, and updating chunks via palette exploit\nSeparate detection and render toggles intentional\nSo you can detect without rendering, for later use\n", HudGraphMode.Render, l4);
        this.y = new ToggleOption("DetectUpdating", true, "Detect legacy chunks currently being upgraded");
        this.z = new ValueSetting4("DetectLegacy", "Toggles for legacy chunk detection (pre-1.13/16/17)");
        this.A = new ToggleOption("Overworld", true, l3, "Detect pre-1.17 overworld chunks", (OptionBase)this.z);
        this.B = new ToggleOption("Nether", true, l3, "Detect pre-1.16 nether chunks", (OptionBase)this.z);
        this.C = new ToggleOption("End", true, l3, "Detect pre-1.13 end chunks", (OptionBase)this.z);
        this.D = new ValueSetting2("RenderDistance", 64, 4, 1024, 1, "Render distance in chunks");
        this.E = new ValueSetting2("RenderHeight", 0, -128, 512, 1, "Y level to render chunk highlights");
        this.F = new ToggleOption("RenderNew", true, "Render newly generated chunks");
        this.G = new ToggleOption("RenderOld", true, "Render already explored chunks");
        this.H = new ToggleOption("RenderUpdating", true, "Render chunks currently updating from old terrain");
        this.I = new ToggleOption("RenderLegacy", true, "Render chunks generated in legacy versions");
        this.J = new ClientColorBindingImpl("NewColor", ISO88591CryptoHelper3.g, "Color for new chunks", this.F::a);
        this.K = new ClientColorBindingImpl("OldColor", ISO88591CryptoHelper3.f, "Color for old chunks", this.G::a);
        this.L = new ClientColorBindingImpl("UpdatingColor", ISO88591CryptoHelper3.e, "Color for updating legacy chunks", this.H::a);
        this.M = new ClientColorBindingImpl("LegacyColor", ISO88591CryptoHelper3.h, "Color for legacy generation chunks", this.I::a);
        this.N = Collections.synchronizedSet(new HashSet());
        this.O = Collections.synchronizedSet(new HashSet());
        this.P = Collections.synchronizedSet(new HashSet());
        this.Q = Collections.synchronizedSet(new HashSet());
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{new OptionBase[]{this.J, this.K, this.L, this.M}}, (long)-3091542936939517704L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        ResourceKey resourceKey;
        block7: {
            block6: {
                ClientLevel clientLevel;
                block5: {
                    long l = (Long)objectArray[0];
                    long l2 = l ^ 0L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-301812366344149101L, (long)l);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    super.k(objectArray2);
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-379096507481829367L, (long)l);
                    CallSite callSite2 = callSite;
                    
                    NewChunks newChunks = this;
                    clientLevel = NewChunks.l.level;
                    if (callSite2 != false) break block5;
                
                    {
                        if (clientLevel == null) break block6;
                    }
                    clientLevel = NewChunks.l.level;
                }
                resourceKey = clientLevel.dimension();
                break block7;
            }
            resourceKey = null;
        }
        newChunks.R = resourceKey;
    }

    @Override
    public void l() {
        long l = W ^ 0x5D222BF526E4L;
        super.l();
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)354492124105584223L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(SingletonHolder singletonHolder) {
        ResourceKey resourceKey;
        block7: {
            block6: {
                ClientLevel clientLevel;
                block5: {
                    long l = W ^ 0x9F7826FB1E6L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7882514735165419833L, (long)l);
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-7788627694234224291L, (long)l);
                    CallSite callSite2 = callSite;
                    
                    NewChunks newChunks = this;
                    clientLevel = NewChunks.l.level;
                    if (callSite2 != false) break block5;
                
                    {
                        if (clientLevel == null) break block6;
                    }
                    clientLevel = NewChunks.l.level;
                }
                resourceKey = clientLevel.dimension();
                break block7;
            }
            resourceKey = null;
        }
        newChunks.R = resourceKey;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState10 var1_1) {
        block16: {
            block15: {
                var2_2 = NewChunks.W ^ 128578960346561L;
                var4_3 = var2_2 ^ 91341714731086L;
                var8_4 = var1_1.c;
                var6_5 = ZkmStringPool.a("r", (long)-1434096100329330814L, (long)var2_2);
                
                v0 = var8_4;
            
                {
                    if (!(v0 instanceof ClientboundLevelChunkWithLightPacket)) ** GOTO lbl18
                }
                var7_6 = (ClientboundLevelChunkWithLightPacket)var8_4;
                
                break block15;
lbl18:
                // 1 sources

                return;
            
            }
            var8_4 = NewChunks.l.level;
            
            if (var8_4 == null) {
                return;
            }
        
            
            v5 = this;
        
            {
                if (v5.R == var8_4.dimension()) break block16;
            }
            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1166923345618778758L, (long)var2_2);
            this.R = var8_4.dimension();
        }
        v8 = new Object[3];
        v8[2] = var7_6;
        v8[1] = var8_4;
        v8[0] = var4_3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-1157068960643925036L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RenderHelper var1_1) {
        block32: {
            block33: {
                block30: {
                    block31: {
                        block28: {
                            block29: {
                                block27: {
                                    block26: {
                                        var2_2 = NewChunks.W ^ 20263397237944L;
                                        var4_3 = var2_2 ^ 802543071719L;
                                        var6_4 = ZkmStringPool.a("r", (long)560052770000427929L, (long)var2_2);
                                        
                                        v0 = NewChunks.l;
                                        if (var6_4 != false) break block26;
                                    
                                        {
                                            if (v0.player == null) ** GOTO lbl19
                                        }
                                        v0 = NewChunks.l;
                                    }
                                    
                                    if (v0.level != null) break block27;
lbl19:
                                    // 2 sources

                                    return;
                                
                                }
                                var7_5 = (double)this.D.a(new Object[0]).intValue() * 16.0;
                                var9_6 = var7_5 * var7_5;
                                var11_7 = this.E.a(new Object[0]).intValue();
                                var13_8 = var11_7 + 0.02;
                                
                                v4 = this.F.a();
                                if (var6_4 != false) break block28;
                            
                                {
                                    if (!v4) break block29;
                                }
                                v7 = new Object[7];
                                v7[6] = var13_8;
                                v7[5] = var11_7;
                                v7[4] = var9_6;
                                v7[3] = this.J.a(new Object[0]);
                                v7[2] = var4_3;
                                v7[1] = this.N;
                                v7[0] = var1_1;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)378214509917225635L, (long)var2_2);
                            }
                            v4 = this.I.a();
                        }
                        
                        if (var6_4 != false) break block30;
                    
                        {
                            if (!v4) break block31;
                        }
                        v10 = new Object[7];
                        v10[6] = var13_8;
                        v10[5] = var11_7;
                        v10[4] = var9_6;
                        v10[3] = this.M.a(new Object[0]);
                        v10[2] = var4_3;
                        v10[1] = this.Q;
                        v10[0] = var1_1;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)378214509917225635L, (long)var2_2);
                    }
                    v4 = this.H.a();
                }
                
                if (var6_4 != false) break block32;
            
                {
                    if (!v4) break block33;
                }
                v13 = new Object[7];
                v13[6] = var13_8;
                v13[5] = var11_7;
                v13[4] = var9_6;
                v13[3] = this.L.a(new Object[0]);
                v13[2] = var4_3;
                v13[1] = this.P;
                v13[0] = var1_1;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)378214509917225635L, (long)var2_2);
            }
            
            v4 = this.G.a();
        
        }
        if (v4) {
            v15 = new Object[7];
            v15[6] = var13_8;
            v15[5] = var11_7;
            v15[4] = var9_6;
            v15[3] = this.K.a(new Object[0]);
            v15[2] = var4_3;
            v15[1] = this.O;
            v15[0] = var1_1;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)378214509917225635L, (long)var2_2);
        }
    }

    /*
     * Exception decompiling
     */
    private void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [125[CATCHBLOCK], 124[CATCHBLOCK]], but top level block is 9[TRYBLOCK]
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

    /*
     * Exception decompiling
     */
    private ClientData37 a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    private void b(Object[] objectArray) {
        Set set = (Set)objectArray[0];
        ChunkPos chunkPos = (ChunkPos)objectArray[1];
        this.N.remove(chunkPos);
        this.O.remove(chunkPos);
        this.P.remove(chunkPos);
        this.Q.remove(chunkPos);
        set.add(chunkPos);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        ChunkPos chunkPos = (ChunkPos)objectArray[1];
        l = W ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-4369518658313336633L, (long)l);
        
        bl = this.N.contains(chunkPos);
        if (callSite == false) return bl;
    
        {
            if (bl) return true;
            if (this.O.contains(chunkPos)) return true;
        }
        if (this.P.contains(chunkPos)) return true;
        if (!this.Q.contains(chunkPos)) return false;
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void c(Object[] var1_1) {
        block16: {
            block15: {
                var12_2 = (RenderHelper)var1_1[0];
                var10_3 = (Set)var1_1[1];
                var2_4 = (Long)var1_1[2];
                var11_5 = (StringState9)var1_1[3];
                var4_6 = (Double)var1_1[4];
                var6_7 = (Double)var1_1[5];
                var8_8 = (Double)var1_1[6];
                var13_9 = (var2_4 = NewChunks.W ^ var2_4) ^ 28605674726118L;
                var15_10 = ZkmStringPool.a("r", (long)6044779255740455032L, (long)var2_4);
                cfr_temp_0 = var11_5.c - 0.01f;
                v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                if (var15_10 == false) break block15;
                {
                    catch (MatchException v1) {
                        throw ZkmStringPool.a("r", (Object)v1, (long)5884923506343149605L, (long)var2_4);
                    }
                }
                
                if (v0 > 0) break block16;
                cfr_temp_1 = var11_5.d - 0.01f;
                v0 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
            
            }
            if (v0 <= 0) {
                return;
            }
        }
        var16_11 = NewChunks.l.player.blockPosition();
        var17_12 = new ArrayList<AABB>();
        var18_13 = var10_3;
        synchronized (var18_13) {
            block17: {
                for (ChunkPos var20_15 : var10_3) {
                    block18: {
                        block19: {
                            block20: {
                                var21_16 = var20_15.getMiddleBlockX() - var16_11.getX();
                                var23_17 = var20_15.getMiddleBlockZ() - var16_11.getZ();
                                if (var2_4 < 0L) break block17;
                                v3 /* !! */  = var15_10;
                                if (var2_4 <= 0L) ** GOTO lbl50
                                if (v3 /* !! */  == false) break block17;
                                {
                                    catch (MatchException v4) {
                                        throw ZkmStringPool.a("r", (Object)v4, (long)5884923506343149605L, (long)var2_4);
                                    }
                                }
                                
                                v5 = var21_16 * var21_16 + var23_17 * var23_17;
                                if (var2_4 <= 0L) break block18;
                                cfr_temp_2 = v5 - var4_6;
                                v3 /* !! */  = (CallSite)(cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1));
lbl50:
                                // 2 sources

                                if (var15_10 == false) break block19;
                                if (v3 /* !! */  <= 0) break block20;
                            
                                if (var2_4 >= 0L) continue;
                            }
                            v3 /* !! */  = (CallSite)var20_15.getMinBlockX();
                        }
                        v5 = (double)v3 /* !! */ ;
                    }
                    var25_18 = v5;
                    var27_19 = var20_15.getMinBlockZ();
                    var17_12.add(new AABB(var25_18, var6_7, var27_19, var25_18 + 16.0, var8_8, var27_19 + 16.0));
                    if (var2_4 > 0L) {
                        if (var15_10 != false) continue;
                    }
                    break;
                }
            }
            for (AABB var19_14 : var17_12) {
                v7 = new Object[3];
                v7[2] = var11_5;
                v7[1] = var13_9;
                v7[0] = var19_14;
                var12_2.d.e(v7);
                if (var15_10 != false) continue;
            }
            return;
        }
    }

    public void d(Object[] objectArray) {
        this.N.clear();
        this.O.clear();
        this.P.clear();
        this.Q.clear();
    }

    private static Set a(Object[] objectArray) {
        HashSet<Block> hashSet = new HashSet<Block>();
        hashSet.add(Blocks.COAL_ORE);
        hashSet.add(Blocks.DEEPSLATE_COAL_ORE);
        hashSet.add(Blocks.COPPER_ORE);
        hashSet.add(Blocks.DEEPSLATE_COPPER_ORE);
        hashSet.add(Blocks.IRON_ORE);
        hashSet.add(Blocks.DEEPSLATE_IRON_ORE);
        hashSet.add(Blocks.GOLD_ORE);
        hashSet.add(Blocks.DEEPSLATE_GOLD_ORE);
        hashSet.add(Blocks.LAPIS_ORE);
        hashSet.add(Blocks.DEEPSLATE_LAPIS_ORE);
        hashSet.add(Blocks.DIAMOND_ORE);
        hashSet.add(Blocks.DEEPSLATE_DIAMOND_ORE);
        hashSet.add(Blocks.REDSTONE_ORE);
        hashSet.add(Blocks.DEEPSLATE_REDSTONE_ORE);
        hashSet.add(Blocks.EMERALD_ORE);
        hashSet.add(Blocks.DEEPSLATE_EMERALD_ORE);
        return hashSet;
    }

    private static Set b(Object[] objectArray) {
        HashSet<Block> hashSet = new HashSet<Block>();
        hashSet.add(Blocks.DEEPSLATE);
        hashSet.add(Blocks.DEEPSLATE_COPPER_ORE);
        hashSet.add(Blocks.DEEPSLATE_IRON_ORE);
        hashSet.add(Blocks.DEEPSLATE_COAL_ORE);
        hashSet.add(Blocks.DEEPSLATE_REDSTONE_ORE);
        hashSet.add(Blocks.DEEPSLATE_EMERALD_ORE);
        hashSet.add(Blocks.DEEPSLATE_GOLD_ORE);
        hashSet.add(Blocks.DEEPSLATE_LAPIS_ORE);
        hashSet.add(Blocks.DEEPSLATE_DIAMOND_ORE);
        return hashSet;
    }

    private static Set c(Object[] objectArray) {
        HashSet<Block> hashSet = new HashSet<Block>();
        hashSet.add(Blocks.DEEPSLATE);
        hashSet.add(Blocks.AMETHYST_BLOCK);
        hashSet.add(Blocks.BUDDING_AMETHYST);
        hashSet.add(Blocks.AZALEA);
        hashSet.add(Blocks.FLOWERING_AZALEA);
        hashSet.add(Blocks.BIG_DRIPLEAF);
        hashSet.add(Blocks.BIG_DRIPLEAF_STEM);
        hashSet.add(Blocks.SMALL_DRIPLEAF);
        hashSet.add(Blocks.CAVE_VINES_PLANT);
        hashSet.add(Blocks.SPORE_BLOSSOM);
        hashSet.add(Blocks.COPPER_ORE);
        hashSet.add(Blocks.DEEPSLATE_COPPER_ORE);
        hashSet.add(Blocks.DEEPSLATE_IRON_ORE);
        hashSet.add(Blocks.DEEPSLATE_COAL_ORE);
        hashSet.add(Blocks.DEEPSLATE_REDSTONE_ORE);
        hashSet.add(Blocks.DEEPSLATE_EMERALD_ORE);
        hashSet.add(Blocks.DEEPSLATE_GOLD_ORE);
        hashSet.add(Blocks.DEEPSLATE_LAPIS_ORE);
        hashSet.add(Blocks.DEEPSLATE_DIAMOND_ORE);
        hashSet.add(Blocks.GLOW_LICHEN);
        hashSet.add(Blocks.RAW_COPPER_BLOCK);
        hashSet.add(Blocks.RAW_IRON_BLOCK);
        hashSet.add(Blocks.DRIPSTONE_BLOCK);
        hashSet.add(Blocks.MOSS_BLOCK);
        hashSet.add(Blocks.MOSS_CARPET);
        hashSet.add(Blocks.POINTED_DRIPSTONE);
        hashSet.add(Blocks.SMOOTH_BASALT);
        hashSet.add(Blocks.TUFF);
        hashSet.add(Blocks.CALCITE);
        hashSet.add(Blocks.HANGING_ROOTS);
        hashSet.add(Blocks.ROOTED_DIRT);
        hashSet.add(Blocks.AZALEA_LEAVES);
        hashSet.add(Blocks.FLOWERING_AZALEA_LEAVES);
        hashSet.add(Blocks.POWDER_SNOW);
        return hashSet;
    }

    private static Set d(Object[] objectArray) {
        HashSet<Block> hashSet = new HashSet<Block>();
        hashSet.add(Blocks.ANCIENT_DEBRIS);
        hashSet.add(Blocks.BASALT);
        hashSet.add(Blocks.BLACKSTONE);
        hashSet.add(Blocks.GILDED_BLACKSTONE);
        hashSet.add(Blocks.POLISHED_BLACKSTONE_BRICKS);
        hashSet.add(Blocks.CRIMSON_STEM);
        hashSet.add(Blocks.CRIMSON_NYLIUM);
        hashSet.add(Blocks.NETHER_GOLD_ORE);
        hashSet.add(Blocks.WARPED_NYLIUM);
        hashSet.add(Blocks.WARPED_STEM);
        hashSet.add(Blocks.TWISTING_VINES);
        hashSet.add(Blocks.WEEPING_VINES);
        hashSet.add(Blocks.BONE_BLOCK);
        hashSet.add(Blocks.IRON_CHAIN);
        hashSet.add(Blocks.OBSIDIAN);
        hashSet.add(Blocks.CRYING_OBSIDIAN);
        hashSet.add(Blocks.SOUL_SOIL);
        hashSet.add(Blocks.SOUL_FIRE);
        return hashSet;
    }

    private static Palette a(Object[] objectArray) {
        Palette palette;
        block4: {
            block3: {
                PalettedContainer.Data data;
                block2: {
                    long l = (Long)objectArray[0];
                    PalettedContainer palettedContainer = (PalettedContainer)objectArray[1];
                    l = W ^ l;
                    PalettedContainerAccessor palettedContainerAccessor = (PalettedContainerAccessor)palettedContainer;
                    PalettedContainer.Data data2 = palettedContainerAccessor.boze$getData();
                    CallSite callSite = ZkmStringPool.a("r", (long)6423108618912092856L, (long)l);
                    
                    data = data2;
                    if (callSite == false) break block2;
                    if (data == null) break block3;
                
                    data = data2;
                }
                palette = data.palette();
                break block4;
            }
            palette = null;
        }
        return palette;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List c(Object[] objectArray) {
        ArrayList<Object> arrayList;
        Palette palette = (Palette)objectArray[0];
        long l = (Long)objectArray[1];
        l = W ^ l;
        int n = palette.getSize();
        ArrayList<Object> arrayList2 = new ArrayList<Object>(n);
        CallSite callSite = ZkmStringPool.a("r", (long)3905623771350723183L, (long)l);
        int n2 = 0;
        block2: while (n2 < n) {
            
            do {
                if (l >= 0L) {
                    arrayList = arrayList2;
                    if (callSite != false) return arrayList;
                    arrayList.add(palette.valueFor(n2));
                    ++n2;
                }
                if (callSite == false) continue block2;
            } while (l < 0L);
            break;
        
        }
        arrayList = arrayList2;
        return arrayList;
    }

    private static List d(Object[] objectArray) {
        Object object;
        block4: {
            block3: {
                CallSite callSite;
                long l;
                long l2;
                block2: {
                    PalettedContainer palettedContainer = (PalettedContainer)objectArray[0];
                    l2 = (Long)objectArray[1];
                    long l3 = l2 = W ^ l2;
                    long l4 = l3 ^ 0x3F6C77FDDFAAL;
                    l = l3 ^ 0x1AA518CAB21FL;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = palettedContainer;
                    objectArray2[0] = l4;
                    CallSite callSite2 = ZkmStringPool.a("r", (Object)objectArray2, (long)-6787182441071472867L, (long)l2);
                    CallSite callSite3 = ZkmStringPool.a("r", (long)-6680910660984766700L, (long)l2);
                    
                    callSite = callSite2;
                    if (callSite3 != false) break block2;
                    if (callSite == null) break block3;
                
                    callSite = callSite2;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l;
                objectArray3[0] = callSite;
                object = ZkmStringPool.a("r", (Object)objectArray3, (long)-6829810001204517848L, (long)l2);
                break block4;
            }
            object = Collections.emptyList();
        }
        return object;
    }

    private static /* synthetic */ void lambda$processChunkData$0(Map map, Heightmap.Types types, long[] lArray) {
        map.put(types, (long[])lArray.clone());
    }

    static {
        W = 45780300015460L;
        long l = W ^ 0x4928644FFEE7L;
        Z = new HashMap(13);
        x = new NewChunks();
        S = ZkmStringPool.a("r", (Object)new Object[0], (long)-2346263224227716152L, (long)l);
        T = ZkmStringPool.a("r", (Object)new Object[0], (long)-2308134056742125016L, (long)l);
        U = ZkmStringPool.a("r", (Object)new Object[0], (long)-2516378626207717421L, (long)l);
        V = ZkmStringPool.a("r", (Object)new Object[0], (long)-2541733342663804352L, (long)l);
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

