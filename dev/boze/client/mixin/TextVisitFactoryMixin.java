/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Style
 *  net.minecraft.util.FormattedCharSink
 *  net.minecraft.util.StringDecomposer
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSink;
import net.minecraft.util.StringDecomposer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={StringDecomposer.class})
public abstract class TextVisitFactoryMixin {
    @Unique
    private static boolean boze$inVisitFormatted;
    @Unique
    private static boolean boze$inVisitForwards;
    @Unique
    private static boolean boze$inVisitBackwards;
    private static final long a;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Inject(method={"iterateFormatted(Ljava/lang/String;ILnet/minecraft/network/chat/Style;Lnet/minecraft/network/chat/Style;Lnet/minecraft/util/FormattedCharSink;)Z"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onVisitFormatted(String string, int n, Style style, Style style2, FormattedCharSink formattedCharSink, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x63440D08537BL;
        long l2 = l ^ 0x6EBFDEB816F3L;
        if (!boze$inVisitFormatted) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = string;
            CallSite callSite = ZkmStringPool.a("r", (Object)objectArray, (long)-3529369498084279707L, (long)l);
            if (callSite != string) {
                boze$inVisitFormatted = true;
                try {
                    callbackInfoReturnable.setReturnValue((Object)StringDecomposer.iterateFormatted((String)((Object)callSite), (int)n, (Style)style, (Style)style2, (FormattedCharSink)formattedCharSink));
                }
                finally {
                    boze$inVisitFormatted = false;
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Inject(method={"iterate"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onVisitForwards(String string, Style style, FormattedCharSink formattedCharSink, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x2374566FEB3FL;
        long l2 = l ^ 0x2E8F85DFAEB7L;
        if (!boze$inVisitForwards) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = string;
            CallSite callSite = ZkmStringPool.a("r", (Object)objectArray, (long)8593265099877237281L, (long)l);
            if (callSite != string) {
                boze$inVisitForwards = true;
                try {
                    callbackInfoReturnable.setReturnValue((Object)StringDecomposer.iterate((String)((Object)callSite), (Style)style, (FormattedCharSink)TextVisitFactoryMixin.boze$clampIndex(formattedCharSink, string.length())));
                }
                finally {
                    boze$inVisitForwards = false;
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Inject(method={"iterateBackwards"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onVisitBackwards(String string, Style style, FormattedCharSink formattedCharSink, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x402D3CE88BA3L;
        long l2 = l ^ 0x4DD6EF58CE2BL;
        if (!boze$inVisitBackwards) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = string;
            CallSite callSite = ZkmStringPool.a("r", (Object)objectArray, (long)1719541959098802877L, (long)l);
            if (callSite != string) {
                boze$inVisitBackwards = true;
                try {
                    callbackInfoReturnable.setReturnValue((Object)StringDecomposer.iterateBackwards((String)((Object)callSite), (Style)style, (FormattedCharSink)TextVisitFactoryMixin.boze$clampIndex(formattedCharSink, string.length())));
                }
                finally {
                    boze$inVisitBackwards = false;
                }
            }
        }
    }

    @Unique
    private static FormattedCharSink boze$clampIndex(FormattedCharSink formattedCharSink, int n) {
        FormattedCharSink formattedCharSink2 = formattedCharSink;
        int n4 = n;
        return (n2, style, n3) -> {
            int n4 = Math.max(0, n4 - Character.charCount(n3));
            return formattedCharSink2.accept(Math.min(n2, n4), style, n3);
        };
    }

    static {
        a = 107323094637543L;
        boze$inVisitFormatted = false;
        boze$inVisitForwards = false;
        boze$inVisitBackwards = false;
    }
}

