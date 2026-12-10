/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.NetherPortalBlock
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CombinedMaxSelfDmgMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.PlaceFullMode;
import dev.boze.client.enums.TwoBuildersPitMode;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent47;
import dev.boze.client.gui.components.ClientComponent62;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.systems.modules.combat.PingBypass;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.DataRecord19;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.NetherPortalBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent51
implements MinecraftAccessor {
    private final AutoCrystal a;
    private final Direction[] b = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST};
    private static final long c = 34739596247506L;
    private static final long d;

    public ClientComponent51(AutoCrystal autoCrystal) {
        this.a = autoCrystal;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Pair a(Object[] var1_1) {
        block23: {
            block20: {
                block22: {
                    block21: {
                        block19: {
                            var2_2 = (BlockPos)var1_1[0];
                            var3_3 = (Long)var1_1[1];
                            v0 = var3_3 = ClientComponent51.c ^ var3_3;
                            var5_4 = v0 ^ 5450726926068L;
                            var7_5 = v0 ^ 105889540877717L;
                            var9_6 = v0 ^ 91525306475957L;
                            var11_7 = v0 ^ 17877752108600L;
                            var13_8 = ZkmStringPool.a("r", (long)-6888347315807139026L, (long)var3_3);
                            
                            v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-6861066880700872363L, (long)var3_3);
                            if (var13_8 != false) break block19;
                        
                            {
                                if (v1 /* !! */  == false) break block20;
                            }
                            v4 = new Object[1];
                            v4[0] = var9_6;
                            v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)AutoMine.x.C, (Object)v4, (long)-6690169405177219112L, (long)var3_3);
                        }
                        
                        v5 = var13_8;
                        if (var3_3 > 0L) {
                            if (v5 != false) break block21;
                        }
                        ** GOTO lbl45
                    
                        {
                            if (v1 /* !! */  == false) break block20;
                        }
                        v8 = new Object[1];
                        v8[0] = var5_4;
                        v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)AutoMine.x.C, (Object)v8, (long)-6508149118689600234L, (long)var3_3);
                    }
                    
                    v5 = var13_8;
lbl45:
                    // 2 sources

                    if (var3_3 >= 0L) {
                        if (v5 != false) break block22;
                    }
                    ** GOTO lbl62
                
                    {
                        if (v1 /* !! */  == false) break block20;
                    }
                    v11 = new Object[1];
                    v11[0] = var7_5;
                    v1 /* !! */  = (CallSite)var2_2.equals((Object)ZkmStringPool.a("\u00fd", (Object)AutoMine.x.C, (Object)v11, (long)-6693267343360285681L, (long)var3_3));
                }
                
                v5 = var13_8;
