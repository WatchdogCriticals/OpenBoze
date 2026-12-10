/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.projectile.FishingHook
 *  net.minecraft.world.entity.projectile.Projectile
 *  net.minecraft.world.entity.projectile.arrow.Arrow
 *  net.minecraft.world.entity.projectile.arrow.ThrownTrident
 *  net.minecraft.world.entity.projectile.hurtingprojectile.DragonFireball
 *  net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball
 *  net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull
 *  net.minecraft.world.entity.projectile.throwableitemprojectile.AbstractThrownPotion
 *  net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball
 *  net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEgg
 *  net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl
 *  net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownExperienceBottle
 *  net.minecraft.world.item.BowItem
 *  net.minecraft.world.item.CrossbowItem
 *  net.minecraft.world.item.EggItem
 *  net.minecraft.world.item.EnderpearlItem
 *  net.minecraft.world.item.ExperienceBottleItem
 *  net.minecraft.world.item.FishingRodItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.SnowballItem
 *  net.minecraft.world.item.SplashPotionItem
 *  net.minecraft.world.item.TridentItem
 *  net.minecraft.world.item.enchantment.Enchantments
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3d
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent101;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.FastProjectile;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.systems.modules.render.Shader;
import dev.boze.client.utils.ClientHelper23;
import dev.boze.client.utils.ClientHelper24;
import dev.boze.client.utils.EntityHelper12;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.ItemHelper7;
import dev.boze.client.utils.state.LongState9;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.entity.projectile.hurtingprojectile.DragonFireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.entity.projectile.throwableitemprojectile.AbstractThrownPotion;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEgg;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownExperienceBottle;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Trajectories
extends Module {
    public static final Trajectories x;
    private final ToggleOption y;
    private final ClientColorBindingImpl z;
    private final ClientColorBindingImpl A;
    private final ClientColorBindingImpl B;
    public final ClientColorBindingImpl C;
    public final ToggleOption D;
    private final ValueSetting9 E;
    private final ToggleOption F;
    private final ToggleOption G;
    public final ToggleOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    public final ValueSetting9 K;
    public final ToggleOption L;
    private final ToggleOption M;
    private final ToggleOption N;
    private final ToggleOption O;
    private final ToggleOption P;
    private final ToggleOption Q;
    private final ToggleOption R;
    private final ToggleOption S;
    private final ToggleOption T;
    private final ToggleOption U;
    private final ToggleOption V;
    private static final double W;
    public final ClientComponent101 X;
    public final LongState9 Y;
    private final List Z;
    private final List aa;
    private final Map ab;
    public Jo8AebRenderHelper ac;
    public Jo8AebRenderHelper ad;
    private Vec3 ae;
    private static final long bb;
    private static final Map fb;

    public Trajectories() {
        long l;
        long l2 = l = bb ^ 0x1F851ABB6C44L;
        long l3 = l2 ^ 0x7740CB856723L;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x558AE28DBB68L;
        long l5 = l2 ^ 0x17CFC0BE6078L;
        super("Trajectories", "Predicts projectile trajectories", HudGraphMode.Render, l5);
        this.y = new ToggleOption("Shader", false, "Apply line bloom effect\nThickness in Shader module controls bloom strength\n");
        this.z = new ClientColorBindingImpl("HeldColor", ISO88591CryptoHelper3.j, "Color for held item trajectories");
        this.A = new ClientColorBindingImpl("ThrownColor", ISO88591CryptoHelper3.j, "Color for thrown item trajectories");
        this.B = new ClientColorBindingImpl("TrailColor", ISO88591CryptoHelper3.j, "Color for trails");
        this.C = new ClientColorBindingImpl("HitsColor", ISO88591CryptoHelper3.j, "Color for block/entity hits");
        this.D = new ToggleOption("MapColors", false, "Map changing colors to line progress not time\nOnly applies to changing colors\n", () -> {
            boolean bl;
            long l = bb ^ 0x52DA0A2192EEL;
            CallSite callSite = ZkmStringPool.a("r", (long)6559391288131258203L, (long)l);
            
            bl = this.z.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2;
            if (callSite != false) return bl;
        
            {
                if (bl) return true;
                if (this.A.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2) return true;
            }
            if (!(this.B.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2)) return false;
            return true;
        });
        this.E = new ValueSetting9("TrailLinger", 0.0f, 0.0f, 5.0f, 0.05f, "Trail linger time in seconds");
        this.F = new ToggleOption("AllPlayers", true, "Predict trajectories for all players");
        this.G = new ToggleOption("Held", true, "Predict arrow trajectories");
        this.H = new ToggleOption("ModZoom", false, l4, "Center the camera on the predicted hit point while Zoom is active\n", (OptionBase)this.G);
        this.I = new ToggleOption("Thrown", true, "Predict arrow trajectories");
        this.J = new ToggleOption("Trails", true, "Draw trails behind projectiles");
        this.K = new ValueSetting9("Duration", 0.5f, 0.1f, 60.0f, n, 0.1f, "Trail duration", (short)n2, this.J, n3);
        this.L = new ToggleOption("Fade", true, l4, "Fade trails", (OptionBase)this.J);
        this.M = new ToggleOption("Arrows", true, "Predict arrow trajectories");
        this.N = new ToggleOption("Pearls", true, "Predict pearl trajectories");
        this.O = new ToggleOption("Tridents", true, "Predict trident trajectories");
        this.P = new ToggleOption("Xp", false, "Predict xp trajectories");
        this.Q = new ToggleOption("Potions", false, "Predict potion trajectories");
        this.R = new ToggleOption("Eggs", false, "Predict egg trajectories");
        this.S = new ToggleOption("Snowball", false, "Predict snowball trajectories");
        this.T = new ToggleOption("FishingRods", false, "Predict fishing rod trajectories");
        this.U = new ToggleOption("Fireballs", false, "Predict fireball trajectories");
        this.V = new ToggleOption("WitherSkulls", false, "Predict wither skull trajectories");
        this.X = new ClientComponent101();
        this.Y = new LongState9(Vector3d::new);
        this.Z = new ArrayList();
        this.aa = new ArrayList();
        this.ab = new HashMap();
        this.ae = null;
        this.z.o = true;
        this.A.o = true;
        this.B.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RenderHelper renderHelper) {
        long l;
        block108: {
            boolean bl;
            boolean bl2;
            long l2;
            long l3;
            long l4;
            block107: {
                ClientHelper23 clientHelper23;
                double d;
                long l5;
                long l6;
                block105: {
                    long l7;
                    long l8;
                    block104: {
                        long l9;
                        long l10;
                        long l11;
                        block103: {
                            block102: {
                                long l12;
                                long l13;
                                block101: {
                                    Trajectories trajectories;
                                    long l14 = l4 = bb ^ 0x3F53B2D5F85L;
                                    l6 = l14 ^ 0x300975428E5AL;
                                    long l15 = l14 ^ 0xC155DFCE3D8L;
                                    l11 = l14 ^ 0x2C1DC0CA9892L;
                                    l = l14 ^ 0x288087F34AFEL;
                                    l13 = l14 ^ 0x67D4B763D73AL;
                                    l10 = l14 ^ 0x1B5824493674L;
                                    l8 = l14 ^ 0x1703A20FCD59L;
                                    l12 = l14 ^ 0x7692F0816C5EL;
                                    l9 = l14 ^ 0x63A8200CC410L;
                                    long l16 = l14 ^ 0x2035B31D5E6DL;
                                    l3 = l14 ^ 0x43D6A112D1C4L;
                                    l2 = l14 ^ 0x4657FEC46EC8L;
                                    l5 = l14 ^ 0x76C13FA55C62L;
                                    l7 = l14 ^ 0x16D128D5E598L;
                                    CallSite callSite = ZkmStringPool.a("r", (long)-7607438830008284624L, (long)l4);
                                    
                                    
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l16;
                                    if (!ClientComponent80.a(objectArray)) {
                                        return;
                                    }
                                
                                
                                    this.ae = null;
                                    
                                    trajectories = this;
                                
                                    {
                                        if (trajectories.ac != null) break block101;
                                    }
                                    this.ac = new Jo8AebRenderHelper(false, l15, false);
                                }
                                
                                
                                if (!this.y.a().booleanValue()) break block102;
                            
                                Object[] objectArray = new Object[2];
                                objectArray[1] = l12;
                                objectArray[0] = (int)Shader.x.I.a(new Object[0]);
                                ClientComponent71.e(objectArray);
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l13;
                                this.ad = ClientComponent71.a(objectArray2);
                                break block103;
                            
                            }
                            this.ad = null;
                        }
                        
                        this.ab.entrySet().removeIf(entry -> {
                            boolean bl;
                            long l = bb ^ 0x6C4FEB17CED7L;
                            
                            bl = Trajectories.l.level.getEntity(((Integer)entry.getKey()).intValue()) == null;
                        
                            return bl;
                        });
                        if (!this.J.a().booleanValue()) break block104;
                    
                        for (ClientHelper23 clientHelper232 : this.aa) {
                            ClientHelper23 clientHelper233;
                            Entity entity;
                            
                            entity = Trajectories.l.level.getEntity(clientHelper232.g);
                        
                            {
                                if (entity != null) continue;
                                clientHelper233 = clientHelper232;
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = (double)(this.E.a(new Object[0]).floatValue() * 1000.0f);
                            objectArray[0] = l9;
                            if (!clientHelper233.d.a(objectArray)) continue;
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l11;
                            ZkmStringPool.a("\u00fd", (Object)clientHelper232, (Object)objectArray3, (long)-7625148106423378021L, (long)l4);
                        }
                        for (ClientHelper23 clientHelper232 : Trajectories.l.level.entitiesForRendering()) {
                            ClientHelper23 clientHelper234;
                            Trajectories trajectories;
                            ClientHelper23 clientHelper235;
                            Trajectories trajectories2;
                            int n;
                            
                            
                            n = ((Entity)clientHelper232).tickCount;
                        
                        
                            {
                                if (n <= 1) continue;
                                trajectories2 = this;
                                clientHelper235 = clientHelper232;
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l6;
                            objectArray[0] = clientHelper235;
                            
                            if (ZkmStringPool.a("\u00fd", (Object)trajectories2, (Object)objectArray, (long)-7559888863934897029L, (long)l4) == false) continue;
                            trajectories = this;
                            clientHelper234 = clientHelper232;
                        
                            d = renderHelper.e;
                            clientHelper23 = clientHelper234;
                            Object[] objectArray4 = new Object[3];
                            objectArray4[2] = d;
                            objectArray4[1] = clientHelper23;
                            objectArray4[0] = l10;
                            ZkmStringPool.a("\u00fd", (Object)trajectories, (Object)objectArray4, (long)-7610717312778963791L, (long)l4);
                        }
                        for (ClientHelper23 clientHelper232 : this.aa) {
                            
                            Object[] objectArray = new Object[3];
                            objectArray[2] = this.B.a(new Object[0]);
                            objectArray[1] = renderHelper;
                            objectArray[0] = l2;
                            ZkmStringPool.a("\u00fd", (Object)clientHelper232, (Object)objectArray, (long)-7571460223241010210L, (long)l4);
                        
                        }
                    }
                    
                    if (!this.G.a().booleanValue()) break block105;
                
                    for (ClientHelper23 clientHelper232 : Trajectories.l.level.players()) {
                        LocalPlayer localPlayer;
                        ClientHelper23 clientHelper236;
                        block106: {
                            Trajectories trajectories;
                            
                            trajectories = this;
                        
                            {
                                if (trajectories.F.a().booleanValue()) break block106;
                            }
                            if (clientHelper232 != Trajectories.l.player) continue;
                        }
                        
                        Object[] objectArray = new Object[3];
                        objectArray[2] = (double)renderHelper.e;
                        objectArray[1] = clientHelper232;
                        objectArray[0] = l7;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7632453828890317981L, (long)l4);
                        clientHelper236 = clientHelper232;
                        localPlayer = Trajectories.l.player;
                    
                        
                        if (clientHelper236 == localPlayer) {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l8;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7700404544210511896L, (long)l4);
                        }
                    
                        for (ClientHelper23 clientHelper237 : this.Z) {
                            Object[] objectArray = new Object[3];
                            objectArray[2] = this.z.a(new Object[0]);
                            objectArray[1] = renderHelper;
                            objectArray[0] = l2;
                            ZkmStringPool.a("\u00fd", (Object)clientHelper237, (Object)objectArray, (long)-7571460223241010210L, (long)l4);
                        }
                    }
                }
                
                if (!this.I.a().booleanValue()) break block107;
            
                for (ClientHelper23 clientHelper232 : Trajectories.l.level.entitiesForRendering()) {
                    ClientHelper23 clientHelper238;
                    Trajectories trajectories;
                    ClientHelper23 clientHelper239;
                    Trajectories trajectories3;
                    boolean bl3;
                    
                    
                    bl3 = clientHelper232 instanceof Projectile;
                
                
                    {
                        if (!bl3) continue;
                        trajectories3 = this;
                        clientHelper239 = clientHelper232;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l6;
                    objectArray[0] = clientHelper239;
                    
                    if (ZkmStringPool.a("\u00fd", (Object)trajectories3, (Object)objectArray, (long)-7559888863934897029L, (long)l4) == false) continue;
                    trajectories = this;
                    clientHelper238 = clientHelper232;
                
                    d = renderHelper.e;
                    clientHelper23 = clientHelper238;
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = d;
                    objectArray5[1] = clientHelper23;
                    objectArray5[0] = l5;
                    ZkmStringPool.a("\u00fd", (Object)trajectories, (Object)objectArray5, (long)-7619446487264079347L, (long)l4);
                    for (ClientHelper23 clientHelper237 : this.Z) {
                        Object[] objectArray6 = new Object[3];
                        objectArray6[2] = this.A.a(new Object[0]);
                        objectArray6[1] = renderHelper;
                        objectArray6[0] = l2;
                        ZkmStringPool.a("\u00fd", (Object)clientHelper237, (Object)objectArray6, (long)-7571460223241010210L, (long)l4);
                    }
                }
            }
            
            bl2 = this.G.a();
        
            
            if (!bl2) break block108;
        
            {
                if (ZkmStringPool.a("\u00fd", (Object)FastProjectile.x, (Object)new Object[0], (long)-7716186382573519497L, (long)l4) == false) break block108;
            }
            boolean bl4 = FastProjectile.x.G.a();
            
            
            if (!bl4) break block108;
        
            bl = FastProjectile.x.G.e(new Object[0]);
        
            if (bl) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l3;
                objectArray[1] = (double)renderHelper.e;
                objectArray[0] = Trajectories.l.player;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7548521641865553224L, (long)l4);
                for (ClientHelper23 clientHelper232 : this.Z) {
                    
                    Object[] objectArray7 = new Object[3];
                    objectArray7[2] = this.z.a(new Object[0]);
                    objectArray7[1] = renderHelper;
                    objectArray7[0] = l2;
                    ZkmStringPool.a("\u00fd", (Object)clientHelper232, (Object)objectArray7, (long)-7571460223241010210L, (long)l4);
                
                }
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = renderHelper.b;
        this.ac.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block68: {
            block69: {
                block66: {
                    block67: {
                        block64: {
                            block65: {
                                block62: {
                                    block63: {
                                        block60: {
                                            block61: {
                                                block58: {
                                                    block59: {
                                                        block57: {
                                                            block70: {
                                                                block56: {
                                                                    var2_2 = (Item)var1_1[0];
                                                                    var3_3 = (Long)var1_1[1];
                                                                    var3_3 = Trajectories.bb ^ var3_3;
                                                                    var5_4 = ZkmStringPool.a("r", (long)-4596638279970010194L, (long)var3_3);
                                                                    
                                                                    v0 = var2_2 instanceof BowItem;
                                                                    if (var5_4 == false) return v0;
                                                                
                                                                    {
                                                                        if (v0) break block56;
                                                                        v5 = var2_2 instanceof CrossbowItem;
                                                                        v6 = var5_4;
                                                                        if (var3_3 < 0L) ** GOTO lbl35
                                                                        if (v6 == false) break block57;
                                                                    }
                                                                    if (!v5) break block70;
                                                                }
                                                                v0 = this.M.a();
                                                                return v0;
                                                            }
                                                            v5 = var2_2 instanceof EnderpearlItem;
                                                        }
                                                        
                                                        v6 = var5_4;
lbl35:
                                                        // 2 sources

                                                        if (var3_3 > 0L) {
                                                            if (v6 == false) break block58;
                                                        }
                                                        ** GOTO lbl51
                                                    
                                                        {
                                                            if (!v5) break block59;
                                                            return this.N.a();
                                                        }
                                                    }
                                                    v5 = var2_2 instanceof TridentItem;
                                                }
                                                
                                                v6 = var5_4;
lbl51:
                                                // 2 sources

                                                if (var3_3 >= 0L) {
                                                    if (v6 == false) break block60;
                                                }
                                                ** GOTO lbl67
                                            
                                                {
                                                    if (!v5) break block61;
                                                    return this.O.a();
                                                }
                                            }
                                            v5 = var2_2 instanceof ExperienceBottleItem;
                                        }
                                        
                                        v6 = var5_4;
lbl67:
                                        // 2 sources

                                        if (var3_3 > 0L) {
                                            if (v6 == false) break block62;
                                        }
                                        ** GOTO lbl83
                                    
                                        {
                                            if (!v5) break block63;
                                            return this.P.a();
                                        }
                                    }
                                    v5 = var2_2 instanceof SplashPotionItem;
                                }
                                
                                v6 = var5_4;
lbl83:
                                // 2 sources

                                if (var3_3 > 0L) {
                                    if (v6 == false) break block64;
                                }
                                ** GOTO lbl99
                            
                                {
                                    if (!v5) break block65;
                                    return this.Q.a();
                                }
                            }
                            v5 = var2_2 instanceof EggItem;
                        }
                        
                        v6 = var5_4;
lbl99:
                        // 2 sources

                        if (var3_3 >= 0L) {
                            if (v6 == false) break block66;
                        }
                        ** GOTO lbl115
                    
                        {
                            if (!v5) break block67;
                            return this.R.a();
                        }
                    }
                    v5 = var2_2 instanceof SnowballItem;
                }
                
                v6 = var5_4;
lbl115:
                // 2 sources

                if (var3_3 >= 0L) {
                    if (v6 == false) break block68;
                }
                ** GOTO lbl131
            
                {
                    if (!v5) break block69;
                    return this.S.a();
                }
            }
            v5 = var2_2 instanceof FishingRodItem;
        }
        
        v6 = var5_4;
lbl131:
        // 2 sources

        if (v6 == false) return v5;
    
        {
            if (v5 == false) return false;
            return this.T.a();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        block106: {
            block107: {
                block105: {
                    block103: {
                        block104: {
                            block101: {
                                block102: {
                                    block99: {
                                        block100: {
                                            block97: {
                                                block98: {
                                                    block95: {
                                                        block96: {
                                                            block93: {
                                                                block94: {
                                                                    block87: {
                                                                        block88: {
                                                                            block92: {
                                                                                block90: {
                                                                                    block91: {
                                                                                        block89: {
                                                                                            block85: {
                                                                                                block86: {
                                                                                                    var4_2 = (Entity)var1_1[0];
                                                                                                    var2_3 = (Long)var1_1[1];
                                                                                                    var5_4 = (var2_3 = Trajectories.bb ^ var2_3) ^ 73391871335805L;
                                                                                                    var7_5 = ZkmStringPool.a("r", (long)-3042536465676662374L, (long)var2_3);
                                                                                                    
                                                                                                    v0 = var4_2 instanceof Arrow;
                                                                                                    if (var7_5 != false) break block85;
                                                                                                
                                                                                                    {
                                                                                                        if (!v0) break block86;
                                                                                                        return this.M.a();
                                                                                                    }
                                                                                                }
                                                                                                v0 = var4_2 instanceof ThrownEnderpearl;
                                                                                            }
                                                                                            
                                                                                            v3 = var7_5;
                                                                                            if (var2_3 >= 0L) {
                                                                                                if (v3 != false) break block87;
                                                                                            }
                                                                                            ** GOTO lbl86
                                                                                        
                                                                                            {
                                                                                                if (!v0) break block88;
                                                                                                v8 /* !! */  = this.N.a();
                                                                                                if (var7_5 != false) break block89;
                                                                                            }
                                                                                            if (!v8 /* !! */ .booleanValue()) {
                                                                                                return false;
                                                                                            }
                                                                                            v8 /* !! */  = this.ab.get(var4_2.getId());
                                                                                        }
                                                                                        var8_6 = (ClientHelper24)v8 /* !! */ ;
                                                                                        var9_7 = new Vector3d(var4_2.getX(), var4_2.getY(), var4_2.getZ());
                                                                                        
                                                                                        v9 = var8_6;
                                                                                        if (var2_3 < 0L || var7_5 != false) break block90;
                                                                                    
                                                                                        {
                                                                                            if (v9 != null) break block91;
                                                                                        }
                                                                                        this.ab.put(var4_2.getId(), new ClientHelper24(var4_2.getId(), var9_7));
                                                                                        return true;
                                                                                    }
                                                                                    v9 = var8_6;
                                                                                }
                                                                                
                                                                                v12 = new Object[2];
                                                                                v12[1] = var9_7;
                                                                                v12[0] = var5_4;
                                                                                v13 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v9, (Object)v12, (long)-2944475058702414923L, (long)var2_3);
                                                                                if (var7_5 != false) return (boolean)v13 /* !! */ ;
                                                                            
                                                                                {
                                                                                    if (v13 /* !! */  == false) break block92;
                                                                                    return false;
                                                                                }
                                                                            }
                                                                            v13 /* !! */  = (CallSite)true;
                                                                            return (boolean)v13 /* !! */ ;
                                                                        }
                                                                        v0 = var4_2 instanceof ThrownTrident;
                                                                    }
                                                                    
                                                                    v3 = var7_5;
lbl86:
                                                                    // 2 sources

                                                                    if (var2_3 > 0L) {
                                                                        if (v3 != false) break block93;
                                                                    }
                                                                    ** GOTO lbl102
                                                                
                                                                    {
                                                                        if (!v0) break block94;
                                                                        return this.O.a();
                                                                    }
                                                                }
                                                                v0 = var4_2 instanceof ThrownExperienceBottle;
                                                            }
                                                            
                                                            v3 = var7_5;
lbl102:
                                                            // 2 sources

                                                            if (var2_3 > 0L) {
                                                                if (v3 != false) break block95;
                                                            }
                                                            ** GOTO lbl118
                                                        
                                                            {
                                                                if (!v0) break block96;
                                                                return this.P.a();
                                                            }
                                                        }
                                                        v0 = var4_2 instanceof AbstractThrownPotion;
                                                    }
                                                    
                                                    v3 = var7_5;
lbl118:
                                                    // 2 sources

                                                    if (var2_3 > 0L) {
                                                        if (v3 != false) break block97;
                                                    }
                                                    ** GOTO lbl134
                                                
                                                    {
                                                        if (!v0) break block98;
                                                        return this.Q.a();
                                                    }
                                                }
                                                v0 = var4_2 instanceof ThrownEgg;
                                            }
                                            
                                            v3 = var7_5;
lbl134:
                                            // 2 sources

                                            if (var2_3 >= 0L) {
                                                if (v3 != false) break block99;
                                            }
                                            ** GOTO lbl150
                                        
                                            {
                                                if (!v0) break block100;
                                                return this.R.a();
                                            }
                                        }
                                        v0 = var4_2 instanceof Snowball;
                                    }
                                    
                                    v3 = var7_5;
lbl150:
                                    // 2 sources

                                    if (var2_3 > 0L) {
                                        if (v3 != false) break block101;
                                    }
                                    ** GOTO lbl166
                                
                                    {
                                        if (!v0) break block102;
                                        return this.S.a();
                                    }
                                }
                                v0 = var4_2 instanceof FishingHook;
                            }
                            
                            v3 = var7_5;
lbl166:
                            // 2 sources

                            if (var2_3 >= 0L) {
                                if (v3 != false) break block103;
                            }
                            ** GOTO lbl182
                        
                            {
                                if (!v0) break block104;
                                return this.T.a();
                            }
                        }
                        v0 = var4_2 instanceof LargeFireball;
                    }
                    
                    v3 = var7_5;
lbl182:
                    // 2 sources

                    if (v3 != false) return v0;
                
                    {
                        if (v0) break block105;
                        v32 = var4_2 instanceof DragonFireball;
                        v33 = var7_5;
                        if (var2_3 <= 0L) ** GOTO lbl209
                        if (v33 != false) break block106;
                    }
                    if (!v32) break block107;
                }
                v0 = this.U.a();
                return v0;
            }
            v32 = var4_2 instanceof WitherSkull;
        }
        
        v33 = var7_5;
lbl209:
        // 2 sources

        if (v33 != false) return v32;
    
        {
            if (v32 == false) return false;
            return this.V.a();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        Object object;
        block25: {
            ClientHelper23 clientHelper23;
            block26: {
                ClientHelper23 clientHelper232;
                CallSite callSite;
                long l;
                block23: {
                    block24: {
                        List list;
                        block21: {
                            block22: {
                                l = (Long)objectArray[0];
                                l = bb ^ l;
                                callSite = ZkmStringPool.a("r", (long)-7582484804174165351L, (long)l);
                                
                                list = this.Z;
                                if (callSite != false) break block21;
                            
                                {
                                    if (!list.isEmpty()) break block22;
                                    return;
                                }
                            }
                            list = this.Z.get(0);
                        }
                        clientHelper23 = (ClientHelper23)((Object)list);
                        
                        clientHelper232 = clientHelper23;
                        if (l <= 0L || callSite != false) break block23;
                    
                        {
                            if (!clientHelper232.a.isEmpty()) break block24;
                            return;
                        }
                    }
                    clientHelper232 = clientHelper23;
                }
                
                object = clientHelper232.e;
                if (callSite != false) break block25;
            
                {
                    if (object != null) break block26;
                    if (clientHelper23.f == null) return;
                }
            }
            object = clientHelper23.a.get(clientHelper23.a.size() - 1);
        }
        Vector3d vector3d = (Vector3d)object;
        this.ae = new Vec3(vector3d.x, vector3d.y, vector3d.z);
    }

    public Vec3 a(Object[] objectArray) {
        return this.ae;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ClientHelper23 a(Object[] var1_1) {
        block10: {
            var2_2 = (Long)var1_1[0];
            var2_2 = Trajectories.bb ^ var2_2;
            var5_3 = this.Z.iterator();
            var4_4 = ZkmStringPool.a("r", (long)-6011544042578054962L, (long)var2_2);
            while (var5_3.hasNext()) {
                block11: {
                    block12: {
                        var6_5 = (ClientHelper23)var5_3.next();
                        
                        v0 = var6_5;
                        v1 = var4_4;
                        if (var2_2 > 0L) {
                            if (v1 != false) break block10;
                        }
                        ** GOTO lbl24
                    
                        {
                            v1 = var4_4;
lbl24:
                            // 2 sources

                            if (v1 != false) return v5;
                            v6 /* !! */  = v0.a.isEmpty();
                            if (var2_2 <= 0L) break block11;
                            if (!v6 /* !! */ ) break block12;
                        }
                        v5 = var6_5;
                        return v5;
                    }
                    v6 /* !! */  = var4_4;
                }
                if (!v6 /* !! */ ) continue;
            }
            v0 = new ClientHelper23(this);
        }
        var5_3 = v0;
        this.Z.add(var5_3);
        return var5_3;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ClientHelper23 b(Object[] var1_1) {
        block10: {
            var2_2 = (Long)var1_1[0];
            var2_2 = Trajectories.bb ^ var2_2;
            var5_3 = this.aa.iterator();
            var4_4 = ZkmStringPool.a("r", (long)-973515806905402906L, (long)var2_2);
            while (var5_3.hasNext()) {
                block11: {
                    block12: {
                        var6_5 = (ClientHelper23)var5_3.next();
                        
                        v0 = var6_5;
                        v1 = var4_4;
                        if (var2_2 > 0L) {
                            if (v1 == false) break block10;
                        }
                        ** GOTO lbl24
                    
                        {
                            v1 = var4_4;
lbl24:
                            // 2 sources

                            if (v1 == false) return v5;
                            v6 /* !! */  = v0.a.isEmpty();
                            if (var2_2 < 0L) break block11;
                            if (!v6 /* !! */ ) break block12;
                        }
                        v5 = var6_5;
                        return v5;
                    }
                    v6 /* !! */  = var4_4;
                }
                if (v6 /* !! */ ) continue;
            }
            v0 = new ClientHelper23(this);
        }
        var5_3 = v0;
        this.aa.add(var5_3);
        return var5_3;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        Object object;
        Vector3d vector3d;
        Object object2;
        long l;
        double d;
        Entity entity;
        long l2;
        block9: {
            long l3;
            block10: {
                l2 = (Long)objectArray[0];
                entity = (Entity)objectArray[1];
                d = (Double)objectArray[2];
                long l4 = l2 = bb ^ l2;
                long l5 = l4 ^ 0x4BCB722A50C0L;
                l3 = l4 ^ 0x3B0DF851383CL;
                l = l4 ^ 0x10A7705A2C92L;
                object2 = null;
                vector3d = this.aa.iterator();
                CallSite callSite = ZkmStringPool.a("r", (long)7919745305436762548L, (long)l2);
                while (vector3d.hasNext()) {
                    ClientHelper23 clientHelper23;
                    block8: {
                        ClientHelper23 clientHelper232 = (ClientHelper23)vector3d.next();
                        
                        clientHelper23 = clientHelper232;
                        if (callSite != false) break block8;
                    
                        {
                            if (clientHelper23.g != entity.getId()) continue;
                        }
                        clientHelper23 = clientHelper232;
                    }
                    object2 = clientHelper23;
                    break;
                }
                
                object = object2;
                if (callSite != false) break block9;
                if (object != null) break block10;
            
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                object2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7982248358062439003L, (long)l2);
                ((ClientHelper23)object2).g = entity.getId();
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l3;
            object = this.Y.a(objectArray3);
        }
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = d;
        objectArray4[1] = entity;
        objectArray4[0] = (Vector3d)object;
        vector3d = EntityHelper12.b(objectArray4);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = vector3d;
        objectArray5[0] = l;
        ZkmStringPool.a("\u00fd", (Object)object2, (Object)objectArray5, (long)7885490368086219979L, (long)l2);
        ((ClientHelper23)object2).d.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] var1_1) {
        block78: {
            block76: {
                block77: {
                    block75: {
                        block74: {
                            block73: {
                                block72: {
                                    block71: {
                                        block70: {
                                            block69: {
                                                block68: {
                                                    block66: {
                                                        block67: {
                                                            var5_2 = (Long)var1_1[0];
                                                            var2_3 = (Player)var1_1[1];
                                                            var3_4 = (Double)var1_1[2];
                                                            v0 = var5_2 = Trajectories.bb ^ var5_2;
                                                            var7_5 = v0 ^ 91383179686244L;
                                                            var9_6 = v0 ^ 131187094829638L;
                                                            var11_7 = v0 ^ 8859634098326L;
                                                            var13_8 = v0 ^ 88969048416102L;
                                                            var15_9 = v0 ^ 76147096400122L;
                                                            var17_10 = v0 ^ 15506594419010L;
                                                            var20_11 /* !! */  = this.Z.iterator();
                                                            var19_12 = ZkmStringPool.a("r", (long)-4754503868568772008L, (long)var5_2);
                                                            block47: while (var20_11 /* !! */ .hasNext()) {
                                                                v1 /* !! */  = var20_11 /* !! */ .next();
                                                                do {
                                                                    var21_13 = (ClientHelper23)v1 /* !! */ ;
                                                                    v2 = new Object[1];
                                                                    v2[0] = var15_9;
                                                                    ZkmStringPool.a("\u00fd", (Object)var21_13, (Object)v2, (long)-4735990829627246605L, (long)var5_2);
                                                                    if (var19_12 == false) continue block47;
                                                                    v1 /* !! */  = var2_3.getMainHandItem();
                                                                } while (var5_2 < 0L);
                                                            }
                                                            var20_11 /* !! */  = v1 /* !! */ ;
                                                            
                                                            v3 /* !! */  = var20_11 /* !! */ ;
                                                            if (var19_12 != false) break block66;
                                                        
                                                            {
                                                                if (v3 /* !! */  == null) break block67;
                                                                if (var5_2 <= 0L) break block68;
                                                                v7 = new Object[2];
                                                                v7[1] = var7_5;
                                                                v7[0] = var20_11 /* !! */ .getItem();
                                                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-4871446347352119389L, (long)var5_2) != false) break block68;
                                                            }
                                                        }
                                                        v3 /* !! */  = var2_3.getOffhandItem();
                                                    }
                                                    var20_11 /* !! */  = v3 /* !! */ ;
                                                }
                                                
                                                if (var5_2 >= 0L && var20_11 /* !! */  == null) {
                                                    return;
                                                }
                                            
                                                
                                                v9 = new Object[2];
                                                v9[1] = var7_5;
                                                v9[0] = var20_11 /* !! */ .getItem();
                                                v10 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)-4871446347352119389L, (long)var5_2);
                                                if (var19_12 != false) break block69;
                                                if (v10 /* !! */  == false) {
                                                    return;
                                                }
                                            
                                                
                                                v12 = this;
                                                if (var5_2 <= 0L) break block70;
                                                v13 = new Object[5];
                                                v13[4] = var3_4;
                                                v13[3] = 0.0;
                                                v13[2] = var20_11 /* !! */ ;
                                                v13[1] = var17_10;
                                                v13[0] = var2_3;
                                                v10 /* !! */  = (CallSite)v12.X.a(v13);
                                            
                                            }
                                            if (v10 /* !! */  == false) {
                                                return;
                                            }
                                            v12 = this;
                                        }
                                        
                                        v15 = new Object[1];
                                        v15[0] = var13_8;
                                        v16 = ZkmStringPool.a("\u00fd", (Object)v12, (Object)v15, (long)-4629062076591529533L, (long)var5_2);
                                        if (var2_3 == Trajectories.l.player) {
                                        }
                                        ** GOTO lbl-1000
                                    
                                        {
                                            v19 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-4863060758951062241L, (long)var5_2);
                                            ** if (var19_12 != false) goto lbl-1000
                                        }
lbl-1000:
                                        // 1 sources

                                        {
                                            ** if (v19 /* !! */ ) goto lbl-1000
lbl-1000:
                                            // 1 sources

                                            {
                                                v19 /* !! */  = true;
                                                ** GOTO lbl110
                                            }
                                        }
lbl-1000:
                                        // 1 sources

                                        {
                                            break block71;
                                        }
lbl-1000:
                                        // 2 sources

                                        {
                                            v19 /* !! */  = false;
                                        }
                                    }
                                    
                                    v20 = new Object[2];
                                    v20[1] = v19 /* !! */ ;
                                    v20[0] = var11_7;
                                    ZkmStringPool.a("\u00fd", (Object)v16, (Object)v20, (long)-4875126018597202860L, (long)var5_2);
                                    v21 = var20_11 /* !! */ .getItem() instanceof CrossbowItem;
                                    v22 = var19_12;
                                    if (var5_2 >= 0L) {
                                        if (v22 != false) break block72;
                                    }
                                    ** GOTO lbl139
                                
                                    {
                                        if (v21 == 0) return;
                                    }
                                    v25 = new Object[3];
                                    v25[2] = var9_6;
                                    v25[1] = Enchantments.MULTISHOT;
                                    v25[0] = var20_11 /* !! */ ;
                                    v21 = ItemHelper7.a(v25);
                                }
                                
                                v22 = var19_12;
lbl139:
                                // 2 sources

                                if (v22 != false) break block73;
                            
                                {
                                    if (v21 <= 0) return;
                                    v29 = this;
                                    if (var5_2 <= 0L || var19_12 != false) break block74;
                                }
                                v30 = new Object[5];
                                v30[4] = var3_4;
                                v30[3] = -Trajectories.W;
                                v30[2] = var20_11 /* !! */ ;
                                v30[1] = var17_10;
                                v30[0] = var2_3;
                                v21 = (int)v29.X.a(v30);
                            }
                            if (v21 == 0) {
                                return;
                            }
                            v29 = this;
                        }
                        
                        v31 = new Object[1];
                        v31[0] = var13_8;
                        v32 = ZkmStringPool.a("\u00fd", (Object)v29, (Object)v31, (long)-4629062076591529533L, (long)var5_2);
                        if (var2_3 == Trajectories.l.player) {
                        }
                        ** GOTO lbl-1000
                    
                        {
                            v35 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-4863060758951062241L, (long)var5_2);
                            ** if (var19_12 != false) goto lbl-1000
                        }
lbl-1000:
                        // 1 sources

                        {
                            ** if (v35 /* !! */ ) goto lbl-1000
lbl-1000:
                            // 1 sources

                            {
                                v35 /* !! */  = true;
                                ** GOTO lbl187
                            }
                        }
lbl-1000:
                        // 1 sources

                        {
                            break block75;
                        }
lbl-1000:
                        // 2 sources

                        {
                            v35 /* !! */  = false;
                        }
                    }
                    
                    v36 = new Object[2];
                    v36[1] = v35 /* !! */ ;
                    v36[0] = var11_7;
                    ZkmStringPool.a("\u00fd", (Object)v32, (Object)v36, (long)-4875126018597202860L, (long)var5_2);
                    v37 = this;
                    if (var5_2 < 0L || var19_12 != false) break block76;
                
                    {
                        v40 = new Object[5];
                        v40[4] = var3_4;
                        v40[3] = Trajectories.W;
                        v40[2] = var20_11 /* !! */ ;
                        v40[1] = var17_10;
                        v40[0] = var2_3;
                        if (v37.X.a(v40)) break block77;
                        return;
                    }
                }
                v37 = this;
            }
            
            v41 = new Object[1];
            v41[0] = var13_8;
            v42 = ZkmStringPool.a("\u00fd", (Object)v37, (Object)v41, (long)-4629062076591529533L, (long)var5_2);
            if (var2_3 == Trajectories.l.player) {
            }
            ** GOTO lbl-1000
        
            {
                v45 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-4863060758951062241L, (long)var5_2);
                ** if (var19_12 != false) goto lbl-1000
            }
