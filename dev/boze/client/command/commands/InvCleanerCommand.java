/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.commands.SharedSuggestionProvider
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.world.item.Item
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.ItemListOption2;
import dev.boze.client.systems.modules.misc.InvCleaner;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

public class InvCleanerCommand
extends ClientComponent4 {
    private static final long f = 29038182557356L;
    private static final Map i = new HashMap(13);

    public InvCleanerCommand() {
        super("invcleaner", "InvCleaner", "Manage InvCleaner trash items", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eR.c>";
        literalArgumentBuilder.then(InvCleanerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eR.c>"}).then(InvCleanerCommand.a(objectArray2).suggests(InvCleanerCommand::a).executes(commandContext -> {
            Item item;
            long l;
            long l2;
            long l3;
            long l4;
            block10: {
                long l5 = l4 = f ^ 0x3F645B1EC808L;
                l3 = l5 ^ 0x4241850EBA5AL;
                l2 = l5 ^ 0x414266E16D80L;
                long l6 = l5 ^ 0x293FC87A4BC6L;
                l = l5 ^ 0x7049C44C1283L;
                String string = StringArgumentType.getString((CommandContext)commandContext, (String)"item").trim();
                CallSite callSite = ZkmStringPool.a("r", (long)-6150733375388672819L, (long)l4);
                Object[] objectArray = new Object[2];
                objectArray[1] = l6;
                objectArray[0] = string;
                item = ItemListOption2.a(objectArray);
                
                if (callSite == false) return 0;
            
                {
                    if (item != null) break block10;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l3;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Item not found: " + string;
                this.f(objectArray2);
                return 0;
            }
            
            Object[] objectArray = new Object[2];
            objectArray[1] = item;
            objectArray[0] = l;
            if (InvCleaner.x.C.h(objectArray)) {
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l2;
                objectArray3[1] = new Object[0];
                objectArray3[0] = "Added " + ItemListOption2.a(item);
                this.d(objectArray3);
                return 1;
            }
        
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Item already in the list";
            this.f(objectArray);
            return 1;
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.greedyString();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eR.c>";
        literalArgumentBuilder.then(InvCleanerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eR.c>"}).then(InvCleanerCommand.a(objectArray3).suggests((commandContext, suggestionsBuilder) -> SharedSuggestionProvider.suggest((Iterable)InvCleaner.x.C.b(new Object[0]), (SuggestionsBuilder)suggestionsBuilder)).executes(this::lambda$build$2)));
        literalArgumentBuilder.then(InvCleanerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eR.c>"}).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x51174C35DE54L;
            long l3 = l2 ^ 0x2F3171CA7BDCL;
            long l4 = l2 ^ 0x55BFAD3D1449L;
            List list = InvCleaner.x.C.b(new Object[0]);
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Items: " + list.size();
            this.d(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = list;
            ChatImpl.l(objectArray2);
            return 1;
        }));
        literalArgumentBuilder.then(InvCleanerCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eR.c>"}).executes(commandContext -> {
            long l = f ^ 0x277AEFDF7C3CL;
            long l2 = l ^ 0x595CD220D9B4L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all items...";
            this.d(objectArray);
            InvCleaner.x.C.c(new Object[0]);
            return 1;
        }));
    }

    private static CompletableFuture a(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest((Iterable)BuiltInRegistries.ITEM.stream().map(ItemListOption2::a).collect(Collectors.toList()), (SuggestionsBuilder)suggestionsBuilder);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$2(CommandContext var1_1) {
        block7: {
            v0 = var2_2 = InvCleanerCommand.f ^ 3927190937609L;
            var4_3 = v0 ^ 62213659840346L;
            var6_4 = v0 ^ 138213711512961L;
            var8_5 = v0 ^ 139326604333659L;
            var11_6 = StringArgumentType.getString((CommandContext)var1_1, (String)"item").trim();
            var10_7 = ZkmStringPool.a("r", (long)4633286849254168830L, (long)var2_2);
            
            if (var10_7 != false) break block7;
        
            {
                v3 = new Object[2];
                v3[1] = var4_3;
                v3[0] = var11_6;
                if (!InvCleaner.x.C.k(v3)) ** GOTO lbl30
            }
            v4 = new Object[3];
            v4[2] = var6_4;
            v4[1] = new Object[0];
            v4[0] = "Removed " + var11_6;
            this.d(v4);
        }
        
        if (var10_7 == false) return 1;
lbl30:
        // 2 sources

        v5 = new Object[3];
        v5[2] = var8_5;
        v5[1] = new Object[0];
        v5[0] = var11_6 + " is not in the list";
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

