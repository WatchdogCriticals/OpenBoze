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
 *  net.minecraft.world.level.block.entity.BlockEntityType
 */
package dev.boze.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.settings.OptionBaseSubclass4;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ArgumentTypeImpl3
implements ArgumentType {
    private static final long a = 235118162065L;

    private ArgumentTypeImpl3() {
    }

    public static ArgumentTypeImpl3 a(Object[] objectArray) {
        return new ArgumentTypeImpl3();
    }

    public BlockEntityType a(Object[] objectArray) {
        StringReader stringReader = (StringReader)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = a ^ l) ^ 0x3B2DEC8765CL;
        String string = stringReader.getRemaining();
        stringReader.setCursor(stringReader.getTotalLength());
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = string;
        return OptionBaseSubclass4.a(objectArray2);
    }

    public static BlockEntityType b(Object[] objectArray) {
        CommandContext commandContext = (CommandContext)objectArray[0];
        String string = (String)objectArray[1];
        return (BlockEntityType)commandContext.getArgument(string, BlockEntityType.class);
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest((Iterable)BuiltInRegistries.BLOCK_ENTITY_TYPE.stream().map(blockEntityType -> BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(blockEntityType).getPath()).collect(Collectors.toList()), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return Arrays.asList(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey((Object)((BlockEntityType)BuiltInRegistries.BLOCK_ENTITY_TYPE.byId(0))).getPath(), BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey((Object)((BlockEntityType)BuiltInRegistries.BLOCK_ENTITY_TYPE.byId(1))).getPath(), BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey((Object)((BlockEntityType)BuiltInRegistries.BLOCK_ENTITY_TYPE.byId(2))).getPath());
    }

    public Object parse(StringReader stringReader) {
        long l = a ^ 0x4EE9431CD7CEL;
        long l2 = l ^ 0x4762D73649E0L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = stringReader;
        return this.a(objectArray);
    }
}

