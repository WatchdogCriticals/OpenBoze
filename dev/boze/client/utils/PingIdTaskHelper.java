/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 */
package dev.boze.client.utils;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.client.IRC;
import dev.boze.client.utils.IRCCryptoHelper;
import dev.boze.client.utils.MutesTaskHelper;
import dev.boze.client.utils.state.StringState19;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class PingIdTaskHelper {
    public static final PingIdTaskHelper a;
    private final Map b = new ConcurrentHashMap();
    private static final long c;
    private static final Map f;

    private PingIdTaskHelper() {
    }

    public Collection a(Object[] objectArray) {
        return this.b.values();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = c ^ l;
        ArrayList<String> arrayList = new ArrayList<String>();
        Iterator iterator = this.b.values().iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-7209600548198759695L, (long)l);
        while (iterator.hasNext()) {
            boolean bl;
            String string;
            String string2;
            StringState19 stringState19 = (StringState19)iterator.next();
            try {
                string2 = "entity";
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-7240641633186109431L, (long)l);
                }
                catch (NumberFormatException numberFormatException2) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)-7240641633186109431L, (long)l);
                }
            }
            {
                if (!string2.equals(stringState19.b)) continue;
            }
            try {
                try {
                    if (stringState19.j == null) continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-7240641633186109431L, (long)l);
                }
                string = stringState19.j;
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-7240641633186109431L, (long)l);
            }
            try {
                bl = string.isEmpty();
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-7240641633186109431L, (long)l);
                }
                catch (NumberFormatException numberFormatException3) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)-7240641633186109431L, (long)l);
                }
            }
            {
                if (bl) continue;
            }
            arrayList.add(stringState19.j);
        }
        return arrayList;
    }

    public void a(Object[] objectArray) {
        this.b.clear();
    }

    public void b(Object[] objectArray) {
        long l;
        String string;
        String string2;
        String string3;
        double d;
        double d2;
        double d3;
        String string4;
        String string5;
        String string6;
        String string7;
        StringState19 stringState19;
        StringState19 stringState192;
        long l2 = (Long)objectArray[0];
        JsonObject jsonObject = (JsonObject)objectArray[1];
        long l3 = l2 = c ^ l2;
        long l4 = l3 ^ 0x48D2ED2D295EL;
        long l5 = l3 ^ 0x62428120D75FL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = "pingId";
        objectArray2[1] = l5;
        objectArray2[0] = jsonObject;
        String string8 = PingIdTaskHelper.c(objectArray2);
        try {
            if (string8 == null) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3019521000109644394L, (long)l2);
        }
        try {
            StringState19 stringState193;
            stringState192 = stringState193;
            stringState19 = stringState193;
            string7 = string8;
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = "kind";
            objectArray3[1] = l5;
            objectArray3[0] = jsonObject;
            string6 = PingIdTaskHelper.c(objectArray3);
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = "from";
            objectArray4[1] = l5;
            objectArray4[0] = jsonObject;
            string5 = PingIdTaskHelper.c(objectArray4);
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = "dim";
            objectArray5[1] = l5;
            objectArray5[0] = jsonObject;
            string4 = PingIdTaskHelper.c(objectArray5);
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = l4;
            objectArray6[1] = "x";
            objectArray6[0] = jsonObject;
            d3 = PingIdTaskHelper.a(objectArray6);
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = l4;
            objectArray7[1] = "y";
            objectArray7[0] = jsonObject;
            d2 = PingIdTaskHelper.a(objectArray7);
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = l4;
            objectArray8[1] = "z";
            objectArray8[0] = jsonObject;
            d = PingIdTaskHelper.a(objectArray8);
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = "entityUuid";
            objectArray9[1] = l5;
            objectArray9[0] = jsonObject;
            string3 = PingIdTaskHelper.c(objectArray9);
            Object[] objectArray10 = new Object[3];
            objectArray10[2] = "entityType";
            objectArray10[1] = l5;
            objectArray10[0] = jsonObject;
            string2 = PingIdTaskHelper.c(objectArray10);
            Object[] objectArray11 = new Object[3];
            objectArray11[2] = "label";
            objectArray11[1] = l5;
            objectArray11[0] = jsonObject;
            string = PingIdTaskHelper.c(objectArray11);
            l = jsonObject.has("expiresAt") ? jsonObject.get("expiresAt").getAsLong() : 0L;
        }
        catch (NumberFormatException numberFormatException) {
            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3019521000109644394L, (long)l2);
        }
        stringState192(string7, string6, string5, string4, d3, d2, d, string3, string2, string, l);
        StringState19 stringState194 = stringState19;
        this.b.put(string8, stringState194);
    }

    public void c(Object[] objectArray) {
        long l;
        JsonObject jsonObject;
        block2: {
            StringState19 stringState19;
            StringState19 stringState192;
            long l2;
            block3: {
                long l3 = (Long)objectArray[0];
                jsonObject = (JsonObject)objectArray[1];
                long l4 = l3 = c ^ l3;
                l = l4 ^ 0x2A22AEDA08D1L;
                l2 = l4 ^ 0xB2C2D7F6D0L;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = "pingId";
                objectArray2[1] = l2;
                objectArray2[0] = jsonObject;
                stringState192 = (StringState19)this.b.get(PingIdTaskHelper.c(objectArray2));
                CallSite callSite = ZkmStringPool.a("r", (long)584997473534497053L, (long)l3);
                try {
                    stringState19 = stringState192;
                    if (callSite == null) break block2;
                    if (stringState19 != null) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)605765665154481125L, (long)l3);
                }
                return;
            }
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = "dim";
            objectArray3[1] = l2;
            objectArray3[0] = jsonObject;
            stringState192.d = PingIdTaskHelper.c(objectArray3);
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l;
            objectArray4[1] = "x";
            objectArray4[0] = jsonObject;
            stringState192.e = PingIdTaskHelper.a(objectArray4);
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l;
            objectArray5[1] = "y";
            objectArray5[0] = jsonObject;
            stringState192.f = PingIdTaskHelper.a(objectArray5);
            stringState19 = stringState192;
        }
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l;
        objectArray6[1] = "z";
        objectArray6[0] = jsonObject;
        stringState19.g = PingIdTaskHelper.a(objectArray6);
    }

    public void d(Object[] objectArray) {
        String string = (String)objectArray[0];
        this.b.remove(string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] var1_1) {
        block24: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2 = PingIdTaskHelper.c ^ var2_2;
            var4_3 = v0 ^ 98899594644874L;
            var6_4 = v0 ^ 83676141749916L;
            var8_5 = ZkmStringPool.a("r", (long)4728535412838635676L, (long)var2_2);
            try {
                if (this.b.isEmpty()) {
                    return;
                }
            }
            catch (NumberFormatException v1) {
                throw ZkmStringPool.a("r", (Object)v1, (long)4749443092647866980L, (long)var2_2);
            }
            var9_6 = Minecraft.getInstance();
            var10_7 = System.currentTimeMillis();
            try {
                var15_8 = var10_7;
                this.b.values().removeIf((Predicate<StringState19>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$tick$0(long dev.boze.client.utils.state.StringState19 ), (Ldev/boze/client/utils/state/StringState19;)Z)((long)var15_8));
                v2 = var9_6;
            }
            catch (NumberFormatException v3) {
                try {
                    throw ZkmStringPool.a("r", (Object)v3, (long)4749443092647866980L, (long)var2_2);
                }
                catch (NumberFormatException v4) {
                    throw ZkmStringPool.a("r", (Object)v4, (long)4749443092647866980L, (long)var2_2);
                }
            }
            {
                if (v2.level == null) ** GOTO lbl30
            }
            try {
                if (var9_6.player != null) break block24;
lbl30:
                // 2 sources

                return;
            }
            catch (NumberFormatException v5) {
                throw ZkmStringPool.a("r", (Object)v5, (long)4749443092647866980L, (long)var2_2);
            }
        }
        var12_9 = this.b.values().iterator();
        while (true) {
            if (!var12_9.hasNext()) {
                return;
            }
            var13_10 = (StringState19)var12_9.next();
            try {
                if (!"entity".equals(var13_10.b)) continue;
            }
            catch (NumberFormatException v6) {
                throw ZkmStringPool.a("r", (Object)v6, (long)4749443092647866980L, (long)var2_2);
            }
            if (var13_10.h == null) continue;
            try {
                if (var10_7 - var13_10.l < 5000L) {
                    continue;
                }
            }
            catch (NumberFormatException v7) {
                throw ZkmStringPool.a("r", (Object)v7, (long)4749443092647866980L, (long)var2_2);
            }
            v8 = new Object[2];
            v8[1] = var6_4;
            v8[0] = var13_10.h;
            var14_11 = PingIdTaskHelper.b(v8);
            try {
                if (var14_11 == null) continue;
            }
            catch (NumberFormatException v9) {
                throw ZkmStringPool.a("r", (Object)v9, (long)4749443092647866980L, (long)var2_2);
            }
            try {
                if (!var14_11.isAlive()) {
                    continue;
                }
            }
            catch (NumberFormatException v10) {
                throw ZkmStringPool.a("r", (Object)v10, (long)4749443092647866980L, (long)var2_2);
            }
            var13_10.l = var10_7;
            v11 = new Object[6];
            v11[5] = var14_11.getZ();
            v11[4] = var14_11.getY();
            v11[3] = var14_11.getX();
            v11[2] = PingIdTaskHelper.b(new Object[0]);
            v11[1] = var13_10.a;
            v11[0] = var4_3;
            IRCCryptoHelper.a.i(v11);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void f(Object[] var1_1) {
        block36: {
            block35: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = PingIdTaskHelper.c ^ var2_2;
                var4_3 = v0 ^ 122140619797863L;
                var6_4 = v0 ^ 7621717896686L;
                var8_5 = v0 ^ 112082013334052L;
                var10_6 = v0 ^ 17573355890345L;
                var12_7 = v0 ^ 53470465960308L;
                v1 = v0 ^ 82138690602247L;
                var14_8 = v1 >>> 8;
                var16_9 = (int)(v1 << 56 >>> 56);
                var17_10 = v0 ^ 121589527640716L;
                var20_11 = Minecraft.getInstance();
                var19_12 = ZkmStringPool.a("r", (long)8342108207746853574L, (long)var2_2);
                try {
                    v2 = var20_11;
                }
                catch (NumberFormatException v3) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v3, (long)8337103561866362942L, (long)var2_2);
                    }
                    catch (NumberFormatException v4) {
                        throw ZkmStringPool.a("r", (Object)v4, (long)8337103561866362942L, (long)var2_2);
                    }
                }
                {
                    if (v2.player == null) return;
                }
                try {
                    if (var20_11.level == null) {
                        return;
                    }
                }
                catch (NumberFormatException v5) {
                    throw ZkmStringPool.a("r", (Object)v5, (long)8337103561866362942L, (long)var2_2);
                }
                try {
                    v6 = new Object[1];
                    v6[0] = var4_3;
                    if (!this.c(v6)) {
                        return;
                    }
                }
                catch (NumberFormatException v7) {
                    throw ZkmStringPool.a("r", (Object)v7, (long)8337103561866362942L, (long)var2_2);
                }
                var21_13 = var20_11.hitResult;
                try {
                    if (var21_13 instanceof EntityHitResult) {
                    }
                    ** GOTO lbl-1000
                }
                catch (NumberFormatException v8) {
                    throw ZkmStringPool.a("r", (Object)v8, (long)8337103561866362942L, (long)var2_2);
                }
                var22_14 = (EntityHitResult)var21_13;
                var24_15 = var22_14.getEntity();
                v9 = new Object[2];
                v9[1] = var24_15.getUUID().toString();
                v9[0] = var8_5;
                var25_17 = this.b(v9);
                try {
                    try {
                        if (var25_17 != null) {
                        }
                        ** GOTO lbl73
                    }
                    catch (NumberFormatException v10) {
                        throw ZkmStringPool.a("r", (Object)v10, (long)8337103561866362942L, (long)var2_2);
                    }
                    v11 = new Object[2];
                    v11[1] = var10_6;
                    v11[0] = var25_17.a;
                    IRCCryptoHelper.a.j(v11);
                }
                catch (NumberFormatException v12) {
                    throw ZkmStringPool.a("r", (Object)v12, (long)8337103561866362942L, (long)var2_2);
                }
                try {
                    break block35;
lbl73:
                    // 1 sources

                    v13 = new Object[2];
                    v13[1] = var24_15;
                    v13[0] = var12_7;
                    this.g(v13);
                }
                catch (NumberFormatException v14) {
                    throw ZkmStringPool.a("r", (Object)v14, (long)8337103561866362942L, (long)var2_2);
                }
            }
            try {
                return;
            }
            catch (NumberFormatException v15) {
                try {
                    throw ZkmStringPool.a("r", (Object)v15, (long)8337103561866362942L, (long)var2_2);
                }
                catch (NumberFormatException v16) {
                    throw ZkmStringPool.a("r", (Object)v16, (long)8337103561866362942L, (long)var2_2);
                }
            }
