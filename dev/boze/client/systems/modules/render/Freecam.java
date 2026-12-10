/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.CameraType
 *  net.minecraft.client.gui.screens.LevelLoadingScreen
 *  net.minecraft.client.input.MouseButtonEvent
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode3;
import dev.boze.client.enums.NCPStrictMode2;
import dev.boze.client.enums.PlayerCameraMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.enums.SmartMode2;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.movement.NoSlow;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState2;
import dev.boze.client.utils.state.ModuleState28;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.CameraType;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Freecam
extends Module {
    public static final Freecam x;
    private final ModeOption y;
    private final ModeOption z;
    private final SliderOption A;
    private final SliderOption B;
    private final ToggleOption C;
    private final SliderOption D;
    private final ToggleOption E;
    public final ModeOption F;
    public final KeybindSetting G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    private final ToggleOption K;
    private final ToggleOption L;
    public double M;
    public double N;
    public double O;
    private float P;
    private float Q;
    private double R;
    private double S;
    private double T;
    private float U;
    private float V;
    private CameraType W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    private boolean aa;
    private boolean ab;
    private boolean ac;
    private boolean ad;
    private static final long bb;
    private static final Map fb;
    private static final long jb;

    public Freecam() {
        long l;
        long l2 = l = bb ^ 0x164F0BBD0D5FL;
        long l3 = l2 ^ 0x2A0E0084DEAL;
        long l4 = l2 ^ 0x22AB4E2B955L;
        long l5 = l2 ^ 0x40E5C23B96FAL;
        super("Freecam", "Out of body experience", HudGraphMode.Render, l5);
        this.y = new ModeOption("Mode", NCPGrimMode3.Grim, "The anti-cheat mode to use\n - NCP: For cc, 6b6t, etc.\n - Grim: For 2b2t, grim cc, etc.\n - Ghost: For legit servers\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x28080E87AA10L;
                    long l2 = l ^ 0x53B58AD71678L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-837520351427647428L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-694091331969424545L, (long)l);
                    if (callSite != false) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ModeOption("Rotate", SmartMode2.Smart, "If Freecam should rotate the player to where you are looking\n - Off: Freecam will not rotate the player\n - On: Freecam will always rotate the player\n - Smart: Freecam will only rotate the player if Baritone is not active\n", () -> {
            boolean bl;
            long l = bb ^ 0x715099EB9FCBL;
            long l2 = l ^ 0x55A7A5293D6CL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4418840409879114237L, (long)l) != NCPGrimMode3.Ghost;
        
            return bl;
        });
        this.A = new SliderOption("Speed", 1.0, 0.1, 10.0, 0.1, "Horizontal camera speed");
        this.B = new SliderOption("VSpeed", 1.0, 0.1, 10.0, 0.1, "Vertical camera speed");
        this.C = new ToggleOption("ScrollSpeed", false, "Change speed by scrolling");
        this.D = new SliderOption("Sensitivity", 0.1, 0.01, 1.0, 0.01, "Scroll sensitivity", l4, this.C);
        this.E = new ToggleOption("Vertical", true, l3, "Scroll up and down to change vertical speed", (OptionBase)this.C);
        this.F = new ModeOption("Interact", PlayerCameraMode.Dynamic, "Interact", () -> {
            boolean bl;
            long l = bb ^ 0x3DA2A3BDB8D8L;
            long l2 = l ^ 0x19559F7F1A7FL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1891954959292454640L, (long)l) != NCPGrimMode3.Ghost;
        
            return bl;
        });
        this.G = new KeybindSetting("Control", ClientComponent113.b(new Object[]{(int)jb}), "Control the player while in freecam", () -> {
            boolean bl;
            long l = bb ^ 0x270579F49046L;
            long l2 = l ^ 0x3F2453632E1L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3665799964369583730L, (long)l) != NCPGrimMode3.Ghost;
        
            return bl;
        });
        this.H = new ToggleOption("LockOn", false, "Always look at the player");
        this.I = new ToggleOption("Follow", false, "Follow the player");
        this.J = new ToggleOption("KeepMovement", false, "Keep player movement when you go into freecam");
        this.K = new ToggleOption("SoftReload", true, "Soft reload the world");
        this.L = new ToggleOption("DisableOnTP", true, "Disable when you teleport/chorus/rubberband");
        this.p = true;
    }

    private NCPGrimMode3 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x7E2723AF44A6L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-6593206019358150271L, (long)l) != false) {
            return NCPGrimMode3.Ghost;
        }
    
        return (NCPGrimMode3)this.y.a();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        boolean bl;
        long l;
        block14: {
            block15: {
                CallSite callSite;
                block12: {
                    block13: {
                        l = (Long)objectArray[0];
                        long l2 = l;
                        long l3 = l2 ^ 0x6DC56EF633CEL;
                        long l4 = l2 ^ 0x3D997572FDFCL;
                        callSite = ZkmStringPool.a("r", (long)-301812366344149101L, (long)l);
                        
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l3;
                        bl = ClientComponent80.a(objectArray2);
                        if (callSite != false) break block12;
                    
                        {
                            if (bl) break block13;
                        }
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l4;
                        objectArray3[0] = false;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l);
                        return;
                    }
                    this.P = this.U = Freecam.l.player.getYRot();
                    this.Q = this.V = Freecam.l.player.getXRot();
                    this.W = Freecam.l.options.getCameraType();
                    this.X = (Boolean)Freecam.l.options.bobView().get();
                    this.M = this.R = Freecam.l.player.getX();
                    this.N = this.S = Freecam.l.player.getEyeY();
                    this.O = this.T = Freecam.l.player.getZ();
                    this.U = this.P;
                    this.V = this.Q;
                    this.Y = false;
                    this.Z = false;
                    this.aa = false;
                    this.ab = false;
                    this.ac = false;
                    this.ad = false;
                    bl = this.J.a();
                }
                
                if (l < 0L || callSite != false) break block14;
            
                {
                    if (bl) break block15;
                }
                Freecam.l.options.keyUp.setDown(false);
                Freecam.l.options.keyDown.setDown(false);
                Freecam.l.options.keyRight.setDown(false);
                Freecam.l.options.keyLeft.setDown(false);
                Freecam.l.options.keyJump.setDown(false);
                Freecam.l.options.keyShift.setDown(false);
            }
            bl = this.K.a();
        }
        
        if (!bl) return;
        Freecam.l.levelExtractor.allChanged();
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block21: {
            block23: {
                boolean bl;
                long l;
                block22: {
                    CallSite callSite;
                    long l2;
                    block20: {
                        long l3;
                        block19: {
                            block18: {
                                Freecam freecam;
                                long l4 = l = bb ^ 0x55ECBE4D5BE9L;
                                l3 = l4 ^ 0x28CC25FECD98L;
                                l2 = l4 ^ 0x6F7749678FE6L;
                                callSite = ZkmStringPool.a("r", (long)403628833874663877L, (long)l);
                                
                                freecam = this;
                                if (callSite != false) break block18;
                            
                                {
                                    if (freecam.W == null) break block19;
                                }
                                Freecam.l.options.setCameraType(this.W);
                                Freecam.l.options.bobView().set((Object)this.X);
                                freecam = this;
                            }
                            freecam.W = null;
                        }
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l3;
                        bl = ClientComponent80.a(objectArray);
                        if (callSite != false) break block20;
                    
                        {
                            if (!bl) break block21;
                        }
                        bl = this.K.a();
                    }
                    
                    if (callSite != false) break block22;
                
                    {
                        if (!bl) break block23;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    bl = ClientComponent80.b(objectArray);
                }
                
                if (bl) {
                    Freecam.l.levelExtractor.allChanged();
                }
            
            }
            Freecam.l.options.keyUp.setDown(false);
            Freecam.l.options.keyDown.setDown(false);
            Freecam.l.options.keyRight.setDown(false);
            Freecam.l.options.keyLeft.setDown(false);
            Freecam.l.options.keyJump.setDown(false);
            Freecam.l.options.keyShift.setDown(false);
        }
    }

    @EventHandler
    public void a(SingletonHolder5 singletonHolder5) {
        long l = bb ^ 0x2E078AD661E9L;
        long l2 = l ^ 0x166F5C143AE5L;
        
        if (Freecam.l.gui.screen() instanceof LevelLoadingScreen) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4491553791239007727L, (long)l);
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
        int n;
        long l;
        long l2;
        block25: {
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
            CallSite callSite;
            block24: {
                block23: {
                    Packet packet;
                    long l3;
                    block22: {
                        long l4 = l2 = bb ^ 0x5C54808B70C3L;
                        l = l4 ^ 0x643C56492BCFL;
                        l3 = l4 ^ 0x21741B38E6B2L;
                        Packet packet2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)3176780853739661197L, (long)l2);
                        
                        packet = packet2;
                        if (callSite == false) break block22;
                    
                        {
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    
                    n = this.L.a().booleanValue();
                    if (callSite == false) break block23;
                
                    {
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    n = ClientComponent80.a(objectArray) ? 1 : 0;
                }
                
                if (callSite == false) break block24;
            
                {
                    if (n == 0) return;
                }
                n = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)3370560164198589273L, (long)l2).contains(Relative.X) ? 1 : 0;
            }
            
            if (callSite == false) break block25;
        
            {
                if (n == 0) return;
            }
            double d = Freecam.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)3175068386896093629L, (long)l2).position()) - Options.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3422531427521084613L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=3)
    public void a(ClientComponent5 clientComponent5) {
        long l;
        block29: {
            HitResult hitResult;
            long l2;
            long l3;
            block28: {
                Freecam freecam;
                CallSite callSite;
                long l4;
                block27: {
                    long l5 = l3 = bb ^ 0x784FEB37E354L;
                    long l6 = l5 ^ 0x763E11AD388BL;
                    l4 = l5 ^ 0x485CBFDA6870L;
                    l = l5 ^ 0x1CDC6EC91C32L;
                    long l7 = l5 ^ 0x5CB8D7F541F3L;
                    l2 = l5 ^ 0x41E8D2F89CD9L;
                    callSite = ZkmStringPool.a("r", (long)-4817488299657600648L, (long)l3);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l7;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4741682307480423780L, (long)l3) == NCPGrimMode3.Ghost) {
                        return;
                    }
                
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l7;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = true;
                    objectArray2[1] = l6;
                    objectArray2[0] = ((NCPGrimMode3)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4741682307480423780L, (long)l3))).interactMode;
                    if (clientComponent5.b(objectArray2)) {
                        return;
                    }
                
                    
                    freecam = this;
                    if (callSite != false) break block27;
                
                    {
                        if (freecam.z.a() == SmartMode2.Off) return;
                    }
                    freecam = this;
                }
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                if (ZkmStringPool.a("\u00fd", (Object)freecam, (Object)objectArray, (long)-4889200513956580084L, (long)l3) == false) return;
            
                {
                    hitResult = Freecam.l.hitResult;
                    if (callSite != false) break block28;
                    if (hitResult == null) return;
                }
                hitResult = Freecam.l.hitResult;
            }
            
            if (hitResult.getLocation() == null) return;
        
            {
                if (this.z.a() != SmartMode2.Smart) break block29;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (!BaritoneBlockHelper.c(objectArray)) break block29;
                return;
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = Freecam.l.hitResult.getLocation();
        float[] fArray = ClientComponent102.a(objectArray);
        clientComponent5.e = fArray[0];
        clientComponent5.f = fArray[1];
        clientComponent5.b(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        Freecam freecam;
        CallSite callSite;
        long l;
        long l2;
        block18: {
            PlayerCameraMode playerCameraMode;
            Object object;
            block17: {
                block15: {
                    block16: {
                        l2 = (Long)objectArray[0];
                        long l3 = l2 = bb ^ l2;
                        l = l3 ^ 0x498D065E37C2L;
                        long l4 = l3 ^ 0x61D2FC40BFB5L;
                        callSite = ZkmStringPool.a("r", (long)4739801300871629404L, (long)l2);
                        
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4644359631880719578L, (long)l2);
                        if (callSite == false) break block15;
                    
                        {
                            if (object != NCPGrimMode3.Ghost) break block16;
                            return true;
                        }
                    }
                    object = this.F.a();
                }
                
                playerCameraMode = PlayerCameraMode.Camera;
                if (callSite == false) break block17;
            
                {
                    if (object == playerCameraMode) return true;
                    freecam = x;
                    if (l2 <= 0L) break block18;
                }
                object = freecam.F.a();
                playerCameraMode = PlayerCameraMode.Dynamic;
            }
            if (object != playerCameraMode) return false;
            freecam = x;
        }
        
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        boolean bl = freecam.G.a(new Object[0]).d(objectArray3);
        if (callSite == false) return bl;
        if (bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        Freecam freecam;
        CallSite callSite;
        long l;
        long l2;
        block18: {
            PlayerCameraMode playerCameraMode;
            Object object;
            block17: {
                block15: {
                    block16: {
                        l2 = (Long)objectArray[0];
                        long l3 = l2 = bb ^ l2;
                        l = l3 ^ 0x1DD6090CFB9DL;
                        long l4 = l3 ^ 0x3589F31273EAL;
                        callSite = ZkmStringPool.a("r", (long)-8125128303797742751L, (long)l2);
                        
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8346506971838889851L, (long)l2);
                        if (callSite != false) break block15;
                    
                        {
                            if (object != NCPGrimMode3.Ghost) break block16;
                            return false;
                        }
                    }
                    object = this.F.a();
                }
                
                playerCameraMode = PlayerCameraMode.Camera;
                if (callSite != false) break block17;
            
                {
                    if (object == playerCameraMode) return true;
                    freecam = x;
                    if (l2 <= 0L) break block18;
                }
                object = freecam.F.a();
                playerCameraMode = PlayerCameraMode.Dynamic;
            }
            if (object != playerCameraMode) return false;
            freecam = x;
        }
        
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        boolean bl = freecam.G.a(new Object[0]).d(objectArray3);
        if (callSite != false) return bl;
        if (bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PlayerHelper2 var1_1) {
        block116: {
            block115: {
                block114: {
                    block113: {
                        block112: {
                            block111: {
                                block110: {
                                    block109: {
                                        block108: {
                                            block107: {
                                                block96: {
                                                    block124: {
                                                        block106: {
                                                            block123: {
                                                                block105: {
                                                                    block122: {
                                                                        block104: {
                                                                            block121: {
                                                                                block103: {
                                                                                    block101: {
                                                                                        block120: {
                                                                                            block100: {
                                                                                                block119: {
                                                                                                    block99: {
                                                                                                        block118: {
                                                                                                            block98: {
                                                                                                                block117: {
                                                                                                                    block97: {
                                                                                                                        block95: {
                                                                                                                            block94: {
                                                                                                                                v0 = var2_2 = Freecam.bb ^ 52196528821882L;
                                                                                                                                var4_3 = v0 ^ 82672352252161L;
                                                                                                                                var6_4 = v0 ^ 87376667395294L;
                                                                                                                                var8_5 = v0 ^ 113196918504947L;
                                                                                                                                var10_6 = v0 ^ 9072370517089L;
                                                                                                                                var12_7 = v0 ^ 67261558877950L;
                                                                                                                                var14_8 = ZkmStringPool.a("r", (long)5191103209287324758L, (long)var2_2);
                                                                                                                                
                                                                                                                                v1 = this.W.isFirstPerson();
                                                                                                                            
                                                                                                                                {
                                                                                                                                    if (v1) break block94;
                                                                                                                                }
                                                                                                                                Freecam.l.options.setCameraType(CameraType.FIRST_PERSON);
                                                                                                                            }
                                                                                                                            Freecam.l.options.bobView().set((Object)false);
                                                                                                                            
                                                                                                                            
                                                                                                                            if (!Freecam.l.getCameraEntity().isInWall()) break block95;
                                                                                                                        
                                                                                                                            Freecam.l.getCameraEntity().noPhysics = true;
                                                                                                                        
                                                                                                                        }
                                                                                                                        
                                                                                                                        v6 = new Object[1];
                                                                                                                        v6[0] = var4_3;
                                                                                                                        v7 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)5304948331896578051L, (long)var2_2);
                                                                                                                    
                                                                                                                        if (v7 == false) ** GOTO lbl314
                                                                                                                        var15_9 = this.Y;
                                                                                                                        var16_11 = this.Z;
                                                                                                                        var17_12 = this.aa;
                                                                                                                        var18_13 = this.ab;
                                                                                                                        
                                                                                                                        v9 = GhostRotations.x;
                                                                                                                    
                                                                                                                        {
                                                                                                                            v12 = new Object[1];
                                                                                                                            v12[0] = var12_7;
                                                                                                                            if (!v9.b(v12)) break block96;
                                                                                                                        }
                                                                                                                        v13 = new Object[2];
                                                                                                                        v13[1] = var8_5;
                                                                                                                        v13[0] = Float.valueOf(1.0f);
                                                                                                                        var19_14 = GhostRotations.x.b(v13);
                                                                                                                        v14 = new Object[2];
                                                                                                                        v14[1] = Float.valueOf(1.0f);
                                                                                                                        v14[0] = var6_4;
                                                                                                                        var20_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)5203946155535872391L, (long)var2_2);
                                                                                                                        
                                                                                                                        if (!var15_9) break block97;
                                                                                                                    
                                                                                                                        v16 = 1;
                                                                                                                        break block117;
                                                                                                                    }
                                                                                                                    v16 = 0;
                                                                                                                }
                                                                                                                
                                                                                                                if (!var16_11) break block98;
                                                                                                            
                                                                                                                v18 = 1;
                                                                                                                break block118;
                                                                                                            }
                                                                                                            v18 = 0;
                                                                                                        }
                                                                                                        var21_18 = v16 - v18;
                                                                                                        
                                                                                                        if (!var18_13) break block99;
                                                                                                    
                                                                                                        v20 = 1;
                                                                                                        break block119;
                                                                                                    }
                                                                                                    v20 = 0;
                                                                                                }
                                                                                                
                                                                                                if (!var17_12) break block100;
                                                                                            
                                                                                                v22 = 1;
                                                                                                break block120;
                                                                                            }
                                                                                            v22 = 0;
                                                                                        }
                                                                                        var22_20 = v20 - v22;
                                                                                        
                                                                                        v23 = var21_18;
                                                                                    
                                                                                        {
                                                                                            if (v23 != 0.0f) break block101;
                                                                                            if (var22_20 == 0.0f) break block96;
                                                                                        }
                                                                                    }
                                                                                    var23_21 = (double)var22_20 * Math.cos(Math.toRadians(var19_14)) - (double)var21_18 * Math.sin(Math.toRadians(var19_14));
                                                                                    var25_22 = (double)var21_18 * Math.cos(Math.toRadians(var19_14)) + (double)var22_20 * Math.sin(Math.toRadians(var19_14));
                                                                                    var27_23 = null;
                                                                                    var28_25 = Math.max(Math.abs(var21_18), Math.abs(var22_20));
                                                                                    for (var30_26 = -var28_25; var30_26 <= var28_25; var30_26 += var28_25) {
                                                                                        for (var32_28 = -var28_25; var32_28 <= var28_25; var32_28 += var28_25) {
                                                                                            block102: {
                                                                                                var34_29 = var32_28 * Math.cos(Math.toRadians((double)var20_16)) - var30_26 * Math.sin(Math.toRadians((double)var20_16));
                                                                                                var36_30 = var30_26 * Math.cos(Math.toRadians((double)var20_16)) + var32_28 * Math.sin(Math.toRadians((double)var20_16));
                                                                                                var38_31 = var34_29 - var23_21;
                                                                                                var40_32 = var36_30 - var25_22;
                                                                                                var42_33 = Math.sqrt(var38_31 * var38_31 + var40_32 * var40_32);
                                                                                                
                                                                                                
                                                                                                v28 = var27_23;
                                                                                            
                                                                                            
                                                                                                {
                                                                                                    if (v28 == null) break block102;
                                                                                                    v34 = var27_23[0];
                                                                                                    v35 = var42_33;
                                                                                                }
                                                                                                if (!(v34 > v35)) continue;
                                                                                            }
                                                                                            v36 = new double[3];
                                                                                            v36[0] = var42_33;
                                                                                            v36[1] = var30_26;
                                                                                            v36[2] = var32_28;
                                                                                            var27_23 = v36;
                                                                                        }
                                                                                    }
                                                                                    
                                                                                    if (var27_23 == null) break block96;
                                                                                
                                                                                    
                                                                                    if (!(var27_23[1] > 0.0)) break block103;
                                                                                
                                                                                    v39 = true;
                                                                                    break block121;
                                                                                }
                                                                                v39 = false;
                                                                            }
                                                                            var15_9 = v39;
                                                                            
                                                                            if (!(var27_23[1] < 0.0)) break block104;
                                                                        
                                                                            v41 = true;
                                                                            break block122;
                                                                        }
                                                                        v41 = false;
                                                                    }
                                                                    var16_11 = v41;
                                                                    
                                                                    if (!(var27_23[2] > 0.0)) break block105;
                                                                
                                                                    v43 = true;
                                                                    break block123;
                                                                }
                                                                v43 = false;
                                                            }
                                                            var18_13 = v43;
                                                            
                                                            if (!(var27_23[2] < 0.0)) break block106;
                                                        
                                                            v45 = true;
                                                            break block124;
                                                        }
                                                        v45 = false;
                                                    }
                                                    var17_12 = v45;
                                                }
                                                v46 = new Object[2];
                                                v46[1] = Float.valueOf(1.0f);
                                                v46[0] = var6_4;
                                                var19_15 = Vec3.directionFromRotation((float)0.0f, (float)ZkmStringPool.a("\u00fd", (Object)this, (Object)v46, (long)5203946155535872391L, (long)var2_2));
                                                v47 = new Object[2];
                                                v47[1] = Float.valueOf(1.0f);
                                                v47[0] = var6_4;
                                                var20_17 = Vec3.directionFromRotation((float)0.0f, (float)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v47, (long)5203946155535872391L, (long)var2_2) + 90.0f));
                                                var21_19 = 0.0;
                                                var23_21 = 0.0;
                                                var25_22 = 0.0;
                                                var27_24 = 1.0;
                                                
                                                if (!Freecam.l.options.keySprint.isDown()) break block107;
                                            
                                                var27_24 = 1.2;
                                            }
                                            var29_34 = false;
                                            
                                            if (!var15_9) break block108;
                                        
                                            var21_19 += var19_15.x * var27_24 * this.A.a(new Object[0]);
                                            var25_22 += var19_15.z * var27_24 * this.A.a(new Object[0]);
                                            var29_34 = true;
                                        }
                                        
                                        if (!var16_11) break block109;
                                    
                                        var21_19 -= var19_15.x * var27_24 * this.A.a(new Object[0]);
                                        var25_22 -= var19_15.z * var27_24 * this.A.a(new Object[0]);
                                        var29_34 = true;
                                    }
                                    var30_27 = false;
                                    
                                    if (!var17_12) break block110;
                                
                                    var21_19 += var20_17.x * var27_24 * this.A.a(new Object[0]);
                                    var25_22 += var20_17.z * var27_24 * this.A.a(new Object[0]);
                                    var30_27 = true;
                                }
                                
                                if (!var18_13) break block111;
                            
                                var21_19 -= var20_17.x * var27_24 * this.A.a(new Object[0]);
                                var25_22 -= var20_17.z * var27_24 * this.A.a(new Object[0]);
                                var30_27 = true;
                            }
                            
                            
                            if (!var29_34) break block112;
                        
                        
                            {
                                v56 = var30_27;
                            }
                            if (v56) {
                                var31_35 = 1.0 / Math.sqrt(2.0);
                                var21_19 *= var31_35;
                                var25_22 *= var31_35;
                            }
                        }
                        
                        if (!this.ac) break block113;
                    
                        var23_21 += var27_24 * this.B.a(new Object[0]);
                    }
                    
                    v58 = this.ad;
                
                    if (v58) {
                        var23_21 -= var27_24 * this.B.a(new Object[0]);
                    }
                    this.R = this.M;
                    this.S = this.N;
                    this.T = this.O;
                    this.M += var21_19;
                    this.N += var23_21;
                    
                    this.O += var25_22;
                    break block114;
