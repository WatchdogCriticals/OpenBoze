/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundEntityEventPacket
 *  net.minecraft.network.protocol.game.ServerboundAttackPacket
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.utils.EntityHelper2;
import dev.boze.client.utils.EntityHelper3;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent138
implements MinecraftAccessor {
    private static final Map a;
    public static HashMap b;
    public static HashMap c;
    private static final long d;
    private static final long e;
    private static final long f;

    public static void a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        a.put(entity, System.currentTimeMillis());
    }

    public static void b(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        a.remove(entity);
    }

    public static Set a(Object[] objectArray) {
        return a.keySet();
    }

    public static boolean a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        return a.containsKey(entity);
    }

    public static Player a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = d ^ l;
        long l2 = 0L;
        Player player = null;
        Iterator iterator = ClientComponent138.a(new Object[0]).iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)3164170199368927205L, (long)l);
        while (iterator.hasNext()) {
            long l3;
            long l4;
            Entity entity = (Entity)iterator.next();
            try {
                if (!(entity instanceof Player)) {
                    continue;
                }
            }
            catch (NullPointerException nullPointerException) {
                throw ZkmStringPool.a("r", (Object)nullPointerException, (long)3137128419899906567L, (long)l);
            }
            try {
                long l5 = (Long)a.get(entity) - l2;
                l4 = l5 == 0L ? 0 : (l5 < 0L ? -1 : 1);
            }
            catch (NullPointerException nullPointerException) {
                throw ZkmStringPool.a("r", (Object)nullPointerException, (long)3137128419899906567L, (long)l);
            }
            try {
                if (l4 <= 0) continue;
                l3 = (Long)a.get(entity);
            }
            catch (NullPointerException nullPointerException) {
                throw ZkmStringPool.a("r", (Object)nullPointerException, (long)3137128419899906567L, (long)l);
            }
            l2 = l3;
            player = (Player)entity;
        }
        return player;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public static void a(PlayerHelper3 playerHelper3) {
        Object object;
        Entity entity;
        long l = d ^ 0x2546D2E89D00L;
        long l2 = l ^ 0x153621EE4EDL;
        ClientComponent138.c(new Object[0]);
        Iterator iterator = ClientComponent138.a(new Object[0]).iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-3409484645209801565L, (long)l);
        while (iterator.hasNext()) {
            block30: {
                LivingEntity livingEntity;
                LivingEntity livingEntity2;
                Entity entity2;
                entity = (Entity)iterator.next();
                try {
                    entity2 = entity;
                }
                catch (NullPointerException nullPointerException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)nullPointerException, (long)-3400456988680298175L, (long)l);
                    }
                    catch (NullPointerException nullPointerException2) {
                        throw ZkmStringPool.a("r", (Object)nullPointerException2, (long)-3400456988680298175L, (long)l);
                    }
                }
                {
                    if (!(entity2 instanceof LivingEntity)) continue;
                }
                object = (LivingEntity)entity;
                try {
                    livingEntity2 = object;
                }
                catch (NullPointerException nullPointerException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)nullPointerException, (long)-3400456988680298175L, (long)l);
                    }
                    catch (NullPointerException nullPointerException3) {
                        try {
                            throw ZkmStringPool.a("r", (Object)nullPointerException3, (long)-3400456988680298175L, (long)l);
                        }
                        catch (NullPointerException nullPointerException4) {
                            try {
                                throw ZkmStringPool.a("r", (Object)nullPointerException4, (long)-3400456988680298175L, (long)l);
                            }
                            catch (NullPointerException nullPointerException5) {
                                throw ZkmStringPool.a("r", (Object)nullPointerException5, (long)-3400456988680298175L, (long)l);
                            }
                        }
                    }
                }
                {
                    if (livingEntity2.getHealth() <= 0.0f) break block30;
                    livingEntity = object;
                }
                if (!livingEntity.isDeadOrDying()) continue;
            }
            Bootstrap.d.post(new EntityHelper2(entity));
            ClientComponent138.b(new Object[]{entity});
        }
        iterator = Minecraft.getInstance().level.players().iterator();
        while (true) {
            block31: {
                boolean bl;
                float f;
                if (!iterator.hasNext()) {
                    return;
                }
                entity = (Player)iterator.next();
                try {
                    float f2 = entity.getHealth() - 0.0f;
                    f = f2 == 0.0f ? 0 : (f2 < 0.0f ? -1 : 1);
                }
                catch (NullPointerException nullPointerException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)nullPointerException, (long)-3400456988680298175L, (long)l);
                    }
                    catch (NullPointerException nullPointerException6) {
                        try {
                            throw ZkmStringPool.a("r", (Object)nullPointerException6, (long)-3400456988680298175L, (long)l);
                        }
                        catch (NullPointerException nullPointerException7) {
                            try {
                                throw ZkmStringPool.a("r", (Object)nullPointerException7, (long)-3400456988680298175L, (long)l);
                            }
                            catch (NullPointerException nullPointerException8) {
                                throw ZkmStringPool.a("r", (Object)nullPointerException8, (long)-3400456988680298175L, (long)l);
                            }
                        }
                    }
                }
                {
                    if (f <= 0) break block31;
                    bl = entity.isDeadOrDying();
                }
                if (!bl) continue;
            }
            if (!b.containsKey(entity.getScoreboardName())) continue;
            object = new EntityHelper3(l2, entity, -((Integer)b.get(entity.getScoreboardName())).intValue());
            Bootstrap.d.post(object);
            b.remove(entity.getScoreboardName());
        }
    }

    public static void c(Object[] objectArray) {
        a.forEach((entity, l) -> {
            long l2 = d ^ 0x70C704081C56L;
            try {
                if (System.currentTimeMillis() - l > TimeUnit.SECONDS.toMillis(f)) {
                    a.remove(entity);
                }
            }
            catch (NullPointerException nullPointerException) {
                throw ZkmStringPool.a("r", (Object)nullPointerException, (long)5879858208601268247L, (long)l2);
            }
        });
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public static void a(ModuleState10 var0) {
        var1_1 = ClientComponent138.d ^ 39192398054432L;
        var3_2 = var1_1 ^ 8454643170765L;
        var5_3 = ZkmStringPool.a("r", (long)-8534579522786253437L, (long)var1_1);
        v0 = Minecraft.getInstance();
        {
            catch (NullPointerException v1) {
                throw ZkmStringPool.a("r", (Object)v1, (long)-8507545430615574431L, (long)var1_1);
            }
        }
        try {
            if (v0.level == null) return;
            v2 = Minecraft.getInstance();
        }
        catch (NullPointerException v3) {
            throw ZkmStringPool.a("r", (Object)v3, (long)-8507545430615574431L, (long)var1_1);
        }
        try {
            if (v2.player == null) {
                return;
            }
        }
        catch (NullPointerException v4) {
            throw ZkmStringPool.a("r", (Object)v4, (long)-8507545430615574431L, (long)var1_1);
        }
        v5 = var0.c;
        {
            catch (NullPointerException v6) {
                throw ZkmStringPool.a("r", (Object)v6, (long)-8507545430615574431L, (long)var1_1);
            }
        }
        try {
            if (v5 instanceof ClientboundEntityEventPacket == false) return;
            v7 = var0.c;
        }
        catch (NullPointerException v8) {
            throw ZkmStringPool.a("r", (Object)v8, (long)-8507545430615574431L, (long)var1_1);
        }
        var6_4 = (ClientboundEntityEventPacket)v7;
        v9 = var6_4;
        {
            catch (NullPointerException v10) {
                throw ZkmStringPool.a("r", (Object)v10, (long)-8507545430615574431L, (long)var1_1);
            }
        }
        try {
            if (ZkmStringPool.a("\u00fd", (Object)v9, (long)-8561922379869455835L, (long)var1_1) != (int)ClientComponent138.e) return;
            v11 = var6_4;
        }
        catch (NullPointerException v12) {
            throw ZkmStringPool.a("r", (Object)v12, (long)-8507545430615574431L, (long)var1_1);
        }
        var7_5 = ZkmStringPool.a("\u00fd", (Object)v11, (Object)Minecraft.getInstance().level, (long)-8645157343325268991L, (long)var1_1);
        try {
            if (var7_5 == null) {
                return;
            }
        }
        catch (NullPointerException v13) {
            throw ZkmStringPool.a("r", (Object)v13, (long)-8507545430615574431L, (long)var1_1);
        }
        v14 = ClientComponent138.b;
        {
            catch (NullPointerException v15) {
                throw ZkmStringPool.a("r", (Object)v15, (long)-8507545430615574431L, (long)var1_1);
            }
        }
        try {
            if (v14 == null) {
                ClientComponent138.b = new HashMap<K, V>();
            }
        }
        catch (NullPointerException v16) {
            throw ZkmStringPool.a("r", (Object)v16, (long)-8507545430615574431L, (long)var1_1);
        }
        v17 = ClientComponent138.b.get(var7_5.getScoreboardName());
        if (v17 != null) ** GOTO lbl76
        ClientComponent138.b.put(var7_5.getScoreboardName(), 1);
        ClientComponent138.c.put(var7_5.getScoreboardName(), var7_5.getId());
        ** GOTO lbl87
        catch (NullPointerException v18) {
            try {
                throw ZkmStringPool.a("r", (Object)v18, (long)-8507545430615574431L, (long)var1_1);
lbl76:
                // 1 sources

                v19 = ClientComponent138.b.get(var7_5.getScoreboardName());
                ** GOTO lbl81
            }
            catch (NullPointerException v20) {
                try {
                    throw ZkmStringPool.a("r", (Object)v20, (long)-8507545430615574431L, (long)var1_1);
lbl81:
                    // 1 sources

                    try {
                        if (v19 != null) {
                            ClientComponent138.b.put(var7_5.getScoreboardName(), (Integer)ClientComponent138.b.get(var7_5.getScoreboardName()) + 1);
                        }
                    }
                    catch (NullPointerException v21) {
                        throw ZkmStringPool.a("r", (Object)v21, (long)-8507545430615574431L, (long)var1_1);
                    }
lbl87:
                    // 2 sources

                    var8_6 = new EntityHelper3(var3_2, (Entity)var7_5, (Integer)ClientComponent138.b.get(var7_5.getScoreboardName()));
                    Bootstrap.d.post(var8_6);
                    return;
                }
                catch (NullPointerException var8_7) {
                    // empty catch block
                }
            }
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public static void a(ModuleState11 moduleState11) {
        Packet packet;
        Packet packet2;
        CallSite callSite;
        long l;
        long l2;
        block18: {
            Minecraft minecraft;
            block17: {
                l2 = d ^ 0x531AB3675EE3L;
                l = l2 ^ 0x316B0095DB80L;
                callSite = ZkmStringPool.a("r", (long)1390598105213255488L, (long)l2);
                minecraft = Minecraft.getInstance();
                if (callSite != null) break block17;
                {
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ZkmStringPool.a("r", (Object)arrayIndexOutOfBoundsException, (long)1381567417112109730L, (long)l2);
                    }
                }
                try {
                    if (minecraft.level == null) return;
                    minecraft = Minecraft.getInstance();
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw ZkmStringPool.a("r", (Object)arrayIndexOutOfBoundsException, (long)1381567417112109730L, (long)l2);
                }
            }
            try {
                if (minecraft.player == null) {
                    return;
                }
            }
            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                throw ZkmStringPool.a("r", (Object)arrayIndexOutOfBoundsException, (long)1381567417112109730L, (long)l2);
            }
            packet2 = moduleState11.c;
            packet = packet2;
            if (callSite != null) break block18;
            {
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw ZkmStringPool.a("r", (Object)arrayIndexOutOfBoundsException, (long)1381567417112109730L, (long)l2);
                }
            }
            try {
                if (!(packet instanceof ServerboundAttackPacket)) return;
                packet = packet2;
            }
            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                throw ZkmStringPool.a("r", (Object)arrayIndexOutOfBoundsException, (long)1381567417112109730L, (long)l2);
            }
        }
        ServerboundAttackPacket serverboundAttackPacket = (ServerboundAttackPacket)packet;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        if (!ClientComponent80.a(objectArray)) return;
        try {
            Packet packet3;
            block19: {
                packet2 = ClientComponent138.l.level.getEntity((int)ZkmStringPool.a("\u00fd", (Object)serverboundAttackPacket, (long)1326838675434882271L, (long)l2));
                packet3 = packet2;
                if (callSite != null) break block19;
                {
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ZkmStringPool.a("r", (Object)arrayIndexOutOfBoundsException, (long)1381567417112109730L, (long)l2);
                    }
                }
                try {
                    if (!(packet3 instanceof LivingEntity)) return;
                    packet3 = packet2;
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw ZkmStringPool.a("r", (Object)arrayIndexOutOfBoundsException, (long)1381567417112109730L, (long)l2);
                }
            }
            ClientComponent138.a(new Object[]{packet3});
            return;
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            // empty catch block
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = 68430430226811L;
        long l = d ^ 0x52EC07B5F449L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l2 = -5508606493516450523L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l3 = 4630008871607737008L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                f = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                a = new ConcurrentHashMap();
                b = new HashMap();
                c = new HashMap();
                return;
            }
            byArray5 = byArray5;
            byArray5[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

