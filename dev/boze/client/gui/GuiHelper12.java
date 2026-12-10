/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.gui.Font$DisplayMode
 *  net.minecraft.client.model.Model
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.client.renderer.SubmitNodeCollection
 *  net.minecraft.client.renderer.SubmitNodeCollector$CustomGeometryRenderer
 *  net.minecraft.client.renderer.block.MovingBlockRenderState
 *  net.minecraft.client.renderer.block.dispatch.BlockStateModelPart
 *  net.minecraft.client.renderer.entity.state.EntityRenderState
 *  net.minecraft.client.renderer.entity.state.EntityRenderState$LeashState
 *  net.minecraft.client.renderer.feature.ModelFeatureRenderer$CrumblingOverlay
 *  net.minecraft.client.renderer.item.ItemStackRenderState$FoilType
 *  net.minecraft.client.renderer.rendertype.RenderType
 *  net.minecraft.client.renderer.state.level.CameraRenderState
 *  net.minecraft.client.renderer.state.level.QuadParticleRenderState
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.resources.model.geometry.BakedQuad
 *  net.minecraft.client.resources.model.geometry.BakedQuad$MaterialInfo
 *  net.minecraft.network.chat.Component
 *  net.minecraft.util.FormattedCharSequence
 *  net.minecraft.world.item.ItemDisplayContext
 *  net.minecraft.world.phys.Vec3
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Quaternionf
 */