lbl314:
                    // 1 sources

                    this.R = this.M;
                    this.S = this.N;
                    this.T = this.O;
                    this.U = this.P;
                    v60 = this;
                
                    v60.V = this.Q;
                }
                
                v62 = this.I.a();
            
                {
                    if (!v62) break block115;
                }
                this.M += Freecam.l.player.getX() - Freecam.l.player.xo;
                this.N += Freecam.l.player.getY() - Freecam.l.player.yo;
                this.O += Freecam.l.player.getZ() - Freecam.l.player.zo;
            }
            
            v65 = this.H.a();
        
            
            if (!v65) break block116;
            this.U = this.P;
            v67 = this;
        
            v67.V = this.Q;
            v69 = new Object[3];
            v69[2] = var10_6;
            v69[1] = Freecam.l.player.position().add(0.0, (double)Freecam.l.player.getBbHeight() * 0.5, 0.0);
            v69[0] = new Vec3(this.M, this.N, this.O);
            var15_10 = ClientComponent102.b(v69);
            this.P = var15_10[0];
            this.Q = var15_10[1];
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState2 moduleState2) {
        block13: {
            block15: {
                Freecam freecam;
                long l;
                block14: {
                    long l2 = bb ^ 0x2EB56DF3747BL;
                    l = l2 ^ 0x22D84BB8C50CL;
                    CallSite callSite = ZkmStringPool.a("r", (long)3029657083873752663L, (long)l2);
                    
                    if (!this.C.a().booleanValue()) break block13;
                
                    {
                        if (Freecam.l.gui.screen() != null) break block13;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l;
                        objectArray[0] = Mth.clamp((double)(this.A.a(new Object[0]) + moduleState2.d * this.D.a(new Object[0])), (double)this.A.p, (double)this.A.q);
                        this.A.c(objectArray);
                        freecam = this;
                        if (callSite != false) break block14;
                    }
                    if (!freecam.E.a().booleanValue()) break block15;
                    freecam = this;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = Mth.clamp((double)(this.B.a(new Object[0]) + moduleState2.d * this.D.a(new Object[0])), (double)this.B.p, (double)this.B.q);
                freecam.B.c(objectArray);
            }
            moduleState2.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(KeyRepeatState var1_1) {
        block85: {
            block84: {
                block83: {
                    v0 = var2_2 = Freecam.bb ^ 132657482515527L;
                    var4_3 = v0 ^ 31812313154364L;
                    var6_4 = v0 ^ 6073648730678L;
                    var8_5 = v0 ^ 94395766938628L;
                    v1 = v0 ^ 64773868598479L;
                    var10_6 = (int)(v1 >>> 32);
                    var11_7 = (int)(v1 << 32 >>> 48);
                    var12_8 = (int)(v1 << 48 >>> 48);
                    var13_9 = ZkmStringPool.a("r", (long)1889214977469204075L, (long)var2_2);
                    
                    v2 = new Object[1];
                    v2[0] = var6_4;
                    v3 = ClientComponent80.a(v2);
                
                    {
                        if (v3) break block83;
                    }
                    v6 = new Object[2];
                    v6[1] = var8_5;
                    v6[0] = false;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)1990729567015020996L, (long)var2_2);
                    return;
                }
                v7 = new Object[1];
                v7[0] = var4_3;
                
                
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)1991613275698065982L, (long)var2_2) != false) break block84;
            
                this.Y = false;
                this.Z = false;
                this.aa = false;
                this.ab = false;
                this.ac = false;
                this.ad = false;
                return;
            
            }
            
            if (!this.J.a().booleanValue()) {
                Freecam.l.options.keyUp.setDown(false);
                Freecam.l.options.keyDown.setDown(false);
                Freecam.l.options.keyRight.setDown(false);
                Freecam.l.options.keyLeft.setDown(false);
                Freecam.l.options.keyJump.setDown(false);
                Freecam.l.options.keyShift.setDown(false);
            }
        
            
            v11 = Freecam.l;
        
            {
                if (v11.gui.screen() == null || var1_1.g == PressRepeatMode.Release) break block85;
            }
            if (ZkmStringPool.a("\u00fd", (Object)NoSlow.x, (Object)new Object[0], (long)1779411060043690284L, (long)var2_2) == false) return;
            
            
            if (NoSlow.x.H.a() == NCPStrictMode2.Off) return;
        
            v18 = NoSlow.x;
        
            
            v20 = new Object[4];
            v20[3] = (int)((short)var12_8);
            v20[2] = Freecam.l.gui.screen();
            v20[1] = var11_7;
            v20[0] = var10_6;
            if (ZkmStringPool.a("\u00fd", (Object)v18, (Object)v20, (long)1931027477475848726L, (long)var2_2) == false) {
                return;
            }
        
        }
        
        
        if (!Freecam.l.options.keyUp.matches(var1_1.f)) ** GOTO lbl120
    
    
        {
            v25 = this;
            v26 = var1_1.g != PressRepeatMode.Release;
        }
        
        v25.Y = v26;
        var1_1.a(new Object[0]);
        return;