lbl62:
                // 2 sources

                if (v5 != false) break block23;
                if (v1 /* !! */  == false) break block20;
            
                v1 /* !! */  = (CallSite)true;
                break block23;
            }
            v1 /* !! */  = (CallSite)false;
        }
        var14_9 /* !! */  = v1 /* !! */ ;
        v13 = new Object[3];
        v13[2] = (boolean)var14_9 /* !! */ ;
        v13[1] = var2_2;
        v13[0] = var11_7;
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-6745868406960913768L, (long)var3_3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Pair b(Object[] var1_1) {
        block95: {
            block96: {
                block93: {
                    block94: {
                        block86: {
                            block92: {
                                block97: {
                                    block90: {
                                        block91: {
                                            block88: {
                                                block89: {
                                                    block82: {
                                                        block83: {
                                                            block80: {
                                                                block81: {
                                                                    block79: {
                                                                        var3_2 = (Long)var1_1[0];
                                                                        var2_3 = (BlockPos)var1_1[1];
                                                                        var5_4 = (Boolean)var1_1[2];
                                                                        v0 = var3_2 = ClientComponent51.c ^ var3_2;
                                                                        var6_5 = v0 ^ 22706429784506L;
                                                                        var8_6 = v0 ^ 62806682437076L;
                                                                        var10_7 = v0 ^ 89320394160711L;
                                                                        var12_8 = v0 ^ 102401272378377L;
                                                                        var14_9 = v0 ^ 27338359010848L;
                                                                        var16_10 = v0 ^ 14827807954177L;
                                                                        var18_11 = v0 ^ 83338619641886L;
                                                                        var20_12 = v0 ^ 128284134865359L;
                                                                        var22_13 = v0 ^ 7062874198902L;
                                                                        var24_14 = v0 ^ 113440774399705L;
                                                                        var26_15 = ZkmStringPool.a("r", (long)-5216651520483790388L, (long)var3_2);
                                                                        
                                                                        v1 = var2_3.getY();
                                                                        if (var26_15 == false) break block79;
                                                                    
                                                                        {
                                                                            v1 = v1 == ClientComponent51.l.level.getMaxY() - 1 ? 1 : 0;
                                                                        }
                                                                    }
                                                                    var27_16 = v1;
                                                                    
                                                                    v4 = new Object[2];
                                                                    v4[1] = var8_6;
                                                                    v4[0] = var2_3;
                                                                    v5 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-5240060440369116689L, (long)var3_2);
                                                                    if (var26_15 == false) break block80;
                                                                
                                                                    {
                                                                        if (v5 /* !! */  != false) break block81;
                                                                        return null;
                                                                    }
                                                                }
                                                                v5 /* !! */  = (CallSite)var5_4;
                                                            }
                                                            if (v5 /* !! */  != false) break block92;
                                                            var28_17 /* !! */  = var2_3.above();
                                                            
                                                            v8 /* !! */  = var27_16;
                                                            if (var26_15 == false) break block82;
                                                        
                                                            {
                                                                if (v8 /* !! */  != 0) break block83;
                                                                v8 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{var28_17 /* !! */ }, (long)-5274191244325659086L, (long)var3_2);
                                                                ** if (var3_2 < 0L) goto lbl-1000
                                                            }
lbl-1000:
                                                            // 1 sources

                                                            {
                                                                if (v8 /* !! */  == 0) {
                                                                    return null;
                                                                } else {
                                                                    ** GOTO lbl71
                                                                }
                                                            }
lbl-1000:
                                                            // 1 sources

                                                            {
                                                                break block82;
                                                            }
                                                        }
                                                        
                                                        v8 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{var28_17 /* !! */ }, (long)-5363179689587471319L, (long)var3_2);
                                                    
                                                    }
                                                    
                                                    if (v8 /* !! */  != 0) {
                                                        return null;
                                                    }
                                                
                                                    var29_18 = this.b;
                                                    var30_19 = ((Direction[])var29_18).length;
                                                    var31_22 = 0;
                                                    while (var31_22 < var30_19) {
                                                        block84: {
                                                            block85: {
                                                                block87: {
                                                                    var32_25 = var29_18[var31_22];
                                                                    
                                                                    v15 = var26_15;
                                                                    if (var3_2 < 0L) break block84;
                                                                    if (v15 == false) break block85;
                                                                
                                                                    {
                                                                        v19 = this;
                                                                        if (var26_15 == false) break block86;
                                                                        if (ZkmStringPool.a("\u00fd", (Object)v19, (Object)new Object[]{var28_17 /* !! */ .relative(var32_25)}, (long)-5363179689587471319L, (long)var3_2) == false) break block87;
                                                                        return null;
                                                                    }
                                                                }
                                                                ++var31_22;
                                                            }
                                                            v15 = var26_15;
                                                        }
                                                        if (v15 != false) continue;
                                                    }
                                                    var29_18 = var2_3.above(2);
                                                    
                                                    v20 /* !! */  = var27_16;
                                                    if (var26_15 == false) break block88;
                                                
                                                    {
                                                        if (v20 /* !! */  != 0) break block89;
                                                        v27 = this.a.P.a();
                                                    }
                                                    if (!v27) break block89;
                                                    v20 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{var29_18}, (long)-5274191244325659086L, (long)var3_2);
                                                    v28 = var26_15;
                                                    if (var3_2 <= 0L) ** GOTO lbl153
                                                    if (v28 != false) {
                                                        if (v20 /* !! */  == 0) {
                                                            return null;
                                                        } else {
                                                            ** GOTO lbl144
                                                        }
                                                    }
                                                    break block88;
                                                }
                                                v29 = new Object[1];
                                                v29[0] = var10_7;
                                                v20 /* !! */  = (int)TwoBuildersPitMode.b(v29);
                                            }
                                            
                                            if (var3_2 < 0L) break block90;
                                            v28 = var26_15;
lbl153:
                                            // 2 sources

                                            if (v28 == false) break block90;
                                            if (v20 /* !! */  == 0) break block91;
                                        
                                            var30_20 = new AABB(var2_3.above());
                                            break block97;
                                        }
                                        v20 /* !! */  = (int)this.a.P.a().booleanValue();
                                    }
                                    
                                    v31 = v20 /* !! */  != 0 ? 2.0 : 1.0;
                                
                                    var31_23 = v31;
                                    var30_20 = new AABB(var2_3).expandTowards(0.0, var31_23, 0.0);
                                }
                                
                                v19 = this;
                                if (var26_15 == false) break block86;
                            
                                {
                                    v35 = new Object[2];
                                    v35[1] = var16_10;
                                    v35[0] = var30_20;
                                    if (ZkmStringPool.a("\u00fd", (Object)v19, (Object)v35, (long)-5197742670595178215L, (long)var3_2) == false) break block92;
                                    return null;
                                }
                            }
                            v19 = this;
                        }
                        v36 = new Object[3];
                        v36[2] = var12_8;
                        v36[1] = PlaceFullMode.Place;
                        v36[0] = ClientComponent51.l.player;
                        var28_17 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v19.a.af, (Object)v36, (long)-5252935695548045414L, (long)var3_2);
                        var29_18 = var28_17 /* !! */ .add(0.0, (double)ClientComponent51.l.player.getEyeHeight(ClientComponent51.l.player.getPose()), 0.0);
                        v37 = new Object[2];
                        v37[1] = var2_3;
                        v37[0] = var24_14;
                        var30_21 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v37, (long)-5188612909176583517L, (long)var3_2);
                        v38 = new Object[3];
                        v38[2] = var20_12;
                        v38[1] = var30_21;
                        v38[0] = var29_18;
                        var31_24 = ClientComponent102.b(v38);
                        var32_26 = true;
                        var33_27 = new Vec3((double)var2_3.getX() + 0.5, (double)var2_3.getY() + 1.0, (double)var2_3.getZ() + 0.5);
                        
                        v39 = this.a.C;
                        if (var26_15 == false) break block93;
                        v40 = new Object[4];
                        v40[3] = var31_24;
                        v40[2] = var28_17 /* !! */ ;
                        v40[1] = var33_27;
                        v40[0] = var18_11;
                        if (ZkmStringPool.a("\u00fd", (Object)v39, (Object)v40, (long)-5259284950920918329L, (long)var3_2) != false) break block94;
                    
                        v42 /* !! */  = false;
                        if (var3_2 <= 0L) ** GOTO lbl238
                        var32_26 = v42 /* !! */ ;
                        
                        v43 = this.a.C;
                    
                        {
                            v46 = new Object[3];
                            v46[2] = var28_17 /* !! */ ;
                            v46[1] = var22_13;
                            v46[0] = var33_27;
                            v42 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v43, (Object)v46, (long)-5465655343980353099L, (long)var3_2);
