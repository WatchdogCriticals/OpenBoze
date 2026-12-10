/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.commands.SharedSuggestionProvider
 *  net.minecraft.server.packs.repository.Pack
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
import dev.boze.client.gui.components.ConfigComponent3;
import dev.boze.client.systems.modules.client.Configs;
import dev.boze.client.utils.MainProfileTaskHelper;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.server.packs.repository.Pack;

public class RPVisualsCommand
extends ClientComponent4 {
    private static final SuggestionProvider f;
    private static final SuggestionProvider g;
    private static final long h;
    private static final Map m;
    private static final long n;

    public RPVisualsCommand() {
        super("rpvisuals", "RPVisuals", "Link resource packs to visuals configs", new String[]{"rpv"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(RPVisualsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fh.c>"}).executes(commandContext -> {
            block9: {
                long l = h ^ 0x7F8F6540FB8DL;
                long l2 = l ^ 0x7DC0DAA8B9B9L;
                Collection collection = l.getResourcePackRepository().getSelectedPacks();
                Collection collection2 = l.getResourcePackRepository().getAvailablePacks();
                CallSite callSite = ZkmStringPool.a("r", (long)9123457319287933172L, (long)l);
                Object[] objectArray = new Object[3];
                objectArray[2] = l2;
                objectArray[1] = new Object[]{collection.size()};
                objectArray[0] = "Enabled packs (%d):";
                this.d(objectArray);
                int n = 1;
                for (Pack pack : collection) {
                    Object[] objectArray2 = new Object[]{n++, pack.getId()};
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l2;
                    objectArray3[1] = objectArray2;
                    objectArray3[0] = " %d. (highlight)%s";
                    this.d(objectArray3);
                }
                long l3 = collection2.size() - collection.size();
                
                if (l3 <= 0L) break block9;
            
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l2;
                objectArray4[1] = new Object[]{l3};
                objectArray4[0] = "Disabled packs (%d):";
                this.d(objectArray4);
                for (Pack pack : collection2) {
                    boolean bl;
                    
                    bl = collection.contains(pack);
                
                    {
                        if (bl) continue;
                    }
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = l2;
                    objectArray5[1] = new Object[]{pack.getId()};
                    objectArray5[0] = " - (highlight)%s";
                    this.d(objectArray5);
                }
            }
            return 1;
        }));
        literalArgumentBuilder.then(RPVisualsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fh.c>"}).executes(commandContext -> {
            Map map;
            CallSite callSite;
            long l;
            block8: {
                Map map2;
                block9: {
                    long l2 = h ^ 0x7888E23FC009L;
                    l = l2 ^ 0x7AC75DD7823DL;
                    map2 = ConfigComponent3.a.a(new Object[0]);
                    callSite = ZkmStringPool.a("r", (long)5183848386363825986L, (long)l2);
                    
                    map = map2;
                    if (callSite != false) break block8;
                
                    {
                        if (!map.isEmpty()) break block9;
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "No resource pack -> visuals links configured";
                    this.d(objectArray);
                    return 1;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[]{map2.size()};
                objectArray[0] = "Resource Pack -> Visuals links (%d):";
                this.d(objectArray);
                map = map2;
            }
            Iterator iterator = map.entrySet().iterator();
            do {
                if (!iterator.hasNext()) return 1;
                Map.Entry entry = iterator.next();
                String string = ((String)entry.getValue()).substring(((String)entry.getValue()).lastIndexOf((int)n) + 1);
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[]{entry.getKey(), string};
                objectArray[0] = " - (highlight)%s(default) -> (highlight)%s";
                this.d(objectArray);
            } while (callSite == false);
            return 1;
        }));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.string();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fh.c>";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ConfigArgument2.a(new Object[]{Configs.x.z});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fh.c>";
        literalArgumentBuilder.then(RPVisualsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fh.c>"}).then(RPVisualsCommand.a(objectArray2).suggests(f).then(RPVisualsCommand.a(objectArray3).executes(commandContext -> {
            String string;
            String string2;
            String string3;
            long l;
            block5: {
                int n;
                long l2;
                long l3 = l2 = h ^ 0x12148067A7L;
                long l4 = l3 ^ 0x15E4887F249L;
                l = l3 ^ 0x25DAB682593L;
                string3 = StringArgumentType.getString((CommandContext)commandContext, (String)"pack");
                CallSite callSite = ZkmStringPool.a("r", (long)-2110086463422409506L, (long)l2);
                Object[] objectArray = new Object[2];
                objectArray[1] = "config";
                objectArray[0] = commandContext;
                string2 = ConfigArgument2.a(objectArray);
                string = "v2.visuals." + string2;
                
                n = MainProfileTaskHelper.c.contains(string);
                if (callSite == false) return n;
            
                {
                    if (n != 0) break block5;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = new Object[]{string2};
                objectArray2[0] = "Visuals config (highlight)%s(default) doesn't exist";
                this.f(objectArray2);
                return 1;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = string;
            objectArray[0] = string3;
            ConfigComponent3.a.a(objectArray);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l;
            objectArray3[1] = new Object[]{string3, string2};
            objectArray3[0] = "Linked (highlight)%s(default) -> (highlight)%s";
            this.d(objectArray3);
            return 1;
        }))));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringArgumentType.string();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fh.c>";
        literalArgumentBuilder.then(RPVisualsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fh.c>"}).then(RPVisualsCommand.a(objectArray4).suggests(g).executes(commandContext -> {
            ConfigComponent3 configComponent3;
            String string;
            long l;
            block7: {
                block8: {
                    long l2;
                    long l3 = l2 = h ^ 0x27F98F379D11L;
                    long l4 = l3 ^ 0x26B5D33008FFL;
                    l = l3 ^ 0x25B630DFDF25L;
                    string = StringArgumentType.getString((CommandContext)commandContext, (String)"pack");
                    CallSite callSite = ZkmStringPool.a("r", (long)1729752109797027432L, (long)l2);
                    
                    configComponent3 = ConfigComponent3.a;
                    if (callSite == false) break block7;
                
                    {
                        if (configComponent3.a(new Object[0]).containsKey(string)) break block8;
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l4;
                    objectArray[1] = new Object[]{string};
                    objectArray[0] = "No link found for (highlight)%s";
                    this.f(objectArray);
                    return 1;
                }
                configComponent3 = ConfigComponent3.a;
            }
            configComponent3.b(new Object[]{string});
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[]{string};
            objectArray[0] = "Unlinked (highlight)%s";
            this.d(objectArray);
            return 1;
        })));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = 112156504326416L;
        m = new HashMap(13);
        long l = h ^ 0x2FEB23629DB1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -1192319717741459964L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                RPVisualsCommand.n = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                f = (commandContext, suggestionsBuilder) -> {
                    List list = l.getResourcePackRepository().getAvailablePacks().stream().map(Pack::getId).collect(Collectors.toList());
                    return SharedSuggestionProvider.suggest(list, (SuggestionsBuilder)suggestionsBuilder);
                };
                g = (commandContext, suggestionsBuilder) -> {
                    Set set = ConfigComponent3.a.a(new Object[0]).keySet();
                    return SharedSuggestionProvider.suggest(set, (SuggestionsBuilder)suggestionsBuilder);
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

