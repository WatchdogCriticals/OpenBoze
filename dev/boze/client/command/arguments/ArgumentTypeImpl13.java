/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.commands.SharedSuggestionProvider
 */
package dev.boze.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IncomingOutgoingMode;
import dev.boze.client.utils.TeamS2CPacketPacketHelper;
import java.lang.invoke.CallSite;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.commands.SharedSuggestionProvider;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ArgumentTypeImpl13
implements ArgumentType {
    private final IncomingOutgoingMode a;
    private static final long b = 49370322165389L;
    private static final Map e = new HashMap(13);

    public ArgumentTypeImpl13(IncomingOutgoingMode incomingOutgoingMode) {
        this.a = incomingOutgoingMode;
    }

    public static ArgumentTypeImpl13 a(Object[] objectArray) {
        IncomingOutgoingMode incomingOutgoingMode = (IncomingOutgoingMode)((Object)objectArray[0]);
        return new ArgumentTypeImpl13(incomingOutgoingMode);
    }

    public String a(Object[] objectArray) {
        StringReader stringReader = (StringReader)objectArray[0];
        String string = stringReader.getRemaining();
        stringReader.setCursor(stringReader.getTotalLength());
        return string;
    }

    public static String b(Object[] objectArray) {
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
    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        Set set;
        block7: {
            Object object;
            block5: {
                block6: {
                    long l = b ^ 0x5FF0F5574175L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7414614464428548924L, (long)l);
                    
                    object = this.a;
                    if (callSite != false) break block5;
                
                    {
                        if (object != IncomingOutgoingMode.INCOMING) break block6;
                    }
                    set = TeamS2CPacketPacketHelper.a(new Object[0]).stream().map(TeamS2CPacketPacketHelper::a).collect(Collectors.toSet());
                    break block7;
                }
                object = TeamS2CPacketPacketHelper.b(new Object[0]).stream().map(TeamS2CPacketPacketHelper::a).collect(Collectors.toSet());
            }
            set = (Set)object;
        }
        Set set2 = set;
        return SharedSuggestionProvider.suggest((Iterable)set2, (SuggestionsBuilder)suggestionsBuilder);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Collection getExamples() {
        Set set;
        Object object;
        block5: {
            block6: {
                long l = b ^ 0x34FA73023CDFL;
                CallSite callSite = ZkmStringPool.a("r", (long)-1822156760884650930L, (long)l);
                
                object = this.a;
                if (callSite == false) break block5;
            
                {
                    if (object != IncomingOutgoingMode.INCOMING) break block6;
                }
                set = TeamS2CPacketPacketHelper.a(new Object[0]).stream().map(TeamS2CPacketPacketHelper::a).limit(3L).collect(Collectors.toSet());
                return set;
            }
            object = TeamS2CPacketPacketHelper.b(new Object[0]).stream().map(TeamS2CPacketPacketHelper::a).limit(3L).collect(Collectors.toSet());
        }
        set = (Set)object;
        return set;
    }

    public Object parse(StringReader stringReader) {
        return this.a(new Object[]{stringReader});
    }
}

