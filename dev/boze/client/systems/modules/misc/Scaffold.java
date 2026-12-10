/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.Mth
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult$Type
 */
package dev.boze.client.systems.modules.misc;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FastStrictMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.MouseMode;
import dev.boze.client.enums.NCPGrimMode2;
import dev.boze.client.enums.NotCrystalsAllMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.VanillaPacketMode;
import dev.boze.client.enums.WhitelistBlacklistMode3;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent114;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent130;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent36;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent90;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ClientComponent95;
import dev.boze.client.gui.components.ModeComponent3;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixin.LivingEntityAccessor;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBaseSubclass5;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.VectorHelper8;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.data.SingletonHolder7;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.BooleanState4;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Scaffold
extends Module {
    public static final Scaffold x;
    public static boolean y;
    private String z;
    private String A;
    private String B;
    private String C;
    private int D;
    private Boolean E;
    private Boolean F;
    private Long G;
    private Integer H;
    private final ClientComponent130 I;
    public final ModeComponent3 J;
    private final SlotComponent3 K;
    public final OptionBaseSubclass5 L;
    private final ModeOption M;
    private final ToggleOption N;
    private final ValueSetting2 O;
    private final SliderOption P;
    private final SliderOption Q;
    private final ModeOption R;
    private final ToggleOption S;
    private final ToggleOption T;
    private final ValueSetting2 U;
    private final ToggleOption V;
    public final KeybindSetting W;
    public final List X;
    private int Y;
    private final LongState16 Z;
    private boolean aa;
    private final LongState16 ab;
    private final LongState16 ac;
    private final LongState16 ad;
    private int ae;
    private BlockHitResult af;
    private BlockHitResult ag;
    private ClientComponent11 ah;
    private ClientComponent11 ai;
    private final LongState16 aj;
    private static final long bb;
    private static final Map fb;

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(Object[] objectArray) {
        String string;
        block6: {
            string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = bb ^ l;
            if (!y) return;
            {
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-8307319722816678227L, (long)l);
                }
            }
            try {
                if (Scaffold.l.player != null) break block6;
                return;
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)-8307319722816678227L, (long)l);
            }
        }
        try {
            System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.a>" + Scaffold.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.a>" + string);
            return;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        block32: {
            block31: {
                block27: {
                    block28: {
                        block33: {
                            block29: {
                                block30: {
                                    var2_2 = (String)var1_1[0];
                                    var3_3 = (Long)var1_1[1];
                                    var5_4 = (var3_3 = Scaffold.bb ^ var3_3) ^ 10922638440441L;
                                    var7_5 = ZkmStringPool.a("r", (long)-7906660124558438294L, (long)var3_3);
                                    
                                    if (!Scaffold.y) {
                                        return;
                                    }
                                
                                    
                                    v1 = var2_2;
                                    v2 = var7_5;
                                    if (var3_3 >= 0L) {
                                        if (v2 == null) break block27;
                                    }
                                    ** GOTO lbl54
                                
                                    {
                                        if (v1 != null) break block28;
                                        v7 = this;
                                        if (var3_3 < 0L) break block29;
                                        v8 = v7.z;
                                        if (var7_5 == null) break block30;
                                    }
                                    if (v8 == null) break block33;
                                    v8 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.b>" + this.z + ")";
                                }
                                v9 = new Object[2];
                                v9[1] = var5_4;
                                v9[0] = v8;
                                ZkmStringPool.a("r", (Object)v9, (long)-7928021082381117147L, (long)var3_3);
                                v7 = this;
                            }
                            v7.z = null;
                        }
                        return;
                    }
                    v1 = var2_2;
                }
                
                v2 = var7_5;
lbl54:
                // 2 sources

                if (var3_3 > 0L) {
                    if (v2 == null) break block31;
                }
                ** GOTO lbl64
            
                {
                    v2 = this.z;
lbl64:
                    // 2 sources

                    if (v1.equals(v2)) break block32;
                }
                v1 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.b>" + var2_2;
            }
            v12 = new Object[2];
            v12[1] = var5_4;
            v12[0] = v1;
            ZkmStringPool.a("r", (Object)v12, (long)-7928021082381117147L, (long)var3_3);
            this.z = var2_2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] var1_1) {
        block32: {
            block31: {
                block27: {
                    block28: {
                        block33: {
                            block29: {
                                block30: {
                                    var3_2 = (Long)var1_1[0];
                                    var2_3 = (String)var1_1[1];
                                    var5_4 = (var3_2 = Scaffold.bb ^ var3_2) ^ 53662482145186L;
                                    var7_5 = ZkmStringPool.a("r", (long)-423655422392092623L, (long)var3_2);
                                    
                                    if (!Scaffold.y) {
                                        return;
                                    }
                                
                                    
                                    v1 = var2_3;
                                    v2 = var7_5;
                                    if (var3_2 >= 0L) {
                                        if (v2 == null) break block27;
                                    }
                                    ** GOTO lbl54
                                
                                    {
                                        if (v1 != null) break block28;
                                        v7 = this;
                                        if (var3_2 < 0L) break block29;
                                        v8 = v7.A;
                                        if (var7_5 == null) break block30;
                                    }
                                    if (v8 == null) break block33;
                                    v8 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.c>" + this.A + ")";
                                }
                                v9 = new Object[2];
                                v9[1] = var5_4;
                                v9[0] = v8;
                                ZkmStringPool.a("r", (Object)v9, (long)-459019762923867778L, (long)var3_2);
                                v7 = this;
                            }
                            v7.A = null;
                        }
                        return;
                    }
                    v1 = var2_3;
                }
                
                v2 = var7_5;
lbl54:
                // 2 sources

                if (var3_2 >= 0L) {
                    if (v2 == null) break block31;
                }
                ** GOTO lbl64
            
                {
                    v2 = this.A;
lbl64:
                    // 2 sources

                    if (v1.equals(v2)) break block32;
                }
                v1 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.c>" + var2_3;
            }
            v12 = new Object[2];
            v12[1] = var5_4;
            v12[0] = v1;
            ZkmStringPool.a("r", (Object)v12, (long)-459019762923867778L, (long)var3_2);
            this.A = var2_3;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] var1_1) {
        block32: {
            block31: {
                block27: {
                    block28: {
                        block33: {
                            block29: {
                                block30: {
                                    var2_2 = (Long)var1_1[0];
                                    var4_3 = (String)var1_1[1];
                                    var5_4 = (var2_2 = Scaffold.bb ^ var2_2) ^ 55497221189096L;
                                    var7_5 = ZkmStringPool.a("r", (long)-4011338288497522053L, (long)var2_2);
                                    
                                    if (!Scaffold.y) {
                                        return;
                                    }
                                
                                    
                                    v1 = var4_3;
                                    v2 = var7_5;
                                    if (var2_2 > 0L) {
                                        if (v2 == null) break block27;
                                    }
                                    ** GOTO lbl54
                                
                                    {
                                        if (v1 != null) break block28;
                                        v7 = this;
                                        if (var2_2 <= 0L) break block29;
                                        v8 = v7.B;
                                        if (var7_5 == null) break block30;
                                    }
                                    if (v8 == null) break block33;
                                    v8 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.d>" + this.B + ")";
                                }
                                v9 = new Object[2];
                                v9[1] = var5_4;
                                v9[0] = v8;
                                ZkmStringPool.a("r", (Object)v9, (long)-3752842908466560204L, (long)var2_2);
                                v7 = this;
                            }
                            v7.B = null;
                        }
                        return;
                    }
                    v1 = var4_3;
                }
                
                v2 = var7_5;
lbl54:
                // 2 sources

                if (var2_2 > 0L) {
                    if (v2 == null) break block31;
                }
                ** GOTO lbl64
            
                {
                    v2 = this.B;
lbl64:
                    // 2 sources

                    if (v1.equals(v2)) break block32;
                }
                v1 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.d>" + var4_3;
            }
            v12 = new Object[2];
            v12[1] = var5_4;
            v12[0] = v1;
            ZkmStringPool.a("r", (Object)v12, (long)-3752842908466560204L, (long)var2_2);
            this.B = var4_3;
        }
    }

    private void e(Object[] objectArray) {
        block9: {
            String string;
            block8: {
                String string2;
                boolean bl;
                long l;
                long l2;
                block6: {
                    block7: {
                        l2 = (Long)objectArray[0];
                        string = (String)objectArray[1];
                        l = (l2 = bb ^ l2) ^ 0x58353D0739AEL;
                        CallSite callSite = ZkmStringPool.a("r", (long)6634566790343958077L, (long)l2);
                        
                        bl = y;
                        if (callSite == null) break block6;
                        if (bl) break block7;
                    
                        return;
                    }
                    
                    if (l2 <= 0L) break block8;
                    bl = Objects.equals(string, this.C);
                
                }
                
                if (bl) break block9;
                string2 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mT.e>" + string;
            
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l;
                objectArray2[0] = string2;
                ZkmStringPool.a("r", (Object)objectArray2, (long)6894257925747988338L, (long)l2);
            }
            this.C = string;
        }
    }

    private static List c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        Block[] blockArray = new Block[]{};
        blockArray[0] = Blocks.ANVIL;
        blockArray[1] = Blocks.AIR;
        blockArray[2] = Blocks.COBWEB;
        blockArray[3] = Blocks.TRIPWIRE;
        blockArray[4] = Blocks.WATER;
        blockArray[5] = Blocks.FIRE;
        blockArray[0] = Blocks.LAVA;
        blockArray[0] = Blocks.CHEST;
        blockArray[0] = Blocks.ENCHANTING_TABLE;
        blockArray[0] = Blocks.TRAPPED_CHEST;
        blockArray[0] = Blocks.ENDER_CHEST;
        blockArray[0] = Blocks.GRAVEL;
        blockArray[0] = Blocks.WHEAT;
        blockArray[0] = Blocks.MELON_STEM;
        blockArray[0] = Blocks.PUMPKIN_STEM;
        blockArray[0] = Blocks.LADDER;
        blockArray[0] = Blocks.VINE;
        blockArray[0] = Blocks.BEACON;
        blockArray[0] = Blocks.JUKEBOX;
        blockArray[0] = Blocks.ACACIA_DOOR;
        blockArray[0] = Blocks.BIRCH_DOOR;
        blockArray[0] = Blocks.DARK_OAK_DOOR;
        blockArray[0] = Blocks.IRON_DOOR;
        blockArray[0] = Blocks.JUNGLE_DOOR;
        blockArray[0] = Blocks.OAK_DOOR;
        blockArray[0] = Blocks.SPRUCE_DOOR;
        blockArray[0] = Blocks.MANGROVE_DOOR;
        blockArray[0] = Blocks.CHERRY_DOOR;
        blockArray[0] = Blocks.BAMBOO_DOOR;
        blockArray[0] = Blocks.IRON_TRAPDOOR;
        blockArray[0] = Blocks.ACACIA_TRAPDOOR;
        blockArray[0] = Blocks.BIRCH_TRAPDOOR;
        blockArray[0] = Blocks.CRIMSON_TRAPDOOR;
        blockArray[0] = Blocks.OAK_TRAPDOOR;
        blockArray[0] = Blocks.DARK_OAK_TRAPDOOR;
        blockArray[0] = Blocks.JUNGLE_TRAPDOOR;
        blockArray[0] = Blocks.SPRUCE_TRAPDOOR;
        blockArray[0] = Blocks.WARPED_TRAPDOOR;
        blockArray[0] = Blocks.MANGROVE_TRAPDOOR;
        blockArray[0] = Blocks.CHERRY_TRAPDOOR;
        blockArray[0] = Blocks.BAMBOO_TRAPDOOR;
        blockArray[0] = Blocks.REDSTONE_WIRE;
        blockArray[0] = Blocks.CARROTS;
        blockArray[0] = Blocks.POTATOES;
        blockArray[0] = Blocks.NETHER_WART;
        blockArray[0] = Blocks.REDSTONE_TORCH;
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
        ArrayList<Block> arrayList = new ArrayList<Block>(Arrays.asList(blockArray));
        arrayList.addAll(Blocks.DYED_SHULKER_BOX.asList());
        return arrayList;
    }

    public Scaffold() {
        long l;
        long l2 = l = bb ^ 0x22B82CF33E9BL;
        long l3 = l2 ^ 0x294D8F8EE726L;
        long l4 = l2 ^ 0x316771871568L;
        long l5 = l2 ^ 0x7F1B5B0D477CL;
        super("Scaffold", "Places blocks under you\nEverything ghost mode does is possible in vanilla\nHowever, the nature of Scaffold is rather blatant\nEspecially with AntiCheat -> GhostRotate -> Normal\nUsing GhostRotate -> Mouse is recommended\nIf you want a truly ghost Scaffold, try AutoBridge\n", HudGraphMode.Misc, l4);
        this.z = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = Integer.MIN_VALUE;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = new ClientComponent130();
        this.J = new ModeComponent3();
        this.K = new SlotComponent3(this, 20);
        this.L = new OptionBaseSubclass5("Blocks", "Blocks to filter");
        this.M = new ModeOption("Filter", WhitelistBlacklistMode3.Off, "Block filter\nTo control which blocks are filtered:\n - Add block: .scaffold add <block name>\n - Remove block: .scaffold del <block name>\n - List blocks: .scaffold list\n - Clear blocks: .scaffold clear");
        this.N = new ToggleOption("Strict", false, "Only place under player");
        this.O = new ValueSetting2("HoldRot", 10, 0, 100, 1, "Amount of ticks to hold rotation for after placing\nRotating back and forth to place is detectable\nHolding rotations prevents such detection\n", this.J::b);
        this.P = new SliderOption("Delay", 1.5, 0.0, 3.5, 0.5, "Block placement delay", this.J::b);
        this.Q = new SliderOption("Expand", 1.0, 0.0, 6.0, 0.1, "Blocks to expand forward", this.J::a);
        this.R = new ModeOption("Tower", FastStrictMode.Strict, "Mode for Tower (go up faster)\n - Off: Don't tower\n - Normal: Normal tower for NCP\n - Fast: Fast tower for NCP without strict timer checks\n - Strict: Strict tower, for 2b2t\n", this.J::a);
        this.S = new ToggleOption("Center", true, "Center when towering", this.J::a);
        this.T = new ToggleOption("Safe", true, "Prevent walking off edges");
        this.U = new ValueSetting2("SafeDelay", 1, 0, 10, 1, "Safe sneak delay\nWorks backwards\nHigher values = sneak earlier\n", () -> {
            Scaffold scaffold;
            long l;
            block7: {
                l = bb ^ 0x60C4FF0E2BAL;
                CallSite callSite = ZkmStringPool.a("r", (long)1131703731038801307L, (long)l);
                
                scaffold = this;
                if (callSite == null) break block7;
            
                {
                    if (scaffold.T.a() == false) return false;
                }
                scaffold = this;
            }
            
            if (scaffold.J.b.a() == NCPGrimMode2.NCP) return false;
            return true;
        
        });
        this.V = new ToggleOption("KeepY", false, "Maintain placement Y level");
        this.W = new KeybindSetting("Down", ClientComponent113.b(new Object[]{342}), "Keybind to go down");
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        this.X = ZkmStringPool.a("r", (Object)objectArray, (long)-3277472698498776410L, (long)l);
        this.Z = new LongState16();
        this.ab = new LongState16();
        this.ac = new LongState16();
        this.ad = new LongState16();
        this.ae = 0;
        this.aj = new LongState16();
        Bootstrap.d.subscribe(this.I);
        this.p = true;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = MouseMode.Mouse;
        this.J.d.a(objectArray2);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.I.a(new Object[0])}, (long)-3404758587537478305L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        boolean bl;
        Scaffold scaffold;
        CallSite callSite;
        Block block;
        long l;
        block27: {
            WhitelistBlacklistMode3 whitelistBlacklistMode3;
            Enum enum_;
            block25: {
                block26: {
                    Scaffold scaffold2;
                    block23: {
                        block24: {
                            l = (Long)objectArray[0];
                            block = (Block)objectArray[1];
                            l = bb ^ l;
                            callSite = ZkmStringPool.a("r", (long)5153765009009673642L, (long)l);
                            
                            scaffold2 = this;
                            if (callSite == null) break block23;
                        
                            {
                                if (!scaffold2.X.contains(block)) break block24;
                                return false;
                            }
                        }
                        scaffold2 = this;
                    }
                    
                    enum_ = scaffold2.M.a();
                    whitelistBlacklistMode3 = WhitelistBlacklistMode3.Blacklist;
                    if (callSite == null) break block25;
                
                    {
                        if (enum_ != whitelistBlacklistMode3) break block26;
                        if (!this.L.a(new Object[0]).contains(block)) return true;
                    }
                    return false;
                }
                
                scaffold = this;
                if (l <= 0L) break block27;
                enum_ = scaffold.M.a();
                whitelistBlacklistMode3 = WhitelistBlacklistMode3.Whitelist;
            
            }
            if (enum_ != whitelistBlacklistMode3) return true;
            scaffold = this;
        }
        
        bl = scaffold.L.a(new Object[0]).contains(block);
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            return false;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        Scaffold scaffold;
        long l;
        long l2;
        block33: {
            Object object;
            CallSite callSite;
            block32: {
                long l3;
                block30: {
                    long l4;
                    block31: {
                        block29: {
                            block28: {
                                block27: {
                                    long l5 = l2 = bb ^ 0x2CB5A68BCDDL;
                                    long l6 = l5 ^ 0x5CD7EFB74BF2L;
                                    l4 = l5 ^ 0x1A5D6791B1FAL;
                                    long l7 = l5 ^ 0x49CF3400D754L;
                                    l3 = l5 ^ 0x12841D60D005L;
                                    l = l5 ^ 0x5F21A08E7648L;
                                    callSite = ZkmStringPool.a("r", (long)5896225984240489468L, (long)l2);
                                    
                                    object = this.J.b();
                                    if (callSite == null) break block27;
                                    if (object != 0) {
                                        return;
                                    }
                                
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l6;
                                    Object[] objectArray2 = new Object[3];
                                    objectArray2[2] = this.J.d(new Object[0]);
                                    objectArray2[1] = l7;
                                    objectArray2[0] = this.J.a((Object[])objectArray).interactMode;
                                    object = clientComponent5.b(objectArray2);
                                }
                                
                                if (callSite == null) break block28;
                                if (object != 0) {
                                    return;
                                }
                            
                                object = Scaffold.l.player.isFallFlying();
                            }
                            
                            if (callSite == null) break block29;
                            if (object != 0) {
                                return;
                            }
                        
                            object = this.ae;
                        }
                        
                        if (callSite == null) break block30;
                    
                        {
                            if (object <= 0) break block31;
                        }
                        --this.ae;
                        return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5980978578651451459L, (long)l2);
                }
                
                if (callSite == null) break block32;
                if (object == 0) {
                    return;
                }
            
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6014211554941840178L, (long)l2);
            }
            int n = object;
            
            if (n == -1) {
                return;
            }
        
            
            scaffold = this;
            if (callSite == null) break block33;
        
            {
                if (scaffold.af == null) return;
            }
            scaffold = this;
        }
        
        if (!scaffold.J.d(new Object[0])) return;
        Object[] objectArray = new Object[2];
        objectArray[1] = this.af.getLocation();
        objectArray[0] = l;
        clientComponent5.c(objectArray);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(SingletonHolder7 singletonHolder7) {
        Minecraft minecraft;
        block19: {
            boolean bl;
            CallSite callSite;
            long l;
            block18: {
                block17: {
                    l = bb ^ 0x1630E6544BCL;
                    long l2 = l ^ 0x39360124629BL;
                    callSite = ZkmStringPool.a("r", (long)-6218738933629916259L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    bl = ClientComponent80.a(objectArray);
                    if (callSite == null) break block17;
                
                    {
                        if (!bl) return;
                    }
                    bl = this.J.b();
                }
                
                if (callSite == null) break block18;
                if (bl) {
                    return;
                }
            
                bl = Scaffold.l.player.isFallFlying();
            }
            if (bl) {
                return;
            }
            
            if (this.R.a() != FastStrictMode.Strict) return;
        
            {
                minecraft = Scaffold.l;
                if (callSite == null) break block19;
                if (!minecraft.options.keyJump.isDown()) return;
            }
            minecraft = Scaffold.l;
        }
        ((LivingEntityAccessor)minecraft.player).setJumpCooldown(0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder2 var1_1) {
        block43: {
            block42: {
                block41: {
                    block40: {
                        v0 = var2_2 = Scaffold.bb ^ 105212317122882L;
                        var4_3 = v0 ^ 87960422821274L;
                        var6_4 = v0 ^ 22474766260833L;
                        var8_5 = v0 ^ 47219097542734L;
                        var10_6 = v0 ^ 40098797813016L;
                        var12_7 = v0 ^ 48478647651527L;
                        var14_8 = ZkmStringPool.a("r", (long)3192145249010216547L, (long)var2_2);
                        
                        if (this.J.a()) {
                            return;
                        }
                    
                        if (Scaffold.l.player.isFallFlying()) {
                            return;
                        }
                        
                        if (this.ah != null) {
                        }
                        ** GOTO lbl134
                    
                        v3 = new Object[1];
                        v3[0] = var4_3;
                        var15_9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)3380401154377307821L, (long)var2_2);
                        
                        v4 = var15_9;
                        v5 = -1;
                    
                        {
                            if (v4 == v5) ** GOTO lbl123
                            v9 = Scaffold.l.player.getInventory().getSelectedSlot();
                        }
                        if (v9 == var15_9) ** GOTO lbl105
                        v10 = new Object[2];
                        v10[1] = this.J.i.d(new Object[0]) * 50.0;
                        v10[0] = var10_6;
                        var16_10 = this.ac.a(v10);
                        
                        v11 = var16_10;
                    
                        {
                            if (!v11) break block40;
                        }
                        v14 = new Object[4];
                        v14[3] = (int)var15_9;
                        v14[2] = var12_7;
                        v14[1] = 20;
                        v14[0] = this;
                        var17_11 = ClientComponent124.a(v14);
                        
                        
                        if (var17_11) {
                        }
                        ** GOTO lbl85
                    
                        v16 = new Object[2];
                        v16[1] = "switching to slot " + (int)var15_9;
                        v16[0] = var6_4;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)3403379970124011367L, (long)var2_2);
                        this.ac.a(new Object[0]);
                        this.J.i.e(new Object[0]);
                    
                        
                        break block41;
lbl85:
                        // 1 sources

                        v18 = new Object[2];
                        v18[1] = "hotbar switch refused for slot " + (int)var15_9 + " (another module is holding priority)";
                        v18[0] = var6_4;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)3403379970124011367L, (long)var2_2);
                        break block41;
                    
                    }
                    var18_12 = this.J.i.d(new Object[0]) * 50.0;
                    var20_13 = var15_9;
                    v20 = new Object[2];
                    v20[1] = "waiting on SwapDelay setting before switching to slot " + (int)var20_13 + " (" + var18_12 + "ms)";
                    v20[0] = var6_4;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)3403379970124011367L, (long)var2_2);
                }
                
                break block42;
