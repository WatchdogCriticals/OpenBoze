/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 */
package dev.boze.client.mixin;

import meteordevelopment.discordipc.connection.Connection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value={Connection.class}, remap=false)
public class DiscordConnectionMixin {
    @ModifyArg(method={"open"}, at=@At(value="INVOKE", target="Lmeteordevelopment/discordipc/connection/WinConnection;<init>(Ljava/lang/String;Ljava/util/function/Consumer;)V", remap=false), index=0, remap=false)
    private static String boze$useDotPipeNamespace(String string) {
        return string.replace("\\\\?\\", "\\\\.\\");
    }
}

