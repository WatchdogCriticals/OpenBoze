/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ServerboundAttackPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.MouseMode;
import dev.boze.client.enums.NotCrystalsAllMode;
import dev.boze.client.enums.VanillaPacketMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent130;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent154;
import dev.boze.client.gui.components.ClientComponent36;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent86;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ClientComponent95;
import dev.boze.client.gui.components.ModeComponent3;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.movement.Step;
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
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AutoWeb
extends Module {
    public static final AutoWeb x;
    private final ClientComponent130 y;
    private final ModeComponent3 z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final ValueSetting4 C;
    private final ToggleOption D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final TargetComponent1 I;
    private final SlotComponent3 J;
    private HitResult[] K;
    private BlockHitResult L;
    private ClientComponent11 M;
    private final LongState16 N;
    private final LongState16 O;
    private int P;
    private Entity Q;
    private static final long R;
    private static final Map U;

    private AutoWeb() {
        long l;
        long l2 = l = R ^ 0x2C60C0021F82L;
        long l3 = l2 ^ 0x56F3A6AD5880L;
        long l4 = l2 ^ 0x14B6849E8390L;
        super("AutoWeb", "Automatically places webs inside enemies", HudGraphMode.Combat, l4);
        this.y = new ClientComponent130();
        this.z = new ModeComponent3();
        this.A = new ToggleOption("Predictive", false, "Only web when target leaving hole");
        this.B = new ToggleOption("Double", false, "Double (tall) web");
        this.C = new ValueSetting4("AutoDisable", "Auto disable settings");
        this.D = new ToggleOption("OnJump", false, l3, "Disable when you jump", (OptionBase)this.C);
        this.E = new ToggleOption("OnStep", false, l3, "Disable when you step", (OptionBase)this.C);
        this.F = new ToggleOption("OnTP", false, l3, "Disable when you teleport/chorus", (OptionBase)this.C);
        this.G = new ToggleOption("OnDeath", true, l3, "Disable when you die", (OptionBase)this.C);
        this.H = new ToggleOption("WhenDone", false, l3, "Disable when done webbing", (OptionBase)this.C);
        this.I = new TargetComponent1().a(new Object[0]);
        this.J = new SlotComponent3(this, 76);
        this.K = null;
        this.L = null;
        this.N = new LongState16();
        this.O = new LongState16();
        this.P = 0;
        this.Q = null;
        Bootstrap.d.subscribe(this.y);
        this.p = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.y.k}, (long)5064293157022710695L, (long)l);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block108: {
            block103: {
                block102: {
                    block101: {
                        block100: {
                            block99: {
                                block98: {
                                    block96: {
                                        block97: {
                                            var2_2 = (Long)var1_1[0];
                                            v0 = var2_2 = AutoWeb.R ^ var2_2;
                                            var4_3 = v0 ^ 121362160303434L;
                                            var6_4 = v0 ^ 74711445509815L;
                                            var8_5 = v0 ^ 44953338349866L;
                                            var10_6 = v0 ^ 38329402495193L;
                                            var12_7 = v0 ^ 34560443781681L;
                                            var14_8 = v0 ^ 81714622293874L;
                                            var16_9 = v0 ^ 58625667065031L;
                                            var18_10 = v0 ^ 50017457348693L;
                                            var20_11 = v0 ^ 101668344050357L;
                                            var22_12 = ZkmStringPool.a("r", (long)4126412428448305939L, (long)var2_2);
                                            
                                            v1 = this.D.a();
                                            if (var22_12 != null) break block96;
                                            if (!v1) break block97;
                                            ** GOTO lbl23
                                        
                                        }
                                        v1 = this.z.c.a();
                                    }
                                    
                                    v3 = var22_12;
lbl50:
                                    // 2 sources

                                    if (var2_2 <= 0L) ** GOTO lbl64
                                    if (v3 != null) break block98;
                                    if (!v1) break block99;
                                    ** GOTO lbl57
                                
                                }
                                
                                v3 = var22_12;
lbl64:
                                // 2 sources

                                if (v3 != null) break block100;
                                if (!v1) break block99;
                            
                                v1 = true;
                                break block100;
                            }
                            v1 = false;
                        }
                        
                        v11 = new Object[2];
                        v11[1] = var10_6;
                        v11[0] = v1;
                        v12 /* !! */  = ZkmStringPool.a("r", (Object)v11, (long)4285388685777938172L, (long)var2_2);
                        if (var22_12 != null) break block101;
                        if (v12 /* !! */  != false) {
                            return false;
                        }
                    
                        v15 = new Object[1];
                        v15[0] = var8_5;
                        v16 = new Object[3];
                        v16[2] = this.z.a(v15);
                        v16[1] = LongState21.b;
                        v16[0] = var20_11;
                        v12 /* !! */  = (CallSite)ClientComponent118.h(v16);
                    }
                    var23_13 = v12 /* !! */ ;
                    
                    v17 /* !! */  = var23_13;
                    if (var22_12 != null) return (boolean)v17 /* !! */ ;
                    if (v17 /* !! */  != -1) break block102;
                    ** GOTO lbl108
                
                }
                v20 = new Object[1];
                v20[0] = var12_7;
                var24_14 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)4149816103524686872L, (long)var2_2);
                this.Q = null;
                var25_15 = new ArrayList<Object>();
                var26_16 = var24_14.iterator();
                while (var26_16.hasNext()) {
                    block107: {
                        block105: {
                            block106: {
                                block104: {
                                    var27_17 = (LivingEntity)var26_16.next();
                                    var28_18 = BlockPos.containing((Position)var27_17.position());
                                    
                                    v21 = this.A.a();
                                    v22 = var22_12;
                                    if (var2_2 <= 0L) ** GOTO lbl295
                                    if (v22 != null) break block103;
                                    v23 = var22_12;
                                    if (var2_2 < 0L) ** GOTO lbl154
                                    if (v23 != null) break block104;
                                    ** GOTO lbl135
                                
                                }
                                
                                if (var2_2 < 0L) break block106;
                                v23 = var22_12;
lbl154:
                                // 2 sources

                                if (v23 != null) break block106;
                                if (v27 == false) {
                                    continue;
                                }
                            
                                cfr_temp_0 = var27_17.yo - var27_17.getY();
                                v27 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                            }
                            
                            if (v27 >= 0) {
                                continue;
                            }
                        
                        }
                        var29_19 = new HashSet<BlockPos>();
                        
                        v32 = new Object[4];
                        v32[3] = NotCrystalsAllMode.Off;
                        v32[2] = var28_18;
                        v32[1] = var29_19;
                        v32[0] = var18_10;
                        if (!ClientComponent131.a(v32)) ** GOTO lbl222
                        ** GOTO lbl186
                    
                        v36 = new Object[3];
                        v36[2] = var28_18;
                        v36[1] = var29_19;
                        v36[0] = var16_9;
                        var30_20 = v34.z.a(v36);
                        
                        block109: {
                            if (var2_2 <= 0L) break block109;
                            if (var30_20 == null) ** GOTO lbl222
                            var25_15.add(var30_20);
                            var29_19.add(var28_18);
                        }
                        v37 = var25_15.size();
                        ** GOTO lbl209
                    
                        if (!v42.B.a().booleanValue()) continue;
                        var30_20 = var28_18.above();
                        
                        v44 = new Object[4];
                        v44[3] = NotCrystalsAllMode.Off;
                        v44[2] = var30_20;
                        v44[1] = var29_19;
                        v44[0] = var18_10;
                        v45 = ClientComponent131.a(v44);
                        if (var2_2 <= 0L) break block107;
                        if (!v45) continue;
                        ** GOTO lbl242
                    
                    }
                    
                    if (v45) {
                        ClientComponent151.a = ClipContext.Block.OUTLINE;
                    }
                
                    v51 = new Object[3];
                    v51[2] = var30_20;
                    v51[1] = var29_19;
                    v51[0] = var16_9;
                    var31_21 = this.z.a(v51);
                    
                    if (var2_2 > 0L && this.z.b()) {
                        ClientComponent151.a = ClipContext.Block.COLLIDER;
                    }
                
                    
                    if (var2_2 >= 0L) {
                        if (var31_21 == null) continue;
                        var25_15.add(var31_21);
                        var29_19.add(var30_20);
                    }
                    v53 = new Object[1];
                    v53[0] = var14_8;
                    if (var25_15.size() < this.z.a(v53)) continue;
                    break;
                
                }
                v21 = var25_15.isEmpty();
            }
            
            v22 = var22_12;
