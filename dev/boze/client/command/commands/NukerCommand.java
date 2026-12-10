/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.world.level.block.Block
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.ArgumentTypeImpl4;
import dev.boze.client.command.arguments.ArgumentTypeImpl5;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.misc.Nuker;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.level.block.Block;

public class NukerCommand
extends ClientComponent4 {
    private static final long f = 99740390688851L;
    private static final Map i = new HashMap(13);

    public NukerCommand() {
        super("nuker", "Nuker", "Manage Nuker filter blocks", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ArgumentTypeImpl4.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/e1.c>";
        literalArgumentBuilder.then(NukerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e1.c>"}).then(NukerCommand.a(objectArray2).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x3A2A0A4CC70AL;
            long l3 = l2 ^ 0x15DE2AD5589EL;
            long l4 = l2 ^ 0x4D253B38C7DL;
            long l5 = l2 ^ 0x56E7D1A70BFFL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "block";
                objectArray[0] = commandContext;
                Block block = ArgumentTypeImpl4.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Added " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)5526519374408861441L, (long)l));
                this.d(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l5;
                objectArray3[0] = ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)5526519374408861441L, (long)l);
                Nuker.x.ae.h(objectArray3);
                Nuker.x.ae.a();
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l3;
                objectArray[0] = "Block not found!";
                ChatImpl.h(objectArray);
                return 0;
            }
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ArgumentTypeImpl5.a(new Object[]{Nuker.x.ae});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/e1.c>";
        literalArgumentBuilder.then(NukerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e1.c>"}).then(NukerCommand.a(objectArray3).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x66B043AC02ADL;
            long l3 = l2 ^ 0x58481A5349DAL;
            long l4 = l2 ^ 0x5B4BF9BC9E00L;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "block";
                objectArray[0] = commandContext;
                Block block = ArgumentTypeImpl5.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l3;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Removed " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)-8568810167639702874L, (long)l));
                this.d(objectArray2);
                Nuker.x.ae.i(new Object[]{ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)-8568810167639702874L, (long)l)});
                Nuker.x.ae.a();
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l4;
                objectArray[1] = new Object[0];
                objectArray[0] = "Block not found!";
                this.f(objectArray);
                return 0;
            }
        })));
        literalArgumentBuilder.then(NukerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e1.c>"}).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x34BA861BCD21L;
            long l3 = l2 ^ 0xA42DFE48656L;
            long l4 = l2 ^ 0x70CC0313E9C3L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Blocks: " + Nuker.x.ae.a(new Object[0]).size();
            this.d(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = Nuker.x.ae.a(new Object[0]).stream().map(block -> {
                long l = f ^ 0x6CD87C5FF647L;
                return ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)9079101703519172172L, (long)l);
            }).toList();
            ChatImpl.l(objectArray2);
            return 1;
        }));
        literalArgumentBuilder.then(NukerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e1.c>"}).executes(commandContext -> {
            long l = f ^ 0x2E62D959CD1CL;
            long l2 = l ^ 0x109A80A6866BL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all blocks...";
            this.d(objectArray);
            Nuker.x.ae.b(new Object[0]);
            return 1;
        }));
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

