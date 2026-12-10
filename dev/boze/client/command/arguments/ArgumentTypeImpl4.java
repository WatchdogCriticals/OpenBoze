/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.commands.SharedSuggestionProvider
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.world.level.block.Block
 */
package dev.boze.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBaseSubclass5;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ArgumentTypeImpl4
implements ArgumentType {
    private static final long a = 45631455413899L;

    public static ArgumentTypeImpl4 a(Object[] objectArray) {
        return new ArgumentTypeImpl4();
    }

    public Block a(Object[] objectArray) {
        StringReader stringReader = (StringReader)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = a ^ l) ^ 0x1E8851E392A3L;
        String string = stringReader.getRemaining();
        stringReader.setCursor(stringReader.getTotalLength());
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l2;
        return OptionBaseSubclass5.a(objectArray2);
    }

    public static Block b(Object[] objectArray) {
        CommandContext commandContext = (CommandContext)objectArray[0];
        String string = (String)objectArray[1];
        return (Block)commandContext.getArgument(string, Block.class);
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest((Iterable)BuiltInRegistries.BLOCK.stream().map(block -> {
            long l = a ^ 0x52F8196023E5L;
            return ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)-1835990956132340426L, (long)l);
        }).collect(Collectors.toList()), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        long l = a ^ 0x278A50EAA5E1L;
        return Arrays.asList(ZkmStringPool.a("\u00fd", (Object)((Block)BuiltInRegistries.BLOCK.byId(0)).getName(), (long)6953921220658883378L, (long)l), ZkmStringPool.a("\u00fd", (Object)((Block)BuiltInRegistries.BLOCK.byId(1)).getName(), (long)6953921220658883378L, (long)l), ZkmStringPool.a("\u00fd", (Object)((Block)BuiltInRegistries.BLOCK.byId(2)).getName(), (long)6953921220658883378L, (long)l));
    }

    public Object parse(StringReader stringReader) {
        long l = a ^ 0x50A290CEB85CL;
        long l2 = l ^ 0x3C99934F9BFDL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = stringReader;
        return this.a(objectArray);
    }
}

