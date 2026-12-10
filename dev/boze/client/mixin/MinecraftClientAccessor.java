/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.UserApiService
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.User
 *  net.minecraft.client.gui.screens.social.PlayerSocialManager
 *  net.minecraft.client.gui.screens.social.RemoteFriendListUpdateHandler
 *  net.minecraft.client.multiplayer.ProfileKeyPairManager
 *  net.minecraft.client.multiplayer.chat.report.ReportingContext
 *  net.minecraft.client.resources.SkinManager
 *  net.minecraft.server.Services
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package dev.boze.client.mixin;

import com.mojang.authlib.minecraft.UserApiService;
import java.net.Proxy;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import net.minecraft.client.gui.screens.social.PlayerSocialManager;
import net.minecraft.client.gui.screens.social.RemoteFriendListUpdateHandler;
import net.minecraft.client.multiplayer.ProfileKeyPairManager;
import net.minecraft.client.multiplayer.chat.report.ReportingContext;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.server.Services;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={Minecraft.class})
public interface MinecraftClientAccessor {
    @Invoker(value="getFps")
    public int callGetCurrentFps();

    @Accessor(value="proxy")
    public Proxy getProxy();

    @Accessor(value="rightClickDelay")
    public void setItemUseCooldown(int var1);

    @Accessor(value="rightClickDelay")
    public int getItemUseCooldown();

    @Accessor(value="missTime")
    public int getMissTime();

    @Invoker
    public boolean callStartAttack();

    @Invoker(value="startUseItem")
    public void callDoItemUse();

    @Invoker(value="pick")
    public void callPick(float var1);

    @Mutable
    @Accessor(value="user")
    public void setSession(User var1);

    @Mutable
    @Accessor(value="profileKeyPairManager")
    public void setProfileKeys(ProfileKeyPairManager var1);

    @Mutable
    @Accessor(value="userApiService")
    public void setUserApiService(UserApiService var1);

    @Mutable
    @Accessor(value="skinManager")
    public void setSkinProvider(SkinManager var1);

    @Mutable
    @Accessor(value="playerSocialManager")
    public void setSocialInteractionsManager(PlayerSocialManager var1);

    @Accessor(value="remoteFriendListUpdateHandler")
    public RemoteFriendListUpdateHandler getRemoteFriendListUpdateHandler();

    @Mutable
    @Accessor(value="remoteFriendListUpdateHandler")
    public void setRemoteFriendListUpdateHandler(RemoteFriendListUpdateHandler var1);

    @Mutable
    @Accessor(value="reportingContext")
    public void setAbuseReportContext(ReportingContext var1);

    @Mutable
    @Accessor(value="profileFuture")
    public void setGameProfileFuture(CompletableFuture var1);

    @Mutable
    @Accessor(value="services")
    public void setApiServices(Services var1);
}

