/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonPrimitive
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.screens.Overlay
 *  net.minecraft.client.gui.screens.Screen
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.google.gson.JsonPrimitive;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent34;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.systems.modules.movement.NoSlow;
import dev.boze.client.utils.state.LongState3;
import dev.boze.client.utils.state.ModuleState12;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Overlay;
import net.minecraft.client.gui.screens.Screen;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Gui.class})
public abstract class GuiMixin {
    @Shadow
    @Nullable
    private Screen screen;
    @Shadow
    @Nullable
    private Overlay overlay;
    private static final long a = 88599863008094L;

    @Inject(method={"setScreen"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSetScreen(Screen screen, CallbackInfo callbackInfo) {
        if (Bootstrap.d.post(ModuleState12.a(new Object[]{screen})).a(new Object[0])) {
            callbackInfo.cancel();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"setScreen"}, at={@At(value="TAIL")})
    private void onSetScreenTail(Screen screen, CallbackInfo callbackInfo) {
        long l;
        long l2;
        block10: {
            JsonPrimitive jsonPrimitive;
            String string;
            long l3 = l2 = a ^ 0x433FEB2A611CL;
            l = l3 ^ 0x2D8CD5D559C3L;
            long l4 = l3 ^ 0x76B426DD6B9FL;
            
            if (!LongState3.a(new Object[0])) break block10;
        
            {
                JsonPrimitive jsonPrimitive2;
                string = "screen";
                jsonPrimitive = jsonPrimitive2;
                jsonPrimitive2(screen == null ? "none" : screen.getClass().getSimpleName());
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l4;
            objectArray[1] = jsonPrimitive;
            objectArray[0] = string;
            LongState3.d(objectArray);
        }
        
        if (screen == null) return;
    
        {
            if (ZkmStringPool.a("\u00fd", (Object)NoSlow.x, (Object)new Object[0], (long)-225753314839833280L, (long)l2) == false) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)NoSlow.x, (Object)objectArray, (long)-44797024288684514L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tick"}, at={@At(value="FIELD", target="Lnet/minecraft/client/gui/Gui;overlay:Lnet/minecraft/client/gui/screens/Overlay;")})
    public void onHandleInputEventsGui(CallbackInfo callbackInfo) {
        long l;
        block8: {
            long l2 = a ^ 0x5146969FE2A6L;
            l = l2 ^ 0x503E77BEC372L;
            
            if (ClientComponent81.s) {
                return;
            }
        
            
            if (this.overlay != null) break block8;
        
            {
                if (this.screen == null) return;
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ClientComponent34.a.b(objectArray);
    }
}

