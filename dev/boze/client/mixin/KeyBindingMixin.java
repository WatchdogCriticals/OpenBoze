/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.utils.KeybindHelper;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={KeyMapping.class})
public abstract class KeyBindingMixin {
    @Shadow
    public int clickCount;
    @Unique
    private boolean prevState = true;

    @Inject(method={"isDown"}, at={@At(value="RETURN")}, cancellable=true)
    public void hookEventKeyBindingIsPressed(CallbackInfoReturnable callbackInfoReturnable) {
        boolean bl = (Boolean)callbackInfoReturnable.getReturnValue();
        Object[] objectArray = new Object[2];
        objectArray[1] = (boolean)((Boolean)callbackInfoReturnable.getReturnValue());
        objectArray[0] = (KeyMapping)this;
        KeybindHelper keybindHelper = KeybindHelper.a(objectArray);
        Bootstrap.d.post(keybindHelper);
        if (keybindHelper.b(new Object[0]) && !this.prevState && !((Boolean)callbackInfoReturnable.getReturnValue()).booleanValue() && keybindHelper.a(new Object[0])) {
            ++this.clickCount;
        }
        this.prevState = keybindHelper.a(new Object[0]);
        if (this.prevState != bl) {
            callbackInfoReturnable.setReturnValue((Object)this.prevState);
        }
    }
}

