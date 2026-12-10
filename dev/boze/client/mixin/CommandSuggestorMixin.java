/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.ParseResults
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.context.SuggestionContext
 *  com.mojang.brigadier.tree.LiteralCommandNode
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.components.CommandSuggestions
 *  net.minecraft.client.gui.components.CommandSuggestions$SuggestionsList
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.network.chat.Style
 *  net.minecraft.util.FormattedCharSequence
 *  net.minecraft.util.Mth
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.context.SuggestionContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent6;
import dev.boze.client.systems.modules.client.IRC;
import dev.boze.client.utils.AddCommandHelper;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={CommandSuggestions.class})
public abstract class CommandSuggestorMixin {
    @Shadow
    private ParseResults currentParse;
    @Shadow
    @Final
    public EditBox input;
    @Shadow
    @Final
    public Minecraft minecraft;
    @Shadow
    public boolean keepSuggestions;
    @Shadow
    private CompletableFuture pendingSuggestions;
    @Shadow
    private CommandSuggestions.SuggestionsList suggestions;
    @Shadow
    @Final
    private Font font;
    @Shadow
    @Final
    private List commandUsage;
    @Shadow
    private int commandUsagePosition;
    @Shadow
    private int commandUsageWidth;
    private static final long a = 28690388326456L;

    @Shadow
    public abstract void showSuggestions(boolean var1);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"updateCommandInfo"}, at={@At(value="INVOKE", target="Lcom/mojang/brigadier/StringReader;canRead()Z", remap=false)}, cancellable=true)
    public void onRefresh(CallbackInfo callbackInfo, @Local(name={"reader"}) StringReader stringReader) {
        long l;
        block18: {
            block16: {
                block17: {
                    l = a ^ 0x5D7800293E1L;
                    String string = IRC.x.y.b(new Object[0]) + "/";
                    
                    if (!stringReader.canRead(string.length())) break block16;
                
                    {
                        if (!stringReader.getString().startsWith(string, stringReader.getCursor())) break block16;
                        stringReader.setCursor(stringReader.getCursor() + string.length());
                        if (this.minecraft.player != null) break block17;
                        return;
                    }
                }
                this.suggestFrom(AddCommandHelper.a, stringReader);
                callbackInfo.cancel();
                return;
            }
            CallSite callSite = ZkmStringPool.a("r", (Object)new Object[0], (long)952215432552071425L, (long)l);
            int n = ((String)((Object)callSite)).length();
            
            if (!stringReader.canRead(n)) return;
        
            {
                if (!stringReader.getString().startsWith((String)((Object)callSite), stringReader.getCursor())) return;
                stringReader.setCursor(stringReader.getCursor() + n);
                if (this.minecraft.player != null) break block18;
                return;
            }
        }
        this.suggestFrom(((ClientComponent6)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)945328180695365528L, (long)l))).a(new Object[0]), stringReader);
        callbackInfo.cancel();
    }

    /*
     * Unable to fully structure code
     */
    @Unique
    private void suggestFrom(CommandDispatcher var1_1, StringReader var2_2) {
        block13: {
            block14: {
                var3_3 = CommandSuggestorMixin.a ^ 75111407418253L;
                try {
                    if (this.currentParse == null) {
                        this.currentParse = var1_1.parse(var2_2, (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)7309970563873644532L, (long)var3_3).a(new Object[0]));
                    }
                }
                catch (Throwable v0) {
                    throw ZkmStringPool.a("r", (Object)v0, (long)7478363976038146580L, (long)var3_3);
                }
                var5_4 = this.input.getCursorPosition();
                if (var5_4 < 1) break block13;
                {
                    catch (Throwable v1) {
                        throw ZkmStringPool.a("r", (Object)v1, (long)7478363976038146580L, (long)var3_3);
                    }
                }
                if (this.suggestions != null) {
                    break block14;
                }
                ** GOTO lbl25
            }
            try {
                try {
                    block15: {
                        if (this.keepSuggestions) break block13;
                        break block15;
                        catch (Throwable v2) {
                            throw ZkmStringPool.a("r", (Object)v2, (long)7478363976038146580L, (long)var3_3);
                        }
                    }
                    this.pendingSuggestions = var1_1.getCompletionSuggestions(this.currentParse, var5_4);
                    var8_6 = var5_4;
                    var7_7 = var1_1;
                    var6_8 = this;
                    this.pendingSuggestions.thenRun((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$suggestFrom$0(com.mojang.brigadier.CommandDispatcher int ), ()V)((CommandSuggestorMixin)var6_8, (CommandDispatcher)var7_7, (int)var8_6));
                }
                catch (Throwable v3) {
                    throw ZkmStringPool.a("r", (Object)v3, (long)7478363976038146580L, (long)var3_3);
                }
            }
            catch (Throwable var5_5) {
                Bootstrap.a.warn("[Boze] [IRC] Suggestion generation failed: {}", (Object)var5_5.toString());
            }
        }
    }

    @Unique
    private void bozeUpdateUsageHint(CommandDispatcher commandDispatcher, int n) {
        block9: {
            long l = a ^ 0x2F156ED77542L;
            try {
                block8: {
                    SuggestionContext suggestionContext = this.currentParse.getContext().findSuggestionContext(n);
                    Map map = commandDispatcher.getSmartUsage(suggestionContext.parent, (Object)((ClientComponent6)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-1459922493483085509L, (long)l))).a(new Object[0]));
                    this.commandUsage.clear();
                    for (Map.Entry object : map.entrySet()) {
                        try {
                            if (object.getKey() instanceof LiteralCommandNode) continue;
                            this.commandUsage.add(FormattedCharSequence.forward((String)((String)object.getValue()), (Style)CommandSuggestions.USAGE_FORMAT));
                        }
                        catch (Throwable throwable) {
                            throw ZkmStringPool.a("r", (Object)throwable, (long)-1655328845948883749L, (long)l);
                        }
                    }
                    int n2 = 0;
                    for (FormattedCharSequence formattedCharSequence : this.commandUsage) {
                        n2 = Math.max(n2, this.font.width(formattedCharSequence));
                    }
                    try {
                        this.commandUsageWidth = n2;
                        if (this.commandUsage.isEmpty()) break block8;
                        this.commandUsagePosition = Mth.clamp((int)this.input.getScreenX(suggestionContext.startPos), (int)0, (int)(this.input.getScreenX(0) + this.input.getInnerWidth() - this.commandUsageWidth));
                        break block9;
                    }
                    catch (Throwable throwable) {
                        throw ZkmStringPool.a("r", (Object)throwable, (long)-1655328845948883749L, (long)l);
                    }
                }
                this.commandUsagePosition = 0;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private /* synthetic */ void lambda$suggestFrom$0(CommandDispatcher commandDispatcher, int n) {
        if (this.pendingSuggestions.isDone()) {
            this.bozeUpdateUsageHint(commandDispatcher, n);
            this.showSuggestions(false);
        }
    }
}

