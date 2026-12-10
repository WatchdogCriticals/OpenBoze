/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.commands.SharedSuggestionProvider
 */
package dev.boze.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.commands.SharedSuggestionProvider;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PlayerArgument2
implements ArgumentType,
MinecraftAccessor {
    private static Collection a;
    private static final long c;

    public static PlayerArgument2 a(Object[] objectArray) {
        return new PlayerArgument2();
    }

    public static PlayerInfo a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        CommandContext commandContext = (CommandContext)objectArray[1];
        return (PlayerInfo)commandContext.getArgument("player", PlayerInfo.class);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public PlayerInfo b(Object[] objectArray) {
        PlayerInfo playerInfo;
        PlayerInfo playerInfo2;
        StringReader stringReader = (StringReader)objectArray[0];
        long l = (Long)objectArray[1];
        l = c ^ l;
        String string = stringReader.readString();
        PlayerInfo playerInfo3 = null;
        CallSite callSite = ZkmStringPool.a("r", (long)-2661854427689116813L, (long)l);
        Iterator iterator = PlayerArgument2.l.getConnection().getOnlinePlayers().iterator();
        while (true) {
            if (!iterator.hasNext()) return playerInfo3;
            playerInfo2 = (PlayerInfo)iterator.next();
            
            playerInfo = playerInfo2;
            if (callSite == false) return playerInfo;
            continue;
        
            {
                if (!playerInfo.getProfile().name().equalsIgnoreCase(string)) continue;
            }
            break;
        }
        playerInfo = playerInfo2;
        return playerInfo;
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest(l.getConnection().getOnlinePlayers().stream().map(playerInfo -> playerInfo.getProfile().name()), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return a;
    }

    public Object parse(StringReader stringReader) {
        long l = c ^ 0x509281A6CAF2L;
        long l2 = l ^ 0x1FC15DDA14C8L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = stringReader;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        c = 77752093495931L;
        long l = c ^ 0x204B6C839F80L;
        if (ZkmStringPool.a("r", (long)5470772294416558479L, (long)l) != false) {
            ZkmStringPool.a("r", (int)90, (long)5226290697783271586L, (long)l);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l2 = 6115058976021199745L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        
        if (PlayerArgument2.l.getConnection() == null) return;
        a = PlayerArgument2.l.getConnection().getOnlinePlayers().stream().limit(l3).map(playerInfo -> playerInfo.getProfile().name()).collect(Collectors.toList());
        return;
    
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

