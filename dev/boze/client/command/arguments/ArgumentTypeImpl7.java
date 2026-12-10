/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.commands.SharedSuggestionProvider
 *  net.minecraft.world.entity.EntityType
 */
package dev.boze.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.settings.OptionBaseSubclass7;
import java.security.Key;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.world.entity.EntityType;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ArgumentTypeImpl7
implements ArgumentType {
    private final OptionBaseSubclass7 a;
    private static final long b = 14597573406657L;
    private static final long c;

    public ArgumentTypeImpl7(OptionBaseSubclass7 optionBaseSubclass7) {
        this.a = optionBaseSubclass7;
    }

    public static ArgumentTypeImpl7 a(Object[] objectArray) {
        OptionBaseSubclass7 optionBaseSubclass7 = (OptionBaseSubclass7)objectArray[0];
        return new ArgumentTypeImpl7(optionBaseSubclass7);
    }

    public EntityType a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringReader stringReader = (StringReader)objectArray[1];
        long l2 = (l = b ^ l) ^ 0x1A89A023745L;
        String string = stringReader.getRemaining();
        stringReader.setCursor(stringReader.getTotalLength());
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l2;
        return OptionBaseSubclass7.a(objectArray2);
    }

    public static EntityType b(Object[] objectArray) {
        CommandContext commandContext = (CommandContext)objectArray[0];
        String string = (String)objectArray[1];
        return (EntityType)commandContext.getArgument(string, EntityType.class);
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest((Iterable)this.a.a(new Object[0]), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return this.a.a(new Object[0]).stream().limit(c).collect(Collectors.toList());
    }

    public Object parse(StringReader stringReader) {
        long l = b ^ 0x78B5015A6858L;
        long l2 = l ^ 0x133786E01FF2L;
        Object[] objectArray = new Object[2];
        objectArray[1] = stringReader;
        objectArray[0] = l2;
        return this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = b ^ 0x1223CF915006L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -4184184158912021717L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                c = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

