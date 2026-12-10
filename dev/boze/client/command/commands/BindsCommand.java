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
import dev.boze.client.command.arguments.ModuleArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class BindsCommand
extends ClientComponent4 {
    private static final long f = 41711552480389L;
    private static final Map i = new HashMap(13);

    public BindsCommand() {
        super("binds", "Binds", "Hide or show modules in the Binds HUD list", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ModuleArgument.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/et.c>";
        literalArgumentBuilder.then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)BindsCommand.a(objectArray2).executes(commandContext -> {
            Object object;
            Object[] objectArray;
            String string;
            BindsCommand bindsCommand;
            long l;
            block9: {
                int n;
                Object[] objectArray2;
                Object object2;
                Module module;
                CallSite callSite;
                Module module2;
                long l2;
                block7: {
                    block8: {
                        l2 = f ^ 0x446CE2C0857EL;
                        l = l2 ^ 0x5CD9FF582DFL;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = "module";
                        objectArray3[0] = commandContext;
                        module2 = ModuleArgument.a(objectArray3);
                        callSite = ZkmStringPool.a("r", (long)5042747467876365202L, (long)l2);
                        
                        module = module2;
                        object2 = ZkmStringPool.a("\u00fd", (Object)module2, (Object)new Object[0], (long)4756238572769897271L, (long)l2);
                        if (callSite == false) break block7;
                        if (object2 != false) break block8;
                    
                        object2 = true;
                        break block7;
                    }
                    object2 = false;
                }
                
                ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[]{(boolean)object2}, (long)4942522446485441162L, (long)l2);
                bindsCommand = this;
                string = "%s is now %s in the bind list";
                Object[] objectArray4 = new Object[2];
                objectArray2 = objectArray4;
                objectArray = objectArray4;
                n = 0;
                object = ZkmStringPool.a("\u00fd", (Object)module2, (long)5111713726852338832L, (long)l2);
                if (callSite == false) break block9;
            
                {
                    objectArray2[n] = object;
                    objectArray2 = objectArray;
                    objectArray = objectArray;
                    n = 1;
                    object = ZkmStringPool.a("\u00fd", (Object)module2, (Object)new Object[0], (long)4756238572769897271L, (long)l2) != false ? "hidden" : "shown";
                }
            }
            objectArray2[n] = object;
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l;
            objectArray5[1] = objectArray;
            objectArray5[0] = string;
            bindsCommand.d(objectArray5);
            return 1;
        })).then(BindsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/et.c>"}).executes(commandContext -> {
            long l = f ^ 0x498A98CB35EEL;
            long l2 = l ^ 0x82BE5FE324FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = "module";
            objectArray[0] = commandContext;
            Module module = ModuleArgument.a(objectArray);
            ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[]{true}, (long)-862632722309088742L, (long)l);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l2;
            objectArray2[1] = new Object[]{ZkmStringPool.a("\u00fd", (Object)module, (long)-693420840929319936L, (long)l)};
            objectArray2[0] = "%s is now hidden in the bind list";
            this.d(objectArray2);
            return 1;
        }))).then(BindsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/et.c>"}).executes(commandContext -> {
            long l = f ^ 0x5DE5A36A3EF5L;
            long l2 = l ^ 0x1C44DE5F3954L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "module";
            objectArray[0] = commandContext;
            Module module = ModuleArgument.a(objectArray);
            ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[]{false}, (long)-64101032962920191L, (long)l);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l2;
            objectArray2[1] = new Object[]{ZkmStringPool.a("\u00fd", (Object)module, (long)-181431494098604261L, (long)l)};
            objectArray2[0] = "%s is now shown in the bind list";
            this.d(objectArray2);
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

