/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 */
package dev.boze.api.addon;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;

public abstract class AddonCommand {
    private final String name;
    private final String description;

    public AddonCommand(String string, String string2) {
        this.name = string;
        this.description = string2;
    }

    public static RequiredArgumentBuilder argument(String string, ArgumentType argumentType) {
        return RequiredArgumentBuilder.argument((String)string, (ArgumentType)argumentType);
    }

    public static LiteralArgumentBuilder literal(String string) {
        return LiteralArgumentBuilder.literal((String)string);
    }

    public void register(CommandDispatcher commandDispatcher) {
        LiteralArgumentBuilder literalArgumentBuilder = LiteralArgumentBuilder.literal((String)this.name);
        this.build(literalArgumentBuilder);
        commandDispatcher.register(literalArgumentBuilder);
    }

    public abstract void build(LiteralArgumentBuilder var1);

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }
}

