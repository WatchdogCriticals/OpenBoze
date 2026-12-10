/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.decoration.ArmorStand
 *  net.minecraft.world.entity.decoration.ItemFrame
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.projectile.EyeOfEnder
 *  net.minecraft.world.entity.projectile.ItemSupplier
 *  net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl
 *  net.minecraft.world.entity.vehicle.VehicleEntity
 *  net.minecraft.world.phys.AABB
 *  org.joml.Vector3d
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ComplexSimpleMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.components.ClientComponent104;
import dev.boze.client.gui.components.ClientComponent138;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.instances.impl.VertexConsumerImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBaseSubclass7;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.utils.EntityHelper11;
import dev.boze.client.utils.EntityHelper15;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.RenderHelper2;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.data.SingletonHolder4;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.EyeOfEnder;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.entity.vehicle.VehicleEntity;
import net.minecraft.world.phys.AABB;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ESP
extends Module
implements ClientAccessor9 {
    public static final ESP x;
    private final ModeOption y;
    private final ToggleOption z;
    private final ValueSetting2 A;
    private final ValueSetting9 B;
    private final ValueSetting9 C;
    private final ClientComponent71 D;
    private final ToggleOption E;
    private final ValueSetting9 F;
    private final ValueSetting9 G;
    private final ToggleOption H;
    private final ValueSetting9 I;
    private final ToggleOption J;
    private final ToggleOption K;
    private final ToggleOption L;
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
    private final ToggleOption W;
    private final ToggleOption X;
    private final OptionBaseSubclass7 Y;
    private final ClientColorBindingImpl Z;
    private final ClientColorBindingImpl aa;
    private final ClientColorBindingImpl ab;
    private final ClientColorBindingImpl ac;
    private final ClientColorBindingImpl ad;
    private final ClientColorBindingImpl ae;
    private final ClientColorBindingImpl af;
    private final ClientColorBindingImpl ag;
    private final ClientColorBindingImpl ah;
    private final ClientColorBindingImpl ai;
    private final ClientColorBindingImpl aj;
    private final ClientColorBindingImpl ak;
    private boolean al;
    private boolean am;
    private final IntState5 an;
    private final Vector3d ao;
    private final Vector3d ap;
    private final Vector3d aq;
    private int ar;
    private static final long bb;
    private static final Map fb;

    public ESP() {
        long l;
        long l2 = l = bb ^ 0x6D7E1A3C5F1AL;
        long l3 = l2 ^ 0x13134BCFBDDBL;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x739C40F4BA80L;
        super("ESP", "Draws boxes around entities", HudGraphMode.Render, l4);
        this.y = new ModeOption("Mode", ComplexSimpleMode.Complex, "Mode for drawing boxes");
        this.z = new ToggleOption("HideOuterLayer", false, "Hide outer skin layer for players", () -> {
            boolean bl;
            long l = bb ^ 0x5F23E89EB3D6L;
            
            bl = this.y.a() == ComplexSimpleMode.Complex;
        
            return bl;
        });
        this.A = new ValueSetting2("Range", 250, 10, 500, 10, "Maximum render distance");
        this.B = new ValueSetting9("Animate", 0.1f, 0.0f, 1.0f, 0.01f, "Opacity animation range (0 = no animation, 1 = animate entire range)\nRange has to be lower than render distance for this to function\n");
        this.C = new ValueSetting9("Fade", 0.0f, -1.0f, 1.0f, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n", () -> {
            boolean bl;
            long l = bb ^ 0x2EBA4D697C10L;
            
            bl = this.y.a() == ComplexSimpleMode.Simple;
        
            return bl;
        });
        this.D = new ClientComponent71();
        this.E = new ToggleOption("Glint", false, "Render enchantment glint overlay on entities", () -> {
            ESP eSP;
            CallSite callSite;
            long l;
            long l2;
            block7: {
                l2 = bb ^ 0x720D803F2AEEL;
                l = l2 ^ 0x22E7E778870FL;
                callSite = ZkmStringPool.a("r", (long)766058203569477373L, (long)l2);
                
                eSP = this;
                if (callSite != false) break block7;
            
                {
                    if (eSP.y.a() != ComplexSimpleMode.Complex) return false;
                }
                eSP = this;
            }
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            boolean bl = eSP.D.a(objectArray);
            if (callSite != false) return bl;
            if (!bl) return false;
            return true;
        
        });
        this.F = new ValueSetting9("Scale", 0.25f, 0.01f, 1.0f, n, 0.01f, "Glint texture tiling scale", (short)n2, this.E, n3);
        this.G = new ValueSetting9("Speed", 1.0f, 0.1f, 5.0f, n, 0.1f, "Glint scroll speed multiplier", (short)n2, this.E, n3);
        this.H = new ToggleOption("Pulse", false, "Brighten/darken entity color when damaged\nOnly works on static/changing colors\nWon't apply to entities with gradient colors\n");
        this.I = new ValueSetting9("Intensity", 0.5f, -1.0f, 1.0f, n, 0.05f, "Positive brightens toward white, negative darkens toward black", (short)n2, this.H, n3);
        this.J = new ToggleOption("Custom", false, "Manually pick which entities to box by type instead of the group toggles\n'.set esp entities add <entity>' - Add an entity\n'.set esp entities del <entity>' - Remove an entity\n'.set esp entities list' - List entities\n'.set esp entities clear' - Clear entities\n");
        this.K = new ToggleOption("Players", true, "Apply ESP to players", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x468D13DAA450L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8926238502485632957L, (long)l);
                    
                    bl = this.J.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.L = new ToggleOption("Self", false, "Apply ESP to yourself", () -> {
            boolean bl;
            long l = bb ^ 0x5366BC3EAABDL;
            long l2 = l ^ 0x7FECBAF1D587L;
            CallSite callSite = ZkmStringPool.a("r", (long)-8434480640316287314L, (long)l);
            
            bl = this.J.a();
            if (callSite != false) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8467278507820546574L, (long)l) == false) return false;
            }
            return true;
        });
        this.M = new ToggleOption("Friends", true, "Apply ESP to friends", () -> {
            boolean bl;
            long l = bb ^ 0x736B8A5A9AC0L;
            long l2 = l ^ 0x5FE18C95E5FAL;
            CallSite callSite = ZkmStringPool.a("r", (long)-5176230068456410191L, (long)l);
            
            bl = this.J.a();
            if (callSite == false) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5043170655631395441L, (long)l) == false) return false;
            }
            return true;
        });
        this.N = new ToggleOption("Targets", true, "Apply ESP to targets", () -> {
            boolean bl;
            long l = bb ^ 0x381BB88EB634L;
            long l2 = l ^ 0x1491BE41C90EL;
            CallSite callSite = ZkmStringPool.a("r", (long)-7719700424803901627L, (long)l);
            
            bl = this.J.a();
            if (callSite == false) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7568505392293045893L, (long)l) == false) return false;
            }
            return true;
        });
        this.O = new ToggleOption("Animals", false, "Apply ESP to animals", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x5A9216C9133BL;
                    CallSite callSite = ZkmStringPool.a("r", (long)3707796746592481064L, (long)l);
                    
                    bl = this.J.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.P = new ToggleOption("Monsters", false, "Apply ESP to monsters", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x7B475EC6876DL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6403383465069118594L, (long)l);
                    
                    bl = this.J.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.Q = new ToggleOption("Crystals", false, "Apply ESP to crystals", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x41410ACDB1C6L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7959647608333742635L, (long)l);
                    
                    bl = this.J.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.R = new ToggleOption("Items", false, "Apply ESP to items", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x6259CC733E57L;
                    CallSite callSite = ZkmStringPool.a("r", (long)2070889602999916326L, (long)l);
                    
                    bl = this.J.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.S = new ToggleOption("Vehicles", false, "Apply ESP to vehicles", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x3094620DA474L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8918297720251557785L, (long)l);
                    
                    bl = this.J.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.T = new ToggleOption("ArmorStands", false, "Apply ESP to armor stands", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x5DB1CDCDDADL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-52037008193489700L, (long)l);
                    
                    bl = this.J.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.U = new ToggleOption("ItemFrames", false, "Apply ESP to item frames", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x54E1B951BB9AL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7217665960912173175L, (long)l);
                    
                    bl = this.J.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.V = new ToggleOption("Pearls", false, "Apply ESP to pearls", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x3EA9088EC893L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1667218875588430720L, (long)l);
                    
                    bl = this.J.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.W = new ToggleOption("EndEyes", false, "Apply ESP to EndEyes", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x8ADB800EE66L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-3591076166922431883L, (long)l);
                    
                    bl = this.J.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.X = new ToggleOption("Invisibles", true, "Apply ESP to invisible entities");
        this.Y = new OptionBaseSubclass7("Entities", "Entities to box").a(new Object[]{ESP::a});
        this.Z = new ClientColorBindingImpl("Player", ISO88591CryptoHelper3.r, "Color for player boxes", this.K::a);
        this.aa = new ClientColorBindingImpl("Friend", ISO88591CryptoHelper3.s, "Color for friend boxes", this.M::a);
        this.ab = new ClientColorBindingImpl("Target", ISO88591CryptoHelper3.t, "Color for target boxes", this.N::a);
        this.ac = new ClientColorBindingImpl("Animal", ISO88591CryptoHelper3.u, "Color for animal boxes", this.O::a);
        this.ad = new ClientColorBindingImpl("Monster", ISO88591CryptoHelper3.t, "Color for monster boxes", this.P::a);
        this.ae = new ClientColorBindingImpl("Crystal", ISO88591CryptoHelper3.v, "Color for crystal boxes", this.Q::a);
        this.af = new ClientColorBindingImpl("Item", ISO88591CryptoHelper3.i, "Color for item boxes", this.R::a);
        this.ag = new ClientColorBindingImpl("Vehicle", ISO88591CryptoHelper3.i, "Color for vehicle boxes", this.S::a);
        this.ah = new ClientColorBindingImpl("ArmorStand", ISO88591CryptoHelper3.i, "Color for armor stand boxes", this.T::a);
        this.ai = new ClientColorBindingImpl("ItemFrame", ISO88591CryptoHelper3.i, "Color for item frame boxes", this.U::a);
        this.aj = new ClientColorBindingImpl("Pearl", ISO88591CryptoHelper3.i, "Color for pearl boxes", this.V::a);
        this.ak = new ClientColorBindingImpl("EndEye", ISO88591CryptoHelper3.i, "Color for EndEye boxes", this.W::a);
        this.an = new IntState5(255, 255, 255);
        this.ao = new Vector3d();
        this.ap = new Vector3d();
        this.aq = new Vector3d();
        this.D.a(new Object[]{() -> {
            boolean bl;
            long l = bb ^ 0x7773C1AC395CL;
            
            bl = this.y.a() != ComplexSimpleMode.Flat;
        
            return bl;
        }});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ClientComponent79 a(Object[] objectArray) {
        IntState5 intState5;
        float f;
        block25: {
            LivingEntity livingEntity;
            long l;
            long l2;
            ClientComponent79 clientComponent79;
            block24: {
                int n;
                boolean bl;
                boolean bl2;
                Entity entity = (Entity)objectArray[0];
                clientComponent79 = (ClientComponent79)objectArray[1];
                l2 = (Long)objectArray[2];
                l = (l2 = bb ^ l2) ^ 0x147D49C86123L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2805280301132577459L, (long)l2);
                
                bl2 = this.H.a();
            
                {
                    if (!bl2) return clientComponent79;
                }
                boolean bl3 = clientComponent79 instanceof LYr4ZbCryptoHelper;
                
                
                if (bl3) {
                    return clientComponent79;
                }
            
            
                
                bl = entity instanceof LivingEntity;
            
                if (!bl) return clientComponent79;
                livingEntity = (LivingEntity)entity;
                
                n = livingEntity.hurtTime;
            
                {
                    if (n > 0) break block24;
                    return clientComponent79;
                }
            }
            f = (float)livingEntity.hurtTime / 10.0f * this.I.a(new Object[0]).floatValue();
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            intState5 = clientComponent79.a(objectArray2);
            
            
            if (!(f >= 0.0f)) break block25;
        
            this.an.d = (int)((float)intState5.d + (float)(255 - intState5.d) * f);
            this.an.e = (int)((float)intState5.e + (float)(255 - intState5.e) * f);
            this.an.f = (int)((float)intState5.f + (float)(255 - intState5.f) * f);
            return this.an;
        
        }
        this.an.d = Math.max(0, (int)((float)intState5.d * (1.0f + f)));
        this.an.e = Math.max(0, (int)((float)intState5.e * (1.0f + f)));
        this.an.f = Math.max(0, (int)((float)intState5.f * (1.0f + f)));
        return this.an;
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return Integer.toString(this.ar);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RenderHelper renderHelper) {
        boolean bl;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        block26: {
            block25: {
                ESP eSP;
                long l6 = l5 = bb ^ 0x28B00BF34C5EL;
                l4 = l6 ^ 0x7EFC19E2BC3L;
                long l7 = l6 ^ 0x10A895B722BFL;
                l3 = l6 ^ 0x5A3907702D47L;
                l2 = l6 ^ 0xBC8AAFE34E4L;
                l = l6 ^ 0x1F95769896F9L;
                CallSite callSite = ZkmStringPool.a("r", (long)7787233229421162573L, (long)l5);
                ESP eSP2 = this;
                {
                    catch (MatchException matchException) {
                        throw ZkmStringPool.a("r", (Object)matchException, (long)7803651677715851612L, (long)l5);
                    }
                }
                
                if (eSP2.y.a() == ComplexSimpleMode.Flat) {
                    return;
                }
            
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l7;
                if (!this.D.b(objectArray)) break block25;
                eSP = this;
            
                
                if (eSP.y.a() != ComplexSimpleMode.Complex) break block25;
                bl = true;
                break block26;
            
            }
            bl = false;
        }
        boolean bl2 = bl;
        
        if (bl2) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            this.D.f(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            VertexConsumerImpl.b(new Object[]{ClientComponent71.a(objectArray2)});
        }
    
        this.ar = 0;
        try {
            for (Entity entity : ESP.l.level.entitiesForRendering()) {
                ESP eSP = this;
                {
                    catch (MatchException matchException) {
                        throw ZkmStringPool.a("r", (Object)matchException, (long)7803651677715851612L, (long)l5);
                    }
                }
                
                Object[] objectArray = new Object[2];
                objectArray[1] = l4;
                objectArray[0] = entity;
                if (ZkmStringPool.a("\u00fd", (Object)eSP, (Object)objectArray, (long)8027638389195667555L, (long)l5) == false) {
                    continue;
                }
            
                Object[] objectArray = new Object[4];
                objectArray[3] = entity;
                objectArray[2] = Float.valueOf(renderHelper.e);
                objectArray[1] = l2;
                objectArray[0] = renderHelper;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8035733878739769889L, (long)l5);
                ++this.ar;
            }
        }
        catch (Throwable throwable) {
            
            if (!bl2) throw throwable;
            VertexConsumerImpl.b(new Object[]{null});
            throw throwable;
        
        }
        
        if (!bl2) return;
        VertexConsumerImpl.b(new Object[]{null});
        return;
    
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void a(Object[] var1_1) {
        block48: {
            block52: {
                block51: {
                    block50: {
                        block49: {
                            block38: {
                                block54: {
                                    block47: {
                                        block46: {
                                            block45: {
                                                block39: {
                                                    block43: {
                                                        block40: {
                                                            block44: {
                                                                block42: {
                                                                    block37: {
                                                                        var2_2 = (RenderHelper)var1_1[0];
                                                                        var5_3 = (Long)var1_1[1];
                                                                        var3_4 = ((Float)var1_1[2]).floatValue();
                                                                        var4_5 = (Entity)var1_1[3];
                                                                        v0 = var5_3 = ESP.bb ^ var5_3;
                                                                        var7_6 = v0 ^ 59986992846870L;
                                                                        v1 = v0 ^ 60266218264508L;
                                                                        var9_7 = (int)(v1 >>> 32);
                                                                        var10_8 = (int)(v1 << 32 >>> 48);
                                                                        var11_9 = (int)(v1 << 48 >>> 48);
                                                                        var12_10 = v0 ^ 29376741241101L;
                                                                        var14_11 = v0 ^ 37919229918622L;
                                                                        var16_12 = v0 ^ 138258231418892L;
                                                                        var18_13 = v0 ^ 31428622273447L;
                                                                        var20_14 = v0 ^ 90809372929862L;
                                                                        var22_15 = v0 ^ 64817398466019L;
                                                                        var24_16 = v0 ^ 106620007580132L;
                                                                        v2 = new Object[4];
                                                                        v2[3] = (int)((short)var11_9);
                                                                        v2[2] = var4_5;
                                                                        v2[1] = (int)((char)var10_8);
                                                                        v2[0] = var9_7;
                                                                        var27_17 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)9192652784372526300L, (long)var5_3);
                                                                        v3 = new Object[3];
                                                                        v3[2] = var24_16;
                                                                        v3[1] = var27_17.b;
                                                                        v3[0] = var4_5;
                                                                        var28_18 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)9027174866659426208L, (long)var5_3);
                                                                        var26_19 = ZkmStringPool.a("r", (long)9081067861850551709L, (long)var5_3);
                                                                        v4 = new Object[2];
                                                                        v4[1] = var14_11;
                                                                        v4[0] = var4_5;
                                                                        var29_20 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)9144166407357181760L, (long)var5_3);
                                                                        var31_21 = (float)((double)var27_17.c * var29_20);
                                                                        var32_22 = (float)((double)var27_17.d * var29_20);
                                                                        if (this.y.a() == ComplexSimpleMode.Simple) break block37;
                                                                        {
                                                                            catch (MatchException v5) {
                                                                                throw ZkmStringPool.a("r", (Object)v5, (long)9006708010804804078L, (long)var5_3);
                                                                            }
                                                                        }
                                                                        
                                                                        v6 /* !! */  = var4_5 instanceof ItemSupplier;
                                                                        if (var26_19 == false) break block38;
                                                                        if (v6 /* !! */ ) {
                                                                        }
                                                                        ** GOTO lbl145
                                                                    
                                                                    }
                                                                    var33_23 = var4_5.xOld;
                                                                    var35_25 = var4_5.yOld;
                                                                    var37_26 = var4_5.zOld;
                                                                    v8 = var33_23;
                                                                    v9 = 0.0;
                                                                    if (var26_19 == false) break block39;
                                                                    {
                                                                        catch (MatchException v10) {
                                                                            throw ZkmStringPool.a("r", (Object)v10, (long)9006708010804804078L, (long)var5_3);
                                                                        }
                                                                    }
                                                                    if (v8 != v9) break block40;
                                                                    v11 = var35_25;
                                                                    v12 = 0.0;
                                                                    break block42;
                                                                    catch (MatchException v13) {
                                                                        throw ZkmStringPool.a("r", (Object)v13, (long)9006708010804804078L, (long)var5_3);
                                                                    }
                                                                }
                                                                if (var5_3 < 0L) break block43;
                                                                if (v11 != v12) break block40;
                                                                break block44;
                                                                catch (MatchException v14) {
                                                                    throw ZkmStringPool.a("r", (Object)v14, (long)9006708010804804078L, (long)var5_3);
                                                                }
                                                            }
                                                            
                                                            block53: {
                                                                v15 = var37_26;
                                                                if (var5_3 <= 0L) break block45;
                                                                break block53;
                                                                catch (MatchException v16) {
                                                                    throw ZkmStringPool.a("r", (Object)v16, (long)9006708010804804078L, (long)var5_3);
                                                                }
                                                            }
                                                            if (v15 != 0.0) break block40;
                                                        
                                                            var33_23 = var4_5.getX();
                                                            var35_25 = var4_5.getY();
                                                            var37_26 = var4_5.getZ();
                                                        }
                                                        v11 = var3_4;
                                                        v12 = var33_23;
                                                    }
                                                    v8 = Mth.lerp((double)v11, (double)v12, (double)var4_5.getX());
                                                    v9 = var4_5.getX();
                                                }
                                                v15 = v8 - v9;
                                            }
                                            var39_27 = v15;
                                            var41_28 = Mth.lerp((double)var3_4, (double)var35_25, (double)var4_5.getY()) - var4_5.getY();
                                            var43_29 = Mth.lerp((double)var3_4, (double)var37_26, (double)var4_5.getZ()) - var4_5.getZ();
                                            var45_30 = var4_5.getBoundingBox();
                                            var46_31 = new AABB(var39_27 + var45_30.minX, var41_28 + var45_30.minY, var43_29 + var45_30.minZ, var39_27 + var45_30.maxX, var41_28 + var45_30.maxY, var43_29 + var45_30.maxZ);
                                            v18 = this;
                                            if (var26_19 == false) break block46;
                                            {
                                                catch (MatchException v19) {
                                                    throw ZkmStringPool.a("r", (Object)v19, (long)9006708010804804078L, (long)var5_3);
                                                }
                                            }
                                            
                                            if (v18.y.a() != ComplexSimpleMode.Simple) break block47;
                                            v18 = this;
                                        
                                        }
                                        v21 = v18.C.a(new Object[0]).floatValue();
                                        break block54;
                                    }
                                    v21 = 0.0f;
                                }
                                var47_32 = v21;
                                
                                v22 = new Object[9];
                                v22[8] = 0;
                                v22[7] = Float.valueOf(var47_32);
                                v22[6] = LinesTrianglesMode2.Full;
                                v22[5] = var20_14;
                                v22[4] = Float.valueOf(var32_22);
                                v22[3] = Float.valueOf(var31_21);
                                v22[2] = var28_18;
                                v22[1] = var46_31;
                                v22[0] = var2_2;
                                this.D.m(v22);
                                v6 /* !! */  = var26_19;
                                if (var5_3 <= 0L) break block38;
                                if (v6 /* !! */ ) break block48;
lbl145:
                                // 2 sources

                                v23 = new Object[1];
                                v23[0] = var12_10;
                                v6 /* !! */  = this.D.a(v23);
                            
                            }
                            var33_24 = v6 /* !! */ ;
                            
                            if (!var33_24) break block49;
                            v25 = new Object[2];
                            v25[1] = var7_6;
                            v25[0] = var27_17.b;
                            v26 = this.D.c(v25);
                            break block50;
                        
                        }
                        v26 = var2_2.d;
                    }
                    var34_33 = v26;
                    
                    v28 /* !! */  = var26_19;
                    if (var5_3 >= 0L) {
                        if (v28 /* !! */  == false) break block51;
                        v28 /* !! */  = (CallSite)var33_24;
                    }
                    if (v28 /* !! */  == false) break block52;
                
                    var31_21 = var32_22;
                }
                v30 = new Object[2];
                v30[1] = var22_15;
                v30[0] = var27_17.b;
                this.D.q(v30);
            }
            try {
                
                v31 = var34_33;
                v32 = var3_4;
                v33 = var4_5;
                v34 = var28_18;
                v35 = var31_21;
                v36 = var32_22;
                v37 = this.z.a();
                v38 = var33_24 != false ? LinesTrianglesMode2.Triangles : LinesTrianglesMode2.Full;
            
                v40 = new Object[9];
                v40[8] = v38;
                v40[7] = v37;
                v40[6] = var16_12;
                v40[5] = Float.valueOf(v36);
                v40[4] = Float.valueOf(v35);
                v40[3] = v34;
                v40[2] = v33;
                v40[1] = Float.valueOf(v32);
                v40[0] = v31;
                RenderHelper2.b(v40);
                v41 /* !! */  = var26_19;
                if (var5_3 < 0L) ** GOTO lbl227
            }
            catch (Throwable var48_34) {
                
                if (var5_3 >= 0L && var33_24) {
                    v42 = new Object[2];
                    v42[1] = var18_13;
                    v42[0] = var27_17.b;
                    this.D.s(v42);
                }
            
                throw var48_34;
            }
            if (v41 /* !! */  == false) break block48;
            
            v41 /* !! */  = (CallSite)var33_24;