lbl295:
            // 2 sources

            if (v22 != null) return v21;
            if (!v21) break block108;
            ** GOTO lbl301
        
        }
        this.K = var25_15.toArray(new HitResult[0]);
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
            AutoWeb autoWeb;
            block34: {
                block31: {
                    AutoWeb autoWeb2;
                    block32: {
                        CallSite callSite;
                        block29: {
                            block30: {
                                l2 = (Long)objectArray[0];
                                long l3 = l2 = R ^ l2;
                                long l4 = l3 ^ 0x190508E3BA8BL;
                                l = l3 ^ 0x50F76F7F7A81L;
                                CallSite callSite2 = ZkmStringPool.a("r", (long)-2443589646950599610L, (long)l2);
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = this.z.h;
                                objectArray2[1] = this.z.g;
                                objectArray2[0] = this.z.e;
                                ClientComponent95.a.a(objectArray2);
                                callSite = callSite2;
                                
                                autoWeb2 = this;
                                if (callSite != null) break block29;
                            
                                {
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l4;
                                    if (ZkmStringPool.a("\u00fd", (Object)autoWeb2, (Object)objectArray3, (long)-2333204248442947288L, (long)l2) != false) break block30;
                                }
                                this.M = null;
                                return false;
                            }
                            autoWeb2 = this;
                        }
                        
                        if (callSite != null) break block31;
                    
                        {
                            if (autoWeb2.K == null) break block32;
                            if (this.K.length == 0) break block32;
                        }
                        autoWeb = this;
                        if (l2 < 0L) break block33;
                        if (autoWeb.K[0] instanceof BlockHitResult) break block34;
                    }
                    autoWeb2 = this;
                }
                autoWeb2.M = null;
                return false;
            }
            autoWeb = this;
        }
        
        autoWeb.L = (BlockHitResult)this.K[0];
        ghostRotations = GhostRotations.x;
    
        {
            clientComponent11 = ghostRotations.O == null ? new ClientComponent11((Entity)AutoWeb.l.player) : GhostRotations.x.O;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.L.getLocation();
        objectArray4[0] = AutoWeb.l.player.getEyePosition();
        ClientComponent11 clientComponent112 = VectorHelper.a(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.z.f.a();
        objectArray5[1] = l;
        objectArray5[0] = clientComponent112;
        this.M = clientComponent11.e(objectArray5);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        AutoWeb autoWeb;
        long l;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                l = l2 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5069386805042572299L, (long)l2);
                
                autoWeb = this;
                if (callSite != null) break block5;
            
                if (autoWeb.Q == null) break block6;
                return ZkmStringPool.a("\u00fd", (Object)this.Q.getName(), (long)-5157826982340674212L, (long)l2);
            }
            autoWeb = this;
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
            this.K = null;
            this.z.g.e(new Object[0]);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            this.z.c(objectArray4);
            this.Q = null;
        }
    }

    @Override
    public void l() {
        long l;
        long l2 = l = R ^ 0x3B9033575C5EL;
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
            l2 = R ^ 0x7A3C8F5AB61L;
            l = l2 ^ 0x51B7932DF7DAL;
            CallSite callSite = ZkmStringPool.a("r", (long)-877135491433834109L, (long)l2);
            
            object = this.E.a();
            if (callSite != null) break block7;
        
            {
                if (!object) return;
            }
            object = ZkmStringPool.a("\u00fd", (Object)Step.x, (Object)new Object[0], (long)-1143723438872012355L, (long)l2);
        }
        
        if (!object) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-906785136699907888L, (long)l2);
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
                l2 = R ^ 0x2EA018D98CCBL;
                l = l2 ^ 0x78B44301D070L;
                CallSite callSite = ZkmStringPool.a("r", (long)-3136228373532049879L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite != null) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.G.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3116391182275852422L, (long)l2);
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
                        long l4 = l2 = R ^ 0x35E88B245A22L;
                        l = l4 ^ 0x63FCD0FC0699L;
                        l3 = l4 ^ 0x26B49D8DCBE4L;
                        Packet packet2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)184924256698837184L, (long)l2);
                        
                        packet = packet2;
                        if (callSite != null) break block22;
                    
                        {
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    
                    n = this.F.a().booleanValue();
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
                n = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)256886993442999823L, (long)l2).contains(Relative.X) ? 1 : 0;
            }
            
            if (callSite != null) break block25;
        
            {
                if (n == 0) return;
            }
            double d = AutoWeb.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)91791769061461227L, (long)l2).position()) - Options.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)155728177085550995L, (long)l2);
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
                v0 = var2_2 = AutoWeb.R ^ 114151704030796L;
                var4_3 = v0 ^ 65481780192060L;
                var6_4 = v0 ^ 63332269471905L;
                var8_5 = v0 ^ 60557000238583L;
                var10_6 = v0 ^ 69805775721512L;
                var12_7 = ZkmStringPool.a("r", (long)-5260580830496711506L, (long)var2_2);
                
                v1 = this;
            
                {
                    if (!v1.z.a()) break block34;
                    return;
                }
            }
            
            if (this.M != null) {
            }
            ** GOTO lbl97
        
            v5 = new Object[2];
            v5[1] = var4_3;
            v5[0] = LongState21.b;
            var13_8 = ClientComponent118.i(v5);
            
            v6 = var13_8;
            v7 = -1;
        
            {
                if (v6 == v7) break block35;
                v11 = AutoWeb.l.player.getInventory().getSelectedSlot();
            }
            
            if (v11 != var13_8) {
            }
            ** GOTO lbl84
        
            {
                v16 = new Object[2];
                v16[1] = this.z.i.d(new Object[0]) * 50.0;
                v16[0] = var8_5;
                v17 = this.N.a(v16);
                if (!v17) break block35;
            }
            v18 = new Object[4];
            v18[3] = var13_8;
            v18[2] = var10_6;
            v18[1] = 76;
            v18[0] = this;
            v19 = ClientComponent124.a(v18);
            
            if (!v19) break block35;
            this.N.a(new Object[0]);
            v20 = this;
        
            
            v20.z.i.e(new Object[0]);
            break block35;
