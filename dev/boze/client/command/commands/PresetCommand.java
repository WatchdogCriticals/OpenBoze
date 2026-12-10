/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.Files
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.command.commands;

import com.google.common.io.Files;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.command.arguments.ArgumentTypeImpl;
import dev.boze.client.command.arguments.ModuleArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ConfigProfileMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.AllCryptoHelper;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.ModeModuleHelper;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import org.lwjgl.glfw.GLFW;

public class PresetCommand
extends ClientComponent4 {
    public static final boolean f;
    private static final long g;
    private static final Map k;

    public PresetCommand() {
        super("preset", "Preset", "Save and load module presets", new String[]{"presets"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(PresetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>"}).executes(commandContext -> {
            block15: {
                long l;
                block13: {
                    ArrayList<String> arrayList;
                    CallSite callSite;
                    block14: {
                        long l2;
                        long l3 = l2 = g ^ 0x3A065F09F7DAL;
                        long l4 = l3 ^ 0x46F031591AFAL;
                        l = l3 ^ 0x498697B1610EL;
                        ArrayList<String> arrayList2 = new ArrayList<String>();
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l4;
                        objectArray[0] = ConfigProfileMode.CONFIG;
                        String[] stringArray = GETFileHelper.a(objectArray);
                        int n = stringArray.length;
                        callSite = ZkmStringPool.a("r", (long)-6473295192806813629L, (long)l2);
                        for (int i = 0; i < n; ++i) {
                            String string2 = stringArray[i];
                            
                            arrayList2.add(Files.getNameWithoutExtension((String)string2));
                            if (callSite != false) {
                                continue;
                            }
                            break block13;
                        
                        }
                        
                        arrayList = arrayList2;
                        if (callSite == false) break block14;
                    
                        {
                            if (arrayList.isEmpty()) break block13;
                        }
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = l;
                        objectArray2[1] = new Object[]{arrayList2.size()};
                        objectArray2[0] = "Presets (%d):";
                        this.d(objectArray2);
                        arrayList = arrayList2;
                    }
                    arrayList.forEach(string -> {
                        long l = g ^ 0x7018445313D9L;
                        long l2 = l ^ 0x3988CEB850DL;
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l2;
                        objectArray[1] = new Object[]{string};
                        objectArray[0] = " - (highlight)%s";
                        this.d(objectArray);
                    });
                    if (callSite != false) break block15;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "No presets found";
                this.d(objectArray);
            }
            return 1;
        }));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ArgumentTypeImpl.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>";
        literalArgumentBuilder.then(PresetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>"}).then(PresetCommand.a(objectArray2).executes(commandContext -> {
            String string;
            String string2 = string = (String)commandContext.getArgument("config", String.class);
            PresetCommand presetCommand = this;
            BozeTaskHelper.b(new Object[]{() -> {
                long l;
                long l2 = l = g ^ 0x51AD9E7E3665L;
                long l3 = l2 ^ 0x2D5BF02EDB45L;
                long l4 = l2 ^ 0x1D3A5B00AC72L;
                long l5 = l2 ^ 0x222D56C6A0B1L;
                long l6 = l2 ^ 0x4CEE9862C900L;
                Object[] objectArray = new Object[2];
                objectArray[1] = l3;
                objectArray[0] = ConfigProfileMode.CONFIG;
                String[] stringArray = GETFileHelper.a(objectArray);
                CallSite callSite = ZkmStringPool.a("r", (long)7312968721417616846L, (long)l);
                int n = stringArray.length;
                int n2 = 0;
                while (n2 < n) {
                    block10: {
                        block11: {
                            String string2;
                            block12: {
                                String string3 = stringArray[n2];
                                
                                if (callSite != false) break block10;
                                if (!string3.equalsIgnoreCase(string2)) break block11;
                            
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = ConfigProfileMode.CONFIG;
                                objectArray2[1] = string3;
                                objectArray2[0] = l6;
                                CompoundTag compoundTag = GETFileHelper.a(objectArray2);
                                compoundTag.putString("ConfigName", string2);
                                Object[] objectArray3 = new Object[4];
                                objectArray3[3] = "PS";
                                objectArray3[2] = compoundTag;
                                objectArray3[1] = string2;
                                objectArray3[0] = l4;
                                string2 = GETFileHelper.a(objectArray3);
                                
                                
                                if (f) break block12;
                            
                            
                                if (string2 != null) break block12;
                                throw new AssertionError();
                            }
                            Object[] objectArray4 = new Object[3];
                            objectArray4[2] = l5;
                            objectArray4[1] = new Object[0];
                            objectArray4[0] = "Preset " + string2 + " has been shared with code " + string2 + " (copied to clipboard)";
                            this.d(objectArray4);
                            Object[] objectArray5 = new Object[3];
                            objectArray5[2] = l5;
                            objectArray5[1] = new Object[0];
                            objectArray5[0] = "Load it using the command " + (String)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)7312345271239387469L, (long)l)) + "load " + string2;
                            this.d(objectArray5);
                            GLFW.glfwSetClipboardString((long)l.getWindow().handle(), (CharSequence)string2);
                            return;
                        }
                        ++n2;
                    }
                    if (callSite == false) continue;
                }
            }});
            return 1;
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.word();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringArgumentType.greedyString();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>";
        literalArgumentBuilder.then(PresetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>"}).then(PresetCommand.a(objectArray3).then(PresetCommand.a(objectArray4).executes(this::lambda$build$4))));
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = StringArgumentType.string();
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>";
        literalArgumentBuilder.then(PresetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>"}).then(PresetCommand.a(objectArray5).executes(this::lambda$build$7)));
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = StringArgumentType.string();
        objectArray6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>";
        literalArgumentBuilder.then(PresetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>"}).then(PresetCommand.a(objectArray6).executes(commandContext -> {
            long l;
            long l2 = l = g ^ 0x533FED9BFE07L;
            long l3 = l2 ^ 0x2FC983CB1327L;
            long l4 = l2 ^ 0x3218AC325514L;
            long l5 = l2 ^ 0x20BF252368D3L;
            long l6 = l2 ^ 0x23BCC6CCBF09L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l3;
            objectArray[0] = ConfigProfileMode.CONFIG;
            String[] stringArray = GETFileHelper.a(objectArray);
            CallSite callSite = ZkmStringPool.a("r", (long)-5972088819841337940L, (long)l);
            int n = stringArray.length;
            int n2 = 0;
            while (n2 < n) {
                block9: {
                    block10: {
                        String string = stringArray[n2];
                        
                        if (callSite != false) break block9;
                    
                        {
                            boolean bl = Files.getNameWithoutExtension((String)string).equalsIgnoreCase((String)commandContext.getArgument("title", String.class));
                            if (!bl) break block10;
                        }
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = ConfigProfileMode.CONFIG;
                        objectArray2[1] = string;
                        objectArray2[0] = l4;
                        GETFileHelper.g(objectArray2);
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = l5;
                        objectArray3[1] = new Object[0];
                        objectArray3[0] = "Deleted preset " + (String)commandContext.getArgument("title", String.class);
                        this.d(objectArray3);
                        return 1;
                    }
                    ++n2;
                }
                if (callSite == false) continue;
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l6;
            objectArray4[1] = new Object[0];
            objectArray4[0] = "Preset " + (String)commandContext.getArgument("title", String.class) + " not found";
            this.f(objectArray4);
            return 1;
        })));
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = StringArgumentType.string();
        objectArray7[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>";
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = ModuleArgument.a(new Object[0]);
        objectArray8[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>";
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = StringArgumentType.string();
        objectArray9[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>";
        literalArgumentBuilder.then(((LiteralArgumentBuilder)PresetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>"}).then(PresetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez.c>"}).then(PresetCommand.a(objectArray7).executes(commandContext -> {
            long l;
            long l2 = l = g ^ 0x6C75657E412AL;
            long l3 = l2 ^ 0x1FF5ADC6D7FEL;
            long l4 = l2 ^ 0x262BCC8F90FBL;
            String string = (String)commandContext.getArgument("title", String.class);
            Object[] objectArray = new Object[2];
            objectArray[1] = l4;
            objectArray[0] = string;
            AllCryptoHelper.c(objectArray);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l3;
            objectArray2[1] = new Object[0];
            objectArray2[0] = "Saved preset for all modules to " + string;
            this.d(objectArray2);
            return 1;
        })))).then(PresetCommand.a(objectArray8).then(PresetCommand.a(objectArray9).executes(commandContext -> {
            long l;
            long l2 = l = g ^ 0x37EED2243F3AL;
            long l3 = l2 ^ 0x453CEB6363FCL;
            long l4 = l2 ^ 0x446E1A9CA9EEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = "module";
            objectArray[0] = commandContext;
            Module module = ModuleArgument.a(objectArray);
            String string = (String)commandContext.getArgument("title", String.class);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = string;
            objectArray2[1] = l3;
            objectArray2[0] = module;
            AllCryptoHelper.b(objectArray2);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l4;
            objectArray3[1] = new Object[0];
            objectArray3[0] = "Saved preset for " + module.c + " to " + string;
            this.d(objectArray3);
            return 1;
        }))));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private HudGraphMode a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = g ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-5750683291882600142L, (long)l);
        int n = ((CallSite)callSite).length;
        CallSite callSite2 = ZkmStringPool.a("r", (long)-5602827545139582324L, (long)l);
        int n2 = 0;
        while (n2 < n) {
            block6: {
                block7: {
                    CallSite callSite3 = callSite[n2];
                    
                    if (callSite2 != false) break block6;
                
                    if (!((Enum)((Object)callSite3)).name().equalsIgnoreCase(string)) break block7;
                    return callSite3;
                }
                ++n2;
            }
            if (callSite2 == false) continue;
        }
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$7(CommandContext var1_1) {
        v0 = var2_2 = PresetCommand.g ^ 116019666146012L;
        var4_3 = v0 ^ 23581529227260L;
        var6_4 = v0 ^ 68930574765143L;
        var8_5 = v0 ^ 80309292558207L;
        var10_6 = v0 ^ 28605124199432L;
        var12_7 = v0 ^ 17186056201739L;
        var14_8 = v0 ^ 128401954319801L;
        var16_9 = v0 ^ 46929423844252L;
        var18_10 = v0 ^ 13286737048658L;
        var21_11 = new ArrayList<Object>();
        v1 = new Object[2];
        v1[1] = var4_3;
        v1[0] = ConfigProfileMode.CONFIG;
        var22_12 = GETFileHelper.a(v1);
        var23_13 = var22_12.length;
        var20_15 = ZkmStringPool.a("r", (long)-8994691403678960315L, (long)var2_2);
        for (var24_14 = 0; var24_14 < var23_13; ++var24_14) {
            block81: {
                block82: {
                    block80: {
                        block78: {
                            block79: {
                                var25_16 = var22_12[var24_14];
                                
                                
                                v2 = Files.getNameWithoutExtension((String)var25_16).equalsIgnoreCase((String)var1_1.getArgument("title", String.class));
                            
                                if (!v2) continue;
                            
                                var26_17 = Files.getFileExtension((String)var25_16);
                                
                                v5 = var26_17;
                            
                                {
                                    if (!v5.equals("All")) ** GOTO lbl116
                                }
                                v8 = new Object[3];
                                v8[2] = ConfigProfileMode.CONFIG;
                                v8[1] = var25_16;
                                v8[0] = var14_8;
                                var28_19 /* !! */  = GETFileHelper.a(v8);
                                
                                if (var28_19 /* !! */  == null) break block78;
                            
                                {
                                    v12 = new Object[3];
                                    v12[2] = var28_19 /* !! */ ;
                                    v12[1] = var25_16;
                                    v12[0] = var6_4;
                                    if (ModeModuleHelper.d(v12)) break block79;
                                    return 1;
                                }
                            }
                            
                            var21_11.add("All modules");
                            v13 = var28_19 /* !! */ .getCompound("v2.modules").isPresent();
                        
                            if (!v13) ** GOTO lbl90
                            var29_20 = (CompoundTag)var28_19 /* !! */ .getCompound("v2.modules").get();
                            for (Object var31_22 : ZkmStringPool.a("r", (Object)new Object[0], (long)-9063159927599884449L, (long)var2_2).a) {
                                
                                if (!var29_20.getCompound(var31_22.c).isPresent()) continue;
                                v15 = new Object[3];
                                v15[2] = var18_10;
                                v15[1] = (CompoundTag)var29_20.getCompound(var31_22.c).get();
                                v15[0] = var31_22;
                                AllCryptoHelper.a(v15);
                            
                            }
                            
                            break block78;
lbl90:
                            // 1 sources

                            v17 = ZkmStringPool.a("r", (Object)new Object[0], (long)-9063159927599884449L, (long)var2_2).a;
                        
                            for (Object var30_21 : v17) {
                                
                                v19 = var28_19 /* !! */ .contains(var30_21.c);
                            
                                
                                if (!v19) continue;
                                v21 /* !! */  = var28_19 /* !! */ ;
                                v22 = var30_21.c;
                            
                                var31_22 = v21 /* !! */ .getCompound(v22);
                                var31_22.ifPresent((Consumer<CompoundTag>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, a(net.minecraft.nbt.CompoundTag ), (Lnet/minecraft/nbt/CompoundTag;)V)(var30_21));
                            }
                        }
                        
                        continue;
lbl116:
                        // 1 sources

                        v24 = new Object[2];
                        v24[1] = var26_17;
                        v24[0] = var12_7;
                        v25 = this.a(v24);
                        v26 = v25;
                        v27 = v25;
                    
                        var27_18 = v26;
                        if (v27 == null) break block82;
                        v29 = new Object[3];
                        v29[2] = ConfigProfileMode.CONFIG;
                        v29[1] = var25_16;
                        v29[0] = var14_8;
                        var28_19 /* !! */  = GETFileHelper.a(v29);
                        
                        if (var28_19 /* !! */  == null) continue;
                    
                        {
                            v33 = new Object[3];
                            v33[2] = var28_19 /* !! */ ;
                            v33[1] = var25_16;
                            v33[0] = var6_4;
                            if (ModeModuleHelper.d(v33)) break block80;
                            return 1;
                        }
                    }
                    
                    var21_11.add(var27_18.name() + " modules");
                    v34 = var28_19 /* !! */ .getCompound("v2.modules").isPresent();
                
                    if (!v34) ** GOTO lbl183
                    var29_20 = (CompoundTag)var28_19 /* !! */ .getCompound("v2.modules").get();
                    var30_21 = ZkmStringPool.a("r", (Object)new Object[0], (long)-9063159927599884449L, (long)var2_2).a.iterator();
                    while (var30_21.hasNext()) {
                        var31_22 = (Module)var30_21.next();
                        
                        if (var31_22.g != var27_18) continue;
                    
                        {
                            if (!var29_20.getCompound(var31_22.c).isPresent()) continue;
                        }
                        v38 = new Object[3];
                        v38[2] = var18_10;
                        v38[1] = (CompoundTag)var29_20.getCompound(var31_22.c).get();
                        v38[0] = var31_22;
                        AllCryptoHelper.a(v38);
                    }
                    
                    continue;
lbl183:
                    // 1 sources

                    v39 = ZkmStringPool.a("r", (Object)new Object[0], (long)-9063159927599884449L, (long)var2_2).a;
                
                    for (Object var30_21 : v39) {
                        
                        if (var30_21.g != var27_18) continue;
                    
                        {
                            v44 /* !! */  = var28_19 /* !! */ ;
                            v45 = var30_21.c;
                            if (!v44 /* !! */ .contains(v45)) continue;
                        }
                        var31_22 = var28_19 /* !! */ .getCompound(var30_21.c);
                        var31_22.ifPresent((Consumer<CompoundTag>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, a(net.minecraft.nbt.CompoundTag ), (Lnet/minecraft/nbt/CompoundTag;)V)((Module)var30_21));
                    }
                    continue;
                }
                v46 = new Object[2];
                v46[1] = var26_17;
                v46[0] = var8_5;
                var28_19 /* !! */  = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-9063159927599884449L, (long)var2_2), (Object)v46, (long)-9045811767348995172L, (long)var2_2);
                v47 = new Object[3];
                v47[2] = ConfigProfileMode.CONFIG;
                v47[1] = var25_16;
                v47[0] = var14_8;
                var29_20 = GETFileHelper.a(v47);
                
                
                if (var29_20 == null) continue;
            
            
                {
                    v52 = new Object[4];
                    v52[3] = var29_20;
                    v52[2] = var25_16;
                    v52[1] = var16_9;
                    v52[0] = var28_19 /* !! */ ;
                    if (ModeModuleHelper.e(v52)) break block81;
                    return 1;
                }
            }
            
            if (var29_20.getCompound("v2.data").isPresent()) {
            }
            ** GOTO lbl261
        
            var30_21 = (CompoundTag)var29_20.getCompound("v2.data").get();
            
            v54 = new Object[3];
            v54[2] = var18_10;
            v54[1] = var30_21;
            v54[0] = var28_19 /* !! */ ;
            AllCryptoHelper.a(v54);
            var21_11.add(var28_19 /* !! */ .c);
            continue;
