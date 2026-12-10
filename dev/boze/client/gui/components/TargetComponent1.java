/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.animal.equine.Llama
 *  net.minecraft.world.entity.animal.golem.IronGolem
 *  net.minecraft.world.entity.animal.wolf.Wolf
 *  net.minecraft.world.entity.monster.EnderMan
 *  net.minecraft.world.entity.monster.creaking.Creaking
 *  net.minecraft.world.entity.monster.zombie.ZombifiedPiglin
 *  net.minecraft.world.entity.npc.villager.Villager
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent85;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.OptionBaseSubclass7;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.utils.EntityHelper15;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.creaking.Creaking;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TargetComponent1
implements MinecraftAccessor,
ClientAccessor2 {
    private final boolean a;
    private boolean b;
    public final ValueSetting4 c;
    public final ToggleOption d;
    private final ToggleOption e;
    public final ToggleOption f;
    private final ToggleOption g;
    private final ToggleOption h;
    private final ToggleOption i;
    private final ToggleOption j;
    private final ToggleOption k;
    private final ToggleOption m;
    public final OptionBaseSubclass7 n;
    private final OptionBase[] o;
    private static final long q = 31662700239658L;
    private static final Map t;

    public TargetComponent1() {
        long l;
        long l2 = l = q ^ 0x47297A04226L;
        long l3 = l2 ^ 0x2D3CEB2843D0L;
        long l4 = l2 ^ 0x194BD0167435L;
        this.b = true;
        this.c = new ValueSetting4("Targets", "Target selection");
        this.d = new ToggleOption("Custom", false, l3, "Manually pick target entities by type instead of the group toggles\n'.set <module> entities add <entity>' - Add an entity\n'.set <module> entities del <entity>' - Remove an entity\n'.set <module> entities list' - List entities\n'.set <module> entities clear' - Clear entities\n", (OptionBase)this.c);
        this.e = new ToggleOption("Players", true, "Target players", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x7FA18EEEF2BAL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1349835445522611896L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.f = new ToggleOption("Self", false, "Target yourself", l4, () -> false, this.c);
        this.g = new ToggleOption("Friends", false, "Target friends", l4, () -> {
            boolean bl;
            long l = q ^ 0x29D1AE11247CL;
            long l2 = l ^ 0x11413DBCDBE8L;
            CallSite callSite = ZkmStringPool.a("r", (long)4288057553765209998L, (long)l);
            
            bl = this.d.a();
            if (callSite != null) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (!this.a(objectArray)) return false;
            }
            return true;
        }, this.c);
        this.h = new ToggleOption("Villagers", false, "Target villagers", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x43D1F53CB6B8L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6249211087691545270L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.i = new ToggleOption("Animals", false, "Target animals", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x48DE02885662L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5304216371717105040L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.j = new ToggleOption("Monsters", false, "Target monsters", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x2357713EA544L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4991616598026185034L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.k = new ToggleOption("Neutrals", false, "Attack neutral mobs regardless of aggression state\nWhen off, only attacks neutral mobs that are aggroed\nApplies to pigmen, endermen, iron golems, and wolves\nRequires the corresponding target option (Animals/Monsters) to be enabled\n", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x77B1CB82250EL;
                    CallSite callSite = ZkmStringPool.a("r", (long)4247004125449426684L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.m = new ToggleOption("Invisible", true, l3, "Target invisible entities\nApplies to all target types\n", (OptionBase)this.c);
        this.n = new OptionBaseSubclass7("Entities", "Entities to target").a(new Object[]{TargetComponent1::a});
        this.o = new OptionBase[]{this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n};
        this.a = false;
    }

    public TargetComponent1(long l, boolean bl, byte by) {
        long l2;
        long l3 = l2 = (l << 8 | (long)by << 56 >>> 56) ^ q;
        long l4 = l3 ^ 0x1D7506FF329L;
        long l5 = l3 ^ 0x35A06B51C4CCL;
        this.b = true;
        this.c = new ValueSetting4("Targets", "Target selection");
        this.d = new ToggleOption("Custom", false, l4, "Manually pick target entities by type instead of the group toggles\n'.set <module> entities add <entity>' - Add an entity\n'.set <module> entities del <entity>' - Remove an entity\n'.set <module> entities list' - List entities\n'.set <module> entities clear' - Clear entities\n", (OptionBase)this.c);
        this.e = new ToggleOption("Players", true, "Target players", l5, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x7FA18EEEF2BAL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1349835445522611896L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.f = new ToggleOption("Self", false, "Target yourself", l5, () -> false, this.c);
        this.g = new ToggleOption("Friends", false, "Target friends", l5, () -> {
            boolean bl;
            long l = q ^ 0x29D1AE11247CL;
            long l2 = l ^ 0x11413DBCDBE8L;
            CallSite callSite = ZkmStringPool.a("r", (long)4288057553765209998L, (long)l);
            
            bl = this.d.a();
            if (callSite != null) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (!this.a(objectArray)) return false;
            }
            return true;
        }, this.c);
        this.h = new ToggleOption("Villagers", false, "Target villagers", l5, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x43D1F53CB6B8L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6249211087691545270L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.i = new ToggleOption("Animals", false, "Target animals", l5, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x48DE02885662L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5304216371717105040L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.j = new ToggleOption("Monsters", false, "Target monsters", l5, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x2357713EA544L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4991616598026185034L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.k = new ToggleOption("Neutrals", false, "Attack neutral mobs regardless of aggression state\nWhen off, only attacks neutral mobs that are aggroed\nApplies to pigmen, endermen, iron golems, and wolves\nRequires the corresponding target option (Animals/Monsters) to be enabled\n", l5, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x77B1CB82250EL;
                    CallSite callSite = ZkmStringPool.a("r", (long)4247004125449426684L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.m = new ToggleOption("Invisible", true, l4, "Target invisible entities\nApplies to all target types\n", (OptionBase)this.c);
        this.n = new OptionBaseSubclass7("Entities", "Entities to target").a(new Object[]{TargetComponent1::a});
        this.o = new OptionBase[]{this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n};
        this.a = bl;
    }

    public TargetComponent1(BooleanSupplier booleanSupplier, long l) {
        long l2 = l = q ^ l;
        long l3 = l2 ^ 0x36C76BD95E4BL;
        long l4 = l2 ^ 0x2B050E769AEL;
        this.b = true;
        this.c = new ValueSetting4("Targets", "Target selection");
        this.d = new ToggleOption("Custom", false, l3, "Manually pick target entities by type instead of the group toggles\n'.set <module> entities add <entity>' - Add an entity\n'.set <module> entities del <entity>' - Remove an entity\n'.set <module> entities list' - List entities\n'.set <module> entities clear' - Clear entities\n", (OptionBase)this.c);
        this.e = new ToggleOption("Players", true, "Target players", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x7FA18EEEF2BAL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1349835445522611896L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.f = new ToggleOption("Self", false, "Target yourself", l4, () -> false, this.c);
        this.g = new ToggleOption("Friends", false, "Target friends", l4, () -> {
            boolean bl;
            long l = q ^ 0x29D1AE11247CL;
            long l2 = l ^ 0x11413DBCDBE8L;
            CallSite callSite = ZkmStringPool.a("r", (long)4288057553765209998L, (long)l);
            
            bl = this.d.a();
            if (callSite != null) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (!this.a(objectArray)) return false;
            }
            return true;
        }, this.c);
        this.h = new ToggleOption("Villagers", false, "Target villagers", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x43D1F53CB6B8L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6249211087691545270L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.i = new ToggleOption("Animals", false, "Target animals", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x48DE02885662L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5304216371717105040L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.j = new ToggleOption("Monsters", false, "Target monsters", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x2357713EA544L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4991616598026185034L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.k = new ToggleOption("Neutrals", false, "Attack neutral mobs regardless of aggression state\nWhen off, only attacks neutral mobs that are aggroed\nApplies to pigmen, endermen, iron golems, and wolves\nRequires the corresponding target option (Animals/Monsters) to be enabled\n", l4, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x77B1CB82250EL;
                    CallSite callSite = ZkmStringPool.a("r", (long)4247004125449426684L, (long)l);
                    
                    bl = this.d.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.m = new ToggleOption("Invisible", true, l3, "Target invisible entities\nApplies to all target types\n", (OptionBase)this.c);
        this.n = new OptionBaseSubclass7("Entities", "Entities to target").a(new Object[]{TargetComponent1::a});
        this.o = new OptionBase[]{this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n};
        this.a = false;
        this.c.d(new Object[]{booleanSupplier});
    }

    public TargetComponent1 a(Object[] objectArray) {
        this.b = false;
        return this;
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
            long l4 = l3 = q ^ 0x3C776AE0E084L;
            l2 = l4 ^ 0x8A8382D3987L;
            l = l4 ^ 0x7EB1553EF6B0L;
            callSite = ZkmStringPool.a("r", (long)-37673638489828490L, (long)l3);
            
            entityType3 = entityType;
            entityType2 = EntityTypes.PLAYER;
            if (callSite != null) break block16;
        
            {
                if (entityType3 == entityType2) return true;
                entityType3 = entityType;
            }
            entityType2 = EntityTypes.VILLAGER;
        }
        if (entityType3 == entityType2) return true;
        
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = entityType;
        bl = EntityHelper15.c(objectArray);
        if (callSite != null) return bl;
    
        {
            if (bl) return true;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = entityType;
            if (!EntityHelper15.d(objectArray)) return false;
        }
        return true;
    }

    private boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = q ^ l) ^ 0x6279319D830AL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.n.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block159: {
            block160: {
                block153: {
                    block154: {
                        block158: {
                            block157: {
                                block156: {
                                    block155: {
                                        block151: {
                                            block152: {
                                                block146: {
                                                    block147: {
                                                        block149: {
                                                            block148: {
                                                                block144: {
                                                                    block145: {
                                                                        block142: {
                                                                            block143: {
                                                                                block140: {
                                                                                    block141: {
                                                                                        block138: {
                                                                                            block139: {
                                                                                                var3_2 = (Long)var1_1[0];
                                                                                                var2_3 = (Entity)var1_1[1];
                                                                                                v0 = var3_2 = TargetComponent1.q ^ var3_2;
                                                                                                var5_4 = v0 ^ 127937415458667L;
                                                                                                var7_5 = v0 ^ 126293702747559L;
                                                                                                var9_6 = v0 ^ 135324668123507L;
                                                                                                var11_7 = v0 ^ 111641394504841L;
                                                                                                var13_8 = v0 ^ 30654552531372L;
                                                                                                var15_9 = v0 ^ 104964437244249L;
                                                                                                var17_10 = v0 ^ 11989882516185L;
                                                                                                var19_11 = v0 ^ 13722253497126L;
                                                                                                var21_12 = ZkmStringPool.a("r", (long)-773378571794523832L, (long)var3_2);
                                                                                                
                                                                                                v1 = this.m.a();
                                                                                                if (var21_12 != null) break block138;
                                                                                            
                                                                                                {
                                                                                                    if (v1) break block139;
                                                                                                    v6 = var2_3.isInvisibleTo((Player)TargetComponent1.l.player);
                                                                                                }
                                                                                                if (v6) {
                                                                                                    return false;
                                                                                                }
                                                                                            }
                                                                                            v1 = this.a;
                                                                                        }
                                                                                        
                                                                                        if (var21_12 != null) break block140;
                                                                                    
                                                                                        {
                                                                                            if (v1) break block141;
                                                                                            v11 = new Object[2];
                                                                                            v11[1] = var2_3;
                                                                                            v11[0] = var5_4;
                                                                                            ** if (ZkmStringPool.a("r", (Object)v11, (long)-666460161194989196L, (long)var3_2) != false) goto lbl58
                                                                                        }
lbl57:
                                                                                        // 1 sources

                                                                                        return false;
                                                                                    }
                                                                                    v1 = this.a;
                                                                                }
                                                                                
                                                                                if (var21_12 != null) break block142;
                                                                            
                                                                                {
                                                                                    if (v1) break block143;
                                                                                    v17 = this.b;
                                                                                }
                                                                                if (v17 && var2_3 instanceof Creaking) {
                                                                                    var22_13 = (Creaking)var2_3;
                                                                                    
                                                                                    v18 = var22_13.isHeartBound();
                                                                                
                                                                                    {
                                                                                        if (!v18) break block143;
                                                                                        return false;
                                                                                    }
                                                                                }
                                                                            }
                                                                            v1 = this.d.a();
                                                                        }
                                                                        
                                                                        if (var21_12 != null) break block144;
                                                                    
                                                                        {
                                                                            if (!v1) break block145;
                                                                        }
                                                                        v23 = new Object[2];
                                                                        v23[1] = var11_7;
                                                                        v23[0] = var2_3;
                                                                        return this.c(v23);
                                                                    }
                                                                    v1 = var2_3 instanceof Player;
                                                                }
                                                                
                                                                if (var21_12 != null) break block146;
                                                            
                                                                {
                                                                    if (!v1) break block147;
                                                                    if (var2_3 != TargetComponent1.l.player) break block148;
                                                                }
                                                                if (this.f.a() == false) return false;
                                                                
                                                                if (this.f.e(new Object[0]) == false) return false;
                                                                return true;
                                                            
                                                            }
                                                            
                                                            v31 = var2_3 instanceof RemotePlayerSubclass;
                                                        
                                                            {
                                                                if (!v31) break block149;
                                                                return false;
                                                            }
                                                        }
                                                        v34 = new Object[2];
                                                        v34[1] = var9_6;
                                                        v34[0] = var2_3;
                                                        
                                                        
                                                        if (ZkmStringPool.a("r", (Object)v34, (long)-777465712654089840L, (long)var3_2) != false) {
                                                            return this.g.a();
                                                        }
                                                    
                                                    
                                                        v37 = new Object[2];
                                                        v37[1] = var2_3;
                                                        v37[0] = var15_9;
                                                        
                                                        
                                                        if (ZkmStringPool.a("r", (Object)v37, (long)-679736401680055245L, (long)var3_2) == false) return this.e.a();
                                                        return false;
                                                    
                                                    
                                                    }
                                                    v1 = var2_3 instanceof Villager;
                                                }
                                                
                                                if (var21_12 != null) break block151;
                                            
                                                {
                                                    if (!v1) break block152;
                                                    return this.h.a();
                                                }
                                            }
                                            v1 = this.k.a();
                                        }
                                        
                                        if (var21_12 != null) break block153;
                                    
                                        {
                                            if (v1) break block154;
                                            if (!(var2_3 instanceof ZombifiedPiglin)) break block155;
                                        }
                                        var22_13 = (ZombifiedPiglin)var2_3;
                                        
                                        v45 = new Object[2];
                                        v45[1] = var17_10;
                                        v45[0] = var22_13;
                                        v46 = ClientComponent85.b(v45);
                                    
                                        {
                                            if (v46) break block155;
                                            return false;
                                        }
                                    }
                                    
                                    if (!(var2_3 instanceof EnderMan)) break block156;
                                
                                    var22_13 = (EnderMan)var2_3;
                                    
                                    v50 = ClientComponent85.a(new Object[]{var22_13});
                                
                                    {
                                        if (v50) break block156;
                                        return false;
                                    }
                                }
                                
                                if (!(var2_3 instanceof IronGolem)) break block157;
                            
                                var22_13 = (IronGolem)var2_3;
                                
                                v54 = new Object[2];
                                v54[1] = var22_13;
                                v54[0] = var19_11;
                                v55 = ClientComponent85.c(v54);
                            
                                {
                                    if (v55) break block157;
                                    return false;
                                }
                            }
                            
                            if (!(var2_3 instanceof Wolf)) break block158;
                        
                            var22_13 = (Wolf)var2_3;
                            
                            v59 = ClientComponent85.d(new Object[]{var22_13});
                        
                            {
                                if (v59) break block158;
                                return false;
                            }
                        }
                        
                        if (!(var2_3 instanceof Llama)) break block154;
                    
                        var22_13 = (Llama)var2_3;
                        
                        v63 = var22_13.isAggressive();
                    
                        {
                            if (v63) break block154;
                            return false;
                        }
                    }
                    v66 = new Object[2];
                    v66[1] = var13_8;
                    v66[0] = var2_3;
                    v1 = EntityHelper15.a(v66);
                }
                
                if (var21_12 != null) break block159;
            
                {
                    if (!v1) break block160;
                    return this.i.a();
                }
            }
            v69 = new Object[2];
            v69[1] = var7_5;
            v69[0] = var2_3;
            v1 = EntityHelper15.b(v69);
        }
        
        if (var21_12 != null) return v1;
    
        {
            if (v1 == false) return false;
            return this.j.a();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        boolean bl;
        long l;
        Entity entity;
        block38: {
            long l2;
            long l3;
            long l4;
            block40: {
                boolean bl2;
                block39: {
                    entity = (Entity)objectArray[0];
                    l4 = (Long)objectArray[1];
                    long l5 = l4 = q ^ l4;
                    l3 = l5 ^ 0x2563F6CA6D0L;
                    l2 = l5 ^ 0x26336A5786FAL;
                    l = l5 ^ 0x4358965AF2ADL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8437756630080117013L, (long)l4);
                    
                    bl = entity instanceof Player;
                    if (callSite != null) return bl;
                
                    {
                        if (!bl) break block38;
                        if (entity != TargetComponent1.l.player) break block39;
                    }
                    if (this.f.a() == false) return false;
                    
                    if (!this.f.e(new Object[0])) return false;
                    return true;
                
                }
                
                bl2 = entity instanceof RemotePlayerSubclass;
            
                {
                    if (!bl2) break block40;
                    return false;
                }
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = EntityTypes.PLAYER;
            
            
            if (!this.n.i(objectArray2)) {
                return false;
            }
        
        
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l3;
            objectArray3[0] = entity;
            
            
            if (ZkmStringPool.a("r", (Object)objectArray3, (long)-8460405215108235725L, (long)l4) != false) {
                return this.g.a();
            }
        
        
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = entity;
            objectArray4[0] = l2;
            
            
            if (ZkmStringPool.a("r", (Object)objectArray4, (long)-8560658868406043760L, (long)l4) == false) return true;
            return false;
        
        
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = entity.getType();
        bl = this.n.i(objectArray5);
        return bl;
    }

    public LivingEntity a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        long l2 = (l = q ^ l) ^ 0x926939B4D8BL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = livingEntity -> true;
        objectArray2[1] = d;
        objectArray2[0] = l2;
        return this.b(objectArray2);
    }

    public LivingEntity b(Object[] objectArray) {
        LivingEntity livingEntity;
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        Predicate predicate = (Predicate)objectArray[2];
        long l2 = (l = q ^ l) ^ 0x1C470415BBBDL;
        LivingEntity livingEntity2 = null;
        CallSite callSite = ZkmStringPool.a("r", (long)6184401897342663135L, (long)l);
        double d2 = Double.MAX_VALUE;
        for (Entity entity : TargetComponent1.l.level.entitiesForRendering()) {
            double d3;
            
            if (!(entity instanceof LivingEntity)) continue;
        
            LivingEntity livingEntity3 = (LivingEntity)entity;
            
            if (livingEntity3 == TargetComponent1.l.player) continue;
        
            
            if (!livingEntity3.isAlive()) {
                continue;
            }
        
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = livingEntity3;
            objectArray2[0] = l2;
            
            if (!this.b(objectArray2)) continue;
        
            if (!predicate.test(livingEntity3)) continue;
            double d4 = livingEntity3.position().distanceTo(TargetComponent1.l.player.position());
            
            if (d4 > d) continue;
        
            
            d3 = d4 == d2 ? 0 : (d4 > d2 ? 1 : -1);
        
            if (d3 >= 0) continue;
            d2 = d4;
            livingEntity2 = livingEntity3;
        }
        
        livingEntity = livingEntity2;
        if (ZkmStringPool.a("r", (long)6069597212204377743L, (long)l) == false) {
            ZkmStringPool.a("r", (Object)new String[3], (long)6088632466666638146L, (long)l);
        }
    
        return livingEntity;
    }

    public ToggleOption a(Object[] objectArray) {
        return this.g;
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.o;
    }

    static {
        long l = q ^ 0x11C0F3092BCEL;
        t = new HashMap(13);
        ZkmStringPool.a("r", null, (long)3863041244469668513L, (long)l);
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

