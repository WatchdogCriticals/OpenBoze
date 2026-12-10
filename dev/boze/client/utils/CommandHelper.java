/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.BoolArgumentType
 *  com.mojang.brigadier.arguments.DoubleArgumentType
 *  com.mojang.brigadier.arguments.FloatArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 */
package dev.boze.client.utils;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.boze.api.option.ModeOption;
import dev.boze.api.option.Option;
import dev.boze.api.option.SliderOption;
import dev.boze.api.option.ToggleOption;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class CommandHelper {
    private static final long a = 94721354756899L;
    private static final Map d = new HashMap(13);

    public static RequiredArgumentBuilder a(Object[] objectArray) {
        String string = (String)objectArray[0];
        ArgumentType argumentType = (ArgumentType)objectArray[1];
        return RequiredArgumentBuilder.argument((String)string, (ArgumentType)argumentType);
    }

    public static LiteralArgumentBuilder a(Object[] objectArray) {
        String string = (String)objectArray[0];
        return LiteralArgumentBuilder.literal((String)string);
    }

    /*
     * Unable to fully structure code
     */
    public static boolean a(Object[] var0) {
        block11: {
            block12: {
                block9: {
                    block10: {
                        block7: {
                            block8: {
                                var4_1 = (Option)var0[0];
                                var1_2 = (LiteralArgumentBuilder)var0[1];
                                var2_3 = (Long)var0[2];
                                v0 = var2_3 = CommandHelper.a ^ var2_3;
                                var5_4 = v0 ^ 117534051497226L;
                                var7_5 = v0 ^ 51476878890159L;
                                var9_6 = v0 ^ 11643579246025L;
                                var11_7 = ZkmStringPool.a("r", (long)4169719895365398943L, (long)var2_3);
                                
                                v1 = var4_1 instanceof ToggleOption;
                                if (var11_7 == false) break block7;
                                if (!v1) break block8;
                            
                                var12_8 = (ToggleOption)var4_1;
                                v3 = new Object[3];
                                v3[2] = var7_5;
                                v3[1] = var1_2;
                                v3[0] = var12_8;
                                return CommandHelper.b(v3);
                            }
                            v1 = var4_1 instanceof SliderOption;
                        }
                        
                        v4 = var11_7;
                        if (var2_3 > 0L) {
                            if (v4 == false) break block9;
                            if (!v1) break block10;
                        }
                        ** GOTO lbl49
                    
                        var13_9 = (SliderOption)var4_1;
                        v6 = new Object[3];
                        v6[2] = var1_2;
                        v6[1] = var5_4;
                        v6[0] = var13_9;
                        return CommandHelper.c(v6);
                    }
                    v1 = var4_1 instanceof ModeOption;
                }
                
                v4 = var11_7;
lbl49:
                // 2 sources

                if (v4 == false) break block11;
                if (!v1) break block12;
            
                var14_10 = (ModeOption)var4_1;
                v8 = new Object[3];
                v8[2] = var1_2;
                v8[1] = var9_6;
                v8[0] = var14_10;
                return CommandHelper.d(v8);
            }
            v1 = false;
        }
        return v1;
    }

    private static boolean b(Object[] objectArray) {
        ToggleOption toggleOption = (ToggleOption)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        ((Long)objectArray[2]).longValue();
        String string = toggleOption.getFullName().toLowerCase(Locale.ROOT);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = BoolArgumentType.bool();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ej.b>";
        ToggleOption toggleOption2 = toggleOption;
        literalArgumentBuilder.then(CommandHelper.a(new Object[]{string}).then(CommandHelper.a(objectArray2).executes(commandContext -> {
            Boolean bl = (Boolean)commandContext.getArgument("value", Boolean.class);
            toggleOption2.setValue(bl);
            return 1;
        })));
        ToggleOption toggleOption3 = toggleOption;
        literalArgumentBuilder.then(CommandHelper.a(new Object[]{string}).then(CommandHelper.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ej.b>"}).executes(commandContext -> {
            boolean bl;
            ToggleOption toggleOption2;
            block2: {
                block3: {
                    long l = a ^ 0x2DEEDB97A503L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5834529416389714080L, (long)l);
                    
                    toggleOption2 = toggleOption3;
                    bl = toggleOption3.getValue();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            toggleOption2.setValue(bl);
            return 1;
        })));
        ToggleOption toggleOption4 = toggleOption;
        literalArgumentBuilder.then(CommandHelper.a(new Object[]{string}).then(CommandHelper.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ej.b>"}).executes(commandContext -> {
            toggleOption4.setValue(true);
            return 1;
        })));
        ToggleOption toggleOption5 = toggleOption;
        literalArgumentBuilder.then(CommandHelper.a(new Object[]{string}).then(CommandHelper.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ej.b>"}).executes(commandContext -> {
            toggleOption5.setValue(false);
            return 1;
        })));
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean c(Object[] objectArray) {
        Double d;
        String string;
        LiteralArgumentBuilder literalArgumentBuilder;
        long l;
        SliderOption sliderOption;
        block11: {
            boolean bl;
            sliderOption = (SliderOption)objectArray[0];
            l = (Long)objectArray[1];
            literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[2];
            l = a ^ l;
            string = sliderOption.getFullName().toLowerCase(Locale.ROOT);
            CallSite callSite = ZkmStringPool.a("r", (long)-4614801052578695242L, (long)l);
            d = sliderOption.getValue();
            
            bl = d instanceof Double;
        
            {
                if (!bl) break block11;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = DoubleArgumentType.doubleArg();
            objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ej.c>";
            SliderOption sliderOption2 = sliderOption;
            literalArgumentBuilder.then(CommandHelper.a(new Object[]{string}).then(CommandHelper.a(objectArray2).executes(commandContext -> {
                Double d = (Double)commandContext.getArgument("value", Double.class);
                sliderOption2.setValue(d);
                return 1;
            })));
            return true;
        }
        
        
        if (!(d instanceof Float)) return true;
    
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = FloatArgumentType.floatArg();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ej.c>";
        SliderOption sliderOption3 = sliderOption;
        literalArgumentBuilder.then(CommandHelper.a(new Object[]{string}).then(CommandHelper.a(objectArray3).executes(commandContext -> {
            Float f = (Float)commandContext.getArgument("value", Float.class);
            sliderOption3.setValue(f.doubleValue());
            return 1;
        })));
        return true;
    
    }

    private static boolean d(Object[] objectArray) {
        ModeOption modeOption = (ModeOption)objectArray[0];
        long l = (Long)objectArray[1];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[2];
        l = a ^ l;
        String string = modeOption.getFullName().toLowerCase(Locale.ROOT);
        Enum[] enumArray = (Enum[])modeOption.getEnumClass().getEnumConstants();
        CallSite callSite = ZkmStringPool.a("r", (long)8014030845079086965L, (long)l);
        for (Enum enum_ : enumArray) {
            Enum enum_2 = enum_;
            ModeOption modeOption2 = modeOption;
            literalArgumentBuilder.then(CommandHelper.a(new Object[]{string}).then(CommandHelper.a(new Object[]{enum_.name().toLowerCase(Locale.ROOT)}).executes(commandContext -> {
                modeOption2.setValue(enum_2);
                return 1;
            })));
            if (callSite != false) continue;
        }
        return true;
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

