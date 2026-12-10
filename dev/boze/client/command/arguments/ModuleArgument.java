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
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.systems.modules.Module;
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
public class ModuleArgument
implements ArgumentType {
    private static final Collection a;
    private static final DynamicCommandExceptionType b;
    private static final long c;

    public static ModuleArgument a(Object[] objectArray) {
        return new ModuleArgument();
    }

    public static Module a(Object[] objectArray) {
        CommandContext commandContext = (CommandContext)objectArray[0];
        String string = (String)objectArray[1];
        return (Module)commandContext.getArgument(string, Module.class);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Module b(Object[] objectArray) {
        Module module;
        Module module2;
        block19: {
            StringReader stringReader = (StringReader)objectArray[0];
            long l = (Long)objectArray[1];
            l = c ^ l;
            String string = stringReader.readString();
            module2 = null;
            Iterator iterator = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)505633692330627682L, (long)l))).a.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)514659007484381016L, (long)l);
            while (iterator.hasNext()) {
                Module module3;
                block17: {
                    Module module4;
                    block18: {
                        Module module5;
                        module4 = (Module)iterator.next();
                        
                        module3 = module4;
                        if (callSite == false) break block17;
                    
                        {
                            if (((String)((Object)ZkmStringPool.a("\u00fd", (Object)module3, (long)367611258900895610L, (long)l))).equalsIgnoreCase(string)) break block18;
                            module5 = module4;
                        }
                        if (!module5.c.equalsIgnoreCase(string)) continue;
                    }
                    module3 = module4;
                }
                module2 = module3;
                break;
            }
            
            module = module2;
            if (callSite == false) return module;
        
            {
                if (module != null) break block19;
                throw b.create((Object)string);
            }
        }
        module = module2;
        return module;
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        long l = c ^ 0x4ED181147379L;
        long l2 = l ^ 0x1FED77CB89D8L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return SharedSuggestionProvider.suggest((Iterable)((Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-972931040727996647L, (long)l), (Object)objectArray, (long)-1077919355275861087L, (long)l)), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return a;
    }

    public Object parse(StringReader stringReader) {
        long l = c ^ 0x470CB45CA6EBL;
        long l2 = l ^ 0x567CD865A4FAL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = stringReader;
        return this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 128455669679123L;
        long l = c ^ 0x22D1EC39C6B4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 3857210426795725323L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)5166218522662621908L, (long)l))).a.stream().limit(l3).map(Module::a).collect(Collectors.toList());
                b = new DynamicCommandExceptionType(object -> {
                    long l = c ^ 0x4DDF18812441L;
                    return ZkmStringPool.a("r", (Object)("Module with name " + String.valueOf(object) + " doesn't exist."), (long)-6576298597071325743L, (long)l);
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

