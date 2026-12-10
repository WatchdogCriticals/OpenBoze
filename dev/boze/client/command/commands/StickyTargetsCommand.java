/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.command.arguments.PlayerArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.systems.modules.combat.StickyTargets;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class StickyTargetsCommand
extends ClientComponent4 {
    private static final long f = 29976882336264L;
    private static final Map i = new HashMap(13);

    public StickyTargetsCommand() {
        super("stickytargets", "StickyTargets", "Manage sticky targets", new String[]{"stickytarget"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(StickyTargetsCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fr.c>"}).executes(commandContext -> {
            long l = f ^ 0x5BFEBAC7008CL;
            long l2 = l ^ 0x24F3F4DA91A0L;
            ZkmStringPool.a("\u00fd", (Object)StickyTargets.x, (Object)new Object[0], (long)6170910011229330649L, (long)l);
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Target reset";
            this.d(objectArray);
            return 1;
        }));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = PlayerArgument.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fr.c>";
        literalArgumentBuilder.then(StickyTargetsCommand.a(objectArray2).executes(this::lambda$build$1));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$1(CommandContext var1_1) {
        block23: {
            block22: {
                block21: {
                    v0 = var2_2 = StickyTargetsCommand.f ^ 106318186449616L;
                    var4_3 = v0 ^ 33173921307438L;
                    var6_4 = v0 ^ 113768424934448L;
                    var8_5 = v0 ^ 31596133403686L;
                    var10_6 = v0 ^ 34907072044028L;
                    var12_7 = v0 ^ 107458338184932L;
                    var14_8 = v0 ^ 92034195784459L;
                    var16_9 = ZkmStringPool.a("r", (long)-2533157794235684175L, (long)var2_2);
                    
                    v1 = new Object[1];
                    v1[0] = var6_4;
                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)StickyTargets.x, (Object)v1, (long)-2379023511684806533L, (long)var2_2);
                    if (var16_9 == false) return (int)v2 /* !! */ ;
                
                    {
                        if (v2 /* !! */  != false) break block21;
                    }
                    v5 = new Object[3];
                    v5[2] = var8_5;
                    v5[1] = new Object[0];
                    v5[0] = "Mode is Hit, set it to Command or Both to set the target by command";
                    this.f(v5);
                    v2 /* !! */  = (CallSite)true;
                    return (int)v2 /* !! */ ;
                }
                v6 = new Object[2];
                v6[1] = var1_1;
                v6[0] = var12_7;
                var17_10 = PlayerArgument.a(v6);
                
                
                if (var17_10 != null) break block22;
            
                v8 = new Object[3];
                v8[2] = var8_5;
                v8[1] = new Object[0];
                v8[0] = "Player not found in visual range";
                this.f(v8);
                return 1;
            
            }
            
            v10 = ZkmStringPool.a("\u00fd", (Object)StickyTargets.x, (Object)new Object[0], (long)-2429798836701693990L, (long)var2_2);
        
            {
                if (v10 != false) break block23;
                v15 = new Object[1];
                v15[0] = var14_8;
                ** if (ZkmStringPool.a("\u00fd", (Object)StickyTargets.x, (Object)v15, (long)-2333367330147327114L, (long)var2_2) != false) goto lbl78
            }
lbl-1000:
            // 1 sources

            {
                v16 = new Object[3];
                v16[2] = var4_3;
                v16[1] = new Object[0];
                v16[0] = "StickyTargets is disabled";
                this.e(v16);
            }
        }
        ZkmStringPool.a("\u00fd", (Object)StickyTargets.x, (Object)new Object[]{var17_10}, (long)-2653019724882230597L, (long)var2_2);
        v17 = new Object[3];
        v17[2] = var10_6;
        v17[1] = new Object[0];
        v17[0] = "Set target to " + (String)ZkmStringPool.a("\u00fd", (Object)var17_10.getName(), (long)-2559550330396550835L, (long)var2_2);
        this.d(v17);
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

