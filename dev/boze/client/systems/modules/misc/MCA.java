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
import dev.boze.client.enums.AnarchyGhostMode6;
import dev.boze.client.enums.FriendPingMode2;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.YellowRedMode;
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
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.PingIdTaskHelper;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.data.SingletonHolder2;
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
public class MCA
extends Module {
    public static final MCA x;
    public static boolean y;
    private final ModeOption z;
    private ValueSetting2 A;
    public ToggleOption B;
    private ModeOption C;
    private ModeOption D;
    private ModeOption E;
    private ModeOption F;
    private ModeOption G;
    private final ToggleOption H;
    private final Value0Setting I;
    private final ToggleOption J;
    private final ValueSetting2 K;
    private final ToggleOption L;
    private LongState16 M;
    private final LinkedList N;
    private int O;
    private final LongState16 P;
    private boolean Q;
    private boolean R;
    private static final long S;
    private static final Map V;
    private static final long Z;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = S ^ l;
            
            if (!y) return;
        
            if (MCA.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/mC.a>" + MCA.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mC.a>" + string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a() {
        Object object;
        block8: {
            long l = S ^ 0x668EED4D78B2L;
            long l2 = l ^ 0x4996D2927FA6L;
            CallSite callSite = ZkmStringPool.a("r", (long)-7019159229993984839L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-6953542709796828543L, (long)l);
            if (callSite == null) return (boolean)object;
        
            {
                if (object == false && this.z.a() != AnarchyGhostMode6.Ghost) break block8;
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
                long l = S ^ 0x9C9497EC429L;
                CallSite callSite = ZkmStringPool.a("r", (long)2453758767519391778L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (long)2406336502433650289L, (long)l);
                if (callSite == null) break block2;
                if (object != false) break block3;
            
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    public MCA() {
        long l = S ^ 0x3C57381885FBL;
        long l2 = l ^ 0x3E584A11A522L;
        super("MCA", "Middle Click Action\nGhost mode supports all actions via vanilla key binds (no packets)\n", HudGraphMode.Misc, l2);
        this.z = new ModeOption("Mode", AnarchyGhostMode6.Anarchy, "Mode for middle click action", () -> {
            Object object;
            block2: {
                block3: {
                    long l = S ^ 0x5B4F97973360L;
                    long l2 = l ^ 0x7457A8483474L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-3079105210726508693L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-3147399870531780269L, (long)l);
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
        this.B = new ToggleOption("NoMCPick", true, "Cancel vanilla block middle click pick", this::b);
        this.C = new ModeOption("Air", FriendPingMode2.XP, "What to do when facing the air");
        this.D = new ModeOption("Entity", FriendPingMode2.Friend, "What to do when facing an entity");
        this.E = new ModeOption("Block", FriendPingMode2.XP, "What to do when facing a block");
        this.F = new ModeOption("Flying", FriendPingMode2.Rocket, "What to do when elytra flying");
        this.G = new ModeOption("Swap", SilentAltMode.Silent, "Swap mode for item actions", () -> {
            Object object;
            block28: {
                block29: {
                    CallSite callSite;
                    long l;
                    block27: {
                        l = S ^ 0x72425AE00090L;
                        callSite = ZkmStringPool.a("r", (long)-1822555893814745957L, (long)l);
                        
                        object = ZkmStringPool.a("\u00fd", (Object)this, (long)-1893946700297156996L, (long)l);
                        if (callSite == null) break block27;
                    
                        {
                            if (object == false) break block28;
                        }
                        object = ((FriendPingMode2)this.C.a()).a;
                    }
                    
                    if (callSite == null) return (boolean)object;
                
                    {
                        if (object != false) break block29;
                        if (((FriendPingMode2)this.D.a()).a) break block29;
                    }
                    if (((FriendPingMode2)this.E.a()).a) break block29;
                    boolean bl = ((FriendPingMode2)this.F.a()).a;
                    if (!bl) break block28;
                }
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.H = new ToggleOption("MultiTask", false, "Perform actions while already using items", () -> {
            Object object;
            block28: {
                block29: {
                    CallSite callSite;
                    long l;
                    block27: {
                        l = S ^ 0x2F174A6EEAC1L;
                        callSite = ZkmStringPool.a("r", (long)929331722891185866L, (long)l);
                        
                        object = ZkmStringPool.a("\u00fd", (Object)this, (long)1145608479525645357L, (long)l);
                        if (callSite == null) break block27;
                    
                        {
                            if (object == false) break block28;
                        }
                        object = ((FriendPingMode2)this.C.a()).a;
                    }
                    
                    if (callSite == null) return (boolean)object;
                
                    {
                        if (object != false) break block29;
                        if (((FriendPingMode2)this.D.a()).a) break block29;
                    }
                    if (((FriendPingMode2)this.E.a()).a) break block29;
                    boolean bl = ((FriendPingMode2)this.F.a()).a;
                    if (!bl) break block28;
                }
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.I = new Value0Setting("SwapDelay", new int[]{1, 3}, 0, 20, 1, "Min delay in ticks between hotbar swaps in ghost mode\nGates both swap-to and swap-back; useful to slow down swap-back\neven if the user doesn't middle-click often\n", this::a);
        this.J = new ToggleOption("SwapBack", true, "Swap back to the previous hotbar slot after release\nWhen off, you stay on the swapped slot until you change it manually\n", this::a);
        this.K = new ValueSetting2("FriendRange", 5, 1, 100, 1, "Custom reach distance for friend entities", () -> {
            boolean bl;
            long l = S ^ 0x514D72038192L;
            
            bl = this.D.a() == FriendPingMode2.Friend;
        
            return bl;
        });
        this.L = new ToggleOption("FriendWalls", true, "Allow targeting friends through walls", () -> {
            boolean bl;
            long l = S ^ 0x6E00009D616L;
            
            bl = this.D.a() == FriendPingMode2.Friend;
        
            return bl;
        });
        this.M = new LongState16();
        this.N = new LinkedList();
        this.O = -1;
        this.P = new LongState16();
        this.Q = false;
        this.R = false;
        this.p = true;
    }

    @Override
    public void l() {
        long l = S ^ 0x14905C2E095L;
        long l2 = l ^ 0x17724A5CD858L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)498980931137374666L, (long)l);
        this.O = -1;
        this.Q = false;
        this.N.clear();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void b(Object[] objectArray) {
        Minecraft minecraft;
        block12: {
            block13: {
                CallSite callSite;
                long l;
                block10: {
                    MCA mCA;
                    block11: {
                        l = (Long)objectArray[0];
                        l = S ^ l;
                        callSite = ZkmStringPool.a("r", (long)4610818104592465363L, (long)l);
                        
                        mCA = this;
                        if (callSite == null) break block10;
                    
                        if (mCA.R) break block11;
                        return;
                    }
                    mCA = this;
                }
                
                mCA.R = false;
                minecraft = MCA.l;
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
                            l = (l2 = S ^ l2) ^ 0x25888A724D8CL;
                            Vec3 vec3 = MCA.l.player.getEyePosition(1.0f);
                            Vec3 vec32 = MCA.l.player.getViewVector(1.0f);
                            double d = this.K.a(new Object[0]).intValue();
                            Vec3 vec33 = vec3.add(vec32.scale(d));
                            callSite = ZkmStringPool.a("r", (long)-1406919325418279338L, (long)l2);
                            AABB aABB = MCA.l.player.getBoundingBox().expandTowards(vec32.scale(d)).inflate(1.0, 1.0, 1.0);
                            EntityHitResult entityHitResult2 = ProjectileUtil.getEntityHitResult((Entity)MCA.l.player, (Vec3)vec3, (Vec3)vec33, (AABB)aABB, entity -> {
                                boolean bl;
                                CallSite callSite;
                                long l;
                                block13: {
                                    block12: {
                                        l = S ^ 0x4A6F51EE6683L;
                                        callSite = ZkmStringPool.a("r", (long)-9176151039606340984L, (long)l);
                                        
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
                    
                    bl = this.L.a();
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
            long l = S ^ 0x60DC47BD84A8L;
            CallSite callSite = ZkmStringPool.a("r", (long)7101307500913041571L, (long)l);
            if (clientComponent8.b == SequentialVanillaMode.Sequential) {
                for (Runnable runnable : this.N) {
                    
                    runnable.run();
                    if (callSite != null) {
                        continue;
                    }
                    break block5;
                
                }
                this.N.clear();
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
    public void a(ModuleState var1_1) {
        block62: {
            block61: {
                block60: {
                    v0 = var2_2 = MCA.S ^ 127857079509006L;
                    var4_3 = v0 ^ 103131492011267L;
                    var6_4 = v0 ^ 24750566116166L;
                    var8_5 = ZkmStringPool.a("r", (long)-8778926237829643259L, (long)var2_2);
                    
                    v1 = new Object[1];
                    v1[0] = var4_3;
                    if (!ClientComponent80.a(v1)) {
                        return;
                    }
                
                    
                    if (var1_1.f != PressRepeatMode.Press) return;
                
                    {
                        v5 = MCA.l.gui.screen() instanceof ClickGuiScreen;
                    }
                    if (v5) {
                        return;
                    }
                    
                    
                    if (var1_1.d != 2) {
                        return;
                    }
                
                
                    if (ZkmStringPool.a("\u00fd", (Object)this, (long)-8844370597951720874L, (long)var2_2) != false) {
                        return;
                    }
                    
                    v8 = MCA.l.hitResult;
                
                    {
                        if (v8 == null) ** GOTO lbl68
                    }
                    
                    v11 = MCA.l.hitResult.getType();
                
                    {
                        if (v11 != HitResult.Type.ENTITY) ** GOTO lbl68
                        v16 = MCA.l.crosshairPickEntity instanceof Player;
                    }
                    if (!v16) ** GOTO lbl68
                    this.N.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$0(), ()V)((MCA)this));
                    
                    return;
lbl68:
                    // 3 sources

                    v17 = this.D.a();
                
                    var9_6 = (FriendPingMode2)v17;
                    if (var9_6 == FriendPingMode2.Friend) {
                        v19 = new Object[1];
                        v19[0] = var6_4;
                        var10_7 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)-8663286158744766644L, (long)var2_2);
                        
                        
                        if (var10_7 == null) break block60;
                    
                        var12_8 = var10_7;
                        var11_9 = this;
                        this.N.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$1(net.minecraft.world.entity.player.Player ), ()V)((MCA)var11_9, (Player)var12_8));
                        return;
                    
                    }
                }
                
                v22 = MCA.l;
            
                {
                    if (v22.hitResult == null) break block61;
                    ** if (MCA.l.hitResult.getType() != HitResult.Type.BLOCK) goto lbl114
                }
lbl-1000:
                // 1 sources

                {
                    this.N.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$2(), ()V)((MCA)this));
                    return;
                }
            }
            
            v28 = MCA.l.player.isFallFlying();
        
            {
                if (!v28) break block62;
            }
            this.N.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$3(), ()V)((MCA)this));
            return;
        }
        this.N.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onMouse$4(), ()V)((MCA)this));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper2 var1_1) {
        block53: {
            block52: {
                v0 = var2_2 = MCA.S ^ 101567937321691L;
                var4_3 = v0 ^ 96297443191834L;
                var6_4 = v0 ^ 129626423637974L;
                var8_5 = ZkmStringPool.a("r", (long)-216219853347635504L, (long)var2_2);
                
                v1 = MCA.l.gui.screen() instanceof ClickGuiScreen;
            
                {
                    if (v1 != false) return;
                }
                
                
                if (ZkmStringPool.a("\u00fd", (Object)this, (long)-29462625847818109L, (long)var2_2) != false) return;
            
                v5 = new Object[1];
                v5[0] = var6_4;
                v6 = ClientComponent80.a(v5);
            
                
                if (!v6) {
                    return;
                }
            
                
                v9 = MCA.l.options.keyPickItem.isDown();
            
                if (v9 == false) return;
                
                v11 = MCA.l.hitResult;
            
                {
                    if (v11 == null) break block52;
                    ** if (MCA.l.hitResult.getType() != HitResult.Type.ENTITY) goto lbl74
                }
lbl-1000:
                // 1 sources

                {
                    v19 = MCA.l;
                    if (v19.crosshairPickEntity instanceof Player) {
                        v20 = new Object[2];
                        v20[1] = (FriendPingMode2)this.D.a();
                        v20[0] = var4_3;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-49840578186978977L, (long)var2_2);
                        return;
                    }
                }
            }
            
            v21 = MCA.l.hitResult;
        
            
            if (v21 == null) break block53;
        
            {
                if (MCA.l.hitResult.getType() != HitResult.Type.BLOCK) break block53;
            }
            v27 = new Object[2];
            v27[1] = (FriendPingMode2)this.E.a();
            v27[0] = var4_3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v27, (long)-49840578186978977L, (long)var2_2);
            return;
        }
        v28 = MCA.l;
        
        if (v28.player.isFallFlying()) {
            v29 = new Object[2];
            v29[1] = (FriendPingMode2)this.F.a();
            v29[0] = var4_3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-49840578186978977L, (long)var2_2);
            return;
        }
    
        v32 = new Object[2];
        v32[1] = (FriendPingMode2)this.C.a();
        v32[0] = var4_3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)-49840578186978977L, (long)var2_2);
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
        block103: {
            block105: {
                block104: {
                    block102: {
                        block101: {
                            block106: {
                                block100: {
                                    block99: {
                                        v0 = var2_2 = MCA.S ^ 49916002149495L;
                                        var4_3 = v0 ^ 40947411633154L;
                                        var6_4 = v0 ^ 5363771345274L;
                                        var8_5 = v0 ^ 135835387343521L;
                                        var10_6 = v0 ^ 65277967310010L;
                                        var12_7 = v0 ^ 66735781122826L;
                                        var14_8 = v0 ^ 78603450454791L;
                                        var16_9 = v0 ^ 116358562588263L;
                                        var18_10 = v0 ^ 138169630948960L;
                                        var20_11 = ZkmStringPool.a("r", (long)4779344179368231036L, (long)var2_2);
                                        
                                        v1 = new Object[1];
                                        v1[0] = var6_4;
                                        if (!ClientComponent80.a(v1)) {
                                            return;
                                        }
                                    
                                        if (ZkmStringPool.a("\u00fd", (Object)this, (long)4700388981650519599L, (long)var2_2) == false) {
                                            return;
                                        }
                                        
                                        v3 = MCA.l;
                                    
                                        {
                                            if (v3.gui.screen() == null) break block99;
                                        }
                                        v6 = new Object[1];
                                        v6[0] = var10_6;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)4759900940196269352L, (long)var2_2);
                                        this.Q = false;
                                        return;
                                    }
                                    var21_12 = MCA.l.options.keyPickItem.isDown();
                                    var22_13 = (long)this.I.f(new Object[0]) * MCA.Z;
                                    var24_14 = false;
                                    
                                    if (var21_12) {
                                    }
                                    ** GOTO lbl190
                                
                                    v8 = new Object[1];
                                    v8[0] = var12_7;
                                    var25_15 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)4863433157589410218L, (long)var2_2);
                                    v9 = new Object[2];
                                    v9[1] = var25_15;
                                    v9[0] = var16_9;
                                    var26_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)4759516665653587237L, (long)var2_2);
                                    
                                    if (this.Q) break block100;
                                
                                    v11 = true;
                                    break block106;
                                }
                                v11 = false;
                            }
                            var27_17 = v11;
                            
                            this.Q = true;
                            v12 = var26_16;
                            v13 = FriendPingMode2.Friend;
                        
                            {
                                if (v12 != v13) break block101;
                            }
                            if (var27_17 && var25_15 != null) {
                                v19 = new Object[2];
                                v19[1] = var25_15;
                                v19[0] = var4_3;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)4614473593945042884L, (long)var2_2);
                            }
                            break block102;
                        }
                        
                        
                        if (var26_16 != FriendPingMode2.Ping) ** GOTO lbl-1000
                    
                    
                        {
                            ** if (!var27_17) goto lbl-1000
                        }
lbl-1000:
                        // 1 sources

                        {
                            v25 = new Object[1];
                            v25[0] = var8_5;
                            PingIdTaskHelper.a.f(v25);
                        }
lbl-1000:
                        // 2 sources

                        {
                            break block102;
                        }
lbl-1000:
                        // 1 sources

                        {
                            if (var26_16 == FriendPingMode2.None) break block102;
                        }
                        
                        v26 = var26_16.a;
                    
                        {
                            if (!v26) break block102;
                        }
                        v29 = new Object[2];
                        v29[1] = var26_16;
                        v29[0] = var18_10;
                        var28_18 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)4767754327907664554L, (long)var2_2);
                        
                        v30 = var28_18;
                    
                        {
                            if (v30 == -1) break block102;
                        }
                        var29_19 = MCA.l.player.getInventory().getSelectedSlot();
                        
                        v33 = var29_19;
                    
                        {
                            if (v33 == var28_18) ** GOTO lbl182
                            ** if (this.O != -1) goto lbl162
                        }
