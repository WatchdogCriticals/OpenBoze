/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.legit.ChestStealer;
import java.util.HashMap;
import java.util.Map;

public class ChestStealerCommand
extends ClientComponent4 {
    private static final long f = 81077799833617L;
    private static final Map i = new HashMap(13);

    public ChestStealerCommand() {
        super("cheststealer", "ChestStealer", "Manage ChestStealer filter list", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ew.c>";
        literalArgumentBuilder.then(ChestStealerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ew.c>"}).then(ChestStealerCommand.a(objectArray2).executes(this::lambda$build$0)));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.greedyString();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ew.c>";
        literalArgumentBuilder.then(ChestStealerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ew.c>"}).then(ChestStealerCommand.a(objectArray3).executes(this::lambda$build$1)));
        literalArgumentBuilder.then(ChestStealerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ew.c>"}).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x79C7B2B3D757L;
            long l3 = l2 ^ 0x543410B74462L;
            long l4 = l2 ^ 0x2EBACC402BF7L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Names: " + ChestStealer.x.H.a(new Object[0]).size();
            this.d(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = ChestStealer.x.H.a(new Object[0]);
            ChatImpl.l(objectArray2);
            return 1;
        }));
        literalArgumentBuilder.then(ChestStealerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ew.c>"}).executes(commandContext -> {
            long l = f ^ 0x14BEEAE7DC1L;
            long l2 = l ^ 0x2CB84CAAEEF4L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all names...";
            this.d(objectArray);
            ChestStealer.x.H.b(new Object[0]);
            return 1;
        }));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$1(CommandContext var1_1) {
        block7: {
            v0 = var2_2 = ChestStealerCommand.f ^ 131143562251626L;
            var4_3 = v0 ^ 99736110882399L;
            var6_4 = v0 ^ 98640309389701L;
            var9_5 = StringArgumentType.getString((CommandContext)var1_1, (String)"name");
            var8_6 = ZkmStringPool.a("r", (long)1986820632290050848L, (long)var2_2);
            
            if (var8_6 != false) break block7;
        
            {
                if (!ChestStealer.x.H.i(new Object[]{var9_5})) ** GOTO lbl25
            }
            v3 = new Object[3];
            v3[2] = var4_3;
            v3[1] = new Object[0];
            v3[0] = "Removed " + var9_5;
            this.d(v3);
        }
        
        if (var8_6 == false) return 1;
lbl25:
        // 2 sources

        v4 = new Object[3];
        v4[2] = var6_4;
        v4[1] = new Object[0];
        v4[0] = "Name not found!";
        this.f(v4);
        return 1;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block7: {
            v0 = var2_2 = ChestStealerCommand.f ^ 11651507914627L;
            var4_3 = v0 ^ 43342427133110L;
            var6_4 = v0 ^ 40031546164076L;
            var8_5 = v0 ^ 103769180690124L;
            var11_6 = StringArgumentType.getString((CommandContext)var1_1, (String)"name");
            var10_7 = ZkmStringPool.a("r", (long)-3351831474849707575L, (long)var2_2);
            
            if (var10_7 != false) break block7;
        
            {
                v3 = new Object[2];
                v3[1] = var8_5;
                v3[0] = var11_6;
                if (!ChestStealer.x.H.h(v3)) ** GOTO lbl30
            }
            v4 = new Object[3];
            v4[2] = var4_3;
            v4[1] = new Object[0];
            v4[0] = "Added " + var11_6;
            this.d(v4);
        }
        
        if (var10_7 == false) return 1;
lbl30:
        // 2 sources

        v5 = new Object[3];
        v5[2] = var6_4;
        v5[1] = new Object[0];
        v5[0] = "Name not found!";
        this.f(v5);
        return 1;
    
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

