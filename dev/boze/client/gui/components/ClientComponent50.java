/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.item.EndCrystalItem
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.SilentAltMode2;
import dev.boze.client.enums.VanillaPacketMode;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent134;
import dev.boze.client.gui.components.ClientComponent40;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent89;
import dev.boze.client.gui.components.SlotComponent2;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.utils.access.ClientAccessor19;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState4;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.LongState21;
import dev.boze.client.utils.state.ModuleState;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent50
implements MinecraftAccessor {
    private final AutoCrystal a;
    private final SlotComponent3 b;
    private final ClientAccessor19[] c;
    public Vec3 d;
    public HitResult[] e = null;
    private static final long f = 116793370817935L;

    public ClientComponent50(AutoCrystal autoCrystal, long l) {
        this.a = autoCrystal;
        this.b = new SlotComponent3(autoCrystal, 25);
        this.c = new ClientAccessor19[]{autoCrystal.ab, autoCrystal.H};
    }

    public Vec3 a(Object[] objectArray) {
        return this.d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        block37: {
            block38: {
                block35: {
                    block34: {
                        block33: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2 = ClientComponent50.f ^ var2_2;
                            var4_3 = v0 ^ 103205011898304L;
                            var6_4 = v0 ^ 135378420502739L;
                            var8_5 = v0 ^ 123396876674389L;
                            var10_6 = ZkmStringPool.a("r", (long)-6442695241970692641L, (long)var2_2);
                            
                            v1 = new Object[1];
                            v1[0] = var4_3;
                            v2 /* !! */  = ZkmStringPool.a("r", (Object)v1, (long)-6447896128281010002L, (long)var2_2);
                            if (var10_6 != false) break block33;
                        
                            {
                                if (v2 /* !! */  != false) break block34;
                            }
                            v2 /* !! */  = (CallSite)(ClientComponent50.l.player.getInventory().getSelectedItem().getItem() instanceof EndCrystalItem);
                        }
                        
                        if (v2 /* !! */  != false) break block34;
                    
                        {
                            if (this.a.C.j.a() == SilentAltMode2.Off) return;
                            v8 = new Object[3];
                            v8[2] = (SilentAltMode2)this.a.C.j.a();
                            v8[1] = ClientComponent40.a;
                            v8[0] = var8_5;
                            if (ClientComponent118.a(v8) != -1) break block34;
                            return;
                        }
                    }
                    var11_7 = null;
                    var12_8 = this.c;
                    var13_9 = var12_8.length;
                    var14_10 = 0;
                    while (var14_10 < var13_9) {
                        block39: {
                            block40: {
                                block36: {
                                    var15_11 = var12_8[var14_10];
                                    v9 = var10_6;
                                    if (var2_2 < 0L) break block39;
                                    if (v9 != false) break block40;
                                    v10 = new Object[1];
                                    v10[0] = var6_4;
                                    v11 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var15_11, (Object)v10, (long)-6560327328103888705L, (long)var2_2);
                                    
                                    if (var2_2 < 0L || var10_6 != false) break block35;
                                
                                    {
                                        if (v11 /* !! */  == null) break block36;
                                    }
                                    if (var2_2 > 0L) {
                                        break;
                                    }
                                    ** GOTO lbl80
                                }
                                ++var14_10;
                            }
                            v9 = var10_6;
                        }
                        if (v9 == false) continue;
                    }
                    
                    this.e = var11_7;
lbl80:
                    // 2 sources

                    v15 = this;
                    v16 = var10_6;
                    if (var2_2 >= 0L) {
                        if (v16 != false) break block37;
                        v11 /* !! */  = v15.e;
                    }
                    ** GOTO lbl103
                
                }
                
                if (v11 /* !! */  == null) break block38;
            
                {
                    v15 = this;
                    v16 = var10_6;
lbl103:
                    // 2 sources

                    if (v16 != false) break block37;
                    if (v15.e.length <= 0) break block38;
                }
                this.d = this.e[0].getLocation();
                return;
            }
            v15 = this;
        }
        v15.d = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = (ClientComponent8)var1_1[1];
        v0 = var2_2 = ClientComponent50.f ^ var2_2;
        var5_4 = v0 ^ 115894605426940L;
        var7_5 = v0 ^ 112736084960089L;
        var9_6 = v0 ^ 48320770847709L;
        var11_7 = v0 ^ 42255389742172L;
        var13_8 = v0 ^ 78855121482386L;
        var15_9 = v0 ^ 71334614589651L;
        var17_10 = v0 ^ 102834135445102L;
        var19_11 = v0 ^ 136534254508199L;
        var21_12 = v0 ^ 80435033940842L;
        var23_13 = v0 ^ 92299061483738L;
        var25_14 = ZkmStringPool.a("r", (long)5768414585027443524L, (long)var2_2);
        
        if (this.e == null) {
            return false;
        }
    
        for (var26_15 = 0; var26_15 < this.e.length; ++var26_15) {
            block83: {
                block81: {
                    block80: {
                        block77: {
                            block79: {
                                block78: {
                                    block76: {
                                        block82: {
                                            block75: {
                                                
                                                v2 = this;
                                            
                                                {
                                                    v7 = new Object[1];
                                                    v7[0] = var13_8;
                                                    if (ZkmStringPool.a("\u00fd", (Object)v2.a.C, (Object)v7, (long)5775545327668069903L, (long)var2_2) != false) break;
                                                }
                                                var27_16 = this.e[var26_15];
                                                
                                                v8 = LongState21.c;
                                            
                                                {
                                                    if (!(((Float)v8.apply(ClientComponent50.l.player.getOffhandItem())).floatValue() >= 0.0f)) break block75;
                                                }
                                                v11 = -2;
                                                break block82;
                                            }
                                            v12 = new Object[1];
                                            v12[0] = var15_9;
                                            v13 = new Object[3];
                                            v13[2] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)5871910610280511759L, (long)var2_2);
                                            v13[1] = LongState21.c;
                                            v13[0] = var19_11;
                                            v11 = ClientComponent118.h(v13);
                                        }
                                        var28_17 = v11;
                                        
                                        if (var28_17 == -1) {
                                            break;
                                        }
                                    
                                        var29_18 = (BlockHitResult)var27_16;
                                        
                                        v15 = var28_17;
                                    
                                        {
                                            if (v15 == -2) break block76;
                                            v21 = new Object[1];
                                            v21[0] = var15_9;
                                            v22 = new Object[4];
                                            v22[3] = (boolean)this.a.C.n.a();
                                            v22[2] = var28_17;
                                            v22[1] = var11_7;
                                            v22[0] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)5871910610280511759L, (long)var2_2);
                                            v23 = this.b.b(v22);
                                        }
                                        if (!v23) break;
                                    }
                                    
                                    
                                    if (var26_15 <= 0) break block77;
                                
                                
                                    {
                                        if (ZkmStringPool.a("\u00fd", (Object)this.a.C, (Object)new Object[0], (long)5810881625924342667L, (long)var2_2) == false) break block77;
                                    }
                                    v30 = new Object[3];
                                    v30[2] = var23_13;
                                    v30[1] = true;
                                    v30[0] = ZkmStringPool.a("\u00fd", (Object)this.a.C, (Object)new Object[0], (long)5927992644967238373L, (long)var2_2);
                                    if (!ClientComponent134.c(v30)) {
                                        v31 = new Object[1];
                                        v31[0] = var9_6;
                                        this.b.a(v31);
                                        return true;
                                    }
                                    
                                    if (ZkmStringPool.a("\u00fd", (Object)this.a.C, (Object)new Object[0], (long)5927992644967238373L, (long)var2_2) != NCPGrimMode4.Grim) break block78;
                                    v32 = true;
                                    break block79;
                                
                                }
                                v32 = false;
                            }
                            v34 = new Object[3];
                            v34[2] = var27_16.getLocation();
                            v34[1] = var5_4;
                            v34[0] = v32;
                            ClientComponent134.a(v34);
                        }
                        
                        
                        if (!SlotComponent2.a) break block80;
                    
                    
                        {
                            v38 = "AC.blockPlacer(obsidian by design)";
                            v39 = var28_17 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                        }
                        v40 = new Object[5];
                        v40[4] = null;
                        v40[3] = var7_5;
                        v40[2] = var29_18.getBlockPos();
                        v40[1] = v39;
                        v40[0] = v38;
                        SlotComponent2.e(v40);
                    }
                    
                    if (ClientComponent50.l.level.getBlockState(var29_18.getBlockPos()).isAir()) {
                    }
                    ** GOTO lbl-1000
                
                    {
                        v44 = var29_18;
                        v45 = var28_17 == -2;
                    }
                    
                    v46 = new Object[3];
                    v46[2] = var17_10;
                    v46[1] = v45;
                    v46[0] = v44;
                    ZkmStringPool.a("r", (Object)v46, (long)6019587220887853360L, (long)var2_2);
                    continue;
                
