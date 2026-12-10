/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.Button$Builder
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.layouts.LayoutElement
 *  net.minecraft.client.gui.layouts.LinearLayout
 *  net.minecraft.client.gui.screens.DisconnectedScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.Component
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AltManagerMode;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.ScreenMixin;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.misc.AutoReconnect;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={DisconnectedScreen.class})
public abstract class DisconnectedScreenMixin
extends ScreenMixin {
    @Shadow
    @Final
    private LinearLayout layout;
    private static final long a = 34923895451626L;
    private static final Map h = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"init"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/layouts/LinearLayout;arrangeElements()V", shift=At.Shift.BEFORE)})
    private void onInitPre(CallbackInfo callbackInfo) {
        long l;
        block10: {
            l = a ^ 0x79ED38E20DF3L;
            long l2 = l ^ 0x7B3B380B81ABL;
            
            if (ZkmStringPool.a("\u00fd", (Object)AutoReconnect.x, (Object)new Object[0], (long)-1979750902160962277L, (long)l) == false) break block10;
        
            {
                Button.Builder builder;
                if (((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-1798017672421772694L, (long)l))).e.a == null) break block10;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                AutoReconnect.z = (Button)this.layout.addChild((LayoutElement)new Button.Builder((Component)ZkmStringPool.a("r", (Object)ZkmStringPool.a("r", (Object)objectArray, (long)-1822924428827948247L, (long)l), (long)-1803950715267926118L, (long)l), button -> {
                    long l = a ^ 0x6BE7469D5D77L;
                    long l2 = l ^ 0x629B3A993701L;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    ZkmStringPool.a("r", (Object)objectArray, (long)-5246844023167725341L, (long)l);
                }).build());
                builder((Component)ZkmStringPool.a("r", (Object)((ZkmStringPool.a("\u00fd", (Object)AutoReconnect.x, (Object)new Object[0], (long)-1979750902160962277L, (long)l) != false ? "Disable " : "Enable ") + "AutoReconnect"), (long)-1803950715267926118L, (long)l), button -> {
                    boolean bl;
                    AutoReconnect autoReconnect;
                    long l;
                    long l2 = l = a ^ 0x123F1A34182L;
                    long l3 = l2 ^ 0x12F1B0C8AC42L;
                    long l4 = l2 ^ 0x3F5F14ACDDAL;
                    
                    autoReconnect = AutoReconnect.x;
                    bl = ZkmStringPool.a("\u00fd", (Object)AutoReconnect.x, (Object)new Object[0], (long)-6271267128709578390L, (long)l) == false;
                
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l3;
                    objectArray[0] = bl;
                    ZkmStringPool.a("\u00fd", (Object)autoReconnect, (Object)objectArray, (long)-6060091558199518846L, (long)l);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    AutoReconnect.z.setMessage((Component)ZkmStringPool.a("r", (Object)ZkmStringPool.a("r", (Object)objectArray2, (long)-6142114750779799720L, (long)l), (long)-6159115941215601685L, (long)l));
                    AutoReconnect.A = AutoReconnect.x.y.a(new Object[0]);
                });
                this.layout.addChild((LayoutElement)builder.build());
            }
        }
        
        if (Options.x.E.a() == false) return;
        this.addRenderableWidget((GuiEventListener)new Button.Builder((Component)ZkmStringPool.a("r", (Object)"Accounts", (long)-1803950715267926118L, (long)l), button -> {
            ClickGuiScreen.j.a = AltManagerMode.AltManager;
            ClickGuiScreen.j.p = (Screen)this;
            this.minecraft.gui.setScreen((Screen)ClickGuiScreen.j);
        }).pos(this.width - 106, 6).size(100, 20).build());
        return;
    
    }
}

