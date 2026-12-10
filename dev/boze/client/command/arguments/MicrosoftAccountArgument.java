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
import dev.boze.client.gui.components.AccountComponent1;
import dev.boze.client.gui.components.ClientComponent82;
import dev.boze.client.utils.AccountsUuidHelper;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Collection;
import java.util.Iterator;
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
public class MicrosoftAccountArgument
implements ArgumentType {
    private static final DynamicCommandExceptionType a;
    private static final long b;
    private static final long d;

    public static MicrosoftAccountArgument a(Object[] objectArray) {
        return new MicrosoftAccountArgument();
    }

    public static AccountsUuidHelper a(Object[] objectArray) {
        CommandContext commandContext = (CommandContext)objectArray[0];
        String string = (String)objectArray[1];
        return (AccountsUuidHelper)commandContext.getArgument(string, AccountsUuidHelper.class);
    }

    private Set a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        return ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-4844859924447272508L, (long)l))).a(new Object[0]).stream().filter(clientComponent82 -> clientComponent82 instanceof AccountsUuidHelper).map(ClientComponent82::a).collect(Collectors.toUnmodifiableSet());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AccountsUuidHelper b(Object[] objectArray) {
        StringReader stringReader = (StringReader)objectArray[0];
        long l = (Long)objectArray[1];
        l = b ^ l;
        String string = stringReader.readString();
        CallSite callSite = ZkmStringPool.a("r", (long)-225349312451715396L, (long)l);
        Iterator iterator = ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-68476979931045365L, (long)l))).a(new Object[0]).iterator();
        while (iterator.hasNext()) {
            AccountsUuidHelper accountsUuidHelper;
            ClientComponent82 clientComponent82;
            ClientComponent82 clientComponent822 = (ClientComponent82)iterator.next();
            
            clientComponent82 = clientComponent822;
        
            {
                if (!(clientComponent82 instanceof AccountsUuidHelper)) continue;
            }
            AccountsUuidHelper accountsUuidHelper2 = (AccountsUuidHelper)clientComponent822;
            
            accountsUuidHelper = accountsUuidHelper2;
        
            {
                if (accountsUuidHelper.a().equalsIgnoreCase(string)) return accountsUuidHelper2;
            }
        }
        throw a.create((Object)string);
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        long l = b ^ 0x76173D601DBL;
        long l2 = l ^ 0x3314DECCB8DCL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return SharedSuggestionProvider.suggest((Iterable)this.a(objectArray), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        long l = b ^ 0x5C7A9DBDD89BL;
        long l2 = l ^ 0x680F30A7619CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return this.a(objectArray).stream().limit(d).collect(Collectors.toList());
    }

    public Object parse(StringReader stringReader) {
        long l = b ^ 0x45A8F1C11D33L;
        long l2 = l ^ 0x50C093FBE7FBL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = stringReader;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 98278631269368L;
        long l = b ^ 0x5DD811D3780DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -2597554249215358437L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new DynamicCommandExceptionType(object -> {
                    long l = b ^ 0x498728F151D7L;
                    return ZkmStringPool.a("r", (Object)("No Microsoft account named " + String.valueOf(object)), (long)-5277828802449119316L, (long)l);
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

