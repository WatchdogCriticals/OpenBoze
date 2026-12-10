/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Camera
 *  net.minecraft.client.DeltaTracker
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.components.ChatComponent$DisplayMode
 *  net.minecraft.client.gui.render.GuiRenderer
 *  net.minecraft.client.gui.render.pip.PictureInPictureRenderer
 *  net.minecraft.client.gui.screens.ChatScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.client.renderer.ItemInHandRenderer
 *  net.minecraft.client.renderer.ProjectionMatrixBuffer
 *  net.minecraft.client.renderer.RenderBuffers
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.client.renderer.SubmitNodeStorage
 *  net.minecraft.client.renderer.feature.FeatureRenderDispatcher
 *  net.minecraft.client.renderer.fog.FogRenderer
 *  net.minecraft.client.renderer.fog.FogRenderer$FogMode
 *  net.minecraft.client.renderer.state.GameRenderState
 *  net.minecraft.client.renderer.state.level.CameraRenderState
 *  net.minecraft.client.resources.model.sprite.SpriteGetter
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.GameType
 *  net.minecraft.world.scores.DisplaySlot
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.StayMode;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.GuiHelper11;
import dev.boze.client.gui.components.ClientComponent104;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent70;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.gui.components.ClientComponent76;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.gui.screens.PauseScreen2;
import dev.boze.client.mixininterfaces.IWorldRenderer;
import dev.boze.client.renderer.BannerRenderer2;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.systems.modules.misc.BetterTab;
import dev.boze.client.systems.modules.render.Chams;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.systems.modules.render.HandTweaks;
import dev.boze.client.systems.modules.render.ViewTweaks;
import dev.boze.client.utils.ModuleHelper4;
import dev.boze.client.utils.state.BooleanState8;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState6;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.state.GameRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.scores.DisplaySlot;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={GameRenderer.class}, priority=1500)
public abstract class GameRendererMixin {
    @Shadow
    @Final
    private Minecraft minecraft;
    @Shadow
    @Final
    private Camera mainCamera;
    @Shadow
    @Final
    private RenderBuffers renderBuffers;
    @Shadow
    @Final
    public ItemInHandRenderer itemInHandRenderer;
    @Shadow
    @Final
    private GuiRenderer guiRenderer;
    @Shadow
    @Final
    private FogRenderer fogRenderer;
    @Unique
    private Jo8AebRenderHelper renderer;
    @Unique
    private PoseStack matrices = new PoseStack();
    @Unique
    private FeatureRenderDispatcher handChamsRenderDispatcher;
    private static final long a = 76632846051879L;

    @Shadow
    public abstract void resetData();

    @Shadow
    public abstract void bobHurt(CameraRenderState var1, PoseStack var2);

    @Shadow
    public abstract void bobView(CameraRenderState var1, PoseStack var2);

    @Shadow
    public abstract GameRenderState gameRenderState();

