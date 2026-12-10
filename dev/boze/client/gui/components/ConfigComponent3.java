/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.server.packs.repository.Pack
 *  net.minecraft.server.packs.repository.PackRepository
 */
package dev.boze.client.gui.components;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.client.Configs;
import dev.boze.client.utils.MainProfileTaskHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.SingletonHolder5;
import java.lang.invoke.CallSite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ConfigComponent3
implements MinecraftAccessor {
    public static final ConfigComponent3 a;
    private final Map b = new LinkedHashMap();
    private List c = null;
    private static final long d;
    private static final Map g;

    public void a(Object[] objectArray) {
        String string = (String)objectArray[0];
        String string2 = (String)objectArray[1];
        this.b.put(string, string2);
    }

    public void b(Object[] objectArray) {
        String string = (String)objectArray[0];
        this.b.remove(string);
    }

    public Map a(Object[] objectArray) {
        return Collections.unmodifiableMap(this.b);
    }

    @EventHandler
    private void a(SingletonHolder5 singletonHolder5) {
        boolean bl;
        String string;
        long l;
        long l2;
        long l3;
        block18: {
            block19: {
                String string2;
                CallSite callSite;
                long l4;
                block16: {
                    block17: {
                        boolean bl2;
                        List<String> list;
                        long l5;
                        block14: {
                            block15: {
                                PackRepository packRepository;
                                block12: {
                                    block13: {
                                        long l6 = l4 = d ^ 0x67649F9287F1L;
                                        l5 = l6 ^ 0x40A9F6A45704L;
                                        l3 = l6 ^ 0x799C48841E70L;
                                        l2 = l6 ^ 0xFDC0DF96FA6L;
                                        l = l6 ^ 0x32D969E8C1DCL;
                                        callSite = ZkmStringPool.a("r", (long)2560971937008887261L, (long)l4);
                                        
                                        packRepository = ConfigComponent3.l.getResourcePackRepository();
                                        if (callSite != false) break block12;
                                        if (packRepository != null) break block13;
                                    
                                        return;
                                    }
                                    packRepository = ConfigComponent3.l.getResourcePackRepository();
                                }
                                list = packRepository.getSelectedPacks().stream().map(Pack::getId).toList();
                                
                                bl2 = list.equals(this.c);
                                if (callSite != false) break block14;
                                if (!bl2) break block15;
                            
                                return;
                            }
                            
                            this.c = list;
                            bl2 = this.b.isEmpty();
                        
                        }
                        if (bl2) {
                            return;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l5;
                        objectArray[0] = list;
                        string = this.a(objectArray);
                        
                        string2 = string;
                        if (callSite != false) break block16;
                        if (string2 != null) break block17;
                    
                        return;
                    }
                    string2 = Configs.x.z.b(new Object[0]);
                }
                String string3 = string2;
                
                bl = string.equals(string3);
                if (callSite != false) break block18;
                if (!bl) break block19;
            
                return;
            }
            bl = MainProfileTaskHelper.c.contains(string);
        }
        if (!bl) {
            String string4 = string.substring(string.lastIndexOf(46) + 1);
            Object[] objectArray = new Object[4];
            objectArray[3] = new Object[]{string4};
            objectArray[2] = "Visuals config (highlight)%s(default) not found, skipping auto-switch";
            objectArray[1] = "RPVisuals";
            objectArray[0] = l2;
            ChatImpl.g(objectArray);
            return;
        }
        String string5 = string.substring(string.lastIndexOf(46) + 1);
        Object[] objectArray = new Object[4];
        objectArray[3] = new Object[]{string5};
        objectArray[2] = "Auto-switching visuals config to (highlight)%s";
        objectArray[1] = "RPVisuals";
        objectArray[0] = l;
        ChatImpl.d(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = string;
        objectArray2[1] = Configs.x.z;
        objectArray2[0] = l3;
        MainProfileTaskHelper.b(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String a(Object[] objectArray) {
        List list = (List)objectArray[0];
        long l = (Long)objectArray[1];
        l = d ^ l;
        int n = list.size() - 1;
        CallSite callSite = ZkmStringPool.a("r", (long)-2956984371655091214L, (long)l);
        while (n >= 0) {
            block6: {
                block7: {
                    String string = (String)list.get(n);
                    String string2 = (String)this.b.get(string);
                    
                    if (callSite == false) break block6;
                
                    if (string2 == null) break block7;
                    return string2;
                }
                --n;
            }
            if (callSite != false) continue;
        }
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public String b(Object[] objectArray) {
        PackRepository packRepository;
        long l;
        long l2;
        block13: {
            block14: {
                l2 = (Long)objectArray[0];
                l = (l2 = d ^ l2) ^ 0x536D40D26DB2L;
                CallSite callSite = ZkmStringPool.a("r", (long)1818457734624747371L, (long)l2);
                
                if (this.b.isEmpty()) {
                    return null;
                }
            
                
                packRepository = ConfigComponent3.l.getResourcePackRepository();
                if (callSite != false) break block13;
            
                if (packRepository != null) break block14;
                return null;
            }
            packRepository = ConfigComponent3.l.getResourcePackRepository();
        }
        List<String> list = packRepository.getSelectedPacks().stream().map(Pack::getId).toList();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = list;
        String string = this.a(objectArray2);
        
        if (string == null) return null;
    
        if (!MainProfileTaskHelper.c.contains(string)) return null;
        return string;
    }

    public JsonObject a(Object[] objectArray) {
        JsonObject jsonObject;
        block4: {
            long l = (Long)objectArray[0];
            l = d ^ l;
            JsonObject jsonObject2 = new JsonObject();
            Iterator iterator = this.b.entrySet().iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)-2811575398859645268L, (long)l);
            while (iterator.hasNext()) {
                Map.Entry entry = iterator.next();
                
                jsonObject = jsonObject2;
                if (callSite == false) {
                    jsonObject.addProperty((String)entry.getKey(), (String)entry.getValue());
                    continue;
                }
                break block4;
            
            }
            jsonObject = jsonObject2;
        }
        return jsonObject;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        JsonObject jsonObject = (JsonObject)objectArray[1];
        int n2 = (Integer)objectArray[2];
        int n3 = (Integer)objectArray[3];
        long l = ((long)n << 56 | (long)n2 << 32 >>> 8 | (long)n3 << 40 >>> 40) ^ d;
        CallSite callSite = ZkmStringPool.a("r", (long)-1004731249761094567L, (long)l);
        this.b.clear();
        CallSite callSite2 = callSite;
        
        if (jsonObject == null) {
            return;
        }
    
        Iterator iterator = jsonObject.entrySet().iterator();
        while (iterator.hasNext()) {
            JsonElement jsonElement;
            Map.Entry entry = (Map.Entry)iterator.next();
            
            jsonElement = (JsonElement)entry.getValue();
        
            {
                if (!jsonElement.isJsonPrimitive()) continue;
            }
            this.b.put((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsString());
        }
    }

    static {
        d = 121069449749231L;
        g = new HashMap(13);
        a = new ConfigComponent3();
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

