/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.MouseHandler
 *  net.minecraft.client.gui.screens.ChatScreen
 *  net.minecraft.client.input.MouseButtonInfo
 *  net.minecraft.client.player.LocalPlayer
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.render.FreeLook;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState2;
import dev.boze.client.utils.state.ModuleState4;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={MouseHandler.class})
public class MouseMixin {
    @Shadow
    private double accumulatedDX;
    @Shadow
    private double accumulatedDY;
    @Shadow
    @Final
    private Minecraft minecraft;
    private static final long a = 25654944566357L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Inject(method={"onButton"}, at={@At(value="HEAD")}, cancellable=true)
    private void onMouseButton(long l, MouseButtonInfo mouseButtonInfo, int n, CallbackInfo callbackInfo) {
        long l2;
        long l3;
        block9: {
            boolean bl;
            int n2;
            long l4 = l3 = a ^ 0x204881FA72A6L;
            long l5 = l4 ^ 0x3C1F3879C5B6L;
            l2 = l4 ^ 0x5EACC4AA941EL;
            
            n2 = mouseButtonInfo.button();
            bl = n != 0;
        
            
            Object[] objectArray = new Object[3];
            objectArray[2] = bl;
            objectArray[1] = n2;
            objectArray[0] = l5;
            ClientComponent112.b(objectArray);
            if (Minecraft.getInstance().gui.screen() instanceof ClickGuiScreen) return;
        
            if (!(Minecraft.getInstance().gui.screen() instanceof ChatScreen)) break block9;
            return;
        }
        
        Object[] objectArray = new Object[2];
        objectArray[1] = n;
        objectArray[0] = l2;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = PressRepeatMode.a(objectArray);
        objectArray2[1] = mouseButtonInfo;
        objectArray2[0] = mouseButtonInfo.button();
        if (!Bootstrap.d.post(ModuleState.a(objectArray2)).a(new Object[0])) return;
        callbackInfo.cancel();
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Redirect(method={"turnPlayer"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;turn(DD)V"))
    private void updateMouseChangeLookDirection(LocalPlayer localPlayer, double d, double d2) {
        long l;
        long l2;
        long l3;
        block17: {
            long l4;
            long l5;
            block16: {
                long l6 = l3 = a ^ 0x37DC7072A103L;
                l5 = l6 ^ 0x65ACF12B3044L;
                l4 = l6 ^ 0x17FA42876B28L;
                long l7 = l6 ^ 0x37B283F5B931L;
                l2 = l6 ^ 0x5057DB9993B4L;
                l = l6 ^ 0x7ECCB91C8081L;
                
                if (ZkmStringPool.a("\u00fd", (Object)FreeLook.x, (Object)new Object[0], (long)3155270358618407508L, (long)l3) != false) {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = d2 * 0.15;
                    objectArray[0] = d * 0.15;
                    ZkmStringPool.a("\u00fd", (Object)FreeLook.x, (Object)objectArray, (long)3006587963216930743L, (long)l3);
                    return;
                }
            
                
                if (GhostRotations.x.O == null) break block16;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l7;
                    if (!GhostRotations.x.a(objectArray)) return;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = d2 * 0.15;
                objectArray[0] = d * 0.15;
                GhostRotations.x.e(objectArray);
                return;
            }
            
            if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)3155270358618407508L, (long)l3) == false) break block17;
        
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)objectArray, (long)2944185353753608518L, (long)l3) == false) break block17;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = d2 * 0.15;
            objectArray[1] = l4;
            objectArray[0] = d * 0.15;
            ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)objectArray, (long)3154496732535080267L, (long)l3);
            return;
        }
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)2895926334473249591L, (long)l3) != false) {
            localPlayer.turn(0.0, d2);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = d * 0.15;
            objectArray2[0] = l;
            ZkmStringPool.a("r", (Object)objectArray2, (long)3006386893509758855L, (long)l3);
            return;
        }
    
        Object[] objectArray = new Object[2];
        objectArray[1] = d2;
        objectArray[0] = d;
        ModuleState4 moduleState4 = ModuleState4.a(objectArray);
        Bootstrap.d.post(moduleState4);
        d = moduleState4.d;
        d2 = moduleState4.e;
        localPlayer.turn(d, d2);
    }

    @Inject(method={"onScroll"}, at={@At(value="HEAD")}, cancellable=true)
    private void onMouseScroll(long l, double d, double d2, CallbackInfo callbackInfo) {
        Object[] objectArray = new Object[1];
        objectArray[0] = d2;
        if (Bootstrap.d.post(ModuleState2.a(objectArray)).a(new Object[0])) {
            callbackInfo.cancel();
        }
    }
}

