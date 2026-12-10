/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.entity.monster.warden.Warden
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.PlayersLivingMode;
import dev.boze.client.mixin.LimbAnimatorAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.OptionBaseSubclass7;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.utils.EntityHelper15;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TextComponent1
implements ClientAccessor2,
MinecraftAccessor {
    public final ToggleOption a;
    public final ToggleOption b;
    private final ValueSetting2 c;
    public final ToggleOption d;
    public final ModeOption e;
    private final ToggleOption f;
    public final ToggleOption g;
    private final ValueSetting4 h;
    private final ToggleOption i;
    private final ToggleOption j;
    private final ToggleOption k;
    private final ToggleOption m;
    public final ToggleOption n;
    public final ToggleOption o;
    private final ToggleOption p;
    public final ValueSetting2 q;
    private final ValueSetting4 r;
    private final ToggleOption s;
    private final ToggleOption t;
    private final ToggleOption u;
    private final ToggleOption v;
    private final ToggleOption w;
    private final OptionBaseSubclass7 x;
    private final ValueSetting7 y;
    public final ConcurrentHashMap z;
    private static final long A = 41211064202463L;
    private static final Map D = new HashMap(13);

    public TextComponent1() {
        long l;
        long l2 = l = A ^ 0x648FCCB29A48L;
        long l3 = l2 ^ 0x6BE6FE5558B8L;
        long l4 = l2 ^ 0xF5473416F4L;
        long l5 = l2 ^ 0x74768EED344BL;
        long l6 = l2 ^ 0x4001B5D303AEL;
        this.a = new ToggleOption("Wardens", false, "Don't render wardens");
        this.b = new ToggleOption("CancelPackets", false, l5, "Cancel packets for warden spawns\nNote: This will cancel all warden spawns, not just rendering, you'll need to re-join the game with this off to see wardens again", (OptionBase)this.a);
        this.c = new ValueSetting2("MaxDistance", 0, 0, 100, 1, "Max distance to render wardens", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = A ^ 0x7696FCCFC257L;
                    CallSite callSite = ZkmStringPool.a("r", (long)8183216403383061499L, (long)l);
                    
                    bl = this.b.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.a, l3);
        this.d = new ToggleOption("Dying", false, "Don't render dying entities");
        this.e = new ModeOption("InsideEntities", PlayersLivingMode.Off, "Don't render entities inside camera");
        this.f = new ToggleOption("NoLimbInterp", false, "Don't interpolate limbs");
        this.g = new ToggleOption("ForceSneak", false, "Make all players sneak");
        this.h = new ValueSetting4("Armor", "Options for not rendering armor pieces");
        this.i = new ToggleOption("Head", false, l5, "Don't render head armor", (OptionBase)this.h);
        this.j = new ToggleOption("Chest", false, l5, "Don't render chest armor", (OptionBase)this.h);
        this.k = new ToggleOption("Legs", false, l5, "Don't render leg armor", (OptionBase)this.h);
        this.m = new ToggleOption("Feet", false, l5, "Don't render foot armor", (OptionBase)this.h);
        this.n = new ToggleOption("Trim", false, l5, "Don't render armor trims", (OptionBase)this.h);
        this.o = new ToggleOption("TrueSight", false, "Show invisible entities");
        this.p = new ToggleOption("DroppedItems", false, "Don't render dropped items");
        this.q = new ValueSetting2("DroppedDelay", 0, 0, 100, 1, "Delay dropped item death by this many ticks", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = A ^ 0x69D74C7112FCL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6828722882559681712L, (long)l);
                    
                    bl = this.p.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.r = new ValueSetting4("NoTexture", "Don't render the textures for selected entities");
        this.s = new ToggleOption("Custom", false, l5, "Manually pick which entities to hide textures for by type instead of the group toggles\n'.set norender notextureentities add <entity>' - Add an entity\n'.set norender notextureentities del <entity>' - Remove an entity\n'.set norender notextureentities list' - List entities\n'.set norender notextureentities clear' - Clear entities\n", (OptionBase)this.r);
        this.t = new ToggleOption("Players", false, "Don't render the textures for players", l6, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = A ^ 0x3B14565AA057L;
                    CallSite callSite = ZkmStringPool.a("r", (long)1352930026643574280L, (long)l);
                    
                    bl = this.s.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.r);
        this.u = new ToggleOption("Animals", false, "Don't render the textures for animals", l6, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = A ^ 0x15EBE024464CL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-753230837529997344L, (long)l);
                    
                    bl = this.s.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.r);
        this.v = new ToggleOption("Monsters", false, "Don't render the textures for monsters", l6, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = A ^ 0x3005BE730AFBL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5098961649848499369L, (long)l);
                    
                    bl = this.s.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.r);
        this.w = new ToggleOption("Crystals", false, "Don't render the textures for crystals", l6, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = A ^ 0x2D09F31E64ADL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-3009384571196667150L, (long)l);
                    
                    bl = this.s.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.r);
        this.x = new OptionBaseSubclass7("NoTextureEntities", "Entities to hide textures for").a(new Object[]{TextComponent1::a});
        this.y = new ValueSetting7("Entities", "Entity rendering settings", new OptionBase[]{this.a, this.b, this.c, this.d, this.e, this.o, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x}, l4);
        this.z = new ConcurrentHashMap();
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.y.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block60: {
            block61: {
                block58: {
                    block59: {
                        var2_2 = (Entity)var1_1[0];
                        var3_3 = (Long)var1_1[1];
                        var3_3 = TextComponent1.A ^ var3_3;
                        var5_4 = ZkmStringPool.a("r", (long)1222321504448572061L, (long)var3_3);
                        
                        v0 = var2_2 instanceof Warden;
                        if (var5_4 != false) break block58;
                    
                        {
                            if (v0 == 0) break block59;
                            v10 = this.a.a();
                        }
                        if (!v10) break block59;
                        if (this.c.a(new Object[0]) == 0) return true;
                        if (this.b.a() != false) return true;
                        cfr_temp_0 = var2_2.distanceTo((Entity)TextComponent1.l.player) - (float)this.c.a(new Object[0]).intValue();
                        v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                        v11 = var5_4;
                        if (var3_3 < 0L) ** GOTO lbl54
                        if (v11 == false) {
                            if (v0 > 0) {
                                return true;
                            } else {
                                ** GOTO lbl49
                            }
                        }
                        break block58;
                    }
                    v0 = var2_2 instanceof Player;
                }
                
                v11 = var5_4;
lbl54:
                // 2 sources

                if (v11 != false) break block60;
            
                {
                    if (v0 == 0) break block61;
                    v0 = this.f.a().booleanValue();
                    v17 = var5_4;
                    if (var3_3 < 0L) ** GOTO lbl85
                }
                if (v17 != false || var3_3 <= 0L) break block60;
                if (v0 != 0) {
                    ((LimbAnimatorAccessor)((Player)var2_2).walkAnimation).setPosition(0.0f);
                    ((LimbAnimatorAccessor)((Player)var2_2).walkAnimation).setSpeed(0.0f);
                    ((LimbAnimatorAccessor)((Player)var2_2).walkAnimation).setSpeedOld(0.0f);
                    if (var5_4 == false) return (boolean)0;
                }
            }
            v0 = var2_2 instanceof ItemEntity;
        }
        
        v17 = var5_4;
