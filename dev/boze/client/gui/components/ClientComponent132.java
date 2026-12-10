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
import dev.boze.client.enums.UncheckedCheckingMode;
import dev.boze.client.gui.components.ClientComponent133;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.access.ClientAccessor7;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent132
implements ClientAccessor7,
MinecraftAccessor {
    public final List a = new ArrayList();
    private static final long b = 79381881729492L;
    private static final Map e = new HashMap(13);
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        ClientComponent133 clientComponent133;
        block12: {
            boolean bl;
            CallSite callSite;
            long l;
            block10: {
                block11: {
                    l = (Long)objectArray[0];
                    clientComponent133 = (ClientComponent133)objectArray[1];
                    l = b ^ l;
                    callSite = ZkmStringPool.a("r", (long)-6789275413393233855L, (long)l);
                    
                    bl = this.a.contains(clientComponent133);
                    if (callSite == false) break block10;
                
                    {
                        if (!bl) break block11;
                        return false;
                    }
                }
                bl = this.a.isEmpty();
            }
            
            if (callSite == false) return bl;
        
            {
                if (!bl) break block12;
            }
            clientComponent133.c = true;
        }
        this.a.add(clientComponent133);
        return true;
    }

    public void a(Object[] objectArray) {
        ClientComponent133 clientComponent133 = (ClientComponent133)objectArray[0];
        this.a.remove(clientComponent133);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent133 a(Object[] objectArray) {
        ClientComponent133 clientComponent133;
        ClientComponent133 clientComponent1332;
        long l = (Long)objectArray[0];
        l = b ^ l;
        Iterator iterator = this.a.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-8960119796209046214L, (long)l);
        while (true) {
            if (!iterator.hasNext()) return null;
            clientComponent1332 = (ClientComponent133)iterator.next();
            
            clientComponent133 = clientComponent1332;
            if (callSite != false) return clientComponent133;
            continue;
        
            {
                if (!clientComponent133.c) continue;
            }
            break;
        }
        clientComponent133 = clientComponent1332;
        return clientComponent133;
    }

    public void b(Object[] objectArray) {
        block4: {
            ClientComponent133 clientComponent133 = (ClientComponent133)objectArray[0];
            long l = (Long)objectArray[1];
            boolean bl = (Boolean)objectArray[2];
            l = b ^ l;
            Iterator iterator = this.a.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)7841597402449175892L, (long)l);
            while (iterator.hasNext()) {
                ClientComponent133 clientComponent1332 = (ClientComponent133)iterator.next();
                
                clientComponent1332.c = false;
                if (callSite != false) {
                    continue;
                }
                break block4;
            
            }
            clientComponent133.c = bl;
        }
    }

    public int a(Object[] objectArray) {
        return this.a.size();
    }

    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = b ^ l) ^ 0x748DE3FE7E9AL;
        Iterator iterator = this.a.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-5319422925593821269L, (long)l);
        while (iterator.hasNext()) {
            ClientComponent133 clientComponent133 = (ClientComponent133)iterator.next();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = clientComponent133;
            this.d(objectArray2);
            if (callSite != false) continue;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void d(Object[] objectArray) {
        ClientComponent133 clientComponent133;
        block5: {
            ClientComponent133 clientComponent1332;
            block6: {
                clientComponent1332 = (ClientComponent133)objectArray[0];
                long l = (Long)objectArray[1];
                l = b ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8747012709554057445L, (long)l);
                
                clientComponent133 = clientComponent1332;
                if (callSite == false) break block5;
            
                if (clientComponent133.f != UncheckedCheckingMode.CHECKING) break block6;
                return;
            }
            clientComponent133 = clientComponent1332;
        }
        ClientComponent133 clientComponent1333 = clientComponent133;
        BozeTaskHelper.b(new Object[]{() -> {
            long l = b ^ 0x67CD6B1CC198L;
            long l2 = l ^ 0x2373E598003AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)f;
            objectArray[0] = l2;
            clientComponent1333.a(objectArray);
        }});
    }

    @Override
    public JsonObject a(Object[] objectArray) {
        JsonObject jsonObject;
        block4: {
            long l = (Long)objectArray[0];
            long l2 = l ^ 0L;
            jsonObject = new JsonObject();
            JsonArray jsonArray = new JsonArray();
            Iterator iterator = this.a.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)5279032469468790980L, (long)l);
            while (iterator.hasNext()) {
                ClientComponent133 clientComponent133 = (ClientComponent133)iterator.next();
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                jsonArray.add((JsonElement)clientComponent133.a(objectArray2));
                if (callSite != false) {
                    continue;
                }
                break block4;
            
            }
            jsonObject.add("proxies", (JsonElement)jsonArray);
        }
        return jsonObject;
    }

    /*
     * Loose catch block
     */
    public ClientComponent132 a(Object[] objectArray) {
        long l;
        JsonObject jsonObject;
        block12: {
            long l2;
            block11: {
                l2 = (Long)objectArray[0];
                jsonObject = (JsonObject)objectArray[1];
                l = (l2 = b ^ l2) ^ 0x74886E9074F3L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2667531341192104858L, (long)l2);
                JsonObject jsonObject2 = jsonObject;
                {
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-2784970901087801252L, (long)l2);
                    }
                }
                try {
                    if (jsonObject2 != null) break block11;
                    return this;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-2784970901087801252L, (long)l2);
                }
            }
            this.a.clear();
            String string = "proxies";
            {
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-2784970901087801252L, (long)l2);
                }
            }
            try {
                if (jsonObject.has(string)) break block12;
                return this;
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)-2784970901087801252L, (long)l2);
            }
        }
        for (JsonElement jsonElement : jsonObject.get("proxies").getAsJsonArray()) {
            try {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = jsonElement.getAsJsonObject();
                objectArray2[0] = l;
                this.a.add(new ClientComponent133().a(objectArray2));
            }
            catch (Exception exception) {}
        }
        return this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = b ^ 0x3854B9B9FCE4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -2859169230661004728L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

