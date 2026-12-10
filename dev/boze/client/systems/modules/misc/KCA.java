/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.InputConstants
 *  com.mojang.blaze3d.platform.InputConstants$Key
 *  com.mojang.blaze3d.platform.Window
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.Minecraft
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundSwingPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.projectile.ProjectileUtil
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.misc;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AnarchyGhostMode5;
import dev.boze.client.enums.FriendPingMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.PingIdTaskHelper;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class KCA
extends Module {
    public static final KCA x;
    private KeybindSetting y;
    private final ModeOption z;
    private ValueSetting2 A;
    private ModeOption B;
    private ModeOption C;
    private ModeOption D;
    private ModeOption E;
    private ModeOption F;
    private final ToggleOption G;
    private final Value0Setting H;
    private final ToggleOption I;
    private final ValueSetting2 J;
    private final ToggleOption K;
    private LongState16 L;
    private final LinkedList M;
    private int N;
    private final LongState16 O;
    private boolean P;
    private boolean Q;
    private static final long R;
    private static final Map U;
    private static final long Y;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a() {
        Object object;
        block8: {
            long l = R ^ 0x5C2F5F403D4AL;
            long l2 = l ^ 0x2E4003CF5F39L;
            CallSite callSite = ZkmStringPool.a("r", (long)-4753118362646545370L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-4674900885135906274L, (long)l);
            if (callSite == null) return (boolean)object;
        
            {
                if (object == false && this.z.a() != AnarchyGhostMode5.Ghost) break block8;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    private boolean b() {
        Object object;
        block2: {
            block3: {
                long l = R ^ 0x273DDAC13D3BL;
                CallSite callSite = ZkmStringPool.a("r", (long)-4721756912971809705L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (long)-4826812469191152020L, (long)l);
                if (callSite == null) break block2;
                if (object != false) break block3;
            
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    public KCA() {
        long l = R ^ 0xF9BD251382AL;
        long l2 = l ^ 0x50E3C3087D94L;
        super("KCA", "Key Click Action\nGhost mode supports all actions via vanilla key binds (no packets)\n", HudGraphMode.Misc, l2);
        this.y = new KeybindSetting("Key", ClientComponent113.b(new Object[]{345}), "Key to run actions");
        this.z = new ModeOption("Mode", AnarchyGhostMode5.Anarchy, "Mode for KCA\n - Anarchy: Direct packet-based actions (blatant)\n - Ghost: Vanilla key-bind based actions (legit)\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = R ^ 0x6F101866DF7CL;
                    long l2 = l ^ 0x1D7F44E9BD0FL;
                    CallSite callSite = ZkmStringPool.a("r", (long)6647237419990392336L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)6712994948200155176L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.A = new ValueSetting2("XpDelay", 0, 0, 5, 1, "Delay for throwing xp when middle clicking", this::b);
        this.B = new ModeOption("Air", FriendPingMode.EP, "What to do when facing the air");
        this.C = new ModeOption("Entity", FriendPingMode.Friend, "What to do when facing an entity");
        this.D = new ModeOption("Block", FriendPingMode.XP, "What to do when facing a block");
        this.E = new ModeOption("Flying", FriendPingMode.Rocket, "What to do when elytra flying");
        this.F = new ModeOption("Swap", SilentAltMode.Silent, "Swap mode for item actions", () -> {
            Object object;
            block28: {
                block29: {
                    CallSite callSite;
                    long l;
                    block27: {
                        l = R ^ 0x3D2032970AA4L;
                        callSite = ZkmStringPool.a("r", (long)-8509576753834374200L, (long)l);
                        
                        object = ZkmStringPool.a("\u00fd", (Object)this, (long)-8410761987267653801L, (long)l);
                        if (callSite == null) break block27;
                    
                        {
                            if (object == false) break block28;
                        }
                        object = ((FriendPingMode)this.B.a()).a;
                    }
                    
                    if (callSite == null) return (boolean)object;
                
                    {
                        if (object != false) break block29;
                        if (((FriendPingMode)this.C.a()).a) break block29;
                    }
                    if (((FriendPingMode)this.D.a()).a) break block29;
                    boolean bl = ((FriendPingMode)this.E.a()).a;
                    if (!bl) break block28;
                }
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.G = new ToggleOption("MultiTask", false, "Perform actions while already using items", () -> {
            Object object;
            block28: {
                block29: {
                    CallSite callSite;
                    long l;
                    block27: {
                        l = R ^ 0x586C97599C9FL;
                        callSite = ZkmStringPool.a("r", (long)2295864166135193075L, (long)l);
                        
                        object = ZkmStringPool.a("\u00fd", (Object)this, (long)2125028065523472748L, (long)l);
                        if (callSite == null) break block27;
                    
                        {
                            if (object == false) break block28;
                        }
                        object = ((FriendPingMode)this.B.a()).a;
                    }
                    
                    if (callSite == null) return (boolean)object;
                
                    {
                        if (object != false) break block29;
                        if (((FriendPingMode)this.C.a()).a) break block29;
                    }
                    if (((FriendPingMode)this.D.a()).a) break block29;
                    boolean bl = ((FriendPingMode)this.E.a()).a;
                    if (!bl) break block28;
                }
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.H = new Value0Setting("SwapDelay", new int[]{1, 3}, 0, 20, 1, "Min delay in ticks between hotbar swaps in ghost mode\nGates both swap-to and swap-back; useful to slow down swap-back\neven if the user doesn't press often\n", this::a);
        this.I = new ToggleOption("SwapBack", true, "Swap back to the previous hotbar slot after release\nWhen off, you stay on the swapped slot until you change it manually\n", this::a);
        this.J = new ValueSetting2("FriendRange", 5, 1, 100, 1, "Custom reach distance for friend entities", () -> {
            boolean bl;
            long l = R ^ 0x6219ACBD839EL;
            
            bl = this.C.a() == FriendPingMode.Friend;
        
            return bl;
        });
        this.K = new ToggleOption("FriendWalls", true, "Allow targeting friends through walls", () -> {
            boolean bl;
            long l = R ^ 0x272A11E4F6FDL;
            
            bl = this.C.a() == FriendPingMode.Friend;
        
            return bl;
        });
        this.L = new LongState16();
        this.M = new LinkedList();
        this.N = -1;
        this.O = new LongState16();
        this.P = false;
        this.Q = false;
        this.p = true;
    }

    @Override
    public void l() {
        long l = R ^ 0x5C3E669285F2L;
        long l2 = l ^ 0x5C34A1285FEDL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)536281525500816321L, (long)l);
        this.N = -1;
        this.P = false;
        this.M.clear();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(Object[] objectArray) {
        Minecraft minecraft;
        block12: {
            block13: {
                CallSite callSite;
                long l;
                block10: {
                    KCA kCA;
                    block11: {
                        l = (Long)objectArray[0];
                        l = R ^ l;
                        callSite = ZkmStringPool.a("r", (long)-2508790235852660991L, (long)l);
                        
                        kCA = this;
                        if (callSite == null) break block10;
                    
                        if (kCA.Q) break block11;
                        return;
                    }
                    kCA = this;
                }
                
                kCA.Q = false;
                minecraft = KCA.l;
                if (callSite == null) break block12;
            
                if (minecraft.getWindow() != null) break block13;
                return;
            }
            minecraft = l;
        }
        InputConstants.Key key = ((KeyBindingAccessor)minecraft.options.keyUse).getKey();
        KeyMapping.set((InputConstants.Key)key, (boolean)InputConstants.isKeyDown((Window)l.getWindow(), (int)key.getValue()));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Player a(Object[] objectArray) {
        block18: {
            Player player;
            block21: {
                boolean bl;
                block20: {
                    Player player2;
                    Entity entity2;
                    CallSite callSite;
                    long l;
                    long l2;
                    block19: {
                        EntityHitResult entityHitResult;
                        block17: {
                            l2 = (Long)objectArray[0];
                            l = (l2 = R ^ l2) ^ 0x7D8A7122E7D1L;
                            Vec3 vec3 = KCA.l.player.getEyePosition(1.0f);
                            Vec3 vec32 = KCA.l.player.getViewVector(1.0f);
                            callSite = ZkmStringPool.a("r", (long)5054382733541704715L, (long)l2);
                            double d = this.J.a(new Object[0]).intValue();
                            Vec3 vec33 = vec3.add(vec32.scale(d));
                            AABB aABB = KCA.l.player.getBoundingBox().expandTowards(vec32.scale(d)).inflate(1.0, 1.0, 1.0);
                            EntityHitResult entityHitResult2 = ProjectileUtil.getEntityHitResult((Entity)KCA.l.player, (Vec3)vec3, (Vec3)vec33, (AABB)aABB, entity -> {
                                boolean bl;
                                CallSite callSite;
                                long l;
                                block13: {
                                    block12: {
                                        l = R ^ 0x54D351FB6473L;
                                        callSite = ZkmStringPool.a("r", (long)-1787787265302616801L, (long)l);
                                        
                                        bl = entity.isSpectator();
                                        if (callSite == null) break block12;
                                    
                                        {
                                            if (bl) return false;
                                        }
                                        bl = entity.isPickable();
                                    }
                                    
                                    if (callSite == null) break block13;
                                
                                    {
                                        if (!bl) return false;
                                    }
                                    bl = entity instanceof Player;
                                }
                                
                                if (callSite == null) return bl;
                                if (!bl) return false;
                                return true;
                            
                            }, (double)(d * d));
                            
                            entityHitResult = entityHitResult2;
                            if (callSite == null) break block17;
                            if (entityHitResult == null) break block18;
                        
                            entityHitResult = entityHitResult2;
                        }
                        Entity entity3 = entityHitResult.getEntity();
                        
                        entity2 = entity3;
                        if (callSite == null) break block19;
                    
                        {
                            if (!(entity2 instanceof Player)) break block18;
                        }
                        entity2 = entity3;
                    }
                    player = (Player)entity2;
                    
                    bl = this.K.a();
                    if (callSite == null) break block20;
                
                    {
                        if (bl) break block21;
                        player2 = player;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = player2;
                    objectArray2[0] = l;
                    bl = ClientComponent151.a(objectArray2);
                }
                if (!bl) break block18;
            }
            return player;
        }
        return null;
    }

    @EventHandler
    public void a(ClientComponent8 clientComponent8) {
        block5: {
            long l = R ^ 0x73276CDD0C97L;
            CallSite callSite = ZkmStringPool.a("r", (long)-8082651810893017605L, (long)l);
            if (clientComponent8.b == SequentialVanillaMode.Sequential) {
                for (Runnable runnable : this.M) {
                    
                    runnable.run();
                    if (callSite != null) {
                        continue;
                    }
                    break block5;
                
                }
                this.M.clear();
            }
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
        block65: {
            block64: {
                block63: {
                    block62: {
                        v0 = var2_2 = KCA.R ^ 118569785258398L;
                        var4_3 = v0 ^ 34243480795636L;
                        var6_4 = v0 ^ 5869016286128L;
                        var8_5 = v0 ^ 89197574828171L;
                        var10_6 = ZkmStringPool.a("r", (long)-946389301887848206L, (long)var2_2);
                        
                        v1 = new Object[1];
                        v1[0] = var4_3;
                        if (!ClientComponent80.a(v1)) {
                            return;
                        }
                    
                        
                        if (var1_1.g != PressRepeatMode.Press) return;
                    
                        {
                            if (KCA.l.gui.screen() == null) break block62;
                            return;
                        }
                    }
                    
                    if (ZkmStringPool.a("\u00fd", (Object)this, (long)-1033862771483073847L, (long)var2_2) != false) {
                        return;
                    }
                
                    v6 = new Object[3];
                    v6[2] = var1_1.d;
                    v6[1] = true;
                    v6[0] = var6_4;
                    
                    if (this.y.a(new Object[0]).b(v6) == false) return;
                
                    {
                        if (KCA.l.hitResult == null) ** GOTO lbl-1000
                    }
                    
                    v10 = KCA.l.hitResult.getType();
                
                    {
                        if (v10 != HitResult.Type.ENTITY) ** GOTO lbl-1000
                        v15 = KCA.l.crosshairPickEntity instanceof Player;
                    }
                    if (!v15) ** GOTO lbl-1000
                    this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onKey$0(), ()V)((KCA)this));
                    
                    return;
                
lbl-1000:
                    // 3 sources

                    {
                        v18 = this.C.a();
                    }
                    
                    if (v18 != FriendPingMode.Friend) break block63;
                    v19 = this;
                
                    v21 = new Object[1];
                    v21[0] = var8_5;
                    var11_7 = ZkmStringPool.a("\u00fd", (Object)v19, (Object)v21, (long)-1132788703320193523L, (long)var2_2);
                    
                    
                    if (var11_7 == null) break block63;
                
                    var13_8 = var11_7;
                    var12_9 = this;
                    this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onKey$1(net.minecraft.world.entity.player.Player ), ()V)((KCA)var12_9, (Player)var13_8));
                    return;
                
                }
                
                v24 = KCA.l;
            
                {
                    if (v24.hitResult == null) break block64;
                    ** if (KCA.l.hitResult.getType() != HitResult.Type.BLOCK) goto lbl123
                }
lbl-1000:
                // 1 sources

                {
                    this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onKey$2(), ()V)((KCA)this));
                    return;
                }
            }
            
            v30 = KCA.l.player.isFallFlying();
        
            {
                if (!v30) break block65;
            }
            this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onKey$3(), ()V)((KCA)this));
            return;
        }
        this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onKey$4(), ()V)((KCA)this));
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
        block65: {
            block64: {
                block63: {
                    block62: {
                        v0 = var2_2 = KCA.R ^ 131321226291507L;
                        var4_3 = v0 ^ 3976475386201L;
                        var6_4 = v0 ^ 28515533888285L;
                        var8_5 = v0 ^ 85379036620838L;
                        var10_6 = ZkmStringPool.a("r", (long)-1553562339538917281L, (long)var2_2);
                        
                        v1 = new Object[1];
                        v1[0] = var4_3;
                        if (!ClientComponent80.a(v1)) {
                            return;
                        }
                    
                        
                        if (var1_1.f != PressRepeatMode.Press) return;
                    
                        {
                            if (KCA.l.gui.screen() == null) break block62;
                            return;
                        }
                    }
                    
                    if (ZkmStringPool.a("\u00fd", (Object)this, (long)-1653973419049010588L, (long)var2_2) != false) {
                        return;
                    }
                
                    v6 = new Object[3];
                    v6[2] = var1_1.d;
                    v6[1] = false;
                    v6[0] = var6_4;
                    
                    if (this.y.a(new Object[0]).b(v6) == false) return;
                
                    {
                        if (KCA.l.hitResult == null) ** GOTO lbl-1000
                    }
                    
                    v10 = KCA.l.hitResult.getType();
                
                    {
                        if (v10 != HitResult.Type.ENTITY) ** GOTO lbl-1000
                        v15 = KCA.l.crosshairPickEntity instanceof Player;
                    }
                    if (!v15) ** GOTO lbl-1000
                    this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$0(), ()V)((KCA)this));
                    
                    return;
                
lbl-1000:
                    // 3 sources

                    {
                        v18 = this.C.a();
                    }
                    
                    if (v18 != FriendPingMode.Friend) break block63;
                    v19 = this;
                
                    v21 = new Object[1];
                    v21[0] = var8_5;
                    var11_7 = ZkmStringPool.a("\u00fd", (Object)v19, (Object)v21, (long)-1663347701067850080L, (long)var2_2);
                    
                    
                    if (var11_7 == null) break block63;
                
                    var13_8 = var11_7;
                    var12_9 = this;
                    this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$1(net.minecraft.world.entity.player.Player ), ()V)((KCA)var12_9, (Player)var13_8));
                    return;
                
                }
                
                v24 = KCA.l;
            
                {
                    if (v24.hitResult == null) break block64;
                    ** if (KCA.l.hitResult.getType() != HitResult.Type.BLOCK) goto lbl123
                }
lbl-1000:
                // 1 sources

                {
                    this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$2(), ()V)((KCA)this));
                    return;
                }
            }
            
            v30 = KCA.l.player.isFallFlying();
        
            {
                if (!v30) break block65;
            }
            this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$3(), ()V)((KCA)this));
            return;
        }
        this.M.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$4(), ()V)((KCA)this));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper2 playerHelper2) {
        long l;
        long l2;
        block54: {
            HitResult hitResult;
            block53: {
                boolean bl;
                boolean bl2;
                long l3 = l2 = R ^ 0x7C4F9896F4FL;
                long l4 = l3 ^ 0x7336BAE52725L;
                l = l3 ^ 0x6C4C2AB54EB5L;
                long l5 = l3 ^ 0x2BEE78A9B84L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1437541205270745565L, (long)l2);
                
                bl2 = KCA.l.gui.screen() instanceof ClickGuiScreen;
            
                {
                    if (bl2) return;
                }
                
                
                if (ZkmStringPool.a("\u00fd", (Object)this, (long)-1191317158728614888L, (long)l2) != false) return;
            
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                bl = ClientComponent80.a(objectArray);
            
                
                if (!bl) {
                    return;
                }
            
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                
                if (!this.y.a(new Object[0]).d(objectArray)) return;
            
                {
                    if (KCA.l.hitResult == null) break block53;
                }
                if (KCA.l.hitResult.getType() == HitResult.Type.ENTITY) {
                    Minecraft minecraft = KCA.l;
                    if (minecraft.crosshairPickEntity instanceof Player) {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = (FriendPingMode)this.C.a();
                        objectArray2[0] = l;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-1222354271986518809L, (long)l2);
                        return;
                    }
                }
            }
            
            hitResult = KCA.l.hitResult;
        
            
            if (hitResult == null) break block54;
        
            {
                if (KCA.l.hitResult.getType() != HitResult.Type.BLOCK) break block54;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = (FriendPingMode)this.D.a();
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1222354271986518809L, (long)l2);
            return;
        }
        Minecraft minecraft = KCA.l;
        
        if (minecraft.player.isFallFlying()) {
            Object[] objectArray = new Object[2];
            objectArray[1] = (FriendPingMode)this.E.a();
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1222354271986518809L, (long)l2);
            return;
        }
    
        Object[] objectArray = new Object[2];
        objectArray[1] = (FriendPingMode)this.B.a();
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1222354271986518809L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder2 var1_1) {
        block100: {
            block102: {
                block101: {
                    block99: {
                        block98: {
                            block103: {
                                block97: {
                                    v0 = var2_2 = KCA.R ^ 134715627061251L;
                                    var4_3 = v0 ^ 15907190769769L;
                                    var6_4 = v0 ^ 101694314003093L;
                                    var8_5 = v0 ^ 140737272034504L;
                                    var10_6 = v0 ^ 124372922250162L;
                                    var12_7 = v0 ^ 43312444184153L;
                                    var14_8 = v0 ^ 134755314178588L;
                                    var16_9 = v0 ^ 85668447719956L;
                                    var18_10 = v0 ^ 3138709269531L;
                                    var20_11 = v0 ^ 70565602898238L;
                                    var22_12 = ZkmStringPool.a("r", (long)4846065213906616687L, (long)var2_2);
                                    
                                    v1 = new Object[1];
                                    v1[0] = var4_3;
                                    if (!ClientComponent80.a(v1)) {
                                        return;
                                    }
                                
                                    if (ZkmStringPool.a("\u00fd", (Object)this, (long)4628550440378078036L, (long)var2_2) == false) {
                                        return;
                                    }
                                    
                                    if (KCA.l.gui.screen() != null) {
                                        v3 = new Object[1];
                                        v3[0] = var14_8;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)4791943868618567216L, (long)var2_2);
                                        this.P = false;
                                        return;
                                    }
                                
                                    v5 = new Object[1];
                                    v5[0] = var8_5;
                                    var23_13 = this.y.a(new Object[0]).d(v5);
                                    var24_14 = (long)this.H.f(new Object[0]) * KCA.Y;
                                    var26_15 = false;
                                    
                                    if (var23_13) {
                                    }
                                    ** GOTO lbl189
                                
                                    v7 = new Object[1];
                                    v7[0] = var18_10;
                                    var27_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)4845341640567542939L, (long)var2_2);
                                    v8 = new Object[2];
                                    v8[1] = var20_11;
                                    v8[0] = var27_16;
                                    var28_17 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)5159594477126617663L, (long)var2_2);
                                    
                                    if (this.P) break block97;
                                
                                    v10 = true;
                                    break block103;
                                }
                                v10 = false;
                            }
                            var29_18 = v10;
                            
                            this.P = true;
                            v11 = var28_17;
                            v12 = FriendPingMode.Friend;
                        
                            {
                                if (v11 != v12) break block98;
                            }
                            if (var29_18 && var27_16 != null) {
                                v18 = new Object[2];
                                v18[1] = var27_16;
                                v18[0] = var12_7;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)4650193625389766342L, (long)var2_2);
                            }
                            break block99;
                        }
                        
                        
                        if (var28_17 != FriendPingMode.Ping) ** GOTO lbl-1000
                    
                    
                        {
                            ** if (!var29_18) goto lbl-1000
                        }