lbl-1000:
                    // 1 sources

                    {
                        v49 = var4_3;
                        v50 = AutoCrystal.x;
                        v51 = VanillaPacketMode.Packet;
                        v52 = var29_18;
                        if (var28_17 != -2) break block81;
                    }
                    v53 = InteractionHand.OFF_HAND;
                    break block83;
                }
                v53 = InteractionHand.MAIN_HAND;
            }
            v54 = new Object[5];
            v54[4] = v53;
            v54[3] = var21_12;
            v54[2] = v52;
            v54[1] = v51;
            v54[0] = v50;
            v49.d(v54);
        }
        v55 = new Object[1];
        v55[0] = var9_6;
        this.b.a(v55);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5884311206986461805L, (long)var2_2);
        return true;
    }

    private void b(Object[] objectArray) {
        this.e = null;
        this.d = null;
    }

    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ModuleState moduleState = (ModuleState)objectArray[1];
        long l2 = (l = f ^ l) ^ 0x6C2DDCB596BDL;
        ClientAccessor19[] clientAccessor19Array = this.c;
        int n = clientAccessor19Array.length;
        CallSite callSite = ZkmStringPool.a("r", (long)-2048971798962009895L, (long)l);
        for (int i = 0; i < n; ++i) {
            ClientAccessor19 clientAccessor19 = clientAccessor19Array[i];
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = moduleState;
            ZkmStringPool.a("\u00fd", (Object)clientAccessor19, (Object)objectArray2, (long)-2231116553827850991L, (long)l);
            if (callSite == false) continue;
        }
    }

    public void d(Object[] objectArray) {
        KeyRepeatState keyRepeatState = (KeyRepeatState)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = f ^ l) ^ 0x2E20A04B22L;
        ClientAccessor19[] clientAccessor19Array = this.c;
        int n = clientAccessor19Array.length;
        CallSite callSite = ZkmStringPool.a("r", (long)-3736611114495596691L, (long)l);
        for (int i = 0; i < n; ++i) {
            ClientAccessor19 clientAccessor19 = clientAccessor19Array[i];
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = keyRepeatState;
            ZkmStringPool.a("\u00fd", (Object)clientAccessor19, (Object)objectArray2, (long)-3676753730730189410L, (long)l);
            if (callSite == false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public HitResult a(Object[] var1_1) {
        block26: {
            block25: {
                var2_2 = (Long)var1_1[0];
                var5_3 = (HashSet)var1_1[1];
                var4_4 = (BlockPos)var1_1[2];
                v0 = var2_2 = ClientComponent50.f ^ var2_2;
                var6_5 = v0 ^ 89590540251568L;
                v1 = v0 ^ 83548042737676L;
                var8_6 = (int)(v1 >>> 32);
                var9_7 = (int)(v1 << 32 >>> 48);
                var10_8 = (int)(v1 << 48 >>> 48);
                var11_9 = v0 ^ 33352969593375L;
                var14_10 = ClientComponent89.a;
                var13_11 = ZkmStringPool.a("r", (long)4367842992691772107L, (long)var2_2);
                var15_12 = new ArrayList<E>(6);
                
                v2 = new Object[8];
                v2[7] = (int)((short)var10_8);
                v2[6] = var14_10;
                v2[5] = false;
                v2[4] = var9_7;
                v2[3] = var15_12;
                v2[2] = var4_4;
                v2[1] = var5_3;
                v2[0] = var8_6;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)4487284640463548956L, (long)var2_2);
                v3 = var15_12;
            
                {
                    if (!v3.isEmpty() || !BooleanState4.c) break block25;
                }
                v7 = new Object[8];
                v7[7] = (int)((short)var10_8);
                v7[6] = var14_10;
                v7[5] = true;
                v7[4] = var9_7;
                v7[3] = var15_12;
                v7[2] = var4_4;
                v7[1] = var5_3;
                v7[0] = var8_6;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)4487284640463548956L, (long)var2_2);
            }
            var16_13 = new ArrayList<BlockHitResult>(var15_12.size());
            
            
            if (ZkmStringPool.a("\u00fd", (Object)this.a.C, (Object)new Object[0], (long)4522556558647944802L, (long)var2_2) == NCPGrimMode4.NCP) {
            }
            ** GOTO lbl69
        
            v9 = new Object[2];
            v9[1] = (double)this.a.G.c.a(new Object[0]).floatValue();
            v9[0] = (double)this.a.G.b.a(new Object[0]).floatValue();
            var14_10.a(v9);
        
            
            break block26;
