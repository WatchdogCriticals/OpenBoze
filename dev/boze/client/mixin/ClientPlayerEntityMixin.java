/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.multiplayer.ClientPacketListener
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.client.player.ClientInput
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$PosRot
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Rot
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$StatusOnly
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket$Action
 *  net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket
 *  net.minecraft.util.Mth
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.MoverType
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.projectile.ProjectileUtil
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.component.AttackRange
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 *  org.jspecify.annotations.Nullable
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GrimV3OldMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent34;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.gui.components.ClientComponent93;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.mixin.AbstractClientPlayerEntityMixin;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixininterfaces.IClientPlayerEntity;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.ElytraMace;
import dev.boze.client.systems.modules.legit.AutoMace;
import dev.boze.client.systems.modules.legit.CrystalOptimizer;
import dev.boze.client.systems.modules.legit.PearlCatch;
import dev.boze.client.systems.modules.legit.WTap;
import dev.boze.client.systems.modules.misc.AntiHunger;
import dev.boze.client.systems.modules.misc.AutoArmor;
import dev.boze.client.systems.modules.misc.ExtraChat;
import dev.boze.client.systems.modules.misc.NoEntityTrace;
import dev.boze.client.systems.modules.misc.Swing;
import dev.boze.client.systems.modules.movement.ElytraBoost;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.systems.modules.movement.GrimDisabler;
import dev.boze.client.systems.modules.movement.NoSlow;
import dev.boze.client.systems.modules.movement.TickShift;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.systems.modules.render.Nametags;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.VectorHelper7;
import dev.boze.client.utils.state.BooleanState3;
import dev.boze.client.utils.state.FloatState6;
import dev.boze.client.utils.state.ModuleState16;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState19;
import dev.boze.client.utils.state.ModuleState20;
import dev.boze.client.utils.state.ModuleState22;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={LocalPlayer.class}, priority=999)
public abstract class ClientPlayerEntityMixin
extends AbstractClientPlayerEntityMixin
implements IClientPlayerEntity {
    @Shadow
    @Final
    public ClientPacketListener connection;
    @Shadow
    private boolean crouching;
    @Shadow
    private boolean wasSprinting;
    @Shadow
    private int positionReminder;
    @Shadow
    private float xRotLast;
    @Shadow
    private float yRotLast;
    @Shadow
    private double zLast;
    @Shadow
    private double yLast;
    @Shadow
    private double xLast;
    @Shadow
    private boolean lastOnGround;
    @Shadow
    private boolean autoJumpEnabled;
    @Shadow
    @Final
    public Minecraft minecraft;
    @Shadow
    public float yBob;
    @Shadow
    public float yBobO;
    @Shadow
    public float xBob;
    @Shadow
    public float xBobO;
    @Shadow
    public ClientInput input;
    @Shadow
    private boolean lastHorizontalCollision;
    private float lastSpoofedYaw;
    private float lastSpoofedPitch;
    private long lastSpoofedTime;
    private static final long b = 86186281024204L;
    private static final Map h = new HashMap(13);

    @Shadow
    public abstract float getViewXRot(float var1);

    @Shadow
    public abstract boolean isControlledCamera();

    @Shadow
    public abstract boolean isUsingItem();

    @Shadow
    public abstract boolean isShiftKeyDown();

    @Shadow
    public abstract void updateAutoJump(float var1, float var2);

    @Shadow
    public abstract float getViewYRot(float var1);

    @Shadow
    private static HitResult filterHitResult(HitResult hitResult, Vec3 vec3, double d) {
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Unique
    public void sendMovementPackets(double d, double d2, double d3, float f, float f2, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        block51: {
            boolean bl5;
            boolean bl6;
            long l;
            block59: {
                block61: {
                    block60: {
                        block58: {
                            block57: {
                                block63: {
                                    boolean bl7;
                                    block56: {
                                        block55: {
                                            boolean bl8;
                                            double d4;
                                            double d5;
                                            block62: {
                                                block54: {
                                                    block53: {
                                                        block52: {
                                                            long l2;
                                                            long l3;
                                                            block50: {
                                                                ServerboundPlayerCommandPacket.Action action;
                                                                long l4 = l = b ^ 0x7409072ED0C7L;
                                                                l3 = l4 ^ 0x38C77A5952DBL;
                                                                l2 = l4 ^ 0x60BBD6E90C0AL;
                                                                
                                                                if (bl2 == this.wasSprinting) break block50;
                                                            
                                                                {
                                                                    action = bl2 ? ServerboundPlayerCommandPacket.Action.START_SPRINTING : ServerboundPlayerCommandPacket.Action.STOP_SPRINTING;
                                                                }
                                                                this.connection.send((Packet)new ServerboundPlayerCommandPacket((Entity)((AbstractClientPlayer)this), action));
                                                                this.wasSprinting = bl2;
                                                            }
                                                            
                                                            Object[] objectArray = new Object[1];
                                                            objectArray[0] = l3;
                                                            ClientComponent93.a(objectArray);
                                                            if (!this.isControlledCamera()) break block51;
                                                        
                                                            {
                                                                Object[] objectArray = new Object[1];
                                                                objectArray[0] = l2;
                                                                if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-1428726771486361299L, (long)l) != false || bl4) break block52;
                                                            }
                                                            if (AntiCheat.x.F.a().booleanValue()) {
                                                                f += (float)(Math.sin((double)System.currentTimeMillis() / 1000.0) * 0.1);
                                                                f2 += (float)(Math.sin((double)System.currentTimeMillis() / 2000.0) * 0.1);
                                                            }
                                                            f2 = Math.clamp(f2, -90.0f, 90.0f);
                                                            if (AntiCheat.x.E.a().booleanValue()) {
                                                                double d6 = Math.pow((Double)this.minecraft.options.sensitivity().get() * 0.6 + 0.2, 3.0) * 1.2;
                                                                f = (float)((double)f - (double)(f - ((ClientPlayerEntityAccessor)this.minecraft.player).getLastYawClient()) % d6);
                                                                f2 = (float)((double)f2 - (double)(f2 - ((ClientPlayerEntityAccessor)this.minecraft.player).getLastPitchClient()) % d6);
                                                            }
                                                            f2 = Math.clamp(f2, -90.0f, 90.0f);
                                                        }
                                                        double d7 = d - this.xLast;
                                                        double d8 = d2 - this.yLast;
                                                        double d9 = d3 - this.zLast;
                                                        d5 = f - this.yRotLast;
                                                        d4 = f2 - this.xRotLast;
                                                        
                                                        ++this.positionReminder;
                                                        if (d7 * d7 + d8 * d8 + d9 * d9 > Mth.square((double)2.0E-4)) break block53;
                                                    
                                                        {
                                                            if (this.positionReminder < 20) break block54;
                                                        }
                                                    }
                                                    bl8 = true;
                                                    break block62;
                                                }
                                                bl8 = false;
                                            }
                                            bl6 = bl8;
                                            
                                            if (d5 != 0.0) break block55;
                                        
                                            {
                                                if (d4 == 0.0) break block56;
                                            }
                                        }
                                        bl7 = true;
                                        break block63;
                                    }
                                    bl7 = bl5 = false;
                                }
                                if (this.isPassenger()) {
                                    Vec3 vec3 = this.getDeltaMovement();
                                    this.connection.send((Packet)new ServerboundMovePlayerPacket.PosRot(vec3.x, -999.0, vec3.z, f, f2, bl, this.horizontalCollision));
                                    bl6 = false;
                                } else {
                                    
                                    if (!bl6) break block57;
                                
                                    {
                                        if (!bl5 && !bl4) break block57;
                                    }
                                    this.connection.send((Packet)new ServerboundMovePlayerPacket.PosRot(d, d2, d3, f, f2, bl, this.horizontalCollision));
                                }
                                break block59;
                            }
                            
                            if (!bl6) break block58;
                            this.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(d, d2, d3, bl, this.horizontalCollision));
                            break block59;
                        
                        }
                        
                        if (!bl5) break block60;
                        this.connection.send((Packet)new ServerboundMovePlayerPacket.Rot(f, f2, bl, this.horizontalCollision));
                        break block59;
                    
                    }
                    
                    if (this.lastOnGround != bl) break block61;
                
                    {
                        if (this.lastHorizontalCollision == this.horizontalCollision) break block59;
                    }
                }
                this.connection.send((Packet)new ServerboundMovePlayerPacket.StatusOnly(bl, this.horizontalCollision));
            }
            
            if (bl6) {
                this.xLast = d;
                this.yLast = d2;
                this.zLast = d3;
                this.positionReminder = 0;
            }
        
            
            if (bl5) {
                this.yRotLast = f;
                this.xRotLast = f2;
            }
        
            this.lastOnGround = bl;
            this.lastHorizontalCollision = this.horizontalCollision;
            this.autoJumpEnabled = (Boolean)this.minecraft.options.autoJump().get();
        }
    }

    @Override
    public void sendMovementPackets(double d, double d2, double d3, float f, float f2, boolean bl) {
        this.sendMovementPackets(d, d2, d3, f, f2, bl, this.isSprinting(), this.isShiftKeyDown(), false);
    }

    @Override
    public void sendMovementPackets(double d, double d2, double d3, float f, float f2) {
        this.sendMovementPackets(d, d2, d3, f, f2, this.onGround());
    }

    @Override
    public void sendMovementPackets(double d, double d2, double d3) {
        this.sendMovementPackets(d, d2, d3, this.getYRot(), this.getXRot(), this.onGround());
    }

    @Override
    public void sendMovementPackets(float f, float f2, boolean bl) {
        this.sendMovementPackets(this.getX(), this.getY(), this.getZ(), f, f2, bl);
    }

    @Override
    public void sendMovementPackets(float f, float f2) {
        this.sendMovementPackets(this.getX(), this.getY(), this.getZ(), f, f2, this.onGround());
    }

    @Override
    public void sendMovementPackets(double d, double d2, double d3, boolean bl) {
        this.sendMovementPackets(d, d2, d3, this.getYRot(), this.getXRot(), bl);
    }

    @Override
    public void sendMovementPackets(boolean bl) {
        this.sendMovementPackets(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot(), bl);
    }

    @Override
    public void boze_tick() {
        this.tick();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"sendPosition"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSendMovementPackets(CallbackInfo var1_1) {
        block152: {
            block151: {
                block145: {
                    block154: {
                        block156: {
                            block150: {
                                block148: {
                                    block155: {
                                        block149: {
                                            block147: {
                                                block146: {
                                                    block144: {
                                                        block143: {
                                                            block153: {
                                                                block142: {
                                                                    block141: {
                                                                        v0 = var2_2 = ClientPlayerEntityMixin.b ^ 95987944807894L;
                                                                        var4_3 = v0 ^ 105116430461665L;
                                                                        var6_4 = v0 ^ 70076747560624L;
                                                                        var8_5 = v0 ^ 51455508143868L;
                                                                        v1 = v0 ^ 88054344320659L;
                                                                        var10_6 = v1 >>> 8;
                                                                        var12_7 = (int)(v1 << 56 >>> 56);
                                                                        var13_8 = v0 ^ 75866196661715L;
                                                                        var15_9 = v0 ^ 80268872042188L;
                                                                        var17_10 = v0 ^ 66029401659361L;
                                                                        var19_11 = v0 ^ 74759251263771L;
                                                                        
                                                                        if (this != this.minecraft.player) {
                                                                            return;
                                                                        }
                                                                    
                                                                        
                                                                        if (ClientComponent81.s) {
                                                                            var1_1.cancel();
                                                                            return;
                                                                        }
                                                                    
                                                                        FloatState6.a(new Object[0]);
                                                                        if (ZkmStringPool.a("\u00fd", (Object)GrimDisabler.x, (Object)new Object[0], (long)7027299919628879896L, (long)var2_2) == false) break block143;
                                                                        v4 = new Object[3];
                                                                        v4[2] = Float.valueOf(this.getXRot());
                                                                        v4[1] = Float.valueOf(this.getYRot());
                                                                        v4[0] = NCPGrimMode4.NCP;
                                                                        var21_12 = ClientComponent5.a(v4);
                                                                        var21_12.b(new Object[]{true});
                                                                        Bootstrap.d.post(var21_12);
                                                                        var22_14 = this.getX() - this.xLast;
                                                                        var24_16 = this.getY() - this.yLast;
                                                                        var26_19 = this.getZ() - this.zLast;
                                                                        
                                                                        if (var22_14 * var22_14 + var24_16 * var24_16 + var26_19 * var26_19 > Mth.square((double)2.0E-4)) break block141;
                                                                    
                                                                        {
                                                                            if (this.positionReminder < 20) break block142;
                                                                        }
                                                                    }
                                                                    v7 = true;
                                                                    break block153;
                                                                }
                                                                v7 = false;
                                                            }
                                                            var28_22 = v7;
                                                            
                                                            if (!var28_22) break block143;
                                                        
                                                            {
                                                                if (var22_14 == 0.0 || var26_19 == 0.0) break block143;
                                                            }
                                                            this.sendMovementPackets(this.getX(), this.getY(), this.getZ(), this.getYRot(), 420.0f + (float)Math.random(), this.onGround(), this.isSprinting(), this.isShiftKeyDown(), true);
                                                            var1_1.cancel();
                                                            return;
                                                        }
                                                        
                                                        ClientComponent131.a(new Object[0]);
                                                        if (ZkmStringPool.a("\u00fd", (Object)NoSlow.x, (Object)new Object[0], (long)7027299919628879896L, (long)var2_2) == false) break block144;
                                                    
                                                        {
                                                            v15 = new Object[1];
                                                            v15[0] = var4_3;
                                                        }
                                                        if (ZkmStringPool.a("\u00fd", (Object)NoSlow.x, (Object)v15, (long)6944443415848965355L, (long)var2_2) == GrimV3OldMode.GrimV2Old && this.isUsingItem() && this.getUseItem().getItem() != Items.BOW) {
                                                            this.connection.send((Packet)new ServerboundSetCarriedItemPacket(this.getInventory().getSelectedSlot() % 8 + 1));
                                                            this.connection.send((Packet)new ServerboundSetCarriedItemPacket(this.getInventory().getSelectedSlot()));
                                                        }
                                                    }
                                                    
                                                    ClientComponent81.a = this.getInventory().getSelectedSlot();
                                                    if (ZkmStringPool.a("\u00fd", (Object)NoSlow.x, (Object)new Object[0], (long)7027299919628879896L, (long)var2_2) != false) {
                                                    }
                                                    ** GOTO lbl-1000
                                                
                                                    {
                                                        v20 = new Object[1];
                                                        v20[0] = var4_3;
                                                    }
                                                    if (ZkmStringPool.a("\u00fd", (Object)NoSlow.x, (Object)v20, (long)6944443415848965355L, (long)var2_2) == GrimV3OldMode.GrimV2Old && this.isUsingItem() && this.getUseItem().getItem() != Items.BOW) {
                                                        v21 = true;
                                                    } else lbl-1000:
                                                    // 2 sources

                                                    {
                                                        v21 = false;
                                                    }
                                                    var21_13 = v21;
                                                    var22_15 = ClientComponent34.a.a(new Object[0]);
                                                    v22 = new Object[1];
                                                    v22[0] = var6_4;
                                                    var23_25 = ZkmStringPool.a("\u00fd", (Object)AntiCheat.x, (Object)v22, (long)7070198353351634677L, (long)var2_2);
                                                    
                                                    if (!var22_15 && !var21_13) break block145;
                                                
                                                    var1_1.cancel();
                                                    var24_17 /* !! */  = null;
                                                    
                                                    if (!var21_13 || this.minecraft.hitResult instanceof BlockHitResult) break block146;
                                                
                                                    var24_17 /* !! */  = new BlockHitResult(new Vec3(this.getX() + 0.5, this.getY(), this.getZ() + 0.5), Direction.UP, BlockPos.containing((Position)this.position()).below(), false);
                                                }
                                                v25 = new Object[1];
                                                v25[0] = var8_5;
                                                v26 = new Object[1];
                                                v26[0] = var17_10;
                                                v27 = new Object[10];
                                                v27[9] = this.isShiftKeyDown();
                                                v27[8] = (int)((byte)var12_7);
                                                v27[7] = this.isSprinting();
                                                v27[6] = this.onGround();
                                                v27[5] = Float.valueOf(ClientComponent34.a.b(v26));
                                                v27[4] = Float.valueOf(ClientComponent34.a.a(v25));
                                                v27[3] = this.getZ();
                                                v27[2] = var10_6;
                                                v27[1] = this.getY();
                                                v27[0] = this.getX();
                                                var25_26 = ModuleState20.a(v27);
                                                
                                                var25_26.b(new Object[]{ClientComponent34.a.a(new Object[0])});
                                                Bootstrap.d.post(var25_26);
                                                if (var25_26.m) {
                                                    return;
                                                }
                                            
                                                v29 = new Object[3];
                                                v29[2] = Float.valueOf(var25_26.h);
                                                v29[1] = Float.valueOf(var25_26.g);
                                                v29[0] = NCPGrimMode4.NCP;
                                                var26_20 = ClientComponent5.a(v29);
                                                
                                                var26_20.b(new Object[]{ClientComponent34.a.a(new Object[0])});
                                                Bootstrap.d.post(var26_20);
                                                if (!var22_15) break block147;
                                            
                                                if (var23_25 == false || this.getX() == this.xLast && this.getY() == this.yLast && this.getZ() == this.zLast) break block147;
                                                v34 = new Object[1];
                                                v34[0] = var8_5;
                                                v35 = new Object[1];
                                                v35[0] = var17_10;
                                                this.connection.send((Packet)new ServerboundMovePlayerPacket.PosRot(this.xLast, this.yLast, this.zLast, ClientComponent34.a.a(v34), ClientComponent34.a.b(v35), this.lastOnGround, this.lastHorizontalCollision));
                                                ClientComponent81.g = this.yRotLast;
                                                ClientComponent81.h = this.xRotLast;
                                                v36 = new Object[5];
                                                v36[4] = var22_15;
                                                v36[3] = this.getLookAngle();
                                                v36[2] = Float.valueOf(var25_26.h);
                                                v36[1] = Float.valueOf(var25_26.g);
                                                v36[0] = SequentialVanillaMode.Sequential;
                                                var27_28 = ClientComponent8.a(v36);
                                                Bootstrap.d.post(var27_28);
                                                this.sendMovementPackets(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot(), this.onGround(), this.isSprinting(), this.isShiftKeyDown(), true);
                                                v37 = new Object[1];
                                                v37[0] = var8_5;
                                                this.yRotLast = ClientComponent34.a.a(v37);
                                                v38 = new Object[1];
                                                v38[0] = var17_10;
                                                this.xRotLast = ClientComponent34.a.b(v38);
                                                break block154;
                                            }
                                            
                                            ClientComponent81.g = this.yRotLast;
                                            ClientComponent81.h = this.xRotLast;
                                            if (!var22_15) break block148;
                                            v39 = new Object[1];
                                            v39[0] = var13_8;
                                            if (ZkmStringPool.a("\u00fd", (Object)AntiCheat.x, (Object)v39, (long)7006832494514656664L, (long)var2_2) == false) break block148;
                                        
                                            v41 = new Object[5];
                                            v41[4] = var22_15;
                                            v41[3] = this.getLookAngle();
                                            v41[2] = Float.valueOf(var25_26.h);
                                            v41[1] = Float.valueOf(var25_26.g);
                                            v41[0] = SequentialVanillaMode.Sequential;
                                            var27_28 = ClientComponent8.a(v41);
                                            
                                            Bootstrap.d.post(var27_28);
                                            v42 = this;
                                            v43 = this.getX();
                                            v44 = this.getY();
                                            v45 = this.getZ();
                                            v46 = var26_20.e;
                                            if (!var21_13) break block149;
                                        
                                            {
                                                if (var24_17 /* !! */  != null) break block149;
                                            }
                                            v49 = 90.0f;
                                            break block155;
                                        }
                                        v49 = var26_20.f;
                                    }
                                    v42.sendMovementPackets(v43, v44, v45, v46, v49, this.onGround(), this.isSprinting(), this.isShiftKeyDown(), false);
                                    break block154;
                                }
                                
                                v50 = this;
                                v51 = this.getX();
                                v52 = this.getY();
                                v53 = this.getZ();
                                v54 = var26_20.e;
                                if (!var21_13) break block150;
                            
                                {
                                    if (var24_17 /* !! */  != null) break block150;
                                }
                                v57 = 90.0f;
                                break block156;
                            }
                            v57 = var26_20.f;
                        }
                        v50.sendMovementPackets(v51, v52, v53, v54, v57, this.onGround(), this.isSprinting(), this.isShiftKeyDown(), false);
                        v58 = new Object[5];
                        v58[4] = var22_15;
                        v58[3] = this.getLookAngle();
                        v58[2] = Float.valueOf(var25_26.h);
                        v58[1] = Float.valueOf(var25_26.g);
                        v58[0] = SequentialVanillaMode.Sequential;
                        var27_28 = ClientComponent8.a(v58);
                        Bootstrap.d.post(var27_28);
                    }
                    
                    Options.M.a(new Object[0]);
                    if (this.getInventory().getSelectedSlot() != ClientComponent81.a) {
                        this.getInventory().setSelectedSlot(ClientComponent81.a);
                    }
                
                    if (var21_13) {
                        var28_23 = this.minecraft.hitResult;
                        if (var28_23 instanceof BlockHitResult) {
                            var27_28 = (BlockHitResult)var28_23;
                            var24_17 /* !! */  = var27_28;
                        } else if (var24_17 /* !! */  == null) {
                            var24_17 /* !! */  = new BlockHitResult(new Vec3(this.getX() + 0.5, this.getY(), this.getZ() + 0.5), Direction.UP, BlockPos.containing((Position)this.position()).below(), false);
                        }
                        v60 = new Object[3];
                        v60[2] = var24_17 /* !! */ ;
                        v60[1] = InteractionHand.MAIN_HAND;
                        v60[0] = var15_9;
                        ClientComponent140.a(v60);
                    }
                    return;
                }
                ClientComponent81.g = this.yRotLast;
                ClientComponent81.h = this.xRotLast;
                v61 = new Object[10];
                v61[9] = this.isShiftKeyDown();
                v61[8] = (int)((byte)var12_7);
                v61[7] = this.isSprinting();
                v61[6] = this.onGround();
                v61[5] = Float.valueOf(this.getXRot());
                v61[4] = Float.valueOf(this.getYRot());
                v61[3] = this.getZ();
                v61[2] = var10_6;
                v61[1] = this.getY();
                v61[0] = this.getX();
                var24_18 = Bootstrap.d.post(ModuleState20.a(v61));
                
                if (var24_18.m) {
                    var1_1.cancel();
                    return;
                }
            
                v63 = new Object[1];
                v63[0] = var8_5;
                v64 = new Object[1];
                v64[0] = var17_10;
                v65 = new Object[3];
                v65[2] = Float.valueOf(ClientComponent34.a.b(v64));
                v65[1] = Float.valueOf(ClientComponent34.a.a(v63));
                v65[0] = NCPGrimMode4.NCP;
                var25_27 = ClientComponent5.a(v65);
                
                Bootstrap.d.post(var25_27);
                TickShift.P = true;
                if (var25_27.a(new Object[0])) {
                    var1_1.cancel();
                    this.sendMovementPackets(var24_18.d, var24_18.e, var24_18.f, var25_27.e, var25_27.f, var24_18.i, var24_18.j, var24_18.k, var25_27.g);
                    this.lastSpoofedYaw = var25_27.e;
                    this.lastSpoofedPitch = var25_27.f;
                    this.lastSpoofedTime = System.currentTimeMillis();
                    Options.M.a(new Object[0]);
                }
            
                v67 = new Object[5];
                v67[4] = false;
                v67[3] = this.getLookAngle();
                v67[2] = Float.valueOf(var24_18.h);
                v67[1] = Float.valueOf(var24_18.g);
                v67[0] = SequentialVanillaMode.Sequential;
                var26_21 = ClientComponent8.a(v67);
                Bootstrap.d.post(var26_21);
                while (!var24_18.l.isEmpty()) {
                    var27_29 = (BooleanState3)var24_18.l.poll();
                    
                    if (var27_29.a) {
                        var1_1.cancel();
                        this.sendMovementPackets(var24_18.d, var24_18.e, var24_18.f, var27_29.c, var27_29.d, var24_18.i, var24_18.j, var24_18.k, var27_29.b);
                        this.lastSpoofedYaw = var27_29.c;
                        this.lastSpoofedPitch = var27_29.d;
                        this.lastSpoofedTime = System.currentTimeMillis();
                        Options.M.a(new Object[0]);
                    }
                
                    
                    if (var27_29.e == null) continue;
                    var27_29.e.run();
                
                }
                
                if (var1_1.isCancelled()) break block151;
            
                {
                    v80 = new Object[1];
                    v80[0] = var19_11;
                }
                if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)v80, (long)7006765218881762364L, (long)var2_2) == false && (System.currentTimeMillis() - this.lastSpoofedTime < (long)(AntiCheat.x.G.a(new Object[0]) * 50) || var24_18.e != this.getY() || var24_18.d != this.getX() || var24_18.f != this.getZ() || var24_18.i != this.onGround() || var24_18.j != this.isSprinting() || var24_18.k != this.isShiftKeyDown())) {
                    var1_1.cancel();
                    
                    TickShift.P = System.currentTimeMillis() - this.lastSpoofedTime < 370L;
                    v81 = this;
                    v82 = var24_18.d;
                    v83 = var24_18.e;
                    v84 = var24_18.f;
                    v85 = System.currentTimeMillis() - this.lastSpoofedTime < 370L ? this.lastSpoofedYaw : var24_18.g;
                
                    
                    v87 = System.currentTimeMillis() - this.lastSpoofedTime < 370L ? this.lastSpoofedPitch : var24_18.h;
                
                    v81.sendMovementPackets(v82, v83, v84, v85, v87, var24_18.i, var24_18.j, var24_18.k, false);
                    Options.M.a(new Object[0]);
                }
            }
            
            TickShift.P = false;
            if (this.getInventory().getSelectedSlot() != ClientComponent81.a) {
                this.getInventory().setSelectedSlot(ClientComponent81.a);
            }
        
            
            if (ZkmStringPool.a("\u00fd", (Object)NoSlow.x, (Object)new Object[0], (long)7027299919628879896L, (long)var2_2) == false) break block152;
        
            {
                v93 = new Object[1];
                v93[0] = var4_3;
            }
            if (ZkmStringPool.a("\u00fd", (Object)NoSlow.x, (Object)v93, (long)6944443415848965355L, (long)var2_2) == GrimV3OldMode.GrimV2Old && this.isUsingItem() && this.getUseItem().getItem() != Items.BOW) {
                var27_29 = new BlockHitResult(new Vec3(this.getX() + 0.5, this.getY(), this.getZ() + 0.5), Direction.UP, BlockPos.containing((Position)this.position()).below(), false);
                var29_30 = this.minecraft.hitResult;
                if (var29_30 instanceof BlockHitResult) {
                    var28_24 = (BlockHitResult)var29_30;
                    var27_29 = var28_24;
                }
                v94 = new Object[3];
                v94[2] = var27_29;
                v94[1] = InteractionHand.MAIN_HAND;
                v94[0] = var15_9;
                ClientComponent140.a(v94);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapOperation(method={"sendIsSprintingIfNeeded"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;isSprinting()Z")})
    private boolean sendSprintingPacket$isSprinting(LocalPlayer localPlayer, Operation operation) {
        long l = b ^ 0x7BF2BB47D884L;
        
        if (ZkmStringPool.a("\u00fd", (Object)AntiHunger.x, (Object)new Object[0], (long)-1956866036263170742L, (long)l) == false) return (Boolean)operation.call(new Object[]{localPlayer});
    
        if (!AntiHunger.x.y.a().booleanValue()) return (Boolean)operation.call(new Object[]{localPlayer});
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @ModifyExpressionValue(method={"handlePortalTransitionEffect"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Gui;screen()Lnet/minecraft/client/gui/screens/Screen;")})
    private Screen tickNausea$currentScreen(Screen screen) {
        long l = b ^ 0x5BB642963378L;
        
        if (ZkmStringPool.a("\u00fd", (Object)NoSlow.x, (Object)new Object[0], (long)1093232255705294518L, (long)l) == false) return screen;
    
        if (!NoSlow.x.M.a().booleanValue()) return screen;
        return null;
    }

    @Inject(method={"aiStep"}, at={@At(value="HEAD")})
    private void onPlayerTickPre(CallbackInfo callbackInfo) {
        if (this != this.minecraft.player) {
            return;
        }
        Bootstrap.d.post(PlayerHelper3.a(new Object[]{Minecraft.getInstance().player}));
    }

    @Inject(method={"aiStep"}, at={@At(value="TAIL")})
    private void onPlayerTickPost(CallbackInfo callbackInfo) {
        if (this != this.minecraft.player) {
            return;
        }
        Bootstrap.d.post(PlayerHelper2.a(new Object[]{Minecraft.getInstance().player}));
    }

    @Inject(method={"tick"}, at={@At(value="TAIL")})
    private void tick$TAIL(CallbackInfo callbackInfo) {
        long l = b ^ 0x45428BF2AB0BL;
        long l2 = l ^ 0x588276611710L;
        
        if (this != this.minecraft.player) {
            return;
        }
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)Nametags.x, (Object)objectArray, (long)-7660386014799059334L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)WTap.x, (Object)new Object[0], (long)-7652638994708362881L, (long)l);
    }

    @Inject(method={"move"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/AbstractClientPlayer;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V")}, cancellable=true)
    public void onMove(MoverType moverType, Vec3 vec3, CallbackInfo callbackInfo) {
        long l = b ^ 0x501551D29E12L;
        long l2 = l ^ 0x7A2A9AF23E5DL;
        
        if (this != this.minecraft.player) {
            return;
        }
    
        callbackInfo.cancel();
        Object[] objectArray = new Object[3];
        objectArray[2] = vec3;
        objectArray[1] = moverType;
        objectArray[0] = l2;
        ModuleState17 moduleState17 = Bootstrap.d.post(ModuleState17.a(objectArray));
        if (!moduleState17.a(new Object[0])) {
            double d = this.getX();
            double d2 = this.getZ();
            super.move(moduleState17.d, moduleState17.e);
            float f = (float)(this.getX() - d);
            float f2 = (float)(this.getZ() - d2);
            this.updateAutoJump(f, f2);
            this.addWalkedDistance(Mth.length((float)f, (float)f2) * 0.6f);
        }
    }

    @Redirect(method={"swing"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/AbstractClientPlayer;swing(Lnet/minecraft/world/InteractionHand;)V"))
    private void onSwingHand(AbstractClientPlayer abstractClientPlayer, InteractionHand interactionHand) {
        long l = b ^ 0x2A3356E332F4L;
        
        if (this != this.minecraft.player) {
            return;
        }
    
        
        if (ZkmStringPool.a("\u00fd", (Object)Swing.x, (Object)new Object[0], (long)1055954976450619194L, (long)l) == false) {
            abstractClientPlayer.swing(interactionHand, false);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Redirect(method={"handlePortalTransitionEffect"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gui/Gui;screen()Lnet/minecraft/client/gui/screens/Screen;"))
    private Screen getScreenUpdateNausea(Gui gui) {
        long l = b ^ 0x776F8B4A9401L;
        
        if (this != Minecraft.getInstance().player) {
            return gui.screen();
        }
    
        
        if (ZkmStringPool.a("\u00fd", (Object)ExtraChat.x, (Object)new Object[0], (long)-6317745262696824369L, (long)l) == false) return gui.screen();
    
        {
            if (ZkmStringPool.a("\u00fd", (Object)ExtraChat.x, (long)-6153940589073723867L, (long)l) == false) return gui.screen();
            if (ExtraChat.x.H.a() == false) return gui.screen();
            return null;
        }
    }

    @Inject(method={"aiStep"}, at={@At(value="HEAD")})
    private void onTickMovementPre(CallbackInfo callbackInfo) {
        long l;
        long l2 = l = b ^ 0x26AD06E4022BL;
        long l3 = l2 ^ 0x12738A565C53L;
        long l4 = l2 ^ 0x6EEBF99E3CCEL;
        long l5 = l2 ^ 0x2F29C939E56AL;
        long l6 = l2 ^ 0x58F8BDACAC0BL;
        long l7 = l2 ^ 0x43F38F574B6EL;
        long l8 = l2 ^ 0xA59FA631B75L;
        
        if (this != this.minecraft.player) {
            return;
        }
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l6;
        ZkmStringPool.a("\u00fd", (Object)ElytraBoost.x, (Object)objectArray, (long)4499325961878807903L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)objectArray2, (long)4393010875692617838L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l8;
        ZkmStringPool.a("\u00fd", (Object)AutoArmor.x, (Object)objectArray3, (long)4330671662214124415L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l7;
        ZkmStringPool.a("\u00fd", (Object)ElytraMace.x, (Object)objectArray4, (long)4593452991775601347L, (long)l);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)PearlCatch.x, (Object)objectArray5, (long)4521216314610859600L, (long)l);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l5;
        ZkmStringPool.a("\u00fd", (Object)AutoMace.x, (Object)objectArray6, (long)4449419137992854296L, (long)l);
        ModuleState16 moduleState16 = Bootstrap.d.post(ModuleState16.a(new Object[0]));
        
        if (moduleState16.a(new Object[0])) {
            ClientComponent81.d = true;
        }
    
    }

    @Inject(method={"aiStep"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/Minecraft;getTutorial()Lnet/minecraft/client/tutorial/Tutorial;")})
    private void onTickMovementMid(CallbackInfo callbackInfo) {
        long l;
        long l2 = l = b ^ 0x7A439283387FL;
        long l3 = l2 ^ 0x1CBF7387078CL;
        long l4 = l2 ^ 0x3A548DD73806L;
        
        if (this != this.minecraft.player) {
            return;
        }
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)ElytraBoost.x, (Object)objectArray, (long)354796070183960233L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)AutoArmor.x, (Object)objectArray2, (long)91406226272019210L, (long)l);
    }

    @Inject(method={"aiStep"}, at={@At(value="TAIL")})
    private void onTickMovementPost(CallbackInfo callbackInfo) {
        if (this != this.minecraft.player) {
            return;
        }
        ClientComponent81.d = false;
    }

    @Inject(method={"isUsingItem"}, at={@At(value="HEAD")}, cancellable=true)
    private void onIsUsingItem(CallbackInfoReturnable callbackInfoReturnable) {
        if (this != this.minecraft.player) {
            return;
        }
        if (ClientComponent81.d) {
            callbackInfoReturnable.setReturnValue((Object)false);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"isMovingSlowly"}, at={@At(value="HEAD")}, cancellable=true)
    private void onShouldSlowDown(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        block16: {
            l = b ^ 0x78E40A9D93FL;
            
            if (this != this.minecraft.player) {
                return;
            }
        
            
            if (ZkmStringPool.a("\u00fd", (Object)NoSlow.x, (Object)new Object[0], (long)-1914965759022347023L, (long)l) == false) return;
        
            {
                if (!NoSlow.x.N.a().booleanValue() || !this.isShiftKeyDown()) break block16;
            }
            callbackInfoReturnable.setReturnValue((Object)false);
        }
        
        if (NoSlow.x.O.a() == false) return;
    
        {
            if (!this.isVisuallyCrawling()) return;
        }
        callbackInfoReturnable.setReturnValue((Object)false);
    }

    @Inject(method={"moveTowardsClosestSpace"}, at={@At(value="HEAD")}, cancellable=true)
    private void onPushOutOfBlocks(double d, double d2, CallbackInfo callbackInfo) {
        if (this != this.minecraft.player) {
            return;
        }
        ModuleState19 moduleState19 = Bootstrap.d.post(ModuleState19.a(new Object[]{false}));
        if (moduleState19.a(new Object[0])) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"drop(Z)Z"}, at={@At(value="HEAD")})
    private void dropSelectedItem$HEAD(boolean bl, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = b ^ 0x69E8B7F3DBDEL;
        long l3 = l2 ^ 0xAEAE3E5170L;
        long l4 = l2 ^ 0x3DF33518CA2CL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        if (PacketComponent2.a(objectArray) != null) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l4;
            objectArray3[0] = PacketComponent2.a(objectArray2);
            PacketComponent2.i(objectArray3);
            ((ClientPlayerInteractionManagerAccessor)this.minecraft.gameMode).callEnsureHasSentCarriedItem();
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WrapOperation(method={"raycastHitResult(FLnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/phys/HitResult;"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/item/component/AttackRange;getClosesetHit(Lnet/minecraft/world/entity/Entity;FLjava/util/function/Predicate;)Lnet/minecraft/world/phys/HitResult;")})
    private HitResult getCrosshairTarget$getHitResult(AttackRange attackRange, Entity entity, float f, Predicate predicate, Operation operation) {
        long l;
        long l2;
        block19: {
            long l3 = l2 = b ^ 0x80376606D74L;
            long l4 = l3 ^ 0x571F771A86F5L;
            l = l3 ^ 0x1A8BEEEC60A7L;
            
            if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)5847822157755087034L, (long)l2) == false) break block19;
        
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)objectArray, (long)5954617746631498633L, (long)l2) == false) break block19;
                return null;
            }
        }
        ModuleState22 moduleState22 = Bootstrap.d.post(ModuleState22.a(new Object[0]));
        
        if (moduleState22.a(new Object[0])) {
            return null;
        }
    
        HitResult hitResult = (HitResult)operation.call(new Object[]{attackRange, entity, Float.valueOf(f), predicate});
        if (!(hitResult instanceof EntityHitResult)) return hitResult;
        EntityHitResult entityHitResult = (EntityHitResult)hitResult;
        
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = entityHitResult.getEntity();
        if (ZkmStringPool.a("\u00fd", (Object)NoEntityTrace.x, (Object)objectArray, (long)5985383296320944841L, (long)l2) != false) {
            return null;
        }
    
        
        if (ZkmStringPool.a("\u00fd", (Object)CrystalOptimizer.x, (Object)new Object[0], (long)5847822157755087034L, (long)l2) == false) return hitResult;
    
        {
            if (!(entityHitResult.getEntity() instanceof EndCrystal)) return hitResult;
            if (System.currentTimeMillis() - ((IEndCrystalEntity)entityHitResult.getEntity()).getLastAttackTime() >= 1000L) return hitResult;
            return null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WrapOperation(method={"pick(Lnet/minecraft/world/entity/Entity;DDF)Lnet/minecraft/world/phys/HitResult;"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/projectile/ProjectileUtil;getEntityHitResult(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;D)Lnet/minecraft/world/phys/EntityHitResult;")})
    private static @Nullable EntityHitResult getCrosshairTarget$raycast(Entity entity, Vec3 vec3, Vec3 vec32, AABB aABB, Predicate predicate, double d, Operation operation) {
        long l = b ^ 0x3B613C0D17BCL;
        long l2 = l ^ 0x29E9A4811A6FL;
        EntityHitResult entityHitResult = (EntityHitResult)operation.call(new Object[]{entity, vec3, vec32, aABB, predicate, d});
        
        if (entityHitResult == null) {
            return null;
        }
    
        
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = entityHitResult.getEntity();
        if (ZkmStringPool.a("\u00fd", (Object)NoEntityTrace.x, (Object)objectArray, (long)3015275430109855745L, (long)l) != false) {
            return null;
        }
    
        
        if (ZkmStringPool.a("\u00fd", (Object)CrystalOptimizer.x, (Object)new Object[0], (long)3165907559115326066L, (long)l) == false) return entityHitResult;
    
        {
            if (!(entityHitResult.getEntity() instanceof EndCrystal)) return entityHitResult;
            if (System.currentTimeMillis() - ((IEndCrystalEntity)entityHitResult.getEntity()).getLastAttackTime() >= 1000L) return entityHitResult;
            return null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"pick(Lnet/minecraft/world/entity/Entity;DDF)Lnet/minecraft/world/phys/HitResult;"}, at={@At(value="HEAD")}, cancellable=true)
    private static void getCrosshairTarget$HEAD(Entity entity2, double d, double d2, float f, CallbackInfoReturnable callbackInfoReturnable) {
        ModuleState22 moduleState22;
        block28: {
            BlockHitResult blockHitResult;
            CallSite callSite;
            block30: {
                long l;
                long l2;
                long l3;
                long l4;
                block29: {
                    long l5 = l4 = b ^ 0x4B42DB64585EL;
                    long l6 = l5 ^ 0x596D1540AE8AL;
                    long l7 = l5 ^ 0x145EDA1EB3DFL;
                    l3 = l5 ^ 0x6A9C752277E1L;
                    l2 = l5 ^ 0x44428A44EA5FL;
                    l = l5 ^ 0x59CA43E8558DL;
                    
                    if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)7209664892106853776L, (long)l4) == false) break block28;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l7;
                        if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)objectArray, (long)7460580066937876131L, (long)l4) == false) break block28;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l6;
                        if (ClientComponent80.a(objectArray2)) break block29;
                        return;
                    }
                }
                double d3 = Math.max(d, d2);
                double d4 = Mth.square((double)d3);
                callSite = ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[]{Float.valueOf(f)}, (long)7372260853065426166L, (long)l4);
                Object[] objectArray = new Object[2];
                objectArray[1] = Float.valueOf(f);
                objectArray[0] = l3;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = Float.valueOf(f);
                objectArray3[0] = l2;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = Float.valueOf((float)ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)objectArray3, (long)7401993923696369414L, (long)l4));
                objectArray4[0] = Float.valueOf((float)ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)objectArray, (long)7428354677018475841L, (long)l4));
                Vec3 vec3 = VectorHelper7.a(objectArray4);
                Vec3 vec32 = callSite.add(vec3.x * d3, vec3.y * d3, vec3.z * d3);
                blockHitResult = Minecraft.getInstance().level.clip(new ClipContext((Vec3)callSite, vec32, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (Entity)Minecraft.getInstance().player));
                double d5 = blockHitResult.getLocation().distanceToSqr((Vec3)callSite);
                if (blockHitResult.getType() != HitResult.Type.MISS) {
                    d4 = d5;
                    d3 = Math.sqrt(d4);
                }
                float f2 = 1.0f;
                AABB aABB = ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)7276775148289621038L, (long)l4).expandTowards(vec3.scale(d3)).inflate(1.0, 1.0, 1.0);
                ModuleState22 moduleState222 = Bootstrap.d.post(ModuleState22.a(new Object[0]));
                if (!moduleState222.a(new Object[0])) {
                    Object[] objectArray5;
                    EntityHitResult entityHitResult = ProjectileUtil.getEntityHitResult((Entity)entity2, (Vec3)callSite, (Vec3)vec32, (AABB)aABB, entity -> !entity.isSpectator() && entity.isPickable(), (double)d4);
                    
                    if (entityHitResult == null) break block30;
                
                    {
                        if (!(entityHitResult.getLocation().distanceToSqr((Vec3)callSite) < d5)) break block30;
                        objectArray5 = new Object[2];
                        objectArray5[1] = l;
                        objectArray5[0] = entityHitResult.getEntity();
                    }
                    if (!(ZkmStringPool.a("\u00fd", (Object)NoEntityTrace.x, (Object)objectArray5, (long)7366227786295414755L, (long)l4) != false || ZkmStringPool.a("\u00fd", (Object)CrystalOptimizer.x, (Object)new Object[0], (long)7209664892106853776L, (long)l4) != false && entityHitResult.getEntity() instanceof EndCrystal && System.currentTimeMillis() - ((IEndCrystalEntity)entityHitResult.getEntity()).getLastAttackTime() < 1000L)) {
                        callbackInfoReturnable.setReturnValue((Object)ClientPlayerEntityMixin.filterHitResult((HitResult)entityHitResult, (Vec3)callSite, d2));
                    }
                }
            }
            callbackInfoReturnable.setReturnValue((Object)ClientPlayerEntityMixin.filterHitResult((HitResult)blockHitResult, (Vec3)callSite, d));
            return;
        }
        if (!(moduleState22 = Bootstrap.d.post(ModuleState22.a(new Object[0]))).a(new Object[0])) return;
        double d6 = Math.max(d, d2);
        Vec3 vec3 = entity2.getEyePosition(f);
        HitResult hitResult = entity2.pick(d6, f, false);
        callbackInfoReturnable.setReturnValue((Object)ClientPlayerEntityMixin.filterHitResult(hitResult, vec3, d));
    }
}

