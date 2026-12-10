/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  net.minecraft.client.input.MouseButtonEvent
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundContainerClosePacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket$Action
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.ContainerInput
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.enchantment.Enchantments
 *  net.minecraft.world.item.equipment.Equippable
 *  net.minecraft.world.phys.Vec2
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AnarchyGhostMode7;
import dev.boze.client.enums.AwaitSilentMode2;
import dev.boze.client.enums.DoubleJumpBindMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.enums.ProtBlastMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SmartStrictMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent114;
import dev.boze.client.gui.components.ClientComponent119;
import dev.boze.client.gui.components.ClientComponent120;
import dev.boze.client.gui.components.ClientComponent121;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.AutoMend;
import dev.boze.client.systems.modules.combat.ElytraMace;
import dev.boze.client.systems.modules.legit.AutoMace;
import dev.boze.client.systems.modules.legit.PearlCatch;
import dev.boze.client.systems.modules.misc.XCarry;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.utils.ItemHelper3;
import dev.boze.client.utils.ItemHelper7;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState3;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.lang.invoke.CallSite;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AutoArmor
extends Module {
    public static final AutoArmor x;
    private final ModeOption y;
    private final ModeOption z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final KeybindSetting C;
    private final ToggleOption D;
    private final ValueSetting2 E;
    private final ValueSetting4 F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ModeOption J;
    private final ToggleOption K;
    private final ToggleOption L;
    private final RangeSliderOption M;
    private final RangeSliderOption N;
    private final RangeSliderOption O;
    private final SliderOption P;
    private final ModeOption Q;
    private final ModeOption R;
    private final ModeOption S;
    private final ModeOption T;
    private final ToggleOption U;
    public final ModeOption V;
    public final ToggleOption W;
    private final LongState16 X;
    private boolean Y;
    private Vec2 Z;
    private long aa;
    public boolean ab;
    private final LongState16 ac;
    private final LongState16 ad;
    private final LongState16 ae;
    private boolean af;
    private boolean ag;
    private boolean ah;
    private boolean ai;
    private boolean aj;
    private boolean ak;
    private boolean al;
    private int am;
    private int an;
    private final LongState16 ao;
    private final EnumSet ap;
    private int aq;
    private int ar;
    private boolean as;
    public final Object2IntMap at;
    private final ItemHelper3[] au;
    private final ItemHelper3 av;
    private final ItemHelper3 aw;
    private final ItemHelper3 ax;
    private final ItemHelper3 ay;
    private int az;
    private boolean aA;
    private boolean aB;
    private boolean aC;
    private final LongState16 aD;
    private final LongState16 aE;
    private int aF;
    private Boolean aG;
    private static final long bb;
    private static final Map fb;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        AwaitSilentMode2 awaitSilentMode2;
        Enum enum_;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-4271756720001612136L, (long)l);
            
            enum_ = this.J.a();
            awaitSilentMode2 = AwaitSilentMode2.Auto;
            if (callSite == null) break block7;
        
            {
                if (enum_ == awaitSilentMode2) return true;
            }
            enum_ = this.J.a();
            awaitSilentMode2 = AwaitSilentMode2.Silent;
        }
        
        if (enum_ != awaitSilentMode2) return false;
        return true;
    
    }

    private AnarchyGhostMode7 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x7EAF1812DC28L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)4327460643420317967L, (long)l) != false) {
            return AnarchyGhostMode7.Ghost;
        }
    
        return (AnarchyGhostMode7)this.y.a();
    }

    private boolean b(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = bb ^ l;
        
        bl = this.V.a() != SmartStrictMode.Off;
    
        return bl;
    }

    private DoubleJumpBindMode a(Object[] objectArray) {
        return (DoubleJumpBindMode)this.z.a();
    }

    /*
     * Exception decompiling
     */
    private boolean c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [33[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block34: {
            block33: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = AutoArmor.bb ^ var2_2;
                var4_3 = v0 ^ 70840066067190L;
                var6_4 = v0 ^ 89409790178982L;
                var8_5 = ZkmStringPool.a("r", (long)8141616823448842963L, (long)var2_2);
                
                v1 = this;
            
                {
                    if (v1.D.a().booleanValue()) break block33;
                    return;
                }
            }
            
            v4 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8111822238585441618L, (long)var2_2);
            v5 = DoubleJumpBindMode.Off;
        
            {
                if (v4 == v5) return;
                v9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8111822238585441618L, (long)var2_2);
            }
            if (v9 == DoubleJumpBindMode.Always) {
                return;
            }
            v10 = new Object[1];
            v10[0] = var4_3;
            var9_6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)8216677645732577816L, (long)var2_2);
            
            v11 = this;
        
            {
                if (v11.aG == null) break block34;
                ** if (this.aG.booleanValue() == var9_6) goto lbl73
            }