lbl120:
        // 1 sources

        v27 = Freecam.l.options.keyDown.matches(var1_1.f);
    
        
        
        if (!v27) ** GOTO lbl141
    
    
        {
            v32 = this;
            v33 = var1_1.g != PressRepeatMode.Release;
        }
        
        v32.Z = v33;
        var1_1.a(new Object[0]);
        return;
lbl141:
        // 1 sources

        v34 = Freecam.l.options.keyRight.matches(var1_1.f);
    
        
        
        if (!v34) ** GOTO lbl162
    
    
        {
            v39 = this;
            v40 = var1_1.g != PressRepeatMode.Release;
        }
        
        v39.aa = v40;
        var1_1.a(new Object[0]);
        return;
lbl162:
        // 1 sources

        v41 = Freecam.l.options.keyLeft.matches(var1_1.f);
    
        
        
        if (!v41) ** GOTO lbl183
    
    
        {
            v46 = this;
            v47 = var1_1.g != PressRepeatMode.Release;
        }
        
        v46.ab = v47;
        var1_1.a(new Object[0]);
        return;
lbl183:
        // 1 sources

        v48 = Freecam.l.options.keyJump.matches(var1_1.f);
    
        
        
        if (!v48) ** GOTO lbl204
    
    
        {
            v53 = this;
            v54 = var1_1.g != PressRepeatMode.Release;
        }
        
        v53.ac = v54;
        var1_1.a(new Object[0]);
        return;
