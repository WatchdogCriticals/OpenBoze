/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonPrimitive
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.components.ChatComponent
 *  net.minecraft.client.gui.components.ChatComponent$AlphaCalculator
 *  net.minecraft.client.multiplayer.chat.GuiMessage
 *  net.minecraft.client.multiplayer.chat.GuiMessage$Line
 *  net.minecraft.client.multiplayer.chat.GuiMessageSource
 *  net.minecraft.client.multiplayer.chat.GuiMessageTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MessageSignature
 *  net.minecraft.util.Mth
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Constant
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyConstant
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.google.gson.JsonPrimitive;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixininterfaces.IChatHud;
import dev.boze.client.mixininterfaces.IChatHudLine;
import dev.boze.client.mixininterfaces.IChatHudLineVisible;
import dev.boze.client.systems.modules.client.Notifications;
import dev.boze.client.systems.modules.misc.ExtraChat;
import dev.boze.client.utils.EntityHelper11;
import dev.boze.client.utils.access.ClientAccessor5;
import dev.boze.client.utils.state.LongState3;
import dev.boze.client.utils.state.ModuleState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ChatComponent.class})
public abstract class ChatHudMixin
implements IChatHud {
    @Shadow
    @Final
    private Minecraft minecraft;
    @Shadow
    @Final
    private List allMessages;
    @Shadow
    @Final
    private List trimmedMessages;
    @Unique
    private boolean internalAdd;
    @Unique
    private int addId;
    private static final long a = 42998764757463L;
    private static final Map d = new HashMap(13);

    @Shadow
    public abstract boolean isChatFocused();

    @Shadow
    public abstract int getWidth();

    @Shadow
    private void addMessage(Component component, @Nullable MessageSignature messageSignature, GuiMessageSource guiMessageSource, @Nullable GuiMessageTag guiMessageTag) {
    }

    @Override
    public void boze$addMessage(Component component, int n) {
        this.addId = n;
        this.addMessage(component, null, GuiMessageSource.SYSTEM_CLIENT, (GuiMessageTag)(Notifications.x.ad.a() != false ? ChatImpl.b : null));
        this.addId = 0;
    }

    @Inject(method={"addMessageToDisplayQueue"}, at={@At(value="INVOKE", target="Ljava/util/List;addFirst(Ljava/lang/Object;)V", shift=At.Shift.AFTER)})
    private void addVisibleMessage$addFirst(GuiMessage guiMessage, CallbackInfo callbackInfo) {
        if (this.trimmedMessages.isEmpty()) {
            return;
        }
        ((IChatHudLine)this.trimmedMessages.get(0)).boze$setID(this.addId);
    }

    @Inject(method={"addMessageToQueue(Lnet/minecraft/client/multiplayer/chat/GuiMessage;)V"}, at={@At(value="INVOKE", target="Ljava/util/List;addFirst(Ljava/lang/Object;)V", shift=At.Shift.AFTER)})
    private void addMessage$addFirst(GuiMessage guiMessage, CallbackInfo callbackInfo) {
        long l = a ^ 0x3621FCFC7560L;
        long l2 = l ^ 0x74259C4E856AL;
        if (LongState3.a(new Object[0])) {
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)guiMessage.content(), (long)1159057063524898082L, (long)l);
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new JsonPrimitive(((String)((Object)callSite)).substring(0, Math.min(4096, ((String)((Object)callSite)).length())));
            objectArray[0] = "chat";
            LongState3.d(objectArray);
        }
        
        if (this.allMessages.isEmpty()) {
            return;
        }
    
        ((IChatHudLine)this.allMessages.get(0)).boze$setID(this.addId);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(at={@At(value="HEAD")}, method={"addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/multiplayer/chat/GuiMessageSource;Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;)V"}, cancellable=true)
    private void onAddMessage(Component component, MessageSignature messageSignature, GuiMessageSource guiMessageSource, GuiMessageTag guiMessageTag, CallbackInfo callbackInfo) {
        long l = a ^ 0xA18E6D9F6BL;
        long l2 = l ^ 0x91B3E37BC99L;
        
        if (this.internalAdd) {
            return;
        }
    
        Object[] objectArray = new Object[3];
        objectArray[2] = guiMessageTag;
        objectArray[1] = l2;
        objectArray[0] = component;
        ModuleState9 moduleState9 = Bootstrap.d.post(ModuleState9.a(objectArray));
        
        if (moduleState9.a(new Object[0])) {
            callbackInfo.cancel();
            return;
        }
    
        this.trimmedMessages.removeIf(line -> ((IChatHudLine)line).boze$getID() == this.addId && this.addId != 0);
        int n = this.allMessages.size() - 1;
        while (true) {
            block17: {
                
                if (n <= -1) break;
            
                {
                    if (((IChatHudLine)this.allMessages.get(n)).boze$getID() != this.addId || this.addId == 0) break block17;
                }
                this.allMessages.remove(n);
            }
            --n;
        }
        
        if (!moduleState9.b(new Object[0])) return;
        callbackInfo.cancel();
        this.internalAdd = true;
        this.addMessage(moduleState9.a(new Object[0]), messageSignature, guiMessageSource, moduleState9.a(new Object[0]));
        this.internalAdd = false;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WrapOperation(method={"forEachLine"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/components/ChatComponent$AlphaCalculator;calculate(Lnet/minecraft/client/multiplayer/chat/GuiMessage$Line;)F")})
    private float onGetMessageOpacityMultiplier(ChatComponent.AlphaCalculator alphaCalculator, GuiMessage.Line line, Operation operation) {
        block6: {
            long l = a ^ 0x7A11BFCBEE59L;
            int n = this.minecraft.gui.hud.getGuiTicks() - line.addedTime();
            
            if (ZkmStringPool.a("\u00fd", (Object)ExtraChat.x, (Object)new Object[0], (long)-8569866101226299252L, (long)l) == false) break block6;
        
            if (ExtraChat.x.D.a().booleanValue() && n < ExtraChat.x.E.a(new Object[0])) {
                Object[] objectArray = new Object[3];
                objectArray[2] = (double)n / (double)ExtraChat.x.E.a(new Object[0]).intValue();
                objectArray[1] = 1.0;
                objectArray[0] = 0.0;
                double d = EntityHelper11.a(objectArray);
                d = Mth.clamp((double)d, (double)0.0, (double)1.0);
                d *= d;
                return (float)d;
            }
        }
        return ((Float)operation.call(new Object[]{alphaCalculator, line})).floatValue();
    }

    @ModifyConstant(method={"addMessageToDisplayQueue"}, constant={@Constant(intValue=100)})
    private int modifyMaxVisibleMessages(int n) {
        int n2;
        long l = a ^ 0x37C1468E2A42L;
        long l2 = l ^ 0x67A778F7C838L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        n2 = ZkmStringPool.a("r", (Object)objectArray, (long)5734162438446403503L, (long)l) != false ? Integer.MAX_VALUE : n;
    
        return n2;
    }

    @ModifyConstant(method={"addMessageToQueue(Lnet/minecraft/client/multiplayer/chat/GuiMessage;)V"}, constant={@Constant(intValue=100)})
    private int modifyMaxMessages(int n) {
        int n2;
        long l = a ^ 0x77E60F5AAAE1L;
        long l2 = l ^ 0x27803123489BL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        n2 = ZkmStringPool.a("r", (Object)objectArray, (long)-3517145849351581940L, (long)l) != false ? Integer.MAX_VALUE : n;
    
        return n2;
    }

    @ModifyExpressionValue(method={"addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/multiplayer/chat/GuiMessageSource;Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;)V"}, at={@At(value="NEW", target="(ILnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/multiplayer/chat/GuiMessageSource;Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;)Lnet/minecraft/client/multiplayer/chat/GuiMessage;")})
    private GuiMessage getSenderProfileFromLine(GuiMessage guiMessage) {
        ClientAccessor5 clientAccessor5 = (ClientAccessor5)this.minecraft.gui.chatListener();
        if (clientAccessor5 == null) {
            return guiMessage;
        }
        ((IChatHudLine)guiMessage).boze$setSenderProfile(clientAccessor5.getSenderProfile());
        return guiMessage;
    }

    @ModifyExpressionValue(method={"addMessageToDisplayQueue"}, at={@At(value="NEW", target="(Lnet/minecraft/client/multiplayer/chat/GuiMessage;Lnet/minecraft/util/FormattedCharSequence;Z)Lnet/minecraft/client/multiplayer/chat/GuiMessage$Line;")})
    private GuiMessage.Line getSenderProfileFromVisible(GuiMessage.Line line, @Local(name={"i"}) int n) {
        ClientAccessor5 clientAccessor5 = (ClientAccessor5)this.minecraft.gui.chatListener();
        if (clientAccessor5 == null) {
            return line;
        }
        IChatHudLineVisible iChatHudLineVisible = (IChatHudLineVisible)line;
        iChatHudLineVisible.boze$setSenderProfile(clientAccessor5.getSenderProfile());
        iChatHudLineVisible.setFirst(n == 0);
        return line;
    }
}

