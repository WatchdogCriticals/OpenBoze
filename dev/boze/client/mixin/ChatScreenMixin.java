/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.ChatScreen
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent6;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.utils.state.LongState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ChatScreen.class})
public abstract class ChatScreenMixin {
    private static final long a = 31892568136371L;

    @Inject(method={"handleChatInput"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSendChatMessage(String string, boolean bl, CallbackInfo callbackInfo) {
        block7: {
            long l;
            long l2 = l = a ^ 0x7E7783730C82L;
            long l3 = l2 ^ 0x1634AC55C1F6L;
            long l4 = l2 ^ 0x7B65686F33CCL;
            try {
                block6: {
                    try {
                        if (!string.startsWith("--debug-mode")) break block6;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l4;
                        objectArray[0] = string;
                        LongState.a(objectArray);
                        callbackInfo.cancel();
                        break block7;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-3457124051489008914L, (long)l);
                    }
                }
                if (!string.startsWith((String)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-3396120536276886295L, (long)l)))) break block7;
                callbackInfo.cancel();
                try {
                    ((ClientComponent6)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-3389514791887000976L, (long)l))).b(new Object[]{string.substring(((String)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-3396120536276886295L, (long)l))).length())});
                }
                catch (Exception exception) {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = new Object[0];
                    objectArray[1] = l3;
                    objectArray[0] = exception.getMessage();
                    ChatImpl.h(objectArray);
                }
                Minecraft.getInstance().gui.hud.getChat().addRecentChat(string);
            }
            catch (Exception exception) {
                Bootstrap.a.error("Error while processing chat message: " + string, (Throwable)exception);
            }
        }
    }
}

