/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.entity.animal.equine.Llama
 *  net.minecraft.world.entity.animal.golem.IronGolem
 *  net.minecraft.world.entity.animal.wolf.Wolf
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.monster.EnderMan
 *  net.minecraft.world.entity.monster.creaking.Creaking
 *  net.minecraft.world.entity.monster.zombie.ZombifiedPiglin
 *  net.minecraft.world.entity.npc.villager.Villager
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.vehicle.boat.Boat
 *  net.minecraft.world.entity.vehicle.minecart.Minecart
 *  net.minecraft.world.item.AxeItem
 *  net.minecraft.world.item.MaceItem
 *  net.minecraft.world.item.TridentItem
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult$Type
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ClickHoldMode;
import dev.boze.client.enums.ForceMode3;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LeftClickRightClickMode2;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.VanillaDynamicMode;
import dev.boze.client.gui.components.ClientComponent111;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent85;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ItemListOption2;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.OptionBaseSubclass7;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.EntityHelper15;
import dev.boze.client.utils.KeybindHelper;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.state.DoubleState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.creaking.Creaking;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.minecart.Minecart;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Trigger
extends Module {
    public static final Trigger x;
    private final ValueSetting9 y;
    private final RangeSliderOption z;
    private final ToggleOption A;
    private final ModeOption B;
    private final ItemListOption2 C;
    private final SliderOption D;
    private final ModeOption E;
    private final Value0Setting F;
    private final Value0Setting G;
    private final ValueSetting2 H;
    private final ToggleOption I;
    private final ToggleOption J;
    private final ModeOption K;
    private final ModeOption L;
    private final ValueSetting2 M;
    private final Value0Setting N;
    private final ToggleOption O;
    private final ValueSetting9 P;
    private final RangeSliderOption Q;
    private final SliderOption R;
    private final ToggleOption S;
    private final ToggleOption T;
    private final ValueSetting4 U;
    private final ToggleOption V;
    private final ToggleOption W;
    private final ToggleOption X;
    private final ToggleOption Y;
    private final ToggleOption Z;
    private final ToggleOption aa;
    private final ToggleOption ab;
    private final ToggleOption ac;
    private final ToggleOption ad;
    private final ToggleOption ae;
    private final OptionBaseSubclass7 af;
    private final DoubleState ag;
    private final ClientComponent111 ah;
    private float ai;
    private Entity aj;
    private final LongState16 ak;
    private boolean al;
    private boolean am;
    private final LongState16 an;
    private final LongState16 ao;
    private long ap;
    private long aq;
    private boolean ar;
    private KeyMapping as;
    private boolean at;
    private final LongState16 au;
    private long av;
    private boolean aw;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x4E039388C79CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return (double)(ZkmStringPool.a("r", (Object)objectArray2, (long)7777629201592024385L, (long)l) - this.z.d(new Object[0]));
    }

    private Trigger() {
        long l;
        long l2 = l = bb ^ 0x5E57DFDC3ED8L;
        long l3 = l2 ^ 0x21306193A335L;
        long l4 = l2 ^ 0x554A46B271E9L;
        long l5 = l2 ^ 0x3EA0112BCFC6L;
        long l6 = l2 ^ 0xAD72A15F823L;
        long l7 = l2 ^ 0x7CE5331814D6L;
        super("Trigger", "Automatically attacks when you look at an entity", HudGraphMode.Legit, l7);
        this.y = new ValueSetting9("Jitter", 0.0f, 0.0f, 2.0f, 0.01f, "Mouse jitter amount");
        this.z = new RangeSliderOption("ReachVariation", new double[]{0.0, 0.0}, 0.0, 1.0, 0.01, "Reach variation amount");
        this.A = new ToggleOption("OnlyWeapon", true, "Only attack when holding a weapon");
        this.B = new ModeOption("GunMode", LeftClickRightClickMode2.Off, "Trigger for gun mini-games\n - Off: Normal melee trigger (uses crosshair entity)\n - LeftClick: Enable gun mode, fire left click on target found via raycast\n - RightClick: Enable gun mode, fire right click on target found via raycast\nTargets are found by ray casting your look out to GunRange, since the\ncrosshair target only reaches a few blocks\nSet item for OnlyWeapon: .set trigger gun <item name>\n");
        this.C = new ItemListOption2("Gun", "Gun item");
        this.D = new SliderOption("GunRange", 100.0, 1.0, 300.0, 1.0, "Range to ray cast for targets", () -> {
            boolean bl;
            long l = bb ^ 0x539A04CABF6EL;
            
            bl = this.B.a() != LeftClickRightClickMode2.Off;
        
            return bl;
        });
        this.E = new ModeOption("FireMode", ClickHoldMode.Click, "Fire mode for gun mode\n - Click: Discrete clicks (uses Mode and CPS)\n - Hold: Holds the click while a target is in sight\n - Burst: Holds the click in randomized bursts while a target is in sight\n", () -> {
            boolean bl;
            long l = bb ^ 0xFB033EC4766L;
            
            bl = this.B.a() != LeftClickRightClickMode2.Off;
        
            return bl;
        });
        this.F = new Value0Setting("BurstHold", new int[]{2, 4}, 1, 40, 1, "Ticks to hold the click for each burst", () -> {
            Enum enum_;
            long l;
            block7: {
                l = bb ^ 0x371E5B5F48ECL;
                CallSite callSite = ZkmStringPool.a("r", (long)-6456923358556236684L, (long)l);
                
                enum_ = this.B.a();
                if (callSite == false) break block7;
            
                {
                    if (enum_ == LeftClickRightClickMode2.Off) return false;
                }
                enum_ = this.E.a();
            }
            
            if (enum_ != ClickHoldMode.Burst) return false;
            return true;
        
        });
        this.G = new Value0Setting("BurstDelay", new int[]{4, 8}, 1, 40, 1, "Ticks to release the click between bursts", () -> {
            Enum enum_;
            long l;
            block7: {
                l = bb ^ 0x2A16289959BAL;
                CallSite callSite = ZkmStringPool.a("r", (long)-5245994954750999262L, (long)l);
                
                enum_ = this.B.a();
                if (callSite == false) break block7;
            
                {
                    if (enum_ == LeftClickRightClickMode2.Off) return false;
                }
                enum_ = this.E.a();
            }
            
            if (enum_ != ClickHoldMode.Burst) return false;
            return true;
        
        });
        this.H = new ValueSetting2("Extrapolation", 0, 0, 20, 1, "Ticks to extrapolate the target's position when ray casting\nLets the trigger fire when you lead a moving target\nSet to 0 to disable\n", () -> {
            boolean bl;
            long l = bb ^ 0x9CD6ABBF3C4L;
            
            bl = this.B.a() != LeftClickRightClickMode2.Off;
        
            return bl;
        });
        this.I = new ToggleOption("OnlyWhenHolding", false, "Only attack when holding left click");
        this.J = new ToggleOption("NoShield", false, "Don't attack when blocking with a shield");
        this.K = new ModeOption("AwaitCrits", ForceMode3.Off, "Only attack when you can crit\n - Off: Don't wait for crits\n - Normal: Wait for crits when in air\n - Force: Always wait for crits\n - Auto: Automatically jump to crit\n");
        this.L = new ModeOption("Mode", VanillaDynamicMode.Normal, "Click Mode");
        this.M = new ValueSetting2("JumpTicks", 4, 0, 10, 1, "Jump N ticks before cooldown is ready", () -> {
            Enum enum_;
            long l;
            block7: {
                l = bb ^ 0x39AFE7835BC8L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5321253773027291251L, (long)l);
                
                enum_ = this.K.a();
                if (callSite != false) break block7;
            
                {
                    if (enum_ != ForceMode3.Auto) return false;
                }
                enum_ = this.L.a();
            }
            
            if (enum_ != VanillaDynamicMode.Vanilla) return false;
            return true;
        
        }, this.L, l3);
        this.N = new Value0Setting("CPS", new int[]{6, 10}, 1, 20, 1, "Clicks per second");
        this.O = new ToggleOption("Limit", false, "Limit clicks, strictly\nMakes high CPS harder to detect\n");
        this.P = new ValueSetting9("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            boolean bl;
            long l = bb ^ 0x39EAA63264C5L;
            
            bl = this.L.a() == VanillaDynamicMode.Vanilla;
        
            return bl;
        });
        this.Q = new RangeSliderOption("ReactionTime", new double[]{0.0, 1.0}, 0.0, 10.0, 0.01, "Reaction time in ticks for target changes\nSet to 0.0 - 0.0 to disable\n");
        this.R = new SliderOption("MissChance", 0.0, 0.0, 100.0, 0.1, "Artificial miss chance (%)");
        this.S = new ToggleOption("DisableOnDeath", true, "Disable when you die");
        this.T = new ToggleOption("DisableOnTP", true, "Disable when you get teleported");
        this.U = new ValueSetting4("Targets", "Entities to target");
        this.V = new ToggleOption("Custom", false, l5, "Manually pick target entities by type instead of the group toggles\n'.set trigger entities add <entity>' - Add an entity\n'.set trigger entities del <entity>' - Remove an entity\n'.set trigger entities list' - List entities\n'.set trigger entities clear' - Clear entities\n", (OptionBase)this.U);
        this.W = new ToggleOption("Players", true, "Target players", l6, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0xC0B1CE31E07L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1112567782342851937L, (long)l);
                    
                    bl = this.V.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.U);
        this.X = new ToggleOption("Friends", false, "Target friends", l6, () -> {
            boolean bl;
            long l = bb ^ 0x50F0BF8E000DL;
            long l2 = l ^ 0x242437840097L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1305354783174093752L, (long)l);
            
            bl = this.V.a();
            if (callSite != false) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1226217496856568485L, (long)l) == false) return false;
            }
            return true;
        }, this.U);
        this.Y = new ToggleOption("Villagers", false, "Target villagers", l6, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x5E6388A7527BL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4641948776416393666L, (long)l);
                    
                    bl = this.V.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.U);
        this.Z = new ToggleOption("Animals", false, "Target animals", l6, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x4E17F9000991L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1982027648343007788L, (long)l);
                    
                    bl = this.V.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.U);
        this.aa = new ToggleOption("Monsters", false, "Target monsters", l6, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x514C37CD8A76L;
                    CallSite callSite = ZkmStringPool.a("r", (long)7277254288593098478L, (long)l);
                    
                    bl = this.V.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.U);
        this.ab = new ToggleOption("Neutrals", false, "Attack neutral mobs regardless of aggression state\nWhen off, only attacks neutral mobs that are aggroed\nApplies to pigmen, endermen, iron golems, and wolves\nRequires the corresponding target option (Animals/Monsters) to be enabled\n", l6, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x39C47195CB7L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5667742947977049870L, (long)l);
                    
                    bl = this.V.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.U);
        this.ac = new ToggleOption("Crystals", false, "Target crystals", l6, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x1B8B57648634L;
                    CallSite callSite = ZkmStringPool.a("r", (long)7771869105797698161L, (long)l);
                    
                    bl = this.V.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.U);
        this.ad = new ToggleOption("Minecarts", false, "Target minecarts", l6, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x17253F681227L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-238894941464293697L, (long)l);
                    
                    bl = this.V.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.U);
        this.ae = new ToggleOption("Boats", false, "Target boats", l6, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x669E4126EBCDL;
                    CallSite callSite = ZkmStringPool.a("r", (long)379771223844648789L, (long)l);
                    
                    bl = this.V.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.U);
        this.af = new OptionBaseSubclass7("Entities", "Entities to target").a(new Object[]{Trigger::a});
        this.ag = new DoubleState(this.L, this.N, this.O, this.P, l4);
        this.ah = new ClientComponent111();
        this.ai = 0.0f;
        this.aj = null;
        this.ak = new LongState16();
        this.al = false;
        this.am = true;
        this.an = new LongState16();
        this.ao = new LongState16();
        this.ap = 0L;
        this.aq = 0L;
        this.ar = false;
        this.as = null;
        this.at = false;
        this.au = new LongState16();
        this.av = 0L;
        this.aw = false;
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        this.aj = null;
        this.ai = 0.0f;
        this.am = true;
        this.al = false;
        this.aw = false;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-467285297016259835L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        Trigger trigger;
        long l;
        block5: {
            block6: {
                l = bb ^ 0x21F49B0FEA42L;
                CallSite callSite = ZkmStringPool.a("r", (long)553102424614436359L, (long)l);
                
                trigger = this;
                if (callSite != false) break block5;
            
                {
                    if (!trigger.aw) break block6;
                }
                Trigger.l.options.keyJump.setDown(false);
                this.aw = false;
            }
            trigger = this;
        }
        ZkmStringPool.a("\u00fd", (Object)trigger, (Object)new Object[0], (long)564528262862980435L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block40: {
            block39: {
                block42: {
                    block38: {
                        block36: {
                            block37: {
                                block41: {
                                    block34: {
                                        block35: {
                                            var2_2 = (Long)var1_1[0];
                                            var2_2 = Trigger.bb ^ var2_2;
                                            var4_3 = ZkmStringPool.a("r", (long)8340973590518336107L, (long)var2_2);
                                            
                                            v0 = this;
                                            if (var4_3 != false) break block34;
                                        
                                            {
                                                if (v0.K.a() != ForceMode3.Auto) break block35;
                                                v6 = Trigger.l.player.onGround();
                                            }
                                            if (!v6) break block35;
                                            v7 = Trigger.l.hitResult instanceof EntityHitResult;
                                            if (var2_2 < 0L) break block41;
                                            if (v7) break block42;
                                        }
                                        v0 = this;
                                    }
                                    
                                    v8 /* !! */  = var4_3;
                                    if (var2_2 <= 0L) break block36;
                                    if (v8 /* !! */  != false) break block37;
                                    v7 = v0.aw;
                                
                                }
                                
                                if (!v7) break block38;
                                Trigger.l.options.keyJump.setDown(false);
                                v0 = this;
                            
                            }
                            v8 /* !! */  = (CallSite)false;
                        }
                        v0.aw = v8 /* !! */ ;
                    }
                    return;
                }
                
                if (this.L.a() == VanillaDynamicMode.Vanilla) {
                }
                ** GOTO lbl-1000
            
                {
                    cfr_temp_0 = Trigger.l.player.getAttackStrengthScale((float)this.M.a(new Object[0]).intValue()) - 1.0f;
                    ** if ((cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1)) < 0) goto lbl-1000
                }
lbl-1000:
                // 2 sources

                {
                    v13 = true;
                    ** GOTO lbl70
                }
lbl-1000:
                // 1 sources

                {
                    v13 = false;
                }
lbl70:
                // 2 sources

                var5_4 = v13;
                
                v14 /* !! */  = var4_3;
                if (var2_2 >= 0L) {
                    if (v14 /* !! */  != false) break block39;
                }
                ** GOTO lbl83
            
                {
                    v14 /* !! */  = (CallSite)var5_4;
lbl83:
                    // 2 sources

                    if (v14 /* !! */  == false) break block40;
                }
                Trigger.l.options.keyJump.setDown(true);
            }
            this.aw = true;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        String string;
        boolean bl;
        String string2;
        long l;
        long l2;
        block21: {
            block20: {
                String string3;
                Trigger trigger;
                CallSite callSite;
                long l3;
                block19: {
                    String string4;
                    l2 = (Long)objectArray[0];
                    long l4 = l2;
                    l = l4 ^ 0L;
                    long l5 = l4 ^ 0x1AC6F6172688L;
                    l3 = l4 ^ 0x7507F81DEAACL;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    float f = this.ah.a(objectArray2);
                    callSite = ZkmStringPool.a("r", (long)-5079094085416432749L, (long)l2);
                    
                    string4 = f > 0.0f ? String.format("%.1f", Float.valueOf(f)) : "";
                
                    string2 = string4;
                    
                    trigger = this;
                    if (callSite == false) break block19;
                
                    {
                        if (trigger.aj == null) break block20;
                    }
                    trigger = this;
                }
                
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = 2500.0;
                objectArray3[0] = l3;
                bl = trigger.ak.a(objectArray3);
                if (callSite == false) break block21;
                if (bl) break block20;
            
                CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)this.aj.getName(), (long)-5157826982340674212L, (long)l2);
                
                string3 = string2;
            
                {
                    if (!string3.isEmpty()) return (String)((Object)callSite2) + ", " + string2;
                    return callSite2;
                }
            }
            
            bl = string2.isEmpty();
        
        }
        
        if (bl) {
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            string = super.b(objectArray4);
            return string;
        }
    
        string = string2;
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=57)
    public void a(ModuleState4 moduleState4) {
        block13: {
            float f;
            CallSite callSite;
            long l;
            block12: {
                l = bb ^ 0x39D692C9CA2L;
                callSite = ZkmStringPool.a("r", (long)8226478831455076410L, (long)l);
                
                float f2 = this.ai - 0.0f;
                f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                if (callSite == false) break block12;
            
                {
                    if (f <= 0) break block13;
                }
                f = (float)moduleState4.a(new Object[0]);
            }
            if (f == false) {
                double d;
                double d2;
                block16: {
                    double d3;
                    double d4;
                    double d5;
                    block14: {
                        block15: {
                            d2 = (double)(this.ai * this.y.a(new Object[0]).floatValue()) * Math.random();
                            d = (double)(this.ai * this.y.a(new Object[0]).floatValue()) * Math.random();
                            
                            double d6 = Math.random() - 0.5;
                            d5 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                            if (callSite == false) break block14;
                            if (d5 <= 0) break block15;
                        
                            d2 *= -1.0;
                        }
                        
                        double d7 = Math.random() - 0.5;
                        d5 = d7 == 0.0 ? 0 : (d7 > 0.0 ? 1 : -1);
                    
                    }
                    
                    if (d5 <= 0) break block16;
                    d4 = d;
                    d3 = -1.0;
                
                    d = d4 * d3;
                }
                moduleState4.d += d2;
                moduleState4.e += d;
                moduleState4.b(new Object[]{true});
                this.ai = 0.0f;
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
    public void a(ClientComponent8 var1_1) {
        block160: {
            block159: {
                block156: {
                    block158: {
                        block157: {
                            block155: {
                                block154: {
                                    block153: {
                                        block152: {
                                            block151: {
                                                block150: {
                                                    block148: {
                                                        block149: {
                                                            block147: {
                                                                v0 = var2_2 = Trigger.bb ^ 94110401636137L;
                                                                var4_3 = v0 ^ 104825620498959L;
                                                                var6_4 = v0 ^ 43978522185050L;
                                                                var8_5 = v0 ^ 61958718793868L;
                                                                var10_6 = v0 ^ 46061857841905L;
                                                                var12_7 = v0 ^ 59264847663813L;
                                                                var14_8 = v0 ^ 75910397132317L;
                                                                var16_9 = v0 ^ 34303449733774L;
                                                                var18_10 = v0 ^ 83796326771506L;
                                                                var20_11 = v0 ^ 136746646559313L;
                                                                var22_12 = v0 ^ 63417857272478L;
                                                                var24_13 = ZkmStringPool.a("r", (long)-3835246250890087572L, (long)var2_2);
                                                                
                                                                v1 = new Object[2];
                                                                v1[1] = var4_3;
                                                                v1[0] = SequentialVanillaMode.Vanilla;
                                                                if (var1_1.a(v1)) {
                                                                    return;
                                                                }
                                                            
                                                                
                                                                v3 = new Object[1];
                                                                v3[0] = var12_7;
                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)-3936141964420068530L, (long)var2_2);
                                                                v4 = this.am;
                                                            
                                                                
                                                                if (v4) {
                                                                    v6 = new Object[1];
                                                                    v6[0] = var10_6;
                                                                    this.ag.a(v6);
                                                                    this.am = false;
                                                                }
                                                            
                                                                
                                                                
                                                                this.ar = false;
                                                                if (Trigger.l.gui.screen() == null) break block147;
                                                            
                                                            
                                                                {
                                                                    if (Trigger.l.gui.screen() instanceof ClickGuiScreen) break block147;
                                                                }
                                                                v11 = new Object[1];
                                                                v11[0] = var10_6;
                                                                this.ag.a(v11);
                                                                return;
                                                            }
                                                            
                                                            v12 = this.B.a() == LeftClickRightClickMode2.RightClick ? Trigger.l.options.keyUse : Trigger.l.options.keyAttack;
                                                        
                                                            var25_14 = v12;
                                                            
                                                            v14 = this.A.a();
                                                        
                                                            {
                                                                if (!v14) break block148;
                                                                if (this.B.a() == LeftClickRightClickMode2.Off) break block149;
                                                            }
                                                            v19 = new Object[1];
                                                            v19[0] = var22_12;
                                                            if (Trigger.l.player.getMainHandItem().getItem() != this.C.b(v19)) {
                                                                v20 = new Object[1];
                                                                v20[0] = var10_6;
                                                                this.ag.a(v20);
                                                                return;
                                                            }
                                                            break block148;
                                                        }
                                                        var26_15 /* !! */  = Trigger.l.player.getMainHandItem().getItem();
                                                        
                                                        v21 = Trigger.l.player.getMainHandItem().is(ItemTags.SWORDS);
                                                    
                                                        {
                                                            if (v21) break block148;
                                                            ** if (var26_15 /* !! */  instanceof AxeItem || var26_15 /* !! */  instanceof TridentItem || var26_15 /* !! */  instanceof MaceItem) goto lbl128
                                                        }
lbl-1000:
                                                        // 1 sources

                                                        {
                                                            v30 = new Object[1];
                                                            v30[0] = var10_6;
                                                            this.ag.a(v30);
                                                            return;
                                                        }
                                                    }
                                                    
                                                    
                                                    if (!this.I.a().booleanValue()) break block150;
                                                
                                                
                                                    {
                                                        if (var25_14.isDown()) break block150;
                                                    }
                                                    v35 = new Object[1];
                                                    v35[0] = var10_6;
                                                    this.ag.a(v35);
                                                    return;
                                                }
                                                
                                                
                                                if (!this.J.a().booleanValue()) break block151;
                                            
                                            
                                                {
                                                    if (!Trigger.l.player.isBlocking()) break block151;
                                                }
                                                v40 = new Object[1];
                                                v40[0] = var10_6;
                                                this.ag.a(v40);
                                                return;
                                            }
                                            
                                            
                                            if (!((ForceMode3)this.K.a()).a(new Object[0])) break block152;
                                        
                                            v42 = new Object[1];
                                            v42[0] = var10_6;
                                            this.ag.a(v42);
                                            return;
                                        
                                        }
                                        if (Trigger.l.gameMode.isDestroying()) ** GOTO lbl375
                                        var26_15 /* !! */  = null;
                                        
                                        v44 = this;
                                    
                                        {
                                            if (v44.B.a() == LeftClickRightClickMode2.Off) break block153;
                                        }
                                        v47 = new Object[1];
                                        v47[0] = var18_10;
                                        var26_15 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v47, (long)-3989237760599485075L, (long)var2_2);
                                        break block154;
                                    }
                                    
                                    v48 = Trigger.l.hitResult;
                                
                                    {
                                        if (v48 == null) break block154;
                                    }
                                    var28_16 = Trigger.l.hitResult;
                                    
                                    v51 = var28_16;
                                
                                    {
                                        if (!(v51 instanceof EntityHitResult)) break block154;
                                    }
                                    var27_17 = (EntityHitResult)var28_16;
                                    
                                    v54 = var27_17;
                                
                                    {
                                        if (v54.getType() == HitResult.Type.MISS) break block154;
                                    }
                                    var26_15 /* !! */  = var27_17.getEntity();
                                }
                                if (var26_15 /* !! */  == null) break block156;
                                v57 = new Object[1];
                                v57[0] = var20_11;
                                var27_17 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v57, (long)-3869929672678202885L, (long)var2_2);
                                
                                v58 = var27_17.isEmpty();
                            
                                {
                                    if (!v58) break block155;
                                }
                                v61 = new Object[1];
                                v61[0] = var10_6;
                                this.ag.a(v61);
                                return;
                            }
                            
                            
                            if (!var27_17.contains(var26_15 /* !! */ )) break block156;
                        
                        
                            {
                                v66 = new Object[1];
                                v66[0] = var14_8;
                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v66, (long)-3989783382272587501L, (long)var2_2) == false) break block157;
                            }
                            v67 = new Object[2];
                            v67[1] = var25_14;
                            v67[0] = var6_4;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v67, (long)-3842206547685432195L, (long)var2_2);
                            this.aj = var26_15 /* !! */ ;
                            this.ak.a(new Object[0]);
                            return;
                        }
                        v68 = new Object[2];
                        v68[1] = (double)this.ap;
                        v68[0] = var16_9;
                        
                        
                        if (this.an.a(v68) == false) return;
                    
                        v70 = new Object[4];
                        v70[3] = var1_1;
                        v70[2] = this.ag;
                        v70[1] = var8_5;
                        v70[0] = var25_14;
                        v71 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v70, (long)-3918518684884519658L, (long)var2_2);
                    
                        
                        
                        if (v71 == false) return;
                    
                    
                        {
                            cfr_temp_0 = this.R.a(new Object[0]) - 0.0;
                            v76 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                        }
                        
                        if (v76 <= 0) break block158;
                    
                        {
                            v80 = Math.random() * 100.0;
                            if (!(v80 < this.R.a(new Object[0]))) break block158;
                        }
                        this.al = true;
                    }
                    this.ao.a(new Object[0]);
                    this.aq = (long)(this.Q.e(new Object[0]) * 50.0);
                    this.aj = var26_15 /* !! */ ;
                    this.ak.a(new Object[0]);
                    this.z.e(new Object[0]);
                    return;
                }
                this.an.a(new Object[0]);
                this.ap = (long)(this.Q.e(new Object[0]) * 50.0);
                
                
                if (this.al) break block159;
            
            
                {
                    v86 = new Object[2];
                    v86[1] = (double)this.aq;
                    v86[0] = var16_9;
                    if (this.ao.a(v86)) break block160;
                }
            }
            v87 = new Object[4];
            v87[3] = var1_1;
            v87[2] = this.ag;
            v87[1] = var8_5;
            v87[0] = var25_14;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v87, (long)-3918518684884519658L, (long)var2_2) != false) {
                this.al = false;
            }
        }
        
        return;
