/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CreativeControlMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.StandingFlyingMode;
import dev.boze.client.enums.TimerMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.components.ClientComponent115;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent66;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.ElytraMace;
import dev.boze.client.systems.modules.combat.Surround;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.NoFloorHelper;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.WalkingToHelper;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ElytraFly
extends Module {
    public static final ElytraFly x;
    public final ModeOption y;
    public final ToggleOption z;
    public final ValueSetting2 A;
    public final ToggleOption B;
    public final SliderOption C;
    public final ToggleOption D;
    public final SliderOption E;
    public final SliderOption F;
    public final SliderOption G;
    public final SliderOption H;
    public final SliderOption I;
    public final SliderOption J;
    public final SliderOption K;
    public final SliderOption L;
    public final ModeOption M;
    public final ToggleOption N;
    public final SliderOption O;
    public final ToggleOption P;
    public final ToggleOption Q;
    public final ValueSetting2 R;
    public final ToggleOption S;
    public final ValueSetting2 T;
    public final ValueSetting2 U;
    public final RangeSliderOption V;
    public final ModeOption W;
    public final ValueSetting9 X;
    public final ModeOption Y;
    public final ValueSetting2 Z;
    public final ToggleOption aa;
    public final RangeSliderOption ab;
    public final RangeSliderOption ac;
    public final ToggleOption ad;
    public final RangeSliderOption ae;
    public final SliderOption af;
    public final RangeSliderOption ag;
    public final ToggleOption ah;
    public final ValueSetting2 ai;
    public final SliderOption aj;
    public final SliderOption ak;
    public final SliderOption al;
    public final ValueSetting2 am;
    public final SliderOption an;
    public final ToggleOption ao;
    public final ToggleOption ap;
    public final ToggleOption aq;
    public final ToggleOption ar;
    public final ToggleOption as;
    public final ToggleOption at;
    public final ToggleOption au;
    public final ToggleOption av;
    public final ValueSetting2 aw;
    public static boolean ax;
    public final LongState16 ay;
    public final LongState16 az;
    private boolean aA;
    private boolean aB;
    private final ClientComponent115 aC;
    private static final long bb;
    private static final Map fb;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(String string) {
        block5: {
            long l = bb ^ 0x3DE6E646501DL;
            
            if (!ax) return;
        
            if (ElytraFly.l.player != null) break block5;
            return;
        }
        System.out.println("[ElytraFly @" + ElytraFly.l.player.tickCount + "] " + string);
    }

    public ElytraFly() {
        long l;
        long l2 = l = bb ^ 0x254A186CD782L;
        long l3 = l2 ^ 0x3D74CD50C759L;
        long l4 = l2 ^ 0x1164546260F9L;
        long l5 = l2 ^ 0x1DCE0005C6F4L;
        int n = (int)(l5 >>> 48);
        int n2 = (int)(l5 << 16 >>> 48);
        int n3 = (int)(l5 << 32 >>> 32);
        long l6 = l2 ^ 0x169386D69C4FL;
        long l7 = l2 ^ 0x60A19FDB70BAL;
        long l8 = l2 ^ 0x4B93472571B7L;
        int n4 = (int)(l8 >>> 32);
        int n5 = (int)(l8 << 32 >>> 48);
        int n6 = (int)(l8 << 48 >>> 48);
        super("ElytraFly", "Elytra Fly\nGhost only drives the mouse and keyboard\nIt does not hide you from staff: visibly AFK orbiting can still get you banned\nDoesn't flag anticheats directly, but looks very suspicious\nUse at your own risk\n", HudGraphMode.Movement, l7);
        this.y = new ModeOption("Mode", CreativeControlMode.Control, "Mode for Elytra flight\n - Creative: Regular creative flight, but with Elytra\n - Control: Like creative, but simulates vanilla deceleration going up\n - ControlStrict: Like Control, but with acceleration and no stopping\n - ControlRocket: Like Control, but uses firework rockets\n - GrimRocket: Rides Grim's firework uncertainty window, needs rockets\n - Packet: Spams packets to fly around, usually only works horizontally\n - Recast: Recast (bounce) Elytra flight\n - Ghost: ControlRocket through ghost rotations and vanilla key presses only\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x7C8CDCBD43E6L;
                    long l2 = l ^ 0x147016DCC313L;
                    CallSite callSite = ZkmStringPool.a("r", (long)2559166985323187773L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)2537022312306390580L, (long)l);
                    if (callSite != false) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ToggleOption("AvoidUnloaded", false, "Avoid unloaded chunks\nThis will stop you from flying into unloaded chunks\n", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block7: {
                l = bb ^ 0x4D99E12B8962L;
                long l2 = l ^ 0x52F56E24C20BL;
                CallSite callSite2 = ZkmStringPool.a("r", (long)-1505651766739220868L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1478105568029393609L, (long)l);
                creativeControlMode = CreativeControlMode.Packet;
                if (callSite2 == false) break block7;
            
                {
                    if (callSite == creativeControlMode) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1478105568029393609L, (long)l);
                creativeControlMode = CreativeControlMode.Ghost;
            }
            
            if (callSite == creativeControlMode) return false;
            return true;
        
        });
        this.A = new ValueSetting2(n4, (short)n5, "TicksAhead", 1, (char)n6, 1, 20, 1, "How many ticks ahead to check for unloaded chunks", this.z);
        this.B = new ToggleOption("AvoidCollisions", false, "Stop when you're about to collide with a block", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block19: {
                CallSite callSite2;
                long l2;
                block18: {
                    block17: {
                        l = bb ^ 0x500A7431BA14L;
                        l2 = l ^ 0x4F66FB3EF17DL;
                        callSite2 = ZkmStringPool.a("r", (long)-2851688815384595190L, (long)l);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2879300709108511167L, (long)l);
                        creativeControlMode = CreativeControlMode.ControlRocket;
                        if (callSite2 == false) break block17;
                    
                        {
                            if (callSite == creativeControlMode) return false;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2879300709108511167L, (long)l);
                        creativeControlMode = CreativeControlMode.Packet;
                    }
                    
                    if (callSite2 == false) break block18;
                
                    {
                        if (callSite == creativeControlMode) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2879300709108511167L, (long)l);
                    creativeControlMode = CreativeControlMode.Recast;
                }
                
                if (callSite2 == false) break block19;
            
                {
                    if (callSite == creativeControlMode) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2879300709108511167L, (long)l);
                creativeControlMode = CreativeControlMode.Ghost;
            }
            
            if (callSite == creativeControlMode) return false;
            return true;
        
        });
        this.C = new SliderOption("Ticks", 1.5, 0.1, 15.0, 0.1, "Ticks to predict for collision evasion", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block13: {
                CallSite callSite2;
                long l2;
                block12: {
                    l = bb ^ 0x512C27499447L;
                    l2 = l ^ 0x4E40A846DF2EL;
                    callSite2 = ZkmStringPool.a("r", (long)-702626379527365799L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-695337316893941742L, (long)l);
                    creativeControlMode = CreativeControlMode.ControlRocket;
                    if (callSite2 == false) break block12;
                
                    {
                        if (callSite == creativeControlMode) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-695337316893941742L, (long)l);
                    creativeControlMode = CreativeControlMode.Recast;
                }
                
                if (callSite2 == false) break block13;
            
                {
                    if (callSite == creativeControlMode) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-695337316893941742L, (long)l);
                creativeControlMode = CreativeControlMode.Ghost;
            }
            
            if (callSite == creativeControlMode) return false;
            return true;
        
        }, this.B, l4);
        this.D = new ToggleOption("AutoTakeoff", true, "Automatically takeoff", () -> {
            boolean bl;
            long l = bb ^ 0x3C43942CC3F7L;
            long l2 = l ^ 0x232F1B23889EL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6779668912895952990L, (long)l) != CreativeControlMode.ControlStrict;
        
            return bl;
        });
        this.E = new SliderOption("Speed", 1.8, 0.1, 10.0, 0.1, "Speed", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block25: {
                CallSite callSite2;
                long l2;
                block24: {
                    block23: {
                        block22: {
                            l = bb ^ 0x2F3ED81F5068L;
                            l2 = l ^ 0x305257101B01L;
                            callSite2 = ZkmStringPool.a("r", (long)3462616525800381875L, (long)l);
                            
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l2;
                            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3636327352622933053L, (long)l);
                            creativeControlMode = CreativeControlMode.ControlStrict;
                            if (callSite2 != false) break block22;
                        
                            {
                                if (callSite == creativeControlMode) return false;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l2;
                            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3636327352622933053L, (long)l);
                            creativeControlMode = CreativeControlMode.ControlRocket;
                        }
                        
                        if (callSite2 != false) break block23;
                    
                        {
                            if (callSite == creativeControlMode) return false;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3636327352622933053L, (long)l);
                        creativeControlMode = CreativeControlMode.GrimRocket;
                    }
                    
                    if (callSite2 != false) break block24;
                
                    {
                        if (callSite == creativeControlMode) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3636327352622933053L, (long)l);
                    creativeControlMode = CreativeControlMode.Recast;
                }
                
                if (callSite2 != false) break block25;
            
                {
                    if (callSite == creativeControlMode) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3636327352622933053L, (long)l);
                creativeControlMode = CreativeControlMode.Ghost;
            }
            
            if (callSite == creativeControlMode) return false;
            return true;
        
        });
        this.F = new SliderOption("UpSpeed", 1.0, 0.1, 10.0, 0.1, "Upwards Speed\nOnly applies when moving horizontally\nIf no horizontal movement, goes straight up\n", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block31: {
                CallSite callSite2;
                long l2;
                block30: {
                    block29: {
                        block28: {
                            block27: {
                                l = bb ^ 0x6A8F40A1DAB2L;
                                l2 = l ^ 0x75E3CFAE91DBL;
                                callSite2 = ZkmStringPool.a("r", (long)-4983256266592479383L, (long)l);
                                
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l2;
                                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5139572788358615321L, (long)l);
                                creativeControlMode = CreativeControlMode.Packet;
                                if (callSite2 != false) break block27;
                            
                                {
                                    if (callSite == creativeControlMode) return false;
                                }
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l2;
                                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5139572788358615321L, (long)l);
                                creativeControlMode = CreativeControlMode.ControlStrict;
                            }
                            
                            if (callSite2 != false) break block28;
                        
                            {
                                if (callSite == creativeControlMode) return false;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l2;
                            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5139572788358615321L, (long)l);
                            creativeControlMode = CreativeControlMode.Recast;
                        }
                        
                        if (callSite2 != false) break block29;
                    
                        {
                            if (callSite == creativeControlMode) return false;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5139572788358615321L, (long)l);
                        creativeControlMode = CreativeControlMode.Ghost;
                    }
                    
                    if (callSite2 != false) break block30;
                
                    {
                        if (callSite == creativeControlMode) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5139572788358615321L, (long)l);
                    creativeControlMode = CreativeControlMode.ControlRocket;
                }
                
                if (callSite2 != false) break block31;
            
                {
                    if (callSite == creativeControlMode) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5139572788358615321L, (long)l);
                creativeControlMode = CreativeControlMode.GrimRocket;
            }
            
            if (callSite == creativeControlMode) return false;
            return true;
        
        });
        this.G = new SliderOption("DownSpeed", 1.0, 0.1, 10.0, 0.1, "Downwards Speed\nOnly applies when moving horizontally\nIf no horizontal movement, goes straight down\n", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block31: {
                CallSite callSite2;
                long l2;
                block30: {
                    block29: {
                        block28: {
                            block27: {
                                l = bb ^ 0x1AA24C04934CL;
                                l2 = l ^ 0x5CEC30BD825L;
                                callSite2 = ZkmStringPool.a("r", (long)-925037828547453289L, (long)l);
                                
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l2;
                                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1057534564786002151L, (long)l);
                                creativeControlMode = CreativeControlMode.Packet;
                                if (callSite2 != false) break block27;
                            
                                {
                                    if (callSite == creativeControlMode) return false;
                                }
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l2;
                                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1057534564786002151L, (long)l);
                                creativeControlMode = CreativeControlMode.ControlStrict;
                            }
                            
                            if (callSite2 != false) break block28;
                        
                            {
                                if (callSite == creativeControlMode) return false;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l2;
                            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1057534564786002151L, (long)l);
                            creativeControlMode = CreativeControlMode.Recast;
                        }
                        
                        if (callSite2 != false) break block29;
                    
                        {
                            if (callSite == creativeControlMode) return false;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1057534564786002151L, (long)l);
                        creativeControlMode = CreativeControlMode.Ghost;
                    }
                    
                    if (callSite2 != false) break block30;
                
                    {
                        if (callSite == creativeControlMode) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1057534564786002151L, (long)l);
                    creativeControlMode = CreativeControlMode.ControlRocket;
                }
                
                if (callSite2 != false) break block31;
            
                {
                    if (callSite == creativeControlMode) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1057534564786002151L, (long)l);
                creativeControlMode = CreativeControlMode.GrimRocket;
            }
            
            if (callSite == creativeControlMode) return false;
            return true;
        
        });
        this.H = new SliderOption("ClimbPitch", 20.0, 1.0, 90.0, 1.0, "Pitch used while holding jump or sneak (manual climb/dive override)", () -> {
            boolean bl;
            long l = bb ^ 0xBEE3F85D983L;
            long l2 = l ^ 0x1482B08A92EAL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4927517817563320874L, (long)l) == CreativeControlMode.GrimRocket;
        
            return bl;
        });
        this.I = new SliderOption("UpAngle", 45.0, 0.0, 90.0, 1.0, "Upwards angle while moving horizontally and up", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block7: {
                l = bb ^ 0x1ABEE8A657C2L;
                long l2 = l ^ 0x5D267A91CABL;
                CallSite callSite2 = ZkmStringPool.a("r", (long)4010344290210519577L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3881225426581414807L, (long)l);
                creativeControlMode = CreativeControlMode.Ghost;
                if (callSite2 != false) break block7;
            
                {
                    if (callSite == creativeControlMode) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3881225426581414807L, (long)l);
                creativeControlMode = CreativeControlMode.ControlRocket;
            }
            
            if (callSite != creativeControlMode) return false;
            return true;
        
        });
        this.J = new SliderOption("DownAngle", 45.0, 0.0, 90.0, 1.0, "Downwards angle while moving horizontally and down", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block7: {
                l = bb ^ 0x35D6F9ACCE95L;
                long l2 = l ^ 0x2ABA76A385FCL;
                CallSite callSite2 = ZkmStringPool.a("r", (long)-5840969111113759922L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6013485698658338112L, (long)l);
                creativeControlMode = CreativeControlMode.Ghost;
                if (callSite2 != false) break block7;
            
                {
                    if (callSite == creativeControlMode) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6013485698658338112L, (long)l);
                creativeControlMode = CreativeControlMode.ControlRocket;
            }
            
            if (callSite != creativeControlMode) return false;
            return true;
        
        });
        this.K = new SliderOption("AccelSpeed", 0.5, 0.05, 1.0, 0.05, "Acceleration speed", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block13: {
                long l2;
                block14: {
                    l = bb ^ 0x3BAE1DB040C1L;
                    l2 = l ^ 0x24C292BF0BA8L;
                    CallSite callSite2 = ZkmStringPool.a("r", (long)2352211556270705946L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2512939214552659092L, (long)l);
                    creativeControlMode = CreativeControlMode.Control;
                    if (callSite2 != false) break block13;
                
                    {
                        if (callSite == creativeControlMode) break block14;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2512939214552659092L, (long)l) != CreativeControlMode.Packet) return false;
                    }
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2512939214552659092L, (long)l);
                creativeControlMode = CreativeControlMode.Recast;
            }
            
            if (callSite == creativeControlMode) return false;
            return true;
        
        });
        this.L = new SliderOption("SetbackDelay", 0.25, 0.0, 20.0, 0.05, "Delay in seconds after rubber-banding before resuming", () -> {
            boolean bl;
            long l = bb ^ 0x60DE66941092L;
            long l2 = l ^ 0x7FB2E99B5BFBL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8254143288608236743L, (long)l) == CreativeControlMode.Packet;
        
            return bl;
        });
        this.M = new ModeOption("Pose", StandingFlyingMode.Standing, "Your pose while flying\n - Standing: Stay standing, even when pressing jump\n - Flying: Use the elytra flying pose\n", () -> {
            boolean bl;
            long l = bb ^ 0x261885AC43C5L;
            long l2 = l ^ 0x39740AA308ACL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2439786960186996624L, (long)l) == CreativeControlMode.Packet;
        
            return bl;
        });
        this.N = new ToggleOption("AutoPilot", false, "AutoPilot for OnGround mode\nUses baritone to walk around obstructions\n", () -> {
            boolean bl;
            long l = bb ^ 0x9F9043C328CL;
            long l2 = l ^ 0x16958B3379E5L;
            CallSite callSite = ZkmStringPool.a("r", (long)5974457725425942359L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5805969715146983129L, (long)l) != CreativeControlMode.Packet) return false;
        
            {
                bl = BaritoneBlockHelper.a();
                if (callSite != false) return bl;
            }
            if (!bl) return false;
            return true;
        });
        this.O = new SliderOption("Acceleration", 0.0, 0.0, 0.1, 0.001, "Acceleration", () -> {
            boolean bl;
            long l = bb ^ 0x7A20A03B06DDL;
            long l2 = l ^ 0x654C2F344DB4L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7260789309874385544L, (long)l) == CreativeControlMode.ControlStrict;
        
            return bl;
        });
        this.P = new ToggleOption("MultiTask", false, "Allow rocket swaps while eating, drinking, or using another item", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block13: {
                CallSite callSite2;
                long l2;
                block12: {
                    l = bb ^ 0x15E714A282D7L;
                    l2 = l ^ 0xA8B9BADC9BEL;
                    callSite2 = ZkmStringPool.a("r", (long)-2111460642190307572L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2249004100276603262L, (long)l);
                    creativeControlMode = CreativeControlMode.ControlRocket;
                    if (callSite2 != false) break block12;
                
                    {
                        if (callSite == creativeControlMode) return true;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2249004100276603262L, (long)l);
                    creativeControlMode = CreativeControlMode.GrimRocket;
                }
                
                if (callSite2 != false) break block13;
            
                {
                    if (callSite == creativeControlMode) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2249004100276603262L, (long)l);
                creativeControlMode = CreativeControlMode.Ghost;
            }
            
            if (callSite != creativeControlMode) return false;
            return true;
        
        });
        this.Q = new ToggleOption("SwingRocket", false, "Automatically swing your hand if you're holding a rocket", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block25: {
                CallSite callSite2;
                long l2;
                block24: {
                    block23: {
                        block22: {
                            l = bb ^ 0x269F0F5B1BEFL;
                            l2 = l ^ 0x39F380545086L;
                            callSite2 = ZkmStringPool.a("r", (long)8761668090101585137L, (long)l);
                            
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l2;
                            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8787048267145031610L, (long)l);
                            creativeControlMode = CreativeControlMode.Packet;
                            if (callSite2 == false) break block22;
                        
                            {
                                if (callSite == creativeControlMode) return false;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l2;
                            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8787048267145031610L, (long)l);
                            creativeControlMode = CreativeControlMode.ControlRocket;
                        }
                        
                        if (callSite2 == false) break block23;
                    
                        {
                            if (callSite == creativeControlMode) return false;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8787048267145031610L, (long)l);
                        creativeControlMode = CreativeControlMode.GrimRocket;
                    }
                    
                    if (callSite2 == false) break block24;
                
                    {
                        if (callSite == creativeControlMode) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8787048267145031610L, (long)l);
                    creativeControlMode = CreativeControlMode.Recast;
                }
                
                if (callSite2 == false) break block25;
            
                {
                    if (callSite == creativeControlMode) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8787048267145031610L, (long)l);
                creativeControlMode = CreativeControlMode.Ghost;
            }
            
            if (callSite == creativeControlMode) return false;
            return true;
        
        });
        this.R = new ValueSetting2(n4, (short)n5, "SwingDelay", 10, (char)n6, 1, 50, 1, "Delay for swinging hand", this.Q);
        this.S = new ToggleOption("Infinite", false, "With no movement key held, climb to MaxHeight on rockets, then glide\na dive and pull-up cycle between MinHeight and MaxHeight without rockets\nKeys steer as usual; letting go returns to the cycle\n", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block7: {
                l = bb ^ 0xB8AA0AB80F0L;
                long l2 = l ^ 0x14E62FA4CB99L;
                CallSite callSite2 = ZkmStringPool.a("r", (long)-2263749486091285205L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2094472058710477659L, (long)l);
                creativeControlMode = CreativeControlMode.ControlRocket;
                if (callSite2 != false) break block7;
            
                {
                    if (callSite == creativeControlMode) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2094472058710477659L, (long)l);
                creativeControlMode = CreativeControlMode.Ghost;
            }
            
            if (callSite != creativeControlMode) return false;
            return true;
        
        });
        this.T = new ValueSetting2("MinHeight", 320, -64, 512, 1, "Height to pull up at; the overworld build limit by default, so nothing is in the way", this::b, this.S, l3);
        this.U = new ValueSetting2("MaxHeight", 360, -64, 512, 1, "Height to dive from, and where the climb ends", this::b, this.S, l3);
        this.V = new RangeSliderOption("PitchStep", new double[]{0.6, 1.0}, 0.1, (char)n, 2.0, 0.1, "Pitch change per tick in units of five degrees, wandering within this range\n", (char)n2, this::b, this.S, n3);
        this.W = new ModeOption("TryHold", TimerMode.Timer, "Try to hold still while not pressing movement keys\nThis may flag the anti-cheat if you hold still for too long\n - Off: Do not hold still\n - On: Hold still using movement keys\n - Timer: Hold still using negative timer\nTimer works on 2b2t\n", () -> {
            Object object;
            block8: {
                ElytraFly elytraFly;
                CallSite callSite;
                long l;
                block7: {
                    l = bb ^ 0x1A53668E02CCL;
                    long l2 = l ^ 0x53FE98149A5L;
                    callSite = ZkmStringPool.a("r", (long)6968351171907177938L, (long)l);
                    
                    elytraFly = this;
                    if (callSite == false) break block7;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        if (ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)6976886281828644505L, (long)l) != CreativeControlMode.ControlRocket) break block8;
                    }
                    elytraFly = this;
                }
                
                object = ZkmStringPool.a("\u00fd", (Object)elytraFly, (long)6984778185789719383L, (long)l);
                if (callSite == false) return (boolean)object;
                if (object != false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.X = new ValueSetting9("TimerSpeed", 0.025f, 0.01f, 0.5f, 0.005f, " Timer speed for holding still", () -> {
            ElytraFly elytraFly;
            long l;
            block13: {
                CallSite callSite;
                block12: {
                    l = bb ^ 0x60EEC1D59983L;
                    long l2 = l ^ 0x7F824EDAD2EAL;
                    callSite = ZkmStringPool.a("r", (long)-439416856559725480L, (long)l);
                    
                    elytraFly = this;
                    if (callSite != false) break block12;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        if (ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)-315925261211488810L, (long)l) != CreativeControlMode.ControlRocket) return false;
                    }
                    elytraFly = this;
                }
                
                if (callSite != false) break block13;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)elytraFly, (long)-314811630753982440L, (long)l) != false) return false;
                }
                elytraFly = this;
            }
            
            if (elytraFly.W.a() != TimerMode.Timer) return false;
            return true;
        
        });
        this.Y = new ModeOption("Swap", SilentAltMode.Silent, "Mode for swapping to fireworks\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to firework and back\n - Alt: Alternative silent swap, searches entire inventory\n", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block7: {
                l = bb ^ 0x21B2720424CBL;
                long l2 = l ^ 0x3EDEFD0B6FA2L;
                CallSite callSite2 = ZkmStringPool.a("r", (long)5094615274825346005L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5104226522759893150L, (long)l);
                creativeControlMode = CreativeControlMode.ControlRocket;
                if (callSite2 == false) break block7;
            
                {
                    if (callSite == creativeControlMode) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5104226522759893150L, (long)l);
                creativeControlMode = CreativeControlMode.GrimRocket;
            }
            
            if (callSite != creativeControlMode) return false;
            return true;
        
        });
        this.Z = new ValueSetting2("ConserveDelay", 0, 0, 100, 1, "Tick delay after rocket dies before next rocket\nWill affect y-level control effectiveness\nSet to 0 to disable\n", () -> {
            CreativeControlMode creativeControlMode;
            CallSite callSite;
            long l;
            block13: {
                CallSite callSite2;
                long l2;
                block12: {
                    l = bb ^ 0x41E20554484L;
                    l2 = l ^ 0x1B72AF5A0FEDL;
                    callSite2 = ZkmStringPool.a("r", (long)2657550676643580255L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2781816468787589329L, (long)l);
                    creativeControlMode = CreativeControlMode.ControlRocket;
                    if (callSite2 != false) break block12;
                
                    {
                        if (callSite == creativeControlMode) return true;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2781816468787589329L, (long)l);
                    creativeControlMode = CreativeControlMode.GrimRocket;
                }
                
                if (callSite2 != false) break block13;
            
                {
                    if (callSite == creativeControlMode) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2781816468787589329L, (long)l);
                creativeControlMode = CreativeControlMode.Ghost;
            }
            
            if (callSite != creativeControlMode) return false;
            return true;
        
        });
        this.aa = new ToggleOption("DisableOnLand", true, "Turn the module off when a glide ends back on the ground\nOff stays on there instead, so AutoTakeoff starts the next glide\n", () -> {
            boolean bl;
            long l = bb ^ 0x18061250EC85L;
            long l2 = l ^ 0x76A9D5FA7ECL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8170687171457460016L, (long)l) == CreativeControlMode.Ghost;
        
            return bl;
        });
        this.ab = new RangeSliderOption("AimSpeed", new double[]{4.0, 6.0}, 0.1, 10.0, 0.1, "Horizontal aim speed for ghost rotations", () -> {
            boolean bl;
            long l = bb ^ 0x7E0EEB7CF059L;
            long l2 = l ^ 0x61626473BB30L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7906204084070005748L, (long)l) == CreativeControlMode.Ghost;
        
            return bl;
        });
        this.ac = new RangeSliderOption("PitchSpeed", new double[]{4.0, 6.0}, 0.1, 10.0, 0.1, "Vertical aim speed for ghost rotations", () -> {
            boolean bl;
            long l = bb ^ 0x1F36F4CA7F8AL;
            long l2 = l ^ 0x5A7BC534E3L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2131579754023046111L, (long)l) == CreativeControlMode.Ghost;
        
            return bl;
        });
        this.ad = new ToggleOption("Orbit", true, "Circle while no movement key is held\nA vanilla player cannot hover, so this stands in for TryHold\n", () -> {
            Object object;
            block8: {
                ElytraFly elytraFly;
                CallSite callSite;
                long l;
                block7: {
                    l = bb ^ 0x682B39C581F3L;
                    long l2 = l ^ 0x7747B6CACA9AL;
                    callSite = ZkmStringPool.a("r", (long)-2050268124900503827L, (long)l);
                    
                    elytraFly = this;
                    if (callSite == false) break block7;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        if (ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)-2022798600215808602L, (long)l) != CreativeControlMode.Ghost) break block8;
                    }
                    elytraFly = this;
                }
                
                object = ZkmStringPool.a("\u00fd", (Object)elytraFly, (long)-2030674038347579288L, (long)l);
                if (callSite == false) return (boolean)object;
                if (object != false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.ae = new RangeSliderOption("Radius", new double[]{6.7, 7.3}, 4.8, (char)n, 50.0, 0.1, "Radius of the circle in blocks, wandering within this range\nMiddle click to type a larger one for a patrol lap\nAlso how tightly A and D turn when GhostRotations Silent is off\n", (char)n2, () -> {
            boolean bl;
            long l = bb ^ 0x1A9340333C93L;
            long l2 = l ^ 0x5FFCF3C77FAL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6813350144479332550L, (long)l) == CreativeControlMode.Ghost;
        
            return bl;
        }, this.ad, n3);
        this.af = new SliderOption("Variance", 10.0, 0.0, 45.0, 0.5, "Turn speed sway in degrees per second while orbiting\nPeriod controls how many seconds each smooth sway cycle takes\n", () -> {
            boolean bl;
            long l = bb ^ 0x5DF9AC1C545BL;
            long l2 = l ^ 0x429523131F32L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3910715132596150286L, (long)l) == CreativeControlMode.Ghost;
        
            return bl;
        }, this.ad, l4);
        this.ag = new RangeSliderOption("Period", new double[]{0.5, 1.5}, 0.1, (char)n, 30.0, 0.1, "Seconds per sway cycle, randomized within this range\nVariance controls turn speed sway, capped at 25% of the orbit rate\n", (char)n2, () -> {
            boolean bl;
            long l = bb ^ 0xC06F1C55374L;
            long l2 = l ^ 0x136A7ECA181DL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3560930370406475553L, (long)l) == CreativeControlMode.Ghost;
        
            return bl;
        }, this.ad, n3);
        this.ah = new ToggleOption("Oscillate", true, "Oscillate altitude up and down while flying\nThe dives feed speed into the glide and the pull-up converts it forward\nThis gets 'level' flight past ~200 km/h. Off is slow level flight.\n", () -> {
            boolean bl;
            long l = bb ^ 0x2C36005C2627L;
            long l2 = l ^ 0x335A8F536D4EL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4916197407980720754L, (long)l) == CreativeControlMode.GrimRocket;
        
            return bl;
        });
        this.ai = new ValueSetting2("Height", 48, 4, 120, 1, "Blocks of altitude the oscillation swings through\nBigger is faster (24 ~= 270, 48 ~= 310, 80 ~= 330 km/h) but bobs more visibly\n", () -> {
            boolean bl;
            long l = bb ^ 0x4C256740B52CL;
            long l2 = l ^ 0x5349E84FFE45L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2940085924928716423L, (long)l) == CreativeControlMode.GrimRocket;
        
            return bl;
        }, this.ah, l3);
        this.aj = new SliderOption("Alignment", 15.0, 0.0, 90.0, 1.0, "Degrees the heading may drift off your aim toward the faster box corner\n0 is slow (pure look-lock); ~15 is the sweet spot; higher drifts sideways for little gain\n", () -> {
            boolean bl;
            long l = bb ^ 0x1356F2EF8AA6L;
            long l2 = l ^ 0xC3A7DE0C1CFL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1677335644997632269L, (long)l) == CreativeControlMode.GrimRocket;
        
            return bl;
        });
        this.ak = new SliderOption("Speed", 6.0, 0.5, 10.0, 0.1, "Hard speed cap in blocks per tick\nkm/h = this x 72, so 6.0 ~= 432 km/h\n6.0 works consistently on 2b but higher values may rubberband\n", () -> {
            boolean bl;
            long l = bb ^ 0x45166FC36EDEL;
            long l2 = l ^ 0x5A7AE0CC25B7L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)918943638073662091L, (long)l) == CreativeControlMode.GrimRocket;
        
            return bl;
        });
        this.al = new SliderOption("Margin", 0.005, 0.0, 0.2, 0.005, "Safety gap kept from the edge of the window\nCosts a few percent speed and absorbs rounding and rotation error\nRaise this if you get set back\n", () -> {
            boolean bl;
            long l = bb ^ 0x1CB78D46B7ABL;
            long l2 = l ^ 0x3DB0249FCC2L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3047274488942459906L, (long)l) == CreativeControlMode.GrimRocket;
        
            return bl;
        });
        this.am = new ValueSetting2("Overlap", 1, 0, 8, 1, "Ticks before the current firework expires to fire the next one\nKeeps a firework always live so Grim always sees one\nLower uses fewer rockets; 0 fires on death (may set you back in the gap)\n", () -> {
            boolean bl;
            long l = bb ^ 0x35BA83B761ADL;
            long l2 = l ^ 0x2AD60CB82AC4L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)266784343190951416L, (long)l) == CreativeControlMode.GrimRocket;
        
            return bl;
        });
        this.an = new SliderOption("Pitch", 72.0, -90.0, 90.0, 0.1, "Pitch held while bouncing", () -> {
            boolean bl;
            long l = bb ^ 0x275C824B9D2EL;
            long l2 = l ^ 0x38300D44D647L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-58304815247873669L, (long)l) == CreativeControlMode.Recast;
        
            return bl;
        });
        this.ao = new ToggleOption("YawControl", true, "Whether looking around turns your player\n - On: You steer with the mouse\n - Off: Your heading is locked, only the camera looks around\n", () -> {
            boolean bl;
            long l = bb ^ 0x65EFFB71B99DL;
            long l2 = l ^ 0x7A83747EF2F4L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2629083316563833400L, (long)l) == CreativeControlMode.Recast;
        
            return bl;
        });
        this.ap = new ToggleOption("Maximize", false, "Maximize the start-fly packets sent\nIf you keep dropping out of gliding, try this on\nOn most servers it makes it work less reliably\n", () -> {
            boolean bl;
            long l = bb ^ 0x1CD76EFF0B0EL;
            long l2 = l ^ 0x3BBE1F04067L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7570805646828781403L, (long)l) == CreativeControlMode.Recast;
        
            return bl;
        });
        this.aq = new ToggleOption("Bypass", true, "Anti-cheat bypass for bouncing\nTurn off if the mode misbehaves on a server that doesn't need it\n", () -> {
            boolean bl;
            long l = bb ^ 0x4737D1FD0FF1L;
            long l2 = l ^ 0x585B5EF24498L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7921757523311475620L, (long)l) == CreativeControlMode.Recast;
        
            return bl;
        });
        this.ar = new ToggleOption("AutoMend", false, "Automatically mend the elytra using the AutoMend module\n", () -> {
            boolean bl;
            long l = bb ^ 0x2BEAC4F80D29L;
            long l2 = l ^ 0x34864BF74640L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8014103456413858172L, (long)l) == CreativeControlMode.Recast;
        
            return bl;
        });
        this.as = new ToggleOption("StrictStop", false, "Stop flying more reliably by quickly taking the elytra off and putting it back on\n", () -> {
            boolean bl;
            long l = bb ^ 0x7EABD214FB38L;
            long l2 = l ^ 0x61C75D1BB051L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7411088926683967635L, (long)l) == CreativeControlMode.Recast;
        
            return bl;
        });
        this.at = new ToggleOption("UseBaritone", false, "Use baritone to walk around obstructions", () -> {
            boolean bl;
            long l = bb ^ 0x4B218CDB1379L;
            long l2 = l ^ 0x544D03D45810L;
            CallSite callSite = ZkmStringPool.a("r", (long)8294728352405577378L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8171694015396456236L, (long)l) != CreativeControlMode.Recast) return false;
        
            {
                bl = BaritoneBlockHelper.a();
                if (callSite != false) return bl;
            }
            if (!bl) return false;
            return true;
        });
        this.au = new ToggleOption("LockOn", false, "Lock onto initial direction when enabled", l6, () -> {
            boolean bl;
            long l = bb ^ 0x499AAB2954A2L;
            long l2 = l ^ 0x56F624261FCBL;
            CallSite callSite = ZkmStringPool.a("r", (long)3952715376358529980L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3944223990814761207L, (long)l) != CreativeControlMode.Recast) return false;
        
            {
                bl = BaritoneBlockHelper.a();
                if (callSite == false) return bl;
            }
            if (!bl) return false;
            return true;
        }, this.at);
        this.av = new ToggleOption("ForceY", false, "Force baritone pathfinding Y level", l6, () -> {
            boolean bl;
            long l = bb ^ 0x6843DD1A821BL;
            long l2 = l ^ 0x772F5215C972L;
            CallSite callSite = ZkmStringPool.a("r", (long)-2126006752473296960L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2304273958722750898L, (long)l) != CreativeControlMode.Recast) return false;
        
            {
                bl = BaritoneBlockHelper.a();
                if (callSite != false) return bl;
            }
            if (!bl) return false;
            return true;
        }, this.at);
        this.aw = new ValueSetting2("YLevel", 120, -64, 320, 1, "Y level for baritone pathfinding", () -> {
            boolean bl;
            long l = bb ^ 0x4A2788C402D6L;
            long l2 = l ^ 0x554B07CB49BFL;
            CallSite callSite = ZkmStringPool.a("r", (long)7112250867207753485L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6974019114842666627L, (long)l) != CreativeControlMode.Recast) return false;
        
            {
                bl = BaritoneBlockHelper.a();
                if (callSite != false) return bl;
            }
            if (!bl) return false;
            return true;
        }, this.av, l3);
        this.ay = new LongState16();
        this.az = new LongState16();
        this.aA = false;
        this.aB = false;
        this.aC = new ClientComponent115();
        this.p = true;
    }

    private ClientComponent66 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x575E8A1D3B0DL;
        long l4 = l2 ^ 0x19890F5EC76CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = this;
        objectArray3[0] = l4;
        return ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)1331573979918189617L, (long)l), (Object)objectArray3, (long)1233658049617438656L, (long)l);
    }

    public CreativeControlMode a(Object[] objectArray) {
        CreativeControlMode creativeControlMode;
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x45BC9062AD68L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        creativeControlMode = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)5570391530561951823L, (long)l) != false ? CreativeControlMode.Ghost : (CreativeControlMode)this.y.a();
    
        return creativeControlMode;
    }

    public boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x61F22C30773AL;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)6795234568937932806L, (long)l) == CreativeControlMode.Ghost;
    
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b() {
        CreativeControlMode creativeControlMode;
        CallSite callSite;
        long l;
        block13: {
            ElytraFly elytraFly;
            CallSite callSite2;
            long l2;
            block12: {
                l = bb ^ 0x56B229DA5873L;
                l2 = l ^ 0x49DEA6D5131AL;
                callSite2 = ZkmStringPool.a("r", (long)4041654035927766440L, (long)l);
                
                elytraFly = this;
                if (callSite2 != false) break block12;
            
                {
                    if (elytraFly.S.a() == false) return false;
                }
                elytraFly = this;
            }
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            callSite = ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)4210212520174382118L, (long)l);
            creativeControlMode = CreativeControlMode.ControlRocket;
            if (callSite2 != false) break block13;
        
            {
                if (callSite == creativeControlMode) return true;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4210212520174382118L, (long)l);
            creativeControlMode = CreativeControlMode.Ghost;
        }
        
        if (callSite != creativeControlMode) return false;
        return true;
    
    }

    @Override
    public String b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x479731819154L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return ((Enum)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5178115155561419160L, (long)l))).toString();
    }

    @EventHandler
    public void a(ModuleState17 moduleState17) {
        Object object;
        block6: {
            long l;
            long l2;
            long l3;
            block7: {
                long l4 = l3 = bb ^ 0x18BC0899EC5DL;
                l2 = l4 ^ 0x18F9A96C7426L;
                l = l4 ^ 0x62A2D887FACDL;
                CallSite callSite = ZkmStringPool.a("r", (long)-8342750218688913018L, (long)l3);
                
                if (ElytraFly.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) {
                    return;
                }
            
                
                object = Surround.x.F.n;
                if (callSite != false) break block6;
                if (object) break block7;
            
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = moduleState17;
            object = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8200295140272829165L, (long)l3), (Object)objectArray2, (long)-8339014606524683844L, (long)l3);
        }
        if (object) {
            return;
        }
    }

    public void a(Object[] objectArray) {
        KeyMapping keyMapping = (KeyMapping)objectArray[0];
        long l = (Long)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        long l2 = (l = bb ^ l) ^ 0x4CC7C3F5CF18L;
        keyMapping.setDown(bl);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = bl;
        objectArray2[1] = keyMapping;
        objectArray2[0] = l2;
        ClientComponent112.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        block100: {
            block98: {
                block99: {
                    block97: {
                        block96: {
                            block94: {
                                block95: {
                                    block93: {
                                        block101: {
                                            block91: {
                                                block92: {
                                                    block90: {
                                                        block89: {
                                                            block87: {
                                                                block88: {
                                                                    block85: {
                                                                        block86: {
                                                                            block84: {
                                                                                block83: {
                                                                                    var2_2 = (Long)var1_1[0];
                                                                                    v0 = var2_2 = ElytraFly.bb ^ var2_2;
                                                                                    var4_3 = v0 ^ 32625453048598L;
                                                                                    var6_4 = v0 ^ 114649392656069L;
                                                                                    var8_5 = v0 ^ 79004346802346L;
                                                                                    var10_6 = v0 ^ 112098374383251L;
                                                                                    var12_7 = v0 ^ 39460638173312L;
                                                                                    var14_8 = v0 ^ 25783728581898L;
                                                                                    var16_9 = v0 ^ 91998823427538L;
                                                                                    var18_10 = v0 ^ 19428625097177L;
                                                                                    var20_11 = v0 ^ 27800230645568L;
                                                                                    var22_12 = v0 ^ 100318779841627L;
                                                                                    var24_13 = v0 ^ 96341411541793L;
                                                                                    var26_14 = v0 ^ 82009311633038L;
                                                                                    var28_15 = ZkmStringPool.a("r", (long)7372834661743610679L, (long)var2_2);
                                                                                    
                                                                                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7224566746323111391L, (long)var2_2);
                                                                                    if (var28_15 == false) break block83;
                                                                                
                                                                                    {
                                                                                        if (v1 /* !! */  == false) return;
                                                                                    }
                                                                                    v4 = new Object[1];
                                                                                    v4[0] = var6_4;
                                                                                    v1 /* !! */  = (CallSite)ClientComponent80.a(v4);
                                                                                }
                                                                                
                                                                                if (var2_2 < 0L || var28_15 == false) break block84;
                                                                                if (v1 /* !! */  == false) {
                                                                                    return;
                                                                                }
                                                                            
                                                                                v1 /* !! */  = (CallSite)ElytraFly.l.player.isFallFlying();
                                                                            }
                                                                            
                                                                            if (v1 /* !! */  == false) {
                                                                                this.az.a(new Object[0]);
                                                                            }
                                                                        
                                                                            
                                                                            v7 = new Object[1];
                                                                            v7[0] = var20_11;
                                                                            v8 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)7365634359743688828L, (long)var2_2);
                                                                            v9 = CreativeControlMode.Packet;
                                                                            if (var2_2 < 0L || var28_15 == false) break block85;
                                                                        
                                                                            {
                                                                                if (v8 != v9) break block86;
                                                                                if (var2_2 <= 0L) return;
                                                                                if (ElytraFly.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) ** GOTO lbl99
                                                                            }
                                                                            v16 = new Object[2];
                                                                            v16[1] = this;
                                                                            v16[0] = var24_13;
                                                                            v17 = new Object[1];
                                                                            v17[0] = var14_8;
                                                                            if (ZkmStringPool.a("\u00fd", (Object)((WalkingToHelper)ZkmStringPool.a("\u00fd", (Object)CreativeControlMode.Packet, (Object)v16, (long)7301350272708498317L, (long)var2_2)), (Object)v17, (long)7490933534596073119L, (long)var2_2) == false) ** GOTO lbl99
                                                                            v18 = this;
                                                                            if (var2_2 >= 0L) {
                                                                                v19 = new Object[1];
                                                                                v19[0] = var4_3;
                                                                                if (ZkmStringPool.a("\u00fd", (Object)v18, (Object)v19, (long)7000723192257221007L, (long)var2_2) != false) {
                                                                                    return;
                                                                                }
                                                                                v18 = this;
                                                                            }
                                                                            
                                                                            v20 = new Object[1];
                                                                            v20[0] = var22_12;
                                                                            v18.aC.b(v20);
                                                                            if (var2_2 < 0L) return;
                                                                            return;
lbl99:
                                                                            // 2 sources

                                                                            v21 = new Object[1];
                                                                            v21[0] = var8_5;
                                                                            this.aC.c(v21);
                                                                            return;
                                                                        
                                                                        }
                                                                        
                                                                        v23 = this;
                                                                        v24 = var28_15;
                                                                        if (var2_2 >= 0L) {
                                                                            if (v24 == false) break block87;
                                                                            v25 = new Object[1];
                                                                            v25[0] = var20_11;
                                                                            v8 = ZkmStringPool.a("\u00fd", (Object)v23, (Object)v25, (long)7365634359743688828L, (long)var2_2);
                                                                            v9 = CreativeControlMode.Recast;
                                                                        }
                                                                        ** GOTO lbl152
                                                                    
                                                                    }
                                                                    
                                                                    if (v8 != v9) break block88;
                                                                
                                                                    {
                                                                        v30 = new Object[1];
                                                                        v30[0] = var18_10;
                                                                        v31 = new Object[1];
                                                                        v31[0] = var10_6;
                                                                        v32 /* !! */  = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)v30, (long)7235829976548363028L, (long)var2_2), (Object)v31, (long)7221285870528767154L, (long)var2_2);
                                                                        if (var28_15 == false) break block89;
                                                                        if (!v32 /* !! */ ) break block88;
                                                                    }
                                                                    v33 = new Object[1];
                                                                    v33[0] = var16_9;
                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)7453534167210796950L, (long)var2_2);
                                                                    return;
                                                                }
                                                                v23 = this;
                                                            }
                                                            
                                                            v24 = var28_15;
lbl152:
                                                            // 2 sources

                                                            if (var2_2 > 0L) {
                                                                if (v24 == false) break block90;
                                                                v32 /* !! */  = v23.D.a();
                                                            }
                                                            ** GOTO lbl165
                                                        
                                                        }
                                                        if (v32 /* !! */ ) ** GOTO lbl182
                                                        v23 = this;
                                                    }
                                                    
                                                    v24 = var28_15;
lbl165:
                                                    // 2 sources

                                                    if (v24 == false) break block91;
                                                
                                                    {
                                                        v39 = new Object[1];
                                                        v39[0] = var20_11;
                                                        if (ZkmStringPool.a("\u00fd", (Object)v23, (Object)v39, (long)7365634359743688828L, (long)var2_2) != CreativeControlMode.ControlStrict) break block92;
lbl182:
                                                        // 2 sources

                                                        v40 = ElytraFly.l.player;
                                                        if (var2_2 <= 0L || var28_15 == false) break block93;
                                                    }
                                                    if (v40.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA) break block101;
                                                }
                                                v23 = this;
                                            }
                                            v41 = new Object[1];
                                            v41[0] = var16_9;
                                            ZkmStringPool.a("\u00fd", (Object)v23, (Object)v41, (long)7453534167210796950L, (long)var2_2);
                                            return;
                                        }
                                        v40 = ElytraFly.l.player;
                                    }
                                    
                                    v42 /* !! */  = v40.isFallFlying();
                                    v43 = var28_15;
                                    if (var2_2 >= 0L) {
                                        if (v43 == false) break block94;
                                    }
                                    ** GOTO lbl219
                                
                                    {
                                        if (!v42 /* !! */ ) break block95;
                                    }
                                    v46 = new Object[1];
                                    v46[0] = var16_9;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v46, (long)7453534167210796950L, (long)var2_2);
                                    return;
                                }
                                v42 /* !! */  = ElytraFly.l.player.isInWater();
                            }
                            
                            v43 = var28_15;
