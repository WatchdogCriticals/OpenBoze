/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.BossHealthOverlay
 *  net.minecraft.client.gui.components.LerpingBossEvent
 *  net.minecraft.network.chat.Component
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Constant
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyConstant
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper2;
import dev.boze.client.utils.data.ClientData3;
import dev.boze.client.utils.state.IntState;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={BossHealthOverlay.class})
public class BossBarHudMixin {
    private static final long a = 25647927781950L;

    @Inject(method={"extractRenderState"}, at={@At(value="HEAD")}, cancellable=true)
    private void render(CallbackInfo callbackInfo) {
        long l = a ^ 0x159317D74BDL;
        long l2 = l ^ 0x185AAC5906FCL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-7305050773320095965L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }

    @Redirect(method={"extractRenderState"}, at=@At(value="INVOKE", target="Ljava/util/Collection;iterator()Ljava/util/Iterator;"))
    public Iterator onIterate(Collection collection) {
        ClientData3 clientData3 = Bootstrap.d.post(ClientData3.a(new Object[]{collection.iterator()}));
        return clientData3.b;
    }

    @Redirect(method={"extractRenderState"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gui/components/LerpingBossEvent;getName()Lnet/minecraft/network/chat/Component;"))
    public Component onGetName(LerpingBossEvent lerpingBossEvent) {
        Object[] objectArray = new Object[2];
        objectArray[1] = lerpingBossEvent.getName();
        objectArray[0] = lerpingBossEvent;
        GuiHelper2 guiHelper2 = Bootstrap.d.post(GuiHelper2.a(objectArray));
        return guiHelper2.c;
    }

    @ModifyConstant(method={"extractRenderState"}, constant={@Constant(intValue=9, ordinal=1)})
    public int changeSpacing(int n) {
        IntState intState = Bootstrap.d.post(IntState.a(new Object[]{n}));
        return intState.b;
    }
}