lbl-1000:
                        // 1 sources

                        {
                            this.O = var29_19;
                        }
lbl162:
                        // 2 sources

                        v38 = new Object[2];
                        v38[1] = (double)var22_13;
                        v38[0] = var14_8;
                        
                        
                        if (!this.P.a(v38)) break block102;
                    
                        ((KeyBindingAccessor)MCA.l.options.keyHotbarSlots[var28_18]).setClickCount(1);
                        this.P.a(new Object[0]);
                        this.I.g(new Object[0]);
                    
                        
                        break block102;
lbl182:
                        // 1 sources

                        v41 = true;
                    
                        var24_14 = v41;
                    }
                    
                    break block103;
lbl190:
                    // 1 sources

                    this.Q = false;
                    v43 = this.O;
                
                    
                    
                    if (v43 == -1) break block103;
                
                    v46 = this.J.a();
                
                    
                    
                    if (v46) break block104;
                
                    this.O = -1;
                    break block103;
                
                }
                v51 = new Object[2];
                v51[1] = (double)var22_13;
                v51[0] = var14_8;
                
                
                if (!this.P.a(v51)) break block103;
            
                v53 = MCA.l.player.getInventory().getSelectedSlot();
            
                
                
                if (v53 == this.O) break block105;
            
                ((KeyBindingAccessor)MCA.l.options.keyHotbarSlots[this.O]).setClickCount(1);
                this.P.a(new Object[0]);
                this.I.g(new Object[0]);
            
            }
            this.O = -1;
        }
        var25_15 = ((KeyBindingAccessor)MCA.l.options.keyUse).getKey();
        
        v57 = var24_14;
    
        {
            if (!v57) ** GOTO lbl-1000
        }
        KeyMapping.set((InputConstants.Key)var25_15, (boolean)true);
        this.R = true;
        this.P.a(new Object[0]);
        return;
