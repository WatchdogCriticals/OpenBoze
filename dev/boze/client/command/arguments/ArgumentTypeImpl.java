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
import dev.boze.client.enums.ConfigProfileMode;
import dev.boze.client.utils.GETFileHelper;
import java.lang.invoke.CallSite;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import net.minecraft.commands.SharedSuggestionProvider;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ArgumentTypeImpl
implements ArgumentType {
    private static CopyOnWriteArrayList a;
    private static Collection b;
    private static final DynamicCommandExceptionType c;
    private static final long d;
    private static final Map g;

    public static ArgumentTypeImpl a(Object[] objectArray) {
        return new ArgumentTypeImpl();
    }

    private ArgumentTypeImpl() {
        long l = d ^ 0x578FDD9D300CL;
        long l2 = l ^ 0x3BF695D198F2L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = ConfigProfileMode.CONFIG;
        a = new CopyOnWriteArrayList<String>(Arrays.asList(GETFileHelper.a(objectArray)));
        b = a.stream().limit(3L).collect(Collectors.toList());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = d ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)587544676820961371L, (long)l);
        
        bl = a.contains(string);
        if (callSite == false) return;
    
        {
            if (bl) return;
        }
        bl = a.add(string);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void b(Object[] var0) {
        block5: {
            var2_1 = (Long)var0[0];
            var1_2 = (String)var0[1];
            var2_1 = ArgumentTypeImpl.d ^ var2_1;
            var4_3 = ZkmStringPool.a("r", (long)-2220750657611840691L, (long)var2_1);
            try {
                v0 /* !! */  = ArgumentTypeImpl.a;
                if (var4_3 == false) {
                    if (!v0 /* !! */ .remove(var1_2)) break block5;
                }
                ** GOTO lbl16
            }
            catch (Exception v1) {
                throw ZkmStringPool.a("r", (Object)v1, (long)-2203005446939494869L, (long)var2_1);
            }
            try {
                v0 /* !! */  = ArgumentTypeImpl.a.stream().limit(3L).collect(Collectors.toList());
lbl16:
                // 2 sources

                ArgumentTypeImpl.b = v0 /* !! */ ;
            }
            catch (Exception var5_4) {
                // empty catch block
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String a(Object[] objectArray) {
        String string;
        String string2;
        block12: {
            StringReader stringReader = (StringReader)objectArray[0];
            long l = (Long)objectArray[1];
            l = d ^ l;
            String string3 = stringReader.readString();
            string2 = null;
            CallSite callSite = ZkmStringPool.a("r", (long)-2222495402508082860L, (long)l);
            for (String string4 : a) {
                String string5;
                block11: {
                    
                    string5 = string4;
                    if (callSite == false) break block11;
                
                    {
                        if (!string5.equalsIgnoreCase(string3)) continue;
                    }
                    string5 = string4;
                }
                string2 = string5;
                break;
            }
            
            string = string2;
            if (callSite == false) return string;
        
            {
                if (string != null) break block12;
                throw c.create((Object)string3);
            }
        }
        string = string2;
        return string;
    }

    public CompletableFuture listSuggestions(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest((Iterable)a, (SuggestionsBuilder)suggestionsBuilder);
    }

    public Collection getExamples() {
        return b;
    }

    public Object parse(StringReader stringReader) {
        long l = d ^ 0x4E5BE5745B56L;
        long l2 = l ^ 0x2CBC9A53BF4BL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = stringReader;
        return this.a(objectArray);
    }

    static {
        d = 7976456097838L;
        g = new HashMap(13);
        c = new DynamicCommandExceptionType(object -> {
            long l = d ^ 0xD7365D165D1L;
            return ZkmStringPool.a("r", (Object)("Preset with name " + String.valueOf(object) + " doesn't exist"), (long)8147425683294068860L, (long)l);
        });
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