lbl227:
            // 2 sources

            if (v41 /* !! */  == false) ** GOTO lbl237
            v44 = new Object[2];
            v44[1] = var18_13;
            v44[0] = var27_17.b;
            this.D.s(v44);
        
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(GuiHelper guiHelper) {
        long l;
        long l2;
        int n;
        int n2;
        int n3;
        long l3;
        long l4;
        block14: {
            ESP eSP;
            long l5 = l4 = bb ^ 0x67B1AB62FFB8L;
            l3 = l5 ^ 0x48EE610F9825L;
            long l6 = l5 ^ 0x1B23D094B4E8L;
            n3 = (int)(l6 >>> 32);
            n2 = (int)(l6 << 32 >>> 48);
            n = (int)(l6 << 48 >>> 48);
            l2 = l5 ^ 0x1C5E574C0B2DL;
            l = l5 ^ 0x717314F05533L;
            CallSite callSite = ZkmStringPool.a("r", (long)-2308235148319685717L, (long)l4);
            
            eSP = this;
        
            if (eSP.y.a() == ComplexSimpleMode.Flat) break block14;
            return;
        }
        FloatState5.c(new Object[0]);
        this.ar = 0;
        for (Entity entity : ESP.l.level.entitiesForRendering()) {
            Entity entity2;
            ESP eSP;
            
            
            eSP = this;
            entity2 = entity;
        
        
            Object[] objectArray = new Object[2];
            objectArray[1] = l3;
            objectArray[0] = entity2;
            if (ZkmStringPool.a("\u00fd", (Object)eSP, (Object)objectArray, (long)-2557576657869583483L, (long)l4) == false) {
                continue;
            }
            Entity entity3 = entity;
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = (int)((short)n);
            objectArray2[2] = entity3;
            objectArray2[1] = (int)((char)n2);
            objectArray2[0] = n3;
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2538076440652738680L, (long)l4);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = callSite;
            objectArray3[2] = entity;
            objectArray3[1] = l;
            objectArray3[0] = guiHelper;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-2353171872708267329L, (long)l4);
            ++this.ar;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        FloatState5.d(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        block60: {
            block59: {
                block58: {
                    block57: {
                        block56: {
                            block55: {
                                block54: {
                                    block53: {
                                        block62: {
                                            block51: {
                                                block61: {
                                                    block52: {
                                                        var4_2 = (GuiHelper)var1_1[0];
                                                        var5_3 = (Long)var1_1[1];
                                                        var3_4 = (Entity)var1_1[2];
                                                        var2_5 = (StringState9)var1_1[3];
                                                        v0 = var5_3 = ESP.bb ^ var5_3;
                                                        var7_6 = v0 ^ 26142872793007L;
                                                        var9_7 = v0 ^ 54904621626718L;
                                                        var11_8 = v0 ^ 101421977509602L;
                                                        var13_9 = v0 ^ 62752074874735L;
                                                        var15_10 = v0 ^ 93743989543893L;
                                                        var18_11 = var3_4.getBoundingBox();
                                                        v1 = new Object[3];
                                                        v1[2] = var15_10;
                                                        v1[1] = var2_5.b;
                                                        v1[0] = var3_4;
                                                        var19_12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-5802956235731997295L, (long)var5_3);
                                                        var20_13 = var3_4.xOld;
                                                        var22_14 = var3_4.yOld;
                                                        var17_15 = ZkmStringPool.a("r", (long)-5867460192927026482L, (long)var5_3);
                                                        var24_16 = var3_4.zOld;
                                                        
                                                        v2 = var20_13;
                                                        v3 = 0.0;
                                                        if (var17_15 != false) break block51;
                                                    
                                                        {
                                                            if (v2 != v3) break block52;
                                                            v9 = var22_14;
                                                            v10 = 0.0;
                                                        }
                                                        if (var5_3 < 0L) break block61;
                                                        if (v9 != v10) break block52;
                                                        v11 = var24_16;
                                                        if (var5_3 < 0L) break block62;
                                                        if (v11 == 0.0) {
                                                            var20_13 = var3_4.getX();
                                                            var22_14 = var3_4.getY();
                                                            var24_16 = var3_4.getZ();
                                                        }
                                                    }
                                                    v9 = var4_2.e;
                                                    v10 = var20_13;
                                                }
                                                v2 = Mth.lerp((double)v9, (double)v10, (double)var3_4.getX());
                                                v3 = var3_4.getX();
                                            }
                                            v11 = v2 - v3;
                                        }
                                        var26_17 = v11;
                                        var28_18 = Mth.lerp((double)var4_2.e, (double)var22_14, (double)var3_4.getY()) - var3_4.getY();
                                        var30_19 = Mth.lerp((double)var4_2.e, (double)var24_16, (double)var3_4.getZ()) - var3_4.getZ();
                                        
                                        this.ao.set(1.7976931348623157E308, 1.7976931348623157E308, 1.7976931348623157E308);
                                        this.ap.set(0.0, 0.0, 0.0);
                                        v12 = new Object[6];
                                        v12[5] = this.ap;
                                        v12[4] = this.ao;
                                        v12[3] = var18_11.minZ + var30_19;
                                        v12[2] = var11_8;
                                        v12[1] = var18_11.minY + var28_18;
                                        v12[0] = var18_11.minX + var26_17;
                                        v13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)-5911420368217880540L, (long)var5_3);
                                        v14 = var17_15;
                                        if (var5_3 >= 0L) {
                                            if (v14 != false) break block53;
                                            if (v13 != false) {
                                                return;
                                            }
                                        }
                                        ** GOTO lbl108
                                    
                                        v16 = new Object[6];
                                        v16[5] = this.ap;
                                        v16[4] = this.ao;
                                        v16[3] = var18_11.minZ + var30_19;
                                        v16[2] = var11_8;
                                        v16[1] = var18_11.minY + var28_18;
                                        v16[0] = var18_11.maxX + var26_17;
                                        v13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-5911420368217880540L, (long)var5_3);
                                    }
                                    
                                    v14 = var17_15;
lbl108:
                                    // 2 sources

                                    if (var5_3 > 0L) {
                                        if (v14 != false) break block54;
                                        if (v13 != false) {
                                            return;
                                        }
                                    }
                                    ** GOTO lbl131
                                
                                    v18 = new Object[6];
                                    v18[5] = this.ap;
                                    v18[4] = this.ao;
                                    v18[3] = var18_11.maxZ + var30_19;
                                    v18[2] = var11_8;
                                    v18[1] = var18_11.minY + var28_18;
                                    v18[0] = var18_11.minX + var26_17;
                                    v13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)-5911420368217880540L, (long)var5_3);
                                }
                                
                                v14 = var17_15;
lbl131:
                                // 2 sources

                                if (var5_3 >= 0L) {
                                    if (v14 != false) break block55;
                                    if (v13 != false) {
                                        return;
                                    }
                                }
                                ** GOTO lbl154
                            
                                v20 = new Object[6];
                                v20[5] = this.ap;
                                v20[4] = this.ao;
                                v20[3] = var18_11.maxZ + var30_19;
                                v20[2] = var11_8;
                                v20[1] = var18_11.minY + var28_18;
                                v20[0] = var18_11.maxX + var26_17;
                                v13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-5911420368217880540L, (long)var5_3);
                            }
                            
                            v14 = var17_15;