lbl-1000:
        // 1 sources

        {
            if (this.R == false) return;
        }
        this.R = false;
        KeyMapping.set((InputConstants.Key)var25_15, (boolean)InputConstants.isKeyDown((Window)MCA.l.getWindow(), (int)var25_15.getValue()));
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
                l = (l2 = S ^ l2) ^ 0x6D440DBBD20L;
                callSite = ZkmStringPool.a("r", (long)-5742954499020492189L, (long)l2);
                
                if (this.D.a() != FriendPingMode2.Friend) {
                    return null;
                }
            
                
                hitResult = MCA.l.hitResult;
                if (l2 < 0L || callSite == null) break block18;
            
                {
                    if (hitResult == null) break block19;
                    hitResult = MCA.l.hitResult;
                }
            }
            
            if (hitResult.getType() != HitResult.Type.ENTITY) break block19;
            minecraft = MCA.l;
        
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
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5646454598632898262L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private FriendPingMode2 a(Object[] var1_1) {
        block34: {
            block35: {
                block32: {
                    block33: {
                        block31: {
                            var2_2 = (Long)var1_1[0];
                            var4_3 = (Player)var1_1[1];
                            var2_2 = MCA.S ^ var2_2;
                            var5_4 = ZkmStringPool.a("r", (long)-8853592882831177970L, (long)var2_2);
                            
                            v0 = MCA.l.hitResult;
                            if (var5_4 == null) break block31;
                        
                            {
                                if (v0 == null) break block32;
                                v4 = MCA.l;
                                if (var2_2 < 0L) break block33;
                            }
                            v0 = v4.hitResult;
                        }
                        
                        if (v0.getType() != HitResult.Type.ENTITY) break block32;
                        v4 = MCA.l;
                    
                    }
                    
                    if (v4.crosshairPickEntity instanceof Player) {
                        return (FriendPingMode2)this.D.a();
                    }
                
                }
                
                if (var2_2 > 0L && var4_3 != null) {
                    return FriendPingMode2.Friend;
                }
            
                
                v8 = MCA.l;
                if (var5_4 == null) break block34;
            
                {
                    if (v8.hitResult == null) break block35;
                    v8 = MCA.l;
                    ** if (var2_2 < 0L) goto lbl-1000
                }
lbl-1000:
                // 1 sources

                {
                    if (v8.hitResult.getType() == HitResult.Type.BLOCK) {
                        return (FriendPingMode2)this.E.a();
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
            v8 = MCA.l;
        }
        
        if (v8.player.isFallFlying() == false) return (FriendPingMode2)this.C.a();
        return (FriendPingMode2)this.F.a();
    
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
    private void c(Object[] objectArray) {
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
                    FriendPingMode2 friendPingMode2 = (FriendPingMode2)((Object)objectArray[1]);
                    long l6 = l4 = S ^ l4;
                    long l7 = l6 ^ 0x5E4D05D75A37L;
                    l2 = l6 ^ 0x5DE0C02CB4FDL;
                    l5 = l6 ^ 0x53C4FAADDB0DL;
                    l3 = l6 ^ 0x15DEB9920B11L;
                    long l8 = l6 ^ 0x14244DA8A0A4L;
                    l = l6 ^ 0x118D9276DDFFL;
                    callSite = ZkmStringPool.a("r", (long)-1013037870756809761L, (long)l4);
                    
                    if (friendPingMode2 != FriendPingMode2.XP) return;
                
                    {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l7;
                        objectArray2[0] = (boolean)this.H.a();
                        object2 = ZkmStringPool.a("r", (Object)objectArray2, (long)-1038432797934916590L, (long)l4);
                        if (callSite == null) break block14;
                    }
                    if (object2 != false) {
                        return;
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = (double)(50 * this.A.a(new Object[0]));
                    objectArray3[0] = l8;
                    object2 = this.M.a(objectArray3);
                }
                
                if (callSite == null) break block15;
                if (object2 == false) {
                    return;
                }
            
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l5;
                objectArray4[1] = (SilentAltMode)this.G.a();
                objectArray4[0] = itemStack -> {
                    boolean bl;
                    long l = S ^ 0x1168C9098C21L;
                    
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
            objectArray5[2] = (SilentAltMode)this.G.a();
            objectArray5[1] = 124;
            objectArray5[0] = this;
            object = PacketComponent2.f(objectArray5);
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l2;
        objectArray6[0] = InteractionHand.MAIN_HAND;
        ClientComponent140.a(objectArray6);
        MCA.l.player.connection.send((Packet)new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
        this.M.a(new Object[0]);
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
    private void d(Object[] objectArray) {
        long l;
        Player player;
        long l2;
        block7: {
            CallSite callSite;
            long l3;
            block8: {
                l2 = (Long)objectArray[0];
                player = (Player)objectArray[1];
                long l4 = l2 = S ^ l2;
                long l5 = l4 ^ 0x13BF3D794896L;
                l = l4 ^ 0x70CC5C06611EL;
                l3 = l4 ^ 0x3E43D7D14F87L;
                CallSite callSite2 = ZkmStringPool.a("r", (long)7441341591568852331L, (long)l2);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l5;
                objectArray2[0] = player;
                callSite = ZkmStringPool.a("r", (Object)objectArray2, (long)7264459723419258997L, (long)l2);
                if (callSite2 == null) break block7;
            
                {
                    if (callSite == false) break block8;
                }
                ZkmStringPool.a("r", (Object)new Object[]{ZkmStringPool.a("\u00fd", (Object)player.getName(), (long)7266510859438219744L, (long)l2)}, (long)7244333878537411142L, (long)l2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l;
                objectArray3[0] = new ClientComponent144((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)7457430289728320798L, (long)l2)), " Unfriended " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)player.getName(), (long)7266510859438219744L, (long)l2)), GuiIcon.PLAYERS_REMOVE, YellowRedMode.Normal);
                ClientComponent145.a(objectArray3);
                return;
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = ZkmStringPool.a("\u00fd", (Object)player.getName(), (long)7266510859438219744L, (long)l2);
            objectArray4[0] = l3;
            callSite = ZkmStringPool.a("r", (Object)objectArray4, (long)7374291221407939162L, (long)l2);
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = new ClientComponent144((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)7457430289728320798L, (long)l2)), " Friended " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)player.getName(), (long)7266510859438219744L, (long)l2)), GuiIcon.PLAYERS_ADD, YellowRedMode.Normal);
        ClientComponent145.a(objectArray5);
    }

    /*
     * Exception decompiling
     */
    private void e(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [40[CATCHBLOCK], 39[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
        long l = S ^ 0x31629224BD8FL;
        
        bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$doAction$1(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0x7BEBEB8C281FL;
        
        bl = itemStack.getItem() == Items.EXPERIENCE_BOTTLE;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$doAction$0(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0x33913365698BL;
        
        bl = itemStack.getItem() == Items.ENDER_PEARL;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$findSlotForAction$2(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0x24160397C8D0L;
        
        bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$findSlotForAction$1(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0x24F8E060BE38L;
        
        bl = itemStack.getItem() == Items.ENDER_PEARL;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$findSlotForAction$0(ItemStack itemStack) {
        boolean bl;
        long l = S ^ 0x6DD43EA16716L;
        
        bl = itemStack.getItem() == Items.EXPERIENCE_BOTTLE;
    
        return bl;
    }

    private /* synthetic */ void lambda$onMouse$4() {
        long l = S ^ 0x60C672DD46F6L;
        long l2 = l ^ 0x317F1D5A055DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (FriendPingMode2)this.C.a();
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6765449841783818139L, (long)l);
    }

    private /* synthetic */ void lambda$onMouse$3() {
        long l = S ^ 0x2775336CBC8CL;
        long l2 = l ^ 0x76CC5CEBFF27L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (FriendPingMode2)this.F.a();
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6369792492550832671L, (long)l);
    }

    private /* synthetic */ void lambda$onMouse$2() {
        long l = S ^ 0x3B28870BD453L;
        long l2 = l ^ 0x6A91E88C97F8L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (FriendPingMode2)this.E.a();
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3510855905737845440L, (long)l);
    }

    private /* synthetic */ void lambda$onMouse$1(Player player) {
        long l = S ^ 0x25FDAABA38ACL;
        long l2 = l ^ 0x2DA59CC558D9L;
        Object[] objectArray = new Object[2];
        objectArray[1] = player;
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2534699957925301473L, (long)l);
    }

    private /* synthetic */ void lambda$onMouse$0() {
        long l = S ^ 0x40D274BEB600L;
        long l2 = l ^ 0x116B1B39F5ABL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (FriendPingMode2)this.D.a();
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5974705652598261907L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        S = 129502402502933L;
        V = new HashMap(13);
        long l = S ^ 0x13A1ED295263L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -7762968323501620849L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                Z = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new MCA();
                y = false;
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

