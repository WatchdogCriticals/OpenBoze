/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
package dev.boze.client.command.commands;

import com.google.gson.JsonObject;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent122;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.gui.components.ClientComponent69;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.gui.components.SlotComponent1;
import dev.boze.client.gui.components.SlotComponent2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.systems.modules.combat.ElytraMace;
import dev.boze.client.systems.modules.combat.Offhand;
import dev.boze.client.systems.modules.combat.PearlPhase;
import dev.boze.client.systems.modules.combat.SpearLunge;
import dev.boze.client.systems.modules.combat.Surround;
import dev.boze.client.systems.modules.legit.AutoMace;
import dev.boze.client.systems.modules.legit.PearlCatch;
import dev.boze.client.systems.modules.misc.FakePlayer;
import dev.boze.client.systems.modules.misc.MCA;
import dev.boze.client.systems.modules.misc.Nuker;
import dev.boze.client.systems.modules.misc.Replenish;
import dev.boze.client.systems.modules.misc.Scaffold;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.systems.modules.movement.Speed;
import dev.boze.client.utils.FileHelper2;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.NoRotateModuleHelper;
import dev.boze.client.utils.data.VersionInfo;
import dev.boze.client.utils.state.BooleanState5;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class DebugCommand
extends ClientComponent4 {
    public static boolean f;
    private static final long g;
    private static final Map k;

    public DebugCommand() {
        super("debug", "Debug", "Debug command", new String[0]);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        CallSite callSite = ZkmStringPool.a("r", (long)4598035099493132157L, (long)l);
        
        Object object = callSite;
        if (l > 0L) {
            if (object != false) return;
            object = VersionInfo.b;
        }
        if (object == false) {
            return;
        }
    
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block2: {
                block3: {
                    long l = g ^ 0x7206F9806F5CL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7518380044256435776L, (long)l);
                    
                    bl = AutoCrystal.z;
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            AutoCrystal.z = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block2: {
                block3: {
                    long l = g ^ 0xFB83EDECE1FL;
                    CallSite callSite = ZkmStringPool.a("r", (long)3957015431158104195L, (long)l);
                    
                    bl = Module.a;
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            Module.a = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block2: {
                block3: {
                    long l = g ^ 0x357A60721F21L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1741733811533131331L, (long)l);
                    
                    bl = ClientComponent122.d;
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            ClientComponent122.d = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block2: {
                block3: {
                    long l = g ^ 0x3992667B0069L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-399229306701929785L, (long)l);
                    
                    bl = AutoCrystal.A;
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            AutoCrystal.A = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block2: {
                block3: {
                    long l = g ^ 0x41920DDEB327L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5463546653571775931L, (long)l);
                    
                    bl = AutoMine.y;
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            AutoMine.y = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block2: {
                block3: {
                    long l = g ^ 0x62D94725C216L;
                    CallSite callSite = ZkmStringPool.a("r", (long)4243316572024736906L, (long)l);
                    
                    bl = ElytraMace.M;
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            ElytraMace.M = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            String string;
            DebugCommand debugCommand;
            boolean bl;
            long l;
            long l2;
            block4: {
                block5: {
                    l2 = g ^ 0x77E673A524ADL;
                    l = l2 ^ 0x2918A0A01B7CL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-2569201541046015439L, (long)l2);
                    
                    bl = ElytraFly.ax;
                    if (callSite == false) break block4;
                    if (bl) break block5;
                
                    bl = true;
                    break block4;
                }
                bl = false;
            }
            
            ElytraFly.ax = bl;
            debugCommand = this;
            string = ElytraFly.ax ? "enabled" : "disabled";
        
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "ElytraFly debug " + string;
            debugCommand.d(objectArray);
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            String string;
            DebugCommand debugCommand;
            boolean bl;
            long l;
            long l2;
            block4: {
                block5: {
                    l2 = g ^ 0x424E06696F3DL;
                    l = l2 ^ 0x1CB0D56C50ECL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7700631085037040237L, (long)l2);
                    
                    bl = PearlCatch.y;
                    if (callSite != false) break block4;
                    if (bl) break block5;
                
                    bl = true;
                    break block4;
                }
                bl = false;
            }
            
            PearlCatch.y = bl;
            debugCommand = this;
            string = PearlCatch.y ? "enabled" : "disabled";
        
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "PearlCatch debug " + string;
            debugCommand.d(objectArray);
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            String string;
            DebugCommand debugCommand;
            boolean bl;
            long l;
            long l2;
            block4: {
                block5: {
                    l2 = g ^ 0x3739E53531CCL;
                    l = l2 ^ 0x69C736300E1DL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-3947092743049642160L, (long)l2);
                    
                    bl = AutoMace.y;
                    if (callSite == false) break block4;
                    if (bl) break block5;
                
                    bl = true;
                    break block4;
                }
                bl = false;
            }
            
            AutoMace.y = bl;
            debugCommand = this;
            string = AutoMace.y ? "enabled" : "disabled";
        
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "AutoMace debug " + string;
            debugCommand.d(objectArray);
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block2: {
                block3: {
                    long l = g ^ 0x20906C82A344L;
                    CallSite callSite = ZkmStringPool.a("r", (long)6607075020121796056L, (long)l);
                    
                    bl = Offhand.y;
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            Offhand.y = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block2: {
                block3: {
                    long l = g ^ 0x159DED94DB63L;
                    CallSite callSite = ZkmStringPool.a("r", (long)2413800757510076877L, (long)l);
                    
                    bl = Surround.y;
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            Surround.y = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            String string;
            DebugCommand debugCommand;
            boolean bl;
            long l;
            long l2;
            long l3;
            block4: {
                block5: {
                    long l4 = l3 = g ^ 0x57A3BA055381L;
                    l2 = l4 ^ 0x7110EA00531FL;
                    l = l4 ^ 0x95D69006C50L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6224597840448622289L, (long)l3);
                    
                    bl = SlotComponent2.a;
                    if (callSite != false) break block4;
                    if (bl) break block5;
                
                    bl = true;
                    break block4;
                }
                bl = false;
            }
            
            Object[] objectArray = new Object[2];
            objectArray[1] = bl;
            objectArray[0] = l2;
            SlotComponent2.a(objectArray);
            debugCommand = this;
            string = SlotComponent2.a ? "enabled" : "disabled";
        
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "SwapDiag debug " + string + ", output goes to latest.log";
            debugCommand.d(objectArray);
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            String string;
            PrintStream printStream;
            boolean bl;
            long l;
            block4: {
                block5: {
                    l = g ^ 0x7610388CEAE5L;
                    CallSite callSite = ZkmStringPool.a("r", (long)1223264469601011787L, (long)l);
                    
                    bl = Scaffold.y;
                    if (callSite != false) break block4;
                    if (bl) break block5;
                
                    bl = true;
                    break block4;
                }
                bl = false;
            }
            
            Scaffold.y = bl;
            printStream = System.out;
            string = Scaffold.y ? "enabled" : "disabled";
        
            printStream.println("[Scaffold] debug " + string);
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block6: {
                block7: {
                    boolean bl2;
                    CallSite callSite;
                    long l;
                    block4: {
                        block5: {
                            l = g ^ 0x6EDB4421D832L;
                            callSite = ZkmStringPool.a("r", (long)2463170232546622108L, (long)l);
                            
                            bl2 = PacketComponent2.a;
                            if (callSite != false) break block4;
                            if (bl2) break block5;
                        
                            bl2 = true;
                            break block4;
                        }
                        bl2 = false;
                    }
                    
                    PacketComponent2.a = bl2;
                    bl = PacketComponent2.b;
                    if (callSite != false) break block6;
                    if (bl) break block7;
                
                    bl = true;
                    break block6;
                }
                bl = false;
            }
            PacketComponent2.b = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            String string;
            DebugCommand debugCommand;
            boolean bl;
            long l;
            long l2;
            block4: {
                block5: {
                    l2 = g ^ 0x3B12BA4B5C69L;
                    l = l2 ^ 0x65EC694E63B8L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6585370708250029323L, (long)l2);
                    
                    bl = PacketComponent2.c;
                    if (callSite == false) break block4;
                    if (bl) break block5;
                
                    bl = true;
                    break block4;
                }
                bl = false;
            }
            
            PacketComponent2.c = bl;
            debugCommand = this;
            string = PacketComponent2.c ? "enabled" : "disabled";
        
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Pickup debug " + string;
            debugCommand.d(objectArray);
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block2: {
                block3: {
                    long l = g ^ 0x558466BD0FE6L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-643031037864525446L, (long)l);
                    
                    bl = MCA.y;
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            MCA.y = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block2: {
                block3: {
                    long l = g ^ 0x74B34FE952CL;
                    CallSite callSite = ZkmStringPool.a("r", (long)8012072885195552642L, (long)l);
                    
                    bl = Replenish.y;
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            Replenish.y = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block2: {
                block3: {
                    long l = g ^ 0x7CA78AF70759L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-23547628553582139L, (long)l);
                    
                    bl = Nuker.y;
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            Nuker.y = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block2: {
                block3: {
                    long l = g ^ 0x34803C7352EEL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6189318448787055502L, (long)l);
                    
                    bl = PearlPhase.y;
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            PearlPhase.y = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            String string;
            DebugCommand debugCommand;
            boolean bl;
            long l;
            long l2;
            block4: {
                block5: {
                    l2 = g ^ 0x697CBD2C6D21L;
                    l = l2 ^ 0x37826E2952F0L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7650416932896005187L, (long)l2);
                    
                    bl = SpearLunge.y;
                    if (callSite == false) break block4;
                    if (bl) break block5;
                
                    bl = true;
                    break block4;
                }
                bl = false;
            }
            
            SpearLunge.y = bl;
            debugCommand = this;
            string = SpearLunge.y ? "enabled" : "disabled";
        
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "SpearLunge debug " + string;
            debugCommand.d(objectArray);
            return 1;
        }));
        literalArgumentBuilder.then(((LiteralArgumentBuilder)DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            long l;
            long l2 = l = g ^ 0x68A60026749BL;
            long l3 = l2 ^ 0x6E37A46E2E8BL;
            long l4 = l2 ^ 0x3658D3234B4AL;
            long l5 = l2 ^ 0x2CC0212EDBFBL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l5;
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)FakePlayer.x, (Object)objectArray, (long)-8346696901851783561L, (long)l);
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = callSite;
            objectArray2[2] = "fakeplayer";
            objectArray2[1] = Bootstrap.c;
            objectArray2[0] = l3;
            GETFileHelper.e(objectArray2);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l4;
            objectArray3[1] = new Object[0];
            objectArray3[0] = "Saved path to .minecraft/Boze";
            this.d(objectArray3);
            return 1;
        }))).then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            long l;
            long l2 = l = g ^ 0x5B22BAB20443L;
            long l3 = l2 ^ 0x255124D8B91FL;
            long l4 = l2 ^ 0x6DF8A58EC48L;
            long l5 = l2 ^ 0x25E107B25E2EL;
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = l5;
                objectArray[1] = "fakeplayer";
                objectArray[0] = Bootstrap.c;
                JsonObject jsonObject = GETFileHelper.a(objectArray);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = jsonObject;
                objectArray2[0] = l3;
                ZkmStringPool.a("\u00fd", (Object)FakePlayer.x, (Object)objectArray2, (long)-186887430474629047L, (long)l);
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l4;
                objectArray[1] = new Object[0];
                objectArray[0] = "Error loading path file, make sure it's .minecraft/Boze/fakeplayer.json";
                this.f(objectArray);
            }
            return 1;
        })));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            long l = g ^ 0x6D90A087E390L;
            long l2 = l ^ 0x5932FE7D622FL;
            try {
                FileWriter fileWriter = new FileWriter(new File(Bootstrap.c, "features.md"));
                FileHelper2 fileHelper2 = new FileHelper2(fileWriter);
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                fileHelper2.a(objectArray);
                fileWriter.close();
            }
            catch (IOException iOException) {
                // empty catch block
            }
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block7: {
                block8: {
                    long l = g ^ 0x14A915168A52L;
                    CallSite callSite = ZkmStringPool.a("r", (long)8092557540626704636L, (long)l);
                    
                    bl = SlotComponent1.a;
                    if (callSite != false) break block7;
                
                    {
                        if (!bl) break block8;
                    }
                    Bootstrap.d.unsubscribe(SlotComponent1.class);
                    SlotComponent1.a = false;
                    return 1;
                }
                Bootstrap.d.subscribe(SlotComponent1.class);
                bl = true;
            }
            SlotComponent1.a = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block7: {
                block8: {
                    long l = g ^ 0x3E0B53C18003L;
                    CallSite callSite = ZkmStringPool.a("r", (long)8716177367379496607L, (long)l);
                    
                    bl = SlotComponent1.a;
                    if (callSite == false) break block7;
                
                    {
                        if (!bl) break block8;
                    }
                    Bootstrap.d.unsubscribe(SlotComponent1.class);
                    SlotComponent1.a = false;
                    SlotComponent1.b = false;
                    return 1;
                }
                Bootstrap.d.subscribe(SlotComponent1.class);
                SlotComponent1.a = true;
                bl = true;
            }
            SlotComponent1.b = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            block2: {
                block3: {
                    long l = g ^ 0x1A175C25B6C4L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5634338754028140632L, (long)l);
                    
                    bl = Speed.y;
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            Speed.y = bl;
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            boolean bl;
            long l;
            block7: {
                block8: {
                    long l2 = g ^ 0x78C14153F6ACL;
                    l = l2 ^ 0x263F9256C97DL;
                    CallSite callSite = ZkmStringPool.a("r", (long)1033949848432687152L, (long)l2);
                    
                    bl = ClientComponent69.a;
                    if (callSite == false) break block7;
                
                    {
                        if (!bl) break block8;
                    }
                    Bootstrap.d.unsubscribe(ClientComponent69.class);
                    ClientComponent69.a = false;
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "Gradient debug disabled";
                    this.d(objectArray);
                    return 1;
                }
                Bootstrap.d.subscribe(ClientComponent69.class);
                bl = true;
            }
            ClientComponent69.a = bl;
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Gradient debug enabled";
            this.d(objectArray);
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            String string;
            DebugCommand debugCommand;
            boolean bl;
            long l;
            long l2;
            block4: {
                block5: {
                    l2 = g ^ 0x4688E05FA77AL;
                    l = l2 ^ 0x1876335A98ABL;
                    CallSite callSite = ZkmStringPool.a("r", (long)6730304277996078548L, (long)l2);
                    
                    bl = BooleanState5.a;
                    if (callSite != false) break block4;
                    if (bl) break block5;
                
                    bl = true;
                    break block4;
                }
                bl = false;
            }
            
            BooleanState5.a = bl;
            debugCommand = this;
            string = BooleanState5.a ? "enabled" : "disabled";
        
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Color debug " + string;
            debugCommand.d(objectArray);
            return 1;
        }));
        literalArgumentBuilder.then(DebugCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes(commandContext -> {
            long l = g ^ 0x51876426CA25L;
            long l2 = l ^ 0x2B7CBB82F580L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            NoRotateModuleHelper.d(objectArray);
            return 1;
        }));
    }

    static {
        g = 64527931866357L;
        k = new HashMap(13);
        f = false;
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

