/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.commands.SharedSuggestionProvider
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.world.item.Item
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.settings.ItemListOption2;
import dev.boze.client.systems.modules.misc.AutoCraft;
import dev.boze.client.utils.data.ClientData32;
import dev.boze.client.utils.data.DataRecord16;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

public class AutoCraftCommand
extends ClientComponent4 {
    private static final long f = 6358976603715L;
    private static final Map i = new HashMap(13);
    private static final long k;

    public AutoCraftCommand() {
        super("autocraft", "AutoCraft", "Set item to craft", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eo.c>";
        literalArgumentBuilder.then(AutoCraftCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eo.c>"}).then(AutoCraftCommand.a(objectArray2).suggests(AutoCraftCommand::a).executes(this::lambda$build$0)));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.greedyString();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eo.c>";
        literalArgumentBuilder.then(AutoCraftCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eo.c>"}).then(AutoCraftCommand.a(objectArray3).suggests(AutoCraftCommand::a).executes(commandContext -> {
            String string;
            AutoCraftCommand autoCraftCommand;
            Item item;
            DataRecord16 dataRecord16;
            long l;
            long l2;
            long l3;
            long l4;
            block7: {
                Item item2;
                block8: {
                    long l5 = l4 = f ^ 0x32292B05B2DAL;
                    l3 = l5 ^ 0x20D9309BD37CL;
                    long l6 = l5 ^ 0x724DEF28B72AL;
                    long l7 = l5 ^ 0x50AC9F110067L;
                    l2 = l5 ^ 0x53AF7CFED7BDL;
                    long l8 = l5 ^ 0x3BD2D265F1FBL;
                    l = l5 ^ 0x350477D95E47L;
                    Object[] objectArray = new Object[3];
                    objectArray[2] = 1;
                    objectArray[1] = StringArgumentType.getString((CommandContext)commandContext, (String)"item");
                    objectArray[0] = l6;
                    dataRecord16 = AutoCraftCommand.a(objectArray);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l8;
                    objectArray2[0] = dataRecord16.a;
                    item2 = ItemListOption2.a(objectArray2);
                    CallSite callSite = ZkmStringPool.a("r", (long)1328724395658300098L, (long)l4);
                    try {
                        item = item2;
                        if (callSite != false) break block7;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)1437323277592246664L, (long)l4);
                        }
                        catch (NumberFormatException numberFormatException2) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)1437323277592246664L, (long)l4);
                        }
                    }
                    {
                        if (item != null) break block8;
                    }
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l7;
                    objectArray3[1] = new Object[0];
                    objectArray3[0] = "Item not found: " + dataRecord16.a;
                    this.f(objectArray3);
                    return 0;
                }
                item = item2;
            }
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)item.getDefaultInstance().getHoverName(), (long)1169786471228708108L, (long)l4);
            Object[] objectArray = new Object[3];
            objectArray[2] = dataRecord16.b;
            objectArray[1] = callSite;
            objectArray[0] = l;
            boolean bl = AutoCraft.x.C.h(objectArray);
            try {
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l3;
                ZkmStringPool.a("\u00fd", (Object)AutoCraft.x, (Object)objectArray4, (long)1283250602564813104L, (long)l4);
                autoCraftCommand = this;
                string = bl ? "Added " : "Updated ";
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)1437323277592246664L, (long)l4);
            }
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l2;
            objectArray5[1] = new Object[0];
            objectArray5[0] = string + (String)((Object)callSite) + " x" + dataRecord16.b + " in the craft list";
            autoCraftCommand.d(objectArray5);
            return 1;
        })));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringArgumentType.greedyString();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eo.c>";
        literalArgumentBuilder.then(AutoCraftCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eo.c>"}).then(AutoCraftCommand.a(objectArray4).suggests(AutoCraftCommand::a).executes(this::lambda$build$2)));
        literalArgumentBuilder.then(AutoCraftCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eo.c>"}).executes(commandContext -> {
            List list;
            CallSite callSite;
            long l;
            block6: {
                List list2;
                block7: {
                    long l2 = f ^ 0xB1D3B6367D1L;
                    l = l2 ^ 0x6A9B6C9802B6L;
                    list2 = AutoCraft.x.C.a(new Object[0]);
                    callSite = ZkmStringPool.a("r", (long)-4210268289124207621L, (long)l2);
                    try {
                        list = list2;
                        if (callSite == false) break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-4109151120265319293L, (long)l2);
                        }
                        catch (NumberFormatException numberFormatException2) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)-4109151120265319293L, (long)l2);
                        }
                    }
                    {
                        if (!list.isEmpty()) break block7;
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "Craft list is empty";
                    this.d(objectArray);
                    return 1;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "Craft list (" + list2.size() + "):";
                this.d(objectArray);
                list = list2;
            }
            for (ClientData32 clientData32 : list) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = " - " + clientData32.bB() + " x" + clientData32.bC();
                this.d(objectArray);
                if (callSite != false) continue;
            }
            return 1;
        }));
        literalArgumentBuilder.then(AutoCraftCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eo.c>"}).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x5D6E02D9C2EDL;
            long l3 = l2 ^ 0x7AEB6574B855L;
            long l4 = l2 ^ 0x3CE85522A78AL;
            AutoCraft.x.A.d(new Object[]{""});
            Object[] objectArray = new Object[2];
            objectArray[1] = l3;
            objectArray[0] = 0;
            AutoCraft.x.B.c(objectArray);
            AutoCraft.x.C.b(new Object[0]);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l4;
            objectArray2[1] = new Object[0];
            objectArray2[0] = "Cleared AutoCraft item and craft list";
            this.d(objectArray2);
            return 1;
        }));
    }

    private static CompletableFuture a(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest((Iterable)BuiltInRegistries.ITEM.stream().map(item -> {
            long l = f ^ 0x33B073E97C3L;
            return ZkmStringPool.a("\u00fd", (Object)item.getDefaultInstance().getHoverName(), (long)3828864023879626773L, (long)l);
        }).collect(Collectors.toList()), (SuggestionsBuilder)suggestionsBuilder);
    }

    private static DataRecord16 a(Object[] objectArray) {
        String string;
        int n;
        block6: {
            long l = (Long)objectArray[0];
            String string2 = (String)objectArray[1];
            int n2 = (Integer)objectArray[2];
            l = f ^ l;
            string2 = string2.trim();
            CallSite callSite = ZkmStringPool.a("r", (long)139701736161687449L, (long)l);
            n = n2;
            string = string2;
            int n3 = string2.lastIndexOf((int)k);
            if (n3 != -1) {
                String string3 = string2.substring(n3 + 1);
                try {
                    int n4;
                    block5: {
                        int n5 = Integer.parseInt(string3);
                        try {
                            n4 = n5;
                            if (callSite == false) break block5;
                            if (n4 <= 0) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)187764024332200161L, (long)l);
                        }
                        n4 = n5;
                    }
                    n = n4;
                    string = string2.substring(0, n3).trim();
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
        return new DataRecord16(string, n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$2(CommandContext var1_1) {
        block11: {
            block12: {
                block10: {
                    block9: {
                        v0 = var2_2 = AutoCraftCommand.f ^ 2356716179506L;
                        var4_3 = v0 ^ 109551206561109L;
                        var6_4 = v0 ^ 106244659454607L;
                        var8_5 = v0 ^ 13053720220435L;
                        var11_6 = StringArgumentType.getString((CommandContext)var1_1, (String)"item").trim();
                        var10_7 = ZkmStringPool.a("r", (long)-5721643273565149142L, (long)var2_2);
                        v1 = new Object[2];
                        v1[1] = var8_5;
                        v1[0] = var11_6;
                        var12_8 = ItemListOption2.a(v1);
                        try {
                            v2 = var12_8;
                            if (var10_7 != false) break block9;
                            if (v2 == null) break block10;
                        }
                        catch (NumberFormatException v3) {
                            throw ZkmStringPool.a("r", (Object)v3, (long)-5685137115009541280L, (long)var2_2);
                        }
                        v2 = var12_8;
                    }
                    v4 = ZkmStringPool.a("\u00fd", (Object)v2.getDefaultInstance().getHoverName(), (long)-5560860783189182492L, (long)var2_2);
                    break block12;
                }
                v4 = var11_6;
            }
            var13_9 = v4;
            try {
                if (var10_7 != false) break block11;
            }
            catch (NumberFormatException v5) {
                try {
                    throw ZkmStringPool.a("r", (Object)v5, (long)-5685137115009541280L, (long)var2_2);
                }
                catch (NumberFormatException v6) {
                    throw ZkmStringPool.a("r", (Object)v6, (long)-5685137115009541280L, (long)var2_2);
                }
            }
            {
                if (!AutoCraft.x.C.i(new Object[]{var13_9})) ** GOTO lbl46
            }
            v7 = new Object[3];
            v7[2] = var4_3;
            v7[1] = new Object[0];
            v7[0] = "Removed " + var13_9 + " from the craft list";
            this.d(v7);
        }
        try {
            if (var10_7 == false) return 1;
lbl46:
            // 2 sources

            v8 = new Object[3];
            v8[2] = var6_4;
            v8[1] = new Object[0];
            v8[0] = var13_9 + " is not in the craft list";
            this.f(v8);
            return 1;
        }
        catch (NumberFormatException v9) {
            throw ZkmStringPool.a("r", (Object)v9, (long)-5685137115009541280L, (long)var2_2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block14: {
            block12: {
                block13: {
                    v0 = var2_2 = AutoCraftCommand.f ^ 16934714352L;
                    var4_3 = v0 ^ 43459009200456L;
                    var6_4 = v0 ^ 17907499815667L;
                    var8_5 = v0 ^ 70812020129280L;
                    var10_6 = v0 ^ 108328830601549L;
                    var12_7 = v0 ^ 107226653548183L;
                    var14_8 = v0 ^ 10960890984657L;
                    v1 = new Object[3];
                    v1[2] = 0;
                    v1[1] = StringArgumentType.getString((CommandContext)var1_1, (String)"item");
                    v1[0] = var8_5;
                    var17_9 = AutoCraftCommand.a(v1);
                    v2 = new Object[2];
                    v2[1] = var14_8;
                    v2[0] = var17_9.a;
                    var18_10 = ItemListOption2.a(v2);
                    var16_11 = ZkmStringPool.a("r", (long)-7371525820446625830L, (long)var2_2);
                    try {
                        v3 = var18_10;
                        if (var16_11 == false) break block12;
                    }
                    catch (NumberFormatException v4) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v4, (long)-7288979458815446878L, (long)var2_2);
                        }
                        catch (NumberFormatException v5) {
                            throw ZkmStringPool.a("r", (Object)v5, (long)-7288979458815446878L, (long)var2_2);
                        }
                    }
                    {
                        if (v3 != null) break block13;
                    }
                    v6 = new Object[3];
                    v6[2] = var10_6;
                    v6[1] = new Object[0];
                    v6[0] = "Item not found: " + var17_9.a;
                    this.f(v6);
                    return 0;
                }
                v3 = var18_10;
            }
            var19_12 = ZkmStringPool.a("\u00fd", (Object)v3.getDefaultInstance().getHoverName(), (long)-7416908844455715802L, (long)var2_2);
            try {
                AutoCraft.x.A.d(new Object[]{var19_12});
                v7 = new Object[2];
                v7[1] = var4_3;
                v7[0] = var17_9.b;
                AutoCraft.x.B.c(v7);
                v8 = new Object[1];
                v8[0] = var6_4;
                ZkmStringPool.a("\u00fd", (Object)AutoCraft.x, (Object)v8, (long)-7231422998589002392L, (long)var2_2);
                if (var16_11 == false) break block14;
            }
            catch (NumberFormatException v9) {
                try {
                    throw ZkmStringPool.a("r", (Object)v9, (long)-7288979458815446878L, (long)var2_2);
                }
                catch (NumberFormatException v10) {
                    throw ZkmStringPool.a("r", (Object)v10, (long)-7288979458815446878L, (long)var2_2);
                }
            }
            {
                if (var17_9.b <= 0) ** GOTO lbl74
            }
            v11 = new Object[3];
            v11[2] = var12_7;
            v11[1] = new Object[0];
            v11[0] = "Set AutoCraft item to " + (String)var19_12 + " x" + var17_9.b;
            this.d(v11);
        }
        try {
            if (var16_11 != false) return 1;
lbl74:
            // 2 sources

            v12 = new Object[3];
            v12[2] = var12_7;
            v12[1] = new Object[0];
            v12[0] = "Set AutoCraft item to " + (String)var19_12 + " (unlimited)";
            this.d(v12);
            return 1;
        }
        catch (NumberFormatException v13) {
            throw ZkmStringPool.a("r", (Object)v13, (long)-7288979458815446878L, (long)var2_2);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = f ^ 0x6DF9816BFAAFL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 4882887592672397872L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                k = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

