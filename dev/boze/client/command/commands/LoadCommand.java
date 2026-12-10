/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.Files
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.command.commands;

import com.google.common.io.Files;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.AllCryptoHelper;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.ModeModuleHelper;
import dev.boze.client.utils.data.CollectionHolder;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class LoadCommand
extends ClientComponent4 {
    private static final long g = 107905255040898L;
    private static final Map k;

    public LoadCommand() {
        super("load", "Load", "Load shared configs/presets", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eU.c>";
        literalArgumentBuilder.then(LoadCommand.a(objectArray2).executes(commandContext -> {
            long l = g ^ 0x186945228A64L;
            long l2 = l ^ 0x72CCE14BB73FL;
            String string = (String)commandContext.getArgument("codes", String.class);
            String[] stringArray = string.split("\\s+");
            CallSite callSite = ZkmStringPool.a("r", (long)-1508742815657282627L, (long)l);
            for (String string2 : stringArray) {
                Object[] objectArray = new Object[2];
                objectArray[1] = string2;
                objectArray[0] = l2;
                LoadCommand.g(objectArray);
                if (callSite == false) continue;
            }
            return 1;
        }));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void g(Object[] var0) {
        block19: {
            block18: {
                var1_1 = (Long)var0[0];
                var3_2 = (String)var0[1];
                v0 = var1_1 = LoadCommand.g ^ var1_1;
                var4_3 = v0 ^ 42285235891480L;
                var6_4 = v0 ^ 51176745094967L;
                var8_5 = v0 ^ 61082328010344L;
                var10_6 = v0 ^ 36514002725607L;
                var15_7 = ZkmStringPool.a("r", (long)4133032581847846706L, (long)var1_1);
                
                v1 = var3_2;
            
                {
                    v7 = new Object[2];
                    v7[1] = var6_4;
                    v7[0] = v1;
                    if (LoadCommand.a(v7)) break block18;
                    ** if (var3_2.length() == 10) goto lbl42
                }
lbl-1000:
                // 1 sources

                {
                    v8 = new Object[4];
                    v8[3] = new Object[0];
                    v8[2] = "Code " + var3_2 + " is not 10 characters long.";
                    v8[1] = "Load";
                    v8[0] = var8_5;
                    ChatImpl.i(v8);
                    return;
                }
lbl42:
                // 1 sources

                var12_8 = new Object[]{};
                var13_9 = "Unknown code type: " + var3_2.substring(0, 2);
                var14_10 = "Load";
                v9 = new Object[4];
                v9[3] = var12_8;
                v9[2] = var13_9;
                v9[1] = var14_10;
                v9[0] = var8_5;
                ChatImpl.i(v9);
                return;
            }
            v10 = new Object[2];
            v10[1] = var10_6;
            v10[0] = var3_2;
            var16_11 = GETFileHelper.c(v10);
            
            
            if (var16_11 != null) break block19;
        
            v12 = new Object[4];
            v12[3] = new Object[0];
            v12[2] = "Invalid code " + var3_2;
            v12[1] = "Load";
            v12[0] = var8_5;
            ChatImpl.i(v12);
            return;
        
        }
        v14 = new Object[3];
        v14[2] = var16_11;
        v14[1] = var4_3;
        v14[0] = var3_2;
        LoadCommand.h(v14);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        String string;
        CallSite callSite;
        long l;
        block22: {
            String string2;
            block23: {
                block21: {
                    string2 = (String)objectArray[0];
                    l = (Long)objectArray[1];
                    l = g ^ l;
                    callSite = ZkmStringPool.a("r", (long)1292031253574002567L, (long)l);
                    
                    string = string2;
                    if (callSite == false) break block21;
                    if (string == null) return false;
                
                    string = string2;
                }
                
                if (callSite == false) break block22;
            
                {
                    if (string.length() == 10) break block23;
                    return false;
                }
            }
            string = string2.substring(0, 2);
        }
        String string3 = string;
        
        bl = string3.equals("CF");
        if (callSite == false) return bl;
    
        {
            if (bl) return true;
            if (string3.equals("PR")) return true;
        }
        if (!string3.equals("PS")) return false;
        return true;
    }

    /*
     * Exception decompiling
     */
    public static void h(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Backjump on non jumping statement @DISABLED, blocks:[71, 104, 105, 106] lbl542 : ExpressionStatement: dev.boze.client.instances.impl.ChatImpl.i((java.lang.Object[])(v885964));
         * 
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner$1.call(Cleaner.java:44)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner$1.call(Cleaner.java:22)
         *     at org.benf.cfr.reader.util.graph.GraphVisitorDFS.process(GraphVisitorDFS.java:68)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner.removeUnreachableCode(Cleaner.java:54)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:718)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static void i(Object[] objectArray) {
        String string = (String)objectArray[0];
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = g ^ l) ^ 0x593BCCA57984L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = compoundTag;
        objectArray2[1] = l2;
        objectArray2[0] = string;
        LoadCommand.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] var0) {
        block87: {
            block84: {
                block86: {
                    block85: {
                        block83: {
                            var1_1 = (String)var0[0];
                            var2_2 = (Long)var0[1];
                            var4_3 = (CompoundTag)var0[2];
                            var5_4 = (Boolean)var0[3];
                            v0 = var2_2 = LoadCommand.g ^ var2_2;
                            var6_5 = v0 ^ 129588811186246L;
                            v1 = v0 ^ 20062168820798L;
                            var8_6 = v1 >>> 16;
                            var10_7 = (int)(v1 << 48 >>> 48);
                            var11_8 = v0 ^ 3080530673935L;
                            var13_9 = v0 ^ 109251027883271L;
                            var15_10 = v0 ^ 2643279244142L;
                            var17_11 = v0 ^ 15971434033151L;
                            var19_12 = v0 ^ 56641084408197L;
                            var21_13 = v0 ^ 114415953819662L;
                            var23_14 = v0 ^ 11675916042847L;
                            var28_15 = ZkmStringPool.a("r", (long)1098074283048319316L, (long)var2_2);
                            
                            v2 = var5_4 != false ? "Preview" : "Load";
                        
                            var29_16 = v2;
                            var30_17 = var4_3.getStringOr("ConfigName", "Error");
                            
                            v4 = var30_17.equals("Error");
                        
                            {
                                if (!v4) break block83;
                            }
                            v7 = new Object[4];
                            v7[3] = new Object[0];
                            v7[2] = "Invalid preset " + var1_1;
                            v7[1] = var29_16;
                            v7[0] = var21_13;
                            ChatImpl.i(v7);
                            return false;
                        }
                        v8 = new Object[3];
                        v8[2] = var4_3;
                        v8[1] = var30_17;
                        v8[0] = var6_5;
                        
                        if (!ModeModuleHelper.d(v8)) {
                            return false;
                        }
                    
                        var31_18 = new ArrayList<Object>();
                        var32_19 = Files.getFileExtension((String)var30_17);
                        
                        v10 = var32_19;
                    
                        {
                            if (!v10.equals("All")) ** GOTO lbl125
                            var31_18.add("All modules");
                        }
                        if (!var4_3.getCompound("v2.modules").isPresent()) ** GOTO lbl93
                        var34_20 = (CompoundTag)var4_3.getCompound("v2.modules").get();
                        for (Module var36_30 : ZkmStringPool.a("r", (Object)new Object[0], (long)1020201095046634318L, (long)var2_2).a) {
                            
                            v14 = var34_20.getCompound(var36_30.c).isPresent();
                        
                            {
                                if (!v14) continue;
                            }
                            v17 = new Object[3];
                            v17[2] = (CompoundTag)var34_20.getCompound(var36_30.c).get();
                            v17[1] = var36_30;
                            v17[0] = var11_8;
                            LoadCommand.j(v17);
                        }
                        
                        break block84;
lbl93:
                        // 1 sources

                        v18 = ZkmStringPool.a("r", (Object)new Object[0], (long)1020201095046634318L, (long)var2_2).a;
                    
                        for (Module var35_26 : v18) {
                            
                            v20 = var4_3;
                            v21 = var35_26.c;
                        
                            {
                                if (!v20.contains(v21)) continue;
                            }
                            var36_31 = var4_3.getCompound(var35_26.c);
                            
                            if (!var36_31.isPresent()) continue;
                            v25 = new Object[3];
                            v25[2] = var23_14;
                            v25[1] = (CompoundTag)var36_31.get();
                            v25[0] = var35_26;
                            LoadCommand.k(v25);
                        
                        }
                        
                        break block84;
lbl125:
                        // 1 sources

                        v27 = var32_19;
                    
                        v29 = new Object[2];
                        v29[1] = var13_9;
                        v29[0] = v27;
                        var33_34 = LoadCommand.a(v29);
                        
                        if (var33_34 == null) break block85;
                    
                        {
                            var31_18.add(var33_34.name() + " modules");
                        }
                        if (!var4_3.getCompound("v2.modules").isPresent()) ** GOTO lbl168
                        var34_22 = (CompoundTag)var4_3.getCompound("v2.modules").get();
                        for (Module var36_32 : ZkmStringPool.a("r", (Object)new Object[0], (long)1020201095046634318L, (long)var2_2).a) {
                            
                            
                            if (var36_32.g != var33_34) continue;
                        
                        
                            {
                                if (!var34_22.getCompound(var36_32.c).isPresent()) continue;
                            }
                            v35 = new Object[3];
                            v35[2] = (CompoundTag)var34_22.getCompound(var36_32.c).get();
                            v35[1] = var36_32;
                            v35[0] = var11_8;
                            LoadCommand.j(v35);
                        }
                        
                        break block84;
lbl168:
                        // 1 sources

                        v36 = ZkmStringPool.a("r", (Object)new Object[0], (long)1020201095046634318L, (long)var2_2).a;
                    
                        for (Module var35_28 : v36) {
                            
                            
                            if (var35_28.g != var33_34) continue;
                        
                        
                            {
                                if (!var4_3.contains(var35_28.c)) continue;
                            }
                            var36_33 = var4_3.getCompound(var35_28.c);
                            
                            if (!var36_33.isPresent()) continue;
                            v42 = new Object[3];
                            v42[2] = var23_14;
                            v42[1] = (CompoundTag)var36_33.get();
                            v42[0] = var35_28;
                            LoadCommand.k(v42);
                        
                        }
                        break block84;
                    }
                    v44 = new Object[2];
                    v44[1] = var32_19;
                    v44[0] = var15_10;
                    var34_24 = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)1020201095046634318L, (long)var2_2), (Object)v44, (long)1037966957518772109L, (long)var2_2);
                    
                    
                    if (var34_24 != null) break block86;
                
                    v46 = new Object[4];
                    v46[3] = new Object[0];
                    v46[2] = "Could not find module " + var32_19;
                    v46[1] = var29_16;
                    v46[0] = var21_13;
                    ChatImpl.i(v46);
                    return false;
                
                }
                
                if (var4_3.getCompound("v2.data").isPresent()) {
                }
                ** GOTO lbl241
            
                var35_29 = (CompoundTag)var4_3.getCompound("v2.data").get();
                
                v49 = new Object[3];
                v49[2] = var35_29;
                v49[1] = var34_24;
                v49[0] = var11_8;
                LoadCommand.j(v49);
                var31_18.add(var34_24.c);
lbl241:
                // 1 sources

                v50 = new Object[3];
                v50[2] = var23_14;
                v50[1] = var4_3;
                v50[0] = var34_24;
                LoadCommand.k(v50);
                var31_18.add(var34_24.c);
            
            }
            
            
            if (var31_18.isEmpty()) break block87;
        
        
            {
                v55 = var29_16;
                v56 = var5_4 != false ? "Previewing preset " : "Loaded preset ";
            }
            var25_35 = new Object[]{};
            var26_36 = v56 + var1_1 + " for:";
            var27_37 = v55;
            v57 = new Object[4];
            v57[3] = var25_35;
            v57[2] = var26_36;
            v57[1] = var27_37;
            v57[0] = var17_11;
            ChatImpl.d(v57);
            ChatImpl.a(var8_6, var29_16, var31_18, (short)var10_7);
            return true;
        }
        v58 = new Object[4];
        v58[3] = new Object[0];
        v58[2] = "Couldn't load any modules from preset " + var1_1;
        v58[1] = var29_16;
        v58[0] = var19_12;
        ChatImpl.g(v58);
        return false;
    }

    private static void j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Module module = (Module)objectArray[1];
        CompoundTag compoundTag = (CompoundTag)objectArray[2];
        long l2 = l = g ^ l;
        long l3 = l2 ^ 0x25C3AA9BDA3L;
        long l4 = l2 ^ 0x536D5C3DE708L;
        long l5 = l2 ^ 0x27960DD5DECEL;
        try {
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l5;
            objectArray2[1] = compoundTag;
            objectArray2[0] = module;
            AllCryptoHelper.a(objectArray2);
        }
        catch (Exception exception) {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l3;
            objectArray3[0] = exception;
            CollectionHolder.a(objectArray3);
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = new Object[]{module.c};
            objectArray4[2] = "Skipped module (highlight)%s(default), its data could not be loaded";
            objectArray4[1] = "Load";
            objectArray4[0] = l4;
            ChatImpl.g(objectArray4);
        }
    }

    private static void k(Object[] objectArray) {
        Module module = (Module)objectArray[0];
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = l = g ^ l;
        long l3 = l2 ^ 0xA0F85927EF3L;
        long l4 = l2 ^ 0x5B3EE3062458L;
        try {
            ZkmStringPool.a("\u00fd", (Object)module, (Object)compoundTag, (long)7716205005486478048L, (long)l);
        }
        catch (Exception exception) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l3;
            objectArray2[0] = exception;
            CollectionHolder.a(objectArray2);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = new Object[]{module.c};
            objectArray3[2] = "Skipped module (highlight)%s(default), its data could not be loaded";
            objectArray3[1] = "Load";
            objectArray3[0] = l4;
            ChatImpl.g(objectArray3);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static HudGraphMode a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = g ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)4422018607180792925L, (long)l);
        CallSite callSite2 = ZkmStringPool.a("r", (long)4562586731275347939L, (long)l);
        int n = ((CallSite)callSite).length;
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

    private static /* synthetic */ void lambda$loadCode$1(String string, CompoundTag compoundTag) {
        long l = g ^ 0x4BD29A3A19DCL;
        long l2 = l ^ 0x45ED08AD0CE7L;
        Object[] objectArray = new Object[3];
        objectArray[2] = l2;
        objectArray[1] = compoundTag;
        objectArray[0] = string;
        LoadCommand.i(objectArray);
    }

    private static /* synthetic */ void lambda$loadCode$0(String string, CompoundTag compoundTag) {
        long l = g ^ 0x1832592CA574L;
        long l2 = l ^ 0x160DCBBBB04FL;
        Object[] objectArray = new Object[3];
        objectArray[2] = l2;
        objectArray[1] = compoundTag;
        objectArray[0] = string;
        LoadCommand.i(objectArray);
    }

    static {
        long l = g ^ 0x70388794469DL;
        k = new HashMap(13);
        ZkmStringPool.a("r", (int)102, (long)2733821973690358292L, (long)l);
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