lbl154:
                            // 2 sources

                            if (var5_3 > 0L) {
                                if (v14 != false) break block56;
                                if (v13 != false) {
                                    return;
                                }
                            }
                            ** GOTO lbl177
                        
                            v22 = new Object[6];
                            v22[5] = this.ap;
                            v22[4] = this.ao;
                            v22[3] = var18_11.minZ + var30_19;
                            v22[2] = var11_8;
                            v22[1] = var18_11.maxY + var28_18;
                            v22[0] = var18_11.minX + var26_17;
                            v13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v22, (long)-5911420368217880540L, (long)var5_3);
                        }
                        
                        v14 = var17_15;
lbl177:
                        // 2 sources

                        if (var5_3 > 0L) {
                            if (v14 != false) break block57;
                            if (v13 != false) {
                                return;
                            }
                        }
                        ** GOTO lbl200
                    
                        v24 = new Object[6];
                        v24[5] = this.ap;
                        v24[4] = this.ao;
                        v24[3] = var18_11.minZ + var30_19;
                        v24[2] = var11_8;
                        v24[1] = var18_11.maxY + var28_18;
                        v24[0] = var18_11.maxX + var26_17;
                        v13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)-5911420368217880540L, (long)var5_3);
                    }
                    
                    v14 = var17_15;
