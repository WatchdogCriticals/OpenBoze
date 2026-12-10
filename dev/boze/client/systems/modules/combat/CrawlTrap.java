/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 */
package dev.boze.client.systems.modules.combat;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.MouseMode;
import dev.boze.client.enums.NCPGrimMode2;
import dev.boze.client.enums.ObsidianBlastProofMode;
import dev.boze.client.enums.StrictMode4;
import dev.boze.client.enums.TickPacketMode2;
import dev.boze.client.enums.VanillaPacketMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent130;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent150;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent36;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent95;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixininterfaces.IBlockHitResult;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.OptionBaseSubclass7;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.Surround;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.movement.Step;
import dev.boze.client.utils.AwaitPacketHelper;
import dev.boze.client.utils.EntityHelper15;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.data.SingletonHolder3;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.DoubleState2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.LongState21;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class CrawlTrap
extends Module {
    public static final CrawlTrap x;
    private final ClientComponent130 y;
    private final AwaitPacketHelper z;
    private final ValueSetting4 A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ToggleOption D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ValueSetting4 G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    private final ToggleOption K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final OptionBaseSubclass7 N;
    private final SlotComponent3 O;
    private HitResult[] P;
    private BlockHitResult Q;
    private ClientComponent11 R;
    private final LongState16 S;
    private final LongState16 T;
    private int U;
    private Entity V;
    public static Entity W;
    private int X;
    private static final long Y;
    private static final Map bb;

    private CrawlTrap() {
        long l;
        long l2 = l = Y ^ 0x78CA47A93391L;
        long l3 = l2 ^ 0x7BC8EFCB5AA2L;
        long l4 = l2 ^ 0x4FBFD4F56D47L;
        long l5 = l2 ^ 0x398DCDF881B2L;
        super("CrawlTrap", "Traps crawling players with blocks", HudGraphMode.Combat, l5);
        this.y = new ClientComponent130();
        this.z = new AwaitPacketHelper();
        this.A = new ValueSetting4("AutoDisable", "Auto disable settings");
        this.B = new ToggleOption("OnJump", false, l3, "Disable when you jump", (OptionBase)this.A);
        this.C = new ToggleOption("OnStep", false, l3, "Disable when you step", (OptionBase)this.A);
        this.D = new ToggleOption("OnTP", false, l3, "Disable when you teleport/chorus", (OptionBase)this.A);
        this.E = new ToggleOption("OnDeath", true, l3, "Disable when you die", (OptionBase)this.A);
        this.F = new ToggleOption("WhenDone", false, l3, "Disable when done trapping", (OptionBase)this.A);
        this.G = new ValueSetting4("Targets", "Entities to target");
        this.H = new ToggleOption("Custom", false, l3, "Manually pick target entities by type instead of the group toggles\n'.set crawltrap entities add <entity>' - Add an entity\n'.set crawltrap entities del <entity>' - Remove an entity\n'.set crawltrap entities list' - List entities\n'.set crawltrap entities clear' - Clear entities\n", (OptionBase)this.G);
        this.I = new ToggleOption("Players", true, "Target players", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = Y ^ 0xA22374CC1B9L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5243669931387085462L, (long)l);
                    
                    bl = this.H.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.G);
        this.J = new ToggleOption("Friends", false, "Target friends", l4, () -> {
            boolean bl;
            long l = Y ^ 0x18602BAD3B78L;
            long l2 = l ^ 0x1F87E5D98220L;
            CallSite callSite = ZkmStringPool.a("r", (long)5619278168518518699L, (long)l);
            
            bl = this.H.a();
            if (callSite != null) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5540105712950419465L, (long)l) == false) return false;
            }
            return true;
        }, this.G);
        this.K = new ToggleOption("Self", true, "Target yourself", l4, () -> {
            boolean bl;
            long l = Y ^ 0x199569599919L;
            long l2 = l ^ 0x1E72A72D2041L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1181440303906437686L, (long)l);
            
            bl = this.H.a();
            if (callSite != null) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1260047754442243480L, (long)l) == false) return false;
            }
            return true;
        }, this.G);
        this.L = new ToggleOption("Animals", false, "Target animals", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = Y ^ 0x1942757530FL;
                    CallSite callSite = ZkmStringPool.a("r", (long)2705737917239463900L, (long)l);
                    
                    bl = this.H.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.G);
        this.M = new ToggleOption("Monsters", false, "Target monsters", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = Y ^ 0x124B8281B3C2L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4232920122067783919L, (long)l);
                    
                    bl = this.H.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.G);
        this.N = new OptionBaseSubclass7("Entities", "Entities to target").a(new Object[]{CrawlTrap::a});
        this.O = new SlotComponent3(this, 75);
        this.P = null;
        this.Q = null;
        this.S = new LongState16();
        this.T = new LongState16();
        this.U = 0;
        this.V = null;
        this.X = 0;
        Bootstrap.d.subscribe(this.y);
        this.p = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.y.k}, (long)4928581694306498949L, (long)l);
        this.z.J.d(new Object[]{() -> false});
        this.z.K.d(new Object[]{() -> false});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        CrawlTrap crawlTrap;
        long l;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                l = l2 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5069386805042572299L, (long)l2);
                
                crawlTrap = this;
                if (callSite != null) break block5;
            
                if (crawlTrap.V == null) break block6;
                return ZkmStringPool.a("\u00fd", (Object)this.V.getName(), (long)-5157826982340674212L, (long)l2);
            }
            crawlTrap = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return super.b(objectArray2);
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
            block6: {
                long l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0x288D2387FEB3L;
                long l5 = l3 ^ 0x6DC56EF633CEL;
                l = l3 ^ 0x670AA43A382FL;
                CallSite callSite = ZkmStringPool.a("r", (long)-379796809992056598L, (long)l2);
                
                if (callSite != null) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    if (ClientComponent80.a(objectArray2)) break block6;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-431489584630601287L, (long)l2);
                return;
            }
            this.P = null;
            this.z.g.e(new Object[0]);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            this.z.c(objectArray4);
            this.V = null;
            W = null;
            this.X = 0;
        }
    }

    @Override
    public void l() {
        long l;
        long l2 = l = Y ^ 0x4201FD9A726FL;
        long l3 = l2 ^ 0x2203EF32C679L;
        long l4 = l2 ^ 0x65DB81FF0AB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = this;
        ClientComponent124.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        this.z.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(DoubleState2 doubleState2) {
        Object object;
        long l;
        long l2;
        block7: {
            l2 = Y ^ 0x45CE55F7EAC8L;
            l = l2 ^ 0x6A4BC0E29842L;
            CallSite callSite = ZkmStringPool.a("r", (long)-7184382601434647013L, (long)l2);
            
            object = this.C.a();
            if (callSite != null) break block7;
        
            {
                if (!object) return;
            }
            object = ZkmStringPool.a("\u00fd", (Object)Step.x, (Object)new Object[0], (long)-6937629836379572699L, (long)l2);
        }
        
        if (!object) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7137562999771197624L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState12 moduleState12) {
        block10: {
            boolean bl;
            long l;
            long l2;
            block9: {
                l2 = Y ^ 0x9E1BA5AAB50L;
                l = l2 ^ 0x26642F4FD9DAL;
                CallSite callSite = ZkmStringPool.a("r", (long)-2462415417989073021L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite != null) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.E.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2492174584929333552L, (long)l2);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        int n;
        long l;
        long l2;
        block25: {
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
            CallSite callSite;
            block24: {
                block23: {
                    Packet packet;
                    long l3;
                    block22: {
                        long l4 = l2 = Y ^ 0x5C1581ED48BFL;
                        l = l4 ^ 0x739014F83A35L;
                        l3 = l4 ^ 0x36D85989F748L;
                        Packet packet2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)4484718596582741100L, (long)l2);
                        
                        packet = packet2;
                        if (callSite != null) break block22;
                    
                        {
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    
                    n = this.D.a().booleanValue();
                    if (callSite != null) break block23;
                
                    {
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    n = ClientComponent80.a(objectArray) ? 1 : 0;
                }
                
                if (callSite != null) break block24;
            
                {
                    if (n == 0) return;
                }
                n = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)4556716144036328099L, (long)l2).contains(Relative.X) ? 1 : 0;
            }
            
            if (callSite != null) break block25;
        
            {
                if (n == 0) return;
            }
            double d = CrawlTrap.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)4461391903169097799L, (long)l2).position()) - Options.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4505096747486293311L, (long)l2);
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
    public void a(SingletonHolder2 var1_1) {
        block35: {
            block34: {
                v0 = var2_2 = CrawlTrap.Y ^ 139024724612350L;
                var4_3 = v0 ^ 100866508322751L;
                var6_4 = v0 ^ 70290343489298L;
                var8_5 = v0 ^ 98592236121122L;
                var10_6 = v0 ^ 95801328431476L;
                var12_7 = v0 ^ 104788984168619L;
                var14_8 = ZkmStringPool.a("r", (long)2485364300359206957L, (long)var2_2);
                
                v1 = this;
            
                {
                    if (!v1.z.a()) break block34;
                    return;
                }
            }
            
            if (this.R != null) {
            }
            ** GOTO lbl103
        
            v5 = new Object[3];
            v5[2] = this.z.M;
            v5[1] = var6_4;
            v5[0] = (ObsidianBlastProofMode)this.z.L.a();
            v6 = new Object[2];
            v6[1] = var4_3;
            v6[0] = LongState21.a(v5);
            var15_9 = ClientComponent118.i(v6);
            
            v7 = var15_9;
            v8 = -1;
        
            {
                if (v7 == v8) break block35;
                v12 = CrawlTrap.l.player.getInventory().getSelectedSlot();
            }
            
            if (v12 != var15_9) {
            }
            ** GOTO lbl90
        
            {
                v17 = new Object[2];
                v17[1] = this.z.i.d(new Object[0]) * 50.0;
                v17[0] = var10_6;
                v18 = this.S.a(v17);
                if (!v18) break block35;
            }
            v19 = new Object[4];
            v19[3] = var15_9;
            v19[2] = var12_7;
            v19[1] = 75;
            v19[0] = this;
            v20 = ClientComponent124.a(v19);
            
            if (!v20) break block35;
            this.S.a(new Object[0]);
            v21 = this;
        
            
            v21.z.i.e(new Object[0]);
            break block35;
lbl90:
            // 1 sources

            v23 = new Object[4];
            v23[3] = var15_9;
            v23[2] = var12_7;
            v23[1] = 75;
            v23[0] = this;
            ClientComponent124.a(v23);
        
        }
        
        return;
lbl103:
        // 1 sources

        v25 = new Object[2];
        v25[1] = var8_5;
        v25[0] = this;
        ClientComponent124.a(v25);
        v26 = this;
    
        v26.S.a(new Object[0]);
    }

    /*
     * Exception decompiling
     */
    private boolean a(Object[] var1_1) {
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        ClientComponent11 clientComponent11;
        GhostRotations ghostRotations;
        long l;
        long l2;
        block33: {
            CrawlTrap crawlTrap;
            block34: {
                block31: {
                    CrawlTrap crawlTrap2;
                    block32: {
                        CallSite callSite;
                        block29: {
                            block30: {
                                l2 = (Long)objectArray[0];
                                long l3 = l2 = Y ^ l2;
                                l = l3 ^ 0x4986072CAB21L;
                                long l4 = l3 ^ 0x1ECD1D1DAC1L;
                                CallSite callSite2 = ZkmStringPool.a("r", (long)1132296147243378150L, (long)l2);
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = this.z.h;
                                objectArray2[1] = this.z.g;
                                objectArray2[0] = this.z.e;
                                ClientComponent95.a.a(objectArray2);
                                callSite = callSite2;
                                
                                crawlTrap2 = this;
                                if (callSite != null) break block29;
                            
                                {
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l4;
                                    if (ZkmStringPool.a("\u00fd", (Object)crawlTrap2, (Object)objectArray3, (long)897119772666315330L, (long)l2) != false) break block30;
                                }
                                this.R = null;
                                return false;
                            }
                            crawlTrap2 = this;
                        }
                        
                        if (callSite != null) break block31;
                    
                        {
                            if (crawlTrap2.P == null) break block32;
                            if (this.P.length == 0) break block32;
                        }
                        crawlTrap = this;
                        if (l2 <= 0L) break block33;
                        if (crawlTrap.P[0] instanceof BlockHitResult) break block34;
                    }
                    crawlTrap2 = this;
                }
                crawlTrap2.R = null;
                return false;
            }
            crawlTrap = this;
        }
        
        crawlTrap.Q = (BlockHitResult)this.P[0];
        ghostRotations = GhostRotations.x;
    
        {
            clientComponent11 = ghostRotations.O == null ? new ClientComponent11((Entity)CrawlTrap.l.player) : GhostRotations.x.O;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.Q.getLocation();
        objectArray4[0] = CrawlTrap.l.player.getEyePosition();
        ClientComponent11 clientComponent112 = VectorHelper.a(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.z.f.a();
        objectArray5[1] = l;
        objectArray5[0] = clientComponent112;
        this.R = clientComponent11.e(objectArray5);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(BooleanState2 booleanState2) {
        Object object;
        long l;
        int n;
        block13: {
            AwaitPacketHelper awaitPacketHelper;
            CallSite callSite;
            long l2;
            long l3;
            block12: {
                long l4 = l3 = Y ^ 0x6E9D835A36FFL;
                l2 = l4 ^ 0x569D6C463C25L;
                long l5 = l4 ^ 0x765F44B91C24L;
                n = (int)(l5 >>> 32);
                l = l5 << 32 >>> 32;
                callSite = ZkmStringPool.a("r", (long)4646827807799798316L, (long)l3);
                
                awaitPacketHelper = this.z;
                if (callSite != null) break block12;
            
                {
                    if (awaitPacketHelper.a()) return;
                }
                awaitPacketHelper = this.z;
            }
            
            if (awaitPacketHelper.d.a() == MouseMode.Mouse) return;
        
            {
                object = booleanState2.a(new Object[0]);
                if (callSite != null) break block13;
            }
            if (object) {
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4863462204843451898L, (long)l3);
        }
        if (!object) {
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = n;
        objectArray[0] = clientComponent11 -> {
            boolean bl;
            BlockHitResult blockHitResult;
            long l;
            block14: {
                BlockHitResult blockHitResult2;
                block15: {
                    CallSite callSite;
                    block12: {
                        block13: {
                            long l2 = l = Y ^ 0x3819ED92A90CL;
                            long l3 = l2 ^ 0x6CB35C48CB88L;
                            long l4 = l2 ^ 0x56333EEB3CACL;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = true;
                            objectArray2[2] = clientComponent11;
                            objectArray2[1] = l4;
                            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray, (long)-2426374863775486445L, (long)l);
                            blockHitResult2 = ClientComponent151.b(objectArray2);
                            callSite = ZkmStringPool.a("r", (long)-2337491621977197089L, (long)l);
                            
                            blockHitResult = blockHitResult2;
                            if (callSite != null) break block12;
                        
                            if (blockHitResult.getType() != HitResult.Type.MISS) break block13;
                            return false;
                        }
                        blockHitResult = blockHitResult2;
                    }
                    
                    if (callSite != null) break block14;
                
                    if (blockHitResult.getBlockPos() == this.Q.getBlockPos()) break block15;
                    return false;
                }
                blockHitResult = blockHitResult2;
            }
            
            bl = blockHitResult.getDirection() == this.Q.getDirection();
        
            return bl;
        };
        booleanState2.a(new Object[]{this.R.c(objectArray)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(ModuleState4 moduleState4) {
        AwaitPacketHelper awaitPacketHelper;
        boolean bl;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        block41: {
            Screen screen;
            boolean bl2;
            long l8 = l7 = Y ^ 0x742356A37012L;
            long l9 = l8 ^ 0x1EEE8EC7CFE5L;
            l6 = l8 ^ 0x4C23B9BF7AC8L;
            l5 = l8 ^ 0x6377B36EB4A6L;
            l4 = l8 ^ 0x13E61688063AL;
            l3 = l8 ^ 0x2089E7791296L;
            l2 = l8 ^ 0x1A0985DAE5B2L;
            l = l8 ^ 0x2386BB2A546EL;
            CallSite callSite = ZkmStringPool.a("r", (long)473374921434148033L, (long)l7);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l9;
            bl2 = ClientComponent80.a(objectArray);
        
            {
                if (!bl2) return;
            }
            if (moduleState4.a(new Object[0])) {
                return;
            }
            
            screen = CrawlTrap.l.gui.screen();
        
            {
                if (screen == null) break block41;
            }
            
            if (!(CrawlTrap.l.gui.screen() instanceof ClickGuiScreen)) {
                return;
            }
        
        }
        
        bl = this.z.a();
    
        
        if (bl) return;
    
        {
            awaitPacketHelper = this.z;
        }
        
        if (awaitPacketHelper.d.a() == MouseMode.Normal) {
            return;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l6;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)401778751739929367L, (long)l7) == false) {
            return;
        }
    
        ClientComponent11 clientComponent11 = new ClientComponent11((Entity)CrawlTrap.l.player);
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        ClientComponent11 clientComponent112 = this.R.b(objectArray);
        ClientComponent11 clientComponent113 = clientComponent112.h(new Object[]{clientComponent11});
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = clientComponent113;
        objectArray2[0] = l4;
        Pair[] pairArray = ClientComponent11.a(objectArray2);
        Pair pair = pairArray[0];
        Pair[] pairArray2 = pairArray;
        int n = pairArray2.length;
        int n2 = 0;
        while (true) {
            block42: {
                BlockHitResult blockHitResult;
                Pair pair2;
                block43: {
                    BlockHitResult blockHitResult2;
                    if (n2 >= n) {
                        moduleState4.d += ((Double)pair.getFirst()).doubleValue();
                        moduleState4.e += ((Double)pair.getSecond()).doubleValue();
                        moduleState4.b(new Object[]{true});
                        return;
                    }
                    pair2 = pairArray2[n2];
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l3;
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = pair2;
                    objectArray4[1] = clientComponent11;
                    objectArray4[0] = l;
                    Object[] objectArray5 = new Object[4];
                    objectArray5[3] = true;
                    objectArray5[2] = ClientComponent11.l(objectArray4);
                    objectArray5[1] = l2;
                    objectArray5[0] = (double)ZkmStringPool.a("r", (Object)objectArray3, (long)526222760419555085L, (long)l7);
                    blockHitResult = ClientComponent151.b(objectArray5);
                    
                    
                    blockHitResult2 = blockHitResult;
                
                
                    {
                        if (blockHitResult2.getType() == HitResult.Type.MISS) break block42;
                    }
                    
                    
                    if (blockHitResult.getBlockPos() == this.Q.getBlockPos()) break block43;
                    break block42;
                
                
                }
                if (blockHitResult.getDirection() == this.Q.getDirection()) {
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
    @EventHandler(priority=78)
    public void a(ClientComponent5 var1_1) {
        block35: {
            v0 = var2_2 = CrawlTrap.Y ^ 80163934951454L;
            var4_3 = v0 ^ 75234877617889L;
            var6_4 = v0 ^ 94096739831093L;
            var8_5 = v0 ^ 81430909137642L;
            var10_6 = v0 ^ 89559321815623L;
            var12_7 = v0 ^ 45953760509020L;
            var14_8 = v0 ^ 139899520698387L;
            var16_9 = v0 ^ 78634290936810L;
            var18_10 = v0 ^ 78729755659099L;
            var20_11 = ZkmStringPool.a("r", (long)-5864250556300163891L, (long)var2_2);
            
            if (this.z.b()) {
                return;
            }
        
            v2 = new Object[1];
            v2[0] = var6_4;
            this.z.e(v2);
            v3 = new Object[1];
            v3[0] = var4_3;
            v4 = new Object[3];
            v4[2] = this.z.d(new Object[0]);
            v4[1] = var10_6;
            v4[0] = this.z.a((Object[])v3).interactMode;
            
            if (var1_1.b(v4)) {
                return;
            }
        
            v6 = new Object[1];
            v6[0] = var8_5;
            
            if (ZkmStringPool.a("r", (Object)v6, (long)-5812254060978572284L, (long)var2_2) != false) {
                return;
            }
        
            
            
            if (this.U <= 0) break block35;
        
            --this.U;
            return;
        
        }
        v10 = new Object[1];
        v10[0] = var16_9;
        
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-5955883209938246807L, (long)var2_2) == false) {
            return;
        }
    
        
        if (this.z.d(new Object[0]) == false) return;
    
        var21_12 = 0;
        while (var21_12 < this.P.length) {
            block37: {
                block36: {
                    var22_13 = this.P[var21_12];
                    var23_14 = var22_13.getLocation();
                    var24_15 = false;
                    
                    if (!(var22_13 instanceof BlockHitResult)) break block36;
                
                    var25_16 = (BlockHitResult)var22_13;
                    var26_17 = var25_16.getBlockPos();
                    var27_18 = ((IBlockHitResult)var25_16).boze$getAttack();
                    if (var27_18 == null) ** GOTO lbl-1000
                    var28_19 = Surround.S.makeBoundingBox(var27_18);
                    
                    if (var28_19.contains(CrawlTrap.l.player.getEyePosition())) break block37;
                
                    var23_14 = var27_18;
                    var24_15 = true;
                    
                    break block36;
                
lbl-1000:
                    // 1 sources

                    {
                        if (!CrawlTrap.l.level.getBlockState(var26_17).isAir()) break block36;
                        v18 = new Object[1];
                        v18[0] = var4_3;
                        v19 = this.z.a(v18) == NCPGrimMode2.Grim;
                    }
                    
                    v20 = new Object[2];
                    v20[1] = v19;
                    v20[0] = var14_8;
                    if (ZkmStringPool.a("r", (Object)v20, (long)-6024584753158863106L, (long)var2_2) == false) break block36;
                    break block37;
                
                }
                v23 = new Object[2];
                v23[1] = var23_14;
                v23[0] = var18_10;
                var1_1.c(v23);
                this.X = var21_12;
                v24 = new Object[3];
                v24[2] = var24_15;
                v24[1] = var1_1;
                v24[0] = var12_7;
                this.z.d(v24);
                return;
            }
            ++var21_12;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=76)
    public void a(ClientComponent8 var1_1) {
        block183: {
            block193: {
                block185: {
                    block184: {
                        block182: {
                            block181: {
                                block192: {
                                    block180: {
                                        v0 = var2_2 = CrawlTrap.Y ^ 88427846654488L;
                                        var4_3 = v0 ^ 28731776617495L;
                                        var6_4 = v0 ^ 129335714773337L;
                                        var8_5 = v0 ^ 15709173987690L;
                                        var10_6 = v0 ^ 53251769363982L;
                                        var12_7 = v0 ^ 55830010906145L;
                                        var14_8 = v0 ^ 19723559657972L;
                                        var16_9 = v0 ^ 58244892218779L;
                                        var18_10 = v0 ^ 4488712391549L;
                                        var20_11 = v0 ^ 5248579614876L;
                                        var22_12 = v0 ^ 119116038558116L;
                                        var24_13 = v0 ^ 27676965846220L;
                                        var26_14 = v0 ^ 133302851108754L;
                                        var28_15 = v0 ^ 8297132806092L;
                                        var30_16 = v0 ^ 102155068978407L;
                                        var32_17 = v0 ^ 63133683129586L;
                                        var34_18 = v0 ^ 56443208828161L;
                                        var36_19 = v0 ^ 3299815617359L;
                                        var38_20 = v0 ^ 26102467242902L;
                                        var40_21 = v0 ^ 3476460107487L;
                                        var42_22 = v0 ^ 114043419544085L;
                                        var44_23 = v0 ^ 135146842942965L;
                                        var46_24 = v0 ^ 85755305797485L;
                                        var48_25 = v0 ^ 78303216050940L;
                                        var50_26 = v0 ^ 68472064888760L;
                                        var56_27 = ZkmStringPool.a("r", (long)3214417520503621323L, (long)var2_2);
                                        
                                        v1 = this.z.c.a();
                                    
                                        {
                                            if (!v1) break block180;
                                        }
                                        
                                        if (!this.z.a()) break block180;
                                    
                                        v5 = true;
                                        break block192;
                                    }
                                    v5 = false;
                                }
                                
                                v6 = new Object[2];
                                v6[1] = var34_18;
                                v6[0] = v5;
                                v7 = ZkmStringPool.a("r", (Object)v6, (long)3359918177751905060L, (long)var2_2);
                            
                                {
                                    if (v7 != false) return;
                                }
                                v10 = new Object[1];
                                v10[0] = var30_16;
                                v11 = new Object[3];
                                v11[2] = this.z.d(new Object[0]);
                                v11[1] = this.z.a((Object[])v10).type;
                                v11[0] = var40_21;
                                if (var1_1.b(v11)) {
                                    return;
                                }
                                
                                v12 = this;
                            
                                {
                                    if (v12.P != null) break block181;
                                    return;
                                }
                            }
                            
                            v15 = this.z.h(new Object[0]);
                        
                            {
                                if (!v15) break block182;
                            }
                            this.P = null;
                            this.X = 0;
                            return;
                        }
                        
                        
                        if (!this.z.b()) break block183;
                    
                    
                        {
                            v24 = new Object[1];
                            v24[0] = var24_13;
                            this.z.a(v24);
                        }
                        if (this.Q == null || this.R == null) {
                            
                            v25 = this.z;
                        
                            {
                                v28 = new Object[1];
                                v28[0] = var12_7;
                                if (v25.e(v28) != false) return;
                            }
                            v29 = new Object[1];
                            v29[0] = var10_6;
                            this.z.c(v29);
                            return;
                        }
                        v30 = new Object[3];
                        v30[2] = this.z.M;
                        v30[1] = var14_8;
                        v30[0] = (ObsidianBlastProofMode)this.z.L.a();
                        v31 = new Object[2];
                        v31[1] = var6_4;
                        v31[0] = LongState21.a(v30);
                        var57_28 = ClientComponent118.i(v31);
                        
                        v32 = var57_28;
                    
                        {
                            if (v32 == -1) break block184;
                            if (CrawlTrap.l.player.getInventory().getSelectedSlot() == var57_28) break block185;
                        }
                    }
                    v38 = new Object[1];
                    v38[0] = var12_7;
                    
                    if (!this.z.e(v38)) {
                        v39 = new Object[1];
                        v39[0] = var10_6;
                        this.z.c(v39);
                    }
                
                    this.P = null;
                    this.Q = null;
                    this.T.a(new Object[0]);
                    return;
                }
                
                v41 = GhostRotations.x;
            
                {
                    var58_30 = v41.O == null ? new ClientComponent11((Entity)CrawlTrap.l.player) : GhostRotations.x.O;
                }
                v44 = new Object[1];
                v44[0] = var20_11;
                v45 = new Object[4];
                v45[3] = true;
                v45[2] = var58_30;
                v45[1] = var50_26;
                v45[0] = (double)ZkmStringPool.a("r", (Object)v44, (long)3262753063626628359L, (long)var2_2);
                var59_32 = ClientComponent151.b(v45);
                
                v46 = new Object[3];
                v46[2] = var28_15;
                v46[1] = var59_32;
                v46[0] = this.Q;
                v47 = ClientComponent36.a(v46);
            
                {
                    if (!v47) ** GOTO lbl-1000
                    v56 = this;
                }
                v57 = new Object[2];
                v57[1] = this.z.j.d(new Object[0]) * 50.0;
                v57[0] = var26_14;
                if (v56.T.a(v57)) {
                    v58 = new Object[2];
                    v58[1] = var8_5;
                    v58[0] = this.Q;
                    if (this.z.c(v58)) {
                        ((KeyBindingAccessor)CrawlTrap.l.options.keyUse).setClickCount(1);
                        v59 = new Object[1];
                        v59[0] = var18_10;
                        this.z.b(v59);
                        this.T.a(new Object[0]);
                        this.z.j.e(new Object[0]);
                        v60 = new Object[2];
                        v60[1] = this.Q;
                        v60[0] = var44_23;
                        this.y.a(v60);
                    }
                }
                break block193;
lbl-1000:
                // 1 sources

                {
                    v61 = this;
                }
                v62 = new Object[1];
                v62[0] = var12_7;
                
                if (!v61.z.e(v62)) {
                    v63 = new Object[1];
                    v63[0] = var10_6;
                    this.z.c(v63);
                }
            
                this.T.a(new Object[0]);
            }
            this.P = null;
            this.Q = null;
            return;
        }
        for (var57_29 = 0; var57_29 < this.P.length; ++var57_29) {
            block191: {
                block190: {
                    block187: {
                        block189: {
                            block188: {
                                block194: {
                                    block186: {
                                        var58_31 = this.P[var57_29];
                                        
                                        if (var58_31.getType() != HitResult.Type.BLOCK) continue;
                                    
                                        v66 = new Object[3];
                                        v66[2] = this.z.M;
                                        v66[1] = var14_8;
                                        v66[0] = (ObsidianBlastProofMode)this.z.L.a();
                                        v67 = new Object[1];
                                        v67[0] = var32_17;
                                        v68 = new Object[3];
                                        v68[2] = this.z.a(v67);
                                        v68[1] = LongState21.a(v66);
                                        v68[0] = var46_24;
                                        var59_33 = ClientComponent118.h(v68);
                                        
                                        if (var59_33 == -1) {
                                            break;
                                        }
                                    
                                        var60_41 = (BlockHitResult)var58_31;
                                        var61_42 = var60_41.getBlockPos();
                                        var62_43 = CrawlTrap.l.level.getBlockState(var61_42).isAir();
                                        if (!var62_43) {
                                            var61_42 = var61_42.relative(var60_41.getDirection());
                                        }
                                        
                                        v70 = this.O;
                                        v71 = new Object[1];
                                        v71[0] = var32_17;
                                        v72 = this.z.a(v71);
                                        v73 = var59_33;
                                        v74 = this.z.v.a();
                                    
                                        {
                                            if (!v74) break block186;
                                        }
                                        
                                        if (!this.z.v.e(new Object[0])) break block186;
                                    
                                        v78 = true;
                                        break block194;
                                    }
                                    v78 = false;
                                }
                                
                                v79 = new Object[4];
                                v79[3] = v78;
                                v79[2] = v73;
                                v79[1] = var38_20;
                                v79[0] = v72;
                                v80 = v70.b(v79);
                            
                                {
                                    if (!v80) break;
                                }
                                
                                
                                if (!this.z.d(new Object[0])) break block187;
                            
                            
                                {
                                    if (!var62_43) break block188;
                                }
                                v89 = new Object[1];
                                v89[0] = var30_16;
                                
                                v90 = new Object[2];
                                v90[1] = this.z.a(v89) == NCPGrimMode2.Grim;
                                v90[0] = var42_22;
                                if (ZkmStringPool.a("r", (Object)v90, (long)3342366441990374648L, (long)var2_2) != false) break block189;
                            
                            }
                            
                            v92 = this.X;
                        
                            {
                                if (var57_29 <= v92) break block189;
                                v96 = new Object[2];
                                v96[1] = var60_41.getLocation();
                                v96[0] = var36_19;
                                ** if (this.z.b((Object[])v96)) goto lbl-1000
                            }
lbl-1000:
                            // 1 sources

                            {
                                break;
                            }
lbl-1000:
                            // 1 sources

                            {
                                break block187;
                            }
                        }
                        
                        v97 = this.X;
                    
                        if (var57_29 != v97 && (var63_45 = ((IBlockHitResult)var60_41).boze$getAttack()) != null) {
                            var64_35 = Surround.S.makeBoundingBox(var63_45);
                            
                            v99 = var64_35.contains(CrawlTrap.l.player.getEyePosition());
                        
                            {
                                if (v99) break block187;
                                v105 = new Object[2];
                                v105[1] = var63_45;
                                v105[0] = var36_19;
                                v106 = this.z.b(v105);
                            }
                            if (!v106) break;
                        }
                    }
                    var63_44 = false;
                    v107 = new Object[3];
                    v107[2] = var60_41;
                    v107[1] = var16_9;
                    v107[0] = this.z;
                    var64_34 = ClientComponent150.b(v107);
                    
                    if (!var64_34 || this.z.F.a() != StrictMode4.On) break block190;
                
                    var63_44 = true;
                }
                var65_36 = new AABB(var61_42);
                
                if (CrawlTrap.l.level.getEntitiesOfClass(EndCrystal.class, var65_36, (Predicate<EndCrystal>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.entity.boss.enderdragon.EndCrystal ), (Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;)Z)()).isEmpty()) break block191;
            
                var63_44 = true;
            }
            
            if (CrawlTrap.l.level.getBlockState(var60_41.getBlockPos()).isAir()) {
            }
            ** GOTO lbl-1000
        
            {
                v113 = var60_41;
                v114 = var59_33 == -2;
            }
            
            v115 = new Object[3];
            v115[2] = var22_12;
            v115[1] = v114;
            v115[0] = v113;
            ZkmStringPool.a("r", (Object)v115, (long)3189656277076092666L, (long)var2_2);
        
lbl-1000:
            // 1 sources

            {
                v118 = var1_1;
                v119 = this;
                v120 = VanillaPacketMode.Packet;
                v121 = this.z.w.a();
                v122 = this.z.D.a() != TickPacketMode2.Off;
            }
            
            v123 = var60_41;
            v124 = var59_33 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        
            var52_37 = v124;
            var53_38 = v123;
            var54_39 = v122;
            var55_40 = v121;
            v126 = new Object[7];
            v126[6] = var52_37;
            v126[5] = var53_38;
            v126[4] = var54_39;
            v126[3] = var55_40;
            v126[2] = var48_25;
            v126[1] = v120;
            v126[0] = v119;
            v118.e(v126);
            
            ClientComponent131.a.put(var61_42, System.currentTimeMillis());
            v127 = new Object[2];
            v127[1] = var60_41;
            v127[0] = var44_23;
            this.y.a(v127);
            this.U = this.z.b(new Object[0]);
        
            {
                if (!var63_44) continue;
            }
            ClientComponent131.a.remove(var61_42);
        }
        v130 = new Object[1];
        v130[0] = var4_3;
        this.O.a(v130);
        this.P = null;
        this.X = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] var1_1) {
        block20: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (var2_2 = CrawlTrap.Y ^ var2_2) ^ 111452537157519L;
            var7_4 = new ArrayList<E>();
            var6_5 = ZkmStringPool.a("r", (long)-2645876966233738985L, (long)var2_2);
            for (Entity var9_7 : CrawlTrap.l.level.entitiesForRendering()) {
                block30: {
                    block28: {
                        block29: {
                            block26: {
                                block27: {
                                    block24: {
                                        block25: {
                                            block22: {
                                                block23: {
                                                    block21: {
                                                        
                                                        v0 /* !! */  = var9_7;
                                                        if (var2_2 < 0L || var6_5 != null) break block20;
                                                    
                                                        {
                                                            v3 /* !! */  = v0 /* !! */  instanceof LivingEntity;
                                                            v4 = var6_5;
                                                            if (var2_2 <= 0L) ** GOTO lbl30
                                                            if (v4 != null) break block21;
                                                        }
                                                        if (v3 /* !! */  == 0 && var2_2 >= 0L) continue;
                                                        v5 = new Object[2];
                                                        v5[1] = var9_7;
                                                        v5[0] = var4_3;
                                                        v3 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-2661703298090520859L, (long)var2_2);
                                                    }
                                                    
                                                    v4 = var6_5;
lbl30:
                                                    // 2 sources

                                                    if (var2_2 > 0L) {
                                                        if (v4 != null) break block22;
                                                        if (v3 /* !! */  != 0) break block23;
                                                    }
                                                    ** GOTO lbl43
                                                
                                                    if (var2_2 >= 0L) continue;
                                                }
                                                v3 /* !! */  = (cfr_temp_0 = var9_7.getEyePosition().distanceTo(CrawlTrap.l.player.getEyePosition()) - (this.z.o.a(new Object[0]) + 2.5)) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                            }
                                            
                                            v4 = var6_5;
lbl43:
                                            // 2 sources

                                            if (var2_2 >= 0L) {
                                                if (v4 != null) break block24;
                                                if (v3 /* !! */  <= 0) break block25;
                                            }
                                            ** GOTO lbl56
                                        
                                            if (var2_2 >= 0L) continue;
                                        }
                                        v3 /* !! */  = (int)((LivingEntity)var9_7).isDeadOrDying();
                                    }
                                    
                                    v4 = var6_5;
lbl56:
                                    // 2 sources

                                    if (var2_2 > 0L) {
                                        if (v4 != null) break block26;
                                        if (v3 /* !! */  == 0) break block27;
                                    }
                                    ** GOTO lbl69
                                
                                    if (var2_2 >= 0L) continue;
                                }
                                v3 /* !! */  = (cfr_temp_1 = ((LivingEntity)var9_7).getHealth() + ((LivingEntity)var9_7).getAbsorptionAmount() - 0.0f) == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                            }
                            
                            v4 = var6_5;
lbl69:
                            // 2 sources

                            if (var2_2 >= 0L) {
                                if (v4 != null) break block28;
                                if (v3 /* !! */  > 0) break block29;
                            }
                            ** GOTO lbl82
                        
                            if (var2_2 >= 0L) continue;
                        }
                        v3 /* !! */  = (int)((LivingEntity)var9_7).isVisuallySwimming();
                    }
                    
                    v4 = var6_5;
lbl82:
                    // 2 sources

                    if (v4 != null) continue;
                    if (v3 /* !! */  != 0) break block30;
                
                    if (var2_2 >= 0L) continue;
                }
                v3 /* !! */  = (int)var7_4.add((LivingEntity)var9_7);
            }
            v0 /* !! */  = var7_4.stream().sorted(Comparator.comparing((Function<LivingEntity, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getTargets$0(net.minecraft.world.entity.LivingEntity ), (Lnet/minecraft/world/entity/LivingEntity;)Ljava/lang/Float;)())).collect(Collectors.toList());
        }
        return (List)v0 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(EntityType entityType) {
        boolean bl;
        EntityType entityType2;
        CallSite callSite;
        long l;
        long l2;
        long l3;
        block13: {
            long l4 = l3 = Y ^ 0x708AD0CC7BAFL;
            l2 = l4 ^ 0x6E1956EBCA69L;
            l = l4 ^ 0x18003BF8055EL;
            callSite = ZkmStringPool.a("r", (long)949352777069766524L, (long)l3);
            
            entityType2 = entityType;
            if (callSite != null) break block13;
        
            {
                if (entityType2 == EntityTypes.PLAYER) return true;
            }
            entityType2 = entityType;
        }
        
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = entityType2;
        bl = EntityHelper15.c(objectArray);
        if (callSite != null) return bl;
    
        {
            if (bl) return true;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = entityType;
            if (!EntityHelper15.d(objectArray)) return false;
        }
        return true;
    }

    private boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = Y ^ l) ^ 0x5D0E6C44C5C6L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.N.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] var1_1) {
        block100: {
            block98: {
                block99: {
                    block92: {
                        block93: {
                            block97: {
                                block95: {
                                    block96: {
                                        block94: {
                                            block86: {
                                                block87: {
                                                    block101: {
                                                        block90: {
                                                            block91: {
                                                                block88: {
                                                                    block89: {
                                                                        block102: {
                                                                            block103: {
                                                                                block84: {
                                                                                    block85: {
                                                                                        var3_2 = (Long)var1_1[0];
                                                                                        var2_3 = (Entity)var1_1[1];
                                                                                        v0 = var3_2 = CrawlTrap.Y ^ var3_2;
                                                                                        var5_4 = v0 ^ 55804479079600L;
                                                                                        var7_5 = v0 ^ 57476147744380L;
                                                                                        var9_6 = v0 ^ 67656553165480L;
                                                                                        var11_7 = v0 ^ 102780440300151L;
                                                                                        var13_8 = v0 ^ 136915737585365L;
                                                                                        var15_9 = ZkmStringPool.a("r", (long)6856632815115007351L, (long)var3_2);
                                                                                        
                                                                                        v1 = new Object[2];
                                                                                        v1[1] = var2_3;
                                                                                        v1[0] = var5_4;
                                                                                        v2 /* !! */  = ZkmStringPool.a("r", (Object)v1, (long)6708961123146744495L, (long)var3_2);
                                                                                        if (var15_9 != null) break block84;
                                                                                    
                                                                                        {
                                                                                            if (v2 /* !! */  != false) break block85;
                                                                                            return false;
                                                                                        }
                                                                                    }
                                                                                    v2 /* !! */  = (CallSite)this.H.a();
                                                                                }
                                                                                
                                                                                v5 = var15_9;
                                                                                if (var3_2 >= 0L) {
                                                                                    if (v5 != null) break block86;
                                                                                }
                                                                                ** GOTO lbl150
                                                                            
                                                                                {
                                                                                    if (v2 /* !! */  == false) break block87;
                                                                                    v14 = var2_3 instanceof Player;
                                                                                    if (var15_9 != null) return v14;
                                                                                }
                                                                                if (!v14) break block101;
                                                                                v15 = var2_3;
                                                                                if (var3_2 < 0L) break block102;
                                                                                if (v15 != CrawlTrap.l.player) break block103;
                                                                                v16 = this.K.a();
                                                                                v17 = var15_9;
                                                                                if (var3_2 <= 0L) ** GOTO lbl78
                                                                                if (v17 == null) {
                                                                                    if (v16 == false) return false;
                                                                                    v18 = new Object[2];
                                                                                    v18[1] = var13_8;
                                                                                    v18[0] = EntityTypes.PLAYER;
                                                                                    v16 = this.N.i(v18);
                                                                                }
                                                                                
                                                                                v17 = var15_9;
lbl78:
                                                                                // 2 sources

                                                                                if (v17 != null) return v16;
                                                                                if (v16 == false) return false;
                                                                                return true;
                                                                            
                                                                            }
                                                                            v15 = var2_3;
                                                                        }
                                                                        
                                                                        v20 /* !! */  = v15 instanceof RemotePlayerSubclass;
                                                                        v21 = var15_9;
                                                                        if (var3_2 >= 0L) {
                                                                            if (v21 != null) break block88;
                                                                        }
                                                                        ** GOTO lbl109
                                                                    
                                                                        {
                                                                            if (!v20 /* !! */ ) break block89;
                                                                            return false;
                                                                        }
                                                                    }
                                                                    v24 = new Object[2];
                                                                    v24[1] = var13_8;
                                                                    v24[0] = EntityTypes.PLAYER;
                                                                    v20 /* !! */  = this.N.i(v24);
                                                                }
                                                                
                                                                v21 = var15_9;
lbl109:
                                                                // 2 sources

                                                                if (var3_2 >= 0L) {
                                                                    if (v21 != null) break block90;
                                                                }
                                                                ** GOTO lbl129
                                                            
                                                                {
                                                                    if (v20 /* !! */ ) break block91;
                                                                    return false;
                                                                }
                                                            }
                                                            v27 = new Object[2];
                                                            v27[1] = var9_6;
                                                            v27[0] = var2_3;
                                                            v20 /* !! */  = ZkmStringPool.a("r", (Object)v27, (long)6840586950003501643L, (long)var3_2);
                                                        }
                                                        
                                                        v21 = var15_9;
lbl129:
                                                        // 2 sources

                                                        if (v21 != null) return v20 /* !! */ ;
                                                    
                                                        {
                                                            if (v20 /* !! */  == false) return true;
                                                            return this.J.a();
                                                        }
                                                    }
                                                    v30 = new Object[2];
                                                    v30[1] = var13_8;
                                                    v30[0] = var2_3.getType();
                                                    v14 = this.N.i(v30);
                                                    return v14;
                                                }
                                                v2 /* !! */  = (CallSite)(var2_3 instanceof Player);
                                            }
                                            
                                            v5 = var15_9;
lbl150:
                                            // 2 sources

                                            if (var3_2 > 0L) {
                                                if (v5 != null) break block92;
                                            }
                                            ** GOTO lbl216
                                        
                                            {
                                                if (v2 /* !! */  == false) break block93;
                                                v35 = var2_3;
                                                if (var3_2 < 0L || var15_9 != null) break block94;
                                            }
                                            if (v35 == CrawlTrap.l.player) {
                                                return this.K.a();
                                            }
                                            v35 = var2_3;
                                        }
                                        
                                        v36 /* !! */  = v35 instanceof RemotePlayerSubclass;
                                        v37 = var15_9;
                                        if (var3_2 > 0L) {
                                            if (v37 != null) break block95;
                                        }
                                        ** GOTO lbl195
                                    
                                        {
                                            if (!v36 /* !! */ ) break block96;
                                            return false;
                                        }
                                    }
                                    v40 = new Object[2];
                                    v40[1] = var9_6;
                                    v40[0] = var2_3;
                                    v36 /* !! */  = ZkmStringPool.a("r", (Object)v40, (long)6840586950003501643L, (long)var3_2);
                                }
                                
                                v37 = var15_9;
lbl195:
                                // 2 sources

                                if (v37 != null) return v36 /* !! */ ;
                            
                                {
                                    if (!v36 /* !! */ ) break block97;
                                    return this.J.a();
                                }
                            }
                            v36 /* !! */  = this.I.a();
                            return v36 /* !! */ ;
                        }
                        v43 = new Object[2];
                        v43[1] = var11_7;
                        v43[0] = var2_3;
                        v2 /* !! */  = (CallSite)EntityHelper15.a(v43);
                    }
                    
                    v5 = var15_9;
lbl216:
                    // 2 sources

                    if (var3_2 > 0L) {
                        if (v5 != null) break block98;
                    }
                    ** GOTO lbl236
                
                    {
                        if (v2 /* !! */  == false) break block99;
                        return this.L.a();
                    }
                }
                v46 = new Object[2];
                v46[1] = var7_5;
                v46[0] = var2_3;
                v2 /* !! */  = (CallSite)EntityHelper15.b(v46);
            }
            
            v5 = var15_9;
lbl236:
            // 2 sources

            if (v5 != null) return (boolean)v2 /* !! */ ;
        
            {
                if (v2 /* !! */  == false) break block100;
                return this.M.a();
            }
        }
        v2 /* !! */  = (CallSite)false;
        return (boolean)v2 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder3 singletonHolder3) {
        block6: {
            CrawlTrap crawlTrap;
            long l;
            long l2;
            block5: {
                l2 = Y ^ 0x2D62B259656L;
                l = l2 ^ 0x2D53BE30E4DCL;
                CallSite callSite = ZkmStringPool.a("r", (long)-2245689763813143931L, (long)l2);
                
                crawlTrap = this;
                if (callSite != null) break block5;
            
                {
                    if (!crawlTrap.B.a().booleanValue()) break block6;
                }
                crawlTrap = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)crawlTrap, (Object)objectArray, (long)-2275426820252175402L, (long)l2);
        }
    }

    private static /* synthetic */ Float lambda$getTargets$0(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.distanceTo((Entity)CrawlTrap.l.player));
    }

    private static /* synthetic */ boolean lambda$onInteract$0(EndCrystal endCrystal) {
        return true;
    }

    static {
        Y = 59927022957551L;
        bb = new HashMap(13);
        x = new CrawlTrap();
        W = null;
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

