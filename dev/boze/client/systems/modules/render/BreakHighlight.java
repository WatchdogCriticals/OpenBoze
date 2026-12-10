/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.Mth
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.joml.Vector3d
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GrowShrinkMode2;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.components.ClientComponent104;
import dev.boze.client.gui.components.ClientComponent154;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ModeComponent2;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.ClientAccessor9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BreakHighlight
extends Module
implements ClientAccessor9 {
    public static final BreakHighlight x;
    private final ToggleOption y;
    private final ToggleOption z;
    private final ToggleOption A;
    private final ModeOption B;
    public final ClientColorBindingImpl C;
    private final ToggleOption D;
    private final ValueSetting9 E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ModeComponent2 H;
    private final ClientComponent71 I;
    private ConcurrentHashMap J;
    private ConcurrentHashMap K;
    private static final long L;
    private static final Map O;

    public BreakHighlight() {
        long l = L ^ 0xBB21C518991L;
        long l2 = l ^ 0x5C2023FFC0A4L;
        super("BreakHighlight", "Highlights blocks being broken", HudGraphMode.Render, l2);
        this.y = new ToggleOption("Predict", false, "Predicts block breaking");
        this.z = new ToggleOption("BreakAlert", false, "Alerts you when a block besides is being broken");
        this.A = new ToggleOption("Self", false, "Highlights blocks you're breaking");
        this.B = new ModeOption("Mode", GrowShrinkMode2.Grow, "Render mode");
        this.C = new ClientColorBindingImpl("Color", ISO88591CryptoHelper3.k, "Color for blocks");
        this.D = new ToggleOption("MapColors", true, "Map changing colors to break progress", () -> this.C.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2);
        this.E = new ValueSetting9("Fade", 0.0f, -1.0f, 1.0f, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n");
        this.F = new ToggleOption("Percentage", false, "Show mining percentage");
        this.G = new ToggleOption("Player", false, "Show mining player's name");
        this.H = new ModeComponent2();
        this.I = new ClientComponent71();
        this.J = new ConcurrentHashMap();
        this.K = new ConcurrentHashMap();
        this.H.a.d(new Object[]{() -> {
            boolean bl;
            long l = L ^ 0x4481F781F44BL;
            CallSite callSite = ZkmStringPool.a("r", (long)8795011890578747797L, (long)l);
            
            bl = this.F.a();
            if (callSite == false) return bl;
        
            {
                if (bl) return true;
                if (this.G.a() == false) return false;
            }
            return true;
        }});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        block5: {
            long l = L ^ 0x56AB6CA511A5L;
            CallSite callSite = ZkmStringPool.a("r", (long)-6926471776777235333L, (long)l);
            
            if (callSite == false) return;
        
            if (clientComponent5.a(new Object[0]) != NCPGrimMode4.Grim) break block5;
            return;
        }
        this.J.forEach(this::lambda$onRotate$0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(GuiHelper guiHelper) {
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        block30: {
            boolean bl;
            long l6 = l5 = L ^ 0x3AB53A09B6F6L;
            l4 = l6 ^ 0x56BB3F14B47DL;
            l3 = l6 ^ 0x3A9E78B51085L;
            l2 = l6 ^ 0x41592D322F85L;
            l = l6 ^ 0x225490F54376L;
            CallSite callSite = ZkmStringPool.a("r", (long)4085704410292826920L, (long)l5);
            
            bl = this.F.a();
        
            {
                if (bl) break block30;
            }
            if (this.G.a() == false) return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = (boolean)this.y.a();
        objectArray[0] = l2;
        Iterator iterator = ClientComponent154.a.a(objectArray).entrySet().iterator();
        while (iterator.hasNext()) {
            boolean bl;
            int n;
            double d;
            Vector3d vector3d;
            Map.Entry entry;
            block34: {
                VoxelShape voxelShape;
                block33: {
                    VoxelShape voxelShape2;
                    block32: {
                        block31: {
                            boolean bl2;
                            entry = iterator.next();
                            
                            bl2 = this.A.a();
                        
                            {
                                if (!bl2) break block31;
                                if (this.F.a().booleanValue()) break block32;
                            }
                        }
                        boolean bl3 = ((BlockPos)entry.getKey()).equals((Object)((ClientPlayerInteractionManagerAccessor)BreakHighlight.l.gameMode).getDestroyBlockPos());
                        if (bl3) {
                            return;
                        }
                    }
                    BlockState blockState = BreakHighlight.l.level.getBlockState((BlockPos)entry.getKey());
                    voxelShape = blockState.getShape((BlockGetter)BreakHighlight.l.level, (BlockPos)entry.getKey());
                    
                    voxelShape2 = voxelShape;
                
                    {
                        if (!voxelShape2.isEmpty()) break block33;
                        return;
                    }
                }
                AABB aABB = voxelShape.bounds().move((BlockPos)entry.getKey());
                Vec3 vec3 = aABB.getCenter();
                vector3d = new Vector3d(vec3.x, vec3.y, vec3.z);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = this.H;
                objectArray2[0] = vector3d;
                boolean bl4 = ClientComponent104.a(objectArray2);
                if (!bl4) continue;
                d = -1.0;
                n = -1;
                
                if (!this.F.a().booleanValue()) break block34;
            
                d = ((Float)entry.getValue()).floatValue();
            }
            
            bl = this.G.a();
        
            if (bl) {
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l;
                objectArray3[0] = (BlockPos)entry.getKey();
                n = ClientComponent154.a.a(objectArray3);
            }
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = n;
            objectArray4[2] = d;
            objectArray4[1] = l3;
            objectArray4[0] = vector3d;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)4195273057193011131L, (long)l5);
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(RenderHelper var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block47: {
            block48: {
                block45: {
                    block46: {
                        block43: {
                            block44: {
                                block41: {
                                    block42: {
                                        block39: {
                                            block40: {
                                                block38: {
                                                    block49: {
                                                        block37: {
                                                            block36: {
                                                                var2_2 = (Vector3d)var1_1[0];
                                                                var3_3 = (Long)var1_1[1];
                                                                var5_4 = (Double)var1_1[2];
                                                                var7_5 = (Integer)var1_1[3];
                                                                v0 = var3_3 = BreakHighlight.L ^ var3_3;
                                                                var8_6 = v0 ^ 11678455459666L;
                                                                var10_7 = v0 ^ 101416050147690L;
                                                                var12_8 = v0 ^ 117818458601110L;
                                                                var14_9 = v0 ^ 99969795088597L;
                                                                var16_10 = v0 ^ 24063788258628L;
                                                                var18_11 = v0 ^ 109043446724286L;
                                                                v1 = ZkmStringPool.a("r", (long)-6743420384949240266L, (long)var3_3);
                                                                ClientComponent104.b(new Object[]{var2_2});
                                                                var20_12 = v1;
                                                                
                                                                cfr_temp_0 = var5_4 - 0.0;
                                                                v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                if (var20_12 != false) break block36;
                                                            
                                                                {
                                                                    if (v2 < 0) break block37;
                                                                }
                                                                v2 = (int)Mth.clamp((double)(var5_4 * 100.0), (double)0.0, (double)100.0);
                                                            }
                                                            v5 = String.valueOf(v2);
                                                            break block49;
                                                        }
                                                        v5 = null;
                                                    }
                                                    var21_13 = v5;
                                                    var22_14 = null;
                                                    
                                                    v6 = var7_5;
                                                    v7 /* !! */  = var20_12;
                                                    if (var3_3 >= 0L) {
                                                        if (v7 /* !! */  != false) break block38;
                                                        if (v6 < 0) break block39;
                                                    }
                                                    ** GOTO lbl51
                                                
                                                    v6 = var7_5;
                                                }
                                                
                                                v7 /* !! */  = (CallSite)BreakHighlight.l.player.getId();
lbl51:
                                                // 2 sources

                                                if (v6 == v7 /* !! */ ) break block39;
                                            
                                                {
                                                    v12 = BreakHighlight.l.level.getEntity(var7_5);
                                                    if (var20_12 != false) break block40;
                                                    if (v12 == null) break block39;
                                                }
                                                v12 = BreakHighlight.l.level.getEntity(var7_5);
                                            }
                                            var22_14 = ZkmStringPool.a("\u00fd", (Object)v12.getDisplayName(), (long)-6714342216827492378L, (long)var3_3);
                                        }
                                        v13 = new Object[1];
                                        v13[0] = var14_9;
                                        v14 = new Object[2];
                                        v14[1] = var18_11;
                                        v14[0] = 1.5;
                                        ClientAccessor23.a(v13).k(v14);
                                        var23_15 = 0.0;
                                        
                                        v15 = var21_13;
                                        v16 = var20_12;
                                        if (var3_3 >= 0L) {
                                            if (v16 != false) break block41;
                                            if (v15 == null) break block42;
                                        }
                                        ** GOTO lbl100
                                    
                                        v18 = new Object[1];
                                        v18[0] = var14_9;
                                        v19 = new Object[1];
                                        v19[0] = var8_6;
                                        var23_15 -= ClientAccessor23.a(v18).h(v19) / 2.0;
                                    }
                                    v15 = var22_14;
                                }
                                
                                v16 = var20_12;
lbl100:
                                // 2 sources

                                if (var3_3 > 0L) {
                                    if (v16 != false) break block43;
                                    if (v15 == null) break block44;
                                }
                                ** GOTO lbl119
                            
                                v21 = new Object[1];
                                v21[0] = var14_9;
                                v22 = new Object[1];
                                v22[0] = var8_6;
                                var23_15 -= ClientAccessor23.a(v21).h(v22) / 2.0;
                            }
                            v15 = var21_13;
                        }
                        
                        v16 = var20_12;
lbl119:
                        // 2 sources

                        if (v16 != false) break block45;
                    
                        {
                            if (v15 == null) break block46;
                            v15 = var22_14;
                            v26 = var20_12;
                            if (var3_3 < 0L) ** GOTO lbl148
                            if (v26 != false) break block45;
                        }
                        if (v15 != null) {
                            v27 = new Object[1];
                            v27[0] = var14_9;
                            v28 = new Object[1];
                            v28[0] = var8_6;
                            var23_15 -= ClientAccessor23.a(v27).h(v28) / 8.0;
                        }
                    }
                    v15 = var21_13;
                }
                
                if (var3_3 <= 0L) break block47;
                v26 = var20_12;
lbl148:
                // 2 sources

                if (v26 != false) break block47;
                if (v15 == null) break block48;
            
                v30 = new Object[1];
                v30[0] = var14_9;
                v31 = new Object[1];
                v31[0] = var14_9;
                v32 = new Object[2];
                v32[1] = var21_13;
                v32[0] = var10_7;
                v33 = new Object[5];
                v33[4] = var16_10;
                v33[3] = ISO88591CryptoHelper3.a;
                v33[2] = var23_15;
                v33[1] = -ClientAccessor23.a(v31).f(v32) / 2.0;
                v33[0] = var21_13;
                ClientAccessor23.a(v30).j(v33);
                v34 = new Object[1];
                v34[0] = var14_9;
                v35 = new Object[1];
                v35[0] = var8_6;
                var23_15 += ClientAccessor23.a(v34).h(v35) * 1.25;
            }
            v15 = var22_14;
        }
        
        if (v15 != null) {
            v36 = new Object[1];
            v36[0] = var14_9;
            v37 = new Object[1];
            v37[0] = var14_9;
            v38 = new Object[2];
            v38[1] = var22_14;
            v38[0] = var10_7;
            v39 = new Object[5];
            v39[4] = var16_10;
            v39[3] = ISO88591CryptoHelper3.a;
            v39[2] = var23_15;
            v39[1] = -ClientAccessor23.a(v37).f(v38) / 2.0;
            v39[0] = var22_14;
            ClientAccessor23.a(v36).j(v39);
        }
    
        v41 = new Object[1];
        v41[0] = var14_9;
        v42 = new Object[1];
        v42[0] = var12_8;
        ClientAccessor23.a(v41).n(v42);
        ClientComponent104.e(new Object[0]);
    }

    private static AABB a(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        f = Mth.clamp((float)f, (float)0.0f, (float)1.0f);
        Vec3 vec3 = aABB.getCenter();
        double d = (aABB.maxX - aABB.minX) * 0.5 * (double)f;
        double d2 = (aABB.maxY - aABB.minY) * 0.5 * (double)f;
        double d3 = (aABB.maxZ - aABB.minZ) * 0.5 * (double)f;
        return new AABB(vec3.x - d, vec3.y - d2, vec3.z - d3, vec3.x + d, vec3.y + d2, vec3.z + d3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        block11: {
            var4_2 = (Long)var1_1[0];
            var2_3 = (RenderHelper)var1_1[1];
            var6_4 = (AABB)var1_1[2];
            var3_5 = ((Float)var1_1[3]).floatValue();
            v0 = var4_2 = BreakHighlight.L ^ var4_2;
            var7_6 = v0 ^ 84784262445567L;
            var9_7 = v0 ^ 12276372226671L;
            var11_8 = v0 ^ 49506344536209L;
            var14_9 = this.C.a(new Object[0]);
            var13_10 = ZkmStringPool.a("r", (long)5875777004035182038L, (long)var4_2);
            
            if (this.D.a().booleanValue()) {
            }
            ** GOTO lbl52
        
            var16_11 = var14_9.b;
            
            v2 = var16_11;
        
            {
                if (!(v2 instanceof ISO88591CryptoHelper2)) ** GOTO lbl52
            }
            var15_12 = (ISO88591CryptoHelper2)var16_11;
            v5 = new Object[2];
            v5[1] = var11_8;
            v5[0] = Float.valueOf(var3_5);
            var16_11 = var15_12.b(v5);
            
            v6 = this;
            if (var4_2 >= 0L) {
                v7 = new Object[9];
                v7[8] = 0;
                v7[7] = Float.valueOf(this.E.a(new Object[0]).floatValue());
                v7[6] = LinesTrianglesMode2.Full;
                v7[5] = var9_7;
                v7[4] = Float.valueOf(var14_9.d);
                v7[3] = Float.valueOf(var14_9.c);
                v7[2] = var16_11;
                v7[1] = var6_4;
                v7[0] = var2_3;
                v6.I.m(v7);
                return;
            }
            break block11;
lbl52:
            // 2 sources

            v6 = this;
        
        }
        v9 = new Object[5];
        v9[4] = Float.valueOf(this.E.a(new Object[0]).floatValue());
        v9[3] = var14_9;
        v9[2] = var7_6;
        v9[1] = var6_4;
        v9[0] = var2_3;
        v6.I.j(v9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        Object object;
        block13: {
            CallSite callSite;
            long l;
            block14: {
                block12: {
                    l = (Long)objectArray[0];
                    long l2 = l ^ 0x460BEEF122CEL;
                    callSite = ZkmStringPool.a("r", (long)-5809378482974493892L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
                    if (callSite != false) break block12;
                
                    {
                        if (object == false) break block13;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    object = this.I.a(objectArray2);
                }
                
                if (callSite != false) break block14;
            
                {
                    if (object == false) break block13;
                }
                object = this.C.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            }
            
            if (callSite != false) return (boolean)object;
            if (object != false) break block13;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        Object object;
        block13: {
            CallSite callSite;
            long l;
            block14: {
                block12: {
                    l = (Long)objectArray[0];
                    long l2 = l ^ 0x4905FFD882D5L;
                    callSite = ZkmStringPool.a("r", (long)999302865601168965L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
                    if (callSite == false) break block12;
                
                    {
                        if (object == false) break block13;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    object = this.I.a(objectArray2);
                }
                
                if (callSite == false) break block14;
            
                {
                    if (object == false) break block13;
                }
                object = this.C.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block13;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRotate$0(BlockPos var1_1, Long var2_2) {
        block10: {
            var3_3 = BreakHighlight.L ^ 37175651218041L;
            var5_4 = ZkmStringPool.a("r", (long)-4712577949072760123L, (long)var3_3);
            
            cfr_temp_0 = System.currentTimeMillis() - var2_2 - 10000L;
            v0 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
            if (var5_4 != false) break block10;
        
            {
                if (v0 > 0) ** GOTO lbl21
                v0 = (long)BreakHighlight.l.level.getBlockState(var1_1).isAir();
            }
        }
        
        if (v0 == false) return;
lbl21:
        // 2 sources

        this.J.remove(var1_1);
        return;
    
    }

    static {
        L = 35551274436857L;
        O = new HashMap(13);
        x = new BreakHighlight();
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