lbl-1000:
            // 1 sources

            {
                ** if (v45 /* !! */ ) goto lbl-1000
lbl-1000:
                // 1 sources

                {
                    v45 /* !! */  = true;
                    ** GOTO lbl238
                }
            }
lbl-1000:
            // 1 sources

            {
                break block78;
            }
lbl-1000:
            // 2 sources

            {
                v45 /* !! */  = false;
            }
        }
        v46 = new Object[2];
        v46[1] = v45 /* !! */ ;
        v46[0] = var11_7;
        ZkmStringPool.a("\u00fd", (Object)v42, (Object)v46, (long)-4875126018597202860L, (long)var5_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] var1_1) {
        block70: {
            block69: {
                block68: {
                    var2_2 = (Player)var1_1[0];
                    var3_3 = (Double)var1_1[1];
                    var5_4 = (Long)var1_1[2];
                    v0 = var5_4 = Trajectories.bb ^ var5_4;
                    var7_5 = v0 ^ 6714177979704L;
                    var9_6 = v0 ^ 37760981831194L;
                    var11_7 = v0 ^ 102294352876746L;
                    var13_8 = v0 ^ 6516291791674L;
                    var15_9 = v0 ^ 17896749565094L;
                    var17_10 = v0 ^ 100183883539742L;
                    var19_11 = v0 ^ 81114507669700L;
                    var22_12 = this.Z.iterator();
                    var21_13 = ZkmStringPool.a("r", (long)-8575684644582489242L, (long)var5_4);
                    while (var22_12.hasNext()) {
                        var23_14 = (ClientHelper23)var22_12.next();
                        v1 = new Object[1];
                        v1[0] = var15_9;
                        ZkmStringPool.a("\u00fd", (Object)var23_14, (Object)v1, (long)-8495420120342445137L, (long)var5_4);
                    }
                    var22_12 = var2_2.getMainHandItem();
                    
                    v2 = var22_12;
                
                    {
                        if (v2 == null) break block68;
                        v6 = new Object[2];
                        v6[1] = var7_5;
                        v6[0] = var22_12.getItem();
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-8630743666640235521L, (long)var5_4) != false) break block69;
                    }
                }
                var22_12 = var2_2.getOffhandItem();
            }
            
            if (var22_12 == null) {
                return;
            }
        
            
            v8 = new Object[2];
            v8[1] = var7_5;
            v8[0] = var22_12.getItem();
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-8630743666640235521L, (long)var5_4) == false) {
                return;
            }
        
            var23_15 = Math.round(Trajectories.l.player.getYRot() / 90.0f) * 90;
            var24_16 = Math.round(Trajectories.l.player.getYRot() / 45.0f) * 45;
            
            cfr_temp_0 = Math.abs(var23_15 - var24_16) - 10.0f;
            v10 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
        
            {
                if (v10 < 0) return;
            }
            
            cfr_temp_1 = Math.abs(Trajectories.l.player.getYRot() - var24_16) - 1.0f;
            if ((cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1)) < 0) {
                return;
            }
        
            
            v14 = new Object[6];
            v14[5] = var3_3;
            v14[4] = 0.0;
            v14[3] = var22_12;
            v14[2] = (double)var24_16;
            v14[1] = var19_11;
            v14[0] = var2_2;
            v15 = this.X.b(v14);
        
            if (!v15) {
                return;
            }
            
            v17 = new Object[1];
            v17[0] = var13_8;
            v18 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-8386246117083277921L, (long)var5_4);
            if (var2_2 == Trajectories.l.player) {
            }
            ** GOTO lbl-1000
        
            {
                ** if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-8584242390970949309L, (long)var5_4) != false) goto lbl-1000
            }