lbl-1000:
                        // 1 sources

                        {
                            v24 = new Object[1];
                            v24[0] = var10_6;
                            PingIdTaskHelper.a.f(v24);
                        }
lbl-1000:
                        // 2 sources

                        {
                            break block99;
                        }
lbl-1000:
                        // 1 sources

                        {
                            if (var28_17 == FriendPingMode.None) break block99;
                        }
                        
                        v25 = var28_17.a;
                    
                        {
                            if (!v25) break block99;
                        }
                        v28 = new Object[2];
                        v28[1] = var6_4;
                        v28[0] = var28_17;
                        var30_19 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)4815444184448523310L, (long)var2_2);
                        
                        v29 = var30_19;
                    
                        {
                            if (v29 == -1) break block99;
                        }
                        var31_20 = KCA.l.player.getInventory().getSelectedSlot();
                        
                        v32 = var31_20;
                    
                        {
                            if (v32 == var30_19) ** GOTO lbl181
                            ** if (this.N != -1) goto lbl161
                        }
lbl-1000:
                        // 1 sources

                        {
                            this.N = var31_20;
                        }
lbl161:
                        // 2 sources

                        v37 = new Object[2];
                        v37[1] = (double)var24_14;
                        v37[0] = var16_9;
                        
                        
                        if (!this.O.a(v37)) break block99;
                    
                        ((KeyBindingAccessor)KCA.l.options.keyHotbarSlots[var30_19]).setClickCount(1);
                        this.O.a(new Object[0]);
                        this.H.g(new Object[0]);
                    
                        
                        break block99;
