/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.commands.SharedSuggestionProvider
 */
package dev.boze.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent152;
import dev.boze.client.systems.modules.render.Waypoints;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.commands.SharedSuggestionProvider;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class WaypointArgument
implements ArgumentType,
MinecraftAccessor {
    private static final DynamicCommandExceptionType a;
    private static final long b;
    private static final Map e;

    public static WaypointArgument a(Object[] objectArray) {
        return new WaypointArgument();
    }

    public static String a(Object[] objectArray) {
        CommandContext commandContext = (CommandContext)objectArray[0];
        String string = (String)objectArray[1];
        return (String)commandContext.getArgument(string, String.class);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String b(Object[] objectArray) {
        String string;
        ServerData serverData;
        long l = (Long)objectArray[0];
        StringReader stringReader = (StringReader)objectArray[1];
        l = b ^ l;
        String string2 = stringReader.readString();
        CallSite callSite = ZkmStringPool.a("r", (long)7155164382305166128L, (long)l);
        
        serverData = WaypointArgument.l.getCurrentServer();
    
        {
            if (serverData == null) throw a.create((Object)string2);
        }
        
        string = WaypointArgument.l.getCurrentServer().ip;
    
        {
            if (string == null) throw a.create((Object)string2);
        }
        String string3 = WaypointArgument.l.getCurrentServer().ip;
        
        
        if (string3.isEmpty()) {
            throw a.create((Object)string2);
        }
    
    
        String string4 = WaypointArgument.l.getCurrentServer().ip;
        boolean bl = false;
        for (ClientComponent152 clientComponent152 : Waypoints.x.y.a(new Object[0])) {
            boolean bl2;
            
            
            bl2 = clientComponent152.a.equalsIgnoreCase(string2);
        
        
            {
                if (!bl2) continue;
            }
            boolean bl3 = clientComponent152.f.equalsIgnoreCase(string4);
            
            if (!bl3) continue;
        
            bl = true;
            
            break;
        
        }
        
        if (bl) return string2;
        throw a.create((Object)string2);
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        String string;
        String string2;
        block17: {
            block18: {
                CallSite callSite;
                long l;
                block16: {
                    ServerData serverData;
                    block15: {
                        l = b ^ 0x7673DD5C9E81L;
                        callSite = ZkmStringPool.a("r", (long)-755411743772756488L, (long)l);
                        
                        serverData = WaypointArgument.l.getCurrentServer();
                        if (callSite == false) break block15;
                    
                        {
                            if (serverData == null) return Suggestions.empty();
                        }
                        serverData = WaypointArgument.l.getCurrentServer();
                    }
                    
                    string2 = serverData.ip;
                    if (callSite == false) break block16;
                
                    {
                        if (string2 == null) return Suggestions.empty();
                    }
                    string2 = WaypointArgument.l.getCurrentServer().ip;
                }
                
                if (callSite == false) break block17;
            
                {
                    if (!string2.isEmpty()) break block18;
                    return Suggestions.empty();
                }
            }
            string2 = WaypointArgument.l.getCurrentServer().ip;
        }
        String string3 = string = string2;
        return SharedSuggestionProvider.suggest((Iterable)Waypoints.x.y.a(new Object[0]).stream().filter(clientComponent152 -> clientComponent152.f.equalsIgnoreCase(string3)).map(clientComponent152 -> clientComponent152.a).collect(Collectors.toList()), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return Collections.emptyList();
    }

    public Object parse(StringReader stringReader) {
        long l = b ^ 0x6A47B6840351L;
        long l2 = l ^ 0x548CB7E16528L;
        Object[] objectArray = new Object[2];
        objectArray[1] = stringReader;
        objectArray[0] = l2;
        return this.b(objectArray);
    }

    static {
        b = 58983619391024L;
        e = new HashMap(13);
        a = new DynamicCommandExceptionType(object -> {
            long l = b ^ 0xD3052677A1L;
            return ZkmStringPool.a("r", (Object)("Waypoint with name " + String.valueOf(object) + " doesn't exist"), (long)2125495861666335762L, (long)l);
        });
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

