/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.components.Button$Builder
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 *  net.minecraft.client.input.KeyEvent
 *  net.minecraft.client.input.MouseButtonEvent
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.ChestMenu
 *  net.minecraft.world.inventory.ContainerInput
 *  net.minecraft.world.inventory.ShulkerBoxMenu
 *  net.minecraft.world.inventory.Slot
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HotBarInvMode;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.mixin.ScreenMixin;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.misc.InvCleaner;
import dev.boze.client.systems.modules.misc.InventoryTweaks;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={AbstractContainerScreen.class})
public abstract class HandledScreenMixin
extends ScreenMixin {
    @Shadow
    public int leftPos;
    @Shadow
    public int topPos;
    @Shadow
    public int imageWidth;
    @Shadow
    private boolean doubleclick;
    private static final long b = 20274273890999L;
    private static final Map i = new HashMap(13);

    @Shadow
    public abstract AbstractContainerMenu getMenu();

    @Shadow
    public abstract void slotClicked(Slot var1, int var2, int var3, ContainerInput var4);

    @Shadow
    @Nullable
    public abstract Slot getHoveredSlot(double var1, double var3);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ContainerInput;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onOnMouseClick(Slot slot, int n, int n2, ContainerInput containerInput, CallbackInfo callbackInfo) {
        long l = b ^ 0x5393C7F83D12L;
        
        if (containerInput != ContainerInput.SWAP) return;
    
        {
            if (n2 == 40) return;
            if (Options.x.K.a() == false) return;
        }
        callbackInfo.cancel();
    }

    @Inject(method={"slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ContainerInput;)V"}, at={@At(value="TAIL")})
    private void afterSlotClicked(Slot slot, int n, int n2, ContainerInput containerInput, CallbackInfo callbackInfo) {
        int n3;
        AbstractContainerMenu abstractContainerMenu;
        InventoryTweaks inventoryTweaks;
        long l = b ^ 0x6E5AD4CBF382L;
        long l2 = l ^ 0x105743459754L;
        
        inventoryTweaks = InventoryTweaks.x;
        abstractContainerMenu = this.getMenu();
        n3 = slot != null ? slot.index : n;
    
        Object[] objectArray = new Object[3];
        objectArray[2] = n3;
        objectArray[1] = abstractContainerMenu;
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)inventoryTweaks, (Object)objectArray, (long)5175871235459427684L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"init"}, at={@At(value="TAIL")})
    private void onInit(CallbackInfo callbackInfo) {
        boolean bl;
        long l = b ^ 0x28006352EA71L;
        
        if (ClientComponent81.q) {
            ClientComponent81.q = false;
            ClientComponent81.r = (Screen)this;
            return;
        }
    
        
        if (ZkmStringPool.a("\u00fd", (Object)InventoryTweaks.x, (Object)new Object[0], (long)6798710670098069444L, (long)l) == false) return;
    
        {
            if (InventoryTweaks.x.C.a() == false) return;
        }
        boolean bl2 = this.getMenu() instanceof ChestMenu || this.getMenu() instanceof ShulkerBoxMenu;
        
        bl = InventoryTweaks.x.F.a() != HotBarInvMode.Off;
    
        boolean bl3 = bl;
        int n = this.topPos - 24;
        int n2 = this.leftPos + this.imageWidth;
        
        if (bl3) {
            this.addRenderableWidget((GuiEventListener)new Button.Builder((Component)ZkmStringPool.a("r", (Object)"Drop", (long)6640637088680185157L, (long)l), button -> {
                long l = b ^ 0x36E39ED97109L;
                long l2 = l ^ 0x37AD9690402CL;
                Object[] objectArray = new Object[2];
                objectArray[1] = this.getMenu();
                objectArray[0] = l2;
                ZkmStringPool.a("\u00fd", (Object)InventoryTweaks.x, (Object)objectArray, (long)-4208895552515761665L, (long)l);
            }).pos(n2 -= 52, n).size(50, 20).build());
        }
    
        
        if (!bl2) return;
        this.addRenderableWidget((GuiEventListener)new Button.Builder((Component)ZkmStringPool.a("r", (Object)"Dump", (long)6640637088680185157L, (long)l), button -> {
            long l = b ^ 0x5CDD552834A6L;
            long l2 = l ^ 0x117F3BC5C0B1L;
            Object[] objectArray = new Object[2];
            objectArray[1] = this.getMenu();
            objectArray[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)InventoryTweaks.x, (Object)objectArray, (long)-9024114008673207336L, (long)l);
        }).pos(n2 -= 52, n).size(50, 20).build());
        this.addRenderableWidget((GuiEventListener)new Button.Builder((Component)ZkmStringPool.a("r", (Object)"Steal", (long)6640637088680185157L, (long)l), button -> {
            long l = b ^ 0x51FFFC07C23CL;
            long l2 = l ^ 0x439EB255FD82L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = this.getMenu();
            ZkmStringPool.a("\u00fd", (Object)InventoryTweaks.x, (Object)objectArray, (long)8374609753476102835L, (long)l);
        }).pos(n2 -= 52, n).size(50, 20).build());
        return;
    
    }

    @Unique
    private boolean isSilent() {
        long l = b ^ 0x34273688E8FDL;
        long l2 = l ^ 0x5B36AC3DDF69L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = this;
        return ClientComponent81.a(objectArray);
    }

    @Inject(method={"mouseClicked"}, at={@At(value="HEAD")}, cancellable=true)
    private void mouseClicked$HEAD(MouseButtonEvent mouseButtonEvent, boolean bl, CallbackInfoReturnable callbackInfoReturnable) {
        long l = b ^ 0x6F7F25F24B92L;
        long l2 = l ^ 0x1CB2B364CA37L;
        
        if (this.isSilent()) {
            callbackInfoReturnable.setReturnValue((Object)false);
            return;
        }
    
        
        Object[] objectArray = new Object[5];
        objectArray[4] = mouseButtonEvent.button();
        objectArray[3] = l2;
        objectArray[2] = mouseButtonEvent.y();
        objectArray[1] = mouseButtonEvent.x();
        objectArray[0] = (AbstractContainerScreen)this;
        if (ZkmStringPool.a("\u00fd", (Object)InventoryTweaks.x, (Object)objectArray, (long)-116524294138861949L, (long)l) != false) {
            callbackInfoReturnable.setReturnValue((Object)true);
        }
    
    }

    @Inject(method={"extractContents"}, at={@At(value="TAIL")})
    private void renderShulkerSidebar(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, float f, CallbackInfo callbackInfo) {
        long l = b ^ 0x1419649DBBABL;
        long l2 = l ^ 0x58D8D95979E2L;
        Object[] objectArray = new Object[5];
        objectArray[4] = l2;
        objectArray[3] = n2;
        objectArray[2] = n;
        objectArray[1] = guiGraphicsExtractor;
        objectArray[0] = (AbstractContainerScreen)this;
        ZkmStringPool.a("\u00fd", (Object)InventoryTweaks.x, (Object)objectArray, (long)1126736104890096145L, (long)l);
    }

    @Inject(method={"extractSlot(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/inventory/Slot;II)V"}, at={@At(value="RETURN")})
    private void renderSavedSlot(GuiGraphicsExtractor guiGraphicsExtractor, Slot slot, int n, int n2, CallbackInfo callbackInfo) {
        long l = b ^ 0x200211CE2C5BL;
        long l2 = l ^ 0x411952CCE7DAL;
        Object[] objectArray = new Object[3];
        objectArray[2] = l2;
        objectArray[1] = slot;
        objectArray[0] = guiGraphicsExtractor;
        ZkmStringPool.a("\u00fd", (Object)InvCleaner.x, (Object)objectArray, (long)-7441952428124348942L, (long)l);
    }

    @Inject(method={"mouseReleased"}, at={@At(value="HEAD")}, cancellable=true)
    private void mouseReleased$HEAD(MouseButtonEvent mouseButtonEvent, CallbackInfoReturnable callbackInfoReturnable) {
        long l = b ^ 0x63AFD29D4952L;
        long l2 = l ^ 0xD79898B8A16L;
        
        if (this.isSilent()) {
            callbackInfoReturnable.setReturnValue((Object)false);
            return;
        }
    
        
        Object[] objectArray = new Object[3];
        objectArray[2] = mouseButtonEvent.button();
        objectArray[1] = l2;
        objectArray[0] = (AbstractContainerScreen)this;
        if (ZkmStringPool.a("\u00fd", (Object)InventoryTweaks.x, (Object)objectArray, (long)-165348852490407876L, (long)l) != false) {
            callbackInfoReturnable.setReturnValue((Object)true);
        }
    
    }

    @Inject(method={"mouseDragged"}, at={@At(value="HEAD")}, cancellable=true)
    private void mouseDragged$HEAD(MouseButtonEvent mouseButtonEvent, double d, double d2, CallbackInfoReturnable callbackInfoReturnable) {
        if (this.isSilent()) {
            callbackInfoReturnable.setReturnValue((Object)false);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"keyPressed"}, at={@At(value="HEAD")}, cancellable=true)
    private void keyPressed$HEAD(KeyEvent keyEvent, CallbackInfoReturnable callbackInfoReturnable) {
        long l = b ^ 0x1C9F6E442C68L;
        
        if (!this.isSilent()) return;
    
        {
            if (keyEvent.key() == 256) return;
        }
        callbackInfoReturnable.setReturnValue((Object)false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"mouseDragged"}, at={@At(value="TAIL")}, cancellable=true)
    private void mouseDragged$TAIL(MouseButtonEvent mouseButtonEvent, double d, double d2, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        block19: {
            l = b ^ 0x191591908E22L;
            long l2 = l ^ 0x700581C4EE22L;
            
            if (this.isSilent()) {
                callbackInfoReturnable.setReturnValue((Object)false);
            }
        
            
            if (mouseButtonEvent.button() != 0) return;
        
            {
                if (this.doubleclick) return;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)InventoryTweaks.x, (Object)objectArray, (long)4321823620705851717L, (long)l) != false) break block19;
                return;
            }
        }
        Slot slot = this.getHoveredSlot(mouseButtonEvent.x(), mouseButtonEvent.y());
        
        if (slot == null) return;
    
        {
            if (!slot.hasItem()) return;
            if (!Minecraft.getInstance().hasShiftDown()) return;
        }
        this.slotClicked(slot, slot.index, mouseButtonEvent.button(), ContainerInput.QUICK_MOVE);
    }
}

