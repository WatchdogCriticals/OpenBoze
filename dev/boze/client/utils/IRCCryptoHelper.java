/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.Minecraft
 *  net.minecraft.network.chat.ClickEvent$RunCommand
 *  net.minecraft.network.chat.Component
 */
package dev.boze.client.utils;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent152;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.IRC;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.DenyTaskHelper;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.IRCTaskHelper;
import dev.boze.client.utils.MutesTaskHelper;
import dev.boze.client.utils.PingIdTaskHelper;
import dev.boze.client.utils.UserAgentFileHelper;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class IRCCryptoHelper {
    public static final IRCCryptoHelper a;
    private static final Gson b;
    private final AtomicBoolean c = new AtomicBoolean(false);
    private volatile Socket d = null;
    private volatile BlockingQueue e = null;
    private volatile boolean f = false;
    private volatile boolean g = false;
    private volatile long h = 0L;
    private volatile long i = 5000L;
    private volatile long j = 0L;
    private volatile long k = 0L;
    private volatile Boolean l = null;
    private volatile Boolean m = null;
    private static final long n;
    private static final Map q;

    private IRCCryptoHelper() {
    }

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.g = false;
        this.i = 0L;
        this.h = 0L;
        this.k = 0L;
    }

    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = n ^ l) ^ 0x31CE8F6E54B4L;
        this.f = false;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = this.d;
        IRCCryptoHelper.t(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] var1_1) {
        block62: {
            block61: {
                block60: {
                    block59: {
                        block57: {
                            block58: {
                                block56: {
                                    block55: {
                                        var2_2 = (Long)var1_1[0];
                                        v0 = var2_2 = IRCCryptoHelper.n ^ var2_2;
                                        var4_3 = v0 ^ 167914977304L;
                                        var6_4 = v0 ^ 43640085315159L;
                                        var8_5 = ZkmStringPool.a("r", (long)-5261292651395354625L, (long)var2_2);
                                        
                                        v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)IRC.x, (Object)new Object[0], (long)-5417655697130480307L, (long)var2_2);
                                        if (var8_5 == null) break block55;
                                    
                                        {
                                            if (v1 /* !! */  == false) return;
                                            v1 /* !! */  = (CallSite)this.g;
                                        }
                                    }
                                    if (v1 /* !! */  != false) {
                                        return;
                                    }
                                    var9_6 = this.d;
                                    
                                    v5 = var9_6;
                                    if (var8_5 == null) break block56;
                                    if (v5 != null) {
                                    }
                                    ** GOTO lbl52
                                
                                    v5 = var9_6;
                                }
                                
                                v7 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v5, (long)-5423271280227628219L, (long)var2_2);
                                if (var8_5 == null) break block57;
                            
                                {
                                    if (v7 /* !! */  == false) break block58;
lbl52:
                                    // 2 sources

                                    if (this.c.get() != false) return;
                                }
                                
                                if (System.currentTimeMillis() < this.h) return;
                            
                                {
                                    if (GETFileHelper.j == null) return;
                                }
                                
                                if (GETFileHelper.j.isEmpty()) {
                                    return;
                                }
                            
                                
                                v15 = this.c.compareAndSet(false, true);
                            
                                if (v15 == false) return;
                                BozeTaskHelper.b(new Object[]{(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, d(), ()V)((IRCCryptoHelper)this)});
                                return;
                            }
                            v7 /* !! */  = (CallSite)this.f;
                        }
                        
                        if (var8_5 == null) break block59;
                    
                        {
                            if (v7 /* !! */  == false) return;
                        }
                        v19 = new Object[1];
                        v19[0] = var6_4;
                        v7 /* !! */  = (CallSite)ClientComponent80.a(v19);
                    }
                    var10_7 /* !! */  = v7 /* !! */ ;
                    var11_8 = IRC.x.A.a();
                    var12_9 = this.l;
                    var13_10 = this.m;
                    
                    v20 = var12_9;
                    if (var8_5 == null) break block60;
                    if (v20 == null) break block61;
                
                    v20 = var12_9;
                }
                
                v22 /* !! */  = (CallSite)v20;
                if (var8_5 == null) break block62;
            
                {
                    if (v22 /* !! */  != var10_7 /* !! */  || var13_10 == null) break block61;
                }
                
                v26 = var13_10;
            
                {
                    if (v26 == var11_8) return;
                }
            }
            v22 /* !! */  = var10_7 /* !! */ ;
        }
        
        v29 = v22 /* !! */  != false ? Minecraft.getInstance().player.getStringUUID() : null;
    
        var14_11 = v29;
        this.l = (boolean)var10_7 /* !! */ ;
        this.m = var11_8;
        v31 = new Object[4];
        v31[3] = var11_8;
        v31[2] = var14_11;
        v31[1] = var4_3;
        v31[0] = (boolean)var10_7 /* !! */ ;
        this.k(v31);
    }

    public void d(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = n ^ l) ^ 0x4F7AA00EAD49L;
        JsonObject jsonObject = IRCCryptoHelper.a(new Object[]{"chat"});
        jsonObject.addProperty("msg", string);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = true;
        objectArray2[1] = l2;
        objectArray2[0] = jsonObject;
        this.c(objectArray2);
    }

    public boolean a(Object[] objectArray) {
        long l;
        Collection collection;
        long l2;
        block6: {
            boolean bl;
            block5: {
                l2 = (Long)objectArray[0];
                collection = (Collection)objectArray[1];
                l = (l2 = n ^ l2) ^ 0x63FBEFF9D1EEL;
                CallSite callSite = ZkmStringPool.a("r", (long)-318061678580292971L, (long)l2);
                
                bl = collection.isEmpty();
                if (callSite == null) break block5;
                if (!bl) break block6;
            
                bl = false;
            }
            return bl;
        }
        JsonObject jsonObject = IRCCryptoHelper.a(new Object[]{"lookup"});
        JsonArray jsonArray = new JsonArray();
        for (String string : collection) {
            
            jsonArray.add(string);
        
        }
        jsonObject.add("uuids", (JsonElement)jsonArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = false;
        objectArray2[1] = l;
        objectArray2[0] = jsonObject;
        return this.c(objectArray2);
    }

    public void e(Object[] objectArray) {
        String string = (String)objectArray[0];
        ClientComponent152 clientComponent152 = (ClientComponent152)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = n ^ l) ^ 0x4A044305717CL;
        CallSite callSite = ZkmStringPool.a("r", (long)6558416886545121799L, (long)l);
        JsonObject jsonObject = IRCCryptoHelper.a(new Object[]{"waypoint_share"});
        jsonObject.addProperty("to", string);
        jsonObject.addProperty("name", clientComponent152.a);
        CallSite callSite2 = callSite;
        
        jsonObject.addProperty("x", (Number)clientComponent152.b);
        jsonObject.addProperty("y", (Number)clientComponent152.c);
        jsonObject.addProperty("z", (Number)clientComponent152.d);
        jsonObject.addProperty("dim", clientComponent152.e);
        jsonObject.addProperty("ip", clientComponent152.f);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = true;
        objectArray2[1] = l2;
        objectArray2[0] = jsonObject;
        this.c(objectArray2);
        if (ZkmStringPool.a("r", (long)6607969960472903740L, (long)l) != false) {
            ZkmStringPool.a("r", (Object)new Module[4], (long)6565500943552563061L, (long)l);
        }
    
    }

    public void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = (l = n ^ l) ^ 0x60A516967B12L;
        JsonObject jsonObject = IRCCryptoHelper.a(new Object[]{"cmd"});
        jsonObject.addProperty("cmd", string);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = true;
        objectArray2[1] = l2;
        objectArray2[0] = jsonObject;
        this.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Object[] var1_1) {
        block91: {
            block88: {
                block89: {
                    block87: {
                        block90: {
                            block85: {
                                block86: {
                                    block83: {
                                        block84: {
                                            block82: {
                                                block80: {
                                                    block81: {
                                                        block79: {
                                                            block77: {
                                                                block78: {
                                                                    var3_2 = (Long)var1_1[0];
                                                                    var2_3 = (String)var1_1[1];
                                                                    v0 = var3_2 = IRCCryptoHelper.n ^ var3_2;
                                                                    var5_4 = v0 ^ 20282791353055L;
                                                                    var7_5 = v0 ^ 59974367212264L;
                                                                    var9_6 = v0 ^ 104880645275052L;
                                                                    var11_7 = v0 ^ 80610171295917L;
                                                                    var13_8 = v0 ^ 56921734305585L;
                                                                    var15_9 = v0 ^ 39906014404915L;
                                                                    var17_10 = v0 ^ 26829354906981L;
                                                                    var19_11 = ZkmStringPool.a("r", (long)5447675523762426521L, (long)var3_2);
                                                                    
                                                                    v1 = var2_3.startsWith("friend add ");
                                                                    if (var19_11 == null) break block77;
                                                                    if (!v1) break block78;
                                                                
                                                                    var20_12 = var2_3.trim().split("\\s+");
                                                                    
                                                                    v3 = var20_12.length;
                                                                
                                                                    {
                                                                        if (v3 < 3) break block78;
                                                                        v8 = new Object[2];
                                                                        v8[1] = var11_7;
                                                                        v8[0] = var20_12[2];
                                                                        v9 = UserAgentFileHelper.c(v8);
                                                                    }
                                                                    if (v9) {
                                                                        v10 = new Object[2];
                                                                        v10[1] = var5_4;
                                                                        v10[0] = "Boze 2.0.4 and below doesn't support friends.";
                                                                        ZkmStringPool.a("\u00fd", (Object)IRC.x, (Object)v10, (long)5206190804654998084L, (long)var3_2);
                                                                        return;
                                                                    }
                                                                }
                                                                v1 = var2_3.equals("ping");
                                                            }
                                                            
                                                            if (var19_11 == null) break block79;
                                                        
                                                            {
                                                                if (v1) ** GOTO lbl78
                                                            }
                                                            v1 = var2_3.startsWith("ping ");
                                                        }
                                                        
                                                        if (var19_11 == null) break block80;
                                                    
                                                        {
                                                            if (!v1) break block81;
lbl78:
                                                            // 2 sources

                                                            v17 = PingIdTaskHelper.a;
                                                            v18 = var2_3;
                                                        }
                                                        v19 = new Object[2];
                                                        v19[1] = var7_5;
                                                        v19[0] = v18.length() > 4 ? var2_3.substring(5) : "";
                                                        v17.a(v19);
                                                        return;
                                                    }
                                                    v1 = var2_3.equals("unping");
                                                }
                                                
                                                if (var19_11 == null) break block82;
                                            
                                                {
                                                    if (v1) ** GOTO lbl116
                                                }
                                                v1 = var2_3.startsWith("unping ");
                                            }
                                            
                                            if (var19_11 == null) break block83;
                                        
                                            {
                                                if (!v1) break block84;
lbl116:
                                                // 2 sources

                                                v26 = PingIdTaskHelper.a;
                                                v27 = var2_3.length() > 6 ? var2_3.substring(7) : "";
                                            }
                                            v28 = new Object[2];
                                            v28[1] = v27;
                                            v28[0] = var9_6;
                                            v26.b(v28);
                                            return;
                                        }
                                        v1 = var2_3.equals("party");
                                    }
                                    
                                    if (var19_11 == null) break block85;
                                
                                    {
                                        if (v1) break block86;
                                        v33 = var2_3.startsWith("party ");
                                    }
                                    if (!v33) break block90;
                                }
                                v34 = new Object[2];
                                v34[1] = var2_3;
                                v34[0] = var15_9;
                                v1 = DenyTaskHelper.a.a(v34);
                            }
                            
                            if (var19_11 == null) break block87;
                            if (v1) {
                                return;
                            }
                        
                        }
                        v1 = var2_3.equals("waypoint");
                    }
                    
                    if (var19_11 == null) break block88;
                
                    {
                        if (v1) break block89;
                        v40 = var2_3.startsWith("waypoint ");
                    }
                    if (!v40) break block91;
                }
                v41 = new Object[2];
                v41[1] = var17_10;
                v41[0] = var2_3;
                v1 = IRCTaskHelper.a.a(v41);
            }
            if (v1) {
                return;
            }
        }
        v42 = new Object[2];
        v42[1] = var2_3;
        v42[0] = var13_8;
        this.f(v42);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(Object[] objectArray) {
        String string;
        JsonObject jsonObject;
        long l;
        String string2;
        long l2;
        block15: {
            block16: {
                CallSite callSite;
                String string3;
                block13: {
                    block14: {
                        String string4 = (String)objectArray[0];
                        String string5 = (String)objectArray[1];
                        double d = (Double)objectArray[2];
                        double d2 = (Double)objectArray[3];
                        double d3 = (Double)objectArray[4];
                        String string6 = (String)objectArray[5];
                        l2 = (Long)objectArray[6];
                        string3 = (String)objectArray[7];
                        string2 = (String)objectArray[8];
                        l = (l2 = n ^ l2) ^ 0x20A6D96AD65FL;
                        jsonObject = IRCCryptoHelper.a(new Object[]{"ping"});
                        jsonObject.addProperty("kind", string4);
                        jsonObject.addProperty("dim", string5);
                        CallSite callSite2 = ZkmStringPool.a("r", (long)-277173912421423836L, (long)l2);
                        jsonObject.addProperty("x", (Number)d);
                        callSite = callSite2;
                        
                        jsonObject.addProperty("y", (Number)d2);
                        jsonObject.addProperty("z", (Number)d3);
                        string = string6;
                        if (callSite == null) break block13;
                    
                        {
                            if (string == null) break block14;
                        }
                        jsonObject.addProperty("entityUuid", string6);
                    }
                    string = string3;
                }
                
                if (callSite == null) break block15;
            
                {
                    if (string == null) break block16;
                }
                jsonObject.addProperty("entityType", string3);
            }
            string = string2;
        }
        
        if (string != null) {
            jsonObject.addProperty("label", string2);
        }
    
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = true;
        objectArray2[1] = l;
        objectArray2[0] = jsonObject;
        this.c(objectArray2);
    }

    public void i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        double d = (Double)objectArray[3];
        double d2 = (Double)objectArray[4];
        double d3 = (Double)objectArray[5];
        long l2 = (l = n ^ l) ^ 0x2373F90AABACL;
        JsonObject jsonObject = IRCCryptoHelper.a(new Object[]{"ping_update"});
        jsonObject.addProperty("pingId", string);
        jsonObject.addProperty("dim", string2);
        jsonObject.addProperty("x", (Number)d);
        jsonObject.addProperty("y", (Number)d2);
        jsonObject.addProperty("z", (Number)d3);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = false;
        objectArray2[1] = l2;
        objectArray2[0] = jsonObject;
        this.c(objectArray2);
    }

    public void j(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = n ^ l) ^ 0x4BAA791832D5L;
        JsonObject jsonObject = IRCCryptoHelper.a(new Object[]{"unping"});
        jsonObject.addProperty("pingId", string);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = false;
        objectArray2[1] = l2;
        objectArray2[0] = jsonObject;
        this.c(objectArray2);
    }

    public boolean b(Object[] objectArray) {
        return this.f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void k(Object[] objectArray) {
        block5: {
            JsonObject jsonObject;
            long l;
            boolean bl;
            block6: {
                boolean bl2 = (Boolean)objectArray[0];
                long l2 = (Long)objectArray[1];
                String string = (String)objectArray[2];
                bl = (Boolean)objectArray[3];
                l = (l2 = n ^ l2) ^ 0x79740A92695DL;
                jsonObject = IRCCryptoHelper.a(new Object[]{"presence"});
                CallSite callSite = ZkmStringPool.a("r", (long)4838306468524792358L, (long)l2);
                
                jsonObject.addProperty("inWorld", Boolean.valueOf(bl2));
                if (callSite == null) break block5;
            
                {
                    if (string == null) break block6;
                }
                jsonObject.addProperty("uuid", string);
            }
            jsonObject.addProperty("anonymous", Boolean.valueOf(bl));
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = false;
            objectArray2[1] = l;
            objectArray2[0] = jsonObject;
            this.c(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        BlockingQueue blockingQueue;
        JsonObject jsonObject;
        block17: {
            String string;
            IRC iRC;
            boolean bl;
            CallSite callSite;
            long l;
            long l2;
            block16: {
                jsonObject = (JsonObject)objectArray[0];
                l2 = (Long)objectArray[1];
                boolean bl2 = (Boolean)objectArray[2];
                l = (l2 = n ^ l2) ^ 0x41127DC476FCL;
                blockingQueue = this.e;
                callSite = ZkmStringPool.a("r", (long)-1749266484126433606L, (long)l2);
                
                bl = this.f;
                if (callSite == null) break block16;
            
                {
                    if (bl && blockingQueue != null) break block17;
                }
                bl = bl2;
            }
            
            if (callSite == null) return bl;
        
            {
                if (!bl) return false;
                iRC = IRC.x;
                string = this.g ? "Not connected (login failed, re-enable the module to retry)" : "Not connected to Boze IRC yet";
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = string;
            ZkmStringPool.a("\u00fd", (Object)iRC, (Object)objectArray2, (long)-1989665710346113433L, (long)l2);
            return false;
        }
        blockingQueue.add(b.toJson((JsonElement)jsonObject));
        return true;
    }

    private static JsonObject a(Object[] objectArray) {
        String string = (String)objectArray[0];
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("t", string);
        return jsonObject;
    }

    /*
     * Exception decompiling
     */
    private void d() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean d(Object[] objectArray) {
        long l;
        long l2;
        block5: {
            long l3 = (Long)objectArray[0];
            l3 = n ^ l3;
            l2 = System.currentTimeMillis();
            CallSite callSite = ZkmStringPool.a("r", (long)-2861977198153727669L, (long)l3);
            
            long l4 = l2 - this.k - 60000L;
            l = l4 == 0L ? 0 : (l4 < 0L ? -1 : 1);
            if (callSite == null) return (boolean)l;
        
            if (l >= 0) break block5;
            return false;
        }
        this.k = l2;
        l = 1;
        return (boolean)l;
    }

    private void l(Object[] objectArray) {
        Socket socket = (Socket)objectArray[0];
        DataOutputStream dataOutputStream = (DataOutputStream)objectArray[1];
        ((Long)objectArray[2]).longValue();
        SecretKey secretKey = (SecretKey)objectArray[3];
        BlockingQueue blockingQueue = (BlockingQueue)objectArray[4];
        SecretKey secretKey2 = secretKey;
        DataOutputStream dataOutputStream2 = dataOutputStream;
        BlockingQueue blockingQueue2 = blockingQueue;
        Socket socket2 = socket;
        Thread thread = new Thread(() -> {
            block9: {
                long l;
                long l2 = l = n ^ 0x1F9B16E9F3C5L;
                long l3 = l2 ^ 0x162FB83D72A4L;
                long l4 = l2 ^ 0x4FE80AAE1B70L;
                CallSite callSite = ZkmStringPool.a("r", (long)4230984897403642804L, (long)l);
                try {
                    while (ZkmStringPool.a("\u00fd", (Object)socket2, (long)4105017782063187726L, (long)l) == false) {
                        String string;
                        block10: {
                            string = (String)blockingQueue2.poll(25L, TimeUnit.SECONDS);
                            if (callSite == null) break block9;
                            try {
                                block11: {
                                    break block11;
                                    catch (Exception exception) {
                                        throw ZkmStringPool.a("r", (Object)exception, (long)4120453870229212497L, (long)l);
                                    }
                                }
                                if (string != null) break block10;
                            }
                            catch (Exception exception) {
                                throw ZkmStringPool.a("r", (Object)exception, (long)4120453870229212497L, (long)l);
                            }
                            string = b.toJson((JsonElement)IRCCryptoHelper.a(new Object[]{"keepalive"}));
                        }
                        Object[] objectArray = new Object[4];
                        objectArray[3] = string;
                        objectArray[2] = secretKey2;
                        objectArray[1] = dataOutputStream2;
                        objectArray[0] = l4;
                        IRCCryptoHelper.s(objectArray);
                    }
                }
                catch (Exception exception) {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l3;
                    objectArray[0] = socket2;
                    IRCCryptoHelper.t(objectArray);
                    catch (Throwable throwable) {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l3;
                        objectArray2[0] = socket2;
                        IRCCryptoHelper.t(objectArray2);
                        throw throwable;
                    }
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l3;
                objectArray[0] = socket2;
                IRCCryptoHelper.t(objectArray);
            }
        }, "boze-irc-writer");
        thread.setDaemon(true);
        thread.start();
    }

    /*
     * Exception decompiling
     */
    private void m(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [127[CATCHBLOCK], 128[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void n(Object[] objectArray) {
        Object object;
        String string;
        String string2;
        String string3;
        block14: {
            String string4;
            block12: {
                String string5;
                block13: {
                    String string6;
                    CallSite callSite;
                    long l;
                    JsonObject jsonObject;
                    long l2;
                    block10: {
                        block11: {
                            l2 = (Long)objectArray[0];
                            jsonObject = (JsonObject)objectArray[1];
                            l = (l2 = n ^ l2) ^ 0x6129E4E3A74DL;
                            callSite = ZkmStringPool.a("r", (long)6138521121668795443L, (long)l2);
                            
                            string6 = "request";
                            if (callSite == null) break block10;
                        
                            {
                                Object[] objectArray2 = new Object[4];
                                objectArray2[3] = "";
                                objectArray2[2] = "event";
                                objectArray2[1] = jsonObject;
                                objectArray2[0] = l;
                                if (string6.equals(IRCCryptoHelper.b(objectArray2))) break block11;
                                return;
                            }
                        }
                        Object[] objectArray3 = new Object[4];
                        objectArray3[3] = "?";
                        objectArray3[2] = "username";
                        objectArray3[1] = jsonObject;
                        objectArray3[0] = l;
                        string6 = IRCCryptoHelper.b(objectArray3);
                    }
                    string3 = string6;
                    Object[] objectArray4 = new Object[4];
                    objectArray4[3] = "";
                    objectArray4[2] = "reason";
                    objectArray4[1] = jsonObject;
                    objectArray4[0] = l;
                    string5 = IRCCryptoHelper.b(objectArray4);
                    string2 = IRC.x.y.b(new Object[0]);
                    
                    string = string3;
                    string4 = string5;
                    if (callSite == null) break block12;
                
                    {
                        if (!string4.isEmpty()) break block13;
                    }
                    object = "";
                    break block14;
                }
                string4 = string5;
            }
            object = " (" + string4 + ")";
        }
        String string7 = string + " sent you a friend request" + (String)object + " ";
        String string8 = string3;
        String string9 = string2;
        String string10 = string7;
        Minecraft.getInstance().execute(() -> {
            long l;
            long l2 = l = n ^ 0xD26D41A915EL;
            long l3 = l2 ^ 0x300798FDCEE6L;
            long l4 = l2 ^ 0x1228E6665FCBL;
            Object[] objectArray = new Object[4];
            objectArray[3] = l3;
            objectArray[2] = string9 + "/friend accept " + string8;
            objectArray[1] = ChatFormatting.GREEN;
            objectArray[0] = "[Accept]";
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l3;
            objectArray2[2] = string9 + "/friend deny " + string8;
            objectArray2[1] = ChatFormatting.RED;
            objectArray2[0] = "[Deny]";
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)string10, (long)6372949038893828380L, (long)l), (Object)ChatFormatting.AQUA, (long)6548282068641611412L, (long)l), (Object)IRCCryptoHelper.a(objectArray), (long)6507072514341595139L, (long)l), (Object)ZkmStringPool.a("r", (Object)" ", (long)6372949038893828380L, (long)l), (long)6507072514341595139L, (long)l), (Object)IRCCryptoHelper.a(objectArray2), (long)6507072514341595139L, (long)l);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = callSite;
            objectArray3[1] = l4;
            objectArray3[0] = "IRC";
            ChatImpl.j(objectArray3);
        });
    }

    private void o(Object[] objectArray) {
        JsonObject jsonObject = (JsonObject)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l = n ^ l;
        long l3 = l2 ^ 0x6A12CB5A1323L;
        long l4 = l2 ^ 0x2B46B192C085L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = "?";
        objectArray2[2] = "from";
        objectArray2[1] = jsonObject;
        objectArray2[0] = l4;
        String string = IRCCryptoHelper.b(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = string;
        objectArray3[0] = l3;
        DenyTaskHelper.a.a(objectArray3);
        String string2 = IRC.x.y.b(new Object[0]);
        String string3 = string + " invited you to their party ";
        String string4 = string;
        String string5 = string2;
        String string6 = string3;
        Minecraft.getInstance().execute(() -> {
            long l;
            long l2 = l = n ^ 0x6654D5C67EDL;
            long l3 = l2 ^ 0x3B4401BB3855L;
            long l4 = l2 ^ 0x196B7F20A978L;
            Object[] objectArray = new Object[4];
            objectArray[3] = l3;
            objectArray[2] = string5 + "/party accept " + string4;
            objectArray[1] = ChatFormatting.GREEN;
            objectArray[0] = "[Accept]";
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l3;
            objectArray2[2] = string5 + "/party deny " + string4;
            objectArray2[1] = ChatFormatting.RED;
            objectArray2[0] = "[Deny]";
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)string6, (long)-5854037258324541521L, (long)l), (Object)ChatFormatting.AQUA, (long)-6029439624832120793L, (long)l), (Object)IRCCryptoHelper.a(objectArray), (long)-5981122552698822992L, (long)l), (Object)ZkmStringPool.a("r", (Object)" ", (long)-5854037258324541521L, (long)l), (long)-5981122552698822992L, (long)l), (Object)IRCCryptoHelper.a(objectArray2), (long)-5981122552698822992L, (long)l);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = callSite;
            objectArray3[1] = l4;
            objectArray3[0] = "IRC";
            ChatImpl.j(objectArray3);
        });
    }

    private static Component a(Object[] objectArray) {
        String string = (String)objectArray[0];
        ChatFormatting chatFormatting = (ChatFormatting)objectArray[1];
        String string2 = (String)objectArray[2];
        long l = (Long)objectArray[3];
        l = n ^ l;
        String string3 = string2;
        ChatFormatting chatFormatting2 = chatFormatting;
        return ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)string, (long)6581535243444947515L, (long)l), style -> {
            long l = n ^ 0x76AFDCF11D32L;
            return ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)style, (Object)chatFormatting2, (long)-2899482625688571778L, (long)l), (Object)true, (long)-2982744421898894775L, (long)l), (Object)new ClickEvent.RunCommand(string3), (long)-3045442335941293596L, (long)l);
        }, (long)6590758836756472684L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void p(Object[] objectArray) {
        JsonArray jsonArray;
        long l;
        long l2;
        block16: {
            String string;
            JsonObject jsonObject;
            CallSite callSite;
            long l3;
            block14: {
                JsonObject jsonObject2;
                block15: {
                    l2 = (Long)objectArray[0];
                    jsonObject2 = (JsonObject)objectArray[1];
                    long l4 = l2 = n ^ l2;
                    l3 = l4 ^ 0x6AAB01BF118DL;
                    l = l4 ^ 0x7A34D3473DDBL;
                    callSite = ZkmStringPool.a("r", (long)-3483970324487629147L, (long)l2);
                    
                    jsonObject = jsonObject2;
                    string = "entries";
                    if (callSite == null) break block14;
                
                    {
                        if (jsonObject.has(string)) break block15;
                        return;
                    }
                }
                jsonObject = jsonObject2;
                string = "entries";
            }
            jsonArray = jsonObject.getAsJsonArray(string);
            
            if (callSite == null) return;
        
            {
                if (!jsonArray.isEmpty()) break block16;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l3;
            objectArray2[0] = "Inbox empty.";
            ZkmStringPool.a("\u00fd", (Object)IRC.x, (Object)objectArray2, (long)-3582262157562989200L, (long)l2);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("=== Inbox (" + jsonArray.size() + ") ===");
        Iterator iterator = jsonArray.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = ChatFormatting.LIGHT_PURPLE;
                objectArray3[0] = stringBuilder.toString();
                this.r(objectArray3);
                return;
            }
            JsonElement jsonElement = (JsonElement)iterator.next();
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = "?";
            objectArray4[2] = "from";
            objectArray4[1] = jsonObject;
            objectArray4[0] = l;
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = "";
            objectArray5[2] = "msg";
            objectArray5[1] = jsonObject;
            objectArray5[0] = l;
            stringBuilder.append("\n<").append(IRCCryptoHelper.b(objectArray4)).append("> ").append(IRCCryptoHelper.b(objectArray5));
        
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void q(Object[] objectArray) {
        boolean bl;
        StringBuilder stringBuilder;
        long l;
        JsonObject jsonObject;
        long l2;
        block8: {
            block9: {
                l2 = (Long)objectArray[0];
                jsonObject = (JsonObject)objectArray[1];
                long l3 = l2 = n ^ l2;
                long l4 = l3 ^ 0x39E93F4A09F5L;
                l = l3 ^ 0x11969E1BA314L;
                CallSite callSite = ZkmStringPool.a("r", (long)5866247274173368426L, (long)l2);
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = "?";
                objectArray2[2] = "sender";
                objectArray2[1] = jsonObject;
                objectArray2[0] = l;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = IRCCryptoHelper.b(objectArray2);
                objectArray3[0] = l4;
                MutesTaskHelper.a.b(objectArray3);
                stringBuilder = new StringBuilder();
                CallSite callSite2 = callSite;
                
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = "main";
                objectArray4[2] = "channel";
                objectArray4[1] = jsonObject;
                objectArray4[0] = l;
                bl = "party".equals(IRCCryptoHelper.b(objectArray4));
                if (callSite2 == null) break block8;
            
                {
                    if (!bl) break block9;
                }
                stringBuilder.append("[P] ");
            }
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = "boze";
            objectArray5[2] = "source";
            objectArray5[1] = jsonObject;
            objectArray5[0] = l;
            bl = "discord".equals(IRCCryptoHelper.b(objectArray5));
        }
        
        if (bl) {
            stringBuilder.append("[D] ");
        }
    
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = "?";
        objectArray6[2] = "sender";
        objectArray6[1] = jsonObject;
        objectArray6[0] = l;
        stringBuilder.append("<").append(IRCCryptoHelper.b(objectArray6)).append("> ");
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = "";
        objectArray7[2] = "msg";
        objectArray7[1] = jsonObject;
        objectArray7[0] = l;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = ChatFormatting.AQUA;
        objectArray8[0] = String.valueOf(stringBuilder) + IRCCryptoHelper.b(objectArray7);
        this.r(objectArray8);
    }

    private void r(Object[] objectArray) {
        String string = (String)objectArray[0];
        ChatFormatting chatFormatting = (ChatFormatting)objectArray[1];
        ChatFormatting chatFormatting2 = chatFormatting;
        String string2 = string;
        Minecraft.getInstance().execute(() -> {
            long l = n ^ 0x4A7681C4BED3L;
            long l2 = l ^ 0x5578B3B87046L;
            Object[] objectArray = new Object[3];
            objectArray[2] = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)string2, (long)8645790001318143633L, (long)l), (Object)chatFormatting2, (long)8461538608613904665L, (long)l);
            objectArray[1] = l2;
            objectArray[0] = "IRC";
            ChatImpl.j(objectArray);
        });
    }

    private static String a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        JsonObject jsonObject = (JsonObject)objectArray[1];
        long l2 = (l = n ^ l) ^ 0x47E0ADA071E0L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = "";
        objectArray2[2] = "t";
        objectArray2[1] = jsonObject;
        objectArray2[0] = l2;
        return IRCCryptoHelper.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String b(Object[] objectArray) {
        String string;
        String string2;
        block11: {
            JsonElement jsonElement;
            boolean bl;
            String string3;
            JsonObject jsonObject;
            long l;
            block10: {
                l = (Long)objectArray[0];
                jsonObject = (JsonObject)objectArray[1];
                string3 = (String)objectArray[2];
                string2 = (String)objectArray[3];
                l = n ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4592604328866113215L, (long)l);
                
                bl = jsonObject.has(string3);
                if (callSite == null) break block10;
            
                {
                    if (!bl) break block11;
                    bl = jsonObject.get(string3).isJsonPrimitive();
                }
            }
            
            if (!bl) break block11;
            jsonElement = jsonObject.get(string3);
        
            string = jsonElement.getAsString();
            return string;
        }
        string = string2;
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int a(Object[] objectArray) {
        int n;
        int n2;
        block11: {
            CallSite callSite;
            String string;
            long l;
            JsonObject jsonObject;
            block10: {
                jsonObject = (JsonObject)objectArray[0];
                l = (Long)objectArray[1];
                string = (String)objectArray[2];
                n2 = (Integer)objectArray[3];
                l = IRCCryptoHelper.n ^ l;
                callSite = ZkmStringPool.a("r", (long)-6490974752690340632L, (long)l);
                
                n = jsonObject.has(string);
                if (callSite == null) break block10;
            
                {
                    if (n == 0) break block11;
                }
                n = jsonObject.get(string).isJsonPrimitive() ? 1 : 0;
            }
            
            if (callSite == null) return n;
        
            {
                if (n == 0) break block11;
            }
            n = jsonObject.get(string).getAsInt();
            return n;
        }
        n = n2;
        return n;
    }

    private static void s(Object[] objectArray) {
        long l = (Long)objectArray[0];
        DataOutputStream dataOutputStream = (DataOutputStream)objectArray[1];
        SecretKey secretKey = (SecretKey)objectArray[2];
        String string = (String)objectArray[3];
        l = n ^ l;
        byte[] byArray = new byte[12];
        new SecureRandom().nextBytes(byArray);
        CallSite callSite = ZkmStringPool.a("r", (Object)"AES/GCM/NoPadding", (long)-1273107858659275879L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite, (int)1, (Object)new SecretKeySpec(secretKey.getEncoded(), "AES"), (Object)new GCMParameterSpec(128, byArray), (long)-1292275346061831389L, (long)l);
        CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)callSite, (Object)string.getBytes(StandardCharsets.UTF_8), (long)-1164041161595774558L, (long)l);
        byte[] byArray2 = Arrays.copyOf(byArray, byArray.length + ((CallSite)callSite2).length);
        System.arraycopy(callSite2, 0, byArray2, byArray.length, ((CallSite)callSite2).length);
        dataOutputStream.writeInt(byArray2.length);
        dataOutputStream.write(byArray2);
        dataOutputStream.flush();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String c(Object[] var0) {
        block9: {
            block8: {
                var4_1 = (DataInputStream)var0[0];
                var3_2 = (SecretKey)var0[1];
                var1_3 = (Long)var0[2];
                var1_3 = IRCCryptoHelper.n ^ var1_3;
                var6_4 = var4_1.readInt();
                var5_5 = ZkmStringPool.a("r", (long)6343347771610169611L, (long)var1_3);
                
                v0 = var6_4;
                v1 = 28;
                if (var5_5 == null) break block8;
            
                {
                    if (v0 < v1) ** GOTO lbl24
                }
                v0 = var6_4;
                v1 = 262144;
            }
            
            if (v0 <= v1) break block9;
lbl24:
            // 2 sources

            throw new IOException("Invalid frame length: " + var6_4);
        
        }
        var7_6 = var4_1.readNBytes(var6_4);
        var8_7 = ZkmStringPool.a("r", (Object)"AES/GCM/NoPadding", (long)6510819326008344471L, (long)var1_3);
        ZkmStringPool.a("\u00fd", (Object)var8_7, (int)2, (Object)new SecretKeySpec(var3_2.getEncoded(), "AES"), (Object)new GCMParameterSpec(128, Arrays.copyOfRange(var7_6, 0, 12)), (long)6493903556274284333L, (long)var1_3);
        return new String((byte[])ZkmStringPool.a("\u00fd", (Object)var8_7, (Object)Arrays.copyOfRange(var7_6, 12, var7_6.length), (long)6617597857782574508L, (long)var1_3), StandardCharsets.UTF_8);
    }

    /*
     * Unable to fully structure code
     */
    private static void t(Object[] var0) {
        block5: {
            var3_1 = (Socket)var0[0];
            var1_2 = (Long)var0[1];
            var1_2 = IRCCryptoHelper.n ^ var1_2;
            var4_3 = ZkmStringPool.a("r", (long)-8803885825505436463L, (long)var1_2);
            try {
                v0 = var3_1;
                if (var4_3 != null) {
                    if (v0 == null) break block5;
                }
                ** GOTO lbl16
            }
            catch (IOException v1) {
                throw ZkmStringPool.a("r", (Object)v1, (long)-8769668654073974220L, (long)var1_2);
            }
            try {
                v0 = var3_1;
lbl16:
                // 2 sources

                ZkmStringPool.a("\u00fd", (Object)v0, (long)-8802914874602058596L, (long)var1_2);
            }
            catch (IOException var5_4) {
                // empty catch block
            }
        }
    }

    static {
        n = 66021638720961L;
        q = new HashMap(13);
        a = new IRCCryptoHelper();
        b = new Gson();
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

