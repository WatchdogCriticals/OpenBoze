/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.components.ComponentRenderUtils
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ComponentRenderUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ComponentRenderUtils.class})
public class ChatMessagesMixin {
    private static final long a = 118855046243190L;

    @Inject(method={"stripColor"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onGetRenderedChatMessage(String string, CallbackInfoReturnable callbackInfoReturnable) {
        Object object;
        CallbackInfoReturnable callbackInfoReturnable2;
        block3: {
            long l;
            long l2;
            block2: {
                l2 = a ^ 0x447A7086C7D8L;
                l = l2 ^ 0x4404A117BAC1L;
                
                callbackInfoReturnable2 = callbackInfoReturnable;
                if (!((Boolean)Minecraft.getInstance().options.chatColors().get()).booleanValue()) break block2;
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = string;
                object = ZkmStringPool.a("r", (Object)objectArray, (long)7149186916757919319L, (long)l2);
                break block3;
            
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = string;
            object = ChatFormatting.stripFormatting((String)((Object)ZkmStringPool.a("r", (Object)objectArray, (long)7149186916757919319L, (long)l2)));
        }
        callbackInfoReturnable2.setReturnValue(object);
    }
}

