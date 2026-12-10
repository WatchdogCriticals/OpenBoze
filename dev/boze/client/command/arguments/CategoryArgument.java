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
import dev.boze.client.enums.HudGraphMode;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class CategoryArgument
implements ArgumentType {
    private static final Collection a;
    private static final DynamicCommandExceptionType b;
    private static final long c;

    public static CategoryArgument a(Object[] objectArray) {
        return new CategoryArgument();
    }

    public static HudGraphMode a(Object[] objectArray) {
        CommandContext commandContext = (CommandContext)objectArray[0];
        String string = (String)objectArray[1];
        return (HudGraphMode)((Object)commandContext.getArgument(string, HudGraphMode.class));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public HudGraphMode b(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        block9: {
            StringReader stringReader = (StringReader)objectArray[0];
            long l = (Long)objectArray[1];
            l = c ^ l;
            String string = stringReader.readString();
            callSite2 = null;
            CallSite callSite3 = ZkmStringPool.a("r", (long)3550019448433930552L, (long)l);
            CallSite callSite4 = ZkmStringPool.a("r", (long)3501358583113435540L, (long)l);
            int n = ((CallSite)callSite4).length;
            int n2 = 0;
            while (n2 < n) {
                block8: {
                    CallSite callSite5 = callSite4[n2];
                    
                    if (callSite3 == false) continue;
                    if (!((Enum)((Object)callSite5)).name().equalsIgnoreCase(string)) break block8;
                
                    callSite2 = callSite5;
                    break;
                }
                ++n2;
            }
            
            callSite = callSite2;
            if (callSite3 == false) return callSite;
        
            if (callSite != null) break block9;
            throw b.create((Object)string);
        }
        callSite = callSite2;
        return callSite;
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        long l = c ^ 0x77FFDC95D7CFL;
        return SharedSuggestionProvider.suggest(Stream.of(ZkmStringPool.a("r", (long)-3151056231906333370L, (long)l)).map(Enum::name), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return a;
    }

    public Object parse(StringReader stringReader) {
        long l = c ^ 0x47F352D6EFDEL;
        long l2 = l ^ 0xAC1EEC1DBAFL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = stringReader;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 99869344532332L;
        long l = c ^ 0x79AAEB8B9643L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -2123908940233406128L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = Stream.of(ZkmStringPool.a("r", (long)-7653518641913172790L, (long)l)).limit(l3).map(Enum::name).collect(Collectors.toList());
                b = new DynamicCommandExceptionType(object -> {
                    long l = c ^ 0xE425CC58A9CL;
                    return ZkmStringPool.a("r", (Object)("Category with name " + String.valueOf(object) + " doesn't exist."), (long)-8566366726643722125L, (long)l);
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

