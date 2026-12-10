/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.component.Fireworks
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FlatTallMode;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent142;
import dev.boze.client.gui.components.ClientComponent150;
import dev.boze.client.gui.components.ClientComponent154;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.systems.modules.combat.Surround;
import dev.boze.client.utils.AwaitPacketHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState4;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Fireworks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ItemComponent1
implements MinecraftAccessor {
    private final AwaitPacketHelper a;
    private final SlotComponent3 b;
    private final HashSet c = new HashSet();
    private BlockHitResult d = null;
    private boolean e = false;
    private int f = 0;
    private int g = (int)n;
    private String h = null;
    private static final long i = 9437213209301L;
    private static final Map m = new HashMap(13);
    private static final long n;

    public ItemComponent1(AwaitPacketHelper awaitPacketHelper, SlotComponent3 slotComponent3, long l) {
        this.a = awaitPacketHelper;
        this.b = slotComponent3;
    }

    public void a(Object[] objectArray) {
        block7: {
            boolean bl;
            long l;
            String string;
            long l2;
            block5: {
                block6: {
                    l2 = (Long)objectArray[0];
                    string = (String)objectArray[1];
                    l = (l2 = i ^ l2) ^ 0x74029849DC4L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5551317685019316850L, (long)l2);
                    
                    bl = Surround.y;
                    if (callSite == null) break block5;
                    if (bl) break block6;
                
                    return;
                }
                
                if (l2 <= 0L) break block7;
                bl = string.equals(this.h);
            
            }
            if (bl) {
                return;
            }
            this.h = string;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oN.a>" + string;
            objectArray2[0] = l;
            ZkmStringPool.a("r", (Object)objectArray2, (long)5596270788720154020L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        block68: {
            block67: {
                block66: {
                    block70: {
                        block65: {
                            block64: {
                                block63: {
                                    var3_2 = (Long)var1_1[0];
                                    var5_3 = (AABB)var1_1[1];
                                    var2_4 = (FlatTallMode)var1_1[2];
                                    v0 = var3_2 = ItemComponent1.i ^ var3_2;
                                    var6_5 = v0 ^ 20966598910916L;
                                    var8_6 = v0 ^ 100450657949864L;
                                    var10_7 = v0 ^ 89495246520667L;
                                    var12_8 = v0 ^ 26103510452136L;
                                    var14_9 = v0 ^ 104243098403904L;
                                    var16_10 = v0 ^ 14107850109949L;
                                    var18_11 = v0 ^ 128432796729501L;
                                    var20_12 = v0 ^ 129239581655429L;
                                    var22_13 = v0 ^ 2792130516575L;
                                    v1 = ZkmStringPool.a("r", (long)7602133461178300152L, (long)var3_2);
                                    this.c.clear();
                                    var24_14 = v1;
                                    
                                    this.d = null;
                                    this.e = false;
                                    ++this.f;
                                    v2 = Surround.x.D.a();
                                
                                    {
                                        if (v2) break block63;
                                    }
                                    v5 = new Object[2];
                                    v5[1] = "setting off";
                                    v5[0] = var22_13;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)7509777986945383602L, (long)var3_2);
                                    return;
                                }
                                
                                
                                if (!this.a.b()) break block64;
                            
                                v7 = new Object[2];
                                v7[1] = "ghost mode";
                                v7[0] = var22_13;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)7509777986945383602L, (long)var3_2);
                                return;
                            
                            }
                            
                            
                            if (!this.a.c.a().booleanValue()) break block65;
                        
                            v10 = this.a.a();
                        
                            
                            if (!v10) break block65;
                        
                            v13 = true;
                            break block70;
                        }
                        v13 = false;
                    }
                    
                    v14 = new Object[2];
                    v14[1] = var10_7;
                    v14[0] = v13;
                    v15 = ZkmStringPool.a("r", (Object)v14, (long)7708669388665059198L, (long)var3_2);
                
                    {
                        if (v15 == false) break block66;
                    }
                    v18 = new Object[2];
                    v18[1] = "skipTask: using an item, or StrictMultiTask while mining, with MultiTask off";
                    v18[0] = var22_13;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)7509777986945383602L, (long)var3_2);
                    return;
                }
                
                
                if (!ItemComponent1.l.player.isFallFlying()) break block67;
            
                v20 = new Object[2];
                v20[1] = "fall flying, useOn would PASS";
                v20[0] = var22_13;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)7509777986945383602L, (long)var3_2);
                return;
            
            }
            v22 = new Object[1];
            v22[0] = var20_12;
            
            v23 = -1;
        
            {
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v22, (long)7698228215286544042L, (long)var3_2) != v23) break block68;
            }
            v26 = new Object[1];
            v26[0] = var8_6;
            v27 = new Object[2];
            v27[1] = "no plain rocket found, swap=" + String.valueOf((Object)this.a.a(v26)) + " (rockets with explosions are ignored)";
            v27[0] = var22_13;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v27, (long)7509777986945383602L, (long)var3_2);
            return;
        }
        
        v28 = this.f - this.g;
        v29 = Surround.x.E.a(new Object[0]);
    
        var25_15 = v28 >= v29;
        v31 = new Object[3];
        v31[2] = var16_10;
        v31[1] = var2_4;
        v31[0] = var5_3;
        var26_16 = ClientComponent150.a(v31);
        var27_17 = 0;
        for (BlockPos var31_23 : var26_16) {
            block69: {
                
                
                v32 = new Object[2];
                v32[1] = var6_5;
                v32[0] = var31_23;
                v33 = ClientComponent150.a(v32);
            
                if (!v33) {
                    continue;
                }
            
                
                ++var27_17;
                v36 = ItemComponent1.l.level.getBlockState(var31_23).isAir();
            
                
                if (v36) {
                    v38 = new Object[2];
                    v38[1] = "mined block " + var31_23.toShortString() + " is already air";
                    v38[0] = var22_13;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)7509777986945383602L, (long)var3_2);
                    continue;
                }
            
                var32_21 = var31_23.above();
                
                
                if (ItemComponent1.l.level.getBlockState(var32_21).isAir()) break block69;
            
                v41 = new Object[2];
                v41[1] = "cell above " + var31_23.toShortString() + " holds " + (String)ZkmStringPool.a("\u00fd", (Object)ItemComponent1.l.level.getBlockState(var32_21).getBlock().getName(), (long)7946109336704935413L, (long)var3_2) + ", no room for a rocket";
                v41[0] = var22_13;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v41, (long)7509777986945383602L, (long)var3_2);
                continue;
            
            }
            v43 = new Object[2];
            v43[1] = var31_23;
            v43[0] = var14_9;
            var33_22 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v43, (long)7679597354209476973L, (long)var3_2);
            
            v44 = var33_22;
        
            {
                if (v44 != null) ** GOTO lbl-1000
            }
            v49 = new Object[2];
            v49[1] = "no UP hit result on " + var31_23.toShortString() + ", blocked by reach, StrictDirection or line of sight";
            v49[0] = var22_13;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v49, (long)7509777986945383602L, (long)var3_2);
            continue;
