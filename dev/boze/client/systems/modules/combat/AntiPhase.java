/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.decoration.ItemFrame
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FlatTallMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.MouseMode;
import dev.boze.client.enums.NotCrystalsAllMode;
import dev.boze.client.enums.VanillaPacketMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent130;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent150;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent154;
import dev.boze.client.gui.components.ClientComponent36;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ClientComponent95;
import dev.boze.client.gui.components.ModeComponent3;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.movement.Step;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.data.SingletonHolder3;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.BooleanState4;
import dev.boze.client.utils.state.DoubleState2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AntiPhase
extends Module {
    public static final AntiPhase x;
    private final ClientComponent130 y;
    private final ModeComponent3 z;
    private final ValueSetting4 A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ToggleOption D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final SlotComponent3 I;
    private HitResult[] J;
    private BlockHitResult K;
    private ClientComponent11 L;
    private final LongState16 M;
    private final LongState16 N;
    private int O;
    private Entity P;
    private static final long Q;
    private static final Map T;

    private AntiPhase() {
        long l;
        long l2 = l = Q ^ 0x5443F57B667DL;
        long l3 = l2 ^ 0x3C0FA90865EBL;
        long l4 = l2 ^ 0x7E4A8B3BBEFBL;
        super("AntiPhase", "Places item frames below players to prevent phasing", HudGraphMode.Combat, l4);
        this.y = new ClientComponent130();
        this.z = new ModeComponent3();
        this.A = new ValueSetting4("AutoDisable", "Auto disable settings");
        this.B = new ToggleOption("OnJump", false, l3, "Disable when you jump", (OptionBase)this.A);
        this.C = new ToggleOption("OnStep", false, l3, "Disable when you step", (OptionBase)this.A);
        this.D = new ToggleOption("OnTP", false, l3, "Disable when you teleport/chorus", (OptionBase)this.A);
        this.E = new ToggleOption("OnDeath", true, l3, "Disable when you die", (OptionBase)this.A);
        this.F = new ToggleOption("WhenDone", false, l3, "Disable when done placing", (OptionBase)this.A);
        this.G = new ToggleOption("OnlySurrounded", false, "Only frame targets in holes");
        this.H = new ToggleOption("Friends", false, "Target friends");
        this.I = new SlotComponent3(this, 75);
        this.J = null;
        this.K = null;
        this.M = new LongState16();
        this.N = new LongState16();
        this.O = 0;
        this.P = null;
        Bootstrap.d.subscribe(this.y);
        this.p = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.y.k}, (long)8875628632817698508L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        ArrayList<HitResult> arrayList;
        block85: {
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            long l6;
            long l7;
            long l8;
            block83: {
                int n;
                long l9;
                long l10;
                long l11;
                block82: {
                    CallSite callSite;
                    boolean bl;
                    long l12;
                    block86: {
                        block81: {
                            boolean bl2;
                            block80: {
                                boolean bl3;
                                boolean bl4;
                                l8 = (Long)objectArray[0];
                                long l13 = l8 = Q ^ l8;
                                l7 = l13 ^ 0x7B2E9AE8278BL;
                                l11 = l13 ^ 0x3DACCD5F93EBL;
                                l12 = l13 ^ 0x37920CF78A18L;
                                l6 = l13 ^ 0x5F1FE594FDB3L;
                                l5 = l13 ^ 0x64BFCE80DD9AL;
                                l4 = l13 ^ 0x1CE34E0AFC19L;
                                l3 = l13 ^ 0x6A238DF3B8BEL;
                                l2 = l13 ^ 0x201F94937E06L;
                                l = l13 ^ 0x3833D65B3A94L;
                                l10 = l13 ^ 0x4939CF142874L;
                                l9 = l13 ^ 0x648FE8F76C56L;
                                CallSite callSite2 = ZkmStringPool.a("r", (long)2558857625604655570L, (long)l8);
                                
                                bl4 = this.B.a();
                            
                                {
                                    if (!bl4) break block80;
                                    bl3 = AntiPhase.l.player.input.keyPresses.jump();
                                }
                                if (bl3) {
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l7;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2538720817494110337L, (long)l8);
                                    return false;
                                }
                            }
                            
                            
                            if (!this.z.c.a().booleanValue()) break block81;
                        
                            bl2 = this.z.a();
                        
                            
                            if (!bl2) break block81;
                        
                            bl = true;
                            break block86;
                        }
                        bl = false;
                    }
                    
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l12;
                    objectArray3[0] = bl;
                    callSite = ZkmStringPool.a("r", (Object)objectArray3, (long)2430209870198848573L, (long)l8);
                
                    {
                        if (callSite == false) break block82;
                        return false;
                    }
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l11;
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = this.z.a(objectArray4);
                objectArray5[1] = itemStack -> {
                    float f;
                    long l = Q ^ 0x141D2D069152L;
                    
                    f = itemStack.is((Object)Items.ITEM_FRAME) ? 1.0f : 0.0f;
                
                    return Float.valueOf(f);
                };
                objectArray5[0] = l10;
                int n2 = ClientComponent118.h(objectArray5);
                
                n = n2;
            
                {
                    if (n != -1) break block83;
                }
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = new Object[0];
                objectArray6[2] = "No item frames found, disabling";
                objectArray6[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)2442489376888255365L, (long)l8);
                objectArray6[0] = l9;
                ChatImpl.g(objectArray6);
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l7;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)2538720817494110337L, (long)l8);
                return false;
            }
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l5;
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)2589351966748500962L, (long)l8);
            this.P = null;
            arrayList = new ArrayList<HitResult>();
            Iterator iterator = callSite.iterator();
            block76: while (iterator.hasNext()) {
                LivingEntity livingEntity;
                block84: {
                    boolean bl;
                    livingEntity = (LivingEntity)iterator.next();
                    
                    
                    bl = this.G.a();
                
                
                    {
                        if (!bl) break block84;
                    }
                    Object[] objectArray9 = new Object[3];
                    objectArray9[2] = l4;
                    objectArray9[1] = livingEntity;
                    objectArray9[0] = true;
                    
                    if (!ClientComponent94.c(objectArray9)) {
                        continue;
                    }
                
                }
                AABB aABB = livingEntity.getBoundingBox();
                Object[] objectArray10 = new Object[3];
                objectArray10[2] = l3;
                objectArray10[1] = FlatTallMode.Feet;
                objectArray10[0] = aABB;
                BlockPos[] blockPosArray = ClientComponent150.a(objectArray10);
                HashSet<BlockPos> hashSet = new HashSet<BlockPos>();
                for (BlockPos blockPos : blockPosArray) {
                    HitResult hitResult;
                    boolean bl;
                    boolean bl5;
                    
                    Object[] objectArray11 = new Object[4];
                    objectArray11[3] = NotCrystalsAllMode.Off;
                    objectArray11[2] = blockPos;
                    objectArray11[1] = hashSet;
                    objectArray11[0] = l;
                    bl5 = ClientComponent131.a(objectArray11);
                
                    
                    if (!bl5) continue;
                
                    {
                        bl = AntiPhase.l.level.getEntitiesOfClass(ItemFrame.class, new AABB(blockPos), itemFrame -> true).isEmpty();
                    }
                    if (!bl) continue;
                    BooleanState4.l = true;
                    BooleanState4.a = true;
                    Object[] objectArray12 = new Object[3];
                    objectArray12[2] = blockPos;
                    objectArray12[1] = hashSet;
                    objectArray12[0] = l2;
                    HitResult hitResult2 = this.z.a(objectArray12);
                    
                    BooleanState4.l = false;
                    BooleanState4.a = false;
                
                    {
                        if (hitResult2 == null) continue;
                        hitResult = hitResult2;
                    }
                    if (!(hitResult instanceof BlockHitResult)) continue;
                    BlockHitResult blockHitResult = (BlockHitResult)hitResult2;
                    
                    
                    if (blockHitResult.getDirection() != Direction.UP) continue;
                
                
                    {
                        arrayList.add(hitResult2);
                        hashSet.add(blockPos);
                        Object[] objectArray13 = new Object[1];
                        objectArray13[0] = l6;
                        if (arrayList.size() >= this.z.a(objectArray13)) continue block76;
                    }
                }
            }
            
            
            if (!arrayList.isEmpty()) break block85;
        
        
            {
                if (this.F.a() == false) return false;
            }
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l7;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)2538720817494110337L, (long)l8);
            return false;
        }
        this.J = arrayList.toArray(new HitResult[0]);
        return true;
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
            AntiPhase antiPhase;
            block34: {
                block31: {
                    AntiPhase antiPhase2;
                    block32: {
                        CallSite callSite;
                        block29: {
                            block30: {
                                l2 = (Long)objectArray[0];
                                long l3 = l2 = Q ^ l2;
                                l = l3 ^ 0x575897C7B8B2L;
                                long l4 = l3 ^ 0x193B841B26EDL;
                                CallSite callSite2 = ZkmStringPool.a("r", (long)2028211402578540149L, (long)l2);
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = this.z.h;
                                objectArray2[1] = this.z.g;
                                objectArray2[0] = this.z.e;
                                ClientComponent95.a.a(objectArray2);
                                callSite = callSite2;
                                
                                antiPhase2 = this;
                                if (callSite != null) break block29;
                            
                                {
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l4;
                                    if (ZkmStringPool.a("\u00fd", (Object)antiPhase2, (Object)objectArray3, (long)2024122130170818238L, (long)l2) != false) break block30;
                                }
                                this.L = null;
                                return false;
                            }
                            antiPhase2 = this;
                        }
                        
                        if (callSite != null) break block31;
                    
                        {
                            if (antiPhase2.J == null) break block32;
                            if (this.J.length == 0) break block32;
                        }
                        antiPhase = this;
                        if (l2 <= 0L) break block33;
                        if (antiPhase.J[0] instanceof BlockHitResult) break block34;
                    }
                    antiPhase2 = this;
                }
                antiPhase2.L = null;
                return false;
            }
            antiPhase = this;
        }
        
        antiPhase.K = (BlockHitResult)this.J[0];
        ghostRotations = GhostRotations.x;
    
        {
            clientComponent11 = ghostRotations.O == null ? new ClientComponent11((Entity)AntiPhase.l.player) : GhostRotations.x.O;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.K.getLocation();
        objectArray4[0] = AntiPhase.l.player.getEyePosition();
        ClientComponent11 clientComponent112 = VectorHelper.a(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.z.f.a();
        objectArray5[1] = l;
        objectArray5[0] = clientComponent112;
        this.L = clientComponent11.e(objectArray5);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        AntiPhase antiPhase;
        long l;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                l = l2 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5069386805042572299L, (long)l2);
                
                antiPhase = this;
                if (callSite != null) break block5;
            
                if (antiPhase.P == null) break block6;
                return ZkmStringPool.a("\u00fd", (Object)this.P.getName(), (long)-5157826982340674212L, (long)l2);
            }
            antiPhase = this;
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
            this.J = null;
            this.z.g.e(new Object[0]);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            this.z.c(objectArray4);
            this.P = null;
        }
    }

    @Override
    public void l() {
        long l;
        long l2 = l = Q ^ 0x294F098B18CAL;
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
            l2 = Q ^ 0x1307E3B321CL;
            l = l2 ^ 0x45FB1F3F2A33L;
            CallSite callSite = ZkmStringPool.a("r", (long)3331218581460354154L, (long)l2);
            
            object = this.C.a();
            if (callSite != null) break block7;
        
            {
                if (!object) return;
            }
            object = ZkmStringPool.a("\u00fd", (Object)Step.x, (Object)new Object[0], (long)3299372552755610708L, (long)l2);
        }
        
        if (!object) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3351636847434874169L, (long)l2);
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
                l2 = Q ^ 0x1BE5C91CD45L;
                l = l2 ^ 0x45753D95D56AL;
                CallSite callSite = ZkmStringPool.a("r", (long)-3358597731683992781L, (long)l2);
                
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
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3325231599668313504L, (long)l2);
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
                        long l4 = l2 = Q ^ 0x10E1752B5F93L;
                        l = l4 ^ 0x542A142F47BCL;
                        l3 = l4 ^ 0x1162595E8AC1L;
                        Packet packet2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)4879030584714750437L, (long)l2);
                        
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
                n = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)4806909301967146794L, (long)l2).contains(Relative.X) ? 1 : 0;
            }
            
            if (callSite != null) break block25;
        
            {
                if (n == 0) return;
            }
            double d = AntiPhase.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)4639600378443582926L, (long)l2).position()) - Options.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4831366403433386166L, (long)l2);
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
                v0 = var2_2 = AntiPhase.Q ^ 12621638925990L;
                var4_3 = v0 ^ 76938557929282L;
                var6_4 = v0 ^ 79088538217695L;
                var8_5 = v0 ^ 80694032839049L;
                var10_6 = v0 ^ 71517130080342L;
                var12_7 = ZkmStringPool.a("r", (long)-2125461612497811248L, (long)var2_2);
                
                v1 = this;
            
                {
                    if (!v1.z.a()) break block34;
                    return;
                }
            }
            
            if (this.L != null) {
            }
            ** GOTO lbl97
        
            v5 = new Object[2];
            v5[1] = var4_3;
            v5[0] = (Function<ItemStack, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$handleHotbar$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Ljava/lang/Float;)();
            var13_8 = ClientComponent118.i(v5);
            
            v6 = var13_8;
            v7 = -1;
        
            {
                if (v6 == v7) break block35;
                v11 = AntiPhase.l.player.getInventory().getSelectedSlot();
            }
            
            if (v11 != var13_8) {
            }
            ** GOTO lbl84
        
            {
                v16 = new Object[2];
                v16[1] = this.z.i.d(new Object[0]) * 50.0;
                v16[0] = var8_5;
                v17 = this.M.a(v16);
                if (!v17) break block35;
            }
            v18 = new Object[4];
            v18[3] = var13_8;
            v18[2] = var10_6;
            v18[1] = 75;
            v18[0] = this;
            v19 = ClientComponent124.a(v18);
            
            if (!v19) break block35;
            this.M.a(new Object[0]);
            v20 = this;
        
            
            v20.z.i.e(new Object[0]);
            break block35;
