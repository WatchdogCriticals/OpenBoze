/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.client.multiplayer.ServerList
 *  net.minecraft.commands.SharedSuggestionProvider
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.command.arguments.MacroArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent103;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.gui.components.ConfigComponent1;
import dev.boze.client.utils.data.ClientData34;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.commands.SharedSuggestionProvider;

public class ServerMacroCommand
extends ClientComponent4 {
    private static final SuggestionProvider f;
    private static final SuggestionProvider g;
    private static final long h;
    private static final Map m;

    public ServerMacroCommand() {
        super("servermacro", "ServerMacro", "Link macros to servers for auto-running on join", new String[]{"sm"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(ServerMacroCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fo.c>"}).executes(commandContext -> {
            Map map;
            long l;
            long l2;
            block15: {
                Map map2;
                l2 = h ^ 0x2198BDA2F20CL;
                l = l2 ^ 0x5DC431BFB896L;
                map = ConfigComponent1.b.a(new Object[0]);
                CallSite callSite = ZkmStringPool.a("r", (long)9201461051085769179L, (long)l2);
                
                map2 = map;
            
                {
                    if (!map2.isEmpty()) break block15;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "No server macro links configured";
                this.d(objectArray);
                return 1;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Server Macro links:";
            this.d(objectArray);
            Iterator iterator = map.entrySet().iterator();
            while (iterator.hasNext()) {
                String string;
                int n;
                Map.Entry entry = iterator.next();
                
                
                n = ((ClientData34)entry.getValue()).bI();
            
            
                {
                    string = n > 0 ? " (delay: " + ((ClientData34)entry.getValue()).bI() + "s)" : "";
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l;
                objectArray2[1] = new Object[]{entry.getKey(), ((ClientData34)entry.getValue()).bH(), string};
                objectArray2[0] = " - (highlight)%s(default) -> macro (highlight)%s(default)%s";
                this.d(objectArray2);
            }
            return 1;
        }));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = MacroArgument.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fo.c>";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.word();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fo.c>";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = IntegerArgumentType.integer((int)0);
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fo.c>";
        literalArgumentBuilder.then(ServerMacroCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fo.c>"}).then(ServerMacroCommand.a(objectArray2).then(((RequiredArgumentBuilder)ServerMacroCommand.a(objectArray3).suggests(f).executes(commandContext -> {
            long l = h ^ 0x2BD05C657FA1L;
            long l2 = l ^ 0x609228802463L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "macro";
            objectArray[0] = commandContext;
            ClientComponent103 clientComponent103 = MacroArgument.a(objectArray);
            String string = StringArgumentType.getString((CommandContext)commandContext, (String)"server");
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l2;
            objectArray2[2] = 0;
            objectArray2[1] = string;
            objectArray2[0] = clientComponent103;
            return this.a(objectArray2);
        })).then(ServerMacroCommand.a(objectArray4).executes(commandContext -> {
            long l = h ^ 0x69351BCCBE44L;
            long l2 = l ^ 0x22776F29E586L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "macro";
            objectArray[0] = commandContext;
            ClientComponent103 clientComponent103 = MacroArgument.a(objectArray);
            String string = StringArgumentType.getString((CommandContext)commandContext, (String)"server");
            int n = IntegerArgumentType.getInteger((CommandContext)commandContext, (String)"delay");
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l2;
            objectArray2[2] = n;
            objectArray2[1] = string;
            objectArray2[0] = clientComponent103;
            return this.a(objectArray2);
        })))));
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = StringArgumentType.word();
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fo.c>";
        literalArgumentBuilder.then(ServerMacroCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fo.c>"}).then(ServerMacroCommand.a(objectArray5).suggests(g).executes(commandContext -> {
            ConfigComponent1 configComponent1;
            String string;
            String string2;
            long l;
            long l2;
            block7: {
                block8: {
                    long l3;
                    long l4 = l3 = h ^ 0x57DE46D02691L;
                    long l5 = l4 ^ 0x28812922BBD1L;
                    l2 = l4 ^ 0x2B82CACD6C0BL;
                    long l6 = l4 ^ 0x5BF5D18138A9L;
                    l = l4 ^ 0x193DB8B2713L;
                    string2 = StringArgumentType.getString((CommandContext)commandContext, (String)"server");
                    CallSite callSite = ZkmStringPool.a("r", (long)-6111562446126867130L, (long)l3);
                    Object[] objectArray = new Object[2];
                    objectArray[1] = string2;
                    objectArray[0] = l6;
                    string = ConfigComponent1.a(objectArray);
                    
                    configComponent1 = ConfigComponent1.b;
                    if (callSite == false) break block7;
                
                    {
                        if (configComponent1.a(new Object[0]).containsKey(string)) break block8;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l5;
                    objectArray2[1] = new Object[]{string};
                    objectArray2[0] = "No macro link found for (highlight)%s";
                    this.f(objectArray2);
                    return 1;
                }
                configComponent1 = ConfigComponent1.b;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = string2;
            configComponent1.d(objectArray);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l2;
            objectArray3[1] = new Object[]{string};
            objectArray3[0] = "Unlinked macro from (highlight)%s";
            this.d(objectArray3);
            return 1;
        })));
    }

    private int a(Object[] objectArray) {
        Object object;
        String string;
        long l;
        ClientComponent103 clientComponent103;
        block4: {
            block3: {
                int n;
                block2: {
                    clientComponent103 = (ClientComponent103)objectArray[0];
                    String string2 = (String)objectArray[1];
                    int n2 = (Integer)objectArray[2];
                    long l2 = (Long)objectArray[3];
                    long l3 = l2 = h ^ l2;
                    long l4 = l3 ^ 0x5D046F135F30L;
                    l = l3 ^ 0x2F0CB39498E6L;
                    long l5 = l3 ^ 0x5F7BA8D8CC44L;
                    CallSite callSite = ZkmStringPool.a("r", (long)6713722931843794329L, (long)l2);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = string2;
                    objectArray2[0] = l5;
                    string = ConfigComponent1.a(objectArray2);
                    Object[] objectArray3 = new Object[4];
                    objectArray3[3] = n2;
                    objectArray3[2] = clientComponent103.a();
                    objectArray3[1] = l4;
                    objectArray3[0] = string2;
                    ConfigComponent1.b.c(objectArray3);
                    CallSite callSite2 = callSite;
                    
                    n = n2;
                    if (callSite2 != false) break block2;
                    if (n <= 0) break block3;
                
                    n = n2;
                }
                object = " with (highlight)" + n + "s(default) delay";
                break block4;
            }
            object = "";
        }
        String string3 = object;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l;
        objectArray4[1] = new Object[]{clientComponent103.a(), string, string3};
        objectArray4[0] = "Linked macro (highlight)%s(default) to (highlight)%s(default)%s";
        this.d(objectArray4);
        return 1;
    }

    static {
        h = 26466853882302L;
        m = new HashMap(13);
        f = (commandContext, suggestionsBuilder) -> {
            LinkedHashSet<String> linkedHashSet;
            long l;
            long l2;
            block27: {
                boolean bl;
                String string;
                ServerData serverData;
                l2 = h ^ 0x5D6E76C1A61L;
                l = l2 ^ 0x9FD703D0459L;
                linkedHashSet = new LinkedHashSet<String>();
                CallSite callSite = ZkmStringPool.a("r", (long)-7503264859291541066L, (long)l2);
                
                serverData = l.getCurrentServer();
            
                {
                    if (serverData == null) break block27;
                }
                
                string = ServerMacroCommand.l.getCurrentServer().ip;
            
                {
                    if (string == null) break block27;
                }
                
                bl = ServerMacroCommand.l.getCurrentServer().ip.isEmpty();
            
                {
                    if (bl) break block27;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = ServerMacroCommand.l.getCurrentServer().ip;
                objectArray[0] = l;
                linkedHashSet.add(ConfigComponent1.a(objectArray));
            }
            ServerList serverList = new ServerList(l);
            serverList.load();
            int n = 0;
            while (true) {
                block28: {
                    if (n >= serverList.size()) {
                        linkedHashSet.addAll(ConfigComponent1.b.a(new Object[0]).keySet());
                        return SharedSuggestionProvider.suggest(linkedHashSet, (SuggestionsBuilder)suggestionsBuilder);
                    }
                    String string = serverList.get((int)n).ip;
                    
                    
                    if (string == null) break block28;
                
                
                    {
                        if (string.isEmpty()) break block28;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = string;
                    objectArray[0] = l;
                    linkedHashSet.add(ConfigComponent1.a(objectArray));
                }
                ++n;
            }
        };
        g = (commandContext, suggestionsBuilder) -> SharedSuggestionProvider.suggest(ConfigComponent1.b.a(new Object[0]).keySet(), (SuggestionsBuilder)suggestionsBuilder);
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