lbl219:
                            // 2 sources

                            if (var2_2 > 0L) {
                                if (v43 == false) break block96;
                            }
                            ** GOTO lbl233
                        
                            {
                                if (v42 /* !! */ ) break block97;
                            }
                            v42 /* !! */  = ElytraFly.l.player.onClimbable();
                        }
                        
                        v43 = var28_15;
lbl233:
                        // 2 sources

                        if (v43 == false) break block98;
                    
                        {
                            if (!v42 /* !! */ ) break block99;
                        }
                    }
                    v51 = new Object[1];
                    v51[0] = var8_5;
                    this.aC.c(v51);
                    return;
                }
                
                if (var2_2 <= 0L) return;
                v52 = this;
                if (var28_15 == false) break block100;
                v53 = new Object[1];
                v53[0] = var4_3;
                v42 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v52, (Object)v53, (long)7000723192257221007L, (long)var2_2);
            
            }
            if (v42 /* !! */ ) {
                return;
            }
            v52 = this;
        }
        v55 = new Object[1];
        v55[0] = var26_14;
        v56 = new Object[2];
        v56[1] = (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)v55, (long)7250744876613961218L, (long)var2_2);
        v56[0] = var12_7;
        v52.aC.a(v56);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block25: {
            block23: {
                block24: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2 = ElytraFly.bb ^ var2_2;
                    var4_3 = v0 ^ 133359251319661L;
                    var6_4 = v0 ^ 33887024404059L;
                    var8_5 = ZkmStringPool.a("r", (long)7963708055500375010L, (long)var2_2);
                    
                    v1 = ElytraFly.l.player.isFallFlying();
                    if (var8_5 == false) break block23;
                
                    {
                        if (!v1) break block24;
                    }
                    this.aB = true;
                    return false;
                }
                v1 = this.aB;
            }
            
            if (var8_5 == false) return v1;
        
            {
                if (v1 == false) return false;
                v7 /* !! */  = ElytraFly.l.player.onGround();
                v8 = var8_5;
                if (var2_2 < 0L) ** GOTO lbl49
                if (v8 == false) break block25;
            }
            if (!v7 /* !! */ ) {
                return false;
            }
            this.aB = false;
            v9 = new Object[1];
            v9[0] = var6_4;
            v7 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)7803196961596706519L, (long)var2_2);
        }
        
        v8 = var8_5;
