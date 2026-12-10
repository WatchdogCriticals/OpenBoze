/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.arguments.LongArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent149;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.systems.modules.movement.AutoPilot;
import dev.boze.client.utils.BaritoneBlockHelper;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.phys.Vec3;

public class AutoPilotCommand
extends ClientComponent4 {
    private static final long f = 121294332195338L;
    private static final Map i = new HashMap(13);

    public AutoPilotCommand() {
        super("autopilot", "AutoPilot", "Elytra Auto Pilot", new String[]{"ap"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = IntegerArgumentType.integer();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eq.c>";
        literalArgumentBuilder.then(AutoPilotCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eq.c>"}).then(AutoPilotCommand.a(objectArray2).executes(this::lambda$build$0)));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = IntegerArgumentType.integer();
        objectArray3[0] = "X";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = IntegerArgumentType.integer();
        objectArray4[0] = "Z";
        literalArgumentBuilder.then(AutoPilotCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eq.c>"}).then(AutoPilotCommand.a(objectArray3).then(AutoPilotCommand.a(objectArray4).executes(commandContext -> {
            long l;
            block30: {
                long l2;
                long l3;
                block28: {
                    long l4;
                    long l5;
                    block29: {
                        long l6;
                        long l7;
                        block27: {
                            CallSite callSite;
                            long l8 = l3 = f ^ 0x3C91D5050AA2L;
                            l7 = l8 ^ 0x371A938B3B5EL;
                            l6 = l8 ^ 0x5ED1C79A7A82L;
                            l5 = l8 ^ 0x1ADE9BA08FCFL;
                            l2 = l8 ^ 0x7877E044D5A3L;
                            l = l8 ^ 0x2EE20F22EC3EL;
                            l4 = l8 ^ 0x5C9F9D9C782EL;
                            CallSite callSite2 = ZkmStringPool.a("r", (long)9097824220578359027L, (long)l3);
                            
                            callSite = ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (Object)new Object[0], (long)9094940169139410858L, (long)l3);
                        
                            {
                                if (callSite != false) break block27;
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l6;
                            objectArray[0] = true;
                            ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (Object)objectArray, (long)9018026100919258946L, (long)l3);
                        }
                        
                        
                        if (!AutoPilotCommand.l.level.dimension().identifier().getPath().equals("the_nether")) break block28;
                    
                    
                        {
                            if (BaritoneBlockHelper.a()) break block29;
                        }
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l7;
                        objectArray[1] = new Object[0];
                        objectArray[0] = "Baritone is required for Nether AutoPilot.";
                        this.e(objectArray);
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l6;
                        objectArray2[0] = false;
                        ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (Object)objectArray2, (long)9018026100919258946L, (long)l3);
                        return 1;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = true;
                    objectArray[0] = l5;
                    BaritoneBlockHelper.bj(objectArray);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l4;
                    objectArray3[0] = "goto " + IntegerArgumentType.getInteger((CommandContext)commandContext, (String)"X") + " " + IntegerArgumentType.getInteger((CommandContext)commandContext, (String)"Z");
                    BaritoneBlockHelper.a(objectArray3);
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l4;
                    objectArray4[0] = "elytra";
                    BaritoneBlockHelper.a(objectArray4);
                    return 1;
                }
                
                
                if (!AutoPilotCommand.l.player.isFallFlying()) break block30;
            
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    double d = ClientComponent149.E - (double)AutoPilot.x.B.a(objectArray);
                    if ((d == 0.0 ? 0 : (d > 0.0 ? 1 : -1)) <= 0) break block30;
                }
                ClientComponent149.j = true;
                ClientComponent149.w = IntegerArgumentType.getInteger((CommandContext)commandContext, (String)"X");
                ClientComponent149.x = IntegerArgumentType.getInteger((CommandContext)commandContext, (String)"Z");
                ClientComponent149.z = true;
                ClientComponent149.n = 3.0;
                return 1;
            }
            ClientComponent149.w = IntegerArgumentType.getInteger((CommandContext)commandContext, (String)"X");
            ClientComponent149.x = IntegerArgumentType.getInteger((CommandContext)commandContext, (String)"Z");
            ClientComponent149.y = true;
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ClientComponent149.b(objectArray);
            return 1;
        }))));
        literalArgumentBuilder.then(AutoPilotCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eq.c>"}).executes(this::lambda$build$2));
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = LongArgumentType.longArg();
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eq.c>";
        literalArgumentBuilder.then(AutoPilotCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eq.c>"}).then(AutoPilotCommand.a(objectArray5).executes(commandContext -> {
            long l;
            block5: {
                int n;
                long l2;
                long l3 = l2 = f ^ 0x6C64A4F129BBL;
                long l4 = l3 ^ 0x67EFE27F1847L;
                l = l3 ^ 0x4697AD3090F5L;
                CallSite callSite = ZkmStringPool.a("r", (long)6895314135264094680L, (long)l2);
                
                n = BaritoneBlockHelper.a();
                if (callSite == false) return n;
            
                {
                    if (n != 0) break block5;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l4;
                objectArray[1] = new Object[0];
                objectArray[0] = "Baritone is not loaded.";
                this.e(objectArray);
                return 1;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = LongArgumentType.getLong((CommandContext)commandContext, (String)"value");
            BaritoneBlockHelper.cm(objectArray);
            return 1;
        })));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$2(CommandContext var1_1) {
        block40: {
            block38: {
                block39: {
                    block36: {
                        block37: {
                            block34: {
                                block35: {
                                    v0 = var2_2 = AutoPilotCommand.f ^ 119151535655197L;
                                    var4_3 = v0 ^ 114166245046497L;
                                    var6_4 = v0 ^ 15522857646397L;
                                    var8_5 = v0 ^ 112433353046067L;
                                    var10_6 = v0 ^ 13539488856977L;
                                    var12_7 = ZkmStringPool.a("r", (long)9078876567365789004L, (long)var2_2);
                                    
                                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (Object)new Object[0], (long)9045734020877145109L, (long)var2_2);
                                    if (var12_7 != false) break block34;
                                
                                    {
                                        if (v1 /* !! */  != false) break block35;
                                    }
                                    v4 = new Object[2];
                                    v4[1] = var6_4;
                                    v4[0] = true;
                                    ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (Object)v4, (long)9122364552469433597L, (long)var2_2);
                                }
                                v1 /* !! */  = (CallSite)AutoPilotCommand.l.level.dimension().identifier().getPath().equals("the_nether");
                            }
                            var13_8 = v1 /* !! */ ;
                            
                            v5 /* !! */  = var13_8;
                            if (var12_7 != false) break block36;
                        
                            {
                                if (v5 /* !! */  == false) break block37;
                                ** if (BaritoneBlockHelper.a()) goto lbl58
                            }
lbl-1000:
                            // 1 sources

                            {
                                v10 = new Object[3];
                                v10[2] = var4_3;
                                v10[1] = new Object[0];
                                v10[0] = "Baritone is required for Nether AutoPilot.";
                                this.e(v10);
                                v11 = new Object[2];
                                v11[1] = var6_4;
                                v11[0] = false;
                                ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (Object)v11, (long)9122364552469433597L, (long)var2_2);
                                return 1;
                            }
                        }
                        v5 /* !! */  = (CallSite)AutoPilotCommand.l.level.dimension().identifier().getPath().equals("the_nether");
                    }
                    
                    if (var12_7 != false) break block38;
                
                    {
                        if (v5 /* !! */  == false) break block39;
                    }
                    v14 = new Object[2];
                    v14[1] = var10_6;
                    v14[0] = "stop";
                    BaritoneBlockHelper.a(v14);
                    return 1;
                }
                v5 /* !! */  = (CallSite)ClientComponent149.j;
            }
            
            if (var12_7 != false) return (int)v5 /* !! */ ;
        
            {
                if (v5 /* !! */  == false) break block40;
                ** if (AutoPilotCommand.l.player != null) goto lbl96
            }