lbl181:
                        // 1 sources

                        v40 = true;
                    
                        var26_15 = v40;
                    }
                    
                    break block100;
lbl189:
                    // 1 sources

                    this.P = false;
                    v42 = this.N;
                
                    
                    
                    if (v42 == -1) break block100;
                
                    v45 = this.I.a();
                
                    
                    
                    if (v45) break block101;
                
                    this.N = -1;
                    break block100;
                
                }
                v50 = new Object[2];
                v50[1] = (double)var24_14;
                v50[0] = var16_9;
                
                
                if (!this.O.a(v50)) break block100;
            
                v52 = KCA.l.player.getInventory().getSelectedSlot();
            
                
                
                if (v52 == this.N) break block102;
            
                ((KeyBindingAccessor)KCA.l.options.keyHotbarSlots[this.N]).setClickCount(1);
                this.O.a(new Object[0]);
                this.H.g(new Object[0]);
            
            }
            this.N = -1;
        }
        var27_16 = ((KeyBindingAccessor)KCA.l.options.keyUse).getKey();
        
        v56 = var26_15;
    
        {
            if (!v56) ** GOTO lbl-1000
        }
        KeyMapping.set((InputConstants.Key)var27_16, (boolean)true);
        this.Q = true;
        this.O.a(new Object[0]);
        return;