lbl204:
        // 1 sources

        v55 = Freecam.l.options.keyShift.matches(var1_1.f);
    
        
        if (v55 == false) return;
    
        {
            this.ad = var1_1.g != PressRepeatMode.Release;
        }
        var1_1.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState var1_1) {
        block83: {
            block82: {
                block81: {
                    v0 = var2_2 = Freecam.bb ^ 85027855033765L;
                    var4_3 = v0 ^ 45205816812254L;
                    var6_4 = v0 ^ 53281429386196L;
                    var8_5 = v0 ^ 105731746381286L;
                    v1 = v0 ^ 16608544855341L;
                    var10_6 = (int)(v1 >>> 32);
                    var11_7 = (int)(v1 << 32 >>> 48);
                    var12_8 = (int)(v1 << 48 >>> 48);
                    var13_9 = ZkmStringPool.a("r", (long)4138843634847527659L, (long)var2_2);
                    
                    v2 = new Object[1];
                    v2[0] = var6_4;
                    v3 = ClientComponent80.a(v2);
                
                    {
                        if (v3) break block81;
                    }
                    v6 = new Object[2];
                    v6[1] = var8_5;
                    v6[0] = false;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)4197997026569029670L, (long)var2_2);
                    return;
                }
                v7 = new Object[1];
                v7[0] = var4_3;
                
                
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)4197799378853319644L, (long)var2_2) != false) break block82;
            
                this.Y = false;
                this.Z = false;
                this.aa = false;
                this.ab = false;
                this.ac = false;
                this.ad = false;
                return;
            
            }
            
            if (!this.J.a().booleanValue()) {
                Freecam.l.options.keyUp.setDown(false);
                Freecam.l.options.keyDown.setDown(false);
                Freecam.l.options.keyRight.setDown(false);
                Freecam.l.options.keyLeft.setDown(false);
                Freecam.l.options.keyJump.setDown(false);
                Freecam.l.options.keyShift.setDown(false);
            }
        
            
            if (Freecam.l.gui.screen() == null) break block83;
        
            {
                if (var1_1.f == PressRepeatMode.Release) break block83;
                if (ZkmStringPool.a("\u00fd", (Object)NoSlow.x, (Object)new Object[0], (long)4130796044135502030L, (long)var2_2) == false) return;
            }
            
            
            if (NoSlow.x.H.a() == NCPStrictMode2.Off) return;
        
            v16 = NoSlow.x;
        
            
            v18 = new Object[4];
            v18[3] = (int)((short)var12_8);
            v18[2] = Freecam.l.gui.screen();
            v18[1] = var11_7;
            v18[0] = var10_6;
            if (ZkmStringPool.a("\u00fd", (Object)v16, (Object)v18, (long)4264441218922992628L, (long)var2_2) == false) {
                return;
            }
        
        }
        var14_10 = new MouseButtonEvent(0.0, 0.0, var1_1.e);
        
        v20 = Freecam.l.options.keyUp.matchesMouse(var14_10);
    
        {
            if (!v20) ** GOTO lbl119
            v24 = this;
            v25 = var1_1.f != PressRepeatMode.Release;
        }
        
        v24.Y = v25;
        var1_1.a(new Object[0]);
        return;
