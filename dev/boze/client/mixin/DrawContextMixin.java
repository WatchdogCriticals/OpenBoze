/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReceiver
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.resources.Identifier
 *  net.minecraft.world.item.ItemStack
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReceiver;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent75;
import dev.boze.client.gui.components.ClientTooltipComponentImpl2;
import dev.boze.client.systems.modules.render.Tooltips;
import dev.boze.client.utils.access.ClientAccessor21;
import dev.boze.client.utils.state.IntState5;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={GuiGraphicsExtractor.class})
public abstract class DrawContextMixin {
    private static final long a = 60323827417078L;
    private static final Map d = new HashMap(13);

    @Inject(method={"setTooltipForNextFrame(Lnet/minecraft/client/gui/Font;Ljava/util/List;Ljava/util/Optional;IILnet/minecraft/resources/Identifier;)V"}, at={@At(value="INVOKE", target="Ljava/util/Optional;ifPresent(Ljava/util/function/Consumer;)V", shift=At.Shift.BEFORE)})
    private void drawTooltip$getComponent(Font font, List list, Optional optional, int n, int n2, @Nullable Identifier identifier, CallbackInfo callbackInfo, @Local(name={"components"}) List list2) {
        Object object;
        long l = a ^ 0x7F0FCFD14122L;
        if (optional.isPresent() && (object = optional.get()) instanceof ClientAccessor21) {
            ClientAccessor21 clientAccessor21 = (ClientAccessor21)object;
            list2.add(ZkmStringPool.a("\u00fd", (Object)clientAccessor21, (Object)new Object[0], (long)-4930867740985845463L, (long)l));
            if (clientAccessor21 instanceof ClientTooltipComponentImpl2) {
                object = (ClientTooltipComponentImpl2)clientAccessor21;
                Tooltips.z = ((ClientTooltipComponentImpl2)object).b;
            }
        }
    }

    @ModifyReceiver(method={"setTooltipForNextFrame(Lnet/minecraft/client/gui/Font;Ljava/util/List;Ljava/util/Optional;IILnet/minecraft/resources/Identifier;)V"}, at={@At(value="INVOKE", target="Ljava/util/Optional;ifPresent(Ljava/util/function/Consumer;)V")})
    private Optional drawTooltip$modifyIsPresent(Optional optional, Consumer consumer) {
        if (optional.isPresent() && optional.get() instanceof ClientAccessor21) {
            return Optional.empty();
        }
        return optional;
    }

    @Inject(method={"itemBar"}, at={@At(value="HEAD")}, cancellable=true)
    private void drawItemBar$HEAD(ItemStack itemStack, int n, int n2, CallbackInfo callbackInfo) {
        if (ClientComponent75.a) {
            callbackInfo.cancel();
        }
    }

    @WrapOperation(method={"tooltip"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/inventory/tooltip/TooltipRenderUtil;extractTooltipBackground(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIILnet/minecraft/resources/Identifier;)V")})
    private void drawTooltipImmediately$renderBackground(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, int n3, int n4, @Nullable Identifier identifier, Operation operation) {
        long l;
        long l2 = l = a ^ 0x3CF4D307F65CL;
        long l3 = l2 ^ 0xCF431B72929L;
        long l4 = l2 ^ 0x6CD00FC8BDBDL;
        long l5 = l2 ^ 0x4186FFD89D46L;
        long l6 = l2 ^ 0x5E3A839D529BL;
        operation.call(new Object[]{guiGraphicsExtractor, n, n2, n3, n4, identifier});
        int n5 = Tooltips.z;
        Tooltips.z = -1;
        if (n5 != -1) {
            Object[] objectArray = new Object[2];
            objectArray[1] = n5;
            objectArray[0] = l5;
            int n6 = IntState5.b(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l6;
            objectArray2[0] = n5;
            int n7 = IntState5.c(objectArray2);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l3;
            objectArray3[0] = n5;
            int n8 = IntState5.d(objectArray3);
            Object[] objectArray4 = new Object[5];
            objectArray4[4] = l4;
            objectArray4[3] = 180;
            objectArray4[2] = n8;
            objectArray4[1] = n7;
            objectArray4[0] = n6;
            int n9 = IntState5.e(objectArray4);
            guiGraphicsExtractor.fill(n - 3, n2 - 3, n + n3 + 3, n2 + n4 + 3, n9);
        }
    }
}

