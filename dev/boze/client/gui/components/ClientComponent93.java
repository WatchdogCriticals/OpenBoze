/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.loader.api.FabricLoader
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.ContainerInput
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ClientComponent93
implements MinecraftAccessor {
    private static final boolean a;
    private static Method b;
    private static Method c;
    private static Method d;
    private static Object e;
    private static Object f;
    private static boolean g;
    private static Method h;
    private static Object i;
    private static Method j;
    private static Object k;
    private static Method m;
    private static boolean n;
    private static int[] o;
    private static final long p;
    private static final Map s;

    public static boolean a() {
        return a;
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(Object[] objectArray) {
        CallSite callSite;
        long l;
        block18: {
            l = (Long)objectArray[0];
            l = p ^ l;
            callSite = ZkmStringPool.a("r", (long)6957552732717909377L, (long)l);
            if (!a) return;
            {
                catch (ClassNotFoundException classNotFoundException) {
                    throw ZkmStringPool.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
                }
            }
            try {
                if (ClientComponent93.l.player != null) break block18;
                return;
            }
            catch (ClassNotFoundException classNotFoundException) {
                throw ZkmStringPool.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
            }
        }
        try {
            Object object;
            GenericDeclaration genericDeclaration;
            block21: {
                block22: {
                    block20: {
                        boolean bl;
                        block19: {
                            try {
                                bl = g;
                                if (callSite == null) break block19;
                                if (bl) break block20;
                            }
                            catch (ClassNotFoundException classNotFoundException) {
                                throw ZkmStringPool.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
                            }
                            bl = true;
                        }
                        g = bl;
                        try {
                            genericDeclaration = Class.forName("com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator");
                            h = ((Class)genericDeclaration).getMethod("getTargetVersion", new Class[0]);
                        }
                        catch (ClassNotFoundException | NoSuchMethodException reflectiveOperationException) {
                            Class<?> clazz = Class.forName("com.viaversion.viafabricplus.ViaFabricPlus");
                            i = clazz.getMethod("api", new Class[0]).invoke(null, new Object[0]);
                            h = Class.forName("com.viaversion.viafabricplus.api.ViaFabricPlusAPI").getMethod("targetVersion", new Class[0]);
                        }
                        genericDeclaration = Class.forName("com.viaversion.viaversion.api.protocol.version.ProtocolVersion");
                        j = ((Class)genericDeclaration).getMethod("olderThanOrEqualTo", new Class[]{genericDeclaration});
                        k = ((Class)genericDeclaration).getField("v1_21").get(null);
                        m = LocalPlayer.class.getDeclaredMethod("viaFabricPlus$sendSneakingPacket", new Class[0]);
                        m.setAccessible(true);
                    }
                    try {
                        object = m;
                        if (callSite == null) break block21;
                        if (object != null) break block22;
                        return;
                    }
                    catch (ClassNotFoundException classNotFoundException) {
                        throw ZkmStringPool.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
                    }
                }
                object = h.invoke(i, new Object[0]);
            }
            genericDeclaration = object;
            Object object2 = (Boolean)j.invoke((Object)genericDeclaration, k);
            if (callSite == null) return;
            {
                catch (ClassNotFoundException classNotFoundException) {
                    throw ZkmStringPool.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
                }
            }
            try {
                if (!((Boolean)object2).booleanValue()) return;
                object2 = m.invoke((Object)ClientComponent93.l.player, new Object[0]);
                return;
            }
            catch (ClassNotFoundException classNotFoundException) {
                throw ZkmStringPool.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
            }
        }
        catch (LinkageError | ReflectiveOperationException | RuntimeException throwable) {
            boolean bl;
            block23: {
                try {
                    bl = n;
                    if (callSite == null) break block23;
                    if (bl) return;
                }
                catch (ClassNotFoundException classNotFoundException) {
                    throw ZkmStringPool.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
                }
                bl = true;
            }
            n = bl;
            Bootstrap.a.warn("Could not synchronize ViaFabricPlus legacy crouching", throwable);
        }
    }

    /*
     * Loose catch block
     */
    public static boolean b(Object[] objectArray) {
        long l;
        block17: {
            boolean bl;
            block14: {
                block15: {
                    l = (Long)objectArray[0];
                    l = p ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5784172117080552779L, (long)l);
                    bl = a;
                    if (callSite == null) break block14;
                    {
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-5848925804411106642L, (long)l);
                        }
                    }
                    if (!bl) break block15;
                    try {
                        block19: {
                            break block19;
                            catch (Exception exception) {
                                throw ZkmStringPool.a("r", (Object)exception, (long)-5848925804411106642L, (long)l);
                            }
                        }
                        if (b == null) break block15;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5848925804411106642L, (long)l);
                    }
                    try {
                        if (c == null) break block15;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5848925804411106642L, (long)l);
                    }
                    try {
                        if (e != null) break block17;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5848925804411106642L, (long)l);
                    }
                }
                bl = false;
            }
            return bl;
        }
        try {
            Object object;
            block18: {
                object = b.invoke(null, new Object[0]);
                try {
                    if (object != null) break block18;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-5848925804411106642L, (long)l);
                }
                return false;
            }
            return (Boolean)c.invoke(object, e);
        }
        catch (Exception exception) {
            return false;
        }
    }

    /*
     * Loose catch block
     */
    public static boolean c(Object[] objectArray) {
        long l;
        block17: {
            boolean bl;
            block14: {
                block15: {
                    l = (Long)objectArray[0];
                    l = p ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)4433551450240342152L, (long)l);
                    bl = a;
                    if (callSite == null) break block14;
                    {
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)4389089268412864659L, (long)l);
                        }
                    }
                    if (!bl) break block15;
                    try {
                        block19: {
                            break block19;
                            catch (Exception exception) {
                                throw ZkmStringPool.a("r", (Object)exception, (long)4389089268412864659L, (long)l);
                            }
                        }
                        if (b == null) break block15;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)4389089268412864659L, (long)l);
                    }
                    try {
                        if (d == null) break block15;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)4389089268412864659L, (long)l);
                    }
                    try {
                        if (f != null) break block17;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)4389089268412864659L, (long)l);
                    }
                }
                bl = false;
            }
            return bl;
        }
        try {
            Object object;
            block18: {
                object = b.invoke(null, new Object[0]);
                try {
                    if (object != null) break block18;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)4389089268412864659L, (long)l);
                }
                return false;
            }
            return (Boolean)d.invoke(object, f);
        }
        catch (Exception exception) {
            return false;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        Minecraft minecraft;
        int n;
        int n2;
        block18: {
            Minecraft minecraft2;
            CallSite callSite;
            long l;
            block16: {
                block17: {
                    block15: {
                        n2 = (Integer)objectArray[0];
                        l = (Long)objectArray[1];
                        l = p ^ l;
                        callSite = ZkmStringPool.a("r", (long)6439058176676936787L, (long)l);
                        try {
                            minecraft2 = ClientComponent93.l;
                            if (callSite == null) break block15;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)6355194429000858696L, (long)l);
                            }
                            catch (RuntimeException runtimeException2) {
                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)6355194429000858696L, (long)l);
                            }
                        }
                        {
                            if (minecraft2.player == null) return;
                        }
                        minecraft2 = ClientComponent93.l;
                    }
                    try {
                        if (callSite == null) break block16;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)6355194429000858696L, (long)l);
                        }
                        catch (RuntimeException runtimeException3) {
                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)6355194429000858696L, (long)l);
                        }
                    }
                    {
                        if (minecraft2.gameMode != null) break block17;
                        return;
                    }
                }
                minecraft2 = ClientComponent93.l;
            }
            n = minecraft2.player.containerMenu.containerId;
            try {
                ClientComponent93.l.gameMode.handleContainerInput(n, n2, 0, ContainerInput.PICKUP, (Player)ClientComponent93.l.player);
                ClientComponent93.l.gameMode.handleContainerInput(n, 45, 0, ContainerInput.PICKUP, (Player)ClientComponent93.l.player);
                minecraft = ClientComponent93.l;
                if (callSite == null) break block18;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)6355194429000858696L, (long)l);
                }
                catch (RuntimeException runtimeException4) {
                    throw ZkmStringPool.a("r", (Object)runtimeException4, (long)6355194429000858696L, (long)l);
                }
            }
            {
                if (minecraft.player.containerMenu.getCarried().isEmpty()) return;
            }
            minecraft = ClientComponent93.l;
        }
        minecraft.gameMode.handleContainerInput(n, n2, 0, ContainerInput.PICKUP, (Player)ClientComponent93.l.player);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] var0) {
        var6_1 = (Integer)var0[0];
        var3_2 = (Integer)var0[1];
        var1_3 = (Integer)var0[2];
        var4_4 = (Long)var0[3];
        var2_5 = (ContainerInput)var0[4];
        v0 = var4_4 = ClientComponent93.p ^ var4_4;
        var7_6 = v0 ^ 118097272891808L;
        var9_7 = v0 ^ 57422046109510L;
        var11_8 = ZkmStringPool.a("r", (long)7849545677186009568L, (long)var4_4);
        try {
            v1 = ClientComponent93.l;
        }
        catch (RuntimeException v2) {
            try {
                throw ZkmStringPool.a("r", (Object)v2, (long)7890657114583206395L, (long)var4_4);
            }
            catch (RuntimeException v3) {
                throw ZkmStringPool.a("r", (Object)v3, (long)7890657114583206395L, (long)var4_4);
            }
        }
        {
            if (v1.player == null) return;
        }
        try {
            if (ClientComponent93.l.gameMode == null) {
                return;
            }
        }
        catch (RuntimeException v4) {
            throw ZkmStringPool.a("r", (Object)v4, (long)7890657114583206395L, (long)var4_4);
        }
        try {
            if (var2_5 == ContainerInput.SWAP) {
            }
            ** GOTO lbl57
        }
        catch (RuntimeException v5) {
            try {
                throw ZkmStringPool.a("r", (Object)v5, (long)7890657114583206395L, (long)var4_4);
            }
            catch (RuntimeException v6) {
                try {
                    throw ZkmStringPool.a("r", (Object)v6, (long)7890657114583206395L, (long)var4_4);
                }
                catch (RuntimeException v7) {
                    throw ZkmStringPool.a("r", (Object)v7, (long)7890657114583206395L, (long)var4_4);
                }
            }
        }
        {
            if (var1_3 != 40) ** GOTO lbl57
        }
        v8 = new Object[1];
        v8[0] = var9_7;
        v9 = ClientComponent93.b(v8);
        try {
            if (v9) {
            }
            ** GOTO lbl57
        }
        catch (RuntimeException v10) {
            throw ZkmStringPool.a("r", (Object)v10, (long)7890657114583206395L, (long)var4_4);
        }
        try {
            v11 = new Object[2];
            v11[1] = var7_6;
            v11[0] = var3_2;
            ClientComponent93.b(v11);
            return;
lbl57:
            // 3 sources

            ClientComponent93.l.gameMode.handleContainerInput(var6_1, var3_2, var1_3, var2_5, (Player)ClientComponent93.l.player);
            return;
        }
        catch (RuntimeException v12) {
            throw ZkmStringPool.a("r", (Object)v12, (long)7890657114583206395L, (long)var4_4);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        Minecraft minecraft;
        int n;
        int n2;
        block18: {
            Minecraft minecraft2;
            CallSite callSite;
            int n3;
            long l;
            block16: {
                block17: {
                    block15: {
                        l = (Long)objectArray[0];
                        n2 = (Integer)objectArray[1];
                        n3 = (Integer)objectArray[2];
                        l = p ^ l;
                        callSite = ZkmStringPool.a("r", (long)6104941032221585846L, (long)l);
                        try {
                            minecraft2 = ClientComponent93.l;
                            if (callSite == null) break block15;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)6185436135670559149L, (long)l);
                            }
                            catch (RuntimeException runtimeException2) {
                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)6185436135670559149L, (long)l);
                            }
                        }
                        {
                            if (minecraft2.player == null) return;
                        }
                        minecraft2 = ClientComponent93.l;
                    }
                    try {
                        if (callSite == null) break block16;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)6185436135670559149L, (long)l);
                        }
                        catch (RuntimeException runtimeException3) {
                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)6185436135670559149L, (long)l);
                        }
                    }
                    {
                        if (minecraft2.gameMode != null) break block17;
                        return;
                    }
                }
                minecraft2 = ClientComponent93.l;
            }
            n = minecraft2.player.containerMenu.containerId;
            int n4 = 36 + n3;
            try {
                ClientComponent93.l.gameMode.handleContainerInput(n, n2, 0, ContainerInput.PICKUP, (Player)ClientComponent93.l.player);
                ClientComponent93.l.gameMode.handleContainerInput(n, n4, 0, ContainerInput.PICKUP, (Player)ClientComponent93.l.player);
                minecraft = ClientComponent93.l;
                if (callSite == null) break block18;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)6185436135670559149L, (long)l);
                }
                catch (RuntimeException runtimeException4) {
                    throw ZkmStringPool.a("r", (Object)runtimeException4, (long)6185436135670559149L, (long)l);
                }
            }
            {
                if (minecraft.player.containerMenu.getCarried().isEmpty()) return;
            }
            minecraft = ClientComponent93.l;
        }
        minecraft.gameMode.handleContainerInput(n, n2, 0, ContainerInput.PICKUP, (Player)ClientComponent93.l.player);
    }

    static {
        p = 134239437249555L;
        long l = p ^ 0x7CF7895B2577L;
        s = new HashMap(13);
        ZkmStringPool.a("r", (Object)new int[4], (long)-203811912981111366L, (long)l);
        a = FabricLoader.getInstance().isModLoaded("viafabricplus");
        if (a) {
            try {
                Class<?> clazz = Class.forName("com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator");
                b = clazz.getMethod("getTargetVersion", new Class[0]);
                Class<?> clazz2 = Class.forName("com.viaversion.viaversion.api.protocol.version.ProtocolVersion");
                c = clazz2.getMethod("olderThanOrEqualTo", clazz2);
                d = clazz2.getMethod("olderThan", clazz2);
                e = clazz2.getField("v1_15_2").get(null);
                f = clazz2.getField("v1_18_2").get(null);
            }
            catch (Exception exception) {
                b = null;
                c = null;
                d = null;
                e = null;
                f = null;
            }
        }
    }

    public static void b(int[] nArray) {
        o = nArray;
    }

    public static int[] b() {
        return o;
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