lbl-1000:
            // 1 sources

            {
                v21 = true;
                ** GOTO lbl115
            }
lbl-1000:
            // 2 sources

            {
                v21 = false;
            }
lbl115:
            // 2 sources

            
            v22 = new Object[2];
            v22[1] = v21;
            v22[0] = var11_7;
            ZkmStringPool.a("\u00fd", (Object)v18, (Object)v22, (long)-8645706560251043832L, (long)var5_4);
            v23 = var22_12.getItem() instanceof CrossbowItem;
        
            {
                if (v23 == false) return;
            }
            v26 = new Object[3];
            v26[2] = var9_6;
            v26[1] = Enchantments.MULTISHOT;
            v26[0] = var22_12;
            
            
            if (ItemHelper7.a(v26) <= 0) return;
        
        
            {
                v30 = this;
            }
            v31 = new Object[5];
            v31[4] = var3_3;
            v31[3] = -Trajectories.W;
            v31[2] = var22_12;
            v31[1] = var17_10;
            v31[0] = var2_2;
            if (!v30.X.a(v31)) {
                return;
            }
            
            v32 = new Object[1];
            v32[0] = var13_8;
            v33 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)-8386246117083277921L, (long)var5_4);
            if (var2_2 == Trajectories.l.player) {
            }
            ** GOTO lbl-1000
        
            {
                ** if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-8584242390970949309L, (long)var5_4) != false) goto lbl-1000
            }