lbl-1000:
        // 1 sources

        {
            if (this.Q == false) return;
        }
        this.Q = false;
        KeyMapping.set((InputConstants.Key)var27_16, (boolean)InputConstants.isKeyDown((Window)KCA.l.getWindow(), (int)var27_16.getValue()));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Player b(Object[] objectArray) {
        long l;
        long l2;
        block19: {
            Entity entity;
            Minecraft minecraft;
            HitResult hitResult;
            CallSite callSite;
            block18: {
                l2 = (Long)objectArray[0];
                l = (l2 = R ^ l2) ^ 0x6A292771A97FL;
                callSite = ZkmStringPool.a("r", (long)7721849028401178886L, (long)l2);
                
                if (this.C.a() != FriendPingMode.Friend) {
                    return null;
                }
            
                
                hitResult = KCA.l.hitResult;
                if (l2 < 0L || callSite == null) break block18;
            
                {
                    if (hitResult == null) break block19;
                    hitResult = KCA.l.hitResult;
                }
            }
            
            if (hitResult.getType() != HitResult.Type.ENTITY) break block19;
            minecraft = KCA.l;
        
            Entity entity2 = minecraft.crosshairPickEntity;
            
            entity = entity2;
            if (callSite == null) return (Player)entity;
        
            {
                if (!(entity instanceof Player)) break block19;
            }
            entity = entity2;
            return (Player)entity;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7616639871984394233L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private FriendPingMode a(Object[] var1_1) {
        block34: {
            block35: {
                block32: {
                    block33: {
                        block31: {
                            var2_2 = (Player)var1_1[0];
                            var3_3 = (Long)var1_1[1];
                            var3_3 = KCA.R ^ var3_3;
                            var5_4 = ZkmStringPool.a("r", (long)8506391707386590243L, (long)var3_3);
                            
                            v0 = KCA.l.hitResult;
                            if (var5_4 == null) break block31;
                        
                            {
                                if (v0 == null) break block32;
                                v4 = KCA.l;
                                if (var3_3 < 0L) break block33;
                            }
                            v0 = v4.hitResult;
                        }
                        
                        if (v0.getType() != HitResult.Type.ENTITY) break block32;
                        v4 = KCA.l;
                    
                    }
                    
                    if (v4.crosshairPickEntity instanceof Player) {
                        return (FriendPingMode)this.C.a();
                    }
                
                }
                
                if (var3_3 >= 0L && var2_2 != null) {
                    return FriendPingMode.Friend;
                }
            
                
                v8 = KCA.l;
                if (var5_4 == null) break block34;
            
                {
                    if (v8.hitResult == null) break block35;
                    v8 = KCA.l;
                    ** if (var3_3 < 0L) goto lbl-1000
                }
lbl-1000:
                // 1 sources

                {
                    if (v8.hitResult.getType() == HitResult.Type.BLOCK) {
                        return (FriendPingMode)this.D.a();
                    } else {
                        ** GOTO lbl64
                    }
                }
lbl-1000:
                // 1 sources

                {
                    break block34;
                }
            }
            v8 = KCA.l;
        }
        
        if (v8.player.isFallFlying() == false) return (FriendPingMode)this.B.a();
        return (FriendPingMode)this.E.a();
    
    }

    /*
     * Exception decompiling
     */
    private int a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 4[SWITCH]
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
    private void b(Object[] objectArray) {
        long l;
        long l2;
        block16: {
            Object object;
            Object object2;
            CallSite callSite;
            long l3;
            long l4;
            block15: {
                long l5;
                block14: {
                    l4 = (Long)objectArray[0];
                    FriendPingMode friendPingMode = (FriendPingMode)((Object)objectArray[1]);
                    long l6 = l4 = R ^ l4;
                    long l7 = l6 ^ 0x3E3108DC8D0CL;
                    l2 = l6 ^ 0x3D9CCD2763C6L;
                    l5 = l6 ^ 0x33B8F7A60C36L;
                    l3 = l6 ^ 0x75A2B499DC2AL;
                    long l8 = l6 ^ 0x745840A3779FL;
                    l = l6 ^ 0x71F19F7D0AC4L;
                    callSite = ZkmStringPool.a("r", (long)2795494091046937828L, (long)l4);
                    
                    if (friendPingMode != FriendPingMode.XP) return;
                
                    {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l7;
                        objectArray2[0] = (boolean)this.G.a();
                        object2 = ZkmStringPool.a("r", (Object)objectArray2, (long)2787128537397771049L, (long)l4);
                        if (callSite == null) break block14;
                    }
                    if (object2 != false) {
                        return;
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = (double)(50 * this.A.a(new Object[0]));
                    objectArray3[0] = l8;
                    object2 = this.L.a(objectArray3);
                }
                
                if (callSite == null) break block15;
                if (object2 == false) {
                    return;
                }
            
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l5;
                objectArray4[1] = (SilentAltMode)this.F.a();
                objectArray4[0] = itemStack -> {
                    boolean bl;
                    long l = R ^ 0x7541163F7543L;
                    
                    bl = itemStack.getItem() == Items.EXPERIENCE_BOTTLE;
                
                    return bl;
                };
                object2 = ClientComponent118.b(objectArray4);
            }
            CallSite callSite2 = object2;
            
            object = callSite2;
            if (callSite == null) break block16;
        
            {
                if (object == -1) return;
            }
            Object[] objectArray5 = new Object[5];
            objectArray5[4] = (int)callSite2;
            objectArray5[3] = l3;
            objectArray5[2] = (SilentAltMode)this.F.a();
            objectArray5[1] = 124;
            objectArray5[0] = this;
            object = PacketComponent2.f(objectArray5);
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l2;
        objectArray6[0] = InteractionHand.MAIN_HAND;
        ClientComponent140.a(objectArray6);
        KCA.l.player.connection.send((Packet)new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
        this.L.a(new Object[0]);
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = this;
        PacketComponent2.i(objectArray7);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        long l;
        Player player;
        long l2;
        block7: {
            CallSite callSite;
            long l3;
            block8: {
                l2 = (Long)objectArray[0];
                player = (Player)objectArray[1];
                long l4 = l2 = R ^ l2;
                long l5 = l4 ^ 0x460690C77EB9L;
                l = l4 ^ 0x2575F1B85731L;
                l3 = l4 ^ 0x6BFA7A6F79A8L;
                CallSite callSite2 = ZkmStringPool.a("r", (long)5866960483939193668L, (long)l2);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l5;
                objectArray2[0] = player;
                callSite = ZkmStringPool.a("r", (Object)objectArray2, (long)5980743027486336602L, (long)l2);
                if (callSite2 == null) break block7;
            
                {
                    if (callSite == false) break block8;
                }
                ZkmStringPool.a("r", (Object)new Object[]{ZkmStringPool.a("\u00fd", (Object)player.getName(), (long)5978669900639197135L, (long)l2)}, (long)5955552003956599913L, (long)l2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l;
                objectArray3[0] = new ClientComponent144((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)5859544785576035121L, (long)l2)), " Unfriended " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)player.getName(), (long)5978669900639197135L, (long)l2)), GuiIcon.PLAYERS_REMOVE, YellowRedMode.Normal);
                ClientComponent145.a(objectArray3);
                return;
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = ZkmStringPool.a("\u00fd", (Object)player.getName(), (long)5978669900639197135L, (long)l2);
            objectArray4[0] = l3;
            callSite = ZkmStringPool.a("r", (Object)objectArray4, (long)5798924871147916405L, (long)l2);
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = new ClientComponent144((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)5859544785576035121L, (long)l2)), " Friended " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)player.getName(), (long)5978669900639197135L, (long)l2)), GuiIcon.PLAYERS_ADD, YellowRedMode.Normal);
        ClientComponent145.a(objectArray5);
    }

    /*
     * Exception decompiling
     */
    private void d(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [43[CATCHBLOCK], 42[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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

    private static /* synthetic */ boolean lambda$doAction$2(ItemStack itemStack) {
        boolean bl;
        long l = R ^ 0x69ECF7B2D67EL;
        
        bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$doAction$1(ItemStack itemStack) {
        boolean bl;
        long l = R ^ 0x3344F0A67883L;
        
        bl = itemStack.getItem() == Items.EXPERIENCE_BOTTLE;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$doAction$0(ItemStack itemStack) {
        boolean bl;
        long l = R ^ 0x40A0462646FAL;
        
        bl = itemStack.getItem() == Items.ENDER_PEARL;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$findSlotForAction$2(ItemStack itemStack) {
        boolean bl;
        long l = R ^ 0x32353BC8E95DL;
        
        bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$findSlotForAction$1(ItemStack itemStack) {
        boolean bl;
        long l = R ^ 0x1118C85375B4L;
        
        bl = itemStack.getItem() == Items.ENDER_PEARL;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$findSlotForAction$0(ItemStack itemStack) {
        boolean bl;
        long l = R ^ 0x7CF30E6C4926L;
        
        bl = itemStack.getItem() == Items.EXPERIENCE_BOTTLE;
    
        return bl;
    }

    private /* synthetic */ void lambda$onMouse$4() {
        long l = R ^ 0x6A2618A3C90CL;
        long l2 = l ^ 0x43CE232A510FL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (FriendPingMode)this.B.a();
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5350841664728928962L, (long)l);
    }

    private /* synthetic */ void lambda$onMouse$3() {
        long l = R ^ 0xA3B4302650CL;
        long l2 = l ^ 0x23D3788BFD0FL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (FriendPingMode)this.E.a();
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1854812096481018174L, (long)l);
    }

    private /* synthetic */ void lambda$onMouse$2() {
        long l = R ^ 0x54B48664A153L;
        long l2 = l ^ 0x7D5CBDED3950L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (FriendPingMode)this.D.a();
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2458187726097250973L, (long)l);
    }

    private /* synthetic */ void lambda$onMouse$1(Player player) {
        long l = R ^ 0x702C3CDCB76DL;
        long l2 = l ^ 0x2DCDA71DE137L;
        Object[] objectArray = new Object[2];
        objectArray[1] = player;
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4028123379790832040L, (long)l);
    }

    private /* synthetic */ void lambda$onMouse$0() {
        long l = R ^ 0x729A1AEA07F4L;
        long l2 = l ^ 0x5B7221639FF7L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (FriendPingMode)this.C.a();
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8882758071109100486L, (long)l);
    }

    private /* synthetic */ void lambda$onKey$4() {
        long l = R ^ 0x1DF923EE4AB6L;
        long l2 = l ^ 0x34111867D2B5L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (FriendPingMode)this.B.a();
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3893232153327398536L, (long)l);
    }

    private /* synthetic */ void lambda$onKey$3() {
        long l = R ^ 0x3FC4B4786984L;
        long l2 = l ^ 0x162C8FF1F187L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (FriendPingMode)this.E.a();
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1528312614292245942L, (long)l);
    }

    private /* synthetic */ void lambda$onKey$2() {
        long l = R ^ 0x1A6E63119AFCL;
        long l2 = l ^ 0x3386589802FFL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (FriendPingMode)this.D.a();
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1851668207538356530L, (long)l);
    }

    private /* synthetic */ void lambda$onKey$1(Player player) {
        long l = R ^ 0x6B4D2F74D17BL;
        long l2 = l ^ 0x36ACB4B58721L;
        Object[] objectArray = new Object[2];
        objectArray[1] = player;
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5904465119295342526L, (long)l);
    }

    private /* synthetic */ void lambda$onKey$0() {
        long l = R ^ 0x6B9E63EC95DEL;
        long l2 = l ^ 0x427658650DDDL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (FriendPingMode)this.C.a();
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1625803436593794576L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        R = 44801942783090L;
        U = new HashMap(13);
        long l = R ^ 0x39D230D20F94L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -1907268526916605135L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                Y = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new KCA();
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

