/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.phys.BlockHitResult
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.DoubleHand;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AirPlace
extends Module {
    public static final AirPlace x;
    private final ToggleOption y;
    private int z;
    public final List A;
    private static final long B;
    private static final Map E;

    public AirPlace() {
        long l;
        long l2 = l = B ^ 0x6A092C80245L;
        long l3 = l2 ^ 0x3EB81F76C483L;
        long l4 = l2 ^ 0x1807466E01BFL;
        super("AirPlace", "Place blocks in the air", HudGraphMode.Misc, l4);
        this.y = new ToggleOption("LiquidPlace", false, "Also place in water and lava");
        this.z = 0;
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        this.A = ZkmStringPool.a("r", (Object)objectArray, (long)-4323158890682316482L, (long)l);
    }

    private static List c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        Block[] blockArray = new Block[]{};
        blockArray[0] = Blocks.AIR;
        blockArray[1] = Blocks.REDSTONE_WIRE;
        blockArray[2] = Blocks.CARROTS;
        blockArray[3] = Blocks.POTATOES;
        blockArray[4] = Blocks.NETHER_WART;
        blockArray[5] = Blocks.REDSTONE_TORCH;
        blockArray[0] = Blocks.TORCH;
        blockArray[0] = Blocks.ACACIA_BUTTON;
        blockArray[0] = Blocks.BAMBOO_BUTTON;
        blockArray[0] = Blocks.BIRCH_BUTTON;
        blockArray[0] = Blocks.CHERRY_BUTTON;
        blockArray[0] = Blocks.CRIMSON_BUTTON;
        blockArray[0] = Blocks.DARK_OAK_BUTTON;
        blockArray[0] = Blocks.JUNGLE_BUTTON;
        blockArray[0] = Blocks.MANGROVE_BUTTON;
        blockArray[0] = Blocks.OAK_BUTTON;
        blockArray[0] = Blocks.PALE_OAK_BUTTON;
        blockArray[0] = Blocks.POLISHED_BLACKSTONE_BUTTON;
        blockArray[0] = Blocks.SPRUCE_BUTTON;
        blockArray[0] = Blocks.STONE_BUTTON;
        blockArray[0] = Blocks.WARPED_BUTTON;
        blockArray[0] = Blocks.DANDELION;
        blockArray[0] = Blocks.POPPY;
        blockArray[0] = Blocks.BLUE_ORCHID;
        blockArray[0] = Blocks.ALLIUM;
        blockArray[0] = Blocks.AZURE_BLUET;
        blockArray[0] = Blocks.RED_TULIP;
        blockArray[0] = Blocks.ORANGE_TULIP;
        blockArray[0] = Blocks.WHITE_TULIP;
        blockArray[0] = Blocks.PINK_TULIP;
        blockArray[0] = Blocks.OXEYE_DAISY;
        blockArray[0] = Blocks.CORNFLOWER;
        blockArray[0] = Blocks.LILY_OF_THE_VALLEY;
        blockArray[0] = Blocks.WITHER_ROSE;
        blockArray[0] = Blocks.SUNFLOWER;
        blockArray[0] = Blocks.LILAC;
        blockArray[0] = Blocks.ROSE_BUSH;
        blockArray[0] = Blocks.PEONY;
        blockArray[0] = Blocks.TORCHFLOWER;
        blockArray[0] = Blocks.PITCHER_PLANT;
        blockArray[0] = Blocks.PINK_PETALS;
        blockArray[0] = Blocks.FLOWERING_AZALEA;
        blockArray[0] = Blocks.AZALEA;
        blockArray[0] = Blocks.FERN;
        blockArray[0] = Blocks.LARGE_FERN;
        blockArray[0] = Blocks.DEAD_BUSH;
        blockArray[0] = Blocks.SEAGRASS;
        blockArray[0] = Blocks.TALL_SEAGRASS;
        blockArray[0] = Blocks.CRIMSON_ROOTS;
        blockArray[0] = Blocks.WARPED_ROOTS;
        blockArray[0] = Blocks.NETHER_SPROUTS;
        blockArray[0] = Blocks.CRIMSON_FUNGUS;
        blockArray[0] = Blocks.WARPED_FUNGUS;
        blockArray[0] = Blocks.BAMBOO_SAPLING;
        blockArray[0] = Blocks.MANGROVE_PROPAGULE;
        blockArray[0] = Blocks.CHERRY_SAPLING;
        blockArray[0] = Blocks.SPORE_BLOSSOM;
        blockArray[0] = Blocks.HANGING_ROOTS;
        blockArray[0] = Blocks.BIG_DRIPLEAF;
        blockArray[0] = Blocks.BIG_DRIPLEAF_STEM;
        blockArray[0] = Blocks.SMALL_DRIPLEAF;
        blockArray[0] = Blocks.SWEET_BERRY_BUSH;
        blockArray[0] = Blocks.CAVE_VINES;
        blockArray[0] = Blocks.CAVE_VINES_PLANT;
        blockArray[0] = Blocks.TWISTING_VINES;
        blockArray[0] = Blocks.TWISTING_VINES_PLANT;
        blockArray[0] = Blocks.WEEPING_VINES;
        blockArray[0] = Blocks.WEEPING_VINES_PLANT;
        blockArray[0] = Blocks.GLOW_LICHEN;
        blockArray[0] = Blocks.SCULK_VEIN;
        blockArray[0] = Blocks.TALL_GRASS;
        blockArray[0] = Blocks.SHORT_GRASS;
        blockArray[0] = Blocks.OAK_SAPLING;
        blockArray[0] = Blocks.SPRUCE_SAPLING;
        blockArray[0] = Blocks.BIRCH_SAPLING;
        blockArray[0] = Blocks.JUNGLE_SAPLING;
        blockArray[0] = Blocks.ACACIA_SAPLING;
        blockArray[0] = Blocks.DARK_OAK_SAPLING;
        blockArray[0] = Blocks.OAK_DOOR;
        blockArray[0] = Blocks.IRON_DOOR;
        blockArray[0] = Blocks.SPRUCE_DOOR;
        blockArray[0] = Blocks.BIRCH_DOOR;
        blockArray[0] = Blocks.JUNGLE_DOOR;
        blockArray[0] = Blocks.ACACIA_DOOR;
        blockArray[0] = Blocks.CHERRY_DOOR;
        blockArray[0] = Blocks.DARK_OAK_DOOR;
        blockArray[0] = Blocks.PALE_OAK_DOOR;
        blockArray[0] = Blocks.MANGROVE_DOOR;
        blockArray[0] = Blocks.BAMBOO_DOOR;
        blockArray[0] = Blocks.CRIMSON_DOOR;
        blockArray[0] = Blocks.WARPED_DOOR;
        blockArray[0] = Blocks.STONE_PRESSURE_PLATE;
        blockArray[0] = Blocks.OAK_PRESSURE_PLATE;
        blockArray[0] = Blocks.SPRUCE_PRESSURE_PLATE;
        blockArray[0] = Blocks.BIRCH_PRESSURE_PLATE;
        blockArray[0] = Blocks.JUNGLE_PRESSURE_PLATE;
        blockArray[0] = Blocks.ACACIA_PRESSURE_PLATE;
        blockArray[0] = Blocks.CHERRY_PRESSURE_PLATE;
        blockArray[0] = Blocks.DARK_OAK_PRESSURE_PLATE;
        blockArray[0] = Blocks.PALE_OAK_PRESSURE_PLATE;
        blockArray[0] = Blocks.MANGROVE_PRESSURE_PLATE;
        blockArray[0] = Blocks.BAMBOO_PRESSURE_PLATE;
        blockArray[0] = Blocks.LIGHT_WEIGHTED_PRESSURE_PLATE;
        blockArray[0] = Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE;
        blockArray[0] = Blocks.CRIMSON_PRESSURE_PLATE;
        blockArray[0] = Blocks.WARPED_PRESSURE_PLATE;
        blockArray[0] = Blocks.POLISHED_BLACKSTONE_PRESSURE_PLATE;
        blockArray[0] = Blocks.MOSS_CARPET;
        blockArray[0] = Blocks.PALE_MOSS_CARPET;
        blockArray[0] = Blocks.SOUL_TORCH;
        blockArray[0] = Blocks.COPPER_TORCH;
        blockArray[0] = Blocks.WHEAT;
        blockArray[0] = Blocks.BEETROOTS;
        blockArray[0] = Blocks.MELON_STEM;
        blockArray[0] = Blocks.PUMPKIN_STEM;
        blockArray[0] = Blocks.TORCHFLOWER_CROP;
        blockArray[0] = Blocks.PITCHER_CROP;
        blockArray[0] = Blocks.OAK_SIGN;
        blockArray[0] = Blocks.SPRUCE_SIGN;
        blockArray[0] = Blocks.BIRCH_SIGN;
        blockArray[0] = Blocks.ACACIA_SIGN;
        blockArray[0] = Blocks.CHERRY_SIGN;
        blockArray[0] = Blocks.JUNGLE_SIGN;
        blockArray[0] = Blocks.DARK_OAK_SIGN;
        blockArray[0] = Blocks.PALE_OAK_SIGN;
        blockArray[0] = Blocks.MANGROVE_SIGN;
        blockArray[0] = Blocks.BAMBOO_SIGN;
        blockArray[0] = Blocks.CRIMSON_SIGN;
        blockArray[0] = Blocks.WARPED_SIGN;
        blockArray[0] = Blocks.OAK_HANGING_SIGN;
        blockArray[0] = Blocks.SPRUCE_HANGING_SIGN;
        blockArray[0] = Blocks.BIRCH_HANGING_SIGN;
        blockArray[0] = Blocks.ACACIA_HANGING_SIGN;
        blockArray[0] = Blocks.CHERRY_HANGING_SIGN;
        blockArray[0] = Blocks.JUNGLE_HANGING_SIGN;
        blockArray[0] = Blocks.DARK_OAK_HANGING_SIGN;
        blockArray[0] = Blocks.PALE_OAK_HANGING_SIGN;
        blockArray[0] = Blocks.CRIMSON_HANGING_SIGN;
        blockArray[0] = Blocks.WARPED_HANGING_SIGN;
        blockArray[0] = Blocks.MANGROVE_HANGING_SIGN;
        blockArray[0] = Blocks.BAMBOO_HANGING_SIGN;
        blockArray[0] = Blocks.CANDLE;
        blockArray[0] = Blocks.AMETHYST_CLUSTER;
        blockArray[0] = Blocks.SMALL_AMETHYST_BUD;
        blockArray[0] = Blocks.MEDIUM_AMETHYST_BUD;
        blockArray[0] = Blocks.LARGE_AMETHYST_BUD;
        blockArray[0] = Blocks.TUBE_CORAL;
        blockArray[0] = Blocks.BRAIN_CORAL;
        blockArray[0] = Blocks.BUBBLE_CORAL;
        blockArray[0] = Blocks.FIRE_CORAL;
        blockArray[0] = Blocks.HORN_CORAL;
        blockArray[0] = Blocks.DEAD_TUBE_CORAL;
        blockArray[0] = Blocks.DEAD_BRAIN_CORAL;
        blockArray[0] = Blocks.DEAD_BUBBLE_CORAL;
        blockArray[0] = Blocks.DEAD_FIRE_CORAL;
        blockArray[0] = Blocks.DEAD_HORN_CORAL;
        blockArray[0] = Blocks.TUBE_CORAL_FAN;
        blockArray[0] = Blocks.BRAIN_CORAL_FAN;
        blockArray[0] = Blocks.BUBBLE_CORAL_FAN;
        blockArray[0] = Blocks.FIRE_CORAL_FAN;
        blockArray[0] = Blocks.HORN_CORAL_FAN;
        blockArray[0] = Blocks.DEAD_TUBE_CORAL_FAN;
        blockArray[0] = Blocks.DEAD_BRAIN_CORAL_FAN;
        blockArray[0] = Blocks.DEAD_BUBBLE_CORAL_FAN;
        blockArray[0] = Blocks.DEAD_FIRE_CORAL_FAN;
        blockArray[0] = Blocks.DEAD_HORN_CORAL_FAN;
        blockArray[0] = Blocks.RAIL;
        blockArray[0] = Blocks.POWERED_RAIL;
        blockArray[0] = Blocks.DETECTOR_RAIL;
        blockArray[0] = Blocks.ACTIVATOR_RAIL;
        blockArray[0] = Blocks.REPEATER;
        blockArray[0] = Blocks.COMPARATOR;
        blockArray[0] = Blocks.OPEN_EYEBLOSSOM;
        blockArray[0] = Blocks.CLOSED_EYEBLOSSOM;
        blockArray[0] = Blocks.SCAFFOLDING;
        blockArray[0] = Blocks.BELL;
        blockArray[0] = Blocks.CAKE;
        blockArray[0] = Blocks.TRIPWIRE_HOOK;
        blockArray[0] = Blocks.VINE;
        blockArray[0] = Blocks.POINTED_DRIPSTONE;
        blockArray[0] = Blocks.LEAF_LITTER;
        blockArray[0] = Blocks.CACTUS;
        blockArray[0] = Blocks.CACTUS_FLOWER;
        blockArray[0] = Blocks.BAMBOO;
        blockArray[0] = Blocks.SEA_PICKLE;
        blockArray[0] = Blocks.SUGAR_CANE;
        ArrayList<Block> arrayList = new ArrayList<Block>(Arrays.asList(blockArray));
        arrayList.addAll(Blocks.CARPET.asList());
        arrayList.addAll(Blocks.BANNER.asList());
        arrayList.addAll(Blocks.DYED_CANDLE.asList());
        arrayList.addAll(Blocks.COPPER_DOOR.asList());
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 clientComponent8) {
        boolean bl;
        Item item;
        long l;
        long l2;
        block77: {
            Object object;
            boolean bl2;
            Item item2;
            CallSite callSite;
            block76: {
                Item item3;
                long l3;
                block75: {
                    boolean bl3;
                    Item item4;
                    long l4;
                    block71: {
                        block72: {
                            boolean bl4;
                            block70: {
                                block69: {
                                    Item item5;
                                    block68: {
                                        boolean bl5;
                                        block67: {
                                            block66: {
                                                Item item6;
                                                block65: {
                                                    block64: {
                                                        int n;
                                                        block63: {
                                                            long l5 = l2 = B ^ 0x6DB979FB9D0BL;
                                                            l3 = l5 ^ 0x3AB815D91335L;
                                                            l = l5 ^ 0x2D6B669B7650L;
                                                            l4 = l5 ^ 0x54F6D38CFEEBL;
                                                            callSite = ZkmStringPool.a("r", (long)6344718935804615203L, (long)l2);
                                                            
                                                            if (clientComponent8.b == SequentialVanillaMode.Vanilla) {
                                                                return;
                                                            }
                                                        
                                                            
                                                            n = this.z;
                                                            if (callSite == null) break block63;
                                                        
                                                            {
                                                                if (n <= 0) break block64;
                                                            }
                                                            n = AirPlace.l.options.keyUse.isDown() ? 1 : 0;
                                                        }
                                                        
                                                        if (n != 0) {
                                                            --this.z;
                                                            return;
                                                        }
                                                    
                                                        this.z = 0;
                                                    }
                                                    item2 = AirPlace.l.player.getMainHandItem().getItem();
                                                    
                                                    item6 = item2;
                                                    if (callSite == null) break block65;
                                                
                                                    {
                                                        if (!(item6 instanceof BlockItem)) break block66;
                                                    }
                                                    item6 = item2;
                                                }
                                                BlockItem blockItem = (BlockItem)item6;
                                                
                                                bl5 = this.A.contains(blockItem.getBlock());
                                                if (callSite == null) break block67;
                                                if (bl5) break block66;
                                            
                                                bl5 = true;
                                                break block67;
                                            }
                                            bl5 = false;
                                        }
                                        bl2 = bl5;
                                        item4 = AirPlace.l.player.getOffhandItem().getItem();
                                        
                                        item5 = item4;
                                        if (callSite == null) break block68;
                                    
                                        {
                                            if (!(item5 instanceof BlockItem)) break block69;
                                        }
                                        item5 = item4;
                                    }
                                    item2 = (BlockItem)item5;
                                    
                                    bl4 = this.A.contains(item2.getBlock());
                                    if (callSite == null) break block70;
                                    if (bl4) break block69;
                                
                                    bl4 = true;
                                    break block70;
                                }
                                bl4 = false;
                            }
                            boolean bl6 = bl4;
                            
                            bl3 = bl2;
                            if (callSite == null) break block71;
                        
                            {
                                if (bl3 || bl6) break block72;
                            }
                            return;
                        }
                        bl3 = AntiCheat.x.H.a();
                    }
                    if (!bl3) {
                        InteractionHand interactionHand;
                        LocalPlayer localPlayer;
                        InteractionHand interactionHand2;
                        Object object2;
                        block74: {
                            Item item7;
                            block73: {
                                item4 = AirPlace.l.hitResult;
                                
                                item7 = item4;
                                if (callSite == null) break block73;
                            
                                {
                                    if (!(item7 instanceof BlockHitResult)) return;
                                }
                                item7 = item4;
                            }
                            item2 = (BlockHitResult)item7;
                            
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l3;
                            objectArray[0] = item2;
                            object2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6413331169475161308L, (long)l2);
                            if (callSite == null) break block74;
                        
                            {
                                if (object2 == false) return;
                            }
                            object2 = AirPlace.l.options.keyUse.isDown();
                        }
                        if (object2 == false) return;
                        item4 = new BlockHitResult(item2.getLocation(), item2.getDirection(), item2.getBlockPos(), item2.isInside());
                        
                        interactionHand2 = bl2 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                    
                        
                        Object[] objectArray = new Object[3];
                        objectArray[2] = item4;
                        objectArray[1] = interactionHand2;
                        objectArray[0] = l4;
                        ClientComponent140.a(objectArray);
                        localPlayer = AirPlace.l.player;
                        interactionHand = bl2 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                    
                        localPlayer.swing(interactionHand);
                        this.z = 4;
                        return;
                    }
                    item4 = AirPlace.l.hitResult;
                    
                    item3 = item4;
                    if (callSite == null) break block75;
                
                    {
                        if (!(item3 instanceof BlockHitResult)) return;
                    }
                    item3 = item4;
                }
                item2 = (BlockHitResult)item3;
                
                Object[] objectArray = new Object[2];
                objectArray[1] = l3;
                objectArray[0] = item2;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6413331169475161308L, (long)l2);
                if (callSite == null) break block76;
            
                {
                    if (object == false) return;
                }
                object = AirPlace.l.options.keyUse.isDown();
            }
            
            if (object == false) return;
        
            {
                item = item2;
                bl = bl2;
                if (callSite == null) break block77;
            }
            bl = !bl;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = bl;
        objectArray[1] = l;
        objectArray[0] = item;
        ZkmStringPool.a("r", (Object)objectArray, (long)6360357828363552154L, (long)l2);
        this.z = 4;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        BlockHitResult blockHitResult;
        block16: {
            block17: {
                blockHitResult = (BlockHitResult)objectArray[0];
                l = (Long)objectArray[1];
                l = B ^ l;
                callSite = ZkmStringPool.a("r", (long)-8570442891379291360L, (long)l);
                
                bl = AirPlace.l.level.getBlockState(blockHitResult.getBlockPos()).isAir();
                if (callSite == null) break block16;
            
                {
                    if (!bl) break block17;
                    return true;
                }
            }
            bl = this.y.a();
        }
        
        if (callSite == null) return bl;
    
        {
            if (!bl) return false;
            if (AirPlace.l.level.getBlockState(blockHitResult.getBlockPos()).getFluidState().isEmpty()) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        InteractionHand interactionHand;
        LocalPlayer localPlayer;
        InteractionHand interactionHand2;
        boolean bl;
        long l;
        long l2;
        boolean bl2;
        BlockHitResult blockHitResult;
        block11: {
            block12: {
                blockHitResult = (BlockHitResult)objectArray[0];
                bl2 = (Boolean)objectArray[1];
                l2 = (Long)objectArray[2];
                long l3 = l2 = B ^ l2;
                long l4 = l3 ^ 0x4A6BACC39308L;
                l = l3 ^ 0x33F619D41BB3L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4804039799196549253L, (long)l2);
                
                bl = AntiCheat.x.H.a();
                if (callSite == null) break block11;
            
                {
                    if (!bl) break block12;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = bl2;
                objectArray2[1] = l4;
                objectArray2[0] = blockHitResult;
                ZkmStringPool.a("r", (Object)objectArray2, (long)-4819730387001089854L, (long)l2);
                return;
            }
            bl = bl2;
        }
        
        interactionHand2 = bl ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
    
        
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = blockHitResult;
        objectArray3[1] = interactionHand2;
        objectArray3[0] = l;
        ClientComponent140.a(objectArray3);
        localPlayer = AirPlace.l.player;
        interactionHand = bl2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
    
        localPlayer.swing(interactionHand);
    }

    private static void b(Object[] objectArray) {
        InteractionHand interactionHand;
        LocalPlayer localPlayer;
        InteractionHand interactionHand2;
        Object object;
        long l;
        long l2;
        long l3;
        boolean bl;
        long l4;
        BlockHitResult blockHitResult;
        block12: {
            long l5;
            block13: {
                blockHitResult = (BlockHitResult)objectArray[0];
                l4 = (Long)objectArray[1];
                bl = (Boolean)objectArray[2];
                long l6 = l4 = B ^ l4;
                long l7 = l6 ^ 0x123A7547CFFAL;
                l3 = l6 ^ 0x29DE6F8E4D8CL;
                l2 = l6 ^ 0x16C6017BA967L;
                l5 = l6 ^ 0x3646DA1D0C62L;
                l = l6 ^ 0x10FD330A4A8DL;
                CallSite callSite = ZkmStringPool.a("r", (long)-1411108506126078395L, (long)l4);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l7;
                object = ZkmStringPool.a("r", (Object)objectArray2, (long)-1331876430902159859L, (long)l4);
                if (callSite == null) break block12;
                if (object == false) break block13;
            
                return;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l5;
            ZkmStringPool.a("\u00fd", (Object)DoubleHand.x, (Object)objectArray3, (long)-1213634878735409353L, (long)l4);
            object = bl;
        }
        
        interactionHand2 = object != false ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
    
        
        if (l4 > 0L) {
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l2;
            objectArray4[0] = interactionHand2;
            ClientComponent140.a(objectArray4);
            AirPlace.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
            interactionHand2 = bl ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
        }
    
        
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = blockHitResult;
        objectArray5[1] = interactionHand2;
        objectArray5[0] = l;
        ClientComponent140.a(objectArray5);
        localPlayer = AirPlace.l.player;
        interactionHand = bl ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
    
        
        if (l4 >= 0L) {
            localPlayer.swing(interactionHand);
            AirPlace.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
            localPlayer = AirPlace.l.player;
            interactionHand = bl ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        }
    
        localPlayer.swing(interactionHand);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)DoubleHand.x, (Object)objectArray6, (long)-1227380047629843579L, (long)l4);
    }

    static {
        B = 115863287874102L;
        E = new HashMap(13);
        x = new AirPlace();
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