lbl49:
        // 2 sources

        if (v8 == false) return v7 /* !! */ ;
    
        {
            if (v7 /* !! */  == false) return false;
            ** if (this.aa.a().booleanValue()) goto lbl62
        }
lbl61:
        // 1 sources

        return false;
lbl62:
        // 1 sources

        v13 = new Object[1];
        v13[0] = var4_3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)8060699262029495399L, (long)var2_2);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        long l2;
        block29: {
            boolean bl2;
            block30: {
                ClientComponent144 clientComponent144;
                Object object;
                long l3;
                block28: {
                    block26: {
                        long l4;
                        long l5;
                        block27: {
                            l2 = (Long)objectArray[0];
                            long l6 = l2 = bb ^ l2;
                            l = l6 ^ 0x28D48A5265AL;
                            l5 = l6 ^ 0x7C2CC4B6E830L;
                            l4 = l6 ^ 0x6516A6651B6CL;
                            l3 = l6 ^ 0x631C6F232654L;
                            long l7 = l6 ^ 0x461A6519C5F8L;
                            callSite = ZkmStringPool.a("r", (long)2427064133526719504L, (long)l2);
                            
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l7;
                            object = ClientComponent115.b(objectArray2);
                            if (callSite != false) break block26;
                        
                            {
                                if (object) break block27;
                            }
                            this.aA = false;
                            return false;
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l5;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)2491170458340188788L, (long)l2);
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = l4;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)2413363755058021344L, (long)l2);
                    }
                    
                    if (callSite != false) break block28;
                
                    {
                        object = !object || this.aa.a() != false;
                    }
                }
                bl2 = object;
                
                bl = this.aA;
                if (callSite != false) break block29;
            
                {
                    ClientComponent144 clientComponent1442;
                    if (bl) break block30;
                    this.aA = true;
                    clientComponent144 = clientComponent1442;
                    clientComponent1442((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)2320495678559351380L, (long)l2)), bl2 ? "Can't start elytra flying while crawling" : "Can't start elytra flying while crawling, waiting for room", GuiIcon.WARNING, YellowRedMode.Yellow);
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l3;
                objectArray5[0] = clientComponent144;
                ClientComponent145.a(objectArray5);
            }
            bl = bl2;
        }
        
        if (callSite != false) return bl;
    
        {
            if (!bl) return true;
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)2515859085311422800L, (long)l2);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        ElytraFly elytraFly;
        long l;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                long l3 = l2 = bb ^ l2;
                l = l3 ^ 0x265A523A2B8CL;
                long l4 = l3 ^ 0x78C84EE38466L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5806573715251985708L, (long)l2);
                
                elytraFly = this;
                if (callSite != false) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    if (ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray2, (long)-5975822692751508646L, (long)l2) != CreativeControlMode.Recast) break block6;
                }
                this.aC.d(new Object[0]);
                return;
            }
            elytraFly = this;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        elytraFly.aC.c(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder5 singletonHolder5) {
        ElytraFly elytraFly;
        long l;
        long l2;
        long l3;
        block34: {
            block35: {
                ElytraFly elytraFly2;
                LocalPlayer localPlayer;
                Object object;
                CallSite callSite;
                long l4;
                long l5;
                block33: {
                    block32: {
                        long l6;
                        block30: {
                            long l7;
                            long l8;
                            block31: {
                                long l9 = l3 = bb ^ 0x650105DEC3BAL;
                                long l10 = l9 ^ 0x7633F2800B2CL;
                                l8 = l9 ^ 0x3C8D02AE7D4AL;
                                l7 = l9 ^ 0xB60D05C6956L;
                                long l11 = l9 ^ 0x4AF3E1414F5BL;
                                l6 = l9 ^ 0x54E56ECA9B2L;
                                long l12 = l9 ^ 0x728EA042E64AL;
                                l5 = l9 ^ 0x48BE5F1D5124L;
                                l4 = l9 ^ 0x29B373ED991DL;
                                l2 = l9 ^ 0x7633F2800B2CL;
                                l = l9 ^ 0x1F1FD5C0D52AL;
                                callSite = ZkmStringPool.a("r", (long)-6638335135165247903L, (long)l3);
                                
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l11;
                                object = ZkmStringPool.a("r", (Object)objectArray, (long)-6750026196659237135L, (long)l3);
                                if (callSite != false) break block30;
                            
                                {
                                    if (object == false) break block31;
                                }
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l12;
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = singletonHolder5;
                                objectArray2[0] = l10;
                                ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6631068710670496633L, (long)l3), (Object)objectArray2, (long)-6803915949397964517L, (long)l3);
                                return;
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = this;
                            objectArray[0] = l8;
                            ModuleHelper5.b(objectArray);
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l7;
                            object = ClientComponent80.a(objectArray3);
                        }
                        
                        if (callSite != false) break block32;
                        if (object == false) {
                            return;
                        }
                    
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l6;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6738004388992588104L, (long)l3);
                    }
                    
                    if (callSite != false) break block33;
                    if (object != false) {
                        return;
                    }
                
                    
                    object = ElytraFly.l.player.isFallFlying();
                
                }
                
                if (object == false) return;
                localPlayer = ElytraFly.l.player;
            
                double d = localPlayer.getDeltaMovement().x() * (double)this.A.a(new Object[0]).intValue();
                double d2 = ElytraFly.l.player.getDeltaMovement().z() * (double)this.A.a(new Object[0]).intValue();
                
                elytraFly = this;
                if (callSite != false) break block34;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    if (ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)-6697783753411804783L, (long)l3) != false) break block35;
                    elytraFly2 = this;
                }
                if (elytraFly2.z.a().booleanValue() && !ElytraFly.l.level.getChunkSource().hasChunk((int)((ElytraFly.l.player.getX() + d) / 16.0), (int)((ElytraFly.l.player.getZ() + d2) / 16.0))) {
                    Object[] objectArray = new Object[4];
                    objectArray[3] = l5;
                    objectArray[2] = (double)0.1f;
                    objectArray[1] = 50;
                    objectArray[0] = this;
                    ModuleHelper5.a(objectArray);
                }
            }
            elytraFly = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = singletonHolder5;
        objectArray4[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)-6785289968057441548L, (long)l3), (Object)objectArray4, (long)-6643809253457985500L, (long)l3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=1000)
    public void a(ModuleState20 var1_1) {
        block35: {
            block34: {
                v0 = var2_2 = ElytraFly.bb ^ 107768511714120L;
                var4_3 = v0 ^ 5992759920707L;
                var6_4 = v0 ^ 85698208358313L;
                var8_5 = v0 ^ 129245938972344L;
                var10_6 = v0 ^ 45415109697025L;
                var12_7 = v0 ^ 45415109697025L;
                var14_8 = v0 ^ 29796160106988L;
                var16_9 = v0 ^ 87958938510297L;
                var18_10 = v0 ^ 26513366173144L;
                var20_11 = ZkmStringPool.a("r", (long)-5678768477802750890L, (long)var2_2);
                
                v1 = new Object[1];
                v1[0] = var6_4;
                v2 = ZkmStringPool.a("r", (Object)v1, (long)-5575155153137394173L, (long)var2_2);
            
                {
                    if (v2 == false) break block34;
                }
                v5 = new Object[1];
                v5[0] = var8_5;
                v6 = new Object[2];
                v6[1] = var12_7;
                v6[0] = var1_1;
                ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-5545143760058180491L, (long)var2_2), (Object)v6, (long)-5695864882338637081L, (long)var2_2);
                return;
            }
            
            if (ElytraFly.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) {
                return;
            }
        
            v8 = new Object[1];
            v8[0] = var18_10;
            var21_12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-5681350597460151802L, (long)var2_2);
            
            v9 = new Object[2];
            v9[1] = var10_6;
            v9[0] = var1_1;
            if (ZkmStringPool.a("\u00fd", (Object)var21_12, (Object)v9, (long)-5625393690266361371L, (long)var2_2) != false) {
                return;
            }
        
            
            
            if (!this.Q.a().booleanValue()) break block35;
        
            v12 = new Object[2];
            v12[1] = (double)(this.R.a(new Object[0]) * 50);
            v12[0] = var16_9;
            v13 = this.ay.a(v12);
        
            
            
            if (!v13) break block35;
        
            v16 = new Object[1];
            v16[0] = var14_8;
            v17 = this.Q.d(v16);
        
            
            if (!v17) break block35;
        
            {
                if (ElytraFly.l.player.getMainHandItem().getItem() != Items.FIREWORK_ROCKET) ** GOTO lbl-1000
            }
            ElytraFly.l.player.swing(InteractionHand.MAIN_HAND);
            this.ay.a(new Object[0]);
            break block35;