package dev.boze.client.gui;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.BlockStateModelPartImpl;
import dev.boze.client.instances.impl.RandomAccessImpl;
import dev.boze.client.instances.impl.VertexConsumerImpl2;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.state.BooleanState8;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiHelper12
extends SubmitNodeCollection {
    public final BooleanState8 a;
    private static final long b = 31404488384062L;
    private static final Map e = new HashMap(13);

    public GuiHelper12(BooleanState8 booleanState8) {
        BooleanState8 booleanState82 = booleanState8;
        Objects.requireNonNull(booleanState82);
        this.a = booleanState82;
    }

    private int a(Object[] objectArray) {
        int n;
        block10: {
            long l;
            IntState5 intState5;
            block11: {
                CallSite callSite;
                long l2;
                long l3;
                block8: {
                    block9: {
                        block6: {
                            block7: {
                                intState5 = (IntState5)objectArray[0];
                                l3 = (Long)objectArray[1];
                                long l4 = l3 = b ^ l3;
                                l2 = l4 ^ 0x5E9A6B281EBAL;
                                l = l4 ^ 0x5F26749F5167L;
                                callSite = ZkmStringPool.a("r", (long)-5804721756918427584L, (long)l3);
                                
                                n = this.a.e instanceof LYr4ZbCryptoHelper;
                                if (callSite != null) break block6;
                                if (n == 0) break block7;
                            
                                int n2 = (int)(intState5.a(new Object[0]) * 255.0f);
                                int n3 = (int)(intState5.b(new Object[0]) * 255.0f);
                                int n4 = 255;
                                int n5 = (int)(intState5.c(new Object[0]) * 255.0f);
                                Object[] objectArray2 = new Object[5];
                                objectArray2[4] = l2;
                                objectArray2[3] = n5;
                                objectArray2[2] = n4;
                                objectArray2[1] = n3;
                                objectArray2[0] = n2;
                                return IntState5.e(objectArray2);
                            }
                            float f = this.a.f - 0.0f;
                            n = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                        }
                        
                        if (callSite != null) break block8;
                        if (n <= 0) break block9;
                    
                        int n6 = (int)((float)intState5.d + (float)(255 - intState5.d) * this.a.f);
                        int n7 = (int)((float)intState5.e + (float)(255 - intState5.e) * this.a.f);
                        int n8 = (int)((float)intState5.f + (float)(255 - intState5.f) * this.a.f);
                        Object[] objectArray3 = new Object[5];
                        objectArray3[4] = l2;
                        objectArray3[3] = 255;
                        objectArray3[2] = n8;
                        objectArray3[1] = n7;
                        objectArray3[0] = n6;
                        return IntState5.e(objectArray3);
                    }
                    float f = this.a.f - 0.0f;
                    n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                }
                
                if (callSite != null) break block10;
                if (n >= 0) break block11;
            
                int n9 = Math.max(0, (int)((float)intState5.d * (1.0f + this.a.f)));
                int n10 = Math.max(0, (int)((float)intState5.e * (1.0f + this.a.f)));
                int n11 = Math.max(0, (int)((float)intState5.f * (1.0f + this.a.f)));
                Object[] objectArray4 = new Object[5];
                objectArray4[4] = l2;
                objectArray4[3] = 255;
                objectArray4[2] = n11;
                objectArray4[1] = n10;
                objectArray4[0] = n9;
                return IntState5.e(objectArray4);
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l;
            objectArray5[0] = 255;
            n = intState5.g(objectArray5);
        }
        return n;
    }

    public void submitShadow(PoseStack poseStack, float f, List list) {
    }

    public void submitNameTag(PoseStack poseStack, @Nullable Vec3 vec3, int n, Component component, boolean bl, int n2, CameraRenderState cameraRenderState) {
    }

    public void submitText(PoseStack poseStack, float f, float f2, FormattedCharSequence formattedCharSequence, boolean bl, Font.DisplayMode displayMode, int n, int n2, int n3, int n4) {
    }

    public void submitFlame(PoseStack poseStack, EntityRenderState entityRenderState, Quaternionf quaternionf) {
    }

    public void submitLeash(PoseStack poseStack, EntityRenderState.LeashState leashState) {
    }

    public void submitModel(Model model, Object object, PoseStack poseStack, RenderType renderType, int n, int n2, int n3, @Nullable TextureAtlasSprite textureAtlasSprite, int n4, @Nullable ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {
        long l;
        long l2 = l = b ^ 0x2B8DBE0B0E8L;
        long l3 = l2 ^ 0x20EFB1A4D2FDL;
        long l4 = l2 ^ 0x3ADB504A1A45L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = this.a.e.a(objectArray);
        int n5 = this.a(objectArray2);
        this.a.a(new Object[0]);
        super.submitModel(model, object, poseStack, renderType, n, n2, n5, textureAtlasSprite, n5, crumblingOverlay);
    }

    public void submitModelPart(ModelPart modelPart, PoseStack poseStack, RenderType renderType, int n, int n2, @Nullable TextureAtlasSprite textureAtlasSprite, int n3, @Nullable ModelFeatureRenderer.CrumblingOverlay crumblingOverlay, int n4) {
        long l;
        long l2 = l = b ^ 0x22131198681AL;
        long l3 = l2 ^ 0x447BDC0A0FL;
        long l4 = l2 ^ 0x1A709A32C2B7L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = this.a.e.a(objectArray);
        int n5 = this.a(objectArray2);
        this.a.a(new Object[0]);
        super.submitModelPart(modelPart, poseStack, renderType, n, n2, textureAtlasSprite, n5, crumblingOverlay, n5);
    }

    public void submitMovingBlock(PoseStack poseStack, MovingBlockRenderState movingBlockRenderState, int n) {
    }

    public void submitBlockModel(PoseStack poseStack, RenderType renderType, List list, int[] nArray, int n, int n2, int n3) {
        long l;
        long l2 = l = b ^ 0x326F4A480821L;
        long l3 = l2 ^ 0x1038200C6A34L;
        long l4 = l2 ^ 0xA0CC1E2A28CL;
        long l5 = l2 ^ 0x6714CCF338A7L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = this.a.e.a(objectArray);
        int n4 = this.a(objectArray2);
        this.a.a(new Object[0]);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l5;
        objectArray3[0] = list;
        super.submitBlockModel(poseStack, renderType, this.a(objectArray3), new int[]{n4}, n, n2, n4);
    }

    private List a(Object[] objectArray) {
        ArrayList<BlockStateModelPartImpl> arrayList;
        block4: {
            List list = (List)objectArray[0];
            long l = (Long)objectArray[1];
            l = b ^ l;
            ArrayList<BlockStateModelPartImpl> arrayList2 = new ArrayList<BlockStateModelPartImpl>(list.size());
            Iterator iterator = list.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)3844404237546343019L, (long)l);
            while (iterator.hasNext()) {
                BlockStateModelPart blockStateModelPart = (BlockStateModelPart)iterator.next();
                
                arrayList = arrayList2;
                if (callSite == null) {
                    arrayList.add(new BlockStateModelPartImpl(this, blockStateModelPart));
                    continue;
                }
                break block4;
            
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void submitItem(PoseStack poseStack, ItemDisplayContext itemDisplayContext, int n, int n2, int n3, int[] nArray, List list, ItemStackRenderState.FoilType foilType) {
        long l;
        long l2;
        long l3;
        block14: {
            int n4;
            block12: {
                BooleanState8 booleanState8;
                block13: {
                    long l4;
                    long l5 = l4 = b ^ 0x95BB3CC4E21L;
                    l3 = l5 ^ 0x4183AE4C5B1FL;
                    l2 = l5 ^ 0x2B0CD9882C34L;
                    l = l5 ^ 0x31383866E48CL;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l;
                    objectArray2[0] = this.a.e.a(objectArray);
                    n4 = this.a(objectArray2);
                    CallSite callSite = ZkmStringPool.a("r", (long)-7655184889828054286L, (long)l4);
                    
                    booleanState8 = this.a;
                    if (callSite != null) break block12;
                
                    {
                        if (booleanState8.g == null) break block13;
                        if (this.a.g[0] == n4) break block14;
                    }
                }
                booleanState8 = this.a;
            }
            booleanState8.g = new int[]{n4, n4, n4, n4};
        }
        this.a.a(new Object[0]);
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = this.a.e.a(objectArray);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l3;
        objectArray4[0] = list;
        super.submitItem(poseStack, itemDisplayContext, n, n2, this.a(objectArray3), this.a.g, this.b(objectArray4), foilType);
    }

    private List b(Object[] objectArray) {
        List list;
        GuiHelper12 guiHelper12;
        RandomAccessImpl randomAccessImpl;
        RandomAccessImpl randomAccessImpl2;
        List list2 = (List)objectArray[0];
        long l = (Long)objectArray[1];
        l = b ^ l;
        
        RandomAccessImpl randomAccessImpl3;
        randomAccessImpl2 = randomAccessImpl3;
        randomAccessImpl = randomAccessImpl3;
        guiHelper12 = this;
        list = list2 != null ? list2 : List.of();
    
        randomAccessImpl2(guiHelper12, list);
        return randomAccessImpl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public BakedQuad a(Object[] objectArray) {
        BakedQuad.MaterialInfo materialInfo;
        BakedQuad bakedQuad2;
        block5: {
            bakedQuad2 = (BakedQuad)objectArray[0];
            long l = (Long)objectArray[1];
            l = b ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)6310970055134521508L, (long)l);
            
            materialInfo = bakedQuad2.materialInfo();
            if (callSite != null) return (BakedQuad)materialInfo;
        
            if (!materialInfo.isTinted()) break block5;
            return bakedQuad2;
        }
        materialInfo = this.a.h.computeIfAbsent(bakedQuad2, bakedQuad -> {
            BakedQuad.MaterialInfo materialInfo = bakedQuad.materialInfo();
            BakedQuad.MaterialInfo materialInfo2 = new BakedQuad.MaterialInfo(materialInfo.sprite(), materialInfo.layer(), materialInfo.itemRenderType(), 0, materialInfo.shade(), materialInfo.lightEmission());
            return new BakedQuad(bakedQuad.position0(), bakedQuad.position1(), bakedQuad.position2(), bakedQuad.position3(), bakedQuad.packedUV0(), bakedQuad.packedUV1(), bakedQuad.packedUV2(), bakedQuad.packedUV3(), bakedQuad.direction(), materialInfo2);
        });
        return (BakedQuad)materialInfo;
    }

    public void submitCustomGeometry(PoseStack poseStack, RenderType renderType, SubmitNodeCollector.CustomGeometryRenderer customGeometryRenderer) {
        long l;
        long l2 = l = b ^ 0x26BC5F85CC3CL;
        long l3 = l2 ^ 0x4974427129DCL;
        long l4 = l2 ^ 0x4EB35C1AE29L;
        long l5 = l2 ^ 0x1EDFD42F6691L;
        Object[] objectArray = new Object[2];
        objectArray[1] = renderType;
        objectArray[0] = l3;
        RenderType renderType2 = BooleanState8.a(objectArray);
        
        if (renderType2 == null) {
            return;
        }
    
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l5;
        objectArray3[0] = this.a.e.a(objectArray2);
        int n = this.a(objectArray3);
        this.a.a(new Object[0]);
        int n2 = n;
        SubmitNodeCollector.CustomGeometryRenderer customGeometryRenderer2 = customGeometryRenderer;
        super.submitCustomGeometry(poseStack, renderType2, (pose, vertexConsumer) -> customGeometryRenderer2.render(pose, (VertexConsumer)new VertexConsumerImpl2(vertexConsumer, n2)));
    }

    public void submitQuadParticleGroup(QuadParticleRenderState quadParticleRenderState) {
    }
}