    @Inject(method={"bobHurt"}, at={@At(value="HEAD")}, cancellable=true)
    private void onTiltViewWhenHurt(CameraRenderState cameraRenderState, PoseStack poseStack, CallbackInfo callbackInfo) {
        long l = a ^ 0x174B1E9C9187L;
        long l2 = l ^ 0x7DA5F43BEBB5L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-4707464758518440393L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"displayItemActivation"}, at={@At(value="HEAD")}, cancellable=true)
    private void onShowFloatingItem(ItemStack itemStack, CallbackInfo callbackInfo) {
        long l = a ^ 0x43DAE0B96F30L;
        long l2 = l ^ 0x64AC6558CB24L;
        
        if (itemStack.getItem() != Items.TOTEM_OF_UNDYING) return;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("r", (Object)objectArray, (long)4849986725163174760L, (long)l) == false) return;
        }
        callbackInfo.cancel();
    }

    @WrapOperation(method={"renderLevel"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/ProjectionMatrixBuffer;getBuffer(Lorg/joml/Matrix4f;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;", ordinal=0)})
    private GpuBufferSlice onGetBasicProjectionMatrix(ProjectionMatrixBuffer projectionMatrixBuffer, Matrix4f matrix4f, Operation operation) {
        long l = a ^ 0x304A85A837CBL;
        long l2 = l ^ 0x71FD5F2D7139L;
        CameraRenderState cameraRenderState = this.gameRenderState().levelRenderState.cameraRenderState;
        Object[] objectArray = new Object[2];
        objectArray[0] = projectionMatrixBuffer;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l2;
        objectArray2[2] = Float.valueOf(cameraRenderState.depthFar);
        objectArray2[1] = cameraRenderState.projectionMatrix;
        objectArray2[0] = matrix4f;
        objectArray[1] = ZkmStringPool.a("\u00fd", (Object)ViewTweaks.x, (Object)objectArray2, (long)1780296878806612100L, (long)l);
        return (GpuBufferSlice)operation.call(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"renderLevel"}, at={@At(value="INVOKE_STRING", target="Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V", args={"ldc=hand"})})
    private void renderLevel$hand(DeltaTracker deltaTracker, CallbackInfo callbackInfo, @Local(name={"modelViewMatrix"}) Matrix4fc matrix4fc, @Local(name={"worldPartialTicks"}) float f, @Local(name={"bobStack"}) PoseStack poseStack) {
        long l;
        long l2 = l = a ^ 0x409829F352FL;
        long l3 = l2 ^ 0x6EFFF66B3F37L;
        long l4 = l2 ^ 0x1DF6FB80D310L;
        long l5 = l2 ^ 0x394ED2C98159L;
        long l6 = l2 ^ 0x4AD9ABB041D7L;
        long l7 = l2 ^ 0x31D615616EA5L;
        long l8 = l2 ^ 0x1543CF6EC783L;
        long l9 = l2 ^ 0x7F96CDEE996L;
        long l10 = l2 ^ 0x7609F6F2865FL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        if (!ClientComponent80.a(objectArray)) {
            return;
        }
    
        
        if (!RenderSystem.isOnRenderThread()) {
            return;
        }
    
        Matrix4f matrix4f = new Matrix4f(matrix4fc);
        
        ClientComponent76.a = true;
        if (this.renderer == null) {
            this.renderer = new Jo8AebRenderHelper(false, l7, true);
        }
    
        
        if (this.matrices == null) {
            this.matrices = new PoseStack();
        }
    
        Object[] objectArray = new Object[8];
        objectArray[7] = this.mainCamera.position().z;
        objectArray[6] = this.mainCamera.position().y;
        objectArray[5] = this.mainCamera.position().x;
        objectArray[4] = Float.valueOf(f);
        objectArray[3] = this.renderer;
        objectArray[2] = this.mainCamera;
        objectArray[1] = l9;
        objectArray[0] = poseStack;
        RenderHelper renderHelper = RenderHelper.a(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = matrix4f;
        objectArray2[1] = ZkmStringPool.a("\u00fd", (Object)ViewTweaks.x, (Object)new Object[0], (long)1815933044984013446L, (long)l);
        objectArray2[0] = l10;
        ClientComponent76.b(objectArray2);
        ClientComponent104.a(new Object[]{matrix4f});
        RenderSystem.getModelViewStack().pushMatrix().mul((Matrix4fc)matrix4f);
        CameraRenderState cameraRenderState = this.gameRenderState().levelRenderState.cameraRenderState;
        
        this.matrices.pushPose();
        this.bobHurt(cameraRenderState, this.matrices);
        if (((Boolean)this.minecraft.options.bobView().get()).booleanValue()) {
            this.bobView(cameraRenderState, this.matrices);
        }
    
        RenderSystem.getModelViewStack().mul((Matrix4fc)this.matrices.last().pose().invert());
        this.matrices.popPose();
        ClientComponent71.c(new Object[0]);
        Bootstrap.d.post(renderHelper);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l8;
        objectArray3[0] = poseStack;
        this.renderer.c(objectArray3);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = poseStack;
        objectArray4[0] = l3;
        ClientComponent71.d(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = l6;
        objectArray5[1] = ModuleHelper4.a.a;
        objectArray5[0] = poseStack;
        ModuleHelper4.a.f.d(objectArray5);
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l6;
        objectArray6[1] = ModuleHelper4.b.a;
        objectArray6[0] = poseStack;
        ModuleHelper4.b.f.d(objectArray6);
        RenderSystem.getModelViewStack().popMatrix();
        ClientComponent76.a = false;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l5;
        ModuleHelper4.d(objectArray7);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Inject(method={"renderLevel"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand(Lnet/minecraft/client/renderer/state/level/CameraRenderState;FLorg/joml/Matrix4fc;)V", shift=At.Shift.AFTER)})
    private void renderLevel$afterRenderHand(DeltaTracker var1_1, CallbackInfo var2_2, @Local(name={"modelViewMatrix"}) Matrix4fc var3_3, @Local(name={"worldPartialTicks"}) float var4_4) {
        block46: {
            block47: {
                block48: {
                    block45: {
                        v0 = var5_5 = GameRendererMixin.a ^ 116951192813101L;
                        var7_6 = v0 ^ 17999184119919L;
                        var9_7 = v0 ^ 98750938175861L;
                        var11_8 = v0 ^ 127142496196626L;
                        if (ModuleHelper4.p) break block45;
                        {
                            catch (Throwable v1) {
                                throw ZkmStringPool.a("r", (Object)v1, (long)-7907565155971405993L, (long)var5_5);
                            }
                        }
                        try {
                            if (ModuleHelper4.q) break block45;
                            return;
                        }
                        catch (Throwable v2) {
                            throw ZkmStringPool.a("r", (Object)v2, (long)-7907565155971405993L, (long)var5_5);
                        }
                    }
                    try {
                        v3 = new Object[1];
                        v3[0] = var11_8;
                        if (!ClientComponent80.a(v3)) {
                            return;
                        }
                    }
                    catch (Throwable v4) {
                        throw ZkmStringPool.a("r", (Object)v4, (long)-7907565155971405993L, (long)var5_5);
                    }
                    try {
                        if (!RenderSystem.isOnRenderThread()) {
                            return;
                        }
                    }
                    catch (Throwable v5) {
                        throw ZkmStringPool.a("r", (Object)v5, (long)-7907565155971405993L, (long)var5_5);
                    }
                    try {
                        if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-7884172599856415992L, (long)var5_5) != false) {
                            return;
                        }
                    }
                    catch (Throwable v6) {
                        throw ZkmStringPool.a("r", (Object)v6, (long)-7907565155971405993L, (long)var5_5);
                    }
                    var13_9 = new Matrix4f(var3_3);
                    try {
                        if (!this.minecraft.options.getCameraType().isFirstPerson()) {
                            return;
                        }
                    }
                    catch (Throwable v7) {
                        throw ZkmStringPool.a("r", (Object)v7, (long)-7907565155971405993L, (long)var5_5);
                    }
                    var15_10 = this.minecraft.getCameraEntity();
                    if (var15_10 instanceof LivingEntity) {
                        var14_11 /* !! */  = (LivingEntity)var15_10;
                        try {
                            if (var14_11 /* !! */ .isSleeping()) {
                                return;
                            }
                        }
                        catch (Throwable v8) {
                            throw ZkmStringPool.a("r", (Object)v8, (long)-7907565155971405993L, (long)var5_5);
                        }
                    }
                    try {
                        if (this.minecraft.gui.hud.isHidden()) {
                            return;
                        }
                    }
                    catch (Throwable v9) {
                        throw ZkmStringPool.a("r", (Object)v9, (long)-7907565155971405993L, (long)var5_5);
                    }
                    try {
                        if (this.minecraft.gameMode.getPlayerMode() == GameType.SPECTATOR) {
                            return;
                        }
                    }
                    catch (Throwable v10) {
                        throw ZkmStringPool.a("r", (Object)v10, (long)-7907565155971405993L, (long)var5_5);
                    }
                    try {
                        v11 = ModuleHelper4.q != false ? ModuleHelper4.d : ModuleHelper4.c;
                    }
                    catch (Throwable v12) {
                        throw ZkmStringPool.a("r", (Object)v12, (long)-7907565155971405993L, (long)var5_5);
                    }
                    var14_11 /* !! */  = v11;
                    try {
                        if (this.handChamsRenderDispatcher == null) {
                            v13 = new Object[1];
                            v13[0] = var7_6;
                            this.handChamsRenderDispatcher = new FeatureRenderDispatcher(LongState6.a(v13), Minecraft.getInstance().getModelManager(), Minecraft.getInstance().getAtlasManager(), Minecraft.getInstance().font, Minecraft.getInstance().gameRenderer.gameRenderState());
                        }
                    }
                    catch (Throwable v14) {
                        throw ZkmStringPool.a("r", (Object)v14, (long)-7907565155971405993L, (long)var5_5);
                    }
                    var15_10 = new PoseStack();
                    var15_10.pushPose();
                    var15_10.mulPose((Matrix4fc)var13_9.invert(new Matrix4f()));
                    var16_12 = RenderSystem.getModelViewStack();
                    var16_12.pushMatrix().mul((Matrix4fc)var13_9);
                    var17_13 = this.gameRenderState().levelRenderState.cameraRenderState;
                    this.bobHurt(var17_13, (PoseStack)var15_10);
                    if (!((Boolean)this.minecraft.options.bobView().get()).booleanValue()) break block46;
                    {
                        catch (Throwable v15) {
                            throw ZkmStringPool.a("r", (Object)v15, (long)-7907565155971405993L, (long)var5_5);
                        }
                    }
                    try {
                        if (ZkmStringPool.a("\u00fd", (Object)HandTweaks.x, (Object)new Object[0], (long)-7884172599856415992L, (long)var5_5) == false) break block47;
                        if (HandTweaks.x.M.a() == StayMode.Off) break block47;
                    }
                    catch (Throwable v16) {
                        throw ZkmStringPool.a("r", (Object)v16, (long)-7907565155971405993L, (long)var5_5);
                    }
                    var18_14 /* !! */  = (StayMode)HandTweaks.x.M.a();
                    try {
                        if (var18_14 /* !! */  != StayMode.On) break block48;
                        this.boze$verticalOnlyBob((PoseStack)var15_10, var4_4);
                        break block46;
                    }
                    catch (Throwable v17) {
                        throw ZkmStringPool.a("r", (Object)v17, (long)-7907565155971405993L, (long)var5_5);
                    }
                }
                try {
                    if (var18_14 /* !! */  != StayMode.Stay) ** GOTO lbl115
                    this.boze$stayBob((PoseStack)var15_10, var4_4);
                }
                catch (Throwable v18) {
                    throw ZkmStringPool.a("r", (Object)v18, (long)-7907565155971405993L, (long)var5_5);
                }
            }
            this.bobView(var17_13, (PoseStack)var15_10);
        }
        ((IWorldRenderer)this.minecraft.levelRenderer).boze$setEntityFramebuffer(var14_11 /* !! */ .a);
        var18_14 /* !! */  = Chams.x.ad.a((Object[])new Object[0]).b;
        BooleanState8.a.b(new Object[]{var18_14 /* !! */ });
        BooleanState8.a.c(new Object[]{Float.valueOf(0.0f)});
        ModuleHelper4.m = true;
        var19_15 = this.minecraft.getEntityRenderDispatcher().getPackedLightCoords((Entity)this.minecraft.player, var4_4);
        this.itemInHandRenderer.submitHandsWithItems(var4_4, (PoseStack)var15_10, (SubmitNodeCollector)BooleanState8.a, this.minecraft.player, var19_15);
        var20_16 = this.handChamsRenderDispatcher.prepareFrame((SubmitNodeStorage)BooleanState8.a);
        try {
            var20_16.executeOutline();
        }
        finally {
            if (var20_16 != null) {
                var20_16.close();
            }
        }
        ModuleHelper4.m = false;
        ((IWorldRenderer)this.minecraft.levelRenderer).boze$restoreEntityFramebuffer();
        var16_12.popMatrix();
        var15_10.popPose();
        v19 = new Object[1];
        v19[0] = var9_7;
        ModuleHelper4.e(v19);
    }

    @Redirect(method={"renderLevel"}, at=@At(value="INVOKE", target="Lnet/minecraft/util/Mth;lerp(FFF)F", ordinal=0), require=0)
    private float onLerp(float f, float f2, float f3) {
        long l = a ^ 0x74427BDC97BL;
        long l2 = l ^ 0x1670B76A518DL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-2016272868185836355L, (long)l) != false) {
            return 0.0f;
        }
    
        return Mth.lerp((float)f, (float)f2, (float)f3);
    }

    @Inject(method={"renderLevel"}, at={@At(value="TAIL")})
    public void onRenderWorldTail(CallbackInfo callbackInfo) {
    }

    @ModifyArg(method={"<init>"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gui/render/GuiRenderer;<init>(Lnet/minecraft/client/renderer/state/gui/GuiRenderState;Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;Ljava/util/List;)V"))
    private List meteor$addSpecialRenderers(List arrayList) {
        arrayList = new ArrayList<BannerRenderer2>(arrayList);
        arrayList.add(new BannerRenderer2((SpriteGetter)this.minecraft.getAtlasManager()));
        return List.of(arrayList.toArray(new PictureInPictureRenderer[0]));
    }

    @Inject(method={"renderItemInHand"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderHand(CameraRenderState cameraRenderState, float f, Matrix4fc matrix4fc, CallbackInfo callbackInfo) {
        long l = a ^ 0x767D549A177L;
        long l2 = l ^ 0x4C2F37B710ACL;
        
        if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-8228173341145127854L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray, (long)-8300854605121453890L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapOperation(method={"renderItemInHand"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/GameRenderer;bobView(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V")})
    private void renderHand$bobView(GameRenderer gameRenderer, CameraRenderState cameraRenderState, PoseStack poseStack, Operation operation, @Local(argsOnly=true) float f) {
        block6: {
            StayMode stayMode;
            long l;
            block7: {
                l = a ^ 0x7D7E875108FBL;
                
                if (ZkmStringPool.a("\u00fd", (Object)HandTweaks.x, (Object)new Object[0], (long)2613176204566203870L, (long)l) == false || HandTweaks.x.M.a() == StayMode.Off) break block6;
            
                stayMode = (StayMode)HandTweaks.x.M.a();
                
                if (stayMode != StayMode.On) break block7;
                this.boze$verticalOnlyBob(poseStack, f);
                return;
            
            }
            
            if (stayMode != StayMode.Stay) return;
            this.boze$stayBob(poseStack, f);
            return;
        
        }
        operation.call(new Object[]{gameRenderer, cameraRenderState, poseStack});
    }

    @Unique
    private void boze$verticalOnlyBob(PoseStack poseStack, float f) {
        Entity entity = this.minecraft.getCameraEntity();
        if (entity instanceof AbstractClientPlayer) {
            AbstractClientPlayer abstractClientPlayer = (AbstractClientPlayer)entity;
            entity = abstractClientPlayer.avatarState();
            float f2 = entity.getBackwardsInterpolatedWalkDistance(f);
            float f3 = entity.getInterpolatedBob(f);
            poseStack.translate(0.0f, -Math.abs(Mth.cos((double)(f2 * (float)Math.PI)) * f3), 0.0f);
        }
    }

    @Unique
    private void boze$stayBob(PoseStack poseStack, float f) {
        Entity entity = this.minecraft.getCameraEntity();
        if (entity instanceof AbstractClientPlayer) {
            AbstractClientPlayer abstractClientPlayer = (AbstractClientPlayer)entity;
            entity = abstractClientPlayer.avatarState();
            float f2 = entity.getInterpolatedBob(f);
            poseStack.translate(0.0f, -f2 * 0.5f, 0.0f);
        }
    }

    @Inject(method={"render"}, at={@At(value="HEAD")})
    private void render$initNametagItems(DeltaTracker deltaTracker, boolean bl, CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ 0x514097B8ACE8L;
        long l3 = l2 ^ 0x35B9DEE487BEL;
        long l4 = l2 ^ 0x5888616DA21BL;
        Object[] objectArray = new Object[3];
        objectArray[2] = this.renderBuffers;
        objectArray[1] = this.minecraft;
        objectArray[0] = l4;
        GuiHelper11.a(objectArray);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = this.minecraft;
        GuiHelper11.b(objectArray2);
    }

    @Inject(method={"render"}, at={@At(value="HEAD")})
    private void render$updateGradientFb(DeltaTracker deltaTracker, boolean bl, CallbackInfo callbackInfo) {
        long l = a ^ 0x69CCE9B42998L;
        long l2 = l ^ 0x2B063296DA8DL;
        
        if (!FloatState5.k) {
            FloatState5.a(new Object[0]);
        }
    
        ClientComponent76.a(new Object[0]);
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ClientComponent70.b(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/render/GuiRenderer;render()V")})
    private void render$flushNametagItems(DeltaTracker deltaTracker, boolean bl, CallbackInfo callbackInfo) {
        long l;
        block8: {
            long l2;
            block9: {
                long l3;
                long l4 = l3 = a ^ 0x63B6E6F1FFA2L;
                l = l4 ^ 0x15FEA3797767L;
                l2 = l4 ^ 0x1C7336970112L;
                
                if (this.minecraft.level == null) break block8;
            
                {
                    if (this.minecraft.gui.overlay() != null) break block8;
                    if (FloatState5.k) break block9;
                }
                FloatState5.a(new Object[0]);
            }
            int n = (int)this.minecraft.mouseHandler.getScaledXPos(this.minecraft.getWindow());
            int n2 = (int)this.minecraft.mouseHandler.getScaledYPos(this.minecraft.getWindow());
            GuiGraphicsExtractor guiGraphicsExtractor = new GuiGraphicsExtractor(this.minecraft, this.gameRenderState().guiRenderState, n, n2);
            ClientComponent76.a(new Object[0]);
            guiGraphicsExtractor.nextStratum();
            Object[] objectArray = new Object[5];
            objectArray[4] = Float.valueOf(deltaTracker.getGameTimeDeltaPartialTick(true));
            objectArray[3] = l2;
            objectArray[2] = guiGraphicsExtractor.guiHeight();
            objectArray[1] = guiGraphicsExtractor.guiWidth();
            objectArray[0] = guiGraphicsExtractor;
            Bootstrap.d.post(GuiHelper.a(objectArray));
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = this.fogRenderer.getBuffer(FogRenderer.FogMode.NONE);
        objectArray[0] = l;
        GuiHelper11.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/render/GuiRenderer;render()V", shift=At.Shift.AFTER)})
    private void render$render(DeltaTracker deltaTracker, boolean bl, CallbackInfo callbackInfo) {
        long l;
        long l2;
        long l3;
        block37: {
            GuiGraphicsExtractor guiGraphicsExtractor;
            long l4;
            block36: {
                long l5 = l3 = a ^ 0x6175E645131BL;
                l4 = l5 ^ 0x4086C0F60CBAL;
                long l6 = l5 ^ 0x12A77DD7F56CL;
                l2 = l5 ^ 0x6D0048E6887CL;
                l = l5 ^ 0x2F4F70BB22DBL;
                int n = (int)this.minecraft.mouseHandler.getScaledXPos(this.minecraft.getWindow());
                int n2 = (int)this.minecraft.mouseHandler.getScaledYPos(this.minecraft.getWindow());
                guiGraphicsExtractor = new GuiGraphicsExtractor(this.minecraft, this.gameRenderState().guiRenderState, n, n2);
                
                if (!bl) break block36;
            
                if (this.minecraft.level != null && this.minecraft.isGameLoadFinished() && this.minecraft.gui.overlay() == null) {
                    if (!FloatState5.k) {
                        FloatState5.a(new Object[0]);
                    }
                    ClientComponent76.a(new Object[0]);
                    guiGraphicsExtractor.nextStratum();
                    Object[] objectArray = new Object[2];
                    objectArray[1] = guiGraphicsExtractor;
                    objectArray[0] = l6;
                    ClientComponent73.a(objectArray);
                    guiGraphicsExtractor.nextStratum();
                    ClientComponent76.a(new Object[0]);
                    this.boze$extractTabListOverlay(guiGraphicsExtractor);
                    this.boze$extractChatOverlay(guiGraphicsExtractor, n, n2, deltaTracker.getGameTimeDeltaPartialTick(false));
                    this.guiRenderer.render();
                }
            }
            
            if (!bl) break block37;
        
            if (this.minecraft.level != null && this.minecraft.isGameLoadFinished() && this.minecraft.gui.overlay() == null) {
                if (!FloatState5.k) {
                    FloatState5.a(new Object[0]);
                }
                ClientComponent76.a(new Object[0]);
                guiGraphicsExtractor.nextStratum();
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                ClientComponent145.c(objectArray);
            }
        }
        
        if (this.minecraft.gui.screen() instanceof ClickGuiScreen) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = Float.valueOf(deltaTracker.getGameTimeDeltaPartialTick(false));
            ClickGuiScreen.j.h(objectArray);
        }
    
        Screen screen = this.minecraft.gui.screen();
        if (screen instanceof PauseScreen2) {
            PauseScreen2 pauseScreen2 = (PauseScreen2)screen;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = Float.valueOf(deltaTracker.getGameTimeDeltaPartialTick(false));
            pauseScreen2.a(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Unique
    private void boze$extractTabListOverlay(GuiGraphicsExtractor var1_1) {
        block26: {
            var2_2 = GameRendererMixin.a ^ 128518440314150L;
            
            if (this.minecraft.player == null) return;
        
            {
                if (this.minecraft.level == null) return;
                if (!this.minecraft.gui.hud.isHidden()) break block26;
                return;
            }
        }
        var4_3 = this.minecraft.level.getScoreboard();
        var5_4 = var4_3.getDisplayObjective(DisplaySlot.LIST);
        
        if (this.minecraft.options.keyPlayerList.isDown()) {
        }
        ** GOTO lbl-1000
    
        if (!this.minecraft.isLocalServer() || this.minecraft.player.connection.getListedOnlinePlayers().size() > 1 || var5_4 != null) {
            v7 = true;
        } else lbl-1000:
        // 2 sources

        {
            v7 = false;
        }
        var6_5 = v7;
        
        if (!var6_5) {
            return;
        }
    
        var1_1.nextStratum();
        this.minecraft.gui.hud.getTabList().setVisible(true);
        var7_6 = var1_1.guiWidth();
        if (ZkmStringPool.a("\u00fd", (Object)BetterTab.x, (Object)new Object[0], (long)5304911006576041987L, (long)var2_2) != false) {
            var7_6 = (int)((float)var7_6 / BetterTab.x.A.a(new Object[0]).floatValue());
        }
        this.minecraft.gui.hud.getTabList().extractRenderState(var1_1, var7_6, var4_3, var5_4);
    }

    @Unique
    private void boze$extractChatOverlay(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, float f) {
        if (this.minecraft.player == null) {
            return;
        }
        Screen screen = this.minecraft.gui.screen();
        if (screen instanceof ChatScreen) {
            ChatScreen chatScreen = (ChatScreen)screen;
            guiGraphicsExtractor.nextStratum();
            chatScreen.extractRenderState(guiGraphicsExtractor, n, n2, f);
            guiGraphicsExtractor.extractDeferredElements(n, n2, f);
        } else if (!this.minecraft.gui.hud.isHidden() && !this.minecraft.gui.hud.getChat().isChatFocused()) {
            guiGraphicsExtractor.nextStratum();
            this.minecraft.gui.hud.getChat().extractRenderState(guiGraphicsExtractor, this.minecraft.gui.hud.getFont(), this.minecraft.gui.hud.getGuiTicks(), n, n2, ChatComponent.DisplayMode.BACKGROUND, false);
        }
    }
}

