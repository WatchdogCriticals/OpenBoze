/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 */
package dev.boze.api;

import dev.boze.api.addon.Addon;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventBus;
import meteordevelopment.orbit.IEventBus;
import net.minecraft.client.Minecraft;

public final class BozeInstance {
    public static final BozeInstance INSTANCE;
    private final ArrayList addons = new ArrayList();
    private IEventBus EVENT_BUS = new EventBus();
    public static final boolean $assertionsDisabled;
    private static String b;
    private static final long a;

    private BozeInstance() {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void registerAddon(Addon var1_1) {
        block16: {
            var2_2 = BozeInstance.a ^ 1445227765878L;
            var4_3 = ZkmStringPool.a("r", (long)836387021818990384L, (long)var2_2);
            
            v0 = BozeInstance.$assertionsDisabled;
        
            {
                if (v0) break block16;
                ** if (Minecraft.getInstance().isSameThread()) goto lbl20
            }
lbl-1000:
            // 1 sources

            {
                throw new AssertionError();
            }
        }
        this.addons.add(var1_1);
        
        return;
    
    }

    public ArrayList getAddons() {
        return this.addons;
    }

    public List getModules() {
        return this.addons.stream().map(addon -> addon.modules).flatMap(Collection::stream).collect(Collectors.toList());
    }

    public void registerPackage(String string) {
        this.EVENT_BUS.registerLambdaFactory(string, (method, clazz) -> (MethodHandles.Lookup)method.invoke(null, clazz, MethodHandles.lookup()));
    }

    public void subscribe(Object object) {
        this.EVENT_BUS.subscribe(object);
    }

    public void subscribe(Class clazz) {
        this.EVENT_BUS.subscribe(clazz);
    }

    public void unsubscribe(Object object) {
        this.EVENT_BUS.unsubscribe(object);
    }

    public void unsubscribe(Class clazz) {
        this.EVENT_BUS.unsubscribe(clazz);
    }

    public void post(Object object) {
        this.EVENT_BUS.post(object);
    }

    static {
        boolean bl;
        a = 85877746216608L;
        long l = a ^ 0x1EC399CF0B1L;
        if (ZkmStringPool.a("r", (long)6583261192952864759L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)"tEoQxb", (long)6565217104088785655L, (long)l);
        }
        
        bl = !BozeInstance.class.desiredAssertionStatus();
    
        $assertionsDisabled = bl;
        INSTANCE = new BozeInstance();
    }

    public static void b(String string) {
        b = string;
    }

    public static String b() {
        return b;
    }
}

