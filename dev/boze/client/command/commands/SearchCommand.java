/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.level.block.Block
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.ArgumentTypeImpl4;
import dev.boze.client.command.arguments.ArgumentTypeImpl5;
import dev.boze.client.command.arguments.ArgumentTypeImpl7;
import dev.boze.client.command.arguments.ArgumentTypeImpl8;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.render.Search;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;

public class SearchCommand
extends ClientComponent4 {
    private static final long f = 50795068729501L;
    private static final Map i = new HashMap(13);

    public SearchCommand() {
        super("search", "Search", "Manage Search blocks and entities", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ArgumentTypeImpl4.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fl.c>";
        literalArgumentBuilder.then(SearchCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl.c>"}).then(SearchCommand.a(objectArray2).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x653D8647A3E0L;
            long l3 = l2 ^ 0x3E4D9E579CBAL;
            long l4 = l2 ^ 0x2F41E7314859L;
            long l5 = l2 ^ 0x7D746525CFDBL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "block";
                objectArray[0] = commandContext;
                Block block = ArgumentTypeImpl4.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Added " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)-8604672975490874587L, (long)l));
                this.d(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l5;
                objectArray3[0] = ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)-8604672975490874587L, (long)l);
                Search.x.y.h(objectArray3);
                Search.x.y.a();
                SearchCommand.l.levelExtractor.allChanged();
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l3;
                objectArray[0] = "Block not found!";
                ChatImpl.h(objectArray);
                return 0;
            }
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ArgumentTypeImpl5.a(new Object[]{Search.x.y});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fl.c>";
        literalArgumentBuilder.then(SearchCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl.c>"}).then(SearchCommand.a(objectArray3).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x3F6B63B9573FL;
            long l3 = l2 ^ 0x751702CFBC86L;
            long l4 = l2 ^ 0x7614E1206B5CL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "block";
                objectArray[0] = commandContext;
                Block block = ArgumentTypeImpl5.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l3;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Removed " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)8955783695684892666L, (long)l));
                this.d(objectArray2);
                Search.x.y.i(new Object[]{ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)8955783695684892666L, (long)l)});
                Search.x.y.a();
                SearchCommand.l.levelExtractor.allChanged();
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l4;
                objectArray[1] = new Object[0];
                objectArray[0] = "Block not found!";
                this.f(objectArray);
                return 0;
            }
        })));
        literalArgumentBuilder.then(SearchCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl.c>"}).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x4CD1600B660BL;
            long l3 = l2 ^ 0x6AD017D8DB2L;
            long l4 = l2 ^ 0x7C23DD8AE227L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Blocks: " + Search.x.y.a(new Object[0]).size();
            this.d(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = Search.x.y.a(new Object[0]).stream().map(block -> {
                long l = f ^ 0x146F0EFC77D4L;
                return ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)6675037055972366097L, (long)l);
            }).toList();
            ChatImpl.l(objectArray2);
            return 1;
        }));
        literalArgumentBuilder.then(SearchCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl.c>"}).executes(commandContext -> {
            long l = f ^ 0x53489292AFEL;
            long l2 = l ^ 0x4F48E85FC147L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all blocks...";
            this.d(objectArray);
            Search.x.y.b(new Object[0]);
            SearchCommand.l.levelExtractor.allChanged();
            return 1;
        }));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = ArgumentTypeImpl8.a(new Object[0]);
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fl.c>";
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = ArgumentTypeImpl7.a(new Object[]{Search.x.A});
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fl.c>";
        literalArgumentBuilder.then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)SearchCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl.c>"}).then(SearchCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl.c>"}).then(SearchCommand.a(objectArray4).executes(commandContext -> {
            block5: {
                EntityType entityType;
                long l;
                long l2;
                block6: {
                    long l3;
                    long l4 = l3 = f ^ 0x953C6203693L;
                    l2 = l4 ^ 0x5357E6506295L;
                    long l5 = l4 ^ 0x402C44B90AF0L;
                    l = l4 ^ 0x432FA756DD2AL;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "entity";
                    objectArray[0] = commandContext;
                    entityType = ArgumentTypeImpl8.b(objectArray);
                    CallSite callSite = ZkmStringPool.a("r", (long)1877498535627598951L, (long)l3);
                    
                    if (callSite == false) break block5;
                
                    {
                        if (entityType != null) break block6;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l5;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "Entity not found!";
                    this.f(objectArray2);
                    return 0;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "Added " + BuiltInRegistries.ENTITY_TYPE.getKey((Object)entityType).getPath();
                this.d(objectArray);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = BuiltInRegistries.ENTITY_TYPE.getKey((Object)entityType).getPath();
                objectArray3[0] = l2;
                Search.x.A.h(objectArray3);
                Search.x.A.h(new Object[0]);
            }
            return 1;
        })))).then(SearchCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl.c>"}).then(SearchCommand.a(objectArray5).executes(commandContext -> {
            block5: {
                EntityType entityType;
                long l;
                long l2;
                block6: {
                    long l3;
                    long l4 = l3 = f ^ 0x18428B5E6D9AL;
                    long l5 = l4 ^ 0x513D09C751F9L;
                    l2 = l4 ^ 0x523EEA288623L;
                    l = l4 ^ 0x47B39F90FBD5L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "entity";
                    objectArray[0] = commandContext;
                    entityType = ArgumentTypeImpl7.b(objectArray);
                    CallSite callSite = ZkmStringPool.a("r", (long)4895010776639445852L, (long)l3);
                    
                    if (callSite != false) break block5;
                
                    {
                        if (entityType != null) break block6;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l5;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "Entity not found!";
                    this.f(objectArray2);
                    return 0;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l2;
                objectArray[1] = new Object[0];
                objectArray[0] = "Removed " + BuiltInRegistries.ENTITY_TYPE.getKey((Object)entityType).getPath();
                this.d(objectArray);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = BuiltInRegistries.ENTITY_TYPE.getKey((Object)entityType).getPath();
                objectArray3[0] = l;
                Search.x.A.j(objectArray3);
                Search.x.A.h(new Object[0]);
            }
            return 1;
        })))).then(SearchCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl.c>"}).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x18002A5C2F33L;
            long l3 = l2 ^ 0x527C4B2AC48AL;
            long l4 = l2 ^ 0x28F297DDAB1FL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Entities: " + Search.x.A.b(new Object[0]).size();
            this.d(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = Search.x.A.a(new Object[0]);
            ChatImpl.l(objectArray2);
            return 1;
        }))).then(SearchCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl.c>"}).executes(commandContext -> {
            long l = f ^ 0x7DD967BA2189L;
            long l2 = l ^ 0x37A506CCCA30L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all entities...";
            this.d(objectArray);
            Search.x.A.c(new Object[0]);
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