lbl105:
                // 1 sources

                v21 = new Object[2];
                v21[1] = "holding slot " + (int)var15_9;
                v21[0] = var6_4;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)3403379970124011367L, (long)var2_2);
                v22 = new Object[4];
                v22[3] = (int)var15_9;
                v22[2] = var12_7;
                v22[1] = 20;
                v22[0] = this;
                ClientComponent124.a(v22);
            
                
                break block42;
lbl123:
                // 1 sources

                v24 = new Object[2];
                v24[1] = "rotation ready but no valid block in inventory to switch to";
                v24[0] = var6_4;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)3403379970124011367L, (long)var2_2);
            
            }
            
            return;
lbl134:
            // 1 sources

            v26 = this;
        
            
            
            if (v26.C == null) break block43;
        
        
            {
                if ("idle (no rotation)".equals(this.C)) break block43;
            }
            v31 = new Object[2];
            v31[1] = "idle (no rotation)";
            v31[0] = var6_4;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v31, (long)3403379970124011367L, (long)var2_2);
        }
        v32 = new Object[2];
        v32[1] = var8_5;
        v32[0] = this;
        ClientComponent124.a(v32);
        this.ac.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=100)
    public void a(ClientComponent8 var1_1) {
        block288: {
            block287: {
                block284: {
                    block286: {
                        block285: {
                            block283: {
                                block291: {
                                    block282: {
                                        block281: {
                                            block278: {
                                                block280: {
                                                    block279: {
                                                        block265: {
                                                            block277: {
                                                                block276: {
                                                                    block275: {
                                                                        block274: {
                                                                            block271: {
                                                                                block290: {
                                                                                    block273: {
                                                                                        block272: {
                                                                                            block270: {
                                                                                                block269: {
                                                                                                    block267: {
                                                                                                        block268: {
                                                                                                            block266: {
                                                                                                                block264: {
                                                                                                                    block289: {
                                                                                                                        block263: {
                                                                                                                            v0 = var2_2 = Scaffold.bb ^ 67630415868722L;
                                                                                                                            var4_3 = v0 ^ 21518974246317L;
                                                                                                                            var6_4 = v0 ^ 55227698561289L;
                                                                                                                            var8_5 = v0 ^ 53935223642510L;
                                                                                                                            var10_6 = v0 ^ 54149271194000L;
                                                                                                                            var12_7 = v0 ^ 15053329331931L;
                                                                                                                            var14_8 = v0 ^ 65296718412679L;
                                                                                                                            var16_9 = v0 ^ 77008476958055L;
                                                                                                                            var18_10 = v0 ^ 77287713754984L;
                                                                                                                            var20_11 = v0 ^ 62662969425718L;
                                                                                                                            var22_12 = v0 ^ 12030874775120L;
                                                                                                                            var24_13 = v0 ^ 109533933732893L;
                                                                                                                            var26_14 = v0 ^ 6723694668808L;
                                                                                                                            var28_15 = v0 ^ 13347596973563L;
                                                                                                                            var30_16 = v0 ^ 44854422182764L;
                                                                                                                            var32_17 = v0 ^ 66380372395557L;
                                                                                                                            var34_18 = v0 ^ 76537864903951L;
                                                                                                                            var36_19 = v0 ^ 56313122364319L;
                                                                                                                            var38_20 = v0 ^ 1307460370242L;
                                                                                                                            var40_21 = v0 ^ 41058494446829L;
                                                                                                                            var42_22 = v0 ^ 16598629146356L;
                                                                                                                            var44_23 = v0 ^ 65627235944550L;
                                                                                                                            var46_24 = v0 ^ 91413320917342L;
                                                                                                                            var48_25 = v0 ^ 42168057629750L;
                                                                                                                            var50_26 = v0 ^ 81841316789120L;
                                                                                                                            var52_27 = v0 ^ 50359194197994L;
                                                                                                                            var54_28 = v0 ^ 33781536591389L;
                                                                                                                            var56_29 = v0 ^ 78626342595674L;
                                                                                                                            var58_30 = ZkmStringPool.a("r", (long)2178797748798905363L, (long)var2_2);
                                                                                                                            
                                                                                                                            v1 = this.J.c.a();
                                                                                                                        
                                                                                                                            {
                                                                                                                                if (!v1) break block263;
                                                                                                                            }
                                                                                                                            
                                                                                                                            if (!this.J.a()) break block263;
                                                                                                                        
                                                                                                                            v5 = true;
                                                                                                                            break block289;
                                                                                                                        }
                                                                                                                        v5 = false;
                                                                                                                    }
                                                                                                                    
                                                                                                                    v6 = new Object[2];
                                                                                                                    v6[1] = var28_15;
                                                                                                                    v6[0] = v5;
                                                                                                                    v7 = ZkmStringPool.a("r", (Object)v6, (long)2187320818238260190L, (long)var2_2);
                                                                                                                
                                                                                                                    {
                                                                                                                        if (v7 != false) return;
                                                                                                                    }
                                                                                                                    v10 = new Object[1];
                                                                                                                    v10[0] = var24_13;
                                                                                                                    v11 = new Object[3];
                                                                                                                    v11[2] = this.J.d(new Object[0]);
                                                                                                                    v11[1] = this.J.a((Object[])v10).type;
                                                                                                                    v11[0] = var32_17;
                                                                                                                    
                                                                                                                    if (var1_1.b(v11)) {
                                                                                                                        return;
                                                                                                                    }
                                                                                                                
                                                                                                                    
                                                                                                                    if (Scaffold.l.player.isFallFlying()) {
                                                                                                                        return;
                                                                                                                    }
                                                                                                                
                                                                                                                    
                                                                                                                    
                                                                                                                    if (!this.T.a().booleanValue()) break block264;
                                                                                                                
                                                                                                                
                                                                                                                    {
                                                                                                                        if (this.J.b.a() == NCPGrimMode2.NCP) break block264;
                                                                                                                    }
                                                                                                                    v18 = new Object[2];
                                                                                                                    v18[1] = (int)this.U.a(new Object[0]);
                                                                                                                    v18[0] = var36_19;
                                                                                                                    v19 = new Object[2];
                                                                                                                    v19[1] = ClientComponent90.a(v18);
                                                                                                                    v19[0] = var4_3;
                                                                                                                    ClientComponent114.a(v19);
                                                                                                                }
                                                                                                                
                                                                                                                v20 = this.J;
                                                                                                            
                                                                                                                
                                                                                                                if (!v20.b()) break block265;
                                                                                                            
                                                                                                                {
                                                                                                                    v27 = new Object[1];
                                                                                                                    v27[0] = var48_25;
                                                                                                                    this.J.a(v27);
                                                                                                                }
                                                                                                                if (this.ag == null || this.ah == null) {
                                                                                                                    
                                                                                                                    v28 = this.ag == null ? "missing" : "ok";
                                                                                                                
                                                                                                                    
                                                                                                                    v30 = this.ah == null ? "missing" : "ok";
                                                                                                                
                                                                                                                    
                                                                                                                    v32 = new Object[2];
                                                                                                                    v32[1] = "no target this tick (target=" + v28 + ", rotation=" + v30 + ")";
                                                                                                                    v32[0] = var54_28;
                                                                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)2266690931192634105L, (long)var2_2);
                                                                                                                    v33 = this.J;
                                                                                                                
                                                                                                                    {
                                                                                                                        v36 = new Object[1];
                                                                                                                        v36[0] = var12_7;
                                                                                                                        if (v33.e(v36) != false) return;
                                                                                                                    }
                                                                                                                    v37 = new Object[1];
                                                                                                                    v37[0] = var42_22;
                                                                                                                    this.J.c(v37);
                                                                                                                    return;
                                                                                                                }
                                                                                                                v38 = new Object[1];
                                                                                                                v38[0] = var52_27;
                                                                                                                var59_31 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)2060954017187161309L, (long)var2_2);
                                                                                                                
                                                                                                                v39 = var59_31;
                                                                                                                v40 = this.D;
                                                                                                            
                                                                                                                {
                                                                                                                    if (v39 == v40) break block266;
                                                                                                                }
                                                                                                                v43 = new Object[2];
                                                                                                                v43[1] = var50_26;
                                                                                                                v43[0] = "block slot resolved to " + (int)var59_31 + " (currently held: " + Scaffold.l.player.getInventory().getSelectedSlot() + ")";
                                                                                                                ZkmStringPool.a("r", (Object)v43, (long)2126615279319061852L, (long)var2_2);
                                                                                                                this.D = (int)var59_31;
                                                                                                            }
                                                                                                            
                                                                                                            
                                                                                                            if (var59_31 != -1) break block267;
                                                                                                        
                                                                                                        
                                                                                                            {
                                                                                                                v48 = new Object[2];
                                                                                                                v48[1] = "no valid block in inventory (filter rejects everything or inventory empty)";
                                                                                                                v48[0] = var54_28;
                                                                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v48, (long)2266690931192634105L, (long)var2_2);
                                                                                                                v49 = new Object[1];
                                                                                                                v49[0] = var12_7;
                                                                                                                if (this.J.e(v49)) break block268;
                                                                                                            }
                                                                                                            v50 = new Object[1];
                                                                                                            v50[0] = var42_22;
                                                                                                            this.J.c(v50);
                                                                                                        }
                                                                                                        this.af = null;
                                                                                                        this.ag = null;
                                                                                                        this.ad.a(new Object[0]);
                                                                                                        return;
                                                                                                    }
                                                                                                    
                                                                                                    v51 = Scaffold.l.player.getInventory().getSelectedSlot();
                                                                                                    v52 = var59_31;
                                                                                                
                                                                                                    
                                                                                                    if (v51 == v52) break block269;
                                                                                                
                                                                                                    {
                                                                                                        v56 = new Object[2];
                                                                                                        v56[1] = "waiting for hotbar to switch (held slot " + Scaffold.l.player.getInventory().getSelectedSlot() + ", need slot " + (int)var59_31 + ")";
                                                                                                        v56[0] = var54_28;
                                                                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v56, (long)2266690931192634105L, (long)var2_2);
                                                                                                        v57 = this;
                                                                                                    }
                                                                                                    v58 = new Object[1];
                                                                                                    v58[0] = var12_7;
                                                                                                    
                                                                                                    if (!v57.J.e(v58)) {
                                                                                                        v59 = new Object[1];
                                                                                                        v59[0] = var42_22;
                                                                                                        this.J.c(v59);
                                                                                                    }
                                                                                                
                                                                                                    this.af = null;
                                                                                                    this.ag = null;
                                                                                                    this.ad.a(new Object[0]);
                                                                                                    return;
                                                                                                }
                                                                                                
                                                                                                v61 = GhostRotations.x;
                                                                                            
                                                                                                {
                                                                                                    var60_33 = v61.O == null ? new ClientComponent11((Entity)Scaffold.l.player) : GhostRotations.x.O;
                                                                                                }
                                                                                                v64 = new Object[1];
                                                                                                v64[0] = var44_23;
                                                                                                v65 = new Object[4];
                                                                                                v65[3] = true;
                                                                                                v65[2] = var60_33;
                                                                                                v65[1] = var38_20;
                                                                                                v65[0] = (double)ZkmStringPool.a("r", (Object)v64, (long)2143044824749010429L, (long)var2_2);
                                                                                                var61_35 = ClientComponent151.b(v65);
                                                                                                v66 = new Object[3];
                                                                                                v66[2] = var20_11;
                                                                                                v66[1] = var61_35;
                                                                                                v66[0] = this.ag;
                                                                                                var62_37 = ClientComponent36.a(v66);
                                                                                                
                                                                                                if (this.E == null) break block270;
                                                                                            
                                                                                                {
                                                                                                    if (var62_37 == this.E) break block271;
                                                                                                }
                                                                                            }
                                                                                            if (!var62_37) ** GOTO lbl-1000
                                                                                            v73 = new Object[2];
                                                                                            v73[1] = var50_26;
                                                                                            v73[0] = "crosshair is now on the target (pos=" + String.valueOf(this.ag.getBlockPos()) + " side=" + String.valueOf(this.ag.getDirection()) + ")";
                                                                                            ZkmStringPool.a("r", (Object)v73, (long)2126615279319061852L, (long)var2_2);
                                                                                            break block290;
lbl-1000:
                                                                                            // 1 sources

                                                                                            {
                                                                                                if (var61_35 == null) break block272;
                                                                                            }
                                                                                            
                                                                                            if (var61_35.getType() == HitResult.Type.MISS) {
                                                                                            }
                                                                                            ** GOTO lbl329
                                                                                        
                                                                                        }
                                                                                        var63_38 = "looking at nothing in reach";
                                                                                        
                                                                                        break block273;
lbl329:
                                                                                        // 1 sources

                                                                                        v75 = var61_35;
                                                                                    
                                                                                        var63_38 = "looking at pos=" + String.valueOf(v75.getBlockPos()) + " side=" + String.valueOf(var61_35.getDirection());
                                                                                    }
                                                                                    var65_40 = var60_33.b(new Object[0]);
                                                                                    var66_41 = var60_33.a(new Object[0]);
                                                                                    var67_42 = var63_38;
                                                                                    var68_43 = String.valueOf(this.ag.getDirection());
                                                                                    var69_44 = String.valueOf(this.ag.getBlockPos());
                                                                                    v77 = new Object[2];
                                                                                    v77[1] = var50_26;
                                                                                    v77[0] = "crosshair NOT on target yet (want pos=" + var69_44 + " side=" + var68_43 + ", actually " + var67_42 + ", current yaw/pitch=" + var66_41 + "/" + var65_40 + ")";
                                                                                    ZkmStringPool.a("r", (Object)v77, (long)2126615279319061852L, (long)var2_2);
                                                                                }
                                                                                this.E = var62_37;
                                                                            }
                                                                            
                                                                            if (var62_37) {
                                                                            }
                                                                            ** GOTO lbl-1000
                                                                        
                                                                            v79 = new Object[2];
                                                                            v79[1] = null;
                                                                            v79[0] = var54_28;
                                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v79, (long)2266690931192634105L, (long)var2_2);
                                                                            v80 = new Object[2];
                                                                            v80[1] = this.J.j.d(new Object[0]) * 50.0;
                                                                            v80[0] = var18_10;
                                                                            var63_39 = this.ad.a(v80);
                                                                            v81 = new Object[2];
                                                                            v81[1] = var10_6;
                                                                            v81[0] = this.ag;
                                                                            var64_45 = this.J.c(v81);
                                                                            
                                                                            v82 = this;
                                                                        
                                                                            {
                                                                                if (v82.F == null) break block274;
                                                                                if (var64_45 == this.F) break block275;
                                                                            }
                                                                        }
                                                                        v87 = new Object[1];
                                                                        v87[0] = var12_7;
                                                                        v88 = new Object[2];
                                                                        v88[1] = var50_26;
                                                                        v88[0] = "sneak gate (chest/etc) ready=" + var64_45 + ", currently releasing sneak=" + this.J.e(v87);
                                                                        ZkmStringPool.a("r", (Object)v88, (long)2126615279319061852L, (long)var2_2);
                                                                        this.F = var64_45;
                                                                    }
                                                                    
                                                                    
                                                                    if (!var63_39) ** GOTO lbl436
                                                                
                                                                
                                                                    {
                                                                        if (!var64_45) ** GOTO lbl436
                                                                    }
                                                                    var70_46 = this.J.j.d(new Object[0]);
                                                                    var72_47 = var59_31;
                                                                    var73_48 = String.valueOf(this.ag.getDirection());
                                                                    var74_49 = String.valueOf(this.ag.getBlockPos());
                                                                    
                                                                    v92 = new Object[2];
                                                                    v92[1] = var50_26;
                                                                    v92[0] = "PLACING at pos=" + var74_49 + " side=" + var73_48 + " slot=" + (int)var72_47 + " (PlaceDelay was " + var70_46 + " ticks)";
                                                                    ZkmStringPool.a("r", (Object)v92, (long)2126615279319061852L, (long)var2_2);
                                                                    ((KeyBindingAccessor)Scaffold.l.options.keyUse).setClickCount(1);
                                                                    v93 = new Object[1];
                                                                    v93[0] = var14_8;
                                                                    this.J.b(v93);
                                                                    this.ad.a(new Object[0]);
                                                                    this.J.j.e(new Object[0]);
                                                                    v94 = new Object[2];
                                                                    v94[1] = this.ag;
                                                                    v94[0] = var34_18;
                                                                    this.I.a(v94);
                                                                    break block276;
lbl436:
                                                                    // 2 sources

                                                                    v95 = var63_39;
                                                                
                                                                    
                                                                    if (!v95) {
                                                                        v97 = new Object[2];
                                                                        v97[1] = "waiting on PlaceDelay setting (" + this.J.j.d(new Object[0]) * 50.0 + "ms remaining between places)";
                                                                        v97[0] = var54_28;
                                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v97, (long)2266690931192634105L, (long)var2_2);
                                                                    }
                                                                
                                                                }
                                                                
                                                                break block277;
                                                            
lbl-1000:
                                                                // 1 sources

                                                                {
                                                                    v101 = new Object[2];
                                                                    v101[1] = "crosshair not on target, place-delay reset until rotation aligns";
                                                                    v101[0] = var54_28;
                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v101, (long)2266690931192634105L, (long)var2_2);
                                                                    v102 = this;
                                                                }
                                                                v103 = new Object[1];
                                                                v103[0] = var12_7;
                                                                
                                                                if (!v102.J.e(v103)) {
                                                                    v104 = new Object[1];
                                                                    v104[0] = var42_22;
                                                                    this.J.c(v104);
                                                                }
                                                            
                                                                this.ad.a(new Object[0]);
                                                            }
                                                            this.af = null;
                                                            this.ag = null;
                                                            return;
                                                        }
                                                        
                                                        
                                                        if (this.af == null) return;
                                                    
                                                        v107 = this;
                                                    
                                                        v109 = new Object[1];
                                                        v109[0] = var52_27;
                                                        var59_32 = ZkmStringPool.a("\u00fd", (Object)v107, (Object)v109, (long)2060954017187161309L, (long)var2_2);
                                                        
                                                        if (var59_32 == -1) {
                                                            return;
                                                        }
                                                    
                                                        
                                                        v111 = this;
                                                    
                                                        {
                                                            if (v111.R.a() == FastStrictMode.Off) break block278;
                                                            if (this.R.a() == FastStrictMode.Strict) break block278;
                                                        }
                                                        if (!Scaffold.l.options.keyJump.isDown() || Scaffold.l.player.zza != 0.0f || Scaffold.l.player.xxa != 0.0f || Scaffold.l.player.hasEffect(MobEffects.JUMP_BOOST)) ** GOTO lbl-1000
                                                        if (!this.aa && this.S.a().booleanValue()) {
                                                            this.aa = true;
                                                            var60_34 = BlockPos.containing((double)Scaffold.l.player.getX(), (double)Scaffold.l.player.getY(), (double)Scaffold.l.player.getZ());
                                                            Scaffold.l.player.setPos((double)var60_34.getX() + 0.5, (double)var60_34.getY(), (double)var60_34.getZ() + 0.5);
                                                        }
                                                        
                                                        v127 = this.S.a();
                                                    
                                                        
                                                        if (!v127) break block279;
                                                    
                                                        {
                                                            if (this.aa) break block279;
                                                            return;
                                                        }
                                                    }
                                                    
                                                    
                                                    if (this.R.a() != FastStrictMode.Fast) break block280;
                                                
                                                
                                                    {
                                                        v135 = this;
                                                        v136 = 25;
                                                        v137 = Scaffold.l.player.tickCount % 10 == 0 ? 1.0 : 1.5781999826431274;
                                                    }
                                                    v138 = new Object[4];
                                                    v138[3] = var16_9;
                                                    v138[2] = v137;
                                                    v138[1] = v136;
                                                    v138[0] = v135;
                                                    ModuleHelper5.a(v138);
                                                }
                                                Scaffold.l.player.setDeltaMovement(0.0, 0.41999998688697815, 0.0);
                                                
                                                
                                                v139 = new Object[2];
                                                v139[1] = 1500.0;
                                                v139[0] = var18_10;
                                                if (!this.ab.a(v139)) ** GOTO lbl658
                                            
                                                v141 = new Object[2];
                                                v141[1] = this;
                                                v141[0] = var6_4;
                                                ModuleHelper5.b(v141);
                                                this.ab.a(new Object[0]);
                                                Scaffold.l.player.setDeltaMovement(0.0, -0.28, 0.0);
                                            
lbl-1000:
                                                // 1 sources

                                                {
                                                    v145 = new Object[2];
                                                    v145[1] = this;
                                                    v145[0] = var6_4;
                                                    ModuleHelper5.b(v145);
                                                    this.ab.a(new Object[0]);
                                                    v146 = this.aa;
                                                }
                                                
                                                if (!v146) break block281;
                                            
                                                {
                                                    ** if (!this.S.a().booleanValue()) goto lbl-1000
                                                }
lbl-1000:
                                                // 1 sources

                                                {
                                                    this.aa = false;
                                                }
lbl-1000:
                                                // 2 sources

                                                {
                                                    break block281;
                                                }
                                            }
                                            v151 = new Object[2];
                                            v151[1] = this;
                                            v151[0] = var6_4;
                                            ModuleHelper5.b(v151);
                                        }
                                        ((ClientPlayerInteractionManagerAccessor)Scaffold.l.gameMode).callEnsureHasSentCarriedItem();
                                        
                                        v152 = this.K;
                                        v153 = new Object[1];
                                        v153[0] = var26_14;
                                        v154 = this.J.a(v153);
                                        v155 = var59_32;
                                        v156 = this.J.v.a();
                                    
                                        {
                                            if (!v156) break block282;
                                        }
                                        
                                        if (!this.J.v.e(new Object[0])) break block282;
                                    
                                        v160 = true;
                                        break block291;
                                    }
                                    v160 = false;
                                }
                                
                                v161 = new Object[4];
                                v161[3] = v160;
                                v161[2] = (int)v155;
                                v161[1] = var30_16;
                                v161[0] = v154;
                                v162 = v152.b(v161);
                            
                                {
                                    if (v162) break block283;
                                }
                                this.af = null;
                                return;
                            }
                            
                            
                            if (!Scaffold.l.level.getBlockState(this.af.getBlockPos()).isAir()) ** GOTO lbl730
                        
                        
                            {
                                v169 = this.af;
                                v170 = var59_32 == -2;
                            }
                            
                            v171 = new Object[3];
                            v171[2] = var46_24;
                            v171[1] = v170;
                            v171[0] = v169;
                            ZkmStringPool.a("r", (Object)v171, (long)2069914245274277376L, (long)var2_2);
                            ClientComponent131.a.put(this.af.getBlockPos(), System.currentTimeMillis());
                            break block284;
