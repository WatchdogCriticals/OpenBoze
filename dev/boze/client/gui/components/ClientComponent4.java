/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 */
package dev.boze.client.gui.components;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ClientComponent4
implements MinecraftAccessor {
    private final String a;
    private final String b;
    private final String c;
    private final List d = new ArrayList();
    private static final long j = 122774205759291L;

    public ClientComponent4(String string, String string2, String string3, String[] stringArray) {
        this.a = string;
        this.b = string2;
        this.c = string3;
        Collections.addAll(this.d, stringArray);
    }

    public static RequiredArgumentBuilder a(Object[] objectArray) {
        String string = (String)objectArray[0];
        ArgumentType argumentType = (ArgumentType)objectArray[1];
        return RequiredArgumentBuilder.argument((String)string, (ArgumentType)argumentType);
    }

    public static LiteralArgumentBuilder a(Object[] objectArray) {
        String string = (String)objectArray[0];
        return LiteralArgumentBuilder.literal((String)string);
    }

    public final void a(Object[] objectArray) {
        CommandDispatcher commandDispatcher = (CommandDispatcher)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = j ^ l) ^ 0x3542039584E9L;
        CallSite callSite = ZkmStringPool.a("r", (long)-3926443446470608422L, (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = this.a;
        objectArray2[0] = commandDispatcher;
        this.b(objectArray2);
        CallSite callSite2 = callSite;
        for (String string : this.d) {
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l2;
            objectArray3[1] = string;
            objectArray3[0] = commandDispatcher;
            this.b(objectArray3);
            if (callSite2 == false) continue;
        }
    }

    public void b(Object[] objectArray) {
        CommandDispatcher commandDispatcher = (CommandDispatcher)objectArray[0];
        String string = (String)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = j ^ l) ^ 0x146B0F528DAEL;
        LiteralArgumentBuilder literalArgumentBuilder = LiteralArgumentBuilder.literal((String)string);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = literalArgumentBuilder;
        objectArray2[0] = l2;
        this.c(objectArray2);
        commandDispatcher.register(literalArgumentBuilder);
    }

    public abstract void c(Object[] var1);

    public String a() {
        return this.a;
    }

    public String toString() {
        long l = j ^ 0x346FADDD714AL;
        return (String)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-8602237106057984855L, (long)l)) + this.a;
    }

    public void d(Object[] objectArray) {
        String string = (String)objectArray[0];
        Object[] objectArray2 = (Object[])objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = j ^ l) ^ 0x3046046BD8DDL;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = objectArray2;
        objectArray3[2] = string;
        objectArray3[1] = this.b;
        objectArray3[0] = l2;
        ChatImpl.d(objectArray3);
    }

    public void e(Object[] objectArray) {
        String string = (String)objectArray[0];
        Object[] objectArray2 = (Object[])objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = j ^ l) ^ 0xCD7E810F675L;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = objectArray2;
        objectArray3[2] = string;
        objectArray3[1] = this.b;
        objectArray3[0] = l2;
        ChatImpl.g(objectArray3);
    }

    public void f(Object[] objectArray) {
        String string = (String)objectArray[0];
        Object[] objectArray2 = (Object[])objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = j ^ l) ^ 0x55CCCE6A58F6L;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = objectArray2;
        objectArray3[2] = string;
        objectArray3[1] = this.b;
        objectArray3[0] = l2;
        ChatImpl.i(objectArray3);
    }

    static {
        long l = j ^ 0x5123DB14E7C6L;
        if (ZkmStringPool.a("r", (long)2126816685539988929L, (long)l) == false) {
            ZkmStringPool.a("r", (int)70, (long)2031922943547280392L, (long)l);
        }
    }
}

