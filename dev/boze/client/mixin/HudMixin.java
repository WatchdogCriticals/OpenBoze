/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.v2.WrapWithCondition
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  net.minecraft.client.DeltaTracker
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.Hud
 *  net.minecraft.client.gui.Hud$HeartType
 *  net.minecraft.resources.Identifier
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.scores.Objective
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FireLiquidMode;
import dev.boze.client.gui.components.ClientComponent76;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.systems.modules.combat.DoubleHand;
import dev.boze.client.systems.modules.misc.BetterTab;
import dev.boze.client.systems.modules.render.Crosshair;
import dev.boze.client.systems.modules.render.Tooltips;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.ModuleState27;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.scores.Objective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Hud.class})
public abstract class HudMixin {
    private static final long a = 16685657779865L;
    private static final Map d = new HashMap(13);

    @Inject(method={"extractSelectedItemName"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderHeldItemTooltip(GuiGraphicsExtractor guiGraphicsExtractor, CallbackInfo callbackInfo) {
        long l = a ^ 0x113603F9AF3AL;
        long l2 = l ^ 0x3E681D7B4B7CL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-4228356799209057561L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }

    @Inject(method={"extractPortalOverlay"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderPortalOverlay(GuiGraphicsExtractor guiGraphicsExtractor, float f, CallbackInfo callbackInfo) {
        long l = a ^ 0x624B2863E193L;
        long l2 = l ^ 0x56FDD545B327L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-8532926357330520612L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }

    @Inject(method={"extractSpyglassOverlay"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderSpyglassOverlay(GuiGraphicsExtractor guiGraphicsExtractor, float f, CallbackInfo callbackInfo) {
        long l = a ^ 0x17D7415DD417L;
        long l2 = l ^ 0x1B96DB47E9B5L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-4742475669655781834L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapWithCondition(method={"extractCameraOverlays"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Hud;extractTextureOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/resources/Identifier;F)V")})
    private boolean onExtractCameraOverlay(Hud hud, GuiGraphicsExtractor guiGraphicsExtractor, Identifier identifier, float f) {
        String string;
        long l;
        block10: {
            l = a ^ 0x4C31A5064ED6L;
            long l2 = l ^ 0x4E184192474L;
            string = identifier.toString();
            
            if (!string.contains("powder_snow")) break block10;
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("r", (Object)objectArray, (long)2823987154497298978L, (long)l) == false) break block10;
            return false;
        }
        
        if (!string.contains("pumpkin")) return true;
    
        if (!Bootstrap.d.post(ModuleState27.a(new Object[]{FireLiquidMode.Pumpkin})).a(new Object[0])) return true;
        return false;
    }

    @ModifyArg(method={"extractTabList"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gui/components/PlayerTabOverlay;extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;ILnet/minecraft/world/scores/Scoreboard;Lnet/minecraft/world/scores/Objective;)V"), index=1)
    private int renderPlayerList$render(int n) {
        long l = a ^ 0x741F3526EADBL;
        
        if (ZkmStringPool.a("\u00fd", (Object)BetterTab.x, (Object)new Object[0], (long)-9016877059082900672L, (long)l) != false) {
            return (int)((float)n / BetterTab.x.A.a(new Object[0]).floatValue());
        }
    
        return n;
    }

    @WrapOperation(method={"extractPlayerHealth"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Hud;getVehicleMaxHearts(Lnet/minecraft/world/entity/LivingEntity;)I")})
    private int renderStatusBars$getHeartCount(Hud hud, LivingEntity livingEntity, Operation operation) {
        long l = a ^ 0x9151CEA207AL;
        long l2 = l ^ 0x6F3019DB0DADL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)5335513244697868788L, (long)l) != false) {
            return 1;
        }
    
        return (Integer)operation.call(new Object[]{hud, livingEntity});
    }

    @WrapWithCondition(method={"extractPlayerHealth"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Hud;extractHearts(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/entity/player/Player;IIIIFIIIZ)V")})
    private boolean renderStatusBars$renderHealthBar(Hud hud, GuiGraphicsExtractor guiGraphicsExtractor, Player player, int n, int n2, int n3, int n4, float f, int n5, int n6, int n7, boolean bl) {
        boolean bl2;
        long l = a ^ 0x6FAB7F093792L;
        long l2 = l ^ 0x30587EE9FEDBL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        bl2 = ZkmStringPool.a("r", (Object)objectArray, (long)6700622634199399355L, (long)l) == false;
    
        return bl2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapOperation(method={"extractHearts"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Hud$HeartType;forPlayer(Lnet/minecraft/world/entity/player/Player;)Lnet/minecraft/client/gui/Hud$HeartType;")})
    private Hud.HeartType renderHealthBar$fromPlayerState(Player player, Operation operation) {
        long l = a ^ 0x335433B7526L;
        long l2 = l ^ 0x1E0B3153B9CAL;
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 32);
        int n3 = (int)(l2 << 48 >>> 48);
        Hud.HeartType heartType = (Hud.HeartType)operation.call(new Object[]{player});
        
        Object[] objectArray = new Object[3];
        objectArray[2] = (int)((char)n3);
        objectArray[1] = n2;
        objectArray[0] = (int)((char)n);
        if (ZkmStringPool.a("r", (Object)objectArray, (long)2056852082350275805L, (long)l) == false) return heartType;
    
        if (heartType != Hud.HeartType.WITHERED) return heartType;
        return Hud.HeartType.NORMAL;
    }

    @WrapWithCondition(method={"extractPlayerHealth"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Hud;extractFood(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/entity/player/Player;II)V")})
    private boolean renderStatusBars$renderFood(Hud hud, GuiGraphicsExtractor guiGraphicsExtractor, Player player, int n, int n2) {
        boolean bl;
        long l = a ^ 0x79CF2DE347B4L;
        long l2 = l ^ 0x1FEA28D26A63L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        bl = ZkmStringPool.a("r", (Object)objectArray, (long)3298321426902343226L, (long)l) == false;
    
        return bl;
    }

    @WrapWithCondition(method={"extractPlayerHealth"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Hud;extractAirBubbles(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/entity/player/Player;III)V")})
    private boolean renderStatusBars$renderAirBubbles(Hud hud, GuiGraphicsExtractor guiGraphicsExtractor, Player player, int n, int n2, int n3) {
        boolean bl;
        long l = a ^ 0x4D7D91F42DEFL;
        long l2 = l ^ 0x2E78ED9F65A1L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        bl = ZkmStringPool.a("r", (Object)objectArray, (long)5028643431961223700L, (long)l) == false;
    
        return bl;
    }

    @WrapOperation(method={"extractItemHotbar"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal=0)})
    private void renderHotbar$drawGuiTexture$1(GuiGraphicsExtractor guiGraphicsExtractor, RenderPipeline renderPipeline, Identifier identifier, int n, int n2, int n3, int n4, Operation operation) {
        block2: {
            long l;
            long l2 = l = a ^ 0x15DBDB6D5CA4L;
            long l3 = l2 ^ 0x3DD3E2BE825FL;
            long l4 = l2 ^ 0x3330B57D4104L;
            
            operation.call(new Object[]{guiGraphicsExtractor, renderPipeline, identifier, n, n2, n3, n4});
            if (ZkmStringPool.a("\u00fd", (Object)DoubleHand.x, (Object)new Object[0], (long)3792875115683061055L, (long)l) == false) break block2;
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            if (PacketComponent2.a(objectArray) != DoubleHand.x) break block2;
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            int n5 = PacketComponent2.b(objectArray);
            int n6 = guiGraphicsExtractor.guiWidth() / 2 - 91 + n5 * 20 + 3;
            int n7 = guiGraphicsExtractor.guiHeight() - 22 + 3;
            int n8 = 16;
            int n9 = 16;
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = Float.valueOf(n9);
            objectArray2[2] = Float.valueOf(n8);
            objectArray2[1] = Float.valueOf(n7);
            objectArray2[0] = Float.valueOf(n6);
            ZkmStringPool.a("\u00fd", (Object)DoubleHand.x, (Object)objectArray2, (long)3839611613541446806L, (long)l);
        }
    }

    /*
     * Unable to fully structure code
     */
    @WrapOperation(method={"extractSlot"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/GuiGraphicsExtractor;item(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;III)V")})
    private void tooltips$renderMapInHotbarSlot(GuiGraphicsExtractor var1_1, LivingEntity var2_2, ItemStack var3_3, int var4_4, int var5_5, int var6_6, Operation var7_7) {
        block3: {
            var8_8 = HudMixin.a ^ 32047474650458L;
            var10_9 = var8_8 ^ 104609487071718L;
            if (!(var2_2 instanceof Player)) ** GOTO lbl16
            var12_10 = (Player)var2_2;
            
            v0 = new Object[6];
            v0[5] = var10_9;
            v0[4] = var5_5;
            v0[3] = var4_4;
            v0[2] = var3_3;
            v0[1] = var12_10;
            v0[0] = var1_1;
            if (ZkmStringPool.a("\u00fd", (Object)Tooltips.x, (Object)v0, (long)-4243932452210360728L, (long)var8_8) != false) break block3;
lbl16:
            // 2 sources

            var7_7.call(new Object[]{var1_1, var2_2, var3_3, var4_4, var5_5, var6_6});
        
        }
    }

    @Inject(method={"extractRenderState"}, at={@At(value="TAIL")})
    private void onRenderPost(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        guiGraphicsExtractor.nextStratum();
        if (!FloatState5.k) {
            FloatState5.a(new Object[0]);
        }
        ClientComponent76.a(new Object[0]);
        guiGraphicsExtractor.nextStratum();
        ClientComponent76.a(new Object[0]);
    }

    @Inject(method={"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderScoreboard(GuiGraphicsExtractor guiGraphicsExtractor, Objective objective, CallbackInfo callbackInfo) {
        long l = a ^ 0x4919936340C2L;
        long l2 = l ^ 0x4028CDE4528L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)2957275044023612628L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }

    @Inject(method={"extractVignette"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderVignetteOverlay(GuiGraphicsExtractor guiGraphicsExtractor, Entity entity, CallbackInfo callbackInfo) {
        callbackInfo.cancel();
    }

    @Inject(method={"extractEffects"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderStatusEffectOverlay(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        long l = a ^ 0x1562ACBD0832L;
        long l2 = l ^ 0x339D8200C9CDL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)6987959152167225274L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }

    @Inject(method={"extractCrosshair"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderCrosshair(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        long l = a ^ 0x40C78447FABAL;
        
        if (ZkmStringPool.a("\u00fd", (Object)Crosshair.x, (Object)new Object[0], (long)-7873230246196036831L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }
}

