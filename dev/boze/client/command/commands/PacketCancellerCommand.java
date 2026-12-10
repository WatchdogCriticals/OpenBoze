/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.ArgumentTypeImpl13;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IncomingOutgoingMode;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.misc.PacketCanceller;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class PacketCancellerCommand
extends ClientComponent4 {
    private static final long f = 106651291020046L;
    private static final Map i = new HashMap(13);

    public PacketCancellerCommand() {
        super("packetcanceller", "PacketCanceller", "Manage cancelled packets", new String[0]);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void c(Object[] objectArray) {
        block4: {
            long l = (Long)objectArray[0];
            LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = ArgumentTypeImpl13.a(new Object[]{IncomingOutgoingMode.INCOMING});
            objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>";
            literalArgumentBuilder.then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).then(PacketCancellerCommand.a(objectArray2).executes(commandContext -> {
                long l;
                long l2 = l = f ^ 0x775FC288CB32L;
                long l3 = l2 ^ 0x62E2CCCF37FBL;
                long l4 = l2 ^ 0x73EEB5A9E318L;
                long l5 = l2 ^ 0x597432D15F32L;
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "packet";
                    objectArray[0] = commandContext;
                    String string = ArgumentTypeImpl13.b(objectArray);
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l4;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "Added " + string;
                    this.d(objectArray2);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = string;
                    objectArray3[0] = l5;
                    PacketCanceller.x.y.h(objectArray3);
                    PacketCanceller.x.y.h(new Object[0]);
                    return 1;
                }
                catch (Exception exception) {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = new Object[0];
                    objectArray[1] = l3;
                    objectArray[0] = "Packet not found!";
                    ChatImpl.h(objectArray);
                    return 0;
                }
            }))));
            CallSite callSite = ZkmStringPool.a("r", (long)4598035099493132157L, (long)l);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = ArgumentTypeImpl13.a(new Object[]{IncomingOutgoingMode.OUTGOING});
            objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>";
            literalArgumentBuilder.then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).then(PacketCancellerCommand.a(objectArray3).executes(commandContext -> {
                long l;
                long l2 = l = f ^ 0x1415F7CFE2DFL;
                long l3 = l2 ^ 0x1A8F9881E16L;
                long l4 = l2 ^ 0x10A480EECAF5L;
                long l5 = l2 ^ 0x3A3E079676DFL;
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "packet";
                    objectArray[0] = commandContext;
                    String string = ArgumentTypeImpl13.b(objectArray);
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l4;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "Added " + string;
                    this.d(objectArray2);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = string;
                    objectArray3[0] = l5;
                    PacketCanceller.x.z.h(objectArray3);
                    PacketCanceller.x.z.h(new Object[0]);
                    return 1;
                }
                catch (Exception exception) {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = new Object[0];
                    objectArray[1] = l3;
                    objectArray[0] = "Packet not found!";
                    ChatImpl.h(objectArray);
                    return 0;
                }
            }))));
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = ArgumentTypeImpl13.a(new Object[]{IncomingOutgoingMode.INCOMING});
            objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>";
            literalArgumentBuilder.then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).then(PacketCancellerCommand.a(objectArray4).executes(commandContext -> {
                long l;
                long l2 = l = f ^ 0x55E233D470FL;
                long l3 = l2 ^ 0x1EF541C6F25L;
                long l4 = l2 ^ 0x2ECB7F3B8FFL;
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "packet";
                    objectArray[0] = commandContext;
                    String string = ArgumentTypeImpl13.b(objectArray);
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l3;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "Removed " + string;
                    this.d(objectArray2);
                    PacketCanceller.x.y.i(new Object[]{string});
                    PacketCanceller.x.y.h(new Object[0]);
                    return 1;
                }
                catch (Exception exception) {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l4;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "Packet not found!";
                    this.f(objectArray);
                    return 0;
                }
            }))));
            CallSite callSite2 = callSite;
            
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = ArgumentTypeImpl13.a(new Object[]{IncomingOutgoingMode.OUTGOING});
            objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>";
            literalArgumentBuilder.then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).then(PacketCancellerCommand.a(objectArray5).executes(commandContext -> {
                long l;
                long l2 = l = f ^ 0x3C1087554F3L;
                long l3 = l2 ^ 0x7707F547CD9L;
                long l4 = l2 ^ 0x4739CBBAB03L;
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "packet";
                    objectArray[0] = commandContext;
                    String string = ArgumentTypeImpl13.b(objectArray);
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l3;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "Removed " + string;
                    this.d(objectArray2);
                    PacketCanceller.x.z.i(new Object[]{string});
                    PacketCanceller.x.z.h(new Object[0]);
                    return 1;
                }
                catch (Exception exception) {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l4;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "Packet not found!";
                    this.f(objectArray);
                    return 0;
                }
            }))));
            literalArgumentBuilder.then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).executes(commandContext -> {
                long l;
                long l2 = l = f ^ 0x5FB4B55D2BC9L;
                long l3 = l2 ^ 0x5B05C27C03E3L;
                long l4 = l2 ^ 0x218B1E8B6C76L;
                Object[] objectArray = new Object[3];
                objectArray[2] = l3;
                objectArray[1] = new Object[0];
                objectArray[0] = "Incoming Packets: " + PacketCanceller.x.y.b(new Object[0]).size();
                this.d(objectArray);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = PacketCanceller.x.y.a(new Object[0]);
                ChatImpl.l(objectArray2);
                return 1;
            })));
            literalArgumentBuilder.then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).executes(commandContext -> {
                long l;
                long l2 = l = f ^ 0xE46AD94893BL;
                long l3 = l2 ^ 0xAF7DAB5A111L;
                long l4 = l2 ^ 0x70790642CE84L;
                Object[] objectArray = new Object[3];
                objectArray[2] = l3;
                objectArray[1] = new Object[0];
                objectArray[0] = "Outgoing Packets: " + PacketCanceller.x.z.b(new Object[0]).size();
                this.d(objectArray);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = PacketCanceller.x.z.a(new Object[0]);
                ChatImpl.l(objectArray2);
                return 1;
            })));
            literalArgumentBuilder.then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).executes(commandContext -> {
                long l = f ^ 0x47DEE3F57628L;
                long l2 = l ^ 0x436F94D45E02L;
                Object[] objectArray = new Object[3];
                objectArray[2] = l2;
                objectArray[1] = new Object[0];
                objectArray[0] = "Clearing all incoming packets...";
                this.d(objectArray);
                PacketCanceller.x.y.c(new Object[0]);
                return 1;
            })));
            literalArgumentBuilder.then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).then(PacketCancellerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e3.c>"}).executes(commandContext -> {
                long l = f ^ 0x620A4510B58AL;
                long l2 = l ^ 0x66BB32319DA0L;
                Object[] objectArray = new Object[3];
                objectArray[2] = l2;
                objectArray[1] = new Object[0];
                objectArray[0] = "Clearing all outgoing packets...";
                this.d(objectArray);
                PacketCanceller.x.z.c(new Object[0]);
                return 1;
            })));
            CallSite callSite3 = ZkmStringPool.a("r", (long)4406043981406070445L, (long)l);
            if (l >= 0L) {
                void var5_5;
                if (callSite3 == false) break block4;
                callSite3 = ++var5_5;
            }
            ZkmStringPool.a("r", (int)callSite3, (long)4452171211606950445L, (long)l);
        
        }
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

