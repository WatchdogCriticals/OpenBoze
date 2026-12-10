/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.client.Minecraft
 */
package dev.boze.client.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.state.LongState3;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Minecraft;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class IsErrorFileHelper {
    private static final AtomicInteger a;
    private static String b;
    private static final long c;
    private static final Map f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block7: {
            long l = (Long)objectArray[0];
            l = c ^ l;
            b = String.valueOf(UUID.randomUUID()) + "-" + String.valueOf(UUID.randomUUID());
            HttpServer httpServer = HttpServer.create(new InetSocketAddress("127.0.0.1", (int)Integer.getInteger("boze.hardness.port", 0)), 8);
            httpServer.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
            httpServer.createContext("/mcp", IsErrorFileHelper::a);
            httpServer.start();
            Path path = Path.of(System.getProperty("boze.hardness.discovery", Minecraft.getInstance().gameDirectory.toPath().resolve("boze/hardness.json").toString()), new String[0]);
            JsonObject jsonObject = new JsonObject();
            CallSite callSite = ZkmStringPool.a("r", (long)5054744431139650365L, (long)l);
            jsonObject.addProperty("url", "http://127.0.0.1:" + (int)ZkmStringPool.a("\u00fd", (Object)httpServer.getAddress(), (long)5004875441851225279L, (long)l) + "/mcp");
            jsonObject.addProperty("token", b);
            CallSite callSite2 = callSite;
            jsonObject.addProperty("pid", (Number)ProcessHandle.current().pid());
            Files.createDirectories(path.toAbsolutePath().getParent(), new FileAttribute[0]);
            try {
                Files.writeString(path, (CharSequence)LongState3.a.toJson((JsonElement)jsonObject), new OpenOption[0]);
            }
            catch (IOException iOException) {
                httpServer.stop(0);
                throw iOException;
            }
            try {
                JsonObject jsonObject2 = jsonObject;
                Path path2 = path;
                HttpServer httpServer2 = httpServer;
                Runtime.getRuntime().addShutdownHook(new Thread(() -> IsErrorFileHelper.lambda$start$0(httpServer2, path2, jsonObject2), "Hardness shutdown"));
                if (ZkmStringPool.a("r", (long)4999536582570915797L, (long)l) != false) break block7;
            }
            catch (IOException iOException) {
                try {
                    throw ZkmStringPool.a("r", (Object)iOException, (long)4928932170968067508L, (long)l);
                }
                catch (IOException iOException2) {
                    throw ZkmStringPool.a("r", (Object)iOException2, (long)4928932170968067508L, (long)l);
                }
            }
            {
                ZkmStringPool.a("r", (callSite2 == false ? 1 : 0) != 0, (long)5026134197470326414L, (long)l);
            }
        }
    }

    /*
     * Exception decompiling
     */
    private static void a(HttpExchange var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [30[TRYBLOCK]], but top level block is 44[SWITCH]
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static JsonObject a(Object[] var0) {
        block23: {
            block22: {
                block25: {
                    block21: {
                        block20: {
                            var1_1 = (Long)var0[0];
                            var3_2 = (JsonObject)var0[1];
                            var4_3 = (var1_1 = IsErrorFileHelper.c ^ var1_1) ^ 130701308575703L;
                            var7_4 = var3_2.get("name").getAsString();
                            var6_5 = ZkmStringPool.a("r", (long)5991491178339003965L, (long)var1_1);
                            v0 = var3_2;
                            v1 = "arguments";
                            if (var6_5 == false) break block20;
                            {
                                catch (Exception v2) {
                                    throw ZkmStringPool.a("r", (Object)v2, (long)5865682938111588532L, (long)var1_1);
                                }
                                ** try [egrp 1[TRYBLOCK] [3 : 66->92)] { 
lbl16:
                                // 1 sources

                                if (!v0.has(v1)) break block21;
                                v0 = var3_2;
                                v1 = "arguments";
                            }
lbl20:
                            // 1 sources

                            catch (Exception v3) {
                                throw ZkmStringPool.a("r", (Object)v3, (long)5865682938111588532L, (long)var1_1);
                            }
                        }
                        v4 = v0.getAsJsonObject(v1);
                        break block25;
                    }
                    v4 = new JsonObject();
                }
                var8_6 = v4;
                var9_7 = new CompletableFuture<T>();
                v5 = IsErrorFileHelper.a.incrementAndGet();
                if (var6_5 == false) break block22;
                {
                    catch (Exception v6) {
                        throw ZkmStringPool.a("r", (Object)v6, (long)5865682938111588532L, (long)var1_1);
                    }
                    ** try [egrp 3[TRYBLOCK] [7 : 137->164)] { 
lbl37:
                    // 1 sources

                    if (v5 <= 16) break block23;
                    v5 = IsErrorFileHelper.a.decrementAndGet();
                }
lbl40:
                // 1 sources

                catch (Exception v7) {
                    throw ZkmStringPool.a("r", (Object)v7, (long)5865682938111588532L, (long)var1_1);
                }
            }
            v8 = new Object[3];
            v8[2] = true;
            v8[1] = "Too many pending game requests";
            v8[0] = var4_3;
            return IsErrorFileHelper.b(v8);
        }
        var10_8 = System.nanoTime() + TimeUnit.SECONDS.toNanos(5L);
        var18_9 = var8_6;
        var17_10 = var7_4;
        var15_11 = var10_8;
        var14_12 = var9_7;
        Minecraft.getInstance().execute((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$invoke$0(java.util.concurrent.CompletableFuture long java.lang.String com.google.gson.JsonObject ), ()V)(var14_12, (long)var15_11, (String)var17_10, (JsonObject)var18_9));
        try {
            v9 = new Object[3];
            v9[2] = false;
            v9[1] = LongState3.a.toJson((JsonElement)var9_7.get(5L, TimeUnit.SECONDS));
            v9[0] = var4_3;
            return IsErrorFileHelper.b(v9);
        }
        catch (Exception var12_13) {
            block26: {
                block24: {
                    try {
                        var9_7.cancel(false);
                        v10 = var12_13;
                    }
                    catch (Exception v11) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v11, (long)5865682938111588532L, (long)var1_1);
                        }
                        catch (Exception v12) {
                            throw ZkmStringPool.a("r", (Object)v12, (long)5865682938111588532L, (long)var1_1);
                        }
                    }
                    {
                        var13_14 = v10.getCause() == null ? var12_13 : var12_13.getCause();
                    }
                    try {
                        v13 = var13_14;
                    }
                    catch (Exception v14) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v14, (long)5865682938111588532L, (long)var1_1);
                        }
                        catch (Exception v15) {
                            throw ZkmStringPool.a("r", (Object)v15, (long)5865682938111588532L, (long)var1_1);
                        }
                    }
                    {
                        if (!(v13 instanceof TimeoutException)) break block24;
                    }
                    v16 = "Client thread did not respond before deadline; queued action cancelled";
                    break block26;
                }
                v16 = var13_14.getClass().getSimpleName() + ": " + var13_14.getMessage();
            }
            v17 = new Object[3];
            v17[2] = true;
            v17[1] = v16;
            v17[0] = var4_3;
            return IsErrorFileHelper.b(v17);
        }
    }

    private static JsonObject b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        String string = (String)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("type", "text");
        jsonObject2.addProperty("text", string);
        JsonArray jsonArray = new JsonArray();
        jsonArray.add((JsonElement)jsonObject2);
        jsonObject.add("content", (JsonElement)jsonArray);
        jsonObject.addProperty("isError", Boolean.valueOf(bl));
        return jsonObject;
    }

    private static JsonObject c(Object[] objectArray) {
        JsonElement jsonElement = (JsonElement)objectArray[0];
        ((Long)objectArray[1]).longValue();
        int n = (Integer)objectArray[2];
        String string = (String)objectArray[3];
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("jsonrpc", "2.0");
        jsonObject.add("id", jsonElement);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("code", (Number)n);
        jsonObject2.addProperty("message", string);
        jsonObject.add("error", (JsonElement)jsonObject2);
        return jsonObject;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void b(Object[] objectArray) {
        JsonObject jsonObject;
        int n;
        HttpExchange httpExchange;
        block5: {
            httpExchange = (HttpExchange)objectArray[0];
            n = (Integer)objectArray[1];
            jsonObject = (JsonObject)objectArray[2];
            long l = (Long)objectArray[3];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-8294216844538057430L, (long)l);
            try {
                if (callSite != false) return;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8322271528564939438L, (long)l);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-8322271528564939438L, (long)l);
                }
            }
            {
                if (jsonObject != null) break block5;
            }
            httpExchange.sendResponseHeaders(n, -1L);
            return;
        }
        byte[] byArray = LongState3.a.toJson((JsonElement)jsonObject).getBytes(StandardCharsets.UTF_8);
        httpExchange.getResponseHeaders().set("Content-Type", "application/json");
        httpExchange.sendResponseHeaders(n, byArray.length);
        httpExchange.getResponseBody().write(byArray);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private static /* synthetic */ void lambda$invoke$0(CompletableFuture completableFuture, long l, String string, JsonObject jsonObject) {
        block17: {
            long l2;
            block16: {
                block13: {
                    int n;
                    block14: {
                        long l3 = c ^ 0x757FBDC65ADDL;
                        l2 = l3 ^ 0x27A8FCC5A837L;
                        CallSite callSite = ZkmStringPool.a("r", (long)6287943664320427660L, (long)l3);
                        n = completableFuture.isDone();
                        if (callSite != false) break block13;
                        {
                            catch (Throwable throwable) {
                                throw ZkmStringPool.a("r", (Object)throwable, (long)6280019991165796084L, (long)l3);
                            }
                        }
                        if (n != 0) break block14;
                        try {
                            block18: {
                                break block18;
                                catch (Throwable throwable) {
                                    throw ZkmStringPool.a("r", (Object)throwable, (long)6280019991165796084L, (long)l3);
                                }
                            }
                            if (System.nanoTime() <= l) break block16;
                        }
                        catch (Throwable throwable) {
                            throw ZkmStringPool.a("r", (Object)throwable, (long)6280019991165796084L, (long)l3);
                        }
                    }
                    n = a.decrementAndGet();
                }
                return;
            }
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = l2;
                objectArray[1] = jsonObject;
                objectArray[0] = string;
                completableFuture.complete(LongState3.a(objectArray));
                break block17;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
            finally {
                a.decrementAndGet();
            }
            {
                catch (Throwable throwable) {
                    completableFuture.completeExceptionally(throwable);
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ void lambda$start$0(HttpServer var0, Path var1_1, JsonObject var2_2) {
        block9: {
            var3_3 = IsErrorFileHelper.c ^ 53102185851137L;
            v0 = ZkmStringPool.a("r", (long)-6432755268699907167L, (long)var3_3);
            var0.stop(0);
            var5_4 = v0;
            v1 = Files.exists(var1_1, new LinkOption[0]);
            if (var5_4 == false) ** GOTO lbl24
            {
                catch (IOException v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)-6558549627167896280L, (long)var3_3);
                }
            }
            if (!v1) break block9;
            try {
                try {
                    block11: {
                        break block11;
                        catch (IOException v3) {
                            throw ZkmStringPool.a("r", (Object)v3, (long)-6558549627167896280L, (long)var3_3);
                        }
                    }
                    v1 = Files.readString(var1_1).equals(LongState3.a.toJson((JsonElement)var2_2));
                }
                catch (IOException v4) {
                    throw ZkmStringPool.a("r", (Object)v4, (long)-6558549627167896280L, (long)var3_3);
                }
lbl24:
                // 2 sources

                if (v1) {
                    Files.delete(var1_1);
                }
            }
            catch (IOException var6_5) {
                // empty catch block
            }
        }
    }

    static {
        c = 135036150155712L;
        f = new HashMap(13);
        a = new AtomicInteger();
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

