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
import dev.boze.client.settings.ModeOption;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;

public class ArgumentTypeImpl9
implements ArgumentType {
    public final ModeOption a;
    private static final long b = 80828836530693L;
    private static final long c;

    public ArgumentTypeImpl9(ModeOption modeOption) {
        ModeOption modeOption2 = modeOption;
        Objects.requireNonNull(modeOption2);
        this.a = modeOption2;
    }

    public Enum a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringReader stringReader = (StringReader)objectArray[1];
        long l2 = (l = b ^ l) ^ 0x4CCB33809E72L;
        String string = stringReader.readUnquotedString();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l2;
        return this.a.c(objectArray2);
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        ArrayList<String> arrayList;
        block4: {
            long l = b ^ 0x620EA295CCE6L;
            ArrayList<String> arrayList2 = new ArrayList<String>();
            Enum[] enumArray = (Enum[])this.a.n.getClass().getEnumConstants();
            CallSite callSite = ZkmStringPool.a("r", (long)146179546212088063L, (long)l);
            for (Enum enum_ : enumArray) {
                
                arrayList = arrayList2;
                if (callSite != false) {
                    arrayList.add(enum_.name().toLowerCase(Locale.ROOT));
                    continue;
                }
                break block4;
            
            }
            arrayList = arrayList2;
        }
        return SharedSuggestionProvider.suggest(arrayList, (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        Collection<String> collection;
        block4: {
            long l = b ^ 0x40F34F649169L;
            ArrayList arrayList = new ArrayList();
            Enum[] enumArray = (Enum[])this.a.n.getClass().getEnumConstants();
            CallSite callSite = ZkmStringPool.a("r", (long)6883883388665030000L, (long)l);
            for (Enum enum_ : enumArray) {
                
                collection = arrayList;
                if (callSite != false) {
                    ((ArrayList)collection).add(enum_.name().toLowerCase(Locale.ROOT));
                    continue;
                }
                break block4;
            
            }
            collection = arrayList.stream().limit(c).collect(Collectors.toList());
        }
        return collection;
    }

    public Object parse(StringReader stringReader) {
        long l = b ^ 0x69F465BE363BL;
        long l2 = l ^ 0x104161D41F3EL;
        Object[] objectArray = new Object[2];
        objectArray[1] = stringReader;
        objectArray[0] = l2;
        return this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = b ^ 0x74D5AA97D6CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2132173829663527732L;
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

