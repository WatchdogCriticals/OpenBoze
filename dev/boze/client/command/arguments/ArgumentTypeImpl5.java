/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.commands.SharedSuggestionProvider
 *  net.minecraft.world.level.block.Block
 */
package dev.boze.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBaseSubclass5;
import java.security.Key;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.world.level.block.Block;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ArgumentTypeImpl5
implements ArgumentType {
    private final OptionBaseSubclass5 a;
    private static final long b = 72436637050786L;
    private static final long c;

    public ArgumentTypeImpl5(OptionBaseSubclass5 optionBaseSubclass5) {
        this.a = optionBaseSubclass5;
    }

    public static ArgumentTypeImpl5 a(Object[] objectArray) {
        OptionBaseSubclass5 optionBaseSubclass5 = (OptionBaseSubclass5)objectArray[0];
        return new ArgumentTypeImpl5(optionBaseSubclass5);
    }

    public Block a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringReader stringReader = (StringReader)objectArray[1];
        long l2 = (l = b ^ l) ^ 0x7FDEB066DB3CL;
        String string = stringReader.getRemaining();
        stringReader.setCursor(stringReader.getTotalLength());
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l2;
        return OptionBaseSubclass5.a(objectArray2);
    }

    public static Block b(Object[] objectArray) {
        CommandContext commandContext = (CommandContext)objectArray[0];
        String string = (String)objectArray[1];
        return (Block)commandContext.getArgument(string, Block.class);
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest((Iterable)this.a.a(new Object[0]).stream().map(block -> {
            long l = b ^ 0x531CC9DA775AL;
            return ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)5986223395567130784L, (long)l);
        }).collect(Collectors.toList()), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return this.a.a(new Object[0]).stream().limit(c).map(block -> {
            long l = b ^ 0x7E38935F60B0L;
            return ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)4970139257582407498L, (long)l);
        }).collect(Collectors.toList());
    }

    public Object parse(StringReader stringReader) {
        long l = b ^ 0x7B4C8A174FB0L;
        long l2 = l ^ 0x76216813258EL;
        Object[] objectArray = new Object[2];
        objectArray[1] = stringReader;
        objectArray[0] = l2;
        return this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = b ^ 0x7D4B9FDC8329L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -8235289155435366992L;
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