lbl69:
            // 1 sources

            v11 = new Object[2];
            v11[1] = (double)this.a.G.b.a(new Object[0]).floatValue();
            v11[0] = (double)this.a.G.b.a(new Object[0]).floatValue();
            var14_10.a(v11);
        
        }
        for (Direction var18_15 : var15_12) {
            var19_16 = var4_4.relative(var18_15);
            var20_17 = ClientComponent50.l.level.getBlockState(var19_16).isAir();
            
            v13 = var14_10;
        
            {
                v16 = var20_17 != false ? var4_4 : var19_16;
            }
            v17 = new Object[3];
            v17[2] = var6_5;
            v17[1] = var18_15.getOpposite();
            v17[0] = v16;
            var21_18 = v13.c(v17);
            
            if (var21_18 == null) continue;
            var16_13.add(var21_18);
        
        }
        var14_10.b(new Object[0]);
        
        v19 = new Object[2];
        v19[1] = var11_9;
        v19[0] = var16_13;
        v20 = var14_10.b(v19);
        if (ZkmStringPool.a("r", (long)4519704074550699313L, (long)var2_2) == false) return v20;
        ZkmStringPool.a("r", (int)(++var13_11), (long)4378094603799983508L, (long)var2_2);
        return v20;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        HashSet hashSet = (HashSet)objectArray[1];
        BlockPos blockPos = (BlockPos)objectArray[2];
        ArrayList arrayList = (ArrayList)objectArray[3];
        int n2 = (Integer)objectArray[4];
        boolean bl = (Boolean)objectArray[5];
        ClientComponent89 clientComponent89 = (ClientComponent89)objectArray[6];
        int n3 = (Integer)objectArray[7];
        long l2 = l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ f;
        long l3 = l2 ^ 0x7F0ABD86051L;
        long l4 = l2 ^ 0x22101589D8B6L;
        Direction[] directionArray = Direction.values();
        int n4 = directionArray.length;
        int n5 = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)-5683943180578588856L, (long)l);
        while (n5 < n4) {
            CallSite callSite2;
            block13: {
                block14: {
                    block15: {
                        boolean bl2;
                        Direction direction = directionArray[n5];
                        BlockPos blockPos2 = blockPos.relative(direction);
                        
                        callSite2 = callSite;
                        if (n <= 0) break block13;
                        if (callSite2 == false) break block14;
                    
                        {
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = l3;
                            objectArray2[2] = bl;
                            objectArray2[1] = blockPos2;
                            objectArray2[0] = hashSet;
                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5744621096657416681L, (long)l) == false) break block15;
                            Object[] objectArray3 = new Object[4];
                            objectArray3[3] = (boolean)this.a.C.f.a();
                            objectArray3[2] = direction.getOpposite();
                            objectArray3[1] = l4;
                            objectArray3[0] = blockPos2;
                            bl2 = clientComponent89.l(objectArray3);
                        }
                        if (callSite != false && bl2) {
                            bl2 = arrayList.add(direction);
                        }
                    }
                    ++n5;
                }
                callSite2 = callSite;
            }
            if (callSite2 != false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block74: {
            block72: {
                block73: {
                    block70: {
                        block71: {
                            block68: {
                                block69: {
                                    block66: {
                                        block67: {
                                            block65: {
                                                block64: {
                                                    block63: {
                                                        var2_2 = (HashSet)var1_1[0];
                                                        var4_3 = (BlockPos)var1_1[1];
                                                        var3_4 = (Boolean)var1_1[2];
                                                        var5_5 = (Long)var1_1[3];
                                                        var5_5 = ClientComponent50.f ^ var5_5;
                                                        var8_6 = ClientComponent50.l.level.getBlockState(var4_3);
                                                        var7_7 = ZkmStringPool.a("r", (long)-1956842277339230306L, (long)var5_5);
                                                        
                                                        v0 = var2_2;
                                                        if (var7_7 != false) break block63;
                                                        if (v0 == null) break block64;
                                                    
                                                        v0 = var2_2;
                                                    }
                                                    
                                                    v2 = v0.contains(var4_3);
                                                    v3 = var7_7;
                                                    if (var5_5 >= 0L) {
                                                        if (v3 != false) break block65;
                                                    }
                                                    ** GOTO lbl37
                                                
                                                    {
                                                        if (!v2) break block64;
                                                        return true;
                                                    }
                                                }
                                                v2 = ClientComponent131.a.containsKey(var4_3);
                                            }
                                            
                                            v3 = var7_7;
lbl37:
                                            // 2 sources

                                            if (var5_5 > 0L) {
                                                if (v3 != false) break block66;
                                            }
                                            ** GOTO lbl53
                                        
                                            {
                                                if (!v2) break block67;
                                                return true;
                                            }
                                        }
                                        v2 = var8_6.isAir();
                                    }
                                    
                                    v3 = var7_7;
lbl53:
                                    // 2 sources

                                    if (v3 != false) break block68;
                                
                                    {
                                        if (v2) break block69;
                                        v2 = var8_6.getFluidState().isEmpty();
                                        if (var7_7 != false) break block68;
                                    }
                                    if (!v2) break block69;
                                    v2 = var8_6.canBeReplaced();
                                    v14 = var7_7;
                                    if (var5_5 >= 0L) {
                                        if (v14 == false) {
                                            if (v2) {
                                                return false;
                                            } else {
                                                ** GOTO lbl84
                                            }
                                        } else {
                                            ** GOTO lbl83
                                        }
                                    }
                                    ** GOTO lbl89
lbl83:
                                    // 2 sources

                                    break block68;
                                }
                                v2 = var3_4;
                            }
                            
                            v14 = var7_7;
lbl89:
                            // 2 sources

                            if (var5_5 >= 0L) {
                                if (v14 != false) break block70;
                            }
                            ** GOTO lbl110
                        
                            {
                                if (!v2) break block71;
                                v2 = var8_6.isAir();
                                if (var7_7 != false) return v2;
                            }
                            if (v2 != false) return true;
                        }
                        v2 = BooleanState4.d;
                    }
                    
                    v14 = var7_7;
lbl110:
                    // 2 sources

                    if (var5_5 >= 0L) {
                        if (v14 != false) break block72;
                    }
                    ** GOTO lbl134
                
                    {
                        if (!v2) break block73;
                        v2 = var8_6.getFluidState().isEmpty();
                        if (var7_7 != false) return v2;
                    }
                    if (v2 == false) return true;
                }
                v2 = var8_6.isAir();
            }
            
            v14 = var7_7;
lbl134:
            // 2 sources

            if (var5_5 >= 0L) {
                if (v14 != false) break block74;
            }
            ** GOTO lbl148
        
            {
                if (v2 != false) return false;
            }
            v2 = var8_6.getFluidState().isEmpty();
        }
        
        v14 = var7_7;
lbl148:
        // 2 sources

        if (v14 != false) return v2;
        if (v2 == false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private SilentAltMode a(Object[] objectArray) {
        SilentAltMode silentAltMode;
        Enum enum_;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                l = f ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8843182858024795376L, (long)l);
                
                enum_ = this.a.C.j.a();
                if (callSite == false) break block5;
            
                {
                    if (enum_ != SilentAltMode2.Off) break block6;
                }
                silentAltMode = SilentAltMode.Silent;
                return silentAltMode;
            }
            enum_ = this.a.C.j.a();
        }
        silentAltMode = ((SilentAltMode2)enum_).swapMode;
        return silentAltMode;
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

