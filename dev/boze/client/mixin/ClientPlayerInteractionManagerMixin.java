/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.MultiPlayerGameMode
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.BlockHitResult
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent105;
import dev.boze.client.gui.components.ClientComponent129;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.systems.modules.combat.DoubleHand;
import dev.boze.client.systems.modules.legit.AutoClicker;
import dev.boze.client.systems.modules.legit.NoMissDelay;
import dev.boze.client.systems.modules.misc.AutoTool;
import dev.boze.client.systems.modules.misc.FastUse;
import dev.boze.client.systems.modules.misc.MiningTweaks;
import dev.boze.client.utils.BlockHelper;
import dev.boze.client.utils.BlockHelper3;
import dev.boze.client.utils.ItemHelper6;
import dev.boze.client.utils.state.ModuleState30;
import dev.boze.client.utils.state.ModuleState31;
import dev.boze.client.utils.state.ModuleState6;
import dev.boze.client.utils.state.ModuleState7;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={MultiPlayerGameMode.class})
public abstract class ClientPlayerInteractionManagerMixin {
    @Shadow
    private int destroyDelay;
    @Shadow
    private float destroyProgress;
    @Shadow
    @Final
    private Minecraft minecraft;
    private static final long a = 81755767804544L;

    @Shadow
    public abstract void ensureHasSentCarriedItem();