lbl200:
                    // 2 sources

                    if (var5_3 > 0L) {
                        if (v14 != false) break block58;
                        if (v13 != false) {
                            return;
                        }
                    }
                    ** GOTO lbl223
                
                    v26 = new Object[6];
                    v26[5] = this.ap;
                    v26[4] = this.ao;
                    v26[3] = var18_11.maxZ + var30_19;
                    v26[2] = var11_8;
                    v26[1] = var18_11.maxY + var28_18;
                    v26[0] = var18_11.minX + var26_17;
                    v13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v26, (long)-5911420368217880540L, (long)var5_3);
                }
                
                v14 = var17_15;
lbl223:
                // 2 sources

                if (v14 != false) break block59;
                if (v13 != false) {
                    return;
                }
            
                
                v28 = this;
                if (var17_15 != false) break block60;
                v29 = new Object[6];
                v29[5] = this.ap;
                v29[4] = this.ao;
                v29[3] = var18_11.maxZ + var30_19;
                v29[2] = var11_8;
                v29[1] = var18_11.maxY + var28_18;
                v29[0] = var18_11.maxX + var26_17;
                v13 = ZkmStringPool.a("\u00fd", (Object)v28, (Object)v29, (long)-5911420368217880540L, (long)var5_3);
            
            }
            if (v13 != false) {
                return;
            }
            v28 = this;
        }
        v31 = new Object[2];
        v31[1] = var7_6;
        v31[0] = var3_4;
        var32_20 = ZkmStringPool.a("\u00fd", (Object)v28, (Object)v31, (long)-5992127968128107151L, (long)var5_3);
        var34_21 = var2_5.c * (float)var32_20;
        var35_22 = var2_5.d * (float)var32_20;
        v32 = new Object[7];
        v32[6] = Float.valueOf(var34_21);
        v32[5] = var19_12;
        v32[4] = this.ap.y - this.ao.y;
        v32[3] = var13_9;
        v32[2] = this.ap.x - this.ao.x;
        v32[1] = this.ao.y;
        v32[0] = this.ao.x;
        FloatState5.j(v32);
        v33 = new Object[7];
        v33[6] = Float.valueOf(var35_22);
        v33[5] = var19_12;
        v33[4] = this.ap.y;
        v33[3] = var9_7;
        v33[2] = this.ao.x;
        v33[1] = this.ao.y;
        v33[0] = this.ao.x;
        FloatState5.m(v33);
        v34 = new Object[7];
        v34[6] = Float.valueOf(var35_22);
        v34[5] = var19_12;
        v34[4] = this.ap.y;
        v34[3] = var9_7;
        v34[2] = this.ap.x;
        v34[1] = this.ao.y;
        v34[0] = this.ap.x;
        FloatState5.m(v34);
        v35 = new Object[7];
        v35[6] = Float.valueOf(var35_22);
        v35[5] = var19_12;
        v35[4] = this.ao.y;
        v35[3] = var9_7;
        v35[2] = this.ap.x;
        v35[1] = this.ao.y;
        v35[0] = this.ao.x;
        FloatState5.m(v35);
        v36 = new Object[7];
        v36[6] = Float.valueOf(var35_22);
        v36[5] = var19_12;
        v36[4] = this.ap.y;
        v36[3] = var9_7;
        v36[2] = this.ap.x;
        v36[1] = this.ap.y;
        v36[0] = this.ao.x;
        FloatState5.m(v36);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block50: {
            block51: {
                block48: {
                    block49: {
                        block46: {
                            block47: {
                                block44: {
                                    block45: {
                                        block42: {
                                            block43: {
                                                block40: {
                                                    block41: {
                                                        var2_2 = (Double)var1_1[0];
                                                        var4_3 = (Double)var1_1[1];
                                                        var6_4 = (Long)var1_1[2];
                                                        var8_5 = (Double)var1_1[3];
                                                        var10_6 = (Vector3d)var1_1[4];
                                                        var11_7 = (Vector3d)var1_1[5];
                                                        var12_8 = (var6_4 = ESP.bb ^ var6_4) ^ 34067649061767L;
                                                        v0 = ZkmStringPool.a("r", (long)-7771333816201459590L, (long)var6_4);
                                                        this.aq.set(var2_2, var4_3, var8_5);
                                                        var14_9 = v0;
                                                        
                                                        v1 = new Object[3];
                                                        v1[2] = 1.0;
                                                        v1[1] = this.aq;
                                                        v1[0] = var12_8;
                                                        v2 = ClientComponent104.b(v1);
                                                        if (var14_9 != false) break block40;
                                                    
                                                        {
                                                            if (v2 != 0) break block41;
                                                            return true;
                                                        }
                                                    }
                                                    cfr_temp_0 = this.aq.x - var10_6.x;
                                                    v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                }
                                                
                                                v5 = var14_9;
                                                if (var6_4 > 0L) {
                                                    if (v5 != false) break block42;
                                                }
                                                ** GOTO lbl54
                                            
                                                {
                                                    if (v2 >= 0) break block43;
                                                }
                                                var10_6.x = this.aq.x;
                                            }
                                            v2 = (cfr_temp_1 = this.aq.y - var10_6.y) == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                        }
                                        
                                        v5 = var14_9;
lbl54:
                                        // 2 sources

                                        if (var6_4 > 0L) {
                                            if (v5 != false) break block44;
                                        }
                                        ** GOTO lbl70
                                    
                                        {
                                            if (v2 >= 0) break block45;
                                        }
                                        var10_6.y = this.aq.y;
                                    }
                                    v2 = (cfr_temp_2 = this.aq.z - var10_6.z) == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                }
                                
                                v5 = var14_9;
lbl70:
                                // 2 sources

                                if (var6_4 > 0L) {
                                    if (v5 != false) break block46;
                                }
                                ** GOTO lbl86
                            
                                {
                                    if (v2 >= 0) break block47;
                                }
                                var10_6.z = this.aq.z;
                            }
                            v2 = (cfr_temp_3 = this.aq.x - var11_7.x) == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                        }
                        
                        v5 = var14_9;
lbl86:
                        // 2 sources

                        if (var6_4 > 0L) {
                            if (v5 != false) break block48;
                        }
                        ** GOTO lbl102
                    
                        {
                            if (v2 <= 0) break block49;
                        }
                        var11_7.x = this.aq.x;
                    }
                    v2 = (cfr_temp_4 = this.aq.y - var11_7.y) == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                }
                
                v5 = var14_9;
lbl102:
                // 2 sources

                if (var6_4 > 0L) {
                    if (v5 != false) break block50;
                }
                ** GOTO lbl118
            
                {
                    if (v2 <= 0) break block51;
                }
                var11_7.y = this.aq.y;
            }
            v2 = (cfr_temp_5 = this.aq.z - var11_7.z) == 0.0 ? 0 : (cfr_temp_5 > 0.0 ? 1 : -1);
        }
        
        v5 = var14_9;
