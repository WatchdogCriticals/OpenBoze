/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package dev.boze.client.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class MutesTaskHelper {
    public static final MutesTaskHelper a;
    private final List b = new CopyOnWriteArrayList();
    private final List c = new CopyOnWriteArrayList();
    private final List d = new CopyOnWriteArrayList();
    private final List e = new CopyOnWriteArrayList();
    private final List f = new CopyOnWriteArrayList();
    private final List g = new CopyOnWriteArrayList();
    private volatile String h = null;
    private final Set i = new CopyOnWriteArraySet();
    private volatile boolean j = false;
    private static final long k;
    private static final Map n;

    private MutesTaskHelper() {
    }

    public void a(Object[] objectArray) {
        JsonObject jsonObject = (JsonObject)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = k ^ l) ^ 0x3B31D8778647L;
        int n = (int)(l2 >>> 48);
        long l3 = l2 << 16 >>> 16;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = "username";
        objectArray2[3] = jsonObject.getAsJsonArray("friends");
        objectArray2[2] = l3;
        objectArray2[1] = this.b;
        objectArray2[0] = (int)((short)n);
        MutesTaskHelper.g(objectArray2);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = "username";
        objectArray3[3] = jsonObject.getAsJsonArray("incoming");
        objectArray3[2] = l3;
        objectArray3[1] = this.c;
        objectArray3[0] = (int)((short)n);
        MutesTaskHelper.g(objectArray3);
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = "username";
        objectArray4[3] = jsonObject.getAsJsonArray("outgoing");
        objectArray4[2] = l3;
        objectArray4[1] = this.d;
        objectArray4[0] = (int)((short)n);
        MutesTaskHelper.g(objectArray4);
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = "username";
        objectArray5[3] = jsonObject.getAsJsonArray("mutes");
        objectArray5[2] = l3;
        objectArray5[1] = this.e;
        objectArray5[0] = (int)((short)n);
        MutesTaskHelper.g(objectArray5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        String string;
        long l;
        block13: {
            String string2;
            block12: {
                l = (Long)objectArray[0];
                string = (String)objectArray[1];
                l = k ^ l;
                callSite = ZkmStringPool.a("r", (long)574808021858541305L, (long)l);
                
                string2 = string;
                if (callSite == null) break block12;
                if (string2 == null) return;
            
                string2 = string;
            }
            
            bl = string2.isEmpty();
            if (callSite == null) break block13;
        
            {
                if (bl) return;
            }
            bl = "?".equals(string);
        }
        
        if (callSite == null) return;
    
        {
            if (bl) return;
        }
        bl = this.i.add(string);
    }

    public Set a(Object[] objectArray) {
        return this.i;
    }

    public void c(Object[] objectArray) {
        this.i.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        block10: {
            block11: {
                long l = (Long)objectArray[0];
                JsonObject jsonObject = (JsonObject)objectArray[1];
                long l2 = (l = k ^ l) ^ 0x7F584B562A65L;
                int n = (int)(l2 >>> 48);
                long l3 = l2 << 16 >>> 16;
                CallSite callSite = ZkmStringPool.a("r", (long)-7436816468491189816L, (long)l);
                
                if (callSite == null) break block10;
            
                {
                    if (!jsonObject.has("exists") || !jsonObject.get("exists").getAsBoolean()) break block11;
                }
                this.j = true;
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = "username";
                objectArray2[3] = jsonObject.getAsJsonArray("members");
                objectArray2[2] = l3;
                objectArray2[1] = this.f;
                objectArray2[0] = (int)((short)n);
                MutesTaskHelper.g(objectArray2);
                return;
            }
            this.j = false;
        }
        this.f.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] objectArray) {
        String string;
        block17: {
            block16: {
                JsonElement jsonElement;
                boolean bl;
                boolean bl2;
                JsonObject jsonObject;
                long l;
                block15: {
                    l = (Long)objectArray[0];
                    jsonObject = (JsonObject)objectArray[1];
                    l = k ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)5002487963812568175L, (long)l);
                    
                    this.g.clear();
                    if (!jsonObject.has("available")) break block15;
                
                    for (JsonElement jsonElement2 : jsonObject.getAsJsonArray("available")) {
                        
                        this.g.add(jsonElement2.getAsString());
                    
                    }
                }
                
                bl2 = jsonObject.has("selected");
            
                {
                    if (!bl2) break block16;
                    bl = jsonObject.get("selected").isJsonPrimitive();
                }
                
                if (!bl) break block16;
                jsonElement = jsonObject.get("selected");
            
                string = jsonElement.getAsString();
                break block17;
            }
            string = null;
        }
        this.h = string;
    }

    public String a(Object[] objectArray) {
        return this.h;
    }

    public boolean a(Object[] objectArray) {
        return this.j;
    }

    public List a(Object[] objectArray) {
        return this.f;
    }

    public List b(Object[] objectArray) {
        return this.g;
    }

    public void f(Object[] objectArray) {
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.h = null;
        this.i.clear();
        this.j = false;
    }

    public List c(Object[] objectArray) {
        return this.b;
    }

    public List d(Object[] objectArray) {
        return this.c;
    }

    public List e(Object[] objectArray) {
        return this.e;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void g(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        List list = (List)objectArray[1];
        long l = (Long)objectArray[2];
        JsonArray jsonArray = (JsonArray)objectArray[3];
        String string = (String)objectArray[4];
        long l2 = ((long)n << 48 | l << 16 >>> 16) ^ k;
        CallSite callSite = ZkmStringPool.a("r", (long)-1312693280671288117L, (long)l2);
        list.clear();
        CallSite callSite2 = callSite;
        
        if (jsonArray == null) {
            return;
        }
    
        Iterator iterator = jsonArray.iterator();
        while (iterator.hasNext()) {
            boolean bl;
            JsonElement jsonElement = (JsonElement)iterator.next();
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            
            bl = jsonObject.has(string);
        
            {
                if (!bl) continue;
            }
            list.add(jsonObject.get(string).getAsString());
        }
    }

    static {
        k = 2062223105894L;
        n = new HashMap(13);
        a = new MutesTaskHelper();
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

