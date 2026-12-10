/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.arguments.BoolArgumentType
 *  com.mojang.brigadier.arguments.FloatArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.command.arguments.ColorArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class ColorsCommand
extends ClientComponent4 {
    private static final long f = 55930729108706L;
    private static final Map i = new HashMap(13);

    public ColorsCommand() {
        super("colors", "Colors", "Manage colors", new String[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int[] a(Object[] objectArray) {
        String[] stringArray;
        long l;
        block30: {
            long l2;
            block29: {
                block28: {
                    int n;
                    l = (Long)objectArray[0];
                    stringArray = (String[])objectArray[1];
                    l2 = (l = f ^ l) ^ 0x3E5DC4D87C01L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5814910673117669084L, (long)l);
                    try {
                        if (stringArray == null) return null;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
                    }
                    try {
                        n = stringArray.length;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
                        }
                        catch (NumberFormatException numberFormatException2) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)-5800455225300657879L, (long)l);
                        }
                    }
                    {
                        if (n != 0) break block28;
                        return null;
                    }
                }
                try {
                    try {
                        if (stringArray[0].startsWith("#")) break block29;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
                    }
                    catch (NumberFormatException numberFormatException3) {
                        try {
                            throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)-5800455225300657879L, (long)l);
                        }
                        catch (NumberFormatException numberFormatException4) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException4, (long)-5800455225300657879L, (long)l);
                        }
                    }
                }
                {
                    if (stringArray[0].length() != 6) break block30;
                }
            }
            int[] nArray = new int[stringArray.length * 3];
            int n = 0;
            String[] stringArray2 = stringArray;
            int n2 = stringArray2.length;
            int n3 = 0;
            while (n3 < n2) {
                int[] nArray2;
                block31: {
                    int[] nArray3;
                    String string = stringArray2[n3];
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l2;
                    objectArray2[0] = string;
                    nArray2 = this.b(objectArray2);
                    try {
                        try {
                            nArray3 = nArray2;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
                        }
                        catch (NumberFormatException numberFormatException5) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException5, (long)-5800455225300657879L, (long)l);
                        }
                    }
                    {
                        if (nArray3 != null) break block31;
                        return null;
                    }
                }
                nArray[n++] = nArray2[0];
                nArray[n++] = nArray2[1];
                nArray[n++] = nArray2[2];
                ++n3;
            }
            return nArray;
        }
        int[] nArray = new int[stringArray.length];
        int n = 0;
        while (n < stringArray.length) {
            try {
                nArray[n] = Integer.parseInt(stringArray[n]);
                ++n;
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
            }
        }
        return nArray;
    }

    /*
     * Unable to fully structure code
     */
    private int[] b(Object[] var1_1) {
        block16: {
            block14: {
                block15: {
                    block12: {
                        block13: {
                            var2_2 = (String)var1_1[0];
                            var3_3 = (Long)var1_1[1];
                            var3_3 = ColorsCommand.f ^ var3_3;
                            var5_4 = ZkmStringPool.a("r", (long)5165141751619678663L, (long)var3_3);
                            v0 = var2_2;
                            if (var5_4 == false) break block12;
                            {
                                catch (NumberFormatException v1) {
                                    throw ZkmStringPool.a("r", (Object)v1, (long)5144140157045223882L, (long)var3_3);
                                }
                            }
                            try {
                                if (v0 != null) break block13;
                                return null;
                            }
                            catch (NumberFormatException v2) {
                                throw ZkmStringPool.a("r", (Object)v2, (long)5144140157045223882L, (long)var3_3);
                            }
                        }
                        v0 = var2_2.trim();
                    }
                    var6_5 = v0;
                    try {
                        v3 = var6_5.startsWith("#");
                        if (var5_4 == false) break block14;
                        if (v3 == 0) break block15;
                    }
                    catch (NumberFormatException v4) {
                        throw ZkmStringPool.a("r", (Object)v4, (long)5144140157045223882L, (long)var3_3);
                    }
                    var6_5 = var6_5.substring(1);
                }
                v3 = var6_5.length();
            }
            if (var5_4 == false) ** GOTO lbl45
            {
                catch (NumberFormatException v5) {
                    throw ZkmStringPool.a("r", (Object)v5, (long)5144140157045223882L, (long)var3_3);
                }
            }
            try {
                if (v3 == 6) break block16;
                return null;
            }
            catch (NumberFormatException v6) {
                throw ZkmStringPool.a("r", (Object)v6, (long)5144140157045223882L, (long)var3_3);
            }
        }
        try {
            v3 = Integer.parseInt(var6_5.substring(0, 2), 16);
lbl45:
            // 2 sources

            var7_6 = v3;
            var8_8 = Integer.parseInt(var6_5.substring(2, 4), 16);
            var9_9 = Integer.parseInt(var6_5.substring(4, 6), 16);
            return new int[]{var7_6, var8_8, var9_9};
        }
        catch (NumberFormatException var7_7) {
            return null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] var1_1) {
        block6: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (LiteralArgumentBuilder)var1_1[1];
            var4_3.then(ColorsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>"}).executes((Command)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$0(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((ColorsCommand)this)));
            v0 = new Object[2];
            v0[1] = ColorArgument.a(new Object[0]);
            v0[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
            var4_3.then(ColorsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>"}).then(ColorsCommand.a(v0).executes((Command)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$1(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((ColorsCommand)this))));
            v1 = new Object[2];
            v1[1] = StringArgumentType.word();
            v1[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
            v2 = new Object[2];
            v2[1] = StringArgumentType.greedyString();
            v2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
            var4_3.then(ColorsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>"}).then(ColorsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>"}).then(ColorsCommand.a(v1).then(ColorsCommand.a(v2).executes((Command)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$2(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((ColorsCommand)this))))));
            v3 = ZkmStringPool.a("r", (long)4598035099493132157L, (long)var2_2);
            v4 = new Object[2];
            v4[1] = StringArgumentType.word();
            v4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
            v5 = new Object[2];
            v5[1] = BoolArgumentType.bool();
            v5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
            v6 = new Object[2];
            v6[1] = BoolArgumentType.bool();
            v6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
            v7 = new Object[2];
            v7[1] = FloatArgumentType.floatArg((float)-3.0f, (float)3.0f);
            v7[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
            v8 = new Object[2];
            v8[1] = StringArgumentType.greedyString();
            v8[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
            var4_3.then(ColorsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>"}).then(ColorsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>"}).then(ColorsCommand.a(v4).then(ColorsCommand.a(v5).then(ColorsCommand.a(v6).then(ColorsCommand.a(v7).then(ColorsCommand.a(v8).executes((Command)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$3(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((ColorsCommand)this)))))))));
            var5_4 = v3;
            try {
                v9 = new Object[2];
                v9[1] = StringArgumentType.word();
                v9[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
                v10 = new Object[2];
                v10[1] = BoolArgumentType.bool();
                v10[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
                v11 = new Object[2];
                v11[1] = BoolArgumentType.bool();
                v11[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
                v12 = new Object[2];
                v12[1] = FloatArgumentType.floatArg((float)0.0f, (float)1.0f);
                v12[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
                v13 = new Object[2];
                v13[1] = FloatArgumentType.floatArg((float)-1.0f, (float)1.0f);
                v13[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
                v14 = new Object[2];
                v14[1] = FloatArgumentType.floatArg((float)0.05f, (float)10.0f);
                v14[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
                v15 = new Object[2];
                v15[1] = FloatArgumentType.floatArg((float)-10.0f, (float)10.0f);
                v15[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
                v16 = new Object[2];
                v16[1] = StringArgumentType.greedyString();
                v16[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>";
                var4_3.then(ColorsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>"}).then(ColorsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex.c>"}).then(ColorsCommand.a(v9).then(ColorsCommand.a(v10).then(ColorsCommand.a(v11).then(ColorsCommand.a(v12).then(ColorsCommand.a(v13).then(ColorsCommand.a(v14).then(ColorsCommand.a(v15).then(ColorsCommand.a(v16).executes((Command)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$4(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((ColorsCommand)this))))))))))));
                v17 = var5_4;
                if (var2_2 >= 0L) {
                    if (v17 == false) break block6;
                }
                ** GOTO lbl76
            }
            catch (NumberFormatException v18) {
                try {
                    throw ZkmStringPool.a("r", (Object)v18, (long)4461897361157901122L, (long)var2_2);
                }
                catch (NumberFormatException v19) {
                    throw ZkmStringPool.a("r", (Object)v19, (long)4461897361157901122L, (long)var2_2);
                }
            }
            {
                v17 = ZkmStringPool.a("r", (long)4331000886822620846L, (long)var2_2);
lbl76:
                // 2 sources

                ZkmStringPool.a("r", (boolean)(v17 == false), (long)4466115150430945147L, (long)var2_2);
            }
        }
    }

    private void a(String string, ClientComponent79 clientComponent79) {
        long l = f ^ 0x2555EA4CDB0FL;
        long l2 = l ^ 0x73C54E008CC9L;
        Object[] objectArray = new Object[3];
        objectArray[2] = l2;
        objectArray[1] = new Object[]{string, clientComponent79.toString()};
        objectArray[0] = " - (highlight)%s (default)%s";
        this.d(objectArray);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private /* synthetic */ int lambda$build$4(CommandContext commandContext) {
        int[] nArray;
        float f;
        float f2;
        float f3;
        float f4;
        boolean bl;
        boolean bl2;
        String string;
        long l;
        long l2;
        block17: {
            long l3;
            long l4;
            block16: {
                long l5 = l2 = ColorsCommand.f ^ 0x3EBB9ABB4BB1L;
                l4 = l5 ^ 0x6B28DD18CBADL;
                l = l5 ^ 0x682B3EF71C77L;
                l3 = l5 ^ 0x66AF48CBE0FCL;
                string = StringArgumentType.getString((CommandContext)commandContext, (String)"name");
                HashMap hashMap = Colors.x.y;
                synchronized (hashMap) {
                    block15: {
                        CallSite callSite = ZkmStringPool.a("r", (long)-2757706794526441208L, (long)l2);
                        try {
                            if (!Colors.x.y.containsKey(string)) break block15;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-2621393203050107593L, (long)l2);
                        }
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l4;
                        objectArray[1] = new Object[]{string};
                        objectArray[0] = "Color (highlight)%s(default) already exists";
                        this.f(objectArray);
                        return 1;
                    }
                }
                bl2 = BoolArgumentType.getBool((CommandContext)commandContext, (String)"hsb");
                bl = BoolArgumentType.getBool((CommandContext)commandContext, (String)"mirror");
                f4 = FloatArgumentType.getFloat((CommandContext)commandContext, (String)"angle");
                f3 = FloatArgumentType.getFloat((CommandContext)commandContext, (String)"spin");
                try {
                    if (!(f4 > 1.0f)) break block16;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-2621393203050107593L, (long)l2);
                }
                f4 /= 360.0f;
                f4 %= 1.0f;
            }
            f2 = FloatArgumentType.getFloat((CommandContext)commandContext, (String)"scale");
            f = FloatArgumentType.getFloat((CommandContext)commandContext, (String)"motion");
            String[] stringArray = StringArgumentType.getString((CommandContext)commandContext, (String)"colors").split(" ");
            Object[] objectArray = new Object[2];
            objectArray[1] = stringArray;
            objectArray[0] = l3;
            nArray = this.a(objectArray);
            try {
                if (nArray != null) break block17;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Invalid color format. Please use hex codes (e.g., #FF0000 or FF0000) or RGB values (e.g., 255 0 0).";
                this.f(objectArray2);
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-2621393203050107593L, (long)l2);
            }
            return 1;
        }
        LYr4ZbCryptoHelper lYr4ZbCryptoHelper = new LYr4ZbCryptoHelper(string);
        for (int i = 0; i < nArray.length; i += 3) {
            try {
                lYr4ZbCryptoHelper.e.add(new IntState5(nArray[i], nArray[i + 1], nArray[i + 2]));
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-2621393203050107593L, (long)l2);
            }
        }
        lYr4ZbCryptoHelper.g = bl2;
        lYr4ZbCryptoHelper.h = bl;
        lYr4ZbCryptoHelper.i = f4;
        lYr4ZbCryptoHelper.j = f3;
        lYr4ZbCryptoHelper.k = f2;
        lYr4ZbCryptoHelper.l = f;
        HashMap hashMap = Colors.x.y;
        synchronized (hashMap) {
            Colors.x.y.put(string, lYr4ZbCryptoHelper);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[]{string, lYr4ZbCryptoHelper.toString()};
        objectArray[0] = "Added color (highlight)%s (default)%s";
        this.d(objectArray);
        return 1;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private /* synthetic */ int lambda$build$3(CommandContext commandContext) {
        long l;
        long l2 = l = f ^ 0x638612166BB6L;
        long l3 = l2 ^ 0x361555B5EBAAL;
        long l4 = l2 ^ 0x3516B65A3C70L;
        long l5 = l2 ^ 0x3B92C066C0FBL;
        String string = StringArgumentType.getString((CommandContext)commandContext, (String)"name");
        HashMap hashMap2 = Colors.x.y;
        synchronized (hashMap2) {
            int[] nArray;
            float f;
            boolean bl;
            boolean bl2;
            block18: {
                block17: {
                    CallSite callSite;
                    block15: {
                        HashMap hashMap2;
                        block16: {
                            callSite = ZkmStringPool.a("r", (long)-450934502437478129L, (long)l);
                            try {
                                hashMap2 = Colors.x.y;
                                if (callSite != false) break block15;
                                if (!hashMap2.containsKey(string)) break block16;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-317031014679573200L, (long)l);
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = l3;
                            objectArray[1] = new Object[]{string};
                            objectArray[0] = "Color (highlight)%s(default) already exists";
                            this.f(objectArray);
                            return 1;
                        }
                        hashMap2 = hashMap2;
                    }
                    // ** MonitorExit[v1] (shouldn't be in output)
                    bl2 = BoolArgumentType.getBool((CommandContext)commandContext, (String)"hsb");
                    bl = BoolArgumentType.getBool((CommandContext)commandContext, (String)"mirror");
                    f = FloatArgumentType.getFloat((CommandContext)commandContext, (String)"speed");
                    String[] stringArray = StringArgumentType.getString((CommandContext)commandContext, (String)"colors").split(" ");
                    Object[] objectArray = new Object[2];
                    objectArray[1] = stringArray;
                    objectArray[0] = l5;
                    nArray = this.a(objectArray);
                    if (callSite != false) break block17;
                    {
                        catch (NumberFormatException numberFormatException) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-317031014679573200L, (long)l);
                        }
                    }
                    try {
                        if (nArray != null) break block18;
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = l3;
                        objectArray2[1] = new Object[0];
                        objectArray2[0] = "Invalid color format. Please use hex codes (e.g., #FF0000 or FF0000) or RGB values (e.g., 255 0 0).";
                        this.f(objectArray2);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-317031014679573200L, (long)l);
                    }
                }
                return 1;
            }
            ISO88591CryptoHelper2 iSO88591CryptoHelper2 = new ISO88591CryptoHelper2();
            for (int i = 0; i < nArray.length; i += 3) {
                try {
                    iSO88591CryptoHelper2.d.add(new IntState5(nArray[i], nArray[i + 1], nArray[i + 2]));
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-317031014679573200L, (long)l);
                }
            }
            iSO88591CryptoHelper2.e = bl2;
            iSO88591CryptoHelper2.f = bl;
            iSO88591CryptoHelper2.g = f;
            HashMap hashMap3 = Colors.x.y;
            synchronized (hashMap3) {
                Colors.x.y.put(string, iSO88591CryptoHelper2);
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l4;
            objectArray[1] = new Object[]{string, iSO88591CryptoHelper2.toString()};
            objectArray[0] = "Added color (highlight)%s (default)%s";
            this.d(objectArray);
            return 1;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private /* synthetic */ int lambda$build$2(CommandContext commandContext) {
        long l;
        long l2 = l = f ^ 0x311F60ADE5B6L;
        long l3 = l2 ^ 0x648C270E65AAL;
        long l4 = l2 ^ 0x678FC4E1B270L;
        long l5 = l2 ^ 0x690BB2DD4EFBL;
        String string = StringArgumentType.getString((CommandContext)commandContext, (String)"name");
        String[] stringArray = Colors.x.y;
        synchronized (Colors.x.y) {
            int[] nArray;
            block15: {
                block14: {
                    CallSite callSite;
                    block12: {
                        HashMap hashMap;
                        block13: {
                            callSite = ZkmStringPool.a("r", (long)8628237097452744463L, (long)l);
                            try {
                                hashMap = Colors.x.y;
                                if (callSite != false) break block12;
                                if (!hashMap.containsKey(string)) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)8474084969063744304L, (long)l);
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = l3;
                            objectArray[1] = new Object[]{string};
                            objectArray[0] = "Color (highlight)%s(default) already exists";
                            this.f(objectArray);
                            // ** MonitorExit[var12_7] (shouldn't be in output)
                            return 1;
                        }
                        hashMap = stringArray;
                    }
                    // ** MonitorExit[v1] (shouldn't be in output)
                    stringArray = StringArgumentType.getString((CommandContext)commandContext, (String)"color").split(" ");
                    Object[] objectArray = new Object[2];
                    objectArray[1] = stringArray;
                    objectArray[0] = l5;
                    nArray = this.a(objectArray);
                    if (callSite != false) break block14;
                    {
                        catch (NumberFormatException numberFormatException) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)8474084969063744304L, (long)l);
                        }
                    }
                    try {
                        if (nArray != null) break block15;
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = l3;
                        objectArray2[1] = new Object[0];
                        objectArray2[0] = "Invalid color format. Please use hex codes (e.g., #FF0000 or FF0000) or RGB values (e.g., 255 0 0).";
                        this.f(objectArray2);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)8474084969063744304L, (long)l);
                    }
                }
                return 1;
            }
            IntState5 intState5 = new IntState5(nArray[0], nArray[1], nArray[2]);
            HashMap hashMap = Colors.x.y;
            synchronized (hashMap) {
                Colors.x.y.put(string, intState5);
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l4;
            objectArray[1] = new Object[]{string, intState5.toString()};
            objectArray[0] = "Added color (highlight)%s (default)%s";
            this.d(objectArray);
            return 1;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private /* synthetic */ int lambda$build$1(CommandContext var1_1) {
        v0 = var2_2 = ColorsCommand.f ^ 84064997768170L;
        var4_3 = v0 ^ 88292632721188L;
        var6_4 = v0 ^ 29567831518252L;
        var8_5 = v0 ^ 28482880404470L;
        var11_6 = (String)var1_1.getArgument("color", String.class);
        var12_7 = Colors.x.y;
        synchronized (var12_7) {
            block11: {
                block10: {
                    var10_8 = ZkmStringPool.a("r", (long)-1510835408384500383L, (long)var2_2);
                    if (var10_8 == false) break block10;
                    {
                        catch (NumberFormatException v1) {
                            throw ZkmStringPool.a("r", (Object)v1, (long)-1457615924092986004L, (long)var2_2);
                        }
                    }
                    try {
                        v2 = new Object[2];
                        v2[1] = var4_3;
                        v2[0] = var11_6;
                        if (ZkmStringPool.a("\u00fd", (Object)Colors.x, (Object)v2, (long)-1466126636028035611L, (long)var2_2) == false) ** GOTO lbl34
                        v3 = new Object[3];
                        v3[2] = var6_4;
                        v3[1] = new Object[]{var11_6};
                        v3[0] = "Deleted color (highlight)%s";
                        this.d(v3);
                    }
                    catch (NumberFormatException v4) {
                        throw ZkmStringPool.a("r", (Object)v4, (long)-1457615924092986004L, (long)var2_2);
                    }
                }
                try {
                    if (var10_8 != false) break block11;
lbl34:
                    // 2 sources

                    v5 = new Object[3];
                    v5[2] = var8_5;
                    v5[1] = new Object[]{var11_6};
                    v5[0] = "Could not delete color (highlight)%s, as it does not exist";
                    this.f(v5);
                }
                catch (NumberFormatException v6) {
                    throw ZkmStringPool.a("r", (Object)v6, (long)-1457615924092986004L, (long)var2_2);
                }
            }
        }
        return 1;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        var2_2 = ColorsCommand.f ^ 106247922135576L;
        var4_3 = var2_2 ^ 59585723655646L;
        var7_4 = Colors.x.y;
        synchronized (var7_4) {
            block11: {
                block10: {
                    var6_5 = ZkmStringPool.a("r", (long)-6911910169517393759L, (long)var2_2);
                    var8_6 = Colors.x.y;
                    v0 = var8_6;
                    if (var6_5 != false) break block10;
                    {
                        catch (NumberFormatException v1) {
                            throw ZkmStringPool.a("r", (Object)v1, (long)-6757740442567027554L, (long)var2_2);
                        }
                    }
                    try {
                        if (v0.isEmpty()) ** GOTO lbl31
                        v2 = new Object[3];
                        v2[2] = var4_3;
                        v2[1] = new Object[]{var8_6.size()};
                        v2[0] = "Colors (%d):";
                        this.d(v2);
                        v0 = var8_6;
                    }
                    catch (NumberFormatException v3) {
                        throw ZkmStringPool.a("r", (Object)v3, (long)-6757740442567027554L, (long)var2_2);
                    }
                }
                try {
                    v0.forEach((BiConsumer<String, ClientComponent79>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, a(java.lang.String dev.boze.client.gui.components.ClientComponent79 ), (Ljava/lang/String;Ldev/boze/client/gui/components/ClientComponent79;)V)((ColorsCommand)this));
                    if (var6_5 == false) break block11;
lbl31:
                    // 2 sources

                    v4 = new Object[3];
                    v4[2] = var4_3;
                    v4[1] = new Object[0];
                    v4[0] = "No custom colors";
                    this.d(v4);
                }
                catch (NumberFormatException v5) {
                    throw ZkmStringPool.a("r", (Object)v5, (long)-6757740442567027554L, (long)var2_2);
                }
            }
        }
        return 1;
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

