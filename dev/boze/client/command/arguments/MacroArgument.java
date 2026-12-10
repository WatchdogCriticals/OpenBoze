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
import dev.boze.client.gui.components.ClientComponent103;
import dev.boze.client.gui.components.MacroComponent1;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Collection;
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
public class MacroArgument
implements ArgumentType {
    private static final Collection a;
    private static final DynamicCommandExceptionType b;
    private static final long c;

    public static MacroArgument a(Object[] objectArray) {
        return new MacroArgument();
    }

    public static ClientComponent103 a(Object[] objectArray) {
        CommandContext commandContext = (CommandContext)objectArray[0];
        String string = (String)objectArray[1];
        return (ClientComponent103)commandContext.getArgument(string, ClientComponent103.class);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent103 b(Object[] objectArray) {
        ClientComponent103 clientComponent103;
        ClientComponent103 clientComponent1032;
        block12: {
            long l = (Long)objectArray[0];
            StringReader stringReader = (StringReader)objectArray[1];
            l = c ^ l;
            String string = stringReader.readString();
            clientComponent1032 = null;
            CallSite callSite = ZkmStringPool.a("r", (long)2676672253797926726L, (long)l);
            for (ClientComponent103 clientComponent1033 : ((MacroComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)2767844292519155361L, (long)l))).a) {
                ClientComponent103 clientComponent1034;
                block11: {
                    
                    clientComponent1034 = clientComponent1033;
                    if (callSite != false) break block11;
                
                    {
                        if (!clientComponent1034.a().equalsIgnoreCase(string)) continue;
                    }
                    clientComponent1034 = clientComponent1033;
                }
                clientComponent1032 = clientComponent1034;
                break;
            }
            
            clientComponent103 = clientComponent1032;
            if (callSite != false) return clientComponent103;
        
            {
                if (clientComponent103 != null) break block12;
                throw b.create((Object)string);
            }
        }
        clientComponent103 = clientComponent1032;
        return clientComponent103;
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        long l = c ^ 0x2E3B8DF346E3L;
        return SharedSuggestionProvider.suggest((Iterable)((MacroComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-316376207013737644L, (long)l))).a.stream().map(ClientComponent103::a).collect(Collectors.toList()), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return a;
    }

    public Object parse(StringReader stringReader) {
        long l = c ^ 0x3647E5707872L;
        long l2 = l ^ 0x35EABC605B40L;
        Object[] objectArray = new Object[2];
        objectArray[1] = stringReader;
        objectArray[0] = l2;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 131575926667300L;
        long l = c ^ 0x5F086FFB5EA5L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -8067548825981795734L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = ((MacroComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-2028184746742803694L, (long)l))).a.stream().limit(l3).map(ClientComponent103::a).collect(Collectors.toList());
                b = new DynamicCommandExceptionType(object -> {
                    long l = c ^ 0x1E1EF5B37A34L;
                    return ZkmStringPool.a("r", (Object)("Macro with name " + String.valueOf(object) + " doesn't exist"), (long)-4107815042457888877L, (long)l);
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