lbl261:
            // 1 sources

            ZkmStringPool.a("\u00fd", (Object)var28_19 /* !! */ , (Object)var29_20, (long)-9018084137397961940L, (long)var2_2);
            var21_11.add(var28_19 /* !! */ .c);
            continue;
        
        }
        
        
        if (var21_11.isEmpty() != false) return 1;
    
        v57 = new Object[3];
        v57[2] = var10_6;
        v57[1] = new Object[0];
        v57[0] = "Loaded preset " + (String)var1_1.getArgument("title", String.class) + " for:";
        this.d(v57);
        var21_11.forEach((Consumer<Object>)(Consumer<String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$build$8(java.lang.String ), (Ljava/lang/String;)V)((PresetCommand)this));
        return 1;
    
    }

    private /* synthetic */ void lambda$build$8(String string) {
        long l = g ^ 0xD00C675B1E8L;
        long l2 = l ^ 0x7E800ECD273CL;
        Object[] objectArray = new Object[3];
        objectArray[2] = l2;
        objectArray[1] = new Object[]{string};
        objectArray[0] = " - (highlight)%s";
        this.d(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$4(CommandContext var1_1) {
        var2_2 = PresetCommand.g ^ 10691356570506L;
        var4_3 = var2_2 ^ 133291857801860L;
        var7_4 = StringArgumentType.getString((CommandContext)var1_1, (String)"title");
        var8_5 = StringArgumentType.getString((CommandContext)var1_1, (String)"codes");
        var10_7 = var9_6 = var8_5.split(" ");
        var11_8 = var10_7.length;
        var6_9 = ZkmStringPool.a("r", (long)-2264261288884488159L, (long)var2_2);
        var12_10 = 0;
        while (true) {
            block16: {
                if (var12_10 >= var11_8) {
                    var16_12 = var7_4;
                    var15_13 = var9_6;
                    var14_14 = this;
                    BozeTaskHelper.b(new Object[]{(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$build$5(java.lang.String[] java.lang.String ), ()V)((PresetCommand)var14_14, (String[])var15_13, (String)var16_12)});
                    return 1;
                }
                var13_11 = var10_7[var12_10];
                
                
                v0 = var13_11.startsWith("PS");
            
            
                {
                    if (v0) break block16;
                    ** if (var13_11.startsWith((String)"CF")) goto lbl44
                }
lbl-1000:
                // 1 sources

                {
                    v6 = new Object[3];
                    v6[2] = var4_3;
                    v6[1] = new Object[0];
                    v6[0] = "Invalid code " + var13_11;
                    this.f(v6);
                    return 1;
                }
            }
            ++var12_10;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$build$5(String[] compoundTag, String string) {
        Object object;
        long l;
        long l2;
        block24: {
            CallSite callSite;
            CompoundTag compoundTag2;
            ConcurrentHashMap<CompoundTag, CompletableFuture<CompoundTag>> concurrentHashMap;
            long l3;
            block21: {
                long l4 = l2 = g ^ 0x16075277A61FL;
                l3 = l4 ^ 0x5A9097093C08L;
                l = l4 ^ 0x65879ACF30CBL;
                concurrentHashMap = new ConcurrentHashMap<CompoundTag, CompletableFuture<CompoundTag>>();
                compoundTag2 = compoundTag;
                callSite = ZkmStringPool.a("r", (long)-790762283173532236L, (long)l2);
                for (CompoundTag compoundTag3 : compoundTag2) {
                    
                    CompoundTag compoundTag4 = compoundTag3;
                    concurrentHashMap.put(compoundTag3, CompletableFuture.supplyAsync(() -> PresetCommand.lambda$build$6((String)compoundTag4), BozeTaskHelper.a));
                    if (callSite == false) {
                        continue;
                    }
                    break block21;
                
                }
                CompletableFuture.allOf(concurrentHashMap.values().toArray(new CompletableFuture[0])).join();
            }
            compoundTag2 = new CompoundTag();
            compoundTag2.putBoolean("v2.group", true);
            CompoundTag compoundTag5 = new CompoundTag();
            object = compoundTag;
            int n = ((CompoundTag)object).length;
            int n2 = 0;
            while (n2 < n) {
                block22: {
                    block23: {
                        CompoundTag compoundTag6 = object[n2];
                        CompoundTag compoundTag7 = (CompoundTag)((CompletableFuture)concurrentHashMap.get(compoundTag6)).join();
                        
                        if (callSite != false) break block22;
                    
                        {
                            if (compoundTag7 == null) break block23;
                        }
                        compoundTag5.put((String)compoundTag6, (Tag)compoundTag7);
                    }
                    ++n2;
                }
                if (callSite == false) continue;
            }
            compoundTag2.put("v2.codes", (Tag)compoundTag5);
            Object[] objectArray = new Object[4];
            objectArray[3] = "PS";
            objectArray[2] = compoundTag2;
            objectArray[1] = string;
            objectArray[0] = l3;
            object = GETFileHelper.a(objectArray);
            
            if (callSite != false) return;
        
            {
                if (f || object != null) break block24;
                throw new AssertionError();
            }
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[0];
        objectArray[0] = "Grouped preset " + string + " has been shared with code " + (String)object;
        this.d(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "Load it using the command " + (String)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-792373075467126473L, (long)l2)) + "load " + (String)object;
        this.d(objectArray2);
        GLFW.glfwSetClipboardString((long)PresetCommand.l.getWindow().handle(), (CharSequence)object);
    }

    private static /* synthetic */ CompoundTag lambda$build$6(String string) {
        long l = g ^ 0x7D6A8339F3AL;
        long l2 = l ^ 0x5B8897BA9D76L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = string;
        return GETFileHelper.c(objectArray);
    }

    static {
        g = 26173795554800L;
        k = new HashMap(13);
        f = !PresetCommand.class.desiredAssertionStatus();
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

