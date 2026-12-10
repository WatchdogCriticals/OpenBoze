/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.util.UndashedUuid
 */
package dev.boze.client.gui.components;

import com.google.gson.JsonObject;
import com.mojang.util.UndashedUuid;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.TextComponent8;
import dev.boze.client.utils.TexturesUuidHelper;
import dev.boze.client.utils.access.ClientAccessor7;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent83
implements ClientAccessor7,
MinecraftAccessor {
    public String a = "";
    public String b = "";
    private TextComponent8 c;
    private static final long d = 123009717162260L;
    private static final Map g = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public TextComponent8 a(Object[] objectArray) {
        TextComponent8 textComponent8;
        block5: {
            long l = (Long)objectArray[0];
            l = d ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)1255827772123279801L, (long)l);
            
            textComponent8 = this.c;
            if (callSite != false) return textComponent8;
        
            {
                if (textComponent8 == null) break block5;
            }
            textComponent8 = this.c;
            return textComponent8;
        }
        textComponent8 = TexturesUuidHelper.a;
        return textComponent8;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        block12: {
            block11: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (var2_2 = ClientComponent83.d ^ var2_2) ^ 40393800131494L;
                var6_4 = ZkmStringPool.a("r", (long)-2047288797390666942L, (long)var2_2);
                
                v0 = this.b;
                if (var6_4 != false) break block11;
            
                {
                    if (v0 == null) ** GOTO lbl23
                    v0 = this.b;
                }
            }
            
            if (!v0.isBlank()) break block12;
lbl23:
            // 2 sources

            return;
        
        }
        v5 = new Object[2];
        v5[1] = var4_3;
        v5[0] = UndashedUuid.fromStringLenient((String)this.b);
        this.c = TexturesUuidHelper.a(v5);
    }

    @Override
    public JsonObject a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("username", this.a);
        jsonObject.addProperty("uuid", this.b);
        return jsonObject;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent83 a(Object[] objectArray) {
        long l;
        JsonObject jsonObject;
        block8: {
            long l2 = (Long)objectArray[0];
            jsonObject = (JsonObject)objectArray[1];
            l = (l2 = d ^ l2) ^ 0x67A1A68B955FL;
            CallSite callSite = ZkmStringPool.a("r", (long)-6350750650865694967L, (long)l2);
            
            if (callSite != false) return this;
        
            {
                if (jsonObject.has("username") && jsonObject.has("uuid")) break block8;
            }
            this.a = "INVALID";
            this.b = UUID.randomUUID().toString();
            return this;
        }
        this.a = jsonObject.get("username").getAsString();
        this.b = jsonObject.get("uuid").getAsString();
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        this.a(objectArray2);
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

