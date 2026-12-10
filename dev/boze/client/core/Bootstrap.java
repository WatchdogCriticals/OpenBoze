/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.io.CharStreams
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.tutorial.TutorialSteps
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package dev.boze.client.core;

import com.google.common.base.Charsets;
import com.google.common.io.CharStreams;
import dev.boze.api.BozeInstance;
import dev.boze.api.addon.Addon;
import dev.boze.api.addon.AddonHudModule;
import dev.boze.api.addon.AddonModule;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.AccountComponent1;
import dev.boze.client.gui.components.ClientComponent132;
import dev.boze.client.gui.components.ClientComponent38;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.gui.components.ClientComponent46;
import dev.boze.client.gui.components.ClientComponent6;
import dev.boze.client.gui.components.ConfigComponent1;
import dev.boze.client.gui.components.ConfigComponent3;
import dev.boze.client.gui.components.MacroComponent1;
import dev.boze.client.gui.components.PlayerComponent2;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.instances.impl.ModulesImpl;
import dev.boze.client.systems.modules.client.DiscordPresence;
import dev.boze.client.systems.modules.hud.Kg;
import dev.boze.client.systems.modules.render.FreeLook;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.systems.modules.render.Zoom;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.ISO88591PacketHelper;
import dev.boze.client.utils.MainProfileTaskHelper;
import dev.boze.client.utils.TexturesUuidHelper;
import dev.boze.client.utils.state.LongState3;
import dev.boze.client.utils.state.LongState4;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventBus;
import meteordevelopment.orbit.IEventBus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.tutorial.TutorialSteps;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Bootstrap {
    public static final Logger a;
    public static String b;
    public static File c;
    public static final IEventBus d;
    private static AccountComponent1 e;
    private static ClientComponent45 f;
    private static MacroComponent1 g;
    private static ClientComponent132 h;
    private static ClientComponent6 i;
    private static final long k;
    private static final Map n;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        Object object;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        block12: {
            l6 = (Long)objectArray[0];
            long l7 = l6 = k ^ l6;
            l5 = l7 ^ 0x28ADC58926E8L;
            l4 = l7 ^ 0x3A31FBEC84ACL;
            l3 = l7 ^ 0x43C684CCBA3DL;
            l2 = l7 ^ 0x659148AFEDABL;
            l = l7 ^ 0x66424F205679L;
            CallSite callSite = ZkmStringPool.a("r", (long)499987118294192859L, (long)l6);
            a.info("Initializing Boze");
            CallSite callSite2 = callSite;
            try {
                object = Minecraft.class.getClassLoader().getResourceAsStream("beta.build");
                try {
                    b = CharStreams.toString((Readable)new InputStreamReader((InputStream)object, Charsets.UTF_8));
                    if (object == null) break block12;
                }
                catch (Throwable throwable) {
                    try {
                        if (object == null) throw throwable;
                    }
                    catch (Throwable throwable2) {
                        throw ZkmStringPool.a("r", (Object)throwable2, (long)426538434527370993L, (long)l6);
                    }
                    try {
                        ((InputStream)object).close();
                        throw throwable;
                    }
                    catch (Throwable throwable3) {
                        throwable.addSuppressed(throwable3);
                    }
                    throw throwable;
                }
                ((InputStream)object).close();
            }
            catch (Exception exception) {
                b = "";
            }
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        GETFileHelper.a(objectArray2);
        BozeTaskHelper.a(new Object[0]);
        BozeTaskHelper.b(new Object[]{GETFileHelper::e});
        d.registerLambdaFactory("dev.boze.client", (method, clazz) -> (MethodHandles.Lookup)method.invoke(null, clazz, MethodHandles.lookup()));
        d.subscribe(this);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)518627285605848316L, (long)l6);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l5;
        GETFileHelper.d(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        MainProfileTaskHelper.a(objectArray5);
        object = BozeInstance.INSTANCE.getAddons().iterator();
        while (true) {
            if (!object.hasNext()) {
                d.subscribe(ConfigComponent3.a);
                d.subscribe(ConfigComponent1.b);
                d.subscribe(ClientComponent46.a);
                Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                    long l = k ^ 0x690C6860F1F9L;
                    long l2 = l ^ 0x5E5273C52FA0L;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    GETFileHelper.c(objectArray);
                    ZkmStringPool.a("\u00fd", (Object)DiscordPresence.y, (long)-6688909835655135252L, (long)l);
                    BozeInstance.INSTANCE.getAddons().forEach(Addon::shutdown);
                    ZkmStringPool.a("\u00fd", (Object)Zoom.x, (long)-6805126841704054005L, (long)l);
                    ZkmStringPool.a("\u00fd", (Object)Freecam.x, (long)-6839099537164990268L, (long)l);
                    ZkmStringPool.a("\u00fd", (Object)FreeLook.x, (long)-6744313504192442996L, (long)l);
                }));
                Minecraft.getInstance().execute(() -> Minecraft.getInstance().getTutorial().setStep(TutorialSteps.NONE));
                a.info("Initialized Boze");
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l2;
                LongState3.a(objectArray6);
                return;
            }
            Addon addon = (Addon)object.next();
            try {
                addon.load();
                addon.postInitialize();
            }
            catch (Throwable throwable) {
                throw ZkmStringPool.a("r", (Object)throwable, (long)426538434527370993L, (long)l6);
            }
        }
    }

    private void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = k ^ l) ^ 0x6EBE25ACCC9CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        LongState4.b(objectArray2);
        d.subscribe(ClientComponent38.class);
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void c(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        v0 = var2_2 = Bootstrap.k ^ var2_2;
        var4_3 = v0 ^ 7533472497076L;
        var6_4 = v0 ^ 128034701076851L;
        var8_5 = v0 ^ 9745602683125L;
        var10_6 = v0 ^ 61123584279481L;
        var12_7 = v0 ^ 97938371804980L;
        var14_8 = v0 ^ 66841279776842L;
        var16_9 = v0 ^ 96649132891357L;
        var18_10 = v0 ^ 134057588867228L;
        v1 = ZkmStringPool.a("r", (long)391081234805313862L, (long)var2_2);
        v2 = new Object[1];
        v2[0] = var8_5;
        ISO88591PacketHelper.a(v2);
        GETFileHelper.b(new Object[0]);
        var20_11 = v1;
        v3 = new Object[1];
        v3[0] = var14_8;
        ChatImpl.a(v3);
        TexturesUuidHelper.a(new Object[0]);
        Bootstrap.e = new AccountComponent1();
        Bootstrap.f = new ClientComponent45();
        v4 = new Object[1];
        v4[0] = var4_3;
        ZkmStringPool.a("\u00fd", (Object)Bootstrap.f, (Object)v4, (long)405965198243586362L, (long)var2_2);
        v5 = new Object[1];
        v5[0] = var18_10;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)451720671130398993L, (long)var2_2);
        var21_12 = BozeInstance.INSTANCE.getAddons().iterator();
        block7: while (var21_12.hasNext()) {
            v6 /* !! */  = var21_12.next();
lbl38:
            // 2 sources

            while (true) {
                var22_13 = (Addon)v6 /* !! */ ;
                try {
                    v7 = var22_13.initialize();
                    if (var20_11 == null) ** GOTO lbl56
                }
                catch (RuntimeException v8) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v8, (long)465691137568939372L, (long)var2_2);
                    }
                    catch (RuntimeException v9) {
                        throw ZkmStringPool.a("r", (Object)v9, (long)465691137568939372L, (long)var2_2);
                    }
                }
                if (v7) continue block7;
                throw new RuntimeException("<UNRESOLVED_ZKM_STRING:dev/boze/client/eh.c>" + var22_13.id);
                break;
            }
        }
        v6 /* !! */  = BozeInstance.INSTANCE.getAddons().iterator();
        ** while (var2_2 < 0L)
