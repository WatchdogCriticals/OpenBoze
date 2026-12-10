/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Vec3i
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.item.ArmorStandItem
 *  net.minecraft.world.item.AxeItem
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.BoneMealItem
 *  net.minecraft.world.item.CompassItem
 *  net.minecraft.world.item.DebugStickItem
 *  net.minecraft.world.item.EndCrystalItem
 *  net.minecraft.world.item.EnderEyeItem
 *  net.minecraft.world.item.FireChargeItem
 *  net.minecraft.world.item.FireworkRocketItem
 *  net.minecraft.world.item.FlintAndSteelItem
 *  net.minecraft.world.item.HangingEntityItem
 *  net.minecraft.world.item.HoeItem
 *  net.minecraft.world.item.HoneycombItem
 *  net.minecraft.world.item.LeadItem
 *  net.minecraft.world.item.MapItem
 *  net.minecraft.world.item.MinecartItem
 *  net.minecraft.world.item.ShearsItem
 *  net.minecraft.world.item.ShovelItem
 *  net.minecraft.world.item.SolidBucketItem
 *  net.minecraft.world.item.SpawnEggItem
 *  net.minecraft.world.item.WritableBookItem
 *  net.minecraft.world.item.WrittenBookItem
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.BedBlock
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.RespawnAnchorBlock
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.joml.Vector3fc
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent37;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.utils.VectorHelper2;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState4;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.ArmorStandItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.CompassItem;
import net.minecraft.world.item.DebugStickItem;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.item.EnderEyeItem;
import net.minecraft.world.item.FireChargeItem;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.HangingEntityItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.HoneycombItem;
import net.minecraft.world.item.LeadItem;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.item.MinecartItem;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SolidBucketItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.WritableBookItem;
import net.minecraft.world.item.WrittenBookItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3fc;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent36
implements MinecraftAccessor {
    public static final List a;
    private static final long b;
    private static final long c;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block21: {
            CallSite callSite;
            long l;
            block20: {
                BlockHitResult blockHitResult;
                block19: {
                    boolean bl;
                    long l2;
                    block17: {
                        block18: {
                            BlockPos blockPos = (BlockPos)objectArray[0];
                            l = (Long)objectArray[1];
                            l2 = (l = b ^ l) ^ 0x55990D26EE86L;
                            blockHitResult = new BlockHitResult(Vec3.atCenterOf((Vec3i)blockPos).add(0.0, 0.5, 0.0), Direction.UP, blockPos, false);
                            callSite = ZkmStringPool.a("r", (long)5369904441354048067L, (long)l);
                            
                            bl = a.contains(ClientComponent36.l.player.getMainHandItem().getItem().getClass());
                            if (callSite != false) break block17;
                        
                            {
                                if (bl) break block18;
                            }
                            ((ClientPlayerInteractionManagerAccessor)ClientComponent36.l.gameMode).callEnsureHasSentCarriedItem();
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = blockHitResult;
                            objectArray2[1] = InteractionHand.MAIN_HAND;
                            objectArray2[0] = l2;
                            ClientComponent140.a(objectArray2);
                            break block20;
                        }
                        bl = a.contains(ClientComponent36.l.player.getOffhandItem().getItem().getClass());
                    }
                    
                    if (bl) break block19;
                
                    {
                        ((ClientPlayerInteractionManagerAccessor)ClientComponent36.l.gameMode).callEnsureHasSentCarriedItem();
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = blockHitResult;
                        objectArray3[1] = InteractionHand.OFF_HAND;
                        objectArray3[0] = l2;
                        ClientComponent140.a(objectArray3);
                        if (callSite == false) break block20;
                    }
                }
                ClientComponent36.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK, blockHitResult.getBlockPos(), blockHitResult.getDirection()));
                ClientComponent36.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK, blockHitResult.getBlockPos(), blockHitResult.getDirection()));
            }
            
            if (ZkmStringPool.a("r", (long)5427761949129347291L, (long)l) == false) break block21;
        
            {
                ZkmStringPool.a("r", (callSite == false ? 1 : 0) != 0, (long)5434563928082999832L, (long)l);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        BlockHitResult blockHitResult;
        CallSite callSite;
        long l;
        BlockHitResult blockHitResult2;
        block17: {
            BlockHitResult blockHitResult3;
            block15: {
                block16: {
                    block14: {
                        blockHitResult3 = (BlockHitResult)objectArray[0];
                        blockHitResult2 = (BlockHitResult)objectArray[1];
                        l = (Long)objectArray[2];
                        l = b ^ l;
                        callSite = ZkmStringPool.a("r", (long)6621287264104170277L, (long)l);
                        
                        blockHitResult = blockHitResult3;
                        if (callSite != false) break block14;
                        if (blockHitResult == null) return false;
                    
                        blockHitResult = blockHitResult2;
                    }
                    
                    if (callSite != false) break block15;
                
                    {
                        if (blockHitResult != null) break block16;
                        return false;
                    }
                }
                blockHitResult = blockHitResult3;
            }
            
            if (callSite != false) break block17;
        
            {
                if (blockHitResult.getDirection() != blockHitResult2.getDirection()) return false;
            }
            blockHitResult = blockHitResult3;
        }
        
        boolean bl = blockHitResult.getBlockPos().equals((Object)blockHitResult2.getBlockPos());
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        boolean bl;
        Entity entity2;
        VoxelShape voxelShape;
        long l;
        BlockPos blockPos;
        block68: {
            block67: {
                block66: {
                    boolean bl2;
                    boolean bl3;
                    blockPos = (BlockPos)objectArray[0];
                    l = (Long)objectArray[1];
                    l = b ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)6535466389152744052L, (long)l);
                    
                    bl3 = BooleanState4.e;
                
                    {
                        if (bl3) break block66;
                        bl2 = ClientComponent37.a.containsKey(blockPos);
                    }
                    if (bl2) {
                        if (System.currentTimeMillis() - (Long)ClientComponent37.a.get(blockPos) <= c) return false;
                        ClientComponent37.a.remove(blockPos);
                    }
                }
                
                
                if (BooleanState4.f) break block67;
            
            
                {
                    if (ClientComponent36.l.level.getBlockState(blockPos).canBeReplaced() || ClientComponent36.l.level.getBlockState(blockPos).getBlock() == Blocks.SNOW || BooleanState4.g && ClientComponent36.l.level.getBlockState(blockPos).getBlock() instanceof BedBlock) break block67;
                }
                
                
                if (!BooleanState4.k) return false;
            
            
                {
                    if (!(ClientComponent36.l.level.getBlockState(blockPos).getBlock() instanceof RespawnAnchorBlock)) return false;
                }
            }
            
            if (BooleanState4.a) {
                return true;
            }
        
            voxelShape = Blocks.DIRT.defaultBlockState().getCollisionShape((BlockGetter)ClientComponent36.l.level, blockPos, CollisionContext.empty());
            entity2 = null;
            if (BooleanState4.b) {
                List list;
                List list2 = ClientComponent36.l.level.getEntities((Entity)null, new AABB(blockPos), entity -> entity instanceof EndCrystal);
                
                list = list2;
            
                {
                    if (list.isEmpty()) break block68;
                }
                entity2 = (Entity)list2.get(0);
            }
        }
        
        bl = voxelShape.isEmpty();
    
        {
            if (bl) return true;
            if (!ClientComponent36.l.level.isUnobstructed(entity2, voxelShape.move((double)blockPos.getX(), (double)blockPos.getY(), (double)blockPos.getZ()))) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static BlockHitResult a(Object[] var0) {
        var1_1 = (Long)var0[0];
        var5_2 = (BlockPos)var0[1];
        var3_3 = (Boolean)var0[2];
        var4_4 = (Boolean)var0[3];
        v0 = var1_1 = ClientComponent36.b ^ var1_1;
        var6_5 = v0 ^ 140015365739702L;
        var8_6 = v0 ^ 57255834673417L;
        var10_7 = v0 ^ 134372474734374L;
        var12_8 = v0 ^ 32239744722593L;
        var15_9 = new ArrayList<BlockHitResult>();
        var14_10 = ZkmStringPool.a("r", (long)207419658991573542L, (long)var1_1);
        var16_11 = Direction.values();
        var17_12 = var16_11.length;
        var18_13 = 0;
        while (true) {
            block57: {
                block62: {
                    block69: {
                        block66: {
                            block68: {
                                block65: {
                                    block67: {
                                        block64: {
                                            block63: {
                                                block61: {
                                                    block60: {
                                                        block58: {
                                                            if (var18_13 >= var17_12) {
                                                                return var15_9.stream().min(Comparator.comparing((Function<BlockHitResult, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getPlacement$0(net.minecraft.world.phys.BlockHitResult ), (Lnet/minecraft/world/phys/BlockHitResult;)Ljava/lang/Double;)())).orElse(null);
                                                            }
                                                            var19_14 = var16_11[var18_13];
                                                            var20_15 = var5_2.relative(var19_14);
                                                            
                                                            v1 = var20_15;
                                                        
                                                            {
                                                                v4 = new Object[2];
                                                                v4[1] = var6_5;
                                                                v4[0] = v1;
                                                                if (!ClientComponent37.c(v4)) break block57;
                                                            }
                                                            var21_16 = ClientComponent102.a(new Object[]{ClientComponent36.l.player});
                                                            var22_17 = new Vec3((double)var5_2.getX() + 0.5, (double)var5_2.getY() + 0.5, (double)var5_2.getZ() + 0.5).add(new Vec3((Vector3fc)var19_14.step()).scale(0.5));
                                                            var23_18 = false;
                                                            
                                                            v5 = var4_4;
                                                        
                                                            {
                                                                if (!v5) ** GOTO lbl112
                                                                v11 = new Object[2];
                                                                v11[1] = var10_7;
                                                                v11[0] = var22_17;
                                                                if (ClientComponent151.b(v11) || !(var21_16.distanceTo(var22_17) > (double)BooleanState4.j)) ** GOTO lbl105
                                                            }
                                                            v12 = new Object[2];
                                                            v12[1] = var19_14.getAxis();
                                                            v12[0] = var8_6;
                                                            var24_19 = VectorHelper2.a(v12);
                                                            
                                                            if (var24_19 == null) break block58;
                                                        
                                                            for (Vec3 var28_24 : var24_19) {
                                                                block59: {
                                                                    var29_25 = var22_17.add(var28_24);
                                                                    
                                                                    
                                                                    cfr_temp_0 = var21_16.distanceTo(var29_25) - (double)BooleanState4.j;
                                                                    v14 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                
                                                                
                                                                    {
                                                                        if (v14 <= 0) break block59;
                                                                        v19 = new Object[2];
                                                                        v19[1] = var10_7;
                                                                        v19[0] = var29_25;
                                                                        if (!ClientComponent151.b(v19)) continue;
                                                                    }
                                                                }
                                                                var22_17 = var29_25;
                                                                var23_18 = true;
                                                                
                                                                break;
                                                            
                                                            }
                                                        }
                                                        
                                                        break block60;
lbl105:
                                                        // 1 sources

                                                        v21 = true;
                                                    
                                                        var23_18 = v21;
                                                        
                                                        break block60;
lbl112:
                                                        // 1 sources

                                                        v23 = true;
                                                    
                                                        var23_18 = v23;
                                                    }
                                                    
                                                    if (var23_18) break block61;
                                                    break block57;
                                                
                                                }
                                                
                                                if (!var3_3) break block62;
                                            
                                                var24_19 = new Vec3((double)var20_15.getX() + 0.5, (double)var20_15.getY() + 0.5, (double)var20_15.getZ() + 0.5);
                                                var25_20 = ClientComponent36.l.level.getBlockState(var20_15);
                                                
                                                v27 = var25_20;
                                            
                                                {
                                                    if (v27.getBlock() == Blocks.AIR) break block63;
                                                }
                                                
                                                if (!var25_20.isCollisionShapeFullBlock((BlockGetter)ClientComponent36.l.level, var20_15)) break block64;
                                            
                                            }
                                            v31 = 1;
                                            break block67;
                                        }
                                        v31 = 0;
                                    }
                                    var26_21 = v31;
                                    var27_23 = new ArrayList<E>();
                                    
                                    v32 = var27_23;
                                    v33 = var21_16.x - var24_19.x;
                                    v34 = Direction.WEST;
                                    v35 = Direction.EAST;
                                    if (var26_21 != 0) break block65;
                                
                                    v37 = true;
                                    break block68;
                                }
                                v37 = false;
                            }
                            
                            v38 = new Object[5];
                            v38[4] = v37;
                            v38[3] = var12_8;
                            v38[2] = v35;
                            v38[1] = v34;
                            v38[0] = v33;
                            v32.addAll(ClientComponent37.a(v38));
                            v39 = new Object[5];
                            v39[4] = true;
                            v39[3] = var12_8;
                            v39[2] = Direction.UP;
                            v39[1] = Direction.DOWN;
                            v39[0] = var21_16.y - var24_19.y;
                            var27_23.addAll(ClientComponent37.a(v39));
                            v40 = var27_23;
                            v41 = var21_16.z - var24_19.z;
                            v42 = Direction.NORTH;
                            v43 = Direction.SOUTH;
                            if (var26_21 != 0) break block66;
                        
                            v45 = true;
                            break block69;
                        }
                        v45 = false;
                    }
                    
                    v46 = new Object[5];
                    v46[4] = v45;
                    v46[3] = var12_8;
                    v46[2] = v43;
                    v46[1] = v42;
                    v46[0] = v41;
                    v40.addAll(ClientComponent37.a(v46));
                    if (var27_23.contains(var19_14.getOpposite())) break block62;
                    break block57;
                
                }
                var15_9.add(new BlockHitResult(var22_17, var19_14.getOpposite(), var20_15, false));
            }
            ++var18_13;
        }
    }

    private static /* synthetic */ Double lambda$getPlacement$0(BlockHitResult blockHitResult) {
        return ClientComponent102.a(new Object[]{ClientComponent36.l.player}).distanceTo(blockHitResult.getLocation());
    }

    /*
     * Unable to fully structure code
     */
    static {
        block12: {
            block11: {
                block10: {
                    ClientComponent36.b = 95508939814925L;
                    var16 = ClientComponent36.b ^ 117548730746132L;
                    var6_1 = Cipher.getInstance("DES/CBC/NoPadding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var16 >>> 56);
                    for (var7_2 = 1; var7_2 < 8; ++var7_2) {
                        v2 = v2;
                        v2[var7_2] = (byte)(var16 << var7_2 * 8 >>> 56);
                    }
                    var6_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var5_3 = new long[18];
                    var9_4 = 0;
                    var10_5 = "\u00f0\u001b\u00d0\u009dd\u00f6e\u0018\u00d3\u0015\u00a9\u001c\u00b3\u00a4\u00c0\u00e1\u00eat'\u00ef\u00c5\u00e5\u00cd[A<p\u00dba\u00b5u\u00b1\u00feY\u0086\u00be@\u00bd\u0006[L\u00c3)\u0085\u00e9TYq\u0017\u00f5@\u0086\u0002f3\u00ea\u007f\u00fbK?cS\b25(\u00c0bV\u00b2\u001f_S\u0089\u00ebrU\u008d\u00a4\r\fHk\u00da\u00a9\u00c5`\u00b9L?C\u00d3\u0013\t!|\u00c0ob:\u0097\u00a6\u00b7\u00f8`L\u00d9\u00d3\u0088}\u000el?$\u00c6\u00c9\u00ce\u00d0\u00d4\u00f0\u0095mh\u00d6\u009d\u008e\u00fc\u009e";
                    var11_6 = "\u00f0\u001b\u00d0\u009dd\u00f6e\u0018\u00d3\u0015\u00a9\u001c\u00b3\u00a4\u00c0\u00e1\u00eat'\u00ef\u00c5\u00e5\u00cd[A<p\u00dba\u00b5u\u00b1\u00feY\u0086\u00be@\u00bd\u0006[L\u00c3)\u0085\u00e9TYq\u0017\u00f5@\u0086\u0002f3\u00ea\u007f\u00fbK?cS\b25(\u00c0bV\u00b2\u001f_S\u0089\u00ebrU\u008d\u00a4\r\fHk\u00da\u00a9\u00c5`\u00b9L?C\u00d3\u0013\t!|\u00c0ob:\u0097\u00a6\u00b7\u00f8`L\u00d9\u00d3\u0088}\u000el?$\u00c6\u00c9\u00ce\u00d0\u00d4\u00f0\u0095mh\u00d6\u009d\u008e\u00fc\u009e".length();
                    var8_7 = 0;
                    while (true) {
                        var12_8 = var10_5.substring(var8_7, var8_7 += 8).getBytes("ISO-8859-1");
                        v3 = var5_3;
                        v4 = var9_4++;
                        v5 = ((long)var12_8[0] & 255L) << 56 | ((long)var12_8[1] & 255L) << 48 | ((long)var12_8[2] & 255L) << 40 | ((long)var12_8[3] & 255L) << 32 | ((long)var12_8[4] & 255L) << 24 | ((long)var12_8[5] & 255L) << 16 | ((long)var12_8[6] & 255L) << 8 | (long)var12_8[7] & 255L;
                        v6 = -1;
                        break block10;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        v3[v4] = v7;
                        if (var8_7 < var11_6) ** continue;
                        var10_5 = "\u00a4\u00b7\u0013\u0018\u00aez\u00a8\u00b5\u0012)3Y\u00de8!\u00cd";
                        var11_6 = "\u00a4\u00b7\u0013\u0018\u00aez\u00a8\u00b5\u0012)3Y\u00de8!\u00cd".length();
                        var8_7 = 0;
                        while (true) {
                            var12_8 = var10_5.substring(var8_7, var8_7 += 8).getBytes("ISO-8859-1");
                            v3 = var5_3;
                            v4 = var9_4++;
                            v5 = ((long)var12_8[0] & 255L) << 56 | ((long)var12_8[1] & 255L) << 48 | ((long)var12_8[2] & 255L) << 40 | ((long)var12_8[3] & 255L) << 32 | ((long)var12_8[4] & 255L) << 24 | ((long)var12_8[5] & 255L) << 16 | ((long)var12_8[6] & 255L) << 8 | (long)var12_8[7] & 255L;
                            v6 = 0;
                            break block10;
                            break;
                        }
                        break;
                    }
lbl38:
                    // 1 sources

                    while (true) {
                        v3[v4] = v7;
                        if (var8_7 < var11_6) ** continue;
                        break block11;
                        break;
                    }
                }
                var13_9 = v5;
                var15_10 = var6_1.doFinal(new byte[]{(byte)(var13_9 >>> 56), (byte)(var13_9 >>> 48), (byte)(var13_9 >>> 40), (byte)(var13_9 >>> 32), (byte)(var13_9 >>> 24), (byte)(var13_9 >>> 16), (byte)(var13_9 >>> 8), (byte)var13_9});
                v7 = ((long)var15_10[0] & 255L) << 56 | ((long)var15_10[1] & 255L) << 48 | ((long)var15_10[2] & 255L) << 40 | ((long)var15_10[3] & 255L) << 32 | ((long)var15_10[4] & 255L) << 24 | ((long)var15_10[5] & 255L) << 16 | ((long)var15_10[6] & 255L) << 8 | (long)var15_10[7] & 255L;
                switch (v6) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl51:
                    // 1 sources

                    ** continue;
                }
            }
            var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
            v8 = SecretKeyFactory.getInstance("DES");
            v9 = new byte[8];
            v10 = v9;
            v9[0] = (byte)(var16 >>> 56);
            for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                v10 = v10;
                v10[var1_12] = (byte)(var16 << var1_12 * 8 >>> 56);
            }
            break block12;
lbl63:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_11.init(2, (Key)v8.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var2_13 = 7011943261325389529L;
        var4_14 = var0_11.doFinal(new byte[]{(byte)(var2_13 >>> 56), (byte)(var2_13 >>> 48), (byte)(var2_13 >>> 40), (byte)(var2_13 >>> 32), (byte)(var2_13 >>> 24), (byte)(var2_13 >>> 16), (byte)(var2_13 >>> 8), (byte)var2_13});
        ** while (true)
        ClientComponent36.c = ((long)var4_14[0] & 255L) << 56 | ((long)var4_14[1] & 255L) << 48 | ((long)var4_14[2] & 255L) << 40 | ((long)var4_14[3] & 255L) << 32 | ((long)var4_14[4] & 255L) << 24 | ((long)var4_14[5] & 255L) << 16 | ((long)var4_14[6] & 255L) << 8 | (long)var4_14[7] & 255L;
        v11 = new Class[(int)var5_3[7]];
        v11[0] = ArmorStandItem.class;
        v11[1] = AxeItem.class;
        v11[2] = BlockItem.class;
        v11[3] = BoneMealItem.class;
        v11[4] = CompassItem.class;
        v11[5] = DebugStickItem.class;
        v11[(int)var5_3[11]] = HangingEntityItem.class;
        v11[(int)var5_3[6]] = EndCrystalItem.class;
        v11[(int)var5_3[9]] = EnderEyeItem.class;
        v11[(int)var5_3[17]] = MapItem.class;
        v11[(int)var5_3[2]] = FireChargeItem.class;
        v11[(int)var5_3[8]] = FireworkRocketItem.class;
        v11[(int)var5_3[12]] = FlintAndSteelItem.class;
        v11[(int)var5_3[1]] = HoeItem.class;
        v11[(int)var5_3[10]] = HoneycombItem.class;
        v11[(int)var5_3[4]] = LeadItem.class;
        v11[(int)var5_3[15]] = MinecartItem.class;
        v11[(int)var5_3[3]] = SolidBucketItem.class;
        v11[(int)var5_3[13]] = ShearsItem.class;
        v11[(int)var5_3[16]] = ShovelItem.class;
        v11[(int)var5_3[5]] = SpawnEggItem.class;
        v11[(int)var5_3[0]] = WritableBookItem.class;
        v11[(int)var5_3[14]] = WrittenBookItem.class;
        ClientComponent36.a = Arrays.asList(v11);
    }
}