lbl95:
            // 1 sources

            return 1;
lbl96:
            // 1 sources

            v19 = new Object[3];
            v19[2] = var8_5;
            v19[1] = new Object[0];
            v19[0] = "Landing...";
            this.d(v19);
            AutoPilotCommand.l.options.keyUse.setDown(false);
            ClientComponent149.A = true;
        }
        v5 /* !! */  = (CallSite)true;
        return (int)v5 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block31: {
            block30: {
                block29: {
                    v0 = var2_2 = AutoPilotCommand.f ^ 94626018738930L;
                    var4_3 = v0 ^ 102823944909582L;
                    var6_4 = v0 ^ 57517206188754L;
                    var8_5 = v0 ^ 123422740727711L;
                    var10_6 = v0 ^ 20795753111027L;
                    var12_7 = v0 ^ 75299569804398L;
                    var14_8 = v0 ^ 59380584329342L;
                    var16_9 = ZkmStringPool.a("r", (long)-5406525416943943023L, (long)var2_2);
                    
                    v1 = ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (Object)new Object[0], (long)-5303026513409302534L, (long)var2_2);
                
                    {
                        if (v1 != false) break block29;
                    }
                    v4 = new Object[2];
                    v4[1] = var6_4;
                    v4[0] = true;
                    ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (Object)v4, (long)-5371074257235179758L, (long)var2_2);
                }
                var17_10 = AutoPilotCommand.l.player.position().add(Vec3.directionFromRotation((float)0.0f, (float)AutoPilotCommand.l.player.getViewYRot(AutoPilotCommand.l.getDeltaTracker().getGameTimeDeltaPartialTick(true))).normalize().scale((double)((Integer)var1_1.getArgument("distance", Integer.class)).intValue()));
                
                v5 = AutoPilotCommand.l.level.dimension().identifier().getPath().equals("the_nether");
            
                {
                    if (!v5) break block30;
                    ** if (BaritoneBlockHelper.a()) goto lbl55
                }
