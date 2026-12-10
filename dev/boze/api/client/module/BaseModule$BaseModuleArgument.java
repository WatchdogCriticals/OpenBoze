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
package dev.boze.api.client.module;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.api.client.ModuleManager;
import dev.boze.api.client.module.BaseModule;
import dev.boze.client.core.ZkmStringPool;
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
public class BaseModule$BaseModuleArgument
implements ArgumentType {
    private static final Collection EXAMPLES;
    private static final DynamicCommandExceptionType NO_SUCH_MODULE;
    private static final long a;

    public static BaseModule$BaseModuleArgument module() {
        return new BaseModule$BaseModuleArgument();
    }

    public static BaseModule getModule(CommandContext commandContext, String string) {
        return (BaseModule)commandContext.getArgument(string, BaseModule.class);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BaseModule parse(StringReader stringReader) {
        BaseModule baseModule;
        long l;
        block21: {
            BaseModule baseModule2;
            block22: {
                l = a ^ 0x768B46B37E22L;
                String string = stringReader.readString();
                CallSite callSite = ZkmStringPool.a("r", (long)-2553494503269783954L, (long)l);
                baseModule2 = null;
                for (BaseModule baseModule3 : ModuleManager.getModules()) {
                    BaseModule baseModule4;
                    block19: {
                        block20: {
                            BaseModule baseModule5;
                            
                            baseModule4 = baseModule3;
                            if (callSite == null) break block19;
                        
                            {
                                if (baseModule4.getTitle().equalsIgnoreCase(string)) break block20;
                                baseModule5 = baseModule3;
                            }
                            if (!baseModule5.getName().equalsIgnoreCase(string)) continue;
                        }
                        baseModule4 = baseModule3;
                    }
                    baseModule2 = baseModule4;
                    break;
                }
                
                baseModule = baseModule2;
                if (callSite == null) break block21;
            
                {
                    if (baseModule != null) break block22;
                    throw NO_SUCH_MODULE.create((Object)string);
                }
            }
            baseModule = baseModule2;
        }
        
        if (ZkmStringPool.a("r", (long)-2571368737282707740L, (long)l) != false) return baseModule;
        ZkmStringPool.a("r", (Object)"X22EIc", (long)-2593331856523437958L, (long)l);
        return baseModule;
    
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest((Iterable)ModuleManager.getModules().stream().map(BaseModule::getTitle).collect(Collectors.toList()), (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return EXAMPLES;
    }

    public Object parse(StringReader stringReader) {
        return this.parse(stringReader);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 59049625888590L;
        long l = a ^ 0x632A9EAA6C43L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -3036994491437368924L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                EXAMPLES = ModuleManager.getModules().stream().limit(l3).map(BaseModule::getTitle).collect(Collectors.toList());
                NO_SUCH_MODULE = new DynamicCommandExceptionType(object -> {
                    long l = a ^ 0x62656FB22D69L;
                    return ZkmStringPool.a("r", (Object)("Module with name " + String.valueOf(object) + " doesn't exist."), (long)-8157947887944409180L, (long)l);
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

