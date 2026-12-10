/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.instances.impl;

import dev.boze.api.BozeInstance;
import dev.boze.api.addon.Addon;
import dev.boze.api.client.module.ClientModule;
import dev.boze.api.client.module.ClientModuleExtension;
import dev.boze.api.internal.interfaces.IModules;
import dev.boze.api.option.Option;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.EntityHelper;
import java.lang.invoke.CallSite;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ModulesImpl
implements IModules {
    public static final ModulesImpl a;
    private final HashMap b = new HashMap();
    private final ArrayList c = new ArrayList();
    private final HashMap d = new HashMap();
    private static final long f;
    private static final Map i;

    private ModulesImpl() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean getState(String string) {
        CallSite callSite;
        CallSite callSite2;
        long l;
        block5: {
            l = f ^ 0x637EF08155D1L;
            long l2 = l ^ 0x577485A2956DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = string;
            objectArray[0] = l2;
            callSite2 = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-1140767028619844275L, (long)l), (Object)objectArray, (long)-1124549289324500594L, (long)l);
            CallSite callSite3 = ZkmStringPool.a("r", (long)-1039990759178529785L, (long)l);
            try {
                callSite = callSite2;
                if (callSite3 == null) return (boolean)ZkmStringPool.a("\u00fd", (Object)callSite, (Object)new Object[0], (long)-891284941635986884L, (long)l);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-1019430176800657927L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-1019430176800657927L, (long)l);
                }
            }
            if (callSite != null) break block5;
            throw new IllegalArgumentException(string + " not found");
        }
        callSite = callSite2;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)callSite, (Object)new Object[0], (long)-891284941635986884L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean setState(String string, boolean bl) {
        CallSite callSite;
        long l;
        long l2;
        block5: {
            CallSite callSite2;
            block6: {
                long l3 = l2 = f ^ 0x14987655F50DL;
                l = l3 ^ 0x1BC38F9357C8L;
                long l4 = l3 ^ 0x2092037635B1L;
                Object[] objectArray = new Object[2];
                objectArray[1] = string;
                objectArray[0] = l4;
                callSite2 = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)5834230286983251345L, (long)l2), (Object)objectArray, (long)5816605109990295890L, (long)l2);
                CallSite callSite3 = ZkmStringPool.a("r", (long)5858411312331961563L, (long)l2);
                try {
                    callSite = callSite2;
                    if (callSite3 == null) break block5;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)5838413620818414885L, (long)l2);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)5838413620818414885L, (long)l2);
                    }
                }
                if (callSite != null) break block6;
                throw new IllegalArgumentException(string + " not found");
            }
            callSite = callSite2;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = bl;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)callSite, (Object)objectArray, (long)5795063891381150216L, (long)l2);
    }

    @Override
    public ClientModule getClientModule(String string) {
        long l;
        long l2 = l = f ^ 0x2892A171A4C6L;
        long l3 = l2 ^ 0x1C98D452647AL;
        long l4 = l2 ^ 0x38BB9D5BDB88L;
        Object[] objectArray = new Object[2];
        objectArray[1] = string;
        objectArray[0] = l3;
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)89057702303634522L, (long)l), (Object)objectArray, (long)104576257975769241L, (long)l);
        try {
            if (callSite != null) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = callSite;
                return this.a(objectArray2);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)57713690007002350L, (long)l);
        }
        return null;
    }

    @Override
    public List getClientModules() {
        block5: {
            long l = f ^ 0x22080CCE5D2FL;
            CallSite callSite = ZkmStringPool.a("r", (long)-473031218842657543L, (long)l);
            try {
                if (!this.c.isEmpty()) break block5;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-494269160479218425L, (long)l);
            }
            for (Module module : ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-516384431046529613L, (long)l))).a) {
                try {
                    this.c.add(this.getClientModule(module.c));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-494269160479218425L, (long)l);
                }
            }
        }
        return this.c;
    }

    public ClientModule a(Object[] objectArray) {
        Module module = (Module)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = f ^ l) ^ 0x4C7439B4AD87L;
        try {
            if (this.b.containsKey(module)) {
                return (ClientModule)this.b.get(module);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)8910989491533784969L, (long)l);
        }
        EntityHelper entityHelper = new EntityHelper(l2, module);
        this.b.put(module, entityHelper);
        return entityHelper;
    }

    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = f ^ l) ^ 0x7EBD945DAFD1L;
        Iterator iterator = BozeInstance.INSTANCE.getAddons().iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-3537787124042454159L, (long)l);
        while (iterator.hasNext()) {
            CallSite callSite2;
            Addon addon = (Addon)iterator.next();
            Iterator iterator2 = addon.extensions.iterator();
            block3: while (true) {
                boolean bl = iterator2.hasNext();
                block4: while (bl) {
                    callSite2 = iterator2.next();
                    do {
                        block9: {
                            ClientModule clientModule;
                            ClientModuleExtension clientModuleExtension;
                            block8: {
                                clientModuleExtension = (ClientModuleExtension)((Object)callSite2);
                                ClientModule clientModule2 = clientModuleExtension.parent;
                                try {
                                    clientModule = clientModule2;
                                    if (callSite == null) break block8;
                                    bl = clientModule instanceof EntityHelper;
                                    if (l <= 0L) continue block4;
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-3554407632204885361L, (long)l);
                                }
                                if (!bl) break block9;
                                clientModule = clientModule2;
                            }
                            EntityHelper entityHelper = (EntityHelper)clientModule;
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = l2;
                            objectArray2[1] = entityHelper;
                            objectArray2[0] = clientModuleExtension;
                            this.b(objectArray2);
                        }
                        if (callSite != null) continue block3;
                        callSite2 = callSite;
                    } while (l < 0L);
                }
                break;
            }
            if (callSite2 != null) continue;
        }
    }

    /*
     * Loose catch block
     */
    private void b(Object[] objectArray) {
        block18: {
            ArrayList<Option> arrayList;
            boolean bl;
            ArrayList<Option> arrayList2;
            long l;
            ClientModuleExtension clientModuleExtension;
            block16: {
                Field[] fieldArray;
                clientModuleExtension = (ClientModuleExtension)objectArray[0];
                EntityHelper entityHelper = (EntityHelper)objectArray[1];
                l = (Long)objectArray[2];
                l = f ^ l;
                arrayList2 = new ArrayList<Option>();
                Field[] fieldArray2 = fieldArray = clientModuleExtension.getClass().getDeclaredFields();
                int n = fieldArray2.length;
                int n2 = 0;
                CallSite callSite = ZkmStringPool.a("r", (long)-4478481637580037041L, (long)l);
                while (n2 < n) {
                    CallSite callSite2;
                    block14: {
                        block15: {
                            block17: {
                                Field field = fieldArray2[n2];
                                callSite2 = callSite;
                                if (l < 0L) break block14;
                                if (callSite2 == null) break block15;
                                {
                                    catch (Exception exception) {
                                        throw ZkmStringPool.a("r", (Object)exception, (long)-4498452949371150927L, (long)l);
                                    }
                                }
                                try {
                                    bl = Option.class.isAssignableFrom(field.getType());
                                    if (l <= 0L || callSite == null) break block16;
                                    if (!bl) break block17;
                                }
                                catch (Exception exception) {
                                    throw ZkmStringPool.a("r", (Object)exception, (long)-4498452949371150927L, (long)l);
                                }
                                try {
                                    field.setAccessible(true);
                                    Option option = (Option)field.get(clientModuleExtension);
                                    try {
                                        if (option == null) break block17;
                                        entityHelper.a(new Object[]{option});
                                    }
                                    catch (Exception exception) {
                                        throw ZkmStringPool.a("r", (Object)exception, (long)-4498452949371150927L, (long)l);
                                    }
                                    arrayList2.add(option);
                                }
                                catch (Exception exception) {
                                    exception.printStackTrace();
                                }
                            }
                            ++n2;
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue;
                }
                try {
                    arrayList = arrayList2;
                    if (l < 0L || callSite == null) break block18;
                    bl = arrayList.isEmpty();
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-4498452949371150927L, (long)l);
                }
            }
            try {
                if (!bl) {
                    arrayList = this.d.put(clientModuleExtension, arrayList2);
                }
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)-4498452949371150927L, (long)l);
            }
        }
    }

    public HashMap a(Object[] objectArray) {
        return this.d;
    }

    static {
        f = 3620167524591L;
        long l = f ^ 0x349943E1FC98L;
        i = new HashMap(13);
        ZkmStringPool.a("r", (Object)new String[3], (long)6533630064759440931L, (long)l);
        a = new ModulesImpl();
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

