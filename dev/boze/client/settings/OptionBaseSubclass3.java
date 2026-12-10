/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.nbt.CompoundTag
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.settings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.command.arguments.ArgumentTypeImpl2;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.AccountComponent1;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.AccountsUuidHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class OptionBaseSubclass3
extends OptionBase
implements MinecraftAccessor {
    private String n;
    private final String o;
    private static final long p = 23895984418489L;
    private static final Map s = new HashMap(13);

    public OptionBaseSubclass3(String string, String string2, long l, int n) {
        long l2 = (l << 32 | (long)n << 32 >>> 32) ^ p;
        super(string, string2);
        try {
            this.n = OptionBaseSubclass3.l.getUser().getName();
        }
        catch (Exception exception) {
            try {
                if (OptionBaseSubclass3.l.player != null) {
                    this.n = ZkmStringPool.a("\u00fd", (Object)OptionBaseSubclass3.l.player.getName(), (long)6135012077166481428L, (long)l2);
                }
            }
            catch (Exception exception2) {
                throw ZkmStringPool.a("r", (Object)exception2, (long)6281170867586370060L, (long)l2);
            }
        }
        this.o = this.n;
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

    public String d(Object[] objectArray) {
        String string = (String)objectArray[0];
        this.n = string;
        return string;
    }

    @Override
    public boolean g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ArgumentTypeImpl2.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ro.g>";
        literalArgumentBuilder.then(OptionBaseSubclass3.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ro.g>"}).then(OptionBaseSubclass3.a(objectArray2).executes(OptionBaseSubclass3::lambda$build$0)));
        literalArgumentBuilder.then(OptionBaseSubclass3.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ro.g>"}).executes(commandContext -> {
            String string;
            long l;
            block13: {
                block14: {
                    boolean bl;
                    long l2;
                    long l3 = l2 = p ^ 0xFD6CF76BC18L;
                    long l4 = l3 ^ 0x32D0D151F919L;
                    l = l3 ^ 0x6F2FC6C80566L;
                    long l5 = l3 ^ 0x1944A323F0F5L;
                    String string2 = GLFW.glfwGetClipboardString((long)l.getWindow().handle());
                    CallSite callSite = ZkmStringPool.a("r", (long)1604799228813126845L, (long)l2);
                    
                    string = string2;
                    if (callSite == false) break block13;
                
                    {
                        if (string == null || string2.length() <= 0) break block14;
                    }
                    byte[] byArray = Base64.getDecoder().decode(string2);
                    String string3 = new String(byArray);
                    AccountsUuidHelper accountsUuidHelper = new AccountsUuidHelper(string3);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    bl = accountsUuidHelper.a(objectArray);
                
                    {
                        if (!bl) break block14;
                    }
                    ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)1685955437596166754L, (long)l2))).a(new Object[]{accountsUuidHelper});
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l5;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "Added account " + accountsUuidHelper.a() + " from clipboard";
                    ChatImpl.c(objectArray);
                    return 1;
                }
                string = "Unable to add account from clipboard";
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = new Object[0];
            objectArray[1] = l;
            objectArray[0] = string;
            ChatImpl.h(objectArray);
            return 1;
        }));
        literalArgumentBuilder.then(OptionBaseSubclass3.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ro.g>"}).executes(commandContext -> {
            long l = p ^ 0x613AF8CBE6EAL;
            long l2 = l ^ 0x77A8949EAA07L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Accounts: " + ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)5591176492411490448L, (long)l))).a(new Object[0]);
            ChatImpl.c(objectArray);
            ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)5591176492411490448L, (long)l))).a(new Object[0]).forEach(clientComponent82 -> {
                long l = p ^ 0x5B61717684B3L;
                long l2 = l ^ 0x757B9D2ECEC8L;
                Object[] objectArray = new Object[4];
                objectArray[3] = new Object[]{clientComponent82.a()};
                objectArray[2] = " - (highlight)%s";
                objectArray[1] = "AltManager";
                objectArray[0] = l2;
                ChatImpl.d(objectArray);
            });
            return 1;
        }));
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return compoundTag;
    }

    public String e(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        return "";
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return this.e(new Object[]{compoundTag});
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
     * Unable to fully structure code
     */
    private static /* synthetic */ int lambda$build$0(CommandContext var0) {
        block6: {
            block5: {
                v0 = var1_1 = OptionBaseSubclass3.p ^ 60964140231281L;
                var3_2 = v0 ^ 11494671216496L;
                var5_3 = v0 ^ 37246991951516L;
                var7_4 = v0 ^ 104956673854364L;
                v1 = new Object[2];
                v1[1] = "account";
                v1[0] = var0;
                var10_5 = ArgumentTypeImpl2.b(v1);
                var9_6 = ZkmStringPool.a("r", (long)-9210885149592339756L, (long)var1_1);
                
                v2 = var10_5;
                if (var9_6 == false) break block5;
                if (v2 instanceof AccountsUuidHelper) {
                }
                ** GOTO lbl34
            
                v4 = new Object[1];
                v4[0] = var3_2;
                var10_5.a(v4);
                v5 = new Object[3];
                v5[2] = var5_3;
                v5[1] = new Object[0];
                v5[0] = "Copied account token to clipboard";
                ChatImpl.c(v5);
                var11_7 = Base64.getEncoder().encodeToString(var10_5.a().getBytes());
                
                GLFW.glfwSetClipboardString((long)OptionBaseSubclass3.l.getWindow().handle(), (CharSequence)var11_7);
                break block6;
lbl34:
                // 1 sources

                v2 = var10_5;
            
            }
            v7 = new Object[3];
            v7[2] = new Object[0];
            v7[1] = var7_4;
            v7[0] = v2.a() + " is not a microsoft account";
            ChatImpl.f(v7);
        }
        return 1;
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