lbl53:
        // 1 sources

        var21_12 = v6 /* !! */ ;
        do {
            v7 = var21_12.hasNext();
lbl56:
            // 2 sources

            if (!v7) break;
            var22_13 = (Addon)var21_12.next();
            if (var20_11 == null) return;
            var23_14 = new ArrayList<E>(var22_13.modules).iterator();
            block10: while (true) {
                v10 = var23_14.hasNext();
                block11: while (v10) {
                    v11 /* !! */  = var23_14.next();
                    while (true) {
                        var24_15 = (AddonModule)v11 /* !! */ ;
                        try {
                            v10 = var24_15 instanceof AddonHudModule;
                            if (var2_2 <= 0L) continue block11;
                        }
                        catch (RuntimeException v12) {
                            throw ZkmStringPool.a("r", (Object)v12, (long)465691137568939372L, (long)var2_2);
                        }
                        if (!v10) continue block10;
                        var25_16 = (AddonHudModule)var24_15;
                        var22_13.modules.remove(var24_15);
                        Bootstrap.f.a.add(new Kg(var16_9, var25_16));
                        continue block10;
                        break;
                    }
                    continue block10;
                }
                break;
            }
            v11 /* !! */  = var20_11;
            if (var2_2 < 0L) ** continue;
        } while (v11 /* !! */  != null);
        v13 = new Object[1];
        v13[0] = var6_4;
        ModulesImpl.a.a(v13);
        v14 = new Object[1];
        v14[0] = var10_6;
        PlayerComponent2.a(v14);
        Bootstrap.g = new MacroComponent1();
        Bootstrap.d.subscribe(Bootstrap.g);
        Bootstrap.h = new ClientComponent132();
        Bootstrap.i = new ClientComponent6();
        v15 = new Object[1];
        v15[0] = var12_7;
        Bootstrap.i.a(v15);
        if (var2_2 <= 0L) return;
    }

    public static AccountComponent1 a(Object[] objectArray) {
        return e;
    }

    public static ClientComponent45 a(Object[] objectArray) {
        return f;
    }

    public static ClientComponent6 a(Object[] objectArray) {
        return i;
    }

    public static MacroComponent1 a(Object[] objectArray) {
        return g;
    }

    public static ClientComponent132 a(Object[] objectArray) {
        return h;
    }

    static {
        k = 87614178088420L;
        long l = k ^ 0x35ABB12464C7L;
        n = new HashMap(13);
        ZkmStringPool.a("r", (Object)new String[2], (long)3983954416184128936L, (long)l);
        a = LogManager.getLogger();
        b = "";
        d = new EventBus();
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

