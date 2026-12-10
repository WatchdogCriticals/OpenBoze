/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.Files
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.google.gson.JsonPrimitive
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.settings;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.FileHelper3;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.ItemHelper8;
import dev.boze.client.utils.ItemHelper9;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.lang.invoke.CallSite;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class KitListOption
extends OptionBase
implements MinecraftAccessor {
    private String n;
    private final String o;
    private HashMap p = null;
    private static final long q = 26554800738704L;
    private static final Map t = new HashMap(13);
    private static final long u;

    public KitListOption(String string, String string2, String string3) {
        super(string, string3);
        this.n = string2;
        this.o = string2;
    }

    @Override
    public HashMap a(Object[] objectArray) {
        return this.p;
    }

    @Override
    public String b(Object[] objectArray) {
        return this.n;
    }

    @Override
    public String c(Object[] objectArray) {
        this.n = this.o;
        return this.n;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String a(String var1_1) {
        var2_2 = KitListOption.q ^ 122993502492037L;
        var4_3 = var2_2 ^ 64077658883192L;
        v0 = new Object[4];
        v0[3] = var4_3;
        v0[2] = ".json";
        v0[1] = var1_1;
        v0[0] = GETFileHelper.e;
        var7_4 = FileHelper3.a(v0);
        var6_5 = ZkmStringPool.a("r", (long)-9010300419873290455L, (long)var2_2);
        v1 = var7_4;
        {
            catch (Throwable v2) {
                throw ZkmStringPool.a("r", (Object)v2, (long)-9202423469632631083L, (long)var2_2);
            }
        }
        try {
            if (v1 == null) {
                return this.n;
            }
        }
        catch (Throwable v3) {
            throw ZkmStringPool.a("r", (Object)v3, (long)-9202423469632631083L, (long)var2_2);
        }
        try {
            var8_6 = Files.newBufferedReader(var7_4.toPath());
            var9_8 = new JsonParser().parse((Reader)var8_6).getAsJsonObject();
            this.p = new HashMap<K, V>();
            var10_10 = var9_8.keySet().iterator();
            while (var10_10.hasNext()) {
                var11_12 = (String)var10_10.next();
            }
            ** GOTO lbl39
            {
                try {
                    this.p.put(var11_12, var9_8.get(var11_12).getAsInt());
                    continue;
                }
                catch (Throwable v4) {
                    throw ZkmStringPool.a("r", (Object)v4, (long)-9202423469632631083L, (long)var2_2);
lbl39:
                    // 1 sources

                    this.n = var1_1;
                    var10_10 = this.n;
                    try {
                        if (var8_6 == null) return var10_10;
                    }
                    catch (Throwable v5) {
                        throw ZkmStringPool.a("r", (Object)v5, (long)-9202423469632631083L, (long)var2_2);
                    }
                    var8_6.close();
                    return var10_10;
                    catch (Throwable var9_9) {
                        try {
                            if (var8_6 == null) throw var9_9;
                        }
                        catch (Throwable v6) {
                            throw ZkmStringPool.a("r", (Object)v6, (long)-9202423469632631083L, (long)var2_2);
                        }
                        try {
                            var8_6.close();
                            throw var9_9;
                        }
                        catch (Throwable var10_11) {
                            var9_9.addSuppressed(var10_11);
                        }
                        throw var9_9;
                        break;
                    }
                }
            }
        }
        catch (Exception var8_7) {
            return this.n;
        }
    }

    @Override
    public boolean g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.string();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>";
        literalArgumentBuilder.then(KitListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>"}).then(KitListOption.a(objectArray2).executes(commandContext -> {
            long l;
            long l2 = l = q ^ 0x4C1A86250071L;
            long l3 = l2 ^ 0x957090C2A85L;
            long l4 = l2 ^ 0x217EFD450626L;
            long l5 = l2 ^ 0x571598AEF3B5L;
            long l6 = l2 ^ 0x31D3F50B6FB6L;
            JsonObject jsonObject = new JsonObject();
            CallSite callSite = ZkmStringPool.a("r", (long)1657562464872944349L, (long)l);
            block20: for (int i = 0; i < KitListOption.l.player.getInventory().getContainerSize(); ++i) {
                boolean bl;
                ItemStack itemStack = KitListOption.l.player.getInventory().getItem(i);
                try {
                    if (itemStack.isEmpty()) {
                        continue;
                    }
                }
                catch (Throwable throwable) {
                    throw ZkmStringPool.a("r", (Object)throwable, (long)1566776969645251361L, (long)l);
                }
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l6;
                    objectArray[0] = itemStack;
                    bl = ItemHelper9.a(objectArray);
                }
                catch (Throwable throwable) {
                    throw ZkmStringPool.a("r", (Object)throwable, (long)1566776969645251361L, (long)l);
                }
                if (bl) continue;
                Object[] objectArray = new Object[2];
                objectArray[1] = l3;
                objectArray[0] = itemStack;
                String string = ItemHelper8.a(objectArray);
                try {
                    if (string == null) continue;
                }
                catch (Throwable throwable) {
                    throw ZkmStringPool.a("r", (Object)throwable, (long)1566776969645251361L, (long)l);
                }
                for (int j = 0; j <= (int)u; ++j) {
                    String string2;
                    JsonObject jsonObject2;
                    boolean bl2;
                    try {
                        bl2 = jsonObject.has(string + ">" + j);
                    }
                    catch (Throwable throwable) {
                        throw ZkmStringPool.a("r", (Object)throwable, (long)1566776969645251361L, (long)l);
                    }
                    try {
                        if (bl2) continue;
                        jsonObject2 = jsonObject;
                        string2 = string + ">" + j;
                    }
                    catch (Throwable throwable) {
                        throw ZkmStringPool.a("r", (Object)throwable, (long)1566776969645251361L, (long)l);
                    }
                    try {
                        jsonObject2.add(string2, (JsonElement)new JsonPrimitive((Number)i));
                        continue block20;
                    }
                    catch (Throwable throwable) {
                        throw ZkmStringPool.a("r", (Object)throwable, (long)1566776969645251361L, (long)l);
                    }
                }
            }
            try {
                BufferedWriter bufferedWriter = Files.newBufferedWriter(new File(GETFileHelper.e, (String)commandContext.getArgument("title", String.class) + ".json").toPath(), new OpenOption[0]);
                try {
                    new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement)jsonObject, (Appendable)bufferedWriter);
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l5;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "Saved kit " + (String)commandContext.getArgument("title", String.class);
                    ChatImpl.c(objectArray);
                    if (bufferedWriter == null) return 1;
                }
                catch (Throwable throwable) {
                    try {
                        if (bufferedWriter == null) throw throwable;
                    }
                    catch (Throwable throwable2) {
                        throw ZkmStringPool.a("r", (Object)throwable2, (long)1566776969645251361L, (long)l);
                    }
                    try {
                        bufferedWriter.close();
                        throw throwable;
                    }
                    catch (Throwable throwable3) {
                        throwable.addSuppressed(throwable3);
                    }
                    throw throwable;
                }
                bufferedWriter.close();
                return 1;
            }
            catch (IOException iOException) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l4;
                objectArray[0] = "Error saving kit " + (String)commandContext.getArgument("title", String.class);
                ChatImpl.h(objectArray);
            }
            return 1;
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.string();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>";
        literalArgumentBuilder.then(KitListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>"}).then(KitListOption.a(objectArray3).executes(this::lambda$build$1)));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringArgumentType.string();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>";
        literalArgumentBuilder.then(KitListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>"}).then(KitListOption.a(objectArray4).executes(commandContext -> {
            Object object;
            long l;
            block7: {
                block8: {
                    long l2;
                    long l3 = l2 = q ^ 0x3E8E242E1FDDL;
                    long l4 = l3 ^ 0x25813AA5EC19L;
                    l = l3 ^ 0x5B14265F8119L;
                    File file = new File(GETFileHelper.e, (String)commandContext.getArgument("title", String.class) + ".json");
                    CallSite callSite = ZkmStringPool.a("r", (long)768242659834474577L, (long)l2);
                    
                    object = file;
                    if (callSite == false) break block7;
                
                    {
                        if (!((File)object).exists()) break block8;
                    }
                    file.delete();
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l4;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "Deleted kit " + (String)commandContext.getArgument("title", String.class);
                    ChatImpl.c(objectArray);
                    return 1;
                }
                object = commandContext.getArgument("title", String.class);
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = new Object[0];
            objectArray[1] = l;
            objectArray[0] = "Kit " + (String)object + " does not exist";
            ChatImpl.f(objectArray);
            return 1;
        })));
        literalArgumentBuilder.then(KitListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>"}).executes(commandContext -> {
            long l = q ^ 0x6C093F605FBDL;
            long l2 = l ^ 0x770621EBAC79L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Kits: " + GETFileHelper.e.listFiles().length;
            ChatImpl.c(objectArray);
            File[] fileArray = GETFileHelper.e.listFiles();
            int n = fileArray.length;
            CallSite callSite = ZkmStringPool.a("r", (long)5388849595569827889L, (long)l);
            for (int i = 0; i < n; ++i) {
                File file = fileArray[i];
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l2;
                objectArray2[1] = new Object[0];
                objectArray2[0] = " - (highlight)" + com.google.common.io.Files.getNameWithoutExtension((String)file.getName());
                ChatImpl.c(objectArray2);
                if (callSite != false) continue;
            }
            return 1;
        }));
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putString("Value", this.n);
        return compoundTag;
    }

    public String d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        compoundTag.getString("Value").ifPresent(this::a);
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x4B7F8313AE7FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = compoundTag;
        objectArray2[0] = l2;
        return this.d(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.c(new Object[0]);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.b(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$1(CommandContext var1_1) {
        block13: {
            block12: {
                v0 = var2_2 = KitListOption.q ^ 106190979119084L;
                var4_3 = v0 ^ 15328620229051L;
                var6_4 = v0 ^ 135908286088232L;
                var8_5 = v0 ^ 5559867091240L;
                var11_6 = new File(GETFileHelper.e, (String)var1_1.getArgument("title", String.class) + ".json");
                var10_7 = ZkmStringPool.a("r", (long)-6873068309714672320L, (long)var2_2);
                
                if (var11_6.exists()) {
                }
                ** GOTO lbl44
            
                var12_8 = this.a((String)var1_1.getArgument("title", String.class));
                
                v2 = var12_8;
            
                {
                    if (!v2.equals(var1_1.getArgument("title", String.class))) break block12;
                }
                v6 = new Object[3];
                v6[2] = var6_4;
                v6[1] = new Object[0];
                v6[0] = "Loaded kit " + (String)var1_1.getArgument("title", String.class);
                ChatImpl.c(v6);
                break block13;
            }
            v7 = new Object[3];
            v7[2] = new Object[0];
            v7[1] = var4_3;
            v7[0] = "Error loading kit " + (String)var1_1.getArgument("title", String.class);
            ChatImpl.h(v7);
        }
        
        return 1;
lbl44:
        // 1 sources

        v8 = var1_1.getArgument("title", String.class);
    
        v10 = new Object[3];
        v10[2] = new Object[0];
        v10[1] = var8_5;
        v10[0] = "Kit " + (String)v8 + " does not exist";
        ChatImpl.f(v10);
        return 1;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = q ^ 0x2B77D560DBD6L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -2958682264339459569L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                u = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String b(byte[] byArray) {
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

