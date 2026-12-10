/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.commands.SharedSuggestionProvider
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.command.arguments.PlayerArgument2;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent152;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.client.IRC;
import dev.boze.client.systems.modules.render.Waypoints;
import dev.boze.client.utils.IRCCryptoHelper;
import dev.boze.client.utils.MutesTaskHelper;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.commands.SharedSuggestionProvider;

public class WaypointsCommand
extends ClientComponent4 {
    private static final long f = 14999661549107L;
    private static final Map i = new HashMap(13);

    public WaypointsCommand() {
        super("waypoints", "Waypoints", "Manage waypoints", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.string();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = IntegerArgumentType.integer();
        objectArray3[0] = "x";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = IntegerArgumentType.integer();
        objectArray4[0] = "y";
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = IntegerArgumentType.integer();
        objectArray5[0] = "z";
        literalArgumentBuilder.then(WaypointsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>"}).then(WaypointsCommand.a(objectArray2).then(WaypointsCommand.a(objectArray3).then(WaypointsCommand.a(objectArray4).then(WaypointsCommand.a(objectArray5).executes(commandContext -> {
            block20: {
                int n;
                String string;
                CallSite callSite;
                long l;
                block19: {
                    ServerData serverData;
                    block18: {
                        l = f ^ 0x3907125E7686L;
                        callSite = ZkmStringPool.a("r", (long)-1847442805166358802L, (long)l);
                        
                        serverData = l.getCurrentServer();
                        if (callSite != false) break block18;
                    
                        {
                            if (serverData == null) return 0;
                        }
                        serverData = l.getCurrentServer();
                    }
                    
                    string = serverData.ip;
                    if (callSite != false) break block19;
                
                    {
                        if (string == null) return 0;
                    }
                    string = WaypointsCommand.l.getCurrentServer().ip;
                }
                
                n = string.isEmpty() ? 1 : 0;
                if (callSite != false) return n;
            
                {
                    if (n != 0) return 0;
                    if (WaypointsCommand.l.level != null) break block20;
                }
                return 0;
            }
            Waypoints.x.y.a(new Object[0]).add(new ClientComponent152((String)commandContext.getArgument("name", String.class), (Integer)commandContext.getArgument("x", Integer.class), (Integer)commandContext.getArgument("y", Integer.class), (Integer)commandContext.getArgument("z", Integer.class), WaypointsCommand.l.level.dimension().identifier().getPath(), WaypointsCommand.l.getCurrentServer().ip));
            return 1;
        }))))));
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = StringArgumentType.string();
        objectArray6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>";
        literalArgumentBuilder.then(WaypointsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>"}).then(WaypointsCommand.a(objectArray6).executes(commandContext -> {
            block25: {
                int n;
                Minecraft minecraft;
                CallSite callSite;
                long l;
                block24: {
                    ServerData serverData;
                    block23: {
                        l = f ^ 0x3E8CDB81537CL;
                        callSite = ZkmStringPool.a("r", (long)-4348622341259257068L, (long)l);
                        
                        serverData = l.getCurrentServer();
                        if (callSite != false) break block23;
                    
                        {
                            if (serverData == null) return 0;
                            serverData = l.getCurrentServer();
                        }
                    }
                    
                    if (serverData.ip == null) return 0;
                    minecraft = l;
                
                    
                    if (callSite != false) break block24;
                
                    {
                        if (minecraft.player == null) return 0;
                    }
                    minecraft = l;
                }
                
                n = minecraft.getCurrentServer().ip.isEmpty() ? 1 : 0;
                if (callSite != false) return n;
            
                {
                    if (n != 0) return 0;
                    if (WaypointsCommand.l.level != null) break block25;
                }
                return 0;
            }
            Waypoints.x.y.a(new Object[0]).add(new ClientComponent152((String)commandContext.getArgument("name", String.class), (int)WaypointsCommand.l.player.getX(), (int)WaypointsCommand.l.player.getY(), (int)WaypointsCommand.l.player.getZ(), WaypointsCommand.l.level.dimension().identifier().getPath(), WaypointsCommand.l.getCurrentServer().ip));
            return 1;
        })));
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = StringArgumentType.string();
        objectArray7[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>";
        literalArgumentBuilder.then(WaypointsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>"}).then(WaypointsCommand.a(objectArray7).executes(commandContext -> {
            String string;
            String string2 = string = (String)commandContext.getArgument("name", String.class);
            Waypoints.x.y.a(new Object[0]).removeIf(clientComponent152 -> clientComponent152.a.equalsIgnoreCase(string2));
            return 1;
        })));
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = StringArgumentType.string();
        objectArray8[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>";
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = PlayerArgument2.a(new Object[0]);
        objectArray9[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>";
        literalArgumentBuilder.then(WaypointsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>"}).then(WaypointsCommand.a(objectArray8).then(WaypointsCommand.a(objectArray9).executes(commandContext -> {
            String string;
            long l;
            long l2 = l = f ^ 0x44C081646D3EL;
            long l3 = l2 ^ 0x78CD2109B377L;
            long l4 = l2 ^ 0x6CE28334DC99L;
            Object[] objectArray = new Object[2];
            objectArray[1] = commandContext;
            objectArray[0] = l4;
            PlayerInfo playerInfo = PlayerArgument2.a(objectArray);
            String string2 = playerInfo.getProfile().name();
            String string3 = string = (String)commandContext.getArgument("name", String.class);
            ClientComponent152 clientComponent1522 = Waypoints.x.y.a(new Object[0]).stream().filter(clientComponent152 -> {
                boolean bl;
                CallSite callSite;
                long l;
                block7: {
                    l = f ^ 0x398356A4AAAFL;
                    callSite = ZkmStringPool.a("r", (long)4212431402518438599L, (long)l);
                    
                    bl = clientComponent152.a.equalsIgnoreCase(string3);
                    if (callSite != false) break block7;
                
                    {
                        if (!bl) return false;
                    }
                    bl = clientComponent152.f.equalsIgnoreCase(WaypointsCommand.l.getCurrentServer().ip);
                }
                
                if (callSite != false) return bl;
                if (!bl) return false;
                return true;
            
            }).findFirst().orElse(null);
            if (clientComponent1522 != null) {
                String string4 = clientComponent1522.e.replace("_", " ");
                int n = clientComponent1522.d;
                int n2 = clientComponent1522.c;
                int n3 = clientComponent1522.b;
                String string5 = string2;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l3;
                objectArray2[0] = "/msg " + string5 + " I shared a waypoint at X" + n3 + " Y" + n2 + " Z" + n + " in " + string4 + " with you";
                ChatImpl.b(objectArray2);
            }
            return 1;
        }))));
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = StringArgumentType.string();
        objectArray10[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>";
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = StringArgumentType.string();
        objectArray11[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>";
        literalArgumentBuilder.then(WaypointsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>"}).then(WaypointsCommand.a(objectArray10).then(WaypointsCommand.a(objectArray11).suggests((commandContext, suggestionsBuilder) -> SharedSuggestionProvider.suggest((Iterable)MutesTaskHelper.a.c(new Object[0]), (SuggestionsBuilder)suggestionsBuilder)).executes(commandContext -> {
            block12: {
                ClientComponent152 clientComponent1522;
                String string;
                long l;
                block13: {
                    Object object;
                    CallSite callSite;
                    long l2;
                    long l3;
                    block10: {
                        block11: {
                            long l4 = l3 = f ^ 0x700B4098E33FL;
                            l2 = l4 ^ 0x1AE2057961F2L;
                            l = l4 ^ 0x3505CFB5E77AL;
                            callSite = ZkmStringPool.a("r", (long)8146004808472872805L, (long)l3);
                            
                            object = IRC.x;
                            if (callSite == false) break block10;
                        
                            {
                                if (ZkmStringPool.a("\u00fd", (Object)object, (Object)new Object[0], (long)8328167856282491406L, (long)l3) != false) break block11;
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = l2;
                            objectArray[1] = new Object[0];
                            objectArray[0] = "IRC is disabled. Enable the IRC module to share waypoints.";
                            this.f(objectArray);
                            return 0;
                        }
                        object = commandContext.getArgument("name", String.class);
                    }
                    String string2 = (String)object;
                    string = (String)commandContext.getArgument("friend", String.class);
                    String string3 = string2;
                    clientComponent1522 = Waypoints.x.y.a(new Object[0]).stream().filter(clientComponent152 -> clientComponent152.a.equalsIgnoreCase(string3)).findFirst().orElse(null);
                    
                    if (callSite == false) break block12;
                
                    {
                        if (clientComponent1522 != null) break block13;
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l2;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "No waypoint named '" + string2 + "'.";
                    this.f(objectArray);
                    return 0;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = clientComponent1522;
                objectArray[0] = string;
                IRCCryptoHelper.a.e(objectArray);
            }
            return 1;
        }))));
        literalArgumentBuilder.then(WaypointsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>"}).executes(commandContext -> {
            long l;
            block20: {
                int n;
                String string;
                CallSite callSite;
                long l2;
                block19: {
                    ServerData serverData;
                    block18: {
                        l2 = f ^ 0x5E646603EBE5L;
                        l = l2 ^ 0x378EC00DBEF2L;
                        callSite = ZkmStringPool.a("r", (long)8881089591695156109L, (long)l2);
                        
                        serverData = l.getCurrentServer();
                        if (callSite != false) break block18;
                    
                        {
                            if (serverData == null) return 0;
                        }
                        serverData = l.getCurrentServer();
                    }
                    
                    string = serverData.ip;
                    if (callSite != false) break block19;
                
                    {
                        if (string == null) return 0;
                    }
                    string = WaypointsCommand.l.getCurrentServer().ip;
                }
                
                n = string.isEmpty() ? 1 : 0;
                if (callSite != false) return n;
            
                {
                    if (n != 0) return 0;
                    if (WaypointsCommand.l.level != null) break block20;
                }
                return 0;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Waypoints: ";
            this.d(objectArray);
            Waypoints.x.y.a(new Object[0]).forEach(clientComponent152 -> {
                block7: {
                    boolean bl;
                    long l;
                    block6: {
                        long l2 = f ^ 0x6903A42614FEL;
                        l = l2 ^ 0xE9022841E9L;
                        CallSite callSite = ZkmStringPool.a("r", (long)-8924796861642089322L, (long)l2);
                        
                        bl = clientComponent152.e.equals(WaypointsCommand.l.level.dimension().identifier().getPath());
                        if (callSite != false) break block6;
                    
                        {
                            if (!bl) break block7;
                        }
                        bl = clientComponent152.f.equalsIgnoreCase(WaypointsCommand.l.getCurrentServer().ip);
                    }
                    if (bl) {
                        int n = clientComponent152.d;
                        int n2 = clientComponent152.c;
                        int n3 = clientComponent152.b;
                        String string = clientComponent152.a;
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l;
                        objectArray[1] = new Object[0];
                        objectArray[0] = " - " + string + " X" + n3 + " Y" + n2 + " Z" + n;
                        this.d(objectArray);
                    }
                }
            });
            return 1;
        }));
        literalArgumentBuilder.then(WaypointsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fy.c>"}).executes(commandContext -> {
            String string;
            long l = f ^ 0x510595D6CD7EL;
            long l2 = l ^ 0x38EF33D89869L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all waypoints for the current server/dimension...";
            this.d(objectArray);
            String string2 = WaypointsCommand.l.level.dimension().identifier().getPath();
            String string3 = string = WaypointsCommand.l.getCurrentServer().ip;
            String string4 = string2;
            Waypoints.x.y.a(new Object[0]).removeIf(clientComponent152 -> {
                boolean bl;
                CallSite callSite;
                long l;
                block7: {
                    l = f ^ 0x4F033DC6FB49L;
                    callSite = ZkmStringPool.a("r", (long)7751792866710369057L, (long)l);
                    
                    bl = clientComponent152.e.equals(string4);
                    if (callSite != false) break block7;
                
                    {
                        if (!bl) return false;
                    }
                    bl = clientComponent152.f.equalsIgnoreCase(string3);
                }
                
                if (callSite != false) return bl;
                if (!bl) return false;
                return true;
            
            });
            return 1;
        }));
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

