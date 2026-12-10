/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.world.phys.HitResult
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.PlayerComponent1;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.utils.access.ClientAccessor19;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState4;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.ModuleState;
import java.lang.invoke.CallSite;
import java.util.HashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent53
implements ClientAccessor19,
MinecraftAccessor {
    private final AutoCrystal a;
    private static final long b = 76446987367217L;

    public ClientComponent53(AutoCrystal autoCrystal) {
        this.a = autoCrystal;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public HitResult[] a(Object[] var1_1) {
        block37: {
            block36: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2;
                var4_3 = v0 ^ 80865493106496L;
                var6_4 = v0 ^ 97546003020882L;
                var8_5 = ZkmStringPool.a("r", (long)-5309020766634840060L, (long)var2_2);
                
                v1 = new Object[1];
                v1[0] = var6_4;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-5379409155245819731L, (long)var2_2) == false) {
                    return null;
                }
            
                var9_6 = ZkmStringPool.a("\u00fd", (Object)AutoMine.x.B.u, (long)-5400483126244316853L, (long)var2_2);
                
                if (!ClientComponent53.l.level.getBlockState((BlockPos)var9_6).isAir()) {
                    return null;
                }
            
                var10_7 = null;
                v4 = new Object[3];
                v4[2] = var9_6;
                v4[1] = null;
                v4[0] = var4_3;
                var11_8 = ZkmStringPool.a("\u00fd", (Object)this.a.ad, (Object)v4, (long)-5310699062720758222L, (long)var2_2);
                
                if (var2_2 > 0L) {
                    v5 = 0;
                    if (var8_5 == false) break block36;
                }
                ** GOTO lbl43
            
                {
                    BooleanState4.c = v5;
lbl43:
                    // 2 sources

                    if (var11_8 == null) break block37;
                }
                v5 = 1;
            }
            v8 = new HitResult[v5];
            v8[0] = var11_8;
            return v8;
        }
        var12_9 = Direction.values();
        var13_10 = var12_9.length;
        var14_11 = 0;
        while (var14_11 < var13_10) {
            block39: {
                block44: {
                    block43: {
                        block42: {
                            block40: {
                                block41: {
                                    block38: {
                                        var15_12 = var12_9[var14_11];
                                        
                                        if (var15_12.getAxis() != Direction.Axis.Y) break block38;
                                        break block39;
                                    
                                    }
                                    var16_13 = var9_6.relative(var15_12);
                                    
                                    v10 = ClientComponent53.l.level.getBlockState(var16_13).isAir();
                                    v11 = var8_5;
                                    if (var2_2 >= 0L) {
                                        if (v11 == false) break block40;
                                        if (v10) break block41;
                                    }
                                    ** GOTO lbl78
                                
                                    if (var2_2 >= 0L) break block39;
                                }
                                v10 = AutoMine.x.B.n.a();
                            }
                            
                            v11 = var8_5;
lbl78:
                            // 2 sources

                            if (v11 == false) break block42;
                            if (!v10) break block43;
                        
                            v10 = true;
                        }
                        BooleanState4.c = v10;
                    }
                    v14 = new Object[3];
                    v14[2] = var16_13;
                    v14[1] = null;
                    v14[0] = var4_3;
                    var17_14 = ZkmStringPool.a("\u00fd", (Object)this.a.ad, (Object)v14, (long)-5310699062720758222L, (long)var2_2);
                    
                    if (var2_2 > 0L) {
                        v15 /* !! */  = false;
                        if (var8_5 == false) break block44;
                        BooleanState4.c = v15 /* !! */ ;
                    }
                    if (var17_14 != null) {
                    }
                    ** GOTO lbl118
                
                    var18_15 = new HashSet<E>();
                    var18_15.add(var16_13);
                    v17 = new Object[3];
                    v17[2] = var9_6;
                    v17[1] = var18_15;
                    v17[0] = var4_3;
                    var19_16 = ZkmStringPool.a("\u00fd", (Object)this.a.ad, (Object)v17, (long)-5310699062720758222L, (long)var2_2);
                    if (var2_2 >= 0L && var19_16 != null) {
                        return new HitResult[]{var17_14, var19_16};
                    }
                    
                    v15 /* !! */  = var8_5;
                    if (var2_2 <= 0L) break block44;
                    if (v15 /* !! */ ) break block39;
lbl118:
                    // 2 sources

                    v15 /* !! */  = AutoMine.x.B.n.a();
                
                }
                if (!v15 /* !! */ ) {
                    block45: {
                        var18_15 = var16_13.below();
                        
                        if (ClientComponent53.l.level.getBlockState((BlockPos)var18_15).isAir()) break block45;
                        break block39;
                    
                    }
                    v20 = new Object[3];
                    v20[2] = var18_15;
                    v20[1] = null;
                    v20[0] = var4_3;
                    var19_16 = ZkmStringPool.a("\u00fd", (Object)this.a.ad, (Object)v20, (long)-5310699062720758222L, (long)var2_2);
                    
                    if (var8_5 == false) continue;
                    if (var19_16 == null) break block39;
                
                    var20_17 = new HashSet<Object>();
                    var20_17.add(var18_15);
                    v22 = new Object[3];
                    v22[2] = var16_13;
                    v22[1] = var20_17;
                    v22[0] = var4_3;
                    var21_18 = ZkmStringPool.a("\u00fd", (Object)this.a.ad, (Object)v22, (long)-5310699062720758222L, (long)var2_2);
                    
                    if (var21_18 == null) break block39;
                
                    var20_17.add(var16_13);
                    v24 = new Object[3];
                    v24[2] = var9_6;
                    v24[1] = var20_17;
                    v24[0] = var4_3;
                    var22_19 = ZkmStringPool.a("\u00fd", (Object)this.a.ad, (Object)v24, (long)-5310699062720758222L, (long)var2_2);
                    
                    if (var22_19 == null) break block39;
                    return new HitResult[]{var19_16, var21_18, var22_19};
                
                }
            }
            ++var14_11;
        }
        return var10_7;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        PlayerComponent1 playerComponent1;
        long l;
        block19: {
            Object object;
            block18: {
                CallSite callSite;
                block17: {
                    l = (Long)objectArray[0];
                    l = b ^ l;
                    callSite = ZkmStringPool.a("r", (long)-493543422346685841L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)new Object[0], (long)-465664864188641260L, (long)l);
                    if (callSite != false) break block17;
                
                    {
                        if (object == false) return false;
                    }
                    object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-465664864188641260L, (long)l);
                }
                
                if (l <= 0L || callSite != false) break block18;
            
                {
                    if (object == false) return false;
                    playerComponent1 = AutoMine.x.B;
                    if (l < 0L) break block19;
                }
                object = playerComponent1.k.a();
            }
            
            if (object == false) return false;
            playerComponent1 = AutoMine.x.B;
        
        }
        
        if (playerComponent1.u == null) return false;
        return true;
    
    }

    @Override
    public void b(Object[] objectArray) {
        ModuleState moduleState = (ModuleState)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    @Override
    public void c(Object[] objectArray) {
        KeyRepeatState keyRepeatState = (KeyRepeatState)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }
}

