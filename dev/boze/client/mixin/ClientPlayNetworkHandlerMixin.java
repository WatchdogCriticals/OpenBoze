/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.v2.WrapWithCondition
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  it.unimi.dsi.fastutil.ints.IntListIterator
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.social.PlayerSocialManager
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.multiplayer.ClientPacketListener
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.network.protocol.game.ClientboundExplodePacket
 *  net.minecraft.network.protocol.game.ClientboundLoginPacket
 *  net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket$Action
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket$Entry
 *  net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import dev.boze.api.internal.Instances;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AlwaysInBlocksMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent6;
import dev.boze.client.instances.impl.CapesImpl;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixininterfaces.IExplosionS2CPacket;
import dev.boze.client.systems.modules.client.IRC;
import dev.boze.client.systems.modules.misc.ExtraChat;
import dev.boze.client.systems.modules.movement.BoatFly;
import dev.boze.client.systems.modules.movement.Velocity;
import dev.boze.client.systems.modules.render.NoRender;
import dev.boze.client.utils.EntityHelper6;
import dev.boze.client.utils.UserAgentFileHelper;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.state.LongState;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import java.security.Key;
import java.util.Optional;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.social.PlayerSocialManager;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ClientPacketListener.class})
public abstract class ClientPlayNetworkHandlerMixin {
    private static final long a = 27139883699720L;
    private static final long b;

