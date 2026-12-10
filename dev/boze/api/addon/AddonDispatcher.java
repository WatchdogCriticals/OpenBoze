/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientSuggestionProvider
 *  net.minecraft.commands.SharedSuggestionProvider
 *  net.minecraft.server.permissions.PermissionSet
 */
package dev.boze.api.addon;

import com.mojang.brigadier.CommandDispatcher;
import dev.boze.api.addon.AddonCommand;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.server.permissions.PermissionSet;

public class AddonDispatcher {
    public static final CommandDispatcher dispatcher;
    private final List commands = new ArrayList();
    private static final long a;

    public CommandDispatcher getDispatcher() {
        return dispatcher;
    }

    public void dispatch(String string) {
        this.dispatch(string, (SharedSuggestionProvider)new ClientSuggestionProvider(null, Minecraft.getInstance(), PermissionSet.ALL_PERMISSIONS));
    }

    public void dispatch(String string, SharedSuggestionProvider sharedSuggestionProvider) {
        this.getDispatcher().execute(string, (Object)sharedSuggestionProvider);
    }

    public void registerCommand(AddonCommand addonCommand) {
        this.commands.add(addonCommand);
        addonCommand.register(dispatcher);
    }

    public void registerCommands(AddonCommand[] addonCommandArray) {
        long l = a ^ 0x2A85C2717ED2L;
        AddonCommand[] addonCommandArray2 = addonCommandArray;
        int n = addonCommandArray2.length;
        CallSite callSite = ZkmStringPool.a("r", (long)301195044187892779L, (long)l);
        for (int i = 0; i < n; ++i) {
            AddonCommand addonCommand = addonCommandArray2[i];
            this.registerCommand(addonCommand);
            if (callSite == null) continue;
        }
    }

    public List getCommands() {
        return this.commands;
    }

    static {
        a = 113984721485406L;
        dispatcher = new CommandDispatcher();
    }
}

