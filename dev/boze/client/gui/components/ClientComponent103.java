/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.client.Minecraft
 */
package dev.boze.client.gui.components;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.PlayerComponent2;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.utils.access.ClientAccessor7;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.Minecraft;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent103
implements ClientAccessor7,
MinecraftAccessor {
    public String a = "";
    public ClientComponent113 b = ClientComponent113.a(new Object[0]);
    public boolean c = true;
    public List d = new ArrayList(1);
    private static final long f = 82561989818346L;
    private static final Map i;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        long l2;
        block19: {
            long l3;
            int n;
            boolean bl2;
            block20: {
                Minecraft minecraft;
                block18: {
                    l2 = (Long)objectArray[0];
                    bl2 = (Boolean)objectArray[1];
                    n = (Integer)objectArray[2];
                    long l4 = l2 = f ^ l2;
                    l3 = l4 ^ 0x4909D7DF76E1L;
                    l = l4 ^ 0x2FEE45A5595FL;
                    callSite = ZkmStringPool.a("r", (long)288849691458149034L, (long)l2);
                    try {
                        minecraft = ClientComponent103.l;
                        if (callSite != false) break block18;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)571425280929387986L, (long)l2);
                        }
                        catch (NumberFormatException numberFormatException2) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)571425280929387986L, (long)l2);
                        }
                    }
                    {
                        if (minecraft.player == null) return false;
                    }
                    minecraft = ClientComponent103.l;
                }
                try {
                    if (minecraft.gui.screen() != null) return false;
                }
                catch (NumberFormatException numberFormatException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)571425280929387986L, (long)l2);
                    }
                    catch (NumberFormatException numberFormatException3) {
                        try {
                            throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)571425280929387986L, (long)l2);
                        }
                        catch (NumberFormatException numberFormatException4) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException4, (long)571425280929387986L, (long)l2);
                        }
                    }
                }
                {
                    bl = this.c;
                    if (callSite != false) break block19;
                    if (bl) break block20;
                    return false;
                }
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = n;
            objectArray2[1] = bl2;
            objectArray2[0] = l3;
            bl = this.b.b(objectArray2);
        }
        try {
            if (callSite != false) return bl;
        }
        catch (NumberFormatException numberFormatException) {
            try {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)571425280929387986L, (long)l2);
            }
            catch (NumberFormatException numberFormatException5) {
                throw ZkmStringPool.a("r", (Object)numberFormatException5, (long)571425280929387986L, (long)l2);
            }
        }
        {
            if (!bl) return false;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        this.a(objectArray3);
        return true;
    }

    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = f ^ l) ^ 0x59CD477B9B65L;
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 32);
        int n3 = (int)(l2 << 48 >>> 48);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = n3;
        objectArray2[2] = n2;
        objectArray2[1] = (int)((char)n);
        objectArray2[0] = 0;
        this.b(objectArray2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        var5_2 = (Integer)var1_1[0];
        var3_3 = (Integer)var1_1[1];
        var4_4 = (Integer)var1_1[2];
        var2_5 = (Integer)var1_1[3];
        v0 = var6_6 = ((long)var3_3 << 48 | (long)var4_4 << 32 >>> 16 | (long)var2_5 << 48 >>> 48) ^ ClientComponent103.f;
        var8_7 = v0 ^ 129349346219251L;
        var10_8 = v0 ^ 114949616562781L;
        var12_9 = v0 ^ 79974551685885L;
        var14_10 = v0 ^ 110857486188531L;
        var16_11 = v0 ^ 69954925019636L;
        var18_12 = v0 ^ 32315128038179L;
        var20_13 = v0 ^ 140400204220479L;
        var26_14 = var5_2;
        var25_15 = ZkmStringPool.a("r", (long)-4163501574367815536L, (long)var6_6);
        while (true) {
            block33: {
                block38: {
                    block37: {
                        block36: {
                            block35: {
                                block32: {
                                    if (var26_14 >= this.d.size()) {
                                        return;
                                    }
                                    var27_19 = (String)this.d.get(var26_14);
                                    v1 = new Object[2];
                                    v1[1] = var27_19;
                                    v1[0] = var8_7;
                                    var28_20 = PlayerComponent2.a(v1);
                                    try {
                                        if (var28_20 != null) break block32;
                                        break block33;
                                    }
                                    catch (Exception v2) {
                                        throw ZkmStringPool.a("r", (Object)v2, (long)-4191608388470728728L, (long)var6_6);
                                    }
                                }
                                v3 = new Object[5];
                                v3[4] = var26_14 + 1;
                                v3[3] = "";
                                v3[2] = var14_10;
                                v3[1] = this.a;
                                v3[0] = var28_20;
                                var29_21 = PlayerComponent2.j(v3);
                                if (var29_21 == null) break block33;
                                {
                                    catch (Exception v4) {
                                        throw ZkmStringPool.a("r", (Object)v4, (long)-4191608388470728728L, (long)var6_6);
                                    }
                                }
                                v5 = var29_21;
                                try {
                                    if (!v5.isBlank()) break block35;
                                    break block33;
                                    catch (Exception v6) {
                                        throw ZkmStringPool.a("r", (Object)v6, (long)-4191608388470728728L, (long)var6_6);
                                    }
                                }
                                catch (Exception v7) {
                                    throw ZkmStringPool.a("r", (Object)v7, (long)-4191608388470728728L, (long)var6_6);
                                }
                            }
                            var30_22 = ZkmStringPool.a("r", (Object)new Object[0], (long)-4294019247314532257L, (long)var6_6);
                            try {
                                if (var29_21.startsWith((String)var30_22)) {
                                }
                                ** GOTO lbl98
                            }
                            catch (Exception v8) {
                                throw ZkmStringPool.a("r", (Object)v8, (long)-4191608388470728728L, (long)var6_6);
                            }
                            var31_23 = var29_21.substring(var30_22.length());
                            try {
                                v9 = new Object[2];
                                v9[1] = var31_23;
                                v9[0] = var10_8;
                                if (!ClientComponent103.b(v9)) break block36;
                            }
                            catch (Exception v10) {
                                throw ZkmStringPool.a("r", (Object)v10, (long)-4191608388470728728L, (long)var6_6);
                            }
                            v11 = new Object[3];
                            v11[2] = var26_14 + 1;
                            v11[1] = var18_12;
                            v11[0] = var31_23;
                            var32_24 = this.a(v11);
                            try {
                                if (var32_24 != null) {
                                    v12 = new Object[3];
                                    v12[2] = (int)var32_24;
                                    v12[1] = var26_14 + 1;
                                    v12[0] = this;
                                    ZkmStringPool.a("r", (Object)new Object[0], (long)-4045322080469731564L, (long)var6_6).a(v12);
                                    return;
                                }
                                break block33;
                            }
                            catch (Exception v13) {
                                throw ZkmStringPool.a("r", (Object)v13, (long)-4191608388470728728L, (long)var6_6);
                            }
                        }
                        try {
                            ZkmStringPool.a("r", (Object)new Object[0], (long)-4305410311390052666L, (long)var6_6).b(new Object[]{var31_23});
                        }
                        catch (Exception var32_25) {
                            // empty catch block
                        }
                        try {
                            break block33;
lbl98:
                            // 1 sources

                            v14 = var29_21;
                            ** GOTO lbl103
                        }
                        catch (Exception v15) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v15, (long)-4191608388470728728L, (long)var6_6);
lbl103:
                                // 1 sources

                                v16 = new Object[2];
                                v16[1] = v14;
                                v16[0] = var16_11;
                                v17 = ChatImpl.a(v16);
                            }
                            catch (Exception v18) {
                                throw ZkmStringPool.a("r", (Object)v18, (long)-4191608388470728728L, (long)var6_6);
                            }
                        }
                        try {
                            if (v17) ** GOTO lbl150
                            v19 = "Macro";
                            v20 = "Skipped line %d of '%s' - too long (%d chars, max %d)";
                            v21 = new Object[4];
                            v21[0] = var26_14 + 1;
                            v21[1] = this.a;
                            v21[2] = var29_21.length();
                            v22 = v21;
                            v23 = v21;
                            v24 = 3;
                            v25 = var29_21.startsWith("/");
                            ** GOTO lbl128
                        }
                        catch (Exception v26) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v26, (long)-4191608388470728728L, (long)var6_6);
lbl128:
                                // 1 sources

                                if (!v25) break block37;
                            }
                            catch (Exception v27) {
                                throw ZkmStringPool.a("r", (Object)v27, (long)-4191608388470728728L, (long)var6_6);
                            }
                        }
                        v28 = 32500;
                        break block38;
                    }
                    v28 = 256;
                }
                v22[v24] = v28;
                var22_16 = v23;
                var23_17 = v20;
                var24_18 = v19;
                try {
                    v29 = new Object[4];
                    v29[3] = var22_16;
                    v29[2] = var23_17;
                    v29[1] = var24_18;
                    v29[0] = var20_13;
                    ChatImpl.g(v29);
                    break block33;
lbl150:
                    // 1 sources

                    v30 = var29_21;
                }
                catch (Exception v31) {
                    throw ZkmStringPool.a("r", (Object)v31, (long)-4191608388470728728L, (long)var6_6);
                }
                v32 = new Object[2];
                v32[1] = var12_9;
                v32[0] = v30;
                ChatImpl.b(v32);
            }
            ++var26_14;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean b(Object[] objectArray) {
        int n;
        int n2;
        CallSite callSite;
        long l;
        block30: {
            String string;
            block31: {
                block28: {
                    block29: {
                        block26: {
                            block27: {
                                l = (Long)objectArray[0];
                                string = (String)objectArray[1];
                                l = f ^ l;
                                callSite = ZkmStringPool.a("r", (long)256536943466781991L, (long)l);
                                try {
                                    n2 = string.length();
                                    if (callSite != false) break block26;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)27947377071182431L, (long)l);
                                    }
                                    catch (NumberFormatException numberFormatException2) {
                                        throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)27947377071182431L, (long)l);
                                    }
                                }
                                {
                                    if (n2 >= 5) break block27;
                                    return false;
                                }
                            }
                            n2 = string.regionMatches(true, 0, "delay", 0, 5) ? 1 : 0;
                        }
                        try {
                            if (callSite != false) break block28;
                        }
                        catch (NumberFormatException numberFormatException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)27947377071182431L, (long)l);
                            }
                            catch (NumberFormatException numberFormatException3) {
                                throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)27947377071182431L, (long)l);
                            }
                        }
                        {
                            if (n2 != 0) break block29;
                            return false;
                        }
                    }
                    n2 = string.length();
                }
                try {
                    if (callSite != false) break block30;
                }
                catch (NumberFormatException numberFormatException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)27947377071182431L, (long)l);
                    }
                    catch (NumberFormatException numberFormatException4) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException4, (long)27947377071182431L, (long)l);
                    }
                }
                {
                    if (n2 != 5) break block31;
                    return true;
                }
            }
            n2 = string.charAt(5);
        }
        int n3 = n2;
        try {
            n = n3;
            if (callSite != false) return n != 0;
        }
        catch (NumberFormatException numberFormatException) {
            try {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)27947377071182431L, (long)l);
            }
            catch (NumberFormatException numberFormatException5) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException5, (long)27947377071182431L, (long)l);
                }
                catch (NumberFormatException numberFormatException6) {
                    try {
                        throw ZkmStringPool.a("r", (Object)numberFormatException6, (long)27947377071182431L, (long)l);
                    }
                    catch (NumberFormatException numberFormatException7) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException7, (long)27947377071182431L, (long)l);
                    }
                }
            }
        }
        {
            if (n == 32) return 1 != 0;
            if (n3 != 9) return 0 != 0;
        }
        return 1 != 0;
    }

    /*
     * Unable to fully structure code
     */
    private Integer a(Object[] var1_1) {
        block14: {
            block12: {
                block13: {
                    var5_2 = (String)var1_1[0];
                    var2_3 = (Long)var1_1[1];
                    var4_4 = (Integer)var1_1[2];
                    var6_5 = (var2_3 = ClientComponent103.f ^ var2_3) ^ 45923902553334L;
                    var8_6 = ZkmStringPool.a("r", (long)-5527312767777177726L, (long)var2_3);
                    v0 = var5_2;
                    if (var8_6 == false) break block12;
                    {
                        catch (NumberFormatException v1) {
                            throw ZkmStringPool.a("r", (Object)v1, (long)-5684321089718656223L, (long)var2_3);
                        }
                    }
                    try {
                        if (v0.length() <= 5) break block13;
                        v0 = var5_2.substring(5).trim();
                        break block12;
                    }
                    catch (NumberFormatException v2) {
                        throw ZkmStringPool.a("r", (Object)v2, (long)-5684321089718656223L, (long)var2_3);
                    }
                }
                v0 = "";
            }
            var9_7 = v0;
            var10_8 = ZkmStringPool.a("r", (Object)new Object[0], (long)-5719076420973888362L, (long)var2_3);
            v3 = var9_7.isEmpty();
            if (var8_6 == false) ** GOTO lbl46
            {
                catch (NumberFormatException v4) {
                    throw ZkmStringPool.a("r", (Object)v4, (long)-5684321089718656223L, (long)var2_3);
                }
            }
            try {
                if (v3 == 0) break block14;
                v5 = new Object[4];
                v5[3] = new Object[]{var4_4, this.a, var10_8};
                v5[2] = "Line %d of '%s' - %sdelay requires a tick count.";
                v5[1] = "Macro";
                v5[0] = var6_5;
                ChatImpl.g(v5);
                return null;
            }
            catch (NumberFormatException v6) {
                throw ZkmStringPool.a("r", (Object)v6, (long)-5684321089718656223L, (long)var2_3);
            }
        }
        try {
            block15: {
                block16: {
                    v3 = Integer.parseInt(var9_7);
lbl46:
                    // 2 sources

                    var11_9 = v3;
                    try {
                        v7 = var11_9;
                        if (var8_6 == false) break block15;
                        if (v7 >= 0) break block16;
                    }
                    catch (NumberFormatException v8) {
                        throw ZkmStringPool.a("r", (Object)v8, (long)-5684321089718656223L, (long)var2_3);
                    }
                    v9 = new Object[4];
                    v9[3] = new Object[]{var4_4, this.a, var10_8};
                    v9[2] = "Line %d of '%s' - %sdelay ticks must be >= 0.";
                    v9[1] = "Macro";
                    v9[0] = var6_5;
                    ChatImpl.g(v9);
                    return null;
                }
                v7 = var11_9;
            }
            return v7;
        }
        catch (NumberFormatException var11_10) {
            v10 = new Object[4];
            v10[3] = new Object[]{var4_4, this.a, var10_8, var9_7};
            v10[2] = "Line %d of '%s' - invalid %sdelay tick count '%s'.";
            v10[1] = "Macro";
            v10[0] = var6_5;
            ChatImpl.g(v10);
            return null;
        }
    }

    public String a() {
        return this.a;
    }

    @Override
    public JsonObject a(Object[] objectArray) {
        JsonObject jsonObject;
        block4: {
            long l = (Long)objectArray[0];
            long l2 = l ^ 0L;
            jsonObject = new JsonObject();
            CallSite callSite = ZkmStringPool.a("r", (long)5226735161049547840L, (long)l);
            jsonObject.addProperty("name", this.a);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            jsonObject.add("bind", (JsonElement)this.b.a(objectArray2));
            jsonObject.addProperty("active", Boolean.valueOf(this.c));
            JsonArray jsonArray = new JsonArray();
            Iterator iterator = this.d.iterator();
            CallSite callSite2 = callSite;
            while (iterator.hasNext()) {
                String string = (String)iterator.next();
                try {
                    jsonArray.add(string);
                    if (callSite2 != false) {
                        continue;
                    }
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)5395067886890981603L, (long)l);
                }
            }
            jsonObject.add("commands", (JsonElement)jsonArray);
        }
        return jsonObject;
    }

    /*
     * WARNING - void declaration
     */
    public ClientComponent103 a(Object[] objectArray) {
        ClientComponent103 clientComponent103;
        long l;
        block7: {
            JsonObject jsonObject = (JsonObject)objectArray[0];
            l = (Long)objectArray[1];
            long l2 = (l = f ^ l) ^ 0x76C94A427008L;
            CallSite callSite = ZkmStringPool.a("r", (long)6852058316413616575L, (long)l);
            this.a = jsonObject.get("name").getAsString().replace(" ", "");
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = jsonObject.get("bind").getAsJsonObject();
            objectArray2[0] = l2;
            this.b = this.b.d(objectArray2);
            this.c = jsonObject.get("active").getAsBoolean();
            this.d.clear();
            Iterator iterator = jsonObject.get("commands").getAsJsonArray().iterator();
            CallSite callSite2 = callSite;
            while (iterator.hasNext()) {
                JsonElement jsonElement = (JsonElement)iterator.next();
                try {
                    clientComponent103 = this;
                    if (callSite2 == false) {
                        clientComponent103.d.add(jsonElement.getAsString());
                        continue;
                    }
                    break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)6700029943716843207L, (long)l);
                }
            }
            clientComponent103 = this;
        }
        try {
            if (ZkmStringPool.a("r", (long)6893629784895685667L, (long)l) != false) {
                void var7_7;
                ZkmStringPool.a("r", (int)(++var7_7), (long)6743221870893838175L, (long)l);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)6700029943716843207L, (long)l);
        }
        return clientComponent103;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        Object object2;
        block15: {
            block16: {
                Object object3;
                CallSite callSite;
                long l;
                block13: {
                    block14: {
                        l = f ^ 0x569E9276C55L;
                        callSite = ZkmStringPool.a("r", (long)6825886167030370931L, (long)l);
                        try {
                            object3 = this;
                            if (callSite == false) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)6695829046464286416L, (long)l);
                            }
                            catch (NumberFormatException numberFormatException2) {
                                throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)6695829046464286416L, (long)l);
                            }
                        }
                        {
                            if (object3 != object) break block14;
                            return true;
                        }
                    }
                    object3 = object;
                }
                try {
                    if (object3 == null) return false;
                }
                catch (NumberFormatException numberFormatException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)6695829046464286416L, (long)l);
                    }
                    catch (NumberFormatException numberFormatException3) {
                        try {
                            throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)6695829046464286416L, (long)l);
                        }
                        catch (NumberFormatException numberFormatException4) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException4, (long)6695829046464286416L, (long)l);
                        }
                    }
                }
                {
                    object2 = this.getClass();
                    if (callSite == false) break block15;
                    if (object2 == object.getClass()) break block16;
                    return false;
                }
            }
            object2 = object;
        }
        ClientComponent103 clientComponent103 = (ClientComponent103)object2;
        return Objects.equals(this.a, clientComponent103.a);
    }

    public int hashCode() {
        return Objects.hash(this.a);
    }

    static {
        long l = f ^ 0x56CA22BA3FD5L;
        i = new HashMap(13);
        ZkmStringPool.a("r", (int)90, (long)1009927293052583112L, (long)l);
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