lbl119:
        // 1 sources

        v26 = Freecam.l.options.keyDown.matchesMouse(var14_10);
    
        
        
        if (!v26) ** GOTO lbl140
    
    
        {
            v31 = this;
            v32 = var1_1.f != PressRepeatMode.Release;
        }
        
        v31.Z = v32;
        var1_1.a(new Object[0]);
        return;
lbl140:
        // 1 sources

        v33 = Freecam.l.options.keyRight.matchesMouse(var14_10);
    
        
        
        if (!v33) ** GOTO lbl161
    
    
        {
            v38 = this;
            v39 = var1_1.f != PressRepeatMode.Release;
        }
        
        v38.aa = v39;
        var1_1.a(new Object[0]);
        return;
lbl161:
        // 1 sources

        v40 = Freecam.l.options.keyLeft.matchesMouse(var14_10);
    
        
        
        if (!v40) ** GOTO lbl182
    
    
        {
            v45 = this;
            v46 = var1_1.f != PressRepeatMode.Release;
        }
        
        v45.ab = v46;
        var1_1.a(new Object[0]);
        return;
lbl182:
        // 1 sources

        v47 = Freecam.l.options.keyJump.matchesMouse(var14_10);
    
        
        
        if (!v47) ** GOTO lbl203
    
    
        {
            v52 = this;
            v53 = var1_1.f != PressRepeatMode.Release;
        }
        
        v52.ac = v53;
        var1_1.a(new Object[0]);
        return;
