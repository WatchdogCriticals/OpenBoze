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
import dev.boze.client.systems.modules.client.Colors;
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
public class ColorArgument
implements ArgumentType {
    private static final DynamicCommandExceptionType a;
    private static final long b;
    private static final Map e;
    private static final long f;

    public static ColorArgument a(Object[] objectArray) {
        return new ColorArgument();
    }

    private ColorArgument() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public String a(Object[] objectArray) {
        String string;
        reference var5_6;
        long l;
        block16: {
            String string2;
            block17: {
                StringReader stringReader = (StringReader)objectArray[0];
                l = (Long)objectArray[1];
                l = b ^ l;
                String string3 = stringReader.readString();
                string2 = null;
                var5_6 = ZkmStringPool.a("r", (long)1742618198504953939L, (long)l);
                HashMap hashMap = Colors.x.y;
                synchronized (hashMap) {
                    for (String string4 : Colors.x.y.keySet()) {
                        String string5;
                        block15: {
                            string5 = string4;
                            if (var5_6 == false) break block15;
                            {
                                catch (MatchException matchException) {
                                    throw ZkmStringPool.a("r", (Object)matchException, (long)1866124842024966597L, (long)l);
                                }
                            }
                            
                            if (!string5.equalsIgnoreCase(string3)) continue;
                            string5 = string4;
                        
                        }
                        string2 = string5;
                        break;
                    }
                }
                
                string = string2;
                if (var5_6 == false) break block16;
            
                if (string != null) break block17;
                throw a.create((Object)string3);
            }
            string = string2;
        }
        
        if (ZkmStringPool.a("r", (long)1808535949991395985L, (long)l) == false) return string;
        ZkmStringPool.a("r", (int)(++var5_6), (long)1758265981560729667L, (long)l);
        return string;
    
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        HashMap hashMap = Colors.x.y;
        synchronized (hashMap) {
            return SharedSuggestionProvider.suggest(Colors.x.y.keySet(), (SuggestionsBuilder)suggestionsBuilder);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Collection getExamples() {
        HashMap hashMap = Colors.x.y;
        synchronized (hashMap) {
            return Colors.x.y.keySet().stream().limit(f).collect(Collectors.toList());
        }
    }

    public Object parse(StringReader stringReader) {
        long l = b ^ 0x223B25500CE9L;
        long l2 = l ^ 0x5AEC7DE211F3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = stringReader;
        return this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 42024742439776L;
        e = new HashMap(13);
        long l = b ^ 0x202979348861L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -8793864261912521150L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new DynamicCommandExceptionType(object -> {
                    long l = b ^ 0x57C6E685EAB0L;
                    return ZkmStringPool.a("r", (Object)("Color with name " + String.valueOf(object) + " doesn't exist"), (long)-6539785545957313453L, (long)l);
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

