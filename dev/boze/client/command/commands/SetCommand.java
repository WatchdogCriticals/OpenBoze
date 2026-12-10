/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.api.addon.AddonModule;
import dev.boze.api.client.ModuleManager;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.option.Option;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ModulesImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.CommandHelper;
import dev.boze.client.utils.EntityHelper;
import dev.boze.client.utils.access.ClientAccessor8;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;

public class SetCommand
extends ClientComponent4 {
    private static final long f = 3400478097336L;
    private static final Map i = new HashMap(13);

    public SetCommand() {
        super("set", "Set", "Set settings", new String[0]);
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
        block50: {
            var3_2 = (Long)var1_1[0];
            var2_3 = (LiteralArgumentBuilder)var1_1[1];
            v0 = var3_2;
            var5_4 = v0 ^ 52465454441154L;
            var7_5 = v0 ^ 61305841182343L;
            var9_6 = v0 ^ 112874938103462L;
            var12_7 = ZkmStringPool.a("r", (Object)new Object[0], (long)4337928481014491477L, (long)var3_2).a.iterator();
            var11_8 = ZkmStringPool.a("r", (long)4406267816643464015L, (long)var3_2);
            block34: while (var12_7.hasNext()) {
                v1 = var12_7.next();
                do {
                    block59: {
                        block60: {
                            block58: {
                                block53: {
                                    block57: {
                                        block56: {
                                            block51: {
                                                block52: {
                                                    var13_9 = (Module)v1;
                                                    var14_10 = LiteralArgumentBuilder.literal((String)var13_9.c.toLowerCase(Locale.ROOT));
                                                    v2 = ZkmStringPool.a("\u00fd", (Object)var13_9, (Object)new Object[0], (long)4562460769986225770L, (long)var3_2).iterator();
                                                    if (var11_8 == false) break block50;
                                                    var15_11 = v2;
                                                    while (var15_11.hasNext()) {
                                                        var16_12 = (OptionBase)var15_11.next();
                                                        v3 = new Object[2];
                                                        v3[1] = var14_10;
                                                        v3[0] = var5_4;
                                                        var16_12.g(v3);
                                                        v4 /* !! */  = var11_8;
                                                        if (var3_2 >= 0L) {
                                                            if (v4 /* !! */ ) continue;
                                                        }
                                                        ** GOTO lbl131
                                                    }
                                                    v5 = new Object[2];
                                                    v5[1] = var7_5;
                                                    v5[0] = var13_9;
                                                    var15_11 = (EntityHelper)ModulesImpl.a.a(v5);
                                                    
                                                    v6 = var15_11;
                                                    if (var3_2 < 0L) ** GOTO lbl133
                                                    v7 = var11_8;
                                                    if (var3_2 > 0L) {
                                                        if (v7 == false) break block51;
                                                        if (v6 == null) break block52;
                                                    }
                                                    ** GOTO lbl84
                                                
                                                    for (Object var17_15 : var15_11.getOptions()) {
                                                        block55: {
                                                            block54: {
                                                                
                                                                v9 = var17_15 instanceof ClientAccessor8;
                                                                v10 = var11_8;
                                                                if (var3_2 >= 0L) {
                                                                    if (v10 == false) break block53;
                                                                }
                                                                ** GOTO lbl64
                                                            
                                                                {
                                                                    v10 = var11_8;
lbl64:
                                                                    // 2 sources

                                                                    if (v10 == false) break block54;
                                                                    if (var3_2 <= 0L) break block55;
                                                                    if (v9) break block54;
                                                                }
                                                                v14 = new Object[3];
                                                                v14[2] = var9_6;
                                                                v14[1] = var14_10;
                                                                v14[0] = var17_15;
                                                                CommandHelper.a(v14);
                                                            }
                                                            v15 = var11_8;
                                                        }
                                                        if (v15 != false) continue;
                                                    }
                                                }
                                                if (var3_2 < 0L) continue block34;
                                                v16 = var15_11;
                                            }
                                            
                                            if (var3_2 <= 0L) break block56;
                                            v7 = var11_8;
lbl84:
                                            // 2 sources

                                            if (v7 == false) break block56;
                                            if (v16 == null) break block57;
                                        
                                            v16 = var15_11;
                                        }
                                        
                                        if (!v16.getOptions().stream().anyMatch((Predicate<Option>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$build$0(dev.boze.api.option.Option ), (Ldev/boze/api/option/Option;)Z)())) break block57;
                                    
                                        v9 = true;
                                        break block53;
                                    }
                                    v9 = false;
                                }
                                var16_13 = v9;
                                
                                v19 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var13_9, (Object)new Object[0], (long)4562460769986225770L, (long)var3_2).isEmpty();
                                if (var3_2 < 0L) break block58;
                                if (v19 /* !! */ ) {
                                }
                                ** GOTO lbl115
                            
                                v19 /* !! */  = var16_13;
                            }
                            
                            if (var3_2 < 0L) break block59;
                            if (!v19 /* !! */ ) break block60;
lbl115:
                            // 2 sources

                            var2_3.then((ArgumentBuilder)var14_10);
                        
                        }
                        v19 /* !! */  = var11_8;
                    }
                    if (v19 /* !! */ ) continue block34;
                    v1 = ModuleManager.getModules();
                } while (var3_2 < 0L);
            }
            v2 = v1.iterator();
        }
        var12_7 = v2;
        block38: while (true) {
            v4 /* !! */  = var12_7.hasNext();
            while (v4 /* !! */ ) {
                block62: {
                    block63: {
                        block65: {
                            block64: {
                                block61: {
                                    v6 = (BaseModule)var12_7.next();
lbl133:
                                    // 2 sources

                                    var13_9 = v6;
                                    
                                    v22 = var13_9;
                                    if (var11_8 == false) break block61;
                                
                                    {
                                        v4 /* !! */  = v22 instanceof AddonModule;
                                        if (var3_2 < 0L) break block62;
                                        if (!v4 /* !! */ ) break block63;
                                    }
                                    v22 = var13_9;
                                }
                                var14_10 = (AddonModule)v22;
                                
                                v25 = var14_10;
                                if (var11_8 == false) break block64;
                            
                                {
                                    if (v25.getOptions().isEmpty()) continue block38;
                                }
                                v25 = var14_10;
                            }
                            var15_11 = LiteralArgumentBuilder.literal((String)v25.getName().toLowerCase(Locale.ROOT));
                            var16_14 = false;
                            for (Option var18_16 : var14_10.getOptions()) {
                                
                                
                                v28 = new Object[3];
                                v28[2] = var9_6;
                                v28[1] = var15_11;
                                v28[0] = var18_16;
                                v4 /* !! */  = CommandHelper.a(v28);
                                if (var3_2 <= 0L || var11_8 == false) break block65;
                            
                                if (!v4 /* !! */ ) continue;
                            
                                var16_14 = true;
                            }
                            if (var3_2 < 0L) break block63;
                            v4 /* !! */  = var16_14;
                        }
                        
                        if (var3_2 <= 0L) break block62;
                        if (v4 /* !! */ ) {
                            var2_3.then((ArgumentBuilder)var15_11);
                        }
                    
                    }
                    v4 /* !! */  = var11_8;
                }
                if (var3_2 <= 0L) continue;
                if (!v4 /* !! */ ) break block38;
                continue block38;
            }
            break;
        }
    }

    private static /* synthetic */ boolean lambda$build$0(Option option) {
        boolean bl;
        block2: {
            block3: {
                long l = f ^ 0x2BCE1DEC19E1L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2136613600030829520L, (long)l);
                
                bl = option instanceof ClientAccessor8;
                if (callSite == false) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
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

