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
import dev.boze.client.gui.components.ConfigComponent1;
import dev.boze.client.gui.components.ConfigComponent3;
import dev.boze.client.utils.access.ClientAccessor14;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class ConfigComponent2
implements ClientAccessor14 {
    public static ConfigComponent2 a;
    private static final long b;
    private static final Map e;

    @Override
    public JsonObject b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x2BE054D8D1A1L;
        long l4 = l2 ^ 0L;
        long l5 = l2 ^ 0x5F7517BFBC63L;
        JsonObject jsonObject = new JsonObject();
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-6326392385438499502L, (long)l), (Object)objectArray2, (long)-6216918481248709714L, (long)l);
        jsonObject.add("modules", (JsonElement)callSite);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        jsonObject.add("rpvisuals", (JsonElement)ConfigComponent3.a.a(objectArray3));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l5;
        jsonObject.add("serverconfigs", (JsonElement)ConfigComponent1.b.a(objectArray4));
        return jsonObject;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ConfigComponent2 a(Object[] objectArray) {
        boolean bl;
        long l;
        JsonObject jsonObject;
        long l2;
        block21: {
            block22: {
                CallSite callSite;
                int n;
                int n2;
                int n3;
                block19: {
                    block20: {
                        JsonObject jsonObject2;
                        long l3;
                        block17: {
                            block18: {
                                l2 = (Long)objectArray[0];
                                jsonObject = (JsonObject)objectArray[1];
                                long l4 = l2 = b ^ l2;
                                long l5 = l4 ^ 0xBAEFD68C7B3L;
                                n3 = (int)(l5 >>> 56);
                                n2 = (int)(l5 << 8 >>> 32);
                                n = (int)(l5 << 40 >>> 40);
                                l3 = l4 ^ 0x60A6DAAAB702L;
                                l = l4 ^ 0x5E51D98FAB80L;
                                callSite = ZkmStringPool.a("r", (long)-7542931300649135867L, (long)l2);
                                
                                jsonObject2 = jsonObject;
                                if (callSite != false) break block17;
                            
                                {
                                    if (jsonObject2 != null) break block18;
                                    return this;
                                }
                            }
                            jsonObject2 = jsonObject;
                        }
                        
                        bl = jsonObject2.has("modules");
                        if (callSite != false) break block19;
                    
                        {
                            if (!bl) break block20;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = jsonObject.getAsJsonObject("modules");
                        objectArray2[0] = l3;
                        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-7722759975654882891L, (long)l2), (Object)objectArray2, (long)-7551063725364772803L, (long)l2);
                    }
                    bl = jsonObject.has("rpvisuals");
                }
                
                if (callSite != false) break block21;
            
                {
                    if (!bl) break block22;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n;
                objectArray3[2] = n2;
                objectArray3[1] = jsonObject.getAsJsonObject("rpvisuals");
                objectArray3[0] = (int)((byte)n3);
                ConfigComponent3.a.c(objectArray3);
            }
            bl = jsonObject.has("serverconfigs");
        }
        
        if (!bl) return this;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = jsonObject.getAsJsonObject("serverconfigs");
        objectArray4[0] = l;
        ConfigComponent1.b.e(objectArray4);
        return this;
    
    }

    static {
        b = 74859811386411L;
        e = new HashMap(13);
        a = new ConfigComponent2();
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

