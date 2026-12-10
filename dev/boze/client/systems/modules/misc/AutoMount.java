/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.inventory.HorseInventoryScreen
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundInteractPacket
 *  net.minecraft.util.Mth
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.animal.camel.Camel
 *  net.minecraft.world.entity.animal.equine.Donkey
 *  net.minecraft.world.entity.animal.equine.Horse
 *  net.minecraft.world.entity.animal.equine.Llama
 *  net.minecraft.world.entity.animal.equine.Mule
 *  net.minecraft.world.entity.animal.equine.SkeletonHorse
 *  net.minecraft.world.entity.animal.equine.ZombieHorse
 *  net.minecraft.world.entity.animal.happyghast.HappyGhast
 *  net.minecraft.world.entity.animal.nautilus.AbstractNautilus
 *  net.minecraft.world.entity.animal.pig.Pig
 *  net.minecraft.world.entity.monster.Strider
 *  net.minecraft.world.entity.vehicle.boat.AbstractChestBoat
 *  net.minecraft.world.entity.vehicle.boat.Boat
 *  net.minecraft.world.entity.vehicle.minecart.Minecart
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent99;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.inventory.HorseInventoryScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.animal.equine.Donkey;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.equine.Mule;
import net.minecraft.world.entity.animal.equine.SkeletonHorse;
import net.minecraft.world.entity.animal.equine.ZombieHorse;
import net.minecraft.world.entity.animal.happyghast.HappyGhast;
import net.minecraft.world.entity.animal.nautilus.AbstractNautilus;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.entity.vehicle.boat.AbstractChestBoat;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.minecart.Minecart;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AutoMount
extends Module {
    public static final AutoMount x;
    private final ModeOption y;
    private final ToggleOption z;
    private final ValueSetting9 A;
    private final ValueSetting9 B;
    private final ToggleOption C;
    private final ToggleOption D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    private final ToggleOption K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ToggleOption N;
    private final ToggleOption O;
    private final ToggleOption P;
    private LongState16 Q;
    private Entity R;
    private static final long S;
    private static final Map V;

    public AutoMount() {
        long l = S ^ 0x59AA1C10AE1EL;
        long l2 = l ^ 0x112AE469E74L;
        super("AutoMount", "Automatically mounts entities", HudGraphMode.Misc, l2);
        this.y = new ModeOption("Mode", NCPGrimMode4.Grim, "The anti-cheat mode to use\n - Grim: For 2b2t, grim cc, etc.\n - NCP: For cc, 6b6t, etc.");
        this.z = new ToggleOption("Rotate", true, "Rotate towards the entity before mounting");
        this.A = new ValueSetting9("Range", 4.0f, 1.0f, 6.0f, 0.1f, "Entity range", () -> {
            boolean bl;
            long l = S ^ 0x72EB816A00CDL;
            
            bl = this.y.a() == NCPGrimMode4.NCP;
        
            return bl;
        });
        this.B = new ValueSetting9("Delay", 1.0f, 0.0f, 10.0f, 0.1f, "Mount delay");
        this.C = new ToggleOption("Boats", false, "Mount boats");
        this.D = new ToggleOption("ChestBoats", false, "Mount chest boats");
        this.E = new ToggleOption("Minecarts", false, "Mount minecarts");
        this.F = new ToggleOption("Horses", false, "Mount tamed horses");
        this.G = new ToggleOption("SkeletonHorses", false, "Mount tamed skeleton horses");
        this.H = new ToggleOption("ZombieHorses", false, "Mount tamed zombie horses");
        this.I = new ToggleOption("Donkeys", true, "Mount tamed donkeys");
        this.J = new ToggleOption("Mules", false, "Mount tamed mules");
        this.K = new ToggleOption("Camels", false, "Mount tamed camels");
        this.L = new ToggleOption("Pigs", false, "Mount saddled cops");
        this.M = new ToggleOption("Striders", false, "Mount saddled striders");
        this.N = new ToggleOption("HappyGhasts", false, "Mount harnessed happy ghasts");
        this.O = new ToggleOption("Nautiluses", false, "Mount tamed nautiluses");
        this.P = new ToggleOption("Llamas", false, "Mount llamas");
        this.Q = new LongState16();
    }

    @Override
    @EventHandler
    public void l() {
        this.R = null;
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
        block14: {
            block13: {
                var2_2 = AutoMount.S ^ 123551783002703L;
                var4_3 = ZkmStringPool.a("r", (long)-3109555527273900297L, (long)var2_2);
                
                v0 = AutoMount.l.player;
                if (var4_3 == null) break block13;
                if (v0 == null) {
                    return;
                }
            
                v0 = AutoMount.l.player;
            }
            
            if (var4_3 == null) break block14;
        
            {
                if (v0.isHandsBusy()) ** GOTO lbl30
                v0 = AutoMount.l.player.getVehicle();
            }
        }
        if (v0 != null) ** GOTO lbl30
        
        if (AutoMount.l.gui.screen() instanceof HorseInventoryScreen == false) return;
lbl30:
        // 3 sources

        this.Q.a(new Object[0]);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        AutoMount autoMount;
        boolean bl;
        long l;
        long l2;
        long l3;
        long l4;
        block34: {
            block33: {
                boolean bl2;
                boolean bl3;
                long l5 = l4 = S ^ 0x384D76113198L;
                long l6 = l5 ^ 0x382EF75B4188L;
                l3 = l5 ^ 0xC39286445B1L;
                l2 = l5 ^ 0x8E20563965BL;
                l = l5 ^ 0x2EC063D5E094L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4102801616756898528L, (long)l4);
                
                Object[] objectArray = new Object[3];
                objectArray[2] = (boolean)this.z.a();
                objectArray[1] = l6;
                objectArray[0] = (NCPGrimMode4)this.y.a();
                if (clientComponent5.b(objectArray)) {
                    return;
                }
            
                
                bl3 = AutoMount.l.player.isHandsBusy();
            
                
                if (bl3) break block33;
            
                {
                    if (AutoMount.l.player.getVehicle() != null) break block33;
                }
                
                bl2 = AutoMount.l.gui.screen() instanceof HorseInventoryScreen;
            
                {
                    if (!bl2) break block34;
                }
            }
            this.Q.a(new Object[0]);
            return;
        }
        
        Object[] objectArray = new Object[2];
        objectArray[1] = (double)(this.B.a(new Object[0]).floatValue() * 1000.0f);
        objectArray[0] = l2;
        bl = this.Q.a(objectArray);
    
        if (!bl) {
            return;
        }
        this.Q.a(new Object[0]);
        ArrayList<Entity> arrayList = new ArrayList<Entity>();
        for (Entity entity2 : AutoMount.l.level.entitiesForRendering()) {
            CallSite callSite;
            
            
            Object[] objectArray = new Object[2];
            objectArray[1] = entity2;
            objectArray[0] = l3;
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4254245643534133377L, (long)l4);
        
        
            {
                if (callSite == false) continue;
            }
            arrayList.add(entity2);
        }
        
        this.R = arrayList.stream().min(Comparator.comparing(entity -> Float.valueOf(AutoMount.l.player.distanceTo(entity)))).orElse(null);
        autoMount = this;
    
        {
            if (autoMount.R == null) return;
        }
        
        if (this.z.a() == false) return;
        Object[] objectArray = new Object[2];
        objectArray[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.R}, (long)-4122165383442498552L, (long)l4);
        objectArray[0] = l;
        clientComponent5.c(objectArray);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 clientComponent8) {
        block11: {
            block10: {
                AutoMount autoMount;
                SequentialVanillaMode sequentialVanillaMode;
                ClientComponent8 clientComponent82;
                long l = S ^ 0x2F7E4DEB4AAL;
                long l2 = l ^ 0x484D07911A24L;
                CallSite callSite = ZkmStringPool.a("r", (long)4773201048267456530L, (long)l);
                
                clientComponent82 = clientComponent8;
                sequentialVanillaMode = this.y.a() == NCPGrimMode4.NCP ? SequentialVanillaMode.Sequential : SequentialVanillaMode.Vanilla;
            
                
                Object[] objectArray = new Object[3];
                objectArray[2] = (boolean)this.z.a();
                objectArray[1] = sequentialVanillaMode;
                objectArray[0] = l2;
                if (clientComponent82.b(objectArray)) {
                    return;
                }
            
                
                autoMount = this;
                if (callSite == null) break block10;
            
                {
                    if (autoMount.R == null) break block11;
                }
                AutoMount.l.player.connection.send((Packet)new ServerboundInteractPacket(this.R.getId(), InteractionHand.MAIN_HAND, Vec3.ZERO, false));
                clientComponent8.a(new Object[0]);
                autoMount = this;
            }
            autoMount.R = null;
        }
    }

    private Vec3 a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        return entity.position().add(0.0, Mth.clamp((double)((double)entity.getBbHeight() * 0.5), (double)0.2, (double)1.6), 0.0);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block179: {
            block177: {
                block178: {
                    block175: {
                        block176: {
                            block173: {
                                block174: {
                                    block171: {
                                        block172: {
                                            block169: {
                                                block170: {
                                                    block167: {
                                                        block168: {
                                                            block165: {
                                                                block166: {
                                                                    block163: {
                                                                        block164: {
                                                                            block161: {
                                                                                block162: {
                                                                                    block159: {
                                                                                        block160: {
                                                                                            block157: {
                                                                                                block158: {
                                                                                                    block155: {
                                                                                                        block156: {
                                                                                                            block153: {
                                                                                                                block154: {
                                                                                                                    block152: {
                                                                                                                        block180: {
                                                                                                                            block151: {
                                                                                                                                block150: {
                                                                                                                                    var2_2 = (Long)var1_1[0];
                                                                                                                                    var4_3 = (Entity)var1_1[1];
                                                                                                                                    var5_4 = (var2_2 = AutoMount.S ^ var2_2) ^ 133861421014568L;
                                                                                                                                    var8_5 = AutoMount.l.player.getEyePosition();
                                                                                                                                    var7_6 = ZkmStringPool.a("r", (long)8293599629770436919L, (long)var2_2);
                                                                                                                                    
                                                                                                                                    v0 = this;
                                                                                                                                    if (var7_6 == null) break block150;
                                                                                                                                    if (v0.y.a() != NCPGrimMode4.NCP) break block151;
                                                                                                                                    ** GOTO lbl16
                                                                                                                                
                                                                                                                                }
                                                                                                                                v3 /* !! */  = v0.A.a(new Object[0]).floatValue();
                                                                                                                                break block180;
                                                                                                                            }
                                                                                                                            v4 = new Object[1];
                                                                                                                            v4[0] = var5_4;
                                                                                                                            v3 /* !! */  = (double)ZkmStringPool.a("r", (Object)v4, (long)8240328589915120885L, (long)var2_2);
                                                                                                                        }
                                                                                                                        var9_7 = v3 /* !! */ ;
                                                                                                                        
                                                                                                                        v5 = new Object[2];
                                                                                                                        v5[1] = var4_3.getBoundingBox();
                                                                                                                        v5[0] = var8_5;
                                                                                                                        cfr_temp_0 = ClientComponent99.a(v5).distanceTo(var8_5) - var9_7;
                                                                                                                        v6 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                                                        v7 = var7_6;
                                                                                                                        if (var2_2 > 0L) {
                                                                                                                            if (v7 == null) break block152;
                                                                                                                            if (v6 > 0) {
                                                                                                                                return false;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        ** GOTO lbl52
                                                                                                                    
                                                                                                                        v6 = (double)(var4_3 instanceof Boat);
                                                                                                                    }
                                                                                                                    
                                                                                                                    v7 = var7_6;
lbl52:
                                                                                                                    // 2 sources

                                                                                                                    if (v7 == null) break block153;
                                                                                                                    if (v6 == false) break block154;
                                                                                                                    ** GOTO lbl58
                                                                                                                
                                                                                                                }
                                                                                                                v6 = (double)(var4_3 instanceof AbstractChestBoat);
                                                                                                            }
                                                                                                            
                                                                                                            v11 = var7_6;
lbl81:
                                                                                                            // 2 sources

                                                                                                            if (v11 == null) break block155;
                                                                                                            if (v6 == false) break block156;
                                                                                                            ** GOTO lbl87
                                                                                                        
                                                                                                        }
                                                                                                        v6 = (double)(var4_3 instanceof Minecart);
                                                                                                    }
                                                                                                    
                                                                                                    v16 = var7_6;
lbl110:
                                                                                                    // 2 sources

                                                                                                    if (v16 == null) break block157;
                                                                                                    if (v6 == false) break block158;
                                                                                                    ** GOTO lbl116
                                                                                                
                                                                                                }
                                                                                                v6 = (double)(var4_3 instanceof Horse);
                                                                                            }
                                                                                            
                                                                                            v21 = var7_6;
lbl139:
                                                                                            // 2 sources

                                                                                            if (v21 == null) break block159;
                                                                                            if (v6 == false) break block160;
                                                                                        
                                                                                            var11_8 = (Horse)var4_3;
                                                                                            
                                                                                            v6 = (double)this.F.a().booleanValue();
                                                                                            v26 = var7_6;
                                                                                            if (var2_2 >= 0L) {
                                                                                                if (v26 == null) break block159;
                                                                                                if (v6 != false) {
                                                                                                    return var11_8.isTamed();
                                                                                                }
                                                                                            }
                                                                                            ** GOTO lbl164
                                                                                        
                                                                                        }
                                                                                        v6 = (double)(var4_3 instanceof SkeletonHorse);
                                                                                    }
                                                                                    
                                                                                    v26 = var7_6;
lbl164:
                                                                                    // 2 sources

                                                                                    if (v26 == null) break block161;
                                                                                    if (v6 == false) break block162;
                                                                                
                                                                                    var11_8 = (SkeletonHorse)var4_3;
                                                                                    
                                                                                    v6 = (double)this.G.a().booleanValue();
                                                                                    v30 = var7_6;
                                                                                    if (var2_2 >= 0L) {
                                                                                        if (v30 == null) break block161;
                                                                                        if (v6 != false) {
                                                                                            return var11_8.isTamed();
                                                                                        }
                                                                                    }
                                                                                    ** GOTO lbl189
                                                                                
                                                                                }
                                                                                v6 = (double)(var4_3 instanceof ZombieHorse);
                                                                            }
                                                                            
                                                                            v30 = var7_6;
lbl189:
                                                                            // 2 sources

                                                                            if (v30 == null) break block163;
                                                                            if (v6 == false) break block164;
                                                                        
                                                                            var11_8 = (ZombieHorse)var4_3;
                                                                            
                                                                            v6 = (double)this.H.a().booleanValue();
                                                                            v34 = var7_6;
                                                                            if (var2_2 >= 0L) {
                                                                                if (v34 == null) break block163;
                                                                                if (v6 != false) {
                                                                                    return var11_8.isTamed();
                                                                                }
                                                                            }
                                                                            ** GOTO lbl214
                                                                        
                                                                        }
                                                                        v6 = (double)(var4_3 instanceof Donkey);
                                                                    }
                                                                    
                                                                    v34 = var7_6;
lbl214:
                                                                    // 2 sources

                                                                    if (v34 == null) break block165;
                                                                    if (v6 == false) break block166;
                                                                
                                                                    var11_8 = (Donkey)var4_3;
                                                                    
                                                                    v6 = (double)this.I.a().booleanValue();
                                                                    v38 = var7_6;
                                                                    if (var2_2 >= 0L) {
                                                                        if (v38 == null) break block165;
                                                                        if (v6 != false) {
                                                                            return var11_8.isTamed();
                                                                        }
                                                                    }
                                                                    ** GOTO lbl239
                                                                
                                                                }
                                                                v6 = (double)(var4_3 instanceof Mule);
                                                            }
                                                            
                                                            v38 = var7_6;
lbl239:
                                                            // 2 sources

                                                            if (v38 == null) break block167;
                                                            if (v6 == false) break block168;
                                                        
                                                            var11_8 = (Mule)var4_3;
                                                            
                                                            v6 = (double)this.J.a().booleanValue();
                                                            v42 = var7_6;
                                                            if (var2_2 >= 0L) {
                                                                if (v42 == null) break block167;
                                                                if (v6 != false) {
                                                                    return var11_8.isTamed();
                                                                }
                                                            }
                                                            ** GOTO lbl264
                                                        
                                                        }
                                                        v6 = (double)(var4_3 instanceof Camel);
                                                    }
                                                    
                                                    v42 = var7_6;
lbl264:
                                                    // 2 sources

                                                    if (v42 == null) break block169;
                                                    if (v6 == false) break block170;
                                                
                                                    var11_8 = (Camel)var4_3;
                                                    
                                                    v6 = (double)this.K.a().booleanValue();
                                                    v46 = var7_6;
                                                    if (var2_2 >= 0L) {
                                                        if (v46 == null) break block169;
                                                        if (v6 != false) {
                                                            return var11_8.isTamed();
                                                        }
                                                    }
                                                    ** GOTO lbl289
                                                
                                                }
                                                v6 = (double)(var4_3 instanceof Pig);
                                            }
                                            
                                            v46 = var7_6;
lbl289:
                                            // 2 sources

                                            if (v46 == null) break block171;
                                            if (v6 == false) break block172;
                                        
                                            var11_8 = (Pig)var4_3;
                                            
                                            v6 = (double)this.L.a().booleanValue();
                                            v50 = var7_6;
                                            if (var2_2 > 0L) {
                                                if (v50 == null) break block171;
                                                if (v6 != false) {
                                                    return var11_8.isSaddled();
                                                }
                                            }
                                            ** GOTO lbl314
                                        
                                        }
                                        v6 = (double)(var4_3 instanceof Strider);
                                    }
                                    
                                    v50 = var7_6;
lbl314:
                                    // 2 sources

                                    if (v50 == null) break block173;
                                    if (v6 == false) break block174;
                                
                                    var11_8 = (Strider)var4_3;
                                    
                                    v6 = (double)this.M.a().booleanValue();
                                    v54 = var7_6;
                                    if (var2_2 >= 0L) {
                                        if (v54 == null) break block173;
                                        if (v6 != false) {
                                            return var11_8.isSaddled();
                                        }
                                    }
                                    ** GOTO lbl339
                                
                                }
                                v6 = (double)(var4_3 instanceof HappyGhast);
                            }
                            
                            v54 = var7_6;
lbl339:
                            // 2 sources

                            if (v54 == null) break block175;
                            if (v6 == false) break block176;
                        
                            var11_8 = (HappyGhast)var4_3;
                            
                            v6 = (double)this.N.a().booleanValue();
                            v58 = var7_6;
                            if (var2_2 > 0L) {
                                if (v58 == null) break block175;
                                if (v6 != false) {
                                    return var11_8.isWearingBodyArmor();
                                }
                            }
                            ** GOTO lbl364
                        
                        }
                        v6 = (double)(var4_3 instanceof AbstractNautilus);
                    }
                    
                    v58 = var7_6;
lbl364:
                    // 2 sources

                    if (v58 == null) break block177;
                    if (v6 == false) break block178;
                
                    var11_8 = (AbstractNautilus)var4_3;
                    
                    v6 = (double)this.O.a().booleanValue();
                    v62 = var7_6;
                    if (var2_2 > 0L) {
                        if (v62 == null) break block177;
                        if (v6 != false) {
                            return var11_8.isTame();
                        }
                    }
                    ** GOTO lbl389
                
                }
                v6 = (double)(var4_3 instanceof Llama);
            }
            
            v62 = var7_6;
lbl389:
            // 2 sources

            if (v62 == null) return (boolean)v6;
            if (v6 == false) break block179;
            ** GOTO lbl395
        
        }
        v6 = (double)false;
        return (boolean)v6;
    }

    static {
        S = 52226281042342L;
        V = new HashMap(13);
        x = new AutoMount();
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