lbl-1000:
            // 1 sources

            {
                v24 = ElytraFly.l.player.getOffhandItem().getItem();
            }
            
            if (v24 != Items.FIREWORK_ROCKET) break block35;
            v25 = ElytraFly.l.player;
        
            v25.swing(InteractionHand.OFF_HAND);
            this.ay.a(new Object[0]);
        }
        v27 = new Object[2];
        v27[1] = var1_1;
        v27[0] = var4_3;
        ZkmStringPool.a("\u00fd", (Object)var21_12, (Object)v27, (long)-5659691004823275408L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 moduleState11) {
        block5: {
            long l;
            long l2;
            long l3;
            block6: {
                long l4 = l3 = bb ^ 0x650EE2909B55L;
                long l5 = l4 ^ 0x4AFC060F17B4L;
                long l6 = l4 ^ 0x7281470CBEA5L;
                long l7 = l4 ^ 0x39B62F020CEBL;
                l2 = l4 ^ 0x39B62F020CEBL;
                l = l4 ^ 0x1F10328E8DC5L;
                CallSite callSite = ZkmStringPool.a("r", (long)-346525029494335858L, (long)l3);
                
                if (callSite != false) break block5;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    if (ZkmStringPool.a("r", (Object)objectArray, (long)-379403116928969186L, (long)l3) == false) break block6;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l6;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = moduleState11;
                objectArray2[0] = l7;
                ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-353895220136815512L, (long)l3), (Object)objectArray2, (long)-373324069171263292L, (long)l3);
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = moduleState11;
            objectArray3[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-487850325372012005L, (long)l3), (Object)objectArray3, (long)-545597221484725390L, (long)l3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper3 playerHelper3) {
        block5: {
            long l;
            long l2;
            long l3;
            block6: {
                long l4 = l3 = bb ^ 0x29B327D5600L;
                long l5 = l4 ^ 0x2D69D6E2DAE1L;
                long l6 = l4 ^ 0x151497E173F0L;
                long l7 = l4 ^ 0x383BE3392DDFL;
                l2 = l4 ^ 0x383BE3392DDFL;
                l = l4 ^ 0x7885E2634090L;
                CallSite callSite = ZkmStringPool.a("r", (long)3919682844185107419L, (long)l3);
                
                if (callSite != false) break block5;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    if (ZkmStringPool.a("r", (Object)objectArray, (long)4028876092275694411L, (long)l3) == false) break block6;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l6;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = playerHelper3;
                objectArray2[0] = l7;
                ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3910199497424410941L, (long)l3), (Object)objectArray2, (long)3867851914960043123L, (long)l3);
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = playerHelper3;
            objectArray3[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3778424581992855374L, (long)l3), (Object)objectArray3, (long)4022437989660636930L, (long)l3);
        }
    }

    @EventHandler
    public void a(PlayerHelper2 playerHelper2) {
        long l = bb ^ 0x3D1804F5C4D2L;
        long l2 = l ^ 0x4706D4EBD242L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6431819077353658980L, (long)l), (Object)new Object[]{playerHelper2}, (long)-6606985235926881620L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] var1_1) {
        block24: {
            block23: {
                block21: {
                    block22: {
                        block19: {
                            block20: {
                                var2_2 = (Long)var1_1[0];
                                v0 = var2_2;
                                var4_3 = v0 ^ 120694737613774L;
                                var6_4 = v0 ^ 67729309761020L;
                                var8_5 = v0 ^ 48749488051651L;
                                var10_6 = v0 ^ 45895908890517L;
                                var12_7 = v0 ^ 22175434718418L;
                                var14_8 = v0 ^ 86959351907205L;
                                var16_9 = v0 ^ 90296070712874L;
                                var18_10 = v0 ^ 45895908890517L;
                                var20_11 = v0 ^ 133841573023666L;
                                var22_12 = ZkmStringPool.a("r", (long)-484273333495311111L, (long)var2_2);
                                
                                v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)ElytraMace.x, (Object)new Object[0], (long)-483621644932951852L, (long)var2_2);
                                if (var22_12 != false) break block19;
                            
                                {
                                    if (v1 /* !! */  == false) break block20;
                                }
                                v4 = new Object[2];
                                v4[1] = var6_4;
                                v4[0] = false;
                                ZkmStringPool.a("\u00fd", (Object)ElytraMace.x, (Object)v4, (long)-407551864203720644L, (long)var2_2);
                            }
                            this.aA = false;
                            this.aB = false;
                            v5 = new Object[1];
                            v5[0] = var8_5;
                            v1 /* !! */  = ZkmStringPool.a("r", (Object)v5, (long)-519197867607206807L, (long)var2_2);
                        }
                        
                        v6 = var22_12;
                        if (var2_2 >= 0L) {
                            if (v6 != false) break block21;
                        }
                        ** GOTO lbl69
                    
                        {
                            if (v1 /* !! */  == false) break block22;
                        }
                        v9 = new Object[1];
                        v9[0] = var12_7;
                        v10 = new Object[1];
                        v10[0] = var10_6;
                        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)-476870810407184865L, (long)var2_2), (Object)v10, (long)-339786122631328725L, (long)var2_2);
                        return;
                    }
                    this.aC.d(new Object[0]);
                    v11 = new Object[1];
                    v11[0] = var4_3;
                    v1 /* !! */  = (CallSite)ClientComponent80.a(v11);
                }
                
                if (var2_2 < 0L) break block23;
                v6 = var22_12;
