/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Axis
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.client.renderer.ItemInHandRenderer
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.util.LightCoordsUtil
 *  net.minecraft.util.Mth
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.HumanoidArm
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemDisplayContext
 *  net.minecraft.world.item.ItemStack
 *  org.joml.Quaternionfc
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArgs
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.invoke.arg.Args
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.FullBright;
import dev.boze.client.systems.modules.render.HandTweaks;
import dev.boze.client.systems.modules.render.ViewModel;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Quaternionfc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value={ItemInHandRenderer.class})
public class HeldItemRendererMixin {
    @Shadow
    @Final
    private Minecraft minecraft;
    @Shadow
    private ItemStack mainHandItem;
    @Shadow
    private ItemStack offHandItem;
    @Unique
    private InteractionHand boze$currentHand = InteractionHand.MAIN_HAND;
    @Unique
    private float boze$currentTickProgress = 0.0f;
    private static final long a = 103452771585922L;
    private static final Map d = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"applyItemArmAttackTransform"}, at={@At(value="HEAD")}, cancellable=true)
    private void onApplySwingOffset(PoseStack poseStack, HumanoidArm humanoidArm, float f, CallbackInfo callbackInfo) {
        block13: {
            int n;
            long l;
            block15: {
                float f2;
                block14: {
                    l = a ^ 0x18CE3AB5F9E0L;
                    
                    if (ZkmStringPool.a("\u00fd", (Object)HandTweaks.x, (Object)new Object[0], (long)8141844010750335328L, (long)l) == false) break block13;
                
                    {
                        callbackInfo.cancel();
                        n = humanoidArm == HumanoidArm.RIGHT ? 1 : -1;
                    }
                    f2 = Mth.sin((double)(f * f * (float)Math.PI));
                    
                    if (!HandTweaks.x.K.a().booleanValue()) break block14;
                    poseStack.mulPose((Quaternionfc)Axis.YP.rotationDegrees((float)n * 45.0f));
                    break block15;
                
                }
                poseStack.mulPose((Quaternionfc)Axis.YP.rotationDegrees((float)n * (45.0f + f2 * -20.0f)));
            }
            float f3 = Mth.sin((double)(Mth.sqrt((float)f) * (float)Math.PI));
            
            if (!HandTweaks.x.L.a().booleanValue()) {
                poseStack.mulPose((Quaternionfc)Axis.ZP.rotationDegrees((float)n * f3 * -20.0f));
            }
        
            
            if (!HandTweaks.x.J.a().booleanValue()) {
                poseStack.mulPose((Quaternionfc)Axis.XP.rotationDegrees(f3 * -80.0f));
            }
        
            poseStack.mulPose((Quaternionfc)Axis.YP.rotationDegrees((float)n * -45.0f));
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/vertex/PoseStack;mulPose(Lorg/joml/Quaternionfc;)V", ordinal=0))
    private void onItemSwayY(PoseStack poseStack, Quaternionfc quaternionfc) {
        block5: {
            long l = a ^ 0x5A47361E82BCL;
            
            if (ZkmStringPool.a("\u00fd", (Object)HandTweaks.x, (Object)new Object[0], (long)838198896176996924L, (long)l) == false) break block5;
        
            if (!HandTweaks.x.I.a().booleanValue()) break block5;
            return;
        }
        poseStack.mulPose(quaternionfc);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/vertex/PoseStack;mulPose(Lorg/joml/Quaternionfc;)V", ordinal=1))
    private void onItemSwayX(PoseStack poseStack, Quaternionfc quaternionfc) {
        block5: {
            long l = a ^ 0x3DFFB30CF421L;
            
            if (ZkmStringPool.a("\u00fd", (Object)HandTweaks.x, (Object)new Object[0], (long)9024235964156040353L, (long)l) == false) break block5;
        
            if (!HandTweaks.x.H.a().booleanValue()) break block5;
            return;
        }
        poseStack.mulPose(quaternionfc);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyArgs(method={"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/renderer/ItemInHandRenderer;submitArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"))
    private void modifyRenderItem(Args args) {
        long l;
        block10: {
            l = a ^ 0xB19329F382DL;
            
            if (ZkmStringPool.a("\u00fd", (Object)FullBright.x, (Object)new Object[0], (long)-5678845433443477331L, (long)l) == false) break block10;
        
            {
                if (!FullBright.x.B.a().booleanValue()) break block10;
            }
            args.set(9, (Object)LightCoordsUtil.pack((int)15, (int)15));
        }
        
        if (ZkmStringPool.a("\u00fd", (Object)HandTweaks.x, (Object)new Object[0], (long)-5678845433443477331L, (long)l) == false) return;
    
        {
            if (HandTweaks.x.G.a() == false) return;
        }
        args.set(6, (Object)Float.valueOf(0.0f));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tick"}, at={@At(value="TAIL")})
    private void onUpdateHeldItems(CallbackInfo callbackInfo) {
        long l = a ^ 0x3AF5395DA580L;
        
        if (ZkmStringPool.a("\u00fd", (Object)HandTweaks.x, (Object)new Object[0], (long)3214868398806795520L, (long)l) == false) return;
    
        {
            if (HandTweaks.x.G.a() == false) return;
        }
        this.mainHandItem = this.minecraft.player.getMainHandItem();
        this.offHandItem = this.minecraft.player.getOffhandItem();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"submitArmWithItem"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/AbstractClientPlayer;getMainArm()Lnet/minecraft/world/entity/HumanoidArm;"))
    private HumanoidArm onGetMainArm(AbstractClientPlayer abstractClientPlayer) {
        long l = a ^ 0x1C290497BA90L;
        
        if (ZkmStringPool.a("\u00fd", (Object)HandTweaks.x, (Object)new Object[0], (long)3714809000769362448L, (long)l) == false) return abstractClientPlayer.getMainArm();
    
        if (!HandTweaks.x.y.a().booleanValue()) return abstractClientPlayer.getMainArm();
        return abstractClientPlayer.getMainArm().getOpposite();
    }

    @Inject(method={"submitArmWithItem"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V")})
    private void onBeforeRenderItemModel(AbstractClientPlayer abstractClientPlayer, float f, float f2, InteractionHand interactionHand, float f3, ItemStack itemStack, float f4, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, CallbackInfo callbackInfo) {
        long l = a ^ 0x45BA65420403L;
        
        if (ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)new Object[0], (long)-8277899197162871677L, (long)l) == false) {
            return;
        }
    
        this.applyViewModelSpin(poseStack, interactionHand, f);
    }

    @Inject(method={"renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"}, at={@At(value="HEAD")})
    private void onRenderItemHead(LivingEntity livingEntity, ItemStack itemStack, ItemDisplayContext itemDisplayContext, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, CallbackInfo callbackInfo) {
        long l = a ^ 0x720B18EA82E2L;
        
        if (ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)new Object[0], (long)864630898773271138L, (long)l) == false) {
            return;
        }
    
        poseStack.pushPose();
        this.applyViewModelScale(poseStack, this.boze$currentHand);
    }

    @Inject(method={"renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"}, at={@At(value="RETURN")})
    private void onRenderItemReturn(LivingEntity livingEntity, ItemStack itemStack, ItemDisplayContext itemDisplayContext, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, CallbackInfo callbackInfo) {
        long l = a ^ 0x7555193CFF2DL;
        
        if (ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)new Object[0], (long)8516533835773730733L, (long)l) == false) {
            return;
        }
    
        poseStack.popPose();
    }

    @Inject(method={"renderPlayerArm"}, at={@At(value="INVOKE", target="Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V", ordinal=0, shift=At.Shift.AFTER)})
    private void onAfterArmPosition(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, float f, float f2, HumanoidArm humanoidArm, CallbackInfo callbackInfo) {
        long l = a ^ 0x5C8361D6809BL;
        
        if (ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)new Object[0], (long)686490739911761947L, (long)l) == false) {
            return;
        }
    
        this.applyViewModelScale(poseStack, this.boze$currentHand);
        this.applyViewModelSpin(poseStack, this.boze$currentHand, this.boze$currentTickProgress);
    }

    @Unique
    private void applyViewModelScale(PoseStack poseStack, InteractionHand interactionHand) {
        if (ViewModel.x.y.a().booleanValue()) {
            poseStack.scale(ViewModel.x.P.a(new Object[0]).floatValue(), ViewModel.x.Q.a(new Object[0]).floatValue(), ViewModel.x.R.a(new Object[0]).floatValue());
        } else if (interactionHand == InteractionHand.MAIN_HAND && ViewModel.x.S.a().booleanValue()) {
            poseStack.scale(ViewModel.x.ai.a(new Object[0]).floatValue(), ViewModel.x.aj.a(new Object[0]).floatValue(), ViewModel.x.ak.a(new Object[0]).floatValue());
        } else if (interactionHand == InteractionHand.OFF_HAND && ViewModel.x.al.a().booleanValue()) {
            poseStack.scale(ViewModel.x.aB.a(new Object[0]).floatValue(), ViewModel.x.aC.a(new Object[0]).floatValue(), ViewModel.x.aD.a(new Object[0]).floatValue());
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Unique
    private void applyViewModelSpin(PoseStack poseStack, InteractionHand interactionHand, float f) {
        long l;
        long l2;
        block32: {
            l2 = a ^ 0x6AB32C4BBD11L;
            l = l2 ^ 0x267BA27C232L;
            if (ViewModel.x.y.a().booleanValue()) {
                float f2;
                float f3;
                float f4;
                block31: {
                    Object[] objectArray = new Object[4];
                    objectArray[3] = Float.valueOf(f);
                    objectArray[2] = l;
                    objectArray[1] = 0;
                    objectArray[0] = 0;
                    f4 = ViewModel.x.J.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray, (long)3804412350677638354L, (long)l2);
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = Float.valueOf(f);
                    objectArray2[2] = l;
                    objectArray2[1] = 1;
                    objectArray2[0] = 0;
                    f3 = ViewModel.x.K.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray2, (long)3804412350677638354L, (long)l2);
                    Object[] objectArray3 = new Object[4];
                    objectArray3[3] = Float.valueOf(f);
                    objectArray3[2] = l;
                    objectArray3[1] = 2;
                    objectArray3[0] = 0;
                    f2 = ViewModel.x.L.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray3, (long)3804412350677638354L, (long)l2);
                    
                    if (!ViewModel.x.z.a().booleanValue() || interactionHand != InteractionHand.OFF_HAND) break block31;
                
                    f3 = -f3;
                    f2 = -f2;
                }
                
                if (f3 != 0.0f) {
                    poseStack.mulPose((Quaternionfc)Axis.YP.rotationDegrees(f3));
                }
            
                
                if (f4 != 0.0f) {
                    poseStack.mulPose((Quaternionfc)Axis.XP.rotationDegrees(f4));
                }
            
                
                if (f2 == 0.0f) return;
                poseStack.mulPose((Quaternionfc)Axis.ZP.rotationDegrees(f2));
                return;
            
            }
            
            if (interactionHand != InteractionHand.MAIN_HAND || !ViewModel.x.S.a().booleanValue()) break block32;
        
            Object[] objectArray = new Object[4];
            objectArray[3] = Float.valueOf(f);
            objectArray[2] = l;
            objectArray[1] = 0;
            objectArray[0] = 1;
            float f5 = ViewModel.x.ac.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray, (long)3804412350677638354L, (long)l2);
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = Float.valueOf(f);
            objectArray4[2] = l;
            objectArray4[1] = 1;
            objectArray4[0] = 1;
            float f6 = ViewModel.x.ad.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray4, (long)3804412350677638354L, (long)l2);
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = Float.valueOf(f);
            objectArray5[2] = l;
            objectArray5[1] = 2;
            objectArray5[0] = 1;
            float f7 = ViewModel.x.ae.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray5, (long)3804412350677638354L, (long)l2);
            
            if (f6 != 0.0f) {
                poseStack.mulPose((Quaternionfc)Axis.YP.rotationDegrees(f6));
            }
        
            
            if (f5 != 0.0f) {
                poseStack.mulPose((Quaternionfc)Axis.XP.rotationDegrees(f5));
            }
        
            
            if (f7 == 0.0f) return;
            poseStack.mulPose((Quaternionfc)Axis.ZP.rotationDegrees(f7));
            return;
        
        }
        
        if (interactionHand != InteractionHand.OFF_HAND || !ViewModel.x.al.a().booleanValue()) return;
    
        Object[] objectArray = new Object[4];
        objectArray[3] = Float.valueOf(f);
        objectArray[2] = l;
        objectArray[1] = 0;
        objectArray[0] = 2;
        float f8 = ViewModel.x.av.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray, (long)3804412350677638354L, (long)l2);
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = Float.valueOf(f);
        objectArray6[2] = l;
        objectArray6[1] = 1;
        objectArray6[0] = 2;
        float f9 = ViewModel.x.aw.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray6, (long)3804412350677638354L, (long)l2);
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = Float.valueOf(f);
        objectArray7[2] = l;
        objectArray7[1] = 2;
        objectArray7[0] = 2;
        float f10 = ViewModel.x.ax.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray7, (long)3804412350677638354L, (long)l2);
        
        if (f9 != 0.0f) {
            poseStack.mulPose((Quaternionfc)Axis.YP.rotationDegrees(f9));
        }
    
        
        if (f8 != 0.0f) {
            poseStack.mulPose((Quaternionfc)Axis.XP.rotationDegrees(f8));
        }
    
        
        if (f10 == 0.0f) return;
        poseStack.mulPose((Quaternionfc)Axis.ZP.rotationDegrees(f10));
        return;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"submitArmWithItem"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/AbstractClientPlayer;isAutoSpinAttack()Z"))
    private boolean noTridentSpin(AbstractClientPlayer abstractClientPlayer) {
        long l = a ^ 0x6097525CA290L;
        
        if (ZkmStringPool.a("\u00fd", (Object)HandTweaks.x, (Object)new Object[0], (long)3138406016618791440L, (long)l) == false) return abstractClientPlayer.isAutoSpinAttack();
    
        if (!HandTweaks.x.F.a().booleanValue()) return abstractClientPlayer.isAutoSpinAttack();
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"submitArmWithItem"}, at={@At(value="HEAD")})
    private void onRenderFirstPersonItemPre(AbstractClientPlayer abstractClientPlayer, float f, float f2, InteractionHand interactionHand, float f3, ItemStack itemStack, float f4, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, CallbackInfo callbackInfo) {
        long l;
        long l2;
        block16: {
            block14: {
                float f5;
                block15: {
                    l2 = a ^ 0x4BD333EB0CBAL;
                    l = l2 ^ 0x33A174B70750L;
                    
                    this.boze$currentHand = interactionHand;
                    this.boze$currentTickProgress = f;
                    if (ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)new Object[0], (long)-8815812898473071558L, (long)l2) == false) return;
                    poseStack.pushPose();
                    if (!ViewModel.x.y.a().booleanValue()) break block14;
                
                    f5 = ViewModel.x.A.a(new Object[0]).floatValue();
                    
                    if (!ViewModel.x.z.a().booleanValue() || interactionHand != InteractionHand.OFF_HAND) break block15;
                
                    f5 = -f5;
                }
                poseStack.translate(f5, ViewModel.x.B.a(new Object[0]).floatValue(), ViewModel.x.C.a(new Object[0]).floatValue());
                Object[] objectArray = new Object[4];
                objectArray[3] = l;
                objectArray[2] = Float.valueOf(f);
                objectArray[1] = 1;
                objectArray[0] = 0;
                poseStack.mulPose((Quaternionfc)Axis.YP.rotationDegrees(ViewModel.x.E.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray, (long)-8827483881916897984L, (long)l2)));
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l;
                objectArray2[2] = Float.valueOf(f);
                objectArray2[1] = 0;
                objectArray2[0] = 0;
                poseStack.mulPose((Quaternionfc)Axis.XP.rotationDegrees(ViewModel.x.D.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray2, (long)-8827483881916897984L, (long)l2)));
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = l;
                objectArray3[2] = Float.valueOf(f);
                objectArray3[1] = 2;
                objectArray3[0] = 0;
                poseStack.mulPose((Quaternionfc)Axis.ZP.rotationDegrees(ViewModel.x.F.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray3, (long)-8827483881916897984L, (long)l2)));
                return;
            }
            
            if (interactionHand != InteractionHand.MAIN_HAND) break block16;
        
            {
                if (!ViewModel.x.S.a().booleanValue()) break block16;
            }
            poseStack.translate(ViewModel.x.T.a(new Object[0]).floatValue(), ViewModel.x.U.a(new Object[0]).floatValue(), ViewModel.x.V.a(new Object[0]).floatValue());
            Object[] objectArray = new Object[4];
            objectArray[3] = l;
            objectArray[2] = Float.valueOf(f);
            objectArray[1] = 1;
            objectArray[0] = 1;
            poseStack.mulPose((Quaternionfc)Axis.YP.rotationDegrees(ViewModel.x.X.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray, (long)-8827483881916897984L, (long)l2)));
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = l;
            objectArray4[2] = Float.valueOf(f);
            objectArray4[1] = 0;
            objectArray4[0] = 1;
            poseStack.mulPose((Quaternionfc)Axis.XP.rotationDegrees(ViewModel.x.W.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray4, (long)-8827483881916897984L, (long)l2)));
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = l;
            objectArray5[2] = Float.valueOf(f);
            objectArray5[1] = 2;
            objectArray5[0] = 1;
            poseStack.mulPose((Quaternionfc)Axis.ZP.rotationDegrees(ViewModel.x.Y.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray5, (long)-8827483881916897984L, (long)l2)));
            return;
        }
        
        if (interactionHand != InteractionHand.OFF_HAND) return;
    
        {
            if (ViewModel.x.al.a() == false) return;
        }
        poseStack.translate(ViewModel.x.am.a(new Object[0]).floatValue(), ViewModel.x.an.a(new Object[0]).floatValue(), ViewModel.x.ao.a(new Object[0]).floatValue());
        Object[] objectArray = new Object[4];
        objectArray[3] = l;
        objectArray[2] = Float.valueOf(f);
        objectArray[1] = 1;
        objectArray[0] = 2;
        poseStack.mulPose((Quaternionfc)Axis.YP.rotationDegrees(ViewModel.x.aq.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray, (long)-8827483881916897984L, (long)l2)));
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = l;
        objectArray6[2] = Float.valueOf(f);
        objectArray6[1] = 0;
        objectArray6[0] = 2;
        poseStack.mulPose((Quaternionfc)Axis.XP.rotationDegrees(ViewModel.x.ap.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray6, (long)-8827483881916897984L, (long)l2)));
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = l;
        objectArray7[2] = Float.valueOf(f);
        objectArray7[1] = 2;
        objectArray7[0] = 2;
        poseStack.mulPose((Quaternionfc)Axis.ZP.rotationDegrees(ViewModel.x.ar.a(new Object[0]).floatValue() + ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)objectArray7, (long)-8827483881916897984L, (long)l2)));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"submitArmWithItem"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/AbstractClientPlayer;isUsingItem()Z", ordinal=0))
    private boolean noItemAnimsCrossbow(AbstractClientPlayer abstractClientPlayer) {
        long l = a ^ 0x12363D22ED9L;
        
        if (ZkmStringPool.a("\u00fd", (Object)HandTweaks.x, (Object)new Object[0], (long)-6357752192500396455L, (long)l) == false) return abstractClientPlayer.isUsingItem();
    
        if (!HandTweaks.x.E.a().booleanValue()) return abstractClientPlayer.isUsingItem();
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"submitArmWithItem"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/AbstractClientPlayer;isUsingItem()Z", ordinal=1))
    private boolean noItemAnimsGeneral(AbstractClientPlayer abstractClientPlayer) {
        long l = a ^ 0x7A8CB6744872L;
        
        if (ZkmStringPool.a("\u00fd", (Object)HandTweaks.x, (Object)new Object[0], (long)-4508171675863619342L, (long)l) == false) return abstractClientPlayer.isUsingItem();
    
        if (!HandTweaks.x.E.a().booleanValue()) return abstractClientPlayer.isUsingItem();
        return false;
    }

    @Inject(method={"applyEatTransform"}, at={@At(value="HEAD")}, cancellable=true)
    private void onApplyEatOrDrinkTransformation(PoseStack poseStack, float f, HumanoidArm humanoidArm, ItemStack itemStack, Player player, CallbackInfo callbackInfo) {
        block6: {
            int n;
            float f2;
            long l = a ^ 0x27030F10D838L;
            
            if (ZkmStringPool.a("\u00fd", (Object)HandTweaks.x, (Object)new Object[0], (long)5847251424283424952L, (long)l) == false || !HandTweaks.x.A.a().booleanValue()) break block6;
        
            callbackInfo.cancel();
            float f3 = (float)this.minecraft.player.getUseItemRemainingTicks() - f + 1.0f;
            float f4 = f3 / (float)itemStack.getUseDuration((LivingEntity)player);
            if (f4 < 0.8f) {
                f2 = Mth.abs((float)(Mth.cos((double)(f3 / (float)HandTweaks.x.B.a(new Object[0]).intValue() * (float)Math.PI)) * HandTweaks.x.C.a(new Object[0]).floatValue()));
                if (HandTweaks.x.D.a().booleanValue()) {
                    f2 *= -1.0f;
                }
                poseStack.translate(0.0f, f2, 0.0f);
            }
            f2 = 1.0f - (float)Math.pow(f4, 27.0);
            
            n = humanoidArm == HumanoidArm.RIGHT ? 1 : -1;
        
            int n2 = n;
            poseStack.translate(f2 * 0.6f * (float)n2, f2 * -0.5f, f2 * 0.0f);
            poseStack.mulPose((Quaternionfc)Axis.YP.rotationDegrees((float)n2 * f2 * 90.0f));
            poseStack.mulPose((Quaternionfc)Axis.XP.rotationDegrees(f2 * 10.0f));
            poseStack.mulPose((Quaternionfc)Axis.ZP.rotationDegrees((float)n2 * f2 * 30.0f));
        }
    }

    @Inject(method={"submitArmWithItem"}, at={@At(value="RETURN")})
    private void onRenderFirstPersonItemPost(AbstractClientPlayer abstractClientPlayer, float f, float f2, InteractionHand interactionHand, float f3, ItemStack itemStack, float f4, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, CallbackInfo callbackInfo) {
        long l = a ^ 0x2645A2820522L;
        
        if (ZkmStringPool.a("\u00fd", (Object)ViewModel.x, (Object)new Object[0], (long)-8340774854376708702L, (long)l) != false) {
            poseStack.popPose();
        }
    
    }
}

