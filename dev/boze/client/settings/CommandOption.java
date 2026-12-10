/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.settings;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.command.arguments.ConfigArgument2;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ConfigProfileMode;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.MainProfileTaskHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.VersionInfo;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class CommandOption
extends OptionBase
implements MinecraftAccessor {
    public final HashSet n;
    public final String o;
    private String p;
    private final String q;
    private static final long r = 97220465936787L;
    private static final Map u = new HashMap(13);

    public CommandOption(HashSet hashSet, String string, String string2, String string3, String string4) {
        super(string2, string4);
        this.p = string3;
        this.q = string3;
        this.n = hashSet;
        this.o = string;
    }

    @Override
    public String b(Object[] objectArray) {
        return this.p;
    }

    @Override
    public String c(Object[] objectArray) {
        return this.p;
    }

    public String d(Object[] objectArray) {
        String string = (String)objectArray[0];
        this.p = string;
        return this.p;
    }

    private void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = (l = r ^ l) ^ 0x75758BEF6EBCL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - " + this.a;
        objectArray2[0] = l2;
        ChatImpl.d(objectArray2);
    }

    private void i(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = r ^ l) ^ 0x57F4B8DD8525L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - " + this.a;
        objectArray2[0] = l2;
        ChatImpl.g(objectArray2);
    }

    private void j(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = r ^ l) ^ 0x3E41169EACD6L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - " + this.a;
        objectArray2[0] = l2;
        ChatImpl.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
            long l2 = l ^ 0x6EB618ECFFC3L;
            CallSite callSite = ZkmStringPool.a("r", (long)6845600204090467832L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            literalArgumentBuilder.then(CommandOption.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(CommandOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>"}).executes(commandContext -> {
                long l = r ^ 0x4907290D9F05L;
                long l2 = l ^ 0x7D3F913157BL;
                CallSite callSite = ZkmStringPool.a("r", (long)-3282438699492644726L, (long)l);
                Object[] objectArray = new Object[2];
                objectArray[1] = this.a + " Configs: " + this.n.size();
                objectArray[0] = l2;
                this.h(objectArray);
                CallSite callSite2 = callSite;
                for (String string : this.n) {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = " - (highlight)" + string.substring(string.lastIndexOf(46) + 1);
                    objectArray2[0] = l2;
                    this.h(objectArray2);
                    if (callSite2 != false) continue;
                }
                return 1;
            })));
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l2;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = ConfigArgument2.a(new Object[]{this});
            objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>";
            literalArgumentBuilder.then(CommandOption.a(new Object[]{((String)this.a(objectArray3)).toLowerCase(Locale.ROOT)}).then(CommandOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>"}).then(CommandOption.a(objectArray4).executes(commandContext -> {
                String string;
                String string2;
                long l;
                long l2;
                long l3;
                block11: {
                    boolean bl;
                    long l4 = l3 = r ^ 0x60149A44721DL;
                    l2 = l4 ^ 0x2EC04A5AF863L;
                    l = l4 ^ 0x489B078F00E0L;
                    long l5 = l4 ^ 0x31441D79BD80L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "config";
                    objectArray[0] = commandContext;
                    string2 = ConfigArgument2.a(objectArray);
                    CallSite callSite = ZkmStringPool.a("r", (long)4569542250529752466L, (long)l3);
                    string = this.o + string2;
                    
                    bl = string.equals(this.p);
                
                    {
                        if (!bl) break block11;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l5;
                    objectArray2[0] = "Config (highlight)" + string2 + "(default) already loaded";
                    this.i(objectArray2);
                    return 1;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = string;
                objectArray[1] = this;
                objectArray[0] = l;
                
                
                if (!MainProfileTaskHelper.b(objectArray)) return 1;
            
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = "Loaded config (highlight)" + string2;
                objectArray3[0] = l2;
                this.h(objectArray3);
                return 1;
            
            }))));
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l2;
            literalArgumentBuilder.then(CommandOption.a(new Object[]{((String)this.a(objectArray5)).toLowerCase(Locale.ROOT)}).then(CommandOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>"}).executes(commandContext -> {
                long l = r ^ 0x53C8A0E70A85L;
                long l2 = l ^ 0x1D1C70F980FBL;
                Object[] objectArray = new Object[2];
                objectArray[1] = "Current " + this.a.toLowerCase(Locale.ROOT) + " config: (highlight)" + this.p.substring(this.p.lastIndexOf(46) + 1);
                objectArray[0] = l2;
                this.h(objectArray);
                return 1;
            })));
            CallSite callSite2 = callSite;
            
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l2;
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = StringArgumentType.word();
            objectArray7[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>";
            literalArgumentBuilder.then(CommandOption.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)}).then(CommandOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>"}).then(CommandOption.a(objectArray7).executes(commandContext -> {
                String string;
                String string2;
                long l;
                long l2;
                block13: {
                    boolean bl;
                    long l3;
                    long l4;
                    block12: {
                        String string3;
                        long l5 = l4 = r ^ 0x72DC2D68DC35L;
                        l3 = l5 ^ 0x11B549E9C3D0L;
                        l2 = l5 ^ 0x2536F1EC30B8L;
                        l = l5 ^ 0x3C08FD76564BL;
                        long l6 = l5 ^ 0x1BBC36CDF7A4L;
                        long l7 = l5 ^ 0x44209BD3E80EL;
                        string2 = StringArgumentType.getString((CommandContext)commandContext, (String)"config");
                        CallSite callSite = ZkmStringPool.a("r", (long)-7979722406877221958L, (long)l4);
                        
                        string3 = string2;
                    
                        {
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l7;
                            objectArray[0] = string3;
                            if (MainProfileTaskHelper.a(objectArray)) break block12;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l6;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l3;
                        objectArray2[0] = "Invalid config name. " + MainProfileTaskHelper.a(objectArray);
                        this.j(objectArray2);
                        return 1;
                    }
                    string = this.o + string2;
                    
                    bl = this.n.contains(string);
                
                    {
                        if (!bl) break block13;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l3;
                    objectArray[0] = "Config (highlight)" + string2 + "(default) already exists";
                    this.j(objectArray);
                    return 1;
                }
                this.n.add(string);
                this.d(new Object[]{string});
                Object[] objectArray = new Object[4];
                objectArray[3] = string;
                objectArray[2] = this;
                objectArray[1] = l2;
                objectArray[0] = true;
                MainProfileTaskHelper.c(objectArray);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = "Saved config (highlight)" + string2;
                objectArray3[0] = l;
                this.h(objectArray3);
                return 1;
            }))));
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l2;
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = ConfigArgument2.a(new Object[]{this});
            objectArray9[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>";
            literalArgumentBuilder.then(CommandOption.a(new Object[]{((String)this.a(objectArray8)).toLowerCase(Locale.ROOT)}).then(CommandOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>"}).then(CommandOption.a(objectArray9).executes(this::lambda$build$4))));
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l2;
            Object[] objectArray11 = new Object[2];
            objectArray11[1] = ConfigArgument2.a(new Object[]{this});
            objectArray11[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>";
            literalArgumentBuilder.then(CommandOption.a(new Object[]{((String)this.a(objectArray10)).toLowerCase(Locale.ROOT)}).then(CommandOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>"}).then(CommandOption.a(objectArray11).executes(commandContext -> {
                CommandOption commandOption;
                String string;
                long l;
                block7: {
                    block8: {
                        long l2 = r ^ 0x5DB0808E79A3L;
                        l = l2 ^ 0x3ED9E40F6646L;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = "config";
                        objectArray[0] = commandContext;
                        string = ConfigArgument2.a(objectArray);
                        CallSite callSite = ZkmStringPool.a("r", (long)3806803733321158188L, (long)l2);
                        String string2 = this.o + string;
                        
                        commandOption = this;
                        if (callSite == false) break block7;
                    
                        {
                            if (!commandOption.n.contains(string2)) break block8;
                        }
                        String string3 = string2;
                        String string4 = string;
                        CommandOption commandOption2 = this;
                        BozeTaskHelper.b(new Object[]{() -> commandOption2.lambda$build$7(string4, string3)});
                        return 1;
                    }
                    commandOption = this;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = "Config (highlight)" + string + "(default) doesn't exist";
                commandOption.j(objectArray);
                return 1;
            }))));
            bl = true;
            if (ZkmStringPool.a("r", (long)6910569255279953007L, (long)l) == false) break block5;
        
            {
                ZkmStringPool.a("r", (callSite2 == false ? 1 : 0) != 0, (long)6858251563145202280L, (long)l);
            }
        }
        return bl;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return compoundTag;
    }

    public String e(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        return this.p;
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$build$7(String var1_1, String var2_2) {
        block10: {
            v0 = var3_3 = CommandOption.r ^ 85615480616757L;
            var5_4 = v0 ^ 86791720710465L;
            var7_5 = v0 ^ 51352991312080L;
            var9_6 = v0 ^ 3338134469963L;
            var11_7 = v0 ^ 34338377618483L;
            var14_8 = new CompoundTag();
            var14_8.putString("name", var1_1);
            v1 = ZkmStringPool.a("r", (long)8809722285263700154L, (long)var3_3);
            var14_8.putString("prefix", this.o);
            var14_8.putString("version", VersionInfo.a);
            var14_8.putLong("timestamp", System.currentTimeMillis());
            v2 = new Object[3];
            v2[2] = ConfigProfileMode.PROFILE;
            v2[1] = var2_2;
            v2[0] = var11_7;
            var15_9 = GETFileHelper.a(v2);
            var16_10 = new CompoundTag();
            var16_10.put("v2.info", (Tag)var14_8);
            var16_10.put("v2.profile", (Tag)var15_9);
            v3 = new Object[4];
            v3[3] = "CF";
            v3[2] = var16_10;
            v3[1] = var2_2;
            v3[0] = var5_4;
            var17_11 = GETFileHelper.a(v3);
            var13_12 = v1;
            
            if (var13_12 == false) break block10;
        
            {
                if (var17_11 != null && !var17_11.isEmpty()) ** GOTO lbl54
            }
            v7 = new Object[2];
            v7[1] = var7_5;
            v7[0] = "Error sharing (highlight)" + var1_1;
            this.j(v7);
        }
        
        if (var13_12 != false) return;
lbl54:
        // 2 sources

        v8 = new Object[2];
        v8[1] = "Config " + var1_1 + " has been shared with code " + var17_11 + " (copied to clipboard)";
        v8[0] = var9_6;
        this.h(v8);
        v9 = new Object[2];
        v9[1] = "Load it using the command (highlight)" + (String)ZkmStringPool.a("r", (Object)new Object[0], (long)8667732313218823294L, (long)var3_3) + "load " + var17_11;
        v9[0] = var9_6;
        this.h(v9);
        GLFW.glfwSetClipboardString((long)CommandOption.l.getWindow().handle(), (CharSequence)var17_11);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$4(CommandContext var1_1) {
        v0 = var2_2 = CommandOption.r ^ 7453203179985L;
        var4_3 = v0 ^ 111798821205556L;
        var6_4 = v0 ^ 79248683017135L;
        v1 = new Object[2];
        v1[1] = "config";
        v1[0] = var1_1;
        var9_5 = ConfigArgument2.a(v1);
        var8_6 = ZkmStringPool.a("r", (long)7395986835648193406L, (long)var2_2);
        var10_7 = this.o + var9_5;
        
        v2 = var10_7.equals(this.p);
    
        {
            if (!v2) ** GOTO lbl-1000
        }
        v7 = new Object[2];
        v7[1] = var4_3;
        v7[0] = "Config (highlight)" + var9_5 + "(default) is loaded, so it can't be deleted";
        this.j(v7);
        return 1;
lbl-1000:
        // 1 sources

        {
            v8 = this.n.contains(var10_7);
        }
        
        if (v8) {
            this.n.remove(var10_7);
            var11_8 = var10_7;
            BozeTaskHelper.b(new Object[]{(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$build$5(java.lang.String ), ()V)((String)var11_8)});
            v9 = new Object[2];
            v9[1] = "Deleted config (highlight)" + var9_5;
            v9[0] = var6_4;
            this.h(v9);
            return 1;
        }
    
        v12 = new Object[2];
        v12[1] = var4_3;
        v12[0] = "Config (highlight)" + var9_5 + "(default) doesn't exist";
        this.j(v12);
        return 1;
    }

    private static /* synthetic */ void lambda$build$5(String string) {
        long l = r ^ 0x11F3D0618E46L;
        long l2 = l ^ 0x3F7179573936L;
        Object[] objectArray = new Object[3];
        objectArray[2] = ConfigProfileMode.PROFILE;
        objectArray[1] = string;
        objectArray[0] = l2;
        GETFileHelper.g(objectArray);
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

