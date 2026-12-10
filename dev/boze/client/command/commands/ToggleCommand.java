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
import dev.boze.api.client.ModuleManager;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.BaseModule$BaseModuleArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ToggleCommand
extends ClientComponent4 {
    private static final long f = 86613843057828L;
    private static final Map i = new HashMap(13);

    public ToggleCommand() {
        super("toggle", "Toggle", "Toggles modules", new String[]{"t"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = BaseModule$BaseModuleArgument.module();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fu.c>";
        literalArgumentBuilder.then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)ToggleCommand.a(objectArray2).executes(commandContext -> {
            int n;
            boolean bl;
            BaseModule baseModule;
            CallSite callSite;
            BaseModule baseModule2;
            long l;
            long l2;
            block7: {
                block8: {
                    l2 = f ^ 0x87090EB44CL;
                    l = l2 ^ 0xC0E5CBFB9B4L;
                    baseModule2 = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
                    callSite = ZkmStringPool.a("r", (long)-5908183483632355661L, (long)l2);
                    
                    baseModule = baseModule2;
                    bl = baseModule2.getState();
                    if (callSite != false) break block7;
                    if (bl) break block8;
                
                    bl = true;
                    break block7;
                }
                bl = false;
            }
            
            n = baseModule.setState(bl);
            if (callSite != false) return n;
        
            {
                if (n == 0) return 1;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = baseModule2;
            ClientComponent145.b(objectArray);
            return 1;
        })).then(ToggleCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fu.c>"}).executes(commandContext -> {
            int n;
            long l = f ^ 0x3D298274135DL;
            long l2 = l ^ 0x31A0D7C51EA5L;
            BaseModule baseModule = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
            CallSite callSite = ZkmStringPool.a("r", (long)862829063560773008L, (long)l);
            
            n = baseModule.setState(true);
            if (callSite == false) return n;
        
            {
                if (n == 0) return 1;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = baseModule;
            ClientComponent145.b(objectArray);
            return 1;
        }))).then(ToggleCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fu.c>"}).executes(commandContext -> {
            int n;
            long l = f ^ 0x5B422F3D7FE6L;
            long l2 = l ^ 0x57CB7A8C721EL;
            BaseModule baseModule = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
            CallSite callSite = ZkmStringPool.a("r", (long)7440514059489071403L, (long)l);
            
            n = baseModule.setState(false);
            if (callSite == false) return n;
        
            {
                if (n == 0) return 1;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = baseModule;
            ClientComponent145.b(objectArray);
            return 1;
        })));
        literalArgumentBuilder.then(((LiteralArgumentBuilder)ToggleCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fu.c>"}).then(ToggleCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fu.c>"}).executes(commandContext -> {
            long l = f ^ 0x3B84F7DA2819L;
            Iterator iterator = ModuleManager.getModules().iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)3512074177500808916L, (long)l);
            while (iterator.hasNext()) {
                BaseModule baseModule = (BaseModule)iterator.next();
                baseModule.setNotify(true);
                if (callSite != false) continue;
            }
            return 1;
        }))).then(ToggleCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fu.c>"}).executes(commandContext -> {
            long l = f ^ 0x4BFB43DC7AFFL;
            Iterator iterator = ModuleManager.getModules().iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)7087281137411970098L, (long)l);
            while (iterator.hasNext()) {
                BaseModule baseModule = (BaseModule)iterator.next();
                baseModule.setNotify(false);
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

