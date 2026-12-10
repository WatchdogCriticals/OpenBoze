/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.realmsclient.gui.screens.RealmsNotificationsScreen
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.CommonButtons
 *  net.minecraft.client.gui.components.PlainTextButton
 *  net.minecraft.client.gui.components.SplashRenderer
 *  net.minecraft.client.gui.components.SpriteIconButton
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.CreditsAndAttributionScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.TitleScreen
 *  net.minecraft.client.gui.screens.options.AccessibilityOptionsScreen
 *  net.minecraft.client.gui.screens.options.LanguageSelectScreen
 *  net.minecraft.client.gui.screens.options.OptionsScreen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.util.ARGB
 *  net.minecraft.util.Mth
 *  net.minecraft.util.Util
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.mojang.realmsclient.gui.screens.RealmsNotificationsScreen;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AltManagerMode;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.ScreenMixin;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.data.VersionInfo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CommonButtons;
import net.minecraft.client.gui.components.PlainTextButton;
import net.minecraft.client.gui.components.SplashRenderer;
import net.minecraft.client.gui.components.SpriteIconButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.CreditsAndAttributionScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.options.AccessibilityOptionsScreen;
import net.minecraft.client.gui.screens.options.LanguageSelectScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={TitleScreen.class})
public abstract class TitleScreenMixin
extends ScreenMixin {
    @Shadow
    private RealmsNotificationsScreen realmsNotificationsScreen;
    @Shadow
    private boolean fading;
    @Shadow
    private long fadeInStart;
    @Shadow
    @Final
    public static Component COPYRIGHT_TEXT;
    @Shadow
    @Nullable
    private SplashRenderer splash;
    private static int aTX;
    private static int aTY;
    private static final long a;
    private static final Map h;

    @Shadow
    public abstract boolean realmsNotificationsEnabled();

    @Shadow
    public abstract int createNormalMenuOptions(int var1, int var2);

    @Shadow
    public abstract int createDemoMenuOptions(int var1, int var2);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"init"}, at={@At(value="HEAD")}, cancellable=true)
    public void onInit(CallbackInfo callbackInfo) {
        long l;
        block15: {
            int n;
            int n2;
            int n3;
            block18: {
                block17: {
                    block16: {
                        l = a ^ 0x464DEE0E4C4L;
                        
                        if (!Options.x.D.a().booleanValue()) break block15;
                    
                        {
                            callbackInfo.cancel();
                            if (this.splash != null) break block16;
                        }
                        this.splash = this.minecraft.gui.splashManager().getSplash();
                    }
                    n3 = this.font.width((FormattedText)COPYRIGHT_TEXT);
                    n2 = this.width - n3 - 2;
                    n = this.height / 4 + 48;
                    
                    if (!this.minecraft.isDemo()) break block17;
                    this.createDemoMenuOptions(n, 24);
                    break block18;
                
                }
                this.createNormalMenuOptions(n, 24);
            }
            this.addRenderableWidget((GuiEventListener)Button.builder((Component)ZkmStringPool.a("r", (Object)"Boze", (long)-3240278222426635675L, (long)l), button -> {
                ClickGuiScreen.j.a = AltManagerMode.Normal;
                this.minecraft.gui.setScreen((Screen)ClickGuiScreen.j);
                ClickGuiScreen.j.k = false;
            }).pos(this.width / 2 - 100, this.height / 4 + 48 + 72).size(200, 20).build());
            SpriteIconButton spriteIconButton = (SpriteIconButton)this.addRenderableWidget((GuiEventListener)CommonButtons.language((int)20, button -> this.minecraft.gui.setScreen((Screen)new LanguageSelectScreen((Screen)((TitleScreen)this), this.minecraft.options, this.minecraft.getLanguageManager())), (boolean)true));
            spriteIconButton.setPosition(this.width / 2 - 124, n + 72 + 12 + 24);
            this.addRenderableWidget((GuiEventListener)Button.builder((Component)ZkmStringPool.a("r", (Object)"menu.options", (long)-3229955418898964184L, (long)l), button -> this.minecraft.gui.setScreen((Screen)new OptionsScreen((Screen)((TitleScreen)this), this.minecraft.options, false))).bounds(this.width / 2 - 100, n + 72 + 12 + 24, 98, 20).build());
            this.addRenderableWidget((GuiEventListener)Button.builder((Component)ZkmStringPool.a("r", (Object)"menu.quit", (long)-3229955418898964184L, (long)l), button -> this.minecraft.stop()).bounds(this.width / 2 + 2, n + 72 + 12 + 24, 98, 20).build());
            SpriteIconButton spriteIconButton2 = (SpriteIconButton)this.addRenderableWidget((GuiEventListener)CommonButtons.accessibility((int)20, button -> this.minecraft.gui.setScreen((Screen)new AccessibilityOptionsScreen((Screen)((TitleScreen)this), this.minecraft.options)), (boolean)true));
            
            spriteIconButton2.setPosition(this.width / 2 + 104, n + 72 + 12 + 24);
            this.addRenderableWidget((GuiEventListener)new PlainTextButton(n2, this.height - 10, n3, 10, COPYRIGHT_TEXT, button -> this.minecraft.gui.setScreen((Screen)new CreditsAndAttributionScreen((Screen)((TitleScreen)this))), this.font));
            if (this.realmsNotificationsScreen == null) {
                this.realmsNotificationsScreen = new RealmsNotificationsScreen();
            }
        
            
            if (this.realmsNotificationsEnabled()) {
                this.realmsNotificationsScreen.init(this.width, this.height);
            }
        
        }
        
        aTX = this.width / 2;
        aTY = this.height / 4 + 186;
        if (System.getenv("BOZE_SMOKETEST") == null) return;
        Bootstrap.a.info("BOZE_SMOKETEST_TITLE_SCREEN");
        return;
    
    }

    @Override
    @Inject(method={"extractRenderState"}, at={@At(value="TAIL")})
    public void onRender(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, float f, CallbackInfo callbackInfo) {
        long l = a ^ 0x557A25C7CC44L;
        if (Options.x.D.a().booleanValue()) {
            float f2 = 1.0f;
            if (this.fading) {
                float f3 = (float)(Util.getMillis() - this.fadeInStart) / 2000.0f;
                f3 = Mth.clamp((float)f3, (float)0.0f, (float)1.0f);
                f2 = Mth.clampedMap((float)f3, (float)0.5f, (float)1.0f, (float)0.0f, (float)1.0f);
            }
            int n3 = ARGB.white((float)f2);
            
            guiGraphicsExtractor.text(this.minecraft.font, (Component)ZkmStringPool.a("r", (Object)("Boze " + VersionInfo.a), (long)-321891919771424027L, (long)l), 2, this.height - 20, n3, true);
            if (!Bootstrap.b.isEmpty()) {
                guiGraphicsExtractor.text(this.minecraft.font, (Component)ZkmStringPool.a("r", (Object)("Build " + Bootstrap.b), (long)-321891919771424027L, (long)l), 2, this.height - 30, n3, true);
            }
        
            if (this.minecraft.getUser() != null) {
                CallSite callSite = ZkmStringPool.a("r", (Object)("Logged in as " + this.minecraft.getUser().getName()), (long)-321891919771424027L, (long)l);
                guiGraphicsExtractor.text(this.minecraft.font, (Component)callSite, this.width - 2 - this.font.width((FormattedText)callSite), this.height - 20, n3, true);
            }
            
            if (!GETFileHelper.k) {
                guiGraphicsExtractor.centeredText(this.minecraft.font, (Component)ZkmStringPool.a("r", (Object)"Please link your Discord at boze.dev/settings", (long)-321891919771424027L, (long)l), aTX, aTY, ARGB.color((float)f2, (int)-65536));
            }
        
        }
    }

    static {
        a = 85988442649378L;
        h = new HashMap(13);
    }
}

