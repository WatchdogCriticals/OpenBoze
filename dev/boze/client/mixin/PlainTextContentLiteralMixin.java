/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.contents.PlainTextContents$LiteralContents
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import net.minecraft.network.chat.contents.PlainTextContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value={PlainTextContents.LiteralContents.class})
public abstract class PlainTextContentLiteralMixin {
    private static final long a = 12479730155194L;

    @ModifyArg(method={"visit(Lnet/minecraft/network/chat/FormattedText$StyledContentConsumer;Lnet/minecraft/network/chat/Style;)Ljava/util/Optional;"}, at=@At(value="INVOKE", target="Lnet/minecraft/network/chat/FormattedText$StyledContentConsumer;accept(Lnet/minecraft/network/chat/Style;Ljava/lang/String;)Ljava/util/Optional;"), index=1)
    private String modifyStyledVisitString(String string) {
        long l = a ^ 0x4E91C96910F0L;
        long l2 = l ^ 0x29AFA9D63025L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = string;
        return ZkmStringPool.a("r", (Object)objectArray, (long)-1597812271441486669L, (long)l);
    }

    @ModifyArg(method={"visit(Lnet/minecraft/network/chat/FormattedText$ContentConsumer;)Ljava/util/Optional;"}, at=@At(value="INVOKE", target="Lnet/minecraft/network/chat/FormattedText$ContentConsumer;accept(Ljava/lang/String;)Ljava/util/Optional;"), index=0)
    private String modifyVisitString(String string) {
        long l = a ^ 0x44F0899AF5D8L;
        long l2 = l ^ 0x23CEE925D50DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = string;
        return ZkmStringPool.a("r", (Object)objectArray, (long)935451664482810267L, (long)l);
    }
}

