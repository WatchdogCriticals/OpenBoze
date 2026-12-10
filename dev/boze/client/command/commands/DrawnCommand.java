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
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.BaseModule$BaseModuleArgument;
import dev.boze.client.command.arguments.CategoryArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class DrawnCommand
extends ClientComponent4 {
    private static final long f = 110426404248782L;
    private static final Map i = new HashMap(13);

    public DrawnCommand() {
        super("drawn", "Drawn", "Draw and undraw modules from the arraylist", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = BaseModule$BaseModuleArgument.module();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eJ.c>";
        literalArgumentBuilder.then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)DrawnCommand.a(objectArray2).executes(commandContext -> {
            boolean bl;
            BaseModule baseModule;
            block2: {
                block3: {
                    long l = f ^ 0x623BEC8BBC20L;
                    BaseModule baseModule2 = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
                    CallSite callSite = ZkmStringPool.a("r", (long)-1950595420840013177L, (long)l);
                    
                    baseModule = baseModule2;
                    bl = baseModule2.isVisible();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            baseModule.setVisible(bl);
            return 1;
        })).then(DrawnCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eJ.c>"}).executes(commandContext -> {
            BaseModule baseModule = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
            baseModule.setVisible(true);
            return 1;
        }))).then(DrawnCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eJ.c>"}).executes(commandContext -> {
            BaseModule baseModule = BaseModule$BaseModuleArgument.getModule(commandContext, "module");
            baseModule.setVisible(false);
            return 1;
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = CategoryArgument.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eJ.c>";
        literalArgumentBuilder.then(((RequiredArgumentBuilder)DrawnCommand.a(objectArray3).then(DrawnCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eJ.c>"}).executes(commandContext -> {
            long l = f ^ 0x3C4E479ABE75L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "category";
            objectArray[0] = commandContext;
            HudGraphMode hudGraphMode = CategoryArgument.a(objectArray);
            CallSite callSite = ZkmStringPool.a("r", (long)-1820780565368745774L, (long)l);
            for (Module module : ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-1752438489528601912L, (long)l))).a) {
                block7: {
                    Module module2;
                    block6: {
                        
                        module2 = module;
                        if (callSite == false) break block6;
                    
                        {
                            if (module2.g != hudGraphMode) break block7;
                        }
                        module2 = module;
                    }
                    ZkmStringPool.a("\u00fd", (Object)module2, (Object)new Object[]{true}, (long)-1732573087260486266L, (long)l);
                }
                if (callSite != false) continue;
            }
            return 1;
        }))).then(DrawnCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eJ.c>"}).executes(commandContext -> {
            long l = f ^ 0x45FB7460BCDDL;
            Object[] objectArray = new Object[2];
            objectArray[1] = "category";
            objectArray[0] = commandContext;
            HudGraphMode hudGraphMode = CategoryArgument.a(objectArray);
            CallSite callSite = ZkmStringPool.a("r", (long)-1802981674700685752L, (long)l);
            for (Module module : ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-1943743251243143072L, (long)l))).a) {
                block7: {
                    Module module2;
                    block6: {
                        
                        module2 = module;
                        if (callSite != false) break block6;
                    
                        {
                            if (module2.g != hudGraphMode) break block7;
                        }
                        module2 = module;
                    }
                    ZkmStringPool.a("\u00fd", (Object)module2, (Object)new Object[]{false}, (long)-1919430359924746450L, (long)l);
                }
                if (callSite == false) continue;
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

