/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.boze.api.BozeInstance;
import dev.boze.api.addon.AddonModule;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.BaseModule$BaseModuleArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class NotifyCommand
extends ClientComponent4 {
    private static final long f = 97134766408630L;
    private static final Map i = new HashMap(13);

    public NotifyCommand() {
        super("notify", "Notify", "Enable and disable notifications for modules", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = BaseModule$BaseModuleArgument.module();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/e0.c>";
        literalArgumentBuilder.then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)NotifyCommand.a(objectArray2).executes(commandContext -> {
            boolean bl;
            BaseModule baseModule;
            block2: {
                block3: {
                    long l = f ^ 0x214E50C2F279L;
                    BaseModule baseModule2 = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
                    CallSite callSite = ZkmStringPool.a("r", (long)-5345939332597513306L, (long)l);
                    
                    baseModule = baseModule2;
                    bl = baseModule2.shouldNotify();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            baseModule.setNotify(bl);
            return 1;
        })).then(NotifyCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e0.c>"}).executes(commandContext -> {
            BaseModule baseModule = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
            baseModule.setNotify(true);
            return 1;
        }))).then(NotifyCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e0.c>"}).executes(commandContext -> {
            BaseModule baseModule = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
            baseModule.setNotify(false);
            return 1;
        })));
        literalArgumentBuilder.then(((LiteralArgumentBuilder)NotifyCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e0.c>"}).then(NotifyCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e0.c>"}).executes(commandContext -> {
            Object object;
            CallSite callSite;
            Iterator iterator;
            long l;
            block5: {
                l = f ^ 0x54B8E942885FL;
                iterator = BozeInstance.INSTANCE.getModules().iterator();
                callSite = ZkmStringPool.a("r", (long)-3465206041476793984L, (long)l);
                while (iterator.hasNext()) {
                    object = (AddonModule)iterator.next();
                    
                    ((AddonModule)object).setNotify(true);
                    if (callSite != false) {
                        continue;
                    }
                    break block5;
                
                }
                iterator = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-3531874660468466790L, (long)l))).a.iterator();
            }
            while (iterator.hasNext()) {
                object = (Module)iterator.next();
                ZkmStringPool.a("\u00fd", (Object)object, (Object)new Object[]{true}, (long)-3512131256041899713L, (long)l);
                if (callSite != false) continue;
            }
            return 1;
        }))).then(NotifyCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e0.c>"}).executes(commandContext -> {
            Object object;
            CallSite callSite;
            Iterator iterator;
            long l;
            block5: {
                l = f ^ 0xCDE2FC8BF0BL;
                iterator = BozeInstance.INSTANCE.getModules().iterator();
                callSite = ZkmStringPool.a("r", (long)-523186045631148332L, (long)l);
                while (iterator.hasNext()) {
                    object = (AddonModule)iterator.next();
                    
                    ((AddonModule)object).setNotify(false);
                    if (callSite != false) {
                        continue;
                    }
                    break block5;
                
                }
                iterator = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-457085865532265266L, (long)l))).a.iterator();
            }
            while (iterator.hasNext()) {
                object = (Module)iterator.next();
                ZkmStringPool.a("\u00fd", (Object)object, (Object)new Object[]{false}, (long)-570198630769013141L, (long)l);
                if (callSite != false) continue;
            }
            return 1;
        })));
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