lbl203:
        // 1 sources

        v54 = Freecam.l.options.keyShift.matchesMouse(var14_10);
    
        
        if (v54 == false) return;
    
        {
            this.ad = var1_1.f != PressRepeatMode.Release;
        }
        var1_1.a(new Object[0]);
    }

    @EventHandler
    private void a(ModuleState28 moduleState28) {
        moduleState28.a(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a(Object[] objectArray) {
        block5: {
            Freecam freecam;
            double d;
            double d2;
            block6: {
                d2 = (Double)objectArray[0];
                long l = (Long)objectArray[1];
                d = (Double)objectArray[2];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)1733490955724997714L, (long)l);
                
                freecam = this;
                if (callSite != false) break block5;
            
                if (!freecam.H.a().booleanValue()) break block6;
                return;
            }
            this.U = this.P;
            this.V = this.Q;
            this.P = (float)((double)this.P + d2);
            this.Q = (float)((double)this.Q + d);
            freecam = this;
        }
        freecam.Q = Mth.clamp((float)this.Q, (float)-90.0f, (float)90.0f);
    }

    public double a(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        return Mth.lerp((double)f, (double)this.R, (double)this.M);
    }

    public double b(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        return Mth.lerp((double)f, (double)this.S, (double)this.N);
    }

    public double c(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        return Mth.lerp((double)f, (double)this.T, (double)this.O);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float a(Object[] objectArray) {
        float f;
        float f2;
        float f3;
        block5: {
            long l = (Long)objectArray[0];
            f3 = ((Float)objectArray[1]).floatValue();
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)5405375195384190815L, (long)l);
            
            f2 = f3;
            f = 1.0f;
            if (callSite != false) return Mth.lerp((float)f2, (float)f, (float)this.Q);
        
            if (f2 != f) break block5;
            return this.Q;
        }
        f2 = f3;
        f = this.V;
        return Mth.lerp((float)f2, (float)f, (float)this.Q);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float b(Object[] objectArray) {
        float f;
        float f2;
        float f3;
        block5: {
            long l = (Long)objectArray[0];
            f3 = ((Float)objectArray[1]).floatValue();
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-3163729891775750269L, (long)l);
            
            f2 = f3;
            f = 1.0f;
            if (callSite == false) return Mth.lerp((float)f2, (float)f, (float)this.P);
        
            if (f2 != f) break block5;
            return this.P;
        }
        f2 = f3;
        f = this.U;
        return Mth.lerp((float)f2, (float)f, (float)this.P);
    }

    public final Vec3 a(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        double d = Mth.lerp((double)f, (double)this.R, (double)this.M);
        double d2 = Mth.lerp((double)f, (double)this.S, (double)this.N);
        double d3 = Mth.lerp((double)f, (double)this.T, (double)this.O);
        return new Vec3(d, d2, d3);
    }

    public final AABB a(Object[] objectArray) {
        return new AABB(this.M - 0.3, this.N - 1.6, this.O - 0.3, this.M + 0.3, this.N + 0.2, this.O + 0.3);
    }

    public final Vec3 b(Object[] objectArray) {
        float f = this.Q * ((float)Math.PI / 180);
        float f2 = -this.P * ((float)Math.PI / 180);
        float f3 = Mth.cos((double)f2);
        float f4 = Mth.sin((double)f2);
        float f5 = Mth.cos((double)f);
        float f6 = Mth.sin((double)f);
        return new Vec3((double)(f4 * f5), (double)(-f6), (double)(f3 * f5));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 36754639641193L;
        fb = new HashMap(13);
        long l = bb ^ 0x2B710833FAA5L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 3479941705928511169L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                jb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new Freecam();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