lbl375:
        // 1 sources

        v88 = new Object[1];
        v88[0] = var10_6;
        this.ag.a(v88);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState12 moduleState12) {
        block10: {
            boolean bl;
            long l;
            long l2;
            block9: {
                l2 = bb ^ 0x18A5864A9E36L;
                l = l2 ^ 0x54D575CA7491L;
                CallSite callSite = ZkmStringPool.a("r", (long)8347768155011648115L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite != false) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.S.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8079869885448086427L, (long)l2);
            }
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
                        long l4 = l2 = bb ^ 0x32A91EDE939CL;
                        l = l4 ^ 0x7ED9ED5E793BL;
                        l3 = l4 ^ 0x3B91A02FB446L;
                        Packet packet2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)9012938555698482948L, (long)l2);
                        
                        packet = packet2;
                        if (callSite == false) break block22;
                    
                        {
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    
                    n = this.T.a().booleanValue();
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
                n = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)8949418240345698733L, (long)l2).contains(Relative.X) ? 1 : 0;
            }
            
            if (callSite == false) break block25;
        
            {
                if (n == 0) return;
            }
            double d = Trigger.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)9143434266897871689L, (long)l2).position()) - Options.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)9046426352996478513L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        int n;
        KeyMapping keyMapping = (KeyMapping)objectArray[0];
        long l = (Long)objectArray[1];
        DoubleState doubleState = (DoubleState)objectArray[2];
        ClientComponent8 clientComponent8 = (ClientComponent8)objectArray[3];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x28AFC58CBFD8L;
        long l4 = l2 ^ 0x3C0927B750D9L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        int n2 = doubleState.a(objectArray2);
        CallSite callSite = ZkmStringPool.a("r", (long)-8435407236442457857L, (long)l);
        
        n = n2;
        if (callSite == false) return n != 0;
    
        {
            if (n <= 0) return 0 != 0;
            if (((KeyBindingAccessor)keyMapping).getClickCount() != 0) return 0 != 0;
        }
        ((KeyBindingAccessor)keyMapping).setClickCount(n2);
        clientComponent8.a(new Object[0]);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = n2;
        this.ah.a(objectArray3);
        float f = this.y.a(new Object[0]).floatValue() - 0.0f;
        if ((f == 0.0f ? 0 : (f > 0.0f ? 1 : -1)) <= 0) return true;
        this.ai += 1.0f;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        Enum enum_;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)6852622267188422323L, (long)l);
            
            enum_ = this.B.a();
            if (callSite != false) break block7;
        
            {
                if (enum_ == LeftClickRightClickMode2.Off) return false;
            }
            enum_ = this.E.a();
        }
        
        if (enum_ == ClickHoldMode.Click) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        block21: {
            block22: {
                block23: {
                    block27: {
                        block25: {
                            block26: {
                                block24: {
                                    block19: {
                                        block20: {
                                            var2_2 = (Long)var1_1[0];
                                            var4_3 = (KeyMapping)var1_1[1];
                                            var5_4 = (var2_2 = Trigger.bb ^ var2_2) ^ 120640642300950L;
                                            this.as = var4_3;
                                            var7_5 = ZkmStringPool.a("r", (long)7808684648950830580L, (long)var2_2);
                                            
                                            v0 = this;
                                            if (var7_5 != false) break block19;
                                        
                                            {
                                                if (v0.E.a() != ClickHoldMode.Hold) break block20;
                                            }
                                            this.ar = true;
                                            return;
                                        }
                                        v0 = this;
                                    }
                                    
                                    v3 /* !! */  = var7_5;
                                    if (var2_2 < 0L) break block21;
                                    if (v3 /* !! */  != false) break block22;
                                
                                    {
                                        v7 = new Object[2];
                                        v7[1] = (double)this.av;
                                        v7[0] = var5_4;
                                        if (!v0.au.a(v7)) break block23;
                                        v8 = this;
                                        v9 = this.at;
                                        if (var7_5 != false) break block24;
                                    }
                                    v9 = v9 == false;
                                }
                                
                                if (var2_2 >= 0L) {
                                    v8.at = v9;
                                    v8 = this;
                                    v10 = this;
                                    if (var7_5 != false) break block25;
                                }
                                ** GOTO lbl61
                            
                                {
                                    v9 = v10.at;
lbl61:
                                    // 2 sources

                                    if (!v9) break block26;
                                }
                                v13 = this.F.g(new Object[0]);
                                break block27;
                            }
                            v10 = this;
                        }
                        v13 = v10.G.g(new Object[0]);
                    }
                    v8.av = (long)v13 * Trigger.mb;
                    this.au.a(new Object[0]);
                }
                v0 = this;
            }
            v3 /* !! */  = (CallSite)this.at;
        }
        v0.ar = v3 /* !! */ ;
    }

    private void c(Object[] objectArray) {
        this.ar = false;
        this.as = null;
        this.at = false;
        this.av = 0L;
        this.au.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(KeybindHelper keybindHelper) {
        block16: {
            KeybindHelper keybindHelper2;
            KeyMapping keyMapping;
            long l;
            block17: {
                Trigger trigger;
                CallSite callSite;
                block15: {
                    l = bb ^ 0x3B59D9F2B31CL;
                    callSite = ZkmStringPool.a("r", (long)6841839835908515673L, (long)l);
                    
                    trigger = this;
                    if (callSite != false) break block15;
                
                    {
                        if (!trigger.ar) break block16;
                    }
                    trigger = this;
                }
                
                keyMapping = trigger.as;
                if (callSite != false) break block17;
            
                {
                    if (keyMapping == null) break block16;
                    keyMapping = keybindHelper.a(new Object[0]);
                }
            }
            
            if (!keyMapping.same(this.as)) break block16;
            keybindHelper2 = keybindHelper;
        
            keybindHelper2.a(new Object[]{true});
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double b(Object[] objectArray) {
        Object object;
        Trigger trigger;
        long l;
        long l2;
        block5: {
            block6: {
                l2 = (Long)objectArray[0];
                l = (l2 = bb ^ l2) ^ 0x26655FA96180L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2165659809932306344L, (long)l2);
                
                trigger = this;
                if (callSite != false) break block5;
            
                {
                    if (trigger.B.a() == LeftClickRightClickMode2.Off) break block6;
                }
                object = this.D.a(new Object[0]);
                return object;
            }
            trigger = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        object = ZkmStringPool.a("\u00fd", (Object)trigger, (Object)objectArray2, (long)-2259820057119387094L, (long)l2);
        return object;
    }

    /*
     * Exception decompiling
     */
    private Entity a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [20[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] var1_1) {
        block68: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2 = Trigger.bb ^ var2_2;
            var4_3 = v0 ^ 93827076024248L;
            var6_4 = v0 ^ 13626293612901L;
            var8_5 = v0 ^ 126584035312102L;
            var11_6 = new ArrayList<LivingEntity>();
            var12_7 = new ArrayList<Entity>();
            v1 = new Object[1];
            v1[0] = var6_4;
            var14_8 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-355593916880956084L, (long)var2_2);
            var16_9 = Trigger.l.level.entitiesForRendering().iterator();
            var10_10 = ZkmStringPool.a("r", (long)-336258205225516289L, (long)var2_2);
            block59: while (true) {
                v2 /* !! */  = var16_9.hasNext();
                while (v2 /* !! */  != 0) {
                    block85: {
                        block86: {
                            block87: {
                                block83: {
                                    block84: {
                                        block81: {
                                            block82: {
                                                block79: {
                                                    block80: {
                                                        block78: {
                                                            block69: {
                                                                block77: {
                                                                    block76: {
                                                                        block72: {
                                                                            block75: {
                                                                                block73: {
                                                                                    block74: {
                                                                                        block70: {
                                                                                            block71: {
                                                                                                block88: {
                                                                                                    block89: {
                                                                                                        var17_11 = (Entity)var16_9.next();
                                                                                                        
                                                                                                        v3 /* !! */  = var17_11;
                                                                                                        if (var2_2 < 0L || var10_10 != false) break block68;
                                                                                                    
                                                                                                        {
                                                                                                            if (v3 /* !! */  instanceof LivingEntity) break block69;
                                                                                                        }
                                                                                                        v9 = this.V.a().booleanValue();
                                                                                                        v10 = var10_10;
                                                                                                        if (var2_2 <= 0L) ** GOTO lbl55
                                                                                                        if (v10 != false) break block88;
                                                                                                        if (!v9) break block89;
                                                                                                        v11 = new Object[2];
                                                                                                        v11[1] = var8_5;
                                                                                                        v11[0] = var17_11.getType();
                                                                                                        v9 = this.af.i(v11);
                                                                                                        break block77;
                                                                                                    }
                                                                                                    v9 = this.ad.a().booleanValue();
                                                                                                }
                                                                                                
                                                                                                v10 = var10_10;
lbl55:
                                                                                                // 2 sources

                                                                                                if (var2_2 >= 0L) {
                                                                                                    if (v10 != false) break block70;
                                                                                                }
                                                                                                ** GOTO lbl77
                                                                                            
                                                                                                {
                                                                                                    if (!v9) break block71;
                                                                                                    if (var17_11 instanceof Minecart) break block72;
                                                                                                }
                                                                                            }
                                                                                            v9 = this.ae.a().booleanValue();
                                                                                        }
                                                                                        
                                                                                        v10 = var10_10;
lbl77:
                                                                                        // 2 sources

                                                                                        if (var2_2 > 0L) {
                                                                                            if (v10 != false) break block73;
                                                                                        }
                                                                                        ** GOTO lbl99
                                                                                    
                                                                                        {
                                                                                            if (!v9) break block74;
                                                                                            if (var17_11 instanceof Boat) break block72;
                                                                                        }
                                                                                    }
                                                                                    v9 = this.ac.a().booleanValue();
                                                                                }
                                                                                
                                                                                v10 = var10_10;
lbl99:
                                                                                // 2 sources

                                                                                if (var2_2 >= 0L) {
                                                                                    if (v10 != false) break block75;
                                                                                }
                                                                                ** GOTO lbl113
                                                                            
                                                                                {
                                                                                    if (!v9) break block76;
                                                                                }
                                                                                v9 = var17_11 instanceof EndCrystal;
                                                                            }
                                                                            
                                                                            v10 = var10_10;
lbl113:
                                                                            // 2 sources

                                                                            if (v10 != false) break block77;
                                                                            if (!v9) break block76;
                                                                        
                                                                        }
                                                                        v9 = 1;
                                                                        break block77;
                                                                    }
                                                                    v9 = 0;
                                                                }
                                                                var18_12 = v9;
                                                                
                                                                v2 /* !! */  = var18_12;
                                                                v23 = var10_10;
                                                                if (var2_2 > 0L) {
                                                                    if (v23 != false) break block78;
                                                                }
                                                                ** GOTO lbl155
                                                            
                                                                {
                                                                    if (v2 /* !! */  == 0) break block69;
                                                                    cfr_temp_0 = var17_11.getEyePosition().distanceTo(Trigger.l.player.getEyePosition()) - (var14_8 + 1.4);
                                                                    if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) > 0 && var2_2 >= 0L) continue block59;
                                                                }
                                                                var12_7.add(var17_11);
                                                            }
                                                            v27 = new Object[2];
                                                            v27[1] = var17_11;
                                                            v27[0] = var4_3;
                                                            v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v27, (long)-428263525174556606L, (long)var2_2);
                                                        }
                                                        
                                                        v23 = var10_10;
lbl155:
                                                        // 2 sources

                                                        if (var2_2 >= 0L) {
                                                            if (v23 != false) break block79;
                                                            if (v2 /* !! */  != 0) break block80;
                                                        }
                                                        ** GOTO lbl168
                                                    
                                                        if (var2_2 > 0L) continue block59;
                                                    }
                                                    v2 /* !! */  = (cfr_temp_1 = var17_11.getEyePosition().distanceTo(Trigger.l.player.getEyePosition()) - (var14_8 + 1.4)) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                }
                                                
                                                v23 = var10_10;
lbl168:
                                                // 2 sources

                                                if (var2_2 > 0L) {
                                                    if (v23 != false) break block81;
                                                    if (v2 /* !! */  <= 0) break block82;
                                                }
                                                ** GOTO lbl181
                                            
                                                if (var2_2 >= 0L) continue block59;
                                            }
                                            v2 /* !! */  = (int)((LivingEntity)var17_11).isDeadOrDying();
                                        }
                                        
                                        v23 = var10_10;
lbl181:
                                        // 2 sources

                                        if (var2_2 > 0L) {
                                            if (v23 != false) break block83;
                                            if (v2 /* !! */  == 0) break block84;
                                        }
                                        ** GOTO lbl195
                                    
                                        if (var2_2 >= 0L) continue block59;
                                    }
                                    v2 /* !! */  = (cfr_temp_2 = ((LivingEntity)var17_11).getHealth() + ((LivingEntity)var17_11).getAbsorptionAmount() - 0.0f) == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                }
                                
                                if (var2_2 < 0L) break block85;
                                v23 = var10_10;
lbl195:
                                // 2 sources

                                if (v23 != false) break block86;
                                if (v2 /* !! */  > 0) break block87;
                            
                                if (var2_2 > 0L) continue block59;
                            }
                            var11_6.add((LivingEntity)var17_11);
                            var12_7.add(var17_11);
                        }
                        v2 /* !! */  = (int)var10_10;
                    }
                    if (var2_2 < 0L) continue;
                    if (v2 /* !! */  != 0) break block59;
                    continue block59;
                }
                break;
            }
            v3 /* !! */  = var12_7.stream().sorted(Comparator.comparing((Function<Entity, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getTargetList$0(net.minecraft.world.entity.Entity ), (Lnet/minecraft/world/entity/Entity;)Ljava/lang/Float;)())).collect(Collectors.toList());
        }
        return (List)v3 /* !! */ ;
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
        block34: {
            block33: {
                long l4 = l3 = bb ^ 0x237E76617CEFL;
                l2 = l4 ^ 0x5E1896D35504L;
                l = l4 ^ 0x2801FBC09A33L;
                callSite = ZkmStringPool.a("r", (long)-7897218033047084937L, (long)l3);
                
                entityType3 = entityType;
                entityType2 = EntityTypes.PLAYER;
                if (callSite == false) break block33;
            
                {
                    if (entityType3 == entityType2) return true;
                }
                entityType3 = entityType;
                entityType2 = EntityTypes.VILLAGER;
            }
            
            if (callSite == false) break block34;
        
            {
                if (entityType3 == entityType2) return true;
                entityType3 = entityType;
            }
            entityType2 = EntityTypes.END_CRYSTAL;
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

    private boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x2E3D2A3A7C04L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.af.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] var1_1) {
        block209: {
            block207: {
                block208: {
                    block197: {
                        block198: {
                            block205: {
                                block206: {
                                    block203: {
                                        block204: {
                                            block201: {
                                                block202: {
                                                    block199: {
                                                        block200: {
                                                            block195: {
                                                                block196: {
                                                                    block185: {
                                                                        block186: {
                                                                            block194: {
                                                                                block192: {
                                                                                    block193: {
                                                                                        block190: {
                                                                                            block191: {
                                                                                                block188: {
                                                                                                    block189: {
                                                                                                        block187: {
                                                                                                            block173: {
                                                                                                                block174: {
                                                                                                                    block184: {
                                                                                                                        block175: {
                                                                                                                            block210: {
                                                                                                                                block182: {
                                                                                                                                    block183: {
                                                                                                                                        block180: {
                                                                                                                                            block181: {
                                                                                                                                                block178: {
                                                                                                                                                    block179: {
                                                                                                                                                        block176: {
                                                                                                                                                            block177: {
                                                                                                                                                                block171: {
                                                                                                                                                                    block172: {
                                                                                                                                                                        block169: {
                                                                                                                                                                            block170: {
                                                                                                                                                                                var2_2 = (Long)var1_1[0];
                                                                                                                                                                                var4_3 = (Entity)var1_1[1];
                                                                                                                                                                                v0 = var2_2 = Trigger.bb ^ var2_2;
                                                                                                                                                                                var5_4 = v0 ^ 67371264061433L;
                                                                                                                                                                                var7_5 = v0 ^ 65699363595573L;
                                                                                                                                                                                var9_6 = v0 ^ 55037366983137L;
                                                                                                                                                                                var11_7 = v0 ^ 91244596715838L;
                                                                                                                                                                                var13_8 = v0 ^ 24649749395915L;
                                                                                                                                                                                var15_9 = v0 ^ 74742174364235L;
                                                                                                                                                                                var17_10 = v0 ^ 76309463765940L;
                                                                                                                                                                                var19_11 = v0 ^ 126447251557788L;
                                                                                                                                                                                var21_12 = ZkmStringPool.a("r", (long)8588187269570989701L, (long)var2_2);
                                                                                                                                                                                
                                                                                                                                                                                v1 = new Object[2];
                                                                                                                                                                                v1[1] = var4_3;
                                                                                                                                                                                v1[0] = var5_4;
                                                                                                                                                                                v2 /* !! */  = ZkmStringPool.a("r", (Object)v1, (long)8525889269845551590L, (long)var2_2);
                                                                                                                                                                                if (var21_12 != false) break block169;
                                                                                                                                                                            
                                                                                                                                                                                {
                                                                                                                                                                                    if (v2 /* !! */  != false) break block170;
                                                                                                                                                                                    return false;
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            v2 /* !! */  = (CallSite)(var4_3 instanceof Creaking);
                                                                                                                                                                        }
                                                                                                                                                                        
                                                                                                                                                                        if (var21_12 != false) break block171;
                                                                                                                                                                        if (v2 /* !! */  == false) break block172;
                                                                                                                                                                    
                                                                                                                                                                        var22_13 = (Creaking)var4_3;
                                                                                                                                                                        
                                                                                                                                                                        v2 /* !! */  = (CallSite)var22_13.isHeartBound();
                                                                                                                                                                        v6 = var21_12;
                                                                                                                                                                        if (var2_2 >= 0L) {
                                                                                                                                                                            if (v6 != false) break block171;
                                                                                                                                                                        }
                                                                                                                                                                        ** GOTO lbl59
                                                                                                                                                                    
                                                                                                                                                                        {
                                                                                                                                                                            if (v2 /* !! */  == false) break block172;
                                                                                                                                                                            return false;
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    v2 /* !! */  = (CallSite)this.V.a();
                                                                                                                                                                }
                                                                                                                                                                
                                                                                                                                                                v6 = var21_12;
lbl59:
                                                                                                                                                                // 2 sources

                                                                                                                                                                if (var2_2 > 0L) {
                                                                                                                                                                    if (v6 != false) break block173;
                                                                                                                                                                }
                                                                                                                                                                ** GOTO lbl212
                                                                                                                                                            
                                                                                                                                                                {
                                                                                                                                                                    if (v2 /* !! */  == false) break block174;
                                                                                                                                                                    v15 = var4_3 instanceof Player;
                                                                                                                                                                    v16 = var21_12;
                                                                                                                                                                    if (var2_2 < 0L) ** GOTO lbl184
                                                                                                                                                                    if (v16 != false) break block175;
                                                                                                                                                                }
                                                                                                                                                                if (!v15) break block210;
                                                                                                                                                                v17 = var4_3;
                                                                                                                                                                if (var2_2 >= 0L && var21_12 == false) {
                                                                                                                                                                    if (v17 == Trigger.l.player) {
                                                                                                                                                                        return false;
                                                                                                                                                                    }
                                                                                                                                                                    v17 = var4_3;
                                                                                                                                                                }
                                                                                                                                                                
                                                                                                                                                                v18 /* !! */  = ((Player)v17).isCreative();
                                                                                                                                                                v19 = var21_12;
                                                                                                                                                                if (var2_2 > 0L) {
                                                                                                                                                                    if (v19 != false) break block176;
                                                                                                                                                                }
                                                                                                                                                                ** GOTO lbl110
                                                                                                                                                            
                                                                                                                                                                {
                                                                                                                                                                    if (!v18 /* !! */ ) break block177;
                                                                                                                                                                    return false;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            v18 /* !! */  = var4_3 instanceof RemotePlayerSubclass;
                                                                                                                                                        }
                                                                                                                                                        
                                                                                                                                                        v19 = var21_12;
lbl110:
                                                                                                                                                        // 2 sources

                                                                                                                                                        if (var2_2 > 0L) {
                                                                                                                                                            if (v19 != false) break block178;
                                                                                                                                                        }
                                                                                                                                                        ** GOTO lbl130
                                                                                                                                                    
                                                                                                                                                        {
                                                                                                                                                            if (!v18 /* !! */ ) break block179;
                                                                                                                                                            return false;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    v24 = new Object[2];
                                                                                                                                                    v24[1] = var19_11;
                                                                                                                                                    v24[0] = EntityTypes.PLAYER;
                                                                                                                                                    v18 /* !! */  = this.af.i(v24);
                                                                                                                                                }
                                                                                                                                                
                                                                                                                                                v19 = var21_12;
lbl130:
                                                                                                                                                // 2 sources

                                                                                                                                                if (var2_2 > 0L) {
                                                                                                                                                    if (v19 != false) break block180;
                                                                                                                                                }
                                                                                                                                                ** GOTO lbl150
                                                                                                                                            
                                                                                                                                                {
                                                                                                                                                    if (v18 /* !! */ ) break block181;
                                                                                                                                                    return false;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            v27 = new Object[2];
                                                                                                                                            v27[1] = var9_6;
                                                                                                                                            v27[0] = var4_3;
                                                                                                                                            v18 /* !! */  = ZkmStringPool.a("r", (Object)v27, (long)8477931811060941058L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                        
                                                                                                                                        v19 = var21_12;
lbl150:
                                                                                                                                        // 2 sources

                                                                                                                                        if (var2_2 > 0L) {
                                                                                                                                            if (v19 != false) break block182;
                                                                                                                                        }
                                                                                                                                        ** GOTO lbl170
                                                                                                                                    
                                                                                                                                        {
                                                                                                                                            if (!v18 /* !! */ ) break block183;
                                                                                                                                            return this.X.a();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v30 = new Object[2];
                                                                                                                                    v30[1] = var4_3;
                                                                                                                                    v30[0] = var13_8;
                                                                                                                                    v18 /* !! */  = ZkmStringPool.a("r", (Object)v30, (long)8503744175282701473L, (long)var2_2);
                                                                                                                                }
                                                                                                                                
                                                                                                                                v19 = var21_12;
lbl170:
                                                                                                                                // 2 sources

                                                                                                                                if (v19 != false) return v18 /* !! */ ;
                                                                                                                            
                                                                                                                                {
                                                                                                                                    if (v18 /* !! */  == false) return true;
                                                                                                                                    return false;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            v15 = var4_3 instanceof LivingEntity;
                                                                                                                        }
                                                                                                                        
                                                                                                                        v16 = var21_12;
lbl184:
                                                                                                                        // 2 sources

                                                                                                                        if (var2_2 > 0L) {
                                                                                                                            if (v16 != false) break block184;
                                                                                                                        }
                                                                                                                        ** GOTO lbl202
                                                                                                                    
                                                                                                                        {
                                                                                                                            if (v15 == false) return false;
                                                                                                                        }
                                                                                                                        v35 = new Object[2];
                                                                                                                        v35[1] = var19_11;
                                                                                                                        v35[0] = var4_3.getType();
                                                                                                                        v15 = this.af.i(v35);
                                                                                                                    }
                                                                                                                    
                                                                                                                    v16 = var21_12;
lbl202:
                                                                                                                    // 2 sources

                                                                                                                    if (v16 != false) return v15;
                                                                                                                    if (v15 == false) return false;
                                                                                                                    return true;
                                                                                                                
                                                                                                                }
                                                                                                                v2 /* !! */  = (CallSite)(var4_3 instanceof Player);
                                                                                                            }
                                                                                                            
                                                                                                            v6 = var21_12;
lbl212:
                                                                                                            // 2 sources

                                                                                                            if (var2_2 > 0L) {
                                                                                                                if (v6 != false) break block185;
                                                                                                            }
                                                                                                            ** GOTO lbl310
                                                                                                        
                                                                                                            {
                                                                                                                if (v2 /* !! */  == false) break block186;
                                                                                                                v41 = var4_3;
                                                                                                                if (var2_2 < 0L || var21_12 != false) break block187;
                                                                                                            }
                                                                                                            if (v41 == Trigger.l.player) {
                                                                                                                return false;
                                                                                                            }
                                                                                                            v41 = var4_3;
                                                                                                        }
                                                                                                        
                                                                                                        v42 /* !! */  = ((Player)v41).isCreative();
                                                                                                        v43 = var21_12;
                                                                                                        if (var2_2 > 0L) {
                                                                                                            if (v43 != false) break block188;
                                                                                                        }
                                                                                                        ** GOTO lbl253
                                                                                                    
                                                                                                        {
                                                                                                            if (!v42 /* !! */ ) break block189;
                                                                                                            return false;
                                                                                                        }
                                                                                                    }
                                                                                                    v42 /* !! */  = var4_3 instanceof RemotePlayerSubclass;
                                                                                                }
                                                                                                
                                                                                                v43 = var21_12;
lbl253:
                                                                                                // 2 sources

                                                                                                if (var2_2 >= 0L) {
                                                                                                    if (v43 != false) break block190;
                                                                                                }
                                                                                                ** GOTO lbl273
                                                                                            
                                                                                                {
                                                                                                    if (!v42 /* !! */ ) break block191;
                                                                                                    return false;
                                                                                                }
                                                                                            }
                                                                                            v48 = new Object[2];
                                                                                            v48[1] = var9_6;
                                                                                            v48[0] = var4_3;
                                                                                            v42 /* !! */  = ZkmStringPool.a("r", (Object)v48, (long)8477931811060941058L, (long)var2_2);
                                                                                        }
                                                                                        
                                                                                        v43 = var21_12;
lbl273:
                                                                                        // 2 sources

                                                                                        if (var2_2 >= 0L) {
                                                                                            if (v43 != false) break block192;
                                                                                        }
                                                                                        ** GOTO lbl293
                                                                                    
                                                                                        {
                                                                                            if (!v42 /* !! */ ) break block193;
                                                                                            return this.X.a();
                                                                                        }
                                                                                    }
                                                                                    v51 = new Object[2];
                                                                                    v51[1] = var4_3;
                                                                                    v51[0] = var13_8;
                                                                                    v42 /* !! */  = ZkmStringPool.a("r", (Object)v51, (long)8503744175282701473L, (long)var2_2);
                                                                                }
                                                                                
                                                                                v43 = var21_12;
lbl293:
                                                                                // 2 sources

                                                                                if (v43 != false) return v42 /* !! */ ;
                                                                            
                                                                                {
                                                                                    if (!v42 /* !! */ ) break block194;
                                                                                    return false;
                                                                                }
                                                                            }
                                                                            v42 /* !! */  = this.W.a();
                                                                            return v42 /* !! */ ;
                                                                        }
                                                                        v2 /* !! */  = (CallSite)(var4_3 instanceof Villager);
                                                                    }
                                                                    
                                                                    v6 = var21_12;
lbl310:
                                                                    // 2 sources

                                                                    if (var2_2 > 0L) {
                                                                        if (v6 != false) break block195;
                                                                    }
                                                                    ** GOTO lbl326
                                                                
                                                                    {
                                                                        if (v2 /* !! */  == false) break block196;
                                                                        return this.Y.a();
                                                                    }
                                                                }
                                                                v2 /* !! */  = (CallSite)this.ab.a();
                                                            }
                                                            
                                                            v6 = var21_12;
lbl326:
                                                            // 2 sources

                                                            if (v6 != false) break block197;
                                                        
                                                            {
                                                                if (v2 /* !! */  != false) break block198;
                                                                v2 /* !! */  = (CallSite)(var4_3 instanceof ZombifiedPiglin);
                                                                if (var21_12 != false) break block199;
                                                            }
                                                            if (v2 /* !! */  == false) break block200;
                                                            var22_13 = (ZombifiedPiglin)var4_3;
                                                            
                                                            v59 = new Object[2];
                                                            v59[1] = var15_9;
                                                            v59[0] = var22_13;
                                                            v2 /* !! */  = (CallSite)ClientComponent85.b(v59);
                                                            v60 = var21_12;
                                                            if (var2_2 > 0L) {
                                                                if (v60 != false) break block199;
                                                            }
                                                            ** GOTO lbl364
                                                        
                                                            {
                                                                if (v2 /* !! */  != false) break block200;
                                                                return false;
                                                            }
                                                        }
                                                        v2 /* !! */  = (CallSite)(var4_3 instanceof EnderMan);
                                                    }
                                                    
                                                    v60 = var21_12;
lbl364:
                                                    // 2 sources

                                                    if (v60 != false) break block201;
                                                    if (v2 /* !! */  == false) break block202;
                                                
                                                    var22_13 = (EnderMan)var4_3;
                                                    
                                                    v2 /* !! */  = (CallSite)ClientComponent85.a(new Object[]{var22_13});
                                                    v64 = var21_12;
                                                    if (var2_2 > 0L) {
                                                        if (v64 != false) break block201;
                                                    }
                                                    ** GOTO lbl389
                                                
                                                    {
                                                        if (v2 /* !! */  != false) break block202;
                                                        return false;
                                                    }
                                                }
                                                v2 /* !! */  = (CallSite)(var4_3 instanceof IronGolem);
                                            }
                                            
                                            v64 = var21_12;
lbl389:
                                            // 2 sources

                                            if (v64 != false) break block203;
                                            if (v2 /* !! */  == false) break block204;
                                        
                                            var22_13 = (IronGolem)var4_3;
                                            
                                            v68 = new Object[2];
                                            v68[1] = var22_13;
                                            v68[0] = var17_10;
                                            v2 /* !! */  = (CallSite)ClientComponent85.c(v68);
                                            v69 = var21_12;
                                            if (var2_2 > 0L) {
                                                if (v69 != false) break block203;
                                            }
                                            ** GOTO lbl418
                                        
                                            {
                                                if (v2 /* !! */  != false) break block204;
                                                return false;
                                            }
                                        }
                                        v2 /* !! */  = (CallSite)(var4_3 instanceof Wolf);
                                    }
                                    
                                    v69 = var21_12;
lbl418:
                                    // 2 sources

                                    if (v69 != false) break block205;
                                    if (v2 /* !! */  == false) break block206;
                                
                                    var22_13 = (Wolf)var4_3;
                                    
                                    v2 /* !! */  = (CallSite)ClientComponent85.d(new Object[]{var22_13});
                                    v73 = var21_12;
                                    if (var2_2 > 0L) {
                                        if (v73 != false) break block205;
                                    }
                                    ** GOTO lbl443
                                
                                    {
                                        if (v2 /* !! */  != false) break block206;
                                        return false;
                                    }
                                }
                                v2 /* !! */  = (CallSite)(var4_3 instanceof Llama);
                            }
                            
                            v73 = var21_12;
lbl443:
                            // 2 sources

                            if (v73 != false) break block197;
                            if (v2 /* !! */  == false) break block198;
                        
                            var22_13 = (Llama)var4_3;
                            
                            v2 /* !! */  = (CallSite)var22_13.isAggressive();
                            v77 = var21_12;
                            if (var2_2 > 0L) {
                                if (v77 != false) break block197;
                            }
                            ** GOTO lbl472
                        
                            {
                                if (v2 /* !! */  != false) break block198;
                                return false;
                            }
                        }
                        v80 = new Object[2];
                        v80[1] = var11_7;
                        v80[0] = var4_3;
                        v2 /* !! */  = (CallSite)EntityHelper15.a(v80);
                    }
                    
                    v77 = var21_12;
lbl472:
                    // 2 sources

                    if (var2_2 >= 0L) {
                        if (v77 != false) break block207;
                    }
                    ** GOTO lbl492
                
                    {
                        if (v2 /* !! */  == false) break block208;
                        return this.Z.a();
                    }
                }
                v83 = new Object[2];
                v83[1] = var7_5;
                v83[0] = var4_3;
                v2 /* !! */  = (CallSite)EntityHelper15.b(v83);
            }
            
            v77 = var21_12;
lbl492:
            // 2 sources

            if (v77 != false) return (boolean)v2 /* !! */ ;
        
            {
                if (v2 /* !! */  == false) break block209;
                return this.aa.a();
            }
        }
        v2 /* !! */  = (CallSite)false;
        return (boolean)v2 /* !! */ ;
    }

    private static /* synthetic */ Float lambda$getTargetList$0(Entity entity) {
        return Float.valueOf(entity.distanceTo((Entity)Trigger.l.player));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$rayCastGunTarget$1(Entity entity) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = bb ^ 0x6883E40466A5L;
            callSite = ZkmStringPool.a("r", (long)-8634181173954840003L, (long)l);
            
            bl = entity.isSpectator();
            if (callSite == false) break block7;
        
            {
                if (bl) return false;
            }
            bl = entity.isPickable();
        }
        
        if (callSite == false) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$rayCastGunTarget$0(Entity entity) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = bb ^ 0x621DFDF8ACBFL;
            callSite = ZkmStringPool.a("r", (long)4706332326726711546L, (long)l);
            
            bl = entity.isSpectator();
            if (callSite != false) break block7;
        
            {
                if (bl) return false;
            }
            bl = entity.isPickable();
        }
        
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 93964195589058L;
        fb = new HashMap(13);
        long l = bb ^ 0x972217FF2A6L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -9067921442841439355L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new Trigger();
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

