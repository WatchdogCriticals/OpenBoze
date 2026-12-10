/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.VanillaPacketMode;
import dev.boze.client.enums.VanillaPacketMode2;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent142;
import dev.boze.client.gui.components.ClientComponent37;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState4;
import java.lang.invoke.CallSite;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent8
implements MinecraftAccessor {
    private static final ClientComponent8 a;
    public SequentialVanillaMode b;
    private float c;
    private float d;
    private Vec3 e;
    private boolean f;
    private boolean g;
    private static final long h;

    public static ClientComponent8 a(Object[] objectArray) {
        SequentialVanillaMode sequentialVanillaMode = (SequentialVanillaMode)((Object)objectArray[0]);
        float f = ((Float)objectArray[1]).floatValue();
        float f2 = ((Float)objectArray[2]).floatValue();
        Vec3 vec3 = (Vec3)objectArray[3];
        boolean bl = (Boolean)objectArray[4];
        ClientComponent8.a.b = sequentialVanillaMode;
        ClientComponent8.a.c = f;
        ClientComponent8.a.d = f2;
        ClientComponent8.a.e = vec3;
        ClientComponent8.a.f = bl;
        ClientComponent8.a.g = false;
        return a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        SequentialVanillaMode sequentialVanillaMode = (SequentialVanillaMode)((Object)objectArray[0]);
        long l = (Long)objectArray[1];
        l = h ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-3294587238957522062L, (long)l);
        
        if (sequentialVanillaMode != this.b) return true;
    
        {
            bl = this.f(new Object[0]);
            if (callSite != null) return bl;
        }
        if (!bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        SequentialVanillaMode sequentialVanillaMode = (SequentialVanillaMode)((Object)objectArray[1]);
        ((Boolean)objectArray[2]).booleanValue();
        l = h ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-3779790927427798338L, (long)l);
        
        if (sequentialVanillaMode != this.b) return true;
    
        {
            bl = this.f(new Object[0]);
            if (callSite != null) return bl;
        }
        if (!bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] var1_1) {
        block77: {
            block76: {
                block75: {
                    block68: {
                        block74: {
                            block73: {
                                block72: {
                                    block70: {
                                        block71: {
                                            block69: {
                                                var5_2 = (Long)var1_1[0];
                                                var7_3 = (Module)var1_1[1];
                                                var10_4 = (VanillaPacketMode2)var1_1[2];
                                                var2_5 = (SilentAltMode)var1_1[3];
                                                var3_6 = (Integer)var1_1[4];
                                                var9_7 = (Integer)var1_1[5];
                                                var4_8 = (BlockHitResult)var1_1[6];
                                                var8_9 = (InteractionHand)var1_1[7];
                                                v0 = var5_2 = ClientComponent8.h ^ var5_2;
                                                var11_10 = v0 ^ 95532113453858L;
                                                var13_11 = v0 ^ 37808687457437L;
                                                var15_12 = v0 ^ 128014547669946L;
                                                var17_13 = v0 ^ 64222619537340L;
                                                var19_14 = v0 ^ 116776242169177L;
                                                var21_15 = v0 ^ 123414245737812L;
                                                var23_16 = v0 ^ 97763167292622L;
                                                var26_17 = ClientComponent8.l.player.getItemInHand(var8_9);
                                                var27_18 = null;
                                                var28_19 = var4_8.getBlockPos();
                                                var25_20 = ZkmStringPool.a("r", (long)3166673027267959495L, (long)var5_2);
                                                var29_21 = ClientComponent8.l.level.getBlockState(var28_19).isAir();
                                                
                                                if (!var29_21) {
                                                    var28_19.relative(var4_8.getDirection());
                                                }
                                            
                                                
                                                if (var10_4 != VanillaPacketMode2.Vanilla) break block68;
                                            
                                                {
                                                    v5 = var9_7;
                                                    if (var25_20 != null) break block69;
                                                    if (v5 == -1) break block70;
                                                }
                                                v6 = new Object[1];
                                                v6[0] = var11_10;
                                                v5 = (int)PacketComponent2.c(v6);
                                            }
                                            
                                            if (var25_20 != null) break block71;
                                        
                                            {
                                                if (v5 == 0) break block70;
                                            }
                                            v9 = new Object[1];
                                            v9[0] = var13_11;
                                            v5 = PacketComponent2.a(v9);
                                        }
                                        
                                        if (var25_20 != null) return (boolean)v5;
                                    
                                        {
                                            if (v5 <= var3_6) break block70;
                                        }
                                        return (boolean)0;
                                    }
                                    v12 = new Object[2];
                                    v12[1] = var19_14;
                                    v12[0] = var4_8.getBlockPos();
                                    var27_18 = ClientComponent142.a(v12);
                                    var30_22 = -1;
                                    
                                    v13 = var9_7;
                                
                                    {
                                        if (v13 < 0) break block72;
                                    }
                                    var30_22 = ClientComponent8.l.player.getInventory().getSelectedSlot();
                                    ClientComponent8.l.player.getInventory().setSelectedSlot(var9_7);
                                }
                                var31_23 = ClientComponent8.l.hitResult;
                                ClientComponent8.l.hitResult = var4_8;
                                var32_24 = var26_17.getCount();
                                var33_25 = ClientComponent8.l.gameMode.useItemOn(ClientComponent8.l.player, var8_9, var4_8);
                                
                                v16 = var33_25.consumesAction();
                            
                                {
                                    if (!v16) break block73;
                                    ClientComponent8.l.player.swing(var8_9);
                                    ** if (var26_17.isEmpty()) goto lbl122
                                }
lbl-1000:
                                // 1 sources

                                {
                                    if (var26_17.getCount() != var32_24) {
                                        ClientComponent8.l.gameRenderer.itemInHandRenderer.itemUsed(var8_9);
                                    }
                                }
lbl122:
                                // 4 sources

                                
                                v23 = -1;
                            
                                
                                if (var30_22 != v23) {
                                    ClientComponent8.l.player.getInventory().setSelectedSlot(var30_22);
                                }
                            
                                v26 = new Object[2];
                                v26[1] = var23_16;
                                v26[0] = var27_18;
                                ClientComponent142.a(v26);
                                ClientComponent8.l.hitResult = var31_23;
                                return true;
                            }
                            
                            
                            if (var30_22 == -1) break block74;
                        
                            ClientComponent8.l.player.getInventory().setSelectedSlot(var30_22);
                        
                        }
                        v29 = new Object[2];
                        v29[1] = var23_16;
                        v29[0] = var27_18;
                        ClientComponent142.a(v29);
                        return false;
                    }
                    
                    v30 = var9_7;
                    if (var25_20 != null) break block75;
                
                    {
                        if (v30 == -1) break block76;
                    }
                    v33 = new Object[5];
                    v33[4] = var9_7;
                    v33[3] = var15_12;
                    v33[2] = var2_5;
                    v33[1] = var3_6;
                    v33[0] = var7_3;
                    v30 = (int)PacketComponent2.f(v33);
                }
                
                if (var25_20 != null) return (boolean)v30;
                if (v30 != 0) break block76;
                return (boolean)0;
            
            }
            v35 = new Object[2];
            v35[1] = var19_14;
            v35[0] = var4_8.getBlockPos();
            var27_18 = ClientComponent142.a(v35);
            
            ClientComponent37.a.put(var28_19, System.currentTimeMillis());
            v36 = new Object[3];
            v36[2] = var4_8;
            v36[1] = var8_9;
            v36[0] = var17_13;
            ClientComponent140.a(v36);
            ClientComponent8.l.player.swing(var8_9);
            v37 = var9_7;
        
            {
                if (v37 == -1) break block77;
            }
            v40 = new Object[2];
            v40[1] = var21_15;
            v40[0] = var7_3;
            PacketComponent2.i(v40);
        }
        v41 = new Object[2];
        v41[1] = var23_16;
        v41[0] = var27_18;
        ClientComponent142.a(v41);
        ClientComponent8.a.g = true;
        
        if (ZkmStringPool.a("r", (long)3122824927056812514L, (long)var5_2) != false) return true;
        ZkmStringPool.a("r", (Object)new String[2], (long)3286217382494727000L, (long)var5_2);
        return true;
    
    }

    public boolean d(Object[] objectArray) {
        Module module = (Module)objectArray[0];
        VanillaPacketMode vanillaPacketMode = (VanillaPacketMode)((Object)objectArray[1]);
        BlockHitResult blockHitResult = (BlockHitResult)objectArray[2];
        long l = (Long)objectArray[3];
        InteractionHand interactionHand = (InteractionHand)objectArray[4];
        long l2 = (l = h ^ l) ^ 0x43B71266F67L;
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = interactionHand;
        objectArray2[5] = blockHitResult;
        objectArray2[4] = false;
        objectArray2[3] = false;
        objectArray2[2] = l2;
        objectArray2[1] = vanillaPacketMode;
        objectArray2[0] = module;
        return this.e(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] var1_1) {
        block41: {
            block42: {
                block39: {
                    block40: {
                        var3_2 = (Module)var1_1[0];
                        var6_3 = (VanillaPacketMode)var1_1[1];
                        var4_4 = (Long)var1_1[2];
                        var8_5 = (Boolean)var1_1[3];
                        var7_6 = (Boolean)var1_1[4];
                        var2_7 = (BlockHitResult)var1_1[5];
                        var9_8 = (InteractionHand)var1_1[6];
                        v0 = var4_4 = ClientComponent8.h ^ var4_4;
                        var10_9 = v0 ^ 81418140171238L;
                        var12_10 = v0 ^ 28936458268931L;
                        var14_11 = v0 ^ 44590885632148L;
                        var17_12 = ClientComponent8.l.player.getItemInHand(var9_8);
                        var19_13 = var2_7.getBlockPos();
                        var20_14 = ClientComponent8.l.level.getBlockState(var19_13).isAir();
                        var16_15 = ZkmStringPool.a("r", (long)2281135004889132701L, (long)var4_4);
                        
                        if (!var20_14) {
                            var19_13.relative(var2_7.getDirection());
                        }
                    
                        if (var6_3 != VanillaPacketMode.Packet) break block42;
                        v2 = new Object[2];
                        v2[1] = var12_10;
                        v2[0] = var2_7.getBlockPos();
                        var18_16 = ClientComponent142.a(v2);
                        
                        ClientComponent131.a.put(var19_13, System.currentTimeMillis());
                        v3 = var8_5;
                    
                        {
                            if (!v3) break block39;
                        }
                        BooleanState4.m = true;
                        v6 = var7_6;
                        
                        
                        if (!v6) break block40;
                    
                        BooleanState4.b = true;
                    
                    }
                    ClientComponent8.l.gameMode.useItemOn(ClientComponent8.l.player, var9_8, var2_7);
                    BooleanState4.m = false;
                    
                    
                    if (!var7_6) ** GOTO lbl82
                
                    BooleanState4.b = false;
                
                }
                v13 = new Object[3];
                v13[2] = var2_7;
                v13[1] = var9_8;
                v13[0] = var10_9;
                ClientComponent140.a(v13);
lbl82:
                // 3 sources

                ClientComponent8.l.player.swing(var9_8);
                v14 = new Object[2];
                v14[1] = var14_11;
                v14[0] = var18_16;
                ClientComponent142.a(v14);
                ClientComponent8.a.g = true;
                return true;
            }
            v15 = new Object[2];
            v15[1] = var12_10;
            v15[0] = var2_7.getBlockPos();
            var18_17 = ClientComponent142.a(v15);
            var21_18 = ClientComponent8.l.hitResult;
            ClientComponent8.l.hitResult = var2_7;
            var22_19 = var17_12.getCount();
            var23_20 = ClientComponent8.l.gameMode.useItemOn(ClientComponent8.l.player, var9_8, var2_7);
            
            v16 = var23_20.consumesAction();
        
            {
                if (!v16) break block41;
                ClientComponent131.a.put(var19_13, System.currentTimeMillis());
                ClientComponent8.l.player.swing(var9_8);
                ** if (var17_12.isEmpty()) goto lbl127
            }
lbl-1000:
            // 1 sources

            {
                if (var17_12.getCount() != var22_19) {
                    ClientComponent8.l.gameRenderer.itemInHandRenderer.itemUsed(var9_8);
                }
            }
lbl127:
            // 4 sources

            v23 = new Object[2];
            v23[1] = var14_11;
            v23[0] = var18_17;
            ClientComponent142.a(v23);
            ClientComponent8.l.hitResult = var21_18;
            return true;
        }
        v24 = new Object[2];
        v24[1] = var14_11;
        v24[0] = var18_17;
        ClientComponent142.a(v24);
        return false;
    }

    public void a(Object[] objectArray) {
        this.g = true;
    }

    public boolean f(Object[] objectArray) {
        return this.g;
    }

    static {
        h = 65938532700475L;
        a = new ClientComponent8();
    }
}