lbl-1000:
            // 1 sources

            {
                v36 = true;
                ** GOTO lbl175
            }
lbl-1000:
            // 2 sources

            {
                v36 = false;
            }
lbl175:
            // 2 sources

            
            v37 = new Object[2];
            v37[1] = v36;
            v37[0] = var11_7;
            ZkmStringPool.a("\u00fd", (Object)v33, (Object)v37, (long)-8645706560251043832L, (long)var5_4);
            v38 = this;
        
            {
                v41 = new Object[5];
                v41[4] = var3_3;
                v41[3] = Trajectories.W;
                v41[2] = var22_12;
                v41[1] = var17_10;
                v41[0] = var2_2;
                if (v38.X.a(v41)) break block70;
                return;
            }
        }
        
        v42 = new Object[1];
        v42[0] = var13_8;
        v43 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v42, (long)-8386246117083277921L, (long)var5_4);
        if (var2_2 == Trajectories.l.player) {
        }
        ** GOTO lbl-1000
    
        {
            ** if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-8584242390970949309L, (long)var5_4) != false) goto lbl-1000
        }
lbl-1000:
        // 1 sources

        {
            v46 = true;
            ** GOTO lbl219
        }
lbl-1000:
        // 2 sources

        {
            v46 = false;
        }
lbl219:
        // 2 sources

        v47 = new Object[2];
        v47[1] = v46;
        v47[0] = var11_7;
        ZkmStringPool.a("\u00fd", (Object)v43, (Object)v47, (long)-8645706560251043832L, (long)var5_4);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void e(Object[] objectArray) {
        Trajectories trajectories;
        long l;
        long l2;
        long l3;
        block10: {
            block11: {
                l3 = (Long)objectArray[0];
                Entity entity = (Entity)objectArray[1];
                double d = (Double)objectArray[2];
                long l4 = l3 = bb ^ l3;
                long l5 = l4 ^ 0x343542EF6467L;
                l2 = l4 ^ 0x681EDC27596CL;
                l = l4 ^ 0x30FAAFF6669CL;
                long l6 = l4 ^ 0x255177D10900L;
                Iterator iterator = this.Z.iterator();
                CallSite callSite = ZkmStringPool.a("r", (long)576174862398938018L, (long)l3);
                block7: while (iterator.hasNext()) {
                    ClientHelper23 clientHelper23 = (ClientHelper23)iterator.next();
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l6;
                    ZkmStringPool.a("\u00fd", (Object)clientHelper23, (Object)objectArray2, (long)557322098255580681L, (long)l3);
                    do {
                        CallSite callSite2 = callSite;
                        if (l3 >= 0L) {
                            if (callSite2 != false) return;
                            callSite2 = callSite;
                        }
                        if (callSite2 == false) continue block7;
                    } while (l3 <= 0L);
                    break;
                
                }
                
                if (l3 < 0L) return;
                trajectories = this;
                if (callSite != false) break block10;
            
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = d;
                objectArray3[1] = entity;
                objectArray3[0] = l5;
                if (trajectories.X.c(objectArray3)) break block11;
                return;
            }
            trajectories = this;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = false;
        objectArray5[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)trajectories, (Object)objectArray4, (long)448148300046473273L, (long)l3), (Object)objectArray5, (long)406012978627833262L, (long)l3);
    }

    static {
        bb = 140245861322224L;
        fb = new HashMap(13);
        x = new Trajectories();
        W = Math.toRadians(10.0);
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