lbl238:
                            // 2 sources

                            if (v42 /* !! */ ) break block94;
                            return null;
                        }
                    }
                    v39 = this.a.C;
                }
                v47 = new Object[2];
                v47[1] = var14_9;
                v47[0] = var2_3;
                var34_28 = ZkmStringPool.a("\u00fd", (Object)v39, (Object)v47, (long)-5237673641956096043L, (long)var3_2);
                
                if (var34_28 == null) {
                    return null;
                }
            
                v49 = new Object[3];
                v49[2] = var12_8;
                v49[1] = PlaceFullMode.Full;
                v49[0] = ClientComponent51.l.player;
                v50 = new Object[5];
                v50[4] = ClientComponent91.a;
                v50[3] = var6_5;
                v50[2] = var33_27;
                v50[1] = ZkmStringPool.a("\u00fd", (Object)this.a.af, (Object)v49, (long)-5252935695548045414L, (long)var3_2);
                v50[0] = ClientComponent51.l.player;
                var35_29 = ClientComponent91.a(v50);
                
                v51 = ClientComponent62.a;
                if (var3_2 <= 0L || var26_15 == false) break block95;
                if (v51 == 0) break block96;
            
                var35_29 = 0.0;
            }
            v51 = (cfr_temp_0 = (double)(ClientComponent51.l.player.getHealth() + ClientComponent51.l.player.getAbsorptionAmount()) - (var35_29 + 2.0)) == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
        }
        
        if (v51 > 0) return Pair.of((Object)new DataRecord19(var2_3, (BlockHitResult)var34_28, var32_26, var5_4), (Object)var35_29);
        return null;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        Block block;
        Block block2;
        long l;
        block7: {
            BlockPos blockPos = (BlockPos)objectArray[0];
            l = (Long)objectArray[1];
            l = c ^ l;
            Block block3 = ClientComponent51.l.level.getBlockState(blockPos).getBlock();
            CallSite callSite = ZkmStringPool.a("r", (long)-897476634286516030L, (long)l);
            
            block2 = block3;
            block = Blocks.BEDROCK;
            if (callSite != false) break block7;
        
            {
                if (block2 == block) return true;
            }
            block2 = block3;
            block = Blocks.OBSIDIAN;
        }
        
        if (block2 != block) return false;
        return true;
    
    }

    public boolean b(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        return ClientComponent51.l.level.getBlockState(blockPos).isAir();
    }

    public boolean c(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        return ClientComponent51.l.level.getBlockState(blockPos).getBlock() instanceof NetherPortalBlock;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Vec3 a(Object[] objectArray) {
        BlockPos blockPos;
        block9: {
            ClientComponent47 clientComponent47;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            block8: {
                l3 = (Long)objectArray[0];
                blockPos = (BlockPos)objectArray[1];
                long l4 = l3 = c ^ l3;
                l2 = l4 ^ 0x631E4B768478L;
                l = l4 ^ 0x71EDC397DC44L;
                callSite = ZkmStringPool.a("r", (long)5805636489988216519L, (long)l3);
                
                clientComponent47 = this.a.C;
                if (callSite == false) break block8;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)clientComponent47, (Object)new Object[0], (long)5967032652040735342L, (long)l3) != NCPGrimMode4.Grim) break block9;
                }
                clientComponent47 = this.a.C;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = blockPos;
            CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)clientComponent47.x, (Object)objectArray2, (long)5897250473513273423L, (long)l3);
            if (!callSite2.isEmpty()) {
                CallSite callSite3;
                block10: {
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l;
                    objectArray3[1] = callSite2;
                    objectArray3[0] = blockPos;
                    CallSite callSite4 = ZkmStringPool.a("\u00fd", (Object)this.a.C.x, (Object)objectArray3, (long)5896201598797356017L, (long)l3);
                    
                    callSite3 = callSite4;
                    if (callSite == false) break block10;
                    if (callSite3 == null) break block9;
                
                    callSite3 = callSite4;
                }
                return callSite3.getLocation();
            }
        }
        return new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 1.0, (double)blockPos.getZ() + 0.5);
    }

    /*
     * Exception decompiling
     */
    public boolean d(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 34[WHILELOOP]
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        double d;
        block19: {
            block20: {
                d = (Double)objectArray[0];
                l = (Long)objectArray[1];
                l = c ^ l;
                callSite = ZkmStringPool.a("r", (long)6953532011510048297L, (long)l);
                
                bl = ClientComponent62.a;
                if (callSite == false) break block19;
            
                {
                    if (!bl) break block20;
                    return true;
                }
            }
            bl = this.a.D.p.a();
        }
        
        if (callSite == false) return bl;
    
        {
            if (bl) return true;
            if (this.a.D.m.a() == CombinedMaxSelfDmgMode.Balance) return true;
        }
        double d2 = d - (double)this.a.D.n.a(new Object[0]).floatValue();
        if ((d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1)) <= 0) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] var1_1) {
        block33: {
            block31: {
                block32: {
                    block29: {
                        block30: {
                            var4_2 = (EndCrystal)var1_1[0];
                            var2_3 = (Long)var1_1[1];
                            var5_4 = (var2_3 = ClientComponent51.c ^ var2_3) ^ 53507419027257L;
                            var7_5 = ZkmStringPool.a("r", (long)-6747566094923413230L, (long)var2_3);
                            
                            cfr_temp_0 = (float)var4_2.tickCount - this.a.S.a(new Object[0]).floatValue();
                            v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                            if (var7_5 != false) break block29;
                        
                            {
                                if (v0 >= 0) break block30;
                                return false;
                            }
                        }
                        v0 = (float)((IEndCrystalEntity)var4_2).isAbandoned();
                    }
                    
                    v3 = var7_5;
                    if (var2_3 > 0L) {
                        if (v3 != false) break block31;
                    }
                    ** GOTO lbl41
                
                    {
                        if (v0 == false) break block32;
                        return true;
                    }
                }
                cfr_temp_1 = (double)(System.currentTimeMillis() - ((IEndCrystalEntity)var4_2).getLastAttackTime()) - ZkmStringPool.a("r", (Object)new Object[0], (long)-6809922545182985192L, (long)var2_3).c.a;
                v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
            }
            
            v3 = var7_5;
lbl41:
            // 2 sources

            if (v3 != false) return (boolean)v0;
        
            {
                if (v0 <= 0 || var4_2 == this.a.ah.f) break block33;
            }
            v10 = new Object[1];
            v10[0] = var5_4;
            v11 = ZkmStringPool.a("\u00fd", (Object)PingBypass.x, (Object)v10, (long)-6883480104005298576L, (long)var2_3);
            if (var7_5 == false) {
                v11 = v11 != 0 ? (int)ClientComponent51.d : this.a.M.a(new Object[0]);
            }
            var8_6 = v11;
            
            v12 = var4_2.tickCount;
            v13 = var7_5;
            if (var2_3 >= 0L) {
                if (v13 != false) return v12;
            }
            ** GOTO lbl75
        
            {
                v13 = var8_6;
lbl75:
                // 2 sources

                if (v12 < v13) return false;
            }
            return true;
        }
        v0 = (float)false;
        return (boolean)v0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = c ^ 0x435D673B0724L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -1773753519596003280L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