lbl-1000:
            // 1 sources

            {
                if (var9_6 != false) {
                    v18 = new Object[2];
                    v18[1] = var6_4;
                    v18[0] = new ClientComponent144((String)ZkmStringPool.a("\u00fd", (Object)this, (long)8126249421667082918L, (long)var2_2), "Switching to Elytra", GuiIcon.CATEGORY_MOVEMENT, YellowRedMode.Normal);
                    ClientComponent145.a(v18);
                } else {
                    v19 = new Object[2];
                    v19[1] = var6_4;
                    v19[0] = new ClientComponent144((String)ZkmStringPool.a("\u00fd", (Object)this, (long)8126249421667082918L, (long)var2_2), "Switching to Chestplate", GuiIcon.CATEGORY_COMBAT, YellowRedMode.Normal);
                    ClientComponent145.a(v19);
                }
            }
        }
        this.aG = (boolean)var9_6;
    }

    public AutoArmor() {
        long l;
        long l2 = l = bb ^ 0x6313D0CA68CDL;
        long l3 = l2 ^ 0x63E93C740849L;
        long l4 = l2 ^ 0x579E074A3FACL;
        long l5 = l2 ^ 0x21AC1E47D359L;
        super("AutoArmor", "Automatically equips armor\n", HudGraphMode.Misc, l5);
        this.y = new ModeOption("Mode", AnarchyGhostMode7.Anarchy, "Mode for auto armor", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x480F9AAA1B88L;
                    long l2 = l ^ 0x27A719F187D1L;
                    CallSite callSite = ZkmStringPool.a("r", (long)7413349326621910222L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)7491565970976043766L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ModeOption("Elytra", DoubleJumpBindMode.ElytraFly, "Mode to wear on Elytra instead of Chestplate\n - Off: Always wear Chestplate\n - DoubleJump: Wear Elytra on double jump\n - Bind: Wear Elytra on bind press\n - ElytraFly: Wear Elytra when ElytraFly enabled\n - Always: Always wear Elytra\nDoubleJump/Bind will toggle off if you press jump/bind again\nDoubleJump will take off automatically for you\nDoubleJump also acts as ElytraFly\nOn Ghost with HotbarSwap,\nthe counterpart (chestplate or elytra) must be in the hotbar\n");
        this.A = new ToggleOption("BindState", false, "Bind state", () -> false);
        this.B = new ToggleOption("AwaitLanding", false, "Await landing before swapping from Elytra", () -> {
            boolean bl;
            long l = bb ^ 0x57AA31EA365AL;
            
            bl = this.z.a() == DoubleJumpBindMode.ElytraFly;
        
            return bl;
        });
        this.C = new KeybindSetting("Swap", ClientComponent113.a(new Object[0]), "Key to swap chest armor", () -> {
            boolean bl;
            long l = bb ^ 0x1FCEFADCF415L;
            
            bl = this.z.a() == DoubleJumpBindMode.Bind;
        
            return bl;
        });
        this.D = new ToggleOption("Notify", false, "Notify when switching between elytra and chestplate", () -> {
            DoubleJumpBindMode doubleJumpBindMode;
            Enum enum_;
            long l;
            block7: {
                l = bb ^ 0xCFA8BFFD290L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5766361131195306538L, (long)l);
                
                enum_ = this.z.a();
                doubleJumpBindMode = DoubleJumpBindMode.Off;
                if (callSite == null) break block7;
            
                {
                    if (enum_ == doubleJumpBindMode) return false;
                }
                enum_ = this.z.a();
                doubleJumpBindMode = DoubleJumpBindMode.Always;
            }
            
            if (enum_ == doubleJumpBindMode) return false;
            return true;
        
        });
        this.E = new ValueSetting2("Interval", 0, 0, 5, 1, "Interval for equipping armor", () -> {
            boolean bl;
            long l = bb ^ 0x3AB163B1FF65L;
            long l2 = l ^ 0x1ECE64CEC54CL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-9177027874507480536L, (long)l) == AnarchyGhostMode7.Anarchy;
        
            return bl;
        });
        this.F = new ValueSetting4("Cancel", "What to cancel when swapping\nThis is not necessary on most servers", () -> {
            boolean bl;
            long l = bb ^ 0x129AC83D6706L;
            long l2 = l ^ 0x36E5CF425D2FL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1785551832992660043L, (long)l) == AnarchyGhostMode7.Anarchy;
        
            return bl;
        });
        this.G = new ToggleOption("Movement", false, l3, "Cancel movement when swapping", (OptionBase)this.F);
        this.H = new ToggleOption("Eating", false, l3, "Cancel eating when swapping", (OptionBase)this.F);
        this.I = new ToggleOption("Attacks", false, l3, "Cancel attacks when swapping", (OptionBase)this.F);
        this.J = new ModeOption("Inventory", AwaitSilentMode2.Await, "How to handle inventory\n - Await: Wait for inventory to be open\n - Auto: Automatically open and close inventory\n - Silent: Auto, but hides inventory screen\n", () -> {
            boolean bl;
            long l = bb ^ 0x1749383F331L;
            long l2 = l ^ 0x250B94FCC918L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8290953187558576516L, (long)l) == AnarchyGhostMode7.Ghost;
        
            return bl;
        });
        this.K = new ToggleOption("HotbarSwap", true, "Swap from hotbar by right-clicking", l4, () -> {
            boolean bl;
            long l = bb ^ 0x4B5B86848B50L;
            long l2 = l ^ 0x6F2481FBB179L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-823643955229174243L, (long)l) == AnarchyGhostMode7.Ghost;
        
            return bl;
        }, this.J);
        this.L = new ToggleOption("KeepMovement", false, "Keep movement after swapping\nSlightly increases chances of getting detected\n", () -> {
            Object object;
            block8: {
                AutoArmor autoArmor;
                CallSite callSite;
                long l;
                long l2;
                block7: {
                    long l3 = l2 = bb ^ 0x430D2681B12EL;
                    long l4 = l3 ^ 0x677221FE8B07L;
                    l = l3 ^ 0x1470205972A8L;
                    callSite = ZkmStringPool.a("r", (long)-3726857412271567256L, (long)l2);
                    
                    autoArmor = this;
                    if (callSite == null) break block7;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        if (ZkmStringPool.a("\u00fd", (Object)autoArmor, (Object)objectArray, (long)-3535364768549311389L, (long)l2) != AnarchyGhostMode7.Ghost) break block8;
                    }
                    autoArmor = this;
                }
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                object = ZkmStringPool.a("\u00fd", (Object)autoArmor, (Object)objectArray, (long)-3640974781238706453L, (long)l2);
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.M = new RangeSliderOption("OpenDelay", new double[]{0.1, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before opening inventory", () -> {
            Object object;
            block8: {
                AutoArmor autoArmor;
                CallSite callSite;
                long l;
                long l2;
                block7: {
                    long l3 = l2 = bb ^ 0x33F6D995721FL;
                    long l4 = l3 ^ 0x1789DEEA4836L;
                    l = l3 ^ 0x648BDF4DB199L;
                    callSite = ZkmStringPool.a("r", (long)1114352930654342489L, (long)l2);
                    
                    autoArmor = this;
                    if (callSite == null) break block7;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        if (ZkmStringPool.a("\u00fd", (Object)autoArmor, (Object)objectArray, (long)999425844289679186L, (long)l2) != AnarchyGhostMode7.Ghost) break block8;
                    }
                    autoArmor = this;
                }
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                object = ZkmStringPool.a("\u00fd", (Object)autoArmor, (Object)objectArray, (long)1029591767123017178L, (long)l2);
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.N = new RangeSliderOption("SwapDelay", new double[]{0.2, 0.4}, 0.0, 1.0, 0.01, "Delay in seconds before swapping item", () -> {
            boolean bl;
            long l = bb ^ 0x364D9984CCD8L;
            long l2 = l ^ 0x12329EFBF6F1L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5541211800530677355L, (long)l) == AnarchyGhostMode7.Ghost;
        
            return bl;
        });
        this.O = new RangeSliderOption("CloseDelay", new double[]{0.15, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before closing inventory", () -> {
            Object object;
            block8: {
                AutoArmor autoArmor;
                CallSite callSite;
                long l;
                long l2;
                block7: {
                    long l3 = l2 = bb ^ 0x211E216BDA3BL;
                    long l4 = l3 ^ 0x5612614E012L;
                    l = l3 ^ 0x766327B319BDL;
                    callSite = ZkmStringPool.a("r", (long)-6389788739858602627L, (long)l2);
                    
                    autoArmor = this;
                    if (callSite == null) break block7;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        if (ZkmStringPool.a("\u00fd", (Object)autoArmor, (Object)objectArray, (long)-6486662949107300490L, (long)l2) != AnarchyGhostMode7.Ghost) break block8;
                    }
                    autoArmor = this;
                }
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                object = ZkmStringPool.a("\u00fd", (Object)autoArmor, (Object)objectArray, (long)-6454279862949112322L, (long)l2);
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.P = new SliderOption("RandomDelay", 0.25, 0.0, 1.0, 0.01, "Extra random delay, scaled by mouse delta between two slots", () -> {
            boolean bl;
            long l = bb ^ 0x3E0EC58FF5AEL;
            long l2 = l ^ 0x1A71C2F0CF87L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8471374826552842013L, (long)l) == AnarchyGhostMode7.Ghost;
        
            return bl;
        });
        this.Q = new ModeOption("PreferHead", ProtBlastMode.Prot, "Protection preference for head");
        this.R = new ModeOption("PreferChest", ProtBlastMode.Prot, "Protection preference for chest");
        this.S = new ModeOption("PreferLegs", ProtBlastMode.Blast, "Protection preference for legs");
        this.T = new ModeOption("PreferFeet", ProtBlastMode.Prot, "Protection preference for feet");
        this.U = new ToggleOption("NetherGold", false, "Prefer gold armor in the Nether to avoid Piglin aggression");
        this.V = new ModeOption("Preserve", SmartStrictMode.Off, "Take off armor pieces if they're about to break\n - Smart: Only if a replacement exists in inventory\n - Strict: Always remove, even if it's the last piece\n", () -> {
            boolean bl;
            long l = bb ^ 0x19982061D5E8L;
            long l2 = l ^ 0x3DE7271EEFC1L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6185264263338162011L, (long)l) == AnarchyGhostMode7.Anarchy;
        
            return bl;
        });
        this.W = new ToggleOption("AvoidBinding", true, "Avoid the binding curse");
        this.X = new LongState16();
        this.Y = true;
        this.Z = null;
        this.aa = 0L;
        this.ab = false;
        this.ac = new LongState16();
        this.ad = new LongState16();
        this.ae = new LongState16();
        this.af = false;
        this.ag = false;
        this.ah = false;
        this.ai = false;
        this.aj = false;
        this.ak = false;
        this.al = false;
        this.am = -1;
        this.an = -1;
        this.ao = new LongState16();
        this.ap = EnumSet.noneOf(EquipmentSlot.class);
        this.aq = -1;
        this.ar = -1;
        this.as = false;
        this.at = new Object2IntOpenHashMap();
        this.au = new ItemHelper3[4];
        this.av = new ItemHelper3(this, EquipmentSlot.HEAD);
        this.aw = new ItemHelper3(this, EquipmentSlot.CHEST);
        this.ax = new ItemHelper3(this, EquipmentSlot.LEGS);
        this.ay = new ItemHelper3(this, EquipmentSlot.FEET);
        this.az = 0;
        this.aA = false;
        this.aB = false;
        this.aC = false;
        this.aD = new LongState16();
        this.aE = new LongState16();
        this.aF = 0;
        this.aG = null;
        this.au[0] = this.av;
        this.au[1] = this.aw;
        this.au[2] = this.ax;
        this.au[3] = this.ay;
        this.p = true;
    }

    @Override
    public boolean n(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = bl;
        return super.n(objectArray2);
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.az = 0;
        this.X.a(new Object[0]);
        this.Y = true;
        this.Z = null;
        this.aa = 0L;
        this.af = false;
        this.ab = false;
        this.am = -1;
        this.an = -1;
        this.aq = -1;
        this.ar = -1;
        this.as = false;
        this.aB = false;
        this.aC = false;
        this.aF = 0;
        this.aD.a(new Object[0]);
        this.aE.a(new Object[0]);
        this.aG = null;
    }

    @Override
    public void l() {
        long l = bb ^ 0x41F9B9467BD8L;
        long l2 = l ^ 0x65DB81FF0AB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = this;
        ClientComponent124.a(objectArray);
        this.am = -1;
        this.an = -1;
        this.aq = -1;
        this.ar = -1;
        this.as = false;
    }

    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x2B77745E0594L;
        this.as = true;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)930743671796720846L, (long)l);
    }

    private void c(Object[] objectArray) {
        this.ag = AutoArmor.l.options.keyUp.isDown();
        this.ah = AutoArmor.l.options.keyDown.isDown();
        this.ai = AutoArmor.l.options.keyLeft.isDown();
        this.aj = AutoArmor.l.options.keyRight.isDown();
        this.ak = AutoArmor.l.options.keySprint.isDown();
        this.al = AutoArmor.l.options.keyShift.isDown();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean d(Object[] objectArray) {
        Object object;
        block23: {
            block22: {
                long l = (Long)objectArray[0];
                long l2 = l = bb ^ l;
                long l3 = l2 ^ 0x46DD6D9574F5L;
                long l4 = l2 ^ 0x6F427F4F164DL;
                long l5 = l2 ^ 0x5C1EE70C485DL;
                CallSite callSite = ZkmStringPool.a("r", (long)4294663379853932982L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)ElytraMace.x, (Object)new Object[0], (long)4195010874639651754L, (long)l);
                if (callSite == null) return (boolean)object;
            
                {
                    if (object != false) break block22;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    if (ZkmStringPool.a("r", (Object)objectArray2, (long)4103381581472232499L, (long)l) != false) break block22;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l3;
                if (ZkmStringPool.a("\u00fd", (Object)PearlCatch.x, (Object)objectArray3, (long)4301264846084035136L, (long)l) != false) break block22;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l4;
                if (ZkmStringPool.a("\u00fd", (Object)AutoMace.x, (Object)objectArray4, (long)4233525731352631515L, (long)l) == false) break block23;
            }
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
    @EventHandler
    private void a(KeyRepeatState keyRepeatState) {
        block18: {
            AutoArmor autoArmor;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            long l4;
            block17: {
                long l5 = l4 = bb ^ 0x44BB2177D346L;
                l3 = l5 ^ 0x6D7E1DC6A48BL;
                l2 = l5 ^ 0x37FC2FECDF42L;
                l = l5 ^ 0x75A504EE1959L;
                callSite = ZkmStringPool.a("r", (long)-5895337961415513088L, (long)l4);
                
                autoArmor = this;
                if (callSite == null) break block17;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)autoArmor, (Object)new Object[0], (long)-5890247207024651391L, (long)l4) != DoubleJumpBindMode.Bind) break block18;
                }
                autoArmor = this;
            }
            
            Object[] objectArray = new Object[3];
            objectArray[2] = keyRepeatState.d;
            objectArray[1] = true;
            objectArray[0] = l2;
            if (!autoArmor.C.a(new Object[0]).b(objectArray)) break block18;
        
            {
                if (keyRepeatState.g != PressRepeatMode.Press || AutoArmor.l.gui.screen() != null) break block18;
            }
            boolean bl = this.A.a();
            if (callSite != null) {
                bl = !bl;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = bl;
            objectArray[0] = l;
            this.A.a(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5911558930211125807L, (long)l4);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState moduleState) {
        block18: {
            AutoArmor autoArmor;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            long l4;
            block17: {
                long l5 = l4 = bb ^ 0x1446357AC577L;
                l3 = l5 ^ 0x3D8309CBB2BAL;
                l2 = l5 ^ 0x67013BE1C973L;
                l = l5 ^ 0x255810E30F68L;
                callSite = ZkmStringPool.a("r", (long)-5179458812251276751L, (long)l4);
                
                autoArmor = this;
                if (callSite == null) break block17;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)autoArmor, (Object)new Object[0], (long)-5156353693712251472L, (long)l4) != DoubleJumpBindMode.Bind) break block18;
                }
                autoArmor = this;
            }
            
            Object[] objectArray = new Object[3];
            objectArray[2] = moduleState.d;
            objectArray[1] = false;
            objectArray[0] = l2;
            if (!autoArmor.C.a(new Object[0]).b(objectArray)) break block18;
        
            {
                if (moduleState.f != PressRepeatMode.Press || AutoArmor.l.gui.screen() != null) break block18;
            }
            boolean bl = this.A.a();
            if (callSite != null) {
                bl = !bl;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = bl;
            objectArray[0] = l;
            this.A.a(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4916597616651316256L, (long)l4);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void b(KeyRepeatState keyRepeatState) {
        long l = bb ^ 0x33C1EE49158AL;
        long l2 = l ^ 0x5198F763621EL;
        
        if (ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)new Object[0], (long)7587971207351451856L, (long)l) != false) {
            return;
        }
    
        
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7533911008334697805L, (long)l) != DoubleJumpBindMode.DoubleJump) return;
    
        {
            if (!AutoArmor.l.options.keyJump.matches(keyRepeatState.f)) return;
            if (keyRepeatState.g != PressRepeatMode.Press) return;
        }
        if (AutoArmor.l.gui.screen() != null) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7594148174603331120L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void b(ModuleState moduleState) {
        long l = bb ^ 0x2D3ABFBB9BEDL;
        long l2 = l ^ 0x4F63A691EC79L;
        
        if (ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)new Object[0], (long)-1789339281259376969L, (long)l) != false) {
            return;
        }
    
        
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1807409245121717462L, (long)l) != DoubleJumpBindMode.DoubleJump) return;
    
        {
            if (!AutoArmor.l.options.keyJump.matchesMouse(new MouseButtonEvent(0.0, 0.0, moduleState.e))) return;
            if (moduleState.f != PressRepeatMode.Press) return;
        }
        if (AutoArmor.l.gui.screen() != null) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1800090216814663593L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] var1_1) {
        block44: {
            block43: {
                block45: {
                    block46: {
                        block47: {
                            block41: {
                                block42: {
                                    block40: {
                                        block39: {
                                            var2_2 = (Long)var1_1[0];
                                            var4_3 = (var2_2 = AutoArmor.bb ^ var2_2) ^ 139520832797185L;
                                            var6_4 = ZkmStringPool.a("r", (long)8117068456355443338L, (long)var2_2);
                                            
                                            v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)8145753319139596438L, (long)var2_2);
                                            if (var6_4 == null) break block39;
                                            if (v0 /* !! */  != false) {
                                                return;
                                            }
                                        
                                            v0 /* !! */  = (CallSite)AutoArmor.l.player.onGround();
                                        }
                                        
                                        v2 = var6_4;
                                        if (var2_2 > 0L) {
                                            if (v2 == null) break block40;
                                            if (v0 /* !! */  != false) {
                                                return;
                                            }
                                        }
                                        ** GOTO lbl30
                                    
                                        v0 /* !! */  = (CallSite)AutoArmor.l.player.isInWater();
                                    }
                                    
                                    v2 = var6_4;
lbl30:
                                    // 2 sources

                                    if (v2 == null) break block41;
                                
                                    {
                                        if (v0 /* !! */  != false) break block42;
                                        v0 /* !! */  = (CallSite)AutoArmor.l.player.isUnderWater();
                                        if (var2_2 <= 0L || var6_4 == null) break block41;
                                    }
                                    if (v0 /* !! */  != false) break block42;
                                    v11 = AutoArmor.l.player.isInLava();
                                    if (var2_2 < 0L) break block45;
                                    if (!v11) break block46;
                                }
                                v12 = this;
                                if (var6_4 == null) break block47;
                                v0 /* !! */  = (CallSite)v12.aB;
                            }
                            
                            if (v0 /* !! */  == false) return;
                            this.aB = false;
                            v12 = this;
                        
                        }
                        v14 = new Object[1];
                        v14[0] = var4_3;
                        ZkmStringPool.a("\u00fd", (Object)v12, (Object)v14, (long)8322651990644595547L, (long)var2_2);
                        return;
                    }
                    v11 = AutoArmor.l.player.isFallFlying();
                }
                
                if (!v11) break block43;
                this.aB = false;
                if (var2_2 <= 0L) return;
                break block44;
            
            }
            this.aB = true;
        }
        v17 = new Object[1];
        v17[0] = var4_3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)8322651990644595547L, (long)var2_2);
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(ModuleState3 var1_1) {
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

    private void e(Object[] objectArray) {
        Vec2 vec2;
        float f;
        Vec2 vec22;
        Vec2 vec23;
        Vec2 vec24;
        ModuleState3 moduleState3 = (ModuleState3)objectArray[0];
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        ContainerInput containerInput = (ContainerInput)objectArray[3];
        long l2 = (l = bb ^ l) ^ 0x183F5D32FE51L;
        
        Vec2 vec25;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = AutoArmor.l.player.containerMenu.getSlot(n);
        objectArray2[1] = l2;
        objectArray2[0] = null;
        vec24 = ClientComponent121.a(objectArray2);
        vec23 = vec25;
        vec22 = vec25;
        f = this.P.a(new Object[0]) == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-this.P.a(new Object[0]).doubleValue() * 30.0, this.P.a(new Object[0]) * 30.0);
    
        vec23(f, this.P.a(new Object[0]) == 0.0 ? 0.0f : (float)ThreadLocalRandom.current().nextDouble(-this.P.a(new Object[0]).doubleValue() * 30.0, this.P.a(new Object[0]) * 30.0));
        this.Z = vec2 = vec24.add(vec22);
        AutoArmor.l.gameMode.handleContainerInput(AutoArmor.l.player.containerMenu.containerId, n, 0, containerInput, (Player)AutoArmor.l.player);
        this.N.e(new Object[0]);
        this.ad.a(new Object[0]);
        this.ae.a(new Object[0]);
        moduleState3.b(new Object[]{true});
    }

    private static int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        EquipmentSlot equipmentSlot = (EquipmentSlot)objectArray[1];
        return 0 - equipmentSlot.getIndex();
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
        block51: {
            block49: {
                block50: {
                    block47: {
                        block48: {
                            block46: {
                                block44: {
                                    block45: {
                                        v0 = var2_2 = AutoArmor.bb ^ 136167559378890L;
                                        var4_3 = v0 ^ 105509155292833L;
                                        var6_4 = v0 ^ 108204798644563L;
                                        var8_5 = v0 ^ 89610007387127L;
                                        var10_6 = v0 ^ 97927915858472L;
                                        var12_7 = v0 ^ 81336923982697L;
                                        var14_8 = ZkmStringPool.a("r", (long)-3845033706603050868L, (long)var2_2);
                                        
                                        v1 = new Object[1];
                                        v1[0] = var12_7;
                                        v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-3803050973750964035L, (long)var2_2);
                                        if (var14_8 == null) break block44;
                                    
                                        {
                                            if (v2 /* !! */  != false) break block45;
                                            ** if (this.aq != -1) goto lbl36
                                        }
lbl-1000:
                                        // 1 sources

                                        {
                                            if (this.ar == -1) return;
                                        }
lbl36:
                                        // 2 sources

                                        this.aq = -1;
                                        this.ar = -1;
                                        v9 = new Object[2];
                                        v9[1] = var4_3;
                                        v9[0] = this;
                                        ClientComponent124.a(v9);
                                        return;
                                    }
                                    v10 = new Object[2];
                                    v10[1] = this.N.d(new Object[0]) * 1000.0;
                                    v10[0] = var8_5;
                                    v2 /* !! */  = (CallSite)this.ao.a(v10);
                                }
                                
                                if (var14_8 == null) break block46;
                                if (v2 /* !! */  == false) {
                                    return;
                                }
                            
                                v12 = new Object[1];
                                v12[0] = var6_4;
                                this.aq = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)-3780014101497565536L, (long)var2_2);
                                v2 /* !! */  = (CallSite)this.aq;
                            }
                            
                            if (var14_8 == null) break block47;
                        
                            {
                                if (v2 /* !! */  != -1) break block48;
                                if (this.ar == -1) return;
                            }
                            v17 = new Object[4];
                            v17[3] = this.ar;
                            v17[2] = var10_6;
                            v17[1] = 45;
                            v17[0] = this;
                            ClientComponent124.a(v17);
                            this.ar = -1;
                            v18 = new Object[2];
                            v18[1] = var4_3;
                            v18[0] = this;
                            ClientComponent124.a(v18);
                            this.N.e(new Object[0]);
                            this.ao.a(new Object[0]);
                            return;
                        }
                        v2 /* !! */  = (CallSite)AutoArmor.l.player.getInventory().getSelectedSlot();
                    }
                    var15_9 = v2 /* !! */ ;
                    
                    v19 = new Object[4];
                    v19[3] = this.aq;
                    v19[2] = var10_6;
                    v19[1] = 45;
                    v19[0] = this;
                    v20 /* !! */  = ClientComponent124.a(v19);
                    if (var14_8 == null) break block49;
                
                    {
                        if (v20 /* !! */  != 0) break block50;
                    }
                    this.aq = -1;
                    return;
                }
                v20 /* !! */  = this.ar;
            }
            
            v23 = -1;
            if (var14_8 == null) break block51;
        
            {
                if (v20 /* !! */  != v23) return;
            }
            v20 /* !! */  = (int)var15_9;
            v23 = this.aq;
        }
        
        if (v20 /* !! */  == v23) return;
        this.ar = (int)var15_9;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 var1_1) {
        block49: {
            block48: {
                block47: {
                    block46: {
                        block45: {
                            block44: {
                                v0 = var2_2 = AutoArmor.bb ^ 75889381009975L;
                                var4_3 = v0 ^ 22684929112668L;
                                var6_4 = v0 ^ 131027086300820L;
                                var8_5 = ZkmStringPool.a("r", (long)-7539433808377096847L, (long)var2_2);
                                
                                v1 = var1_1;
                                if (var8_5 == null) break block44;
                            
                                {
                                    if (v1.b != SequentialVanillaMode.Vanilla) return;
                                }
                                v1 = var1_1;
                            }
                            
                            v4 /* !! */  = v1.f(new Object[0]);
                            if (var8_5 == null) break block45;
                            if (v4 /* !! */  != 0) {
                                return;
                            }
                        
                            v4 /* !! */  = this.aq;
                        }
                        
                        if (var8_5 == null) break block46;
                    
                        {
                            if (v4 /* !! */  == -1) return;
                        }
                        v8 = new Object[1];
                        v8[0] = var6_4;
                        v4 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-7582399743456211648L, (long)var2_2);
                    }
                    
                    if (var8_5 == null) break block47;
                    if (v4 /* !! */  == 0) {
                        return;
                    }
                
                    
                    v4 /* !! */  = AutoArmor.l.player.getInventory().getSelectedSlot();
                
                }
                
                if (v4 /* !! */  != this.aq) {
                    return;
                }
            
                var9_6 = AutoArmor.l.player.getMainHandItem();
                
                if (var8_5 == null) return;
            
                {
                    if (var9_6.isEmpty()) ** GOTO lbl80
                    if (var9_6.is(ItemTags.ARMOR_ENCHANTABLE)) break block48;
                }
                
                if (var9_6.has(DataComponents.GLIDER)) break block48;
lbl80:
                // 2 sources

                this.aq = -1;
                return;
            
            }
            
            v17 = new Object[1];
            v17[0] = var4_3;
            if (ClientComponent94.a(v17) != null) {
                return;
            }
        
            var10_7 = (KeyBindingAccessor)AutoArmor.l.options.keyUse;
            
            v19 = var10_7;
        
            {
                if (v19.getClickCount() == 0) break block49;
                return;
            }
        }
        var10_7.setClickCount(1);
        var1_1.a(new Object[0]);
        this.aq = -1;
        this.N.e(new Object[0]);
        this.ao.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] var1_1) {
        block33: {
            block32: {
                block31: {
                    block30: {
                        var2_2 = (Long)var1_1[0];
                        v0 = var2_2 = AutoArmor.bb ^ var2_2;
                        var4_3 = v0 ^ 121372587684027L;
                        var6_4 = v0 ^ 38662662192338L;
                        var8_5 = ZkmStringPool.a("r", (long)-4930651360421611075L, (long)var2_2);
                        
                        v1 = new Object[1];
                        v1[0] = var4_3;
                        if (ClientComponent80.a(v1) == false) return false;
                    
                        {
                            v5 = this;
                            if (var2_2 < 0L || var8_5 == null) break block30;
                            v6 = new Object[1];
                            v6[0] = var6_4;
                            if (ZkmStringPool.a("\u00fd", (Object)v5, (Object)v6, (long)-5099596353681515594L, (long)var2_2) != AnarchyGhostMode7.Ghost) return false;
                        }
                        v5 = this;
                    }
                    
                    if (v5.K.a() == false) return false;
                
                    {
                        v10 = AutoArmor.l;
                        if (var2_2 <= 0L || var8_5 == null) break block31;
                        if (v10.gui.screen() != null) return false;
                    }
                    v10 = AutoArmor.l;
                }
                
                v11 /* !! */  = v10.player.isCreative();
                v12 = var8_5;
                if (var2_2 >= 0L) {
                    if (v12 == null) break block32;
                }
                ** GOTO lbl63
            
                {
                    if (v11 /* !! */  != false) return false;
                }
                v11 /* !! */  = AutoArmor.l.player.isSpectator();
            }
            
            v12 = var8_5;
lbl63:
            // 2 sources

            if (var2_2 >= 0L) {
                if (v12 == null) break block33;
            }
            ** GOTO lbl77
        
            {
                if (v11 /* !! */  != false) return false;
            }
            v11 /* !! */  = ZkmStringPool.a("\u00fd", (Object)PearlCatch.x, (Object)new Object[0], (long)-5026906641554238559L, (long)var2_2);
        }
        
        v12 = var8_5;
lbl77:
        // 2 sources

        if (v12 == null) return v11 /* !! */ ;
        if (v11 /* !! */  != false) return false;
        return true;
    
    }

    /*
     * Exception decompiling
     */
    private int b(Object[] var1_1) {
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
    @EventHandler
    public void b(ClientComponent8 var1_1) {
        block62: {
            block61: {
                block59: {
                    block60: {
                        block58: {
                            block57: {
                                var2_2 = AutoArmor.bb ^ 81356821477197L;
                                var4_3 = var2_2 ^ 105808142581888L;
                                var6_4 = ZkmStringPool.a("r", (long)-3880836109865482229L, (long)var2_2);
                                
                                if (var1_1.b == SequentialVanillaMode.Vanilla) {
                                    return;
                                }
                            
                                
                                v1 = AutoArmor.l.player.isInWater();
                                if (var6_4 == null) break block57;
                            
                                {
                                    if (v1) ** GOTO lbl-1000
                                    if (AutoArmor.l.player.isUnderWater()) ** GOTO lbl-1000
                                }
                                v7 = AutoArmor.l.player.isInLava();
                                if (v7) lbl-1000:
                                // 3 sources

                                {
                                    v1 = true;
                                } else {
                                    v1 = false;
                                }
                            }
                            var7_5 = v1;
                            
                            v8 = AutoArmor.l.player.onGround();
                            if (var6_4 == null) break block58;
                        
                            {
                                if (v8) ** GOTO lbl-1000
                                if (var7_5) ** GOTO lbl-1000
                            }
                            v14 = AutoArmor.l.player.isPassenger();
                            if (v14) lbl-1000:
                            // 3 sources

                            {
                                v8 = true;
                            } else {
                                v8 = false;
                            }
                        }
                        var8_6 = v8;
                        
                        v15 = var8_6;
                        if (var6_4 == null) break block59;
                    
                        {
                            if (!v15) break block60;
                            v20 = this.aB;
                        }
                        if (v20) {
                            this.aB = false;
                            v21 = new Object[1];
                            v21[0] = var4_3;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)-3891425379197640230L, (long)var2_2);
                        }
                    }
                    v15 = var8_6;
                }
                
                if (var6_4 == null) break block61;
            
                {
                    if (!v15) break block62;
                    v15 = this.as;
                }
            }
            
            if (!v15) break block62;
            this.as = false;
            v25 = this;
        
            v27 = new Object[1];
            v27[0] = var4_3;
            ZkmStringPool.a("\u00fd", (Object)v25, (Object)v27, (long)-3891425379197640230L, (long)var2_2);
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(PlayerHelper3 var1_1) {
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

    private boolean f(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        long l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ bb;
        long l2 = l ^ 0x4E0D80CD9303L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = false;
        objectArray2[0] = l2;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4736137846348233792L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] var1_1) {
        block13: {
            block14: {
                var3_2 = (Long)var1_1[0];
                var2_3 = (Boolean)var1_1[1];
                var3_2 = AutoArmor.bb ^ var3_2;
                var5_4 = ZkmStringPool.a("r", (long)-6128905285065250594L, (long)var3_2);
                
                v0 = this.W.a();
                if (var5_4 == null) break block13;
            
                {
                    if (v0) break block14;
                    v0 = var2_3;
                    v5 = var5_4;
                    if (var3_2 < 0L) ** GOTO lbl32
                    if (v5 == null) break block13;
                }
                if (v0 == false) return false;
            }
            v0 = this.at.containsKey((Object)Enchantments.BINDING_CURSE);
        }
        
        v5 = var5_4;
lbl32:
        // 2 sources

        if (v5 == null) return v0;
        if (v0 == false) return false;
        return true;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private int c(Object[] objectArray) {
        int n;
        ItemStack itemStack;
        block12: {
            CallSite callSite;
            long l;
            block10: {
                block11: {
                    l = (Long)objectArray[0];
                    itemStack = (ItemStack)objectArray[1];
                    l = bb ^ l;
                    callSite = ZkmStringPool.a("r", (long)-557325193984165268L, (long)l);
                    
                    n = itemStack.has(DataComponents.GLIDER);
                    if (callSite == null) break block10;
                
                    if (n == 0) break block11;
                    return 2;
                }
                n = itemStack.is(ItemTags.ARMOR_ENCHANTABLE) ? 1 : 0;
            }
            
            if (callSite == null) return n;
        
            if (n != 0) break block12;
            return -1;
        }
        n = ((Equippable)itemStack.get(DataComponents.EQUIPPABLE)).slot().getIndex();
        return n;
    }

    public static int d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x7A6A3337C5EEL;
        
        if (AutoArmor.l.player == null) {
            return -1;
        }
    
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = AutoArmor.l.player.getInventory().getNonEquipmentItems().size();
        objectArray2[1] = l2;
        objectArray2[0] = 0;
        return (int)ZkmStringPool.a("r", (Object)objectArray2, (long)-1322554228483551690L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int e(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = (Integer)objectArray[2];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x7124A0B3D191L;
        long l4 = l2 ^ 0x2A065A2EF119L;
        long l5 = l2 ^ 0x6A210B7973FAL;
        long l6 = l2 ^ 0x334968599DC5L;
        int n3 = (int)(l6 >>> 48);
        int n4 = (int)(l6 << 16 >>> 32);
        int n5 = (int)(l6 << 48 >>> 48);
        long l7 = l2 ^ 0x30FC75D16A78L;
        int n6 = (int)(l7 >>> 32);
        int n7 = (int)(l7 << 32 >>> 48);
        int n8 = (int)(l7 << 48 >>> 48);
        CallSite callSite = ZkmStringPool.a("r", (long)6019834873889886629L, (long)l);
        
        if (AutoArmor.l.player == null) {
            return -1;
        }
    
        int n9 = -1;
        Object object = -1;
        int n10 = n;
        while (true) {
            block39: {
                ItemStack itemStack;
                block44: {
                    block43: {
                        block42: {
                            block41: {
                                block40: {
                                    block38: {
                                        if (n10 >= n2) {
                                            return n9;
                                        }
                                        itemStack = AutoArmor.l.player.getInventory().getItem(n10);
                                        
                                        boolean bl;
                                        
                                        bl = itemStack.isEmpty();
                                    
                                        if (!bl) break block38;
                                        break block39;
                                    
                                    }
                                    
                                    if (!itemStack.has(DataComponents.GLIDER)) break block40;
                                    break block39;
                                
                                }
                                
                                if (itemStack.is(ItemTags.ARMOR_ENCHANTABLE)) break block41;
                                break block39;
                            
                            }
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = itemStack;
                            objectArray2[0] = l3;
                            
                            
                            if (ZkmStringPool.a("\u00fd", (Object)x, (Object)objectArray2, (long)6050180364326581495L, (long)l) == 2) break block42;
                            break block39;
                        
                        
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l4;
                        
                        
                        if (ZkmStringPool.a("\u00fd", (Object)x, (Object)objectArray3, (long)5829027683249586077L, (long)l) == false) break block43;
                    
                    
                        {
                            boolean bl = itemStack.isDamageableItem();
                            if (!bl) break block43;
                        }
                        if (itemStack.getMaxDamage() - itemStack.getDamageValue() <= 15) break block39;
                    }
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = AutoArmor.x.at;
                    objectArray4[1] = l5;
                    objectArray4[0] = itemStack;
                    ItemHelper7.a(objectArray4);
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = n8;
                    objectArray5[1] = (int)((short)n7);
                    objectArray5[0] = n6;
                    
                    if (ZkmStringPool.a("\u00fd", (Object)x, (Object)objectArray5, (long)5839679998381862157L, (long)l) == false) break block44;
                    break block39;
                
                }
                Object[] objectArray6 = new Object[5];
                objectArray6[4] = (int)((char)n5);
                objectArray6[3] = true;
                objectArray6[2] = n4;
                objectArray6[1] = itemStack;
                objectArray6[0] = (int)((short)n3);
                CallSite callSite2 = ZkmStringPool.a("r", (Object)objectArray6, (long)5818774214448776884L, (long)l);
                
                if (callSite2 <= object) break block39;
            
                object = callSite2;
                n9 = n10;
            }
            ++n10;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int f(Object[] objectArray) {
        Object object;
        CallSite callSite;
        long l;
        block48: {
            long l2;
            block49: {
                block46: {
                    boolean bl;
                    block47: {
                        ItemStack itemStack;
                        Object object2;
                        ItemStack itemStack2;
                        block44: {
                            block45: {
                                boolean bl2;
                                block42: {
                                    block43: {
                                        int n = (Integer)objectArray[0];
                                        itemStack2 = (ItemStack)objectArray[1];
                                        int n2 = (Integer)objectArray[2];
                                        bl = (Boolean)objectArray[3];
                                        int n3 = (Integer)objectArray[4];
                                        l = ((long)n << 48 | (long)n2 << 32 >>> 16 | (long)n3 << 48 >>> 48) ^ bb;
                                        l2 = l ^ 0x2CED4B228E1DL;
                                        callSite = ZkmStringPool.a("r", (long)-5469698861082020296L, (long)l);
                                        
                                        object2 = itemStack2.isEmpty();
                                        if (callSite == null) break block42;
                                    
                                        {
                                            if (!object2) break block43;
                                            return 0;
                                        }
                                    }
                                    object2 = ZkmStringPool.a("\u00fd", (Object)AutoMend.x, (Object)new Object[0], (long)-5352070345744016348L, (long)l);
                                }
                                
                                if (callSite == null) break block44;
                            
                                {
                                    if (!object2) break block45;
                                    bl2 = AutoMend.x.F.a();
                                }
                                if (bl2) {
                                    boolean bl3 = itemStack2.isDamageableItem();
                                    if (bl3) {
                                        float f;
                                        float f2 = 1.0f - (float)itemStack2.getDamageValue() / (float)itemStack2.getMaxDamage();
                                        
                                        float f3 = f2 - AutoMend.x.G.a(new Object[0]).floatValue();
                                        f = f3 == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1);
                                    
                                        {
                                            if (f < 0) break block45;
                                            return -1;
                                        }
                                    }
                                }
                            }
                            object2 = false;
                        }
                        boolean bl4 = object2;
                        
                        itemStack = itemStack2;
                    
                        
                        object = itemStack.getDamageValue();
                        if (callSite == null) break block46;
                    
                        {
                            if (object < itemStack2.getMaxDamage() - 10) break block47;
                            return -1;
                        }
                    }
                    object = bl;
                }
                
                if (callSite == null) break block48;
            
                {
                    if (object != 0) break block49;
                    return 69420;
                }
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)x, (Object)objectArray2, (long)-5265574070252779789L, (long)l);
        }
        
        if (callSite == null) return object;
        if (object == 0) return -1;
        return 690420;
    
    }

    /*
     * Exception decompiling
     */
    private ResourceKey a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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

    private boolean h(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)6732524223494364993L, (long)l);
                
                bl = this.az;
                if (callSite == null) break block2;
                if (bl <= false) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] var1_1) {
        block32: {
            block33: {
                block31: {
                    block29: {
                        block30: {
                            block27: {
                                block28: {
                                    var2_2 = (Long)var1_1[0];
                                    var2_2 = AutoArmor.bb ^ var2_2;
                                    this.aA = true;
                                    var4_3 = ZkmStringPool.a("r", (long)5652739212391681117L, (long)var2_2);
                                    
                                    v0 = ((ClientPlayerEntityAccessor)AutoArmor.l.player).getLastSprinting();
                                    if (var4_3 == null) break block27;
                                
                                    {
                                        if (v0 == 0) break block28;
                                    }
                                    AutoArmor.l.player.connection.send((Packet)new ServerboundPlayerCommandPacket((Entity)AutoArmor.l.player, ServerboundPlayerCommandPacket.Action.STOP_SPRINTING));
                                    ((ClientPlayerEntityAccessor)AutoArmor.l.player).setLastSprinting(false);
                                }
                                v0 = this.H.a().booleanValue();
                            }
                            
                            if (var4_3 == null) break block29;
                        
                            {
                                if (v0 == 0) break block30;
                                v0 = AutoArmor.l.player.isUsingItem();
                                v7 = var4_3;
                                if (var2_2 < 0L) ** GOTO lbl49
                                if (v7 == null) break block29;
                            }
                            if (v0 != 0) {
                                AutoArmor.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.RELEASE_USE_ITEM, BlockPos.ZERO, Direction.DOWN));
                                AutoArmor.l.player.releaseUsingItem();
                            }
                        }
                        v0 = this.G.a().booleanValue();
                    }
                    
                    if (var2_2 <= 0L) break block31;
                    v7 = var4_3;
lbl49:
                    // 2 sources

                    if (v7 == null) break block31;
                
                    {
                        if (v0 == 0) break block32;
                        v11 = AutoArmor.l.player;
                        if (var4_3 == null) break block33;
                    }
                    cfr_temp_0 = v11.getDeltaMovement().length() - 0.0;
                    v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                }
                
                if (v0 <= 0) break block32;
                v11 = AutoArmor.l.player;
            
            }
            v11.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(AutoArmor.l.player.getX(), AutoArmor.l.player.getY(), AutoArmor.l.player.getZ(), AutoArmor.l.player.onGround(), AutoArmor.l.player.horizontalCollision));
        }
    }

    private void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        
        if (this.I.a().booleanValue()) {
            AutoArmor.l.player.resetAttackStrengthTicker();
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] objectArray) {
        boolean bl;
        long l;
        long l2;
        block18: {
            long l3;
            long l4;
            int n;
            int n2;
            block17: {
                block16: {
                    boolean bl2;
                    l2 = (Long)objectArray[0];
                    n2 = (Integer)objectArray[1];
                    n = (Integer)objectArray[2];
                    long l5 = l2 = bb ^ l2;
                    long l6 = l5 ^ 0x4E4665F0F0E4L;
                    l = l5 ^ 0x4FD89B2B76F1L;
                    l4 = l5 ^ 0x873EBD409E4L;
                    l3 = l5 ^ 0x78E270B6B472L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4265212983363139871L, (long)l2);
                    
                    bl2 = this.aA;
                
                    {
                        if (bl2) break block16;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l6;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4217933100117828836L, (long)l2);
                }
                
                if (n2 < 420) break block17;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = n;
                objectArray3[0] = l3;
                ClientComponent120.a(new Object[0]).a(new Object[]{n2 - 420}).e(objectArray3);
                break block18;
            
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = n2;
            objectArray4[0] = l4;
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = n;
            objectArray5[0] = l3;
            ClientComponent120.a(new Object[0]).b(objectArray4).e(objectArray5);
        }
        
        this.az = this.E.a(new Object[0]);
        bl = AntiCheat.x.M.a();
    
        {
            if (!bl) return;
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l;
        
        if (ClientComponent119.a(objectArray6)) return;
        AutoArmor.l.player.connection.send((Packet)new ServerboundContainerClosePacket(0));
        return;
    
    }

    /*
     * Exception decompiling
     */
    private void y(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[CATCHBLOCK], 8[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
    private boolean i(Object[] objectArray) {
        CallSite callSite;
        Object object;
        CallSite callSite2;
        long l;
        long l2;
        long l3;
        long l4;
        int n;
        block22: {
            block23: {
                n = (Integer)objectArray[0];
                l4 = (Long)objectArray[1];
                long l5 = l4 = bb ^ l4;
                l3 = l5 ^ 0x7EEEC04720AEL;
                l2 = l5 ^ 0x1D8D78337293L;
                l = l5 ^ 0x4D2F3C3389F9L;
                callSite2 = ZkmStringPool.a("r", (long)1478548244336629419L, (long)l4);
                
                object = ZkmStringPool.a("\u00fd", (Object)XCarry.x, (Object)new Object[0], (long)1525245237879389367L, (long)l4);
                if (callSite2 == null) break block22;
            
                {
                    if (object != false) break block23;
                    return false;
                }
            }
            object = true;
        }
        reference var12_8 = object;
        do {
            block24: {
                block25: {
                    if (var12_8 > 4) return false;
                    Slot slot = AutoArmor.l.player.inventoryMenu.getSlot((int)var12_8);
                    
                    callSite = callSite2;
                    if (l4 <= 0L) continue;
                    if (callSite == null) break block24;
                
                    {
                        boolean bl = slot.getItem().isEmpty();
                        if (callSite2 == null) return bl;
                        if (!bl) break block25;
                    }
                    int n2 = this.aA;
                    if (l4 > 0L) {
                        if (n2 == 0) {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l3;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)1530331730427939670L, (long)l4);
                        }
                        n2 = 0;
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l2;
                    objectArray3[0] = n;
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l;
                    objectArray4[0] = (int)var12_8;
                    ClientComponent120.a(new Object[n2]).d(objectArray3).a(objectArray4);
                    this.az = this.E.a(new Object[0]);
                    return true;
                }
                ++var12_8;
            }
            callSite = callSite2;
        } while (callSite != null);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void z(Object[] var1_1) {
        block77: {
            block78: {
                block76: {
                    block74: {
                        block75: {
                            block73: {
                                block72: {
                                    block71: {
                                        block70: {
                                            block69: {
                                                block68: {
                                                    block67: {
                                                        block66: {
                                                            var2_2 = (Long)var1_1[0];
                                                            v0 = var2_2 = AutoArmor.bb ^ var2_2;
                                                            var4_3 = v0 ^ 57983484532033L;
                                                            var6_4 = v0 ^ 93109571103632L;
                                                            var8_5 = v0 ^ 79432157237167L;
                                                            var10_6 = ZkmStringPool.a("r", (long)6844252586068483284L, (long)var2_2);
                                                            
                                                            v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)new Object[0], (long)6869593395337590472L, (long)var2_2);
                                                            if (var10_6 == null) break block66;
                                                        
                                                            {
                                                                if (v1 /* !! */  != false) return;
                                                            }
                                                            v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)6869593395337590472L, (long)var2_2);
                                                        }
                                                        
                                                        v4 = var10_6;
                                                        if (var2_2 > 0L) {
                                                            if (v4 == null) break block67;
                                                            if (v1 /* !! */  == false) {
                                                                return;
                                                            }
                                                        }
                                                        ** GOTO lbl38
                                                    
                                                        v6 = new Object[1];
                                                        v6[0] = var4_3;
                                                        v1 /* !! */  = (CallSite)ClientComponent114.b(v6);
                                                    }
                                                    
                                                    v4 = var10_6;
lbl38:
                                                    // 2 sources

                                                    if (var2_2 > 0L) {
                                                        if (v4 == null) break block68;
                                                        if (v1 /* !! */  != false) {
                                                            return;
                                                        }
                                                    }
                                                    ** GOTO lbl50
                                                
                                                    v1 /* !! */  = (CallSite)AutoArmor.l.player.isInWater();
                                                }
                                                
                                                v4 = var10_6;
lbl50:
                                                // 2 sources

                                                if (var2_2 > 0L) {
                                                    if (v4 == null) break block69;
                                                }
                                                ** GOTO lbl64
                                            
                                                {
                                                    if (v1 /* !! */  != false) return;
                                                }
                                                v1 /* !! */  = (CallSite)AutoArmor.l.player.isUnderWater();
                                            }
                                            
                                            v4 = var10_6;
lbl64:
                                            // 2 sources

                                            if (v4 == null) break block70;
                                        
                                            {
                                                if (v1 /* !! */  != false) return;
                                            }
                                            v1 /* !! */  = (CallSite)AutoArmor.l.player.isInLava();
                                        }
                                        if (v1 /* !! */  != false) {
                                            return;
                                        }
                                        
                                        v12 = this;
                                        if (var2_2 <= 0L || var10_6 == null) break block71;
                                    
                                        {
                                            if (ZkmStringPool.a("\u00fd", (Object)v12, (Object)new Object[0], (long)6815500338206204757L, (long)var2_2) != DoubleJumpBindMode.DoubleJump) return;
                                        }
                                        v12 = this;
                                    }
                                    
                                    if (v12.aB == false) return;
                                
                                    {
                                        v18 = AutoArmor.l.player;
                                        if (var2_2 <= 0L || var10_6 == null) break block72;
                                        if (v18.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) return;
                                    }
                                    v18 = AutoArmor.l.player;
                                }
                                
                                v19 = v18.isFallFlying();
                                v20 = var10_6;
                                if (var2_2 > 0L) {
                                    if (v20 == null) break block73;
                                }
                                ** GOTO lbl121
                            
                                {
                                    if (v19 != false) return;
                                }
                                v19 = AutoArmor.l.player.onGround();
                            }
                            
                            v20 = var10_6;
lbl121:
                            // 2 sources

                            if (v20 == null) break block74;
                        
                            {
                                if (v19 == false) break block75;
                                v27 = new Object[2];
                                v27[1] = 2500.0;
                                v27[0] = var8_5;
                                v19 = (int)this.aD.a(v27);
                                v28 = var10_6;
                                if (var2_2 < 0L) ** GOTO lbl155
                                if (v28 == null) break block74;
                            }
                            if (v19 == 0) return;
                        }
                        v29 = new Object[2];
                        v29[1] = 50.0;
                        v29[0] = var8_5;
                        v19 = (int)this.aE.a(v29);
                    }
                    
                    v28 = var10_6;
lbl155:
                    // 2 sources

                    if (var2_2 > 0L) {
                        if (v28 == null) break block76;
                    }
                    ** GOTO lbl169
                
                    {
                        if (v19 == false) return;
                    }
                    v19 = this.aF;
                }
                
                v28 = var10_6;
lbl169:
                // 2 sources

                if (v28 == null) break block77;
            
                {
                    if (v19 < 5) break block78;
                }
                this.aF = 0;
                this.aD.a(new Object[0]);
                return;
            }
            v19 = 0;
        }
        v34 = new Object[2];
        v34[1] = (boolean)v19;
        v34[0] = var6_4;
        ClientComponent114.b(v34);
        this.aC = true;
        ++this.aF;
        this.aE.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void A(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block5: {
                long l2 = (Long)objectArray[0];
                l = (l2 = bb ^ l2) ^ 0x384D213A32B7L;
                CallSite callSite = ZkmStringPool.a("r", (long)5178233114643269107L, (long)l2);
                
                bl = this.aC;
                if (callSite == null) break block5;
            
                {
                    if (!bl) break block6;
                }
                this.aC = false;
                bl = true;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = bl;
            objectArray2[0] = l;
            ClientComponent114.b(objectArray2);
        }
    }

    static {
        bb = 58792133163608L;
        fb = new HashMap(13);
        x = new AutoArmor();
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

