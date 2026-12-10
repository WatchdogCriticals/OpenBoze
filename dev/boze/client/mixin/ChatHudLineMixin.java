/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.client.multiplayer.chat.GuiMessage
 *  net.minecraft.client.multiplayer.chat.GuiMessageTag
 *  net.minecraft.network.chat.Component
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.mojang.authlib.GameProfile;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixininterfaces.IChatHudLine;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={GuiMessage.class})
public abstract class ChatHudLineMixin
implements IChatHudLine {
    @Shadow
    @Final
    private Component content;
    @Shadow
    @Final
    @Mutable
    @Nullable
    private GuiMessageTag tag;
    @Unique
    private GameProfile sender;
    @Unique
    private int iD;
    private static final long a = 81798485045473L;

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
        long l = a ^ 0x4A5535862561L;
        return ZkmStringPool.a("\u00fd", (Object)this.content, (long)-3376893466196257771L, (long)l);
    }

    @Override
    public GameProfile boze$getSenderProfile() {
        return this.sender;
    }

    @Override
    public void boze$setSenderProfile(GameProfile gameProfile) {
        this.sender = gameProfile;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    private void init(CallbackInfo callbackInfo) {
        long l;
        long l2;
        block7: {
            long l3 = l2 = a ^ 0x5A4228E3B970L;
            long l4 = l3 ^ 0x174C95FC5107L;
            l = l3 ^ 0x32DF7E35763FL;
            
            if (!ChatImpl.b.equals((Object)this.tag)) break block7;
        
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                if (ZkmStringPool.a("r", (Object)objectArray, (long)5696015494101715890L, (long)l2) == false) return;
            }
            this.tag = null;
            return;
        }
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)5695894513662321239L, (long)l2) == false) return;
        this.tag = null;
        return;
    
    }
}