lbl84:
            // 1 sources

            v22 = new Object[4];
            v22[3] = var13_8;
            v22[2] = var10_6;
            v22[1] = 75;
            v22[0] = this;
            ClientComponent124.a(v22);
        
        }
        
        return;
lbl97:
        // 1 sources

        v24 = new Object[2];
        v24[1] = var6_4;
        v24[0] = this;
        ClientComponent124.a(v24);
        v25 = this;
    
        v25.M.a(new Object[0]);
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
            ModeComponent3 modeComponent3;
            CallSite callSite;
            long l2;
            long l3;
            block12: {
                long l4 = l3 = Q ^ 0x6C61B39B129CL;
                l2 = l4 ^ 0x4ABFCC6C0BD5L;
                long l5 = l4 ^ 0x1FED806952E2L;
                n = (int)(l5 >>> 32);
                l = l5 << 32 >>> 32;
                callSite = ZkmStringPool.a("r", (long)1061355240130880746L, (long)l3);
                
                modeComponent3 = this.z;
                if (callSite != null) break block12;
            
                {
                    if (modeComponent3.a()) return;
                }
                modeComponent3 = this.z;
            }
            
            if (modeComponent3.d.a() == MouseMode.Mouse) return;
        
            {
                object = booleanState2.a(new Object[0]);
                if (callSite != null) break block13;
            }
            if (object) {
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1142057525669634219L, (long)l3);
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
                            long l2 = l = Q ^ 0x5466A3D70C80L;
                            long l3 = l2 ^ 0x6B82E61C04A1L;
                            long l4 = l2 ^ 0x510284BFF385L;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = true;
                            objectArray2[2] = clientComponent11;
                            objectArray2[1] = l4;
                            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray, (long)1259547585357373754L, (long)l);
                            blockHitResult2 = ClientComponent151.b(objectArray2);
                            callSite = ZkmStringPool.a("r", (long)1199796917879192310L, (long)l);
                            
                            blockHitResult = blockHitResult2;
                            if (callSite != null) break block12;
                        
                            if (blockHitResult.getType() != HitResult.Type.MISS) break block13;
                            return false;
                        }
                        blockHitResult = blockHitResult2;
                    }
                    
                    if (callSite != null) break block14;
                
                    if (blockHitResult.getBlockPos() == this.K.getBlockPos()) break block15;
                    return false;
                }
                blockHitResult = blockHitResult2;
            }
            
            bl = blockHitResult.getDirection() == this.K.getDirection();
        
            return bl;
        };
        booleanState2.a(new Object[]{this.L.c(objectArray)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(ModuleState4 moduleState4) {
        ModeComponent3 modeComponent3;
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
            long l8 = l7 = Q ^ 0x57D8CFA4F03FL;
            long l9 = l8 ^ 0x565BE3D1256DL;
            l6 = l8 ^ 0x7106B053E976L;
            l5 = l8 ^ 0x2BC2DE785E2EL;
            l4 = l8 ^ 0x5B537B9EECB2L;
            l3 = l8 ^ 0x683C8A6FF81EL;
            l2 = l8 ^ 0x52BCE8CC0F3AL;
            l = l8 ^ 0x6B33D63CBEE6L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1433961835849071031L, (long)l7);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l9;
            bl2 = ClientComponent80.a(objectArray);
        
            {
                if (!bl2) return;
            }
            if (moduleState4.a(new Object[0])) {
                return;
            }
            
            screen = AntiPhase.l.gui.screen();
        
            {
                if (screen == null) break block41;
            }
            
            if (!(AntiPhase.l.gui.screen() instanceof ClickGuiScreen)) {
                return;
            }
        
        }
        
        bl = this.z.a();
    
        
        if (bl) return;
    
        {
            modeComponent3 = this.z;
        }
        
        if (modeComponent3.d.a() == MouseMode.Normal) {
            return;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l6;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1334652094801100280L, (long)l7) == false) {
            return;
        }
    
        ClientComponent11 clientComponent11 = new ClientComponent11((Entity)AntiPhase.l.player);
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        ClientComponent11 clientComponent112 = this.L.b(objectArray);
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
                    objectArray5[0] = (double)ZkmStringPool.a("r", (Object)objectArray3, (long)-1313418980288979579L, (long)l7);
                    blockHitResult = ClientComponent151.b(objectArray5);
                    
                    
                    blockHitResult2 = blockHitResult;
                
                
                    {
                        if (blockHitResult2.getType() == HitResult.Type.MISS) break block42;
                    }
                    
                    
                    if (blockHitResult.getBlockPos() == this.K.getBlockPos()) break block43;
                    break block42;
                
                
                }
                if (blockHitResult.getDirection() == this.K.getDirection()) {
                    pair = pair2;
                }
            }
            ++n2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(ClientComponent5 clientComponent5) {
        Object object;
        long l;
        block24: {
            CallSite callSite;
            long l2;
            block22: {
                long l3;
                block23: {
                    block21: {
                        block20: {
                            long l4;
                            block19: {
                                long l5 = l2 = Q ^ 0x3EC2B48B1400L;
                                long l6 = l5 ^ 0x59082260105AL;
                                l4 = l5 ^ 0x576B422E1451L;
                                long l7 = l5 ^ 0x4C10F9D78CFCL;
                                l3 = l5 ^ 0x5CE9639C32EEL;
                                l = l5 ^ 0x5AFE6D592DE0L;
                                callSite = ZkmStringPool.a("r", (long)587405654836126326L, (long)l2);
                                
                                object = this.z.b();
                                if (callSite != null) break block19;
                                if (object != 0) {
                                    return;
                                }
                            
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l6;
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = this.z.d(new Object[0]);
                                objectArray2[1] = l7;
                                objectArray2[0] = this.z.a((Object[])objectArray).interactMode;
                                object = clientComponent5.b(objectArray2);
                            }
                            
                            if (callSite != null) break block20;
                            if (object != 0) {
                                return;
                            }
                        
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l4;
                            object = ZkmStringPool.a("r", (Object)objectArray, (long)715409185877742271L, (long)l2);
                        }
                        
                        if (callSite != null) break block21;
                        if (object != 0) {
                            return;
                        }
                    
                        object = this.O;
                    }
                    
                    if (callSite != null) break block22;
                
                    {
                        if (object <= 0) break block23;
                    }
                    --this.O;
                    return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)582201888797211325L, (long)l2);
            }
            
            if (callSite != null) break block24;
            if (object == 0) {
                return;
            }
        
            
            object = this.z.d(new Object[0]);
        
        }
        if (object == 0) return;
        HitResult hitResult = this.J[0];
        Vec3 vec3 = hitResult.getLocation();
        Object[] objectArray = new Object[2];
        objectArray[1] = vec3;
        objectArray[0] = l;
        clientComponent5.c(objectArray);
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
        block149: {
            block161: {
                block153: {
                    block152: {
                        block151: {
                            block150: {
                                block148: {
                                    block160: {
                                        block147: {
                                            v0 = var2_2 = AntiPhase.Q ^ 27424559085441L;
                                            var4_3 = v0 ^ 63714334001963L;
                                            var6_4 = v0 ^ 95049039609445L;
                                            var8_5 = v0 ^ 50141978705494L;
                                            var10_6 = v0 ^ 33561173245761L;
                                            var12_7 = v0 ^ 21705181620530L;
                                            var14_8 = v0 ^ 18785828323613L;
                                            var16_9 = v0 ^ 43731784010817L;
                                            var18_10 = v0 ^ 42971195064224L;
                                            var20_11 = v0 ^ 87440572438168L;
                                            var22_12 = v0 ^ 64867140615152L;
                                            var24_13 = v0 ^ 99986712721582L;
                                            var26_14 = v0 ^ 39963979630832L;
                                            var28_15 = v0 ^ 139894902043611L;
                                            var30_16 = v0 ^ 29379483245518L;
                                            var32_17 = v0 ^ 18170664550973L;
                                            var34_18 = v0 ^ 36091839018099L;
                                            var36_19 = v0 ^ 57648949079210L;
                                            var38_20 = v0 ^ 36259863163363L;
                                            var40_21 = v0 ^ 98102807161545L;
                                            var42_22 = v0 ^ 121141496782929L;
                                            var44_23 = v0 ^ 110932127163840L;
                                            var46_24 = v0 ^ 32527405467780L;
                                            var52_25 = ZkmStringPool.a("r", (long)3145698812476064247L, (long)var2_2);
                                            
                                            v1 = this.z.c.a();
                                        
                                            {
                                                if (!v1) break block147;
                                            }
                                            
                                            if (!this.z.a()) break block147;
                                        
                                            v5 = true;
                                            break block160;
                                        }
                                        v5 = false;
                                    }
                                    
                                    v6 = new Object[2];
                                    v6[1] = var32_17;
                                    v6[0] = v5;
                                    v7 = ZkmStringPool.a("r", (Object)v6, (long)2998535424742241304L, (long)var2_2);
                                
                                    {
                                        if (v7 != false) return;
                                    }
                                    v10 = new Object[1];
                                    v10[0] = var28_15;
                                    v11 = new Object[3];
                                    v11[2] = this.z.d(new Object[0]);
                                    v11[1] = this.z.a((Object[])v10).type;
                                    v11[0] = var38_20;
                                    if (var1_1.b(v11)) {
                                        return;
                                    }
                                    
                                    v12 = this;
                                
                                    {
                                        if (v12.J != null) break block148;
                                        return;
                                    }
                                }
                                
                                v15 = this.z;
                            
                                {
                                    if (!v15.b()) break block149;
                                }
                                
                                v18 = new Object[1];
                                v18[0] = var22_12;
                                this.z.a(v18);
                                v19 = this;
                            
                                {
                                    if (v19.K == null) break block150;
                                    if (this.L != null) break block151;
                                }
                            }
                            
                            v24 = this.z;
                        
                            {
                                v27 = new Object[1];
                                v27[0] = var14_8;
                                if (v24.e(v27) != false) return;
                            }
                            v28 = new Object[1];
                            v28[0] = var12_7;
                            this.z.c(v28);
                            return;
                        }
                        v29 = new Object[2];
                        v29[1] = var6_4;
                        v29[0] = (Function<ItemStack, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$onInteract$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Ljava/lang/Float;)();
                        var53_26 = ClientComponent118.i(v29);
                        
                        v30 = var53_26;
                    
                        {
                            if (v30 == -1) break block152;
                            if (AntiPhase.l.player.getInventory().getSelectedSlot() == var53_26) break block153;
                        }
                    }
                    v36 = new Object[1];
                    v36[0] = var14_8;
                    
                    if (!this.z.e(v36)) {
                        v37 = new Object[1];
                        v37[0] = var12_7;
                        this.z.c(v37);
                    }
                
                    this.J = null;
                    this.K = null;
                    this.N.a(new Object[0]);
                    return;
                }
                
                v39 = GhostRotations.x;
            
                {
                    var54_28 = v39.O == null ? new ClientComponent11((Entity)AntiPhase.l.player) : GhostRotations.x.O;
                }
                v42 = new Object[1];
                v42[0] = var18_10;
                v43 = new Object[4];
                v43[3] = true;
                v43[2] = var54_28;
                v43[1] = var46_24;
                v43[0] = (double)ZkmStringPool.a("r", (Object)v42, (long)3061184738030017083L, (long)var2_2);
                var55_30 = ClientComponent151.b(v43);
                
                v44 = new Object[3];
                v44[2] = var26_14;
                v44[1] = var55_30;
                v44[0] = this.K;
                v45 = ClientComponent36.a(v44);
            
                {
                    if (!v45) ** GOTO lbl-1000
                    v54 = this;
                }
                v55 = new Object[2];
                v55[1] = this.z.j.d(new Object[0]) * 50.0;
                v55[0] = var24_13;
                if (v54.N.a(v55)) {
                    v56 = new Object[2];
                    v56[1] = var8_5;
                    v56[0] = this.K;
                    if (this.z.c(v56)) {
                        ((KeyBindingAccessor)AntiPhase.l.options.keyUse).setClickCount(1);
                        v57 = new Object[1];
                        v57[0] = var16_9;
                        this.z.b(v57);
                        this.N.a(new Object[0]);
                        this.z.j.e(new Object[0]);
                        v58 = new Object[2];
                        v58[1] = this.K;
                        v58[0] = var40_21;
                        this.y.a(v58);
                    }
                }
                break block161;
lbl-1000:
                // 1 sources

                {
                    v59 = this;
                }
                v60 = new Object[1];
                v60[0] = var14_8;
                
                if (!v59.z.e(v60)) {
                    v61 = new Object[1];
                    v61[0] = var12_7;
                    this.z.c(v61);
                }
            
                this.N.a(new Object[0]);
            }
            this.J = null;
            this.K = null;
            return;
        }
        v63 = new Object[2];
        v63[1] = true;
        v63[0] = var10_6;
        var53_27 = ClientComponent154.a.a(v63);
        for (var54_29 = 0; var54_29 < this.J.length; ++var54_29) {
            block159: {
                block158: {
                    block163: {
                        block157: {
                            block156: {
                                block162: {
                                    block155: {
                                        block154: {
                                            var55_31 = this.J[var54_29];
                                            
                                            if (var55_31.getType() != HitResult.Type.BLOCK) continue;
                                        
                                            v65 = new Object[1];
                                            v65[0] = var30_16;
                                            v66 = new Object[3];
                                            v66[2] = this.z.a(v65);
                                            v66[1] = (Function<ItemStack, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$onInteract$1(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Ljava/lang/Float;)();
                                            v66[0] = var42_22;
                                            var56_36 = ClientComponent118.h(v66);
                                            
                                            
                                            if (var56_36 != -1) break block154;
                                        
                                            this.J = null;
                                            break;
                                        
                                        }
                                        var57_37 = (BlockHitResult)var55_31;
                                        var58_38 = var57_37.getBlockPos();
                                        var59_39 = AntiPhase.l.level.getBlockState(var58_38).isAir();
                                        if (!var59_39) {
                                            var58_38 = var58_38.relative(var57_37.getDirection());
                                        }
                                        
                                        v69 = this.I;
                                        v70 = new Object[1];
                                        v70[0] = var30_16;
                                        v71 = this.z.a(v70);
                                        v72 = var56_36;
                                        v73 = this.z.v.a();
                                    
                                        {
                                            if (!v73) break block155;
                                        }
                                        
                                        if (!this.z.v.e(new Object[0])) break block155;
                                    
                                        v77 = true;
                                        break block162;
                                    }
                                    v77 = false;
                                }
                                
                                v78 = new Object[4];
                                v78[3] = v77;
                                v78[2] = v72;
                                v78[1] = var36_19;
                                v78[0] = v71;
                                v79 = v69.b(v78);
                            
                                {
                                    if (v79) break block156;
                                }
                                this.J = null;
                                break;
                            }
                            
                            
                            if (!var53_27.containsKey(var58_38)) break block157;
                        
                            v84 = var58_38.equals((Object)((ClientPlayerInteractionManagerAccessor)AntiPhase.l.gameMode).getDestroyBlockPos());
                        
                            
                            if (v84) break block157;
                        
                            v87 = true;
                            break block163;
                        }
                        v87 = false;
                    }
                    var60_40 = v87;
                    var61_41 = new AABB(var58_38);
                    
                    if (AntiPhase.l.level.getEntitiesOfClass(EndCrystal.class, var61_41, (Predicate<EndCrystal>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$2(net.minecraft.world.entity.boss.enderdragon.EndCrystal ), (Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;)Z)()).isEmpty()) break block158;
                
                    var60_40 = true;
                }
                
                
                if (var54_29 <= 0) break block159;
            
            
                {
                    v93 = new Object[2];
                    v93[1] = var55_31.getLocation();
                    v93[0] = var34_18;
                    if (this.z.b(v93)) break block159;
                }
                v94 = new Object[1];
                v94[0] = var4_3;
                this.I.a(v94);
                this.J = null;
                return;
            }
            
            if (AntiPhase.l.level.getBlockState(var57_37.getBlockPos()).isAir()) {
            }
            ** GOTO lbl-1000
        
            {
                v98 = var57_37;
                v99 = var56_36 == -2;
            }
            
            v100 = new Object[3];
            v100[2] = var20_11;
            v100[1] = v99;
            v100[0] = v98;
            ZkmStringPool.a("r", (Object)v100, (long)3134448917729452486L, (long)var2_2);
        
lbl-1000:
            // 1 sources

            {
                v103 = var1_1;
                v104 = this;
                v105 = VanillaPacketMode.Packet;
                var48_32 = var56_36 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                var49_33 = var57_37;
                var50_34 = false;
                var51_35 = this.z.w.a();
            }
            v106 = new Object[7];
            v106[6] = var48_32;
            v106[5] = var49_33;
            v106[4] = var50_34;
            v106[3] = var51_35;
            v106[2] = var44_23;
            v106[1] = v105;
            v106[0] = v104;
            v103.e(v106);
            
            ClientComponent131.a.put(var58_38, System.currentTimeMillis());
            v107 = new Object[2];
            v107[1] = var57_37;
            v107[0] = var40_21;
            this.y.a(v107);
            this.O = this.z.b(new Object[0]);
        
            {
                if (!var60_40) continue;
            }
            ClientComponent131.a.remove(var58_38);
        }
        v110 = new Object[1];
        v110[0] = var4_3;
        this.I.a(v110);
        this.J = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] var1_1) {
        block17: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (var2_2 = AntiPhase.Q ^ var2_2) ^ 135591131834167L;
            var7_4 = new ArrayList<E>();
            var8_5 = AntiPhase.l.level.entitiesForRendering().iterator();
            var6_6 = ZkmStringPool.a("r", (long)-1778119200220590846L, (long)var2_2);
            while (var8_5.hasNext()) {
                block25: {
                    block23: {
                        block24: {
                            block21: {
                                block22: {
                                    block19: {
                                        block20: {
                                            block18: {
                                                var9_7 = (Entity)var8_5.next();
                                                
                                                v0 /* !! */  = var9_7;
                                                if (var2_2 <= 0L || var6_6 != null) break block17;
                                            
                                                {
                                                    v3 /* !! */  = v0 /* !! */  instanceof LivingEntity;
                                                    v4 = var6_6;
                                                    if (var2_2 < 0L) ** GOTO lbl32
                                                    if (v4 != null) break block18;
                                                }
                                                if (v3 /* !! */  == 0 && var2_2 > 0L) continue;
                                                v5 = new Object[2];
                                                v5[1] = var9_7;
                                                v5[0] = var4_3;
                                                v3 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-1789932620085989193L, (long)var2_2);
                                            }
                                            
                                            v4 = var6_6;
lbl32:
                                            // 2 sources

                                            if (var2_2 >= 0L) {
                                                if (v4 != null) break block19;
                                                if (v3 /* !! */  != 0) break block20;
                                            }
                                            ** GOTO lbl45
                                        
                                            if (var2_2 >= 0L) continue;
                                        }
                                        v3 /* !! */  = (cfr_temp_0 = var9_7.getEyePosition().distanceTo(AntiPhase.l.player.getEyePosition()) - (this.z.o.a(new Object[0]) + 2.5)) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                    }
                                    
                                    v4 = var6_6;
lbl45:
                                    // 2 sources

                                    if (var2_2 >= 0L) {
                                        if (v4 != null) break block21;
                                        if (v3 /* !! */  <= 0) break block22;
                                    }
                                    ** GOTO lbl58
                                
                                    if (var2_2 > 0L) continue;
                                }
                                v3 /* !! */  = (int)((LivingEntity)var9_7).isDeadOrDying();
                            }
                            
                            v4 = var6_6;
lbl58:
                            // 2 sources

                            if (var2_2 > 0L) {
                                if (v4 != null) break block23;
                                if (v3 /* !! */  == 0) break block24;
                            }
                            ** GOTO lbl71
                        
                            if (var2_2 > 0L) continue;
                        }
                        v3 /* !! */  = (cfr_temp_1 = ((LivingEntity)var9_7).getHealth() + ((LivingEntity)var9_7).getAbsorptionAmount() - 0.0f) == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                    }
                    
                    v4 = var6_6;
lbl71:
                    // 2 sources

                    if (v4 != null) continue;
                    if (v3 /* !! */  > 0) break block25;
                
                    if (var2_2 > 0L) continue;
                }
                v3 /* !! */  = (int)var7_4.add((LivingEntity)var9_7);
            }
            v0 /* !! */  = var7_4.stream().sorted(Comparator.comparing((Function<LivingEntity, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getTargets$0(net.minecraft.world.entity.LivingEntity ), (Lnet/minecraft/world/entity/LivingEntity;)Ljava/lang/Float;)())).collect(Collectors.toList());
        }
        return (List)v0 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block30: {
            block32: {
                block33: {
                    block31: {
                        block28: {
                            block29: {
                                var2_2 = (Long)var1_1[0];
                                var4_3 = (Entity)var1_1[1];
                                v0 = var2_2 = AntiPhase.Q ^ var2_2;
                                var5_4 = v0 ^ 115906895725240L;
                                var7_5 = v0 ^ 112299833472160L;
                                var9_6 = ZkmStringPool.a("r", (long)-7408425106612374657L, (long)var2_2);
                                
                                v1 = new Object[2];
                                v1[1] = var4_3;
                                v1[0] = var5_4;
                                v2 /* !! */  = ZkmStringPool.a("r", (Object)v1, (long)-7272364301188430681L, (long)var2_2);
                                if (var9_6 != null) break block28;
                            
                                {
                                    if (v2 /* !! */  != false) break block29;
                                    return false;
                                }
                            }
                            v2 /* !! */  = (CallSite)(var4_3 instanceof Player);
                        }
                        
                        if (var9_6 != null) return (boolean)v2 /* !! */ ;
                    
                        {
                            if (v2 /* !! */  == false) break block30;
                            v9 = var4_3;
                            if (var2_2 <= 0L) break block31;
                        }
                        if (v9 == AntiPhase.l.player) {
                            return false;
                        }
                        v9 = var4_3;
                    }
                    
                    v10 /* !! */  = v9 instanceof RemotePlayerSubclass;
                    v11 = var9_6;
                    if (var2_2 >= 0L) {
                        if (v11 != null) break block32;
                    }
                    ** GOTO lbl71
                
                    {
                        if (!v10 /* !! */ ) break block33;
                        return false;
                    }
                }
                v14 = new Object[2];
                v14[1] = var7_5;
                v14[0] = var4_3;
                v10 /* !! */  = ZkmStringPool.a("r", (Object)v14, (long)-7428970998002717629L, (long)var2_2);
            }
            
            v11 = var9_6;
lbl71:
            // 2 sources

            if (v11 != null) return v10 /* !! */ ;
        
            {
                if (v10 /* !! */  == false) return true;
                return this.H.a();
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
            AntiPhase antiPhase;
            long l;
            long l2;
            block5: {
                l2 = Q ^ 0x74BD17609A0EL;
                l = l2 ^ 0x307676648221L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8779582570645181320L, (long)l2);
                
                antiPhase = this;
                if (callSite != null) break block5;
            
                {
                    if (!antiPhase.B.a().booleanValue()) break block6;
                }
                antiPhase = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)antiPhase, (Object)objectArray, (long)-8750192289798908629L, (long)l2);
        }
    }

    private static /* synthetic */ Float lambda$getTargets$0(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.distanceTo((Entity)AntiPhase.l.player));
    }

    private static /* synthetic */ boolean lambda$onInteract$2(EndCrystal endCrystal) {
        return true;
    }

    private static /* synthetic */ Float lambda$onInteract$1(ItemStack itemStack) {
        float f;
        long l = Q ^ 0x18CF9FF00325L;
        
        f = itemStack.is((Object)Items.ITEM_FRAME) ? 1.0f : 0.0f;
    
        return Float.valueOf(f);
    }

    private static /* synthetic */ Float lambda$onInteract$0(ItemStack itemStack) {
        float f;
        long l = Q ^ 0x3FDBB30C0385L;
        
        f = itemStack.is((Object)Items.ITEM_FRAME) ? 1.0f : 0.0f;
    
        return Float.valueOf(f);
    }

    private static /* synthetic */ Float lambda$handleHotbar$0(ItemStack itemStack) {
        float f;
        long l = Q ^ 0x1F9BC03FC6A7L;
        
        f = itemStack.is((Object)Items.ITEM_FRAME) ? 1.0f : 0.0f;
    
        return Float.valueOf(f);
    }

    static {
        Q = 103140099299658L;
        T = new HashMap(13);
        x = new AntiPhase();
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

