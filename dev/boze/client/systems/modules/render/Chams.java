/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.decoration.ArmorStand
 *  net.minecraft.world.entity.decoration.ItemFrame
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.ShaderMode;
import dev.boze.client.enums.TexMode;
import dev.boze.client.gui.components.ClientComponent138;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBaseSubclass7;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.utils.EntityHelper15;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.ClientAccessor9;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Chams
extends Module
implements ClientAccessor9 {
    public static final Chams x;
    public static boolean y;
    public final ModeOption z;
    public final ValueSetting2 A;
    public final ToggleOption B;
    private final ToggleOption C;
    private final ValueSetting9 D;
    private final ValueSetting9 E;
    public final ToggleOption F;
    public final ValueSetting9 G;
    public final ToggleOption H;
    public final ToggleOption I;
    public final ToggleOption J;
    public final ToggleOption K;
    public final ToggleOption L;
    public final ToggleOption M;
    public final ToggleOption N;
    public final ToggleOption O;
    public final ToggleOption P;
    public final ToggleOption Q;
    public final ToggleOption R;
    public final ModeOption S;
    public final OptionBaseSubclass7 T;
    public final ClientColorBindingImpl U;
    public final ClientColorBindingImpl V;
    public final ClientColorBindingImpl W;
    public final ClientColorBindingImpl X;
    public final ClientColorBindingImpl Y;
    public final ClientColorBindingImpl Z;
    public final ClientColorBindingImpl aa;
    public final ClientColorBindingImpl ab;
    public final ClientColorBindingImpl ac;
    public final ClientColorBindingImpl ad;
    private static final long bb;
    private static final Map fb;

    private Chams() {
        long l;
        long l2 = l = bb ^ 0x3119B0B95018L;
        long l3 = l2 ^ 0x79E988675822L;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x1966835C5F79L;
        super("Chams", "Render entities with shaders and through walls", HudGraphMode.Render, l4);
        this.z = new ModeOption("Mode", ShaderMode.Shader, "Mode for Chams\n - Normal: Render entities through walls\n - Shader: Render entities with shaders\n - Both: Do both\n");
        this.A = new ValueSetting2("Range", 250, 10, 500, 10, "Range for chams");
        this.B = new ToggleOption("Textured", true, "Show entity textures through chams", () -> {
            boolean bl;
            long l = bb ^ 0x36AEAF4E9056L;
            
            bl = this.z.a() == ShaderMode.Shader;
        
            return bl;
        });
        this.C = new ToggleOption("Glint", false, "Render enchantment glint overlay on Chams entities", () -> {
            boolean bl;
            long l = bb ^ 0x3DF38ED6C0E4L;
            
            bl = this.z.a() != ShaderMode.Normal;
        
            return bl;
        });
        this.D = new ValueSetting9("Scale", 0.25f, 0.01f, 1.0f, n, 0.01f, "Glint texture tiling scale", (short)n2, this.C, n3);
        this.E = new ValueSetting9("Speed", 1.0f, 0.1f, 5.0f, n, 0.1f, "Glint scroll speed multiplier", (short)n2, this.C, n3);
        this.F = new ToggleOption("Pulse", false, "Brighten/darken entity color when damaged\nOnly works on static/changing colors\nWon't apply to entities with gradient colors\n", () -> {
            boolean bl;
            long l = bb ^ 0x2D0A48ACA5A3L;
            
            bl = this.z.a() != ShaderMode.Normal;
        
            return bl;
        });
        this.G = new ValueSetting9("Intensity", 0.5f, -1.0f, 1.0f, n, 0.05f, "Positive brightens toward white, negative darkens toward black", (short)n2, this.F, n3);
        this.H = new ToggleOption("Custom", false, "Manually pick which entities to apply Chams to by type instead of the group toggles\n'.set chams entities add <entity>' - Add an entity\n'.set chams entities del <entity>' - Remove an entity\n'.set chams entities list' - List entities\n'.set chams entities clear' - Clear entities\n");
        this.I = new ToggleOption("Players", true, "Apply Chams to players", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x24338E55FB12L;
                    CallSite callSite = ZkmStringPool.a("r", (long)3675843190853154968L, (long)l);
                    
                    bl = this.H.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.J = new ToggleOption("Friends", true, "Apply Chams to friends", () -> {
            boolean bl;
            long l = bb ^ 0x612FEA51127BL;
            long l2 = l ^ 0x169DD9A76FF8L;
            CallSite callSite = ZkmStringPool.a("r", (long)-2708225831518088719L, (long)l);
            
            bl = this.H.a();
            if (callSite == false) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2877339159810245401L, (long)l) == false) return false;
            }
            return true;
        });
        this.K = new ToggleOption("Targets", true, "Apply Chams to targets", () -> {
            boolean bl;
            long l = bb ^ 0xC6AB05057BFL;
            long l2 = l ^ 0x7BD883A62A3CL;
            CallSite callSite = ZkmStringPool.a("r", (long)-6940575130010348491L, (long)l);
            
            bl = this.H.a();
            if (callSite == false) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7073521130871375581L, (long)l) == false) return false;
            }
            return true;
        });
        this.L = new ToggleOption("Animals", true, "Apply Chams to animals", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x96CB4C8EE93L;
                    CallSite callSite = ZkmStringPool.a("r", (long)2774809694270270745L, (long)l);
                    
                    bl = this.H.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.M = new ToggleOption("Monsters", true, "Apply Chams to monsters", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x430FB38225F8L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1303421745062943118L, (long)l);
                    
                    bl = this.H.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.N = new ToggleOption("Crystals", true, "Apply Chams to crystals", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x3F01FE5B9A9CL;
                    CallSite callSite = ZkmStringPool.a("r", (long)5948459999399860502L, (long)l);
                    
                    bl = this.H.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.O = new ToggleOption("Items", false, "Apply Chams to dropped items", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x40E4C8BC3C9BL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-825756050039832815L, (long)l);
                    
                    bl = this.H.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.P = new ToggleOption("ArmorStands", false, "Apply Chams to armor stands", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x12BD60C8D373L;
                    CallSite callSite = ZkmStringPool.a("r", (long)1973141128472039673L, (long)l);
                    
                    bl = this.H.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.Q = new ToggleOption("ItemFrames", false, "Apply Chams to item frames", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x58033E3B5901L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7803179651091542039L, (long)l);
                    
                    bl = this.H.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.R = new ToggleOption("Invisibles", true, "Apply Chams to invisible entities");
        this.S = new ModeOption("Hands", TexMode.Off, "Apply Chams shader to first-person hands");
        this.T = new OptionBaseSubclass7("Entities", "Entities to apply Chams to").a(new Object[]{Chams::a});
        this.U = new ClientColorBindingImpl("Player", ISO88591CryptoHelper3.r, "Color for players", () -> this.I.a());
        this.V = new ClientColorBindingImpl("Friend", ISO88591CryptoHelper3.s, "Color for friends", () -> this.J.a());
        this.W = new ClientColorBindingImpl("Target", ISO88591CryptoHelper3.t, "Color for targets", () -> this.K.a());
        this.X = new ClientColorBindingImpl("Animal", ISO88591CryptoHelper3.u, "Color for animals", () -> this.L.a());
        this.Y = new ClientColorBindingImpl("Monster", ISO88591CryptoHelper3.t, "Color for monsters", () -> this.M.a());
        this.Z = new ClientColorBindingImpl("Crystal", ISO88591CryptoHelper3.v, "Color for crystals", () -> this.N.a());
        this.aa = new ClientColorBindingImpl("Item", ISO88591CryptoHelper3.i, "Color for items", () -> this.O.a());
        this.ab = new ClientColorBindingImpl("ArmorStand", ISO88591CryptoHelper3.i, "Color for armor stands", () -> this.P.a());
        this.ac = new ClientColorBindingImpl("ItemFrame", ISO88591CryptoHelper3.i, "Color for item frames", () -> this.Q.a());
        this.ad = new ClientColorBindingImpl("Hand", ISO88591CryptoHelper3.r, "Color for hands", () -> {
            boolean bl;
            long l = bb ^ 0x57C3B4D0605DL;
            
            bl = this.S.a() != TexMode.Off;
        
            return bl;
        });
        this.U.o = true;
        this.V.o = true;
        this.W.o = true;
        this.X.o = true;
        this.Y.o = true;
        this.Z.o = true;
        this.aa.o = true;
        this.ab.o = true;
        this.ac.o = true;
        this.ad.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        Chams chams;
        long l;
        block11: {
            Object object;
            block10: {
                l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7114610665849317671L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7106546011787971330L, (long)l);
                if (callSite == false) break block10;
            
                {
                    if (object == false) return false;
                    chams = this;
                    if (l <= 0L) break block11;
                }
                object = chams.C.a();
            }
            if (object == false) return false;
            chams = this;
        }
        
        if (chams.z.a() == ShaderMode.Normal) return false;
        return true;
    
    }

    public float a(Object[] objectArray) {
        return this.D.a(new Object[0]).floatValue();
    }

    public float b(Object[] objectArray) {
        return this.E.a(new Object[0]).floatValue();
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
        block40: {
            block39: {
                block38: {
                    block37: {
                        block36: {
                            long l4 = l3 = bb ^ 0x598B4F271ACFL;
                            l2 = l4 ^ 0x2E2070B4164BL;
                            l = l4 ^ 0x58391DA7D97CL;
                            callSite = ZkmStringPool.a("r", (long)-3423992479073072089L, (long)l3);
                            
                            entityType3 = entityType;
                            entityType2 = EntityTypes.PLAYER;
                            if (callSite != false) break block36;
                        
                            {
                                if (entityType3 == entityType2) return true;
                            }
                            entityType3 = entityType;
                            entityType2 = EntityTypes.END_CRYSTAL;
                        }
                        
                        if (callSite != false) break block37;
                    
                        {
                            if (entityType3 == entityType2) return true;
                        }
                        entityType3 = entityType;
                        entityType2 = EntityTypes.ITEM;
                    }
                    
                    if (callSite != false) break block38;
                
                    {
                        if (entityType3 == entityType2) return true;
                    }
                    entityType3 = entityType;
                    entityType2 = EntityTypes.ARMOR_STAND;
                }
                
                if (callSite != false) break block39;
            
                {
                    if (entityType3 == entityType2) return true;
                }
                entityType3 = entityType;
                entityType2 = EntityTypes.ITEM_FRAME;
            }
            
            if (callSite != false) break block40;
        
            {
                if (entityType3 == entityType2) return true;
                entityType3 = entityType;
            }
            entityType2 = EntityTypes.GLOW_ITEM_FRAME;
        }
        if (entityType3 == entityType2) return true;
        
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = entityType;
        bl = EntityHelper15.c(objectArray);
        if (callSite != false) return bl;
    
        {
            if (bl) return true;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = entityType;
            if (!EntityHelper15.d(objectArray)) return false;
        }
        return true;
    }

    private boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x2D5B91C6011DL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.T.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] objectArray) {
        Enum enum_;
        long l;
        block16: {
            block17: {
                Object object;
                block15: {
                    l = (Long)objectArray[0];
                    l = bb ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)-9105354856733832648L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9115037951893395427L, (long)l);
                    if (callSite == false) return (boolean)object;
                
                    {
                        if (object == false) break block15;
                        enum_ = this.z.a();
                        if (l <= 0L) break block16;
                    }
                    if (enum_ != ShaderMode.Normal) break block17;
                }
                object = false;
                return (boolean)object;
            }
            enum_ = this.S.a();
        }
        
        if (enum_ == TexMode.Off) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        Enum enum_;
        long l;
        block16: {
            block17: {
                Object object;
                block15: {
                    l = (Long)objectArray[0];
                    l = bb ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)6047521902433228918L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)6038962507851070035L, (long)l);
                    if (callSite == false) return (boolean)object;
                
                    {
                        if (object == false) break block15;
                        enum_ = this.z.a();
                        if (l <= 0L) break block16;
                    }
                    if (enum_ != ShaderMode.Normal) break block17;
                }
                object = false;
                return (boolean)object;
            }
            enum_ = this.S.a();
        }
        
        if (enum_ != TexMode.On) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                long l2 = (l = bb ^ l) ^ 0x19A4C229A1BEL;
                callSite = ZkmStringPool.a("r", (long)-1247481580642376405L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-1371824295253533141L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = this.ad.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            }
            
            if (callSite == false) return (boolean)object;
            if (object != false) break block8;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                long l2 = (l = bb ^ l) ^ 0x17C5FF0F2544L;
                callSite = ZkmStringPool.a("r", (long)7658934655798829521L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7497441642577599185L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = this.ad.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public float c(Object[] objectArray) {
        int n;
        LivingEntity livingEntity;
        block20: {
            Entity entity;
            CallSite callSite;
            long l;
            block19: {
                Chams chams;
                Entity entity2;
                block18: {
                    l = (Long)objectArray[0];
                    entity2 = (Entity)objectArray[1];
                    l = bb ^ l;
                    callSite = ZkmStringPool.a("r", (long)-3519817614454569796L, (long)l);
                    
                    chams = this;
                    if (callSite == false) break block18;
                
                    {
                        if (chams.F.a() == false) return 0.0f;
                    }
                    chams = this;
                }
                
                if (chams.z.a() == ShaderMode.Normal) {
                    return 0.0f;
                }
            
                
                entity = entity2;
                if (callSite == false) break block19;
            
                {
                    if (!(entity instanceof LivingEntity)) return 0.0f;
                }
                entity = entity2;
            }
            livingEntity = (LivingEntity)entity;
            
            n = livingEntity.hurtTime;
            if (callSite == false) return (float)n / 10.0f * this.G.a(new Object[0]).floatValue();
        
            {
                if (n > 0) break block20;
                return 0.0f;
            }
        }
        n = livingEntity.hurtTime;
        return (float)n / 10.0f * this.G.a(new Object[0]).floatValue();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean i(Object[] var1_1) {
        block27: {
            block25: {
                block26: {
                    block23: {
                        block24: {
                            var3_2 = (Long)var1_1[0];
                            var2_3 = (Entity)var1_1[1];
                            var5_4 = (var3_2 = Chams.bb ^ var3_2) ^ 87605499054307L;
                            var7_5 = ZkmStringPool.a("r", (long)984795077825876470L, (long)var3_2);
                            
                            v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)new Object[0], (long)1093488548401981105L, (long)var3_2);
                            if (var7_5 != false) break block23;
                        
                            {
                                if (v0 /* !! */  != false) break block24;
                                return false;
                            }
                        }
                        cfr_temp_0 = var2_3.distanceTo((Entity)Chams.l.player) - (float)this.A.a(new Object[0]).intValue();
                        v0 /* !! */  = (CallSite)(cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1));
                    }
                    
                    v3 = var7_5;
                    if (var3_2 >= 0L) {
                        if (v3 != false) break block25;
                    }
                    ** GOTO lbl40
                
                    {
                        if (v0 /* !! */  <= 0) break block26;
                        return false;
                    }
                }
                v0 /* !! */  = (CallSite)this.R.a();
            }
            
            v3 = var7_5;
lbl40:
            // 2 sources

            if (v3 != false) return (boolean)v0 /* !! */ ;
        
            {
                if (v0 /* !! */  != false) break block27;
                v0 /* !! */  = (CallSite)var2_3.isInvisible();
                if (var7_5 != false) return (boolean)v0 /* !! */ ;
            }
            if (v0 /* !! */  != false) {
                return false;
            }
        }
        v10 = new Object[2];
        v10[1] = var5_4;
        v10[0] = var2_3;
        v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)881137406398928899L, (long)var3_2);
        return (boolean)v0 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean j(Object[] var1_1) {
        block34: {
            block32: {
                block33: {
                    block30: {
                        block31: {
                            block28: {
                                block29: {
                                    var2_2 = (Long)var1_1[0];
                                    var4_3 = (Entity)var1_1[1];
                                    var5_4 = (var2_2 = Chams.bb ^ var2_2) ^ 22651140118054L;
                                    var7_5 = ZkmStringPool.a("r", (long)-3211089817168081101L, (long)var2_2);
                                    
                                    v0 = Chams.x;
                                    if (var7_5 != false) break block28;
                                
                                    {
                                        if (ZkmStringPool.a("\u00fd", (Object)v0, (Object)new Object[0], (long)-3320981145528895372L, (long)var2_2) != false) break block29;
                                        return false;
                                    }
                                }
                                v0 = this;
                            }
                            
                            if (var2_2 <= 0L || var7_5 != false) break block30;
                        
                            {
                                if (v0.z.a() == ShaderMode.Shader) break block31;
                                return false;
                            }
                        }
                        v0 = this;
                    }
                    
                    v5 /* !! */  = v0.B.a();
                    v6 = var7_5;
                    if (var2_2 >= 0L) {
                        if (v6 != false) break block32;
                    }
                    ** GOTO lbl53
                
                    {
                        if (!v5 /* !! */ ) break block33;
                        return false;
                    }
                }
                v5 /* !! */  = this.R.a();
            }
            
            v6 = var7_5;
lbl53:
            // 2 sources

            if (v6 != false) return v5 /* !! */ ;
        
            {
                if (v5 /* !! */ ) break block34;
                v5 /* !! */  = var4_3.isInvisible();
                if (var7_5 != false) return v5 /* !! */ ;
            }
            if (v5 /* !! */ ) {
                return false;
            }
        }
        v13 = new Object[2];
        v13[1] = var5_4;
        v13[0] = var4_3;
        v5 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-3242812760836782394L, (long)var2_2);
        return v5 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean k(Object[] var1_1) {
        block145: {
            block146: {
                block136: {
                    block137: {
                        block144: {
                            block142: {
                                block143: {
                                    block140: {
                                        block141: {
                                            block139: {
                                                block138: {
                                                    block134: {
                                                        block135: {
                                                            block132: {
                                                                block133: {
                                                                    block130: {
                                                                        block131: {
                                                                            block128: {
                                                                                block129: {
                                                                                    block118: {
                                                                                        block119: {
                                                                                            block120: {
                                                                                                block126: {
                                                                                                    block127: {
                                                                                                        block124: {
                                                                                                            block125: {
                                                                                                                block122: {
                                                                                                                    block123: {
                                                                                                                        block147: {
                                                                                                                            block121: {
                                                                                                                                var4_2 = (Entity)var1_1[0];
                                                                                                                                var2_3 = (Long)var1_1[1];
                                                                                                                                v0 = var2_3 = Chams.bb ^ var2_3;
                                                                                                                                var5_4 = v0 ^ 11281630334210L;
                                                                                                                                var7_5 = v0 ^ 67152458079178L;
                                                                                                                                var9_6 = v0 ^ 58126340925214L;
                                                                                                                                var11_7 = v0 ^ 92562930278337L;
                                                                                                                                var13_8 = v0 ^ 129550152463203L;
                                                                                                                                var15_9 = ZkmStringPool.a("r", (long)856987892170708920L, (long)var2_3);
                                                                                                                                
                                                                                                                                v1 = this.H.a();
                                                                                                                                if (var15_9 != false) break block118;
                                                                                                                            
                                                                                                                                {
                                                                                                                                    if (!v1) break block119;
                                                                                                                                    if (!(var4_2 instanceof Player)) break block120;
                                                                                                                                }
                                                                                                                                var16_10 = (Player)var4_2;
                                                                                                                                
                                                                                                                                if (var4_2 != Chams.l.player) break block121;
                                                                                                                            
                                                                                                                                {
                                                                                                                                    if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)676325132084257023L, (long)var2_3) != false) break block121;
                                                                                                                                }
                                                                                                                                v10 /* !! */  = Chams.l.options.getCameraType().isFirstPerson();
                                                                                                                                v11 = var15_9;
                                                                                                                                if (var2_3 < 0L) ** GOTO lbl61
                                                                                                                                if (v11 == false) {
                                                                                                                                    if (v10 /* !! */ ) {
                                                                                                                                        return false;
                                                                                                                                    } else {
                                                                                                                                        ** GOTO lbl52
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                break block147;
                                                                                                                            }
                                                                                                                            v12 = new Object[2];
                                                                                                                            v12[1] = var5_4;
                                                                                                                            v12[0] = var16_10;
                                                                                                                            v10 /* !! */  = ZkmStringPool.a("r", (Object)v12, (long)824309095054140063L, (long)var2_3);
                                                                                                                        }
                                                                                                                        
                                                                                                                        v11 = var15_9;
lbl61:
                                                                                                                        // 2 sources

                                                                                                                        if (var2_3 > 0L) {
                                                                                                                            if (v11 != false) break block122;
                                                                                                                        }
                                                                                                                        ** GOTO lbl81
                                                                                                                    
                                                                                                                        {
                                                                                                                            if (!v10 /* !! */ ) break block123;
                                                                                                                            return false;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v15 = new Object[2];
                                                                                                                    v15[1] = var13_8;
                                                                                                                    v15[0] = EntityTypes.PLAYER;
                                                                                                                    v10 /* !! */  = this.T.i(v15);
                                                                                                                }
                                                                                                                
                                                                                                                v11 = var15_9;
lbl81:
                                                                                                                // 2 sources

                                                                                                                if (var2_3 >= 0L) {
                                                                                                                    if (v11 != false) break block124;
                                                                                                                }
                                                                                                                ** GOTO lbl101
                                                                                                            
                                                                                                                {
                                                                                                                    if (v10 /* !! */ ) break block125;
                                                                                                                    return false;
                                                                                                                }
                                                                                                            }
                                                                                                            v18 = new Object[2];
                                                                                                            v18[1] = var9_6;
                                                                                                            v18[0] = var4_2;
                                                                                                            v10 /* !! */  = ZkmStringPool.a("r", (Object)v18, (long)817593288454832125L, (long)var2_3);
                                                                                                        }
                                                                                                        
                                                                                                        v11 = var15_9;
lbl101:
                                                                                                        // 2 sources

                                                                                                        if (var2_3 >= 0L) {
                                                                                                            if (v11 != false) break block126;
                                                                                                        }
                                                                                                        ** GOTO lbl117
                                                                                                    
                                                                                                        {
                                                                                                            if (!v10 /* !! */ ) break block127;
                                                                                                            return this.J.a();
                                                                                                        }
                                                                                                    }
                                                                                                    v10 /* !! */  = ClientComponent138.a(new Object[]{var4_2});
                                                                                                }
                                                                                                
                                                                                                v11 = var15_9;
lbl117:
                                                                                                // 2 sources

                                                                                                if (v11 != false) return v10 /* !! */ ;
                                                                                            
                                                                                                {
                                                                                                    if (v10 /* !! */  == false) return true;
                                                                                                    return this.K.a();
                                                                                                }
                                                                                            }
                                                                                            v23 = new Object[2];
                                                                                            v23[1] = var13_8;
                                                                                            v23[0] = var4_2.getType();
                                                                                            return this.T.i(v23);
                                                                                        }
                                                                                        v1 = var4_2 instanceof EndCrystal;
                                                                                    }
                                                                                    
                                                                                    v24 = var15_9;
                                                                                    if (var2_3 > 0L) {
                                                                                        if (v24 != false) break block128;
                                                                                    }
                                                                                    ** GOTO lbl153
                                                                                
                                                                                    {
                                                                                        if (!v1) break block129;
                                                                                        return this.N.a();
                                                                                    }
                                                                                }
                                                                                v1 = var4_2 instanceof ItemEntity;
                                                                            }
                                                                            
                                                                            v24 = var15_9;
lbl153:
                                                                            // 2 sources

                                                                            if (var2_3 > 0L) {
                                                                                if (v24 != false) break block130;
                                                                            }
                                                                            ** GOTO lbl169
                                                                        
                                                                            {
                                                                                if (!v1) break block131;
                                                                                return this.O.a();
                                                                            }
                                                                        }
                                                                        v1 = var4_2 instanceof ArmorStand;
                                                                    }
                                                                    
                                                                    v24 = var15_9;
lbl169:
                                                                    // 2 sources

                                                                    if (var2_3 >= 0L) {
                                                                        if (v24 != false) break block132;
                                                                    }
                                                                    ** GOTO lbl185
                                                                
                                                                    {
                                                                        if (!v1) break block133;
                                                                        return this.P.a();
                                                                    }
                                                                }
                                                                v1 = var4_2 instanceof ItemFrame;
                                                            }
                                                            
                                                            v24 = var15_9;
lbl185:
                                                            // 2 sources

                                                            if (var2_3 > 0L) {
                                                                if (v24 != false) break block134;
                                                            }
                                                            ** GOTO lbl201
                                                        
                                                            {
                                                                if (!v1) break block135;
                                                                return this.Q.a();
                                                            }
                                                        }
                                                        v1 = var4_2 instanceof Player;
                                                    }
                                                    
                                                    v24 = var15_9;
lbl201:
                                                    // 2 sources

                                                    if (var2_3 >= 0L) {
                                                        if (v24 != false) break block136;
                                                        if (!v1) break block137;
                                                    }
                                                    ** GOTO lbl302
                                                
                                                    var16_11 = (Player)var4_2;
                                                    
                                                    if (var4_2 != Chams.l.player) break block138;
                                                
                                                    {
                                                        v39 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)676325132084257023L, (long)var2_3);
                                                        if (var15_9 != false) break block139;
                                                        if (v39 /* !! */  != false) break block138;
                                                    }
                                                    v39 /* !! */  = (CallSite)Chams.l.options.getCameraType().isFirstPerson();
                                                    v40 = var15_9;
                                                    if (var2_3 <= 0L) ** GOTO lbl245
                                                    if (v40 == false) {
                                                        if (v39 /* !! */  != false) {
                                                            return false;
                                                        } else {
                                                            ** GOTO lbl236
                                                        }
                                                    }
                                                    break block139;
                                                }
                                                v41 = new Object[2];
                                                v41[1] = var5_4;
                                                v41[0] = var16_11;
                                                v39 /* !! */  = ZkmStringPool.a("r", (Object)v41, (long)824309095054140063L, (long)var2_3);
                                            }
                                            
                                            v40 = var15_9;
lbl245:
                                            // 2 sources

                                            if (var2_3 >= 0L) {
                                                if (v40 != false) break block140;
                                            }
                                            ** GOTO lbl265
                                        
                                            {
                                                if (v39 /* !! */  == false) break block141;
                                                return false;
                                            }
                                        }
                                        v44 = new Object[2];
                                        v44[1] = var9_6;
                                        v44[0] = var4_2;
                                        v39 /* !! */  = ZkmStringPool.a("r", (Object)v44, (long)817593288454832125L, (long)var2_3);
                                    }
                                    
                                    v40 = var15_9;
lbl265:
                                    // 2 sources

                                    if (var2_3 > 0L) {
                                        if (v40 != false) break block142;
                                    }
                                    ** GOTO lbl281
                                
                                    {
                                        if (v39 /* !! */  == false) break block143;
                                        return this.J.a();
                                    }
                                }
                                v39 /* !! */  = (CallSite)ClientComponent138.a(new Object[]{var4_2});
                            }
                            
                            v40 = var15_9;
lbl281:
                            // 2 sources

                            if (v40 != false) return (boolean)v39 /* !! */ ;
                        
                            {
                                if (v39 /* !! */  == false) break block144;
                                return this.K.a();
                            }
                        }
                        v39 /* !! */  = (CallSite)this.I.a();
                        return (boolean)v39 /* !! */ ;
                    }
                    v49 = new Object[2];
                    v49[1] = var11_7;
                    v49[0] = var4_2;
                    v1 = EntityHelper15.a(v49);
                }
                
                v24 = var15_9;
lbl302:
                // 2 sources

                if (var2_3 > 0L) {
                    if (v24 != false) break block145;
                }
                ** GOTO lbl322
            
                {
                    if (!v1) break block146;
                    return this.L.a();
                }
            }
            v52 = new Object[2];
            v52[1] = var7_5;
            v52[0] = var4_2;
            v1 = EntityHelper15.b(v52);
        }
        
        v24 = var15_9;