lbl-1000:
                // 1 sources

                {
                    v10 = new Object[3];
                    v10[2] = var4_3;
                    v10[1] = new Object[0];
                    v10[0] = "Baritone is required for Nether AutoPilot.";
                    this.e(v10);
                    v11 = new Object[2];
                    v11[1] = var6_4;
                    v11[0] = false;
                    ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (Object)v11, (long)-5371074257235179758L, (long)var2_2);
                    return 1;
                }
lbl55:
                // 1 sources

                v12 = new Object[2];
                v12[1] = true;
                v12[0] = var8_5;
                BaritoneBlockHelper.bj(v12);
                v13 = new Object[2];
                v13[1] = var14_8;
                v13[0] = "goto " + (int)var17_10.x + " " + (int)var17_10.z;
                BaritoneBlockHelper.a(v13);
                v14 = new Object[2];
                v14[1] = var14_8;
                v14[0] = "elytra";
                BaritoneBlockHelper.a(v14);
                return 1;
            }
            
            
            if (!AutoPilotCommand.l.player.isFallFlying()) break block31;
        
        
            {
                v20 = new Object[1];
                v20[0] = var10_6;
                cfr_temp_0 = ClientComponent149.E - (double)AutoPilot.x.B.a(v20);
                if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) <= 0) break block31;
            }
            ClientComponent149.j = true;
            ClientComponent149.w = (int)var17_10.x;
            ClientComponent149.x = (int)var17_10.z;
            ClientComponent149.z = true;
            ClientComponent149.n = 3.0;
            return 1;
        }
        ClientComponent149.w = (int)var17_10.x;
        ClientComponent149.x = (int)var17_10.z;
        ClientComponent149.y = true;
        v21 = new Object[1];
        v21[0] = var12_7;
        ClientComponent149.b(v21);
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

