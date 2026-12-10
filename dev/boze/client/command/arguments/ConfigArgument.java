/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.commands.SharedSuggestionProvider
 */
package dev.boze.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.MainProfileTaskHelper;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ConfigArgument
implements ArgumentType {
    private static final DynamicCommandExceptionType a;
    private static final long b;
    private static final Map e;
    private static final long f;

    public static ConfigArgument a(Object[] objectArray) {
        return new ConfigArgument();
    }

    private ConfigArgument() {
    }

    public static String a(Object[] objectArray) {
        CommandContext commandContext = (CommandContext)objectArray[0];
        String string = (String)objectArray[1];
        return (String)commandContext.getArgument(string, String.class);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String b(Object[] objectArray) {
        String string;
        String string2;
        block12: {
            StringReader stringReader = (StringReader)objectArray[0];
            long l = (Long)objectArray[1];
            l = b ^ l;
            String string3 = stringReader.readString();
            CallSite callSite = ZkmStringPool.a("r", (long)-6688583070627298994L, (long)l);
            string2 = null;
            for (String string4 : MainProfileTaskHelper.a) {
                String string5;
                block11: {
                    
                    string5 = string4;
                    if (callSite != false) break block11;
                
                    {
                        if (!string5.equalsIgnoreCase(string3)) continue;
                    }
                    string5 = string4;
                }
                string2 = string5;
                break;
            }
            
            string = string2;
            if (callSite != false) return string;
        
            {
                if (string != null) break block12;
                throw a.create((Object)string3);
            }
        }
        string = string2;
        return string;
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest((Iterable)MainProfileTaskHelper.a, (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return MainProfileTaskHelper.a.stream().limit(f).collect(Collectors.toList());
    }

    public Object parse(StringReader stringReader) {
        long l = b ^ 0x16B4AF4097F6L;
        long l2 = l ^ 0x700CD0432CCL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = stringReader;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 112702165031728L;
        e = new HashMap(13);
        long l = b ^ 0x3685815D0A07L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -2333995486688816145L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new DynamicCommandExceptionType(object -> {
                    long l = b ^ 0x62C41C6CEEC0L;
                    return ZkmStringPool.a("r", (Object)("Config with name " + String.valueOf(object) + " doesn't exist"), (long)-1072289871075696525L, (long)l);
                });
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