lbl-1000:
            // 1 sources

            {
                v17 = var21_13 instanceof BlockHitResult;
            }
            if (!v17) ** GOTO lbl132
            var23_19 = (BlockHitResult)var21_13;
            var24_16 = var23_19.getBlockPos();
            v18 = new Object[5];
            v18[4] = (int)((byte)var16_9);
            v18[3] = var24_16.getZ();
            v18[2] = var24_16.getY();
            v18[1] = var24_16.getX();
            v18[0] = var14_8;
            var25_18 = this.c(v18);
            try {
                try {
                    if (var25_18 != null) {
                    }
                    ** GOTO lbl119
                }
                catch (NumberFormatException v19) {
                    throw ZkmStringPool.a("r", (Object)v19, (long)8337103561866362942L, (long)var2_2);
                }
                v20 = new Object[2];
                v20[1] = var10_6;
                v20[0] = var25_18.a;
                IRCCryptoHelper.a.j(v20);
            }
            catch (NumberFormatException v21) {
                throw ZkmStringPool.a("r", (Object)v21, (long)8337103561866362942L, (long)var2_2);
            }
            try {
                break block36;
lbl119:
                // 1 sources

                v22 = new Object[4];
                v22[3] = var17_10;
                v22[2] = var24_16.getZ();
                v22[1] = var24_16.getY();
                v22[0] = var24_16.getX();
                this.h(v22);
            }
            catch (NumberFormatException v23) {
                throw ZkmStringPool.a("r", (Object)v23, (long)8337103561866362942L, (long)var2_2);
            }
        }
        try {
            return;
lbl132:
            // 1 sources

            v24 = new Object[2];
            v24[1] = var6_4;
            v24[0] = "Look at a block or entity to ping it.";
            ZkmStringPool.a("\u00fd", (Object)IRC.x, (Object)v24, (long)8226479794487068947L, (long)var2_2);
            return;
        }
        catch (NumberFormatException v25) {
            throw ZkmStringPool.a("r", (Object)v25, (long)8337103561866362942L, (long)var2_2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block57: {
            block56: {
                block55: {
                    block54: {
                        var4_2 = (String)var1_1[0];
                        var2_3 = (Long)var1_1[1];
                        v0 = var2_3 = PingIdTaskHelper.c ^ var2_3;
                        var5_4 = v0 ^ 47777547140965L;
                        var7_5 = v0 ^ 51716813205994L;
                        var9_6 = v0 ^ 71612649318530L;
                        var11_7 = v0 ^ 37083606829751L;
                        var13_8 = v0 ^ 128383415083894L;
                        var15_9 = v0 ^ 47243623313550L;
                        var17_10 = ZkmStringPool.a("r", (long)-5059975233693818684L, (long)var2_3);
                        try {
                            v1 = new Object[1];
                            v1[0] = var5_4;
                            v2 = this.c(v1);
                        }
                        catch (NumberFormatException v3) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v3, (long)-5066246225049122244L, (long)var2_3);
                            }
                            catch (NumberFormatException v4) {
                                throw ZkmStringPool.a("r", (Object)v4, (long)-5066246225049122244L, (long)var2_3);
                            }
                        }
                        {
                            if (v2) break block54;
                            return true;
                        }
                    }
                    try {
                        v5 = var4_2.trim().isEmpty();
                    }
                    catch (NumberFormatException v6) {
                        throw ZkmStringPool.a("r", (Object)v6, (long)-5066246225049122244L, (long)var2_3);
                    }
                    try {
                        v7 = v5 != false ? new String[]{} : var4_2.trim().split("\\s+");
                    }
                    catch (NumberFormatException v8) {
                        throw ZkmStringPool.a("r", (Object)v8, (long)-5066246225049122244L, (long)var2_3);
                    }
                    var18_11 = v7;
                    try {
                        v9 = var18_11.length;
                    }
                    catch (NumberFormatException v10) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v10, (long)-5066246225049122244L, (long)var2_3);
                        }
                        catch (NumberFormatException v11) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v11, (long)-5066246225049122244L, (long)var2_3);
                            }
                            catch (NumberFormatException v12) {
                                throw ZkmStringPool.a("r", (Object)v12, (long)-5066246225049122244L, (long)var2_3);
                            }
                        }
                    }
                    {
                        if (v9 != 0) break block55;
                    }
                    v13 = new Object[1];
                    v13[0] = var11_7;
                    this.f(v13);
                    return true;
                }
                try {
                    try {
                        if (!var18_11[0].equalsIgnoreCase("block")) ** GOTO lbl108
                    }
                    catch (NumberFormatException v14) {
                        throw ZkmStringPool.a("r", (Object)v14, (long)-5066246225049122244L, (long)var2_3);
                    }
                }
                catch (NumberFormatException v15) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v15, (long)-5066246225049122244L, (long)var2_3);
                    }
                    catch (NumberFormatException v16) {
                        throw ZkmStringPool.a("r", (Object)v16, (long)-5066246225049122244L, (long)var2_3);
                    }
                }
                {
                    if (var18_11.length < 4) ** GOTO lbl108
                }
                var19_12 = PingIdTaskHelper.a(new Object[]{var18_11[1]});
                var20_14 = PingIdTaskHelper.a(new Object[]{var18_11[2]});
                var21_15 = PingIdTaskHelper.a(new Object[]{var18_11[3]});
                try {
                    try {
                        if (var19_12 == null) ** GOTO lbl84
                    }
                    catch (NumberFormatException v17) {
                        throw ZkmStringPool.a("r", (Object)v17, (long)-5066246225049122244L, (long)var2_3);
                    }
                }
                catch (NumberFormatException v18) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v18, (long)-5066246225049122244L, (long)var2_3);
                    }
                    catch (NumberFormatException v19) {
                        throw ZkmStringPool.a("r", (Object)v19, (long)-5066246225049122244L, (long)var2_3);
                    }
                }
                {
                    if (var20_14 == null) ** GOTO lbl84
                }
                try {
                    if (var21_15 != null) ** GOTO lbl95
lbl84:
                    // 3 sources

                    v20 = new Object[2];
                    v20[1] = var9_6;
                    v20[0] = "Usage: " + PingIdTaskHelper.a(new Object[]{"ping block <x> <y> <z>"});
                    ZkmStringPool.a("\u00fd", (Object)IRC.x, (Object)v20, (long)-5035787822925533159L, (long)var2_3);
                }
                catch (NumberFormatException v21) {
                    throw ZkmStringPool.a("r", (Object)v21, (long)-5066246225049122244L, (long)var2_3);
                }
                try {
                    break block56;
lbl95:
                    // 1 sources

                    v22 = new Object[4];
                    v22[3] = var15_9;
                    v22[2] = (int)var21_15;
                    v22[1] = (int)var20_14;
                    v22[0] = (int)var19_12;
                    this.h(v22);
                }
                catch (NumberFormatException v23) {
                    throw ZkmStringPool.a("r", (Object)v23, (long)-5066246225049122244L, (long)var2_3);
                }
            }
            try {
                return true;
lbl108:
                // 2 sources

                v24 = var18_11[0].equalsIgnoreCase("entity");
            }
            catch (NumberFormatException v25) {
                throw ZkmStringPool.a("r", (Object)v25, (long)-5066246225049122244L, (long)var2_3);
            }
            try {
                try {
                    if (!v24) break block57;
                }
                catch (NumberFormatException v26) {
                    throw ZkmStringPool.a("r", (Object)v26, (long)-5066246225049122244L, (long)var2_3);
                }
            }
            catch (NumberFormatException v27) {
                try {
                    throw ZkmStringPool.a("r", (Object)v27, (long)-5066246225049122244L, (long)var2_3);
                }
                catch (NumberFormatException v28) {
                    throw ZkmStringPool.a("r", (Object)v28, (long)-5066246225049122244L, (long)var2_3);
                }
            }
            {
                v29 = var18_11.length;
            }
            try {
                if (v29 < 2) break block57;
                v30 = var18_11;
            }
            catch (NumberFormatException v31) {
                throw ZkmStringPool.a("r", (Object)v31, (long)-5066246225049122244L, (long)var2_3);
            }
            v32 = new Object[2];
            v32[1] = var7_5;
            v32[0] = v30[1];
            var19_13 = PingIdTaskHelper.a(v32);
            try {
                try {
                    if (var19_13 == null) {
                    }
                    ** GOTO lbl152
                }
                catch (NumberFormatException v33) {
                    throw ZkmStringPool.a("r", (Object)v33, (long)-5066246225049122244L, (long)var2_3);
                }
                v34 = new Object[2];
                v34[1] = var9_6;
                v34[0] = "No nearby entity named '" + var18_11[1] + "'.";
                ZkmStringPool.a("\u00fd", (Object)IRC.x, (Object)v34, (long)-5035787822925533159L, (long)var2_3);
            }
            catch (NumberFormatException v35) {
                throw ZkmStringPool.a("r", (Object)v35, (long)-5066246225049122244L, (long)var2_3);
            }
            try {
                return true;
lbl152:
                // 1 sources

                v36 = new Object[2];
                v36[1] = var19_13;
                v36[0] = var13_8;
                this.g(v36);
                return true;
            }
            catch (NumberFormatException v37) {
                throw ZkmStringPool.a("r", (Object)v37, (long)-5066246225049122244L, (long)var2_3);
            }
        }
        var22_16 = PingIdTaskHelper.a(new Object[]{"ping entity <name>"});
        var23_17 = PingIdTaskHelper.a(new Object[]{"ping block <x> <y> <z>"});
        var24_18 = PingIdTaskHelper.a(new Object[]{"ping"});
        v38 = new Object[2];
        v38[1] = var9_6;
        v38[0] = "Usage: " + var24_18 + ", " + var23_17 + ", or " + var22_16;
        ZkmStringPool.a("\u00fd", (Object)IRC.x, (Object)v38, (long)-5035787822925533159L, (long)var2_3);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        StringState19 stringState19;
        long l;
        long l2;
        long l3;
        block41: {
            String[] stringArray;
            int n;
            String[] stringArray2;
            long l4;
            long l5;
            block40: {
                int n2;
                long l6;
                block39: {
                    String[] stringArray3;
                    boolean bl;
                    long l7;
                    String string;
                    block38: {
                        boolean bl2;
                        l3 = (Long)objectArray[0];
                        string = (String)objectArray[1];
                        long l8 = l3 = c ^ l3;
                        l7 = l8 ^ 0x6AB45A9DDBBDL;
                        long l9 = l8 ^ 0x429CA0F93021L;
                        l5 = l8 ^ 0x46E1F1073EAEL;
                        l2 = l8 ^ 0x2B642571E8A8L;
                        l4 = l8 ^ 0x487A942F6F62L;
                        l = l8 ^ 0x2271291AE3EFL;
                        long l10 = l8 ^ 0x673ED3C18041L;
                        l6 = l10 >>> 8;
                        n2 = (int)(l10 << 56 >>> 56);
                        CallSite callSite = ZkmStringPool.a("r", (long)3928039090618331008L, (long)l3);
                        try {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l9;
                            bl2 = this.c(objectArray2);
                        }
                        catch (NumberFormatException numberFormatException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3960205648696182136L, (long)l3);
                            }
                            catch (NumberFormatException numberFormatException2) {
                                throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)3960205648696182136L, (long)l3);
                            }
                        }
                        {
                            if (bl2) break block38;
                            return true;
                        }
                    }
                    try {
                        bl = string.trim().isEmpty();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3960205648696182136L, (long)l3);
                    }
                    try {
                        stringArray3 = bl ? new String[]{} : string.trim().split("\\s+");
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3960205648696182136L, (long)l3);
                    }
                    stringArray2 = stringArray3;
                    stringState19 = null;
                    try {
                        if (stringArray2.length != 0) break block39;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3960205648696182136L, (long)l3);
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l7;
                    stringState19 = this.a(objectArray3);
                    break block41;
                }
                try {
                    try {
                        if (!stringArray2[0].equalsIgnoreCase("block")) break block40;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3960205648696182136L, (long)l3);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3960205648696182136L, (long)l3);
                    }
                    catch (NumberFormatException numberFormatException3) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)3960205648696182136L, (long)l3);
                    }
                }
                {
                    if (stringArray2.length < 4) break block40;
                }
                Integer n3 = PingIdTaskHelper.a(new Object[]{stringArray2[1]});
                Integer n4 = PingIdTaskHelper.a(new Object[]{stringArray2[2]});
                Integer n5 = PingIdTaskHelper.a(new Object[]{stringArray2[3]});
                try {
                    if (n3 == null) break block41;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3960205648696182136L, (long)l3);
                }
                try {
                    if (n4 == null) break block41;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3960205648696182136L, (long)l3);
                }
                if (n5 != null) {
                    Object[] objectArray4 = new Object[5];
                    objectArray4[4] = (int)((byte)n2);
                    objectArray4[3] = (int)n5;
                    objectArray4[2] = (int)n4;
                    objectArray4[1] = (int)n3;
                    objectArray4[0] = l6;
                    stringState19 = this.c(objectArray4);
                }
                break block41;
            }
            try {
                try {
                    if (!stringArray2[0].equalsIgnoreCase("entity")) break block41;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3960205648696182136L, (long)l3);
                }
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3960205648696182136L, (long)l3);
                }
                catch (NumberFormatException numberFormatException4) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException4, (long)3960205648696182136L, (long)l3);
                }
            }
            {
                n = stringArray2.length;
            }
            try {
                if (n < 2) break block41;
                stringArray = stringArray2;
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3960205648696182136L, (long)l3);
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l5;
            objectArray5[0] = stringArray[1];
            Entity entity = PingIdTaskHelper.a(objectArray5);
            if (entity != null) {
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = entity.getUUID().toString();
                objectArray6[0] = l4;
                stringState19 = this.b(objectArray6);
            }
        }
        try {
            if (stringState19 == null) {
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = l2;
                objectArray7[0] = "No matching ping to remove.";
                ZkmStringPool.a("\u00fd", (Object)IRC.x, (Object)objectArray7, (long)3993705796787293269L, (long)l3);
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            try {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3960205648696182136L, (long)l3);
            }
            catch (NumberFormatException numberFormatException5) {
                throw ZkmStringPool.a("r", (Object)numberFormatException5, (long)3960205648696182136L, (long)l3);
            }
        }
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = l;
        objectArray8[0] = stringState19.a;
        IRCCryptoHelper.a.j(objectArray8);
        return true;
    }

    private void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Entity entity = (Entity)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x318E993FEBE2L;
        Object[] objectArray2 = new Object[9];
        objectArray2[8] = ZkmStringPool.a("\u00fd", (Object)entity.getName(), (long)-2732050007033585886L, (long)l);
        objectArray2[7] = entity.getType().builtInRegistryHolder().key().identifier().toString();
        objectArray2[6] = l2;
        objectArray2[5] = entity.getUUID().toString();
        objectArray2[4] = entity.getZ();
        objectArray2[3] = entity.getY();
        objectArray2[2] = entity.getX();
        objectArray2[1] = PingIdTaskHelper.b(new Object[0]);
        objectArray2[0] = "entity";
        IRCCryptoHelper.a.h(objectArray2);
    }

    private void h(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        long l2 = (l = c ^ l) ^ 0x6FBACD84B81AL;
        Object[] objectArray2 = new Object[9];
        objectArray2[8] = null;
        objectArray2[7] = null;
        objectArray2[6] = l2;
        objectArray2[5] = null;
        objectArray2[4] = (double)n3 + 0.5;
        objectArray2[3] = (double)n2 + 0.5;
        objectArray2[2] = (double)n + 0.5;
        objectArray2[1] = PingIdTaskHelper.b(new Object[0]);
        objectArray2[0] = "block";
        IRCCryptoHelper.a.h(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        long l2;
        block10: {
            block11: {
                l2 = (Long)objectArray[0];
                long l3 = l2 = c ^ l2;
                long l4 = l3 ^ 0xF8DB9F11752L;
                l = l3 ^ 0xC20B146583CL;
                callSite = ZkmStringPool.a("r", (long)-8784528387628540140L, (long)l2);
                try {
                    bl = IRCCryptoHelper.a.b(new Object[0]);
                    if (callSite == null) break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-8763620824721672724L, (long)l2);
                    }
                    catch (NumberFormatException numberFormatException2) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)-8763620824721672724L, (long)l2);
                    }
                }
                {
                    if (bl) break block11;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = "Not connected to IRC.";
                ZkmStringPool.a("\u00fd", (Object)IRC.x, (Object)objectArray2, (long)-8805373949304238135L, (long)l2);
                return false;
            }
            bl = MutesTaskHelper.a.a(new Object[0]);
        }
        try {
            if (callSite == null) return bl;
        }
        catch (NumberFormatException numberFormatException) {
            try {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-8763620824721672724L, (long)l2);
            }
            catch (NumberFormatException numberFormatException3) {
                throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)-8763620824721672724L, (long)l2);
            }
        }
        {
            if (bl) return true;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = "You are not in a party.";
        ZkmStringPool.a("\u00fd", (Object)IRC.x, (Object)objectArray3, (long)-8649065194831774527L, (long)l2);
        return false;
    }

    private StringState19 a(Object[] objectArray) {
        boolean bl;
        HitResult hitResult;
        int n;
        long l;
        block5: {
            long l2;
            block6: {
                l2 = (Long)objectArray[0];
                long l3 = l2 = c ^ l2;
                long l4 = l3 ^ 0x4716FA7C346AL;
                long l5 = l3 ^ 0x6852BD92DB49L;
                l = l5 >>> 8;
                n = (int)(l5 << 56 >>> 56);
                hitResult = Minecraft.getInstance().hitResult;
                CallSite callSite = ZkmStringPool.a("r", (long)7893470742614127752L, (long)l2);
                try {
                    bl = hitResult instanceof EntityHitResult;
                    if (callSite == null) break block5;
                    if (!bl) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)7925619984592232048L, (long)l2);
                }
                EntityHitResult entityHitResult = (EntityHitResult)hitResult;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = entityHitResult.getEntity().getUUID().toString();
                objectArray2[0] = l4;
                return this.b(objectArray2);
            }
            try {
                bl = hitResult instanceof BlockHitResult;
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)7925619984592232048L, (long)l2);
            }
        }
        if (bl) {
            BlockHitResult blockHitResult = (BlockHitResult)hitResult;
            BlockPos blockPos = blockHitResult.getBlockPos();
            Object[] objectArray3 = new Object[5];
            objectArray3[4] = (int)((byte)n);
            objectArray3[3] = blockPos.getZ();
            objectArray3[2] = blockPos.getY();
            objectArray3[1] = blockPos.getX();
            objectArray3[0] = l;
            return this.c(objectArray3);
        }
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private StringState19 b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = c ^ l;
        Iterator iterator = this.b.values().iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-2786568049740316585L, (long)l);
        while (iterator.hasNext()) {
            block10: {
                boolean bl;
                StringState19 stringState19;
                block9: {
                    stringState19 = (StringState19)iterator.next();
                    try {
                        bl = "entity".equals(stringState19.b);
                        if (callSite == null) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-2800579619593786705L, (long)l);
                        }
                        catch (NumberFormatException numberFormatException2) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)-2800579619593786705L, (long)l);
                        }
                    }
                    {
                        if (!bl) break block10;
                    }
                    bl = string.equals(stringState19.h);
                }
                try {
                    if (bl) {
                        return stringState19;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-2800579619593786705L, (long)l);
                }
            }
            if (callSite != null) continue;
        }
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private StringState19 c(Object[] objectArray) {
        StringState19 stringState19;
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        int n3 = (Integer)objectArray[3];
        int n4 = (Integer)objectArray[4];
        long l2 = (l << 8 | (long)n4 << 56 >>> 56) ^ c;
        Iterator iterator = this.b.values().iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)3924658768266686324L, (long)l2);
        while (true) {
            double d;
            boolean bl;
            if (!iterator.hasNext()) {
                return null;
            }
            stringState19 = (StringState19)iterator.next();
            try {
                bl = "block".equals(stringState19.b);
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3891524494460126604L, (long)l2);
                }
                catch (NumberFormatException numberFormatException2) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)3891524494460126604L, (long)l2);
                }
            }
            {
                if (!bl) continue;
            }
            try {
                try {
                    double d2 = Math.floor(stringState19.e) - (double)n;
                    if ((d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1)) != false) continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3891524494460126604L, (long)l2);
                }
                double d3 = Math.floor(stringState19.f) - (double)n2;
                d = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3891524494460126604L, (long)l2);
            }
            try {
                try {
                    if (d != false) continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3891524494460126604L, (long)l2);
                }
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3891524494460126604L, (long)l2);
                }
                catch (NumberFormatException numberFormatException3) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)3891524494460126604L, (long)l2);
                }
            }
            {
                double d4 = Math.floor(stringState19.g) - (double)n3;
                if ((d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1)) == false) break;
            }
        }
        return stringState19;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Entity a(Object[] objectArray) {
        Entity entity;
        Minecraft minecraft;
        long l;
        String string;
        block11: {
            ClientLevel clientLevel;
            string = (String)objectArray[0];
            l = (Long)objectArray[1];
            l = c ^ l;
            minecraft = Minecraft.getInstance();
            CallSite callSite = ZkmStringPool.a("r", (long)-8604107829425548901L, (long)l);
            try {
                clientLevel = minecraft.level;
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-8579822143213028509L, (long)l);
                }
                catch (NumberFormatException numberFormatException2) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)-8579822143213028509L, (long)l);
                }
            }
            {
                if (clientLevel != null) break block11;
                return null;
            }
        }
        Iterator iterator = minecraft.level.entitiesForRendering().iterator();
        while (true) {
            Entity entity2;
            if (!iterator.hasNext()) return null;
            entity = (Entity)iterator.next();
            try {
                entity2 = entity;
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-8579822143213028509L, (long)l);
                }
                catch (NumberFormatException numberFormatException3) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)-8579822143213028509L, (long)l);
                }
            }
            {
                if (!((String)((Object)ZkmStringPool.a("\u00fd", (Object)entity2.getName(), (long)-8608185159827157570L, (long)l))).equalsIgnoreCase(string)) continue;
            }
            break;
        }
        return entity;
    }

    private static Integer a(Object[] objectArray) {
        String string = (String)objectArray[0];
        try {
            return Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private static String a(Object[] objectArray) {
        String string = (String)objectArray[0];
        return IRC.x.y.b(new Object[0]) + "/" + string;
    }

    /*
     * Unable to fully structure code
     */
    private static Entity b(Object[] var0) {
        var1_1 = (String)var0[0];
        var2_2 = (Long)var0[1];
        var2_2 = PingIdTaskHelper.c ^ var2_2;
        var4_3 = ZkmStringPool.a("r", (long)5167326581158321845L, (long)var2_2);
        var5_4 = UUID.fromString(var1_1);
        ** for (var7_7 : Minecraft.getInstance().level.entitiesForRendering())
lbl-1000:
        // 1 sources

        {
            if (var4_3 == null) break;
            {
                catch (IllegalArgumentException v0) {
                    throw ZkmStringPool.a("r", (Object)v0, (long)5170203385886897229L, (long)var2_2);
                }
            }
            v1 = var7_7;
            try {
                try {
                    block11: {
                        if (!v1.getUUID().equals(var5_4)) continue;
                        break block11;
                        catch (IllegalArgumentException v2) {
                            throw ZkmStringPool.a("r", (Object)v2, (long)5170203385886897229L, (long)var2_2);
                        }
                    }
                    v3 = var7_7;
                }
                catch (IllegalArgumentException v4) {
                    throw ZkmStringPool.a("r", (Object)v4, (long)5170203385886897229L, (long)var2_2);
                }
                return v3;
            }
            catch (IllegalArgumentException var5_5) {
                // empty catch block
                break;
            }
        }
lbl32:
        // 3 sources

        return null;
    }

    private static String b(Object[] objectArray) {
        return Minecraft.getInstance().level.dimension().identifier().toString();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String c(Object[] objectArray) {
        JsonElement jsonElement;
        boolean bl;
        String string;
        long l;
        JsonObject jsonObject;
        block10: {
            jsonObject = (JsonObject)objectArray[0];
            l = (Long)objectArray[1];
            string = (String)objectArray[2];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)9113932631151421304L, (long)l);
            try {
                bl = jsonObject.has(string);
                if (callSite == null) break block10;
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)9083049903221919104L, (long)l);
                }
                catch (NumberFormatException numberFormatException2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)9083049903221919104L, (long)l);
                    }
                    catch (NumberFormatException numberFormatException3) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)9083049903221919104L, (long)l);
                    }
                }
            }
            {
                if (!bl) return null;
                bl = jsonObject.get(string).isJsonPrimitive();
            }
        }
        try {
            if (!bl) return null;
            jsonElement = jsonObject.get(string);
        }
        catch (NumberFormatException numberFormatException) {
            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)9083049903221919104L, (long)l);
        }
        String string2 = jsonElement.getAsString();
        return string2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static double a(Object[] objectArray) {
        JsonElement jsonElement;
        boolean bl;
        long l;
        String string;
        JsonObject jsonObject;
        block10: {
            jsonObject = (JsonObject)objectArray[0];
            string = (String)objectArray[1];
            l = (Long)objectArray[2];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-9189001437209503367L, (long)l);
            try {
                bl = jsonObject.has(string);
                if (callSite == null) break block10;
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-9219902720603999359L, (long)l);
                }
                catch (NumberFormatException numberFormatException2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)-9219902720603999359L, (long)l);
                    }
                    catch (NumberFormatException numberFormatException3) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)-9219902720603999359L, (long)l);
                    }
                }
            }
            {
                if (!bl) return 0.0;
                bl = jsonObject.get(string).isJsonPrimitive();
            }
        }
        try {
            if (!bl) return 0.0;
            jsonElement = jsonObject.get(string);
        }
        catch (NumberFormatException numberFormatException) {
            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-9219902720603999359L, (long)l);
        }
        double d = jsonElement.getAsDouble();
        return d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$tick$0(long l, StringState19 stringState19) {
        long l2;
        block8: {
            CallSite callSite;
            long l3;
            block7: {
                l3 = c ^ 0x3B92A0B35643L;
                callSite = ZkmStringPool.a("r", (long)-3295219294521029818L, (long)l3);
                try {
                    long l4 = stringState19.k - 0L;
                    l2 = l4 == 0L ? 0 : (l4 < 0L ? -1 : 1);
                    if (callSite == null) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-3300207028565122626L, (long)l3);
                    }
                    catch (NumberFormatException numberFormatException2) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)-3300207028565122626L, (long)l3);
                    }
                }
                {
                    if (l2 <= 0) break block8;
                }
                long l5 = l / 1000L - stringState19.k;
                l2 = l5 == 0L ? 0 : (l5 < 0L ? -1 : 1);
            }
            try {
                if (callSite == null) return (boolean)l2;
                if (l2 <= 0) break block8;
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-3300207028565122626L, (long)l3);
            }
            l2 = 1;
            return (boolean)l2;
        }
        l2 = 0;
        return (boolean)l2;
    }

    static {
        c = 111979273289909L;
        f = new HashMap(13);
        a = new PingIdTaskHelper();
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