lbl84:
            // 1 sources

            v22 = new Object[4];
            v22[3] = var13_8;
            v22[2] = var10_6;
            v22[1] = 76;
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
    
        v25.N.a(new Object[0]);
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
                long l4 = l3 = R ^ 0x515FEE58A95AL;
                l2 = l4 ^ 0x702E69177220L;
                long l5 = l4 ^ 0x300CE776ADB0L;
                n = (int)(l5 >>> 32);
                l = l5 << 32 >>> 32;
                callSite = ZkmStringPool.a("r", (long)-1015386795583480904L, (long)l3);
                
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
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-995432464023957458L, (long)l3);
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
                            long l2 = l = R ^ 0x30AF6900740EL;
                            long l3 = l2 ^ 0x1D94161738BBL;
                            long l4 = l2 ^ 0x271474B4CF9FL;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = true;
                            objectArray2[2] = clientComponent11;
                            objectArray2[1] = l4;
                            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray, (long)3269817623665597728L, (long)l);
                            blockHitResult2 = ClientComponent151.b(objectArray2);
                            callSite = ZkmStringPool.a("r", (long)3223731698508695276L, (long)l);
                            
                            blockHitResult = blockHitResult2;
                            if (callSite != null) break block12;
                        
                            if (blockHitResult.getType() != HitResult.Type.MISS) break block13;
                            return false;
                        }
                        blockHitResult = blockHitResult2;
                    }
                    
                    if (callSite != null) break block14;
                
                    if (blockHitResult.getBlockPos() == this.L.getBlockPos()) break block15;
                    return false;
                }
                blockHitResult = blockHitResult2;
            }
            
            bl = blockHitResult.getDirection() == this.L.getDirection();
        
            return bl;
        };
        booleanState2.a(new Object[]{this.M.c(objectArray)});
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
            long l8 = l7 = R ^ 0x6F28AAB1D250L;
            l6 = l8 ^ 0x4E592DFE092AL;
            long l9 = l8 ^ 0x7C74BC184396L;
            l5 = l8 ^ 0x1ED81B138D5L;
            l4 = l8 ^ 0x717C24578A49L;
            l3 = l8 ^ 0x4213D5A69EE5L;
            l2 = l8 ^ 0x7893B70569C1L;
            l = l8 ^ 0x411C89F5D81DL;
            CallSite callSite = ZkmStringPool.a("r", (long)-8439005311213854542L, (long)l7);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l9;
            bl2 = ClientComponent80.a(objectArray);
        
            {
                if (!bl2) return;
            }
            if (moduleState4.a(new Object[0])) {
                return;
            }
            
            screen = AutoWeb.l.gui.screen();
        
            {
                if (screen == null) break block41;
            }
            
            if (!(AutoWeb.l.gui.screen() instanceof ClickGuiScreen)) {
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
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8564231283258119388L, (long)l7) == false) {
            return;
        }
    
        ClientComponent11 clientComponent11 = new ClientComponent11((Entity)AutoWeb.l.player);
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        ClientComponent11 clientComponent112 = this.M.b(objectArray);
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
                    objectArray5[0] = (double)ZkmStringPool.a("r", (Object)objectArray3, (long)-8413033847551689858L, (long)l7);
                    blockHitResult = ClientComponent151.b(objectArray5);
                    
                    
                    blockHitResult2 = blockHitResult;
                
                
                    {
                        if (blockHitResult2.getType() == HitResult.Type.MISS) break block42;
                    }
                    
                    
                    if (blockHitResult.getBlockPos() == this.L.getBlockPos()) break block43;
                    break block42;
                
                
                }
                if (blockHitResult.getDirection() == this.L.getDirection()) {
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
                                long l5 = l2 = R ^ 0x59F01C8A76A0L;
                                long l6 = l5 ^ 0x2CE5B0BD366EL;
                                l3 = l5 ^ 0x2E9585014A8FL;
                                l4 = l5 ^ 0x2286D0F33265L;
                                long l7 = l5 ^ 0x39FD6B0AAAC8L;
                                l = l5 ^ 0x2F13FF840BD4L;
                                callSite = ZkmStringPool.a("r", (long)3319882696708916290L, (long)l2);
                                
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
                            object = ZkmStringPool.a("r", (Object)objectArray, (long)3448016996696224907L, (long)l2);
                        }
                        
                        if (callSite != null) break block21;
                        if (object != 0) {
                            return;
                        }
                    
                        object = this.P;
                    }
                    
                    if (callSite != null) break block22;
                
                    {
                        if (object <= 0) break block23;
                    }
                    --this.P;
                    return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3430331733730576684L, (long)l2);
            }
            
            if (callSite != null) break block24;
            if (object == 0) {
                return;
            }
        
            
            object = this.z.d(new Object[0]);
        
        }
        if (object == 0) return;
        HitResult hitResult = this.K[0];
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
        block167: {
            block181: {
                block171: {
                    block170: {
                        block169: {
                            block168: {
                                block166: {
                                    block180: {
                                        block165: {
                                            v0 = var2_2 = AutoWeb.R ^ 93144550927621L;
                                            var4_3 = v0 ^ 113705973339451L;
                                            var6_4 = v0 ^ 9804573925493L;
                                            var8_5 = v0 ^ 126452641865798L;
                                            var10_6 = v0 ^ 70499939361105L;
                                            var12_7 = v0 ^ 84822311270178L;
                                            var14_8 = v0 ^ 87468896902925L;
                                            var16_9 = v0 ^ 133446838719057L;
                                            var18_10 = v0 ^ 133649060700592L;
                                            var20_11 = v0 ^ 18821659936904L;
                                            var22_12 = v0 ^ 110396040488416L;
                                            var24_13 = v0 ^ 4910798530238L;
                                            var26_14 = v0 ^ 134966341523168L;
                                            var28_15 = v0 ^ 65987886424059L;
                                            var30_16 = v0 ^ 36985236991435L;
                                            var32_17 = v0 ^ 74908183889374L;
                                            var34_18 = v0 ^ 85891462274093L;
                                            var36_19 = v0 ^ 138864130189923L;
                                            var38_20 = v0 ^ 117608740893370L;
                                            var40_21 = v0 ^ 138963438006259L;
                                            var42_22 = v0 ^ 8391508391129L;
                                            var44_23 = v0 ^ 53557872737857L;
                                            var46_24 = v0 ^ 64308479278032L;
                                            var48_25 = v0 ^ 73727314908820L;
                                            var54_26 = ZkmStringPool.a("r", (long)-5352639208440094745L, (long)var2_2);
                                            
                                            v1 = this.z.c.a();
                                        
                                            {
                                                if (!v1) break block165;
                                            }
                                            
                                            if (!this.z.a()) break block165;
                                        
                                            v5 = true;
                                            break block180;
                                        }
                                        v5 = false;
                                    }
                                    
                                    v6 = new Object[2];
                                    v6[1] = var34_18;
                                    v6[0] = v5;
                                    v7 = ZkmStringPool.a("r", (Object)v6, (long)-5220605949895038456L, (long)var2_2);
                                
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
                                        if (v12.K != null) break block166;
                                        return;
                                    }
                                }
                                
                                v15 = this.z;
                            
                                {
                                    if (!v15.b()) break block167;
                                }
                                
                                v18 = new Object[1];
                                v18[0] = var22_12;
                                this.z.a(v18);
                                v19 = this;
                            
                                {
                                    if (v19.L == null) break block168;
                                    if (this.M != null) break block169;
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
                        v29[0] = LongState21.b;
                        var55_27 = ClientComponent118.i(v29);
                        
                        v30 = var55_27;
                    
                        {
                            if (v30 == -1) break block170;
                            if (AutoWeb.l.player.getInventory().getSelectedSlot() == var55_27) break block171;
                        }
                    }
                    v36 = new Object[1];
                    v36[0] = var14_8;
                    
                    if (!this.z.e(v36)) {
                        v37 = new Object[1];
                        v37[0] = var12_7;
                        this.z.c(v37);
                    }
                
                    this.K = null;
                    this.L = null;
                    this.O.a(new Object[0]);
                    return;
                }
                
                v39 = GhostRotations.x;
            
                {
                    var56_29 = v39.O == null ? new ClientComponent11((Entity)AutoWeb.l.player) : GhostRotations.x.O;
                }
                v42 = new Object[1];
                v42[0] = var18_10;
                v43 = new Object[4];
                v43[3] = true;
                v43[2] = var56_29;
                v43[1] = var48_25;
                v43[0] = (double)ZkmStringPool.a("r", (Object)v42, (long)-5446015419687582677L, (long)var2_2);
                var57_31 = ClientComponent151.b(v43);
                
                v44 = new Object[3];
                v44[2] = var26_14;
                v44[1] = var57_31;
                v44[0] = this.L;
                v45 = ClientComponent36.a(v44);
            
                {
                    if (!v45) ** GOTO lbl-1000
                    v54 = this;
                }
                v55 = new Object[2];
                v55[1] = this.z.j.d(new Object[0]) * 50.0;
                v55[0] = var24_13;
                if (v54.O.a(v55)) {
                    v56 = new Object[2];
                    v56[1] = var8_5;
                    v56[0] = this.L;
                    if (this.z.c(v56)) {
                        ((KeyBindingAccessor)AutoWeb.l.options.keyUse).setClickCount(1);
                        v57 = new Object[1];
                        v57[0] = var16_9;
                        this.z.b(v57);
                        this.O.a(new Object[0]);
                        this.z.j.e(new Object[0]);
                        v58 = new Object[2];
                        v58[1] = this.L;
                        v58[0] = var42_22;
                        this.y.a(v58);
                    }
                }
                break block181;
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
            
                this.O.a(new Object[0]);
            }
            this.K = null;
            this.L = null;
            return;
        }
        v63 = new Object[2];
        v63[1] = true;
        v63[0] = var10_6;
        var55_28 = ClientComponent154.a.a(v63);
        for (var56_30 = 0; var56_30 < this.K.length; ++var56_30) {
            block179: {
                block178: {
                    block177: {
                        block176: {
                            block183: {
                                block175: {
                                    block174: {
                                        block182: {
                                            block173: {
                                                block172: {
                                                    var57_32 = this.K[var56_30];
                                                    
                                                    
                                                    v64 = var57_32.getType();
                                                    v65 = HitResult.Type.BLOCK;
                                                
                                                    if (v64 == v65) {
                                                    }
                                                    ** GOTO lbl-1000
                                                
                                                    v68 = new Object[1];
                                                    v68[0] = var32_17;
                                                    v69 = new Object[3];
                                                    v69[2] = this.z.a(v68);
                                                    v69[1] = LongState21.b;
                                                    v69[0] = var44_23;
                                                    var58_37 = ClientComponent118.h(v69);
                                                    
                                                    
                                                    if (var58_37 != -1) break block172;
                                                
                                                    this.K = null;
                                                    break;
                                                
                                                }
                                                var59_39 = (BlockHitResult)var57_32;
                                                var60_40 = var59_39.getBlockPos();
                                                var61_41 = AutoWeb.l.level.getBlockState(var60_40).isAir();
                                                if (!var61_41) {
                                                    var60_40 = var60_40.relative(var59_39.getDirection());
                                                }
                                                
                                                v72 = this.J;
                                                v73 = new Object[1];
                                                v73[0] = var32_17;
                                                v74 = this.z.a(v73);
                                                v75 = var58_37;
                                                v76 = this.z.v.a();
                                            
                                                {
                                                    if (!v76) break block173;
                                                }
                                                
                                                if (!this.z.v.e(new Object[0])) break block173;
                                            
                                                v80 = true;
                                                break block182;
                                            }
                                            v80 = false;
                                        }
                                        
                                        v81 = new Object[4];
                                        v81[3] = v80;
                                        v81[2] = v75;
                                        v81[1] = var38_20;
                                        v81[0] = v74;
                                        v82 = v72.b(v81);
                                    
                                        {
                                            if (v82) break block174;
                                        }
                                        this.K = null;
                                        break;
                                    }
                                    
                                    
                                    if (!var55_28.containsKey(var60_40)) break block175;
                                
                                    v87 = var60_40.equals((Object)((ClientPlayerInteractionManagerAccessor)AutoWeb.l.gameMode).getDestroyBlockPos());
                                
                                    
                                    if (v87) break block175;
                                
                                    v90 = true;
                                    break block183;
                                }
                                v90 = false;
                            }
                            var62_42 = v90;
                            var63_43 = new AABB(var60_40);
                            
                            if (AutoWeb.l.level.getEntitiesOfClass(EndCrystal.class, var63_43, (Predicate<EndCrystal>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.entity.boss.enderdragon.EndCrystal ), (Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;)Z)()).isEmpty()) break block176;
                        
                            var62_42 = true;
                        }
                        
                        
                        if (var56_30 <= 0) break block177;
                    
                    
                        {
                            v96 = new Object[2];
                            v96[1] = var57_32.getLocation();
                            v96[0] = var36_19;
                            if (this.z.b(v96)) break block177;
                        }
                        v97 = new Object[1];
                        v97[0] = var4_3;
                        this.J.a(v97);
                        this.K = null;
                        return;
                    }
                    
                    if (AutoWeb.l.level.getBlockState(var59_39.getBlockPos()).isAir()) {
                    }
                    ** GOTO lbl-1000
                
                    {
                        v101 = var59_39;
                        v102 = var58_37 == -2;
                    }
                    
                    v103 = new Object[3];
                    v103[2] = var20_11;
                    v103[1] = v102;
                    v103[0] = v101;
                    ZkmStringPool.a("r", (Object)v103, (long)-5372915062928850986L, (long)var2_2);
                
lbl-1000:
                    // 1 sources

                    {
                        v106 = var1_1;
                        v107 = this;
                        v108 = VanillaPacketMode.Packet;
                        var50_33 = var58_37 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                        var51_34 = var59_39;
                        var52_35 = false;
                        var53_36 = this.z.w.a();
                    }
                    v109 = new Object[7];
                    v109[6] = var50_33;
                    v109[5] = var51_34;
                    v109[4] = var52_35;
                    v109[3] = var53_36;
                    v109[2] = var46_24;
                    v109[1] = v108;
                    v109[0] = v107;
                    v106.e(v109);
                    
                    ClientComponent131.a.put(var60_40, System.currentTimeMillis());
                    v110 = new Object[2];
                    v110[1] = var59_39;
                    v110[0] = var42_22;
                    this.y.a(v110);
                    v111 = this;
                
                    {
                        v111.P = this.z.b(new Object[0]);
                        if (!var62_42) break block178;
                    }
                    ClientComponent131.a.remove(var60_40);
                }
                
                continue;
            
lbl-1000:
                // 1 sources

                {
                    if (var57_32.getType() != HitResult.Type.ENTITY) continue;
                }
                var58_38 = ((EntityHitResult)var57_32).getEntity();
                
                
                if (var56_30 <= 0) break block179;
            
            
                {
                    v120 = new Object[2];
                    v120[1] = var57_32.getLocation();
                    v120[0] = var36_19;
                    if (this.z.b(v120)) break block179;
                }
                v121 = new Object[1];
                v121[0] = var4_3;
                this.J.a(v121);
                this.K = null;
                return;
            }
            AutoWeb.l.player.connection.send((Packet)new ServerboundAttackPacket(var58_38.getId()));
            AutoWeb.l.player.swing(InteractionHand.MAIN_HAND);
            v122 = new Object[2];
            v122[1] = var58_38.position();
            v122[0] = var28_15;
            ClientComponent86.b(v122);
        }
        v123 = new Object[1];
        v123[0] = var4_3;
        this.J.a(v123);
        this.K = null;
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
            var4_3 = (var2_2 = AutoWeb.R ^ var2_2) ^ 100203878553978L;
            var7_4 = new ArrayList<E>();
            var8_5 = AutoWeb.l.level.entitiesForRendering().iterator();
            var6_6 = ZkmStringPool.a("r", (long)-671979441471759108L, (long)var2_2);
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
                                                if (var2_2 < 0L || var6_6 != null) break block17;
                                            
                                                {
                                                    v3 = v0 /* !! */  instanceof LivingEntity;
                                                    v4 = var6_6;
                                                    if (var2_2 < 0L) ** GOTO lbl32
                                                    if (v4 != null) break block18;
                                                }
                                                if (v3 == 0 && var2_2 > 0L) continue;
                                                v5 = new Object[2];
                                                v5[1] = var9_7;
                                                v5[0] = var4_3;
                                                v3 = (int)this.I.b(v5);
                                            }
                                            
                                            v4 = var6_6;
