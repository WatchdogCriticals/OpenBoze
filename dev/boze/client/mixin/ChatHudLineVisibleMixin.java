/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.client.multiplayer.chat.GuiMessage$Line
 *  net.minecraft.util.FormattedCharSequence
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 */
package dev.boze.client.mixin;

import com.mojang.authlib.GameProfile;
import dev.boze.client.mixininterfaces.IChatHudLineVisible;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value={GuiMessage.Line.class})
public abstract class ChatHudLineVisibleMixin
implements IChatHudLineVisible {
    @Shadow
    @Final
    private FormattedCharSequence content;
    @Unique
    private GameProfile sender;
    @Unique
    private boolean first;
    @Unique
    private int iD;

    @Override
    public int boze$getID() {
        return this.iD;
    }

    @Override
    public void boze$setID(int n) {
        this.iD = n;
    }

    @Override
    public String boze$getText() {
        StringBuilder stringBuilder;
        StringBuilder stringBuilder2 = stringBuilder = new StringBuilder();
        this.content.accept((n, style, n2) -> {
            stringBuilder2.appendCodePoint(n2);
            return true;
        });
        return stringBuilder.toString();
    }

    @Override
    public GameProfile boze$getSenderProfile() {
        return this.sender;
    }

    @Override
    public void boze$setSenderProfile(GameProfile gameProfile) {
        this.sender = gameProfile;
    }

    @Override
    public boolean isFirst() {
        return this.first;
    }

    @Override
    public void setFirst(boolean bl) {
        this.first = bl;
    }
}