lbl69:
                // 2 sources

                if (v6 != false) break block23;
                if (v1 /* !! */  == false) {
                    return;
                }
            
                
                if (var2_2 <= 0L) return;
                v13 = this;
                if (var22_12 != false) break block24;
                v14 = new Object[1];
                v14[0] = var14_8;
                v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v13, (Object)v14, (long)-462507864927528183L, (long)var2_2);
            
            }
            
            if (v1 /* !! */  == false) {
                v16 = new Object[2];
                v16[1] = this;
                v16[0] = var16_9;
                v17 = new Object[1];
                v17[0] = var18_10;
                ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)CreativeControlMode.ControlStrict, (Object)v16, (long)-551516256493547898L, (long)var2_2), (Object)v17, (long)-278254557265117480L, (long)var2_2);
                v18 = new Object[2];
                v18[1] = this;
                v18[0] = var16_9;
                v19 = new Object[1];
                v19[0] = var18_10;
                ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)CreativeControlMode.Packet, (Object)v18, (long)-551516256493547898L, (long)var2_2), (Object)v19, (long)-278254557265117480L, (long)var2_2);
            }
        
            v13 = this;
        }
        v21 = new Object[1];
        v21[0] = var20_11;
        v22 = new Object[1];
        v22[0] = var18_10;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)v13, (Object)v21, (long)-338429554924160916L, (long)var2_2), (Object)v22, (long)-278254557265117480L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        Object object;
        long l;
        long l2;
        block8: {
            long l3;
            long l4;
            long l5;
            long l6;
            block9: {
                long l7 = l2 = bb ^ 0x46ADF07C6774L;
                l6 = l7 ^ 0x1F21F70CD984L;
                l5 = l7 ^ 0x28CC25FECD98L;
                long l8 = l7 ^ 0x695F14E3EB95L;
                long l9 = l7 ^ 0x512255E04284L;
                l4 = l7 ^ 0x191880310073L;
                long l10 = l7 ^ 0x191880310073L;
                l3 = l7 ^ 0x3CB3206271E4L;
                l = l7 ^ 0x670BD9C33C38L;
                this.aB = false;
                CallSite callSite = ZkmStringPool.a("r", (long)509406972430887599L, (long)l2);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l8;
                object = ZkmStringPool.a("r", (Object)objectArray, (long)476595697553582655L, (long)l2);
                if (callSite != false) break block8;
            
                {
                    if (object == false) break block9;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l9;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)520048723647375433L, (long)l2), (Object)objectArray2, (long)356838409577455892L, (long)l2);
                return;
            }
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)368148471934912058L, (long)l2), (Object)objectArray3, (long)474635202595280745L, (long)l2);
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = this;
            objectArray4[0] = l6;
            ModuleHelper5.b(objectArray4);
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l5;
            object = ClientComponent80.a(objectArray5);
        
        }
        if (object != false) {
            Object[] objectArray = new Object[3];
            objectArray[2] = false;
            objectArray[1] = l;
            objectArray[0] = ElytraFly.l.options.keyJump;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)357087532927320822L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        CallSite callSite;
        long l;
        long l2;
        block15: {
            CallSite callSite2;
            long l3;
            long l4;
            long l5;
            long l6;
            block14: {
                long l7 = l2 = bb ^ 0x66E2038EA646L;
                l = l7 ^ 0x48DD016E38D5L;
                long l8 = l7 ^ 0x4910E7112AA7L;
                l6 = l7 ^ 0x73B25AF5DF59L;
                long l9 = l7 ^ 0x716DA61283B6L;
                l5 = l7 ^ 0x2A5075BDFCE1L;
                l4 = l7 ^ 0x375909C2114EL;
                l3 = l7 ^ 0x1CFCD390B0D6L;
                long l10 = l7 ^ 0x48DD016E38D5L;
                CallSite callSite3 = ZkmStringPool.a("r", (long)-4169235123240473699L, (long)l2);
                
                if (callSite3 != false) return;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l8;
                    if (ZkmStringPool.a("r", (Object)objectArray, (long)-4058001593828906227L, (long)l2) == false) break block14;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l9;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = moduleState10;
                ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4177733238831748741L, (long)l2), (Object)objectArray2, (long)-4320497740722490336L, (long)l2);
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4311689380227299576L, (long)l2);
            
            if (ZkmStringPool.a("\u00fd", (Object)callSite, (Object)new Object[0], (long)-4290496036203522207L, (long)l2) != false) {
                return;
            }
        
            
            
            if (!(moduleState10.c instanceof ClientboundPlayerPositionPacket)) break block15;
        
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l5;
            callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-4111589876354145171L, (long)l2);
        
            
            if (callSite2 != false) return;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = this;
            objectArray4[0] = l4;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l6;
            ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)((Object)CreativeControlMode.ControlStrict), (Object)objectArray4, (long)-4090117672331415070L, (long)l2), (Object)objectArray5, (long)-4205662664130780454L, (long)l2);
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = this;
            objectArray6[0] = l4;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l6;
            ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)((Object)CreativeControlMode.Packet), (Object)objectArray6, (long)-4090117672331415070L, (long)l2), (Object)objectArray7, (long)-4205662664130780454L, (long)l2);
            return;
        
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = moduleState10;
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)objectArray, (long)-4043477461845511576L, (long)l2);
    }

    @EventHandler(priority=1000)
    public void a(ClientComponent5 clientComponent5) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        block5: {
            long l6;
            block6: {
                long l7 = l5 = bb ^ 0x49D2B9668CFL;
                l4 = l7 ^ 0x5BA0E6638C1DL;
                l6 = l7 ^ 0x2B6FCF09E42EL;
                l3 = l7 ^ 0x5BA0E6638C1DL;
                l2 = l7 ^ 0x13128E0A4D3FL;
                long l8 = l7 ^ 0x482F5DA53268L;
                l = l7 ^ 0x7E83FB887E5FL;
                CallSite callSite2 = ZkmStringPool.a("r", (long)772244975741839313L, (long)l5);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l8;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)610748702671858404L, (long)l5);
                if (callSite2 == false) break block5;
                if (callSite == false) break block6;
            
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l6;
            callSite = ZkmStringPool.a("r", (Object)objectArray, (long)659345734981854596L, (long)l5);
        }
        
        if (callSite != false) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = clientComponent5;
            objectArray2[0] = l3;
            ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)616104467956213746L, (long)l5), (Object)objectArray2, (long)626450089354365491L, (long)l5);
            return;
        }
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = clientComponent5;
        objectArray3[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)765804512075221377L, (long)l5), (Object)objectArray3, (long)861545440823799346L, (long)l5);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler(priority=400)
    public void a(ModuleState15 moduleState15) {
        ElytraFly elytraFly;
        long l;
        long l2;
        long l3;
        block5: {
            block6: {
                long l4 = l3 = bb ^ 0x38A4A5F3A0B4L;
                l2 = l4 ^ 0x3380AA919856L;
                long l5 = l4 ^ 0x7416D3C0FA13L;
                l = l4 ^ 0x42BA75EDB624L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4552654372729361041L, (long)l3);
                
                elytraFly = this;
                if (callSite != false) break block5;
            
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                if (ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)-4610862982372744545L, (long)l3) == false) break block6;
                return;
            }
            elytraFly = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = moduleState15;
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)-4405766057759391238L, (long)l3), (Object)objectArray2, (long)-4555282822729021920L, (long)l3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler(priority=3)
    public void a(BooleanState2 booleanState2) {
        ElytraFly elytraFly;
        long l;
        long l2;
        long l3;
        block5: {
            block6: {
                long l4 = l3 = bb ^ 0x4EB1C4E3E7L;
                l2 = l4 ^ 0x3DA1A1A61E75L;
                long l5 = l4 ^ 0x4CFCC7F7B940L;
                l = l4 ^ 0x7A5061DAF577L;
                CallSite callSite = ZkmStringPool.a("r", (long)-9106396758514160391L, (long)l3);
                
                elytraFly = this;
                if (callSite == false) break block5;
            
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                if (ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)-8984166246679584308L, (long)l3) != false) break block6;
                return;
            }
            elytraFly = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = booleanState2;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)-9112844768908410199L, (long)l3), (Object)objectArray2, (long)-9223348567832079725L, (long)l3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(SingletonHolder2 singletonHolder2) {
        ElytraFly elytraFly;
        long l;
        long l2;
        long l3;
        block5: {
            block6: {
                long l4 = l3 = bb ^ 0x9DFAC5E6913L;
                l2 = l4 ^ 0x634EEA1F212AL;
                long l5 = l4 ^ 0x456DDA6D33B4L;
                l = l4 ^ 0x73C17C407F83L;
                CallSite callSite = ZkmStringPool.a("r", (long)681883589762852040L, (long)l3);
                
                elytraFly = this;
                if (callSite != false) break block5;
            
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                if (ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)695205770593135416L, (long)l3) != false) break block6;
                return;
            }
            elytraFly = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = singletonHolder2;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)827714998861727837L, (long)l3), (Object)objectArray2, (long)772289645348257758L, (long)l3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(ClientComponent8 clientComponent8) {
        ElytraFly elytraFly;
        long l;
        long l2;
        long l3;
        block5: {
            block6: {
                long l4 = l3 = bb ^ 0x2E7EFFA74BA1L;
                l2 = l4 ^ 0x45C79690E2BEL;
                long l5 = l4 ^ 0x62CC89941106L;
                l = l4 ^ 0x54602FB95D31L;
                CallSite callSite = ZkmStringPool.a("r", (long)3153837101359990394L, (long)l3);
                
                elytraFly = this;
                if (callSite != false) break block5;
            
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                if (ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)3105225716878821770L, (long)l3) != false) break block6;
                return;
            }
            elytraFly = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = clientComponent8;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)elytraFly, (Object)objectArray, (long)3012492288918268655L, (long)l3), (Object)objectArray2, (long)3009277795646924737L, (long)l3);
    }

    @EventHandler(priority=400)
    public void a(BooleanState booleanState) {
        boolean bl;
        long l;
        long l2;
        long l3;
        block5: {
            block6: {
                long l4 = l3 = bb ^ 0x223768215922L;
                long l5 = l4 ^ 0x4C56BDA3F3CEL;
                l2 = l4 ^ 0x1E6DB2D3A119L;
                l = l4 ^ 0x5829B83F4FB2L;
                CallSite callSite = ZkmStringPool.a("r", (long)4276931029683082812L, (long)l3);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                bl = ClientComponent80.a(objectArray);
                if (callSite == false) break block5;
                if (bl) break block6;
            
                return;
            }
            bl = ElytraFly.l.player.isFallFlying();
        }
        
        if (bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = booleanState;
            ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4273222869625190508L, (long)l3), (Object)objectArray2, (long)4085626228354039435L, (long)l3);
        }
    
    }

    @EventHandler
    public void a(KeyRepeatState keyRepeatState) {
        long l;
        long l2 = l = bb ^ 0x7A6D041D819CL;
        long l3 = l2 ^ 0x2B8DD87D6407L;
        long l4 = l2 ^ 0x73D403970CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = keyRepeatState;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2021041093488320302L, (long)l), (Object)objectArray2, (long)-2157874046722453740L, (long)l);
    }

    public NoFloorHelper a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x74187ADCF40CL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this;
        objectArray2[0] = l2;
        return (NoFloorHelper)((Object)ZkmStringPool.a("\u00fd", (Object)((Object)CreativeControlMode.Recast), (Object)objectArray2, (long)2485627337106625696L, (long)l));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean e(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                long l2 = l = bb ^ l;
                long l3 = l2 ^ 0x5D0A69FCD362L;
                long l4 = l2 ^ 0x34E52638CDA8L;
                callSite = ZkmStringPool.a("r", (long)-5097834190773382106L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-4948442299055566130L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l3;
                object = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)x, (Object)objectArray2, (long)-5091348774973719946L, (long)l), (Object)objectArray3, (long)-5072641256821149746L, (long)l);
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    public static boolean f(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x2B2BE9CA17CL;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        bl = ZkmStringPool.a("\u00fd", (Object)x, (Object)objectArray2, (long)-8643561524034740672L, (long)l) == CreativeControlMode.Recast;
    
        return bl;
    }

    public static boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x6CD90A35B2D5L;
        long l4 = l2 ^ 0x67514FAC9B12L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)x, (Object)objectArray2, (long)-2404460422965399073L, (long)l), (Object)objectArray3, (long)-2466811667633307165L, (long)l);
    }

    public static float a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x6C8B04A4A5L;
        long l4 = l2 ^ 0x4696AB582099L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = Float.valueOf(f);
        objectArray3[0] = l3;
        return (float)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)x, (Object)objectArray2, (long)7289782140799928916L, (long)l), (Object)objectArray3, (long)7389030254821408444L, (long)l);
    }

    public static void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x49CA2D298827L;
        long l4 = l2 ^ 0x49CF973D0E0FL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = 0.0;
        objectArray3[1] = d;
        objectArray3[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)x, (Object)objectArray2, (long)-3633123523877379350L, (long)l), (Object)objectArray3, (long)-3648354844777268567L, (long)l);
    }

    static {
        bb = 55168134309620L;
        fb = new HashMap(13);
        x = new ElytraFly();
        ax = false;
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