lbl118:
        // 2 sources

        if (v5 != false) return (boolean)v2;
    
        {
            if (v2 <= 0) return (boolean)0;
        }
        var11_7.z = this.aq.z;
        return (boolean)0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double a(Object[] objectArray) {
        double d;
        block12: {
            double d2;
            double d3;
            block13: {
                double d4;
                double d5;
                double d6;
                block14: {
                    double d7;
                    CallSite callSite;
                    long l;
                    block10: {
                        long l2;
                        long l3;
                        Entity entity;
                        block11: {
                            entity = (Entity)objectArray[0];
                            l = (Long)objectArray[1];
                            long l4 = l = bb ^ l;
                            l3 = l4 ^ 0x7EC8CD8A2BB7L;
                            l2 = l4 ^ 0x11D5D0574982L;
                            callSite = ZkmStringPool.a("r", (long)-1915183326000269001L, (long)l);
                            
                            d7 = this.B.a(new Object[0]).floatValue();
                            if (callSite != false) break block10;
                        
                            if (d7 != 0.0) break block11;
                            return 1.0;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = entity;
                        objectArray2[0] = l3;
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l2;
                        d7 = EntityHelper11.c(objectArray2).distanceTo(EntityHelper11.b(objectArray3));
                    }
                    d6 = d7;
                    d5 = this.A.a(new Object[0]).intValue();
                    d4 = (1.0 - (double)this.B.a(new Object[0]).floatValue()) * d5;
                    
                    d = d6;
                    if (l <= 0L) break block12;
                    d3 = d4;
                    if (callSite != false) break block13;
                
                    if (!(d <= d3)) break block14;
                    return 1.0;
                }
                d2 = (d6 - d4) / (d5 - d4);
                d3 = 0.0;
            }
            d = Mth.clamp((double)d2, (double)d3, (double)1.0);
        }
        double d8 = d;
        return 1.0 - d8;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(EntityType entityType) {
        boolean bl;
        EntityType entityType2;
        EntityType entityType3;
        CallSite callSite;
        long l;
        long l2;
        long l3;
        block64: {
            block63: {
                block62: {
                    block61: {
                        block60: {
                            block59: {
                                block58: {
                                    long l4 = l3 = bb ^ 0x270B0319CAADL;
                                    l2 = l4 ^ 0x663D55A72CD2L;
                                    l = l4 ^ 0x102438B4E3E5L;
                                    callSite = ZkmStringPool.a("r", (long)-1709394999588232228L, (long)l3);
                                    
                                    entityType3 = entityType;
                                    entityType2 = EntityTypes.PLAYER;
                                    if (callSite == false) break block58;
                                
                                    {
                                        if (entityType3 == entityType2) return true;
                                    }
                                    entityType3 = entityType;
                                    entityType2 = EntityTypes.END_CRYSTAL;
                                }
                                
                                if (callSite == false) break block59;
                            
                                {
                                    if (entityType3 == entityType2) return true;
                                }
                                entityType3 = entityType;
                                entityType2 = EntityTypes.ITEM;
                            }
                            
                            if (callSite == false) break block60;
                        
                            {
                                if (entityType3 == entityType2) return true;
                            }
                            entityType3 = entityType;
                            entityType2 = EntityTypes.ARMOR_STAND;
                        }
                        
                        if (callSite == false) break block61;
                    
                        {
                            if (entityType3 == entityType2) return true;
                        }
                        entityType3 = entityType;
                        entityType2 = EntityTypes.ITEM_FRAME;
                    }
                    
                    if (callSite == false) break block62;
                
                    {
                        if (entityType3 == entityType2) return true;
                    }
                    entityType3 = entityType;
                    entityType2 = EntityTypes.GLOW_ITEM_FRAME;
                }
                
                if (callSite == false) break block63;
            
                {
                    if (entityType3 == entityType2) return true;
                }
                entityType3 = entityType;
                entityType2 = EntityTypes.ENDER_PEARL;
            }
            
            if (callSite == false) break block64;
        
            {
                if (entityType3 == entityType2) return true;
                entityType3 = entityType;
            }
            entityType2 = EntityTypes.EYE_OF_ENDER;
        }
        if (entityType3 == entityType2) return true;
        
        bl = EntityHelper15.e(new Object[]{entityType});
        if (callSite == false) return bl;
    
        {
            if (bl) return true;
            if (EntityHelper15.f(new Object[]{entityType})) return true;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = entityType;
        if (EntityHelper15.c(objectArray)) return true;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = entityType;
        if (!EntityHelper15.d(objectArray2)) return false;
        return true;
    }

    private boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x7663A4FF03A4L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.Y.i(objectArray2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] var1_1) {
        block205: {
            block204: {
                block203: {
                    block202: {
                        block201: {
                            block200: {
                                block199: {
                                    block198: {
                                        block192: {
                                            block193: {
                                                block197: {
                                                    block196: {
                                                        block194: {
                                                            block195: {
                                                                block183: {
                                                                    block184: {
                                                                        block185: {
                                                                            block191: {
                                                                                block190: {
                                                                                    block189: {
                                                                                        block186: {
                                                                                            block188: {
                                                                                                block187: {
                                                                                                    block181: {
                                                                                                        block182: {
                                                                                                            block180: {
                                                                                                                var4_2 = (Entity)var1_1[0];
                                                                                                                var2_3 = (Long)var1_1[1];
                                                                                                                v0 = var2_3 = ESP.bb ^ var2_3;
                                                                                                                var5_4 = v0 ^ 11166430389602L;
                                                                                                                var7_5 = v0 ^ 67578909471658L;
                                                                                                                var9_6 = v0 ^ 57968123662206L;
                                                                                                                var11_7 = v0 ^ 92677510559649L;
                                                                                                                var13_8 = v0 ^ 129426295429891L;
                                                                                                                var16_9 = var4_2.getEyePosition().distanceTo(ESP.l.player.getEyePosition());
                                                                                                                var15_10 = ZkmStringPool.a("r", (long)7171034180336828376L, (long)var2_3);
                                                                                                                
                                                                                                                cfr_temp_0 = var16_9 - (double)this.A.a(new Object[0]).intValue();
                                                                                                                v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                                                if (var15_10 != false) break block180;
                                                                                                                if (v1 > 0) {
                                                                                                                    return false;
                                                                                                                }
                                                                                                            
                                                                                                                v1 = (double)this.X.a().booleanValue();
                                                                                                            }
                                                                                                            
                                                                                                            if (var15_10 != false) break block181;
                                                                                                            if (v1 != false) break block182;
                                                                                                            ** GOTO lbl34
                                                                                                        
                                                                                                        }
                                                                                                        v1 = (double)this.J.a().booleanValue();
                                                                                                    }
                                                                                                    
                                                                                                    v5 = var15_10;
lbl57:
                                                                                                    // 2 sources

                                                                                                    if (var2_3 < 0L) ** GOTO lbl217
                                                                                                    if (v5 != false) break block183;
                                                                                                    if (v1 == false) break block184;
                                                                                                    ** GOTO lbl64
                                                                                                
                                                                                                    var18_11 = (Player)var4_2;
                                                                                                    
                                                                                                    if (var2_3 < 0L || var4_2 != ESP.l.player) break block186;
                                                                                                    v13 /* !! */  = this.L.a();
                                                                                                    v14 = var15_10;
                                                                                                    if (var2_3 <= 0L) ** GOTO lbl103
                                                                                                    if (v14 != false) break block187;
                                                                                                    ** GOTO lbl86
                                                                                                
                                                                                                }
                                                                                                
                                                                                                v14 = var15_10;
lbl103:
                                                                                                // 2 sources

                                                                                                if (var2_3 <= 0L) ** GOTO lbl117
                                                                                                if (v14 != false) break block188;
                                                                                                if (v13 /* !! */  == false) return false;
                                                                                                ** GOTO lbl110
                                                                                            
                                                                                            }
                                                                                            
                                                                                            v14 = var15_10;
lbl117:
                                                                                            // 2 sources

                                                                                            if (v14 != false) return v13 /* !! */ ;
                                                                                            if (v13 /* !! */  != false) return true;
                                                                                            ** GOTO lbl123
                                                                                        
                                                                                        }
                                                                                        
                                                                                        v25 = new Object[2];
                                                                                        v25[1] = var5_4;
                                                                                        v25[0] = var18_11;
                                                                                        v26 /* !! */  = ZkmStringPool.a("r", (Object)v25, (long)7138355649441630975L, (long)var2_3);
                                                                                        v27 = var15_10;
                                                                                        if (var2_3 >= 0L) {
                                                                                            if (v27 != false) break block189;
                                                                                            if (v26 /* !! */  != false) {
                                                                                                return false;
                                                                                            }
                                                                                        }
                                                                                        ** GOTO lbl160
                                                                                    
                                                                                        v30 = new Object[2];
                                                                                        v30[1] = var13_8;
                                                                                        v30[0] = EntityTypes.PLAYER;
                                                                                        v26 /* !! */  = (CallSite)this.Y.i(v30);
                                                                                    }
                                                                                    
                                                                                    v27 = var15_10;
lbl160:
                                                                                    // 2 sources

                                                                                    if (var2_3 > 0L) {
                                                                                        if (v27 != false) break block190;
                                                                                        if (v26 /* !! */  == false) {
                                                                                            return false;
                                                                                        }
                                                                                    }
                                                                                    ** GOTO lbl179
                                                                                
                                                                                    v33 = new Object[2];
                                                                                    v33[1] = var9_6;
                                                                                    v33[0] = var4_2;
                                                                                    v26 /* !! */  = ZkmStringPool.a("r", (Object)v33, (long)7149654240898291613L, (long)var2_3);
                                                                                }
                                                                                
                                                                                v27 = var15_10;
lbl179:
                                                                                // 2 sources

                                                                                if (var2_3 > 0L) {
                                                                                    if (v27 != false) break block191;
                                                                                    if (v26 /* !! */  != false) {
                                                                                        return this.M.a();
                                                                                    }
                                                                                }
                                                                                ** GOTO lbl194
                                                                            
                                                                                v26 /* !! */  = (CallSite)ClientComponent138.a(new Object[]{var4_2});
                                                                            }
                                                                            
                                                                            v27 = var15_10;
lbl194:
                                                                            // 2 sources

                                                                            if (v27 != false) return (boolean)v26 /* !! */ ;
                                                                            if (v26 /* !! */  != false) {
                                                                                return this.N.a();
                                                                            }
                                                                        
                                                                            v26 /* !! */  = (CallSite)true;
                                                                            return (boolean)v26 /* !! */ ;
                                                                        }
                                                                        v38 = new Object[2];
                                                                        v38[1] = var13_8;
                                                                        v38[0] = var4_2.getType();
                                                                        v10 = this.Y.i(v38);
                                                                        return v10;
                                                                    }
                                                                    v1 = (double)(var4_2 instanceof Player);
                                                                }
                                                                
                                                                v5 = var15_10;
lbl217:
                                                                // 2 sources

                                                                if (v5 != false) break block192;
                                                                if (v1 == false) break block193;
                                                            
                                                                var18_12 = (Player)var4_2;
                                                                
                                                                v1 = (double)this.K.a().booleanValue();
                                                                v40 = var15_10;
                                                                if (var2_3 < 0L) ** GOTO lbl336
                                                                if (v40 != false) break block192;
                                                                if (v1 == false) break block193;
                                                                ** GOTO lbl233
                                                            
                                                            }
                                                            
                                                            v44 = var15_10;
lbl261:
                                                            // 2 sources

                                                            if (v44 != false) return v43 /* !! */ ;
                                                            if (v43 /* !! */  != false) return true;
                                                            ** GOTO lbl267
                                                        
                                                        }
                                                        
                                                        v51 = new Object[2];
                                                        v51[1] = var5_4;
                                                        v51[0] = var18_12;
                                                        v52 /* !! */  = ZkmStringPool.a("r", (Object)v51, (long)7138355649441630975L, (long)var2_3);
                                                        v53 = var15_10;
                                                        if (var2_3 >= 0L) {
                                                            if (v53 != false) break block196;
                                                            if (v52 /* !! */  != false) {
                                                                return false;
                                                            }
                                                        }
                                                        ** GOTO lbl305
                                                    
                                                        v56 = new Object[2];
                                                        v56[1] = var9_6;
                                                        v56[0] = var4_2;
                                                        v52 /* !! */  = ZkmStringPool.a("r", (Object)v56, (long)7149654240898291613L, (long)var2_3);
                                                    }
                                                    
                                                    v53 = var15_10;
lbl305:
                                                    // 2 sources

                                                    if (var2_3 > 0L) {
                                                        if (v53 != false) break block197;
                                                        if (v52 /* !! */  != false) {
                                                            return this.M.a();
                                                        }
                                                    }
                                                    ** GOTO lbl320
                                                
                                                    v52 /* !! */  = (CallSite)ClientComponent138.a(new Object[]{var4_2});
                                                }
                                                
                                                v53 = var15_10;
lbl320:
                                                // 2 sources

                                                if (v53 != false) return (boolean)v52 /* !! */ ;
                                                if (v52 /* !! */  != false) {
                                                    return this.N.a();
                                                }
                                            
                                                v52 /* !! */  = (CallSite)true;
                                                return (boolean)v52 /* !! */ ;
                                            }
                                            v1 = (double)(var4_2 instanceof EndCrystal);
                                        }
                                        
                                        v40 = var15_10;
lbl336:
                                        // 2 sources

                                        if (var2_3 >= 0L) {
                                            if (v40 != false) break block198;
                                            if (v1 != false) {
                                                return this.Q.a();
                                            }
                                        }
                                        ** GOTO lbl351
                                    
                                        v1 = (double)(var4_2 instanceof ItemEntity);
                                    }
                                    
                                    v40 = var15_10;
lbl351:
                                    // 2 sources

                                    if (var2_3 > 0L) {
                                        if (v40 != false) break block199;
                                        if (v1 != false) {
                                            return this.R.a();
                                        }
                                    }
                                    ** GOTO lbl366
                                
                                    v1 = (double)(var4_2 instanceof VehicleEntity);
                                }
                                
                                v40 = var15_10;
lbl366:
                                // 2 sources

                                if (var2_3 >= 0L) {
                                    if (v40 != false) break block200;
                                    if (v1 != false) {
                                        return this.S.a();
                                    }
                                }
                                ** GOTO lbl381
                            
                                v1 = (double)(var4_2 instanceof ArmorStand);
                            }
                            
                            v40 = var15_10;
lbl381:
                            // 2 sources

                            if (var2_3 > 0L) {
                                if (v40 != false) break block201;
                                if (v1 != false) {
                                    return this.T.a();
                                }
                            }
                            ** GOTO lbl396
                        
                            v1 = (double)(var4_2 instanceof ItemFrame);
                        }
                        
                        v40 = var15_10;
lbl396:
                        // 2 sources

                        if (var2_3 >= 0L) {
                            if (v40 != false) break block202;
                            if (v1 != false) {
                                return this.U.a();
                            }
                        }
                        ** GOTO lbl411
                    
                        v1 = (double)(var4_2 instanceof ThrownEnderpearl);
                    }
                    
                    v40 = var15_10;
lbl411:
                    // 2 sources

                    if (var2_3 >= 0L) {
                        if (v40 != false) break block203;
                        if (v1 != false) {
                            return this.V.a();
                        }
                    }
                    ** GOTO lbl426
                
                    v1 = (double)(var4_2 instanceof EyeOfEnder);
                }
                
                v40 = var15_10;
lbl426:
                // 2 sources

                if (var2_3 >= 0L) {
                    if (v40 != false) break block204;
                    if (v1 != false) {
                        return this.W.a();
                    }
                }
                ** GOTO lbl445
            
                v75 = new Object[2];
                v75[1] = var11_7;
                v75[0] = var4_2;
                v1 = (double)EntityHelper15.a(v75);
            }
            
            v40 = var15_10;
lbl445:
            // 2 sources

            if (var2_3 > 0L) {
                if (v40 != false) break block205;
                if (v1 != false) {
                    return this.O.a();
                }
            }
            ** GOTO lbl464
        
            v78 = new Object[2];
            v78[1] = var7_5;
            v78[0] = var4_2;
            v1 = (double)EntityHelper15.b(v78);
        }
        
        v40 = var15_10;
lbl464:
        // 2 sources

        if (v40 != false) return (boolean)v1;
        if (v1 != false) {
            return this.P.a();
        }
    
        v1 = (double)false;
        return (boolean)v1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private StringState9 a(Object[] var1_1) {
        block80: {
            block81: {
                block78: {
                    block79: {
                        block76: {
                            block77: {
                                block74: {
                                    block75: {
                                        block72: {
                                            block73: {
                                                block70: {
                                                    block71: {
                                                        block68: {
                                                            block69: {
                                                                block66: {
                                                                    block67: {
                                                                        block63: {
                                                                            block64: {
                                                                                block65: {
                                                                                    var5_2 = (Integer)var1_1[0];
                                                                                    var3_3 = (Integer)var1_1[1];
                                                                                    var4_4 = (Entity)var1_1[2];
                                                                                    var2_5 = (Integer)var1_1[3];
                                                                                    v0 = var6_6 = ((long)var5_2 << 32 | (long)var3_3 << 48 >>> 32 | (long)var2_5 << 48 >>> 48) ^ ESP.bb;
                                                                                    var8_7 = v0 ^ 121752684306279L;
                                                                                    var10_8 = v0 ^ 113754103636915L;
                                                                                    var12_9 = v0 ^ 8279011056492L;
                                                                                    var14_10 = ZkmStringPool.a("r", (long)5614916649420998263L, (long)var6_6);
                                                                                    
                                                                                    v1 = var4_4 instanceof Player;
                                                                                    if (var14_10 == false) break block63;
                                                                                
                                                                                    {
                                                                                        if (!v1) break block64;
                                                                                        v6 = new Object[2];
                                                                                        v6[1] = var10_8;
                                                                                        v6[0] = var4_4;
                                                                                        v7 /* !! */  = ZkmStringPool.a("r", (Object)v6, (long)5761792135430978384L, (long)var6_6);
                                                                                        if (var2_5 <= 0) break block65;
                                                                                    }
                                                                                    if (v7 /* !! */  != false) {
                                                                                        return this.aa.a(new Object[0]);
                                                                                    }
                                                                                    v7 /* !! */  = (CallSite)ClientComponent138.a(new Object[]{var4_4});
                                                                                }
                                                                                
                                                                                if (v7 /* !! */  == false) return this.Z.a(new Object[0]);
                                                                                return this.ab.a(new Object[0]);
                                                                            
                                                                            }
                                                                            v1 = var4_4 instanceof EndCrystal;
                                                                        }
                                                                        
                                                                        v9 = var14_10;
                                                                        if (var5_2 > 0) {
                                                                            if (v9 == false) break block66;
                                                                        }
                                                                        ** GOTO lbl64
                                                                    
                                                                        {
                                                                            if (!v1) break block67;
                                                                            return this.ae.a(new Object[0]);
                                                                        }
                                                                    }
                                                                    v1 = var4_4 instanceof ItemEntity;
                                                                }
                                                                
                                                                v9 = var14_10;
lbl64:
                                                                // 2 sources

                                                                if (var3_3 > 0) {
                                                                    if (v9 == false) break block68;
                                                                }
                                                                ** GOTO lbl80
                                                            
                                                                {
                                                                    if (!v1) break block69;
                                                                    return this.af.a(new Object[0]);
                                                                }
                                                            }
                                                            v1 = var4_4 instanceof VehicleEntity;
                                                        }
                                                        
                                                        v9 = var14_10;
lbl80:
                                                        // 2 sources

                                                        if (var2_5 >= 0) {
                                                            if (v9 == false) break block70;
                                                        }
                                                        ** GOTO lbl96
                                                    
                                                        {
                                                            if (!v1) break block71;
                                                            return this.ag.a(new Object[0]);
                                                        }
                                                    }
                                                    v1 = var4_4 instanceof ArmorStand;
                                                }
                                                
                                                v9 = var14_10;
lbl96:
                                                // 2 sources

                                                if (var3_3 > 0) {
                                                    if (v9 == false) break block72;
                                                }
                                                ** GOTO lbl112
                                            
                                                {
                                                    if (!v1) break block73;
                                                    return this.ah.a(new Object[0]);
                                                }
                                            }
                                            v1 = var4_4 instanceof ItemFrame;
                                        }
                                        
                                        v9 = var14_10;
lbl112:
                                        // 2 sources

                                        if (var2_5 > 0) {
                                            if (v9 == false) break block74;
                                        }
                                        ** GOTO lbl128
                                    
                                        {
                                            if (!v1) break block75;
                                            return this.ai.a(new Object[0]);
                                        }
                                    }
                                    v1 = var4_4 instanceof ThrownEnderpearl;
                                }
                                
                                v9 = var14_10;
lbl128:
                                // 2 sources

                                if (var2_5 >= 0) {
                                    if (v9 == false) break block76;
                                }
                                ** GOTO lbl144
                            
                                {
                                    if (!v1) break block77;
                                    return this.aj.a(new Object[0]);
                                }
                            }
                            v1 = var4_4 instanceof EyeOfEnder;
                        }
                        
                        v9 = var14_10;
lbl144:
                        // 2 sources

                        if (var2_5 > 0) {
                            if (v9 == false) break block78;
                        }
                        ** GOTO lbl165
                    
                        {
                            if (!v1) break block79;
                            return this.ak.a(new Object[0]);
                        }
                    }
                    v24 = new Object[2];
                    v24[1] = var12_9;
                    v24[0] = var4_4;
                    v1 = EntityHelper15.a(v24);
                }
                
                if (var2_5 <= 0) break block80;
                v9 = var14_10;
lbl165:
                // 2 sources

                if (v9 == false) break block80;
            
                {
                    if (!v1) break block81;
                    return this.ac.a(new Object[0]);
                }
            }
            v27 = new Object[2];
            v27[1] = var8_7;
            v27[0] = var4_4;
            v1 = EntityHelper15.b(v27);
        }
        
        if (v1 == false) return this.ac.a(new Object[0]);
        return this.ad.a(new Object[0]);
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(SingletonHolder4 var1_1) {
        v0 = var2_2 = ESP.bb ^ 127688487812174L;
        var4_3 = v0 ^ 100596733991891L;
        v1 = v0 ^ 9567861962526L;
        var6_4 = (int)(v1 >>> 32);
        var7_5 = (int)(v1 << 32 >>> 48);
        var8_6 = (int)(v1 << 48 >>> 48);
        this.al = false;
        this.am = false;
        var10_7 = ZkmStringPool.a("r", (long)2207979221036963135L, (long)var2_2);
        var11_8 = ESP.l.level.entitiesForRendering().iterator();
        while (var11_8.hasNext() != false) {
            block18: {
                var12_10 = (Entity)var11_8.next();
                
                v2 = this;
                v3 = var12_10;
            
                {
                    v6 = new Object[2];
                    v6[1] = var4_3;
                    v6[0] = v3;
                    if (ZkmStringPool.a("\u00fd", (Object)v2, (Object)v6, (long)2267485467711473779L, (long)var2_2) == false) continue;
                }
                var9_9 = var12_10;
                v7 = new Object[4];
                v7[3] = (int)((short)var8_6);
                v7[2] = var9_9;
                v7[1] = (int)((char)var7_5);
                v7[0] = var6_4;
                var13_11 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)2247546339255438462L, (long)var2_2);
                
                
                if (var13_11.b instanceof LYr4ZbCryptoHelper) {
                }
                ** GOTO lbl49
            
                this.am = true;
            
                
                break block18;
lbl49:
                // 1 sources

                this.al = true;
            
            }
            
            v11 = this.al;
        
            {
                if (!v11) continue;
            }
            if (this.am) ** break;
        }
        return;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] var1_1) {
        block17: {
            block16: {
                block15: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (var2_2 = ESP.bb ^ var2_2) ^ 124058482458189L;
                    var6_4 = ZkmStringPool.a("r", (long)-5672840667585332515L, (long)var2_2);
                    
                    v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5663931570896004872L, (long)var2_2);
                    if (var6_4 == false) break block15;
                
                    {
                        if (v0 /* !! */  == false) return false;
                        v4 = this;
                        v5 = var6_4;
                        if (var2_2 <= 0L) ** GOTO lbl31
                        if (v5 == false) break block16;
                    }
                    v0 /* !! */  = (CallSite)v4.E.a();
                }
                if (v0 /* !! */  == false) return false;
                v4 = this;
            }
            
            if (var2_2 <= 0L) break block17;
            v5 = var6_4;
lbl31:
            // 2 sources

            if (v5 == false) break block17;
        
            {
                if (v4.y.a() != ComplexSimpleMode.Complex) return false;
            }
            v4 = this;
        }
        
        v8 = new Object[1];
        v8[0] = var4_3;
        v9 = v4.D.a(v8);
        if (var6_4 == false) return v9;
        if (v9 == false) return false;
        return true;
    
    }

    public float a(Object[] objectArray) {
        return this.F.a(new Object[0]).floatValue();
    }

    public float b(Object[] objectArray) {
        return this.G.a(new Object[0]).floatValue();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        ESP eSP;
        CallSite callSite;
        long l;
        block16: {
            Object object;
            block15: {
                ESP eSP2;
                l = (Long)objectArray[0];
                long l2 = l ^ 0x460BEEF122CEL;
                callSite = ZkmStringPool.a("r", (long)-5809378482974493892L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
                if (callSite != false) break block15;
            
                {
                    if (object == false) return false;
                    eSP2 = this;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = eSP2.D.a(objectArray2);
            }
            if (object == false) return false;
            eSP = this;
            
            if (callSite != false) break block16;
        
            {
                if (eSP.y.a() == ComplexSimpleMode.Flat) return false;
            }
            eSP = this;
        }
        
        boolean bl = eSP.al;
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        ESP eSP;
        CallSite callSite;
        long l;
        block16: {
            Object object;
            block15: {
                ESP eSP2;
                l = (Long)objectArray[0];
                long l2 = l ^ 0x4905FFD882D5L;
                callSite = ZkmStringPool.a("r", (long)1115764619490120487L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
                if (callSite != false) break block15;
            
                {
                    if (object == false) return false;
                    eSP2 = this;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = eSP2.D.a(objectArray2);
            }
            if (object == false) return false;
            eSP = this;
            
            if (callSite != false) break block16;
        
            {
                if (eSP.y.a() == ComplexSimpleMode.Flat) return false;
            }
            eSP = this;
        }
        
        boolean bl = eSP.am;
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    
    }

    static {
        bb = 115607776470102L;
        fb = new HashMap(13);
        x = new ESP();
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