lbl-1000:
            // 1 sources

            {
                this.c.add(var32_21);
            }
            if (this.d != null) continue;
            
            if (!var25_15) {
                v50 = new Object[2];
                v50[1] = "waiting out Delay";
                v50[0] = var22_13;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v50, (long)7509777986945383602L, (long)var3_2);
                continue;
            }
        
            this.d = var33_22;
            v53 = new Object[2];
            v53[1] = "target " + var31_23.toShortString() + ", clicking its UP face";
            v53[0] = var22_13;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v53, (long)7509777986945383602L, (long)var3_2);
        }
        
        if (var27_17 != 0) return;
        v54 = new Object[1];
        v54[0] = var12_8;
        v55 = new Object[2];
        v55[1] = var26_16;
        v55[0] = var18_11;
        v56 = new Object[2];
        v56[1] = "no ring block is being mined. breaking=" + (String)ZkmStringPool.a("\u00fd", (Object)this, (Object)v54, (long)7676289793857318743L, (long)var3_2) + " ring=" + (String)ZkmStringPool.a("r", (Object)v55, (long)7743245538710319517L, (long)var3_2);
        v56[0] = var22_13;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v56, (long)7509777986945383602L, (long)var3_2);
        return;
    
    }

    private String a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = i ^ l;
        long l3 = l2 ^ 0x404D6A64095AL;
        long l4 = l2 ^ 0x6BE7E0F075E0L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = true;
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ClientComponent154.a.a(objectArray2).keySet().toArray(new BlockPos[0]);
        objectArray3[0] = l4;
        return ZkmStringPool.a("r", (Object)objectArray3, (long)2164146619090371808L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String b(Object[] objectArray) {
        StringJoiner stringJoiner;
        long l = (Long)objectArray[0];
        BlockPos[] blockPosArray = (BlockPos[])objectArray[1];
        l = i ^ l;
        StringJoiner stringJoiner2 = new StringJoiner("<UNRESOLVED_ZKM_STRING:dev/boze/client/oN.b>", "[", "]");
        CallSite callSite = ZkmStringPool.a("r", (long)-2609756541223238480L, (long)l);
        BlockPos[] blockPosArray2 = blockPosArray;
        int n = blockPosArray2.length;
        int n2 = 0;
        block2: while (n2 < n) {
            BlockPos blockPos = blockPosArray2[n2];
            
            do {
                if (l > 0L) {
                    stringJoiner = stringJoiner2.add(blockPos.toShortString());
                    if (callSite == null) return stringJoiner.toString();
                    ++n2;
                }
                if (callSite != null) continue block2;
            } while (l <= 0L);
            break;
        
        }
        stringJoiner = stringJoiner2;
        return stringJoiner.toString();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            BlockPos blockPos = (BlockPos)objectArray[1];
            l = i ^ l;
            callSite = ZkmStringPool.a("r", (long)8890724130699846682L, (long)l);
            
            bl = this.a.b();
            if (callSite == null) break block7;
        
            {
                if (bl) return false;
            }
            bl = this.c.contains(blockPos);
        }
        
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        block11: {
            ItemComponent1 itemComponent1;
            long l;
            ClientComponent5 clientComponent5;
            block12: {
                CallSite callSite;
                long l2;
                block10: {
                    l2 = (Long)objectArray[0];
                    clientComponent5 = (ClientComponent5)objectArray[1];
                    l = (l2 = i ^ l2) ^ 0x68B11C8B8938L;
                    callSite = ZkmStringPool.a("r", (long)-5926911356870167865L, (long)l2);
                    
                    itemComponent1 = this;
                    if (callSite == null) break block10;
                
                    {
                        if (itemComponent1.d == null) return;
                    }
                    itemComponent1 = this;
                }
                
                if (callSite == null) break block11;
            
                {
                    if (itemComponent1.a.d(new Object[0])) break block12;
                    return;
                }
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = this.d.getLocation();
            objectArray2[0] = l;
            clientComponent5.c(objectArray2);
            itemComponent1 = this;
        }
        itemComponent1.e = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block51: {
            block50: {
                block52: {
                    block49: {
                        block48: {
                            block47: {
                                block46: {
                                    block45: {
                                        var2_2 = (ClientComponent8)var1_1[0];
                                        var3_3 = (Long)var1_1[1];
                                        v0 = var3_3 = ItemComponent1.i ^ var3_3;
                                        var5_4 = v0 ^ 69013783685751L;
                                        var7_5 = v0 ^ 93614283228777L;
                                        var9_6 = v0 ^ 136280496222477L;
                                        var11_7 = v0 ^ 136293615591236L;
                                        var13_8 = v0 ^ 3439196792719L;
                                        var15_9 = v0 ^ 14249294514334L;
                                        var17_10 = v0 ^ 99559224840890L;
                                        var19_11 = v0 ^ 11895318337631L;
                                        var21_12 = v0 ^ 61636212445640L;
                                        var24_13 = this.d;
                                        var23_14 = ZkmStringPool.a("r", (long)-5241844284416235463L, (long)var3_3);
                                        
                                        v1 = this;
                                    
                                        {
                                            v1.d = null;
                                            if (var24_13 != null) break block45;
                                            return false;
                                        }
                                    }
                                    
                                    v4 = this.a.d(new Object[0]);
                                
                                    {
                                        if (!v4) break block46;
                                        ** if (this.e) goto lbl51
                                    }
lbl-1000:
                                    // 1 sources

                                    {
                                        v9 = new Object[2];
                                        v9[1] = "no rotation was taken this tick";
                                        v9[0] = var15_9;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)-5262146970453237133L, (long)var3_3);
                                        return false;
                                    }
                                }
                                v10 = new Object[1];
                                v10[0] = var5_4;
                                
                                
                                if (ZkmStringPool.a("r", (Object)v10, (long)-5202839050734867303L, (long)var3_3) == false) break block47;
                            
                                v12 = new Object[2];
                                v12[1] = "spigot interaction limit reached";
                                v12[0] = var15_9;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)-5262146970453237133L, (long)var3_3);
                                return false;
                            
                            }
                            v14 = new Object[1];
                            v14[0] = var11_7;
                            var25_15 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-5470580822633682837L, (long)var3_3);
                            
                            v15 = var25_15;
                        
                            {
                                if (v15 != -1) break block48;
                            }
                            v18 = new Object[2];
                            v18[1] = "rocket disappeared between rotate and interact";
                            v18[0] = var15_9;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)-5262146970453237133L, (long)var3_3);
                            return false;
                        }
                        
                        v19 = this.b;
                        v20 = new Object[1];
                        v20[0] = var7_5;
                        v21 = this.a.a(v20);
                        v22 = var25_15;
                        v23 = this.a.v.a();
                    
                        {
                            if (!v23) break block49;
                        }
                        v26 = this.a.v.e(new Object[0]);
                        
                        if (!v26) break block49;
                    
                        v28 = true;
                        break block52;
                    }
                    v28 = false;
                }
                
                v29 = new Object[4];
                v29[3] = v28;
                v29[2] = (int)v22;
                v29[1] = var9_6;
                v29[0] = v21;
                v30 = v19.b(v29);
            
                {
                    if (v30) break block50;
                }
                v33 = new Object[2];
                v33[1] = "swap to slot " + (int)var25_15 + " failed";
                v33[0] = var15_9;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)-5262146970453237133L, (long)var3_3);
                return false;
            }
            v34 = new Object[2];
            v34[1] = var19_11;
            v34[0] = var24_13.getBlockPos();
            var26_16 = ClientComponent142.a(v34);
            
            v35 = this.a.w.a();
        
            {
                if (!v35) ** GOTO lbl160
            }
            BooleanState4.m = true;
            ItemComponent1.l.gameMode.useItemOn(ItemComponent1.l.player, InteractionHand.MAIN_HAND, var24_13);
            
            BooleanState4.m = false;
            break block51;
