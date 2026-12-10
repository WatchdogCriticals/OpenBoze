/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package dev.boze.client.gui.components;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.gui.components.ClientComponent103;
import dev.boze.client.utils.access.ClientAccessor7;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.IntState6;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.ModuleState;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class MacroComponent1
implements ClientAccessor7,
MinecraftAccessor {
    public List a = new ArrayList();
    private final List b = new ArrayList();
    private static final long c = 138128764169943L;
    private static final Map f = new HashMap(13);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(KeyRepeatState keyRepeatState) {
        CallSite callSite;
        long l;
        long l2;
        block9: {
            l2 = c ^ 0x5E6863BB9632L;
            l = l2 ^ 0x67E84B314FB2L;
            callSite = ZkmStringPool.a("r", (long)9070257320880845097L, (long)l2);
            
            if (keyRepeatState.g == PressRepeatMode.Release) return;
        
            if (MacroComponent1.l.gui.screen() == null) break block9;
            return;
        }
        for (ClientComponent103 clientComponent103 : this.a) {
            
            Object[] objectArray = new Object[3];
            objectArray[2] = keyRepeatState.d;
            objectArray[1] = true;
            objectArray[0] = l;
            if (clientComponent103.a(objectArray)) {
                return;
            }
        
            if (callSite != false) continue;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(ModuleState moduleState) {
        CallSite callSite;
        long l;
        block6: {
            long l2 = c ^ 0x20169482D913L;
            l = l2 ^ 0x1996BC080093L;
            callSite = ZkmStringPool.a("r", (long)3709666211953585619L, (long)l2);
            
            if (moduleState.f == PressRepeatMode.Release) return;
        
            if (MacroComponent1.l.gui.screen() == null) break block6;
            return;
        }
        for (ClientComponent103 clientComponent103 : this.a) {
            Object[] objectArray = new Object[3];
            objectArray[2] = moduleState.d;
            objectArray[1] = false;
            objectArray[0] = l;
            clientComponent103.a(objectArray);
            if (callSite == false) continue;
        }
    }

    @EventHandler
    private void a(SingletonHolder5 singletonHolder5) {
        ArrayList<Object> arrayList;
        int n;
        int n2;
        int n3;
        long l;
        block20: {
            l = c ^ 0x51CACF70C320L;
            long l2 = l ^ 0x1E69E524D89AL;
            n3 = (int)(l2 >>> 48);
            n2 = (int)(l2 << 16 >>> 32);
            n = (int)(l2 << 48 >>> 48);
            CallSite callSite = ZkmStringPool.a("r", (long)2950430981803631675L, (long)l);
            
            if (this.b.isEmpty()) {
                return;
            }
        
            arrayList = null;
            Iterator iterator = this.b.iterator();
            while (iterator.hasNext()) {
                IntState6 intState6;
                block19: {
                    intState6 = (IntState6)iterator.next();
                    
                    
                    if (--intState6.c > 0) continue;
                
                    iterator.remove();
                
                    
                    if (arrayList != null) break block19;
                
                    arrayList = new ArrayList<Object>();
                }
                arrayList.add(intState6);
            }
            
            if (arrayList != null) break block20;
        
            return;
        }
        for (IntState6 intState6 : arrayList) {
            
            if (MacroComponent1.l.player == null) {
                continue;
            }
        
            
            if (!intState6.a.c) {
                continue;
            }
        
            if (!this.a.contains(intState6.a)) continue;
            Object[] objectArray = new Object[4];
            objectArray[3] = n;
            objectArray[2] = n2;
            objectArray[1] = (int)((char)n3);
            objectArray[0] = intState6.b;
            intState6.a.b(objectArray);
        }
    }

    public void a(Object[] objectArray) {
        ClientComponent103 clientComponent103 = (ClientComponent103)objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        this.b.add(new IntState6(clientComponent103, n, Math.max(1, n2)));
    }

    @Override
    public JsonObject a(Object[] objectArray) {
        JsonObject jsonObject;
        block4: {
            long l = (Long)objectArray[0];
            long l2 = l ^ 0L;
            jsonObject = new JsonObject();
            JsonArray jsonArray = new JsonArray();
            CallSite callSite = ZkmStringPool.a("r", (long)5226735161049547840L, (long)l);
            for (ClientComponent103 clientComponent103 : this.a) {
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                jsonArray.add((JsonElement)clientComponent103.a(objectArray2));
                if (callSite != false) {
                    continue;
                }
                break block4;
            
            }
            jsonObject.add("macros", (JsonElement)jsonArray);
        }
        return jsonObject;
    }

    /*
     * Loose catch block
     */
    public MacroComponent1 a(Object[] objectArray) {
        long l;
        JsonObject jsonObject;
        block7: {
            jsonObject = (JsonObject)objectArray[0];
            long l2 = (Long)objectArray[1];
            l = (l2 = c ^ l2) ^ 0x7B9557199894L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1021385311477449446L, (long)l2);
            JsonObject jsonObject2 = jsonObject;
            {
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-874919115740570405L, (long)l2);
                }
            }
            try {
                if (jsonObject2 != null) break block7;
                return this;
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)-874919115740570405L, (long)l2);
            }
        }
        JsonArray jsonArray = jsonObject.get("macros").getAsJsonArray();
        for (JsonElement jsonElement : jsonArray) {
            ClientComponent103 clientComponent103 = new ClientComponent103();
            try {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l;
                objectArray2[0] = jsonElement.getAsJsonObject();
                clientComponent103.a(objectArray2);
                this.a.add(clientComponent103);
            }
            catch (Exception exception) {}
        }
        return this;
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

