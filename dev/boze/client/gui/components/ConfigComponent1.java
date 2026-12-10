/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package dev.boze.client.gui.components;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent103;
import dev.boze.client.gui.components.ConfigComponent3;
import dev.boze.client.gui.components.MacroComponent1;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.CommandOption;
import dev.boze.client.utils.MainProfileTaskHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.ClientData34;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.data.SingletonHolder6;
import java.lang.invoke.CallSite;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import meteordevelopment.orbit.EventHandler;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ConfigComponent1
implements MinecraftAccessor {
    public static final String[] a;
    public static final ConfigComponent1 b;
    private final Map c = new LinkedHashMap();
    private final Map d = new LinkedHashMap();
    private volatile boolean e = false;
    private String f = null;
    private String g = null;
    private int h = 0;
    private static final long i;
    private static final Map m;

    public ConfigComponent1() {
        for (String string : a) {
            this.c.put(string, new LinkedHashMap());
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        Object object;
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        String string3 = (String)objectArray[3];
        long l2 = (l = i ^ l) ^ 0x39B5361666F8L;
        Map map = (Map)this.c.get(string);
        CallSite callSite = ZkmStringPool.a("r", (long)-582579961305861699L, (long)l);
        
        object = map;
        if (callSite != false) return;
    
        {
            if (object == null) return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string2;
        objectArray2[0] = l2;
        object = map.put(ConfigComponent1.a(objectArray2), string3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        Map map;
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        long l2 = (l = i ^ l) ^ 0x5811A5024BC6L;
        Map map2 = (Map)this.c.get(string);
        CallSite callSite = ZkmStringPool.a("r", (long)-2678477154113659773L, (long)l);
        
        map = map2;
        if (callSite != false) return;
    
        {
            if (map == null) return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string2;
        objectArray2[0] = l2;
        map = map2.remove(ConfigComponent1.a(objectArray2));
    }

    public void c(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = (String)objectArray[2];
        int n = (Integer)objectArray[3];
        long l2 = (l = i ^ l) ^ 0x4789CAF4F44DL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l2;
        this.d.put(ConfigComponent1.a(objectArray2), new ClientData34(string2, n));
    }

    public void d(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = i ^ l) ^ 0x1F9007357883L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l2;
        this.d.remove(ConfigComponent1.a(objectArray2));
    }

    public Map a(Object[] objectArray) {
        return Collections.unmodifiableMap(this.d);
    }

    public Map b(Object[] objectArray) {
        return Collections.unmodifiableMap(this.c);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Map c(Object[] objectArray) {
        Map map;
        block5: {
            String string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = i ^ l;
            Map map2 = (Map)this.c.get(string);
            CallSite callSite = ZkmStringPool.a("r", (long)9092259505262164089L, (long)l);
            
            map = map2;
            if (callSite != false) return map;
        
            {
                if (map == null) break block5;
            }
            map = Collections.unmodifiableMap(map2);
            return map;
        }
        map = Collections.emptyMap();
        return map;
    }

    public Set a(Object[] objectArray) {
        LinkedHashSet linkedHashSet;
        block4: {
            long l = (Long)objectArray[0];
            l = i ^ l;
            linkedHashSet = new LinkedHashSet();
            CallSite callSite = ZkmStringPool.a("r", (long)-4610567072196539129L, (long)l);
            for (Map map : this.c.values()) {
                
                linkedHashSet.addAll(map.keySet());
                if (callSite != false) {
                    continue;
                }
                break block4;
            
            }
            linkedHashSet.addAll(this.d.keySet());
        }
        return linkedHashSet;
    }

    @EventHandler
    private void a(SingletonHolder6 singletonHolder6) {
        this.e = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(SingletonHolder5 var1_1) {
        block74: {
            block73: {
                block72: {
                    block71: {
                        v0 = var2_2 = ConfigComponent1.i ^ 112603401405964L;
                        var4_3 = v0 ^ 96521299740090L;
                        var6_4 = v0 ^ 77193003718023L;
                        var8_5 = v0 ^ 21996918816748L;
                        var10_6 = v0 ^ 95930802379890L;
                        var12_7 = v0 ^ 73936948008162L;
                        var14_8 = v0 ^ 91791808240219L;
                        var16_9 = v0 ^ 26658114586103L;
                        var18_10 = v0 ^ 40938410011533L;
                        var20_11 = v0 ^ 3605764896983L;
                        var22_12 = v0 ^ 61187525916339L;
                        var24_13 = ZkmStringPool.a("r", (long)-6367724217777839626L, (long)var2_2);
                        
                        if (ConfigComponent1.l.player == null) {
                            return;
                        }
                    
                        
                        v2 = this;
                    
                        {
                            if (!v2.e) break block71;
                        }
                        this.e = false;
                        var25_14 /* !! */  = ConfigComponent1.l.getCurrentServer();
                        
                        if (var25_14 /* !! */  == null) break block71;
                    
                        if (var25_14 /* !! */ .ip != null && !var25_14 /* !! */ .ip.isEmpty()) {
                            v9 = new Object[2];
                            v9[1] = var25_14 /* !! */ .ip;
                            v9[0] = var22_12;
                            this.f = var26_15 = ConfigComponent1.a(v9);
                            var27_18 = (ClientData34)this.d.get(var26_15);
                            
                            if (var27_18 != null) {
                                this.h = var27_18.bI() * 20;
                                this.g = var26_15;
                            }
                        
                        }
                    }
                    
                    if (this.f == null) break block72;
                
                    var25_14 /* !! */  = this.f;
                    this.f = null;
                    var26_16 = false;
                    for (String[] var28_19 : this.c.values()) {
                        
                        
                        v12 = var28_19.containsKey(var25_14 /* !! */ );
                    
                        if (!v12) continue;
                    
                        var26_16 = true;
                        
                        break;
                    
                    }
                    if (!var26_16) break block72;
                    v16 = new Object[1];
                    v16[0] = var10_6;
                    var27_18 = ConfigComponent3.a.b(v16);
                    for (String var31_22 : ConfigComponent1.a) {
                        var32_23 = (String)((Map)this.c.get(var31_22)).get(var25_14 /* !! */ );
                        
                        
                        v17 = var32_23;
                    
                        if (v17 == null) {
                            continue;
                        }
                    
                        v20 = new Object[2];
                        v20[1] = var31_22;
                        v20[0] = var12_7;
                        var33_24 = ConfigComponent1.a(v20);
                        
                        if (var33_24 == null) {
                            continue;
                        }
                    
                        
                        v22 = var31_22;
                    
                        {
                            if (!v22.equals("visuals") || var27_18 == null) ** GOTO lbl136
                        }
                        var34_25 = var32_23.substring(var32_23.lastIndexOf(46) + 1);
                        
                        v26 = new Object[4];
                        v26[3] = new Object[]{var34_25};
                        v26[2] = "Skipping visuals swap to (highlight)%s(default) (RPVisuals override active)";
                        v26[1] = "ServerConfig";
                        v26[0] = var16_9;
                        ChatImpl.d(v26);
                        continue;
lbl136:
                        // 1 sources

                        v27 = var33_24.b(new Object[0]);
                    
                        var34_25 = v27;
                        
                        v29 = var32_23;
                    
                        {
                            if (v29.equals(var34_25)) continue;
                        }
                        v32 = new Object[2];
                        v32[1] = var8_5;
                        v32[0] = var31_22;
                        var35_26 = ConfigComponent1.a(v32);
                        if (!var35_26.contains(var32_23)) {
                            var36_27 = var32_23.substring(var32_23.lastIndexOf(46) + 1);
                            v33 = new Object[2];
                            v34 = new Object[2];
                            v34[1] = var4_3;
                            v34[0] = var31_22;
                            v33[0] = ConfigComponent1.c(v34);
                            v33[1] = var36_27;
                            v35 = new Object[4];
                            v35[3] = v33;
                            v35[2] = "%s config (highlight)%s(default) not found, skipping";
                            v35[1] = "ServerConfig";
                            v35[0] = var18_10;
                            ChatImpl.g(v35);
                            continue;
                        }
                        var36_27 = var32_23.substring(var32_23.lastIndexOf(46) + 1);
                        v36 = new Object[4];
                        v36[3] = new Object[]{var31_22, var36_27};
                        v36[2] = "Auto-switching %s config to (highlight)%s";
                        v36[1] = "ServerConfig";
                        v36[0] = var16_9;
                        ChatImpl.d(v36);
                        v37 = new Object[3];
                        v37[2] = var32_23;
                        v37[1] = var33_24;
                        v37[0] = var14_8;
                        MainProfileTaskHelper.b(v37);
                    }
                }
                
                v38 = this.g;
            
                if (v38 == null) return;
                
                
                if (this.h <= 0) break block73;
            
                --this.h;
                return;
            
            }
            var25_14 /* !! */  = this.g;
            this.g = null;
            var26_17 = (ClientData34)this.d.get(var25_14 /* !! */ );
            
            if (var26_17 == null) {
                return;
            }
        
            v43 = new Object[2];
            v43[1] = var26_17.bH();
            v43[0] = var6_4;
            var27_18 = ConfigComponent1.a(v43);
            
            v44 = var27_18;
        
            {
                if (v44 != null) break block74;
            }
            v47 = new Object[4];
            v47[3] = new Object[]{var26_17.bH()};
            v47[2] = "Macro (highlight)%s(default) not found, skipping";
            v47[1] = "ServerMacro";
            v47[0] = var18_10;
            ChatImpl.g(v47);
            return;
        }
        v48 = new Object[4];
        v48[3] = new Object[]{var26_17.bH()};
        v48[2] = "Running macro (highlight)%s";
        v48[1] = "ServerMacro";
        v48[0] = var16_9;
        ChatImpl.d(v48);
        v49 = new Object[1];
        v49[0] = var20_11;
        var27_18.a(v49);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static ClientComponent103 a(Object[] objectArray) {
        ClientComponent103 clientComponent103;
        ClientComponent103 clientComponent1032;
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = i ^ l;
        Iterator iterator = ((MacroComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)1643946114892654104L, (long)l))).a.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)1522022391928886088L, (long)l);
        while (true) {
            if (!iterator.hasNext()) return null;
            clientComponent1032 = (ClientComponent103)iterator.next();
            
            clientComponent103 = clientComponent1032;
            if (callSite != false) return clientComponent103;
            continue;
        
            {
                if (!clientComponent103.a().equalsIgnoreCase(string)) continue;
            }
            break;
        }
        clientComponent103 = clientComponent1032;
        return clientComponent103;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String a(Object[] objectArray) {
        String string;
        String string2;
        block9: {
            CallSite callSite;
            long l;
            block7: {
                block8: {
                    l = (Long)objectArray[0];
                    string2 = (String)objectArray[1];
                    l = i ^ l;
                    callSite = ZkmStringPool.a("r", (long)-667420721803560008L, (long)l);
                    
                    string = string2;
                    if (callSite == false) break block7;
                
                    if (string != null) break block8;
                    return "";
                }
                string = string2 = string2.trim().toLowerCase(Locale.ROOT);
            }
            
            if (callSite == false) return string;
            if (!string.endsWith(":25565")) break block9;
        
            string2 = string2.substring(0, string2.length() - 6);
        }
        string = string2;
        return string;
    }

    /*
     * Exception decompiling
     */
    public static CommandOption a(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [26[CATCHBLOCK], 27[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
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
     * Exception decompiling
     */
    public static HashSet a(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [26[CATCHBLOCK], 27[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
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
     * Exception decompiling
     */
    public static String b(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [27[CATCHBLOCK], 26[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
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
    private static String c(Object[] objectArray) {
        String string;
        block12: {
            String string2;
            block10: {
                block11: {
                    boolean bl;
                    string = (String)objectArray[0];
                    long l = (Long)objectArray[1];
                    l = i ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)411437304941250737L, (long)l);
                    
                    string2 = string;
                    if (callSite == false) break block10;
                
                    {
                        if (string2 == null) break block11;
                        bl = string.isEmpty();
                    }
                    if (!bl) break block12;
                }
                string2 = string;
            }
            return string2;
        }
        return Character.toUpperCase(string.charAt(0)) + string.substring(1);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JsonObject a(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var2_2 = ConfigComponent1.i ^ var2_2;
        var5_3 = new JsonObject();
        var6_4 = ConfigComponent1.a;
        var4_5 = ZkmStringPool.a("r", (long)8137749911609145016L, (long)var2_2);
        var7_6 = ((String[])var6_4).length;
        var8_8 = 0;
        while (var8_8 < var7_6) {
            block15: {
                var9_10 = var6_4[var8_8];
                var10_11 = (Map)this.c.get(var9_10);
                
                if (var4_5 != false) break block15;
            
                {
                    ** if (var10_11.isEmpty()) goto lbl29
                }
lbl-1000:
                // 1 sources

                {
                    var11_12 = new JsonObject();
                    for (Map.Entry<K, V> var13_14 : var10_11.entrySet()) {
                        
                        var11_12.addProperty((String)var13_14.getKey(), (String)var13_14.getValue());
                    
                    }
                    var5_3.add(var9_10, (JsonElement)var11_12);
                }
lbl29:
                // 2 sources

                ++var8_8;
            }
            if (var4_5 == false) continue;
        }
        if (this.d.isEmpty()) return var5_3;
        var6_4 = new JsonObject();
        for (Map.Entry<K, V> var8_9 : this.d.entrySet()) {
            var9_10 = new JsonObject();
            
            var9_10.addProperty("macro", ((ClientData34)var8_9.getValue()).bH());
            var9_10.addProperty("delay", (Number)((ClientData34)var8_9.getValue()).bI());
            var6_4.add((String)var8_9.getKey(), (JsonElement)var9_10);
            if (var4_5 != false) return var5_3;
        
        }
        var5_3.add("macros", (JsonElement)var6_4);
        return var5_3;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] objectArray) {
        String string;
        JsonObject jsonObject;
        boolean bl;
        Object object;
        String string22;
        long l = (Long)objectArray[0];
        JsonObject jsonObject2 = (JsonObject)objectArray[1];
        l = i ^ l;
        JsonObject jsonObject3 = a;
        int n = ((String[])jsonObject3).length;
        CallSite callSite = ZkmStringPool.a("r", (long)6623392444108168636L, (long)l);
        for (int i = 0; i < n; ++i) {
            string22 = jsonObject3[i];
            
            ((Map)this.c.get(string22)).clear();
            continue;
        
        }
        this.d.clear();
        
        
        if (jsonObject2 == null) {
            return;
        }
    
    
        for (String string22 : a) {
            String string3;
            JsonObject jsonObject4;
            boolean bl2;
            
            
            bl2 = jsonObject2.has(string22);
        
        
            {
                if (!bl2) continue;
                jsonObject4 = jsonObject2;
                string3 = string22;
            }
            if (!jsonObject4.get(string3).isJsonObject()) continue;
            object = jsonObject2.getAsJsonObject(string22);
            Map map = (Map)this.c.get(string22);
            for (Map.Entry entry : object.entrySet()) {
                boolean bl3;
                
                bl3 = ((JsonElement)entry.getValue()).isJsonPrimitive();
            
                
                if (!bl3) continue;
                map.put((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsString());
            
            }
        }
        
        
        if (!jsonObject2.has("macros")) return;
    
    
        {
            bl = jsonObject2.get("macros").isJsonObject();
        }
        
        if (!bl) return;
        jsonObject = jsonObject2;
        string = "macros";
    
        jsonObject3 = jsonObject.getAsJsonObject(string);
        Iterator iterator = jsonObject3.entrySet().iterator();
        while (iterator.hasNext()) {
            Object object2;
            int n2;
            boolean bl4;
            String string4;
            String string5;
            JsonElement jsonElement;
            Map.Entry entry = (Map.Entry)iterator.next();
            
            jsonElement = (JsonElement)entry.getValue();
        
            {
                if (!jsonElement.isJsonObject()) continue;
            }
            string22 = ((JsonElement)entry.getValue()).getAsJsonObject();
            
            string5 = string22;
            string4 = "macro";
        
            {
                object = string5.has(string4) ? string22.get("macro").getAsString() : "";
            }
            
            bl4 = string22.has("delay");
        
            {
                n2 = bl4 ? string22.get("delay").getAsInt() : 0;
            }
            
            object2 = object;
        
            {
                if (((String)object2).isEmpty()) continue;
            }
            this.d.put((String)entry.getKey(), new ClientData34((String)object, n2));
        }
    }

    static {
        i = 76923086530361L;
        m = new HashMap(13);
        a = new String[]{"main", "visuals", "binds", "client"};
        b = new ConfigComponent1();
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

