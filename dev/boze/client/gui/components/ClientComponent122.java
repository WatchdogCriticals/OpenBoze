/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket
 *  net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket
 *  net.minecraft.network.protocol.game.ClientboundSetHeldSlotPacket
 *  net.minecraft.network.protocol.game.ClientboundSetPlayerInventoryPacket
 *  net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket
 *  net.minecraft.network.protocol.game.ServerboundContainerClickPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket
 *  net.minecraft.network.protocol.game.ServerboundUseItemOnPacket
 *  net.minecraft.world.entity.item.ItemEntity
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent125;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.gui.components.SlotComponent2;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.PlayerMoveC2SPacketAccessor;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundSetHeldSlotPacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerInventoryPacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.entity.item.ItemEntity;

public class ClientComponent122
implements MinecraftAccessor {
    public int a = -1;
    private int b = Integer.MIN_VALUE;
    public final LongState16 c = new LongState16();
    public static boolean d;
    private static final long e;
    private static final Map h;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 moduleState11) {
        int n;
        ServerboundContainerClickPacket serverboundContainerClickPacket;
        long l;
        long l2;
        block105: {
            block103: {
                boolean bl;
                boolean bl2;
                boolean bl3;
                Packet packet;
                block99: {
                    int n2;
                    ServerboundUseItemOnPacket serverboundUseItemOnPacket;
                    block102: {
                        block101: {
                            block100: {
                                long l3;
                                long l4;
                                long l5;
                                block98: {
                                    ServerboundMovePlayerPacket serverboundMovePlayerPacket;
                                    block96: {
                                        ServerboundPlayerActionPacket serverboundPlayerActionPacket;
                                        block97: {
                                            boolean bl4;
                                            block92: {
                                                int n3;
                                                block95: {
                                                    block104: {
                                                        block94: {
                                                            boolean bl5;
                                                            boolean bl6;
                                                            long l6;
                                                            block93: {
                                                                long l7 = l2 = e ^ 0x1A054D355D94L;
                                                                long l8 = l7 ^ 0x43778FCF3417L;
                                                                l6 = l7 ^ 0x1CB8315A476DL;
                                                                l = l7 ^ 0x1C1354BD1A5BL;
                                                                l5 = l7 ^ 0x15B025B332CL;
                                                                l4 = l7 ^ 0x45B1A11D5111L;
                                                                l3 = l7 ^ 0x37A211FBB255L;
                                                                CallSite callSite = ZkmStringPool.a("r", (long)-38883052710070635L, (long)l2);
                                                                try {
                                                                    Object[] objectArray = new Object[1];
                                                                    objectArray[0] = l8;
                                                                    if (!ClientComponent80.a(objectArray)) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (RuntimeException runtimeException) {
                                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                                                }
                                                                packet = moduleState11.c;
                                                                try {
                                                                    if (!(packet instanceof ServerboundSetCarriedItemPacket)) break block92;
                                                                }
                                                                catch (RuntimeException runtimeException) {
                                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                                                }
                                                                ServerboundSetCarriedItemPacket serverboundSetCarriedItemPacket = (ServerboundSetCarriedItemPacket)packet;
                                                                try {
                                                                    this.a = (int)ZkmStringPool.a("\u00fd", (Object)serverboundSetCarriedItemPacket, (long)-153791765865059604L, (long)l2);
                                                                }
                                                                catch (RuntimeException runtimeException) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                                                    }
                                                                    catch (RuntimeException runtimeException2) {
                                                                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-134680124747731034L, (long)l2);
                                                                    }
                                                                }
                                                                {
                                                                    if (ClientComponent122.l.gameMode == null) break block93;
                                                                }
                                                                ((ClientPlayerInteractionManagerAccessor)ClientComponent122.l.gameMode).setCarriedIndex((int)ZkmStringPool.a("\u00fd", (Object)serverboundSetCarriedItemPacket, (long)-153791765865059604L, (long)l2));
                                                            }
                                                            this.c.a(new Object[0]);
                                                            Object[] objectArray = new Object[2];
                                                            objectArray[1] = this.a;
                                                            objectArray[0] = l6;
                                                            PacketComponent2.h(objectArray);
                                                            try {
                                                                bl6 = PacketComponent2.b;
                                                            }
                                                            catch (RuntimeException runtimeException) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                                                }
                                                                catch (RuntimeException runtimeException3) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-134680124747731034L, (long)l2);
                                                                    }
                                                                    catch (RuntimeException runtimeException4) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)runtimeException4, (long)-134680124747731034L, (long)l2);
                                                                        }
                                                                        catch (RuntimeException runtimeException5) {
                                                                            throw ZkmStringPool.a("r", (Object)runtimeException5, (long)-134680124747731034L, (long)l2);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            {
                                                                if (bl6) break block94;
                                                                bl5 = PacketComponent2.c;
                                                            }
                                                            if (!bl5) break block104;
                                                        }
                                                        Object[] objectArray = new Object[3];
                                                        objectArray[2] = l;
                                                        objectArray[1] = new Object[0];
                                                        objectArray[0] = "[Pkt @" + ClientComponent122.l.player.tickCount + "] UpdateSelectedSlot -> " + this.a;
                                                        ChatImpl.c(objectArray);
                                                    }
                                                    try {
                                                        try {
                                                            if (!d) break block95;
                                                        }
                                                        catch (RuntimeException runtimeException) {
                                                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                                        }
                                                        Object[] objectArray = new Object[3];
                                                        objectArray[2] = l;
                                                        objectArray[1] = new Object[0];
                                                        objectArray[0] = "[Inv @" + ClientComponent122.l.player.tickCount + "] Updated Slot: " + this.a;
                                                        ChatImpl.c(objectArray);
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (!PacketComponent2.a) return;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                                    }
                                                    n3 = ClientComponent122.l.player.tickCount;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                                }
                                                Object[] objectArray = new Object[3];
                                                objectArray[2] = l;
                                                objectArray[1] = new Object[0];
                                                objectArray[0] = "[Swap @" + n3 + "] Updated Slot: " + this.a;
                                                ChatImpl.c(objectArray);
                                                new RuntimeException().printStackTrace();
                                                return;
                                            }
                                            packet = moduleState11.c;
                                            try {
                                                if (!(packet instanceof ServerboundPlayerActionPacket)) break block96;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                            }
                                            serverboundPlayerActionPacket = (ServerboundPlayerActionPacket)packet;
                                            try {
                                                bl4 = PacketComponent2.b;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                                }
                                                catch (RuntimeException runtimeException6) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)runtimeException6, (long)-134680124747731034L, (long)l2);
                                                    }
                                                    catch (RuntimeException runtimeException7) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)runtimeException7, (long)-134680124747731034L, (long)l2);
                                                        }
                                                        catch (RuntimeException runtimeException8) {
                                                            throw ZkmStringPool.a("r", (Object)runtimeException8, (long)-134680124747731034L, (long)l2);
                                                        }
                                                    }
                                                }
                                            }
                                            {
                                                if (bl4) break block97;
                                                if (!PacketComponent2.c) return;
                                            }
                                        }
                                        int n4 = this.a;
                                        String string = ZkmStringPool.a("\u00fd", (Object)serverboundPlayerActionPacket, (long)-31006243187874621L, (long)l2).toShortString();
                                        String string2 = ZkmStringPool.a("\u00fd", (Object)serverboundPlayerActionPacket, (long)-240638228507004140L, (long)l2).name();
                                        int n5 = ClientComponent122.l.player.tickCount;
                                        Object[] objectArray = new Object[3];
                                        objectArray[2] = l;
                                        objectArray[1] = new Object[0];
                                        objectArray[0] = "[Pkt @" + n5 + "] PlayerAction " + string2 + " @ " + string + " lastSlot=" + n4;
                                        ChatImpl.c(objectArray);
                                        return;
                                    }
                                    packet = moduleState11.c;
                                    try {
                                        if (!(packet instanceof ServerboundMovePlayerPacket)) break block98;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                    }
                                    ServerboundMovePlayerPacket serverboundMovePlayerPacket2 = (ServerboundMovePlayerPacket)packet;
                                    try {
                                        serverboundMovePlayerPacket = serverboundMovePlayerPacket2;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                        }
                                        catch (RuntimeException runtimeException9) {
                                            throw ZkmStringPool.a("r", (Object)runtimeException9, (long)-134680124747731034L, (long)l2);
                                        }
                                    }
                                    {
                                        if (!(ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket, (float)0.0f, (long)-99700359017304685L, (long)l2) > 100.0f)) return;
                                    }
                                    ((PlayerMoveC2SPacketAccessor)serverboundMovePlayerPacket2).setYRot((float)(ZkmStringPool.a("\u00fd", (Object)serverboundMovePlayerPacket2, (float)ClientComponent122.l.player.getYRot(), (long)-156593536009985739L, (long)l2) + 3.6E7f));
                                    ((PlayerMoveC2SPacketAccessor)serverboundMovePlayerPacket2).setXRot(ClientComponent122.l.player.getXRot());
                                    return;
                                }
                                packet = moduleState11.c;
                                try {
                                    if (!(packet instanceof ServerboundUseItemOnPacket)) break block99;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                }
                                serverboundUseItemOnPacket = (ServerboundUseItemOnPacket)packet;
                                try {
                                    if (!SlotComponent2.a) break block100;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                }
                                Object[] objectArray = new Object[2];
                                objectArray[1] = ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)-85734179520689888L, (long)l2);
                                objectArray[0] = l5;
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = SlotComponent2.a(objectArray);
                                objectArray2[0] = l4;
                                String string = SlotComponent2.d(objectArray2);
                                String string3 = String.valueOf(ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)-85734179520689888L, (long)l2));
                                String string4 = ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)-185803388123946580L, (long)l2).getBlockPos().toShortString();
                                Object[] objectArray3 = new Object[3];
                                objectArray3[2] = l3;
                                objectArray3[1] = "pos=" + string4 + " hand=" + string3 + " serverWillUse=" + string;
                                objectArray3[0] = "SEND UseItemOn";
                                SlotComponent2.d(objectArray3);
                            }
                            try {
                                try {
                                    if (PacketComponent2.b) break block101;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                                }
                                catch (RuntimeException runtimeException10) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException10, (long)-134680124747731034L, (long)l2);
                                    }
                                    catch (RuntimeException runtimeException11) {
                                        throw ZkmStringPool.a("r", (Object)runtimeException11, (long)-134680124747731034L, (long)l2);
                                    }
                                }
                            }
                            {
                                boolean bl7 = PacketComponent2.c;
                                if (!bl7) break block102;
                            }
                        }
                        int n6 = this.a;
                        String string = String.valueOf(ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)-185803388123946580L, (long)l2).getDirection());
                        String string5 = ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)-185803388123946580L, (long)l2).getBlockPos().toShortString();
                        int n7 = ClientComponent122.l.player.tickCount;
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l;
                        objectArray[1] = new Object[0];
                        objectArray[0] = "[Pkt @" + n7 + "] InteractBlock pos=" + string5 + " side=" + string + " lastSlot=" + n6;
                        ChatImpl.c(objectArray);
                    }
                    try {
                        try {
                            if (!d) return;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                        }
                        n2 = ClientComponent122.l.player.tickCount;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                    }
                    String string = ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)-185803388123946580L, (long)l2).getBlockPos().toShortString();
                    int n8 = this.a;
                    int n9 = n2;
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "[Inv.Placement @" + n9 + "] Last Slot: " + n8 + ", Position: " + string;
                    ChatImpl.c(objectArray);
                    return;
                }
                packet = moduleState11.c;
                try {
                    bl3 = packet instanceof ServerboundContainerClickPacket;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                }
                if (!bl3) return;
                serverboundContainerClickPacket = (ServerboundContainerClickPacket)packet;
                try {
                    bl2 = PacketComponent2.b;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
                    }
                    catch (RuntimeException runtimeException12) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException12, (long)-134680124747731034L, (long)l2);
                        }
                        catch (RuntimeException runtimeException13) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException13, (long)-134680124747731034L, (long)l2);
                            }
                            catch (RuntimeException runtimeException14) {
                                throw ZkmStringPool.a("r", (Object)runtimeException14, (long)-134680124747731034L, (long)l2);
                            }
                        }
                    }
                }
                {
                    if (bl2) break block103;
                    bl = PacketComponent2.c;
                }
                if (!bl) break block105;
            }
            String string = String.valueOf(ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-42272562450591209L, (long)l2));
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-202884220235108615L, (long)l2);
            CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-145966198734870001L, (long)l2);
            int n10 = ClientComponent122.l.player.tickCount;
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "[Pkt @" + n10 + "] ClickSlot slot=" + (short)callSite2 + " button=" + (byte)callSite + " action=" + string;
            ChatImpl.c(objectArray);
            String string6 = String.valueOf(ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-42272562450591209L, (long)l2));
            CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-202884220235108615L, (long)l2);
            CallSite callSite4 = ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-145966198734870001L, (long)l2);
            new RuntimeException("ClickSlot trace: slot=" + (short)callSite4 + " button=" + (byte)callSite3 + " action=" + string6).printStackTrace();
        }
        try {
            try {
                if (!d) return;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
            }
            n = ClientComponent122.l.player.tickCount;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-134680124747731034L, (long)l2);
        }
        String string = String.valueOf(ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-42272562450591209L, (long)l2));
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-202884220235108615L, (long)l2);
        CallSite callSite5 = ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-145966198734870001L, (long)l2);
        int n11 = n;
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[0];
        objectArray[0] = "[Inv @" + n11 + "] Slot: " + (short)callSite5 + " Button: " + (byte)callSite + ", Action: " + string;
        ChatImpl.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=1000)
    public void a(ModuleState10 var1_1) {
        block158: {
            block156: {
                block160: {
                    block157: {
                        block155: {
                            block152: {
                                block154: {
                                    block153: {
                                        block151: {
                                            block148: {
                                                block159: {
                                                    block150: {
                                                        block149: {
                                                            v0 = var2_2 = ClientComponent122.e ^ 74843820174623L;
                                                            var4_3 = v0 ^ 5103773275500L;
                                                            var6_4 = v0 ^ 23982052610047L;
                                                            var8_5 = v0 ^ 32311805133980L;
                                                            var10_6 = v0 ^ 138036802078156L;
                                                            var12_7 = v0 ^ 72601973615312L;
                                                            var14_8 = v0 ^ 140489865413904L;
                                                            var16_9 = v0 ^ 36256060311061L;
                                                            var18_10 = v0 ^ 22137830613348L;
                                                            var20_11 = v0 ^ 66601691023312L;
                                                            var22_12 = ZkmStringPool.a("r", (long)1152501514469312030L, (long)var2_2);
                                                            try {
                                                                v1 = new Object[1];
                                                                v1[0] = var8_5;
                                                                if (!ClientComponent80.a(v1)) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (RuntimeException v2) {
                                                                throw ZkmStringPool.a("r", (Object)v2, (long)1056898093930176301L, (long)var2_2);
                                                            }
                                                            var24_13 = var1_1.c;
                                                            try {
                                                                if (!(var24_13 instanceof ClientboundTakeItemEntityPacket)) break block148;
                                                            }
                                                            catch (RuntimeException v3) {
                                                                throw ZkmStringPool.a("r", (Object)v3, (long)1056898093930176301L, (long)var2_2);
                                                            }
                                                            var23_14 = (ClientboundTakeItemEntityPacket)var24_13;
                                                            try {
                                                                v4 = PacketComponent2.b;
                                                            }
                                                            catch (RuntimeException v5) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v5, (long)1056898093930176301L, (long)var2_2);
                                                                }
                                                                catch (RuntimeException v6) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v6, (long)1056898093930176301L, (long)var2_2);
                                                                    }
                                                                    catch (RuntimeException v7) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v7, (long)1056898093930176301L, (long)var2_2);
                                                                        }
                                                                        catch (RuntimeException v8) {
                                                                            throw ZkmStringPool.a("r", (Object)v8, (long)1056898093930176301L, (long)var2_2);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            {
                                                                if (v4) break block149;
                                                                if (PacketComponent2.c == false) return;
                                                            }
                                                        }
                                                        if (ZkmStringPool.a("\u00fd", (Object)var23_14, (long)865940723460028820L, (long)var2_2) != ClientComponent122.l.player.getId()) return;
                                                        var24_13 = ClientComponent122.l.level.getEntity((int)ZkmStringPool.a("\u00fd", (Object)var23_14, (long)1056129035322278117L, (long)var2_2));
                                                        try {
                                                            if (!(var24_13 instanceof ItemEntity)) break block150;
                                                        }
                                                        catch (RuntimeException v9) {
                                                            throw ZkmStringPool.a("r", (Object)v9, (long)1056898093930176301L, (long)var2_2);
                                                        }
                                                        var26_16 = (ItemEntity)var24_13;
                                                        v10 = (String)ZkmStringPool.a("\u00fd", (Object)var26_16.getItem().getHoverName(), (long)875559073402980625L, (long)var2_2) + " x" + var26_16.getItem().getCount();
                                                        break block159;
                                                    }
                                                    v10 = "id=" + (int)ZkmStringPool.a("\u00fd", (Object)var23_14, (long)1056129035322278117L, (long)var2_2);
                                                }
                                                var25_18 = v10;
                                                v11 = new Object[3];
                                                v11[2] = var12_7;
                                                v11[1] = new Object[0];
                                                v11[0] = "[PICKUP @%d] took %s (amount=%d) - watch following slot updates for landing slot".formatted(new Object[]{ClientComponent122.l.player.tickCount, var25_18, (int)ZkmStringPool.a("\u00fd", (Object)var23_14, (long)957836240760346054L, (long)var2_2)});
                                                ChatImpl.c(v11);
                                                this.b = ClientComponent122.l.player.tickCount + 3;
                                                return;
                                            }
                                            try {
                                                v12 = var1_1.c instanceof ClientboundSetHeldSlotPacket;
                                            }
                                            catch (RuntimeException v13) {
                                                throw ZkmStringPool.a("r", (Object)v13, (long)1056898093930176301L, (long)var2_2);
                                            }
                                            try {
                                                if (v12) {
                                                }
                                                ** GOTO lbl102
                                            }
                                            catch (RuntimeException v14) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v14, (long)1056898093930176301L, (long)var2_2);
                                                }
                                                catch (RuntimeException v15) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v15, (long)1056898093930176301L, (long)var2_2);
                                                    }
                                                    catch (RuntimeException v16) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v16, (long)1056898093930176301L, (long)var2_2);
                                                        }
                                                        catch (RuntimeException v17) {
                                                            throw ZkmStringPool.a("r", (Object)v17, (long)1056898093930176301L, (long)var2_2);
                                                        }
                                                    }
                                                }
                                            }
                                            {
                                                this.a = (int)ZkmStringPool.a("\u00fd", (Object)((ClientboundSetHeldSlotPacket)var1_1.c), (long)918163824348718510L, (long)var2_2);
                                                ((ClientPlayerInteractionManagerAccessor)ClientComponent122.l.gameMode).setCarriedIndex(this.a);
                                                if (PacketComponent2.b) break block151;
                                            }
                                            if (PacketComponent2.c == false) return;
                                        }
                                        v18 = new Object[3];
                                        v18[2] = var12_7;
                                        v18[1] = new Object[0];
                                        v18[0] = "[S2C @%d] SetHeldSlot -> %d".formatted(new Object[]{ClientComponent122.l.player.tickCount, this.a});
                                        ChatImpl.c(v18);
                                        try {
                                            return;
lbl102:
                                            // 1 sources

                                            v19 = var1_1.c;
                                        }
                                        catch (RuntimeException v20) {
                                            throw ZkmStringPool.a("r", (Object)v20, (long)1056898093930176301L, (long)var2_2);
                                        }
                                        var27_20 /* !! */  = v19;
                                        try {
                                            if (!(var27_20 /* !! */  instanceof ClientboundContainerSetSlotPacket)) break block152;
                                        }
                                        catch (RuntimeException v21) {
                                            throw ZkmStringPool.a("r", (Object)v21, (long)1056898093930176301L, (long)var2_2);
                                        }
                                        var23_15 = (ClientboundContainerSetSlotPacket)var27_20 /* !! */ ;
                                        try {
                                            v22 = ZkmStringPool.a("\u00fd", (Object)var23_15, (long)961448947227996302L, (long)var2_2);
                                        }
                                        catch (RuntimeException v23) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v23, (long)1056898093930176301L, (long)var2_2);
                                            }
                                            catch (RuntimeException v24) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v24, (long)1056898093930176301L, (long)var2_2);
                                                }
                                                catch (RuntimeException v25) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v25, (long)1056898093930176301L, (long)var2_2);
                                                    }
                                                    catch (RuntimeException v26) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v26, (long)1056898093930176301L, (long)var2_2);
                                                        }
                                                        catch (RuntimeException v27) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v27, (long)1056898093930176301L, (long)var2_2);
                                                            }
                                                            catch (RuntimeException v28) {
                                                                throw ZkmStringPool.a("r", (Object)v28, (long)1056898093930176301L, (long)var2_2);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        {
                                            if (v22 != ClientComponent122.l.player.inventoryMenu.containerId) break block152;
                                            v29 = PacketComponent2.b;
                                        }
                                        if (v29 || PacketComponent2.c) {
                                            try {
                                                v30 = ClientComponent122.l.player.tickCount <= this.b ? " [PICKUP-LAND]" : "";
                                            }
                                            catch (RuntimeException v31) {
                                                throw ZkmStringPool.a("r", (Object)v31, (long)1056898093930176301L, (long)var2_2);
                                            }
                                            var27_20 /* !! */  = v30;
                                            v32 = new Object[3];
                                            v32[2] = var12_7;
                                            v32[1] = new Object[0];
                                            v32[0] = "[S2C @%d] ScreenHandlerSlotUpdate syncId=%d slot=%d item=%s count=%d rev=%d mainHand=%s%s".formatted(new Object[]{ClientComponent122.l.player.tickCount, (int)ZkmStringPool.a("\u00fd", (Object)var23_15, (long)961448947227996302L, (long)var2_2), (int)ZkmStringPool.a("\u00fd", (Object)var23_15, (long)945893524027283990L, (long)var2_2), ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var23_15, (long)1016029472492401221L, (long)var2_2).getHoverName(), (long)875559073402980625L, (long)var2_2), ZkmStringPool.a("\u00fd", (Object)var23_15, (long)1016029472492401221L, (long)var2_2).getCount(), (int)ZkmStringPool.a("\u00fd", (Object)var23_15, (long)1122079153506199338L, (long)var2_2), ZkmStringPool.a("\u00fd", (Object)ClientComponent122.l.player.getMainHandItem().getHoverName(), (long)875559073402980625L, (long)var2_2), var27_20 /* !! */ });
                                            ChatImpl.c(v32);
                                        }
                                        v33 = new Object[3];
                                        v33[2] = ZkmStringPool.a("\u00fd", (Object)var23_15, (long)1016029472492401221L, (long)var2_2);
                                        v33[1] = (int)ZkmStringPool.a("\u00fd", (Object)var23_15, (long)945893524027283990L, (long)var2_2);
                                        v33[0] = var14_8;
                                        try {
                                            try {
                                                if (!ClientComponent125.b(v33)) break block153;
                                            }
                                            catch (RuntimeException v34) {
                                                throw ZkmStringPool.a("r", (Object)v34, (long)1056898093930176301L, (long)var2_2);
                                            }
                                        }
                                        catch (RuntimeException v35) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v35, (long)1056898093930176301L, (long)var2_2);
                                            }
                                            catch (RuntimeException v36) {
                                                throw ZkmStringPool.a("r", (Object)v36, (long)1056898093930176301L, (long)var2_2);
                                            }
                                        }
                                        {
                                            var1_1.a(new Object[0]);
                                            if (PacketComponent2.b) ** GOTO lbl168
                                        }
                                        try {
                                            if (PacketComponent2.c == false) return;
lbl168:
                                            // 2 sources

                                            v37 = new Object[3];
                                            v37[2] = var12_7;
                                            v37[1] = new Object[0];
                                            v37[0] = "[S2C @%d] -> CANCELLED by SilentQueue, mainHand still=%s".formatted(new Object[]{ClientComponent122.l.player.tickCount, ZkmStringPool.a("\u00fd", (Object)ClientComponent122.l.player.getMainHandItem().getHoverName(), (long)875559073402980625L, (long)var2_2)});
                                            ChatImpl.c(v37);
                                            return;
                                        }
                                        catch (RuntimeException v38) {
                                            throw ZkmStringPool.a("r", (Object)v38, (long)1056898093930176301L, (long)var2_2);
                                        }
                                    }
                                    v39 = new Object[2];
                                    v39[1] = var4_3;
                                    v39[0] = (int)ZkmStringPool.a("\u00fd", (Object)var23_15, (long)945893524027283990L, (long)var2_2);
                                    var27_21 = PacketComponent2.b(v39);
                                    v40 = new Object[3];
                                    v40[2] = ZkmStringPool.a("\u00fd", (Object)var23_15, (long)1016029472492401221L, (long)var2_2);
                                    v40[1] = var16_9;
                                    v40[0] = (int)ZkmStringPool.a("\u00fd", (Object)var23_15, (long)945893524027283990L, (long)var2_2);
                                    var28_22 = PacketComponent2.a(v40);
                                    try {
                                        v41 = var27_21;
                                    }
                                    catch (RuntimeException v42) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v42, (long)1056898093930176301L, (long)var2_2);
                                        }
                                        catch (RuntimeException v43) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v43, (long)1056898093930176301L, (long)var2_2);
                                            }
                                            catch (RuntimeException v44) {
                                                throw ZkmStringPool.a("r", (Object)v44, (long)1056898093930176301L, (long)var2_2);
                                            }
                                        }
                                    }
                                    {
                                        if (v41 && !var28_22) break block154;
                                    }
                                    try {
                                        try {
                                            if (var27_21) break block154;
                                        }
                                        catch (RuntimeException v45) {
                                            throw ZkmStringPool.a("r", (Object)v45, (long)1056898093930176301L, (long)var2_2);
                                        }
                                    }
                                    catch (RuntimeException v46) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v46, (long)1056898093930176301L, (long)var2_2);
                                        }
                                        catch (RuntimeException v47) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v47, (long)1056898093930176301L, (long)var2_2);
                                            }
                                            catch (RuntimeException v48) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v48, (long)1056898093930176301L, (long)var2_2);
                                                }
                                                catch (RuntimeException v49) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v49, (long)1056898093930176301L, (long)var2_2);
                                                    }
                                                    catch (RuntimeException v50) {
                                                        throw ZkmStringPool.a("r", (Object)v50, (long)1056898093930176301L, (long)var2_2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    {
                                        v51 = new Object[1];
                                        v51[0] = var10_6;
                                    }
                                    if (PacketComponent2.c(v51) && PacketComponent2.a) {
                                        v52 = new Object[3];
                                        v52[2] = new Object[0];
                                        v52[1] = var20_11;
                                        v52[0] = "[Swap @%d] Unexpected slot update: slot %d = %s (not in expected queue)".formatted(new Object[]{ClientComponent122.l.player.tickCount, (int)ZkmStringPool.a("\u00fd", (Object)var23_15, (long)945893524027283990L, (long)var2_2), ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var23_15, (long)1016029472492401221L, (long)var2_2).getHoverName(), (long)875559073402980625L, (long)var2_2)});
                                        ChatImpl.f(v52);
                                    }
                                }
                                try {
                                    try {
                                        if (ClientComponent122.d == false) return;
                                    }
                                    catch (RuntimeException v53) {
                                        throw ZkmStringPool.a("r", (Object)v53, (long)1056898093930176301L, (long)var2_2);
                                    }
                                    v54 = ClientComponent122.l.player.tickCount;
                                }
                                catch (RuntimeException v55) {
                                    throw ZkmStringPool.a("r", (Object)v55, (long)1056898093930176301L, (long)var2_2);
                                }
                                var29_23 = ZkmStringPool.a("\u00fd", (Object)var23_15, (long)1122079153506199338L, (long)var2_2);
                                var30_24 = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var23_15, (long)1016029472492401221L, (long)var2_2).getHoverName(), (long)875559073402980625L, (long)var2_2);
                                var31_25 = ZkmStringPool.a("\u00fd", (Object)var23_15, (long)945893524027283990L, (long)var2_2);
                                var32_26 = v54;
                                v56 = new Object[3];
                                v56[2] = var12_7;
                                v56[1] = new Object[0];
                                v56[0] = "[Inv.Server @" + var32_26 + "] Slot: " + (int)var31_25 + ", Stack: " + (String)var30_24 + ", Revision: " + (int)var29_23;
                                ChatImpl.c(v56);
                                return;
                            }
                            var27_20 /* !! */  = var1_1.c;
                            try {
                                if (!(var27_20 /* !! */  instanceof ClientboundContainerSetSlotPacket)) break block155;
                            }
                            catch (RuntimeException v57) {
                                throw ZkmStringPool.a("r", (Object)v57, (long)1056898093930176301L, (long)var2_2);
                            }
                            var24_13 = (ClientboundContainerSetSlotPacket)var27_20 /* !! */ ;
                            try {
                                v58 = ZkmStringPool.a("\u00fd", (Object)var24_13, (long)961448947227996302L, (long)var2_2);
                            }
                            catch (RuntimeException v59) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v59, (long)1056898093930176301L, (long)var2_2);
                                }
                                catch (RuntimeException v60) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v60, (long)1056898093930176301L, (long)var2_2);
                                    }
                                    catch (RuntimeException v61) {
                                        throw ZkmStringPool.a("r", (Object)v61, (long)1056898093930176301L, (long)var2_2);
                                    }
                                }
                            }
                            {
                                if (v58 == ClientComponent122.l.player.inventoryMenu.containerId) break block155;
                                if (PacketComponent2.b) ** GOTO lbl279
                            }
                            try {
                                if (PacketComponent2.c == false) return;
lbl279:
                                // 2 sources

                                v62 = new Object[3];
                                v62[2] = new Object[0];
                                v62[1] = var20_11;
                                v62[0] = "[S2C @%d] ScreenHandlerSlotUpdate WRONG_SYNCID syncId=%d (expected=%d) slot=%d item=%s count=%d".formatted(new Object[]{ClientComponent122.l.player.tickCount, (int)ZkmStringPool.a("\u00fd", (Object)var24_13, (long)961448947227996302L, (long)var2_2), ClientComponent122.l.player.inventoryMenu.containerId, (int)ZkmStringPool.a("\u00fd", (Object)var24_13, (long)945893524027283990L, (long)var2_2), ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var24_13, (long)1016029472492401221L, (long)var2_2).getHoverName(), (long)875559073402980625L, (long)var2_2), ZkmStringPool.a("\u00fd", (Object)var24_13, (long)1016029472492401221L, (long)var2_2).getCount()});
                                ChatImpl.f(v62);
                                return;
                            }
                            catch (RuntimeException v63) {
                                throw ZkmStringPool.a("r", (Object)v63, (long)1056898093930176301L, (long)var2_2);
                            }
                        }
                        var27_20 /* !! */  = var1_1.c;
                        try {
                            if (!(var27_20 /* !! */  instanceof ClientboundSetPlayerInventoryPacket)) break block156;
                        }
                        catch (RuntimeException v64) {
                            throw ZkmStringPool.a("r", (Object)v64, (long)1056898093930176301L, (long)var2_2);
                        }
                        var25_19 = (ClientboundSetPlayerInventoryPacket)var27_20 /* !! */ ;
                        try {
                            v65 = PacketComponent2.b;
                        }
                        catch (RuntimeException v66) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v66, (long)1056898093930176301L, (long)var2_2);
                            }
                            catch (RuntimeException v67) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v67, (long)1056898093930176301L, (long)var2_2);
                                }
                                catch (RuntimeException v68) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v68, (long)1056898093930176301L, (long)var2_2);
                                    }
                                    catch (RuntimeException v69) {
                                        throw ZkmStringPool.a("r", (Object)v69, (long)1056898093930176301L, (long)var2_2);
                                    }
                                }
                            }
                        }
                        {
                            if (v65) break block157;
                            v70 = PacketComponent2.c;
                        }
                        if (!v70) break block160;
                    }
                    try {
                        v71 = ClientComponent122.l.player.tickCount <= this.b ? " [PICKUP-LAND]" : "";
                    }
                    catch (RuntimeException v72) {
                        throw ZkmStringPool.a("r", (Object)v72, (long)1056898093930176301L, (long)var2_2);
                    }
                    var27_20 /* !! */  = v71;
                    v73 = new Object[3];
                    v73[2] = new Object[0];
                    v73[1] = var20_11;
                    v73[0] = "[S2C @%d] SetPlayerInventory slot=%d item=%s count=%d mainHand=%s (BYPASSES SilentQueue!)%s".formatted(new Object[]{ClientComponent122.l.player.tickCount, (int)ZkmStringPool.a("\u00fd", (Object)var25_19, (long)916429874794848394L, (long)var2_2), ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var25_19, (long)942867378885427636L, (long)var2_2).getHoverName(), (long)875559073402980625L, (long)var2_2), ZkmStringPool.a("\u00fd", (Object)var25_19, (long)942867378885427636L, (long)var2_2).getCount(), ZkmStringPool.a("\u00fd", (Object)ClientComponent122.l.player.getMainHandItem().getHoverName(), (long)875559073402980625L, (long)var2_2), var27_20 /* !! */ });
                    ChatImpl.f(v73);
                }
                v74 = new Object[3];
                v74[2] = ZkmStringPool.a("\u00fd", (Object)var25_19, (long)942867378885427636L, (long)var2_2);
                v74[1] = (int)ZkmStringPool.a("\u00fd", (Object)var25_19, (long)916429874794848394L, (long)var2_2);
                v74[0] = var6_4;
                try {
                    try {
                        if (ClientComponent125.d(v74) == false) return;
                    }
                    catch (RuntimeException v75) {
                        throw ZkmStringPool.a("r", (Object)v75, (long)1056898093930176301L, (long)var2_2);
                    }
                    var1_1.a(new Object[0]);
                    v76 = PacketComponent2.b;
                }
                catch (RuntimeException v77) {
                    throw ZkmStringPool.a("r", (Object)v77, (long)1056898093930176301L, (long)var2_2);
                }
                try {
                    if (!v76) {
                    }
                    ** GOTO lbl352
                }
                catch (RuntimeException v78) {
                    throw ZkmStringPool.a("r", (Object)v78, (long)1056898093930176301L, (long)var2_2);
                }
                try {
                    if (PacketComponent2.c == false) return;
lbl352:
                    // 2 sources

                    v79 = new Object[3];
                    v79[2] = var12_7;
                    v79[1] = new Object[0];
                    v79[0] = "[S2C @%d] -> SetPlayerInventory CANCELLED by SilentQueue, mainHand still=%s".formatted(new Object[]{ClientComponent122.l.player.tickCount, ZkmStringPool.a("\u00fd", (Object)ClientComponent122.l.player.getMainHandItem().getHoverName(), (long)875559073402980625L, (long)var2_2)});
                    ChatImpl.c(v79);
                    return;
                }
                catch (RuntimeException v80) {
                    throw ZkmStringPool.a("r", (Object)v80, (long)1056898093930176301L, (long)var2_2);
                }
            }
            var27_20 /* !! */  = var1_1.c;
            try {
                v81 = var27_20 /* !! */  instanceof ClientboundContainerSetContentPacket;
            }
            catch (RuntimeException v82) {
                throw ZkmStringPool.a("r", (Object)v82, (long)1056898093930176301L, (long)var2_2);
            }
            if (v81 == false) return;
            var26_17 = (ClientboundContainerSetContentPacket)var27_20 /* !! */ ;
            try {
                if (!PacketComponent2.b) {
                }
                ** GOTO lbl383
            }
            catch (RuntimeException v83) {
                throw ZkmStringPool.a("r", (Object)v83, (long)1056898093930176301L, (long)var2_2);
            }
            try {
                try {
                    if (PacketComponent2.c) {
                    }
                    break block158;
                }
                catch (RuntimeException v84) {
                    throw ZkmStringPool.a("r", (Object)v84, (long)1056898093930176301L, (long)var2_2);
                }
lbl383:
                // 2 sources

                v85 = new Object[3];
                v85[2] = new Object[0];
                v85[1] = var20_11;
                v85[0] = "[S2C @%d] InventoryS2CPacket syncId=%d stacks=%d".formatted(new Object[]{ClientComponent122.l.player.tickCount, (int)ZkmStringPool.a("\u00fd", (Object)var26_17, (long)828539014765473902L, (long)var2_2), ZkmStringPool.a("\u00fd", (Object)var26_17, (long)1132266970003829950L, (long)var2_2).size()});
                ChatImpl.f(v85);
            }
            catch (RuntimeException v86) {
                throw ZkmStringPool.a("r", (Object)v86, (long)1056898093930176301L, (long)var2_2);
            }
        }
        try {
            v87 = ZkmStringPool.a("\u00fd", (Object)var26_17, (long)828539014765473902L, (long)var2_2);
        }
        catch (RuntimeException v88) {
            throw ZkmStringPool.a("r", (Object)v88, (long)1056898093930176301L, (long)var2_2);
        }
        if (v87 != false) return;
        v89 = new Object[2];
        v89[1] = ZkmStringPool.a("\u00fd", (Object)var26_17, (long)1132266970003829950L, (long)var2_2);
        v89[0] = var18_10;
        ClientComponent125.d(v89);
    }

    @EventHandler(priority=-10000)
    public void a(ClientComponent8 clientComponent8) {
        long l;
        long l2 = l = e ^ 0x45F7F676B4FCL;
        long l3 = l2 ^ 0x1C85348CDD7FL;
        long l4 = l2 ^ 0x680C246AE3E6L;
        long l5 = l2 ^ 0x64CFC50FF435L;
        long l6 = l2 ^ 0x127E4A4EE3B8L;
        try {
            if (clientComponent8.b != SequentialVanillaMode.Sequential) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)1678112929055557326L, (long)l);
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            if (!ClientComponent80.a(objectArray)) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)1678112929055557326L, (long)l);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        PacketComponent2.g(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        PacketComponent2.d(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        SlotComponent2.f(objectArray3);
    }

    static {
        e = 5771403503003L;
        h = new HashMap(13);
        d = false;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

