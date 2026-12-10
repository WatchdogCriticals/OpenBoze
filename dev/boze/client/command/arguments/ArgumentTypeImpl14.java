/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.commands.SharedSuggestionProvider
 *  net.minecraft.core.particles.ParticleType
 *  net.minecraft.core.registries.BuiltInRegistries
 */
package dev.boze.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.settings.ParticleListOption;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ArgumentTypeImpl14
implements ArgumentType {
    private static final long a = 76037358677910L;

    private ArgumentTypeImpl14() {
    }

    public static ArgumentTypeImpl14 a(Object[] objectArray) {
        return new ArgumentTypeImpl14();
    }

    public ParticleType a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringReader stringReader = (StringReader)objectArray[1];
        long l2 = (l = a ^ l) ^ 0x24797BCAAE9DL;
        String string = stringReader.getRemaining();
        stringReader.setCursor(stringReader.getTotalLength());
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = string;
        return ParticleListOption.a(objectArray2);
    }

    public static ParticleType b(Object[] objectArray) {
        CommandContext commandContext = (CommandContext)objectArray[0];
        String string = (String)objectArray[1];
        return (ParticleType)commandContext.getArgument(string, ParticleType.class);
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest((Iterable)BuiltInRegistries.PARTICLE_TYPE.stream().map(particleType -> BuiltInRegistries.PARTICLE_TYPE.getKey(particleType).getPath()).collect(Collectors.toList()), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return Arrays.asList(BuiltInRegistries.PARTICLE_TYPE.getKey((Object)((ParticleType)BuiltInRegistries.PARTICLE_TYPE.byId(0))).getPath(), BuiltInRegistries.PARTICLE_TYPE.getKey((Object)((ParticleType)BuiltInRegistries.PARTICLE_TYPE.byId(1))).getPath(), BuiltInRegistries.PARTICLE_TYPE.getKey((Object)((ParticleType)BuiltInRegistries.PARTICLE_TYPE.byId(2))).getPath());
    }

    public Object parse(StringReader stringReader) {
        long l = a ^ 0x5946EA9BDABDL;
        long l2 = l ^ 0x1B5F905BC0B5L;
        Object[] objectArray = new Object[2];
        objectArray[1] = stringReader;
        objectArray[0] = l2;
        return this.a(objectArray);
    }
}