    @Inject(method={"useItemOn"}, at={@At(value="HEAD")})
    private void onInteractBlock(LocalPlayer localPlayer, InteractionHand interactionHand, BlockHitResult blockHitResult, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x3BAD91B33F25L;
        long l2 = l ^ 0x2023EDE1A5A4L;
        
        if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-6108406306847030617L, (long)l) != false) {
            Object[] objectArray = new Object[3];
            objectArray[2] = blockHitResult;
            objectArray[1] = interactionHand;
            objectArray[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)objectArray, (long)-6243271433045856484L, (long)l);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Redirect(method={"tick"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V"))
    private void onTickSyncSelectedSlot(MultiPlayerGameMode multiPlayerGameMode) {
        long l = a ^ 0x2C233B7379BEL;
        long l2 = l ^ 0x5ADD1BA52676L;
        
        if (this.minecraft.player == null) return;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (PacketComponent2.c(objectArray)) return;
        }
        this.ensureHasSentCarriedItem();
    }

    @Redirect(method={"continueDestroyBlock"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V"))
    private void onBlockBreakingSyncSelectedSlot(MultiPlayerGameMode multiPlayerGameMode) {
        long l = a ^ 0x4738BCBFA964L;
        long l2 = l ^ 0x31C69C69F6ACL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (!PacketComponent2.c(objectArray)) {
            this.ensureHasSentCarriedItem();
        }
    
    }

    @Redirect(method={"useItemOn"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V"))
    private void onInteractBlockSyncSelectedSlot(MultiPlayerGameMode multiPlayerGameMode) {
        long l = a ^ 0x4756586E1730L;
        long l2 = l ^ 0x31A878B848F8L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (!PacketComponent2.c(objectArray)) {
            this.ensureHasSentCarriedItem();
        }
    
    }

    @Redirect(method={"useItem"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V"))
    private void onInteractItemSyncSelectedSlot(MultiPlayerGameMode multiPlayerGameMode) {
        long l = a ^ 0x13459CEA729FL;
        long l2 = l ^ 0x65BBBC3C2D57L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (!PacketComponent2.c(objectArray)) {
            this.ensureHasSentCarriedItem();
        }
    
    }

    @Inject(method={"useItem"}, at={@At(value="HEAD")})
    public void onInteract(Player player, InteractionHand interactionHand, CallbackInfoReturnable callbackInfoReturnable) {
        FastUse.y = true;
    }

    @Inject(method={"stopDestroyBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void onCancelBlockBreaking(CallbackInfo callbackInfo) {
        if (ClientComponent129.a) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"useItem"}, at={@At(value="RETURN")})
    public void onInteractPost(Player player, InteractionHand interactionHand, CallbackInfoReturnable callbackInfoReturnable) {
        FastUse.y = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"releaseUsingItem"}, at={@At(value="HEAD")}, cancellable=true)
    private void onStoppedUsingItemInject(Player player, CallbackInfo callbackInfo) {
        long l = a ^ 0x64842FCDD48EL;
        long l2 = l ^ 0x42338DCB698L;
        
        if (player != Minecraft.getInstance().player) return;
    
        {
            if (ZkmStringPool.a("\u00fd", (Object)FastUse.x, (Object)new Object[0], (long)4652724166244329740L, (long)l) == false) return;
            if (ZkmStringPool.a("\u00fd", (Object)FastUse.x, (long)4811959749907658503L, (long)l) != false) return;
        }
        if (FastUse.x.K.a() == false) return;
        Object[] objectArray = new Object[2];
        objectArray[1] = player.getItemInHand(player.getUsedItemHand());
        objectArray[0] = l2;
        if (!ItemHelper6.a(objectArray)) return;
        this.ensureHasSentCarriedItem();
        player.releaseUsingItem();
        callbackInfo.cancel();
    }

    @Inject(method={"startDestroyBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void onAttackBlock(BlockPos blockPos, Direction direction, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x1B00C2AD5C51L;
        long l2 = l ^ 0x6CFECB6FD5F3L;
        Object[] objectArray = new Object[6];
        objectArray[5] = true;
        objectArray[4] = Float.valueOf(this.destroyProgress);
        objectArray[3] = l2;
        objectArray[2] = this.destroyDelay;
        objectArray[1] = direction;
        objectArray[0] = blockPos;
        ModuleState31 moduleState31 = ModuleState31.a(objectArray);
        
        Bootstrap.d.post(moduleState31);
        this.destroyDelay = moduleState31.a(new Object[0]);
        this.destroyProgress = moduleState31.a(new Object[0]);
        if (moduleState31.a(new Object[0])) {
            callbackInfoReturnable.setReturnValue((Object)false);
            return;
        }
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"destroyBlock"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/level/block/state/BlockState;isAir()Z"))
    private boolean onBreakBlockIsAir(BlockState blockState) {
        long l = a ^ 0x7152E86539E1L;
        
        if (ZkmStringPool.a("\u00fd", (Object)MiningTweaks.x, (Object)new Object[0], (long)-5909041377928903581L, (long)l) == false) return blockState.isAir();
    
        if (!MiningTweaks.x.z.a().booleanValue()) return blockState.isAir();
        return true;
    }

    @Inject(method={"startDestroyBlock"}, at={@At(value="RETURN")})
    private void onAttackBlockPost(BlockPos blockPos, Direction direction, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x4B13915C3A0FL;
        long l2 = l ^ 0xA0E10B2326BL;
        Object[] objectArray = new Object[5];
        objectArray[4] = Float.valueOf(this.destroyProgress);
        objectArray[3] = l2;
        objectArray[2] = this.destroyDelay;
        objectArray[1] = direction;
        objectArray[0] = blockPos;
        ModuleState30 moduleState30 = ModuleState30.a(objectArray);
        Bootstrap.d.post(moduleState30);
    }

    @Inject(method={"continueDestroyBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void onUpdateBlockBreakingProgress(BlockPos blockPos, Direction direction, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = a ^ 0x5BBC8A9AA0B1L;
        long l3 = l2 ^ 0x67737098D508L;
        long l4 = l2 ^ 0x2C4283582913L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)DoubleHand.x, (Object)objectArray, (long)3909719001759368797L, (long)l);
        DoubleHand.x.N.a(new Object[0]);
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = false;
        objectArray2[4] = Float.valueOf(this.destroyProgress);
        objectArray2[3] = l4;
        objectArray2[2] = this.destroyDelay;
        objectArray2[1] = direction;
        objectArray2[0] = blockPos;
        ModuleState31 moduleState31 = ModuleState31.a(objectArray2);
        
        Bootstrap.d.post(moduleState31);
        this.destroyDelay = moduleState31.a(new Object[0]);
        this.destroyProgress = moduleState31.a(new Object[0]);
        if (moduleState31.a(new Object[0])) {
            callbackInfoReturnable.setReturnValue((Object)false);
            return;
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"hasMissTime"}, at={@At(value="HEAD")}, cancellable=true)
    private void onDoAttack(CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x516270EF04BEL;
        
        if (ZkmStringPool.a("\u00fd", (Object)NoMissDelay.x, (Object)new Object[0], (long)-8024853664751634116L, (long)l) == false) return;
    
        {
            if (ZkmStringPool.a("\u00fd", (Object)NoMissDelay.x, (Object)new Object[0], (long)-8066546370728197340L, (long)l) == false) return;
            if (ZkmStringPool.a("\u00fd", (Object)AutoClicker.x, (Object)new Object[0], (long)-8024853664751634116L, (long)l) == false) return;
        }
        if (AutoClicker.x.z.a() == false) return;
        if (AutoClicker.x.B.a() == false) return;
        if (!this.minecraft.options.keyAttack.isDown()) return;
        callbackInfoReturnable.setReturnValue((Object)false);
    }

    @Inject(method={"continueDestroyBlock"}, at={@At(value="RETURN")})
    private void onUpdateBlockBreakingProgressPost(BlockPos blockPos, Direction direction, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x294FA89428CDL;
        long l2 = l ^ 0x6852297A20A9L;
        Object[] objectArray = new Object[5];
        objectArray[4] = Float.valueOf(this.destroyProgress);
        objectArray[3] = l2;
        objectArray[2] = this.destroyDelay;
        objectArray[1] = direction;
        objectArray[0] = blockPos;
        ModuleState30 moduleState30 = ModuleState30.a(objectArray);
        Bootstrap.d.post(moduleState30);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Redirect(method={"continueDestroyBlock"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/level/block/state/BlockState;getDestroyProgress(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)F"))
    private float onUpdateBlockBreakingProgress(BlockState blockState, Player player, BlockGetter blockGetter, BlockPos blockPos) {
        block14: {
            long l;
            long l2;
            long l3;
            block13: {
                long l4 = l3 = a ^ 0x5ABE8EC50D3BL;
                l2 = l4 ^ 0x54572B64346CL;
                l = l4 ^ 0x40C2C6E771D2L;
                
                if (ZkmStringPool.a("\u00fd", (Object)AutoTool.x, (Object)new Object[0], (long)-7411528877470207815L, (long)l3) == false) break block13;
            
                {
                    if (AutoTool.x.W == -1) break block13;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = player.getInventory().getItem(AutoTool.x.W);
                objectArray[1] = l2;
                objectArray[0] = blockPos;
                return Math.max(ClientComponent105.a(objectArray), blockState.getDestroyProgress(player, blockGetter, blockPos));
            }
            
            if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-7411528877470207815L, (long)l3) == false) break block14;
        
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)objectArray, (long)-7344649313458593922L, (long)l3) == false || ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-7441016212474209006L, (long)l3) == -1) break block14;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = player.getInventory().getItem((int)ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-7441016212474209006L, (long)l3));
            objectArray[1] = l2;
            objectArray[0] = blockPos;
            return Math.max(ClientComponent105.a(objectArray), blockState.getDestroyProgress(player, blockGetter, blockPos));
        }
        return blockState.getDestroyProgress(player, blockGetter, blockPos);
    }

    @Inject(method={"destroyBlock"}, at={@At(value="HEAD")})
    private void boze$onBreakBlockHead(BlockPos blockPos, CallbackInfoReturnable callbackInfoReturnable) {
        if (this.minecraft.level == null || this.minecraft.player == null) {
            return;
        }
        BlockState blockState = this.minecraft.level.getBlockState(blockPos);
        if (blockState.isAir()) {
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = blockState;
        objectArray[0] = blockPos;
        Bootstrap.d.post(BlockHelper3.a(objectArray));
    }

    @Inject(method={"useItemOn"}, at={@At(value="RETURN")})
    private void boze$onInteractBlockReturn(LocalPlayer localPlayer, InteractionHand interactionHand, BlockHitResult blockHitResult, CallbackInfoReturnable callbackInfoReturnable) {
        InteractionResult interactionResult = (InteractionResult)callbackInfoReturnable.getReturnValue();
        if (interactionResult == null || !interactionResult.consumesAction()) {
            return;
        }
        if (this.minecraft.level == null) {
            return;
        }
        ItemStack itemStack = localPlayer.getItemInHand(interactionHand);
        Item item = itemStack.getItem();
        if (!(item instanceof BlockItem)) {
            return;
        }
        BlockItem blockItem = (BlockItem)item;
        item = blockHitResult.getBlockPos();
        BlockState blockState = this.minecraft.level.getBlockState((BlockPos)item);
        Item item2 = blockState.canBeReplaced() ? item : item.relative(blockHitResult.getDirection());
        BlockState blockState2 = blockItem.getBlock().defaultBlockState();
        Object[] objectArray = new Object[2];
        objectArray[1] = blockState2;
        objectArray[0] = item2;
        Bootstrap.d.post(BlockHelper.a(objectArray));
    }

    @Inject(method={"attack"}, at={@At(value="HEAD")}, cancellable=true)
    private void onAttackEntityPre(Player player, Entity entity, CallbackInfo callbackInfo) {
        if (Bootstrap.d.post(ModuleState7.a(new Object[]{entity})).a(new Object[0])) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"attack"}, at={@At(value="TAIL")}, cancellable=true)
    private void onAttackEntityPost(Player player, Entity entity, CallbackInfo callbackInfo) {
        if (Bootstrap.d.post(ModuleState6.a(new Object[]{entity})).a(new Object[0])) {
            callbackInfo.cancel();
        }
    }
}

