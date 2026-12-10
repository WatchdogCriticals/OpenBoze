/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.ContainerEventHandler
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 */
package dev.boze.client.gui.components;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.api.BozeInstance;
import dev.boze.api.addon.AddonModule;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.command.commands.DebugCommand;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.components.ClientComponent116;
import dev.boze.client.gui.components.ClientComponent117;
import dev.boze.client.gui.components.ClientComponent122;
import dev.boze.client.gui.components.ClientComponent127;
import dev.boze.client.gui.components.ClientComponent129;
import dev.boze.client.gui.components.ClientComponent135;
import dev.boze.client.gui.components.ClientComponent138;
import dev.boze.client.gui.components.ClientComponent141;
import dev.boze.client.gui.components.ClientComponent143;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent146;
import dev.boze.client.gui.components.ClientComponent154;
import dev.boze.client.gui.components.ClientComponent48;
import dev.boze.client.gui.components.ClientComponent85;
import dev.boze.client.gui.components.ClientComponent98;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Accounts;
import dev.boze.client.systems.modules.client.Baritone;
import dev.boze.client.systems.modules.client.BreakReminder;
import dev.boze.client.systems.modules.client.Chat;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.systems.modules.client.Configs;
import dev.boze.client.systems.modules.client.DiscordPresence;
import dev.boze.client.systems.modules.client.Fonts;
import dev.boze.client.systems.modules.client.Friends;
import dev.boze.client.systems.modules.client.Gui;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.client.IRC;
import dev.boze.client.systems.modules.client.Macros;
import dev.boze.client.systems.modules.client.Media;
import dev.boze.client.systems.modules.client.Notifications;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.client.Playtime;
import dev.boze.client.systems.modules.client.Proxies;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.AntiPhase;
import dev.boze.client.systems.modules.combat.AttributeSwap;
import dev.boze.client.systems.modules.combat.Aura;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.combat.AutoMend;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.systems.modules.combat.AutoTrap;
import dev.boze.client.systems.modules.combat.AutoWeb;
import dev.boze.client.systems.modules.combat.BackTrack;
import dev.boze.client.systems.modules.combat.Blower;
import dev.boze.client.systems.modules.combat.BowAim;
import dev.boze.client.systems.modules.combat.BowSpam;
import dev.boze.client.systems.modules.combat.ChorusPostpone;
import dev.boze.client.systems.modules.combat.CrawlTrap;
import dev.boze.client.systems.modules.combat.Criticals;
import dev.boze.client.systems.modules.combat.DoubleHand;
import dev.boze.client.systems.modules.combat.ElytraMace;
import dev.boze.client.systems.modules.combat.FakeLag;
import dev.boze.client.systems.modules.combat.FastProjectile;
import dev.boze.client.systems.modules.combat.GodMode;
import dev.boze.client.systems.modules.combat.Hitboxes;
import dev.boze.client.systems.modules.combat.HoleFill;
import dev.boze.client.systems.modules.combat.KeepSprint;
import dev.boze.client.systems.modules.combat.MaceDTap;
import dev.boze.client.systems.modules.combat.Offhand;
import dev.boze.client.systems.modules.combat.PearlPhase;
import dev.boze.client.systems.modules.combat.PingBypass;
import dev.boze.client.systems.modules.combat.Reach;
import dev.boze.client.systems.modules.combat.SelfBow;
import dev.boze.client.systems.modules.combat.SelfFill;
import dev.boze.client.systems.modules.combat.SelfTrap;
import dev.boze.client.systems.modules.combat.SpearLunge;
import dev.boze.client.systems.modules.combat.StickyTargets;
import dev.boze.client.systems.modules.combat.Surround;
import dev.boze.client.systems.modules.hud.ArrayList;
import dev.boze.client.systems.modules.hud.Binds;
import dev.boze.client.systems.modules.hud.Coordinates;
import dev.boze.client.systems.modules.legit.AimAssist;
import dev.boze.client.systems.modules.legit.AnchorTrigger;
import dev.boze.client.systems.modules.legit.AntiBots;
import dev.boze.client.systems.modules.legit.AntiTrack;
import dev.boze.client.systems.modules.legit.AutoBlock;
import dev.boze.client.systems.modules.legit.AutoBridge;
import dev.boze.client.systems.modules.legit.AutoClicker;
import dev.boze.client.systems.modules.legit.AutoHop;
import dev.boze.client.systems.modules.legit.AutoMace;
import dev.boze.client.systems.modules.legit.ChestStealer;
import dev.boze.client.systems.modules.legit.CrystalAssist;
import dev.boze.client.systems.modules.legit.CrystalOptimizer;
import dev.boze.client.systems.modules.legit.CrystalTrigger;
import dev.boze.client.systems.modules.legit.Dodge;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.legit.JumpReset;
import dev.boze.client.systems.modules.legit.MurderMystery;
import dev.boze.client.systems.modules.legit.NoMissDelay;
import dev.boze.client.systems.modules.legit.PearlCatch;
import dev.boze.client.systems.modules.legit.ReachDetector;
import dev.boze.client.systems.modules.legit.ShieldTrigger;
import dev.boze.client.systems.modules.legit.SlowDown;
import dev.boze.client.systems.modules.legit.Teams;
import dev.boze.client.systems.modules.legit.ThrowPot;
import dev.boze.client.systems.modules.legit.Trigger;
import dev.boze.client.systems.modules.legit.WTap;
import dev.boze.client.systems.modules.misc.AirPlace;
import dev.boze.client.systems.modules.misc.AntiAFK;
import dev.boze.client.systems.modules.misc.AntiAim;
import dev.boze.client.systems.modules.misc.AntiHunger;
import dev.boze.client.systems.modules.misc.Armor;
import dev.boze.client.systems.modules.misc.AutoArmor;
import dev.boze.client.systems.modules.misc.AutoCraft;
import dev.boze.client.systems.modules.misc.AutoDisconnect;
import dev.boze.client.systems.modules.misc.AutoEat;
import dev.boze.client.systems.modules.misc.AutoFish;
import dev.boze.client.systems.modules.misc.AutoMount;
import dev.boze.client.systems.modules.misc.AutoReconnect;
import dev.boze.client.systems.modules.misc.AutoRespawn;
import dev.boze.client.systems.modules.misc.AutoSign;
import dev.boze.client.systems.modules.misc.AutoTool;
import dev.boze.client.systems.modules.misc.AutoUpgrade;
import dev.boze.client.systems.modules.misc.BetterTab;
import dev.boze.client.systems.modules.misc.Biome;
import dev.boze.client.systems.modules.misc.CPS;
import dev.boze.client.systems.modules.misc.ChestCount;
import dev.boze.client.systems.modules.misc.ClientPackets;
import dev.boze.client.systems.modules.misc.ClientSpoof;
import dev.boze.client.systems.modules.misc.Clock;
import dev.boze.client.systems.modules.misc.CrystalSpeed;
import dev.boze.client.systems.modules.misc.Crystals;
import dev.boze.client.systems.modules.misc.Direction;
import dev.boze.client.systems.modules.misc.Durability;
import dev.boze.client.systems.modules.misc.Effects;
import dev.boze.client.systems.modules.misc.Exp;
import dev.boze.client.systems.modules.misc.Extinguish;
import dev.boze.client.systems.modules.misc.ExtraChat;
import dev.boze.client.systems.modules.misc.FPS;
import dev.boze.client.systems.modules.misc.FakePlayer;
import dev.boze.client.systems.modules.misc.FastLatency;
import dev.boze.client.systems.modules.misc.FastUse;
import dev.boze.client.systems.modules.misc.Framerate;
import dev.boze.client.systems.modules.misc.GApples;
import dev.boze.client.systems.modules.misc.HP;
import dev.boze.client.systems.modules.misc.Health;
import dev.boze.client.systems.modules.misc.Hunger;
import dev.boze.client.systems.modules.misc.InvCleaner;
import dev.boze.client.systems.modules.misc.Inventory;
import dev.boze.client.systems.modules.misc.InventoryTweaks;
import dev.boze.client.systems.modules.misc.ItemRadar;
import dev.boze.client.systems.modules.misc.KCA;
import dev.boze.client.systems.modules.misc.Lag;
import dev.boze.client.systems.modules.misc.Latency;
import dev.boze.client.systems.modules.misc.MCA;
import dev.boze.client.systems.modules.misc.MiningTweaks;
import dev.boze.client.systems.modules.misc.Motion;
import dev.boze.client.systems.modules.misc.MultiTask;
import dev.boze.client.systems.modules.misc.NoEntityTrace;
import dev.boze.client.systems.modules.misc.NoGhostBlocks;
import dev.boze.client.systems.modules.misc.NoJumpDelay;
import dev.boze.client.systems.modules.misc.NoRotate;
import dev.boze.client.systems.modules.misc.Nuker;
import dev.boze.client.systems.modules.misc.Octopus;
import dev.boze.client.systems.modules.misc.OnlineTime;
import dev.boze.client.systems.modules.misc.PacketCanceller;
import dev.boze.client.systems.modules.misc.PacketLogger;
import dev.boze.client.systems.modules.misc.PauseBaritone;
import dev.boze.client.systems.modules.misc.Ping;
import dev.boze.client.systems.modules.misc.PingSpoof;
import dev.boze.client.systems.modules.misc.Pitch;
import dev.boze.client.systems.modules.misc.PlayerCount;
import dev.boze.client.systems.modules.misc.Pops;
import dev.boze.client.systems.modules.misc.PortalGodMode;
import dev.boze.client.systems.modules.misc.Radar;
import dev.boze.client.systems.modules.misc.ReGear;
import dev.boze.client.systems.modules.misc.Replenish;
import dev.boze.client.systems.modules.misc.RotationLock;
import dev.boze.client.systems.modules.misc.Saturation;
import dev.boze.client.systems.modules.misc.Scaffold;
import dev.boze.client.systems.modules.misc.ServerPackets;
import dev.boze.client.systems.modules.misc.SignRadar;
import dev.boze.client.systems.modules.misc.SkinBlinker;
import dev.boze.client.systems.modules.misc.SmartMiner;
import dev.boze.client.systems.modules.misc.SoundFX;
import dev.boze.client.systems.modules.misc.Spammer;
import dev.boze.client.systems.modules.misc.Speedometer;
import dev.boze.client.systems.modules.misc.Swing;
import dev.boze.client.systems.modules.misc.TPS;
import dev.boze.client.systems.modules.misc.Target;
import dev.boze.client.systems.modules.misc.TextRadar;
import dev.boze.client.systems.modules.misc.Timer;
import dev.boze.client.systems.modules.misc.Totems;
import dev.boze.client.systems.modules.misc.WallInteract;
import dev.boze.client.systems.modules.misc.Watermark;
import dev.boze.client.systems.modules.misc.Welcomer;
import dev.boze.client.systems.modules.misc.XCarry;
import dev.boze.client.systems.modules.misc.Yaw;
import dev.boze.client.systems.modules.movement.AntiLevitation;
import dev.boze.client.systems.modules.movement.AntiVoid;
import dev.boze.client.systems.modules.movement.AutoPilot;
import dev.boze.client.systems.modules.movement.AutoWalk;
import dev.boze.client.systems.modules.movement.AvoidUnloaded;
import dev.boze.client.systems.modules.movement.BoatFly;
import dev.boze.client.systems.modules.movement.ClickFly;
import dev.boze.client.systems.modules.movement.ClickTP;
import dev.boze.client.systems.modules.movement.ElytraBoost;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.systems.modules.movement.FastFall;
import dev.boze.client.systems.modules.movement.FastSwim;
import dev.boze.client.systems.modules.movement.Flight;
import dev.boze.client.systems.modules.movement.GrimDisabler;
import dev.boze.client.systems.modules.movement.HitBoxClip;
import dev.boze.client.systems.modules.movement.HoleTP;
import dev.boze.client.systems.modules.movement.IceSpeed;
import dev.boze.client.systems.modules.movement.Jesus;
import dev.boze.client.systems.modules.movement.LongJump;
import dev.boze.client.systems.modules.movement.NoFall;
import dev.boze.client.systems.modules.movement.NoSlow;
import dev.boze.client.systems.modules.movement.NoSwimPose;
import dev.boze.client.systems.modules.movement.NullBinds;
import dev.boze.client.systems.modules.movement.PacketFly;
import dev.boze.client.systems.modules.movement.Parkour;
import dev.boze.client.systems.modules.movement.RidingTweaks;
import dev.boze.client.systems.modules.movement.RocketTweaks;
import dev.boze.client.systems.modules.movement.SafeWalk;
import dev.boze.client.systems.modules.movement.Speed;
import dev.boze.client.systems.modules.movement.Sprint;
import dev.boze.client.systems.modules.movement.Step;
import dev.boze.client.systems.modules.movement.TickShift;
import dev.boze.client.systems.modules.movement.TridentPlus;
import dev.boze.client.systems.modules.movement.Velocity;
import dev.boze.client.systems.modules.render.BlockHighlight;
import dev.boze.client.systems.modules.render.Breadcrumbs;
import dev.boze.client.systems.modules.render.BreakHighlight;
import dev.boze.client.systems.modules.render.CameraClip;
import dev.boze.client.systems.modules.render.Chams;
import dev.boze.client.systems.modules.render.Crosshair;
import dev.boze.client.systems.modules.render.ESP;
import dev.boze.client.systems.modules.render.FreeLook;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.systems.modules.render.FullBright;
import dev.boze.client.systems.modules.render.HandTweaks;
import dev.boze.client.systems.modules.render.Holes;
import dev.boze.client.systems.modules.render.LogoutSpots;
import dev.boze.client.systems.modules.render.MotionCamera;
import dev.boze.client.systems.modules.render.Nametags;
import dev.boze.client.systems.modules.render.NewChunks;
import dev.boze.client.systems.modules.render.NoRender;
import dev.boze.client.systems.modules.render.OldPotions;
import dev.boze.client.systems.modules.render.PhaseDirections;
import dev.boze.client.systems.modules.render.PopChams;
import dev.boze.client.systems.modules.render.ReachCircles;
import dev.boze.client.systems.modules.render.Search;
import dev.boze.client.systems.modules.render.Shader;
import dev.boze.client.systems.modules.render.Spawners;
import dev.boze.client.systems.modules.render.Storages;
import dev.boze.client.systems.modules.render.Tooltips;
import dev.boze.client.systems.modules.render.Tracers;
import dev.boze.client.systems.modules.render.Trails;
import dev.boze.client.systems.modules.render.Trajectories;
import dev.boze.client.systems.modules.render.Tunnels;
import dev.boze.client.systems.modules.render.ViewModel;
import dev.boze.client.systems.modules.render.ViewTweaks;
import dev.boze.client.systems.modules.render.Waypoints;
import dev.boze.client.systems.modules.render.WorldESP;
import dev.boze.client.systems.modules.render.WorldTweaks;
import dev.boze.client.systems.modules.render.XRay;
import dev.boze.client.systems.modules.render.Zoom;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.ISO88591PacketHelper;
import dev.boze.client.utils.ModeModuleHelper;
import dev.boze.client.utils.PacketHelper10;
import dev.boze.client.utils.UserAgentFileHelper;
import dev.boze.client.utils.access.ClientAccessor14;
import dev.boze.client.utils.access.ClientAccessor3;
import dev.boze.client.utils.access.ClientAccessor6;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.ClientData16;
import dev.boze.client.utils.data.CollectionHolder;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.DoubleState3;
import dev.boze.client.utils.state.DoubleState4;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.ModuleState;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.ContainerEventHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent45
implements ClientAccessor3,
ClientAccessor6,
MinecraftAccessor,
ClientAccessor14 {
    public final List a = new java.util.ArrayList();
    private final List b = new java.util.ArrayList();
    public ClientComponent48 c;
    public ClientComponent122 d;
    public ClientComponent135 e;
    private static final long f = 117832368184860L;
    private static final Map i = new HashMap(13);
    private static final long j;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        ClientComponent45 clientComponent45;
        CallSite callSite;
        long l;
        block22: {
            boolean bl;
            long l2;
            long l3;
            block20: {
                block21: {
                    l = (Long)objectArray[0];
                    long l4 = l = f ^ l;
                    l3 = l4 ^ 0x10DE63CA2A86L;
                    l2 = l4 ^ 0x228521986B5EL;
                    CallSite callSite2 = ZkmStringPool.a("r", (long)7345574927799381225L, (long)l);
                    Bootstrap.a.debug("<UNRESOLVED_ZKM_STRING:dev/boze/client/od.a>");
                    callSite = callSite2;
                    
                    bl = BaritoneBlockHelper.a();
                    if (callSite != false) break block20;
                
                    {
                        if (!bl) break block21;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l2;
                    objectArray2[0] = Baritone.x;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7172595973819493530L, (long)l);
                }
                
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l2;
                objectArray3[0] = AttributeSwap.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)7172595973819493530L, (long)l);
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l2;
                objectArray4[0] = Aura.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)7172595973819493530L, (long)l);
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l2;
                objectArray5[0] = AutoMine.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)7172595973819493530L, (long)l);
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = l2;
                objectArray6[0] = AutoCrystal.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)7172595973819493530L, (long)l);
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = l2;
                objectArray7[0] = PearlPhase.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)7172595973819493530L, (long)l);
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = l2;
                objectArray8[0] = PingBypass.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)7172595973819493530L, (long)l);
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = l2;
                objectArray9[0] = AutoWeb.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)7172595973819493530L, (long)l);
                Object[] objectArray10 = new Object[2];
                objectArray10[1] = l2;
                objectArray10[0] = BackTrack.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray10, (long)7172595973819493530L, (long)l);
                Object[] objectArray11 = new Object[2];
                objectArray11[1] = l2;
                objectArray11[0] = Blower.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)7172595973819493530L, (long)l);
                Object[] objectArray12 = new Object[2];
                objectArray12[1] = l2;
                objectArray12[0] = AutoArmor.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray12, (long)7172595973819493530L, (long)l);
                Object[] objectArray13 = new Object[2];
                objectArray13[1] = l2;
                objectArray13[0] = Offhand.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray13, (long)7172595973819493530L, (long)l);
                Object[] objectArray14 = new Object[2];
                objectArray14[1] = l2;
                objectArray14[0] = AutoTrap.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)7172595973819493530L, (long)l);
                Object[] objectArray15 = new Object[2];
                objectArray15[1] = l2;
                objectArray15[0] = AutoMend.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray15, (long)7172595973819493530L, (long)l);
                Object[] objectArray16 = new Object[2];
                objectArray16[1] = l2;
                objectArray16[0] = BowAim.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray16, (long)7172595973819493530L, (long)l);
                Object[] objectArray17 = new Object[2];
                objectArray17[1] = l2;
                objectArray17[0] = BowSpam.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray17, (long)7172595973819493530L, (long)l);
                Object[] objectArray18 = new Object[2];
                objectArray18[1] = l2;
                objectArray18[0] = ChorusPostpone.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray18, (long)7172595973819493530L, (long)l);
                Object[] objectArray19 = new Object[2];
                objectArray19[1] = l2;
                objectArray19[0] = Criticals.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray19, (long)7172595973819493530L, (long)l);
                Object[] objectArray20 = new Object[2];
                objectArray20[1] = l2;
                objectArray20[0] = DoubleHand.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray20, (long)7172595973819493530L, (long)l);
                Object[] objectArray21 = new Object[2];
                objectArray21[1] = l2;
                objectArray21[0] = FakeLag.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray21, (long)7172595973819493530L, (long)l);
                Object[] objectArray22 = new Object[2];
                objectArray22[1] = l2;
                objectArray22[0] = FastProjectile.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray22, (long)7172595973819493530L, (long)l);
                Object[] objectArray23 = new Object[2];
                objectArray23[1] = l2;
                objectArray23[0] = GodMode.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray23, (long)7172595973819493530L, (long)l);
                Object[] objectArray24 = new Object[2];
                objectArray24[1] = l2;
                objectArray24[0] = Hitboxes.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray24, (long)7172595973819493530L, (long)l);
                Object[] objectArray25 = new Object[2];
                objectArray25[1] = l2;
                objectArray25[0] = HoleFill.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray25, (long)7172595973819493530L, (long)l);
                Object[] objectArray26 = new Object[2];
                objectArray26[1] = l2;
                objectArray26[0] = KeepSprint.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray26, (long)7172595973819493530L, (long)l);
                Object[] objectArray27 = new Object[2];
                objectArray27[1] = l2;
                objectArray27[0] = MaceDTap.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray27, (long)7172595973819493530L, (long)l);
                Object[] objectArray28 = new Object[2];
                objectArray28[1] = l2;
                objectArray28[0] = ElytraMace.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray28, (long)7172595973819493530L, (long)l);
                Object[] objectArray29 = new Object[2];
                objectArray29[1] = l2;
                objectArray29[0] = SpearLunge.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray29, (long)7172595973819493530L, (long)l);
                Object[] objectArray30 = new Object[2];
                objectArray30[1] = l2;
                objectArray30[0] = Reach.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray30, (long)7172595973819493530L, (long)l);
                Object[] objectArray31 = new Object[2];
                objectArray31[1] = l2;
                objectArray31[0] = SelfBow.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray31, (long)7172595973819493530L, (long)l);
                Object[] objectArray32 = new Object[2];
                objectArray32[1] = l2;
                objectArray32[0] = SelfFill.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray32, (long)7172595973819493530L, (long)l);
                Object[] objectArray33 = new Object[2];
                objectArray33[1] = l2;
                objectArray33[0] = SelfTrap.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray33, (long)7172595973819493530L, (long)l);
                Object[] objectArray34 = new Object[2];
                objectArray34[1] = l2;
                objectArray34[0] = Surround.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray34, (long)7172595973819493530L, (long)l);
                Object[] objectArray35 = new Object[2];
                objectArray35[1] = l2;
                objectArray35[0] = CrawlTrap.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray35, (long)7172595973819493530L, (long)l);
                Object[] objectArray36 = new Object[2];
                objectArray36[1] = l2;
                objectArray36[0] = AntiPhase.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray36, (long)7172595973819493530L, (long)l);
                Object[] objectArray37 = new Object[2];
                objectArray37[1] = l2;
                objectArray37[0] = StickyTargets.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray37, (long)7172595973819493530L, (long)l);
                this.d = new ClientComponent122();
                Bootstrap.d.subscribe(this.d);
                Bootstrap.d.subscribe(ClientComponent117.a);
                Object[] objectArray38 = new Object[2];
                objectArray38[1] = l2;
                objectArray38[0] = AntiLevitation.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray38, (long)7172595973819493530L, (long)l);
                Object[] objectArray39 = new Object[2];
                objectArray39[1] = l2;
                objectArray39[0] = AntiVoid.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray39, (long)7172595973819493530L, (long)l);
                Object[] objectArray40 = new Object[2];
                objectArray40[1] = l2;
                objectArray40[0] = AutoPilot.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray40, (long)7172595973819493530L, (long)l);
                Object[] objectArray41 = new Object[2];
                objectArray41[1] = l2;
                objectArray41[0] = AvoidUnloaded.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray41, (long)7172595973819493530L, (long)l);
                Object[] objectArray42 = new Object[2];
                objectArray42[1] = l2;
                objectArray42[0] = AutoWalk.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray42, (long)7172595973819493530L, (long)l);
                Object[] objectArray43 = new Object[2];
                objectArray43[1] = l2;
                objectArray43[0] = BoatFly.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray43, (long)7172595973819493530L, (long)l);
                Object[] objectArray44 = new Object[2];
                objectArray44[1] = l2;
                objectArray44[0] = GrimDisabler.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray44, (long)7172595973819493530L, (long)l);
                Object[] objectArray45 = new Object[2];
                objectArray45[1] = l2;
                objectArray45[0] = ClickFly.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray45, (long)7172595973819493530L, (long)l);
                Object[] objectArray46 = new Object[2];
                objectArray46[1] = l2;
                objectArray46[0] = ClickTP.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray46, (long)7172595973819493530L, (long)l);
                Object[] objectArray47 = new Object[2];
                objectArray47[1] = l2;
                objectArray47[0] = ElytraBoost.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray47, (long)7172595973819493530L, (long)l);
                Object[] objectArray48 = new Object[2];
                objectArray48[1] = l2;
                objectArray48[0] = ElytraFly.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray48, (long)7172595973819493530L, (long)l);
                Object[] objectArray49 = new Object[2];
                objectArray49[1] = l2;
                objectArray49[0] = RidingTweaks.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray49, (long)7172595973819493530L, (long)l);
                Object[] objectArray50 = new Object[2];
                objectArray50[1] = l2;
                objectArray50[0] = RocketTweaks.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray50, (long)7172595973819493530L, (long)l);
                Object[] objectArray51 = new Object[2];
                objectArray51[1] = l2;
                objectArray51[0] = FastFall.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray51, (long)7172595973819493530L, (long)l);
                Object[] objectArray52 = new Object[2];
                objectArray52[1] = l2;
                objectArray52[0] = FastSwim.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray52, (long)7172595973819493530L, (long)l);
                Object[] objectArray53 = new Object[2];
                objectArray53[1] = l2;
                objectArray53[0] = Flight.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray53, (long)7172595973819493530L, (long)l);
                Object[] objectArray54 = new Object[2];
                objectArray54[1] = l2;
                objectArray54[0] = HoleTP.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray54, (long)7172595973819493530L, (long)l);
                Object[] objectArray55 = new Object[2];
                objectArray55[1] = l2;
                objectArray55[0] = HitBoxClip.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray55, (long)7172595973819493530L, (long)l);
                Object[] objectArray56 = new Object[2];
                objectArray56[1] = l2;
                objectArray56[0] = IceSpeed.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray56, (long)7172595973819493530L, (long)l);
                Object[] objectArray57 = new Object[2];
                objectArray57[1] = l2;
                objectArray57[0] = Jesus.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray57, (long)7172595973819493530L, (long)l);
                Object[] objectArray58 = new Object[2];
                objectArray58[1] = l2;
                objectArray58[0] = LongJump.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray58, (long)7172595973819493530L, (long)l);
                Object[] objectArray59 = new Object[2];
                objectArray59[1] = l2;
                objectArray59[0] = NoFall.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray59, (long)7172595973819493530L, (long)l);
                Object[] objectArray60 = new Object[2];
                objectArray60[1] = l2;
                objectArray60[0] = NoSlow.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray60, (long)7172595973819493530L, (long)l);
                Object[] objectArray61 = new Object[2];
                objectArray61[1] = l2;
                objectArray61[0] = NoSwimPose.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray61, (long)7172595973819493530L, (long)l);
                Object[] objectArray62 = new Object[2];
                objectArray62[1] = l2;
                objectArray62[0] = NullBinds.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray62, (long)7172595973819493530L, (long)l);
                Object[] objectArray63 = new Object[2];
                objectArray63[1] = l2;
                objectArray63[0] = PacketFly.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray63, (long)7172595973819493530L, (long)l);
                Object[] objectArray64 = new Object[2];
                objectArray64[1] = l2;
                objectArray64[0] = Parkour.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray64, (long)7172595973819493530L, (long)l);
                Object[] objectArray65 = new Object[2];
                objectArray65[1] = l2;
                objectArray65[0] = SafeWalk.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray65, (long)7172595973819493530L, (long)l);
                Object[] objectArray66 = new Object[2];
                objectArray66[1] = l2;
                objectArray66[0] = Speed.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray66, (long)7172595973819493530L, (long)l);
                Object[] objectArray67 = new Object[2];
                objectArray67[1] = l2;
                objectArray67[0] = Sprint.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray67, (long)7172595973819493530L, (long)l);
                Object[] objectArray68 = new Object[2];
                objectArray68[1] = l2;
                objectArray68[0] = Step.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray68, (long)7172595973819493530L, (long)l);
                Object[] objectArray69 = new Object[2];
                objectArray69[1] = l2;
                objectArray69[0] = TickShift.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray69, (long)7172595973819493530L, (long)l);
                Object[] objectArray70 = new Object[2];
                objectArray70[1] = l2;
                objectArray70[0] = TridentPlus.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray70, (long)7172595973819493530L, (long)l);
                Object[] objectArray71 = new Object[2];
                objectArray71[1] = l2;
                objectArray71[0] = Velocity.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray71, (long)7172595973819493530L, (long)l);
                Object[] objectArray72 = new Object[2];
                objectArray72[1] = l2;
                objectArray72[0] = AirPlace.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray72, (long)7172595973819493530L, (long)l);
                Object[] objectArray73 = new Object[2];
                objectArray73[1] = l2;
                objectArray73[0] = AntiAFK.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray73, (long)7172595973819493530L, (long)l);
                Object[] objectArray74 = new Object[2];
                objectArray74[1] = l2;
                objectArray74[0] = AntiAim.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray74, (long)7172595973819493530L, (long)l);
                Object[] objectArray75 = new Object[2];
                objectArray75[1] = l2;
                objectArray75[0] = AntiHunger.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray75, (long)7172595973819493530L, (long)l);
                Object[] objectArray76 = new Object[2];
                objectArray76[1] = l2;
                objectArray76[0] = AutoCraft.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray76, (long)7172595973819493530L, (long)l);
                Object[] objectArray77 = new Object[2];
                objectArray77[1] = l2;
                objectArray77[0] = AutoDisconnect.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray77, (long)7172595973819493530L, (long)l);
                Object[] objectArray78 = new Object[2];
                objectArray78[1] = l2;
                objectArray78[0] = AutoEat.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray78, (long)7172595973819493530L, (long)l);
                Object[] objectArray79 = new Object[2];
                objectArray79[1] = l2;
                objectArray79[0] = AutoFish.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray79, (long)7172595973819493530L, (long)l);
                Object[] objectArray80 = new Object[2];
                objectArray80[1] = l2;
                objectArray80[0] = AutoMount.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray80, (long)7172595973819493530L, (long)l);
                Object[] objectArray81 = new Object[2];
                objectArray81[1] = l2;
                objectArray81[0] = AutoReconnect.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray81, (long)7172595973819493530L, (long)l);
                Object[] objectArray82 = new Object[2];
                objectArray82[1] = l2;
                objectArray82[0] = ReGear.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray82, (long)7172595973819493530L, (long)l);
                this.e = new ClientComponent135();
                Bootstrap.d.subscribe(this.e);
                Object[] objectArray83 = new Object[2];
                objectArray83[1] = l2;
                objectArray83[0] = AutoRespawn.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray83, (long)7172595973819493530L, (long)l);
                Bootstrap.d.subscribe(ClientComponent127.a);
                Object[] objectArray84 = new Object[2];
                objectArray84[1] = l2;
                objectArray84[0] = AutoSign.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray84, (long)7172595973819493530L, (long)l);
                Object[] objectArray85 = new Object[2];
                objectArray85[1] = l2;
                objectArray85[0] = AutoTool.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray85, (long)7172595973819493530L, (long)l);
                Object[] objectArray86 = new Object[2];
                objectArray86[1] = l2;
                objectArray86[0] = AutoUpgrade.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray86, (long)7172595973819493530L, (long)l);
                Object[] objectArray87 = new Object[2];
                objectArray87[1] = l2;
                objectArray87[0] = BetterTab.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray87, (long)7172595973819493530L, (long)l);
                Object[] objectArray88 = new Object[2];
                objectArray88[1] = l2;
                objectArray88[0] = Extinguish.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray88, (long)7172595973819493530L, (long)l);
                Object[] objectArray89 = new Object[2];
                objectArray89[1] = l2;
                objectArray89[0] = FakePlayer.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray89, (long)7172595973819493530L, (long)l);
                Object[] objectArray90 = new Object[2];
                objectArray90[1] = l2;
                objectArray90[0] = FastLatency.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray90, (long)7172595973819493530L, (long)l);
                Object[] objectArray91 = new Object[2];
                objectArray91[1] = l2;
                objectArray91[0] = FastUse.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray91, (long)7172595973819493530L, (long)l);
                Object[] objectArray92 = new Object[2];
                objectArray92[1] = l2;
                objectArray92[0] = InvCleaner.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray92, (long)7172595973819493530L, (long)l);
                Object[] objectArray93 = new Object[2];
                objectArray93[1] = l2;
                objectArray93[0] = InventoryTweaks.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray93, (long)7172595973819493530L, (long)l);
                Object[] objectArray94 = new Object[2];
                objectArray94[1] = l2;
                objectArray94[0] = KCA.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray94, (long)7172595973819493530L, (long)l);
                Object[] objectArray95 = new Object[2];
                objectArray95[1] = l2;
                objectArray95[0] = MCA.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray95, (long)7172595973819493530L, (long)l);
                Object[] objectArray96 = new Object[2];
                objectArray96[1] = l2;
                objectArray96[0] = MultiTask.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray96, (long)7172595973819493530L, (long)l);
                Object[] objectArray97 = new Object[2];
                objectArray97[1] = l2;
                objectArray97[0] = NoEntityTrace.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray97, (long)7172595973819493530L, (long)l);
                Object[] objectArray98 = new Object[2];
                objectArray98[1] = l2;
                objectArray98[0] = NoGhostBlocks.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray98, (long)7172595973819493530L, (long)l);
                Object[] objectArray99 = new Object[2];
                objectArray99[1] = l2;
                objectArray99[0] = NoJumpDelay.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray99, (long)7172595973819493530L, (long)l);
                Object[] objectArray100 = new Object[2];
                objectArray100[1] = l2;
                objectArray100[0] = MiningTweaks.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray100, (long)7172595973819493530L, (long)l);
                Object[] objectArray101 = new Object[2];
                objectArray101[1] = l2;
                objectArray101[0] = NoRotate.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray101, (long)7172595973819493530L, (long)l);
                Object[] objectArray102 = new Object[2];
                objectArray102[1] = l2;
                objectArray102[0] = Nuker.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray102, (long)7172595973819493530L, (long)l);
                Object[] objectArray103 = new Object[2];
                objectArray103[1] = l2;
                objectArray103[0] = Octopus.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray103, (long)7172595973819493530L, (long)l);
                Object[] objectArray104 = new Object[2];
                objectArray104[1] = l2;
                objectArray104[0] = PacketCanceller.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray104, (long)7172595973819493530L, (long)l);
                clientComponent45 = this;
                if (l < 0L) break block22;
                Object[] objectArray105 = new Object[2];
                objectArray105[1] = l2;
                objectArray105[0] = PacketLogger.x;
                ZkmStringPool.a("\u00fd", (Object)clientComponent45, (Object)objectArray105, (long)7172595973819493530L, (long)l);
                bl = BaritoneBlockHelper.a();
            
            }
            
            if (bl) {
                Object[] objectArray106 = new Object[2];
                objectArray106[1] = l2;
                objectArray106[0] = PauseBaritone.x;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray106, (long)7172595973819493530L, (long)l);
            }
        
            Object[] objectArray107 = new Object[2];
            objectArray107[1] = l2;
            objectArray107[0] = PingSpoof.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray107, (long)7172595973819493530L, (long)l);
            Object[] objectArray108 = new Object[2];
            objectArray108[1] = l2;
            objectArray108[0] = PortalGodMode.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray108, (long)7172595973819493530L, (long)l);
            Object[] objectArray109 = new Object[2];
            objectArray109[1] = l2;
            objectArray109[0] = Replenish.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray109, (long)7172595973819493530L, (long)l);
            Object[] objectArray110 = new Object[2];
            objectArray110[1] = l2;
            objectArray110[0] = RotationLock.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray110, (long)7172595973819493530L, (long)l);
            Object[] objectArray111 = new Object[2];
            objectArray111[1] = l2;
            objectArray111[0] = Scaffold.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray111, (long)7172595973819493530L, (long)l);
            Object[] objectArray112 = new Object[2];
            objectArray112[1] = l2;
            objectArray112[0] = SkinBlinker.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray112, (long)7172595973819493530L, (long)l);
            Object[] objectArray113 = new Object[2];
            objectArray113[1] = l2;
            objectArray113[0] = SmartMiner.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray113, (long)7172595973819493530L, (long)l);
            Object[] objectArray114 = new Object[2];
            objectArray114[1] = l2;
            objectArray114[0] = SoundFX.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray114, (long)7172595973819493530L, (long)l);
            Object[] objectArray115 = new Object[2];
            objectArray115[1] = l2;
            objectArray115[0] = Spammer.y;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray115, (long)7172595973819493530L, (long)l);
            Object[] objectArray116 = new Object[2];
            objectArray116[1] = l2;
            objectArray116[0] = Swing.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray116, (long)7172595973819493530L, (long)l);
            Object[] objectArray117 = new Object[2];
            objectArray117[1] = l2;
            objectArray117[0] = Timer.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray117, (long)7172595973819493530L, (long)l);
            Object[] objectArray118 = new Object[2];
            objectArray118[1] = l2;
            objectArray118[0] = WallInteract.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray118, (long)7172595973819493530L, (long)l);
            Object[] objectArray119 = new Object[2];
            objectArray119[1] = l2;
            objectArray119[0] = XCarry.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray119, (long)7172595973819493530L, (long)l);
            Object[] objectArray120 = new Object[2];
            objectArray120[1] = l2;
            objectArray120[0] = ViewTweaks.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray120, (long)7172595973819493530L, (long)l);
            Object[] objectArray121 = new Object[2];
            objectArray121[1] = l2;
            objectArray121[0] = BlockHighlight.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray121, (long)7172595973819493530L, (long)l);
            Object[] objectArray122 = new Object[2];
            objectArray122[1] = l2;
            objectArray122[0] = BreakHighlight.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray122, (long)7172595973819493530L, (long)l);
            Object[] objectArray123 = new Object[2];
            objectArray123[1] = l2;
            objectArray123[0] = CameraClip.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray123, (long)7172595973819493530L, (long)l);
            Object[] objectArray124 = new Object[2];
            objectArray124[1] = l2;
            objectArray124[0] = Breadcrumbs.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray124, (long)7172595973819493530L, (long)l);
            Object[] objectArray125 = new Object[2];
            objectArray125[1] = l2;
            objectArray125[0] = Chams.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray125, (long)7172595973819493530L, (long)l);
            Object[] objectArray126 = new Object[2];
            objectArray126[1] = l2;
            objectArray126[0] = Crosshair.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray126, (long)7172595973819493530L, (long)l);
            Object[] objectArray127 = new Object[2];
            objectArray127[1] = l2;
            objectArray127[0] = WorldESP.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray127, (long)7172595973819493530L, (long)l);
            Object[] objectArray128 = new Object[2];
            objectArray128[1] = l2;
            objectArray128[0] = ExtraChat.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray128, (long)7172595973819493530L, (long)l);
            Object[] objectArray129 = new Object[2];
            objectArray129[1] = l2;
            objectArray129[0] = ESP.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray129, (long)7172595973819493530L, (long)l);
            Object[] objectArray130 = new Object[2];
            objectArray130[1] = l2;
            objectArray130[0] = Freecam.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray130, (long)7172595973819493530L, (long)l);
            Object[] objectArray131 = new Object[2];
            objectArray131[1] = l2;
            objectArray131[0] = FreeLook.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray131, (long)7172595973819493530L, (long)l);
            Object[] objectArray132 = new Object[2];
            objectArray132[1] = l2;
            objectArray132[0] = MotionCamera.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray132, (long)7172595973819493530L, (long)l);
            Object[] objectArray133 = new Object[2];
            objectArray133[1] = l2;
            objectArray133[0] = FullBright.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray133, (long)7172595973819493530L, (long)l);
            Object[] objectArray134 = new Object[2];
            objectArray134[1] = l2;
            objectArray134[0] = HandTweaks.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray134, (long)7172595973819493530L, (long)l);
            Object[] objectArray135 = new Object[2];
            objectArray135[1] = l2;
            objectArray135[0] = Holes.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray135, (long)7172595973819493530L, (long)l);
            Object[] objectArray136 = new Object[2];
            objectArray136[1] = l2;
            objectArray136[0] = LogoutSpots.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray136, (long)7172595973819493530L, (long)l);
            Object[] objectArray137 = new Object[2];
            objectArray137[1] = l2;
            objectArray137[0] = Nametags.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray137, (long)7172595973819493530L, (long)l);
            Object[] objectArray138 = new Object[2];
            objectArray138[1] = l2;
            objectArray138[0] = NewChunks.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray138, (long)7172595973819493530L, (long)l);
            Object[] objectArray139 = new Object[2];
            objectArray139[1] = l2;
            objectArray139[0] = NoRender.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray139, (long)7172595973819493530L, (long)l);
            Object[] objectArray140 = new Object[2];
            objectArray140[1] = l2;
            objectArray140[0] = OldPotions.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray140, (long)7172595973819493530L, (long)l);
            Object[] objectArray141 = new Object[2];
            objectArray141[1] = l2;
            objectArray141[0] = PhaseDirections.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray141, (long)7172595973819493530L, (long)l);
            Object[] objectArray142 = new Object[2];
            objectArray142[1] = l2;
            objectArray142[0] = PopChams.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray142, (long)7172595973819493530L, (long)l);
            Object[] objectArray143 = new Object[2];
            objectArray143[1] = l2;
            objectArray143[0] = ReachCircles.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray143, (long)7172595973819493530L, (long)l);
            Object[] objectArray144 = new Object[2];
            objectArray144[1] = l2;
            objectArray144[0] = Search.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray144, (long)7172595973819493530L, (long)l);
            Object[] objectArray145 = new Object[2];
            objectArray145[1] = l2;
            objectArray145[0] = Shader.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray145, (long)7172595973819493530L, (long)l);
            Object[] objectArray146 = new Object[2];
            objectArray146[1] = l2;
            objectArray146[0] = Storages.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray146, (long)7172595973819493530L, (long)l);
            Object[] objectArray147 = new Object[2];
            objectArray147[1] = l2;
            objectArray147[0] = WorldTweaks.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray147, (long)7172595973819493530L, (long)l);
            Object[] objectArray148 = new Object[2];
            objectArray148[1] = l2;
            objectArray148[0] = Tooltips.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray148, (long)7172595973819493530L, (long)l);
            Object[] objectArray149 = new Object[2];
            objectArray149[1] = l2;
            objectArray149[0] = Tracers.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray149, (long)7172595973819493530L, (long)l);
            Object[] objectArray150 = new Object[2];
            objectArray150[1] = l2;
            objectArray150[0] = Spawners.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray150, (long)7172595973819493530L, (long)l);
            Object[] objectArray151 = new Object[2];
            objectArray151[1] = l2;
            objectArray151[0] = Trails.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray151, (long)7172595973819493530L, (long)l);
            Object[] objectArray152 = new Object[2];
            objectArray152[1] = l2;
            objectArray152[0] = Trajectories.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray152, (long)7172595973819493530L, (long)l);
            Object[] objectArray153 = new Object[2];
            objectArray153[1] = l2;
            objectArray153[0] = Tunnels.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray153, (long)7172595973819493530L, (long)l);
            Object[] objectArray154 = new Object[2];
            objectArray154[1] = l2;
            objectArray154[0] = ViewModel.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray154, (long)7172595973819493530L, (long)l);
            Object[] objectArray155 = new Object[2];
            objectArray155[1] = l2;
            objectArray155[0] = XRay.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray155, (long)7172595973819493530L, (long)l);
            Object[] objectArray156 = new Object[2];
            objectArray156[1] = l2;
            objectArray156[0] = Zoom.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray156, (long)7172595973819493530L, (long)l);
            Object[] objectArray157 = new Object[2];
            objectArray157[1] = l2;
            objectArray157[0] = Accounts.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray157, (long)7172595973819493530L, (long)l);
            Object[] objectArray158 = new Object[2];
            objectArray158[1] = l2;
            objectArray158[0] = AntiCheat.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray158, (long)7172595973819493530L, (long)l);
            Object[] objectArray159 = new Object[2];
            objectArray159[1] = l2;
            objectArray159[0] = BreakReminder.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray159, (long)7172595973819493530L, (long)l);
            Object[] objectArray160 = new Object[2];
            objectArray160[1] = l2;
            objectArray160[0] = Chat.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray160, (long)7172595973819493530L, (long)l);
            Object[] objectArray161 = new Object[2];
            objectArray161[1] = l2;
            objectArray161[0] = IRC.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray161, (long)7172595973819493530L, (long)l);
            Object[] objectArray162 = new Object[1];
            objectArray162[0] = l3;
            UserAgentFileHelper.a(objectArray162);
            Object[] objectArray163 = new Object[2];
            objectArray163[1] = l2;
            objectArray163[0] = ClientSpoof.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray163, (long)7172595973819493530L, (long)l);
            Object[] objectArray164 = new Object[2];
            objectArray164[1] = l2;
            objectArray164[0] = Colors.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray164, (long)7172595973819493530L, (long)l);
            Object[] objectArray165 = new Object[2];
            objectArray165[1] = l2;
            objectArray165[0] = Fonts.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray165, (long)7172595973819493530L, (long)l);
            Object[] objectArray166 = new Object[2];
            objectArray166[1] = l2;
            objectArray166[0] = DiscordPresence.y;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray166, (long)7172595973819493530L, (long)l);
            Object[] objectArray167 = new Object[2];
            objectArray167[1] = l2;
            objectArray167[0] = Friends.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray167, (long)7172595973819493530L, (long)l);
            Object[] objectArray168 = new Object[2];
            objectArray168[1] = l2;
            objectArray168[0] = GhostRotations.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray168, (long)7172595973819493530L, (long)l);
            Object[] objectArray169 = new Object[2];
            objectArray169[1] = l2;
            objectArray169[0] = Gui.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray169, (long)7172595973819493530L, (long)l);
            Object[] objectArray170 = new Object[2];
            objectArray170[1] = l2;
            objectArray170[0] = HUD.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray170, (long)7172595973819493530L, (long)l);
            Object[] objectArray171 = new Object[2];
            objectArray171[1] = l2;
            objectArray171[0] = Macros.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray171, (long)7172595973819493530L, (long)l);
            Object[] objectArray172 = new Object[2];
            objectArray172[1] = l2;
            objectArray172[0] = Media.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray172, (long)7172595973819493530L, (long)l);
            Object[] objectArray173 = new Object[2];
            objectArray173[1] = l2;
            objectArray173[0] = Notifications.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray173, (long)7172595973819493530L, (long)l);
            Object[] objectArray174 = new Object[2];
            objectArray174[1] = l2;
            objectArray174[0] = Options.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray174, (long)7172595973819493530L, (long)l);
            Bootstrap.d.subscribe(Options.x);
            Object[] objectArray175 = new Object[2];
            objectArray175[1] = l2;
            objectArray175[0] = Playtime.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray175, (long)7172595973819493530L, (long)l);
            Object[] objectArray176 = new Object[2];
            objectArray176[1] = l2;
            objectArray176[0] = Configs.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray176, (long)7172595973819493530L, (long)l);
            Object[] objectArray177 = new Object[2];
            objectArray177[1] = l2;
            objectArray177[0] = Proxies.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray177, (long)7172595973819493530L, (long)l);
            Object[] objectArray178 = new Object[2];
            objectArray178[1] = l2;
            objectArray178[0] = Waypoints.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray178, (long)7172595973819493530L, (long)l);
            Object[] objectArray179 = new Object[2];
            objectArray179[1] = l2;
            objectArray179[0] = AimAssist.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray179, (long)7172595973819493530L, (long)l);
            Object[] objectArray180 = new Object[2];
            objectArray180[1] = l2;
            objectArray180[0] = AnchorTrigger.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray180, (long)7172595973819493530L, (long)l);
            Object[] objectArray181 = new Object[2];
            objectArray181[1] = l2;
            objectArray181[0] = AntiBots.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray181, (long)7172595973819493530L, (long)l);
            Object[] objectArray182 = new Object[2];
            objectArray182[1] = l2;
            objectArray182[0] = AntiTrack.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray182, (long)7172595973819493530L, (long)l);
            Object[] objectArray183 = new Object[2];
            objectArray183[1] = l2;
            objectArray183[0] = AutoBlock.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray183, (long)7172595973819493530L, (long)l);
            Object[] objectArray184 = new Object[2];
            objectArray184[1] = l2;
            objectArray184[0] = AutoBridge.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray184, (long)7172595973819493530L, (long)l);
            Object[] objectArray185 = new Object[2];
            objectArray185[1] = l2;
            objectArray185[0] = AutoClicker.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray185, (long)7172595973819493530L, (long)l);
            Object[] objectArray186 = new Object[2];
            objectArray186[1] = l2;
            objectArray186[0] = AutoHop.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray186, (long)7172595973819493530L, (long)l);
            Object[] objectArray187 = new Object[2];
            objectArray187[1] = l2;
            objectArray187[0] = AutoMace.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray187, (long)7172595973819493530L, (long)l);
            Object[] objectArray188 = new Object[2];
            objectArray188[1] = l2;
            objectArray188[0] = ChestStealer.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray188, (long)7172595973819493530L, (long)l);
            Object[] objectArray189 = new Object[2];
            objectArray189[1] = l2;
            objectArray189[0] = CrystalAssist.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray189, (long)7172595973819493530L, (long)l);
            Object[] objectArray190 = new Object[2];
            objectArray190[1] = l2;
            objectArray190[0] = CrystalOptimizer.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray190, (long)7172595973819493530L, (long)l);
            Object[] objectArray191 = new Object[2];
            objectArray191[1] = l2;
            objectArray191[0] = CrystalTrigger.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray191, (long)7172595973819493530L, (long)l);
            Object[] objectArray192 = new Object[2];
            objectArray192[1] = l2;
            objectArray192[0] = Dodge.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray192, (long)7172595973819493530L, (long)l);
            Object[] objectArray193 = new Object[2];
            objectArray193[1] = l2;
            objectArray193[0] = JumpReset.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray193, (long)7172595973819493530L, (long)l);
            Object[] objectArray194 = new Object[2];
            objectArray194[1] = l2;
            objectArray194[0] = MurderMystery.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray194, (long)7172595973819493530L, (long)l);
            Object[] objectArray195 = new Object[2];
            objectArray195[1] = l2;
            objectArray195[0] = NoMissDelay.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray195, (long)7172595973819493530L, (long)l);
            Object[] objectArray196 = new Object[2];
            objectArray196[1] = l2;
            objectArray196[0] = PearlCatch.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray196, (long)7172595973819493530L, (long)l);
            Object[] objectArray197 = new Object[2];
            objectArray197[1] = l2;
            objectArray197[0] = ReachDetector.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray197, (long)7172595973819493530L, (long)l);
            Object[] objectArray198 = new Object[2];
            objectArray198[1] = l2;
            objectArray198[0] = ShieldTrigger.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray198, (long)7172595973819493530L, (long)l);
            Object[] objectArray199 = new Object[2];
            objectArray199[1] = l2;
            objectArray199[0] = SlowDown.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray199, (long)7172595973819493530L, (long)l);
            Object[] objectArray200 = new Object[2];
            objectArray200[1] = l2;
            objectArray200[0] = Teams.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray200, (long)7172595973819493530L, (long)l);
            Object[] objectArray201 = new Object[2];
            objectArray201[1] = l2;
            objectArray201[0] = ThrowPot.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray201, (long)7172595973819493530L, (long)l);
            Object[] objectArray202 = new Object[2];
            objectArray202[1] = l2;
            objectArray202[0] = Trigger.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray202, (long)7172595973819493530L, (long)l);
            Object[] objectArray203 = new Object[2];
            objectArray203[1] = l2;
            objectArray203[0] = WTap.x;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray203, (long)7172595973819493530L, (long)l);
            Object[] objectArray204 = new Object[2];
            objectArray204[1] = l2;
            objectArray204[0] = Durability.U;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray204, (long)7172595973819493530L, (long)l);
            Object[] objectArray205 = new Object[2];
            objectArray205[1] = l2;
            objectArray205[0] = ClientPackets.U;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray205, (long)7172595973819493530L, (long)l);
            Object[] objectArray206 = new Object[2];
            objectArray206[1] = l2;
            objectArray206[0] = CrystalSpeed.U;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray206, (long)7172595973819493530L, (long)l);
            Object[] objectArray207 = new Object[2];
            objectArray207[1] = l2;
            objectArray207[0] = Framerate.U;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray207, (long)7172595973819493530L, (long)l);
            Object[] objectArray208 = new Object[2];
            objectArray208[1] = l2;
            objectArray208[0] = Health.U;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray208, (long)7172595973819493530L, (long)l);
            Object[] objectArray209 = new Object[2];
            objectArray209[1] = l2;
            objectArray209[0] = Latency.U;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray209, (long)7172595973819493530L, (long)l);
            Object[] objectArray210 = new Object[2];
            objectArray210[1] = l2;
            objectArray210[0] = Motion.U;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray210, (long)7172595973819493530L, (long)l);
            Object[] objectArray211 = new Object[2];
            objectArray211[1] = l2;
            objectArray211[0] = ServerPackets.U;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray211, (long)7172595973819493530L, (long)l);
            Object[] objectArray212 = new Object[2];
            objectArray212[1] = l2;
            objectArray212[0] = Armor.R;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray212, (long)7172595973819493530L, (long)l);
            Object[] objectArray213 = new Object[2];
            objectArray213[1] = l2;
            objectArray213[0] = ArrayList.V;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray213, (long)7172595973819493530L, (long)l);
            Object[] objectArray214 = new Object[2];
            objectArray214[1] = l2;
            objectArray214[0] = Biome.Q;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray214, (long)7172595973819493530L, (long)l);
            Object[] objectArray215 = new Object[2];
            objectArray215[1] = l2;
            objectArray215[0] = Binds.T;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray215, (long)7172595973819493530L, (long)l);
            Object[] objectArray216 = new Object[2];
            objectArray216[1] = l2;
            objectArray216[0] = ChestCount.Q;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray216, (long)7172595973819493530L, (long)l);
            Object[] objectArray217 = new Object[2];
            objectArray217[1] = l2;
            objectArray217[0] = Clock.N;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray217, (long)7172595973819493530L, (long)l);
            Object[] objectArray218 = new Object[2];
            objectArray218[1] = l2;
            objectArray218[0] = Coordinates.K;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray218, (long)7172595973819493530L, (long)l);
            Object[] objectArray219 = new Object[2];
            objectArray219[1] = l2;
            objectArray219[0] = CPS.S;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray219, (long)7172595973819493530L, (long)l);
            Object[] objectArray220 = new Object[2];
            objectArray220[1] = l2;
            objectArray220[0] = Crystals.Q;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray220, (long)7172595973819493530L, (long)l);
            Object[] objectArray221 = new Object[2];
            objectArray221[1] = l2;
            objectArray221[0] = Direction.Q;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray221, (long)7172595973819493530L, (long)l);
            Object[] objectArray222 = new Object[2];
            objectArray222[1] = l2;
            objectArray222[0] = Effects.K;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray222, (long)7172595973819493530L, (long)l);
            Object[] objectArray223 = new Object[2];
            objectArray223[1] = l2;
            objectArray223[0] = Exp.Q;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray223, (long)7172595973819493530L, (long)l);
            Object[] objectArray224 = new Object[2];
            objectArray224[1] = l2;
            objectArray224[0] = FPS.S;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray224, (long)7172595973819493530L, (long)l);
            Object[] objectArray225 = new Object[2];
            objectArray225[1] = l2;
            objectArray225[0] = GApples.Q;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray225, (long)7172595973819493530L, (long)l);
            Object[] objectArray226 = new Object[2];
            objectArray226[1] = l2;
            objectArray226[0] = HP.K;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray226, (long)7172595973819493530L, (long)l);
            Object[] objectArray227 = new Object[2];
            objectArray227[1] = l2;
            objectArray227[0] = Hunger.Q;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray227, (long)7172595973819493530L, (long)l);
            Object[] objectArray228 = new Object[2];
            objectArray228[1] = l2;
            objectArray228[0] = Saturation.Q;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray228, (long)7172595973819493530L, (long)l);
            Object[] objectArray229 = new Object[2];
            objectArray229[1] = l2;
            objectArray229[0] = Inventory.K;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray229, (long)7172595973819493530L, (long)l);
            Object[] objectArray230 = new Object[2];
            objectArray230[1] = l2;
            objectArray230[0] = ItemRadar.R;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray230, (long)7172595973819493530L, (long)l);
            Object[] objectArray231 = new Object[2];
            objectArray231[1] = l2;
            objectArray231[0] = Lag.N;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray231, (long)7172595973819493530L, (long)l);
            Object[] objectArray232 = new Object[2];
            objectArray232[1] = l2;
            objectArray232[0] = OnlineTime.Q;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray232, (long)7172595973819493530L, (long)l);
            Object[] objectArray233 = new Object[2];
            objectArray233[1] = l2;
            objectArray233[0] = Ping.R;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray233, (long)7172595973819493530L, (long)l);
            Object[] objectArray234 = new Object[2];
            objectArray234[1] = l2;
            objectArray234[0] = Pitch.Q;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray234, (long)7172595973819493530L, (long)l);
            Object[] objectArray235 = new Object[2];
            objectArray235[1] = l2;
            objectArray235[0] = PlayerCount.Q;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray235, (long)7172595973819493530L, (long)l);
            Object[] objectArray236 = new Object[2];
            objectArray236[1] = l2;
            objectArray236[0] = Pops.Q;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray236, (long)7172595973819493530L, (long)l);
            Object[] objectArray237 = new Object[2];
            objectArray237[1] = l2;
            objectArray237[0] = Radar.K;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray237, (long)7172595973819493530L, (long)l);
            Object[] objectArray238 = new Object[2];
            objectArray238[1] = l2;
            objectArray238[0] = SignRadar.V;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray238, (long)7172595973819493530L, (long)l);
            Object[] objectArray239 = new Object[2];
            objectArray239[1] = l2;
            objectArray239[0] = Speedometer.S;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray239, (long)7172595973819493530L, (long)l);
            Object[] objectArray240 = new Object[2];
            objectArray240[1] = l2;
            objectArray240[0] = Target.K;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray240, (long)7172595973819493530L, (long)l);
            Object[] objectArray241 = new Object[2];
            objectArray241[1] = l2;
            objectArray241[0] = TextRadar.aa;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray241, (long)7172595973819493530L, (long)l);
            Object[] objectArray242 = new Object[2];
            objectArray242[1] = l2;
            objectArray242[0] = Totems.R;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray242, (long)7172595973819493530L, (long)l);
            Object[] objectArray243 = new Object[2];
            objectArray243[1] = l2;
            objectArray243[0] = TPS.S;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray243, (long)7172595973819493530L, (long)l);
            Object[] objectArray244 = new Object[2];
            objectArray244[1] = l2;
            objectArray244[0] = Watermark.S;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray244, (long)7172595973819493530L, (long)l);
            Object[] objectArray245 = new Object[2];
            objectArray245[1] = l2;
            objectArray245[0] = Welcomer.K;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray245, (long)7172595973819493530L, (long)l);
            Object[] objectArray246 = new Object[2];
            objectArray246[1] = l2;
            objectArray246[0] = Yaw.Q;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray246, (long)7172595973819493530L, (long)l);
            this.c = new ClientComponent48();
            Bootstrap.d.subscribe(this.c);
            Bootstrap.d.subscribe(ClientComponent141.a);
            Bootstrap.d.subscribe(ClientComponent143.a);
            Bootstrap.d.subscribe(ClientComponent154.a);
            Bootstrap.d.subscribe(ClientComponent138.class);
            Bootstrap.d.subscribe(ClientComponent129.class);
            Bootstrap.d.subscribe(ClientComponent116.class);
            Bootstrap.d.subscribe(ClientComponent85.class);
            Bootstrap.d.subscribe(ISO88591PacketHelper.class);
            Bootstrap.d.subscribe(ClientComponent98.a);
            Bootstrap.d.subscribe(PacketHelper10.a);
            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7206300578167519670L, (long)l);
            Bootstrap.d.subscribe(this);
            this.b.clear();
            clientComponent45 = this;
        }
        for (Module module : clientComponent45.a) {
            Object object;
            block24: {
                block25: {
                    Module module2;
                    block23: {
                        
                        module2 = module;
                        if (callSite != false) break block23;
                    
                        {
                            object = module2 instanceof ClientAccessor9;
                            if (l < 0L) break block24;
                            if (!object) break block25;
                        }
                        module2 = module;
                    }
                    ClientAccessor9 clientAccessor9 = (ClientAccessor9)((Object)module2);
                    this.b.add(clientAccessor9);
                }
                object = callSite;
            }
            while (object) {
                boolean bl;
                
                object = ZkmStringPool.a("r", (long)7241580696187617271L, (long)l);
                if (l < 0L) continue;
                if (l >= 0L) {
                    bl = !object;
                }
            
                ZkmStringPool.a("r", (boolean)bl, (long)7251075773980698145L, (long)l);
                return;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Module a(Object[] objectArray) {
        Object object;
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = f ^ l;
        Iterator iterator = this.a.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-4916827585121045798L, (long)l);
        do {
            block15: {
                Module module;
                Module module2;
                block14: {
                    if (!iterator.hasNext()) return null;
                    module2 = (Module)iterator.next();
                    
                    module = module2;
                    if (callSite != false) return module;
                
                    {
                        if (((String)((Object)ZkmStringPool.a("\u00fd", (Object)module, (long)-5096868184403973340L, (long)l))).equalsIgnoreCase(string)) break block14;
                        object = module2.c.equalsIgnoreCase(string);
                    }
                    if (l <= 0L) continue;
                    if (!object) break block15;
                }
                module = module2;
                return module;
            }
            object = callSite;
        } while (!object);
        return null;
    }

    public void b(Object[] objectArray) {
        this.a.sort(Comparator.comparing(Module::a));
    }

    public List a(Object[] objectArray) {
        return this.b;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public java.util.ArrayList a(Object[] var1_1) {
        block10: {
            var2_2 = (Long)var1_1[0];
            var2_2 = ClientComponent45.f ^ var2_2;
            var5_3 = new java.util.ArrayList<Object>();
            var6_4 = this.a.iterator();
            var4_5 = ZkmStringPool.a("r", (long)-6547396079380616133L, (long)var2_2);
            while (var6_4.hasNext()) {
                block12: {
                    block11: {
                        var7_6 = (Module)var6_4.next();
                        
                        v0 = var5_3.add(ZkmStringPool.a("\u00fd", (Object)var7_6, (long)-6366581566316775995L, (long)var2_2));
                        if (var2_2 > 0L) {
                            v1 = var5_3;
                            if (var4_5 != false) break block10;
                        }
                        ** GOTO lbl25
                    
                        {
                            v0 = v1.contains(var7_6.c);
lbl25:
                            // 2 sources

                            if (var4_5 != false) break block11;
                            if (var2_2 <= 0L) break block12;
                            if (v0) break block11;
                        }
                        v0 = var5_3.add(var7_6.c);
                    }
                    v5 = var4_5;
                }
                if (v5 == false) continue;
            }
            v1 = var5_3;
        }
        return v1;
    }

    /*
     * Exception decompiling
     */
    public void c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [86[FORLOOP]], but top level block is 21[TRYBLOCK]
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
    @EventHandler
    private void a(SingletonHolder5 singletonHolder5) {
        long l;
        long l2 = l = f ^ 0x61DD3E7AF2F3L;
        long l3 = l2 ^ 0x5D91E43CA16L;
        long l4 = l2 ^ 0x13F28FF72D8AL;
        long l5 = l2 ^ 0x32E8CD037C9AL;
        long l6 = l2 ^ 0x6DA17A1C6B68L;
        long l7 = l2 ^ 0x7263A8712D84L;
        CallSite callSite = ZkmStringPool.a("r", (long)2982436015791218810L, (long)l);
        
        if (ClientComponent45.l.gui.screen() == null) {
            return;
        }
    
        for (Object object : this.a) {
            boolean bl;
            block51: {
                block50: {
                    
                    CallSite callSite2;
                    
                    callSite2 = ZkmStringPool.a("\u00fd", (Object)object, (Object)new Object[0], (long)2992665391828792013L, (long)l);
                
                    if (callSite2 == false) {
                        continue;
                    }
                
                    
                    if (ZkmStringPool.a("\u00fd", (Object)object, (Object)new Object[0], (long)3058207834562102253L, (long)l) == false) {
                        continue;
                    }
                
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    
                    if (!((Module)object).i.a(objectArray)) {
                        continue;
                    }
                
                    
                    
                    if (!((Module)object).i.c(new Object[0])) break block50;
                
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l3;
                    objectArray2[0] = ((Module)object).i.a(new Object[0]);
                    bl = ClientComponent112.a(objectArray2);
                    break block51;
                
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l6;
                objectArray[0] = ((Module)object).i.a(new Object[0]);
                bl = ClientComponent112.b(objectArray);
            }
            boolean bl2 = bl;
            
            if (bl2) continue;
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)object, (Object)objectArray, (long)2970741870855928448L, (long)l);
        
        }
        Iterator iterator = BozeInstance.INSTANCE.getModules().iterator();
        while (true) {
            boolean bl;
            boolean bl3;
            boolean bl4;
            Object object;
            block53: {
                Bind bind;
                block52: {
                    int n;
                    boolean bl5;
                    if (!iterator.hasNext()) {
                        return;
                    }
                    object = (AddonModule)iterator.next();
                    
                    if (!((AddonModule)object).isOnlyWhileHolding()) {
                        continue;
                    }
                
                    
                    bl5 = ((AddonModule)object).getState();
                
                    if (!bl5) continue;
                    bind = ((AddonModule)object).getBind();
                    
                    if (bind == null) continue;
                
                    
                    n = bind.getBind();
                
                    {
                        if (n == -1) continue;
                    }
                    
                    
                    if (bind.isButton()) break block52;
                
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l3;
                    objectArray[0] = bind.getBind();
                    bl4 = ClientComponent112.a(objectArray);
                    break block53;
                
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l6;
                objectArray[0] = bind.getBind();
                bl4 = ClientComponent112.b(objectArray);
            }
            boolean bl6 = bl4;
            
            bl3 = bl6;
        
            {
                if (bl3) continue;
            }
            boolean bl7 = ((AddonModule)object).setState(false);
            
            
            if (!bl7) continue;
        
            bl = ((AddonModule)object).shouldNotify();
        
            
            if (!bl) continue;
            Object[] objectArray = new Object[2];
            objectArray[1] = l7;
            objectArray[0] = new ClientComponent146(((AddonModule)object).getTitle(), false);
            ClientComponent145.a(objectArray);
        
        }
    }

    @EventHandler(priority=100)
    private void a(KeyRepeatState keyRepeatState) {
        boolean bl;
        int n;
        boolean bl2;
        ClientComponent45 clientComponent45;
        long l = f ^ 0x7CAA8DF1ED39L;
        long l2 = l ^ 0x617BD1BFA5EFL;
        
        if (keyRepeatState.g == PressRepeatMode.Repeat) {
            return;
        }
    
        
        clientComponent45 = this;
        bl2 = true;
        n = keyRepeatState.d;
        bl = keyRepeatState.g == PressRepeatMode.Press;
    
        Object[] objectArray = new Object[4];
        objectArray[3] = l2;
        objectArray[2] = bl;
        objectArray[1] = n;
        objectArray[0] = bl2;
        ZkmStringPool.a("\u00fd", (Object)clientComponent45, (Object)objectArray, (long)3918954823601426836L, (long)l);
    }

    @EventHandler(priority=100)
    private void a(ModuleState moduleState) {
        boolean bl;
        int n;
        boolean bl2;
        ClientComponent45 clientComponent45;
        long l = f ^ 0x17B9A9C4294L;
        long l2 = l ^ 0x1CAAC6D20A42L;
        
        if (moduleState.f == PressRepeatMode.Repeat) {
            return;
        }
    
        
        clientComponent45 = this;
        bl2 = false;
        n = moduleState.d;
        bl = moduleState.f == PressRepeatMode.Press;
    
        Object[] objectArray = new Object[4];
        objectArray[3] = l2;
        objectArray[2] = bl;
        objectArray[1] = n;
        objectArray[0] = bl2;
        ZkmStringPool.a("\u00fd", (Object)clientComponent45, (Object)objectArray, (long)-7363506925155336647L, (long)l);
    }

    /*
     * Exception decompiling
     */
    private void d(Object[] var1_1) {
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(Object[] objectArray) {
        Object object;
        CallSite callSite;
        long l;
        long l2;
        GuiEventListener guiEventListener;
        block11: {
            block12: {
                guiEventListener = (GuiEventListener)objectArray[0];
                l2 = (Long)objectArray[1];
                l = (l2 = f ^ l2) ^ 0x6B2AFC72DE1CL;
                callSite = ZkmStringPool.a("r", (long)6937759918028253534L, (long)l2);
                
                object = guiEventListener instanceof EditBox;
                if (callSite != false) break block11;
                if (!object) break block12;
            
                EditBox editBox = (EditBox)guiEventListener;
                return editBox.canConsumeInput();
            }
            object = guiEventListener instanceof ContainerEventHandler;
        }
        
        if (callSite != false) return object;
        if (!object) return false;
    
        ContainerEventHandler containerEventHandler = (ContainerEventHandler)guiEventListener;
        Iterator iterator = containerEventHandler.children().iterator();
        while (iterator.hasNext()) {
            GuiEventListener guiEventListener2 = (GuiEventListener)iterator.next();
            
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = guiEventListener2;
            object = ZkmStringPool.a("r", (Object)objectArray2, (long)7360137422493785448L, (long)l2);
            CallSite callSite2 = callSite;
            if (l2 >= 0L) {
                if (callSite2 != false) return object;
                callSite2 = callSite;
            }
            if (callSite2 != false) return object;
            continue;
        
            break;
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public CompoundTag a(Object[] var1_1) {
        block15: {
            var2_2 = (Long)var1_1[0];
            var4_3 = var2_2 ^ 0L;
            var7_4 = new CompoundTag();
            var6_5 = ZkmStringPool.a("r", (long)-251975401089929984L, (long)var2_2);
            for (Module var9_7 : this.a) {
                block18: {
                    block17: {
                        block16: {
                            v0 = new Object[1];
                            v0[0] = var4_3;
                            var10_8 = ZkmStringPool.a("\u00fd", (Object)var9_7, (Object)v0, (long)-257100783578310276L, (long)var2_2);
                            
                            v1 /* !! */  = var10_8;
                            v2 = var6_5;
                            if (var2_2 >= 0L) {
                                if (v2 == false) break block15;
                            }
                            ** GOTO lbl25
                        
                            {
                                v2 = var6_5;
lbl25:
                                // 2 sources

                                if (var2_2 <= 0L) ** GOTO lbl32
                                if (v2 == false) break block16;
                            }
                            if (v1 /* !! */  == null) break block17;
                            v5 = var10_8;
                        }
                        
                        v2 = var6_5;
lbl32:
                        // 2 sources

                        if (v2 == false) break block17;
                    
                        {
                            v8 /* !! */  = v5.isEmpty();
                            if (var2_2 < 0L) break block18;
                            if (v8 /* !! */ ) break block17;
                        }
                        v5 = var7_4.put(var9_7.c, (Tag)var10_8);
                    }
                    v8 /* !! */  = var6_5;
                }
                if (v8 /* !! */ ) continue;
            }
            v1 /* !! */  = var7_4;
        }
        return v1 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public CompoundTag b(Object[] var1_1) {
        block15: {
            var2_2 = (Long)var1_1[0];
            var4_3 = var2_2 ^ 0L;
            var7_4 = new CompoundTag();
            var8_5 = this.a.iterator();
            var6_6 = ZkmStringPool.a("r", (long)-8898834729141957223L, (long)var2_2);
            while (var8_5.hasNext()) {
                block18: {
                    block17: {
                        block16: {
                            var9_7 = (Module)var8_5.next();
                            v0 = new Object[1];
                            v0[0] = var4_3;
                            var10_8 = ZkmStringPool.a("\u00fd", (Object)var9_7, (Object)v0, (long)-8821721072294657599L, (long)var2_2);
                            
                            v1 /* !! */  = var10_8;
                            v2 = var6_6;
                            if (var2_2 >= 0L) {
                                if (v2 != false) break block15;
                            }
                            ** GOTO lbl27
                        
                            {
                                v2 = var6_6;
lbl27:
                                // 2 sources

                                if (var2_2 < 0L) ** GOTO lbl34
                                if (v2 != false) break block16;
                            }
                            if (v1 /* !! */  == null) break block17;
                            v5 = var10_8;
                        }
                        
                        v2 = var6_6;
lbl34:
                        // 2 sources

                        if (v2 != false) break block17;
                    
                        {
                            v8 /* !! */  = v5.isEmpty();
                            if (var2_2 <= 0L) break block18;
                            if (v8 /* !! */ ) break block17;
                        }
                        v5 = var7_4.put(var9_7.c, (Tag)var10_8);
                    }
                    v8 /* !! */  = var6_6;
                }
                if (!v8 /* !! */ ) continue;
            }
            v1 /* !! */  = var7_4;
        }
        return v1 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public CompoundTag c(Object[] var1_1) {
        block15: {
            var2_2 = (Long)var1_1[0];
            var4_3 = var2_2 ^ 0L;
            var7_4 = new CompoundTag();
            var8_5 = this.a.iterator();
            var6_6 = ZkmStringPool.a("r", (long)6470731577420173525L, (long)var2_2);
            while (var8_5.hasNext()) {
                block18: {
                    block17: {
                        block16: {
                            var9_7 = (Module)var8_5.next();
                            v0 = new Object[1];
                            v0[0] = var4_3;
                            var10_8 = ZkmStringPool.a("\u00fd", (Object)var9_7, (Object)v0, (long)6560028088009704234L, (long)var2_2);
                            
                            v1 /* !! */  = var10_8;
                            v2 = var6_6;
                            if (var2_2 >= 0L) {
                                if (v2 != false) break block15;
                            }
                            ** GOTO lbl27
                        
                            {
                                v2 = var6_6;
lbl27:
                                // 2 sources

                                if (var2_2 < 0L) ** GOTO lbl34
                                if (v2 != false) break block16;
                            }
                            if (v1 /* !! */  == null) break block17;
                            v5 = var10_8;
                        }
                        
                        v2 = var6_6;
lbl34:
                        // 2 sources

                        if (v2 != false) break block17;
                    
                        {
                            v8 /* !! */  = v5.isEmpty();
                            if (var2_2 <= 0L) break block18;
                            if (v8 /* !! */ ) break block17;
                        }
                        v5 = var7_4.put(var9_7.c, (Tag)var10_8);
                    }
                    v8 /* !! */  = var6_6;
                }
                if (!v8 /* !! */ ) continue;
            }
            v1 /* !! */  = var7_4;
        }
        return v1 /* !! */ ;
    }

    /*
     * Exception decompiling
     */
    @Override
    public CompoundTag d(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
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

    @Override
    public void a(CompoundTag compoundTag) {
        long l = f ^ 0x469A9CEE8368L;
        long l2 = l ^ 0x7A2539E84D67L;
        Iterator iterator = this.a.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)6411043972361572833L, (long)l);
        while (iterator.hasNext()) {
            Module module = (Module)iterator.next();
            try {
                compoundTag.getCompound(module.c).ifPresent(module::a);
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = exception;
                CollectionHolder.a(objectArray);
                Bootstrap.a.warn("Unable to load module " + module.c + "'s main config");
            }
            if (callSite == false) continue;
        }
    }

    /*
     * Loose catch block
     */
    @Override
    public void b(CompoundTag compoundTag) {
        long l = f ^ 0x66B69E3D4D49L;
        long l2 = l ^ 0x5A093B3B8346L;
        CallSite callSite = ZkmStringPool.a("r", (long)-7576819656236294208L, (long)l);
        try {
            compoundTag.getCompound(Colors.x.c).ifPresent(Colors.x::b);
        }
        catch (Exception exception) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = exception;
            CollectionHolder.a(objectArray);
            Bootstrap.a.warn("Unable to load module " + Colors.x.c + "'s visuals config");
        }
        for (Module module : this.a) {
            block10: {
                if (callSite != false) break block10;
                {
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-7660275286939382728L, (long)l);
                    }
                }
                try {
                    if (module == Colors.x) {
                        continue;
                    }
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-7660275286939382728L, (long)l);
                }
                try {
                    compoundTag.getCompound(module.c).ifPresent(module::b);
                }
                catch (Exception exception) {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l2;
                    objectArray[0] = exception;
                    CollectionHolder.a(objectArray);
                    Bootstrap.a.warn("Unable to load module " + module.c + "'s visuals config");
                }
            }
            if (callSite == false) continue;
        }
    }

    @Override
    public void c(CompoundTag compoundTag) {
        long l = f ^ 0x6E13D67F62ADL;
        long l2 = l ^ 0x52AC7379ACA2L;
        Iterator iterator = this.a.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-4912600029501609390L, (long)l);
        while (iterator.hasNext()) {
            Module module = (Module)iterator.next();
            try {
                compoundTag.getCompound(module.c).ifPresent(module::c);
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = exception;
                CollectionHolder.a(objectArray);
                Bootstrap.a.warn("Unable to load module " + module.c + "'s binds config");
            }
            if (callSite != false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(CompoundTag compoundTag) {
        long l;
        long l2 = l = f ^ 0x4CD0EB8960B4L;
        long l3 = l2 ^ 0x706F4E8FAEBBL;
        long l4 = l2 ^ 0x63E4C271EC69L;
        Object object = this.a.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-4961681679792819651L, (long)l);
        while (object.hasNext()) {
            Module module = (Module)object.next();
            try {
                compoundTag.getCompound(module.c).ifPresent(module::d);
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l3;
                objectArray[0] = exception;
                CollectionHolder.a(objectArray);
                Bootstrap.a.warn("Unable to load module " + module.c + "'s client config");
            }
            if (callSite == false) continue;
        }
        object = ZkmStringPool.a("r", (long)-5022012916437531827L, (long)l);
        int n = ((Object)object).length;
        int n2 = 0;
        while (n2 < n) {
            block10: {
                boolean bl;
                Object object2 = object[n2];
                try {
                    if (callSite != false) break block10;
                }
                catch (Exception exception) {
                    try {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5166730139279400507L, (long)l);
                    }
                    catch (Exception exception2) {
                        throw ZkmStringPool.a("r", (Object)exception2, (long)-5166730139279400507L, (long)l);
                    }
                }
                {
                    bl = compoundTag.contains(((Enum)object2).name());
                }
                if (bl) {
                    CompoundTag compoundTag2 = compoundTag.getCompoundOrEmpty(((Enum)object2).name());
                    ((HudGraphMode)((Object)object2)).extended = compoundTag2.getBooleanOr("Extended", ((HudGraphMode)((Object)object2)).extended);
                    ((HudGraphMode)((Object)object2)).x = compoundTag2.getDoubleOr("x", ((HudGraphMode)((Object)object2)).x);
                    ((HudGraphMode)((Object)object2)).y = compoundTag2.getDoubleOr("y", ((HudGraphMode)((Object)object2)).y);
                    ((HudGraphMode)((Object)object2)).locked = compoundTag2.getBooleanOr("Locked", ((HudGraphMode)((Object)object2)).locked);
                    ((HudGraphMode)((Object)object2)).scrollOffset = compoundTag2.getDoubleOr("s", ((HudGraphMode)((Object)object2)).scrollOffset);
                }
                ++n2;
            }
            if (callSite == false) continue;
        }
        DoubleState4.a = compoundTag.getDoubleOr("CS_x", DoubleState4.a);
        DoubleState4.b = compoundTag.getDoubleOr("CS_y", DoubleState4.b);
        DoubleState4.c = compoundTag.getDoubleOr("CS_s", DoubleState4.c);
        DoubleState4.d = compoundTag.getBooleanOr("SB_l", DoubleState4.d);
        DoubleState4.e = compoundTag.getDoubleOr("SB_x", DoubleState4.e);
        DoubleState4.f = compoundTag.getDoubleOr("SB_y", DoubleState4.f);
        ClientData16.a.a = compoundTag.getDoubleOr("AS_x", ClientData16.a.a);
        ClientData16.a.b = compoundTag.getDoubleOr("AS_y", ClientData16.a.b);
        ClientData16.a.c = compoundTag.getBooleanOr("AS_l", ClientData16.a.c);
        ClientData16.a.d = compoundTag.getDoubleOr("AS_s", ClientData16.a.d);
        ClientData16.a.e = compoundTag.getBooleanOr("AS_e", ClientData16.a.e);
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = compoundTag;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5053177616437326545L, (long)l);
        DebugCommand.f = compoundTag.getBooleanOr("Magic", DebugCommand.f);
    }

    private void e(Object[] objectArray) {
        CompoundTag compoundTag2 = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag2.getCompound("<UNRESOLVED_ZKM_STRING:dev/boze/client/od.e>").ifPresent(compoundTag -> {
            long l = f ^ 0x515CFBD6FFC9L;
            Iterator iterator = compoundTag.keySet().iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)2789644627510179638L, (long)l);
            while (iterator.hasNext()) {
                String string = (String)iterator.next();
                CompoundTag compoundTag2 = compoundTag.getCompoundOrEmpty(string);
                DoubleState3 doubleState3 = ClientData16.a(new Object[]{string});
                doubleState3.a = compoundTag2.getDoubleOr("x", doubleState3.a);
                doubleState3.b = compoundTag2.getDoubleOr("y", doubleState3.b);
                doubleState3.c = compoundTag2.getBooleanOr("l", doubleState3.c);
                doubleState3.d = compoundTag2.getDoubleOr("s", doubleState3.d);
                doubleState3.e = compoundTag2.getBooleanOr("e", doubleState3.e);
                if (callSite != false) continue;
            }
        });
    }

    /*
     * Exception decompiling
     */
    @Override
    public CompoundTag e(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [10[CATCHBLOCK], 9[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
     * Loose catch block
     */
    public ClientComponent45 a(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        CompoundTag compoundTag2;
        block41: {
            String string;
            CompoundTag compoundTag3;
            boolean bl;
            long l42;
            boolean bl2;
            block38: {
                compoundTag2 = (CompoundTag)objectArray[0];
                l3 = (Long)objectArray[1];
                bl2 = (Boolean)objectArray[2];
                long l5 = l3 = f ^ l3;
                l42 = l5 ^ 0x2BFA2C430A8DL;
                l2 = l5 ^ 0x3C94B26ED1E5L;
                l = l5 ^ 0x2F1F3E909337L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4137226453615061227L, (long)l3);
                boolean bl3 = compoundTag2.isEmpty();
                {
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-4102116616184848741L, (long)l3);
                    }
                }
                try {
                    if (!bl3) break block38;
                    return this;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-4102116616184848741L, (long)l3);
                }
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = compoundTag2;
            objectArray2[1] = "config";
            objectArray2[0] = l42;
            try {
                if (!ModeModuleHelper.d(objectArray2)) {
                    return this;
                }
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)-4102116616184848741L, (long)l3);
            }
            Bootstrap.a.debug("Loading modules config");
            DebugCommand.f = compoundTag2.getBooleanOr("Magic", DebugCommand.f);
            compoundTag2.getCompound("Colors").ifPresent(Colors.x::a);
            for (Module module : this.a) {
                block39: {
                    boolean bl4 = bl2;
                    {
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-4102116616184848741L, (long)l3);
                        }
                    }
                    if (!bl4) break block39;
                    try {
                        block42: {
                            break block42;
                            catch (Exception exception) {
                                throw ZkmStringPool.a("r", (Object)exception, (long)-4102116616184848741L, (long)l3);
                            }
                        }
                        if (module == Configs.x) continue;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-4102116616184848741L, (long)l3);
                    }
                    try {
                        if (module == Friends.x) {
                            continue;
                        }
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-4102116616184848741L, (long)l3);
                    }
                }
                try {
                    if (module == Options.x) {
                        continue;
                    }
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-4102116616184848741L, (long)l3);
                }
                try {
                    if (module == Colors.x) {
                        continue;
                    }
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-4102116616184848741L, (long)l3);
                }
                try {
                    if (!compoundTag2.contains(module.c)) continue;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-4102116616184848741L, (long)l3);
                }
                Bootstrap.a.debug("Loading config for module " + module.c);
                try {
                    compoundTag2.getCompound(module.c).ifPresent(module::a);
                    try {
                        compoundTag2.getCompound(module.c).flatMap(compoundTag -> compoundTag.getCompound("Keybind")).ifPresent(module.i::a);
                    }
                    catch (Exception exception) {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l2;
                        objectArray3[0] = exception;
                        CollectionHolder.a(objectArray3);
                        Bootstrap.a.warn("Unable to load module " + module.c + "'s keybind from config");
                    }
                }
                catch (Exception exception) {
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l2;
                    objectArray4[0] = exception;
                    CollectionHolder.a(objectArray4);
                    Bootstrap.a.warn("Unknown error loading config for module " + module.c);
                }
            }
            try {
                bl = compoundTag2.contains(Options.x.c);
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)-4102116616184848741L, (long)l3);
            }
            try {
                if (!bl) break block41;
                compoundTag3 = compoundTag2;
                string = Options.x.c;
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)-4102116616184848741L, (long)l3);
            }
            compoundTag3.getCompound(string).ifPresent(Options.x::a);
        }
        for (Object object : ZkmStringPool.a("r", (long)-4246765634912764909L, (long)l3)) {
            try {
                if (!compoundTag2.contains(((Enum)object).name())) continue;
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)-4102116616184848741L, (long)l3);
            }
            try {
                CompoundTag compoundTag4 = compoundTag2.getCompoundOrEmpty(((Enum)object).name());
                ((HudGraphMode)((Object)object)).extended = compoundTag4.getBooleanOr("Extended", ((HudGraphMode)((Object)object)).extended);
                ((HudGraphMode)((Object)object)).x = compoundTag4.getDoubleOr("x", ((HudGraphMode)((Object)object)).x);
                ((HudGraphMode)((Object)object)).y = compoundTag4.getDoubleOr("y", ((HudGraphMode)((Object)object)).y);
                ((HudGraphMode)((Object)object)).locked = compoundTag4.getBooleanOr("Locked", ((HudGraphMode)((Object)object)).locked);
                ((HudGraphMode)((Object)object)).scrollOffset = compoundTag4.getDoubleOr("s", ((HudGraphMode)((Object)object)).scrollOffset);
            }
            catch (Exception exception) {
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l2;
                objectArray5[0] = exception;
                CollectionHolder.a(objectArray5);
                Bootstrap.a.warn("Unable to load state for category " + ((Enum)object).name());
            }
        }
        DoubleState4.a = compoundTag2.getDoubleOr("CS_x", DoubleState4.a);
        DoubleState4.b = compoundTag2.getDoubleOr("CS_y", DoubleState4.b);
        DoubleState4.c = compoundTag2.getDoubleOr("CS_s", DoubleState4.c);
        DoubleState4.d = compoundTag2.getBooleanOr("SB_l", DoubleState4.d);
        DoubleState4.e = compoundTag2.getDoubleOr("SB_x", DoubleState4.e);
        DoubleState4.f = compoundTag2.getDoubleOr("SB_y", DoubleState4.f);
        ClientData16.a.a = compoundTag2.getDoubleOr("AS_x", ClientData16.a.a);
        ClientData16.a.b = compoundTag2.getDoubleOr("AS_y", ClientData16.a.b);
        ClientData16.a.e = compoundTag2.getBooleanOr("AS_e", ClientData16.a.e);
        ClientData16.a.c = compoundTag2.getBooleanOr("AS_l", ClientData16.a.c);
        ClientData16.a.d = compoundTag2.getDoubleOr("AS_s", ClientData16.a.d);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = compoundTag2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)-4142804503454993807L, (long)l3);
        return this;
    }

    public ClientComponent45 b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        long l2 = (l = f ^ l) ^ 0x5ACD0C3799E1L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = false;
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag;
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8938652798775121944L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public JsonObject b(Object[] objectArray) {
        JsonObject jsonObject;
        long l = (Long)objectArray[0];
        long l2 = l ^ 0L;
        JsonObject jsonObject2 = new JsonObject();
        Iterator iterator = this.a.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-6292132549870902860L, (long)l);
        block2: while (iterator.hasNext()) {
            Module module = (Module)iterator.next();
            
            do {
                if (l >= 0L) {
                    jsonObject = jsonObject2;
                    if (callSite != false) return jsonObject;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    jsonObject.add(module.c, (JsonElement)ZkmStringPool.a("\u00fd", (Object)module, (Object)objectArray2, (long)-6291897368176094519L, (long)l));
                }
                if (callSite == false) continue block2;
            } while (l <= 0L);
            break;
        
        }
        jsonObject = jsonObject2;
        return jsonObject;
    }

    /*
     * Loose catch block
     */
    public ClientComponent45 c(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        JsonObject jsonObject;
        long l3;
        block9: {
            block10: {
                l3 = (Long)objectArray[0];
                jsonObject = (JsonObject)objectArray[1];
                long l4 = l3 = f ^ l3;
                l2 = l4 ^ 0xE8128BBD9BEL;
                l = l4 ^ 0x2CFB0F3FE8CBL;
                callSite = ZkmStringPool.a("r", (long)-192304203009166259L, (long)l3);
                if (callSite != false) break block9;
                {
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-127144482385549387L, (long)l3);
                    }
                }
                try {
                    if (jsonObject != null) break block10;
                    return this;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-127144482385549387L, (long)l3);
                }
            }
            Bootstrap.a.debug("Loading local data");
        }
        for (Module module : this.a) {
            block11: {
                try {
                    if (callSite != false || !jsonObject.has(module.c)) break block11;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-127144482385549387L, (long)l3);
                }
                try {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l2;
                    objectArray2[0] = jsonObject.getAsJsonObject(module.c);
                    ZkmStringPool.a("\u00fd", (Object)module, (Object)objectArray2, (long)-176817475035594248L, (long)l3);
                }
                catch (Exception exception) {
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l;
                    objectArray3[0] = exception;
                    CollectionHolder.a(objectArray3);
                }
            }
            if (callSite == false) continue;
        }
        return null;
    }

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = f ^ 0x2D2A27D71925L;
        long l2 = l ^ 0x77CC3C889F2EL;
        Object[] objectArray = new Object[2];
        objectArray[1] = compoundTag;
        objectArray[0] = l2;
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4597811603852280278L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = f ^ 0x17AD107CC79DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 8240052575460289055L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                j = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