lbl32:
                                            // 2 sources

                                            if (var2_2 > 0L) {
                                                if (v4 != null) break block19;
                                                if (v3 != 0) break block20;
                                            }
                                            ** GOTO lbl45
                                        
                                            if (var2_2 >= 0L) continue;
                                        }
                                        v3 = (cfr_temp_0 = var9_7.getEyePosition().distanceTo(AutoWeb.l.player.getEyePosition()) - (this.z.o.a(new Object[0]) + 2.5)) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                    }
                                    
                                    v4 = var6_6;
lbl45:
                                    // 2 sources

                                    if (var2_2 >= 0L) {
                                        if (v4 != null) break block21;
                                        if (v3 <= 0) break block22;
                                    }
                                    ** GOTO lbl58
                                
                                    if (var2_2 > 0L) continue;
                                }
                                v3 = (int)((LivingEntity)var9_7).isDeadOrDying();
                            }
                            
                            v4 = var6_6;
lbl58:
                            // 2 sources

                            if (var2_2 >= 0L) {
                                if (v4 != null) break block23;
                                if (v3 == 0) break block24;
                            }
                            ** GOTO lbl71
                        
                            if (var2_2 >= 0L) continue;
                        }
                        v3 = (cfr_temp_1 = ((LivingEntity)var9_7).getHealth() + ((LivingEntity)var9_7).getAbsorptionAmount() - 0.0f) == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                    }
                    
                    v4 = var6_6;
lbl71:
                    // 2 sources

                    if (v4 != null) continue;
                    if (v3 > 0) break block25;
                
                    if (var2_2 >= 0L) continue;
                }
                v3 = (int)var7_4.add((LivingEntity)var9_7);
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
    @EventHandler
    public void a(SingletonHolder3 singletonHolder3) {
        block6: {
            AutoWeb autoWeb;
            long l;
            long l2;
            block5: {
                l2 = R ^ 0x761459BE28A0L;
                l = l2 ^ 0x20000266741BL;
                CallSite callSite = ZkmStringPool.a("r", (long)8075719793085864514L, (long)l2);
                
                autoWeb = this;
                if (callSite != null) break block5;
            
                {
                    if (!autoWeb.D.a().booleanValue()) break block6;
                }
                autoWeb = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)autoWeb, (Object)objectArray, (long)8118585018427532049L, (long)l2);
        }
    }

    private static /* synthetic */ Float lambda$getTargets$0(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.distanceTo((Entity)AutoWeb.l.player));
    }

    private static /* synthetic */ boolean lambda$onInteract$0(EndCrystal endCrystal) {
        return true;
    }

    static {
        R = 86934804717022L;
        U = new HashMap(13);
        x = new AutoWeb();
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

