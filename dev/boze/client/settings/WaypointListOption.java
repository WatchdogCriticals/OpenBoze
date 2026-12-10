/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.commands.SharedSuggestionProvider
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.command.arguments.PlayerArgument2;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent152;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.client.IRC;
import dev.boze.client.utils.IRCCryptoHelper;
import dev.boze.client.utils.MutesTaskHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class WaypointListOption
extends OptionBase
implements MinecraftAccessor {
    private ArrayList n;
    private static final long o = 26365985165763L;
    private static final Map r = new HashMap(13);

    public WaypointListOption(String string, ArrayList arrayList, String string2) {
        super(string, string2);
        this.n = arrayList;
    }

    @Override
    public ArrayList a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public ArrayList b(Object[] objectArray) {
        this.n.clear();
        return this.n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
            long l2 = l ^ 0x6EB618ECFFC3L;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = StringArgumentType.string();
            objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = IntegerArgumentType.integer();
            objectArray4[0] = "x";
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = IntegerArgumentType.integer();
            objectArray5[0] = "y";
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = IntegerArgumentType.integer();
            objectArray6[0] = "z";
            literalArgumentBuilder.then(WaypointListOption.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(WaypointListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"}).then(WaypointListOption.a(objectArray3).then(WaypointListOption.a(objectArray4).then(WaypointListOption.a(objectArray5).then(WaypointListOption.a(objectArray6).executes(commandContext -> {
                block20: {
                    int n;
                    String string;
                    CallSite callSite;
                    long l;
                    block19: {
                        ServerData serverData;
                        block18: {
                            l = o ^ 0x267796B9FB6AL;
                            callSite = ZkmStringPool.a("r", (long)-1275275685745470283L, (long)l);
                            
                            serverData = WaypointListOption.l.getCurrentServer();
                            if (callSite == false) break block18;
                        
                            {
                                if (serverData == null) return 0;
                            }
                            serverData = WaypointListOption.l.getCurrentServer();
                        }
                        
                        string = serverData.ip;
                        if (callSite == false) break block19;
                    
                        {
                            if (string == null) return 0;
                        }
                        string = WaypointListOption.l.getCurrentServer().ip;
                    }
                    
                    n = string.isEmpty() ? 1 : 0;
                    if (callSite == false) return n;
                
                    {
                        if (n != 0) return 0;
                        if (WaypointListOption.l.level != null) break block20;
                    }
                    return 0;
                }
                this.n.add(new ClientComponent152((String)commandContext.getArgument("name", String.class), (Integer)commandContext.getArgument("x", Integer.class), (Integer)commandContext.getArgument("y", Integer.class), (Integer)commandContext.getArgument("z", Integer.class), WaypointListOption.l.level.dimension().identifier().getPath(), WaypointListOption.l.getCurrentServer().ip));
                return 1;
            })))))));
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l2;
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = StringArgumentType.string();
            objectArray8[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
            literalArgumentBuilder.then(WaypointListOption.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)}).then(WaypointListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"}).then(WaypointListOption.a(objectArray8).executes(commandContext -> {
                block25: {
                    int n;
                    Minecraft minecraft;
                    CallSite callSite;
                    long l;
                    block24: {
                        ServerData serverData;
                        block23: {
                            l = o ^ 0x67B02E607CB6L;
                            callSite = ZkmStringPool.a("r", (long)7606876926408086377L, (long)l);
                            
                            serverData = WaypointListOption.l.getCurrentServer();
                            if (callSite == false) break block23;
                        
                            {
                                if (serverData == null) return 0;
                                serverData = WaypointListOption.l.getCurrentServer();
                            }
                        }
                        
                        if (serverData.ip == null) return 0;
                        minecraft = WaypointListOption.l;
                    
                        
                        if (callSite == false) break block24;
                    
                        {
                            if (minecraft.player == null) return 0;
                        }
                        minecraft = WaypointListOption.l;
                    }
                    
                    n = minecraft.getCurrentServer().ip.isEmpty() ? 1 : 0;
                    if (callSite == false) return n;
                
                    {
                        if (n != 0) return 0;
                        if (WaypointListOption.l.level != null) break block25;
                    }
                    return 0;
                }
                this.n.add(new ClientComponent152((String)commandContext.getArgument("name", String.class), (int)WaypointListOption.l.player.getX(), (int)WaypointListOption.l.player.getY(), (int)WaypointListOption.l.player.getZ(), WaypointListOption.l.level.dimension().identifier().getPath(), WaypointListOption.l.getCurrentServer().ip));
                return 1;
            }))));
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l2;
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = StringArgumentType.string();
            objectArray10[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
            literalArgumentBuilder.then(WaypointListOption.a(new Object[]{((String)this.a(objectArray9)).toLowerCase(Locale.ROOT)}).then(WaypointListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"}).then(WaypointListOption.a(objectArray10).executes(commandContext -> {
                String string;
                String string2 = string = (String)commandContext.getArgument("name", String.class);
                this.n.removeIf(clientComponent152 -> clientComponent152.a.equalsIgnoreCase(string2));
                return 1;
            }))));
            CallSite callSite = ZkmStringPool.a("r", (long)6845600204090467832L, (long)l);
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l2;
            Object[] objectArray12 = new Object[2];
            objectArray12[1] = StringArgumentType.string();
            objectArray12[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
            Object[] objectArray13 = new Object[2];
            objectArray13[1] = PlayerArgument2.a(new Object[0]);
            objectArray13[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
            literalArgumentBuilder.then(WaypointListOption.a(new Object[]{((String)this.a(objectArray11)).toLowerCase(Locale.ROOT)}).then(WaypointListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"}).then(WaypointListOption.a(objectArray12).then(WaypointListOption.a(objectArray13).executes(this::lambda$build$4)))));
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l2;
            Object[] objectArray15 = new Object[2];
            objectArray15[1] = StringArgumentType.string();
            objectArray15[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
            Object[] objectArray16 = new Object[2];
            objectArray16[1] = StringArgumentType.string();
            objectArray16[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>";
            literalArgumentBuilder.then(WaypointListOption.a(new Object[]{((String)this.a(objectArray14)).toLowerCase(Locale.ROOT)}).then(WaypointListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"}).then(WaypointListOption.a(objectArray15).then(WaypointListOption.a(objectArray16).suggests((commandContext, suggestionsBuilder) -> SharedSuggestionProvider.suggest((Iterable)MutesTaskHelper.a.c(new Object[0]), (SuggestionsBuilder)suggestionsBuilder)).executes(commandContext -> {
                ClientComponent152 clientComponent152;
                long l;
                long l2;
                long l3;
                block14: {
                    IRC iRC;
                    long l4 = l3 = o ^ 0x4DF7FC259AFDL;
                    l2 = l4 ^ 0x2F4F8D1C9CF9L;
                    l = l4 ^ 0x12A7DD591948L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8223618588374972414L, (long)l3);
                    
                    iRC = IRC.x;
                
                    {
                        if (ZkmStringPool.a("\u00fd", (Object)iRC, (Object)new Object[0], (long)-8241095662487755716L, (long)l3) != false) break block14;
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = new Object[0];
                    objectArray[1] = l2;
                    objectArray[0] = "IRC is disabled. Enable the IRC module to share waypoints.";
                    ChatImpl.h(objectArray);
                    return 0;
                }
                String string = (String)commandContext.getArgument("name", String.class);
                String string2 = (String)commandContext.getArgument("friend", String.class);
                Iterator iterator = this.n.iterator();
                while (true) {
                    boolean bl;
                    if (!iterator.hasNext()) {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = new Object[0];
                        objectArray[1] = l2;
                        objectArray[0] = "No waypoint named '" + string + "'.";
                        ChatImpl.h(objectArray);
                        return 0;
                    }
                    clientComponent152 = (ClientComponent152)iterator.next();
                    
                    
                    bl = clientComponent152.a.equalsIgnoreCase(string);
                    continue;
                
                
                    {
                        if (!bl) continue;
                    }
                    break;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = clientComponent152;
                objectArray[0] = string2;
                IRCCryptoHelper.a.e(objectArray);
                return 1;
            })))));
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l2;
            literalArgumentBuilder.then(WaypointListOption.a(new Object[]{((String)this.a(objectArray17)).toLowerCase(Locale.ROOT)}).then(WaypointListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"}).executes(commandContext -> {
                long l;
                block20: {
                    int n;
                    String string;
                    CallSite callSite;
                    long l2;
                    block19: {
                        ServerData serverData;
                        block18: {
                            l2 = o ^ 0x136D574A3865L;
                            l = l2 ^ 0x7BE4398CBF2L;
                            callSite = ZkmStringPool.a("r", (long)3406842191613782682L, (long)l2);
                            
                            serverData = WaypointListOption.l.getCurrentServer();
                            if (callSite != false) break block18;
                        
                            {
                                if (serverData == null) return 0;
                            }
                            serverData = WaypointListOption.l.getCurrentServer();
                        }
                        
                        string = serverData.ip;
                        if (callSite != false) break block19;
                    
                        {
                            if (string == null) return 0;
                        }
                        string = WaypointListOption.l.getCurrentServer().ip;
                    }
                    
                    n = string.isEmpty() ? 1 : 0;
                    if (callSite != false) return n;
                
                    {
                        if (n != 0) return 0;
                        if (WaypointListOption.l.level != null) break block20;
                    }
                    return 0;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "Waypoints: ";
                ChatImpl.c(objectArray);
                this.n.forEach(clientComponent152 -> {
                    block10: {
                        boolean bl;
                        long l;
                        block9: {
                            long l2 = o ^ 0x63E65A78AECDL;
                            l = l2 ^ 0x77354EAA5D5AL;
                            CallSite callSite = ZkmStringPool.a("r", (long)-4906097760690536174L, (long)l2);
                            
                            bl = clientComponent152.e.equals(WaypointListOption.l.level.dimension().identifier().getPath());
                            if (callSite == false) break block9;
                        
                            {
                                if (!bl) break block10;
                                bl = clientComponent152.f.equalsIgnoreCase(WaypointListOption.l.getCurrentServer().ip);
                            }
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
                            ChatImpl.c(objectArray);
                        }
                    }
                });
                return 1;
            })));
            Object[] objectArray18 = new Object[1];
            objectArray18[0] = l2;
            literalArgumentBuilder.then(WaypointListOption.a(new Object[]{((String)this.a(objectArray18)).toLowerCase(Locale.ROOT)}).then(WaypointListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rZ.g>"}).executes(commandContext -> {
                long l = o ^ 0x693745BC747CL;
                long l2 = l ^ 0x7DE4516E87EBL;
                Object[] objectArray = new Object[3];
                objectArray[2] = l2;
                objectArray[1] = new Object[0];
                objectArray[0] = "Clearing all waypoints for the current server/dimension...";
                ChatImpl.c(objectArray);
                this.n.removeIf(clientComponent152 -> {
                    boolean bl;
                    CallSite callSite;
                    long l;
                    block7: {
                        l = o ^ 0x4106D943915FL;
                        callSite = ZkmStringPool.a("r", (long)-8755601823911754848L, (long)l);
                        
                        bl = clientComponent152.e.equals(WaypointListOption.l.level.dimension().identifier().getPath());
                        if (callSite != false) break block7;
                    
                        {
                            if (!bl) return false;
                        }
                        bl = clientComponent152.f.equalsIgnoreCase(WaypointListOption.l.getSingleplayerServer().getLocalIp());
                    }
                    
                    if (callSite != false) return bl;
                    if (!bl) return false;
                    return true;
                
                });
                return 1;
            })));
            CallSite callSite2 = callSite;
            
            bl = true;
            if (callSite2 != false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)6834460836991380588L, (long)l) == false ? 1 : 0) != 0, (long)6861510725025357241L, (long)l);
            }
        }
        return bl;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return compoundTag;
    }

    @Override
    public ArrayList c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        return this.n;
    }

    @Override
    public JsonObject b(Object[] objectArray) {
        JsonArray jsonArray;
        long l = (Long)objectArray[0];
        long l2 = l ^ 0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        JsonObject jsonObject = super.b(objectArray2);
        JsonArray jsonArray2 = jsonArray = new JsonArray();
        this.n.forEach(clientComponent152 -> {
            long l = o ^ 0x3FF4AC25D23BL;
            long l2 = l ^ 0x45F0E2D76ED9L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            jsonArray2.add((JsonElement)clientComponent152.b(objectArray));
        });
        jsonObject.add("waypoints", (JsonElement)jsonArray);
        return jsonObject;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public OptionBase a(Object[] objectArray) {
        long l;
        JsonObject jsonObject;
        block6: {
            String string;
            JsonObject jsonObject2;
            block5: {
                long l2 = (Long)objectArray[0];
                jsonObject = (JsonObject)objectArray[1];
                l = l2 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6731411008570288019L, (long)l2);
                
                jsonObject2 = jsonObject;
                string = "waypoints";
                if (callSite == false) break block5;
            
                {
                    if (!jsonObject2.has(string)) break block6;
                }
                jsonObject2 = jsonObject;
                string = "waypoints";
            }
            JsonArray jsonArray = jsonObject2.getAsJsonArray(string);
            jsonArray.forEach(jsonElement -> {
                boolean bl;
                long l = o ^ 0x3838B56C4470L;
                long l2 = l ^ 0x5CBAE8FD9C8CL;
                Object[] objectArray = new Object[2];
                objectArray[1] = jsonElement.getAsJsonObject();
                objectArray[0] = l2;
                ClientComponent152 clientComponent152 = new ClientComponent152().a(objectArray);
                CallSite callSite = ZkmStringPool.a("r", (long)6004041271135803023L, (long)l);
                
                bl = this.n.contains(clientComponent152);
                if (callSite != false) return;
            
                {
                    if (bl) return;
                }
                bl = this.n.add(clientComponent152);
            });
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = jsonObject;
        objectArray2[0] = l;
        return super.a(objectArray2);
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return this.c(new Object[]{compoundTag});
    }

    @Override
    public Object b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.b(new Object[0]);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$4(CommandContext var1_1) {
        block14: {
            v0 = var2_2 = WaypointListOption.o ^ 26977812847603L;
            var4_3 = v0 ^ 69107312476746L;
            var6_4 = v0 ^ 47235764235684L;
            v1 = new Object[2];
            v1[1] = var1_1;
            v1[0] = var6_4;
            var9_5 = PlayerArgument2.a(v1);
            var10_6 = var9_5.getProfile().name();
            var11_7 = (String)var1_1.getArgument("name", String.class);
            var12_8 = this.n.iterator();
            var8_9 = ZkmStringPool.a("r", (long)-8299708566386095860L, (long)var2_2);
            while (var12_8.hasNext() != false) {
                var13_10 = (ClientComponent152)var12_8.next();
                
                
                v2 = var13_10.a.equalsIgnoreCase(var11_7);
            
            
                {
                    if (!v2) continue;
                    ** if (var13_10.f.equalsIgnoreCase((String)WaypointListOption.l.getCurrentServer().ip)) goto lbl33
                }
lbl-1000:
                // 1 sources

                {
                    continue;
                }
lbl33:
                // 1 sources

                break block14;
            }
            return 1;
        }
        var14_11 = var13_10.e.replace("_", " ");
        var15_12 = var13_10.d;
        var16_13 = var13_10.c;
        var17_14 = var13_10.b;
        var18_15 = var10_6;
        
        v7 = new Object[2];
        v7[1] = var4_3;
        v7[0] = "/msg " + var18_15 + " I shared a waypoint at X" + var17_14 + " Y" + var16_13 + " Z" + var15_12 + " in " + var14_11 + " with you";
        ChatImpl.b(v7);
        return 1;
    
    }

    private static String b(byte[] byArray) {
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