    @Redirect(method={"handlePlayerInfoUpdate"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/social/PlayerSocialManager;addPlayer(Lnet/minecraft/client/multiplayer/PlayerInfo;)V"))
    private void onSetPlayerOnline(PlayerSocialManager playerSocialManager, PlayerInfo playerInfo) {
        if (UserAgentFileHelper.a() && !((CapesImpl)Instances.getCapes()).a.isEmpty()) {
            UserAgentFileHelper.f.add(playerInfo.getProfile());
        }
        playerSocialManager.addPlayer(playerInfo);
    }

    @Inject(method={"applyPlayerInfoUpdate"}, at={@At(value="INVOKE", target="Ljava/util/Set;remove(Ljava/lang/Object;)Z")})
    private void onHandlePlayerListActionRemove(ClientboundPlayerInfoUpdatePacket.Action action, ClientboundPlayerInfoUpdatePacket.Entry entry, PlayerInfo playerInfo, CallbackInfo callbackInfo) {
        UserAgentFileHelper.g(new Object[]{playerInfo.getProfile().id().toString()});
    }

    @Redirect(method={"handlePlayerInfoRemove"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/social/PlayerSocialManager;removePlayer(Ljava/util/UUID;)V"))
    private void onOnPlayerRemove(PlayerSocialManager playerSocialManager, UUID uUID) {
        UserAgentFileHelper.g(new Object[]{uUID.toString()});
        playerSocialManager.removePlayer(uUID);
    }

    @Inject(at={@At(value="TAIL")}, method={"handleLogin"})
    private void onGameJoinTail(ClientboundLoginPacket clientboundLoginPacket, CallbackInfo callbackInfo) {
        Bootstrap.d.post(SingletonHolder.a(new Object[0]));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"handleExplosion"}, at={@At(value="INVOKE", target="Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V", shift=At.Shift.AFTER)})
    private void onExplosion$HEAD(ClientboundExplodePacket clientboundExplodePacket, CallbackInfo callbackInfo) {
        block8: {
            long l;
            block9: {
                l = a ^ 0xB62C9613E62L;
                long l2 = l ^ 0x148BB5D59E9AL;
                
                if (ZkmStringPool.a("\u00fd", (Object)Velocity.x, (Object)new Object[0], (long)-5263029106908487832L, (long)l) == false) break block8;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    if (ZkmStringPool.a("\u00fd", (Object)((Object)((AlwaysInBlocksMode)Velocity.x.C.a())), (Object)objectArray, (long)-5367366073976006713L, (long)l) == false) break block8;
                    if (Velocity.x.y.a() != NCPGrimMode4.Grim) break block9;
                }
                Velocity.x.L = true;
            }
            IExplosionS2CPacket iExplosionS2CPacket = (IExplosionS2CPacket)clientboundExplodePacket;
            Vec3 vec3 = ((Optional)((Object)ZkmStringPool.a("\u00fd", (Object)clientboundExplodePacket, (long)-5233515457703220132L, (long)l))).orElse(new Vec3(0.0, 0.0, 0.0));
            double d = 1.0 - Velocity.x.D.a(new Object[0]);
            iExplosionS2CPacket.boze$setVelocity(vec3.scale(d));
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapWithCondition(method={"handleExplosion"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/ClientLevel;playLocalSound(DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V")})
    private boolean onExplosion$playSound(ClientLevel clientLevel, double d, double d2, double d3, SoundEvent soundEvent, SoundSource soundSource, float f, float f2, boolean bl) {
        long l = a ^ 0x5AA3F194039BL;
        
        if (ZkmStringPool.a("\u00fd", (Object)NoRender.x, (Object)new Object[0], (long)-8427177011388570991L, (long)l) == false) return true;
    
        if (!NoRender.x.F.d.a().booleanValue()) return true;
        return false;
    }

    @Inject(method={"handleRemoveEntities"}, at={@At(value="INVOKE", target="Lnet/minecraft/network/protocol/game/ClientboundRemoveEntitiesPacket;getEntityIds()Lit/unimi/dsi/fastutil/ints/IntList;")})
    private void onEntitiesDestroy(ClientboundRemoveEntitiesPacket clientboundRemoveEntitiesPacket, CallbackInfo callbackInfo) {
        long l = a ^ 0x4F68E3AD095DL;
        IntListIterator intListIterator = ZkmStringPool.a("\u00fd", (Object)clientboundRemoveEntitiesPacket, (long)-9071272307758836149L, (long)l).iterator();
        while (intListIterator.hasNext()) {
            int n = (Integer)intListIterator.next();
            Bootstrap.d.post(EntityHelper6.a(new Object[]{Minecraft.getInstance().level.getEntity(n)}));
        }
    }

    @Redirect(method={"handleLogin"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/ClientPacketListener;enforcesSecureChat()Z"))
    private boolean redirectNoChatWarning(ClientPacketListener clientPacketListener) {
        long l = a ^ 0x13DE4F3C58D4L;
        long l2 = l ^ 0x18446C1281C6L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-3407428496216535423L, (long)l) != false) {
            return true;
        }
    
        return clientPacketListener.enforcesSecureChat();
    }

    @Inject(method={"sendChat"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSendChatMessage(String string, CallbackInfo callbackInfo) {
        block13: {
            long l;
            long l2 = l = a ^ 0x511BFE851BCFL;
            long l3 = l2 ^ 0x3CF7BFB28200L;
            long l4 = l2 ^ 0x51A67B88703AL;
            long l5 = l2 ^ 0x5DF0C457EB8DL;
            long l6 = l2 ^ 0x4F113E45DF7FL;
            try {
                String[] stringArray;
                block12: {
                    try {
                        if (!string.startsWith("--debug-mode")) break block12;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l4;
                        objectArray[0] = string;
                        LongState.a(objectArray);
                        callbackInfo.cancel();
                        break block13;
                    }
                    catch (CommandSyntaxException commandSyntaxException) {
                        throw ZkmStringPool.a("r", (Object)((Object)commandSyntaxException), (long)-7906157952050458694L, (long)l);
                    }
                }
                if (string.startsWith((String)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-7842837750152044769L, (long)l)))) {
                    callbackInfo.cancel();
                    String string2 = string.substring(((String)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-7842837750152044769L, (long)l))).length());
                    try {
                        ((ClientComponent6)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-7854228812081141370L, (long)l))).b(new Object[]{string.substring(((String)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-7842837750152044769L, (long)l))).length())});
                    }
                    catch (CommandSyntaxException commandSyntaxException) {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = new Object[0];
                        objectArray[1] = l3;
                        objectArray[0] = commandSyntaxException.getMessage();
                        ChatImpl.h(objectArray);
                    }
                    Minecraft.getInstance().gui.hud.getChat().addRecentChat(string);
                    break block13;
                }
                try {
                    if (ZkmStringPool.a("\u00fd", (Object)ExtraChat.x, (Object)new Object[0], (long)-7829318216369718587L, (long)l) == false || !ExtraChat.x.L.a().booleanValue()) break block13;
                }
                catch (CommandSyntaxException commandSyntaxException) {
                    throw ZkmStringPool.a("r", (Object)((Object)commandSyntaxException), (long)-7906157952050458694L, (long)l);
                }
                for (String string3 : stringArray = string.split(" ")) {
                    try {
                        if (string3.length() < ExtraChat.x.M.a(new Object[0])) continue;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l5;
                        objectArray[0] = string3;
                        if (ZkmStringPool.a("r", (Object)objectArray, (long)-7963729023277198811L, (long)l) == false) continue;
                    }
                    catch (CommandSyntaxException commandSyntaxException) {
                        throw ZkmStringPool.a("r", (Object)((Object)commandSyntaxException), (long)-7906157952050458694L, (long)l);
                    }
                    Object[] objectArray = new Object[4];
                    objectArray[3] = new Object[0];
                    objectArray[2] = "Coordinates protected";
                    objectArray[1] = ZkmStringPool.a("\u00fd", (Object)ExtraChat.x, (long)-7868812488888532820L, (long)l);
                    objectArray[0] = l6;
                    ChatImpl.g(objectArray);
                    callbackInfo.cancel();
                    return;
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    @ModifyArg(method={"sendChat"}, at=@At(value="INVOKE", target="Lnet/minecraft/network/protocol/game/ServerboundChatPacket;<init>(Ljava/lang/String;Ljava/time/Instant;JLnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/network/chat/LastSeenMessages$Update;)V"), index=0)
    private String modifyChatMessage(String string) {
        return this.getModifiedMessage(string);
    }

    @ModifyArg(method={"sendChat"}, at=@At(value="INVOKE", target="Lnet/minecraft/network/chat/SignedMessageBody;<init>(Ljava/lang/String;Ljava/time/Instant;JLnet/minecraft/network/chat/LastSeenMessages;)V"), index=0)
    private String modifyChatMessageBody(String string) {
        return this.getModifiedMessage(string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Unique
    private String getModifiedMessage(String object) {
        block12: {
            long l = a ^ 0x5A23C21C1A5FL;
            
            if (ZkmStringPool.a("\u00fd", (Object)ExtraChat.x, (Object)new Object[0], (long)-7869856006898926763L, (long)l) == false) return object;
        
            {
                if (ZkmStringPool.a("\u00fd", (Object)ExtraChat.x, (long)-8069689516191173441L, (long)l) == false) return object;
                if (ZkmStringPool.a("\u00fd", (Object)IRC.x, (Object)new Object[0], (long)-7869856006898926763L, (long)l) == false) break block12;
            }
            if (((String)object).startsWith(IRC.x.y.b(new Object[0]))) return object;
        }
        if (ExtraChat.x.z.a().booleanValue()) {
            object = (String)object + ExtraChat.x.A.b(new Object[0]);
        }
        if (ExtraChat.x.B.a() == false) return object;
        return "> " + (String)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyVariable(method={"sendCommand"}, at=@At(value="HEAD"), argsOnly=true)
    private String modifyChatCommand(String string) {
        long l;
        block17: {
            l = a ^ 0x3119D540A00L;
            
            if (ZkmStringPool.a("\u00fd", (Object)ExtraChat.x, (Object)new Object[0], (long)-9036474189177378038L, (long)l) == false) return string;
        
            {
                if (ZkmStringPool.a("\u00fd", (Object)ExtraChat.x, (long)-9196934204519930656L, (long)l) == false) return string;
                if (ExtraChat.x.z.a().booleanValue()) break block17;
                return string;
            }
        }
        String string2 = string.toLowerCase();
        String string3 = null;
        for (String string4 : new String[]{"msg ", "whisper "}) {
            if (!string2.startsWith(string4)) continue;
            string3 = string4;
            break;
        }
        
        if (string3 == null) {
            return string;
        }
    
        int n = string.indexOf((int)b, string3.length());
        
        if (n < 0) return string;
    
        {
            if (n < string.length() - 1) return string + ExtraChat.x.A.b(new Object[0]);
            return string;
        }
    }

    @Inject(method={"handleMoveVehicle"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;absSnapTo(DDDFF)V")}, cancellable=true)
    private void onVehicleMove(ClientboundMoveVehiclePacket clientboundMoveVehiclePacket, CallbackInfo callbackInfo) {
        long l = a ^ 0x6757FC95977EL;
        long l2 = l ^ 0x389A8B0B862CL;
        
        Object[] objectArray = new Object[2];
        objectArray[1] = clientboundMoveVehiclePacket;
        objectArray[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)BoatFly.x, (Object)objectArray, (long)2094390154637386172L, (long)l) != false) {
            callbackInfo.cancel();
        }
    
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x5080B4F94C9AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2140855908264465188L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

