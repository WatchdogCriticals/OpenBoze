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
import dev.boze.client.command.arguments.ModuleArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Fonts;
import dev.boze.client.systems.modules.client.Friends;
import dev.boze.client.systems.modules.client.Gui;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.client.IRC;
import dev.boze.client.systems.modules.client.Notifications;
import dev.boze.client.systems.modules.hud.ArrayList;
import dev.boze.client.systems.modules.hud.Binds;
import dev.boze.client.systems.modules.hud.Coordinates;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.systems.modules.misc.Watermark;
import dev.boze.client.utils.state.DoubleState4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ResetCommand
extends ClientComponent4 {
    private static final long f = 66070256104382L;
    private static final Map i = new HashMap(13);

    public ResetCommand() {
        super("reset", "Reset", "Resets your Boze config", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(ResetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg.c>"}).executes(commandContext -> {
            long l = f ^ 0x2731572243A5L;
            Iterator iterator = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)8434773143660814440L, (long)l))).a.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)8366292550830932594L, (long)l);
            while (iterator.hasNext()) {
                Module module = (Module)iterator.next();
                ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[]{module.c}, (long)8474477078389610202L, (long)l);
                if (callSite != false) continue;
            }
            return 1;
        }));
        literalArgumentBuilder.then(ResetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg.c>"}).executes(commandContext -> {
            long l = f ^ 0x726BA4E714B4L;
            Iterator iterator = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)2458684088789055353L, (long)l))).a.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)2442053058571991377L, (long)l);
            while (true) {
                Module module;
                block16: {
                    block15: {
                        Module module2;
                        if (!iterator.hasNext()) {
                            return 1;
                        }
                        module = (Module)iterator.next();
                        
                        module2 = module;
                    
                        {
                            if (module2 != Gui.x) break block15;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = 344;
                        objectArray[0] = true;
                        module.i.b(objectArray);
                        continue;
                    }
                    
                    
                    if (module != HUD.x) break block16;
                
                    Object[] objectArray = new Object[2];
                    objectArray[1] = 259;
                    objectArray[0] = true;
                    module.i.b(objectArray);
                    continue;
                
                }
                module.i.c(new Object[]{ClientComponent113.a(new Object[0])});
            }
        }));
        literalArgumentBuilder.then(ResetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg.c>"}).executes(commandContext -> {
            long l = f ^ 0x677254703423L;
            Iterator iterator = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)182419145767917550L, (long)l))).a.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)104989378291554758L, (long)l);
            block0: while (iterator.hasNext()) {
                Module module = (Module)iterator.next();
                module.f = false;
                Iterator iterator2 = ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[0], (long)138030641001142481L, (long)l).iterator();
                while (iterator2.hasNext()) {
                    OptionBase optionBase = (OptionBase)iterator2.next();
                    optionBase.c = false;
                    if (callSite != false) continue block0;
                }
                if (callSite == false) continue;
            }
            return 1;
        }));
        literalArgumentBuilder.then(ResetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg.c>"}).executes(commandContext -> {
            long l = f ^ 0x7539B3907607L;
            Iterator iterator = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)4660107913385891274L, (long)l))).a.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)4735914028305774544L, (long)l);
            while (iterator.hasNext()) {
                Module module = (Module)iterator.next();
                ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[]{true}, (long)4681132249110377092L, (long)l);
                if (callSite != false) continue;
            }
            return 1;
        }));
        literalArgumentBuilder.then(ResetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg.c>"}).executes(commandContext -> {
            block5: {
                long l = f ^ 0x8E5869818FFL;
                long l2 = l ^ 0x6BEA2A492AEAL;
                Iterator iterator = ZkmStringPool.a("\u00fd", (Object)Gui.x, (Object)new Object[0], (long)3257806452262581261L, (long)l).iterator();
                CallSite callSite = ZkmStringPool.a("r", (long)3290038816666678554L, (long)l);
                while (iterator.hasNext()) {
                    OptionBase optionBase = (OptionBase)iterator.next();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    optionBase.b(objectArray);
                    optionBase.c(new Object[]{false});
                    if (callSite == false) continue;
                }
                for (Object object : ZkmStringPool.a("r", (long)3433760333147657892L, (long)l)) {
                    
                    ((HudGraphMode)((Object)((Object)object))).extended = true;
                    ((HudGraphMode)((Object)((Object)object))).x = -1.0;
                    ((HudGraphMode)((Object)((Object)object))).y = -1.0;
                    ((HudGraphMode)((Object)((Object)object))).locked = true;
                    if (callSite == false) {
                        continue;
                    }
                    break block5;
                
                }
                DoubleState4.e = -1.0;
                DoubleState4.f = -1.0;
                DoubleState4.d = true;
                ClickGuiScreen.j.init();
            }
            return 1;
        }));
        literalArgumentBuilder.then(ResetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg.c>"}).executes(commandContext -> {
            DoubleState4.e = -1.0;
            DoubleState4.f = -1.0;
            DoubleState4.d = true;
            ClickGuiScreen.j.init();
            return 1;
        }));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ModuleArgument.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fg.c>";
        literalArgumentBuilder.then(ResetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg.c>"}).then(ResetCommand.a(objectArray2).executes(commandContext -> {
            long l = f ^ 0x450CE19A2C08L;
            long l2 = l ^ 0x8E0B870BEE7L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "module";
            objectArray[0] = commandContext;
            Module module = ModuleArgument.a(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = module;
            this.h(objectArray2);
            return 1;
        })));
        literalArgumentBuilder.then(ResetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg.c>"}).executes(this::lambda$build$7));
        literalArgumentBuilder.then(ResetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg.c>"}).executes(commandContext -> {
            block4: {
                long l;
                long l2 = l = f ^ 0x580273C10D4L;
                long l3 = l2 ^ 0x5ADEFCA0629BL;
                long l4 = l2 ^ 0x23652E8C7A8L;
                Iterator iterator = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)2774067619663590169L, (long)l))).a.iterator();
                CallSite callSite = ZkmStringPool.a("r", (long)2840126559553589507L, (long)l);
                while (iterator.hasNext()) {
                    Module module = (Module)iterator.next();
                    
                    Object[] objectArray = new Object[2];
                    objectArray[1] = module;
                    objectArray[0] = l3;
                    this.i(objectArray);
                    if (callSite != false) {
                        continue;
                    }
                    break block4;
                
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = new Object[0];
                objectArray[2] = "Reset all (highlight)visuals";
                objectArray[1] = "Reset";
                objectArray[0] = l4;
                ChatImpl.d(objectArray);
            }
            return 1;
        }));
        literalArgumentBuilder.then(ResetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg.c>"}).executes(commandContext -> {
            block4: {
                long l;
                long l2 = l = f ^ 0x1C11B0B6CD39L;
                long l3 = l2 ^ 0x6CE15C630742L;
                long l4 = l2 ^ 0x1BA7C5621A45L;
                Iterator iterator = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-319071277954568460L, (long)l))).a.iterator();
                CallSite callSite = ZkmStringPool.a("r", (long)-545353182993768228L, (long)l);
                while (iterator.hasNext()) {
                    Module module = (Module)iterator.next();
                    
                    Object[] objectArray = new Object[2];
                    objectArray[1] = module;
                    objectArray[0] = l3;
                    this.j(objectArray);
                    if (callSite == false) {
                        continue;
                    }
                    break block4;
                
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = new Object[0];
                objectArray[2] = "Reset all (highlight)main(default) settings";
                objectArray[1] = "Reset";
                objectArray[0] = l4;
                ChatImpl.d(objectArray);
            }
            return 1;
        }));
        literalArgumentBuilder.then(ResetCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg.c>"}).executes(commandContext -> {
            block4: {
                long l;
                long l2 = l = f ^ 0x207F42A3C095L;
                long l3 = l2 ^ 0xE70599C819CL;
                long l4 = l2 ^ 0x27C9377717E9L;
                Iterator iterator = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-703034116963441832L, (long)l))).a.iterator();
                CallSite callSite = ZkmStringPool.a("r", (long)-636399591209057982L, (long)l);
                while (iterator.hasNext()) {
                    Module module = (Module)iterator.next();
                    
                    Object[] objectArray = new Object[2];
                    objectArray[1] = module;
                    objectArray[0] = l3;
                    this.k(objectArray);
                    if (callSite != false) {
                        continue;
                    }
                    break block4;
                
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = new Object[0];
                objectArray[2] = "Reset all (highlight)client(default) settings";
                objectArray[1] = "Reset";
                objectArray[0] = l4;
                ChatImpl.d(objectArray);
            }
            return 1;
        }));
        literalArgumentBuilder.executes(commandContext -> {
            block5: {
                long l = f ^ 0x4AB84B93B6E7L;
                long l2 = l ^ 0x75412792408L;
                Iterator iterator = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-9201917313700752086L, (long)l))).a.iterator();
                CallSite callSite = ZkmStringPool.a("r", (long)-9126149685982546128L, (long)l);
                while (iterator.hasNext()) {
                    Module module = (Module)iterator.next();
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l2;
                    objectArray[0] = module;
                    this.h(objectArray);
                    if (callSite != false) continue;
                }
                for (Object object : ZkmStringPool.a("r", (long)-9097437783435478852L, (long)l)) {
                    
                    ((HudGraphMode)((Object)((Object)object))).extended = true;
                    ((HudGraphMode)((Object)((Object)object))).x = -1.0;
                    ((HudGraphMode)((Object)((Object)object))).y = -1.0;
                    ((HudGraphMode)((Object)((Object)object))).locked = true;
                    if (callSite != false) {
                        continue;
                    }
                    break block5;
                
                }
                ClickGuiScreen.j.init();
            }
            return 1;
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        long l;
        Scale scale;
        long l2;
        block28: {
            block27: {
                block26: {
                    block25: {
                        boolean bl;
                        l2 = (Long)objectArray[0];
                        scale = (Scale)objectArray[1];
                        l = (l2 = f ^ l2) ^ 0x48E12244B34FL;
                        CallSite callSite = ZkmStringPool.a("r", (long)-5220550624925814978L, (long)l2);
                        
                        bl = scale instanceof ArrayList;
                    
                        {
                            if (!bl) break block25;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l;
                        objectArray2[0] = true;
                        ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray2, (long)-5410124126157240689L, (long)l2);
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = 0.0;
                        ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray3, (long)-5419067158736085813L, (long)l2);
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = 0.0;
                        ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray4, (long)-5367131979394509608L, (long)l2);
                        ZkmStringPool.a("\u00fd", (Object)scale, (Object)new Object[]{2}, (long)-5433797034763141999L, (long)l2);
                        return;
                    }
                    
                    
                    if (!(scale instanceof Binds)) break block26;
                
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l;
                    objectArray5[0] = true;
                    ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray5, (long)-5410124126157240689L, (long)l2);
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = 0.0;
                    ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray6, (long)-5419067158736085813L, (long)l2);
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = 0.0;
                    ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray7, (long)-5367131979394509608L, (long)l2);
                    ZkmStringPool.a("\u00fd", (Object)scale, (Object)new Object[]{1}, (long)-5433797034763141999L, (long)l2);
                    ZkmStringPool.a("\u00fd", (Object)scale, (Object)new Object[]{true}, (long)-5220608429386867907L, (long)l2);
                    return;
                
                }
                
                
                if (!(scale instanceof Coordinates)) break block27;
            
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = l;
                objectArray8[0] = true;
                ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray8, (long)-5410124126157240689L, (long)l2);
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = 0.0;
                ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray9, (long)-5419067158736085813L, (long)l2);
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = 0.0;
                ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray10, (long)-5367131979394509608L, (long)l2);
                ZkmStringPool.a("\u00fd", (Object)scale, (Object)new Object[]{3}, (long)-5433797034763141999L, (long)l2);
                return;
            
            }
            
            
            if (!(scale instanceof Watermark)) break block28;
        
            Object[] objectArray11 = new Object[2];
            objectArray11[1] = l;
            objectArray11[0] = true;
            ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray11, (long)-5410124126157240689L, (long)l2);
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = 0.0;
            ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray12, (long)-5419067158736085813L, (long)l2);
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = 0.0;
            ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray13, (long)-5367131979394509608L, (long)l2);
            ZkmStringPool.a("\u00fd", (Object)scale, (Object)new Object[]{1}, (long)-5433797034763141999L, (long)l2);
            return;
        
        }
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = l;
        objectArray14[0] = false;
        ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray14, (long)-5410124126157240689L, (long)l2);
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5458788239216946976L, (long)l2) * 1.5 * GuiHelper4.a;
        ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray15, (long)-5419067158736085813L, (long)l2);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5458788239216946976L, (long)l2) / 4.0 * GuiHelper4.a;
        ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray16, (long)-5367131979394509608L, (long)l2);
        ZkmStringPool.a("\u00fd", (Object)scale, (Object)new Object[]{1}, (long)-5433797034763141999L, (long)l2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h(Object[] var1_1) {
        block52: {
            block51: {
                block49: {
                    block48: {
                        block47: {
                            block46: {
                                block45: {
                                    block44: {
                                        var2_2 = (Module)var1_1[0];
                                        var3_3 = (Long)var1_1[1];
                                        v0 = var3_3 = ResetCommand.f ^ var3_3;
                                        var5_4 = v0 ^ 72556004544709L;
                                        var7_5 = v0 ^ 129579987628726L;
                                        var9_6 = v0 ^ 58322677993524L;
                                        var11_7 = v0 ^ 20842857534276L;
                                        var13_8 = ZkmStringPool.a("r", (long)-7570730787856998266L, (long)var3_3);
                                        var14_9 = ZkmStringPool.a("\u00fd", (Object)var2_2, (Object)new Object[0], (long)-7739307678102352477L, (long)var3_3).iterator();
                                        while (var14_9.hasNext()) {
                                            var15_11 = (OptionBase)var14_9.next();
                                            try {
                                                v1 = new Object[1];
                                                v1[0] = var11_7;
                                                var15_11.b(v1);
                                                v2 = new Object[1];
                                                v2[0] = var7_5;
                                                var17_13 = var15_11.a(v2).toString();
                                                var18_14 = ZkmStringPool.a("\u00fd", (Object)var2_2, (long)-7645888538811349116L, (long)var3_3);
                                                var19_15 = var15_11.a;
                                                System.out.println("Resetting setting " + var19_15 + " in " + (String)var18_14 + " to " + var17_13);
                                                var15_11.c(new Object[]{false});
                                            }
                                            catch (Exception var16_12) {
                                                System.out.println("Failed to reset setting " + var15_11.a + " in " + (String)ZkmStringPool.a("\u00fd", (Object)var2_2, (long)-7645888538811349116L, (long)var3_3));
                                            }
                                        }
                                        v3 = var2_2;
                                        {
                                            catch (Exception v4) {
                                                throw ZkmStringPool.a("r", (Object)v4, (long)-7741177058004060599L, (long)var3_3);
                                            }
                                        }
                                        if (v3 != IRC.x) {
                                            break block44;
                                        }
                                        ** GOTO lbl82
                                    }
                                    v5 = var2_2;
                                    break block45;
                                    catch (Exception v6) {
                                        throw ZkmStringPool.a("r", (Object)v6, (long)-7741177058004060599L, (long)var3_3);
                                    }
                                }
                                if (v5 != Friends.x) {
                                    break block46;
                                }
                                ** GOTO lbl82
                                catch (Exception v7) {
                                    throw ZkmStringPool.a("r", (Object)v7, (long)-7741177058004060599L, (long)var3_3);
                                }
                            }
                            v8 = var2_2;
                            break block47;
                            catch (Exception v9) {
                                throw ZkmStringPool.a("r", (Object)v9, (long)-7741177058004060599L, (long)var3_3);
                            }
                        }
                        if (v8 != Fonts.x) {
                            break block48;
                        }
                        ** GOTO lbl82
                        catch (Exception v10) {
                            throw ZkmStringPool.a("r", (Object)v10, (long)-7741177058004060599L, (long)var3_3);
                        }
                    }
                    v11 = var2_2;
                    break block49;
                    catch (Exception v12) {
                        throw ZkmStringPool.a("r", (Object)v12, (long)-7741177058004060599L, (long)var3_3);
                    }
                }
                try {
                    block50: {
                        try {
                            block54: {
                                if (v11 != Notifications.x) break block50;
                                break block54;
                                catch (Exception v13) {
                                    throw ZkmStringPool.a("r", (Object)v13, (long)-7741177058004060599L, (long)var3_3);
                                }
                            }
                            v14 = var2_2;
                        }
                        catch (Exception v15) {
                            throw ZkmStringPool.a("r", (Object)v15, (long)-7741177058004060599L, (long)var3_3);
                        }
                        v16 = new Object[2];
                        v16[1] = var5_4;
                        v16[0] = true;
                        ZkmStringPool.a("\u00fd", (Object)v14, (Object)v16, (long)-7538627920160054011L, (long)var3_3);
                        break block51;
                    }
                    v17 = var2_2;
                }
                catch (Exception v18) {
                    throw ZkmStringPool.a("r", (Object)v18, (long)-7741177058004060599L, (long)var3_3);
                }
                v19 = new Object[2];
                v19[1] = var5_4;
                v19[0] = false;
                ZkmStringPool.a("\u00fd", (Object)v17, (Object)v19, (long)-7538627920160054011L, (long)var3_3);
            }
            System.out.println("Resetting " + (String)ZkmStringPool.a("\u00fd", (Object)var2_2, (long)-7645888538811349116L, (long)var3_3) + " state set to " + (boolean)ZkmStringPool.a("\u00fd", (Object)var2_2, (Object)new Object[0], (long)-7750509377068024339L, (long)var3_3));
            v20 = var2_2;
            {
                catch (Exception v21) {
                    throw ZkmStringPool.a("r", (Object)v21, (long)-7741177058004060599L, (long)var3_3);
                }
            }
            if (v20 == Gui.x) {
                break block52;
            }
            ** GOTO lbl126
        }
        v22 = new Object[2];
        v22[1] = 344;
        v22[0] = true;
        var2_2.i.b(v22);
        ** GOTO lbl149
        catch (Exception v23) {
            try {
                throw ZkmStringPool.a("r", (Object)v23, (long)-7741177058004060599L, (long)var3_3);
lbl126:
                // 1 sources

                v24 = var2_2;
                ** GOTO lbl132
            }
            catch (Exception v25) {
                throw ZkmStringPool.a("r", (Object)v25, (long)-7741177058004060599L, (long)var3_3);
lbl132:
                // 2 sources

                if (v24 != HUD.x) ** GOTO lbl142
                v26 = new Object[2];
                v26[1] = 259;
                v26[0] = true;
                var2_2.i.b(v26);
                ** GOTO lbl149
                catch (Exception v27) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v27, (long)-7741177058004060599L, (long)var3_3);
lbl142:
                        // 1 sources

                        v28 = var2_2;
                        ** GOTO lbl147
                    }
                    catch (Exception v29) {
                        try {
                            block53: {
                                throw ZkmStringPool.a("r", (Object)v29, (long)-7741177058004060599L, (long)var3_3);
lbl147:
                                // 1 sources

                                v28.i.c(new Object[]{ClientComponent113.a(new Object[0])});
lbl149:
                                // 3 sources

                                try {
                                    if (!(var2_2 instanceof Scale)) break block53;
                                }
                                catch (Exception v30) {
                                    throw ZkmStringPool.a("r", (Object)v30, (long)-7741177058004060599L, (long)var3_3);
                                }
                                var14_9 = (Scale)var2_2;
                                v31 = new Object[2];
                                v31[1] = var14_9;
                                v31[0] = var9_6;
                                this.g(v31);
                            }
                            ZkmStringPool.a("\u00fd", (Object)var2_2, (Object)new Object[]{false}, (long)-7581147509989645677L, (long)var3_3);
                            ZkmStringPool.a("\u00fd", (Object)var2_2, (Object)new Object[]{false}, (long)-7618922646360285127L, (long)var3_3);
                            ZkmStringPool.a("\u00fd", (Object)var2_2, (Object)new Object[]{true}, (long)-7520804427619981870L, (long)var3_3);
                            ZkmStringPool.a("\u00fd", (Object)var2_2, (Object)new Object[]{var2_2.c}, (long)-7534747804469054418L, (long)var3_3);
                            return;
                        }
                        catch (Exception var14_10) {
                            System.out.println("Failed to reset " + (String)ZkmStringPool.a("\u00fd", (Object)var2_2, (long)-7645888538811349116L, (long)var3_3));
                        }
                    }
                }
            }
        }
    }

    /*
     * Exception decompiling
     */
    private void i(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 3 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    /*
     * Exception decompiling
     */
    private void j(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[TRYBLOCK]], but top level block is 28[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    /*
     * Exception decompiling
     */
    private void k(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$7(CommandContext var1_1) {
        var2_2 = ResetCommand.f ^ 69021504481850L;
        var4_3 = var2_2 ^ 126624421591253L;
        var7_4 = ZkmStringPool.a("r", (Object)new Object[0], (long)-7164861371857008137L, (long)var2_2).a.iterator();
        var6_5 = ZkmStringPool.a("r", (long)-6958722245800736801L, (long)var2_2);
        while (true) {
            if (!var7_4.hasNext()) {
                return 1;
            }
            var8_6 = (Module)var7_4.next();
            
            v0 = var8_6;
        
            {
                if (v0 == HUD.x) ** GOTO lbl31
            }
            
            v3 = var8_6.g;
            v4 = HudGraphMode.Hud;
        
            {
                if (v3 == v4) ** GOTO lbl31
            }
            
            if (var8_6.g != HudGraphMode.Graph) continue;
lbl31:
            // 3 sources

            v7 = new Object[2];
            v7[1] = var4_3;
            v7[0] = var8_6;
            this.h(v7);
        
        }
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

