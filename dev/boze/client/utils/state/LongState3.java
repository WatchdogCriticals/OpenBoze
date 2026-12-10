/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.minecraft.client.Minecraft
 */
package dev.boze.client.utils.state;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.IsErrorFileHelper;
import dev.boze.client.utils.StateGuiHelper;
import dev.boze.client.utils.access.ClientAccessor12;
import dev.boze.client.utils.data.DataRecord17;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.client.Minecraft;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class LongState3 {
    public static final Gson a;
    private static final Map b;
    private static final ArrayDeque c;
    private static long d;
    private static boolean e;
    private static volatile boolean f;
    private static final long h;
    private static final Map k;

    private LongState3() {
    }

    /*
     * Unable to fully structure code
     */
    public static synchronized void a(Object[] var0) {
        block11: {
            block10: {
                block9: {
                    var1_1 = (Long)var0[0];
                    v0 = var1_1 = LongState3.h ^ var1_1;
                    var3_2 = v0 ^ 41463497847820L;
                    var5_3 = v0 ^ 27670878961506L;
                    var7_4 = v0 ^ 108411824931661L;
                    var9_5 = ZkmStringPool.a("r", (long)8259929173042434926L, (long)var1_1);
                    v1 = LongState3.e;
                    if (var9_5 != false) break block9;
                    {
                        catch (Exception v2) {
                            throw ZkmStringPool.a("r", (Object)v2, (long)8253087088295469091L, (long)var1_1);
                        }
                    }
                    try {
                        if (v1) break block10;
                        v1 = Boolean.getBoolean("boze.hardness");
                    }
                    catch (Exception v3) {
                        throw ZkmStringPool.a("r", (Object)v3, (long)8253087088295469091L, (long)var1_1);
                    }
                }
                try {
                    if (var9_5 == false) {
                        if (v1) break block11;
                    }
                    ** GOTO lbl58
                }
                catch (Exception v4) {
                    throw ZkmStringPool.a("r", (Object)v4, (long)8253087088295469091L, (long)var1_1);
                }
            }
            return;
        }
        LongState3.e = true;
        v5 = new Object[1];
        v5[0] = var7_4;
        StateGuiHelper.a(v5);
        5590471461889969175L ^ var1_1;
        ServiceLoader.load(ClientAccessor12.class).forEach((Consumer<ClientAccessor12>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, a(), (Ldev/boze/client/utils/access/ClientAccessor12;)V)());
        v6 = new Object[7];
        v6[6] = new String[0];
        v6[5] = (Function<JsonObject, JsonElement>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$start$0(com.google.gson.JsonObject ), (Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonElement;)();
        v6[4] = var3_2;
        v6[3] = "{\"after\":{\"type\":\"integer\",\"minimum\":0},\"limit\":{\"type\":\"integer\",\"minimum\":1,\"maximum\":500}}";
        v6[2] = true;
        v6[1] = "Read bounded mixin and diagnostic events after a sequence cursor.";
        v6[0] = "events";
        LongState3.b(v6);
        try {
            v7 = new Object[1];
            v7[0] = var5_3;
            IsErrorFileHelper.a(v7);
            v1 = true;
lbl58:
            // 2 sources

            LongState3.f = v1;
        }
        catch (Exception var10_6) {
            Bootstrap.a.error("Could not start Hardness", (Throwable)var10_6);
        }
    }

    public static synchronized void b(Object[] objectArray) {
        String string = (String)objectArray[0];
        String string2 = (String)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        String string3 = (String)objectArray[3];
        long l = (Long)objectArray[4];
        Function function = (Function)objectArray[5];
        String[] stringArray = (String[])objectArray[6];
        l = h ^ l;
        try {
            if (b.containsKey(string)) {
                throw new IllegalArgumentException("Duplicate tool: " + string);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-7090436562222444750L, (long)l);
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "object");
        jsonObject.add("properties", JsonParser.parseString((String)string3));
        jsonObject.addProperty("additionalProperties", Boolean.valueOf(false));
        jsonObject.add("required", a.toJsonTree((Object)stringArray));
        b.put(string, new DataRecord17(string, string2, bl, jsonObject, function));
    }

    public static synchronized JsonArray a(Object[] objectArray) {
        JsonArray jsonArray;
        block4: {
            long l = (Long)objectArray[0];
            l = h ^ l;
            JsonArray jsonArray2 = new JsonArray();
            Iterator iterator = b.values().iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)-6941968785379843406L, (long)l);
            while (iterator.hasNext()) {
                DataRecord17 dataRecord17 = (DataRecord17)iterator.next();
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("name", dataRecord17.a);
                jsonObject.addProperty("description", dataRecord17.b);
                jsonObject.add("inputSchema", (JsonElement)dataRecord17.d);
                JsonObject jsonObject2 = new JsonObject();
                try {
                    jsonObject2.addProperty("readOnlyHint", Boolean.valueOf(dataRecord17.c));
                    jsonObject2.addProperty("openWorldHint", Boolean.valueOf(false));
                    jsonObject.add("annotations", (JsonElement)jsonObject2);
                    jsonArray = jsonArray2;
                    if (callSite != false) {
                        jsonArray.add((JsonElement)jsonObject);
                        continue;
                    }
                    break block4;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-7087088646276313330L, (long)l);
                }
            }
            jsonArray = jsonArray2;
        }
        return jsonArray;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JsonElement a(Object[] objectArray) {
        String string = (String)objectArray[0];
        JsonObject jsonObject = (JsonObject)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = h ^ l) ^ 0x5C8C7022D16FL;
        Minecraft minecraft = LongState3.class;
        synchronized (LongState3.class) {
            DataRecord17 dataRecord17;
            DataRecord17 dataRecord172;
            block42: {
                DataRecord17 dataRecord173;
                CallSite callSite = ZkmStringPool.a("r", (long)7371384864823728983L, (long)l);
                dataRecord172 = (DataRecord17)b.get(string);
                // ** MonitorExit[var9_5] (shouldn't be in output)
                try {
                    dataRecord173 = dataRecord172;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)7224017056665499371L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)7224017056665499371L, (long)l);
                    }
                }
                {
                    if (dataRecord173 != null) break block42;
                    throw new IllegalArgumentException("Unknown tool: " + string);
                }
            }
            for (Object object : dataRecord172.d.getAsJsonArray("required")) {
                boolean bl;
                try {
                    bl = jsonObject.has(object.getAsString());
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)7224017056665499371L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException3) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)7224017056665499371L, (long)l);
                    }
                }
                {
                    if (bl) continue;
                    throw new IllegalArgumentException("Missing " + object.getAsString());
                }
            }
            for (Object object : jsonObject.keySet()) {
                try {
                    try {
                        if (!dataRecord172.d.getAsJsonObject("properties").has((String)object)) {
                            throw new IllegalArgumentException("Unknown argument: " + (String)object);
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)7224017056665499371L, (long)l);
                    }
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)7224017056665499371L, (long)l);
                }
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = dataRecord172.d.getAsJsonObject("properties").getAsJsonObject((String)object);
                objectArray2[2] = jsonObject.get((String)object);
                objectArray2[1] = object;
                objectArray2[0] = l2;
                LongState3.c(objectArray2);
            }
            minecraft = Minecraft.getInstance();
            try {
                dataRecord17 = dataRecord172;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)7224017056665499371L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException4) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException4, (long)7224017056665499371L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException5) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException5, (long)7224017056665499371L, (long)l);
                        }
                        catch (IllegalArgumentException illegalArgumentException6) {
                            try {
                                throw ZkmStringPool.a("r", (Object)illegalArgumentException6, (long)7224017056665499371L, (long)l);
                            }
                            catch (IllegalArgumentException illegalArgumentException7) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)illegalArgumentException7, (long)7224017056665499371L, (long)l);
                                }
                                catch (IllegalArgumentException illegalArgumentException8) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)illegalArgumentException8, (long)7224017056665499371L, (long)l);
                                    }
                                    catch (IllegalArgumentException illegalArgumentException9) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)illegalArgumentException9, (long)7224017056665499371L, (long)l);
                                        }
                                        catch (IllegalArgumentException illegalArgumentException10) {
                                            throw ZkmStringPool.a("r", (Object)illegalArgumentException10, (long)7224017056665499371L, (long)l);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            {
                if (dataRecord17.c) return (JsonElement)dataRecord172.e.apply(jsonObject);
                if (minecraft.level == null) return (JsonElement)dataRecord172.e.apply(jsonObject);
            }
            if (minecraft.hasSingleplayerServer()) return (JsonElement)dataRecord172.e.apply(jsonObject);
            if (Boolean.getBoolean("boze.hardness.multiplayer")) return (JsonElement)dataRecord172.e.apply(jsonObject);
            throw new IllegalStateException("Harness mutations are singleplayer-only by default");
        }
    }

    /*
     * Exception decompiling
     */
    private static void c(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [63[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static boolean a(Object[] objectArray) {
        return f;
    }

    public static synchronized void d(Object[] objectArray) {
        String string = (String)objectArray[0];
        JsonElement jsonElement = (JsonElement)objectArray[1];
        long l = (Long)objectArray[2];
        l = h ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)1053388278132240209L, (long)l);
        try {
            if (!f) {
                return;
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)1060474729405848604L, (long)l);
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("sequence", (Number)(++d));
        jsonObject.addProperty("time", (Number)System.currentTimeMillis());
        jsonObject.addProperty("kind", string);
        jsonObject.add("data", jsonElement);
        c.addLast(jsonObject);
        while (c.size() > 2048) {
            c.removeFirst();
            if (callSite == false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static synchronized JsonElement b(Object[] objectArray) {
        boolean bl;
        String string;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        block23: {
            block21: {
                boolean bl2;
                long l;
                long l2;
                JsonObject jsonObject3;
                long l3;
                block22: {
                    block20: {
                        String string2;
                        JsonObject jsonObject4;
                        l3 = (Long)objectArray[0];
                        jsonObject3 = (JsonObject)objectArray[1];
                        l2 = (l3 = h ^ l3) ^ 0x195BB4971900L;
                        CallSite callSite = ZkmStringPool.a("r", (long)-5624143528799400728L, (long)l3);
                        try {
                            jsonObject4 = jsonObject3;
                            string2 = "after";
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-5476463984352485036L, (long)l3);
                            }
                            catch (IllegalArgumentException illegalArgumentException2) {
                                throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-5476463984352485036L, (long)l3);
                            }
                        }
                        {
                            if (!jsonObject4.has(string2)) break block20;
                        }
                        l = jsonObject3.get("after").getAsLong();
                        break block22;
                    }
                    l = 0L;
                }
                long l4 = l;
                Object[] objectArray2 = new Object[6];
                objectArray2[5] = 500;
                objectArray2[4] = l2;
                objectArray2[3] = 1;
                objectArray2[2] = 100;
                objectArray2[1] = "limit";
                objectArray2[0] = jsonObject3;
                int n = StateGuiHelper.a(objectArray2);
                JsonArray jsonArray = new JsonArray();
                long l5 = l4;
                for (JsonObject jsonObject5 : c) {
                    JsonObject jsonObject6;
                    try {
                        jsonObject6 = jsonObject5;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-5476463984352485036L, (long)l3);
                        }
                        catch (IllegalArgumentException illegalArgumentException3) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)-5476463984352485036L, (long)l3);
                        }
                    }
                    {
                        long l6 = jsonObject6.get("sequence").getAsLong() - l4;
                        if ((l6 == 0L ? 0 : (l6 < 0L ? -1 : 1)) <= 0) continue;
                    }
                    jsonArray.add((JsonElement)jsonObject5.deepCopy());
                    l5 = jsonObject5.get("sequence").getAsLong();
                    try {
                        if (jsonArray.size() != n) continue;
                        break;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-5476463984352485036L, (long)l3);
                    }
                }
                jsonObject2 = new JsonObject();
                try {
                    jsonObject2.add("events", (JsonElement)jsonArray);
                    jsonObject2.addProperty("cursor", (Number)l5);
                    jsonObject2.addProperty("latest", (Number)d);
                    jsonObject = jsonObject2;
                    string = "dropped";
                    bl2 = c.isEmpty();
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-5476463984352485036L, (long)l3);
                    }
                    catch (IllegalArgumentException illegalArgumentException4) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException4, (long)-5476463984352485036L, (long)l3);
                    }
                }
                {
                    if (bl2) break block21;
                }
                try {
                    long l7 = l4 - (((JsonObject)c.getFirst()).get("sequence").getAsLong() - 1L);
                    if ((l7 == 0L ? 0 : (l7 < 0L ? -1 : 1)) >= 0) break block21;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-5476463984352485036L, (long)l3);
                }
                bl = true;
                break block23;
            }
            bl = false;
        }
        jsonObject.addProperty(string, Boolean.valueOf(bl));
        return jsonObject2;
    }

    private static /* synthetic */ JsonElement lambda$start$0(JsonObject jsonObject) {
        long l = h ^ 0x6B23302FE5EEL;
        long l2 = l ^ 0x65D00F075266L;
        Object[] objectArray = new Object[2];
        objectArray[1] = jsonObject;
        objectArray[0] = l2;
        return LongState3.b(objectArray);
    }

    static {
        h = 82241937185565L;
        long l = h ^ 0x4CC085ACF632L;
        k = new HashMap(13);
        ZkmStringPool.a("r", (boolean)true, (long)7544209521937302524L, (long)l);
        a = new GsonBuilder().serializeNulls().create();
        b = new LinkedHashMap();
        c = new ArrayDeque();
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

