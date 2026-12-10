/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.IdentifierException
 *  net.minecraft.SharedConstants
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.multiplayer.ClientPacketListener
 *  net.minecraft.client.multiplayer.MultiPlayerGameMode
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Holder
 *  net.minecraft.core.NonNullList
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.resources.Identifier
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.GameType
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NorthSouthMode;
import dev.boze.client.gui.components.ClientComponent116;
import dev.boze.client.gui.components.ClientComponent138;
import dev.boze.client.gui.components.ClientComponent141;
import dev.boze.client.gui.components.ClientComponent153;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Chat;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.ISO88591PacketHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.VersionInfo;
import dev.boze.client.utils.state.StringState20;
import java.lang.invoke.CallSite;
import java.lang.management.ManagementFactory;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.IdentifierException;
import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.meteordev.starscript.Script;
import org.meteordev.starscript.StandardLib;
import org.meteordev.starscript.Starscript;
import org.meteordev.starscript.compiler.Compiler;
import org.meteordev.starscript.compiler.Parser;
import org.meteordev.starscript.utils.Error;
import org.meteordev.starscript.utils.StarscriptError;
import org.meteordev.starscript.value.Value;
import org.meteordev.starscript.value.ValueMap;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PlayerComponent2
implements MinecraftAccessor {
    public static final Starscript a;
    private static final BlockPos.MutableBlockPos b;
    private static String c;
    private static String d;
    private static int e;
    private static final ValueMap f;
    private static final Random g;
    private static int[] h;
    private static final long i;
    private static final Map m;

    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = i ^ l;
        long l3 = l2 ^ 0x4273C667D845L;
        long l4 = l2 ^ 0x6025FA47292FL;
        long l5 = l2 ^ 0x2A0FD1607CCL;
        long l6 = l2 ^ 0x450A548D6FE3L;
        long l7 = l2 ^ 0x2E6D0CB8098BL;
        long l8 = l2 ^ 0xB3514111F9FL;
        long l9 = l2 ^ 0x423E58A1473DL;
        long l10 = l2 ^ 0x189E96B9DCFAL;
        long l11 = l2 ^ 0x77F84D57B98EL;
        long l12 = l2 ^ 0xB863013AD64L;
        long l13 = l2 ^ 0x253096EEE383L;
        long l14 = l2 ^ 0x66EBFD5CB809L;
        long l15 = l2 ^ 0x588BC6DE7DEDL;
        long l16 = l2 ^ 0x1BFCEC4D7F04L;
        long l17 = l2 ^ 0x1CF9616B13E4L;
        long l18 = l2 ^ 0x4B6EA350468EL;
        long l19 = l2 ^ 0x4185B6CC0F1BL;
        long l20 = l2 ^ 0x420EF07B1D67L;
        long l21 = l2 ^ 0x73687FF2ECBL;
        long l22 = l2 ^ 0x4C9E53E740ECL;
        
        StandardLib.init(a);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        PlayerComponent2.b(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        PlayerComponent2.c(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l18;
        PlayerComponent2.d(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l4;
        PlayerComponent2.e(objectArray5);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l15;
        PlayerComponent2.f(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l20;
        PlayerComponent2.g(objectArray7);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l19;
        PlayerComponent2.h(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l6;
        PlayerComponent2.i(objectArray9);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l10;
        PlayerComponent2.j(objectArray10);
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l11;
        PlayerComponent2.k(objectArray11);
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l21;
        PlayerComponent2.l(objectArray12);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l14;
        PlayerComponent2.m(objectArray13);
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l22;
        PlayerComponent2.n(objectArray14);
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l16;
        PlayerComponent2.o(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l13;
        PlayerComponent2.p(objectArray16);
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l8;
        PlayerComponent2.q(objectArray17);
        Object[] objectArray18 = new Object[1];
        objectArray18[0] = l5;
        PlayerComponent2.r(objectArray18);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l9;
        PlayerComponent2.s(objectArray19);
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l17;
        PlayerComponent2.t(objectArray20);
        if (BaritoneBlockHelper.a()) {
            Object[] objectArray21 = new Object[1];
            objectArray21[0] = l7;
            PlayerComponent2.v(objectArray21);
        }
    
    }

    private static void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.b>", SharedConstants.getCurrentVersion().name());
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.b>", () -> Value.number(((MinecraftClientAccessor)l).callGetCurrentFps()));
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.b>", () -> Value.number(ClientComponent141.a.b));
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.b>", () -> Value.string(LocalTime.now().withNano(0).format(DateTimeFormatter.ofPattern("HH:mm"))));
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.b>", () -> Value.string(LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)));
    }

    private static void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", "<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>").set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", VersionInfo.a).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", () -> {
            String string;
            block2: {
                block3: {
                    long l = i ^ 0x3F6FF6201173L;
                    CallSite callSite = ZkmStringPool.a("r", (long)8710898169820902115L, (long)l);
                    
                    string = Bootstrap.b;
                    if (callSite != null) break block2;
                    if (string != null) break block3;
                
                    string = "";
                    break block2;
                }
                string = Bootstrap.b;
            }
            return Value.string(string);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", () -> Value.string(Chat.x.y.b(new Object[0]))).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", () -> {
            double d;
            CallSite callSite;
            block5: {
                long l;
                block6: {
                    l = i ^ 0x405A4ED40EDFL;
                    CallSite callSite2 = ZkmStringPool.a("r", (long)7444217697836100943L, (long)l);
                    
                    callSite = ZkmStringPool.a("r", (Object)new Object[0], (long)7238221034487509269L, (long)l);
                    if (callSite2 != null) break block5;
                
                    {
                        if (callSite != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                callSite = ZkmStringPool.a("r", (Object)new Object[0], (long)7238221034487509269L, (long)l);
            }
            d = ((ClientComponent45)((Object)callSite)).a.size();
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", PlayerComponent2::a).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", PlayerComponent2::a).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", PlayerComponent2::b).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", PlayerComponent2::c));
    }

    private static Value a() {
        Object object;
        block6: {
            long l = i ^ 0x3FCE5F142BAL;
            CallSite callSite = ZkmStringPool.a("r", (long)3110420713414533418L, (long)l);
            
            if (ZkmStringPool.a("r", (Object)new Object[0], (long)2888513841665555824L, (long)l) == null) {
                return Value.number(0.0);
            }
        
            int n = 0;
            for (Module module : ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)2888513841665555824L, (long)l))).a) {
                
                object = ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[0], (long)3142592763510718977L, (long)l);
                if (callSite != null) break block6;
                if (object == 0) continue;
            
                ++n;
            }
            object = n;
        }
        return Value.number(object);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value a(Starscript starscript, int n) {
        Object object;
        block15: {
            CallSite callSite;
            CallSite callSite2;
            long l;
            block14: {
                CallSite callSite3;
                block16: {
                    CallSite callSite4;
                    long l2;
                    block12: {
                        block13: {
                            l = i ^ 0x180B1D0B105CL;
                            l2 = l ^ 0x72E5FFBC1FB6L;
                            callSite2 = ZkmStringPool.a("r", (long)8776518276137972684L, (long)l);
                            
                            if (n != 1) {
                                starscript.error("boze.is_active() requires 1 argument, got %d.", n);
                            }
                        
                            
                            callSite4 = ZkmStringPool.a("r", (Object)new Object[0], (long)8858593657112784790L, (long)l);
                            if (callSite2 != null) break block12;
                        
                            {
                                if (callSite4 != null) break block13;
                            }
                            callSite3 = null;
                            break block16;
                        }
                        callSite4 = ZkmStringPool.a("r", (Object)new Object[0], (long)8858593657112784790L, (long)l);
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = starscript.popString("Argument to boze.is_active() must be a string.");
                    objectArray[0] = l2;
                    callSite3 = ZkmStringPool.a("\u00fd", (Object)callSite4, (Object)objectArray, (long)8845045411782304597L, (long)l);
                }
                CallSite callSite5 = callSite3;
                
                callSite = callSite5;
                if (callSite2 != null) break block14;
                if (callSite == null) break block15;
            
                callSite = callSite5;
            }
            
            object = ZkmStringPool.a("\u00fd", callSite, (Object)new Object[0], (long)8753485298005922023L, (long)l);
            if (callSite2 != null) return Value.bool(object);
            if (!object) break block15;
        
            object = 1;
            return Value.bool(object);
        }
        object = false;
        return Value.bool(object);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value b(Starscript starscript, int n) {
        Object object;
        CallSite callSite;
        block22: {
            CallSite callSite2;
            CallSite callSite3;
            long l;
            long l2;
            block20: {
                CallSite callSite4;
                block21: {
                    block19: {
                        CallSite callSite5;
                        block23: {
                            CallSite callSite6;
                            long l3;
                            block17: {
                                block18: {
                                    long l4 = l2 = i ^ 0x1E58F73F2744L;
                                    l3 = l4 ^ 0x74B6158828AEL;
                                    l = l4 ^ 0x2921E9E5F434L;
                                    callSite3 = ZkmStringPool.a("r", (long)5680290978592277716L, (long)l2);
                                    
                                    if (n != 1) {
                                        starscript.error("boze.module_info() requires 1 argument, got %d.", n);
                                    }
                                
                                    
                                    callSite6 = ZkmStringPool.a("r", (Object)new Object[0], (long)5613751971787331726L, (long)l2);
                                    if (callSite3 != null) break block17;
                                
                                    {
                                        if (callSite6 != null) break block18;
                                    }
                                    callSite5 = null;
                                    break block23;
                                }
                                callSite6 = ZkmStringPool.a("r", (Object)new Object[0], (long)5613751971787331726L, (long)l2);
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = starscript.popString("Argument to boze.module_info() must be a string.");
                            objectArray[0] = l3;
                            callSite5 = ZkmStringPool.a("\u00fd", (Object)callSite6, (Object)objectArray, (long)5595704548431729741L, (long)l2);
                        }
                        callSite4 = callSite5;
                        
                        callSite2 = callSite4;
                        if (callSite3 != null) break block19;
                        if (callSite2 == null) return Value.string("");
                    
                        callSite2 = callSite4;
                    }
                    
                    if (callSite3 != null) break block20;
                
                    {
                        if (ZkmStringPool.a("\u00fd", callSite2, (Object)new Object[0], (long)5648260311267633151L, (long)l2) != false) break block21;
                        return Value.string("");
                    }
                }
                callSite2 = callSite4;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            callSite = ZkmStringPool.a("\u00fd", (Object)callSite2, (Object)objectArray, (long)5539152292052853062L, (long)l2);
            
            object = callSite;
            if (callSite3 != null) return Value.string((String)object);
            if (object != null) break block22;
        
            object = "";
            return Value.string((String)object);
        }
        object = callSite;
        return Value.string((String)object);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value c(Starscript starscript, int n) {
        boolean bl;
        Object object;
        long l;
        block37: {
            block36: {
                block35: {
                    Object object2;
                    OptionBase optionBase;
                    CallSite callSite;
                    String string;
                    String string2;
                    long l2;
                    block34: {
                        CallSite callSite2;
                        CallSite callSite3;
                        block38: {
                            long l3;
                            block33: {
                                CallSite callSite4;
                                long l4 = l = i ^ 0x1C84D0505599L;
                                l3 = l4 ^ 0x766A32E75A73L;
                                l2 = l4 ^ 0x791CCDC35A79L;
                                CallSite callSite5 = ZkmStringPool.a("r", (long)4326112408259409417L, (long)l);
                                
                                if (n != 2) {
                                    starscript.error("boze.get_setting() requires 2 arguments, got %d.", n);
                                }
                            
                                string2 = starscript.popString("Second argument to boze.get_setting() must be a string.");
                                string = starscript.popString("First argument to boze.get_setting() must be a string.");
                                
                                callSite4 = ZkmStringPool.a("r", (Object)new Object[0], (long)4554563575102253651L, (long)l);
                            
                                {
                                    if (callSite4 != null) break block33;
                                }
                                callSite3 = null;
                                break block38;
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = string;
                            objectArray[0] = l3;
                            callSite3 = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)4554563575102253651L, (long)l), (Object)objectArray, (long)4574229503716419216L, (long)l);
                        }
                        callSite = callSite3;
                        
                        callSite2 = callSite;
                    
                        {
                            if (callSite2 != null) break block34;
                        }
                        starscript.error("Unknown module: %s", string);
                        return Value.null_();
                    }
                    Iterator iterator = ZkmStringPool.a("\u00fd", callSite, (Object)new Object[0], (long)4348076375394166124L, (long)l).iterator();
                    while (true) {
                        String string3;
                        if (!iterator.hasNext()) {
                            starscript.error("Unknown setting '%s' on module '%s'.", string2, string);
                            return Value.null_();
                        }
                        optionBase = (OptionBase)iterator.next();
                        
                        
                        string3 = optionBase.a;
                        continue;
                    
                    
                        {
                            if (!string3.equalsIgnoreCase(string2)) continue;
                        }
                        break;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = optionBase.a(objectArray);
                    
                    object2 = object;
                
                    {
                        if (object2 != null) break block35;
                        return Value.null_();
                    }
                }
                
                if (!(object instanceof Boolean)) break block36;
            
                Boolean bl2 = (Boolean)object;
                return Value.bool(bl2);
            }
            
            if (!(object instanceof Number)) break block37;
        
            Number number = (Number)object;
            return Value.number(number.doubleValue());
        }
        
        bl = object instanceof List;
    
        if (!bl) return Value.string(object.toString());
        List list = (List)object;
        return Value.number(list.size());
    }

    private static void d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> Value.string(l.getUser().getName())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> Value.string(l.getUser().getName())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            String string;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x5E47A75E3FDBL;
                    CallSite callSite = ZkmStringPool.a("r", (long)6218119321746955339L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    string = "";
                    return Value.string(string);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            string = localPlayer.getStringUUID();
            return Value.string(string);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x85E00141EA2L;
                    CallSite callSite = ZkmStringPool.a("r", (long)8589037984709508402L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = (double)localPlayer.getHealth();
            d = PlayerComponent2.b(objectArray);
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x8810E993A67L;
                    CallSite callSite = ZkmStringPool.a("r", (long)6050414942081735159L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = (double)localPlayer.getMaxHealth();
            d = PlayerComponent2.b(objectArray);
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x46265CAE2743L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5679930773986624723L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = (double)localPlayer.getAbsorptionAmount();
            d = PlayerComponent2.b(objectArray);
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x2DCE9920DA00L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5507830761098135152L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d = localPlayer.getFoodData().getFoodLevel();
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x6DAC6C9E7FD1L;
                    CallSite callSite = ZkmStringPool.a("r", (long)1603564558108597313L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = (double)localPlayer.getFoodData().getSaturationLevel();
            d = PlayerComponent2.b(objectArray);
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x2943EE03F8B7L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7987338896207406297L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d = localPlayer.getAirSupply();
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x8FC6B14A49EL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-3670886522427357426L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d = localPlayer.getArmorValue();
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", PlayerComponent2::c).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x1050100C8DF8L;
            long l2 = l ^ 0x514C72A35979L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            return Value.string(PlayerComponent2.a(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x7A1CCA2BA299L;
            long l2 = l ^ 0x6028358C6AD4L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            return Value.string(PlayerComponent2.b(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", PlayerComponent2::e).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x4A7956A07A94L;
            long l2 = l ^ 0x125814918347L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = false;
            return PlayerComponent2.e(objectArray);
        }).set("x", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x4E8265233EC5L;
                    CallSite callSite = ZkmStringPool.a("r", (long)6292973808119012693L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = localPlayer.getX();
            d = PlayerComponent2.c(objectArray);
            return Value.number(d);
        }).set("y", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x35B836DF22C8L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5429187673035719000L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = localPlayer.getY();
            d = PlayerComponent2.c(objectArray);
            return Value.number(d);
        }).set("z", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x517684C14038L;
                    CallSite callSite = ZkmStringPool.a("r", (long)3001716921329984424L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = localPlayer.getZ();
            d = PlayerComponent2.c(objectArray);
            return Value.number(d);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x4D2F0DB66786L;
            long l2 = l ^ 0x150E4F879E55L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = true;
            return PlayerComponent2.e(objectArray);
        }).set("x", () -> {
            long l = i ^ 0x56548FDB01AEL;
            long l2 = l ^ 0x69A81816E701L;
            Object[] objectArray = new Object[2];
            objectArray[1] = false;
            objectArray[0] = l2;
            return PlayerComponent2.c(objectArray);
        }).set("y", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x56209A6F1832L;
                    CallSite callSite = ZkmStringPool.a("r", (long)8188171895423204258L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = localPlayer.getY();
            d = PlayerComponent2.c(objectArray);
            return Value.number(d);
        }).set("z", () -> {
            long l = i ^ 0x5DAAAA511CB5L;
            long l2 = l ^ 0x7589B9E150ECL;
            Object[] objectArray = new Object[2];
            objectArray[1] = false;
            objectArray[0] = l2;
            return PlayerComponent2.d(objectArray);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x30F51F82E8FAL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-9121376797284070550L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    if (localPlayer != null) break block6;
                    return Value.string("");
                }
                localPlayer = PlayerComponent2.l.player;
            }
            BlockPos blockPos = localPlayer.blockPosition();
            return Value.string(String.format("X: %d Y: %d Z: %d", blockPos.getX(), blockPos.getY(), blockPos.getZ()));
        }).set("x", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x5D6B6444FEDAL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7545163528280040118L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d = localPlayer.getBlockX();
            return Value.number(d);
        }).set("y", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x2E95F3238206L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1470915378467708522L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d = localPlayer.getBlockY();
            return Value.number(d);
        }).set("z", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x7A40D670231DL;
                    CallSite callSite = ZkmStringPool.a("r", (long)5371974757826052237L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d = localPlayer.getBlockZ();
            return Value.number(d);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x263BC48F1B7FL;
            long l2 = l ^ 0x7CE845BBA768L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = false;
            return PlayerComponent2.a(objectArray);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x64A2F70DD10L;
            long l2 = l ^ 0x6D97C4C6FB36L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = false;
            return PlayerComponent2.b(objectArray);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            float f;
            long l;
            long l2;
            block7: {
                LocalPlayer localPlayer;
                block5: {
                    block6: {
                        long l3;
                        long l4 = l3 = i ^ 0x549EEED52F89L;
                        l2 = l4 ^ 0x53E44B69A175L;
                        l = l4 ^ 0x53CE57726EB3L;
                        CallSite callSite = ZkmStringPool.a("r", (long)5051130350608272409L, (long)l3);
                        
                        localPlayer = PlayerComponent2.l.player;
                        if (callSite != null) break block5;
                    
                        {
                            if (localPlayer != null) break block6;
                        }
                        f = 0.0f;
                        break block7;
                    }
                    localPlayer = PlayerComponent2.l.player;
                }
                f = localPlayer.getYRot();
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(f);
            objectArray[0] = l;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = NorthSouthMode.a(objectArray);
            return PlayerComponent2.j(objectArray2);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", PlayerComponent2::b).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x717813BA9107L;
            long l2 = l ^ 0x2E61325B6A2EL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = PlayerComponent2.a(objectArray) * 3.6;
            return Value.number(PlayerComponent2.c(objectArray2));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", new ValueMap().set("x", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x1BE10E25BEF4L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-2926082786911330972L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = localPlayer.getDeltaMovement().x;
            d = PlayerComponent2.d(objectArray);
            return Value.number(d);
        }).set("y", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x52EC70420B6L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5271016939028890406L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = localPlayer.getDeltaMovement().y;
            d = PlayerComponent2.d(objectArray);
            return Value.number(d);
        }).set("z", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x7FFA696C48F9L;
                    CallSite callSite = ZkmStringPool.a("r", (long)2407476564926802793L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = localPlayer.getDeltaMovement().z;
            d = PlayerComponent2.d(objectArray);
            return Value.number(d);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block8: {
                LocalPlayer localPlayer;
                CallSite callSite;
                long l;
                block7: {
                    l = i ^ 0x6A84EFDA8EFL;
                    callSite = ZkmStringPool.a("r", (long)-4503764021167797377L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block7;
                
                    {
                        if (localPlayer == null) break block8;
                    }
                    localPlayer = PlayerComponent2.l.player;
                }
                
                bl = localPlayer.isShiftKeyDown();
                if (callSite != null) return Value.bool(bl);
                if (!bl) break block8;
            
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block8: {
                LocalPlayer localPlayer;
                CallSite callSite;
                long l;
                block7: {
                    l = i ^ 0x662AFF09DF99L;
                    callSite = ZkmStringPool.a("r", (long)-5329716595160794103L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block7;
                
                    {
                        if (localPlayer == null) break block8;
                    }
                    localPlayer = PlayerComponent2.l.player;
                }
                
                bl = localPlayer.isSprinting();
                if (callSite != null) return Value.bool(bl);
                if (!bl) break block8;
            
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block8: {
                LocalPlayer localPlayer;
                CallSite callSite;
                long l;
                block7: {
                    l = i ^ 0x4896526C99E9L;
                    callSite = ZkmStringPool.a("r", (long)-1118823166361535879L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block7;
                
                    {
                        if (localPlayer == null) break block8;
                    }
                    localPlayer = PlayerComponent2.l.player;
                }
                
                bl = localPlayer.getAbilities().flying;
                if (callSite != null) return Value.bool(bl);
                if (!bl) break block8;
            
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block8: {
                LocalPlayer localPlayer;
                CallSite callSite;
                long l;
                block7: {
                    l = i ^ 0x52AF949D1C18L;
                    callSite = ZkmStringPool.a("r", (long)8469087800702762888L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block7;
                
                    {
                        if (localPlayer == null) break block8;
                    }
                    localPlayer = PlayerComponent2.l.player;
                }
                
                bl = localPlayer.isSwimming();
                if (callSite != null) return Value.bool(bl);
                if (!bl) break block8;
            
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block8: {
                LocalPlayer localPlayer;
                CallSite callSite;
                long l;
                block7: {
                    l = i ^ 0x39A297F475D5L;
                    callSite = ZkmStringPool.a("r", (long)2037128375223588421L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block7;
                
                    {
                        if (localPlayer == null) break block8;
                    }
                    localPlayer = PlayerComponent2.l.player;
                }
                
                bl = localPlayer.onGround();
                if (callSite != null) return Value.bool(bl);
                if (!bl) break block8;
            
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block8: {
                LocalPlayer localPlayer;
                CallSite callSite;
                long l;
                block7: {
                    l = i ^ 0x584BFBB75DDBL;
                    callSite = ZkmStringPool.a("r", (long)3768163373470006859L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block7;
                
                    {
                        if (localPlayer == null) break block8;
                    }
                    localPlayer = PlayerComponent2.l.player;
                }
                
                bl = localPlayer.isInWater();
                if (callSite != null) return Value.bool(bl);
                if (!bl) break block8;
            
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block8: {
                LocalPlayer localPlayer;
                CallSite callSite;
                long l;
                block7: {
                    l = i ^ 0x2F65329047F2L;
                    callSite = ZkmStringPool.a("r", (long)3342308302736729186L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block7;
                
                    {
                        if (localPlayer == null) break block8;
                    }
                    localPlayer = PlayerComponent2.l.player;
                }
                
                bl = localPlayer.isInLava();
                if (callSite != null) return Value.bool(bl);
                if (!bl) break block8;
            
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block8: {
                LocalPlayer localPlayer;
                CallSite callSite;
                long l;
                block7: {
                    l = i ^ 0x856E33E0B48L;
                    callSite = ZkmStringPool.a("r", (long)7122553323346487512L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block7;
                
                    {
                        if (localPlayer == null) break block8;
                    }
                    localPlayer = PlayerComponent2.l.player;
                }
                
                bl = localPlayer.isUsingItem();
                if (callSite != null) return Value.bool(bl);
                if (!bl) break block8;
            
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            Value value;
            LocalPlayer localPlayer;
            long l;
            block5: {
                block6: {
                    long l2 = i ^ 0x577114711C80L;
                    l = l2 ^ 0x18457C277932L;
                    CallSite callSite = ZkmStringPool.a("r", (long)8435307683205578512L, (long)l2);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    value = Value.null_();
                    return value;
                }
                localPlayer = PlayerComponent2.l.player;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = localPlayer.getMainHandItem();
            objectArray[0] = l;
            value = PlayerComponent2.g(objectArray);
            return value;
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            Value value;
            LocalPlayer localPlayer;
            long l;
            block5: {
                block6: {
                    long l2 = i ^ 0x4DFDB20B0C9CL;
                    l = l2 ^ 0x2C9DA5D692EL;
                    CallSite callSite = ZkmStringPool.a("r", (long)7281231161470054156L, (long)l2);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    value = Value.null_();
                    return value;
                }
                localPlayer = PlayerComponent2.l.player;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = localPlayer.getOffhandItem();
            objectArray[0] = l;
            value = PlayerComponent2.g(objectArray);
            return value;
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", PlayerComponent2::d).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", PlayerComponent2::d).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", PlayerComponent2::e).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x7771B8263FC2L;
                    CallSite callSite = ZkmStringPool.a("r", (long)6220064434606333010L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d = localPlayer.getInventory().getSelectedSlot();
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x79318579B5BL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-951548942486472501L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d = localPlayer.experienceLevel;
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x3EC26F978A2AL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-2037225626058757702L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d = localPlayer.experienceProgress;
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x148B142D7030L;
                    CallSite callSite = ZkmStringPool.a("r", (long)1846608197927506848L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d = localPlayer.totalExperience;
            return Value.number(d);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", PlayerComponent2::f).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", PlayerComponent2::g));
    }

    private static Value b() {
        long l = i ^ 0x485AA9352D8CL;
        long l2 = l ^ 0x174388D4D6A5L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = PlayerComponent2.a(objectArray);
        return Value.number(PlayerComponent2.c(objectArray2));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static double a(Object[] objectArray) {
        LocalPlayer localPlayer;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                l = i ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-216051410425350400L, (long)l);
                
                localPlayer = PlayerComponent2.l.player;
                if (callSite != null) break block5;
            
                if (localPlayer != null) break block6;
                return 0.0;
            }
            localPlayer = PlayerComponent2.l.player;
        }
        Vec3 vec3 = localPlayer.getDeltaMovement();
        return Math.sqrt(vec3.x * vec3.x + vec3.z * vec3.z) * 20.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value c() {
        Object object;
        char c;
        String string;
        block32: {
            block33: {
                GameType gameType;
                CallSite callSite;
                long l;
                block30: {
                    GameType gameType2;
                    block31: {
                        PlayerInfo playerInfo;
                        block28: {
                            PlayerInfo playerInfo2;
                            block29: {
                                ClientPacketListener clientPacketListener;
                                block26: {
                                    block27: {
                                        Minecraft minecraft;
                                        block25: {
                                            l = i ^ 0x6DF00D95727EL;
                                            callSite = ZkmStringPool.a("r", (long)2012547339045245422L, (long)l);
                                            
                                            minecraft = PlayerComponent2.l;
                                            if (callSite != null) break block25;
                                        
                                            {
                                                if (minecraft.player == null) return Value.string("");
                                            }
                                            minecraft = PlayerComponent2.l;
                                        }
                                        
                                        clientPacketListener = minecraft.getConnection();
                                        if (callSite != null) break block26;
                                    
                                        {
                                            if (clientPacketListener != null) break block27;
                                            return Value.string("");
                                        }
                                    }
                                    clientPacketListener = PlayerComponent2.l.getConnection();
                                }
                                playerInfo2 = clientPacketListener.getPlayerInfo(PlayerComponent2.l.player.getUUID());
                                
                                playerInfo = playerInfo2;
                                if (callSite != null) break block28;
                            
                                {
                                    if (playerInfo != null) break block29;
                                    return Value.string("");
                                }
                            }
                            playerInfo = playerInfo2;
                        }
                        gameType2 = playerInfo.getGameMode();
                        
                        gameType = gameType2;
                        if (callSite != null) break block30;
                    
                        {
                            if (gameType != null) break block31;
                            return Value.string("");
                        }
                    }
                    gameType = gameType2;
                }
                string = gameType.getName();
                
                c = string.isEmpty();
                if (callSite != null) break block32;
            
                {
                    if (c == '\u0000') break block33;
                }
                object = "";
                return Value.string((String)object);
            }
            c = Character.toUpperCase(string.charAt(0));
        }
        object = c + string.substring(1);
        return Value.string((String)object);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Value d() {
        ItemStack itemStack;
        long l;
        block9: {
            ItemStack itemStack2;
            block10: {
                LocalPlayer localPlayer;
                CallSite callSite;
                long l2;
                block7: {
                    block8: {
                        l2 = i ^ 0x45347F9943EFL;
                        l = l2 ^ 0xA0017CF265DL;
                        callSite = ZkmStringPool.a("r", (long)3062212314347282559L, (long)l2);
                        
                        localPlayer = PlayerComponent2.l.player;
                        if (callSite != null) break block7;
                    
                        if (localPlayer != null) break block8;
                        return Value.null_();
                    }
                    localPlayer = PlayerComponent2.l.player;
                }
                itemStack2 = localPlayer.getMainHandItem();
                
                itemStack = itemStack2;
                if (callSite != null) break block9;
                if (!itemStack.isEmpty()) break block10;
            
                itemStack2 = PlayerComponent2.l.player.getOffhandItem();
            }
            itemStack = itemStack2;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = itemStack;
        objectArray[0] = l;
        return PlayerComponent2.g(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value d(Starscript var0, int var1_1) {
        block17: {
            block16: {
                block14: {
                    block15: {
                        var2_2 = PlayerComponent2.i ^ 33228083945524L;
                        var4_3 = var2_2 ^ 89115948582278L;
                        var6_4 = ZkmStringPool.a("r", (long)-8528565432691096668L, (long)var2_2);
                        
                        v0 = var1_1;
                        if (var6_4 != null) break block14;
                    
                        {
                            if (v0 == 1) break block15;
                        }
                        var0.error("player.get_item() requires 1 argument, got %d.", new Object[]{var1_1});
                    }
                    v0 = (int)var0.popNumber("Argument to player.get_item() must be a number.");
                }
                var7_5 = v0;
                
                if (PlayerComponent2.l.player != null) {
                }
                ** GOTO lbl36
            
                {
                    v5 = var7_5;
                    if (var6_4 != null) break block16;
                }
                if (v5 < 0) ** GOTO lbl36
                v5 = var7_5;
            }
            
            if (v5 < PlayerComponent2.l.player.getInventory().getContainerSize()) break block17;
lbl36:
            // 3 sources

            return Value.null_();
        
        }
        v7 = new Object[2];
        v7[1] = PlayerComponent2.l.player.getInventory().getItem(var7_5);
        v7[0] = var4_3;
        return PlayerComponent2.g(v7);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Value e(Starscript starscript, int n) {
        Item item;
        CallSite callSite;
        long l;
        block11: {
            l = i ^ 0x768B0CC5E032L;
            long l2 = l ^ 0x1E50A40045FCL;
            callSite = ZkmStringPool.a("r", (long)-8529225747550469214L, (long)l);
            
            if (n != 1) {
                starscript.error("player.count_items() requires 1 argument, got %d.", n);
            }
        
            Object[] objectArray = new Object[3];
            objectArray[2] = "Argument to player.count_items() must be an item id string.";
            objectArray[1] = l2;
            objectArray[0] = starscript;
            item = PlayerComponent2.a(objectArray);
            
            if (item == Items.AIR) return Value.number(0.0);
        
            if (PlayerComponent2.l.player != null) break block11;
            return Value.number(0.0);
        }
        int n2 = 0;
        int n3 = 0;
        while (n3 < PlayerComponent2.l.player.getInventory().getContainerSize()) {
            block12: {
                block13: {
                    ItemStack itemStack = PlayerComponent2.l.player.getInventory().getItem(n3);
                    
                    if (callSite != null) break block12;
                    if (itemStack.getItem() != item) break block13;
                
                    n2 += itemStack.getCount();
                }
                ++n3;
            }
            if (callSite == null) continue;
        }
        return Value.number(n2);
    }

    private static Value f(Starscript starscript, int n) {
        boolean bl;
        Optional optional;
        long l;
        block11: {
            boolean bl2;
            block10: {
                l = i ^ 0x6A3A054B7BFL;
                CallSite callSite = ZkmStringPool.a("r", (long)-2436611809878027217L, (long)l);
                
                if (n != 1) {
                    starscript.error("player.has_effect() requires 1 argument, got %d.", n);
                }
            
                
                if (PlayerComponent2.l.player == null) {
                    return Value.bool(false);
                }
            
                Object[] objectArray = new Object[2];
                objectArray[1] = "Argument to player.has_effect() must be a string.";
                objectArray[0] = starscript;
                Identifier identifier = PlayerComponent2.a(objectArray);
                optional = BuiltInRegistries.MOB_EFFECT.get(identifier);
                
                bl2 = optional.isEmpty();
                if (callSite != null) break block10;
                if (!bl2) break block11;
            
                bl2 = false;
            }
            return Value.bool(bl2);
        }
        
        bl = PlayerComponent2.l.player.getEffect((Holder)optional.get()) != null;
    
        return Value.bool(bl);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value g(Starscript starscript, int n) {
        Value value;
        MobEffectInstance mobEffectInstance;
        long l;
        block14: {
            MobEffectInstance mobEffectInstance2;
            block15: {
                long l2 = i ^ 0x11967E6F9D85L;
                l = l2 ^ 0x49DD8A11D2A7L;
                CallSite callSite = ZkmStringPool.a("r", (long)-858642430876320235L, (long)l2);
                
                if (n != 1) {
                    starscript.error("player.get_effect() requires 1 argument, got %d.", n);
                }
            
                
                if (PlayerComponent2.l.player == null) {
                    return Value.null_();
                }
            
                Object[] objectArray = new Object[2];
                objectArray[1] = "Argument to player.get_effect() must be a string.";
                objectArray[0] = starscript;
                Identifier identifier = PlayerComponent2.a(objectArray);
                Optional optional = BuiltInRegistries.MOB_EFFECT.get(identifier);
                
                if (optional.isEmpty()) {
                    return Value.null_();
                }
            
                mobEffectInstance2 = PlayerComponent2.l.player.getEffect((Holder)optional.get());
                
                mobEffectInstance = mobEffectInstance2;
                if (callSite != null) break block14;
            
                {
                    if (mobEffectInstance != null) break block15;
                }
                value = Value.null_();
                return value;
            }
            mobEffectInstance = mobEffectInstance2;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = mobEffectInstance;
        value = PlayerComponent2.k(objectArray);
        return value;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value e() {
        ClientLevel clientLevel;
        block11: {
            block12: {
                Minecraft minecraft;
                CallSite callSite;
                long l;
                block10: {
                    l = i ^ 0x7F60ACEC6FF7L;
                    callSite = ZkmStringPool.a("r", (long)461359154738105447L, (long)l);
                    
                    minecraft = PlayerComponent2.l;
                    if (callSite != null) break block10;
                
                    {
                        if (minecraft.player == null) return Value.string("");
                    }
                    minecraft = PlayerComponent2.l;
                }
                
                clientLevel = minecraft.level;
                if (callSite != null) break block11;
            
                {
                    if (clientLevel != null) break block12;
                    return Value.string("");
                }
            }
            b.set(PlayerComponent2.l.player.getX(), PlayerComponent2.l.player.getY(), PlayerComponent2.l.player.getZ());
            clientLevel = PlayerComponent2.l.level;
        }
        Holder holder = clientLevel.getBiome((BlockPos)b);
        return Value.string((String)holder.unwrap().map(resourceKey -> {
            long l = i ^ 0x30C7C34BD733L;
            long l2 = l ^ 0xECCB3E225BDL;
            Object[] objectArray = new Object[2];
            objectArray[1] = resourceKey.identifier().getPath();
            objectArray[0] = l2;
            return PlayerComponent2.l(objectArray);
        }, biome -> "Unknown"));
    }

    /*
     * Exception decompiling
     */
    private static String a(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [24[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    private static String b(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [21[CATCHBLOCK], 22[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = i ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)6149168812493463382L, (long)l);
        
        if (PlayerComponent2.l.level == null) return false;
    
        {
            bl = "the_nether".equals(PlayerComponent2.l.level.dimension().identifier().getPath());
            if (callSite != null) return bl;
        }
        if (!bl) return false;
        return true;
    }

    private static void e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", () -> {
            long l = i ^ 0x3D70ABB4A1EL;
            long l2 = l ^ 0x5A2B4C512F16L;
            Object[] objectArray = new Object[2];
            objectArray[1] = false;
            objectArray[0] = l2;
            return PlayerComponent2.f(objectArray);
        }).set("x", () -> {
            double d;
            GameRenderer gameRenderer;
            block5: {
                block6: {
                    long l = i ^ 0x38DBD1C8A0CFL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-3936335123595738273L, (long)l);
                    
                    gameRenderer = PlayerComponent2.l.gameRenderer;
                    if (callSite != null) break block5;
                
                    {
                        if (gameRenderer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                gameRenderer = PlayerComponent2.l.gameRenderer;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = gameRenderer.mainCamera().position().x;
            d = PlayerComponent2.c(objectArray);
            return Value.number(d);
        }).set("y", () -> {
            double d;
            GameRenderer gameRenderer;
            block5: {
                block6: {
                    long l = i ^ 0x14AC660610D6L;
                    CallSite callSite = ZkmStringPool.a("r", (long)8738804584805331782L, (long)l);
                    
                    gameRenderer = PlayerComponent2.l.gameRenderer;
                    if (callSite != null) break block5;
                
                    {
                        if (gameRenderer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                gameRenderer = PlayerComponent2.l.gameRenderer;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = gameRenderer.mainCamera().position().y;
            d = PlayerComponent2.c(objectArray);
            return Value.number(d);
        }).set("z", () -> {
            double d;
            GameRenderer gameRenderer;
            block5: {
                block6: {
                    long l = i ^ 0x1CFF73399FA4L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-705815910868321228L, (long)l);
                    
                    gameRenderer = PlayerComponent2.l.gameRenderer;
                    if (callSite != null) break block5;
                
                    {
                        if (gameRenderer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                gameRenderer = PlayerComponent2.l.gameRenderer;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = gameRenderer.mainCamera().position().z;
            d = PlayerComponent2.c(objectArray);
            return Value.number(d);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", () -> {
            long l = i ^ 0x7F9514035662L;
            long l2 = l ^ 0x266952E9336AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = true;
            objectArray[0] = l2;
            return PlayerComponent2.f(objectArray);
        }).set("x", () -> {
            long l = i ^ 0x35CE3B272E83L;
            long l2 = l ^ 0xA32ACEAC82CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = true;
            objectArray[0] = l2;
            return PlayerComponent2.c(objectArray);
        }).set("y", () -> {
            double d;
            GameRenderer gameRenderer;
            block5: {
                block6: {
                    long l = i ^ 0x4755FDD6CE44L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6353405338490720812L, (long)l);
                    
                    gameRenderer = PlayerComponent2.l.gameRenderer;
                    if (callSite != null) break block5;
                
                    {
                        if (gameRenderer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                gameRenderer = PlayerComponent2.l.gameRenderer;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = gameRenderer.mainCamera().position().y;
            d = PlayerComponent2.c(objectArray);
            return Value.number(d);
        }).set("z", () -> {
            long l = i ^ 0x3BB0A2860C78L;
            long l2 = l ^ 0x1393B1364021L;
            Object[] objectArray = new Object[2];
            objectArray[1] = true;
            objectArray[0] = l2;
            return PlayerComponent2.d(objectArray);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", () -> {
            long l = i ^ 0x2CADA0B64E91L;
            long l2 = l ^ 0x767E2182F286L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = true;
            return PlayerComponent2.a(objectArray);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", () -> {
            long l = i ^ 0x5AA5D90A4C3DL;
            long l2 = l ^ 0x317832BC6A1BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = true;
            return PlayerComponent2.b(objectArray);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", () -> {
            float f;
            long l;
            long l2;
            block7: {
                GameRenderer gameRenderer;
                block5: {
                    block6: {
                        long l3;
                        long l4 = l3 = i ^ 0x7E2872B19B1BL;
                        l2 = l4 ^ 0x7952D70D15E7L;
                        l = l4 ^ 0x7978CB16DA21L;
                        CallSite callSite = ZkmStringPool.a("r", (long)-969660420516743029L, (long)l3);
                        
                        gameRenderer = PlayerComponent2.l.gameRenderer;
                        if (callSite != null) break block5;
                    
                        {
                            if (gameRenderer != null) break block6;
                        }
                        f = 0.0f;
                        break block7;
                    }
                    gameRenderer = PlayerComponent2.l.gameRenderer;
                }
                f = gameRenderer.mainCamera().yRot();
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(f);
            objectArray[0] = l;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = NorthSouthMode.a(objectArray);
            return PlayerComponent2.j(objectArray2);
        }));
    }

    private static void f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.f>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.f>", PlayerComponent2::f).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.f>", PlayerComponent2::g));
    }

    /*
     * Exception decompiling
     */
    private static Value f() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 2[SWITCH]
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value g() {
        HitResult hitResult;
        long l;
        block22: {
            block23: {
                HitResult hitResult2;
                CallSite callSite;
                long l2;
                long l3;
                block20: {
                    block21: {
                        block18: {
                            block19: {
                                Minecraft minecraft;
                                block17: {
                                    long l4 = l3 = i ^ 0x6D792AF5497FL;
                                    l2 = l4 ^ 0x39B94F7CEA59L;
                                    l = l4 ^ 0x5D1573997F8AL;
                                    callSite = ZkmStringPool.a("r", (long)2373117373102369519L, (long)l3);
                                    
                                    minecraft = PlayerComponent2.l;
                                    if (callSite != null) break block17;
                                
                                    {
                                        if (minecraft.level == null) return Value.null_();
                                    }
                                    minecraft = PlayerComponent2.l;
                                }
                                
                                hitResult2 = minecraft.hitResult;
                                if (callSite != null) break block18;
                            
                                {
                                    if (hitResult2 != null) break block19;
                                    return Value.null_();
                                }
                            }
                            hitResult2 = PlayerComponent2.l.hitResult;
                        }
                        
                        if (callSite != null) break block20;
                    
                        {
                            if (hitResult2.getType() != HitResult.Type.MISS) break block21;
                            return Value.string("");
                        }
                    }
                    hitResult2 = PlayerComponent2.l.hitResult;
                }
                HitResult hitResult3 = hitResult2;
                
                hitResult = hitResult3;
                if (callSite != null) break block22;
                if (!(hitResult instanceof BlockHitResult)) break block23;
            
                BlockHitResult blockHitResult = (BlockHitResult)hitResult3;
                Object[] objectArray = new Object[3];
                objectArray[2] = PlayerComponent2.l.level.getBlockState(blockHitResult.getBlockPos());
                objectArray[1] = blockHitResult.getBlockPos();
                objectArray[0] = l2;
                return PlayerComponent2.h(objectArray);
            }
            hitResult = PlayerComponent2.l.hitResult;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = ((EntityHitResult)hitResult).getEntity();
        return PlayerComponent2.i(objectArray);
    }

    private static void g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            double d;
            ClientLevel clientLevel;
            block5: {
                block6: {
                    long l = i ^ 0x326C90EABC34L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-3052210499727073372L, (long)l);
                    
                    clientLevel = PlayerComponent2.l.level;
                    if (callSite != null) break block5;
                
                    {
                        if (clientLevel != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                clientLevel = PlayerComponent2.l.level;
            }
            d = clientLevel.getOverworldClockTime() % 24000L;
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            double d;
            ClientLevel clientLevel;
            block5: {
                block6: {
                    long l = i ^ 0x1B1B6925E757L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8158420468181531449L, (long)l);
                    
                    clientLevel = PlayerComponent2.l.level;
                    if (callSite != null) break block5;
                
                    {
                        if (clientLevel != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                clientLevel = PlayerComponent2.l.level;
            }
            d = clientLevel.getOverworldClockTime() / 24000L;
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            boolean bl;
            block8: {
                ClientLevel clientLevel;
                CallSite callSite;
                long l;
                block7: {
                    l = i ^ 0x25232A612CA5L;
                    callSite = ZkmStringPool.a("r", (long)4986973489509912373L, (long)l);
                    
                    clientLevel = PlayerComponent2.l.level;
                    if (callSite != null) break block7;
                
                    {
                        if (clientLevel == null) break block8;
                    }
                    clientLevel = PlayerComponent2.l.level;
                }
                
                bl = clientLevel.isBrightOutside();
                if (callSite != null) return Value.bool(bl);
                if (!bl) break block8;
            
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            boolean bl;
            block8: {
                ClientLevel clientLevel;
                CallSite callSite;
                long l;
                block7: {
                    l = i ^ 0x757352212CECL;
                    callSite = ZkmStringPool.a("r", (long)5006905090960215932L, (long)l);
                    
                    clientLevel = PlayerComponent2.l.level;
                    if (callSite != null) break block7;
                
                    {
                        if (clientLevel == null) break block8;
                    }
                    clientLevel = PlayerComponent2.l.level;
                }
                
                bl = clientLevel.isDarkOutside();
                if (callSite != null) return Value.bool(bl);
                if (!bl) break block8;
            
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            boolean bl;
            block8: {
                ClientLevel clientLevel;
                CallSite callSite;
                long l;
                block7: {
                    l = i ^ 0x58FE85999C15L;
                    callSite = ZkmStringPool.a("r", (long)-755140003805266043L, (long)l);
                    
                    clientLevel = PlayerComponent2.l.level;
                    if (callSite != null) break block7;
                
                    {
                        if (clientLevel == null) break block8;
                    }
                    clientLevel = PlayerComponent2.l.level;
                }
                
                bl = clientLevel.isRaining();
                if (callSite != null) return Value.bool(bl);
                if (!bl) break block8;
            
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            boolean bl;
            block8: {
                ClientLevel clientLevel;
                CallSite callSite;
                long l;
                block7: {
                    l = i ^ 0x4CB18910C938L;
                    callSite = ZkmStringPool.a("r", (long)-6870205609867302232L, (long)l);
                    
                    clientLevel = PlayerComponent2.l.level;
                    if (callSite != null) break block7;
                
                    {
                        if (clientLevel == null) break block8;
                    }
                    clientLevel = PlayerComponent2.l.level;
                }
                
                bl = clientLevel.isThundering();
                if (callSite != null) return Value.bool(bl);
                if (!bl) break block8;
            
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            String string;
            ClientLevel clientLevel;
            block5: {
                block6: {
                    long l = i ^ 0x5EB0C91D8E91L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1801102968444162815L, (long)l);
                    
                    clientLevel = PlayerComponent2.l.level;
                    if (callSite != null) break block5;
                
                    {
                        if (clientLevel != null) break block6;
                    }
                    string = "";
                    return Value.string(string);
                }
                clientLevel = PlayerComponent2.l.level;
            }
            string = clientLevel.getDifficulty().getSerializedName();
            return Value.string(string);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", PlayerComponent2::h).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            double d;
            ClientLevel clientLevel;
            block5: {
                block6: {
                    long l = i ^ 0x299156645D53L;
                    CallSite callSite = ZkmStringPool.a("r", (long)3801958673329307331L, (long)l);
                    
                    clientLevel = PlayerComponent2.l.level;
                    if (callSite != null) break block5;
                
                    {
                        if (clientLevel != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                clientLevel = PlayerComponent2.l.level;
            }
            d = clientLevel.players().size();
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", PlayerComponent2::i).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            double d;
            long l = i ^ 0x645FA5F2EC53L;
            
            d = l.getConnection() == null ? 0.0 : (double)ClientComponent153.a(new Object[0]);
        
            return Value.number(d);
        }));
    }

    private static Value h() {
        long l = i ^ 0x2581C35DDBB3L;
        CallSite callSite = ZkmStringPool.a("r", (long)-5610560078739687389L, (long)l);
        
        if (PlayerComponent2.l.level == null) {
            return Value.number(0.0);
        }
    
        int n = 0;
        for (Entity entity : PlayerComponent2.l.level.entitiesForRendering()) {
            ++n;
            if (callSite == null) continue;
        }
        return Value.number(n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value i() {
        UUID uUID;
        LocalPlayer localPlayer;
        long l;
        block18: {
            Minecraft minecraft;
            l = i ^ 0x143CFD852059L;
            CallSite callSite = ZkmStringPool.a("r", (long)5316913775690073033L, (long)l);
            
            minecraft = PlayerComponent2.l;
        
            {
                if (minecraft.level != null) break block18;
                return Value.number(0.0);
            }
        }
        
        localPlayer = PlayerComponent2.l.player;
    
        {
            uUID = localPlayer == null ? null : PlayerComponent2.l.player.getUUID();
        }
        int n = 0;
        Iterator iterator = PlayerComponent2.l.level.players().iterator();
        while (iterator.hasNext()) {
            block19: {
                AbstractClientPlayer abstractClientPlayer = (AbstractClientPlayer)iterator.next();
                
                
                if (uUID == null) break block19;
            
            
                {
                    if (uUID.equals(abstractClientPlayer.getUUID())) continue;
                }
            }
            ++n;
        }
        return Value.number(n);
    }

    private static void h(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> {
            long l = i ^ 0x7504B859F3D7L;
            long l2 = l ^ 0x473C7B4EC647L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            return Value.string(PlayerComponent2.c(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> {
            long l = i ^ 0x270181884C30L;
            long l2 = l ^ 0x1539429F79A0L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            return Value.string(PlayerComponent2.c(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> {
            String string;
            ServerData serverData;
            block12: {
                block13: {
                    CallSite callSite;
                    long l;
                    block10: {
                        block11: {
                            l = i ^ 0x18103A97A54FL;
                            callSite = ZkmStringPool.a("r", (long)-3684097583351740705L, (long)l);
                            
                            serverData = l.getCurrentServer();
                            if (callSite != null) break block10;
                        
                            {
                                if (serverData != null) break block11;
                            }
                            string = "";
                            return Value.string(string);
                        }
                        serverData = l.getCurrentServer();
                    }
                    
                    if (callSite != null) break block12;
                
                    {
                        if (serverData.name != null) break block13;
                    }
                    string = "";
                    return Value.string(string);
                }
                serverData = l.getCurrentServer();
            }
            string = serverData.name;
            return Value.string(string);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> Value.bool(l.isLocalServer())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> {
            long l = i ^ 0x57558B2F60E0L;
            long l2 = l ^ 0x544D3158391BL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = (double)ISO88591PacketHelper.a(objectArray);
            return Value.number(PlayerComponent2.c(objectArray2));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> Value.number(ClientComponent141.a.b)).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> {
            double d;
            ClientPacketListener clientPacketListener;
            block5: {
                block6: {
                    long l = i ^ 0x488555A2C598L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6050546168838707704L, (long)l);
                    
                    clientPacketListener = l.getConnection();
                    if (callSite != null) break block5;
                
                    {
                        if (clientPacketListener != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                clientPacketListener = l.getConnection();
            }
            d = clientPacketListener.getOnlinePlayers().size();
            return Value.number(d);
        }));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static String c(Object[] objectArray) {
        ServerData serverData;
        block19: {
            block20: {
                CallSite callSite;
                long l;
                block17: {
                    block18: {
                        Minecraft minecraft;
                        block15: {
                            block16: {
                                l = (Long)objectArray[0];
                                l = i ^ l;
                                callSite = ZkmStringPool.a("r", (long)3727013752632588729L, (long)l);
                                
                                minecraft = PlayerComponent2.l;
                                if (callSite != null) break block15;
                            
                                if (!minecraft.isLocalServer()) break block16;
                                return "Singleplayer";
                            }
                            minecraft = PlayerComponent2.l;
                        }
                        
                        serverData = minecraft.getCurrentServer();
                        if (callSite != null) break block17;
                    
                        if (serverData != null) break block18;
                        return "";
                    }
                    serverData = PlayerComponent2.l.getCurrentServer();
                }
                
                if (callSite != null) break block19;
            
                if (serverData.ip != null) break block20;
                return "";
            }
            serverData = l.getCurrentServer();
        }
        String string = serverData.ip;
        return string;
    }

    private static void i(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.i>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.i>", () -> {
            long l = i ^ 0x5862A78A9ACFL;
            return Value.number(((ArrayList)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-1045319298464817006L, (long)l))).size());
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.i>", PlayerComponent2::h).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.i>", PlayerComponent2::j).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.i>", PlayerComponent2::k).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.i>", PlayerComponent2::l));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value h(Starscript starscript, int n) {
        Object object;
        block5: {
            long l;
            long l2;
            block6: {
                l2 = i ^ 0x186F300125AEL;
                l = l2 ^ 0x121AD68C4AACL;
                CallSite callSite = ZkmStringPool.a("r", (long)5493956943706277438L, (long)l2);
                
                object = n;
                if (callSite != null) break block5;
            
                {
                    if (object) break block6;
                }
                starscript.error("friends.is_friend() requires 1 argument, got %d.", n);
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = starscript.popString("Argument to friends.is_friend() must be a string.");
            object = ZkmStringPool.a("r", (Object)objectArray, (long)5332097361244696951L, (long)l2);
        }
        return Value.bool(object);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value j() {
        long l = i ^ 0x46451AAB26F3L;
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = true;
        Iterator iterator = ((ArrayList)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)5567110518608845998L, (long)l))).iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)5720462755061646691L, (long)l);
        while (iterator.hasNext()) {
            block6: {
                boolean bl2;
                StringState20 stringState20;
                block7: {
                    stringState20 = (StringState20)iterator.next();
                    
                    bl2 = bl;
                    if (callSite != null) break block6;
                
                    {
                        if (bl2) break block7;
                    }
                    stringBuilder.append(", ");
                }
                stringBuilder.append(stringState20.a());
                bl2 = bl = false;
            }
            if (callSite == null) continue;
        }
        return Value.string(stringBuilder.toString());
    }

    private static Value k() {
        Object object;
        block6: {
            long l = i ^ 0x38389FB4E709L;
            long l2 = l ^ 0x324D7939880BL;
            CallSite callSite = ZkmStringPool.a("r", (long)-8171406672953965415L, (long)l);
            
            if (PlayerComponent2.l.level == null) {
                return Value.number(0.0);
            }
        
            int n = 0;
            for (AbstractClientPlayer abstractClientPlayer : PlayerComponent2.l.level.players()) {
                
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = ZkmStringPool.a("\u00fd", (Object)abstractClientPlayer.getName(), (long)-8353411024970938075L, (long)l);
                object = ZkmStringPool.a("r", (Object)objectArray, (long)-8405887224469752880L, (long)l);
                if (callSite != null) break block6;
                if (object == 0) continue;
            
                ++n;
            }
            object = n;
        }
        return Value.number(object);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value l() {
        long l = i ^ 0x38D2AB4D3E5BL;
        long l2 = l ^ 0x32A74DC05159L;
        CallSite callSite = ZkmStringPool.a("r", (long)6326242490406624715L, (long)l);
        
        if (PlayerComponent2.l.level == null) {
            return Value.string("");
        }
    
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = true;
        Iterator iterator = PlayerComponent2.l.level.players().iterator();
        while (true) {
            CallSite callSite2;
            block14: {
                CallSite callSite3;
                if (!iterator.hasNext()) {
                    return Value.string(stringBuilder.toString());
                }
                AbstractClientPlayer abstractClientPlayer = (AbstractClientPlayer)iterator.next();
                callSite2 = ZkmStringPool.a("\u00fd", (Object)abstractClientPlayer.getName(), (long)6143112220885602423L, (long)l);
                
                callSite3 = callSite2;
            
                {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l2;
                    objectArray[0] = callSite3;
                    if (ZkmStringPool.a("r", (Object)objectArray, (long)5911619860890495618L, (long)l) == false) continue;
                }
                
                
                if (bl) break block14;
            
                stringBuilder.append(", ");
            
            }
            stringBuilder.append((String)((Object)callSite2));
            bl = false;
        }
    }

    private static void j(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x321BCD23FF22L;
            long l2 = l ^ 0x2181B758BB8FL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            return Value.number(PlayerComponent2.a(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x7891430780D3L;
            long l2 = l ^ 0x4CA0802A264BL;
            int n = (int)(l2 >>> 32);
            int n2 = (int)(l2 << 32 >>> 48);
            int n3 = (int)(l2 << 48 >>> 48);
            Object[] objectArray = new Object[3];
            objectArray[2] = (int)((short)n3);
            objectArray[1] = (int)((short)n2);
            objectArray[0] = n;
            return Value.number(PlayerComponent2.b(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x1A2F41294BD4L;
            long l2 = l ^ 0x31B9277F5825L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            return Value.number(PlayerComponent2.c(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", PlayerComponent2::i).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", PlayerComponent2::j).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", PlayerComponent2::k).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", PlayerComponent2::l).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", PlayerComponent2::m).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x1742E01E231DL;
            long l2 = l ^ 0x6903CD6F3AC5L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = false;
            objectArray[0] = Items.TOTEM_OF_UNDYING;
            return Value.number(PlayerComponent2.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0xDF4E7255BD5L;
            long l2 = l ^ 0x73B5CA54420DL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = false;
            objectArray[0] = Items.ENCHANTED_GOLDEN_APPLE;
            return Value.number(PlayerComponent2.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x104D14A7AA29L;
            long l2 = l ^ 0x6E0C39D6B3F1L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = false;
            objectArray[0] = Items.GOLDEN_APPLE;
            return Value.number(PlayerComponent2.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x9A2B5535596L;
            long l2 = l ^ 0x77E398224C4EL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = false;
            objectArray[0] = Items.END_CRYSTAL;
            return Value.number(PlayerComponent2.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x1D295CA56C15L;
            long l2 = l ^ 0x636871D475CDL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = false;
            objectArray[0] = Items.EXPERIENCE_BOTTLE;
            return Value.number(PlayerComponent2.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x3E4D636905F1L;
            long l2 = l ^ 0x400C4E181C29L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = false;
            objectArray[0] = Items.ENDER_PEARL;
            return Value.number(PlayerComponent2.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x37293DA0AB3L;
            long l2 = l ^ 0x7D33BEAB136BL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = false;
            objectArray[0] = Items.OBSIDIAN;
            return Value.number(PlayerComponent2.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x743E2137EA63L;
            long l2 = l ^ 0xA7F0C46F3BBL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = false;
            objectArray[0] = Items.GLASS_BOTTLE;
            return Value.number(PlayerComponent2.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", PlayerComponent2::m));
    }

    private static int a(Object[] objectArray) {
        int n;
        block6: {
            long l = (Long)objectArray[0];
            l = i ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)4792994250369616004L, (long)l);
            
            if (PlayerComponent2.l.player == null) {
                return 0;
            }
        
            int n2 = 0;
            NonNullList nonNullList = PlayerComponent2.l.player.getInventory().getNonEquipmentItems();
            for (int i = 0; i < nonNullList.size(); ++i) {
                
                n = ((ItemStack)nonNullList.get(i)).isEmpty() ? 1 : 0;
                if (callSite != null) break block6;
                if (n == 0) continue;
            
                ++n2;
            }
            n = n2;
        }
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int b(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        block5: {
            block6: {
                int n = (Integer)objectArray[0];
                int n2 = (Integer)objectArray[1];
                int n3 = (Integer)objectArray[2];
                long l2 = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ i;
                l = l2 ^ 0x7A05CC0E8D8CL;
                CallSite callSite = ZkmStringPool.a("r", (long)-6867702133079954767L, (long)l2);
                
                localPlayer = PlayerComponent2.l.player;
                if (callSite != null) break block5;
            
                if (localPlayer != null) break block6;
                return 0;
            }
            localPlayer = PlayerComponent2.l.player;
        }
        NonNullList nonNullList = localPlayer.getInventory().getNonEquipmentItems();
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return nonNullList.size() - PlayerComponent2.a(objectArray2);
    }

    private static int c(Object[] objectArray) {
        int n;
        block6: {
            long l = (Long)objectArray[0];
            l = i ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)1574037671954096088L, (long)l);
            
            if (PlayerComponent2.l.player == null) {
                return 0;
            }
        
            int n2 = 0;
            for (int i = 0; i < 9; ++i) {
                
                n = PlayerComponent2.l.player.getInventory().getItem(i).isEmpty() ? 1 : 0;
                if (callSite != null) break block6;
                if (n == 0) continue;
            
                ++n2;
            }
            n = n2;
        }
        return n;
    }

    private static int d(Object[] objectArray) {
        int n;
        int n2;
        CallSite callSite;
        long l;
        Item item;
        block8: {
            block9: {
                item = (Item)objectArray[0];
                int n3 = ((Boolean)objectArray[1]).booleanValue();
                l = (Long)objectArray[2];
                l = i ^ l;
                callSite = ZkmStringPool.a("r", (long)2301707999398270449L, (long)l);
                
                if (PlayerComponent2.l.player == null) {
                    return 0;
                }
            
                n2 = 0;
                
                n = n3;
                if (callSite != null) break block8;
                if (n == 0) break block9;
            
                n = 9;
                break block8;
            }
            n = PlayerComponent2.l.player.getInventory().getContainerSize();
        }
        int n4 = n;
        int n5 = 0;
        while (n5 < n4) {
            block10: {
                block11: {
                    ItemStack itemStack = PlayerComponent2.l.player.getInventory().getItem(n5);
                    
                    if (callSite != null) break block10;
                    if (itemStack.getItem() != item) break block11;
                
                    n2 += itemStack.getCount();
                }
                ++n5;
            }
            if (callSite == null) continue;
        }
        return n2;
    }

    private static int e(Object[] objectArray) {
        Item item = (Item)objectArray[0];
        long l = (Long)objectArray[1];
        l = i ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)2136180196259731365L, (long)l);
        
        if (PlayerComponent2.l.player == null) {
            return 0;
        }
    
        int n = 0;
        NonNullList nonNullList = PlayerComponent2.l.player.getInventory().getNonEquipmentItems();
        int n2 = 0;
        while (n2 < nonNullList.size()) {
            block6: {
                block7: {
                    ItemStack itemStack = (ItemStack)nonNullList.get(n2);
                    
                    if (callSite != null) break block6;
                    if (itemStack.getItem() != item) break block7;
                
                    n += itemStack.getCount();
                }
                ++n2;
            }
            if (callSite == null) continue;
        }
        return n;
    }

    private static Value i(Starscript starscript, int n) {
        long l;
        long l2 = l = i ^ 0x52B82D78792FL;
        long l3 = l2 ^ 0x2CF9000960F7L;
        long l4 = l2 ^ 0x3A6385BDDCE1L;
        
        if (n != 1) {
            starscript.error("inv.count() requires 1 argument, got %d.", n);
        }
    
        Object[] objectArray = new Object[3];
        objectArray[2] = "Argument to inv.count() must be an item id string.";
        objectArray[1] = l4;
        objectArray[0] = starscript;
        Item item = PlayerComponent2.a(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l3;
        objectArray2[1] = false;
        objectArray2[0] = item;
        return Value.number(PlayerComponent2.d(objectArray2));
    }

    private static Value j(Starscript starscript, int n) {
        long l;
        long l2 = l = i ^ 0x3101AED7148FL;
        long l3 = l2 ^ 0x3CE98D200F03L;
        long l4 = l2 ^ 0x59DA0612B141L;
        
        if (n != 1) {
            starscript.error("inv.count_main() requires 1 argument, got %d.", n);
        }
    
        Object[] objectArray = new Object[3];
        objectArray[2] = "Argument to inv.count_main() must be an item id string.";
        objectArray[1] = l4;
        objectArray[0] = starscript;
        Item item = PlayerComponent2.a(objectArray);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = item;
        return Value.number(PlayerComponent2.e(objectArray2));
    }

    private static Value k(Starscript starscript, int n) {
        long l;
        long l2 = l = i ^ 0x16D7339BB57AL;
        long l3 = l2 ^ 0x68961EEAACA2L;
        long l4 = l2 ^ 0x7E0C9B5E10B4L;
        
        if (n != 1) {
            starscript.error("inv.count_hotbar() requires 1 argument, got %d.", n);
        }
    
        Object[] objectArray = new Object[3];
        objectArray[2] = "Argument to inv.count_hotbar() must be an item id string.";
        objectArray[1] = l4;
        objectArray[0] = starscript;
        Item item = PlayerComponent2.a(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l3;
        objectArray2[1] = true;
        objectArray2[0] = item;
        return Value.number(PlayerComponent2.d(objectArray2));
    }

    private static Value l(Starscript starscript, int n) {
        boolean bl;
        block5: {
            block6: {
                long l;
                long l2 = l = i ^ 0x3066F787014FL;
                long l3 = l2 ^ 0x4E27DAF61897L;
                long l4 = l2 ^ 0x58BD5F42A481L;
                CallSite callSite = ZkmStringPool.a("r", (long)7556860622267310815L, (long)l);
                
                if (n != 1) {
                    starscript.error("inv.has() requires 1 argument, got %d.", n);
                }
            
                Object[] objectArray = new Object[3];
                objectArray[2] = "Argument to inv.has() must be an item id string.";
                objectArray[1] = l4;
                objectArray[0] = starscript;
                Item item = PlayerComponent2.a(objectArray);
                
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l3;
                objectArray2[1] = false;
                objectArray2[0] = item;
                bl = PlayerComponent2.d(objectArray2);
                if (callSite != null) break block5;
                if (bl <= false) break block6;
            
                bl = true;
                break block5;
            }
            bl = false;
        }
        return Value.bool(bl);
    }

    private static Value m(Starscript starscript, int n) {
        long l = i ^ 0x624FCE2255F2L;
        long l2 = l ^ 0xA9466E7F03CL;
        CallSite callSite = ZkmStringPool.a("r", (long)4351056251405481570L, (long)l);
        
        if (n != 1) {
            starscript.error("inv.find_slot() requires 1 argument, got %d.", n);
        }
    
        Object[] objectArray = new Object[3];
        objectArray[2] = "Argument to inv.find_slot() must be an item id string.";
        objectArray[1] = l2;
        objectArray[0] = starscript;
        Item item = PlayerComponent2.a(objectArray);
        
        if (PlayerComponent2.l.player == null) {
            return Value.number(-1.0);
        }
    
        for (int i = 0; i < PlayerComponent2.l.player.getInventory().getContainerSize(); ++i) {
            
            if (PlayerComponent2.l.player.getInventory().getItem(i).getItem() != item) continue;
            return Value.number(i);
        
        }
        return Value.number(-1.0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value m() {
        long l = i ^ 0x5EBAAFC202E1L;
        CallSite callSite = ZkmStringPool.a("r", (long)7742024686600741233L, (long)l);
        
        if (PlayerComponent2.l.player == null) {
            return Value.number(0.0);
        }
    
        int n = 0;
        int n2 = 0;
        while (true) {
            block20: {
                boolean bl;
                boolean bl2;
                if (n2 >= PlayerComponent2.l.player.getInventory().getContainerSize()) {
                    return Value.number(n);
                }
                ItemStack itemStack = PlayerComponent2.l.player.getInventory().getItem(n2);
                
                
                bl2 = itemStack.isEmpty();
            
            
                {
                    if (bl2) break block20;
                    bl = itemStack.isDamageableItem();
                }
                if (bl) {
                    if (itemStack.getDamageValue() > 0) {
                        ++n;
                    }
                }
            }
            ++n2;
        }
    }

    private static void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", () -> {
            long l;
            long l2 = l = i ^ 0x42A0B207DB09L;
            long l3 = l2 ^ 0x78C94C576847L;
            long l4 = l2 ^ 0xD94DA51BEBBL;
            Object[] objectArray = new Object[2];
            objectArray[1] = EquipmentSlot.HEAD;
            objectArray[0] = l3;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = PlayerComponent2.a(objectArray);
            objectArray2[0] = l4;
            return PlayerComponent2.g(objectArray2);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", () -> {
            long l;
            long l2 = l = i ^ 0x555A47E700F0L;
            long l3 = l2 ^ 0x6F33B9B7B3BEL;
            long l4 = l2 ^ 0x1A6E2FB16542L;
            Object[] objectArray = new Object[2];
            objectArray[1] = EquipmentSlot.CHEST;
            objectArray[0] = l3;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = PlayerComponent2.a(objectArray);
            objectArray2[0] = l4;
            return PlayerComponent2.g(objectArray2);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", () -> {
            long l;
            long l2 = l = i ^ 0x6B56305368ECL;
            long l3 = l2 ^ 0x513FCE03DBA2L;
            long l4 = l2 ^ 0x246258050D5EL;
            Object[] objectArray = new Object[2];
            objectArray[1] = EquipmentSlot.LEGS;
            objectArray[0] = l3;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = PlayerComponent2.a(objectArray);
            objectArray2[0] = l4;
            return PlayerComponent2.g(objectArray2);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", () -> {
            long l;
            long l2 = l = i ^ 0x4B7BFFA51037L;
            long l3 = l2 ^ 0x711201F5A379L;
            long l4 = l2 ^ 0x44F97F37585L;
            Object[] objectArray = new Object[2];
            objectArray[1] = EquipmentSlot.FEET;
            objectArray[0] = l3;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = PlayerComponent2.a(objectArray);
            objectArray2[0] = l4;
            return PlayerComponent2.g(objectArray2);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", PlayerComponent2::n).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", PlayerComponent2::o).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", PlayerComponent2::p).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", PlayerComponent2::q));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static ItemStack a(Object[] objectArray) {
        ItemStack itemStack;
        LocalPlayer localPlayer;
        EquipmentSlot equipmentSlot;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                equipmentSlot = (EquipmentSlot)objectArray[1];
                l = i ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5375315450455474329L, (long)l);
                
                localPlayer = PlayerComponent2.l.player;
                if (callSite != null) break block5;
            
                {
                    if (localPlayer != null) break block6;
                }
                itemStack = ItemStack.EMPTY;
                return itemStack;
            }
            localPlayer = PlayerComponent2.l.player;
        }
        itemStack = localPlayer.getItemBySlot(equipmentSlot);
        return itemStack;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value n() {
        long l = i ^ 0x16B4A08766E8L;
        long l2 = l ^ 0x2CDD5ED7D5A6L;
        int n = 0;
        EquipmentSlot[] equipmentSlotArray = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        int n2 = equipmentSlotArray.length;
        int n3 = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)1114775464676754808L, (long)l);
        while (true) {
            block16: {
                boolean bl;
                boolean bl2;
                if (n3 >= n2) {
                    return Value.number(n);
                }
                EquipmentSlot equipmentSlot = equipmentSlotArray[n3];
                Object[] objectArray = new Object[2];
                objectArray[1] = equipmentSlot;
                objectArray[0] = l2;
                ItemStack itemStack = PlayerComponent2.a(objectArray);
                
                
                bl2 = itemStack.isEmpty();
            
            
                {
                    if (bl2) break block16;
                    bl = itemStack.isDamageableItem();
                }
                if (bl) {
                    n = n + (itemStack.getMaxDamage() - itemStack.getDamageValue());
                }
            }
            ++n3;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value o() {
        double d;
        block19: {
            long l = i ^ 0x18F04F6CA81BL;
            long l2 = l ^ 0x2299B13C1B55L;
            int n = Integer.MAX_VALUE;
            boolean bl = false;
            EquipmentSlot[] equipmentSlotArray = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
            int n2 = equipmentSlotArray.length;
            CallSite callSite = ZkmStringPool.a("r", (long)-4500375704264062069L, (long)l);
            for (int i = 0; i < n2; ++i) {
                block18: {
                    boolean bl2;
                    boolean bl3;
                    EquipmentSlot equipmentSlot = equipmentSlotArray[i];
                    Object[] objectArray = new Object[2];
                    objectArray[1] = equipmentSlot;
                    objectArray[0] = l2;
                    ItemStack itemStack = PlayerComponent2.a(objectArray);
                    
                    
                    bl3 = itemStack.isEmpty();
                
                
                    {
                        if (bl3) continue;
                        bl2 = itemStack.isDamageableItem();
                    }
                    if (!bl2) continue;
                    int n3 = itemStack.getMaxDamage() - itemStack.getDamageValue();
                    
                    if (n3 >= n) break block18;
                
                    n = n3;
                }
                bl = true;
            }
            
            if (!bl) break block19;
        
            d = n;
            return Value.number(d);
        }
        d = 0.0;
        return Value.number(d);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value p() {
        double d;
        long l = i ^ 0x683BE97AE37FL;
        long l2 = l ^ 0x5252172A5031L;
        double d2 = 1.0;
        boolean bl = false;
        EquipmentSlot[] equipmentSlotArray = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        CallSite callSite = ZkmStringPool.a("r", (long)-8435518149518130961L, (long)l);
        for (EquipmentSlot equipmentSlot : equipmentSlotArray) {
            block23: {
                int n;
                boolean bl2;
                boolean bl3;
                Object[] objectArray = new Object[2];
                objectArray[1] = equipmentSlot;
                objectArray[0] = l2;
                ItemStack itemStack = PlayerComponent2.a(objectArray);
                
                
                bl3 = itemStack.isEmpty();
            
            
                {
                    if (bl3) continue;
                    bl2 = itemStack.isDamageableItem();
                }
                if (!bl2) continue;
                
                
                if (itemStack.getMaxDamage() <= 0) continue;
            
                n = itemStack.getMaxDamage() - itemStack.getDamageValue();
            
                double d3 = (double)n / (double)itemStack.getMaxDamage();
                
                if (!(d3 < d2)) break block23;
            
                d2 = d3;
            }
            bl = true;
        }
        
        if (bl) {
            d = d2;
            return Value.number(d);
        }
    
        d = 0.0;
        return Value.number(d);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value q() {
        long l = i ^ 0x585A4A12B050L;
        long l2 = l ^ 0x6233B442031EL;
        EquipmentSlot[] equipmentSlotArray = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        int n = equipmentSlotArray.length;
        CallSite callSite = ZkmStringPool.a("r", (long)-2756145187142708288L, (long)l);
        int n2 = 0;
        do {
            block9: {
                if (n2 >= n) return Value.bool(true);
                EquipmentSlot equipmentSlot = equipmentSlotArray[n2];
                
                if (callSite != null) continue;
            
                {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = equipmentSlot;
                    objectArray[0] = l2;
                    if (!PlayerComponent2.a(objectArray).isEmpty()) break block9;
                    return Value.bool(false);
                }
            }
            ++n2;
        } while (callSite == null);
        return Value.bool(true);
    }

    private static void l(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", PlayerComponent2::n).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", PlayerComponent2::o).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", () -> {
            long l = i ^ 0x12A273F65D5L;
            long l2 = l ^ 0x52F3545B27BBL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = Items.TOTEM_OF_UNDYING;
            return Value.number(PlayerComponent2.f(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", () -> {
            long l = i ^ 0x6D0CAB2CF651L;
            long l2 = l ^ 0x3ED5D848B43FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = Items.ENCHANTED_GOLDEN_APPLE;
            return Value.number(PlayerComponent2.f(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", () -> {
            long l = i ^ 0x933094D29DEL;
            long l2 = l ^ 0x5AEA7A296BB0L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = Items.END_CRYSTAL;
            return Value.number(PlayerComponent2.f(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", () -> {
            long l = i ^ 0x7B8146CA92D7L;
            long l2 = l ^ 0x285835AED0B9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = Items.OBSIDIAN;
            return Value.number(PlayerComponent2.f(objectArray));
        }));
    }

    private static int f(Object[] objectArray) {
        Item item = (Item)objectArray[0];
        long l = (Long)objectArray[1];
        l = i ^ l;
        int n = 0;
        int n2 = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)4920009571736112711L, (long)l);
        while (n2 < ClientComponent116.a.size()) {
            block3: {
                block4: {
                    ItemStack itemStack = (ItemStack)ClientComponent116.a.get(n2);
                    
                    if (callSite != null) break block3;
                    if (itemStack.getItem() != item) break block4;
                
                    n += itemStack.getCount();
                }
                ++n2;
            }
            if (callSite == null) continue;
        }
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value n(Starscript starscript, int n) {
        int n2;
        block5: {
            long l;
            long l2;
            block6: {
                long l3;
                long l4 = l3 = i ^ 0x37120975E8F0L;
                l2 = l4 ^ 0x5FC9A1B04D3EL;
                l = l4 ^ 0x64CB7A11AA9EL;
                CallSite callSite = ZkmStringPool.a("r", (long)-9124191937722348704L, (long)l3);
                
                n2 = n;
                if (callSite != null) break block5;
            
                {
                    if (n2 == 1) break block6;
                }
                starscript.error("ender.count() requires 1 argument, got %d.", n);
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = "Argument to ender.count() must be an item id string.";
            objectArray[1] = l2;
            objectArray[0] = starscript;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = PlayerComponent2.a(objectArray);
            n2 = PlayerComponent2.f(objectArray2);
        }
        return Value.number(n2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value o(Starscript starscript, int n) {
        int n2;
        block9: {
            CallSite callSite;
            long l;
            block7: {
                long l2;
                long l3;
                block8: {
                    long l4 = l = i ^ 0x1314B6050A36L;
                    l3 = l4 ^ 0x7BCF1EC0AFF8L;
                    l2 = l4 ^ 0x40CDC5614858L;
                    callSite = ZkmStringPool.a("r", (long)7180567122507164070L, (long)l);
                    
                    n2 = n;
                    if (callSite != null) break block7;
                
                    {
                        if (n2 == 1) break block8;
                    }
                    starscript.error("ender.has() requires 1 argument, got %d.", n);
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = "Argument to ender.has() must be an item id string.";
                objectArray[1] = l3;
                objectArray[0] = starscript;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = PlayerComponent2.a(objectArray);
                n2 = PlayerComponent2.f(objectArray2);
            }
            
            if (callSite != null) return Value.bool(n2 != 0);
            if (n2 <= 0) break block9;
        
            n2 = 1;
            return Value.bool(n2 != 0);
        }
        n2 = 0;
        return Value.bool(n2 != 0);
    }

    private static void m(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.m>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.m>", PlayerComponent2::r).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.m>", PlayerComponent2::s).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.m>", PlayerComponent2::t).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.m>", PlayerComponent2::u).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.m>", PlayerComponent2::p));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value r() {
        Value value;
        Player player;
        long l;
        block5: {
            Player player2;
            block6: {
                long l2;
                long l3 = l2 = i ^ 0x298B0C501CD0L;
                long l4 = l3 ^ 0x26AC0ABD152FL;
                l = l3 ^ 0x19E7553C2A25L;
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                player2 = ClientComponent138.a(objectArray);
                CallSite callSite = ZkmStringPool.a("r", (long)8448829176692506432L, (long)l2);
                
                player = player2;
                if (callSite != null) break block5;
            
                {
                    if (player != null) break block6;
                }
                value = Value.null_();
                return value;
            }
            player = player2;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = player;
        value = PlayerComponent2.i(objectArray);
        return value;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value s() {
        LocalPlayer localPlayer;
        Player player;
        block8: {
            block9: {
                long l = i ^ 0xA6206896360L;
                long l2 = l ^ 0x54500646A9FL;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                player = ClientComponent138.a(objectArray);
                CallSite callSite = ZkmStringPool.a("r", (long)788242868244250864L, (long)l);
                
                if (player == null) return Value.number(0.0);
            
                {
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block8;
                    if (localPlayer != null) break block9;
                    return Value.number(0.0);
                }
            }
            localPlayer = PlayerComponent2.l.player;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)localPlayer.distanceTo((Entity)player);
        return Value.number(PlayerComponent2.c(objectArray));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Value t() {
        Player player;
        Player player2;
        block5: {
            block6: {
                long l = i ^ 0x37184791C5F1L;
                long l2 = l ^ 0x383F417CCC0EL;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                player2 = ClientComponent138.a(objectArray);
                CallSite callSite = ZkmStringPool.a("r", (long)-6025433894185621919L, (long)l);
                
                player = player2;
                if (callSite != null) break block5;
            
                if (player != null) break block6;
                return Value.number(0.0);
            }
            player = player2;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)(player.getHealth() + player2.getAbsorptionAmount());
        return Value.number(PlayerComponent2.b(objectArray));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value u() {
        Object object;
        Player player;
        long l;
        block5: {
            Player player2;
            block6: {
                l = i ^ 0x3559FBF81666L;
                long l2 = l ^ 0x3A7EFD151F99L;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                player2 = ClientComponent138.a(objectArray);
                CallSite callSite = ZkmStringPool.a("r", (long)9220655751949612534L, (long)l);
                
                player = player2;
                if (callSite != null) break block5;
            
                {
                    if (player != null) break block6;
                }
                object = "";
                return Value.string((String)object);
            }
            player = player2;
        }
        object = ZkmStringPool.a("\u00fd", (Object)player.getName(), (long)9042583253647259722L, (long)l);
        return Value.string((String)object);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value p(Starscript starscript, int n) {
        double d;
        Integer n2;
        block8: {
            Integer n3;
            block9: {
                long l = i ^ 0x1739322DC27FL;
                CallSite callSite = ZkmStringPool.a("r", (long)-6057486714160832017L, (long)l);
                
                if (n != 1) {
                    starscript.error("combat.pops() requires 1 argument, got %d.", n);
                }
            
                String string = starscript.popString("Argument to combat.pops() must be a string.");
                n3 = (Integer)ClientComponent138.b.get(string);
                
                n2 = n3;
                if (callSite != null) break block8;
            
                {
                    if (n2 != null) break block9;
                }
                d = 0.0;
                return Value.number(d);
            }
            n2 = n3;
        }
        d = n2.intValue();
        return Value.number(d);
    }

    private static void n(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.n>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.n>", () -> {
            boolean bl;
            block8: {
                MultiPlayerGameMode multiPlayerGameMode;
                CallSite callSite;
                long l;
                block7: {
                    l = i ^ 0x63309C2D14DBL;
                    callSite = ZkmStringPool.a("r", (long)9028327353222920011L, (long)l);
                    
                    multiPlayerGameMode = PlayerComponent2.l.gameMode;
                    if (callSite != null) break block7;
                
                    {
                        if (multiPlayerGameMode == null) break block8;
                    }
                    multiPlayerGameMode = PlayerComponent2.l.gameMode;
                }
                
                bl = ((ClientPlayerInteractionManagerAccessor)multiPlayerGameMode).isIsDestroying();
                if (callSite != null) return Value.bool(bl);
                if (!bl) break block8;
            
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.n>", () -> {
            double d;
            MultiPlayerGameMode multiPlayerGameMode;
            block5: {
                block6: {
                    long l = i ^ 0x4991C85D3CEDL;
                    CallSite callSite = ZkmStringPool.a("r", (long)6160120846023876477L, (long)l);
                    
                    multiPlayerGameMode = PlayerComponent2.l.gameMode;
                    if (callSite != null) break block5;
                
                    {
                        if (multiPlayerGameMode != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                multiPlayerGameMode = PlayerComponent2.l.gameMode;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = (double)((ClientPlayerInteractionManagerAccessor)multiPlayerGameMode).getDestroyProgress();
            d = PlayerComponent2.d(objectArray);
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.n>", PlayerComponent2::v));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value v() {
        BlockPos blockPos;
        BlockPos blockPos2;
        long l;
        block25: {
            block26: {
                ClientPlayerInteractionManagerAccessor clientPlayerInteractionManagerAccessor;
                CallSite callSite;
                long l2;
                block23: {
                    ClientPlayerInteractionManagerAccessor clientPlayerInteractionManagerAccessor2;
                    block24: {
                        Minecraft minecraft;
                        block21: {
                            block22: {
                                block20: {
                                    l2 = i ^ 0x68BB6098CFE0L;
                                    l = l2 ^ 0x3C7B05116CC6L;
                                    callSite = ZkmStringPool.a("r", (long)-6453653390286214032L, (long)l2);
                                    
                                    minecraft = PlayerComponent2.l;
                                    if (callSite != null) break block20;
                                
                                    {
                                        if (minecraft.gameMode == null) return Value.null_();
                                    }
                                    minecraft = PlayerComponent2.l;
                                }
                                
                                if (callSite != null) break block21;
                            
                                {
                                    if (minecraft.level != null) break block22;
                                    return Value.null_();
                                }
                            }
                            minecraft = PlayerComponent2.l;
                        }
                        clientPlayerInteractionManagerAccessor2 = (ClientPlayerInteractionManagerAccessor)minecraft.gameMode;
                        
                        clientPlayerInteractionManagerAccessor = clientPlayerInteractionManagerAccessor2;
                        if (callSite != null) break block23;
                    
                        {
                            if (clientPlayerInteractionManagerAccessor.isIsDestroying()) break block24;
                            return Value.null_();
                        }
                    }
                    clientPlayerInteractionManagerAccessor = clientPlayerInteractionManagerAccessor2;
                }
                blockPos2 = clientPlayerInteractionManagerAccessor.getDestroyBlockPos();
                
                blockPos = blockPos2;
                if (callSite != null) break block25;
            
                {
                    if (blockPos != null) break block26;
                    return Value.null_();
                }
            }
            blockPos = blockPos2;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = PlayerComponent2.l.level.getBlockState(blockPos2);
        objectArray[1] = blockPos;
        objectArray[0] = l;
        return PlayerComponent2.h(objectArray);
    }

    private static void o(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.string(LocalTime.now().withNano(0).format(DateTimeFormatter.ofPattern("HH:mm")))).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.string(LocalTime.now().withNano(0).format(DateTimeFormatter.ofPattern("HH:mm:ss")))).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.number(LocalTime.now().getHour())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.number(LocalTime.now().getMinute())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.number(LocalTime.now().getSecond())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", PlayerComponent2::w).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.number(LocalDate.now().getDayOfMonth())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.number(LocalDate.now().getMonthValue())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.number(LocalDate.now().getYear())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.string(Long.toString(System.currentTimeMillis() / 1000L))).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> {
            Object[] objectArray = new Object[1];
            objectArray[0] = (double)ManagementFactory.getRuntimeMXBean().getUptime() / 1000.0;
            return Value.number(PlayerComponent2.b(objectArray));
        }));
    }

    private static Value w() {
        DayOfWeek dayOfWeek = LocalDate.now().getDayOfWeek();
        String string = dayOfWeek.name().toLowerCase();
        return Value.string(Character.toUpperCase(string.charAt(0)) + string.substring(1));
    }

    private static void p(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.p>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.p>", () -> {
            double d;
            ClientLevel clientLevel;
            block5: {
                block6: {
                    long l = i ^ 0xB034998004DL;
                    CallSite callSite = ZkmStringPool.a("r", (long)7628367517244613597L, (long)l);
                    
                    clientLevel = PlayerComponent2.l.level;
                    if (callSite != null) break block5;
                
                    {
                        if (clientLevel != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                clientLevel = PlayerComponent2.l.level;
            }
            d = clientLevel.getChunkSource().getLoadedChunksCount();
            return Value.number(d);
        }).set("x", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x1732E28157D1L;
                    CallSite callSite = ZkmStringPool.a("r", (long)4486002934737744961L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d = localPlayer.chunkPosition().x;
            return Value.number(d);
        }).set("z", () -> {
            double d;
            LocalPlayer localPlayer;
            block5: {
                block6: {
                    long l = i ^ 0x57ACDDD18AC5L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-2065679465262356139L, (long)l);
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block5;
                
                    {
                        if (localPlayer != null) break block6;
                    }
                    d = 0.0;
                    return Value.number(d);
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d = localPlayer.chunkPosition().z;
            return Value.number(d);
        }));
    }

    private static void q(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", Value.string(System.getProperty("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", "<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>"))).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", Value.string(System.getProperty("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", "<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>"))).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", PlayerComponent2::x).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", PlayerComponent2::y).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", PlayerComponent2::z));
    }

    private static Value x() {
        Runtime runtime = Runtime.getRuntime();
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)(runtime.totalMemory() - runtime.freeMemory()) / 1024.0 / 1024.0;
        return Value.number(PlayerComponent2.b(objectArray));
    }

    private static Value y() {
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)Runtime.getRuntime().maxMemory() / 1024.0 / 1024.0;
        return Value.number(PlayerComponent2.b(objectArray));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Value z() {
        long l;
        long l2;
        long l3;
        block5: {
            Runtime runtime;
            block6: {
                long l4 = i ^ 0xAB2ADABE0B8L;
                runtime = Runtime.getRuntime();
                CallSite callSite = ZkmStringPool.a("r", (long)-8563482099056803032L, (long)l4);
                l3 = runtime.maxMemory();
                
                l2 = l3;
                l = 0L;
                if (callSite != null) break block5;
            
                if (l2 > l) break block6;
                return Value.number(0.0);
            }
            l2 = runtime.totalMemory();
            l = runtime.freeMemory();
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)(l2 - l) / (double)l3 * 100.0;
        return Value.number(PlayerComponent2.b(objectArray));
    }

    private static void r(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.r>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.r>", PlayerComponent2::q).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.r>", PlayerComponent2::r).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.r>", (starscript, n) -> Value.bool(g.nextBoolean())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.r>", PlayerComponent2::s).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.r>", () -> Value.string(UUID.randomUUID().toString())));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value q(Starscript starscript, int n) {
        int n2;
        block9: {
            int n3;
            int n4;
            block10: {
                int n5;
                CallSite callSite;
                long l;
                block7: {
                    block8: {
                        l = i ^ 0x52F9141F2C3BL;
                        callSite = ZkmStringPool.a("r", (long)5020174573920407467L, (long)l);
                        
                        n5 = n;
                        if (callSite != null) break block7;
                    
                        {
                            if (n5 == 2) break block8;
                        }
                        starscript.error("random.int() requires 2 arguments (min, max), got %d.", n);
                    }
                    n5 = (int)starscript.popNumber("Second argument to random.int() must be a number.");
                }
                n4 = n5;
                n3 = (int)starscript.popNumber("First argument to random.int() must be a number.");
                
                n2 = n4;
                if (callSite != null) break block9;
                if (n2 >= n3) break block10;
            
                int n6 = n4;
                n4 = n3;
                n3 = n6;
            }
            n2 = ThreadLocalRandom.current().nextInt(n3, n4 + 1);
        }
        return Value.number(n2);
    }

    private static Value r(Starscript starscript, int n) {
        double d;
        double d2;
        block5: {
            double d3;
            double d4;
            block6: {
                long l = i ^ 0x2F2E69AA3979L;
                CallSite callSite = ZkmStringPool.a("r", (long)5830265934455790313L, (long)l);
                
                if (n != 2) {
                    starscript.error("random.double() requires 2 arguments (min, max), got %d.", n);
                }
            
                d4 = starscript.popNumber("Second argument to random.double() must be a number.");
                d3 = starscript.popNumber("First argument to random.double() must be a number.");
                
                d2 = d4;
                d = d3;
                if (callSite != null) break block5;
                if (!(d2 < d)) break block6;
            
                double d5 = d4;
                d4 = d3;
                d3 = d5;
            }
            d2 = d3;
            d = ThreadLocalRandom.current().nextDouble() * (d4 - d3);
        }
        return Value.number(d2 + d);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value s(Starscript starscript, int n) {
        long l;
        block9: {
            int n2;
            l = i ^ 0x3B441B1464B9L;
            CallSite callSite = ZkmStringPool.a("r", (long)948385473665042217L, (long)l);
            
            n2 = n;
        
            {
                if (n2 >= 1) break block9;
            }
            starscript.error("random.choice() requires at least 1 argument.", new Object[0]);
        }
        String[] stringArray = new String[n];
        int n3 = n - 1;
        while (n3 >= 0) {
            
            stringArray[n3] = starscript.popString("All arguments to random.choice() must be strings.");
            --n3;
        
        }
        return Value.string(stringArray[g.nextInt(n)]);
    }

    private static void s(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.s>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.s>", () -> Value.string(c)).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.s>", () -> Value.string(d)).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.s>", () -> Value.number(e)));
    }

    private static void t(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = i ^ l) ^ 0x2A7D7659561BL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        PlayerComponent2.u(objectArray2);
        a.set("event", f);
    }

    private static void u(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        f.set("name", Value.string(""));
        f.set("uuid", Value.string(""));
        f.set("pops", Value.number(0.0));
        f.set("block", Value.null_());
        f.set("target", Value.null_());
        f.set("blocks_walked", Value.number(0.0));
        f.set("block_count", Value.number(0.0));
        f.set("pos", Value.map(new ValueMap().set("_toString", Value.string("")).set("x", Value.number(0.0)).set("y", Value.number(0.0)).set("z", Value.number(0.0))));
    }

    public static String d(Object[] objectArray) {
        String string;
        String string2;
        ValueMap valueMap;
        long l;
        int n;
        String string3;
        Script script;
        block6: {
            String string4;
            block7: {
                String string5;
                String string6;
                ValueMap valueMap2;
                CallSite callSite;
                long l2;
                block4: {
                    String string7;
                    block5: {
                        script = (Script)objectArray[0];
                        string3 = (String)objectArray[1];
                        l2 = (Long)objectArray[2];
                        n = (Integer)objectArray[3];
                        string7 = (String)objectArray[4];
                        string4 = (String)objectArray[5];
                        long l3 = l2 = i ^ l2;
                        long l4 = l3 ^ 0x779A63A125B0L;
                        l = l3 ^ 0x8F338CA5D56L;
                        CallSite callSite2 = ZkmStringPool.a("r", (long)2741324721379159051L, (long)l2);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        PlayerComponent2.u(objectArray2);
                        callSite = callSite2;
                        
                        valueMap2 = f;
                        string6 = "name";
                        string5 = string7;
                        if (callSite != null) break block4;
                        if (string5 != null) break block5;
                    
                        string5 = "";
                        break block4;
                    }
                    string5 = string7;
                }
                
                valueMap2.set(string6, Value.string(string5));
                valueMap = f;
                string2 = "uuid";
                string = string4;
                if (callSite != null) break block6;
                if (string != null) break block7;
            
                string = "";
                break block6;
            }
            string = string4;
        }
        valueMap.set(string2, Value.string(string));
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = n;
        objectArray3[3] = string3;
        objectArray3[2] = l;
        objectArray3[1] = "";
        objectArray3[0] = script;
        return PlayerComponent2.j(objectArray3);
    }

    public static String e(Object[] objectArray) {
        String string;
        Script script = (Script)objectArray[0];
        String string2 = (String)objectArray[1];
        int n = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        BlockPos blockPos = (BlockPos)objectArray[4];
        BlockState blockState = (BlockState)objectArray[5];
        long l2 = l = i ^ l;
        long l3 = l2 ^ 0x746588108426L;
        long l4 = l2 ^ 0x1FA481134D2BL;
        long l5 = l2 ^ 0xB0CD37BFCC0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        PlayerComponent2.u(objectArray2);
        CallSite callSite = ZkmStringPool.a("r", (long)-8674733667215700579L, (long)l);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = blockState;
        objectArray3[1] = blockPos;
        objectArray3[0] = l4;
        f.set("block", PlayerComponent2.h(objectArray3));
        f.set("pos", Value.map(new ValueMap().set("_toString", Value.string(String.format("X: %d Y: %d Z: %d", blockPos.getX(), blockPos.getY(), blockPos.getZ()))).set("x", Value.number(blockPos.getX())).set("y", Value.number(blockPos.getY())).set("z", Value.number(blockPos.getZ()))));
        CallSite callSite2 = callSite;
        
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = n;
        objectArray4[3] = string2;
        objectArray4[2] = l5;
        objectArray4[1] = "";
        objectArray4[0] = script;
        string = PlayerComponent2.j(objectArray4);
        if (ZkmStringPool.a("r", (long)-8811473263458623937L, (long)l) != false) {
            ZkmStringPool.a("r", (Object)new int[1], (long)-8706893406372316853L, (long)l);
        }
    
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String f(Object[] objectArray) {
        long l;
        int n;
        String string;
        Script script;
        block19: {
            ValueMap valueMap;
            String string2;
            String string3;
            ValueMap valueMap2;
            CallSite callSite;
            long l2;
            long l3;
            int n2;
            Entity entity;
            block21: {
                Entity entity2;
                block17: {
                    block18: {
                        Object object;
                        block20: {
                            Entity entity3;
                            block15: {
                                block16: {
                                    script = (Script)objectArray[0];
                                    int n3 = (Integer)objectArray[1];
                                    string = (String)objectArray[2];
                                    n = (Integer)objectArray[3];
                                    int n4 = (Integer)objectArray[4];
                                    entity = (Entity)objectArray[5];
                                    n2 = (Integer)objectArray[6];
                                    int n5 = (Integer)objectArray[7];
                                    long l4 = l3 = ((long)n3 << 32 | (long)n4 << 48 >>> 32 | (long)n5 << 48 >>> 48) ^ i;
                                    long l5 = l4 ^ 0x26EC66F27ED4L;
                                    l = l4 ^ 0x59853D990632L;
                                    l2 = l4 ^ 0x29815314220AL;
                                    CallSite callSite2 = ZkmStringPool.a("r", (long)9038571866215577455L, (long)l3);
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l5;
                                    PlayerComponent2.u(objectArray2);
                                    callSite = callSite2;
                                    
                                    entity3 = entity;
                                    if (callSite != null) break block15;
                                
                                    {
                                        if (entity3 != null) break block16;
                                    }
                                    object = "";
                                    break block20;
                                }
                                entity3 = entity;
                            }
                            object = ZkmStringPool.a("\u00fd", (Object)entity3.getName(), (long)9215659219612236499L, (long)l3);
                        }
                        Object object2 = object;
                        
                        f.set("name", Value.string((String)object2));
                        valueMap2 = f;
                        string3 = "uuid";
                        entity2 = entity;
                        if (callSite != null) break block17;
                    
                        {
                            if (entity2 != null) break block18;
                        }
                        string2 = "";
                        break block21;
                    }
                    entity2 = entity;
                }
                string2 = entity2.getStringUUID();
            }
            
            valueMap2.set(string3, Value.string(string2));
            valueMap = f.set("pops", Value.number(n2));
            if (callSite != null) break block19;
        
            {
                if (entity == null) break block19;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l2;
            objectArray3[0] = entity;
            valueMap = f.set("target", PlayerComponent2.i(objectArray3));
        }
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = n;
        objectArray4[3] = string;
        objectArray4[2] = l;
        objectArray4[1] = "";
        objectArray4[0] = script;
        return PlayerComponent2.j(objectArray4);
    }

    public static String g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Script script = (Script)objectArray[1];
        String string = (String)objectArray[2];
        int n = (Integer)objectArray[3];
        int n2 = (Integer)objectArray[4];
        long l2 = l = i ^ l;
        long l3 = l2 ^ 0x6ED520ED238CL;
        long l4 = l2 ^ 0x11BC7B865B6AL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        PlayerComponent2.u(objectArray2);
        f.set("blocks_walked", Value.number(n2));
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = n;
        objectArray3[3] = string;
        objectArray3[2] = l4;
        objectArray3[1] = "";
        objectArray3[0] = script;
        return PlayerComponent2.j(objectArray3);
    }

    public static String h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Script script = (Script)objectArray[1];
        String string = (String)objectArray[2];
        int n = (Integer)objectArray[3];
        int n2 = (Integer)objectArray[4];
        long l2 = l = i ^ l;
        long l3 = l2 ^ 0x158D30DF6BD8L;
        long l4 = l2 ^ 0x6AE46BB4133EL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        PlayerComponent2.u(objectArray2);
        f.set("block_count", Value.number(n2));
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = n;
        objectArray3[3] = string;
        objectArray3[2] = l4;
        objectArray3[1] = "";
        objectArray3[0] = script;
        return PlayerComponent2.j(objectArray3);
    }

    private static void v(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.v>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.v>", () -> {
            long l = i ^ 0x68BE055C6741L;
            long l2 = l ^ 0x6244F32333C8L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            return Value.bool(BaritoneBlockHelper.b(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.v>", () -> {
            long l = i ^ 0x754840559D94L;
            long l2 = l ^ 0x302C97FFD7C9L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            return Value.bool(BaritoneBlockHelper.c(objectArray));
        }));
    }

    public static Script a(Object[] objectArray) {
        Parser.Result result;
        block3: {
            Parser.Result result2;
            block4: {
                long l = (Long)objectArray[0];
                String string = (String)objectArray[1];
                long l2 = (l = i ^ l) ^ 0x6AB95095B997L;
                result2 = Parser.parse(string);
                CallSite callSite = ZkmStringPool.a("r", (long)-7775310785284636L, (long)l);
                
                result = result2;
                if (callSite != null) break block3;
                if (!result.hasErrors()) break block4;
            
                for (Error error : result2.errors) {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l2;
                    objectArray2[0] = error;
                    PlayerComponent2.w(objectArray2);
                }
                return null;
            }
            result = result2;
        }
        return Compiler.compile(result);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String i(Object[] var0) {
        var3_1 = (Script)var0[0];
        var1_2 = (Long)var0[1];
        var4_3 = (var1_2 = PlayerComponent2.i ^ var1_2) ^ 81028451463056L;
        var6_4 = ZkmStringPool.a("r", (long)-4237764317785764048L, (long)var1_2);
        try {
            if (var3_1 == null) {
                return null;
            }
        }
        catch (StarscriptError v0) {
            throw ZkmStringPool.a("r", (Object)v0, (long)-4095646562536993816L, (long)var1_2);
        }
        var7_5 = PlayerComponent2.a.run(var3_1, new StringBuilder());
        {
            catch (StarscriptError var7_6) {
                v1 = new Object[2];
                v1[1] = var4_3;
                v1[0] = var7_6;
                PlayerComponent2.x(v1);
                return null;
            }
        }
        v2 = var7_5;
        if (var6_4 != null) ** GOTO lbl35
        {
            catch (StarscriptError v3) {
                throw ZkmStringPool.a("r", (Object)v3, (long)-4095646562536993816L, (long)var1_2);
            }
        }
        try {
            if (v2 == null) {
                return null;
            }
            ** GOTO lbl34
        }
        catch (StarscriptError v4) {
            throw ZkmStringPool.a("r", (Object)v4, (long)-4095646562536993816L, (long)var1_2);
lbl34:
            // 1 sources

            v2 = var7_5;
lbl35:
            // 2 sources

            v5 = v2.toString();
            return v5;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static String j(Object[] objectArray) {
        String string;
        int n;
        String string2;
        String string3;
        long l;
        int n2;
        Script script;
        block9: {
            String string4;
            block10: {
                String string5;
                CallSite callSite;
                long l2;
                block7: {
                    String string6;
                    block8: {
                        script = (Script)objectArray[0];
                        string6 = (String)objectArray[1];
                        l2 = (Long)objectArray[2];
                        string4 = (String)objectArray[3];
                        n2 = (Integer)objectArray[4];
                        l = (l2 = i ^ l2) ^ 0x4372538ABE6DL;
                        string3 = c;
                        callSite = ZkmStringPool.a("r", (long)1505452498014379748L, (long)l2);
                        string2 = d;
                        n = e;
                        
                        string5 = string6;
                        if (callSite != null) break block7;
                        if (string5 != null) break block8;
                    
                        string5 = "";
                        break block7;
                    }
                    string5 = string6;
                }
                
                c = string5;
                string = string4;
                if (callSite != null) break block9;
                if (string != null) break block10;
            
                string = "";
                break block9;
            }
            string = string4;
        }
        d = string;
        e = n2;
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = script;
            String string7 = PlayerComponent2.i(objectArray2);
            return string7;
        }
        finally {
            c = string3;
            d = string2;
            e = n;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void w(Object[] objectArray) {
        String string;
        long l;
        Error error;
        block7: {
            block8: {
                error = (Error)objectArray[0];
                long l2 = (Long)objectArray[1];
                long l3 = l2 = i ^ l2;
                long l4 = l3 ^ 0x1100CA98AF17L;
                l = l3 ^ 0x3B2018F39CD0L;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                String string2 = PlayerComponent2.k(objectArray2);
                CallSite callSite = ZkmStringPool.a("r", (long)3011315449185051594L, (long)l2);
                
                string = string2;
                if (callSite != null) break block7;
            
                {
                    if (string == null) break block8;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = new Object[]{error.character, Character.valueOf(error.ch), error.message, string2};
                objectArray3[2] = "%d '%c': %s (from %s)";
                objectArray3[1] = "Starscript";
                objectArray3[0] = l;
                ChatImpl.i(objectArray3);
                return;
            }
            string = "Starscript";
        }
        Object[] objectArray4 = new Object[]{error.character, Character.valueOf(error.ch), error.message};
        String string3 = "%d '%c': %s";
        String string4 = string;
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = objectArray4;
        objectArray5[2] = string3;
        objectArray5[1] = string4;
        objectArray5[0] = l;
        ChatImpl.i(objectArray5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void x(Object[] objectArray) {
        String string;
        long l;
        StarscriptError starscriptError;
        block7: {
            block8: {
                starscriptError = (StarscriptError)objectArray[0];
                long l2 = (Long)objectArray[1];
                long l3 = l2 = i ^ l2;
                long l4 = l3 ^ 0x3DA32C0FC3C4L;
                l = l3 ^ 0x1783FE64F003L;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                String string2 = PlayerComponent2.k(objectArray2);
                CallSite callSite = ZkmStringPool.a("r", (long)4979147003327237913L, (long)l2);
                
                string = string2;
                if (callSite != null) break block7;
            
                {
                    if (string == null) break block8;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = new Object[]{starscriptError.getMessage(), string2};
                objectArray3[2] = "%s (from %s)";
                objectArray3[1] = "Starscript";
                objectArray3[0] = l;
                ChatImpl.i(objectArray3);
                return;
            }
            string = "Starscript";
        }
        Object[] objectArray4 = new Object[]{starscriptError.getMessage()};
        String string3 = "%s";
        String string4 = string;
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = objectArray4;
        objectArray5[2] = string3;
        objectArray5[1] = string4;
        objectArray5[0] = l;
        ChatImpl.i(objectArray5);
    }

    private static String k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = i ^ l;
        StackTraceElement[] stackTraceElementArray = Thread.currentThread().getStackTrace();
        CallSite callSite = ZkmStringPool.a("r", (long)-1629146529324145820L, (long)l);
        for (int i = 1; i < stackTraceElementArray.length; ++i) {
            boolean bl;
            String string = stackTraceElementArray[i].getClassName();
            
            if (string.startsWith("org.meteordev.starscript")) {
                continue;
            }
        
            
            bl = string.equals(PlayerComponent2.class.getName());
        
            if (bl) continue;
            return string.substring(string.lastIndexOf(46) + 1);
        }
        return null;
    }

    private static Identifier a(Object[] objectArray) {
        Starscript starscript = (Starscript)objectArray[0];
        String string = (String)objectArray[1];
        try {
            return Identifier.parse((String)starscript.popString(string));
        }
        catch (IdentifierException identifierException) {
            starscript.error(identifierException.getMessage(), new Object[0]);
            return null;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Item a(Object[] objectArray) {
        Object object;
        Identifier identifier;
        block5: {
            Starscript starscript = (Starscript)objectArray[0];
            long l = (Long)objectArray[1];
            String string = (String)objectArray[2];
            l = i ^ l;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = string;
            objectArray2[0] = starscript;
            identifier = PlayerComponent2.a(objectArray2);
            CallSite callSite = ZkmStringPool.a("r", (long)-6636236975643055641L, (long)l);
            
            object = identifier;
            if (callSite != null) return (Item)object;
        
            if (object != null) break block5;
            return Items.AIR;
        }
        object = BuiltInRegistries.ITEM.getValue(identifier);
        return (Item)object;
    }

    private static double b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        return (double)Math.round(d * 10.0) / 10.0;
    }

    private static double c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        return (double)Math.round(d * 100.0) / 100.0;
    }

    private static double d(Object[] objectArray) {
        double d = (Double)objectArray[0];
        return (double)Math.round(d * 1000.0) / 1000.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value a(Object[] var0) {
        block23: {
            block22: {
                var1_1 = (Boolean)var0[0];
                var2_2 = (Long)var0[1];
                var2_2 = PlayerComponent2.i ^ var2_2;
                var4_3 = ZkmStringPool.a("r", (long)-5026461757610479554L, (long)var2_2);
                
                if (var1_1) {
                }
                ** GOTO lbl-1000
            
                {
                    var5_4 = PlayerComponent2.l.gameRenderer == null ? 0.0f : PlayerComponent2.l.gameRenderer.mainCamera().yRot();
                }
                
                break block22;
            
lbl-1000:
                // 1 sources

                {
                    var5_4 = PlayerComponent2.l.player == null ? 0.0f : PlayerComponent2.l.player.getYRot();
                }
            }
            var5_4 %= 360.0f;
            
            if (!(var5_4 < 0.0f)) break block23;
        
            var5_4 += 360.0f;
        }
        
        cfr_temp_0 = var5_4 - 180.0f;
        v7 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
    
        if (v7 > 0) {
            var5_4 -= 360.0f;
        }
        v9 = new Object[1];
        v9[0] = (double)var5_4;
        return Value.number(PlayerComponent2.b(v9));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value b(Object[] var0) {
        block23: {
            block22: {
                var1_1 = (Boolean)var0[0];
                var2_2 = (Long)var0[1];
                var2_2 = PlayerComponent2.i ^ var2_2;
                var4_3 = ZkmStringPool.a("r", (long)2310164810492815887L, (long)var2_2);
                
                if (var1_1) {
                }
                ** GOTO lbl-1000
            
                {
                    var5_4 = PlayerComponent2.l.gameRenderer == null ? 0.0f : PlayerComponent2.l.gameRenderer.mainCamera().xRot();
                }
                
                break block22;
            
lbl-1000:
                // 1 sources

                {
                    var5_4 = PlayerComponent2.l.player == null ? 0.0f : PlayerComponent2.l.player.getXRot();
                }
            }
            var5_4 %= 360.0f;
            
            if (!(var5_4 < 0.0f)) break block23;
        
            var5_4 += 360.0f;
        }
        
        cfr_temp_0 = var5_4 - 180.0f;
        v7 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
    
        if (v7 > 0) {
            var5_4 -= 360.0f;
        }
        v9 = new Object[1];
        v9[0] = (double)var5_4;
        return Value.number(PlayerComponent2.b(v9));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value c(Object[] objectArray) {
        double d;
        double d2;
        long l;
        long l2;
        block20: {
            LocalPlayer localPlayer;
            block18: {
                block19: {
                    CallSite callSite;
                    block15: {
                        GameRenderer gameRenderer;
                        block16: {
                            block17: {
                                l2 = (Long)objectArray[0];
                                boolean bl = (Boolean)objectArray[1];
                                l = (l2 = i ^ l2) ^ 0x6F5C43BEDA69L;
                                callSite = ZkmStringPool.a("r", (long)-2268109390517900666L, (long)l2);
                                
                                if (!bl) break block15;
                            
                                {
                                    gameRenderer = PlayerComponent2.l.gameRenderer;
                                    if (callSite != null) break block16;
                                    if (gameRenderer != null) break block17;
                                }
                                d2 = 0.0;
                                break block20;
                            }
                            gameRenderer = PlayerComponent2.l.gameRenderer;
                        }
                        d2 = gameRenderer.mainCamera().position().x;
                        break block20;
                    }
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block18;
                
                    {
                        if (localPlayer != null) break block19;
                    }
                    d2 = 0.0;
                    break block20;
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d2 = localPlayer.getX();
        }
        double d3 = d2;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        d = PlayerComponent2.a(objectArray2) ? d3 * 8.0 : d3 / 8.0;
    
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = d;
        return Value.number(PlayerComponent2.c(objectArray3));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value d(Object[] objectArray) {
        double d;
        double d2;
        long l;
        long l2;
        block20: {
            LocalPlayer localPlayer;
            block18: {
                block19: {
                    CallSite callSite;
                    block15: {
                        GameRenderer gameRenderer;
                        block16: {
                            block17: {
                                l2 = (Long)objectArray[0];
                                boolean bl = (Boolean)objectArray[1];
                                l = (l2 = i ^ l2) ^ 0x7883C7C3709FL;
                                callSite = ZkmStringPool.a("r", (long)5363815027282165872L, (long)l2);
                                
                                if (!bl) break block15;
                            
                                {
                                    gameRenderer = PlayerComponent2.l.gameRenderer;
                                    if (callSite != null) break block16;
                                    if (gameRenderer != null) break block17;
                                }
                                d2 = 0.0;
                                break block20;
                            }
                            gameRenderer = PlayerComponent2.l.gameRenderer;
                        }
                        d2 = gameRenderer.mainCamera().position().z;
                        break block20;
                    }
                    
                    localPlayer = PlayerComponent2.l.player;
                    if (callSite != null) break block18;
                
                    {
                        if (localPlayer != null) break block19;
                    }
                    d2 = 0.0;
                    break block20;
                }
                localPlayer = PlayerComponent2.l.player;
            }
            d2 = localPlayer.getZ();
        }
        double d3 = d2;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        d = PlayerComponent2.a(objectArray2) ? d3 * 8.0 : d3 / 8.0;
    
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = d;
        return Value.number(PlayerComponent2.c(objectArray3));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value e(Object[] objectArray) {
        boolean bl;
        long l;
        long l2;
        boolean bl2;
        block12: {
            LocalPlayer localPlayer;
            bl2 = (Boolean)objectArray[0];
            l2 = (Long)objectArray[1];
            l = (l2 = i ^ l2) ^ 0x8819642C515L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1573008425617926L, (long)l2);
            
            localPlayer = PlayerComponent2.l.player;
        
            {
                if (localPlayer != null) break block12;
                return Value.string("");
            }
        }
        double d = PlayerComponent2.l.player.getX();
        double d2 = PlayerComponent2.l.player.getY();
        double d3 = PlayerComponent2.l.player.getZ();
        
        bl = bl2;
    
        {
            if (!bl) return Value.string(String.format("X: %.0f Y: %.0f Z: %.0f", d, d2, d3));
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        if (PlayerComponent2.a(objectArray2)) {
            d *= 8.0;
            d3 *= 8.0;
            return Value.string(String.format("X: %.0f Y: %.0f Z: %.0f", d, d2, d3));
        } else {
            d /= 8.0;
            d3 /= 8.0;
        }
        return Value.string(String.format("X: %.0f Y: %.0f Z: %.0f", d, d2, d3));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value f(Object[] objectArray) {
        boolean bl;
        long l;
        boolean bl2;
        long l2;
        block12: {
            GameRenderer gameRenderer;
            l2 = (Long)objectArray[0];
            bl2 = (Boolean)objectArray[1];
            l = (l2 = i ^ l2) ^ 0x95C929959CEL;
            CallSite callSite = ZkmStringPool.a("r", (long)7143105410521917729L, (long)l2);
            
            gameRenderer = PlayerComponent2.l.gameRenderer;
        
            {
                if (gameRenderer != null) break block12;
                return Value.string("");
            }
        }
        Vec3 vec3 = PlayerComponent2.l.gameRenderer.mainCamera().position();
        double d = vec3.x;
        double d2 = vec3.y;
        double d3 = vec3.z;
        
        bl = bl2;
    
        {
            if (!bl) return Value.string(String.format("X: %.0f Y: %.0f Z: %.0f", d, d2, d3));
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        if (PlayerComponent2.a(objectArray2)) {
            d *= 8.0;
            d3 *= 8.0;
            return Value.string(String.format("X: %.0f Y: %.0f Z: %.0f", d, d2, d3));
        } else {
            d /= 8.0;
            d3 /= 8.0;
        }
        return Value.string(String.format("X: %.0f Y: %.0f Z: %.0f", d, d2, d3));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String l(Object[] var0) {
        var1_1 = (Long)var0[0];
        var3_2 = (String)var0[1];
        var1_1 = PlayerComponent2.i ^ var1_1;
        var5_3 = new StringBuilder();
        var6_4 = true;
        var4_5 = ZkmStringPool.a("r", (long)-817667827776880985L, (long)var1_1);
        var7_6 = 0;
        while (true) {
            block15: {
                if (var7_6 >= var3_2.length()) {
                    return var5_3.toString();
                }
                var8_7 = var3_2.charAt(var7_6);
                
                v0 = var8_7;
            
                {
                    if (v0 != '_') ** GOTO lbl-1000
                }
                var5_3.append(' ');
                var6_4 = true;
                
                break block15;
            
lbl-1000:
                // 1 sources

                {
                    var5_3.append(var6_4 != false ? Character.toUpperCase(var8_7) : var8_7);
                }
                var6_4 = false;
            }
            ++var7_6;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Value g(Object[] objectArray) {
        String string;
        Object object;
        ValueMap valueMap;
        int n;
        int n2;
        CallSite callSite;
        ItemStack itemStack;
        long l;
        block28: {
            block27: {
                CallSite callSite2;
                block26: {
                    int n3;
                    block25: {
                        ItemStack itemStack2;
                        block23: {
                            block24: {
                                block22: {
                                    l = (Long)objectArray[0];
                                    itemStack = (ItemStack)objectArray[1];
                                    l = i ^ l;
                                    callSite2 = ZkmStringPool.a("r", (long)7177469305790425499L, (long)l);
                                    
                                    itemStack2 = itemStack;
                                    if (callSite2 != null) break block22;
                                    if (itemStack2 == null) return Value.map(new ValueMap().set("_toString", Value.string("")).set("name", Value.string("")).set("id", Value.string("minecraft:air")).set("count", Value.number(0.0)).set("durability", Value.number(0.0)).set("max_durability", Value.number(0.0)).set("is_damaged", Value.bool(false)).set("is_food", Value.bool(false)).set("is_enchanted", Value.bool(false)));
                                
                                    itemStack2 = itemStack;
                                }
                                
                                if (callSite2 != null) break block23;
                            
                                {
                                    if (!itemStack2.isEmpty()) break block24;
                                    return Value.map(new ValueMap().set("_toString", Value.string("")).set("name", Value.string("")).set("id", Value.string("minecraft:air")).set("count", Value.number(0.0)).set("durability", Value.number(0.0)).set("max_durability", Value.number(0.0)).set("is_damaged", Value.bool(false)).set("is_food", Value.bool(false)).set("is_enchanted", Value.bool(false)));
                                }
                            }
                            itemStack2 = itemStack;
                        }
                        callSite = ZkmStringPool.a("\u00fd", (Object)itemStack2.getHoverName(), (long)6994251080103912487L, (long)l);
                        
                        n3 = itemStack.isDamageableItem();
                        if (callSite2 != null) break block25;
                    
                        {
                            n3 = n3 != 0 ? itemStack.getMaxDamage() - itemStack.getDamageValue() : 0;
                        }
                    }
                    n2 = n3;
                    
                    n = itemStack.isDamageableItem();
                    if (callSite2 != null) break block26;
                
                    {
                        if (n == false) break block27;
                    }
                    n = itemStack.getDamageValue();
                }
                
                if (callSite2 != null) break block28;
                if (n <= 0) break block27;
            
                n = 1;
                break block28;
            }
            n = false;
        }
        boolean bl = n;
        boolean bl2 = itemStack.has(DataComponents.FOOD);
        boolean bl3 = itemStack.isEnchanted();
        
        valueMap = new ValueMap();
        if (itemStack.getCount() <= 1) {
            object = callSite;
            return Value.map(valueMap.set("_toString", Value.string((String)object)).set("name", Value.string((String)((Object)callSite))).set("id", Value.string(BuiltInRegistries.ITEM.getKey((Object)itemStack.getItem()).toString())).set("count", Value.number(itemStack.getCount())).set("durability", Value.number(n2)).set("max_durability", Value.number(itemStack.getMaxDamage())).set("is_damaged", Value.bool(bl)).set("is_food", Value.bool(bl2)).set("is_enchanted", Value.bool(bl3)));
        }
    
        object = String.format("%s %dx", callSite, itemStack.getCount());
        return Value.map(valueMap.set(string, Value.string((String)object)).set("name", Value.string((String)((Object)callSite))).set("id", Value.string(BuiltInRegistries.ITEM.getKey((Object)itemStack.getItem()).toString())).set("count", Value.number(itemStack.getCount())).set("durability", Value.number(n2)).set("max_durability", Value.number(itemStack.getMaxDamage())).set("is_damaged", Value.bool(bl)).set("is_food", Value.bool(bl2)).set("is_enchanted", Value.bool(bl3)));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Value h(Object[] objectArray) {
        Value value;
        block5: {
            long l = (Long)objectArray[0];
            BlockPos blockPos = (BlockPos)objectArray[1];
            BlockState blockState = (BlockState)objectArray[2];
            l = i ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-6552907082050851057L, (long)l);
            
            value = Value.map(new ValueMap().set("_toString", Value.string((String)((Object)ZkmStringPool.a("\u00fd", (Object)blockState.getBlock().getName(), (long)-6859808739168375938L, (long)l)))).set("id", Value.string(BuiltInRegistries.BLOCK.getKey((Object)blockState.getBlock()).toString())).set("pos", Value.map(new ValueMap().set("_toString", Value.string(String.format("X: %d Y: %d Z: %d", blockPos.getX(), blockPos.getY(), blockPos.getZ()))).set("x", Value.number(blockPos.getX())).set("y", Value.number(blockPos.getY())).set("z", Value.number(blockPos.getZ())))));
            if (callSite == null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-6477655938382998354L, (long)l) == false ? 1 : 0) != 0, (long)-6342576310281263749L, (long)l);
            }
        }
        return value;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Value i(Object[] objectArray) {
        Object object;
        String string;
        ValueMap valueMap;
        double d;
        Entity entity;
        block44: {
            block43: {
                CallSite callSite;
                long l;
                block42: {
                    double d2;
                    String string2;
                    ValueMap valueMap2;
                    CallSite callSite2;
                    boolean bl;
                    long l2;
                    block48: {
                        block41: {
                            Entity entity2;
                            LivingEntity livingEntity;
                            block40: {
                                double d3;
                                String string3;
                                ValueMap valueMap3;
                                block47: {
                                    block39: {
                                        Entity entity3;
                                        block38: {
                                            double d4;
                                            String string4;
                                            ValueMap valueMap4;
                                            block46: {
                                                block37: {
                                                    Entity entity4;
                                                    block36: {
                                                        double d5;
                                                        block45: {
                                                            LocalPlayer localPlayer;
                                                            block34: {
                                                                block35: {
                                                                    Entity entity5;
                                                                    block32: {
                                                                        block33: {
                                                                            entity = (Entity)objectArray[0];
                                                                            l = (Long)objectArray[1];
                                                                            l2 = (l = i ^ l) ^ 0x67B7CAB9364EL;
                                                                            callSite = ZkmStringPool.a("r", (long)3520690204657728220L, (long)l);
                                                                            
                                                                            entity5 = entity;
                                                                            if (callSite != null) break block32;
                                                                        
                                                                            {
                                                                                if (entity5 != null) break block33;
                                                                                return Value.null_();
                                                                            }
                                                                        }
                                                                        entity5 = entity;
                                                                    }
                                                                    bl = entity5 instanceof Player;
                                                                    callSite2 = ZkmStringPool.a("\u00fd", (Object)entity.getName(), (long)3627628698955822944L, (long)l);
                                                                    
                                                                    localPlayer = PlayerComponent2.l.player;
                                                                    if (callSite != null) break block34;
                                                                
                                                                    {
                                                                        if (localPlayer != null) break block35;
                                                                    }
                                                                    d5 = 0.0;
                                                                    break block45;
                                                                }
                                                                localPlayer = PlayerComponent2.l.player;
                                                            }
                                                            d5 = localPlayer.distanceTo(entity);
                                                        }
                                                        d = d5;
                                                        
                                                        valueMap4 = new ValueMap().set("_toString", Value.string((String)((Object)callSite2))).set("name", Value.string((String)((Object)callSite2))).set("id", Value.string(BuiltInRegistries.ENTITY_TYPE.getKey((Object)entity.getType()).toString())).set("type", Value.string(entity.getType().toString()));
                                                        string4 = "health";
                                                        entity4 = entity;
                                                        if (callSite != null) break block36;
                                                    
                                                        {
                                                            if (!(entity4 instanceof LivingEntity)) break block37;
                                                        }
                                                        entity4 = entity;
                                                    }
                                                    livingEntity = (LivingEntity)entity4;
                                                    Object[] objectArray2 = new Object[1];
                                                    objectArray2[0] = (double)livingEntity.getHealth();
                                                    d4 = PlayerComponent2.b(objectArray2);
                                                    break block46;
                                                }
                                                d4 = 0.0;
                                            }
                                            
                                            valueMap3 = valueMap4.set(string4, Value.number(d4));
                                            string3 = "max_health";
                                            entity3 = entity;
                                            if (callSite != null) break block38;
                                        
                                            {
                                                if (!(entity3 instanceof LivingEntity)) break block39;
                                            }
                                            entity3 = entity;
                                        }
                                        livingEntity = (LivingEntity)entity3;
                                        Object[] objectArray3 = new Object[1];
                                        objectArray3[0] = (double)livingEntity.getMaxHealth();
                                        d3 = PlayerComponent2.b(objectArray3);
                                        break block47;
                                    }
                                    d3 = 0.0;
                                }
                                
                                valueMap2 = valueMap3.set(string3, Value.number(d3));
                                string2 = "absorption";
                                entity2 = entity;
                                if (callSite != null) break block40;
                            
                                {
                                    if (!(entity2 instanceof LivingEntity)) break block41;
                                }
                                entity2 = entity;
                            }
                            livingEntity = (LivingEntity)entity2;
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = (double)livingEntity.getAbsorptionAmount();
                            d2 = PlayerComponent2.b(objectArray4);
                            break block48;
                        }
                        d2 = 0.0;
                    }
                    
                    valueMap = valueMap2.set(string2, Value.number(d2)).set("is_player", Value.bool(bl));
                    string = "is_friend";
                    object = bl;
                    if (callSite != null) break block42;
                
                    {
                        if (!object) break block43;
                    }
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l2;
                    objectArray5[0] = callSite2;
                    object = ZkmStringPool.a("r", (Object)objectArray5, (long)3827250312666467733L, (long)l);
                }
                
                if (callSite != null) break block44;
                if (!object) break block43;
            
                object = true;
                break block44;
            }
            object = false;
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = d;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = entity.getX();
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = entity.getY();
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = entity.getZ();
        return Value.map(valueMap.set(string, Value.bool(object)).set("distance", Value.number(PlayerComponent2.c(objectArray6))).set("pos", Value.map(new ValueMap().set("_toString", Value.string(String.format("X: %.0f Y: %.0f Z: %.0f", entity.getX(), entity.getY(), entity.getZ()))).set("x", Value.number(PlayerComponent2.c(objectArray7))).set("y", Value.number(PlayerComponent2.c(objectArray8))).set("z", Value.number(PlayerComponent2.c(objectArray9))))));
    }

    public static Value j(Object[] objectArray) {
        NorthSouthMode northSouthMode = (NorthSouthMode)((Object)objectArray[0]);
        ((Long)objectArray[1]).longValue();
        return Value.map(new ValueMap().set("_toString", Value.string(northSouthMode.name + " " + northSouthMode.axis)).set("name", Value.string(northSouthMode.name)).set("axis", Value.string(northSouthMode.axis)));
    }

    public static Value k(Object[] objectArray) {
        MobEffectInstance mobEffectInstance = (MobEffectInstance)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return Value.map(new ValueMap().set("duration", Value.number(mobEffectInstance.getDuration())).set("level", Value.number(mobEffectInstance.getAmplifier() + 1)));
    }

    static {
        i = 103003874422713L;
        long l = i ^ 0x622B503659BEL;
        m = new HashMap(13);
        ZkmStringPool.a("r", null, (long)3502058730186346232L, (long)l);
        a = new Starscript();
        b = new BlockPos.MutableBlockPos();
        c = "";
        d = "";
        e = 0;
        f = new ValueMap();
        g = new Random();
    }

    public static void b(int[] nArray) {
        h = nArray;
    }

    public static int[] b() {
        return h;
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

