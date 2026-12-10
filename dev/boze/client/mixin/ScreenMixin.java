/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.DisconnectedScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.network.chat.Component
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.systems.modules.client.IRC;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.misc.AutoReconnect;
import dev.boze.client.utils.IRCCryptoHelper;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Screen.class})
public abstract class ScreenMixin {
    @Shadow
    @Nullable
    public Minecraft minecraft;
    @Shadow
    public int width;
    @Shadow
    public Font font;
    @Shadow
    public int height;
    private static final long c = 4531271248280L;
    private static final Map f = new HashMap(13);

    @Shadow
    public abstract GuiEventListener addRenderableWidget(GuiEventListener var1);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tick"}, at={@At(value="HEAD")})
    private void onTick(CallbackInfo callbackInfo) {
        long l;
        long l3;
        long l2;
        block13: {
            long l4 = l2 = c ^ 0x6745602003A0L;
            l3 = l4 ^ 0x75E54295AFA4L;
            l = l4 ^ 0x7E4F3E78498AL;
            
            if (!(this instanceof DisconnectedScreen)) return;
        
            {
                if (ZkmStringPool.a("\u00fd", (Object)AutoReconnect.x, (Object)new Object[0], (long)3217688339513345338L, (long)l2) == false) return;
                if (((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)3399422771776666187L, (long)l2))).e.a != null) break block13;
                return;
            }
        }
        
        if (AutoReconnect.A <= 0.0) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            ZkmStringPool.a("r", (Object)objectArray, (long)3425656391589185606L, (long)l2);
            return;
        }
    
        
        AutoReconnect.A -= 0.05;
        if (AutoReconnect.z == null) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        AutoReconnect.z.setMessage((Component)ZkmStringPool.a("r", (Object)ZkmStringPool.a("r", (Object)objectArray, (long)3355936639685214984L, (long)l2), (long)3374903756383027131L, (long)l2));
        return;
    
    }

    @Inject(method={"extractBackground"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderBackground(CallbackInfo callbackInfo) {
        long l = c ^ 0x3C682F514541L;
        long l2 = l ^ 0x612FEECBC1AEL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)7566821209335838943L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"extractRenderStateWithTooltipAndSubtitles"}, at={@At(value="HEAD")}, cancellable=true)
    private void onExtractRenderStateWithTooltip(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, float f, CallbackInfo callbackInfo) {
        block5: {
            block6: {
                long l = c ^ 0x34B0A5A59870L;
                long l2 = l ^ 0x4DCE432434CBL;
                
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = this;
                if (!ClientComponent81.a(objectArray)) break block5;
            
                {
                    if (this.minecraft == null) break block6;
                }
                this.minecraft.gui.hud.extractDeferredSubtitles();
            }
            callbackInfo.cancel();
        }
    }

    @Inject(method={"removed"}, at={@At(value="HEAD")})
    private void onRemoved(CallbackInfo callbackInfo) {
        long l = c ^ 0x1DBB48AC8E08L;
        long l2 = l ^ 0x64C5AE2D22B3L;
        
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = this;
        if (ClientComponent81.a(objectArray)) {
            ClientComponent81.r = null;
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"clickCommandAction"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onClickCommandAction(LocalPlayer localPlayer, String string, Screen screen, CallbackInfo callbackInfo) {
        long l = c ^ 0x2189DCE5C50DL;
        long l2 = l ^ 0x4853A0666E7DL;
        String string2 = IRC.x.y.b(new Object[0]) + "/";
        
        if (string == null) return;
    
        {
            if (!string.startsWith(string2)) return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = string.substring(string2.length());
        objectArray[0] = l2;
        IRCCryptoHelper.a.g(objectArray);
        callbackInfo.cancel();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"extractRenderState"}, at={@At(value="TAIL")})
    public void onRender(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, float f, CallbackInfo callbackInfo) {
        long l = c ^ 0x1F519F83D6FEL;
        
        if (Options.x.E.a() == false) return;
    
        {
            if (!(this instanceof JoinMultiplayerScreen)) return;
        }
        guiGraphicsExtractor.text(this.minecraft.font, (Component)ZkmStringPool.a("r", (Object)("Logged in as " + this.minecraft.getUser().getName()), (long)-311674480318821976L, (long)l), 6, 11, -1, true);
    }
}

