/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientPacketListener
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.commands.SharedSuggestionProvider
 */
package dev.boze.client.utils;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.DenyTaskHelper;
import dev.boze.client.utils.IrcUsernameCryptoHelper;
import dev.boze.client.utils.MutesTaskHelper;
import dev.boze.client.utils.PingIdTaskHelper;
import dev.boze.client.utils.access.ClientAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.commands.SharedSuggestionProvider;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class AddCommandHelper {
    public static final CommandDispatcher a;
    private static final SuggestionProvider b;
    private static final SuggestionProvider c;
    private static final SuggestionProvider d;
    private static final SuggestionProvider e;
    private static final SuggestionProvider f;
    private static final SuggestionProvider g;
    private static final SuggestionProvider h;
    private static final SuggestionProvider i;
    private static final SuggestionProvider j;
    private static final SuggestionProvider k;
    private static final SuggestionProvider l;
    private static final long n;
    private static final Map q;

    private static SuggestionProvider a(Object[] objectArray) {
        ClientAccessor clientAccessor = (ClientAccessor)objectArray[0];
        ClientAccessor clientAccessor2 = clientAccessor;
        return (commandContext, suggestionsBuilder) -> SharedSuggestionProvider.suggest((Iterable)clientAccessor2.a(), (SuggestionsBuilder)suggestionsBuilder);
    }

    private static Set a(Object[] objectArray) {
        LinkedHashSet<String> linkedHashSet;
        block4: {
            long l = (Long)objectArray[0];
            Collection collection = (Collection)objectArray[1];
            l = n ^ l;
            LinkedHashSet<String> linkedHashSet2 = new LinkedHashSet<String>();
            CallSite callSite = ZkmStringPool.a("r", (long)-4314239538068711721L, (long)l);
            for (String string : collection) {
                
                linkedHashSet = linkedHashSet2;
                if (callSite == false) {
                    linkedHashSet.add(string.toLowerCase());
                    continue;
                }
                break block4;
            
            }
            linkedHashSet = linkedHashSet2;
        }
        return linkedHashSet;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List a() {
        long l = n ^ 0x71EF6074F94CL;
        ClientPacketListener clientPacketListener = Minecraft.getInstance().getConnection();
        CallSite callSite = ZkmStringPool.a("r", (long)5161334748394198359L, (long)l);
        
        if (clientPacketListener == null) {
            return List.of();
        }
    
        ArrayList<String> arrayList = new ArrayList<String>();
        for (PlayerInfo playerInfo : clientPacketListener.getOnlinePlayers()) {
            block13: {
                GameProfile gameProfile;
                block12: {
                    
                    gameProfile = playerInfo.getProfile();
                    if (callSite != false) break block12;
                
                    {
                        if (gameProfile == null) break block13;
                    }
                    gameProfile = playerInfo.getProfile();
                }
                
                if (gameProfile.name() != null) {
                    arrayList.add(playerInfo.getProfile().name());
                }
            
            }
            if (callSite == false) continue;
        }
        return arrayList;
    }

    private static void a(Object[] objectArray) {
        String string = (String)objectArray[0];
        a.register(LiteralArgumentBuilder.literal((String)string));
    }

    private static LiteralArgumentBuilder a(Object[] objectArray) {
        String string = (String)objectArray[0];
        return LiteralArgumentBuilder.literal((String)string);
    }

    private static RequiredArgumentBuilder a(Object[] objectArray) {
        String string = (String)objectArray[0];
        ArgumentType argumentType = (ArgumentType)objectArray[1];
        return RequiredArgumentBuilder.argument((String)string, (ArgumentType)argumentType);
    }

    private static RequiredArgumentBuilder b(Object[] objectArray) {
        SuggestionProvider suggestionProvider = (SuggestionProvider)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return RequiredArgumentBuilder.argument((String)"user", (ArgumentType)StringArgumentType.word()).suggests(suggestionProvider);
    }

    static {
        n = 68896693074853L;
        long l = n ^ 0x1162C64DCBDL;
        long l2 = l ^ 0x1D753E4890CFL;
        q = new HashMap(13);
        ZkmStringPool.a("r", (int)22, (long)7169210219218340311L, (long)l);
        a = new CommandDispatcher();
        b = AddCommandHelper.a(new Object[]{() -> MutesTaskHelper.a.c(new Object[0])});
        c = AddCommandHelper.a(new Object[]{() -> MutesTaskHelper.a.d(new Object[0])});
        d = AddCommandHelper.a(new Object[]{() -> MutesTaskHelper.a.e(new Object[0])});
        e = AddCommandHelper.a(new Object[]{() -> MutesTaskHelper.a.a(new Object[0])});
        f = AddCommandHelper.a(new Object[]{() -> MutesTaskHelper.a.b(new Object[0])});
        g = AddCommandHelper.a(new Object[]{() -> {
            long l = n ^ 0x6F177D886944L;
            long l2 = l ^ 0x3EA935360E65L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            return new ArrayList(IrcUsernameCryptoHelper.a.a(objectArray));
        }});
        h = AddCommandHelper.a(new Object[]{() -> DenyTaskHelper.a.a(new Object[0])});
        i = AddCommandHelper.a(new Object[]{() -> {
            long l = n ^ 0x2AACBC0C4D45L;
            long l2 = l ^ 0x726A137CE914L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            return PingIdTaskHelper.a.a(objectArray);
        }});
        j = AddCommandHelper.a(new Object[]{AddCommandHelper::a});
        k = AddCommandHelper.a(new Object[]{() -> {
            long l;
            long l2 = l = n ^ 0x588BFE72956BL;
            long l3 = l2 ^ 0x935B6CCF24AL;
            long l4 = l2 ^ 0x14A9317E5402L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = IrcUsernameCryptoHelper.a.a(objectArray);
            objectArray2[0] = l4;
            Set set = AddCommandHelper.a(objectArray2);
            ArrayList<String> arrayList = new ArrayList<String>();
            Iterator iterator = MutesTaskHelper.a.c(new Object[0]).iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)3156188464614101148L, (long)l);
            while (iterator.hasNext()) {
                block6: {
                    boolean bl;
                    String string = (String)iterator.next();
                    
                    bl = set.contains(string.toLowerCase());
                    if (callSite == false) break block6;
                
                    {
                        if (!bl) break block6;
                    }
                    bl = arrayList.add(string);
                }
                if (callSite != false) continue;
            }
            return arrayList;
        }});
        AddCommandHelper.l = AddCommandHelper.a(new Object[]{() -> {
            long l = n ^ 0x98CFEB4A4AAL;
            long l2 = l ^ 0x5832B60AC38BL;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(MutesTaskHelper.a.c(new Object[0]));
            linkedHashSet.addAll(MutesTaskHelper.a.a(new Object[0]));
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            linkedHashSet.addAll(IrcUsernameCryptoHelper.a.a(objectArray));
            linkedHashSet.addAll(MutesTaskHelper.a.a(new Object[0]));
            return new ArrayList(linkedHashSet);
        }});
        AddCommandHelper.a(new Object[]{"help"});
        AddCommandHelper.a(new Object[]{"commands"});
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = g;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "reason";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l2;
        objectArray3[0] = c;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l2;
        objectArray4[0] = c;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l2;
        objectArray5[0] = b;
        a.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)AddCommandHelper.a(new Object[]{"friend"}).then(AddCommandHelper.a(new Object[]{"add"}).then(AddCommandHelper.b(objectArray).then((ArgumentBuilder)AddCommandHelper.a(objectArray2))))).then(AddCommandHelper.a(new Object[]{"accept"}).then((ArgumentBuilder)AddCommandHelper.b(objectArray3)))).then(AddCommandHelper.a(new Object[]{"deny"}).then((ArgumentBuilder)AddCommandHelper.b(objectArray4)))).then(AddCommandHelper.a(new Object[]{"del"}).then((ArgumentBuilder)AddCommandHelper.b(objectArray5)))).then((ArgumentBuilder)AddCommandHelper.a(new Object[]{"list"}))).then((ArgumentBuilder)AddCommandHelper.a(new Object[]{"requests"})));
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l2;
        objectArray6[0] = b;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = StringArgumentType.greedyString();
        objectArray7[0] = "message";
        a.register((LiteralArgumentBuilder)AddCommandHelper.a(new Object[]{"dm"}).then(AddCommandHelper.b(objectArray6).then((ArgumentBuilder)AddCommandHelper.a(objectArray7))));
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = l2;
        objectArray8[0] = b;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = StringArgumentType.greedyString();
        objectArray9[0] = "message";
        a.register((LiteralArgumentBuilder)AddCommandHelper.a(new Object[]{"msg"}).then(AddCommandHelper.b(objectArray8).then((ArgumentBuilder)AddCommandHelper.a(objectArray9))));
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = StringArgumentType.greedyString();
        objectArray10[0] = "message";
        a.register((LiteralArgumentBuilder)AddCommandHelper.a(new Object[]{"reply"}).then((ArgumentBuilder)AddCommandHelper.a(objectArray10)));
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = StringArgumentType.greedyString();
        objectArray11[0] = "message";
        a.register((LiteralArgumentBuilder)AddCommandHelper.a(new Object[]{"r"}).then((ArgumentBuilder)AddCommandHelper.a(objectArray11)));
        AddCommandHelper.a(new Object[]{"inbox"});
        AddCommandHelper.a(new Object[]{"online"});
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = l2;
        objectArray12[0] = AddCommandHelper.l;
        a.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)AddCommandHelper.a(new Object[]{"mute"}).then((ArgumentBuilder)AddCommandHelper.a(new Object[]{"list"}))).then((ArgumentBuilder)AddCommandHelper.b(objectArray12)));
        Object[] objectArray13 = new Object[2];
        objectArray13[1] = l2;
        objectArray13[0] = d;
        a.register((LiteralArgumentBuilder)AddCommandHelper.a(new Object[]{"unmute"}).then((ArgumentBuilder)AddCommandHelper.b(objectArray13)));
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = l2;
        objectArray14[0] = k;
        Object[] objectArray15 = new Object[2];
        objectArray15[1] = l2;
        objectArray15[0] = h;
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = l2;
        objectArray16[0] = h;
        Object[] objectArray17 = new Object[2];
        objectArray17[1] = l2;
        objectArray17[0] = e;
        a.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)AddCommandHelper.a(new Object[]{"party"}).then(AddCommandHelper.a(new Object[]{"invite"}).then((ArgumentBuilder)AddCommandHelper.b(objectArray14)))).then(AddCommandHelper.a(new Object[]{"accept"}).then((ArgumentBuilder)AddCommandHelper.b(objectArray15)))).then(AddCommandHelper.a(new Object[]{"deny"}).then((ArgumentBuilder)AddCommandHelper.b(objectArray16)))).then(AddCommandHelper.a(new Object[]{"kick"}).then((ArgumentBuilder)AddCommandHelper.b(objectArray17)))).then((ArgumentBuilder)AddCommandHelper.a(new Object[]{"leave"}))).then((ArgumentBuilder)AddCommandHelper.a(new Object[]{"disband"}))).then((ArgumentBuilder)AddCommandHelper.a(new Object[]{"list"})));
        a.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)AddCommandHelper.a(new Object[]{"channel"}).then((ArgumentBuilder)AddCommandHelper.a(new Object[]{"main"}))).then((ArgumentBuilder)AddCommandHelper.a(new Object[]{"party"})));
        a.register((LiteralArgumentBuilder)AddCommandHelper.a(new Object[]{"cape"}).then((ArgumentBuilder)RequiredArgumentBuilder.argument((String)"name", (ArgumentType)StringArgumentType.word()).suggests(f)));
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = StringArgumentType.word();
        objectArray18[0] = "x";
        Object[] objectArray19 = new Object[2];
        objectArray19[1] = StringArgumentType.word();
        objectArray19[0] = "y";
        Object[] objectArray20 = new Object[2];
        objectArray20[1] = StringArgumentType.word();
        objectArray20[0] = "z";
        Object[] objectArray21 = new Object[2];
        objectArray21[1] = l2;
        objectArray21[0] = j;
        a.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)AddCommandHelper.a(new Object[]{"ping"}).then(AddCommandHelper.a(new Object[]{"block"}).then(AddCommandHelper.a(objectArray18).then(AddCommandHelper.a(objectArray19).then((ArgumentBuilder)AddCommandHelper.a(objectArray20)))))).then(AddCommandHelper.a(new Object[]{"entity"}).then((ArgumentBuilder)AddCommandHelper.b(objectArray21))));
        Object[] objectArray22 = new Object[2];
        objectArray22[1] = StringArgumentType.word();
        objectArray22[0] = "x";
        Object[] objectArray23 = new Object[2];
        objectArray23[1] = StringArgumentType.word();
        objectArray23[0] = "y";
        Object[] objectArray24 = new Object[2];
        objectArray24[1] = StringArgumentType.word();
        objectArray24[0] = "z";
        Object[] objectArray25 = new Object[2];
        objectArray25[1] = l2;
        objectArray25[0] = i;
        a.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)AddCommandHelper.a(new Object[]{"unping"}).then(AddCommandHelper.a(new Object[]{"block"}).then(AddCommandHelper.a(objectArray22).then(AddCommandHelper.a(objectArray23).then((ArgumentBuilder)AddCommandHelper.a(objectArray24)))))).then(AddCommandHelper.a(new Object[]{"entity"}).then((ArgumentBuilder)AddCommandHelper.b(objectArray25))));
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

