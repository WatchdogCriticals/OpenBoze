/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.loader.impl.FabricLoaderImpl
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.Button$Builder
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen
 *  net.minecraft.network.chat.Component
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AltManagerMode;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.ScreenMixin;
import dev.boze.client.systems.modules.client.Options;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.loader.impl.FabricLoaderImpl;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={JoinMultiplayerScreen.class})
public abstract class MultiplayerScreenMixin
extends ScreenMixin {
    @Unique
    private Button accountsButton;
    private static final long a = 10122209602707L;
    private static final Map h = new HashMap(13);

    @Inject(method={"init"}, at={@At(value="TAIL")})
    public void onInit(CallbackInfo callbackInfo) {
        long l = a ^ 0x65057BDD733CL;
        if (Options.x.E.a().booleanValue()) {
            int n;
            int n2;
            Button.Builder builder;
            boolean bl = FabricLoaderImpl.INSTANCE.isModLoaded("viafabricplus");
            
            MultiplayerScreenMixin multiplayerScreenMixin = this;
            builder = new Button.Builder((Component)ZkmStringPool.a("r", (Object)"Accounts", (long)6575570457516247596L, (long)l), button -> {
                ClickGuiScreen.j.a = AltManagerMode.AltManager;
                if (ClickGuiScreen.j.k) {
                    ClickGuiScreen.j.k = false;
                }
                this.minecraft.gui.setScreen((Screen)ClickGuiScreen.j);
            });
            n2 = this.width;
            n = bl ? 212 : 106;
        
            multiplayerScreenMixin.accountsButton = builder.pos(n2 - n, 6).size(100, 20).build();
            this.addRenderableWidget((GuiEventListener)this.accountsButton);
        }
    }

    @Inject(method={"repositionElements"}, at={@At(value="TAIL")})
    private void refreshWidgetPositions$TAIL(CallbackInfo callbackInfo) {
        int n;
        int n2;
        Button button;
        long l = a ^ 0x76D51A7561BL;
        
        if (this.accountsButton == null) {
            return;
        }
    
        boolean bl = FabricLoaderImpl.INSTANCE.isModLoaded("viafabricplus");
        
        button = this.accountsButton;
        n2 = this.width;
        n = bl ? 212 : 106;
    
        button.setPosition(n2 - n, 6);
    }
}

