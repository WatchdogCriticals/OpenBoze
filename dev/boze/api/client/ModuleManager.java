/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.client;

import dev.boze.api.BozeInstance;
import dev.boze.api.addon.AddonModule;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.ClientModule;
import dev.boze.api.internal.Instances;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class ModuleManager {
    private static List cachedAllModules;
    private static int cachedAddonModulesSize;
    private static final long a;

    public static boolean getState(String string) {
        return Instances.getModules().getState(string);
    }

    public static boolean setState(String string, boolean bl) {
        return Instances.getModules().setState(string, bl);
    }

    public static BaseModule getModule(String string) {
        AddonModule addonModule;
        long l;
        block6: {
            ClientModule clientModule;
            block5: {
                l = a ^ 0x13DBFEF6A26DL;
                ClientModule clientModule2 = ModuleManager.getClientModule(string);
                CallSite callSite = ZkmStringPool.a("r", (long)-2800019359006957706L, (long)l);
                
                clientModule = clientModule2;
                if (callSite != null) break block5;
                if (clientModule == null) break block6;
            
                clientModule = clientModule2;
            }
            return clientModule;
        }
        
        addonModule = ModuleManager.getAddonModule(string);
        if (ZkmStringPool.a("r", (long)-2672163597146904482L, (long)l) == false) {
            ZkmStringPool.a("r", (Object)new Module[1], (long)-2720116631777873837L, (long)l);
        }
    
        return addonModule;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List getModules() {
        List list;
        block5: {
            long l = a ^ 0x5EE7C951A442L;
            list = ModuleManager.getAddonModules();
            
            if (cachedAllModules == null) break block5;
        
            {
                if (cachedAddonModulesSize == list.size()) return cachedAllModules;
            }
        }
        cachedAllModules = new ArrayList();
        cachedAllModules.addAll(ModuleManager.getClientModules());
        cachedAllModules.addAll(list);
        cachedAddonModulesSize = list.size();
        return cachedAllModules;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static AddonModule getAddonModule(String string) {
        AddonModule addonModule;
        AddonModule addonModule2;
        long l = a ^ 0x1B9AE2850070L;
        Iterator iterator = BozeInstance.INSTANCE.getModules().iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)8879230925253115243L, (long)l);
        while (true) {
            if (!iterator.hasNext()) return null;
            addonModule2 = (AddonModule)iterator.next();
            
            addonModule = addonModule2;
            if (callSite != null) return addonModule;
            continue;
        
            {
                if (!addonModule.getName().equals(string)) continue;
            }
            break;
        }
        addonModule = addonModule2;
        return addonModule;
    }

    public static List getAddonModules() {
        return BozeInstance.INSTANCE.getModules();
    }

    public static ClientModule getClientModule(String string) {
        return Instances.getModules().getClientModule(string);
    }

    public static List getClientModules() {
        return Instances.getModules().getClientModules();
    }

    static {
        a = 114866187697595L;
        long l = a ^ 0x2B8F3F399533L;
        cachedAllModules = null;
        ZkmStringPool.a("r", null, (long)-1360636838734182643L, (long)l);
        cachedAddonModulesSize = -1;
    }
}