lbl730:
                            // 1 sources

                            v172 = true;
                        
                            
                            BooleanState4.m = v172;
                            v174 = var1_1;
                            v175 = this;
                            v176 = VanillaPacketMode.Vanilla;
                            v177 = this.af;
                            if (var59_32 < 0) break block285;
                            v178 = InteractionHand.MAIN_HAND;
                            break block286;
                        
                        }
                        v178 = InteractionHand.OFF_HAND;
                    }
                    v180 = new Object[5];
                    v180[4] = v178;
                    v180[3] = var56_29;
                    v180[2] = v177;
                    v180[1] = v176;
                    v180[0] = v175;
                    v174.d(v180);
                    BooleanState4.m = false;
                }
                v181 = new Object[1];
                v181[0] = var40_21;
                this.K.a(v181);
                var60_34 = this.af.getBlockPos();
                var61_36 = Scaffold.l.level.getBlockState(var60_34).isAir();
                if (!var61_36) {
                    var60_34 = var60_34.relative(this.af.getDirection());
                }
                
                v182 = new Object[1];
                v182[0] = var24_13;
                if (this.J.a(v182) != NCPGrimMode2.Grim) break block287;
            
                {
                    if (Scaffold.l.level.getBlockState(this.af.getBlockPos()).isAir()) break block288;
                }
            }
            v185 = new Object[2];
            v185[1] = var22_12;
            v185[0] = var60_34;
            ClientComponent36.a(v185);
        }
        v186 = new Object[2];
        v186[1] = var60_34;
        v186[0] = var8_5;
        this.I.b(v186);
        this.af = null;
        this.Z.a(new Object[0]);
        this.ae = this.J.b(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState17 moduleState17) {
        boolean bl;
        long l;
        long l2;
        block14: {
            CallSite callSite;
            long l3;
            block13: {
                long l4 = l2 = bb ^ 0x1B88C5263B17L;
                l3 = l4 ^ 0x52559708A191L;
                l = l4 ^ 0x359FC37F5AD5L;
                callSite = ZkmStringPool.a("r", (long)-3019238002286422986L, (long)l2);
                
                if (this.J.b.a() != NCPGrimMode2.NCP) {
                    return;
                }
            
                
                bl = Scaffold.l.player.isFallFlying();
                if (callSite == null) break block13;
                if (bl) {
                    return;
                }
            
                bl = this.T.a();
            }
            
            if (callSite == null) break block14;
        
            {
                if (!bl) return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            bl = this.W.a(new Object[0]).d(objectArray);
        }
        
        if (bl) return;
        Object[] objectArray = new Object[2];
        objectArray[1] = moduleState17.e;
        objectArray[0] = l;
        moduleState17.e = ClientComponent90.a(objectArray);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=375)
    public void a(BooleanState2 var1_1) {
        block47: {
            block46: {
                block48: {
                    v0 = var2_2 = Scaffold.bb ^ 62003133995213L;
                    var4_3 = v0 ^ 112667982901218L;
                    var6_4 = v0 ^ 28046871140349L;
                    var8_5 = v0 ^ 128903758808765L;
                    var10_6 = v0 ^ 28484312897448L;
                    var12_7 = v0 ^ 64027728771422L;
                    v1 = v0 ^ 125611318209478L;
                    var14_8 = (int)(v1 >>> 32);
                    var15_9 = v1 << 32 >>> 32;
                    var17_10 = ZkmStringPool.a("r", (long)3874117007372417004L, (long)var2_2);
                    
                    v2 = this.J.a();
                
                    if (!v2 && this.J.d.a() != MouseMode.Mouse && !var1_1.a(new Object[0])) break block48;
                    
                    
                    if (Scaffold.y == false) return;
                
                
                    {
                        v10 = this.J.a();
                    }
                    
                    if (v10) {
                        v11 = new Object[1];
                        v11[0] = var4_3;
                        v12 = new Object[2];
                        v12[1] = "AntiCheat mode is " + String.valueOf((Object)this.J.a(v11)) + ", not Ghost (normal rotation path)";
                        v12[0] = var10_6;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)3918252934453007547L, (long)var2_2);
                        return;
                    }
                
                    {
                        v16 = this.J;
                    }
                    
                    if (v16.d.a() == MouseMode.Mouse) {
                        v17 = this;
                    }
                    ** GOTO lbl-1000
                
                    
                    v19 = new Object[2];
                    v19[1] = "GhostRotate setting is Mouse (rotation handled by mouse path)";
                    v19[0] = var10_6;
                    ZkmStringPool.a("\u00fd", (Object)v17, (Object)v19, (long)3918252934453007547L, (long)var2_2);
                    return;
                
lbl-1000:
                    // 1 sources

                    {
                        if (var1_1.a(new Object[0]) == false) return;
                    }
                    v22 = new Object[2];
                    v22[1] = "another module already claimed rotation this tick";
                    v22[0] = var10_6;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v22, (long)3918252934453007547L, (long)var2_2);
                    return;
                }
                
                
                if (!Scaffold.l.player.isFallFlying()) break block46;
            
                v24 = new Object[2];
                v24[1] = "you are gliding (elytra), rotation suppressed";
                v24[0] = var10_6;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)3918252934453007547L, (long)var2_2);
                return;
            
            }
            v26 = new Object[1];
            v26[0] = var12_7;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v26, (long)3978775197703237421L, (long)var2_2);
            
            v27 = this;
        
            {
                if (v27.ah != null) break block47;
            }
            v30 = new Object[2];
            v30[1] = "no rotation produced (no target available)";
            v30[0] = var10_6;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v30, (long)3918252934453007547L, (long)var2_2);
            return;
        }
        
        v31 = new Object[2];
        v31[1] = null;
        v31[0] = var10_6;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v31, (long)3918252934453007547L, (long)var2_2);
        v32 = this;
    
        if (v32.ag != null) {
            var18_11 /* !! */  = new AABB(this.ag.getBlockPos());
            v34 = new Object[3];
            v34[2] = var8_5;
            v34[1] = this.ag.getDirection();
            v34[0] = var18_11 /* !! */ ;
            var18_11 /* !! */  = ZkmStringPool.a("r", (Object)v34, (long)3812363145511304004L, (long)var2_2);
            v35 = new Object[2];
            v35[1] = var18_11 /* !! */ ;
            v35[0] = Scaffold.l.player.getEyePosition();
            var19_12 = VectorHelper8.a(v35);
            v36 = new Object[2];
            v36[1] = var6_4;
            v36[0] = var19_12;
            var20_13 = ClientComponent102.a(v36)[0];
            this.ai = this.ah = new ClientComponent11(var20_13, this.ah.b(new Object[0]) + 0.1f);
        }
        v37 = new Object[3];
        v37[2] = var15_9;
        v37[1] = var14_8;
        v37[0] = (Function<ClientComponent11, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$onGhostRotate$0(dev.boze.client.gui.components.ClientComponent11 ), (Ldev/boze/client/gui/components/ClientComponent11;)Ljava/lang/Boolean;)((Scaffold)this);
        var1_1.a(new Object[]{this.ah.c(v37)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=375)
    public void a(ModuleState4 moduleState4) {
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        block75: {
            ClientComponent11 clientComponent11;
            long l8;
            block74: {
                boolean bl;
                long l9;
                block73: {
                    block72: {
                        boolean bl2;
                        Screen screen;
                        boolean bl3;
                        boolean bl4;
                        long l10 = l7 = bb ^ 0x424CECFD0C28L;
                        l9 = l10 ^ 0x1C505922FB07L;
                        long l11 = l10 ^ 0x7A19E3BC2A0FL;
                        l6 = l10 ^ 0x780DE15514CL;
                        l5 = l10 ^ 0x77117BF3E3D0L;
                        l4 = l10 ^ 0x63C0D361C34DL;
                        l3 = l10 ^ 0x447E8A02F77CL;
                        l8 = l10 ^ 0x4013483CADBBL;
                        l2 = l10 ^ 0x7EFEE8A10058L;
                        l = l10 ^ 0x4771D651B184L;
                        CallSite callSite = ZkmStringPool.a("r", (long)-2222848793190030583L, (long)l7);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l11;
                        bl4 = ClientComponent80.a(objectArray);
                    
                        {
                            if (!bl4) return;
                        }
                        
                        if (moduleState4.a(new Object[0])) {
                            return;
                        }
                    
                        
                        bl3 = Scaffold.l.player.isFallFlying();
                    
                        
                        if (bl3) {
                            Object[] objectArray = new Object[2];
                            objectArray[1] = "you are gliding (elytra), mouse rotation suppressed";
                            objectArray[0] = l4;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2124269244872933282L, (long)l7);
                            return;
                        }
                    
                        
                        screen = Scaffold.l.gui.screen();
                    
                        {
                            if (screen == null) break block72;
                        }
                        
                        bl2 = Scaffold.l.gui.screen() instanceof ClickGuiScreen;
                    
                        {
                            if (bl2) break block72;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = "a screen is open (" + Scaffold.l.gui.screen().getClass().getSimpleName() + "), mouse rotation suppressed";
                        objectArray[0] = l4;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2124269244872933282L, (long)l7);
                        return;
                    }
                    
                    
                    if (this.J.a()) break block73;
                
                
                    {
                        if (this.J.d.a() != MouseMode.Normal) break block74;
                    }
                }
                
                
                if (!y) return;
            
            
                {
                    bl = this.J.a();
                }
                
                if (bl) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l9;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = "AntiCheat mode is " + String.valueOf((Object)this.J.a(objectArray)) + ", not Ghost (normal rotation path)";
                    objectArray2[0] = l4;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2124269244872933282L, (long)l7);
                    return;
                }
            
                Object[] objectArray = new Object[2];
                objectArray[1] = "GhostRotate setting is Normal (rotation handled by ghost-rotate path)";
                objectArray[0] = l4;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2124269244872933282L, (long)l7);
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l8;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2030550728488535096L, (long)l7);
            
            clientComponent11 = this.ah;
        
            {
                if (clientComponent11 != null) break block75;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = "no rotation produced (no target available)";
            objectArray3[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-2124269244872933282L, (long)l7);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = null;
        objectArray[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2124269244872933282L, (long)l7);
        ClientComponent11 clientComponent11 = new ClientComponent11((Entity)Scaffold.l.player);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        ClientComponent11 clientComponent112 = this.ah.b(objectArray4);
        ClientComponent11 clientComponent113 = clientComponent112.h(new Object[]{clientComponent11});
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = clientComponent113;
        objectArray5[0] = l5;
        Pair[] pairArray = ClientComponent11.a(objectArray5);
        Pair pair = pairArray[0];
        Pair[] pairArray2 = pairArray;
        int n = pairArray2.length;
        int n2 = 0;
        while (true) {
            block76: {
                BlockHitResult blockHitResult;
                Pair pair2;
                block77: {
                    BlockHitResult blockHitResult2;
                    if (n2 >= n) {
                        moduleState4.e += ((Double)pair.getSecond()).doubleValue();
                        moduleState4.b(new Object[]{true});
                        return;
                    }
                    pair2 = pairArray2[n2];
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l3;
                    Object[] objectArray7 = new Object[3];
                    objectArray7[2] = pair2;
                    objectArray7[1] = clientComponent11;
                    objectArray7[0] = l;
                    Object[] objectArray8 = new Object[4];
                    objectArray8[3] = true;
                    objectArray8[2] = ClientComponent11.l(objectArray7);
                    objectArray8[1] = l2;
                    objectArray8[0] = (double)ZkmStringPool.a("r", (Object)objectArray6, (long)-2114475040057355545L, (long)l7);
                    blockHitResult = ClientComponent151.b(objectArray8);
                    
                    
                    blockHitResult2 = blockHitResult;
                
                
                    {
                        if (blockHitResult2.getType() == HitResult.Type.MISS) break block76;
                    }
                    
                    
                    if (this.ag == null) break block77;
                
                
                    {
                        if (blockHitResult.getBlockPos() != this.ag.getBlockPos()) break block76;
                    }
                }
                
                if (this.ag == null) break block76;
            
                if (blockHitResult.getDirection() == this.ag.getDirection()) {
                    pair = pair2;
                }
            }
            ++n2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        block158: {
            block155: {
                block156: {
                    block157: {
                        block149: {
                            block152: {
                                block154: {
                                    block153: {
                                        block150: {
                                            block148: {
                                                block147: {
                                                    block146: {
                                                        block145: {
                                                            block144: {
                                                                var2_2 = (Long)var1_1[0];
                                                                v0 = var2_2 = Scaffold.bb ^ var2_2;
                                                                var4_3 = v0 ^ 49417485227068L;
                                                                var6_4 = v0 ^ 58632210775454L;
                                                                var8_5 = v0 ^ 99653953344975L;
                                                                var10_6 = v0 ^ 112787560231532L;
                                                                var12_7 = v0 ^ 109169679319731L;
                                                                var14_8 = v0 ^ 73178671288669L;
                                                                var16_9 = v0 ^ 8000155048770L;
                                                                var18_10 = v0 ^ 66774855531583L;
                                                                var20_11 = ZkmStringPool.a("r", (long)727019140296689721L, (long)var2_2);
                                                                
                                                                v1 = this.J.b();
                                                            
                                                                {
                                                                    if (!v1) break block144;
                                                                    v6 = new Object[2];
                                                                    v6[1] = this.P.a(new Object[0]) * 50.0;
                                                                    v6[0] = var16_9;
                                                                    ** if (this.Z.a((Object[])v6)) goto lbl42
                                                                }
lbl-1000:
                                                                // 1 sources

                                                                {
                                                                    v7 = new Object[2];
                                                                    v7[1] = var10_6;
                                                                    v7[0] = "waiting on Delay setting (" + this.P.a(new Object[0]) + " ticks between placements)";
                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)715068584062192678L, (long)var2_2);
                                                                    return false;
                                                                }
                                                            }
                                                            v8 = new Object[1];
                                                            v8[0] = var4_3;
                                                            
                                                            
                                                            if (ZkmStringPool.a("r", (Object)v8, (long)684792642025968338L, (long)var2_2) == false) break block145;
                                                        
                                                            v10 = new Object[2];
                                                            v10[1] = var10_6;
                                                            v10[0] = "AntiCheat module rotation limit reached for this tick";
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)715068584062192678L, (long)var2_2);
                                                            return false;
                                                        
                                                        }
                                                        v12 = new Object[1];
                                                        v12[0] = var6_4;
                                                        
                                                        if (this.W.a(new Object[0]).d(v12)) {
                                                        }
                                                        ** GOTO lbl73
                                                    
                                                        var21_12 = 2;
                                                        
                                                        break block146;
lbl73:
                                                        // 1 sources

                                                        v14 = 1;
                                                    
                                                        var21_12 = v14;
                                                    }
                                                    
                                                    v16 = Scaffold.l.player.onGround();
                                                
                                                    {
                                                        var22_13 = v16 != false ? Mth.ceil((double)Scaffold.l.player.getY()) - 1 : Mth.floor((double)Scaffold.l.player.getY()) - 1;
                                                    }
                                                    
                                                    v19 = this;
                                                
                                                    {
                                                        if (!v19.V.a().booleanValue()) break block147;
                                                        v26 = new Object[1];
                                                        v26[0] = var12_7;
                                                        v27 = ClientComponent94.m(v26);
                                                    }
                                                    if (!v27 && Scaffold.l.options.keyJump.isDown()) ** GOTO lbl128
                                                    
                                                    
                                                    if (Scaffold.l.player.verticalCollision) ** GOTO lbl128
                                                
                                                
                                                    {
                                                        v31 = Scaffold.l.player.onGround();
                                                    }
                                                    
                                                    if (!v31) ** GOTO lbl137
lbl128:
                                                    // 3 sources

                                                    this.Y = var22_13;
                                                
                                                }
                                                this.Y = var22_13;
lbl137:
                                                // 3 sources

                                                this.af = null;
                                                var23_14 = Scaffold.l.player.getX();
                                                var25_15 = Scaffold.l.player.getZ();
                                                var27_16 = Scaffold.l.player.input.getMoveVector().y;
                                                var29_17 = Scaffold.l.player.input.getMoveVector().x;
                                                var31_18 = Scaffold.l.player.getYRot();
                                                var32_19 = null;
                                                var33_20 /* !! */  = null;
                                                
                                                v34 = this.V.a();
                                            
                                                {
                                                    var34_21 = (v34 != false ? this.Y : var22_13) - (var21_12 - 1);
                                                }
                                                var35_22 = BlockPos.containing((double)Scaffold.l.player.getX(), (double)var34_21, (double)Scaffold.l.player.getZ());
                                                v37 = new Object[4];
                                                v37[3] = NotCrystalsAllMode.All;
                                                v37[2] = var35_22;
                                                v37[1] = null;
                                                v37[0] = var14_8;
                                                var36_23 = ClientComponent131.a(v37);
                                                
                                                if (!var36_23) break block148;
                                            
                                                var33_20 /* !! */  = var35_22;
                                                v39 = new Object[3];
                                                v39[2] = var33_20 /* !! */ ;
                                                v39[1] = null;
                                                v39[0] = var8_5;
                                                var32_19 = (BlockHitResult)this.J.a(v39);
                                                
                                                v40 = var32_19;
                                            
                                                {
                                                    ** if (v40 != null) goto lbl-1000
                                                }
lbl-1000:
                                                // 1 sources

                                                {
                                                    v43 = new Object[2];
                                                    v43[1] = var10_6;
                                                    v43[0] = "no valid face to click for target " + String.valueOf(var35_22) + " (no neighbor in reach / strict direction blocked)";
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v43, (long)715068584062192678L, (long)var2_2);
                                                    return false;
                                                }
lbl-1000:
                                                // 1 sources

                                                {
                                                    break block149;
                                                }
                                            }
                                            
                                            
                                            if (Scaffold.l.player.horizontalCollision) break block150;
                                        
                                            cfr_temp_0 = this.Q.a(new Object[0]) - 0.0;
                                            v45 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                        
                                            
                                            
                                            if (v45 <= 0) break block150;
                                        
                                        
                                            {
                                                v50 = this.J.a();
                                            }
                                            if (v50) {
                                                block151: {
                                                    v51 = new Object[7];
                                                    v51[6] = Float.valueOf(var31_18);
                                                    v51[5] = var29_17;
                                                    v51[4] = var27_16;
                                                    v51[3] = var18_10;
                                                    v51[2] = var25_15;
                                                    v51[1] = (double)var34_21;
                                                    v51[0] = var23_14;
                                                    var33_20 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v51, (long)672150035864927123L, (long)var2_2);
                                                    
                                                    if (var33_20 /* !! */  == null) break block151;
                                                
                                                    v53 = new Object[3];
                                                    v53[2] = var33_20 /* !! */ ;
                                                    v53[1] = null;
                                                    v53[0] = var8_5;
                                                    var32_19 = (BlockHitResult)this.J.a(v53);
                                                    
                                                    v54 = var32_19;
                                                
                                                    {
                                                        ** if (v54 != null) goto lbl-1000
                                                    }
lbl-1000:
                                                    // 1 sources

                                                    {
                                                        v57 = new Object[2];
                                                        v57[1] = var10_6;
                                                        v57[0] = "no valid face for expanded target " + String.valueOf(var33_20 /* !! */ );
                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v57, (long)715068584062192678L, (long)var2_2);
                                                        return false;
                                                    }
lbl-1000:
                                                    // 1 sources

                                                    {
                                                        break block149;
                                                    }
                                                }
                                                var38_24 = var29_17;
                                                var40_25 = var27_16;
                                                v58 = new Object[2];
                                                v58[1] = var10_6;
                                                v58[0] = "Expand could not find a target (forward=" + var40_25 + ", strafe=" + var38_24 + ")";
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v58, (long)715068584062192678L, (long)var2_2);
                                                return false;
                                            }
                                        }
                                        var37_26 = "spot under you is occupied";
                                        
                                        v59 = var36_23;
                                    
                                        {
                                            if (v59) break block152;
                                            if (!Scaffold.l.player.horizontalCollision) break block153;
                                        }
                                        var37_26 = (String)var37_26 + " + walking into a wall (Expand disabled while colliding)";
                                    }
                                    
                                    if (!(this.Q.a(new Object[0]) <= 0.0)) break block154;
                                
                                    var37_26 = (String)var37_26 + " + Expand setting is 0";
                                }
                                
                                if (this.J.a()) break block152;
                            
                                var37_26 = (String)var37_26 + " + Ghost mode has no Expand";
                            }
                            v65 = new Object[2];
                            v65[1] = var10_6;
                            v65[0] = (String)var37_26 + " at " + String.valueOf(var35_22) + " (currently: " + Scaffold.l.level.getBlockState(var35_22).getBlock().toString() + ")";
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v65, (long)715068584062192678L, (long)var2_2);
                            return false;
                        }
                        
                        
                        if (var32_19 == null) break block155;
                    
                    
                        {
                            if (var33_20 /* !! */  == null) break block155;
                            v71 = Scaffold.l.level.getBlockState(var33_20 /* !! */ ).canBeReplaced();
                        }
                        if (!v71) break block155;
                        
                        
                        if (!this.N.a().booleanValue()) break block156;
                    
                    
                        {
                            if (Math.floor(Scaffold.l.player.getEyePosition().x) != (double)var33_20 /* !! */ .getX()) break block157;
                        }
                        if (Math.floor(Scaffold.l.player.getEyePosition().z) == (double)var33_20 /* !! */ .getZ()) break block156;
                    }
                    v78 = new Object[2];
                    v78[1] = var10_6;
                    v78[0] = "Strict setting on, but you are not standing over target " + String.valueOf(var33_20 /* !! */ ) + " (eye=" + String.valueOf(Scaffold.l.player.getEyePosition()) + ")";
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v78, (long)715068584062192678L, (long)var2_2);
                    return false;
                }
                this.af = var32_19;
                v79 = new Object[2];
                v79[1] = var10_6;
                v79[0] = null;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v79, (long)715068584062192678L, (long)var2_2);
                return true;
            }
            
            if (var32_19 == null) {
                v80 = new Object[2];
                v80[1] = var10_6;
                v80[0] = "no usable click face after checking all directions";
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v80, (long)715068584062192678L, (long)var2_2);
                return false;
            }
        
            {
                if (var33_20 /* !! */  != null) break block158;
            }
            v85 = new Object[2];
            v85[1] = var10_6;
            v85[0] = "no target position found";
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v85, (long)715068584062192678L, (long)var2_2);
            return false;
        }
        v86 = new Object[2];
        v86[1] = var10_6;
        v86[0] = "target spot is not replaceable: " + String.valueOf(Scaffold.l.level.getBlockState(var33_20 /* !! */ ).getBlock());
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v86, (long)715068584062192678L, (long)var2_2);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block61: {
            block60: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = Scaffold.bb ^ var2_2;
                var4_3 = v0 ^ 139438646052491L;
                var6_4 = v0 ^ 19425859912478L;
                var8_5 = v0 ^ 127377135960168L;
                var10_6 = v0 ^ 32500946499574L;
                var12_7 = v0 ^ 103127438271649L;
                v1 = ZkmStringPool.a("r", (long)-6439304382315764595L, (long)var2_2);
                v2 = new Object[3];
                v2[2] = this.J.h;
                v2[1] = this.J.g;
                v2[0] = this.J.e;
                ClientComponent95.a.a(v2);
                var14_8 = v1;
                
                v3 = this;
            
                {
                    v10 = new Object[1];
                    v10[0] = var4_3;
                    if (ZkmStringPool.a("\u00fd", (Object)v3, (Object)v10, (long)-6597262349418404046L, (long)var2_2) != false) break block60;
                    v11 = this;
                }
                v12 = new Object[2];
                v12[1] = (double)(this.O.a(new Object[0]) * 50);
                v12[0] = var10_6;
                if (!v11.aj.a(v12)) ** GOTO lbl58
                if (this.ah != null) {
                    v13 = new Object[2];
                    v13[1] = var6_4;
                    v13[0] = "no target available, HoldRot expired, dropping rotation (no target = no place this tick)";
                    ZkmStringPool.a("r", (Object)v13, (long)-6549049070699369022L, (long)var2_2);
                }
                
                this.ah = null;
                return false;
lbl58:
                // 1 sources

                v14 = this;
            
                v14.ah = this.ai;
                return false;
            }
            
            v16 = this.af;
        
            {
                if (v16 != null) break block61;
                v23 = this;
            }
            v24 = new Object[2];
            v24[1] = (double)(this.O.a(new Object[0]) * 50);
            v24[0] = var10_6;
            if (!v23.aj.a(v24)) ** GOTO lbl103
            if (this.ah != null) {
                v25 = new Object[2];
                v25[1] = var6_4;
                v25[0] = "no target available, HoldRot expired, dropping rotation";
                ZkmStringPool.a("r", (Object)v25, (long)-6549049070699369022L, (long)var2_2);
            }
            
            this.ah = null;
            return false;
