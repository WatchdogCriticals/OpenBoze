/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.client.player.AbstractClientPlayer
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
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.commands.SharedSuggestionProvider;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PlayerArgument
implements ArgumentType,
MinecraftAccessor {
    private static Collection a;
    private static final long b;

    public static PlayerArgument a(Object[] objectArray) {
        return new PlayerArgument();
    }

    public static AbstractClientPlayer a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        CommandContext commandContext = (CommandContext)objectArray[1];
        return (AbstractClientPlayer)commandContext.getArgument("player", AbstractClientPlayer.class);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AbstractClientPlayer b(Object[] objectArray) {
        AbstractClientPlayer abstractClientPlayer;
        AbstractClientPlayer abstractClientPlayer2;
        long l = (Long)objectArray[0];
        StringReader stringReader = (StringReader)objectArray[1];
        l = b ^ l;
        String string = stringReader.readString();
        CallSite callSite = ZkmStringPool.a("r", (long)-5078324942552982555L, (long)l);
        AbstractClientPlayer abstractClientPlayer3 = null;
        Iterator iterator = PlayerArgument.l.level.players().iterator();
        while (true) {
            if (!iterator.hasNext()) return abstractClientPlayer3;
            abstractClientPlayer2 = (AbstractClientPlayer)iterator.next();
            
            abstractClientPlayer = abstractClientPlayer2;
            if (callSite != false) return abstractClientPlayer;
            continue;
        
            {
                if (!((String)((Object)ZkmStringPool.a("\u00fd", (Object)abstractClientPlayer.getName(), (long)-4957469571987489276L, (long)l))).equalsIgnoreCase(string)) continue;
            }
            break;
        }
        abstractClientPlayer = abstractClientPlayer2;
        return abstractClientPlayer;
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest(PlayerArgument.l.level.players().stream().map(abstractClientPlayer -> {
            long l = b ^ 0x28DA7246CE90L;
            return ZkmStringPool.a("\u00fd", (Object)abstractClientPlayer.getName(), (long)6159732107549757516L, (long)l);
        }), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return a;
    }

    public Object parse(StringReader stringReader) {
        long l = b ^ 0x499029415851L;
        long l2 = l ^ 0x1358328BE7C0L;
        Object[] objectArray = new Object[2];
        objectArray[1] = stringReader;
        objectArray[0] = l2;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        b = 59466363871049L;
        long l = b ^ 0x1140A0EE28DAL;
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
        long l2 = -313818957310118597L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        
        if (PlayerArgument.l.getConnection() == null) return;
        a = PlayerArgument.l.level.players().stream().limit(l3).map(abstractClientPlayer -> {
            long l = b ^ 0x68DB2920DF08L;
            return ZkmStringPool.a("\u00fd", (Object)abstractClientPlayer.getName(), (long)4963956032225427924L, (long)l);
        }).collect(Collectors.toList());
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

