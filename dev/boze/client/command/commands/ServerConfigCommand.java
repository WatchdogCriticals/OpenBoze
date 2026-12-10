/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.client.multiplayer.ServerList
 *  net.minecraft.commands.SharedSuggestionProvider
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.command.arguments.ConfigArgument2;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.gui.components.ConfigComponent1;
import dev.boze.client.settings.CommandOption;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.commands.SharedSuggestionProvider;

public class ServerConfigCommand
extends ClientComponent4 {
    private static final SuggestionProvider f;
    private static final long g;
    private static final Map k;
    private static final long m;

    public ServerConfigCommand() {
        super("serverconfig", "ServerConfig", "Link configs to servers for auto-loading", new String[]{"sc"});
    }

    @Override
    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l2 = l ^ 0x44037F030CF1L;
        CallSite callSite = ZkmStringPool.a("r", (long)4598035099493132157L, (long)l);
        literalArgumentBuilder.then(ServerConfigCommand.a(new Object[]{"list"}).executes(commandContext -> {
            long l = g ^ 0x5FA818EF0AD7L;
            long l2 = l ^ 0x6B66331C2920L;
            Map map = ConfigComponent1.b.b(new Object[0]);
            boolean bl = true;
            CallSite callSite = ZkmStringPool.a("r", (long)-1374254273172786081L, (long)l);
            for (Map map2 : map.values()) {
                
                boolean bl2;
                
                bl2 = map2.isEmpty();
            
                if (bl2) continue;
            
                bl = false;
                
                break;
            
            }
            
            if (bl) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l2;
                objectArray[1] = new Object[0];
                objectArray[0] = "No server config links configured";
                this.d(objectArray);
                return 1;
            }
        
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Server Config links:";
            this.d(objectArray);
            String[] stringArray = ConfigComponent1.a;
            int n = stringArray.length;
            int n2 = 0;
            while (n2 < n) {
                block24: {
                    String string = stringArray[n2];
                    Map map3 = (Map)map.get(string);
                    
                    
                    if (map3 == null) break block24;
                
                
                    {
                        if (map3.isEmpty()) break block24;
                    }
                    for (Map.Entry entry : map3.entrySet()) {
                        String string2 = ((String)entry.getValue()).substring(((String)entry.getValue()).lastIndexOf((int)m) + 1);
                        
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = l2;
                        objectArray2[1] = new Object[]{string, entry.getKey(), string2};
                        objectArray2[0] = " - (highlight)%s(default) | %s -> (highlight)%s";
                        this.d(objectArray2);
                    
                    }
                }
                ++n2;
            }
            return 1;
        }));
        CallSite callSite2 = callSite;
        for (String string : ConfigComponent1.a) {
            block7: {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = string;
                objectArray2[0] = l2;
                CommandOption commandOption = ConfigComponent1.a(objectArray2);
                
                if (callSite2 != false) break block7;
            
                if (commandOption == null) {
                    continue;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = StringArgumentType.word();
                objectArray3[0] = "server";
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = ConfigArgument2.a(new Object[]{commandOption});
                objectArray4[0] = "config";
                String string2 = string;
                ServerConfigCommand serverConfigCommand = this;
                literalArgumentBuilder.then(ServerConfigCommand.a(new Object[]{"link"}).then(ServerConfigCommand.a(new Object[]{string}).then(ServerConfigCommand.a(objectArray3).suggests(f).then(ServerConfigCommand.a(objectArray4).executes(commandContext -> {
                    String string2;
                    String string3;
                    long l;
                    long l2;
                    block5: {
                        String string4;
                        long l3;
                        block6: {
                            long l4;
                            long l5 = l4 = g ^ 0x720E2B9735A6L;
                            long l6 = l5 ^ 0x1510C11F4BACL;
                            long l7 = l5 ^ 0x45C3E38BC18BL;
                            l2 = l5 ^ 0x46C000641651L;
                            long l8 = l5 ^ 0x7C461054B936L;
                            l3 = l5 ^ 0x4AF420014332L;
                            l = l5 ^ 0x36B71B2842F3L;
                            string3 = StringArgumentType.getString((CommandContext)commandContext, (String)"server");
                            CallSite callSite = ZkmStringPool.a("r", (long)-3198533599712179410L, (long)l4);
                            Object[] objectArray = new Object[2];
                            objectArray[1] = "config";
                            objectArray[0] = commandContext;
                            string2 = ConfigArgument2.a(objectArray);
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = string2;
                            objectArray2[0] = l8;
                            String string5 = ConfigComponent1.b(objectArray2);
                            string4 = string5 + string2;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l6;
                            objectArray3[0] = string2;
                            Set set = ConfigComponent1.a(objectArray3);
                            
                            if (callSite != false) break block5;
                        
                            {
                                if (((HashSet)set).contains(string4)) break block6;
                            }
                            Object[] objectArray4 = new Object[3];
                            objectArray4[2] = l7;
                            objectArray4[1] = new Object[]{Character.toUpperCase(string2.charAt(0)) + string2.substring(1), string2};
                            objectArray4[0] = "%s config (highlight)%s(default) doesn't exist";
                            this.f(objectArray4);
                            return 1;
                        }
                        Object[] objectArray = new Object[4];
                        objectArray[3] = string4;
                        objectArray[2] = string3;
                        objectArray[1] = string2;
                        objectArray[0] = l3;
                        ConfigComponent1.b.a(objectArray);
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = string3;
                    objectArray[0] = l;
                    String string6 = ConfigComponent1.a(objectArray);
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = l2;
                    objectArray5[1] = new Object[]{string2, string6, string2};
                    objectArray5[0] = "Linked (highlight)%s(default) | (highlight)%s(default) -> (highlight)%s";
                    this.d(objectArray5);
                    return 1;
                })))));
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = StringArgumentType.word();
            objectArray5[0] = "server";
            String string3 = string;
            String string4 = string;
            ServerConfigCommand serverConfigCommand = this;
            literalArgumentBuilder.then(ServerConfigCommand.a(new Object[]{"unlink"}).then(ServerConfigCommand.a(new Object[]{string}).then(ServerConfigCommand.a(objectArray5).suggests((commandContext, suggestionsBuilder) -> {
                long l = g ^ 0xC1AF90C515BL;
                long l2 = l ^ 0x47A4B351AE0BL;
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = string3;
                Set set = ConfigComponent1.b.c(objectArray).keySet();
                return SharedSuggestionProvider.suggest(set, (SuggestionsBuilder)suggestionsBuilder);
            }).executes(commandContext -> {
                String string2;
                ConfigComponent1 configComponent1;
                String string3;
                String string4;
                long l;
                long l2;
                block7: {
                    block8: {
                        long l3;
                        long l4 = l3 = g ^ 0x5F8C78630CC6L;
                        long l5 = l4 ^ 0x6841B07FF8EBL;
                        l2 = l4 ^ 0x6B4253902F31L;
                        long l6 = l4 ^ 0x1432323EF396L;
                        l = l4 ^ 0x6D2E0E1576CL;
                        long l7 = l4 ^ 0x1B3548DC7B93L;
                        string4 = StringArgumentType.getString((CommandContext)commandContext, (String)"server");
                        Object[] objectArray = new Object[2];
                        objectArray[1] = string4;
                        objectArray[0] = l7;
                        string3 = ConfigComponent1.a(objectArray);
                        CallSite callSite = ZkmStringPool.a("r", (long)-1723437655110132100L, (long)l3);
                        
                        configComponent1 = ConfigComponent1.b;
                        string2 = string4;
                        if (callSite == false) break block7;
                    
                        {
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l6;
                            objectArray2[0] = string2;
                            if (configComponent1.c(objectArray2).containsKey(string3)) break block8;
                        }
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = l5;
                        objectArray3[1] = new Object[]{string4, string3};
                        objectArray3[0] = "No %s link found for (highlight)%s";
                        this.f(objectArray3);
                        return 1;
                    }
                    configComponent1 = ConfigComponent1.b;
                    string2 = string4;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = string4;
                objectArray[1] = string2;
                objectArray[0] = l;
                configComponent1.b(objectArray);
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l2;
                objectArray4[1] = new Object[]{string4, string3};
                objectArray4[0] = "Unlinked (highlight)%s(default) | (highlight)%s";
                this.d(objectArray4);
                return 1;
            }))));
            if (callSite2 == false) continue;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        g = 88514654036179L;
        k = new HashMap(13);
        long l = g ^ 0x3E0EB09E7868L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -8941060557150262080L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                m = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                f = (commandContext, suggestionsBuilder) -> {
                    LinkedHashSet<String> linkedHashSet;
                    long l;
                    long l2;
                    long l3;
                    block27: {
                        boolean bl;
                        String string;
                        ServerData serverData;
                        long l4 = l3 = g ^ 0x3EA1A24E35ADL;
                        l2 = l4 ^ 0x5BD7AB447447L;
                        l = l4 ^ 0x7A1892F142F8L;
                        linkedHashSet = new LinkedHashSet<String>();
                        CallSite callSite = ZkmStringPool.a("r", (long)-3199866854334526683L, (long)l3);
                        
                        serverData = ServerConfigCommand.l.getCurrentServer();
                    
                        {
                            if (serverData == null) break block27;
                        }
                        
                        string = ServerConfigCommand.l.getCurrentServer().ip;
                    
                        {
                            if (string == null) break block27;
                        }
                        
                        bl = ServerConfigCommand.l.getCurrentServer().ip.isEmpty();
                    
                        {
                            if (bl) break block27;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = ServerConfigCommand.l.getCurrentServer().ip;
                        objectArray[0] = l;
                        linkedHashSet.add(ConfigComponent1.a(objectArray));
                    }
                    ServerList serverList = new ServerList(ServerConfigCommand.l);
                    serverList.load();
                    int n = 0;
                    while (true) {
                        block28: {
                            if (n >= serverList.size()) {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l2;
                                linkedHashSet.addAll(ConfigComponent1.b.a(objectArray));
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
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