lbl103:
            // 1 sources

            v26 = this;
        
            v26.ah = this.ai;
            return false;
        }
        v28 = new Object[2];
        v28[1] = this.af.getBlockPos();
        v28[0] = var12_7;
        var15_9 = ZkmStringPool.a("r", (Object)v28, (long)-6362689992788067619L, (long)var2_2);
        var17_10 = this.af.getDirection().ordinal();
        
        v29 = this;
    
        if (v29.G == null || var15_9 != this.G.longValue() || this.H == null || var17_10 != this.H) {
            var20_11 = String.valueOf(this.af.getLocation());
            var21_12 = String.valueOf(this.af.getDirection());
            var22_13 = String.valueOf(this.af.getBlockPos());
            v35 = new Object[2];
            v35[1] = var6_4;
            v35[0] = "new target: pos=" + var22_13 + " side=" + var21_12 + " hit=" + var20_11;
            ZkmStringPool.a("r", (Object)v35, (long)-6549049070699369022L, (long)var2_2);
            this.G = (long)var15_9;
            this.H = var17_10;
        }
        
        this.ag = this.af;
        v36 = GhostRotations.x;
    
        {
            var18_14 = v36.O == null ? new ClientComponent11((Entity)Scaffold.l.player) : GhostRotations.x.O;
        }
        v39 = new Object[2];
        v39[1] = this.ag.getLocation();
        v39[0] = Scaffold.l.player.getEyePosition();
        var19_15 = VectorHelper.a(v39);
        v40 = new Object[3];
        v40[2] = this.J.f.a();
        v40[1] = var8_5;
        v40[0] = var19_15;
        this.ai = this.ah = var18_14.e(v40);
        this.aj.a(new Object[0]);
        return true;
    }

    private static long a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        BlockPos blockPos = (BlockPos)objectArray[1];
        return (long)(blockPos.getX() & 0) << 0 | (long)(blockPos.getY() & 0) << 0 | (long)(blockPos.getZ() & 0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block5: {
            long l;
            long l2;
            long l3;
            block6: {
                l3 = (Long)objectArray[0];
                long l4 = l3;
                l2 = l4 ^ 0xB8CD468E2C6L;
                l = l4 ^ 0x227D25C39D5BL;
                CallSite callSite = ZkmStringPool.a("r", (long)-511214563244721464L, (long)l3);
                
                if (callSite == null) break block5;
            
                {
                    if (Scaffold.l.level == null) break block6;
                }
                this.ab.a(new Object[0]);
                this.Y = Mth.ceil((double)Scaffold.l.player.getY()) - 1;
            }
            this.z = null;
            this.A = null;
            this.B = null;
            this.C = null;
            this.D = Integer.MIN_VALUE;
            this.E = null;
            this.F = null;
            this.G = null;
            this.H = null;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = "enabled (AntiCheat mode=" + String.valueOf((Object)this.J.a(objectArray2)) + ", GhostRotate=" + String.valueOf(this.J.d.a()) + ")";
            ZkmStringPool.a("r", (Object)objectArray3, (long)-335472790425177209L, (long)l3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block5: {
            long l;
            long l2;
            block6: {
                long l3 = l2 = bb ^ 0x10992ABFEBBFL;
                long l4 = l3 ^ 0x1F21F70CD984L;
                l = l3 ^ 0x67746ECB630DL;
                long l5 = l3 ^ 0x28CC25FECD98L;
                long l6 = l3 ^ 0x2203EF32C679L;
                long l7 = l3 ^ 0x65DB81FF0AB3L;
                Object[] objectArray = new Object[2];
                objectArray[1] = l7;
                objectArray[0] = this;
                ClientComponent124.a(objectArray);
                CallSite callSite = ZkmStringPool.a("r", (long)482316278120465566L, (long)l2);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = this;
                objectArray2[0] = l4;
                ModuleHelper5.b(objectArray2);
                CallSite callSite2 = callSite;
                
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l6;
                this.J.c(objectArray3);
                if (callSite2 == null) break block5;
            
                {
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l5;
                    if (!ClientComponent80.a(objectArray4)) break block6;
                }
                Scaffold.l.options.keyShift.setDown(false);
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = "disabled";
            ZkmStringPool.a("r", (Object)objectArray, (long)364347706655444433L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BlockPos a(Object[] var1_1) {
        var2_2 = (Double)var1_1[0];
        var4_3 = (Double)var1_1[1];
        var6_4 = (Double)var1_1[2];
        var8_5 = (Long)var1_1[3];
        var10_6 = (Double)var1_1[4];
        var12_7 = (Double)var1_1[5];
        var14_8 = ((Float)var1_1[6]).floatValue();
        var15_9 = (var8_5 = Scaffold.bb ^ var8_5) ^ 28780725913437L;
        var18_10 = null;
        var17_11 = ZkmStringPool.a("r", (long)-2587673483218543047L, (long)var8_5);
        var19_12 = -999.0;
        var21_13 = -999.0;
        var23_14 = 0.0;
        var25_15 = this.Q.a(new Object[0]) * 2.0;
        block9: while (var18_10 == null) {
            block16: {
                block15: {
                    block13: {
                        block14: {
                            var19_12 = var2_2;
                            var21_13 = var6_4;
                            var23_14 += 1.0;
                            
                            v0 = var23_14 == var25_15 ? 0 : (var23_14 > var25_15 ? 1 : -1);
                            if (var8_5 <= 0L || var17_11 == null) break block13;
                            if (v0 <= 0) break block14;
                        
                            var23_14 = var25_15;
                        }
                        var19_12 += (var10_6 * 0.45 * Math.cos(Math.toRadians(var14_8 + 90.0f)) + var12_7 * 0.45 * Math.sin(Math.toRadians(var14_8 + 90.0f))) * var23_14;
                        v2 = var21_13;
                        v3 = var10_6 * 0.45 * Math.sin(Math.toRadians(var14_8 + 90.0f)) - var12_7 * 0.45 * Math.cos(Math.toRadians(var14_8 + 90.0f));
                        v4 = var23_14;
                        if (var8_5 >= 0L) {
                            var21_13 = v2 + v3 * v4;
                            
                            v0 = var23_14 == var25_15 ? 0 : (var23_14 > var25_15 ? 1 : -1);
                        
                        }
                        break block16;
                    }
                    
                    if (v0 != false) break block15;
                
                    {
                        if (var17_11 != null) ** GOTO lbl69
                    }
                }
                v2 = var19_12;
                v3 = var4_3;
                v4 = var21_13;
            }
            v8 = BlockPos.containing((double)v2, (double)v3, (double)v4);
            do {
                var27_16 = v8;
                v9 = new Object[4];
                v9[3] = NotCrystalsAllMode.All;
                v9[2] = var27_16;
                v9[1] = null;
                v9[0] = var15_9;
                if (ClientComponent131.a(v9)) {
                    var18_10 = var27_16;
                }
                if (var17_11 != null) continue block9;
lbl69:
                // 3 sources

                v8 = var18_10;
            } while (var8_5 < 0L);
        }
        return v8;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        SilentAltMode silentAltMode;
        Predicate<ItemStack> predicate;
        long l;
        block20: {
            ModeComponent3 modeComponent3;
            block18: {
                block19: {
                    Scaffold scaffold;
                    CallSite callSite;
                    long l2;
                    block17: {
                        block16: {
                            Item item;
                            long l3;
                            block15: {
                                l2 = (Long)objectArray[0];
                                long l4 = l2 = bb ^ l2;
                                l3 = l4 ^ 0x51375EA9C653L;
                                l = l4 ^ 0x487F63924114L;
                                Item item2 = Scaffold.l.player.getMainHandItem().getItem();
                                callSite = ZkmStringPool.a("r", (long)7776006640208849350L, (long)l2);
                                
                                item = item2;
                                if (callSite == null) break block15;
                            
                                {
                                    if (!(item instanceof BlockItem)) break block16;
                                }
                                item = item2;
                            }
                            BlockItem blockItem = (BlockItem)item;
                            
                            scaffold = this;
                            if (l2 < 0L || callSite == null) break block17;
                        
                            {
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = blockItem.getBlock();
                                objectArray2[0] = l3;
                                if (ZkmStringPool.a("\u00fd", (Object)scaffold, (Object)objectArray2, (long)7734500531023558009L, (long)l2) == false) break block16;
                                return Scaffold.l.player.getInventory().getSelectedSlot();
                            }
                        }
                        scaffold = this;
                    }
                    
                    predicate = itemStack -> {
                        boolean bl;
                        block2: {
                            block3: {
                                long l = bb ^ 0x76AAD696250AL;
                                long l2 = l ^ 0x53CAC0F865BEL;
                                Item item = itemStack.getItem();
                                CallSite callSite = ZkmStringPool.a("r", (long)-4033837499797501397L, (long)l);
                                
                                bl = item instanceof BlockItem;
                                if (callSite == null) break block2;
                                if (!bl) break block3;
                            
                                BlockItem blockItem = (BlockItem)item;
                                Object[] objectArray = new Object[2];
                                objectArray[1] = blockItem.getBlock();
                                objectArray[0] = l2;
                                return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3982459989176674668L, (long)l);
                            }
                            bl = false;
                        }
                        return bl;
                    };
                    modeComponent3 = this.J;
                    if (callSite == null) break block18;
                
                    {
                        if (!modeComponent3.b()) break block19;
                    }
                    silentAltMode = SilentAltMode.Normal;
                    break block20;
                }
                modeComponent3 = this.J;
            }
            silentAltMode = (SilentAltMode)modeComponent3.u.a();
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l;
        objectArray3[1] = silentAltMode;
        objectArray3[0] = predicate;
        return ClientComponent118.b(objectArray3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ Boolean lambda$onGhostRotate$0(ClientComponent11 clientComponent11) {
        boolean bl;
        BlockHitResult blockHitResult;
        long l;
        block21: {
            BlockHitResult blockHitResult2;
            block22: {
                CallSite callSite;
                block19: {
                    block20: {
                        BlockHitResult blockHitResult3;
                        block17: {
                            long l2;
                            long l3;
                            block18: {
                                long l4 = l = bb ^ 0x2A988FD5EC2EL;
                                l3 = l4 ^ 0x2CAAE92A177AL;
                                l2 = l4 ^ 0x162A8B89E05EL;
                                callSite = ZkmStringPool.a("r", (long)81260613193974543L, (long)l);
                                
                                blockHitResult3 = this.ag;
                                if (callSite == null) break block17;
                            
                                if (blockHitResult3 != null) break block18;
                                return true;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = true;
                            objectArray2[2] = clientComponent11;
                            objectArray2[1] = l2;
                            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray, (long)189583236817187553L, (long)l);
                            blockHitResult3 = ClientComponent151.b(objectArray2);
                        }
                        blockHitResult2 = blockHitResult3;
                        
                        blockHitResult = blockHitResult2;
                        if (callSite == null) break block19;
                    
                        if (blockHitResult.getType() != HitResult.Type.MISS) break block20;
                        return false;
                    }
                    blockHitResult = blockHitResult2;
                }
                
                if (callSite == null) break block21;
            
                if (blockHitResult.getBlockPos() == this.ag.getBlockPos()) break block22;
                return false;
            }
            blockHitResult = blockHitResult2;
        }
        
        bl = blockHitResult.getDirection() == this.ag.getDirection();
    
        return bl;
    }

    static {
        bb = 110054507276863L;
        fb = new HashMap(13);
        x = new Scaffold();
        y = false;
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

