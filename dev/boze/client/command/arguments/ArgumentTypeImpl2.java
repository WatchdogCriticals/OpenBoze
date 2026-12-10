/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.commands.SharedSuggestionProvider
 */
package dev.boze.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.AccountComponent1;
import dev.boze.client.gui.components.ClientComponent82;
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
import net.minecraft.commands.SharedSuggestionProvider;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ArgumentTypeImpl2
implements ArgumentType {
    private static final long a = 53438642984248L;
    private static final long b;

    private ArgumentTypeImpl2() {
    }

    public static ArgumentTypeImpl2 a(Object[] objectArray) {
        return new ArgumentTypeImpl2();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent82 a(Object[] objectArray) {
        ClientComponent82 clientComponent82;
        ClientComponent82 clientComponent822;
        long l = (Long)objectArray[0];
        StringReader stringReader = (StringReader)objectArray[1];
        l = a ^ l;
        String string = stringReader.readString();
        CallSite callSite = ZkmStringPool.a("r", (long)-8032781604797065896L, (long)l);
        Iterator iterator = ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-7808975467926434137L, (long)l))).a(new Object[0]).iterator();
        while (true) {
            if (!iterator.hasNext()) return null;
            clientComponent822 = (ClientComponent82)iterator.next();
            
            clientComponent82 = clientComponent822;
            if (callSite != false) return clientComponent82;
            continue;
        
            {
                if (!clientComponent82.a().equalsIgnoreCase(string)) continue;
            }
            break;
        }
        clientComponent82 = clientComponent822;
        return clientComponent82;
    }

    public static ClientComponent82 b(Object[] objectArray) {
        CommandContext commandContext = (CommandContext)objectArray[0];
        String string = (String)objectArray[1];
        return (ClientComponent82)commandContext.getArgument(string, ClientComponent82.class);
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        long l = a ^ 0x7C0DFFDACDBAL;
        return SharedSuggestionProvider.suggest((Iterable)((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-2502064658561761215L, (long)l))).a(new Object[0]).stream().map(clientComponent82 -> clientComponent82.a()).collect(Collectors.toList()), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        long l = a ^ 0x1DE19281DE07L;
        return ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-3532088060340268036L, (long)l))).a(new Object[0]).stream().limit(b).map(clientComponent82 -> clientComponent82.a()).collect(Collectors.toList());
    }

    public Object parse(StringReader stringReader) {
        long l = a ^ 0x20FF1C9B7973L;
        long l2 = l ^ 0x7F3457CBEF17L;
        Object[] objectArray = new Object[2];
        objectArray[1] = stringReader;
        objectArray[0] = l2;
        return this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x6808EA2650D0L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 310500719441657879L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