lbl322:
        // 2 sources

        if (v24 != false) return v1;
    
        {
            if (v1 == false) return false;
            return this.M.a();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent79 a(Object[] var1_1) {
        block56: {
            block57: {
                block53: {
                    block54: {
                        block55: {
                            block51: {
                                block52: {
                                    block49: {
                                        block50: {
                                            block47: {
                                                block48: {
                                                    block45: {
                                                        block46: {
                                                            var3_2 = (Long)var1_1[0];
                                                            var2_3 = (Entity)var1_1[1];
                                                            v0 = var3_2 = Chams.bb ^ var3_2;
                                                            var5_4 = v0 ^ 50005020997766L;
                                                            var7_5 = v0 ^ 40355547087954L;
                                                            var9_6 = v0 ^ 75071355862157L;
                                                            var11_7 = ZkmStringPool.a("r", (long)-6193167258293460586L, (long)var3_2);
                                                            
                                                            v1 = var2_3 instanceof EndCrystal;
                                                            if (var11_7 == false) break block45;
                                                        
                                                            {
                                                                if (!v1) break block46;
                                                                return this.Z.a((Object[])new Object[0]).b;
                                                            }
                                                        }
                                                        v1 = var2_3 instanceof ItemEntity;
                                                    }
                                                    
                                                    v4 = var11_7;
                                                    if (var3_2 >= 0L) {
                                                        if (v4 == false) break block47;
                                                    }
                                                    ** GOTO lbl42
                                                
                                                    {
                                                        if (!v1) break block48;
                                                        return this.aa.a((Object[])new Object[0]).b;
                                                    }
                                                }
                                                v1 = var2_3 instanceof ArmorStand;
                                            }
                                            
                                            v4 = var11_7;
lbl42:
                                            // 2 sources

                                            if (var3_2 >= 0L) {
                                                if (v4 == false) break block49;
                                            }
                                            ** GOTO lbl58
                                        
                                            {
                                                if (!v1) break block50;
                                                return this.ab.a((Object[])new Object[0]).b;
                                            }
                                        }
                                        v1 = var2_3 instanceof ItemFrame;
                                    }
                                    
                                    v4 = var11_7;
lbl58:
                                    // 2 sources

                                    if (var3_2 >= 0L) {
                                        if (v4 == false) break block51;
                                    }
                                    ** GOTO lbl74
                                
                                    {
                                        if (!v1) break block52;
                                        return this.ac.a((Object[])new Object[0]).b;
                                    }
                                }
                                v1 = var2_3 instanceof Player;
                            }
                            
                            v4 = var11_7;
lbl74:
                            // 2 sources

                            if (var3_2 >= 0L) {
                                if (v4 == false) break block53;
                            }
                            ** GOTO lbl115
                        
                            {
                                if (!v1) break block54;
                                v15 = new Object[2];
                                v15[1] = var7_5;
                                v15[0] = var2_3;
                                v16 /* !! */  = ZkmStringPool.a("r", (Object)v15, (long)-6335231337255117647L, (long)var3_2);
                                if (var3_2 < 0L || var11_7 == false) break block55;
                            }
                            if (v16 /* !! */  != false) {
                                return this.V.a((Object[])new Object[0]).b;
                            }
                            v16 /* !! */  = (CallSite)ClientComponent138.a(new Object[]{var2_3});
                        }
                        
                        if (v16 /* !! */  == false) return this.U.a((Object[])new Object[0]).b;
                        return this.W.a((Object[])new Object[0]).b;
                    
                    }
                    v18 = new Object[2];
                    v18[1] = var9_6;
                    v18[0] = var2_3;
                    v1 = EntityHelper15.a(v18);
                }
                
                if (var3_2 < 0L) break block56;
                v4 = var11_7;
lbl115:
                // 2 sources

                if (v4 == false) break block56;
            
                {
                    if (!v1) break block57;
                    return this.X.a((Object[])new Object[0]).b;
                }
            }
            v21 = new Object[2];
            v21[1] = var5_4;
            v21[0] = var2_3;
            v1 = EntityHelper15.b(v21);
        }
        
        if (v1 == false) return this.X.a((Object[])new Object[0]).b;
        return this.Y.a((Object[])new Object[0]).b;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] var1_1) {
        block206: {
            block207: {
                block204: {
                    block205: {
                        block202: {
                            block203: {
                                block200: {
                                    block201: {
                                        block198: {
                                            block199: {
                                                block196: {
                                                    block197: {
                                                        block194: {
                                                            block195: {
                                                                block192: {
                                                                    block193: {
                                                                        block166: {
                                                                            block191: {
                                                                                block189: {
                                                                                    block190: {
                                                                                        block187: {
                                                                                            block188: {
                                                                                                block185: {
                                                                                                    block186: {
                                                                                                        block183: {
                                                                                                            block184: {
                                                                                                                block181: {
                                                                                                                    block182: {
                                                                                                                        block179: {
                                                                                                                            block167: {
                                                                                                                                block180: {
                                                                                                                                    block164: {
                                                                                                                                        block165: {
                                                                                                                                            block163: {
                                                                                                                                                var2_2 = (Long)var1_1[0];
                                                                                                                                                v0 = var2_2 = Chams.bb ^ var2_2;
                                                                                                                                                var4_3 = v0 ^ 140319369630780L;
                                                                                                                                                var6_4 = v0 ^ 10478835030795L;
                                                                                                                                                var9_5 = new ArrayList<ClientColorBindingImpl>();
                                                                                                                                                var8_6 = ZkmStringPool.a("r", (long)5812207503370312498L, (long)var2_2);
                                                                                                                                                
                                                                                                                                                v1 = this;
                                                                                                                                                if (var8_6 == false) break block163;
                                                                                                                                            
                                                                                                                                                {
                                                                                                                                                    if (ZkmStringPool.a("\u00fd", (Object)v1, (Object)new Object[0], (long)5803647507507411223L, (long)var2_2) == false) return var9_5;
                                                                                                                                                }
                                                                                                                                                v1 = this;
                                                                                                                                            }
                                                                                                                                            
                                                                                                                                            if (var2_2 <= 0L || var8_6 == false) break block164;
                                                                                                                                        
                                                                                                                                            {
                                                                                                                                                if (v1.z.a() != ShaderMode.Normal) break block165;
                                                                                                                                                return var9_5;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        v1 = this;
                                                                                                                                    }
                                                                                                                                    
                                                                                                                                    v6 /* !! */  = v1.H.a();
                                                                                                                                    v7 = var8_6;
                                                                                                                                    if (var2_2 <= 0L) ** GOTO lbl363
                                                                                                                                    if (v7 == false) break block166;
                                                                                                                                    if (v6 /* !! */ ) {
                                                                                                                                    }
                                                                                                                                    ** GOTO lbl356
                                                                                                                                
                                                                                                                                    var10_7 = false;
                                                                                                                                    var11_8 = false;
                                                                                                                                    var12_9 = false;
                                                                                                                                    var13_10 = false;
                                                                                                                                    var14_11 = false;
                                                                                                                                    var15_12 = false;
                                                                                                                                    var16_13 = false;
                                                                                                                                    for (EntityType var18_15 : this.T.b(new Object[0])) {
                                                                                                                                        block169: {
                                                                                                                                            block170: {
                                                                                                                                                block178: {
                                                                                                                                                    block177: {
                                                                                                                                                        block176: {
                                                                                                                                                            block175: {
                                                                                                                                                                block174: {
                                                                                                                                                                    block173: {
                                                                                                                                                                        block172: {
                                                                                                                                                                            block171: {
                                                                                                                                                                                block168: {
                                                                                                                                                                                    
                                                                                                                                                                                    if (var8_6 == false) break block167;
                                                                                                                                                                                
                                                                                                                                                                                    {
                                                                                                                                                                                        v11 = var18_15;
                                                                                                                                                                                        v12 = EntityTypes.PLAYER;
                                                                                                                                                                                        v13 = var8_6;
                                                                                                                                                                                        if (var2_2 < 0L) ** GOTO lbl79
                                                                                                                                                                                        if (v13 == false) break block168;
                                                                                                                                                                                    }
                                                                                                                                                                                    if (v11 != v12) ** GOTO lbl71
                                                                                                                                                                                    var10_7 = true;
                                                                                                                                                                                    
                                                                                                                                                                                    v14 = var8_6;
                                                                                                                                                                                    if (var2_2 < 0L) break block169;
                                                                                                                                                                                    if (v14 != false) break block170;
lbl71:
                                                                                                                                                                                    // 2 sources

                                                                                                                                                                                    v11 = var18_15;
                                                                                                                                                                                    v12 = EntityTypes.END_CRYSTAL;
                                                                                                                                                                                
                                                                                                                                                                                }
                                                                                                                                                                                
                                                                                                                                                                                v13 = var8_6;
lbl79:
                                                                                                                                                                                // 2 sources

                                                                                                                                                                                if (var2_2 <= 0L) ** GOTO lbl99
                                                                                                                                                                                if (v13 == false) break block171;
                                                                                                                                                                                if (v11 == v12) {
                                                                                                                                                                                }
                                                                                                                                                                                ** GOTO lbl91
                                                                                                                                                                            
                                                                                                                                                                                var13_10 = true;
                                                                                                                                                                                
                                                                                                                                                                                v14 = var8_6;
                                                                                                                                                                                if (var2_2 < 0L) break block169;
                                                                                                                                                                                if (v14 != false) break block170;
lbl91:
                                                                                                                                                                                // 2 sources

                                                                                                                                                                                v11 = var18_15;
                                                                                                                                                                                v12 = EntityTypes.ITEM;
                                                                                                                                                                            
                                                                                                                                                                            }
                                                                                                                                                                            
                                                                                                                                                                            v13 = var8_6;
lbl99:
                                                                                                                                                                            // 2 sources

                                                                                                                                                                            if (var2_2 <= 0L) ** GOTO lbl119
                                                                                                                                                                            if (v13 == false) break block172;
                                                                                                                                                                            if (v11 == v12) {
                                                                                                                                                                            }
                                                                                                                                                                            ** GOTO lbl111
                                                                                                                                                                        
                                                                                                                                                                            var14_11 = true;
                                                                                                                                                                            
                                                                                                                                                                            v14 = var8_6;
                                                                                                                                                                            if (var2_2 < 0L) break block169;
                                                                                                                                                                            if (v14 != false) break block170;
lbl111:
                                                                                                                                                                            // 2 sources

                                                                                                                                                                            v11 = var18_15;
                                                                                                                                                                            v12 = EntityTypes.ARMOR_STAND;
                                                                                                                                                                        
                                                                                                                                                                        }
                                                                                                                                                                        
                                                                                                                                                                        v13 = var8_6;
lbl119:
                                                                                                                                                                        // 2 sources

                                                                                                                                                                        if (var2_2 < 0L) ** GOTO lbl139
                                                                                                                                                                        if (v13 == false) break block173;
                                                                                                                                                                        if (v11 == v12) {
                                                                                                                                                                        }
                                                                                                                                                                        ** GOTO lbl131
                                                                                                                                                                    
                                                                                                                                                                        var15_12 = true;
                                                                                                                                                                        
                                                                                                                                                                        v14 = var8_6;
                                                                                                                                                                        if (var2_2 < 0L) break block169;
                                                                                                                                                                        if (v14 != false) break block170;
lbl131:
                                                                                                                                                                        // 2 sources

                                                                                                                                                                        v11 = var18_15;
                                                                                                                                                                        v12 = EntityTypes.ITEM_FRAME;
                                                                                                                                                                    
                                                                                                                                                                    }
                                                                                                                                                                    
                                                                                                                                                                    v13 = var8_6;
lbl139:
                                                                                                                                                                    // 2 sources

                                                                                                                                                                    if (v13 == false) break block174;
                                                                                                                                                                
                                                                                                                                                                    {
                                                                                                                                                                        if (v11 == v12) break block175;
                                                                                                                                                                        v11 = var18_15;
                                                                                                                                                                        if (var2_2 < 0L) break block176;
                                                                                                                                                                    }
                                                                                                                                                                    v12 = EntityTypes.GLOW_ITEM_FRAME;
                                                                                                                                                                }
                                                                                                                                                                if (v11 != v12) ** GOTO lbl161
                                                                                                                                                            }
                                                                                                                                                            var16_13 = true;
                                                                                                                                                            
                                                                                                                                                            v14 = var8_6;
                                                                                                                                                            if (var2_2 <= 0L) break block169;
                                                                                                                                                            if (v14 != false) break block170;
lbl161:
                                                                                                                                                            // 2 sources

                                                                                                                                                            v11 = var18_15;
                                                                                                                                                        
                                                                                                                                                        }
                                                                                                                                                        
                                                                                                                                                        v26 = new Object[2];
                                                                                                                                                        v26[1] = var6_4;
                                                                                                                                                        v26[0] = v11;
                                                                                                                                                        v27 = EntityHelper15.c(v26);
                                                                                                                                                        v28 = var8_6;
                                                                                                                                                        if (var2_2 <= 0L) ** GOTO lbl196
                                                                                                                                                        if (v28 == false) break block177;
                                                                                                                                                        if (v27) {
                                                                                                                                                        }
                                                                                                                                                        ** GOTO lbl185
                                                                                                                                                    
                                                                                                                                                        var11_8 = true;
                                                                                                                                                        
                                                                                                                                                        v14 = var8_6;
                                                                                                                                                        if (var2_2 < 0L) break block169;
                                                                                                                                                        if (v14 != false) break block170;
lbl185:
                                                                                                                                                        // 2 sources

                                                                                                                                                        v30 = new Object[2];
                                                                                                                                                        v30[1] = var4_3;
                                                                                                                                                        v30[0] = var18_15;
                                                                                                                                                        v27 = EntityHelper15.d(v30);
                                                                                                                                                    
                                                                                                                                                    }
                                                                                                                                                    
                                                                                                                                                    v28 = var8_6;
lbl196:
                                                                                                                                                    // 2 sources

                                                                                                                                                    if (v28 == false) break block178;
                                                                                                                                                    if (!v27) break block170;
                                                                                                                                                
                                                                                                                                                    v27 = true;
                                                                                                                                                }
                                                                                                                                                var12_9 = v27;
                                                                                                                                            }
                                                                                                                                            v14 = var8_6;
                                                                                                                                        }
                                                                                                                                        if (v14 != false) continue;
                                                                                                                                    }
                                                                                                                                    
                                                                                                                                    v33 = var10_7;
                                                                                                                                    v34 = var8_6;
                                                                                                                                    if (var2_2 > 0L) {
                                                                                                                                        if (v34 == false) break block179;
                                                                                                                                    }
                                                                                                                                    ** GOTO lbl257
                                                                                                                                
                                                                                                                                    {
                                                                                                                                        if (!v33) break block167;
                                                                                                                                        var9_5.add(this.U);
                                                                                                                                        v33 = this.J.a();
                                                                                                                                        v34 = var8_6;
                                                                                                                                        if (var2_2 <= 0L) ** GOTO lbl240
                                                                                                                                        if (v34 == false) break block180;
                                                                                                                                    }
                                                                                                                                    if (v33) {
                                                                                                                                        var9_5.add(this.V);
                                                                                                                                    }
                                                                                                                                    v33 = this.K.a();
                                                                                                                                }
                                                                                                                                
                                                                                                                                v34 = var8_6;
lbl240:
                                                                                                                                // 2 sources

                                                                                                                                if (var2_2 >= 0L) {
                                                                                                                                    if (v34 == false) break block179;
                                                                                                                                }
                                                                                                                                ** GOTO lbl257
                                                                                                                            
                                                                                                                                {
                                                                                                                                    if (!v33) break block167;
                                                                                                                                }
                                                                                                                                var9_5.add(this.W);
                                                                                                                            }
                                                                                                                            v33 = var11_8;
                                                                                                                        }
                                                                                                                        
                                                                                                                        v34 = var8_6;
lbl257:
                                                                                                                        // 3 sources

                                                                                                                        if (var2_2 >= 0L) {
                                                                                                                            if (v34 == false) break block181;
                                                                                                                        }
                                                                                                                        ** GOTO lbl274
                                                                                                                    
                                                                                                                        {
                                                                                                                            if (!v33) break block182;
                                                                                                                        }
                                                                                                                        var9_5.add(this.X);
                                                                                                                    }
                                                                                                                    v33 = var12_9;
                                                                                                                }
                                                                                                                
                                                                                                                v34 = var8_6;
lbl274:
                                                                                                                // 2 sources

                                                                                                                if (var2_2 >= 0L) {
                                                                                                                    if (v34 == false) break block183;
                                                                                                                }
                                                                                                                ** GOTO lbl291
                                                                                                            
                                                                                                                {
                                                                                                                    if (!v33) break block184;
                                                                                                                }
                                                                                                                var9_5.add(this.Y);
                                                                                                            }
                                                                                                            v33 = var13_10;
                                                                                                        }
                                                                                                        
                                                                                                        v34 = var8_6;
lbl291:
                                                                                                        // 2 sources

                                                                                                        if (var2_2 >= 0L) {
                                                                                                            if (v34 == false) break block185;
                                                                                                        }
                                                                                                        ** GOTO lbl308
                                                                                                    
                                                                                                        {
                                                                                                            if (!v33) break block186;
                                                                                                        }
                                                                                                        var9_5.add(this.Z);
                                                                                                    }
                                                                                                    v33 = var14_11;
                                                                                                }
                                                                                                
                                                                                                v34 = var8_6;
lbl308:
                                                                                                // 2 sources

                                                                                                if (var2_2 >= 0L) {
                                                                                                    if (v34 == false) break block187;
                                                                                                }
                                                                                                ** GOTO lbl325
                                                                                            
                                                                                                {
                                                                                                    if (!v33) break block188;
                                                                                                }
                                                                                                var9_5.add(this.aa);
                                                                                            }
                                                                                            v33 = var15_12;
                                                                                        }
                                                                                        
                                                                                        v34 = var8_6;
lbl325:
                                                                                        // 2 sources

                                                                                        if (var2_2 > 0L) {
                                                                                            if (v34 == false) break block189;
                                                                                        }
                                                                                        ** GOTO lbl342
                                                                                    
                                                                                        {
                                                                                            if (!v33) break block190;
                                                                                        }
                                                                                        var9_5.add(this.ab);
                                                                                    }
                                                                                    v33 = var16_13;
                                                                                }
                                                                                
                                                                                v34 = var8_6;
lbl342:
                                                                                // 2 sources

                                                                                if (v34 == false) break block191;
                                                                            
                                                                                {
                                                                                    if (!v33) break block191;
                                                                                }
                                                                                v33 = var9_5.add(this.ac);
                                                                            }
                                                                            
                                                                            v6 /* !! */  = var8_6;
                                                                            if (var2_2 <= 0L) break block166;
                                                                            if (v6 /* !! */  != false) return var9_5;
lbl356:
                                                                            // 2 sources

                                                                            v6 /* !! */  = this.I.a();
                                                                        
                                                                        }
                                                                        
                                                                        v7 = var8_6;
lbl363:
                                                                        // 2 sources

                                                                        if (var2_2 >= 0L) {
                                                                            if (v7 == false) break block192;
                                                                        }
                                                                        ** GOTO lbl380
                                                                    
                                                                        {
                                                                            if (!v6 /* !! */ ) break block193;
                                                                        }
                                                                        var9_5.add(this.U);
                                                                    }
                                                                    v6 /* !! */  = this.J.a();
                                                                }
                                                                
                                                                v7 = var8_6;
lbl380:
                                                                // 2 sources

                                                                if (var2_2 >= 0L) {
                                                                    if (v7 == false) break block194;
                                                                }
                                                                ** GOTO lbl397
                                                            
                                                                {
                                                                    if (!v6 /* !! */ ) break block195;
                                                                }
                                                                var9_5.add(this.V);
                                                            }
                                                            v6 /* !! */  = this.K.a();
                                                        }
                                                        
                                                        v7 = var8_6;
lbl397:
                                                        // 2 sources

                                                        if (var2_2 > 0L) {
                                                            if (v7 == false) break block196;
                                                        }
                                                        ** GOTO lbl414
                                                    
                                                        {
                                                            if (!v6 /* !! */ ) break block197;
                                                        }
                                                        var9_5.add(this.W);
                                                    }
                                                    v6 /* !! */  = this.L.a();
                                                }
                                                
                                                v7 = var8_6;
lbl414:
                                                // 2 sources

                                                if (var2_2 > 0L) {
                                                    if (v7 == false) break block198;
                                                }
                                                ** GOTO lbl431
                                            
                                                {
                                                    if (!v6 /* !! */ ) break block199;
                                                }
                                                var9_5.add(this.X);
                                            }
                                            v6 /* !! */  = this.M.a();
                                        }
                                        
                                        v7 = var8_6;
lbl431:
                                        // 2 sources

                                        if (var2_2 >= 0L) {
                                            if (v7 == false) break block200;
                                        }
                                        ** GOTO lbl448
                                    
                                        {
                                            if (!v6 /* !! */ ) break block201;
                                        }
                                        var9_5.add(this.Y);
                                    }
                                    v6 /* !! */  = this.N.a();
                                }
                                
                                v7 = var8_6;
lbl448:
                                // 2 sources

                                if (var2_2 >= 0L) {
                                    if (v7 == false) break block202;
                                }
                                ** GOTO lbl465
                            
                                {
                                    if (!v6 /* !! */ ) break block203;
                                }
                                var9_5.add(this.Z);
                            }
                            v6 /* !! */  = this.O.a();
                        }
                        
                        v7 = var8_6;
lbl465:
                        // 2 sources

                        if (var2_2 >= 0L) {
                            if (v7 == false) break block204;
                        }
                        ** GOTO lbl482
                    
                        {
                            if (!v6 /* !! */ ) break block205;
                        }
                        var9_5.add(this.aa);
                    }
                    v6 /* !! */  = this.P.a();
                }
                
                v7 = var8_6;
lbl482:
                // 2 sources

                if (var2_2 > 0L) {
                    if (v7 == false) break block206;
                }
                ** GOTO lbl499
            
                {
                    if (!v6 /* !! */ ) break block207;
                }
                var9_5.add(this.ab);
            }
            v6 /* !! */  = this.Q.a();
        }
        
        v7 = var8_6;
lbl499:
        // 2 sources

        if (v7 == false) return var9_5;
    
        {
            if (v6 /* !! */  == false) return var9_5;
        }
        v6 /* !! */  = var9_5.add(this.ac);
        return var9_5;
    }

    @Override
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x77F1187833C1L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Iterator iterator = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5897469667842272885L, (long)l).iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-5809378482974493892L, (long)l);
        while (iterator.hasNext()) {
            ClientColorBindingImpl clientColorBindingImpl = (ClientColorBindingImpl)iterator.next();
            
            boolean bl;
            
            bl = clientColorBindingImpl.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        
            if (bl) continue;
        
            return true;
        }
        return false;
    }

    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x78FF095193DAL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Iterator iterator = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)1025964862808224144L, (long)l).iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)1115764619490120487L, (long)l);
        while (iterator.hasNext()) {
            ClientColorBindingImpl clientColorBindingImpl = (ClientColorBindingImpl)iterator.next();
            
            boolean bl;
            
            bl = clientColorBindingImpl.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        
            if (!bl) continue;
        
            return true;
        }
        return false;
    }

    static {
        bb = 105245512224429L;
        fb = new HashMap(13);
        x = new Chams();
        y = false;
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

