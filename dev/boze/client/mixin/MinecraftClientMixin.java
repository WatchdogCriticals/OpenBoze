/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.Options
 *  net.minecraft.client.main.GameConfig
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.multiplayer.MultiPlayerGameMode
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.gen.Invoker
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.Slice
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.boze.api.BozeInstance;
import dev.boze.api.event.EventTick$Post;
import dev.boze.api.event.EventTick$Pre;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent34;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.gui.components.TextComponent4;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.renderer.BozeESPImageRenderHelper;
import dev.boze.client.renderer.GlintUniformHelper;
import dev.boze.client.renderer.GuiUniformHelper;
import dev.boze.client.renderer.SkyUniformHelper;
import dev.boze.client.renderer.TransformUniformHelper;
import dev.boze.client.renderer.UMaskRenderHelper;
import dev.boze.client.renderer.WorldEspUniformHelper;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.systems.modules.legit.AutoClicker;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.legit.NoMissDelay;
import dev.boze.client.systems.modules.misc.AutoEat;
import dev.boze.client.systems.modules.misc.FPS;
import dev.boze.client.systems.modules.misc.Framerate;
import dev.boze.client.systems.modules.misc.MCA;
import dev.boze.client.systems.modules.misc.MiningTweaks;
import dev.boze.client.systems.modules.misc.MultiTask;
import dev.boze.client.systems.modules.misc.Timer;
import dev.boze.client.utils.AutoMineModuleHelper;
import dev.boze.client.utils.StateGuiHelper;
import dev.boze.client.utils.VectorHelper16;
import dev.boze.client.utils.access.ClientAccessor13;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.data.SingletonHolder7;
import dev.boze.client.utils.state.DoubleState7;
import dev.boze.client.utils.state.LongState4;
import dev.boze.client.utils.state.LongState6;
import dev.boze.client.utils.state.ModuleState3;
import java.io.File;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.main.GameConfig;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Minecraft.class})
public abstract class MinecraftClientMixin
implements ClientAccessor13 {
    @Shadow
    @Nullable
    public MultiPlayerGameMode gameMode;
    @Shadow
    @Nullable
    public LocalPlayer player;
    @Shadow
    @Nullable
    public HitResult hitResult;
    @Shadow
    @Nullable
    public Entity crosshairPickEntity;
    @Shadow
    @Nullable
    public ClientLevel level;
    @Shadow
    @Final
    public net.minecraft.client.Options options;
    @Shadow
    private int rightClickDelay;
    private static final long a = 48945554164422L;
    private static final long b;

    @Override
    @Invoker(value="startAttack")
    public abstract boolean hardness$attack();

    @Override
    @Invoker(value="startUseItem")
    public abstract void hardness$use();

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"pick"}, at={@At(value="HEAD")}, cancellable=true)
    private void updateCrosshairTarget$HEAD(CallbackInfo callbackInfo) {
        long l = a ^ 0x7F31EE1A2095L;
        
        if (ZkmStringPool.a("\u00fd", (Object)AutoEat.x, (Object)new Object[0], (long)-5995216271557753519L, (long)l) == false) return;
    
        {
            if (!AutoEat.x.H) return;
        }
        callbackInfo.cancel();
        this.hitResult = VectorHelper16.a;
        this.crosshairPickEntity = null;
    }

    @Inject(method={"<init>"}, at={@At(value="FIELD", target="Lnet/minecraft/client/Minecraft;instance:Lnet/minecraft/client/Minecraft;")})
    public void onInitPre(GameConfig gameConfig, CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ 0x45B4F6ED8F95L;
        long l3 = l2 ^ 0x1D263E0CE574L;
        long l4 = l2 ^ 0x595236CDECEL;
        Bootstrap.c = new File(gameConfig.location.gameDirectory, "boze");
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        LongState4.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        AutoMineModuleHelper.a(objectArray2);
    }

    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    public void onInit(GameConfig gameConfig, CallbackInfo callbackInfo) {
        long l = a ^ 0x744A57A2F4BCL;
        long l2 = l ^ 0x5D3061BB2BD7L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)new Bootstrap(), (Object)objectArray, (long)8866222044340432092L, (long)l);
    }

    @Inject(method={"isWindowActive"}, at={@At(value="HEAD")}, cancellable=true)
    private void onIsWindowFocused(CallbackInfoReturnable callbackInfoReturnable) {
        if (Options.x.F.a().booleanValue()) {
            callbackInfoReturnable.setReturnValue((Object)true);
        }
    }

    @Redirect(method={"continueAttack"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z"))
    private boolean onIsUsingItemBlockBreaking(LocalPlayer localPlayer) {
        long l = a ^ 0x5E2E94C18676L;
        
        if (ZkmStringPool.a("\u00fd", (Object)MultiTask.x, (Object)new Object[0], (long)733971908427719602L, (long)l) != false) {
            return false;
        }
    
        return localPlayer.isUsingItem();
    }

    @Redirect(method={"startUseItem"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;isDestroying()Z"))
    private boolean onIsBreakingBlockItemUse(MultiPlayerGameMode multiPlayerGameMode) {
        long l = a ^ 0x2D23EA0A1C99L;
        
        if (ZkmStringPool.a("\u00fd", (Object)MultiTask.x, (Object)new Object[0], (long)-8016156087000975011L, (long)l) != false) {
            return false;
        }
    
        return multiPlayerGameMode.isDestroying();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"pickBlockOrEntity"}, at={@At(value="HEAD")}, cancellable=true)
    private void onItemPick(CallbackInfo callbackInfo) {
        long l = a ^ 0x57461BE42D06L;
        
        if (ZkmStringPool.a("\u00fd", (Object)MCA.x, (Object)new Object[0], (long)-6818556594434438974L, (long)l) == false) return;
    
        {
            if (MCA.x.B.a() == false) return;
        }
        callbackInfo.cancel();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"disconnectFromWorld(Lnet/minecraft/network/chat/Component;)V"}, at={@At(value="HEAD")})
    private void disconnect$HEAD(CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ 0x5E7EAB9DFC99L;
        long l3 = l2 ^ 0x2EB7AD4DBA47L;
        long l4 = l2 ^ 0x282AB2AE905EL;
        
        if (AntiCheat.x.L.a() == false) return;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)8104346291006432633L, (long)l) != false) return;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            if (!ClientComponent80.a(objectArray2)) return;
        }
        this.player.connection.send((Packet)new ServerboundSetCarriedItemPacket((int)b));
    }

    @ModifyExpressionValue(method={"tick"}, at={@At(value="FIELD", target="Lnet/minecraft/client/Minecraft;rightClickDelay:I", ordinal=0)})
    private int tick$freezeItemUseCooldown(int n) {
        if (ClientComponent81.s) {
            return 0;
        }
        return n;
    }

    @Inject(method={"tick"}, at={@At(value="HEAD")})
    private void tick(CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ 0xABEBF8E85D6L;
        long l3 = l2 ^ 0x6C08C96580F7L;
        long l4 = l2 ^ 0x789B4039C0E6L;
        long l5 = l2 ^ 0x165410A75969L;
        long l6 = l2 ^ 0x2BC6ABDCA7D8L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l6;
        StateGuiHelper.b(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)Timer.x, (Object)objectArray2, (long)715643453507525423L, (long)l);
        if (this.player != null) {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l3;
            PacketComponent2.c(objectArray3);
        }
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        ClientComponent34.a.a(objectArray);
        Bootstrap.d.post(SingletonHolder5.a(new Object[0]));
        EventTick$Pre eventTick$Pre = EventTick$Pre.get();
        BozeInstance.INSTANCE.post(eventTick$Pre);
    }

    @Inject(method={"tick"}, at={@At(value="TAIL")})
    private void tickPost(CallbackInfo callbackInfo) {
        Bootstrap.d.post(SingletonHolder7.a(new Object[0]));
        EventTick$Post eventTick$Post = EventTick$Post.get();
        BozeInstance.INSTANCE.post(eventTick$Post);
        ClientComponent81.s = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"startAttack"}, at={@At(value="HEAD")}, cancellable=true)
    private void onDoAttack(CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0xC8BAE1A2C63L;
        
        if (ZkmStringPool.a("\u00fd", (Object)NoMissDelay.x, (Object)new Object[0], (long)-6900986690951149145L, (long)l) == false) return;
    
        {
            if (ZkmStringPool.a("\u00fd", (Object)NoMissDelay.x, (Object)new Object[0], (long)-6875055002590399553L, (long)l) == false) return;
            if (this.hitResult == null) return;
        }
        if (this.hitResult.getType() != HitResult.Type.MISS) return;
        if (ZkmStringPool.a("\u00fd", (Object)AutoClicker.x, (Object)new Object[0], (long)-6900986690951149145L, (long)l) != false && AutoClicker.x.z.a().booleanValue() && AutoClicker.x.B.a().booleanValue() && this.options.keyAttack.isDown()) {
            return;
        }
        callbackInfoReturnable.setReturnValue((Object)false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"startAttack"}, at={@At(value="HEAD")})
    private void doAttack$swapBack(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = a ^ 0x72DC6A5C4741L;
        long l3 = l2 ^ 0x62FD73AB00CFL;
        long l4 = l2 ^ 0x2F88EEF0CBA2L;
        
        if (this.player == null) return;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            if (!PacketComponent2.c(objectArray)) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        PacketComponent2.p(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"startUseItem"}, at={@At(value="HEAD")})
    private void doItemUse$swapBack(CallbackInfo callbackInfo) {
        block7: {
            long l;
            block8: {
                long l2;
                long l3 = l2 = a ^ 0x7C09ED0A2007L;
                long l4 = l3 ^ 0x77A93C331AA3L;
                long l5 = l3 ^ 0x6C28F4FD6789L;
                l = l3 ^ 0x215D69A6ACE4L;
                
                if (this.player == null) return;
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                if (!PacketComponent2.c(objectArray)) break block7;
            
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                Module module = PacketComponent2.a(objectArray);
                
                if (module == null) break block8;
            
                {
                    if (!module.q) break block8;
                }
                PacketComponent2.o(new Object[0]);
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            PacketComponent2.p(objectArray);
            return;
        }
        PacketComponent2.o(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"continueAttack"}, at={@At(value="HEAD")})
    private void handleBlockBreaking$swapBack(boolean bl, CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ 0x730283C966D5L;
        long l3 = l2 ^ 0x550ACE59B7B2L;
        long l4 = l2 ^ 0x5CE3F9895C0AL;
        long l5 = l2 ^ 0x2E560765EA36L;
        long l6 = l2 ^ 0xFA1F2CA027AL;
        
        if (!bl) return;
    
        {
            if (this.player == null) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            if (!PacketComponent2.k(objectArray)) return;
        }
        if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-1545655359430212847L, (long)l) != false) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l6;
            if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)objectArray, (long)-1604724851848336170L, (long)l) != false) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)objectArray2, (long)-1480309503657378008L, (long)l) != false) return;
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        PacketComponent2.p(objectArray);
    }

    @Inject(method={"handleKeybinds"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z")}, slice={@Slice(to=@At(value="INVOKE", target="Lnet/minecraft/client/Minecraft;startAttack()Z"))})
    public void onHandleInputEvents(CallbackInfo callbackInfo) {
        long l = a ^ 0x77415D9ABDACL;
        long l2 = l ^ 0xA2979B98DE0L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ClientComponent34.a.b(objectArray);
    }

    @Inject(method={"handleKeybinds"}, at={@At(value="HEAD")}, cancellable=true)
    public void onHandleInputEventsHead(CallbackInfo callbackInfo) {
        if (ClientComponent81.s) {
            callbackInfo.cancel();
            return;
        }
        SingletonHolder2 singletonHolder2 = SingletonHolder2.a(new Object[0]);
        Bootstrap.d.post(singletonHolder2);
    }

    @Inject(method={"runTick"}, at={@At(value="HEAD")})
    public void renderPre(boolean bl, CallbackInfo callbackInfo) {
        DoubleState7.b = System.nanoTime();
    }

    @Inject(method={"runTick"}, at={@At(value="TAIL")})
    private void renderPost(boolean bl, CallbackInfo callbackInfo) {
        long l = a ^ 0x7C9445280E8L;
        long l2 = l ^ 0x771199B2C3AEL;
        DoubleState7.a = (double)(System.nanoTime() - DoubleState7.b) / 1000000.0;
        ZkmStringPool.a("\u00fd", (Object)FPS.S, (Object)new Object[0], (long)888759751260893313L, (long)l);
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)Framerate.U, (Object)objectArray, (long)1131006301601872937L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @ModifyExpressionValue(method={"continueAttack"}, at={@At(value="FIELD", target="Lnet/minecraft/client/Minecraft;missTime:I", ordinal=1)})
    private int handleBlockBreaking$attackCooldown(int n) {
        long l = a ^ 0x278D14D61DC8L;
        
        if (ZkmStringPool.a("\u00fd", (Object)MiningTweaks.x, (Object)new Object[0], (long)-7957317192282490868L, (long)l) == false) return n;
    
        if (!MiningTweaks.x.y.a().booleanValue()) return n;
        return 0;
    }

    @Inject(method={"renderFrame"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/LevelRenderer;endFrame()V", shift=At.Shift.AFTER)})
    private void onFlipFrame(boolean bl, CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ 0x71A558D8173FL;
        long l3 = l2 ^ 0x7CF2932923EDL;
        long l4 = l2 ^ 0x1BD38C7918E2L;
        Bootstrap.d.post(ModuleState3.a(new Object[0]));
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        GhostRotations.x.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        LongState6.a(objectArray2);
        TextComponent4.p(new Object[0]);
        TransformUniformHelper.a(new Object[0]);
        WorldEspUniformHelper.a(new Object[0]);
        BozeESPImageRenderHelper.a(new Object[0]);
        GlintUniformHelper.a(new Object[0]);
        TextComponent5.f(new Object[0]);
        UMaskRenderHelper.m(new Object[0]);
        GuiUniformHelper.a(new Object[0]);
        SkyUniformHelper.a(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x31DB19028875L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 7121606046299404663L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

