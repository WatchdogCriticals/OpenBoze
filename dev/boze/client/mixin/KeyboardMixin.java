/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyboardHandler
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.ChatScreen
 *  net.minecraft.client.input.CharacterEvent
 *  net.minecraft.client.input.KeyEvent
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.utils.state.BooleanState6;
import dev.boze.client.utils.state.KeyRepeatState;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={KeyboardHandler.class})
public abstract class KeyboardMixin {
    private static final long a = 91570114450360L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"keyPress"}, at={@At(value="HEAD")}, cancellable=true)
    public void onKey(long l, int n, KeyEvent keyEvent, CallbackInfo callbackInfo) {
        boolean bl;
        int n2;
        long l2;
        long l3 = l2 = a ^ 0x193556534B43L;
        long l4 = l3 ^ 0x23CC06FCF216L;
        long l5 = l3 ^ 0x2476A93292FDL;
        
        if (keyEvent.key() == -1) return;
    
        {
            n2 = keyEvent.key();
            bl = n != 0;
        }
        
        Object[] objectArray = new Object[3];
        objectArray[2] = bl;
        objectArray[1] = n2;
        objectArray[0] = l5;
        ClientComponent112.a(objectArray);
        if (BooleanState6.a) return;
    
        {
            if (Minecraft.getInstance().gui.screen() instanceof ClickGuiScreen) return;
            if (Minecraft.getInstance().gui.screen() instanceof ChatScreen) return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = n;
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = PressRepeatMode.a(objectArray);
        objectArray2[2] = keyEvent;
        objectArray2[1] = keyEvent.modifiers();
        objectArray2[0] = keyEvent.key();
        if (!Bootstrap.d.post(KeyRepeatState.a(objectArray2)).a(new Object[0])) return;
        callbackInfo.cancel();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"charTyped"}, at={@At(value="HEAD")}, cancellable=true)
    private void onChar(long l, CharacterEvent characterEvent, CallbackInfo callbackInfo) {
        long l2 = a ^ 0x453E41FBE7E4L;
        long l3 = l2 ^ 0x2922E412523DL;
        
        if (Minecraft.getInstance().gui.screen() == null) return;
    
        {
            if (!(Minecraft.getInstance().gui.screen() instanceof ClickGuiScreen)) return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l3;
        objectArray[0] = (int)((char)characterEvent.codepoint());
        ClickGuiScreen.j.k(objectArray);
        callbackInfo.cancel();
    }
}

