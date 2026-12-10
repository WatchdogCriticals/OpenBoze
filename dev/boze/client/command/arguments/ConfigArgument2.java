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
import dev.boze.client.settings.CommandOption;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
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
public class ConfigArgument2
implements ArgumentType {
    private static final DynamicCommandExceptionType a;
    private final CommandOption b;
    private static final long c;
    private static final Map f;
    private static final long g;
    private static final long h;

    public static ConfigArgument2 a(Object[] objectArray) {
        CommandOption commandOption = (CommandOption)objectArray[0];
        return new ConfigArgument2(commandOption);
    }

    private ConfigArgument2(CommandOption commandOption) {
        this.b = commandOption;
    }

    private Set a(Object[] objectArray) {
        return this.b.n.stream().map(string -> string.substring(string.lastIndexOf((int)g) + 1)).collect(Collectors.toUnmodifiableSet());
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
            l = c ^ l;
            String string3 = stringReader.readString();
            string2 = null;
            CallSite callSite = ZkmStringPool.a("r", (long)-6379242830884542716L, (long)l);
            for (String string4 : this.a(new Object[0])) {
                String string5;
                block11: {
                    
                    string5 = string4;
                    if (callSite == false) break block11;
                
                    {
                        if (!string5.equalsIgnoreCase(string3)) continue;
                    }
                    string5 = string4;
                }
                string2 = string5;
                break;
            }
            
            string = string2;
            if (callSite == false) return string;
        
            {
                if (string != null) break block12;
                throw a.create((Object)string3);
            }
        }
        string = string2;
        return string;
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest((Iterable)this.a(new Object[0]), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return this.a(new Object[0]).stream().limit(h).collect(Collectors.toList());
    }

    public Object parse(StringReader stringReader) {
        long l = c ^ 0x65F92818122CL;
        long l2 = l ^ 0x7B5B1485B061L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = stringReader;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 119783724082520L;
        f = new HashMap(13);
        long l = c ^ 0x5D0868728DFCL;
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
        long l2 = 3445115960441427210L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        g = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l3 = 3779218673627087594L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                h = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                a = new DynamicCommandExceptionType(object -> {
                    long l = c ^ 0x4AF87AD74669L;
                    return ZkmStringPool.a("r", (Object)("Config with name " + String.valueOf(object) + " doesn't exist"), (long)-6350264287492901198L, (long)l);
                });
                return;
            }
            byArray5 = byArray5;
            byArray5[n] = (byte)(l << n * 8 >>> 56);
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

