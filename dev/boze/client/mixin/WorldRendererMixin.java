/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.pipeline.TextureTarget
 *  com.mojang.blaze3d.resource.GraphicsResourceAllocator
 *  com.mojang.blaze3d.resource.ResourceHandle
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.vertex.PoseStack
 *  it.unimi.dsi.fastutil.Stack
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  net.minecraft.client.DeltaTracker
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 *  net.minecraft.client.renderer.LevelRenderer
 *  net.minecraft.client.renderer.LevelTargetBundle
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.client.renderer.SubmitNodeStorage
 *  net.minecraft.client.renderer.entity.EntityRenderDispatcher
 *  net.minecraft.client.renderer.entity.state.EntityRenderState
 *  net.minecraft.client.renderer.feature.FeatureRenderDispatcher
 *  net.minecraft.client.renderer.rendertype.RenderType
 *  net.minecraft.client.renderer.state.level.BlockOutlineRenderState
 *  net.minecraft.client.renderer.state.level.CameraRenderState
 *  net.minecraft.client.renderer.state.level.LevelRenderState
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Matrix4fc
 *  org.joml.Vector4f
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.resource.ResourceHandle;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ShaderMode;
import dev.boze.client.gui.components.ClientComponent70;
import dev.boze.client.gui.components.ClientComponent76;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.TextComponent4;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import dev.boze.client.mixininterfaces.IWorldRenderer;
import dev.boze.client.renderer.DynamicUniformImpl9;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.systems.modules.render.BlockHighlight;
import dev.boze.client.systems.modules.render.Chams;
import dev.boze.client.utils.ClientHelper5;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.ModuleHelper4;
import dev.boze.client.utils.state.BooleanState8;
import dev.boze.client.utils.state.FloatState;
import dev.boze.client.utils.state.LongState6;
import it.unimi.dsi.fastutil.Stack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.DynamicUniformStorage;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LevelTargetBundle;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={LevelRenderer.class})
public abstract class WorldRendererMixin
implements IWorldRenderer {
    @Shadow
    @Final
    private LevelTargetBundle targets;
    @Shadow
    @Final
    private EntityRenderDispatcher entityRenderDispatcher;
    @Unique
    private FeatureRenderDispatcher renderDispatcher;
    @Unique
    private RenderTarget normalChamsFramebuffer;
    @Unique
    private SubmitNodeStorage normalChamsQueue;
    @Unique
    private FeatureRenderDispatcher normalChamsDispatcher;
    @Unique
    private boolean normalChamsHasContent;
    @Unique
    private Stack framebufferHandles;
    private static final long a = 18765588613547L;

    @Inject(method={"render"}, at={@At(value="HEAD")})
    private void render$HEAD(GraphicsResourceAllocator graphicsResourceAllocator, DeltaTracker deltaTracker, boolean bl, CameraRenderState cameraRenderState, Matrix4fc matrix4fc, GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean bl2, CallbackInfo callbackInfo) {
        long l = a ^ 0x2BCBEB58906DL;
        long l2 = l ^ 0x710FAA1F1D5DL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ModuleHelper4.b(objectArray);
    }

    @Inject(method={"render"}, at={@At(value="RETURN")})
    private void render$RETURN(GraphicsResourceAllocator graphicsResourceAllocator, DeltaTracker deltaTracker, boolean bl, CameraRenderState cameraRenderState, Matrix4fc matrix4fc, GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean bl2, CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ 0x33A99069992CL;
        long l3 = l2 ^ 0x19CC4E1CC6E2L;
        long l4 = l2 ^ 0x46A588C62501L;
        long l5 = l2 ^ 0x71C9CA0CC77CL;
        
        if (!RenderSystem.isOnRenderThread()) {
            return;
        }
    
        
        Bootstrap.d.post(FloatState.a(new Object[]{Float.valueOf(deltaTracker.getGameTimeDeltaPartialTick(true))}));
        if (this.normalChamsHasContent) {
            this.normalChamsHasContent = false;
            ClientComponent76.a = true;
            Object[] objectArray = new Object[5];
            objectArray[4] = ClientHelper5.a;
            objectArray[3] = EspPipelineHelper.I;
            objectArray[2] = null;
            objectArray[1] = l4;
            objectArray[0] = Minecraft.getInstance().gameRenderer.mainRenderTarget().getColorTextureView();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(Minecraft.getInstance().getWindow().getWidth(), Minecraft.getInstance().getWindow().getHeight()));
            objectArray2[0] = "SizeUBO";
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            objectArray3[2] = l5;
            objectArray3[1] = this.normalChamsFramebuffer.getColorTextureView();
            objectArray3[0] = "u_Texture";
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            objectArray4[2] = l5;
            objectArray4[1] = this.normalChamsFramebuffer.getDepthTextureView();
            objectArray4[0] = "u_Depth";
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            objectArray5[2] = l5;
            objectArray5[1] = Minecraft.getInstance().gameRenderer.mainRenderTarget().getDepthTextureView();
            objectArray5[0] = "u_WorldDepth";
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l3;
            ClientComponent77.c(objectArray).e(objectArray2).f(objectArray3).f(objectArray4).f(objectArray5).a(objectArray6);
            ClientComponent76.a = false;
        }
    
    }

    @Inject(method={"submitHitOutline"}, at={@At(value="HEAD")}, cancellable=true)
    private void onDrawBlockOutline(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, RenderType renderType, BlockOutlineRenderState blockOutlineRenderState, int n, float f, boolean bl, CallbackInfo callbackInfo) {
        long l = a ^ 0x3D926ECEB30BL;
        
        if (ZkmStringPool.a("\u00fd", (Object)BlockHighlight.x, (Object)new Object[0], (long)-270275737471363678L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"submitEntities"}, at={@At(value="TAIL")})
    private void onPushEntityRenders(PoseStack poseStack, LevelRenderState levelRenderState, SubmitNodeCollector submitNodeCollector, CallbackInfo callbackInfo) {
        block67: {
            boolean bl;
            Vec3 vec3;
            CallSite callSite;
            Entity entity;
            boolean bl2;
            Vec3 vec32;
            long l;
            long l2;
            long l3;
            block68: {
                block63: {
                    Object object;
                    Vec3 vec33;
                    long l4;
                    long l5;
                    long l6;
                    block64: {
                        long l7 = l3 = a ^ 0x4324E4F4E264L;
                        l2 = l7 ^ 0x6D84B9EFF7AAL;
                        l6 = l7 ^ 0x32DEB89EC9D3L;
                        long l8 = l7 ^ 0x22FF4026A0ADL;
                        l5 = l7 ^ 0x2DF1510F00B6L;
                        l4 = l7 ^ 0x59690E0DACF9L;
                        l = l7 ^ 0x32A2728D6CD1L;
                        try {
                            if (this.renderDispatcher == null) {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l2;
                                this.renderDispatcher = new FeatureRenderDispatcher(LongState6.a(objectArray), Minecraft.getInstance().getModelManager(), Minecraft.getInstance().getAtlasManager(), Minecraft.getInstance().font, Minecraft.getInstance().gameRenderer.gameRenderState());
                            }
                        }
                        catch (Throwable throwable) {
                            throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
                        }
                        try {
                            if (ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)new Object[0], (long)-5958061025002093363L, (long)l3) == false) {
                                return;
                            }
                        }
                        catch (Throwable throwable) {
                            throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
                        }
                        vec32 = levelRenderState.cameraRenderState.pos;
                        try {
                            if (Chams.x.z.a() == ShaderMode.Normal) break block63;
                            ModuleHelper4.m = true;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l8;
                            if (ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray, (long)-5931075205926999186L, (long)l3) == false) break block64;
                        }
                        catch (Throwable throwable) {
                            throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
                        }
                        this.boze$setEntityFramebuffer(ModuleHelper4.b.a);
                        bl2 = true;
                        for (EntityRenderState entityRenderState : levelRenderState.entityRenderStates) {
                            entity = ((IEntityRenderState)entityRenderState).boze$getEntity();
                            try {
                                if (entity == null) {
                                    continue;
                                }
                            }
                            catch (Throwable throwable) {
                                throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
                            }
                            try {
                                Object[] objectArray = new Object[2];
                                objectArray[1] = entity;
                                objectArray[0] = l;
                                if (ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray, (long)-5827146622683917014L, (long)l3) == false) {
                                    continue;
                                }
                            }
                            catch (Throwable throwable) {
                                throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = entity;
                            objectArray[0] = l6;
                            callSite = ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray, (long)-5849783564772001145L, (long)l3);
                            if (callSite == null) continue;
                            try {
                                if (!(callSite instanceof LYr4ZbCryptoHelper)) {
                                    continue;
                                }
                            }
                            catch (Throwable throwable) {
                                throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
                            }
                            BooleanState8.a.b(new Object[]{callSite});
                            BooleanState8.a.c(new Object[]{Float.valueOf(0.0f)});
                            vec3 = this.entityRenderDispatcher.getRenderer(entityRenderState);
                            vec33 = vec3.getRenderOffset(entityRenderState);
                            poseStack.pushPose();
                            poseStack.translate(entityRenderState.x - vec32.x + vec33.x, entityRenderState.y - vec32.y + vec33.y, entityRenderState.z - vec32.z + vec33.z);
                            vec3.submit(entityRenderState, poseStack, (SubmitNodeCollector)BooleanState8.a, levelRenderState.cameraRenderState);
                            poseStack.popPose();
                            bl2 = false;
                        }
                        if (!bl2) {
                            object = this.renderDispatcher.prepareFrame((SubmitNodeStorage)BooleanState8.a);
                            try {
                                object.executeOutline();
                            }
                            finally {
                                if (object != null) {
                                    object.close();
                                }
                            }
                        }
                        this.boze$restoreEntityFramebuffer();
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    if (ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray, (long)-5846350936757366731L, (long)l3) != false) {
                        this.boze$setEntityFramebuffer(ModuleHelper4.a.a);
                        bl2 = true;
                        for (EntityRenderState entityRenderState : levelRenderState.entityRenderStates) {
                            entity = ((IEntityRenderState)entityRenderState).boze$getEntity();
                            try {
                                if (entity == null) {
                                    continue;
                                }
                            }
                            catch (Throwable throwable) {
                                throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
                            }
                            try {
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = entity;
                                objectArray2[0] = l;
                                if (ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray2, (long)-5827146622683917014L, (long)l3) == false) {
                                    continue;
                                }
                            }
                            catch (Throwable throwable) {
                                throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
                            }
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = entity;
                            objectArray3[0] = l6;
                            callSite = ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray3, (long)-5849783564772001145L, (long)l3);
                            if (callSite == null) continue;
                            try {
                                if (callSite instanceof LYr4ZbCryptoHelper) {
                                    continue;
                                }
                            }
                            catch (Throwable throwable) {
                                throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
                            }
                            BooleanState8.a.b(new Object[]{callSite});
                            Object[] objectArray4 = new Object[2];
                            objectArray4[1] = entity;
                            objectArray4[0] = l4;
                            BooleanState8.a.c(new Object[]{Float.valueOf((float)ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray4, (long)-5941794626919604519L, (long)l3))});
                            vec3 = this.entityRenderDispatcher.getRenderer(entityRenderState);
                            vec33 = vec3.getRenderOffset(entityRenderState);
                            poseStack.pushPose();
                            poseStack.translate(entityRenderState.x - vec32.x + vec33.x, entityRenderState.y - vec32.y + vec33.y, entityRenderState.z - vec32.z + vec33.z);
                            vec3.submit(entityRenderState, poseStack, (SubmitNodeCollector)BooleanState8.a, levelRenderState.cameraRenderState);
                            poseStack.popPose();
                            bl2 = false;
                        }
                        if (!bl2) {
                            object = this.renderDispatcher.prepareFrame((SubmitNodeStorage)BooleanState8.a);
                            try {
                                object.executeOutline();
                            }
                            finally {
                                if (object != null) {
                                    object.close();
                                }
                            }
                        }
                        this.boze$restoreEntityFramebuffer();
                    }
                    ModuleHelper4.m = false;
                }
                try {
                    if (Chams.x.z.a() == ShaderMode.Shader) break block67;
                }
                catch (Throwable throwable) {
                    try {
                        throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
                    }
                    catch (Throwable throwable2) {
                        throw ZkmStringPool.a("r", (Object)throwable2, (long)-5974696012800956040L, (long)l3);
                    }
                }
                {
                    if (this.normalChamsFramebuffer != null) break block68;
                }
                this.normalChamsFramebuffer = new TextureTarget("Normal Chams", Minecraft.getInstance().getWindow().getWidth(), Minecraft.getInstance().getWindow().getHeight(), true, GpuFormat.RGBA8_UNORM);
            }
            try {
                if (this.normalChamsDispatcher == null) {
                    this.normalChamsQueue = new SubmitNodeStorage();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    this.normalChamsDispatcher = new FeatureRenderDispatcher(LongState6.a(objectArray), Minecraft.getInstance().getModelManager(), Minecraft.getInstance().getAtlasManager(), Minecraft.getInstance().font, Minecraft.getInstance().gameRenderer.gameRenderState());
                }
            }
            catch (Throwable throwable) {
                throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
            }
            RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Normal Chams Clear", this.normalChamsFramebuffer.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f)), this.normalChamsFramebuffer.getDepthTextureView(), OptionalDouble.of(0.0)).close();
            ModuleHelper4.m = true;
            Chams.y = true;
            RenderSystem.outputColorTextureOverride = this.normalChamsFramebuffer.getColorTextureView();
            RenderSystem.outputDepthTextureOverride = this.normalChamsFramebuffer.getDepthTextureView();
            bl2 = true;
            for (EntityRenderState entityRenderState : levelRenderState.entityRenderStates) {
                entity = ((IEntityRenderState)entityRenderState).boze$getEntity();
                try {
                    if (entity == null) {
                        continue;
                    }
                }
                catch (Throwable throwable) {
                    throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
                }
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = entity;
                    objectArray[0] = l;
                    if (ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray, (long)-5827146622683917014L, (long)l3) == false) {
                        continue;
                    }
                }
                catch (Throwable throwable) {
                    throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
                }
                callSite = this.entityRenderDispatcher.getRenderer(entityRenderState);
                vec3 = callSite.getRenderOffset(entityRenderState);
                poseStack.pushPose();
                poseStack.translate(entityRenderState.x - vec32.x + vec3.x, entityRenderState.y - vec32.y + vec3.y, entityRenderState.z - vec32.z + vec3.z);
                callSite.submit(entityRenderState, poseStack, (SubmitNodeCollector)this.normalChamsQueue, levelRenderState.cameraRenderState);
                poseStack.popPose();
                bl2 = false;
            }
            try {
                if (!bl2) {
                    this.normalChamsDispatcher.renderAllFeatures(this.normalChamsQueue);
                }
            }
            catch (Throwable throwable) {
                throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
            }
            try {
                RenderSystem.outputColorTextureOverride = null;
                RenderSystem.outputDepthTextureOverride = null;
                Chams.y = false;
                ModuleHelper4.m = false;
                WorldRendererMixin worldRendererMixin = this;
                bl = !bl2;
            }
            catch (Throwable throwable) {
                throw ZkmStringPool.a("r", (Object)throwable, (long)-5974696012800956040L, (long)l3);
            }
            worldRendererMixin.normalChamsHasContent = bl;
        }
    }

    @Inject(method={"lambda$addMainPass$0"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;executeOutline()V", shift=At.Shift.AFTER)})
    private void method_62214$draw(CallbackInfo callbackInfo) {
        long l = a ^ 0x11EAE9812767L;
        long l2 = l ^ 0x4C4276C99AA2L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ModuleHelper4.c(objectArray);
    }

    @Inject(method={"resize"}, at={@At(value="HEAD")})
    private void onResized(int n, int n2, CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ 0x332A965038CCL;
        long l3 = l2 ^ 0x2E631E119126L;
        long l4 = l2 ^ 0x76F527888067L;
        long l5 = l2 ^ 0x254297DC7074L;
        
        Object[] objectArray = new Object[3];
        objectArray[2] = n2;
        objectArray[1] = l5;
        objectArray[0] = n;
        ClientComponent70.f(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = n2;
        objectArray2[1] = l3;
        objectArray2[0] = n;
        TextComponent4.w(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = n2;
        objectArray3[1] = n;
        objectArray3[0] = l4;
        ModuleHelper4.f(objectArray3);
        if (this.normalChamsFramebuffer != null) {
            this.normalChamsFramebuffer.resize(n, n2);
        }
    
    }

    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    private void init$IWorldRenderer(CallbackInfo callbackInfo) {
        this.framebufferHandles = new ObjectArrayList();
    }

    @Override
    public void boze$setEntityFramebuffer(RenderTarget renderTarget) {
        this.framebufferHandles.push((Object)this.targets.entityOutline);
        this.targets.entityOutline = (ResourceHandle)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$boze$setEntityFramebuffer$0(com.mojang.blaze3d.pipeline.RenderTarget ), ()Lcom/mojang/blaze3d/pipeline/RenderTarget;)((RenderTarget)renderTarget);
    }

    @Override
    public void boze$restoreEntityFramebuffer() {
        this.targets.entityOutline = (ResourceHandle)this.framebufferHandles.pop();
    }
}

