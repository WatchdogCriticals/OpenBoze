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
import dev.boze.client.systems.modules.misc.Scaffold;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.level.block.Block;

public class ScaffoldCommand
extends ClientComponent4 {
    private static final long f = 55121544315784L;
    private static final Map i = new HashMap(13);

    public ScaffoldCommand() {
        super("scaffold", "Scaffold", "Manage Scaffold filter blocks", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ArgumentTypeImpl4.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fk.c>";
        literalArgumentBuilder.then(ScaffoldCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fk.c>"}).then(ScaffoldCommand.a(objectArray2).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x65B96B80BAAEL;
            long l3 = l2 ^ 0x22DA29862EE1L;
            long l4 = l2 ^ 0x33D650E0FA02L;
            long l5 = l2 ^ 0x61E3D2F47D80L;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "block";
                objectArray[0] = commandContext;
                Block block = ArgumentTypeImpl4.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Added " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)4237063797164421502L, (long)l));
                this.d(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l5;
                objectArray3[0] = ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)4237063797164421502L, (long)l);
                Scaffold.x.L.h(objectArray3);
                Scaffold.x.L.a();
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
        objectArray3[1] = ArgumentTypeImpl5.a(new Object[]{Scaffold.x.L});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fk.c>";
        literalArgumentBuilder.then(ScaffoldCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fk.c>"}).then(ScaffoldCommand.a(objectArray3).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x31597CDB8860L;
            long l3 = l2 ^ 0x673647BBC8CCL;
            long l4 = l2 ^ 0x6435A4541F16L;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "block";
                objectArray[0] = commandContext;
                Block block = ArgumentTypeImpl5.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l3;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Removed " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)577384286504354736L, (long)l));
                this.d(objectArray2);
                Scaffold.x.L.i(new Object[]{ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)577384286504354736L, (long)l)});
                Scaffold.x.L.a();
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
        literalArgumentBuilder.then(ScaffoldCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fk.c>"}).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x5BDF363F42D2L;
            long l3 = l2 ^ 0xDB00D5F027EL;
            long l4 = l2 ^ 0x773ED1A86DEBL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Blocks: " + Scaffold.x.L.a(new Object[0]).size();
            this.d(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = Scaffold.x.L.a(new Object[0]).stream().map(block -> {
                long l = f ^ 0x2A032E0763C5L;
                return ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)-2042843498484275179L, (long)l);
            }).toList();
            ChatImpl.l(objectArray2);
            return 1;
        }));
        literalArgumentBuilder.then(ScaffoldCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fk.c>"}).executes(commandContext -> {
            long l = f ^ 0xE977C3D538AL;
            long l2 = l ^ 0x58F8475D1326L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all blocks...";
            this.d(objectArray);
            Scaffold.x.L.b(new Object[0]);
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