lbl160:
            // 1 sources

            v38 = new Object[3];
            v38[2] = var24_13;
            v38[1] = InteractionHand.MAIN_HAND;
            v38[0] = var17_10;
            ClientComponent140.a(v38);
        
        }
        ItemComponent1.l.player.swing(InteractionHand.MAIN_HAND);
        v40 = new Object[2];
        v40[1] = var21_12;
        v40[0] = var26_16;
        ClientComponent142.a(v40);
        var2_2.a(new Object[0]);
        this.g = this.f;
        v41 = new Object[2];
        v41[1] = "fw: used rocket on " + var24_13.getBlockPos().toShortString() + " slot " + (int)var25_15;
        v41[0] = var13_8;
        ZkmStringPool.a("r", (Object)v41, (long)-5196319710621093905L, (long)var3_3);
        this.h = null;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private BlockHitResult a(Object[] var1_1) {
        block17: {
            block16: {
                var3_2 = (Long)var1_1[0];
                var2_3 = (BlockPos)var1_1[1];
                var5_4 = (var3_2 = ItemComponent1.i ^ var3_2) ^ 18361478038480L;
                BooleanState4.l = true;
                v0 = new Object[3];
                v0[2] = var2_3.above();
                v0[1] = null;
                v0[0] = var5_4;
                var8_5 = this.a.a(v0);
                var7_6 = ZkmStringPool.a("r", (long)2239804422370672749L, (long)var3_2);
                
                BooleanState4.l = false;
                v1 = var8_5;
                if (var7_6 == null) break block16;
            
                {
                    if (v1 instanceof BlockHitResult == false) return null;
                }
                v1 = var8_5;
            }
            var9_7 = (BlockHitResult)v1;
            
            v4 = var9_7;
            v5 = var7_6;
            if (var3_2 >= 0L) {
                if (v5 == null) break block17;
            }
            ** GOTO lbl45
        
            {
                if (v4.getDirection() != Direction.UP) return null;
            }
            v4 = var9_7;
        }
        
        v5 = var7_6;
lbl45:
        // 2 sources

        if (v5 == null) return v4;
    
        {
            if (v4.getBlockPos().equals((Object)var2_3) == false) return null;
        }
        v4 = var9_7;
        return v4;
    }

    private int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = i ^ l;
        long l3 = l2 ^ 0x2644572E6BF8L;
        long l4 = l2 ^ 0x21F369FCF331L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l4;
        objectArray3[1] = this.a.a(objectArray2);
        objectArray3[0] = ItemComponent1::a;
        return ClientComponent118.b(objectArray3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean a(ItemStack itemStack) {
        Fireworks fireworks;
        CallSite callSite;
        long l;
        block11: {
            Object object;
            block9: {
                block10: {
                    l = i ^ 0x61223C0FFCFBL;
                    callSite = ZkmStringPool.a("r", (long)5333204727592555899L, (long)l);
                    
                    object = itemStack.getItem();
                    if (callSite == null) break block9;
                
                    if (object == Items.FIREWORK_ROCKET) break block10;
                    return false;
                }
                object = itemStack.get(DataComponents.FIREWORKS);
            }
            Fireworks fireworks2 = (Fireworks)object;
            
            fireworks = fireworks2;
            if (callSite == null) break block11;
            if (fireworks == null) return true;
        
            fireworks = fireworks2;
        }
        
        boolean bl = fireworks.explosions().isEmpty();
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = i ^ 0x868E368607DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 5656454792534698705L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                ItemComponent1.n = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String a(byte[] byArray) {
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