lbl85:
        // 2 sources

        if (v17 != false) return (boolean)v0;
    
        {
            if (v0 == 0) return (boolean)0;
            v0 = this.p.a().booleanValue();
            if (var5_4 != false) return (boolean)v0;
        }
        if (v0 == 0) return (boolean)0;
        return true;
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
        block16: {
            long l4 = l3 = A ^ 0x341822952C0FL;
            l2 = l4 ^ 0x39704E8F5AF9L;
            l = l4 ^ 0x4F69239C95CEL;
            callSite = ZkmStringPool.a("r", (long)-6933048116629805661L, (long)l3);
            
            entityType3 = entityType;
            entityType2 = EntityTypes.PLAYER;
            if (callSite != false) break block16;
        
            {
                if (entityType3 == entityType2) return true;
                entityType3 = entityType;
            }
            entityType2 = EntityTypes.END_CRYSTAL;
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block34: {
            block35: {
                block32: {
                    block33: {
                        block30: {
                            block31: {
                                block28: {
                                    block29: {
                                        var2_2 = (Entity)var1_1[0];
                                        var3_3 = (Long)var1_1[1];
                                        v0 = var3_3 = TextComponent1.A ^ var3_3;
                                        var5_4 = v0 ^ 3625741462620L;
                                        var7_5 = v0 ^ 117031247865943L;
                                        var9_6 = v0 ^ 83065601885429L;
                                        var11_7 = ZkmStringPool.a("r", (long)-39444438474980072L, (long)var3_3);
                                        
                                        v1 = this.s.a();
                                        if (var11_7 != false) break block28;
                                    
                                        {
                                            if (!v1) break block29;
                                        }
                                        v4 = new Object[2];
                                        v4[1] = var9_6;
                                        v4[0] = var2_2.getType();
                                        return this.x.i(v4);
                                    }
                                    v1 = var2_2 instanceof Player;
                                }
                                
                                v5 = var11_7;
                                if (var3_3 >= 0L) {
                                    if (v5 != false) break block30;
                                }
                                ** GOTO lbl46
                            
                                {
                                    if (!v1) break block31;
                                    return this.t.a();
                                }
                            }
                            v1 = var2_2 instanceof EndCrystal;
                        }
                        
                        v5 = var11_7;
lbl46:
                        // 2 sources

                        if (var3_3 >= 0L) {
                            if (v5 != false) break block32;
                        }
                        ** GOTO lbl66
                    
                        {
                            if (!v1) break block33;
                            return this.w.a();
                        }
                    }
                    v10 = new Object[2];
                    v10[1] = var7_5;
                    v10[0] = var2_2;
                    v1 = EntityHelper15.a(v10);
                }
                
                v5 = var11_7;
lbl66:
                // 2 sources

                if (var3_3 > 0L) {
                    if (v5 != false) break block34;
                }
                ** GOTO lbl86
            
                {
                    if (!v1) break block35;
                    return this.u.a();
                }
            }
            v13 = new Object[2];
            v13[1] = var5_4;
            v13[0] = var2_2;
            v1 = EntityHelper15.b(v13);
        }
        
        v5 = var11_7;
lbl86:
        // 2 sources

        if (v5 != false) return v1;
    
        {
            if (v1 == false) return false;
            return this.v.a();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] var1_1) {
        block43: {
            block44: {
                block41: {
                    block42: {
                        block39: {
                            block40: {
                                var2_2 = (Long)var1_1[0];
                                var4_3 = (EquipmentSlot)var1_1[1];
                                var2_2 = TextComponent1.A ^ var2_2;
                                var5_4 = ZkmStringPool.a("r", (long)-3629970042129936047L, (long)var2_2);
                                
                                v0 = var4_3;
                                v1 = EquipmentSlot.HEAD;
                                if (var5_4 == false) break block39;
                            
                                {
                                    if (v0 != v1) break block40;
                                    if (this.i.a() != false) return true;
                                }
                            }
                            v0 = var4_3;
                            v1 = EquipmentSlot.CHEST;
                        }
                        
                        v6 = var5_4;
                        if (var2_2 >= 0L) {
                            if (v6 == false) break block41;
                        }
                        ** GOTO lbl56
                    
                        {
                            if (v0 != v1) break block42;
                            v11 = this.j.a();
                            if (var5_4 == false) return v11;
                        }
                        if (v11 != false) return true;
                    }
                    v0 = var4_3;
                    v1 = EquipmentSlot.LEGS;
                }
                
                if (var2_2 < 0L) break block43;
                v6 = var5_4;
lbl56:
                // 2 sources

                if (v6 == false) break block43;
            
                {
                    if (v0 != v1) break block44;
                    v11 = this.k.a();
                    if (var5_4 == false) return v11;
                }
                if (v11 != false) return true;
            }
            v0 = var4_3;
            v1 = EquipmentSlot.FEET;
        }
        
        if (v0 != v1) return false;
    
        {
            v11 = this.m.a();
            if (var5_4 == false) return v11;
        }
        if (v11 == false) return false;
        return true;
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

